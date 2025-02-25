import { TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness, RouterTestingModule } from '@angular/router/testing';
import { of } from 'rxjs';

import { SerialDetailComponent } from './serial-detail.component';

describe('Serial Management Detail Component', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SerialDetailComponent, RouterTestingModule.withRoutes([], { bindToComponentInputs: true })],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              component: SerialDetailComponent,
              resolve: { serial: () => of({ id: 123 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(SerialDetailComponent, '')
      .compileComponents();
  });

  describe('OnInit', () => {
    it('Should load serial on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', SerialDetailComponent);

      // THEN
      expect(instance.serial).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});
