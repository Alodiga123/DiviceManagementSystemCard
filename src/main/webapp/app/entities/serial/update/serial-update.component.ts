import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { ISerial } from '../serial.model';
import { SerialService } from '../service/serial.service';
import { SerialFormService, SerialFormGroup } from './serial-form.service';

@Component({
  standalone: true,
  selector: 'jhi-serial-update',
  templateUrl: './serial-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class SerialUpdateComponent implements OnInit {
  isSaving = false;
  serial: ISerial | null = null;

  editForm: SerialFormGroup = this.serialFormService.createSerialFormGroup();

  constructor(
    protected serialService: SerialService,
    protected serialFormService: SerialFormService,
    protected activatedRoute: ActivatedRoute,
  ) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ serial }) => {
      this.serial = serial;
      if (serial) {
        this.updateForm(serial);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const serial = this.serialFormService.getSerial(this.editForm);
    if (serial.id !== null) {
      this.subscribeToSaveResponse(this.serialService.update(serial));
    } else {
      this.subscribeToSaveResponse(this.serialService.create(serial));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ISerial>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(serial: ISerial): void {
    this.serial = serial;
    this.serialFormService.resetForm(this.editForm, serial);
  }
}
