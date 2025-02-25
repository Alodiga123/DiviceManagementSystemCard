package com.alodiga.rfidscanner.repository;

import com.alodiga.rfidscanner.domain.Serial;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Serial entity.
 */
@SuppressWarnings("unused")
@Repository
public interface SerialRepository extends JpaRepository<Serial, Long>, JpaSpecificationExecutor<Serial> {}
