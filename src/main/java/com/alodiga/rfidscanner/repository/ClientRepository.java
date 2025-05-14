package com.alodiga.rfidscanner.repository;

import com.alodiga.rfidscanner.domain.Client;
import java.util.Optional;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Client entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ClientRepository extends JpaRepository<Client, Long>, JpaSpecificationExecutor<Client> {
    @Query("select ci FROM Client ci WHERE ci.nameClient = :nameClient")
    Optional<Client> findOneClient(@Param("nameClient") String nameClient);
}
