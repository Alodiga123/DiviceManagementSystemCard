import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of, Subject, from } from 'rxjs';

import { SessionSettingsService } from '../service/session-settings.service';
import { ISessionSettings } from '../session-settings.model';
import { SessionSettingsFormService } from './session-settings-form.service';

import { SessionSettingsUpdateComponent } from './session-settings-update.component';

describe('SessionSettings Management Update Component', () => {
  let comp: SessionSettingsUpdateComponent;
  let fixture: ComponentFixture<SessionSettingsUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let sessionSettingsFormService: SessionSettingsFormService;
  let sessionSettingsService: SessionSettingsService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([]), SessionSettingsUpdateComponent],
      providers: [
        FormBuilder,
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    })
      .overrideTemplate(SessionSettingsUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(SessionSettingsUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    sessionSettingsFormService = TestBed.inject(SessionSettingsFormService);
    sessionSettingsService = TestBed.inject(SessionSettingsService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('Should update editForm', () => {
      const sessionSettings: ISessionSettings = { id: 456 };

      activatedRoute.data = of({ sessionSettings });
      comp.ngOnInit();

      expect(comp.sessionSettings).toEqual(sessionSettings);
    });
  });

  describe('save', () => {
    it('Should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ISessionSettings>>();
      const sessionSettings = { id: 123 };
      jest.spyOn(sessionSettingsFormService, 'getSessionSettings').mockReturnValue(sessionSettings);
      jest.spyOn(sessionSettingsService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ sessionSettings });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: sessionSettings }));
      saveSubject.complete();

      // THEN
      expect(sessionSettingsFormService.getSessionSettings).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(sessionSettingsService.update).toHaveBeenCalledWith(expect.objectContaining(sessionSettings));
      expect(comp.isSaving).toEqual(false);
    });

    it('Should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ISessionSettings>>();
      const sessionSettings = { id: 123 };
      jest.spyOn(sessionSettingsFormService, 'getSessionSettings').mockReturnValue({ id: null });
      jest.spyOn(sessionSettingsService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ sessionSettings: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: sessionSettings }));
      saveSubject.complete();

      // THEN
      expect(sessionSettingsFormService.getSessionSettings).toHaveBeenCalled();
      expect(sessionSettingsService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('Should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ISessionSettings>>();
      const sessionSettings = { id: 123 };
      jest.spyOn(sessionSettingsService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ sessionSettings });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(sessionSettingsService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
