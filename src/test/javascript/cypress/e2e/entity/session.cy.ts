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

describe('Session e2e test', () => {
  const sessionPageUrl = '/session';
  const sessionPageUrlPattern = new RegExp('/session(\\?.*)?$');
  const username = Cypress.env('E2E_USERNAME') ?? 'user';
  const password = Cypress.env('E2E_PASSWORD') ?? 'user';
  const sessionSample = {};

  let session;

  beforeEach(() => {
    cy.login(username, password);
  });

  beforeEach(() => {
    cy.intercept('GET', '/api/sessions+(?*|)').as('entitiesRequest');
    cy.intercept('POST', '/api/sessions').as('postEntityRequest');
    cy.intercept('DELETE', '/api/sessions/*').as('deleteEntityRequest');
  });

  afterEach(() => {
    if (session) {
      cy.authenticatedRequest({
        method: 'DELETE',
        url: `/api/sessions/${session.id}`,
      }).then(() => {
        session = undefined;
      });
    }
  });

  it('Sessions menu should load Sessions page', () => {
    cy.visit('/');
    cy.clickOnEntityMenuItem('session');
    cy.wait('@entitiesRequest').then(({ response }) => {
      if (response.body.length === 0) {
        cy.get(entityTableSelector).should('not.exist');
      } else {
        cy.get(entityTableSelector).should('exist');
      }
    });
    cy.getEntityHeading('Session').should('exist');
    cy.url().should('match', sessionPageUrlPattern);
  });

  describe('Session page', () => {
    describe('create button click', () => {
      beforeEach(() => {
        cy.visit(sessionPageUrl);
        cy.wait('@entitiesRequest');
      });

      it('should load create Session page', () => {
        cy.get(entityCreateButtonSelector).click();
        cy.url().should('match', new RegExp('/session/new$'));
        cy.getEntityCreateUpdateHeading('Session');
        cy.get(entityCreateSaveButtonSelector).should('exist');
        cy.get(entityCreateCancelButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', sessionPageUrlPattern);
      });
    });

    describe('with existing value', () => {
      beforeEach(() => {
        cy.authenticatedRequest({
          method: 'POST',
          url: '/api/sessions',
          body: sessionSample,
        }).then(({ body }) => {
          session = body;

          cy.intercept(
            {
              method: 'GET',
              url: '/api/sessions+(?*|)',
              times: 1,
            },
            {
              statusCode: 200,
              headers: {
                link: '<http://localhost/api/sessions?page=0&size=20>; rel="last",<http://localhost/api/sessions?page=0&size=20>; rel="first"',
              },
              body: [session],
            },
          ).as('entitiesRequestInternal');
        });

        cy.visit(sessionPageUrl);

        cy.wait('@entitiesRequestInternal');
      });

      it('detail button click should load details Session page', () => {
        cy.get(entityDetailsButtonSelector).first().click();
        cy.getEntityDetailsHeading('session');
        cy.get(entityDetailsBackButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', sessionPageUrlPattern);
      });

      it('edit button click should load edit Session page and go back', () => {
        cy.get(entityEditButtonSelector).first().click();
        cy.getEntityCreateUpdateHeading('Session');
        cy.get(entityCreateSaveButtonSelector).should('exist');
        cy.get(entityCreateCancelButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', sessionPageUrlPattern);
      });

      it.skip('edit button click should load edit Session page and save', () => {
        cy.get(entityEditButtonSelector).first().click();
        cy.getEntityCreateUpdateHeading('Session');
        cy.get(entityCreateSaveButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', sessionPageUrlPattern);
      });

      it('last delete button click should delete instance of Session', () => {
        cy.get(entityDeleteButtonSelector).last().click();
        cy.getEntityDeleteDialogHeading('session').should('exist');
        cy.get(entityConfirmDeleteButtonSelector).click();
        cy.wait('@deleteEntityRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(204);
        });
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', sessionPageUrlPattern);

        session = undefined;
      });
    });
  });

  describe('new Session page', () => {
    beforeEach(() => {
      cy.visit(`${sessionPageUrl}`);
      cy.get(entityCreateButtonSelector).click();
      cy.getEntityCreateUpdateHeading('Session');
    });

    it('should create an instance of Session', () => {
      cy.get(`[data-cy="sesionUUID"]`).type('ddf1b86e-28e4-4a70-8f60-210cc1f295a1');
      cy.get(`[data-cy="sesionUUID"]`).invoke('val').should('match', new RegExp('ddf1b86e-28e4-4a70-8f60-210cc1f295a1'));

      cy.get(`[data-cy="activeUUID"]`).type('2025-02-25T10:59');
      cy.get(`[data-cy="activeUUID"]`).blur();
      cy.get(`[data-cy="activeUUID"]`).should('have.value', '2025-02-25T10:59');

      cy.get(`[data-cy="validUntil"]`).type('2025-02-24T20:37');
      cy.get(`[data-cy="validUntil"]`).blur();
      cy.get(`[data-cy="validUntil"]`).should('have.value', '2025-02-24T20:37');

      cy.get(entityCreateSaveButtonSelector).click();

      cy.wait('@postEntityRequest').then(({ response }) => {
        expect(response.statusCode).to.equal(201);
        session = response.body;
      });
      cy.wait('@entitiesRequest').then(({ response }) => {
        expect(response.statusCode).to.equal(200);
      });
      cy.url().should('match', sessionPageUrlPattern);
    });
  });
});
