import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';

import { ISerial } from '../serial.model';
import { sampleWithRequiredData, sampleWithNewData, sampleWithPartialData, sampleWithFullData } from '../serial.test-samples';

import { SerialService, RestSerial } from './serial.service';

const requireRestSample: RestSerial = {
  ...sampleWithRequiredData,
  activationDate: sampleWithRequiredData.activationDate?.toJSON(),
};

describe('Serial Service', () => {
  let service: SerialService;
  let httpMock: HttpTestingController;
  let expectedResult: ISerial | ISerial[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
    });
    expectedResult = null;
    service = TestBed.inject(SerialService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a Serial', () => {
      const serial = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(serial).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Serial', () => {
      const serial = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(serial).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Serial', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Serial', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Serial', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addSerialToCollectionIfMissing', () => {
      it('should add a Serial to an empty array', () => {
        const serial: ISerial = sampleWithRequiredData;
        expectedResult = service.addSerialToCollectionIfMissing([], serial);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(serial);
      });

      it('should not add a Serial to an array that contains it', () => {
        const serial: ISerial = sampleWithRequiredData;
        const serialCollection: ISerial[] = [
          {
            ...serial,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addSerialToCollectionIfMissing(serialCollection, serial);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Serial to an array that doesn't contain it", () => {
        const serial: ISerial = sampleWithRequiredData;
        const serialCollection: ISerial[] = [sampleWithPartialData];
        expectedResult = service.addSerialToCollectionIfMissing(serialCollection, serial);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(serial);
      });

      it('should add only unique Serial to an array', () => {
        const serialArray: ISerial[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const serialCollection: ISerial[] = [sampleWithRequiredData];
        expectedResult = service.addSerialToCollectionIfMissing(serialCollection, ...serialArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const serial: ISerial = sampleWithRequiredData;
        const serial2: ISerial = sampleWithPartialData;
        expectedResult = service.addSerialToCollectionIfMissing([], serial, serial2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(serial);
        expect(expectedResult).toContain(serial2);
      });

      it('should accept null and undefined values', () => {
        const serial: ISerial = sampleWithRequiredData;
        expectedResult = service.addSerialToCollectionIfMissing([], null, serial, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(serial);
      });

      it('should return initial array if no Serial is added', () => {
        const serialCollection: ISerial[] = [sampleWithRequiredData];
        expectedResult = service.addSerialToCollectionIfMissing(serialCollection, undefined, null);
        expect(expectedResult).toEqual(serialCollection);
      });
    });

    describe('compareSerial', () => {
      it('Should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareSerial(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('Should return false if one entity is null', () => {
        const entity1 = { id: 123 };
        const entity2 = null;

        const compareResult1 = service.compareSerial(entity1, entity2);
        const compareResult2 = service.compareSerial(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey differs', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 456 };

        const compareResult1 = service.compareSerial(entity1, entity2);
        const compareResult2 = service.compareSerial(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey matches', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 123 };

        const compareResult1 = service.compareSerial(entity1, entity2);
        const compareResult2 = service.compareSerial(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
