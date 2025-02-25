import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { ISerial } from '../serial.model';
import { SerialService } from '../service/serial.service';

@Component({
  standalone: true,
  templateUrl: './serial-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class SerialDeleteDialogComponent {
  serial?: ISerial;

  constructor(
    protected serialService: SerialService,
    protected activeModal: NgbActiveModal,
  ) {}

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.serialService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
