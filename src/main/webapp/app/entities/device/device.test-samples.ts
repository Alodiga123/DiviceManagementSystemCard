import { IDevice, NewDevice } from './device.model';

export const sampleWithRequiredData: IDevice = {
  id: 18493,
};

export const sampleWithPartialData: IDevice = {
  id: 5022,
  lastComunication: 'whip timely',
  deviceHealth: 'ACTIVE',
};

export const sampleWithFullData: IDevice = {
  id: 29071,
  lastComunication: 'but smoggy',
  lastIpUsed: 'including',
  firstStartInDay: 'against',
  lastStartInDay: 'from remarkable blah',
  deviceHealth: 'DANGER',
};

export const sampleWithNewData: NewDevice = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
