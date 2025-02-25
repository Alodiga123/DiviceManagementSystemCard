package com.alodiga.rfidscanner.service;

import com.alodiga.rfidscanner.domain.*; // for static metamodels
import com.alodiga.rfidscanner.domain.Session;
import com.alodiga.rfidscanner.repository.SessionRepository;
import com.alodiga.rfidscanner.service.criteria.SessionCriteria;
import com.alodiga.rfidscanner.service.dto.SessionDTO;
import com.alodiga.rfidscanner.service.mapper.SessionMapper;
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
 * Service for executing complex queries for {@link Session} entities in the database.
 * The main input is a {@link SessionCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link SessionDTO} or a {@link Page} of {@link SessionDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class SessionQueryService extends QueryService<Session> {

    private final Logger log = LoggerFactory.getLogger(SessionQueryService.class);

    private final SessionRepository sessionRepository;

    private final SessionMapper sessionMapper;

    public SessionQueryService(SessionRepository sessionRepository, SessionMapper sessionMapper) {
        this.sessionRepository = sessionRepository;
        this.sessionMapper = sessionMapper;
    }

    /**
     * Return a {@link List} of {@link SessionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<SessionDTO> findByCriteria(SessionCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<Session> specification = createSpecification(criteria);
        return sessionMapper.toDto(sessionRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link SessionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<SessionDTO> findByCriteria(SessionCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Session> specification = createSpecification(criteria);
        return sessionRepository.findAll(specification, page).map(sessionMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(SessionCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Session> specification = createSpecification(criteria);
        return sessionRepository.count(specification);
    }

    /**
     * Function to convert {@link SessionCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Session> createSpecification(SessionCriteria criteria) {
        Specification<Session> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Session_.id));
            }
            if (criteria.getSesionUUID() != null) {
                specification = specification.and(buildSpecification(criteria.getSesionUUID(), Session_.sesionUUID));
            }
            if (criteria.getActiveUUID() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getActiveUUID(), Session_.activeUUID));
            }
            if (criteria.getValidUntil() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getValidUntil(), Session_.validUntil));
            }
            if (criteria.getSerialId() != null) {
                specification =
                    specification.and(
                        buildSpecification(criteria.getSerialId(), root -> root.join(Session_.serial, JoinType.LEFT).get(Serial_.id))
                    );
            }
        }
        return specification;
    }
}
