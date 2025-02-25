import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../serial.test-samples';

import { SerialFormService } from './serial-form.service';

describe('Serial Form Service', () => {
  let service: SerialFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(SerialFormService);
  });

  describe('Service methods', () => {
    describe('createSerialFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createSerialFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            serialDevice: expect.any(Object),
            activationDate: expect.any(Object),
          }),
        );
      });

      it('passing ISerial should create a new form with FormGroup', () => {
        const formGroup = service.createSerialFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            serialDevice: expect.any(Object),
            activationDate: expect.any(Object),
          }),
        );
      });
    });

    describe('getSerial', () => {
      it('should return NewSerial for default Serial initial value', () => {
        const formGroup = service.createSerialFormGroup(sampleWithNewData);

        const serial = service.getSerial(formGroup) as any;

        expect(serial).toMatchObject(sampleWithNewData);
      });

      it('should return NewSerial for empty Serial initial value', () => {
        const formGroup = service.createSerialFormGroup();

        const serial = service.getSerial(formGroup) as any;

        expect(serial).toMatchObject({});
      });

      it('should return ISerial', () => {
        const formGroup = service.createSerialFormGroup(sampleWithRequiredData);

        const serial = service.getSerial(formGroup) as any;

        expect(serial).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ISerial should not enable id FormControl', () => {
        const formGroup = service.createSerialFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewSerial should disable id FormControl', () => {
        const formGroup = service.createSerialFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
