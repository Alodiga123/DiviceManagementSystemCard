package com.alodiga.rfidscanner.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.alodiga.rfidscanner.domain.SessionSettings} entity. This class is used
 * in {@link com.alodiga.rfidscanner.web.rest.SessionSettingsResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /session-settings?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SessionSettingsCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private IntegerFilter sessionTimelongHours;

    private Boolean distinct;

    public SessionSettingsCriteria() {}

    public SessionSettingsCriteria(SessionSettingsCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.sessionTimelongHours = other.sessionTimelongHours == null ? null : other.sessionTimelongHours.copy();
        this.distinct = other.distinct;
    }

    @Override
    public SessionSettingsCriteria copy() {
        return new SessionSettingsCriteria(this);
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

    public IntegerFilter getSessionTimelongHours() {
        return sessionTimelongHours;
    }

    public IntegerFilter sessionTimelongHours() {
        if (sessionTimelongHours == null) {
            sessionTimelongHours = new IntegerFilter();
        }
        return sessionTimelongHours;
    }

    public void setSessionTimelongHours(IntegerFilter sessionTimelongHours) {
        this.sessionTimelongHours = sessionTimelongHours;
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
        final SessionSettingsCriteria that = (SessionSettingsCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(sessionTimelongHours, that.sessionTimelongHours) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, sessionTimelongHours, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SessionSettingsCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (sessionTimelongHours != null ? "sessionTimelongHours=" + sessionTimelongHours + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
