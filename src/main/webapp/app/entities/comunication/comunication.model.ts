import dayjs from 'dayjs/esm';
import { ISerial } from 'app/entities/serial/serial.model';
import { ISession } from 'app/entities/session/session.model';

export interface IComunication {
  id: number;
  cardData?: string | null;
  cipher?: string | null;
  date?: dayjs.Dayjs | null;
  serial?: Pick<ISerial, 'id' | 'serialDevice'> | null;
  session?: Pick<ISession, 'id' | 'sesionUUID'> | null;
}

export type NewComunication = Omit<IComunication, 'id'> & { id: null };
