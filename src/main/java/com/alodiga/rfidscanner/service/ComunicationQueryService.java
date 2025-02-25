package com.alodiga.rfidscanner.service;

import com.alodiga.rfidscanner.domain.*; // for static metamodels
import com.alodiga.rfidscanner.domain.Comunication;
import com.alodiga.rfidscanner.repository.ComunicationRepository;
import com.alodiga.rfidscanner.service.criteria.ComunicationCriteria;
import com.alodiga.rfidscanner.service.dto.ComunicationDTO;
import com.alodiga.rfidscanner.service.mapper.ComunicationMapper;
import jakarta.persistence.criteria.JoinType;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Comunication} entities in the database.
 * The main input is a {@link ComunicationCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link ComunicationDTO} or a {@link Page} of {@link ComunicationDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ComunicationQueryService extends QueryService<Comunication> {

    private final Logger log = LoggerFactory.getLogger(ComunicationQueryService.class);

    private final ComunicationRepository comunicationRepository;

    private final ComunicationMapper comunicationMapper;

    public ComunicationQueryService(ComunicationRepository comunicationRepository, ComunicationMapper comunicationMapper) {
        this.comunicationRepository = comunicationRepository;
        this.comunicationMapper = comunicationMapper;
    }

    /**
     * Return a {@link List} of {@link ComunicationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<ComunicationDTO> findByCriteria(ComunicationCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<Comunication> specification = createSpecification(criteria);
        return comunicationMapper.toDto(comunicationRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link ComunicationDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ComunicationDTO> findByCriteria(ComunicationCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Comunication> specification = createSpecification(criteria);
        return comunicationRepository.findAll(specification, page).map(comunicationMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ComunicationCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Comunication> specification = createSpecification(criteria);
        return comunicationRepository.count(specification);
    }

    /**
     * Function to convert {@link ComunicationCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Comunication> createSpecification(ComunicationCriteria criteria) {
        Specification<Comunication> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Comunication_.id));
            }
            if (criteria.getCardData() != null) {
                specification = specification.and(buildStringSpecification(criteria.getCardData(), Comunication_.cardData));
            }
            if (criteria.getCipher() != null) {
                specification = specification.and(buildStringSpecification(criteria.getCipher(), Comunication_.cipher));
            }
            if (criteria.getDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getDate(), Comunication_.date));
            }
            if (criteria.getSerialId() != null) {
                specification =
                    specification.and(
                        buildSpecification(criteria.getSerialId(), root -> root.join(Comunication_.serial, JoinType.LEFT).get(Serial_.id))
                    );
            }
            if (criteria.getSessionId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getSessionId(),
                            root -> root.join(Comunication_.session, JoinType.LEFT).get(Session_.id)
                        )
                    );
            }
        }
        return specification;
    }
}
