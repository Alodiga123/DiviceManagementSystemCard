package com.alodiga.rfidscanner.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Comunication.
 */
@Entity
@Table(name = "comunication")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Comunication implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Column(name = "card_data")
    private String cardData;

    @Column(name = "cipher")
    private String cipher;

    @Column(name = "date")
    private Instant date;

    @ManyToOne(fetch = FetchType.LAZY)
    private Serial serial;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "serial" }, allowSetters = true)
    private Session session;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Comunication id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCardData() {
        return this.cardData;
    }

    public Comunication cardData(String cardData) {
        this.setCardData(cardData);
        return this;
    }

    public void setCardData(String cardData) {
        this.cardData = cardData;
    }

    public String getCipher() {
        return this.cipher;
    }

    public Comunication cipher(String cipher) {
        this.setCipher(cipher);
        return this;
    }

    public void setCipher(String cipher) {
        this.cipher = cipher;
    }

    public Instant getDate() {
        return this.date;
    }

    public Comunication date(Instant date) {
        this.setDate(date);
        return this;
    }

    public void setDate(Instant date) {
        this.date = date;
    }

    public Serial getSerial() {
        return this.serial;
    }

    public void setSerial(Serial serial) {
        this.serial = serial;
    }

    public Comunication serial(Serial serial) {
        this.setSerial(serial);
        return this;
    }

    public Session getSession() {
        return this.session;
    }

    public void setSession(Session session) {
        this.session = session;
    }

    public Comunication session(Session session) {
        this.setSession(session);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Comunication)) {
            return false;
        }
        return getId() != null && getId().equals(((Comunication) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Comunication{" +
            "id=" + getId() +
            ", cardData='" + getCardData() + "'" +
            ", cipher='" + getCipher() + "'" +
            ", date='" + getDate() + "'" +
            "}";
    }
}
