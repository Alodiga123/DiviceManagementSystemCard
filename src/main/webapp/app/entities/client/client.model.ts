export interface IClient {
  id: number;
  nameClient?: string | null;
  devicesAsociated?: number | null;
}

export type NewClient = Omit<IClient, 'id'> & { id: null };
