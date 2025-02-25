import {
  entityTableSelector,
  entityDetailsButtonSelector,
  entityDetailsBackButtonSelector,
  entityCreateButtonSelector,
  entityCreateSaveButtonSelector,
  entityCreateCancelButtonSelector,
  entityEditButtonSelector,
  entityDeleteButtonSelector,
  entityConfirmDeleteButtonSelector,
} from '../../support/entity';

describe('Comunication e2e test', () => {
  const comunicationPageUrl = '/comunication';
  const comunicationPageUrlPattern = new RegExp('/comunication(\\?.*)?$');
  const username = Cypress.env('E2E_USERNAME') ?? 'user';
  const password = Cypress.env('E2E_PASSWORD') ?? 'user';
  const comunicationSample = {};

  let comunication;

  beforeEach(() => {
    cy.login(username, password);
  });

  beforeEach(() => {
    cy.intercept('GET', '/api/comunications+(?*|)').as('entitiesRequest');
    cy.intercept('POST', '/api/comunications').as('postEntityRequest');
    cy.intercept('DELETE', '/api/comunications/*').as('deleteEntityRequest');
  });

  afterEach(() => {
    if (comunication) {
      cy.authenticatedRequest({
        method: 'DELETE',
        url: `/api/comunications/${comunication.id}`,
      }).then(() => {
        comunication = undefined;
      });
    }
  });

  it('Comunications menu should load Comunications page', () => {
    cy.visit('/');
    cy.clickOnEntityMenuItem('comunication');
    cy.wait('@entitiesRequest').then(({ response }) => {
      if (response.body.length === 0) {
        cy.get(entityTableSelector).should('not.exist');
      } else {
        cy.get(entityTableSelector).should('exist');
      }
    });
    cy.getEntityHeading('Comunication').should('exist');
    cy.url().should('match', comunicationPageUrlPattern);
  });

  describe('Comunication page', () => {
    describe('create button click', () => {
      beforeEach(() => {
        cy.visit(comunicationPageUrl);
        cy.wait('@entitiesRequest');
      });

      it('should load create Comunication page', () => {
        cy.get(entityCreateButtonSelector).click();
        cy.url().should('match', new RegExp('/comunication/new$'));
        cy.getEntityCreateUpdateHeading('Comunication');
        cy.get(entityCreateSaveButtonSelector).should('exist');
        cy.get(entityCreateCancelButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', comunicationPageUrlPattern);
      });
    });

    describe('with existing value', () => {
      beforeEach(() => {
        cy.authenticatedRequest({
          method: 'POST',
          url: '/api/comunications',
          body: comunicationSample,
        }).then(({ body }) => {
          comunication = body;

          cy.intercept(
            {
              method: 'GET',
              url: '/api/comunications+(?*|)',
              times: 1,
            },
            {
              statusCode: 200,
              headers: {
                link: '<http://localhost/api/comunications?page=0&size=20>; rel="last",<http://localhost/api/comunications?page=0&size=20>; rel="first"',
              },
              body: [comunication],
            },
          ).as('entitiesRequestInternal');
        });

        cy.visit(comunicationPageUrl);

        cy.wait('@entitiesRequestInternal');
      });

      it('detail button click should load details Comunication page', () => {
        cy.get(entityDetailsButtonSelector).first().click();
        cy.getEntityDetailsHeading('comunication');
        cy.get(entityDetailsBackButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', comunicationPageUrlPattern);
      });

      it('edit button click should load edit Comunication page and go back', () => {
        cy.get(entityEditButtonSelector).first().click();
        cy.getEntityCreateUpdateHeading('Comunication');
        cy.get(entityCreateSaveButtonSelector).should('exist');
        cy.get(entityCreateCancelButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', comunicationPageUrlPattern);
      });

      it.skip('edit button click should load edit Comunication page and save', () => {
        cy.get(entityEditButtonSelector).first().click();
        cy.getEntityCreateUpdateHeading('Comunication');
        cy.get(entityCreateSaveButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', comunicationPageUrlPattern);
      });

      it('last delete button click should delete instance of Comunication', () => {
        cy.get(entityDeleteButtonSelector).last().click();
        cy.getEntityDeleteDialogHeading('comunication').should('exist');
        cy.get(entityConfirmDeleteButtonSelector).click();
        cy.wait('@deleteEntityRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(204);
        });
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', comunicationPageUrlPattern);

        comunication = undefined;
      });
    });
  });

  describe('new Comunication page', () => {
    beforeEach(() => {
      cy.visit(`${comunicationPageUrl}`);
      cy.get(entityCreateButtonSelector).click();
      cy.getEntityCreateUpdateHeading('Comunication');
    });

    it('should create an instance of Comunication', () => {
      cy.get(`[data-cy="cardData"]`).type('motorcar');
      cy.get(`[data-cy="cardData"]`).should('have.value', 'motorcar');

      cy.get(`[data-cy="cipher"]`).type('forenenst');
      cy.get(`[data-cy="cipher"]`).should('have.value', 'forenenst');

      cy.get(`[data-cy="date"]`).type('2025-02-24T23:53');
      cy.get(`[data-cy="date"]`).blur();
      cy.get(`[data-cy="date"]`).should('have.value', '2025-02-24T23:53');

      cy.get(entityCreateSaveButtonSelector).click();

      cy.wait('@postEntityRequest').then(({ response }) => {
        expect(response.statusCode).to.equal(201);
        comunication = response.body;
      });
      cy.wait('@entitiesRequest').then(({ response }) => {
        expect(response.statusCode).to.equal(200);
      });
      cy.url().should('match', comunicationPageUrlPattern);
    });
  });
});
