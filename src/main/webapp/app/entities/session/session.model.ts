import dayjs from 'dayjs/esm';
import { ISerial } from 'app/entities/serial/serial.model';

export interface ISession {
  id: number;
  sesionUUID?: string | null;
  activeUUID?: dayjs.Dayjs | null;
  validUntil?: dayjs.Dayjs | null;
  serial?: Pick<ISerial, 'id' | 'serialDevice'> | null;
}

export type NewSession = Omit<ISession, 'id'> & { id: null };
