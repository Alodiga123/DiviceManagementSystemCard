package com.alodiga.rfidscanner.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * A DTO for the {@link com.alodiga.rfidscanner.domain.Session} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SessionDTO implements Serializable {

    private Long id;

    private UUID sesionUUID;

    private Instant activeUUID;

    private Instant validUntil;

    private SerialDTO serial;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UUID getSesionUUID() {
        return sesionUUID;
    }

    public void setSesionUUID(UUID sesionUUID) {
        this.sesionUUID = sesionUUID;
    }

    public Instant getActiveUUID() {
        return activeUUID;
    }

    public void setActiveUUID(Instant activeUUID) {
        this.activeUUID = activeUUID;
    }

    public Instant getValidUntil() {
        return validUntil;
    }

    public void setValidUntil(Instant validUntil) {
        this.validUntil = validUntil;
    }

    public SerialDTO getSerial() {
        return serial;
    }

    public void setSerial(SerialDTO serial) {
        this.serial = serial;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SessionDTO)) {
            return false;
        }

        SessionDTO sessionDTO = (SessionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, sessionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SessionDTO{" +
            "id=" + getId() +
            ", sesionUUID='" + getSesionUUID() + "'" +
            ", activeUUID='" + getActiveUUID() + "'" +
            ", validUntil='" + getValidUntil() + "'" +
            ", serial=" + getSerial() +
            "}";
    }
}
