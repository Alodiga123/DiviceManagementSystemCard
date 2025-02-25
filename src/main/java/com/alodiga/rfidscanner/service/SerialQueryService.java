package com.alodiga.rfidscanner.service;

import com.alodiga.rfidscanner.domain.*; // for static metamodels
import com.alodiga.rfidscanner.domain.Serial;
import com.alodiga.rfidscanner.repository.SerialRepository;
import com.alodiga.rfidscanner.service.criteria.SerialCriteria;
import com.alodiga.rfidscanner.service.dto.SerialDTO;
import com.alodiga.rfidscanner.service.mapper.SerialMapper;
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
 * Service for executing complex queries for {@link Serial} entities in the database.
 * The main input is a {@link SerialCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link SerialDTO} or a {@link Page} of {@link SerialDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class SerialQueryService extends QueryService<Serial> {

    private final Logger log = LoggerFactory.getLogger(SerialQueryService.class);

    private final SerialRepository serialRepository;

    private final SerialMapper serialMapper;

    public SerialQueryService(SerialRepository serialRepository, SerialMapper serialMapper) {
        this.serialRepository = serialRepository;
        this.serialMapper = serialMapper;
    }

    /**
     * Return a {@link List} of {@link SerialDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<SerialDTO> findByCriteria(SerialCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<Serial> specification = createSpecification(criteria);
        return serialMapper.toDto(serialRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link SerialDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<SerialDTO> findByCriteria(SerialCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Serial> specification = createSpecification(criteria);
        return serialRepository.findAll(specification, page).map(serialMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(SerialCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Serial> specification = createSpecification(criteria);
        return serialRepository.count(specification);
    }

    /**
     * Function to convert {@link SerialCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Serial> createSpecification(SerialCriteria criteria) {
        Specification<Serial> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Serial_.id));
            }
            if (criteria.getSerialDevice() != null) {
                specification = specification.and(buildStringSpecification(criteria.getSerialDevice(), Serial_.serialDevice));
            }
            if (criteria.getActivationDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getActivationDate(), Serial_.activationDate));
            }
        }
        return specification;
    }
}
