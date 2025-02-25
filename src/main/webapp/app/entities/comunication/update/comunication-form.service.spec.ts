import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../comunication.test-samples';

import { ComunicationFormService } from './comunication-form.service';

describe('Comunication Form Service', () => {
  let service: ComunicationFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ComunicationFormService);
  });

  describe('Service methods', () => {
    describe('createComunicationFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createComunicationFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            cardData: expect.any(Object),
            cipher: expect.any(Object),
            date: expect.any(Object),
            serial: expect.any(Object),
            session: expect.any(Object),
          }),
        );
      });

      it('passing IComunication should create a new form with FormGroup', () => {
        const formGroup = service.createComunicationFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            cardData: expect.any(Object),
            cipher: expect.any(Object),
            date: expect.any(Object),
            serial: expect.any(Object),
            session: expect.any(Object),
          }),
        );
      });
    });

    describe('getComunication', () => {
      it('should return NewComunication for default Comunication initial value', () => {
        const formGroup = service.createComunicationFormGroup(sampleWithNewData);

        const comunication = service.getComunication(formGroup) as any;

        expect(comunication).toMatchObject(sampleWithNewData);
      });

      it('should return NewComunication for empty Comunication initial value', () => {
        const formGroup = service.createComunicationFormGroup();

        const comunication = service.getComunication(formGroup) as any;

        expect(comunication).toMatchObject({});
      });

      it('should return IComunication', () => {
        const formGroup = service.createComunicationFormGroup(sampleWithRequiredData);

        const comunication = service.getComunication(formGroup) as any;

        expect(comunication).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IComunication should not enable id FormControl', () => {
        const formGroup = service.createComunicationFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewComunication should disable id FormControl', () => {
        const formGroup = service.createComunicationFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
