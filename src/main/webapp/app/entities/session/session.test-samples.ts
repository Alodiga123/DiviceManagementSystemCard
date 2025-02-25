import dayjs from 'dayjs/esm';

import { ISession, NewSession } from './session.model';

export const sampleWithRequiredData: ISession = {
  id: 17036,
};

export const sampleWithPartialData: ISession = {
  id: 13040,
  sesionUUID: '78bd4486-f476-482d-8a5e-fb418d848db3',
  activeUUID: dayjs('2025-02-25T09:57'),
};

export const sampleWithFullData: ISession = {
  id: 11460,
  sesionUUID: '54c48cde-d218-4238-92ef-9268f4084ff2',
  activeUUID: dayjs('2025-02-24T14:45'),
  validUntil: dayjs('2025-02-25T11:00'),
};

export const sampleWithNewData: NewSession = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
