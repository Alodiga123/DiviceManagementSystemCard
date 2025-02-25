package com.alodiga.rfidscanner.web.rest;

import com.alodiga.rfidscanner.repository.SerialRepository;
import com.alodiga.rfidscanner.service.SerialQueryService;
import com.alodiga.rfidscanner.service.SerialService;
import com.alodiga.rfidscanner.service.criteria.SerialCriteria;
import com.alodiga.rfidscanner.service.dto.SerialDTO;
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
 * REST controller for managing {@link com.alodiga.rfidscanner.domain.Serial}.
 */
@RestController
@RequestMapping("/api/serials")
public class SerialResource {

    private final Logger log = LoggerFactory.getLogger(SerialResource.class);

    private static final String ENTITY_NAME = "serial";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final SerialService serialService;

    private final SerialRepository serialRepository;

    private final SerialQueryService serialQueryService;

    public SerialResource(SerialService serialService, SerialRepository serialRepository, SerialQueryService serialQueryService) {
        this.serialService = serialService;
        this.serialRepository = serialRepository;
        this.serialQueryService = serialQueryService;
    }

    /**
     * {@code POST  /serials} : Create a new serial.
     *
     * @param serialDTO the serialDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new serialDTO, or with status {@code 400 (Bad Request)} if the serial has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<SerialDTO> createSerial(@RequestBody SerialDTO serialDTO) throws URISyntaxException {
        log.debug("REST request to save Serial : {}", serialDTO);
        if (serialDTO.getId() != null) {
            throw new BadRequestAlertException("A new serial cannot already have an ID", ENTITY_NAME, "idexists");
        }
        SerialDTO result = serialService.save(serialDTO);
        return ResponseEntity
            .created(new URI("/api/serials/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /serials/:id} : Updates an existing serial.
     *
     * @param id the id of the serialDTO to save.
     * @param serialDTO the serialDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated serialDTO,
     * or with status {@code 400 (Bad Request)} if the serialDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the serialDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<SerialDTO> updateSerial(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody SerialDTO serialDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Serial : {}, {}", id, serialDTO);
        if (serialDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, serialDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!serialRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        SerialDTO result = serialService.update(serialDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, serialDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /serials/:id} : Partial updates given fields of an existing serial, field will ignore if it is null
     *
     * @param id the id of the serialDTO to save.
     * @param serialDTO the serialDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated serialDTO,
     * or with status {@code 400 (Bad Request)} if the serialDTO is not valid,
     * or with status {@code 404 (Not Found)} if the serialDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the serialDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SerialDTO> partialUpdateSerial(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody SerialDTO serialDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Serial partially : {}, {}", id, serialDTO);
        if (serialDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, serialDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!serialRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SerialDTO> result = serialService.partialUpdate(serialDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, serialDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /serials} : get all the serials.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of serials in body.
     */
    @GetMapping("")
    public ResponseEntity<List<SerialDTO>> getAllSerials(
        SerialCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Serials by criteria: {}", criteria);

        Page<SerialDTO> page = serialQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /serials/count} : count all the serials.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countSerials(SerialCriteria criteria) {
        log.debug("REST request to count Serials by criteria: {}", criteria);
        return ResponseEntity.ok().body(serialQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /serials/:id} : get the "id" serial.
     *
     * @param id the id of the serialDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the serialDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SerialDTO> getSerial(@PathVariable("id") Long id) {
        log.debug("REST request to get Serial : {}", id);
        Optional<SerialDTO> serialDTO = serialService.findOne(id);
        return ResponseUtil.wrapOrNotFound(serialDTO);
    }

    /**
     * {@code DELETE  /serials/:id} : delete the "id" serial.
     *
     * @param id the id of the serialDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSerial(@PathVariable("id") Long id) {
        log.debug("REST request to delete Serial : {}", id);
        serialService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
