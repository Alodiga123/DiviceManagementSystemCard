package com.alodiga.rfidscanner.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.alodiga.rfidscanner.domain.Comunication} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ComunicationDTO implements Serializable {

    private Long id;

    private String cardData;

    private String cipher;

    private Instant date;

    private SerialDTO serial;

    private SessionDTO session;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCardData() {
        return cardData;
    }

    public void setCardData(String cardData) {
        this.cardData = cardData;
    }

    public String getCipher() {
        return cipher;
    }

    public void setCipher(String cipher) {
        this.cipher = cipher;
    }

    public Instant getDate() {
        return date;
    }

    public void setDate(Instant date) {
        this.date = date;
    }

    public SerialDTO getSerial() {
        return serial;
    }

    public void setSerial(SerialDTO serial) {
        this.serial = serial;
    }

    public SessionDTO getSession() {
        return session;
    }

    public void setSession(SessionDTO session) {
        this.session = session;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ComunicationDTO)) {
            return false;
        }

        ComunicationDTO comunicationDTO = (ComunicationDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, comunicationDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ComunicationDTO{" +
            "id=" + getId() +
            ", cardData='" + getCardData() + "'" +
            ", cipher='" + getCipher() + "'" +
            ", date='" + getDate() + "'" +
            ", serial=" + getSerial() +
            ", session=" + getSession() +
            "}";
    }
}
