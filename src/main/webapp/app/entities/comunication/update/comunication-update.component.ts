import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { ISerial } from 'app/entities/serial/serial.model';
import { SerialService } from 'app/entities/serial/service/serial.service';
import { ISession } from 'app/entities/session/session.model';
import { SessionService } from 'app/entities/session/service/session.service';
import { ComunicationService } from '../service/comunication.service';
import { IComunication } from '../comunication.model';
import { ComunicationFormService, ComunicationFormGroup } from './comunication-form.service';

@Component({
  standalone: true,
  selector: 'jhi-comunication-update',
  templateUrl: './comunication-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class ComunicationUpdateComponent implements OnInit {
  isSaving = false;
  comunication: IComunication | null = null;

  serialsSharedCollection: ISerial[] = [];
  sessionsSharedCollection: ISession[] = [];

  editForm: ComunicationFormGroup = this.comunicationFormService.createComunicationFormGroup();

  constructor(
    protected comunicationService: ComunicationService,
    protected comunicationFormService: ComunicationFormService,
    protected serialService: SerialService,
    protected sessionService: SessionService,
    protected activatedRoute: ActivatedRoute,
  ) {}

  compareSerial = (o1: ISerial | null, o2: ISerial | null): boolean => this.serialService.compareSerial(o1, o2);

  compareSession = (o1: ISession | null, o2: ISession | null): boolean => this.sessionService.compareSession(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ comunication }) => {
      this.comunication = comunication;
      if (comunication) {
        this.updateForm(comunication);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const comunication = this.comunicationFormService.getComunication(this.editForm);
    if (comunication.id !== null) {
      this.subscribeToSaveResponse(this.comunicationService.update(comunication));
    } else {
      this.subscribeToSaveResponse(this.comunicationService.create(comunication));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IComunication>>): void {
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

  protected updateForm(comunication: IComunication): void {
    this.comunication = comunication;
    this.comunicationFormService.resetForm(this.editForm, comunication);

    this.serialsSharedCollection = this.serialService.addSerialToCollectionIfMissing<ISerial>(
      this.serialsSharedCollection,
      comunication.serial,
    );
    this.sessionsSharedCollection = this.sessionService.addSessionToCollectionIfMissing<ISession>(
      this.sessionsSharedCollection,
      comunication.session,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.serialService
      .query()
      .pipe(map((res: HttpResponse<ISerial[]>) => res.body ?? []))
      .pipe(map((serials: ISerial[]) => this.serialService.addSerialToCollectionIfMissing<ISerial>(serials, this.comunication?.serial)))
      .subscribe((serials: ISerial[]) => (this.serialsSharedCollection = serials));

    this.sessionService
      .query()
      .pipe(map((res: HttpResponse<ISession[]>) => res.body ?? []))
      .pipe(
        map((sessions: ISession[]) => this.sessionService.addSessionToCollectionIfMissing<ISession>(sessions, this.comunication?.session)),
      )
      .subscribe((sessions: ISession[]) => (this.sessionsSharedCollection = sessions));
  }
}
