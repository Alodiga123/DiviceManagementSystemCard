import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { of, EMPTY, Observable } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IComunication } from '../comunication.model';
import { ComunicationService } from '../service/comunication.service';

export const comunicationResolve = (route: ActivatedRouteSnapshot): Observable<null | IComunication> => {
  const id = route.params['id'];
  if (id) {
    return inject(ComunicationService)
      .find(id)
      .pipe(
        mergeMap((comunication: HttpResponse<IComunication>) => {
          if (comunication.body) {
            return of(comunication.body);
          } else {
            inject(Router).navigate(['404']);
            return EMPTY;
          }
        }),
      );
  }
  return of(null);
};

export default comunicationResolve;
