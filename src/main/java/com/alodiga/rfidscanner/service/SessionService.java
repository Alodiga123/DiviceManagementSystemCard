package com.alodiga.rfidscanner.service;

import com.alodiga.rfidscanner.domain.Session;
import com.alodiga.rfidscanner.repository.SessionRepository;
import com.alodiga.rfidscanner.service.dto.SerialDTO;
import com.alodiga.rfidscanner.service.dto.SessionDTO;
import com.alodiga.rfidscanner.service.dto.SessionSettingsDTO;
import com.alodiga.rfidscanner.service.mapper.SessionMapper;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.alodiga.rfidscanner.domain.Session}.
 */
@Service
@Transactional
public class SessionService {

    private final Logger log = LoggerFactory.getLogger(SessionService.class);

    private final SessionRepository sessionRepository;

    private final SessionMapper sessionMapper;

    private final SessionSettingsService sessionSettingsService;

    public SessionService(SessionRepository sessionRepository, SessionMapper sessionMapper, SessionSettingsService sessionSettingsService) {
        this.sessionRepository = sessionRepository;
        this.sessionMapper = sessionMapper;
        this.sessionSettingsService = sessionSettingsService;
    }

    /**
     * Save a session.
     *
     * @param sessionDTO the entity to save.
     * @return the persisted entity.
     */
    public SessionDTO save(SessionDTO sessionDTO) {
        log.debug("Request to save Session : {}", sessionDTO);
        Session session = sessionMapper.toEntity(sessionDTO);
        session = sessionRepository.save(session);
        return sessionMapper.toDto(session);
    }

    /**
     * Update a session.
     *
     * @param sessionDTO the entity to save.
     * @return the persisted entity.
     */
    public SessionDTO update(SessionDTO sessionDTO) {
        log.debug("Request to update Session : {}", sessionDTO);
        Session session = sessionMapper.toEntity(sessionDTO);
        session = sessionRepository.save(session);
        return sessionMapper.toDto(session);
    }

    /**
     * Partially update a session.
     *
     * @param sessionDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<SessionDTO> partialUpdate(SessionDTO sessionDTO) {
        log.debug("Request to partially update Session : {}", sessionDTO);

        return sessionRepository
            .findById(sessionDTO.getId())
            .map(existingSession -> {
                sessionMapper.partialUpdate(existingSession, sessionDTO);

                return existingSession;
            })
            .map(sessionRepository::save)
            .map(sessionMapper::toDto);
    }

    /**
     * Get all the sessions.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<SessionDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Sessions");
        return sessionRepository.findAll(pageable).map(sessionMapper::toDto);
    }

    /**
     * Get all the sessions with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<SessionDTO> findAllWithEagerRelationships(Pageable pageable) {
        return sessionRepository.findAllWithEagerRelationships(pageable).map(sessionMapper::toDto);
    }

    /**
     * Get one session by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<SessionDTO> findOne(Long id) {
        log.debug("Request to get Session : {}", id);
        return sessionRepository.findOneWithEagerRelationships(id).map(sessionMapper::toDto);
    }

    /**
     * Delete the session by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Session : {}", id);
        sessionRepository.deleteById(id);
    }

    public SessionDTO createSession(SerialDTO serialDTO) {
        // Obtén el Instant actual
        Instant instant = Instant.now();

        // Convierte el Instant a LocalDateTime (usa la zona horaria por defecto)
        ZoneId zonaHoraria = ZoneId.systemDefault();
        LocalDateTime ldt = instant.atZone(zonaHoraria).toLocalDateTime();

        Optional<SessionSettingsDTO> timeAliveCheck = sessionSettingsService.findOne(1L);
        SessionSettingsDTO dataTime = timeAliveCheck.orElse(null);

        // Suma una hora específica
        LocalDateTime nuevaFecha = ldt.plusHours(dataTime.getSessionTimelongHours()); // Suma 1 hora

        // Convierte LocalDateTime de vuelta a Instant
        Instant nuevoInstant = nuevaFecha.atZone(zonaHoraria).toInstant();

        UUID uuidAleatorio = UUID.randomUUID();
        log.debug("Request to get all Sessions");
        SessionDTO toSave = new SessionDTO();

        toSave.setActiveUUID(instant);
        toSave.setSerial(serialDTO);
        toSave.setSesionUUID(uuidAleatorio);
        toSave.setValidUntil(nuevoInstant);

        SessionDTO result = save(toSave);

        return result;
    }

    @Transactional(readOnly = true)
    public Optional<SessionDTO> SessionCheck(String session) {
        log.debug("Request to get Session : {}", session);
        return sessionRepository.findOneSession(UUID.fromString(session)).map(sessionMapper::toDto);
    }
}
