import dayjs from 'dayjs/esm';

import { ISerial, NewSerial } from './serial.model';

export const sampleWithRequiredData: ISerial = {
  id: 22743,
};

export const sampleWithPartialData: ISerial = {
  id: 4449,
  serialDevice: 'who combust',
  activationDate: dayjs('2025-02-25T00:30'),
};

export const sampleWithFullData: ISerial = {
  id: 18342,
  serialDevice: 'lest',
  activationDate: dayjs('2025-02-24T22:48'),
};

export const sampleWithNewData: NewSerial = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
