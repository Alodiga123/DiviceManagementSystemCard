package com.alodiga.rfidscanner.service.dto;

import com.alodiga.rfidscanner.domain.enumeration.HealthDevice;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.alodiga.rfidscanner.domain.Device} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DeviceDTO implements Serializable {

    private Long id;

    private String lastComunication;

    private String lastIpUsed;

    private String firstStartInDay;

    private String lastStartInDay;

    private HealthDevice deviceHealth;

    private ClientDTO client;

    private SerialDTO serial;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLastComunication() {
        return lastComunication;
    }

    public void setLastComunication(String lastComunication) {
        this.lastComunication = lastComunication;
    }

    public String getLastIpUsed() {
        return lastIpUsed;
    }

    public void setLastIpUsed(String lastIpUsed) {
        this.lastIpUsed = lastIpUsed;
    }

    public String getFirstStartInDay() {
        return firstStartInDay;
    }

    public void setFirstStartInDay(String firstStartInDay) {
        this.firstStartInDay = firstStartInDay;
    }

    public String getLastStartInDay() {
        return lastStartInDay;
    }

    public void setLastStartInDay(String lastStartInDay) {
        this.lastStartInDay = lastStartInDay;
    }

    public HealthDevice getDeviceHealth() {
        return deviceHealth;
    }

    public void setDeviceHealth(HealthDevice deviceHealth) {
        this.deviceHealth = deviceHealth;
    }

    public ClientDTO getClient() {
        return client;
    }

    public void setClient(ClientDTO client) {
        this.client = client;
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
        if (!(o instanceof DeviceDTO)) {
            return false;
        }

        DeviceDTO deviceDTO = (DeviceDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, deviceDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DeviceDTO{" +
            "id=" + getId() +
            ", lastComunication='" + getLastComunication() + "'" +
            ", lastIpUsed='" + getLastIpUsed() + "'" +
            ", firstStartInDay='" + getFirstStartInDay() + "'" +
            ", lastStartInDay='" + getLastStartInDay() + "'" +
            ", deviceHealth='" + getDeviceHealth() + "'" +
            ", client=" + getClient() +
            ", serial=" + getSerial() +
            "}";
    }
}
