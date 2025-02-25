package com.alodiga.rfidscanner.web.rest;

import com.alodiga.rfidscanner.repository.SessionSettingsRepository;
import com.alodiga.rfidscanner.service.SessionSettingsQueryService;
import com.alodiga.rfidscanner.service.SessionSettingsService;
import com.alodiga.rfidscanner.service.criteria.SessionSettingsCriteria;
import com.alodiga.rfidscanner.service.dto.SessionSettingsDTO;
import com.alodiga.rfidscanner.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.alodiga.rfidscanner.domain.SessionSettings}.
 */
@RestController
@RequestMapping("/api/session-settings")
public class SessionSettingsResource {

    private final Logger log = LoggerFactory.getLogger(SessionSettingsResource.class);

    private static final String ENTITY_NAME = "sessionSettings";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final SessionSettingsService sessionSettingsService;

    private final SessionSettingsRepository sessionSettingsRepository;

    private final SessionSettingsQueryService sessionSettingsQueryService;

    public SessionSettingsResource(
        SessionSettingsService sessionSettingsService,
        SessionSettingsRepository sessionSettingsRepository,
        SessionSettingsQueryService sessionSettingsQueryService
    ) {
        this.sessionSettingsService = sessionSettingsService;
        this.sessionSettingsRepository = sessionSettingsRepository;
        this.sessionSettingsQueryService = sessionSettingsQueryService;
    }

    /**
     * {@code POST  /session-settings} : Create a new sessionSettings.
     *
     * @param sessionSettingsDTO the sessionSettingsDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new sessionSettingsDTO, or with status {@code 400 (Bad Request)} if the sessionSettings has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<SessionSettingsDTO> createSessionSettings(@RequestBody SessionSettingsDTO sessionSettingsDTO)
        throws URISyntaxException {
        log.debug("REST request to save SessionSettings : {}", sessionSettingsDTO);
        if (sessionSettingsDTO.getId() != null) {
            throw new BadRequestAlertException("A new sessionSettings cannot already have an ID", ENTITY_NAME, "idexists");
        }
        SessionSettingsDTO result = sessionSettingsService.save(sessionSettingsDTO);
        return ResponseEntity
            .created(new URI("/api/session-settings/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /session-settings/:id} : Updates an existing sessionSettings.
     *
     * @param id the id of the sessionSettingsDTO to save.
     * @param sessionSettingsDTO the sessionSettingsDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated sessionSettingsDTO,
     * or with status {@code 400 (Bad Request)} if the sessionSettingsDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the sessionSettingsDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<SessionSettingsDTO> updateSessionSettings(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody SessionSettingsDTO sessionSettingsDTO
    ) throws URISyntaxException {
        log.debug("REST request to update SessionSettings : {}, {}", id, sessionSettingsDTO);
        if (sessionSettingsDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, sessionSettingsDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!sessionSettingsRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        SessionSettingsDTO result = sessionSettingsService.update(sessionSettingsDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, sessionSettingsDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /session-settings/:id} : Partial updates given fields of an existing sessionSettings, field will ignore if it is null
     *
     * @param id the id of the sessionSettingsDTO to save.
     * @param sessionSettingsDTO the sessionSettingsDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated sessionSettingsDTO,
     * or with status {@code 400 (Bad Request)} if the sessionSettingsDTO is not valid,
     * or with status {@code 404 (Not Found)} if the sessionSettingsDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the sessionSettingsDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SessionSettingsDTO> partialUpdateSessionSettings(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody SessionSettingsDTO sessionSettingsDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update SessionSettings partially : {}, {}", id, sessionSettingsDTO);
        if (sessionSettingsDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, sessionSettingsDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!sessionSettingsRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SessionSettingsDTO> result = sessionSettingsService.partialUpdate(sessionSettingsDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, sessionSettingsDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /session-settings} : get all the sessionSettings.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of sessionSettings in body.
     */
    @GetMapping("")
    public ResponseEntity<List<SessionSettingsDTO>> getAllSessionSettings(
        SessionSettingsCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get SessionSettings by criteria: {}", criteria);

        Page<SessionSettingsDTO> page = sessionSettingsQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /session-settings/count} : count all the sessionSettings.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countSessionSettings(SessionSettingsCriteria criteria) {
        log.debug("REST request to count SessionSettings by criteria: {}", criteria);
        return ResponseEntity.ok().body(sessionSettingsQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /session-settings/:id} : get the "id" sessionSettings.
     *
     * @param id the id of the sessionSettingsDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the sessionSettingsDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SessionSettingsDTO> getSessionSettings(@PathVariable("id") Long id) {
        log.debug("REST request to get SessionSettings : {}", id);
        Optional<SessionSettingsDTO> sessionSettingsDTO = sessionSettingsService.findOne(id);
        return ResponseUtil.wrapOrNotFound(sessionSettingsDTO);
    }

    /**
     * {@code DELETE  /session-settings/:id} : delete the "id" sessionSettings.
     *
     * @param id the id of the sessionSettingsDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSessionSettings(@PathVariable("id") Long id) {
        log.debug("REST request to delete SessionSettings : {}", id);
        sessionSettingsService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
