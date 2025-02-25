package com.alodiga.rfidscanner.service;

import com.alodiga.rfidscanner.domain.SessionSettings;
import com.alodiga.rfidscanner.repository.SessionSettingsRepository;
import com.alodiga.rfidscanner.service.dto.SessionSettingsDTO;
import com.alodiga.rfidscanner.service.mapper.SessionSettingsMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.alodiga.rfidscanner.domain.SessionSettings}.
 */
@Service
@Transactional
public class SessionSettingsService {

    private final Logger log = LoggerFactory.getLogger(SessionSettingsService.class);

    private final SessionSettingsRepository sessionSettingsRepository;

    private final SessionSettingsMapper sessionSettingsMapper;

    public SessionSettingsService(SessionSettingsRepository sessionSettingsRepository, SessionSettingsMapper sessionSettingsMapper) {
        this.sessionSettingsRepository = sessionSettingsRepository;
        this.sessionSettingsMapper = sessionSettingsMapper;
    }

    /**
     * Save a sessionSettings.
     *
     * @param sessionSettingsDTO the entity to save.
     * @return the persisted entity.
     */
    public SessionSettingsDTO save(SessionSettingsDTO sessionSettingsDTO) {
        log.debug("Request to save SessionSettings : {}", sessionSettingsDTO);
        SessionSettings sessionSettings = sessionSettingsMapper.toEntity(sessionSettingsDTO);
        sessionSettings = sessionSettingsRepository.save(sessionSettings);
        return sessionSettingsMapper.toDto(sessionSettings);
    }

    /**
     * Update a sessionSettings.
     *
     * @param sessionSettingsDTO the entity to save.
     * @return the persisted entity.
     */
    public SessionSettingsDTO update(SessionSettingsDTO sessionSettingsDTO) {
        log.debug("Request to update SessionSettings : {}", sessionSettingsDTO);
        SessionSettings sessionSettings = sessionSettingsMapper.toEntity(sessionSettingsDTO);
        sessionSettings = sessionSettingsRepository.save(sessionSettings);
        return sessionSettingsMapper.toDto(sessionSettings);
    }

    /**
     * Partially update a sessionSettings.
     *
     * @param sessionSettingsDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<SessionSettingsDTO> partialUpdate(SessionSettingsDTO sessionSettingsDTO) {
        log.debug("Request to partially update SessionSettings : {}", sessionSettingsDTO);

        return sessionSettingsRepository
            .findById(sessionSettingsDTO.getId())
            .map(existingSessionSettings -> {
                sessionSettingsMapper.partialUpdate(existingSessionSettings, sessionSettingsDTO);

                return existingSessionSettings;
            })
            .map(sessionSettingsRepository::save)
            .map(sessionSettingsMapper::toDto);
    }

    /**
     * Get all the sessionSettings.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<SessionSettingsDTO> findAll(Pageable pageable) {
        log.debug("Request to get all SessionSettings");
        return sessionSettingsRepository.findAll(pageable).map(sessionSettingsMapper::toDto);
    }

    /**
     * Get one sessionSettings by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<SessionSettingsDTO> findOne(Long id) {
        log.debug("Request to get SessionSettings : {}", id);
        return sessionSettingsRepository.findById(id).map(sessionSettingsMapper::toDto);
    }

    /**
     * Delete the sessionSettings by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete SessionSettings : {}", id);
        sessionSettingsRepository.deleteById(id);
    }
}
