import dayjs from 'dayjs/esm';

export interface ISerial {
  id: number;
  serialDevice?: string | null;
  activationDate?: dayjs.Dayjs | null;
}

export type NewSerial = Omit<ISerial, 'id'> & { id: null };
