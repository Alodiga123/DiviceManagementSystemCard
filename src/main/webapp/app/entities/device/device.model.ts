import { IClient } from 'app/entities/client/client.model';
import { ISerial } from 'app/entities/serial/serial.model';
import { HealthDevice } from 'app/entities/enumerations/health-device.model';

export interface IDevice {
  id: number;
  lastComunication?: string | null;
  lastIpUsed?: string | null;
  firstStartInDay?: string | null;
  lastStartInDay?: string | null;
  deviceHealth?: keyof typeof HealthDevice | null;
  client?: Pick<IClient, 'id' | 'nameClient'> | null;
  serial?: Pick<ISerial, 'id' | 'serialDevice'> | null;
}

export type NewDevice = Omit<IDevice, 'id'> & { id: null };
