import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { ISessionSettings, NewSessionSettings } from '../session-settings.model';

export type PartialUpdateSessionSettings = Partial<ISessionSettings> & Pick<ISessionSettings, 'id'>;

export type EntityResponseType = HttpResponse<ISessionSettings>;
export type EntityArrayResponseType = HttpResponse<ISessionSettings[]>;

@Injectable({ providedIn: 'root' })
export class SessionSettingsService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/session-settings');

  constructor(
    protected http: HttpClient,
    protected applicationConfigService: ApplicationConfigService,
  ) {}

  create(sessionSettings: NewSessionSettings): Observable<EntityResponseType> {
    return this.http.post<ISessionSettings>(this.resourceUrl, sessionSettings, { observe: 'response' });
  }

  update(sessionSettings: ISessionSettings): Observable<EntityResponseType> {
    return this.http.put<ISessionSettings>(`${this.resourceUrl}/${this.getSessionSettingsIdentifier(sessionSettings)}`, sessionSettings, {
      observe: 'response',
    });
  }

  partialUpdate(sessionSettings: PartialUpdateSessionSettings): Observable<EntityResponseType> {
    return this.http.patch<ISessionSettings>(`${this.resourceUrl}/${this.getSessionSettingsIdentifier(sessionSettings)}`, sessionSettings, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<ISessionSettings>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<ISessionSettings[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getSessionSettingsIdentifier(sessionSettings: Pick<ISessionSettings, 'id'>): number {
    return sessionSettings.id;
  }

  compareSessionSettings(o1: Pick<ISessionSettings, 'id'> | null, o2: Pick<ISessionSettings, 'id'> | null): boolean {
    return o1 && o2 ? this.getSessionSettingsIdentifier(o1) === this.getSessionSettingsIdentifier(o2) : o1 === o2;
  }

  addSessionSettingsToCollectionIfMissing<Type extends Pick<ISessionSettings, 'id'>>(
    sessionSettingsCollection: Type[],
    ...sessionSettingsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const sessionSettings: Type[] = sessionSettingsToCheck.filter(isPresent);
    if (sessionSettings.length > 0) {
      const sessionSettingsCollectionIdentifiers = sessionSettingsCollection.map(
        sessionSettingsItem => this.getSessionSettingsIdentifier(sessionSettingsItem)!,
      );
      const sessionSettingsToAdd = sessionSettings.filter(sessionSettingsItem => {
        const sessionSettingsIdentifier = this.getSessionSettingsIdentifier(sessionSettingsItem);
        if (sessionSettingsCollectionIdentifiers.includes(sessionSettingsIdentifier)) {
          return false;
        }
        sessionSettingsCollectionIdentifiers.push(sessionSettingsIdentifier);
        return true;
      });
      return [...sessionSettingsToAdd, ...sessionSettingsCollection];
    }
    return sessionSettingsCollection;
  }
}
