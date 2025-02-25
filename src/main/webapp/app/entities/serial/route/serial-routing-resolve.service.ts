import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { of, EMPTY, Observable } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { ISerial } from '../serial.model';
import { SerialService } from '../service/serial.service';

export const serialResolve = (route: ActivatedRouteSnapshot): Observable<null | ISerial> => {
  const id = route.params['id'];
  if (id) {
    return inject(SerialService)
      .find(id)
      .pipe(
        mergeMap((serial: HttpResponse<ISerial>) => {
          if (serial.body) {
            return of(serial.body);
          } else {
            inject(Router).navigate(['404']);
            return EMPTY;
          }
        }),
      );
  }
  return of(null);
};

export default serialResolve;
