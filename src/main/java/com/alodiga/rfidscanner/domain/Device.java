package com.alodiga.rfidscanner.domain;

import com.alodiga.rfidscanner.domain.enumeration.HealthDevice;
import jakarta.persistence.*;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Device.
 */
@Entity
@Table(name = "device")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Device implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Column(name = "last_comunication")
    private String lastComunication;

    @Column(name = "last_ip_used")
    private String lastIpUsed;

    @Column(name = "first_start_in_day")
    private String firstStartInDay;

    @Column(name = "last_start_in_day")
    private String lastStartInDay;

    @Enumerated(EnumType.STRING)
    @Column(name = "device_health")
    private HealthDevice deviceHealth;

    @ManyToOne(fetch = FetchType.LAZY)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)
    private Serial serial;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Device id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLastComunication() {
        return this.lastComunication;
    }

    public Device lastComunication(String lastComunication) {
        this.setLastComunication(lastComunication);
        return this;
    }

    public void setLastComunication(String lastComunication) {
        this.lastComunication = lastComunication;
    }

    public String getLastIpUsed() {
        return this.lastIpUsed;
    }

    public Device lastIpUsed(String lastIpUsed) {
        this.setLastIpUsed(lastIpUsed);
        return this;
    }

    public void setLastIpUsed(String lastIpUsed) {
        this.lastIpUsed = lastIpUsed;
    }

    public String getFirstStartInDay() {
        return this.firstStartInDay;
    }

    public Device firstStartInDay(String firstStartInDay) {
        this.setFirstStartInDay(firstStartInDay);
        return this;
    }

    public void setFirstStartInDay(String firstStartInDay) {
        this.firstStartInDay = firstStartInDay;
    }

    public String getLastStartInDay() {
        return this.lastStartInDay;
    }

    public Device lastStartInDay(String lastStartInDay) {
        this.setLastStartInDay(lastStartInDay);
        return this;
    }

    public void setLastStartInDay(String lastStartInDay) {
        this.lastStartInDay = lastStartInDay;
    }

    public HealthDevice getDeviceHealth() {
        return this.deviceHealth;
    }

    public Device deviceHealth(HealthDevice deviceHealth) {
        this.setDeviceHealth(deviceHealth);
        return this;
    }

    public void setDeviceHealth(HealthDevice deviceHealth) {
        this.deviceHealth = deviceHealth;
    }

    public Client getClient() {
        return this.client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Device client(Client client) {
        this.setClient(client);
        return this;
    }

    public Serial getSerial() {
        return this.serial;
    }

    public void setSerial(Serial serial) {
        this.serial = serial;
    }

    public Device serial(Serial serial) {
        this.setSerial(serial);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Device)) {
            return false;
        }
        return getId() != null && getId().equals(((Device) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Device{" +
            "id=" + getId() +
            ", lastComunication='" + getLastComunication() + "'" +
            ", lastIpUsed='" + getLastIpUsed() + "'" +
            ", firstStartInDay='" + getFirstStartInDay() + "'" +
            ", lastStartInDay='" + getLastStartInDay() + "'" +
            ", deviceHealth='" + getDeviceHealth() + "'" +
            "}";
    }
}
