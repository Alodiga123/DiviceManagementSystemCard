package com.alodiga.rfidscanner.service;

import com.alodiga.rfidscanner.domain.Comunication;
import com.alodiga.rfidscanner.repository.ComunicationRepository;
import com.alodiga.rfidscanner.service.dto.ComunicationDTO;
import com.alodiga.rfidscanner.service.mapper.ComunicationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.alodiga.rfidscanner.domain.Comunication}.
 */
@Service
@Transactional
public class ComunicationService {

    private final Logger log = LoggerFactory.getLogger(ComunicationService.class);

    private final ComunicationRepository comunicationRepository;

    private final ComunicationMapper comunicationMapper;

    public ComunicationService(ComunicationRepository comunicationRepository, ComunicationMapper comunicationMapper) {
        this.comunicationRepository = comunicationRepository;
        this.comunicationMapper = comunicationMapper;
    }

    /**
     * Save a comunication.
     *
     * @param comunicationDTO the entity to save.
     * @return the persisted entity.
     */
    public ComunicationDTO save(ComunicationDTO comunicationDTO) {
        log.debug("Request to save Comunication : {}", comunicationDTO);
        Comunication comunication = comunicationMapper.toEntity(comunicationDTO);
        comunication = comunicationRepository.save(comunication);
        return comunicationMapper.toDto(comunication);
    }

    /**
     * Update a comunication.
     *
     * @param comunicationDTO the entity to save.
     * @return the persisted entity.
     */
    public ComunicationDTO update(ComunicationDTO comunicationDTO) {
        log.debug("Request to update Comunication : {}", comunicationDTO);
        Comunication comunication = comunicationMapper.toEntity(comunicationDTO);
        comunication = comunicationRepository.save(comunication);
        return comunicationMapper.toDto(comunication);
    }

    /**
     * Partially update a comunication.
     *
     * @param comunicationDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ComunicationDTO> partialUpdate(ComunicationDTO comunicationDTO) {
        log.debug("Request to partially update Comunication : {}", comunicationDTO);

        return comunicationRepository
            .findById(comunicationDTO.getId())
            .map(existingComunication -> {
                comunicationMapper.partialUpdate(existingComunication, comunicationDTO);

                return existingComunication;
            })
            .map(comunicationRepository::save)
            .map(comunicationMapper::toDto);
    }

    /**
     * Get all the comunications.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<ComunicationDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Comunications");
        return comunicationRepository.findAll(pageable).map(comunicationMapper::toDto);
    }

    /**
     * Get all the comunications with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<ComunicationDTO> findAllWithEagerRelationships(Pageable pageable) {
        return comunicationRepository.findAllWithEagerRelationships(pageable).map(comunicationMapper::toDto);
    }

    /**
     * Get one comunication by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ComunicationDTO> findOne(Long id) {
        log.debug("Request to get Comunication : {}", id);
        return comunicationRepository.findOneWithEagerRelationships(id).map(comunicationMapper::toDto);
    }

    /**
     * Delete the comunication by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Comunication : {}", id);
        comunicationRepository.deleteById(id);
    }
}
