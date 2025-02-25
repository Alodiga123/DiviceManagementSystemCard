import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import { ISessionSettings, NewSessionSettings } from '../session-settings.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ISessionSettings for edit and NewSessionSettingsFormGroupInput for create.
 */
type SessionSettingsFormGroupInput = ISessionSettings | PartialWithRequiredKeyOf<NewSessionSettings>;

type SessionSettingsFormDefaults = Pick<NewSessionSettings, 'id'>;

type SessionSettingsFormGroupContent = {
  id: FormControl<ISessionSettings['id'] | NewSessionSettings['id']>;
  sessionTimelongHours: FormControl<ISessionSettings['sessionTimelongHours']>;
};

export type SessionSettingsFormGroup = FormGroup<SessionSettingsFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class SessionSettingsFormService {
  createSessionSettingsFormGroup(sessionSettings: SessionSettingsFormGroupInput = { id: null }): SessionSettingsFormGroup {
    const sessionSettingsRawValue = {
      ...this.getFormDefaults(),
      ...sessionSettings,
    };
    return new FormGroup<SessionSettingsFormGroupContent>({
      id: new FormControl(
        { value: sessionSettingsRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      sessionTimelongHours: new FormControl(sessionSettingsRawValue.sessionTimelongHours),
    });
  }

  getSessionSettings(form: SessionSettingsFormGroup): ISessionSettings | NewSessionSettings {
    return form.getRawValue() as ISessionSettings | NewSessionSettings;
  }

  resetForm(form: SessionSettingsFormGroup, sessionSettings: SessionSettingsFormGroupInput): void {
    const sessionSettingsRawValue = { ...this.getFormDefaults(), ...sessionSettings };
    form.reset(
      {
        ...sessionSettingsRawValue,
        id: { value: sessionSettingsRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): SessionSettingsFormDefaults {
    return {
      id: null,
    };
  }
}
