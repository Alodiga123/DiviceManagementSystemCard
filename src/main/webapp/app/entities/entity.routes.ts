import { Routes } from '@angular/router';

const routes: Routes = [
  {
    path: 'serial',
    data: { pageTitle: 'rfidScannerApp.serial.home.title' },
    loadChildren: () => import('./serial/serial.routes'),
  },
  {
    path: 'client',
    data: { pageTitle: 'rfidScannerApp.client.home.title' },
    loadChildren: () => import('./client/client.routes'),
  },
  {
    path: 'device',
    data: { pageTitle: 'rfidScannerApp.device.home.title' },
    loadChildren: () => import('./device/device.routes'),
  },
  {
    path: 'comunication',
    data: { pageTitle: 'rfidScannerApp.comunication.home.title' },
    loadChildren: () => import('./comunication/comunication.routes'),
  },
  {
    path: 'session',
    data: { pageTitle: 'rfidScannerApp.session.home.title' },
    loadChildren: () => import('./session/session.routes'),
  },
  {
    path: 'session-settings',
    data: { pageTitle: 'rfidScannerApp.sessionSettings.home.title' },
    loadChildren: () => import('./session-settings/session-settings.routes'),
  },
  /* jhipster-needle-add-entity-route - JHipster will add entity modules routes here */
];

export default routes;
