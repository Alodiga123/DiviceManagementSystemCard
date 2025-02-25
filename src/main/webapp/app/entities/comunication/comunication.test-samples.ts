import dayjs from 'dayjs/esm';

import { IComunication, NewComunication } from './comunication.model';

export const sampleWithRequiredData: IComunication = {
  id: 11144,
};

export const sampleWithPartialData: IComunication = {
  id: 5310,
  cipher: 'deed youthfully',
  date: dayjs('2025-02-25T00:31'),
};

export const sampleWithFullData: IComunication = {
  id: 19918,
  cardData: 'silver about petitioner',
  cipher: 'whirlwind sweltering ew',
  date: dayjs('2025-02-25T00:34'),
};

export const sampleWithNewData: NewComunication = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
