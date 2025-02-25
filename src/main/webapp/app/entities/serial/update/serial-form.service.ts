import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { ISerial, NewSerial } from '../serial.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ISerial for edit and NewSerialFormGroupInput for create.
 */
type SerialFormGroupInput = ISerial | PartialWithRequiredKeyOf<NewSerial>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends ISerial | NewSerial> = Omit<T, 'activationDate'> & {
  activationDate?: string | null;
};

type SerialFormRawValue = FormValueOf<ISerial>;

type NewSerialFormRawValue = FormValueOf<NewSerial>;

type SerialFormDefaults = Pick<NewSerial, 'id' | 'activationDate'>;

type SerialFormGroupContent = {
  id: FormControl<SerialFormRawValue['id'] | NewSerial['id']>;
  serialDevice: FormControl<SerialFormRawValue['serialDevice']>;
  activationDate: FormControl<SerialFormRawValue['activationDate']>;
};

export type SerialFormGroup = FormGroup<SerialFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class SerialFormService {
  createSerialFormGroup(serial: SerialFormGroupInput = { id: null }): SerialFormGroup {
    const serialRawValue = this.convertSerialToSerialRawValue({
      ...this.getFormDefaults(),
      ...serial,
    });
    return new FormGroup<SerialFormGroupContent>({
      id: new FormControl(
        { value: serialRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      serialDevice: new FormControl(serialRawValue.serialDevice),
      activationDate: new FormControl(serialRawValue.activationDate),
    });
  }

  getSerial(form: SerialFormGroup): ISerial | NewSerial {
    return this.convertSerialRawValueToSerial(form.getRawValue() as SerialFormRawValue | NewSerialFormRawValue);
  }

  resetForm(form: SerialFormGroup, serial: SerialFormGroupInput): void {
    const serialRawValue = this.convertSerialToSerialRawValue({ ...this.getFormDefaults(), ...serial });
    form.reset(
      {
        ...serialRawValue,
        id: { value: serialRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): SerialFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      activationDate: currentTime,
    };
  }

  private convertSerialRawValueToSerial(rawSerial: SerialFormRawValue | NewSerialFormRawValue): ISerial | NewSerial {
    return {
      ...rawSerial,
      activationDate: dayjs(rawSerial.activationDate, DATE_TIME_FORMAT),
    };
  }

  private convertSerialToSerialRawValue(
    serial: ISerial | (Partial<NewSerial> & SerialFormDefaults),
  ): SerialFormRawValue | PartialWithRequiredKeyOf<NewSerialFormRawValue> {
    return {
      ...serial,
      activationDate: serial.activationDate ? serial.activationDate.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
