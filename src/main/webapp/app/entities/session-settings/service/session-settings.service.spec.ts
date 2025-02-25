import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';

import { ISessionSettings } from '../session-settings.model';
import { sampleWithRequiredData, sampleWithNewData, sampleWithPartialData, sampleWithFullData } from '../session-settings.test-samples';

import { SessionSettingsService } from './session-settings.service';

const requireRestSample: ISessionSettings = {
  ...sampleWithRequiredData,
};

describe('SessionSettings Service', () => {
  let service: SessionSettingsService;
  let httpMock: HttpTestingController;
  let expectedResult: ISessionSettings | ISessionSettings[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
    });
    expectedResult = null;
    service = TestBed.inject(SessionSettingsService);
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

    it('should create a SessionSettings', () => {
      const sessionSettings = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(sessionSettings).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a SessionSettings', () => {
      const sessionSettings = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(sessionSettings).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a SessionSettings', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of SessionSettings', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a SessionSettings', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addSessionSettingsToCollectionIfMissing', () => {
      it('should add a SessionSettings to an empty array', () => {
        const sessionSettings: ISessionSettings = sampleWithRequiredData;
        expectedResult = service.addSessionSettingsToCollectionIfMissing([], sessionSettings);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(sessionSettings);
      });

      it('should not add a SessionSettings to an array that contains it', () => {
        const sessionSettings: ISessionSettings = sampleWithRequiredData;
        const sessionSettingsCollection: ISessionSettings[] = [
          {
            ...sessionSettings,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addSessionSettingsToCollectionIfMissing(sessionSettingsCollection, sessionSettings);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a SessionSettings to an array that doesn't contain it", () => {
        const sessionSettings: ISessionSettings = sampleWithRequiredData;
        const sessionSettingsCollection: ISessionSettings[] = [sampleWithPartialData];
        expectedResult = service.addSessionSettingsToCollectionIfMissing(sessionSettingsCollection, sessionSettings);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(sessionSettings);
      });

      it('should add only unique SessionSettings to an array', () => {
        const sessionSettingsArray: ISessionSettings[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const sessionSettingsCollection: ISessionSettings[] = [sampleWithRequiredData];
        expectedResult = service.addSessionSettingsToCollectionIfMissing(sessionSettingsCollection, ...sessionSettingsArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const sessionSettings: ISessionSettings = sampleWithRequiredData;
        const sessionSettings2: ISessionSettings = sampleWithPartialData;
        expectedResult = service.addSessionSettingsToCollectionIfMissing([], sessionSettings, sessionSettings2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(sessionSettings);
        expect(expectedResult).toContain(sessionSettings2);
      });

      it('should accept null and undefined values', () => {
        const sessionSettings: ISessionSettings = sampleWithRequiredData;
        expectedResult = service.addSessionSettingsToCollectionIfMissing([], null, sessionSettings, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(sessionSettings);
      });

      it('should return initial array if no SessionSettings is added', () => {
        const sessionSettingsCollection: ISessionSettings[] = [sampleWithRequiredData];
        expectedResult = service.addSessionSettingsToCollectionIfMissing(sessionSettingsCollection, undefined, null);
        expect(expectedResult).toEqual(sessionSettingsCollection);
      });
    });

    describe('compareSessionSettings', () => {
      it('Should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareSessionSettings(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('Should return false if one entity is null', () => {
        const entity1 = { id: 123 };
        const entity2 = null;

        const compareResult1 = service.compareSessionSettings(entity1, entity2);
        const compareResult2 = service.compareSessionSettings(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey differs', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 456 };

        const compareResult1 = service.compareSessionSettings(entity1, entity2);
        const compareResult2 = service.compareSessionSettings(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey matches', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 123 };

        const compareResult1 = service.compareSessionSettings(entity1, entity2);
        const compareResult2 = service.compareSessionSettings(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
