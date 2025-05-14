package com.alodiga.rfidscanner.repository;

import com.alodiga.rfidscanner.domain.Serial;
import java.util.Optional;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Serial entity.
 */
@SuppressWarnings("unused")
@Repository
public interface SerialRepository extends JpaRepository<Serial, Long>, JpaSpecificationExecutor<Serial> {
    @Query("select ci FROM Serial ci WHERE ci.serialDevice = :serialDevice")
    Optional<Serial> findOneSerial(@Param("serialDevice") String serialDevice);
}
