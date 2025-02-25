import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import { ComunicationComponent } from './list/comunication.component';
import { ComunicationDetailComponent } from './detail/comunication-detail.component';
import { ComunicationUpdateComponent } from './update/comunication-update.component';
import ComunicationResolve from './route/comunication-routing-resolve.service';

const comunicationRoute: Routes = [
  {
    path: '',
    component: ComunicationComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: ComunicationDetailComponent,
    resolve: {
      comunication: ComunicationResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: ComunicationUpdateComponent,
    resolve: {
      comunication: ComunicationResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: ComunicationUpdateComponent,
    resolve: {
      comunication: ComunicationResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default comunicationRoute;
