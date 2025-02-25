package com.alodiga.rfidscanner.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.alodiga.rfidscanner.domain.SessionSettings} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SessionSettingsDTO implements Serializable {

    private Long id;

    private Integer sessionTimelongHours;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getSessionTimelongHours() {
        return sessionTimelongHours;
    }

    public void setSessionTimelongHours(Integer sessionTimelongHours) {
        this.sessionTimelongHours = sessionTimelongHours;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SessionSettingsDTO)) {
            return false;
        }

        SessionSettingsDTO sessionSettingsDTO = (SessionSettingsDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, sessionSettingsDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SessionSettingsDTO{" +
            "id=" + getId() +
            ", sessionTimelongHours=" + getSessionTimelongHours() +
            "}";
    }
}
