import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IComunication } from '../comunication.model';
import { ComunicationService } from '../service/comunication.service';

@Component({
  standalone: true,
  templateUrl: './comunication-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class ComunicationDeleteDialogComponent {
  comunication?: IComunication;

  constructor(
    protected comunicationService: ComunicationService,
    protected activeModal: NgbActiveModal,
  ) {}

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.comunicationService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
