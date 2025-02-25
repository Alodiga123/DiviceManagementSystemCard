import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { map } from 'rxjs/operators';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { ISerial, NewSerial } from '../serial.model';

export type PartialUpdateSerial = Partial<ISerial> & Pick<ISerial, 'id'>;

type RestOf<T extends ISerial | NewSerial> = Omit<T, 'activationDate'> & {
  activationDate?: string | null;
};

export type RestSerial = RestOf<ISerial>;

export type NewRestSerial = RestOf<NewSerial>;

export type PartialUpdateRestSerial = RestOf<PartialUpdateSerial>;

export type EntityResponseType = HttpResponse<ISerial>;
export type EntityArrayResponseType = HttpResponse<ISerial[]>;

@Injectable({ providedIn: 'root' })
export class SerialService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/serials');

  constructor(
    protected http: HttpClient,
    protected applicationConfigService: ApplicationConfigService,
  ) {}

  create(serial: NewSerial): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(serial);
    return this.http
      .post<RestSerial>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(serial: ISerial): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(serial);
    return this.http
      .put<RestSerial>(`${this.resourceUrl}/${this.getSerialIdentifier(serial)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(serial: PartialUpdateSerial): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(serial);
    return this.http
      .patch<RestSerial>(`${this.resourceUrl}/${this.getSerialIdentifier(serial)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestSerial>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestSerial[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getSerialIdentifier(serial: Pick<ISerial, 'id'>): number {
    return serial.id;
  }

  compareSerial(o1: Pick<ISerial, 'id'> | null, o2: Pick<ISerial, 'id'> | null): boolean {
    return o1 && o2 ? this.getSerialIdentifier(o1) === this.getSerialIdentifier(o2) : o1 === o2;
  }

  addSerialToCollectionIfMissing<Type extends Pick<ISerial, 'id'>>(
    serialCollection: Type[],
    ...serialsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const serials: Type[] = serialsToCheck.filter(isPresent);
    if (serials.length > 0) {
      const serialCollectionIdentifiers = serialCollection.map(serialItem => this.getSerialIdentifier(serialItem)!);
      const serialsToAdd = serials.filter(serialItem => {
        const serialIdentifier = this.getSerialIdentifier(serialItem);
        if (serialCollectionIdentifiers.includes(serialIdentifier)) {
          return false;
        }
        serialCollectionIdentifiers.push(serialIdentifier);
        return true;
      });
      return [...serialsToAdd, ...serialCollection];
    }
    return serialCollection;
  }

  protected convertDateFromClient<T extends ISerial | NewSerial | PartialUpdateSerial>(serial: T): RestOf<T> {
    return {
      ...serial,
      activationDate: serial.activationDate?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restSerial: RestSerial): ISerial {
    return {
      ...restSerial,
      activationDate: restSerial.activationDate ? dayjs(restSerial.activationDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestSerial>): HttpResponse<ISerial> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestSerial[]>): HttpResponse<ISerial[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
