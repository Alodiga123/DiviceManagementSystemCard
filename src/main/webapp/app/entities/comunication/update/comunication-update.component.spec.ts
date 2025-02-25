import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of, Subject, from } from 'rxjs';

import { ISerial } from 'app/entities/serial/serial.model';
import { SerialService } from 'app/entities/serial/service/serial.service';
import { ISession } from 'app/entities/session/session.model';
import { SessionService } from 'app/entities/session/service/session.service';
import { IComunication } from '../comunication.model';
import { ComunicationService } from '../service/comunication.service';
import { ComunicationFormService } from './comunication-form.service';

import { ComunicationUpdateComponent } from './comunication-update.component';

describe('Comunication Management Update Component', () => {
  let comp: ComunicationUpdateComponent;
  let fixture: ComponentFixture<ComunicationUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let comunicationFormService: ComunicationFormService;
  let comunicationService: ComunicationService;
  let serialService: SerialService;
  let sessionService: SessionService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([]), ComunicationUpdateComponent],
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
      .overrideTemplate(ComunicationUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ComunicationUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    comunicationFormService = TestBed.inject(ComunicationFormService);
    comunicationService = TestBed.inject(ComunicationService);
    serialService = TestBed.inject(SerialService);
    sessionService = TestBed.inject(SessionService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('Should call Serial query and add missing value', () => {
      const comunication: IComunication = { id: 456 };
      const serial: ISerial = { id: 15976 };
      comunication.serial = serial;

      const serialCollection: ISerial[] = [{ id: 8429 }];
      jest.spyOn(serialService, 'query').mockReturnValue(of(new HttpResponse({ body: serialCollection })));
      const additionalSerials = [serial];
      const expectedCollection: ISerial[] = [...additionalSerials, ...serialCollection];
      jest.spyOn(serialService, 'addSerialToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ comunication });
      comp.ngOnInit();

      expect(serialService.query).toHaveBeenCalled();
      expect(serialService.addSerialToCollectionIfMissing).toHaveBeenCalledWith(
        serialCollection,
        ...additionalSerials.map(expect.objectContaining),
      );
      expect(comp.serialsSharedCollection).toEqual(expectedCollection);
    });

    it('Should call Session query and add missing value', () => {
      const comunication: IComunication = { id: 456 };
      const session: ISession = { id: 13574 };
      comunication.session = session;

      const sessionCollection: ISession[] = [{ id: 761 }];
      jest.spyOn(sessionService, 'query').mockReturnValue(of(new HttpResponse({ body: sessionCollection })));
      const additionalSessions = [session];
      const expectedCollection: ISession[] = [...additionalSessions, ...sessionCollection];
      jest.spyOn(sessionService, 'addSessionToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ comunication });
      comp.ngOnInit();

      expect(sessionService.query).toHaveBeenCalled();
      expect(sessionService.addSessionToCollectionIfMissing).toHaveBeenCalledWith(
        sessionCollection,
        ...additionalSessions.map(expect.objectContaining),
      );
      expect(comp.sessionsSharedCollection).toEqual(expectedCollection);
    });

    it('Should update editForm', () => {
      const comunication: IComunication = { id: 456 };
      const serial: ISerial = { id: 14360 };
      comunication.serial = serial;
      const session: ISession = { id: 13513 };
      comunication.session = session;

      activatedRoute.data = of({ comunication });
      comp.ngOnInit();

      expect(comp.serialsSharedCollection).toContain(serial);
      expect(comp.sessionsSharedCollection).toContain(session);
      expect(comp.comunication).toEqual(comunication);
    });
  });

  describe('save', () => {
    it('Should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IComunication>>();
      const comunication = { id: 123 };
      jest.spyOn(comunicationFormService, 'getComunication').mockReturnValue(comunication);
      jest.spyOn(comunicationService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ comunication });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: comunication }));
      saveSubject.complete();

      // THEN
      expect(comunicationFormService.getComunication).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(comunicationService.update).toHaveBeenCalledWith(expect.objectContaining(comunication));
      expect(comp.isSaving).toEqual(false);
    });

    it('Should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IComunication>>();
      const comunication = { id: 123 };
      jest.spyOn(comunicationFormService, 'getComunication').mockReturnValue({ id: null });
      jest.spyOn(comunicationService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ comunication: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: comunication }));
      saveSubject.complete();

      // THEN
      expect(comunicationFormService.getComunication).toHaveBeenCalled();
      expect(comunicationService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('Should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IComunication>>();
      const comunication = { id: 123 };
      jest.spyOn(comunicationService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ comunication });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(comunicationService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareSerial', () => {
      it('Should forward to serialService', () => {
        const entity = { id: 123 };
        const entity2 = { id: 456 };
        jest.spyOn(serialService, 'compareSerial');
        comp.compareSerial(entity, entity2);
        expect(serialService.compareSerial).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareSession', () => {
      it('Should forward to sessionService', () => {
        const entity = { id: 123 };
        const entity2 = { id: 456 };
        jest.spyOn(sessionService, 'compareSession');
        comp.compareSession(entity, entity2);
        expect(sessionService.compareSession).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
