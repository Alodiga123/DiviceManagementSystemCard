import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { ISessionSettings } from '../session-settings.model';
import { SessionSettingsService } from '../service/session-settings.service';

@Component({
  standalone: true,
  templateUrl: './session-settings-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class SessionSettingsDeleteDialogComponent {
  sessionSettings?: ISessionSettings;

  constructor(
    protected sessionSettingsService: SessionSettingsService,
    protected activeModal: NgbActiveModal,
  ) {}

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.sessionSettingsService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
