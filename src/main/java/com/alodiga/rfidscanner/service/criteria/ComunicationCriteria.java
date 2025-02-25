package com.alodiga.rfidscanner.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.alodiga.rfidscanner.domain.Comunication} entity. This class is used
 * in {@link com.alodiga.rfidscanner.web.rest.ComunicationResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /comunications?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ComunicationCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter cardData;

    private StringFilter cipher;

    private InstantFilter date;

    private LongFilter serialId;

    private LongFilter sessionId;

    private Boolean distinct;

    public ComunicationCriteria() {}

    public ComunicationCriteria(ComunicationCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.cardData = other.cardData == null ? null : other.cardData.copy();
        this.cipher = other.cipher == null ? null : other.cipher.copy();
        this.date = other.date == null ? null : other.date.copy();
        this.serialId = other.serialId == null ? null : other.serialId.copy();
        this.sessionId = other.sessionId == null ? null : other.sessionId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public ComunicationCriteria copy() {
        return new ComunicationCriteria(this);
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

    public StringFilter getCardData() {
        return cardData;
    }

    public StringFilter cardData() {
        if (cardData == null) {
            cardData = new StringFilter();
        }
        return cardData;
    }

    public void setCardData(StringFilter cardData) {
        this.cardData = cardData;
    }

    public StringFilter getCipher() {
        return cipher;
    }

    public StringFilter cipher() {
        if (cipher == null) {
            cipher = new StringFilter();
        }
        return cipher;
    }

    public void setCipher(StringFilter cipher) {
        this.cipher = cipher;
    }

    public InstantFilter getDate() {
        return date;
    }

    public InstantFilter date() {
        if (date == null) {
            date = new InstantFilter();
        }
        return date;
    }

    public void setDate(InstantFilter date) {
        this.date = date;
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

    public LongFilter getSessionId() {
        return sessionId;
    }

    public LongFilter sessionId() {
        if (sessionId == null) {
            sessionId = new LongFilter();
        }
        return sessionId;
    }

    public void setSessionId(LongFilter sessionId) {
        this.sessionId = sessionId;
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
        final ComunicationCriteria that = (ComunicationCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(cardData, that.cardData) &&
            Objects.equals(cipher, that.cipher) &&
            Objects.equals(date, that.date) &&
            Objects.equals(serialId, that.serialId) &&
            Objects.equals(sessionId, that.sessionId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, cardData, cipher, date, serialId, sessionId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ComunicationCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (cardData != null ? "cardData=" + cardData + ", " : "") +
            (cipher != null ? "cipher=" + cipher + ", " : "") +
            (date != null ? "date=" + date + ", " : "") +
            (serialId != null ? "serialId=" + serialId + ", " : "") +
            (sessionId != null ? "sessionId=" + sessionId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
