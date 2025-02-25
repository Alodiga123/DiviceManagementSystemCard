package com.alodiga.rfidscanner.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.alodiga.rfidscanner.domain.Session} entity. This class is used
 * in {@link com.alodiga.rfidscanner.web.rest.SessionResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /sessions?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SessionCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private UUIDFilter sesionUUID;

    private InstantFilter activeUUID;

    private InstantFilter validUntil;

    private LongFilter serialId;

    private Boolean distinct;

    public SessionCriteria() {}

    public SessionCriteria(SessionCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.sesionUUID = other.sesionUUID == null ? null : other.sesionUUID.copy();
        this.activeUUID = other.activeUUID == null ? null : other.activeUUID.copy();
        this.validUntil = other.validUntil == null ? null : other.validUntil.copy();
        this.serialId = other.serialId == null ? null : other.serialId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public SessionCriteria copy() {
        return new SessionCriteria(this);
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

    public UUIDFilter getSesionUUID() {
        return sesionUUID;
    }

    public UUIDFilter sesionUUID() {
        if (sesionUUID == null) {
            sesionUUID = new UUIDFilter();
        }
        return sesionUUID;
    }

    public void setSesionUUID(UUIDFilter sesionUUID) {
        this.sesionUUID = sesionUUID;
    }

    public InstantFilter getActiveUUID() {
        return activeUUID;
    }

    public InstantFilter activeUUID() {
        if (activeUUID == null) {
            activeUUID = new InstantFilter();
        }
        return activeUUID;
    }

    public void setActiveUUID(InstantFilter activeUUID) {
        this.activeUUID = activeUUID;
    }

    public InstantFilter getValidUntil() {
        return validUntil;
    }

    public InstantFilter validUntil() {
        if (validUntil == null) {
            validUntil = new InstantFilter();
        }
        return validUntil;
    }

    public void setValidUntil(InstantFilter validUntil) {
        this.validUntil = validUntil;
    }

    public LongFilter getSerialId() {
        return serialId;
    }

    public LongFilter serialId() {
        if (serialId == null) {
            serialId = new LongFilter();
        }
        return serialId;
    }

    public void setSerialId(LongFilter serialId) {
        this.serialId = serialId;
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
        final SessionCriteria that = (SessionCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(sesionUUID, that.sesionUUID) &&
            Objects.equals(activeUUID, that.activeUUID) &&
            Objects.equals(validUntil, that.validUntil) &&
            Objects.equals(serialId, that.serialId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, sesionUUID, activeUUID, validUntil, serialId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SessionCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (sesionUUID != null ? "sesionUUID=" + sesionUUID + ", " : "") +
            (activeUUID != null ? "activeUUID=" + activeUUID + ", " : "") +
            (validUntil != null ? "validUntil=" + validUntil + ", " : "") +
            (serialId != null ? "serialId=" + serialId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
