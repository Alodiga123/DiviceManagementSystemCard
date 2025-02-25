package com.alodiga.rfidscanner.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A SessionSettings.
 */
@Entity
@Table(name = "session_settings")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SessionSettings implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Column(name = "session_timelong_hours")
    private Integer sessionTimelongHours;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public SessionSettings id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getSessionTimelongHours() {
        return this.sessionTimelongHours;
    }

    public SessionSettings sessionTimelongHours(Integer sessionTimelongHours) {
        this.setSessionTimelongHours(sessionTimelongHours);
        return this;
    }

    public void setSessionTimelongHours(Integer sessionTimelongHours) {
        this.sessionTimelongHours = sessionTimelongHours;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SessionSettings)) {
            return false;
        }
        return getId() != null && getId().equals(((SessionSettings) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SessionSettings{" +
            "id=" + getId() +
            ", sessionTimelongHours=" + getSessionTimelongHours() +
            "}";
    }
}
