import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { map } from 'rxjs/operators';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IComunication, NewComunication } from '../comunication.model';

export type PartialUpdateComunication = Partial<IComunication> & Pick<IComunication, 'id'>;

type RestOf<T extends IComunication | NewComunication> = Omit<T, 'date'> & {
  date?: string | null;
};

export type RestComunication = RestOf<IComunication>;

export type NewRestComunication = RestOf<NewComunication>;

export type PartialUpdateRestComunication = RestOf<PartialUpdateComunication>;

export type EntityResponseType = HttpResponse<IComunication>;
export type EntityArrayResponseType = HttpResponse<IComunication[]>;

@Injectable({ providedIn: 'root' })
export class ComunicationService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/comunications');

  constructor(
    protected http: HttpClient,
    protected applicationConfigService: ApplicationConfigService,
  ) {}

  create(comunication: NewComunication): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(comunication);
    return this.http
      .post<RestComunication>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(comunication: IComunication): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(comunication);
    return this.http
      .put<RestComunication>(`${this.resourceUrl}/${this.getComunicationIdentifier(comunication)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(comunication: PartialUpdateComunication): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(comunication);
    return this.http
      .patch<RestComunication>(`${this.resourceUrl}/${this.getComunicationIdentifier(comunication)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestComunication>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestComunication[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getComunicationIdentifier(comunication: Pick<IComunication, 'id'>): number {
    return comunication.id;
  }

  compareComunication(o1: Pick<IComunication, 'id'> | null, o2: Pick<IComunication, 'id'> | null): boolean {
    return o1 && o2 ? this.getComunicationIdentifier(o1) === this.getComunicationIdentifier(o2) : o1 === o2;
  }

  addComunicationToCollectionIfMissing<Type extends Pick<IComunication, 'id'>>(
    comunicationCollection: Type[],
    ...comunicationsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const comunications: Type[] = comunicationsToCheck.filter(isPresent);
    if (comunications.length > 0) {
      const comunicationCollectionIdentifiers = comunicationCollection.map(
        comunicationItem => this.getComunicationIdentifier(comunicationItem)!,
      );
      const comunicationsToAdd = comunications.filter(comunicationItem => {
        const comunicationIdentifier = this.getComunicationIdentifier(comunicationItem);
        if (comunicationCollectionIdentifiers.includes(comunicationIdentifier)) {
          return false;
        }
        comunicationCollectionIdentifiers.push(comunicationIdentifier);
        return true;
      });
      return [...comunicationsToAdd, ...comunicationCollection];
    }
    return comunicationCollection;
  }

  protected convertDateFromClient<T extends IComunication | NewComunication | PartialUpdateComunication>(comunication: T): RestOf<T> {
    return {
      ...comunication,
      date: comunication.date?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restComunication: RestComunication): IComunication {
    return {
      ...restComunication,
      date: restComunication.date ? dayjs(restComunication.date) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestComunication>): HttpResponse<IComunication> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestComunication[]>): HttpResponse<IComunication[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
