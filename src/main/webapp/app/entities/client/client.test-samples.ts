import { IClient, NewClient } from './client.model';

export const sampleWithRequiredData: IClient = {
  id: 6870,
};

export const sampleWithPartialData: IClient = {
  id: 4546,
  nameClient: 'rapid',
  devicesAsociated: 26276,
};

export const sampleWithFullData: IClient = {
  id: 26575,
  nameClient: 'duh ouch when',
  devicesAsociated: 18535,
};

export const sampleWithNewData: NewClient = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
