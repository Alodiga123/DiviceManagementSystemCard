package com.alodiga.rfidscanner.web.rest;

import com.alodiga.rfidscanner.domain.enumeration.HealthDevice;
import com.alodiga.rfidscanner.repository.DeviceRepository;
import com.alodiga.rfidscanner.service.ClientService;
import com.alodiga.rfidscanner.service.DeviceQueryService;
import com.alodiga.rfidscanner.service.DeviceService;
import com.alodiga.rfidscanner.service.SerialService;
import com.alodiga.rfidscanner.service.criteria.DeviceCriteria;
import com.alodiga.rfidscanner.service.dto.ClientDTO;
import com.alodiga.rfidscanner.service.dto.DeviceDTO;
import com.alodiga.rfidscanner.service.dto.RegisterDevice;
import com.alodiga.rfidscanner.service.dto.SerialDTO;
import com.alodiga.rfidscanner.utils.ApiResponse;
import com.alodiga.rfidscanner.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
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
 * REST controller for managing {@link com.alodiga.rfidscanner.domain.Device}.
 */
@RestController
@RequestMapping("/api/devices")
public class DeviceResource {

    private final Logger log = LoggerFactory.getLogger(DeviceResource.class);

    private static final String ENTITY_NAME = "device";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final DeviceService deviceService;

    private final DeviceRepository deviceRepository;

    private final DeviceQueryService deviceQueryService;

    private final ClientService clientService;

    private final SerialService serialService;

    private final ClientResource clientResource;

    public DeviceResource(
        DeviceService deviceService,
        DeviceRepository deviceRepository,
        DeviceQueryService deviceQueryService,
        ClientService clientService,
        SerialService serialService,
        ClientResource clientResource
    ) {
        this.deviceService = deviceService;
        this.deviceRepository = deviceRepository;
        this.deviceQueryService = deviceQueryService;
        this.clientService = clientService;
        this.serialService = serialService;
        this.clientResource = clientResource;
    }

    /**
     * {@code POST  /devices} : Create a new device.
     *
     * @param deviceDTO the deviceDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new deviceDTO, or with status {@code 400 (Bad Request)} if the device has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DeviceDTO> createDevice(@RequestBody DeviceDTO deviceDTO) throws URISyntaxException {
        log.debug("REST request to save Device : {}", deviceDTO);
        if (deviceDTO.getId() != null) {
            throw new BadRequestAlertException("A new device cannot already have an ID", ENTITY_NAME, "idexists");
        }
        DeviceDTO result = deviceService.save(deviceDTO);
        return ResponseEntity
            .created(new URI("/api/devices/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /devices/:id} : Updates an existing device.
     *
     * @param id the id of the deviceDTO to save.
     * @param deviceDTO the deviceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated deviceDTO,
     * or with status {@code 400 (Bad Request)} if the deviceDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the deviceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DeviceDTO> updateDevice(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DeviceDTO deviceDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Device : {}, {}", id, deviceDTO);
        if (deviceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, deviceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!deviceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        DeviceDTO result = deviceService.update(deviceDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, deviceDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /devices/:id} : Partial updates given fields of an existing device, field will ignore if it is null
     *
     * @param id the id of the deviceDTO to save.
     * @param deviceDTO the deviceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated deviceDTO,
     * or with status {@code 400 (Bad Request)} if the deviceDTO is not valid,
     * or with status {@code 404 (Not Found)} if the deviceDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the deviceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DeviceDTO> partialUpdateDevice(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DeviceDTO deviceDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Device partially : {}, {}", id, deviceDTO);
        if (deviceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, deviceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!deviceRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DeviceDTO> result = deviceService.partialUpdate(deviceDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, deviceDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /devices} : get all the devices.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of devices in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DeviceDTO>> getAllDevices(
        DeviceCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Devices by criteria: {}", criteria);

        Page<DeviceDTO> page = deviceQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /devices/count} : count all the devices.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countDevices(DeviceCriteria criteria) {
        log.debug("REST request to count Devices by criteria: {}", criteria);
        return ResponseEntity.ok().body(deviceQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /devices/:id} : get the "id" device.
     *
     * @param id the id of the deviceDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the deviceDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DeviceDTO> getDevice(@PathVariable("id") Long id) {
        log.debug("REST request to get Device : {}", id);
        Optional<DeviceDTO> deviceDTO = deviceService.findOne(id);
        return ResponseUtil.wrapOrNotFound(deviceDTO);
    }

    /**
     * {@code DELETE  /devices/:id} : delete the "id" device.
     *
     * @param id the id of the deviceDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDevice(@PathVariable("id") Long id) {
        log.debug("REST request to delete Device : {}", id);
        deviceService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    @PostMapping("device-register")
    public ResponseEntity<ApiResponse> deviceRegister(@RequestBody RegisterDevice registerDevice) throws URISyntaxException {
        ApiResponse apiResponse = new ApiResponse();
        String message = "";
        HttpStatus status = HttpStatus.BAD_REQUEST;

        Optional<ClientDTO> checkClient = clientService.findAClient(registerDevice.getClient());
        ClientDTO dataClient = checkClient.orElse(null);

        Optional<SerialDTO> checkSerial = serialService.findSerial(registerDevice.getSerial());
        SerialDTO dataSerial = checkSerial.orElse(null);

        if (registerDevice.getClient().equals("")) {
            message = "client cant be empty / el cliente no puede estar vacio";
        }
        if (dataClient == null) {
            message = "This client didnt exist / Este cliente no existe ";
        }
        if (dataSerial != null) {
            message = "This device is already registered to a client / Este dispositivo ya se encuentra registrado";
        }
        if (message.equals("")) {
            DeviceDTO toSave = new DeviceDTO();
            dataClient.setDevicesAsociated(dataClient.getDevicesAsociated() + 1);
            clientResource.updateClient(dataClient.getId(), dataClient);
            toSave.setClient(dataClient);
            toSave.setDeviceHealth(HealthDevice.ACTIVE);
            toSave.setFirstStartInDay("---");
            toSave.setLastComunication("---");
            toSave.setLastIpUsed("---");
            toSave.setLastStartInDay("---");
            SerialDTO createSerial = new SerialDTO();
            Instant time = Instant.now();
            createSerial.setSerialDevice(registerDevice.getSerial());
            createSerial.setActivationDate(time);
            //================

            SerialDTO serialDevice = serialService.save(createSerial);
            toSave.setSerial(serialDevice);
            DeviceDTO result = deviceService.save(toSave);

            apiResponse.setData(result);
            status = status.OK;
            message = "Device registered / Dispositivo registrado";
        }
        apiResponse.setMessage(message);
        apiResponse.setStatus(status);

        return ResponseEntity.status(status).body(apiResponse);
    }
}
