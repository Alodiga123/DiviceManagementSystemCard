package com.alodiga.rfidscanner.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.alodiga.rfidscanner.domain.Serial} entity. This class is used
 * in {@link com.alodiga.rfidscanner.web.rest.SerialResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /serials?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SerialCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter serialDevice;

    private InstantFilter activationDate;

    private Boolean distinct;

    public SerialCriteria() {}

    public SerialCriteria(SerialCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.serialDevice = other.serialDevice == null ? null : other.serialDevice.copy();
        this.activationDate = other.activationDate == null ? null : other.activationDate.copy();
        this.distinct = other.distinct;
    }

    @Override
    public SerialCriteria copy() {
        return new SerialCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public LongFilter id() {
        if (id == null) {
            id = new LongFilter();
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getSerialDevice() {
        return serialDevice;
    }

    public StringFilter serialDevice() {
        if (serialDevice == null) {
            serialDevice = new StringFilter();
        }
        return serialDevice;
    }

    public void setSerialDevice(StringFilter serialDevice) {
        this.serialDevice = serialDevice;
    }

    public InstantFilter getActivationDate() {
        return activationDate;
    }

    public InstantFilter activationDate() {
        if (activationDate == null) {
            activationDate = new InstantFilter();
        }
        return activationDate;
    }

    public void setActivationDate(InstantFilter activationDate) {
        this.activationDate = activationDate;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final SerialCriteria that = (SerialCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(serialDevice, that.serialDevice) &&
            Objects.equals(activationDate, that.activationDate) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, serialDevice, activationDate, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SerialCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (serialDevice != null ? "serialDevice=" + serialDevice + ", " : "") +
            (activationDate != null ? "activationDate=" + activationDate + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
