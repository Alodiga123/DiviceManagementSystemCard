import { TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness, RouterTestingModule } from '@angular/router/testing';
import { of } from 'rxjs';

import { SessionSettingsDetailComponent } from './session-settings-detail.component';

describe('SessionSettings Management Detail Component', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SessionSettingsDetailComponent, RouterTestingModule.withRoutes([], { bindToComponentInputs: true })],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              component: SessionSettingsDetailComponent,
              resolve: { sessionSettings: () => of({ id: 123 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(SessionSettingsDetailComponent, '')
      .compileComponents();
  });

  describe('OnInit', () => {
    it('Should load sessionSettings on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', SessionSettingsDetailComponent);

      // THEN
      expect(instance.sessionSettings).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});
