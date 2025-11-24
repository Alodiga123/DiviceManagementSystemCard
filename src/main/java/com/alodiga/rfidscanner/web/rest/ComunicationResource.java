package com.alodiga.rfidscanner.web.rest;

import com.alodiga.rfidscanner.domain.enumeration.HealthDevice;
import com.alodiga.rfidscanner.repository.ComunicationRepository;
import com.alodiga.rfidscanner.service.ComunicationQueryService;
import com.alodiga.rfidscanner.service.ComunicationService;
import com.alodiga.rfidscanner.service.DeviceService;
import com.alodiga.rfidscanner.service.SerialService;
import com.alodiga.rfidscanner.service.SessionService;
import com.alodiga.rfidscanner.service.criteria.ComunicationCriteria;
import com.alodiga.rfidscanner.service.dto.AskForTokenDTO;
import com.alodiga.rfidscanner.service.dto.CardAnalizedDTO;
import com.alodiga.rfidscanner.service.dto.ComunicationDTO;
import com.alodiga.rfidscanner.service.dto.DeviceDTO;
import com.alodiga.rfidscanner.service.dto.ResponseSessionToken;
import com.alodiga.rfidscanner.service.dto.SerialDTO;
import com.alodiga.rfidscanner.service.dto.SessionDTO;
import com.alodiga.rfidscanner.utils.ApiResponse;
import com.alodiga.rfidscanner.utils.IPValidator;
import com.alodiga.rfidscanner.utils.UUIDValidator;
import com.alodiga.rfidscanner.utils.cmsLoggin;
import com.alodiga.rfidscanner.utils.sendTransactionCMS;
import com.alodiga.rfidscanner.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing
 * {@link com.alodiga.rfidscanner.domain.Comunication}.
 */
@RestController
@RequestMapping("/api/comunications")
public class ComunicationResource {

    private final Logger log = LoggerFactory.getLogger(ComunicationResource.class);

    private static final String ENTITY_NAME = "comunication";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ComunicationService comunicationService;

    private final ComunicationRepository comunicationRepository;

    private final ComunicationQueryService comunicationQueryService;

    private final SerialService serialService;

    private final SessionService sessionService;

    private final DeviceResource deviceResource;

    private final DeviceService deviceService;

    public ComunicationResource(
        ComunicationService comunicationService,
        ComunicationRepository comunicationRepository,
        ComunicationQueryService comunicationQueryService,
        SerialService serialService,
        SessionService sessionService,
        DeviceResource deviceResource,
        DeviceService deviceService
    ) {
        this.comunicationService = comunicationService;
        this.comunicationRepository = comunicationRepository;
        this.comunicationQueryService = comunicationQueryService;
        this.serialService = serialService;
        this.sessionService = sessionService;
        this.deviceResource = deviceResource;
        this.deviceService = deviceService;
    }

