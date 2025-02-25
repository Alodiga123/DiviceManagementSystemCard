import { Injectable } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IComunication, NewComunication } from '../comunication.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IComunication for edit and NewComunicationFormGroupInput for create.
 */
type ComunicationFormGroupInput = IComunication | PartialWithRequiredKeyOf<NewComunication>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IComunication | NewComunication> = Omit<T, 'date'> & {
  date?: string | null;
};

type ComunicationFormRawValue = FormValueOf<IComunication>;

type NewComunicationFormRawValue = FormValueOf<NewComunication>;

type ComunicationFormDefaults = Pick<NewComunication, 'id' | 'date'>;

type ComunicationFormGroupContent = {
  id: FormControl<ComunicationFormRawValue['id'] | NewComunication['id']>;
  cardData: FormControl<ComunicationFormRawValue['cardData']>;
  cipher: FormControl<ComunicationFormRawValue['cipher']>;
  date: FormControl<ComunicationFormRawValue['date']>;
  serial: FormControl<ComunicationFormRawValue['serial']>;
  session: FormControl<ComunicationFormRawValue['session']>;
};

export type ComunicationFormGroup = FormGroup<ComunicationFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ComunicationFormService {
  createComunicationFormGroup(comunication: ComunicationFormGroupInput = { id: null }): ComunicationFormGroup {
    const comunicationRawValue = this.convertComunicationToComunicationRawValue({
      ...this.getFormDefaults(),
      ...comunication,
    });
    return new FormGroup<ComunicationFormGroupContent>({
      id: new FormControl(
        { value: comunicationRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      cardData: new FormControl(comunicationRawValue.cardData),
      cipher: new FormControl(comunicationRawValue.cipher),
      date: new FormControl(comunicationRawValue.date),
      serial: new FormControl(comunicationRawValue.serial),
      session: new FormControl(comunicationRawValue.session),
    });
  }

  getComunication(form: ComunicationFormGroup): IComunication | NewComunication {
    return this.convertComunicationRawValueToComunication(form.getRawValue() as ComunicationFormRawValue | NewComunicationFormRawValue);
  }

  resetForm(form: ComunicationFormGroup, comunication: ComunicationFormGroupInput): void {
    const comunicationRawValue = this.convertComunicationToComunicationRawValue({ ...this.getFormDefaults(), ...comunication });
    form.reset(
      {
        ...comunicationRawValue,
        id: { value: comunicationRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ComunicationFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      date: currentTime,
    };
  }

  private convertComunicationRawValueToComunication(
    rawComunication: ComunicationFormRawValue | NewComunicationFormRawValue,
  ): IComunication | NewComunication {
    return {
      ...rawComunication,
      date: dayjs(rawComunication.date, DATE_TIME_FORMAT),
    };
  }

  private convertComunicationToComunicationRawValue(
    comunication: IComunication | (Partial<NewComunication> & ComunicationFormDefaults),
  ): ComunicationFormRawValue | PartialWithRequiredKeyOf<NewComunicationFormRawValue> {
    return {
      ...comunication,
      date: comunication.date ? comunication.date.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
