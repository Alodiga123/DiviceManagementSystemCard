package com.alodiga.rfidscanner.repository;

import com.alodiga.rfidscanner.domain.Session;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Session entity.
 */
@Repository
public interface SessionRepository extends JpaRepository<Session, Long>, JpaSpecificationExecutor<Session> {
    default Optional<Session> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Session> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Session> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select session from Session session left join fetch session.serial",
        countQuery = "select count(session) from Session session"
    )
    Page<Session> findAllWithToOneRelationships(Pageable pageable);

    @Query("select session from Session session left join fetch session.serial")
    List<Session> findAllWithToOneRelationships();

    @Query("select session from Session session left join fetch session.serial where session.id =:id")
    Optional<Session> findOneWithToOneRelationships(@Param("id") Long id);

    @Query("select ci FROM Session ci WHERE ci.sesionUUID = :sesionUUID")
    Optional<Session> findOneSession(@Param("sesionUUID") UUID sesionUUID);
}
