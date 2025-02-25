package com.alodiga.rfidscanner.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.alodiga.rfidscanner.domain.Serial} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SerialDTO implements Serializable {

    private Long id;

    private String serialDevice;

    private Instant activationDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSerialDevice() {
        return serialDevice;
    }

    public void setSerialDevice(String serialDevice) {
        this.serialDevice = serialDevice;
    }

    public Instant getActivationDate() {
        return activationDate;
    }

    public void setActivationDate(Instant activationDate) {
        this.activationDate = activationDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SerialDTO)) {
            return false;
        }

        SerialDTO serialDTO = (SerialDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, serialDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SerialDTO{" +
            "id=" + getId() +
            ", serialDevice='" + getSerialDevice() + "'" +
            ", activationDate='" + getActivationDate() + "'" +
            "}";
    }
}
