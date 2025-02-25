import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { of, EMPTY, Observable } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { ISessionSettings } from '../session-settings.model';
import { SessionSettingsService } from '../service/session-settings.service';

export const sessionSettingsResolve = (route: ActivatedRouteSnapshot): Observable<null | ISessionSettings> => {
  const id = route.params['id'];
  if (id) {
    return inject(SessionSettingsService)
      .find(id)
      .pipe(
        mergeMap((sessionSettings: HttpResponse<ISessionSettings>) => {
          if (sessionSettings.body) {
            return of(sessionSettings.body);
          } else {
            inject(Router).navigate(['404']);
            return EMPTY;
          }
        }),
      );
  }
  return of(null);
};

export default sessionSettingsResolve;
