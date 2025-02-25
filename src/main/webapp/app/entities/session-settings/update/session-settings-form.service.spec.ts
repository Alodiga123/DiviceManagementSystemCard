import { TestBed } from '@angular/core/testing';

import { sampleWithRequiredData, sampleWithNewData } from '../session-settings.test-samples';

import { SessionSettingsFormService } from './session-settings-form.service';

describe('SessionSettings Form Service', () => {
  let service: SessionSettingsFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(SessionSettingsFormService);
  });

  describe('Service methods', () => {
    describe('createSessionSettingsFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createSessionSettingsFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            sessionTimelongHours: expect.any(Object),
          }),
        );
      });

      it('passing ISessionSettings should create a new form with FormGroup', () => {
        const formGroup = service.createSessionSettingsFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            sessionTimelongHours: expect.any(Object),
          }),
        );
      });
    });

    describe('getSessionSettings', () => {
      it('should return NewSessionSettings for default SessionSettings initial value', () => {
        const formGroup = service.createSessionSettingsFormGroup(sampleWithNewData);

        const sessionSettings = service.getSessionSettings(formGroup) as any;

        expect(sessionSettings).toMatchObject(sampleWithNewData);
      });

      it('should return NewSessionSettings for empty SessionSettings initial value', () => {
        const formGroup = service.createSessionSettingsFormGroup();

        const sessionSettings = service.getSessionSettings(formGroup) as any;

        expect(sessionSettings).toMatchObject({});
      });

      it('should return ISessionSettings', () => {
        const formGroup = service.createSessionSettingsFormGroup(sampleWithRequiredData);

        const sessionSettings = service.getSessionSettings(formGroup) as any;

        expect(sessionSettings).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ISessionSettings should not enable id FormControl', () => {
        const formGroup = service.createSessionSettingsFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewSessionSettings should disable id FormControl', () => {
        const formGroup = service.createSessionSettingsFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
