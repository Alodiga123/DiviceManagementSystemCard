package com.alodiga.rfidscanner.repository;

import com.alodiga.rfidscanner.domain.Comunication;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Comunication entity.
 */
@Repository
public interface ComunicationRepository extends JpaRepository<Comunication, Long>, JpaSpecificationExecutor<Comunication> {
    default Optional<Comunication> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Comunication> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Comunication> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select comunication from Comunication comunication left join fetch comunication.serial left join fetch comunication.session",
        countQuery = "select count(comunication) from Comunication comunication"
    )
    Page<Comunication> findAllWithToOneRelationships(Pageable pageable);

    @Query("select comunication from Comunication comunication left join fetch comunication.serial left join fetch comunication.session")
    List<Comunication> findAllWithToOneRelationships();

    @Query(
        "select comunication from Comunication comunication left join fetch comunication.serial left join fetch comunication.session where comunication.id =:id"
    )
    Optional<Comunication> findOneWithToOneRelationships(@Param("id") Long id);
}
