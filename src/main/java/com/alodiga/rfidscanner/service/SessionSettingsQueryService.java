package com.alodiga.rfidscanner.service;

import com.alodiga.rfidscanner.domain.*; // for static metamodels
import com.alodiga.rfidscanner.domain.SessionSettings;
import com.alodiga.rfidscanner.repository.SessionSettingsRepository;
import com.alodiga.rfidscanner.service.criteria.SessionSettingsCriteria;
import com.alodiga.rfidscanner.service.dto.SessionSettingsDTO;
import com.alodiga.rfidscanner.service.mapper.SessionSettingsMapper;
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
 * Service for executing complex queries for {@link SessionSettings} entities in the database.
 * The main input is a {@link SessionSettingsCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link SessionSettingsDTO} or a {@link Page} of {@link SessionSettingsDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class SessionSettingsQueryService extends QueryService<SessionSettings> {

    private final Logger log = LoggerFactory.getLogger(SessionSettingsQueryService.class);

    private final SessionSettingsRepository sessionSettingsRepository;

    private final SessionSettingsMapper sessionSettingsMapper;

    public SessionSettingsQueryService(SessionSettingsRepository sessionSettingsRepository, SessionSettingsMapper sessionSettingsMapper) {
        this.sessionSettingsRepository = sessionSettingsRepository;
        this.sessionSettingsMapper = sessionSettingsMapper;
    }

    /**
     * Return a {@link List} of {@link SessionSettingsDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<SessionSettingsDTO> findByCriteria(SessionSettingsCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<SessionSettings> specification = createSpecification(criteria);
        return sessionSettingsMapper.toDto(sessionSettingsRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link SessionSettingsDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<SessionSettingsDTO> findByCriteria(SessionSettingsCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<SessionSettings> specification = createSpecification(criteria);
        return sessionSettingsRepository.findAll(specification, page).map(sessionSettingsMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(SessionSettingsCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<SessionSettings> specification = createSpecification(criteria);
        return sessionSettingsRepository.count(specification);
    }

    /**
     * Function to convert {@link SessionSettingsCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<SessionSettings> createSpecification(SessionSettingsCriteria criteria) {
        Specification<SessionSettings> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), SessionSettings_.id));
            }
            if (criteria.getSessionTimelongHours() != null) {
                specification =
                    specification.and(buildRangeSpecification(criteria.getSessionTimelongHours(), SessionSettings_.sessionTimelongHours));
            }
        }
        return specification;
    }
}
