import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import { SerialComponent } from './list/serial.component';
import { SerialDetailComponent } from './detail/serial-detail.component';
import { SerialUpdateComponent } from './update/serial-update.component';
import SerialResolve from './route/serial-routing-resolve.service';

const serialRoute: Routes = [
  {
    path: '',
    component: SerialComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: SerialDetailComponent,
    resolve: {
      serial: SerialResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: SerialUpdateComponent,
    resolve: {
      serial: SerialResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: SerialUpdateComponent,
    resolve: {
      serial: SerialResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default serialRoute;
