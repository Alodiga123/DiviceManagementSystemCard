import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';

import { IComunication } from '../comunication.model';
import { sampleWithRequiredData, sampleWithNewData, sampleWithPartialData, sampleWithFullData } from '../comunication.test-samples';

import { ComunicationService, RestComunication } from './comunication.service';

const requireRestSample: RestComunication = {
  ...sampleWithRequiredData,
  date: sampleWithRequiredData.date?.toJSON(),
};

describe('Comunication Service', () => {
  let service: ComunicationService;
  let httpMock: HttpTestingController;
  let expectedResult: IComunication | IComunication[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
    });
    expectedResult = null;
    service = TestBed.inject(ComunicationService);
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

    it('should create a Comunication', () => {
      const comunication = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(comunication).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Comunication', () => {
      const comunication = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(comunication).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Comunication', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Comunication', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Comunication', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addComunicationToCollectionIfMissing', () => {
      it('should add a Comunication to an empty array', () => {
        const comunication: IComunication = sampleWithRequiredData;
        expectedResult = service.addComunicationToCollectionIfMissing([], comunication);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(comunication);
      });

      it('should not add a Comunication to an array that contains it', () => {
        const comunication: IComunication = sampleWithRequiredData;
        const comunicationCollection: IComunication[] = [
          {
            ...comunication,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addComunicationToCollectionIfMissing(comunicationCollection, comunication);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Comunication to an array that doesn't contain it", () => {
        const comunication: IComunication = sampleWithRequiredData;
        const comunicationCollection: IComunication[] = [sampleWithPartialData];
        expectedResult = service.addComunicationToCollectionIfMissing(comunicationCollection, comunication);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(comunication);
      });

      it('should add only unique Comunication to an array', () => {
        const comunicationArray: IComunication[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const comunicationCollection: IComunication[] = [sampleWithRequiredData];
        expectedResult = service.addComunicationToCollectionIfMissing(comunicationCollection, ...comunicationArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const comunication: IComunication = sampleWithRequiredData;
        const comunication2: IComunication = sampleWithPartialData;
        expectedResult = service.addComunicationToCollectionIfMissing([], comunication, comunication2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(comunication);
        expect(expectedResult).toContain(comunication2);
      });

      it('should accept null and undefined values', () => {
        const comunication: IComunication = sampleWithRequiredData;
        expectedResult = service.addComunicationToCollectionIfMissing([], null, comunication, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(comunication);
      });

      it('should return initial array if no Comunication is added', () => {
        const comunicationCollection: IComunication[] = [sampleWithRequiredData];
        expectedResult = service.addComunicationToCollectionIfMissing(comunicationCollection, undefined, null);
        expect(expectedResult).toEqual(comunicationCollection);
      });
    });

    describe('compareComunication', () => {
      it('Should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareComunication(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('Should return false if one entity is null', () => {
        const entity1 = { id: 123 };
        const entity2 = null;

        const compareResult1 = service.compareComunication(entity1, entity2);
        const compareResult2 = service.compareComunication(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey differs', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 456 };

        const compareResult1 = service.compareComunication(entity1, entity2);
        const compareResult2 = service.compareComunication(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey matches', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 123 };

        const compareResult1 = service.compareComunication(entity1, entity2);
        const compareResult2 = service.compareComunication(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
