import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import { SessionSettingsComponent } from './list/session-settings.component';
import { SessionSettingsDetailComponent } from './detail/session-settings-detail.component';
import { SessionSettingsUpdateComponent } from './update/session-settings-update.component';
import SessionSettingsResolve from './route/session-settings-routing-resolve.service';

const sessionSettingsRoute: Routes = [
  {
    path: '',
    component: SessionSettingsComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: SessionSettingsDetailComponent,
    resolve: {
      sessionSettings: SessionSettingsResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: SessionSettingsUpdateComponent,
    resolve: {
      sessionSettings: SessionSettingsResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: SessionSettingsUpdateComponent,
    resolve: {
      sessionSettings: SessionSettingsResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default sessionSettingsRoute;
