package com.alodiga.rfidscanner.repository;

import com.alodiga.rfidscanner.domain.SessionSettings;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the SessionSettings entity.
 */
@SuppressWarnings("unused")
@Repository
public interface SessionSettingsRepository extends JpaRepository<SessionSettings, Long>, JpaSpecificationExecutor<SessionSettings> {}
