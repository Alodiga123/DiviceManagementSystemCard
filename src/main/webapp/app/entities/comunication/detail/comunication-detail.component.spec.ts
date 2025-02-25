import { TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness, RouterTestingModule } from '@angular/router/testing';
import { of } from 'rxjs';

import { ComunicationDetailComponent } from './comunication-detail.component';

describe('Comunication Management Detail Component', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ComunicationDetailComponent, RouterTestingModule.withRoutes([], { bindToComponentInputs: true })],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              component: ComunicationDetailComponent,
              resolve: { comunication: () => of({ id: 123 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(ComunicationDetailComponent, '')
      .compileComponents();
  });

  describe('OnInit', () => {
    it('Should load comunication on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', ComunicationDetailComponent);

      // THEN
      expect(instance.comunication).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});
