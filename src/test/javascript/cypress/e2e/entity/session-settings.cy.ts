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

describe('SessionSettings e2e test', () => {
  const sessionSettingsPageUrl = '/session-settings';
  const sessionSettingsPageUrlPattern = new RegExp('/session-settings(\\?.*)?$');
  const username = Cypress.env('E2E_USERNAME') ?? 'user';
  const password = Cypress.env('E2E_PASSWORD') ?? 'user';
  const sessionSettingsSample = {};

  let sessionSettings;

  beforeEach(() => {
    cy.login(username, password);
  });

  beforeEach(() => {
    cy.intercept('GET', '/api/session-settings+(?*|)').as('entitiesRequest');
    cy.intercept('POST', '/api/session-settings').as('postEntityRequest');
    cy.intercept('DELETE', '/api/session-settings/*').as('deleteEntityRequest');
  });

  afterEach(() => {
    if (sessionSettings) {
      cy.authenticatedRequest({
        method: 'DELETE',
        url: `/api/session-settings/${sessionSettings.id}`,
      }).then(() => {
        sessionSettings = undefined;
      });
    }
  });

  it('SessionSettings menu should load SessionSettings page', () => {
    cy.visit('/');
    cy.clickOnEntityMenuItem('session-settings');
    cy.wait('@entitiesRequest').then(({ response }) => {
      if (response.body.length === 0) {
        cy.get(entityTableSelector).should('not.exist');
      } else {
        cy.get(entityTableSelector).should('exist');
      }
    });
    cy.getEntityHeading('SessionSettings').should('exist');
    cy.url().should('match', sessionSettingsPageUrlPattern);
  });

  describe('SessionSettings page', () => {
    describe('create button click', () => {
      beforeEach(() => {
        cy.visit(sessionSettingsPageUrl);
        cy.wait('@entitiesRequest');
      });

      it('should load create SessionSettings page', () => {
        cy.get(entityCreateButtonSelector).click();
        cy.url().should('match', new RegExp('/session-settings/new$'));
        cy.getEntityCreateUpdateHeading('SessionSettings');
        cy.get(entityCreateSaveButtonSelector).should('exist');
        cy.get(entityCreateCancelButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', sessionSettingsPageUrlPattern);
      });
    });

    describe('with existing value', () => {
      beforeEach(() => {
        cy.authenticatedRequest({
          method: 'POST',
          url: '/api/session-settings',
          body: sessionSettingsSample,
        }).then(({ body }) => {
          sessionSettings = body;

          cy.intercept(
            {
              method: 'GET',
              url: '/api/session-settings+(?*|)',
              times: 1,
            },
            {
              statusCode: 200,
              headers: {
                link: '<http://localhost/api/session-settings?page=0&size=20>; rel="last",<http://localhost/api/session-settings?page=0&size=20>; rel="first"',
              },
              body: [sessionSettings],
            },
          ).as('entitiesRequestInternal');
        });

        cy.visit(sessionSettingsPageUrl);

        cy.wait('@entitiesRequestInternal');
      });

      it('detail button click should load details SessionSettings page', () => {
        cy.get(entityDetailsButtonSelector).first().click();
        cy.getEntityDetailsHeading('sessionSettings');
        cy.get(entityDetailsBackButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', sessionSettingsPageUrlPattern);
      });

      it('edit button click should load edit SessionSettings page and go back', () => {
        cy.get(entityEditButtonSelector).first().click();
        cy.getEntityCreateUpdateHeading('SessionSettings');
        cy.get(entityCreateSaveButtonSelector).should('exist');
        cy.get(entityCreateCancelButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', sessionSettingsPageUrlPattern);
      });

      it.skip('edit button click should load edit SessionSettings page and save', () => {
        cy.get(entityEditButtonSelector).first().click();
        cy.getEntityCreateUpdateHeading('SessionSettings');
        cy.get(entityCreateSaveButtonSelector).click();
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', sessionSettingsPageUrlPattern);
      });

      it('last delete button click should delete instance of SessionSettings', () => {
        cy.get(entityDeleteButtonSelector).last().click();
        cy.getEntityDeleteDialogHeading('sessionSettings').should('exist');
        cy.get(entityConfirmDeleteButtonSelector).click();
        cy.wait('@deleteEntityRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(204);
        });
        cy.wait('@entitiesRequest').then(({ response }) => {
          expect(response.statusCode).to.equal(200);
        });
        cy.url().should('match', sessionSettingsPageUrlPattern);

        sessionSettings = undefined;
      });
    });
  });

  describe('new SessionSettings page', () => {
    beforeEach(() => {
      cy.visit(`${sessionSettingsPageUrl}`);
      cy.get(entityCreateButtonSelector).click();
      cy.getEntityCreateUpdateHeading('SessionSettings');
    });

    it('should create an instance of SessionSettings', () => {
      cy.get(`[data-cy="sessionTimelongHours"]`).type('15699');
      cy.get(`[data-cy="sessionTimelongHours"]`).should('have.value', '15699');

      cy.get(entityCreateSaveButtonSelector).click();

      cy.wait('@postEntityRequest').then(({ response }) => {
        expect(response.statusCode).to.equal(201);
        sessionSettings = response.body;
      });
      cy.wait('@entitiesRequest').then(({ response }) => {
        expect(response.statusCode).to.equal(200);
      });
      cy.url().should('match', sessionSettingsPageUrlPattern);
    });
  });
});
