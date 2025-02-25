package com.alodiga.rfidscanner.service;

import com.alodiga.rfidscanner.domain.*; // for static metamodels
import com.alodiga.rfidscanner.domain.Device;
import com.alodiga.rfidscanner.repository.DeviceRepository;
import com.alodiga.rfidscanner.service.criteria.DeviceCriteria;
import com.alodiga.rfidscanner.service.dto.DeviceDTO;
import com.alodiga.rfidscanner.service.mapper.DeviceMapper;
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
 * Service for executing complex queries for {@link Device} entities in the database.
 * The main input is a {@link DeviceCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link DeviceDTO} or a {@link Page} of {@link DeviceDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class DeviceQueryService extends QueryService<Device> {

    private final Logger log = LoggerFactory.getLogger(DeviceQueryService.class);

    private final DeviceRepository deviceRepository;

    private final DeviceMapper deviceMapper;

    public DeviceQueryService(DeviceRepository deviceRepository, DeviceMapper deviceMapper) {
        this.deviceRepository = deviceRepository;
        this.deviceMapper = deviceMapper;
    }

    /**
     * Return a {@link List} of {@link DeviceDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<DeviceDTO> findByCriteria(DeviceCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<Device> specification = createSpecification(criteria);
        return deviceMapper.toDto(deviceRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link DeviceDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<DeviceDTO> findByCriteria(DeviceCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Device> specification = createSpecification(criteria);
        return deviceRepository.findAll(specification, page).map(deviceMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(DeviceCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Device> specification = createSpecification(criteria);
        return deviceRepository.count(specification);
    }

    /**
     * Function to convert {@link DeviceCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Device> createSpecification(DeviceCriteria criteria) {
        Specification<Device> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Device_.id));
            }
            if (criteria.getLastComunication() != null) {
                specification = specification.and(buildStringSpecification(criteria.getLastComunication(), Device_.lastComunication));
            }
            if (criteria.getLastIpUsed() != null) {
                specification = specification.and(buildStringSpecification(criteria.getLastIpUsed(), Device_.lastIpUsed));
            }
            if (criteria.getFirstStartInDay() != null) {
                specification = specification.and(buildStringSpecification(criteria.getFirstStartInDay(), Device_.firstStartInDay));
            }
            if (criteria.getLastStartInDay() != null) {
                specification = specification.and(buildStringSpecification(criteria.getLastStartInDay(), Device_.lastStartInDay));
            }
            if (criteria.getDeviceHealth() != null) {
                specification = specification.and(buildSpecification(criteria.getDeviceHealth(), Device_.deviceHealth));
            }
            if (criteria.getClientId() != null) {
                specification =
                    specification.and(
                        buildSpecification(criteria.getClientId(), root -> root.join(Device_.client, JoinType.LEFT).get(Client_.id))
                    );
            }
            if (criteria.getSerialId() != null) {
                specification =
                    specification.and(
                        buildSpecification(criteria.getSerialId(), root -> root.join(Device_.serial, JoinType.LEFT).get(Serial_.id))
                    );
            }
        }
        return specification;
    }
}
