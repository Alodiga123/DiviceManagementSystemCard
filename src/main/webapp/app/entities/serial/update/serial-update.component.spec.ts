import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of, Subject, from } from 'rxjs';

import { SerialService } from '../service/serial.service';
import { ISerial } from '../serial.model';
import { SerialFormService } from './serial-form.service';

import { SerialUpdateComponent } from './serial-update.component';

describe('Serial Management Update Component', () => {
  let comp: SerialUpdateComponent;
  let fixture: ComponentFixture<SerialUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let serialFormService: SerialFormService;
  let serialService: SerialService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([]), SerialUpdateComponent],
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
      .overrideTemplate(SerialUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(SerialUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    serialFormService = TestBed.inject(SerialFormService);
    serialService = TestBed.inject(SerialService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('Should update editForm', () => {
      const serial: ISerial = { id: 456 };

      activatedRoute.data = of({ serial });
      comp.ngOnInit();

      expect(comp.serial).toEqual(serial);
    });
  });

  describe('save', () => {
    it('Should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ISerial>>();
      const serial = { id: 123 };
      jest.spyOn(serialFormService, 'getSerial').mockReturnValue(serial);
      jest.spyOn(serialService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ serial });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: serial }));
      saveSubject.complete();

      // THEN
      expect(serialFormService.getSerial).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(serialService.update).toHaveBeenCalledWith(expect.objectContaining(serial));
      expect(comp.isSaving).toEqual(false);
    });

    it('Should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ISerial>>();
      const serial = { id: 123 };
      jest.spyOn(serialFormService, 'getSerial').mockReturnValue({ id: null });
      jest.spyOn(serialService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ serial: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: serial }));
      saveSubject.complete();

      // THEN
      expect(serialFormService.getSerial).toHaveBeenCalled();
      expect(serialService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('Should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ISerial>>();
      const serial = { id: 123 };
      jest.spyOn(serialService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ serial });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(serialService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
