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

describe('Serial e2e test', () => {
  const serialPageUrl = '/serial';
  const serialPageUrlPattern = new RegExp('/serial(\\?.*)?$');
  const username = Cypress.env('E2E_USERNAME') ?? 'user';
  const password = Cypress.env('E2E_PASSWORD') ?? 'user';
  const serialSample = {};

  let serial;

  beforeEach(() => {
    cy.login(username, password);
  });

  beforeEach(() => {
    cy.intercept('GET', '/api/serials+(?*|)').as('entitiesRequest');
    cy.intercept('POST', '/api/serials').as('postEntityRequest');
    cy.intercept('DELETE', '/api/serials/*').as('deleteEntityRequest');
  });

  afterEach(() => {
    if (serial) {
      cy.authenticatedRequest({
        method: 'DELETE',
        url: `/api/serials/${serial.id}`,
      }).then(() => {
        serial = undefined;
      });
    }
  });

  it('Serials menu should load Serials page', () => {
    cy.visit('/');
    cy.clickOnEntityMenuItem('serial');
    cy.wait('@entitiesRequest').then(({ response }) => {
      if (response.body.length === 0) {
        cy.get(entityTableSelector).should('not.exist');
      } else {
        cy.get(entityTableSelector).should('exist');
      }
    });
    cy.getEntityHeading('Serial').should('exist');
    cy.url().should('match', serialPageUrlPattern);
  });

  describe('Serial page', () => {
    describe('create button click', () => {
      beforeEach(() => {
        cy.visit(serialPageUrl);
        cy.wait('@entitiesRequest');
      });

      it('should load create Serial page', () => {
        cy.get(entityCreateButtonSelector).click();
        cy.url().should('match', new RegExp('/serial/new$'));
        cy.getEntityCreateUpdateHeading('Serial');
        cy.get(entityCreateSaveButtonSelector).should('exist');
        cy.get(entityCreateCancelButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', serialPageUrlPattern);
      });
    });

    describe('with existing value', () => {
      beforeEach(() => {
        cy.authenticatedRequest({
          method: 'POST',
          url: '/api/serials',
          body: serialSample,
        }).then(({ body }) => {
          serial = body;

          cy.intercept(
            {
              method: 'GET',
              url: '/api/serials+(?*|)',
              times: 1,
            },
            {
              statusCode: 200,
              headers: {
                link: '<http://localhost/api/serials?page=0&size=20>; rel="last",<http://localhost/api/serials?page=0&size=20>; rel="first"',
              },
              body: [serial],
            },
          ).as('entitiesRequestInternal');
        });

        cy.visit(serialPageUrl);

        cy.wait('@entitiesRequestInternal');
      });

      it('detail button click should load details Serial page', () => {
        cy.get(entityDetailsButtonSelector).first().click();
        cy.getEntityDetailsHeading('serial');
        cy.get(entityDetailsBackButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', serialPageUrlPattern);
      });

      it('edit button click should load edit Serial page and go back', () => {
        cy.get(entityEditButtonSelector).first().click();
        cy.getEntityCreateUpdateHeading('Serial');
        cy.get(entityCreateSaveButtonSelector).should('exist');
        cy.get(entityCreateCancelButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', serialPageUrlPattern);
      });

      it.skip('edit button click should load edit Serial page and save', () => {
        cy.get(entityEditButtonSelector).first().click();
        cy.getEntityCreateUpdateHeading('Serial');
        cy.get(entityCreateSaveButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', serialPageUrlPattern);
      });

      it('last delete button click should delete instance of Serial', () => {
        cy.get(entityDeleteButtonSelector).last().click();
        cy.getEntityDeleteDialogHeading('serial').should('exist');
        cy.get(entityConfirmDeleteButtonSelector).click();
        cy.wait('@deleteEntityRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(204);
        });
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', serialPageUrlPattern);

        serial = undefined;
      });
    });
  });

  describe('new Serial page', () => {
    beforeEach(() => {
      cy.visit(`${serialPageUrl}`);
      cy.get(entityCreateButtonSelector).click();
      cy.getEntityCreateUpdateHeading('Serial');
    });

    it('should create an instance of Serial', () => {
      cy.get(`[data-cy="serialDevice"]`).type('generously innocently');
      cy.get(`[data-cy="serialDevice"]`).should('have.value', 'generously innocently');

      cy.get(`[data-cy="activationDate"]`).type('2025-02-24T14:48');
      cy.get(`[data-cy="activationDate"]`).blur();
      cy.get(`[data-cy="activationDate"]`).should('have.value', '2025-02-24T14:48');

      cy.get(entityCreateSaveButtonSelector).click();

      cy.wait('@postEntityRequest').then(({ response }) => {
        expect(response.statusCode).to.equal(201);
        serial = response.body;
      });
      cy.wait('@entitiesRequest').then(({ response }) => {
        expect(response.statusCode).to.equal(200);
      });
      cy.url().should('match', serialPageUrlPattern);
    });
  });
});
