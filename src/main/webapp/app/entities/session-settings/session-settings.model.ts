export interface ISessionSettings {
  id: number;
  sessionTimelongHours?: number | null;
}

export type NewSessionSettings = Omit<ISessionSettings, 'id'> & { id: null };