    /**
     * {@code POST  /comunications} : Create a new comunication.
     *
     * @param comunicationDTO the comunicationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and
     * with body the new comunicationDTO, or with status
     * {@code 400 (Bad Request)} if the comunication has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ComunicationDTO> createComunication(@RequestBody ComunicationDTO comunicationDTO) throws URISyntaxException {
        log.debug("REST request to save Comunication : {}", comunicationDTO);
        if (comunicationDTO.getId() != null) {
            throw new BadRequestAlertException("A new comunication cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ComunicationDTO result = comunicationService.save(comunicationDTO);
        return ResponseEntity
            .created(new URI("/api/comunications/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /comunications/:id} : Updates an existing comunication.
     *
     * @param id the id of the comunicationDTO to save.
     * @param comunicationDTO the comunicationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with
     * body the updated comunicationDTO, or with status
     * {@code 400 (Bad Request)} if the comunicationDTO is not valid, or with
     * status {@code 500 (Internal Server Error)} if the comunicationDTO
     * couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ComunicationDTO> updateComunication(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ComunicationDTO comunicationDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Comunication : {}, {}", id, comunicationDTO);
        if (comunicationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, comunicationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!comunicationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ComunicationDTO result = comunicationService.update(comunicationDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, comunicationDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /comunications/:id} : Partial updates given fields of an
     * existing comunication, field will ignore if it is null
     *
     * @param id the id of the comunicationDTO to save.
     * @param comunicationDTO the comunicationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with
     * body the updated comunicationDTO, or with status
     * {@code 400 (Bad Request)} if the comunicationDTO is not valid, or with
     * status {@code 404 (Not Found)} if the comunicationDTO is not found, or
     * with status {@code 500 (Internal Server Error)} if the comunicationDTO
     * couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ComunicationDTO> partialUpdateComunication(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ComunicationDTO comunicationDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Comunication partially : {}, {}", id, comunicationDTO);
        if (comunicationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, comunicationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!comunicationRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ComunicationDTO> result = comunicationService.partialUpdate(comunicationDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, comunicationDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /comunications} : get all the comunications.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the
     * list of comunications in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ComunicationDTO>> getAllComunications(
        ComunicationCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Comunications by criteria: {}", criteria);

        Page<ComunicationDTO> page = comunicationQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /comunications/count} : count all the comunications.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the
     * count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countComunications(ComunicationCriteria criteria) {
        log.debug("REST request to count Comunications by criteria: {}", criteria);
        return ResponseEntity.ok().body(comunicationQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /comunications/:id} : get the "id" comunication.
     *
     * @param id the id of the comunicationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with
     * body the comunicationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ComunicationDTO> getComunication(@PathVariable("id") Long id) {
        log.debug("REST request to get Comunication : {}", id);
        Optional<ComunicationDTO> comunicationDTO = comunicationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(comunicationDTO);
    }

    /**
     * {@code DELETE  /comunications/:id} : delete the "id" comunication.
     *
     * @param id the id of the comunicationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComunication(@PathVariable("id") Long id) {
        log.debug("REST request to delete Comunication : {}", id);
        comunicationService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    @PostMapping("/get-session-token")
    public ResponseEntity<ApiResponse> getSessionToken(@RequestBody AskForTokenDTO askForTokenDTO) throws URISyntaxException {
        log.debug("REST request to save Comunication : {}", askForTokenDTO);
        IPValidator iPValidator = new IPValidator();
        ApiResponse apiResponse = new ApiResponse();
        String message = "";
        HttpStatus status = HttpStatus.BAD_REQUEST;
        if (!iPValidator.isValidIPv4(askForTokenDTO.getIp())) {
            message = "Invalid ip / ip invalida";
        }
        if (askForTokenDTO.getSerial().equals("")) {
            message = "Serial is empty / El serial esta vacio";
        }
        Optional<SerialDTO> deviceSerial = serialService.findSerial(askForTokenDTO.getSerial());
        SerialDTO dataDeviceSerial = deviceSerial.orElse(null);
        if (dataDeviceSerial == null) {
            message = "Intrusion alert this device didnt exists / Alerta de intrusion este dispostivo no existe";
        }
        if (message.equals("")) {
            SessionDTO dataSession = sessionService.createSession(dataDeviceSerial);
            ResponseSessionToken response = new ResponseSessionToken();
            response.setActiveTime(dataSession.getActiveUUID());
            response.setEndTime(dataSession.getValidUntil());
            response.setSesionToken(dataSession.getSesionUUID());
            status = status.OK;
            apiResponse.setData(response);
            message = "Logged correctly / Logueado correctamente";
            Optional<DeviceDTO> deviceCheck = deviceService.findDeviceBySerial(dataDeviceSerial.getSerialDevice());
            DeviceDTO deviceData = deviceCheck.orElse(null);
            deviceData.setDeviceHealth(HealthDevice.ACTIVE);
            deviceData.setFirstStartInDay(Instant.now().toString());
            deviceData.setLastIpUsed(askForTokenDTO.getIp());
            deviceData.setLastComunication("Logging...");

            deviceResource.updateDevice(deviceData.getId(), deviceData);
        }
        apiResponse.setMessage(message);
        apiResponse.setStatus(status);

        return ResponseEntity.status(status).body(apiResponse);
    }

    @PostMapping("/read-card")
    public ResponseEntity<ApiResponse> createComunication(@RequestBody CardAnalizedDTO cardAnalizedDTO) throws URISyntaxException {
        ApiResponse apiResponse = new ApiResponse();
        String message = "";
        HttpStatus status = HttpStatus.BAD_REQUEST;

        if (!UUIDValidator.isValidUUID(cardAnalizedDTO.getSessionUUID())) {
            message = "Invalid session token / token de sesion invalido ";
        }
        if (cardAnalizedDTO.getCardUID().equals("")) {
            message = "Invalid card data / Datos de tarjeta invalido";
        }
        if (cardAnalizedDTO.getCipher().equals("")) {
            message = "invalid cipher / cifrado invalido";
        }
        if (UUIDValidator.isValidUUID(cardAnalizedDTO.getSessionUUID())) {
            Optional<SessionDTO> sessionCheck = sessionService.SessionCheck(cardAnalizedDTO.getSessionUUID());
            SessionDTO sessionData = sessionCheck.orElse(null);
            if (sessionData == null) {
                message = "invalid session UUID maybe has expired / UUID de session invalido tal vez expiro";
            }
        } else {
            message = "invalid session token / token de sesion invalido";
        }

        if (message.equals("")) {
            Optional<SessionDTO> sessionCheck = sessionService.SessionCheck(cardAnalizedDTO.getSessionUUID());
            SessionDTO sessionData = sessionCheck.orElse(null);
            ComunicationDTO comunication = new ComunicationDTO();
            comunication.setCardData(cardAnalizedDTO.getCardUID());
            comunication.setCipher(cardAnalizedDTO.getCipher());
            comunication.setSession(sessionData);
            comunication.setDate(Instant.now());
            Optional<SerialDTO> serialDevice = serialService.findSerial(sessionData.getSerial().getSerialDevice());
            SerialDTO dataSerialDevice = serialDevice.orElse(null);
            comunication.setSerial(dataSerialDevice);
            ComunicationDTO result = comunicationService.save(comunication);
            message = "Card registered / Tarjeta registrada";
            apiResponse.setData(result);
            //ACA SE AGREGA TODO EL PROCESO INTERNO RELACIONADO AL PROCESAMIENTO DE LA TARJETA
            status = status.OK;

            //comunicacion con el DMS
            String serialDeviceToSend = dataSerialDevice.getSerialDevice().toString();
            String cardSerial = cardAnalizedDTO.getCardUID();
            try {
                String token_cms = cmsLoggin.authenticate();
                String cmsResponse = sendTransactionCMS.sendTransaction(token_cms, serialDeviceToSend, cardSerial);
                message = "[!!!!Ç]cms response sucessfully :" + cmsResponse;
            } catch (Exception e) {
                message = "failed to connect with cms / fallo la conexion con el cms";
            }
        }

        apiResponse.setMessage(message);
        apiResponse.setStatus(status);

        return ResponseEntity.status(status).body(apiResponse);
    }
}
//SerialService;
