package com.alodiga.rfidscanner.service.criteria;

import com.alodiga.rfidscanner.domain.enumeration.HealthDevice;
import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.alodiga.rfidscanner.domain.Device} entity. This class is used
 * in {@link com.alodiga.rfidscanner.web.rest.DeviceResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /devices?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DeviceCriteria implements Serializable, Criteria {

    /**
     * Class for filtering HealthDevice
     */
    public static class HealthDeviceFilter extends Filter<HealthDevice> {

        public HealthDeviceFilter() {}

        public HealthDeviceFilter(HealthDeviceFilter filter) {
            super(filter);
        }

        @Override
        public HealthDeviceFilter copy() {
            return new HealthDeviceFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter lastComunication;

    private StringFilter lastIpUsed;

    private StringFilter firstStartInDay;

    private StringFilter lastStartInDay;

    private HealthDeviceFilter deviceHealth;

    private LongFilter clientId;

    private LongFilter serialId;

    private Boolean distinct;

    public DeviceCriteria() {}

    public DeviceCriteria(DeviceCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.lastComunication = other.lastComunication == null ? null : other.lastComunication.copy();
        this.lastIpUsed = other.lastIpUsed == null ? null : other.lastIpUsed.copy();
        this.firstStartInDay = other.firstStartInDay == null ? null : other.firstStartInDay.copy();
        this.lastStartInDay = other.lastStartInDay == null ? null : other.lastStartInDay.copy();
        this.deviceHealth = other.deviceHealth == null ? null : other.deviceHealth.copy();
        this.clientId = other.clientId == null ? null : other.clientId.copy();
        this.serialId = other.serialId == null ? null : other.serialId.copy();
        this.distinct = other.distinct;
    }

    @Override
    public DeviceCriteria copy() {
        return new DeviceCriteria(this);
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

    public StringFilter getLastComunication() {
        return lastComunication;
    }

    public StringFilter lastComunication() {
        if (lastComunication == null) {
            lastComunication = new StringFilter();
        }
        return lastComunication;
    }

    public void setLastComunication(StringFilter lastComunication) {
        this.lastComunication = lastComunication;
    }

    public StringFilter getLastIpUsed() {
        return lastIpUsed;
    }

    public StringFilter lastIpUsed() {
        if (lastIpUsed == null) {
            lastIpUsed = new StringFilter();
        }
        return lastIpUsed;
    }

    public void setLastIpUsed(StringFilter lastIpUsed) {
        this.lastIpUsed = lastIpUsed;
    }

    public StringFilter getFirstStartInDay() {
        return firstStartInDay;
    }

    public StringFilter firstStartInDay() {
        if (firstStartInDay == null) {
            firstStartInDay = new StringFilter();
        }
        return firstStartInDay;
    }

    public void setFirstStartInDay(StringFilter firstStartInDay) {
        this.firstStartInDay = firstStartInDay;
    }

    public StringFilter getLastStartInDay() {
        return lastStartInDay;
    }

    public StringFilter lastStartInDay() {
        if (lastStartInDay == null) {
            lastStartInDay = new StringFilter();
        }
        return lastStartInDay;
    }

    public void setLastStartInDay(StringFilter lastStartInDay) {
        this.lastStartInDay = lastStartInDay;
    }

    public HealthDeviceFilter getDeviceHealth() {
        return deviceHealth;
    }

    public HealthDeviceFilter deviceHealth() {
        if (deviceHealth == null) {
            deviceHealth = new HealthDeviceFilter();
        }
        return deviceHealth;
    }

    public void setDeviceHealth(HealthDeviceFilter deviceHealth) {
        this.deviceHealth = deviceHealth;
    }

    public LongFilter getClientId() {
        return clientId;
    }

    public LongFilter clientId() {
        if (clientId == null) {
            clientId = new LongFilter();
        }
        return clientId;
    }

    public void setClientId(LongFilter clientId) {
        this.clientId = clientId;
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
        final DeviceCriteria that = (DeviceCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(lastComunication, that.lastComunication) &&
            Objects.equals(lastIpUsed, that.lastIpUsed) &&
            Objects.equals(firstStartInDay, that.firstStartInDay) &&
            Objects.equals(lastStartInDay, that.lastStartInDay) &&
            Objects.equals(deviceHealth, that.deviceHealth) &&
            Objects.equals(clientId, that.clientId) &&
            Objects.equals(serialId, that.serialId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, lastComunication, lastIpUsed, firstStartInDay, lastStartInDay, deviceHealth, clientId, serialId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DeviceCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (lastComunication != null ? "lastComunication=" + lastComunication + ", " : "") +
            (lastIpUsed != null ? "lastIpUsed=" + lastIpUsed + ", " : "") +
            (firstStartInDay != null ? "firstStartInDay=" + firstStartInDay + ", " : "") +
            (lastStartInDay != null ? "lastStartInDay=" + lastStartInDay + ", " : "") +
            (deviceHealth != null ? "deviceHealth=" + deviceHealth + ", " : "") +
            (clientId != null ? "clientId=" + clientId + ", " : "") +
            (serialId != null ? "serialId=" + serialId + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
