import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { ISessionSettings } from '../session-settings.model';
import { SessionSettingsService } from '../service/session-settings.service';
import { SessionSettingsFormService, SessionSettingsFormGroup } from './session-settings-form.service';

@Component({
  standalone: true,
  selector: 'jhi-session-settings-update',
  templateUrl: './session-settings-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class SessionSettingsUpdateComponent implements OnInit {
  isSaving = false;
  sessionSettings: ISessionSettings | null = null;

  editForm: SessionSettingsFormGroup = this.sessionSettingsFormService.createSessionSettingsFormGroup();

  constructor(
    protected sessionSettingsService: SessionSettingsService,
    protected sessionSettingsFormService: SessionSettingsFormService,
    protected activatedRoute: ActivatedRoute,
  ) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ sessionSettings }) => {
      this.sessionSettings = sessionSettings;
      if (sessionSettings) {
        this.updateForm(sessionSettings);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const sessionSettings = this.sessionSettingsFormService.getSessionSettings(this.editForm);
    if (sessionSettings.id !== null) {
      this.subscribeToSaveResponse(this.sessionSettingsService.update(sessionSettings));
    } else {
      this.subscribeToSaveResponse(this.sessionSettingsService.create(sessionSettings));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ISessionSettings>>): void {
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

  protected updateForm(sessionSettings: ISessionSettings): void {
    this.sessionSettings = sessionSettings;
    this.sessionSettingsFormService.resetForm(this.editForm, sessionSettings);
  }
}
