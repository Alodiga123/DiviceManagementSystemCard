import { ISessionSettings, NewSessionSettings } from './session-settings.model';

export const sampleWithRequiredData: ISessionSettings = {
  id: 23207,
};

export const sampleWithPartialData: ISessionSettings = {
  id: 30119,
};

export const sampleWithFullData: ISessionSettings = {
  id: 3046,
  sessionTimelongHours: 29628,
};

export const sampleWithNewData: NewSessionSettings = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
