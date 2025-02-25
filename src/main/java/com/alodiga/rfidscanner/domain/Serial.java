package com.alodiga.rfidscanner.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Serial.
 */
@Entity
@Table(name = "serial")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Serial implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Column(name = "serial_device")
    private String serialDevice;

    @Column(name = "activation_date")
    private Instant activationDate;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Serial id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSerialDevice() {
        return this.serialDevice;
    }

    public Serial serialDevice(String serialDevice) {
        this.setSerialDevice(serialDevice);
        return this;
    }

    public void setSerialDevice(String serialDevice) {
        this.serialDevice = serialDevice;
    }

    public Instant getActivationDate() {
        return this.activationDate;
    }

    public Serial activationDate(Instant activationDate) {
        this.setActivationDate(activationDate);
        return this;
    }

    public void setActivationDate(Instant activationDate) {
        this.activationDate = activationDate;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Serial)) {
            return false;
        }
        return getId() != null && getId().equals(((Serial) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Serial{" +
            "id=" + getId() +
            ", serialDevice='" + getSerialDevice() + "'" +
            ", activationDate='" + getActivationDate() + "'" +
            "}";
    }
}
