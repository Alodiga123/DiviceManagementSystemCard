package com.alodiga.rfidscanner.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Session.
 */
@Entity
@Table(name = "session")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Session implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Column(name = "sesion_uuid")
    private UUID sesionUUID;

    @Column(name = "active_uuid")
    private Instant activeUUID;

    @Column(name = "valid_until")
    private Instant validUntil;

    @ManyToOne(fetch = FetchType.LAZY)
    private Serial serial;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Session id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UUID getSesionUUID() {
        return this.sesionUUID;
    }

    public Session sesionUUID(UUID sesionUUID) {
        this.setSesionUUID(sesionUUID);
        return this;
    }

    public void setSesionUUID(UUID sesionUUID) {
        this.sesionUUID = sesionUUID;
    }

    public Instant getActiveUUID() {
        return this.activeUUID;
    }

    public Session activeUUID(Instant activeUUID) {
        this.setActiveUUID(activeUUID);
        return this;
    }

    public void setActiveUUID(Instant activeUUID) {
        this.activeUUID = activeUUID;
    }

    public Instant getValidUntil() {
        return this.validUntil;
    }

    public Session validUntil(Instant validUntil) {
        this.setValidUntil(validUntil);
        return this;
    }

    public void setValidUntil(Instant validUntil) {
        this.validUntil = validUntil;
    }

    public Serial getSerial() {
        return this.serial;
    }

    public void setSerial(Serial serial) {
        this.serial = serial;
    }

    public Session serial(Serial serial) {
        this.setSerial(serial);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Session)) {
            return false;
        }
        return getId() != null && getId().equals(((Session) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Session{" +
            "id=" + getId() +
            ", sesionUUID='" + getSesionUUID() + "'" +
            ", activeUUID='" + getActiveUUID() + "'" +
            ", validUntil='" + getValidUntil() + "'" +
            "}";
    }
}
