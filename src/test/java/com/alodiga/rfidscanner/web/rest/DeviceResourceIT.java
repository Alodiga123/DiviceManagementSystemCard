//package com.alodiga.rfidscanner.web.rest;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.hamcrest.Matchers.hasItem;
//import static org.mockito.Mockito.*;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//import com.alodiga.rfidscanner.IntegrationTest;
//import com.alodiga.rfidscanner.domain.Client;
//import com.alodiga.rfidscanner.domain.Device;
//import com.alodiga.rfidscanner.domain.Serial;
//import com.alodiga.rfidscanner.domain.enumeration.HealthDevice;
//import com.alodiga.rfidscanner.repository.DeviceRepository;
//import com.alodiga.rfidscanner.service.DeviceService;
//import com.alodiga.rfidscanner.service.dto.DeviceDTO;
//import com.alodiga.rfidscanner.service.mapper.DeviceMapper;
//import jakarta.persistence.EntityManager;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Random;
//import java.util.concurrent.atomic.AtomicLong;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.Pageable;
//import org.springframework.http.MediaType;
//import org.springframework.security.test.context.support.WithMockUser;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.transaction.annotation.Transactional;
//
///**
// * Integration tests for the {@link DeviceResource} REST controller.
// */
//@IntegrationTest
//@ExtendWith(MockitoExtension.class)
//@AutoConfigureMockMvc
//@WithMockUser
//class DeviceResourceIT {
//
//    private static final String DEFAULT_LAST_COMUNICATION = "AAAAAAAAAA";
//    private static final String UPDATED_LAST_COMUNICATION = "BBBBBBBBBB";
//
//    private static final String DEFAULT_LAST_IP_USED = "AAAAAAAAAA";
//    private static final String UPDATED_LAST_IP_USED = "BBBBBBBBBB";
//
//    private static final String DEFAULT_FIRST_START_IN_DAY = "AAAAAAAAAA";
//    private static final String UPDATED_FIRST_START_IN_DAY = "BBBBBBBBBB";
//
//    private static final String DEFAULT_LAST_START_IN_DAY = "AAAAAAAAAA";
//    private static final String UPDATED_LAST_START_IN_DAY = "BBBBBBBBBB";
//
//    private static final HealthDevice DEFAULT_DEVICE_HEALTH = HealthDevice.ACTIVE;
//    private static final HealthDevice UPDATED_DEVICE_HEALTH = HealthDevice.REGULAR;
//
//    private static final String ENTITY_API_URL = "/api/devices";
//    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";
//
//    private static Random random = new Random();
//    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
//
//    @Autowired
//    private DeviceRepository deviceRepository;
//
//    @Mock
//    private DeviceRepository deviceRepositoryMock;
//
//    @Autowired
//    private DeviceMapper deviceMapper;
//
//    @Mock
//    private DeviceService deviceServiceMock;
//
//    @Autowired
//    private EntityManager em;
//
//    @Autowired
//    private MockMvc restDeviceMockMvc;
//
//    private Device device;
//
//    /**
//     * Create an entity for this test.
//     *
//     * This is a static method, as tests for other entities might also need it,
//     * if they test an entity which requires the current entity.
//     */
//    public static Device createEntity(EntityManager em) {
//        Device device = new Device()
//            .lastComunication(DEFAULT_LAST_COMUNICATION)
//            .lastIpUsed(DEFAULT_LAST_IP_USED)
//            .firstStartInDay(DEFAULT_FIRST_START_IN_DAY)
//            .lastStartInDay(DEFAULT_LAST_START_IN_DAY)
//            .deviceHealth(DEFAULT_DEVICE_HEALTH);
//        return device;
//    }
//
//    /**
//     * Create an updated entity for this test.
//     *
//     * This is a static method, as tests for other entities might also need it,
//     * if they test an entity which requires the current entity.
//     */
//    public static Device createUpdatedEntity(EntityManager em) {
//        Device device = new Device()
//            .lastComunication(UPDATED_LAST_COMUNICATION)
//            .lastIpUsed(UPDATED_LAST_IP_USED)
//            .firstStartInDay(UPDATED_FIRST_START_IN_DAY)
//            .lastStartInDay(UPDATED_LAST_START_IN_DAY)
//            .deviceHealth(UPDATED_DEVICE_HEALTH);
//        return device;
//    }
//
//    @BeforeEach
//    public void initTest() {
//        device = createEntity(em);
//    }
//
//    @Test
//    @Transactional
//    void createDevice() throws Exception {
//        int databaseSizeBeforeCreate = deviceRepository.findAll().size();
//        // Create the Device
//        DeviceDTO deviceDTO = deviceMapper.toDto(device);
//        restDeviceMockMvc
//            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(deviceDTO)))
//            .andExpect(status().isCreated());
//
//        // Validate the Device in the database
//        List<Device> deviceList = deviceRepository.findAll();
//        assertThat(deviceList).hasSize(databaseSizeBeforeCreate + 1);
//        Device testDevice = deviceList.get(deviceList.size() - 1);
//        assertThat(testDevice.getLastComunication()).isEqualTo(DEFAULT_LAST_COMUNICATION);
//        assertThat(testDevice.getLastIpUsed()).isEqualTo(DEFAULT_LAST_IP_USED);
//        assertThat(testDevice.getFirstStartInDay()).isEqualTo(DEFAULT_FIRST_START_IN_DAY);
//        assertThat(testDevice.getLastStartInDay()).isEqualTo(DEFAULT_LAST_START_IN_DAY);
//        assertThat(testDevice.getDeviceHealth()).isEqualTo(DEFAULT_DEVICE_HEALTH);
//    }
//
//    @Test
//    @Transactional
//    void createDeviceWithExistingId() throws Exception {
//        // Create the Device with an existing ID
//        device.setId(1L);
//        DeviceDTO deviceDTO = deviceMapper.toDto(device);
//
//        int databaseSizeBeforeCreate = deviceRepository.findAll().size();
//
//        // An entity with an existing ID cannot be created, so this API call must fail
//        restDeviceMockMvc
//            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(deviceDTO)))
//            .andExpect(status().isBadRequest());
//
//        // Validate the Device in the database
//        List<Device> deviceList = deviceRepository.findAll();
//        assertThat(deviceList).hasSize(databaseSizeBeforeCreate);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevices() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList
//        restDeviceMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.[*].id").value(hasItem(device.getId().intValue())))
//            .andExpect(jsonPath("$.[*].lastComunication").value(hasItem(DEFAULT_LAST_COMUNICATION)))
//            .andExpect(jsonPath("$.[*].lastIpUsed").value(hasItem(DEFAULT_LAST_IP_USED)))
//            .andExpect(jsonPath("$.[*].firstStartInDay").value(hasItem(DEFAULT_FIRST_START_IN_DAY)))
//            .andExpect(jsonPath("$.[*].lastStartInDay").value(hasItem(DEFAULT_LAST_START_IN_DAY)))
//            .andExpect(jsonPath("$.[*].deviceHealth").value(hasItem(DEFAULT_DEVICE_HEALTH.toString())));
//    }
//
//    @SuppressWarnings({ "unchecked" })
//    void getAllDevicesWithEagerRelationshipsIsEnabled() throws Exception {
//        when(deviceServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));
//
//        restDeviceMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());
//
//        verify(deviceServiceMock, times(1)).findAllWithEagerRelationships(any());
//    }
//
//    @SuppressWarnings({ "unchecked" })
//    void getAllDevicesWithEagerRelationshipsIsNotEnabled() throws Exception {
//        when(deviceServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));
//
//        restDeviceMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
//        verify(deviceRepositoryMock, times(1)).findAll(any(Pageable.class));
//    }
//
//    @Test
//    @Transactional
//    void getDevice() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get the device
//        restDeviceMockMvc
//            .perform(get(ENTITY_API_URL_ID, device.getId()))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.id").value(device.getId().intValue()))
//            .andExpect(jsonPath("$.lastComunication").value(DEFAULT_LAST_COMUNICATION))
//            .andExpect(jsonPath("$.lastIpUsed").value(DEFAULT_LAST_IP_USED))
//            .andExpect(jsonPath("$.firstStartInDay").value(DEFAULT_FIRST_START_IN_DAY))
//            .andExpect(jsonPath("$.lastStartInDay").value(DEFAULT_LAST_START_IN_DAY))
//            .andExpect(jsonPath("$.deviceHealth").value(DEFAULT_DEVICE_HEALTH.toString()));
//    }
//
//    @Test
//    @Transactional
//    void getDevicesByIdFiltering() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        Long id = device.getId();
//
//        defaultDeviceShouldBeFound("id.equals=" + id);
//        defaultDeviceShouldNotBeFound("id.notEquals=" + id);
//
//        defaultDeviceShouldBeFound("id.greaterThanOrEqual=" + id);
//        defaultDeviceShouldNotBeFound("id.greaterThan=" + id);
//
//        defaultDeviceShouldBeFound("id.lessThanOrEqual=" + id);
//        defaultDeviceShouldNotBeFound("id.lessThan=" + id);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByLastComunicationIsEqualToSomething() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where lastComunication equals to DEFAULT_LAST_COMUNICATION
//        defaultDeviceShouldBeFound("lastComunication.equals=" + DEFAULT_LAST_COMUNICATION);
//
//        // Get all the deviceList where lastComunication equals to UPDATED_LAST_COMUNICATION
//        defaultDeviceShouldNotBeFound("lastComunication.equals=" + UPDATED_LAST_COMUNICATION);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByLastComunicationIsInShouldWork() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where lastComunication in DEFAULT_LAST_COMUNICATION or UPDATED_LAST_COMUNICATION
//        defaultDeviceShouldBeFound("lastComunication.in=" + DEFAULT_LAST_COMUNICATION + "," + UPDATED_LAST_COMUNICATION);
//
//        // Get all the deviceList where lastComunication equals to UPDATED_LAST_COMUNICATION
//        defaultDeviceShouldNotBeFound("lastComunication.in=" + UPDATED_LAST_COMUNICATION);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByLastComunicationIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where lastComunication is not null
//        defaultDeviceShouldBeFound("lastComunication.specified=true");
//
//        // Get all the deviceList where lastComunication is null
//        defaultDeviceShouldNotBeFound("lastComunication.specified=false");
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByLastComunicationContainsSomething() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where lastComunication contains DEFAULT_LAST_COMUNICATION
//        defaultDeviceShouldBeFound("lastComunication.contains=" + DEFAULT_LAST_COMUNICATION);
//
//        // Get all the deviceList where lastComunication contains UPDATED_LAST_COMUNICATION
//        defaultDeviceShouldNotBeFound("lastComunication.contains=" + UPDATED_LAST_COMUNICATION);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByLastComunicationNotContainsSomething() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where lastComunication does not contain DEFAULT_LAST_COMUNICATION
//        defaultDeviceShouldNotBeFound("lastComunication.doesNotContain=" + DEFAULT_LAST_COMUNICATION);
//
//        // Get all the deviceList where lastComunication does not contain UPDATED_LAST_COMUNICATION
//        defaultDeviceShouldBeFound("lastComunication.doesNotContain=" + UPDATED_LAST_COMUNICATION);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByLastIpUsedIsEqualToSomething() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where lastIpUsed equals to DEFAULT_LAST_IP_USED
//        defaultDeviceShouldBeFound("lastIpUsed.equals=" + DEFAULT_LAST_IP_USED);
//
//        // Get all the deviceList where lastIpUsed equals to UPDATED_LAST_IP_USED
//        defaultDeviceShouldNotBeFound("lastIpUsed.equals=" + UPDATED_LAST_IP_USED);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByLastIpUsedIsInShouldWork() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where lastIpUsed in DEFAULT_LAST_IP_USED or UPDATED_LAST_IP_USED
//        defaultDeviceShouldBeFound("lastIpUsed.in=" + DEFAULT_LAST_IP_USED + "," + UPDATED_LAST_IP_USED);
//
//        // Get all the deviceList where lastIpUsed equals to UPDATED_LAST_IP_USED
//        defaultDeviceShouldNotBeFound("lastIpUsed.in=" + UPDATED_LAST_IP_USED);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByLastIpUsedIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where lastIpUsed is not null
//        defaultDeviceShouldBeFound("lastIpUsed.specified=true");
//
//        // Get all the deviceList where lastIpUsed is null
//        defaultDeviceShouldNotBeFound("lastIpUsed.specified=false");
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByLastIpUsedContainsSomething() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where lastIpUsed contains DEFAULT_LAST_IP_USED
//        defaultDeviceShouldBeFound("lastIpUsed.contains=" + DEFAULT_LAST_IP_USED);
//
//        // Get all the deviceList where lastIpUsed contains UPDATED_LAST_IP_USED
//        defaultDeviceShouldNotBeFound("lastIpUsed.contains=" + UPDATED_LAST_IP_USED);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByLastIpUsedNotContainsSomething() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where lastIpUsed does not contain DEFAULT_LAST_IP_USED
//        defaultDeviceShouldNotBeFound("lastIpUsed.doesNotContain=" + DEFAULT_LAST_IP_USED);
//
//        // Get all the deviceList where lastIpUsed does not contain UPDATED_LAST_IP_USED
//        defaultDeviceShouldBeFound("lastIpUsed.doesNotContain=" + UPDATED_LAST_IP_USED);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByFirstStartInDayIsEqualToSomething() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where firstStartInDay equals to DEFAULT_FIRST_START_IN_DAY
//        defaultDeviceShouldBeFound("firstStartInDay.equals=" + DEFAULT_FIRST_START_IN_DAY);
//
//        // Get all the deviceList where firstStartInDay equals to UPDATED_FIRST_START_IN_DAY
//        defaultDeviceShouldNotBeFound("firstStartInDay.equals=" + UPDATED_FIRST_START_IN_DAY);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByFirstStartInDayIsInShouldWork() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where firstStartInDay in DEFAULT_FIRST_START_IN_DAY or UPDATED_FIRST_START_IN_DAY
//        defaultDeviceShouldBeFound("firstStartInDay.in=" + DEFAULT_FIRST_START_IN_DAY + "," + UPDATED_FIRST_START_IN_DAY);
//
//        // Get all the deviceList where firstStartInDay equals to UPDATED_FIRST_START_IN_DAY
//        defaultDeviceShouldNotBeFound("firstStartInDay.in=" + UPDATED_FIRST_START_IN_DAY);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByFirstStartInDayIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where firstStartInDay is not null
//        defaultDeviceShouldBeFound("firstStartInDay.specified=true");
//
//        // Get all the deviceList where firstStartInDay is null
//        defaultDeviceShouldNotBeFound("firstStartInDay.specified=false");
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByFirstStartInDayContainsSomething() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where firstStartInDay contains DEFAULT_FIRST_START_IN_DAY
//        defaultDeviceShouldBeFound("firstStartInDay.contains=" + DEFAULT_FIRST_START_IN_DAY);
//
//        // Get all the deviceList where firstStartInDay contains UPDATED_FIRST_START_IN_DAY
//        defaultDeviceShouldNotBeFound("firstStartInDay.contains=" + UPDATED_FIRST_START_IN_DAY);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByFirstStartInDayNotContainsSomething() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where firstStartInDay does not contain DEFAULT_FIRST_START_IN_DAY
//        defaultDeviceShouldNotBeFound("firstStartInDay.doesNotContain=" + DEFAULT_FIRST_START_IN_DAY);
//
//        // Get all the deviceList where firstStartInDay does not contain UPDATED_FIRST_START_IN_DAY
//        defaultDeviceShouldBeFound("firstStartInDay.doesNotContain=" + UPDATED_FIRST_START_IN_DAY);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByLastStartInDayIsEqualToSomething() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where lastStartInDay equals to DEFAULT_LAST_START_IN_DAY
//        defaultDeviceShouldBeFound("lastStartInDay.equals=" + DEFAULT_LAST_START_IN_DAY);
//
//        // Get all the deviceList where lastStartInDay equals to UPDATED_LAST_START_IN_DAY
//        defaultDeviceShouldNotBeFound("lastStartInDay.equals=" + UPDATED_LAST_START_IN_DAY);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByLastStartInDayIsInShouldWork() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where lastStartInDay in DEFAULT_LAST_START_IN_DAY or UPDATED_LAST_START_IN_DAY
//        defaultDeviceShouldBeFound("lastStartInDay.in=" + DEFAULT_LAST_START_IN_DAY + "," + UPDATED_LAST_START_IN_DAY);
//
//        // Get all the deviceList where lastStartInDay equals to UPDATED_LAST_START_IN_DAY
//        defaultDeviceShouldNotBeFound("lastStartInDay.in=" + UPDATED_LAST_START_IN_DAY);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByLastStartInDayIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where lastStartInDay is not null
//        defaultDeviceShouldBeFound("lastStartInDay.specified=true");
//
//        // Get all the deviceList where lastStartInDay is null
//        defaultDeviceShouldNotBeFound("lastStartInDay.specified=false");
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByLastStartInDayContainsSomething() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where lastStartInDay contains DEFAULT_LAST_START_IN_DAY
//        defaultDeviceShouldBeFound("lastStartInDay.contains=" + DEFAULT_LAST_START_IN_DAY);
//
//        // Get all the deviceList where lastStartInDay contains UPDATED_LAST_START_IN_DAY
//        defaultDeviceShouldNotBeFound("lastStartInDay.contains=" + UPDATED_LAST_START_IN_DAY);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByLastStartInDayNotContainsSomething() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where lastStartInDay does not contain DEFAULT_LAST_START_IN_DAY
//        defaultDeviceShouldNotBeFound("lastStartInDay.doesNotContain=" + DEFAULT_LAST_START_IN_DAY);
//
//        // Get all the deviceList where lastStartInDay does not contain UPDATED_LAST_START_IN_DAY
//        defaultDeviceShouldBeFound("lastStartInDay.doesNotContain=" + UPDATED_LAST_START_IN_DAY);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByDeviceHealthIsEqualToSomething() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where deviceHealth equals to DEFAULT_DEVICE_HEALTH
//        defaultDeviceShouldBeFound("deviceHealth.equals=" + DEFAULT_DEVICE_HEALTH);
//
//        // Get all the deviceList where deviceHealth equals to UPDATED_DEVICE_HEALTH
//        defaultDeviceShouldNotBeFound("deviceHealth.equals=" + UPDATED_DEVICE_HEALTH);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByDeviceHealthIsInShouldWork() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where deviceHealth in DEFAULT_DEVICE_HEALTH or UPDATED_DEVICE_HEALTH
//        defaultDeviceShouldBeFound("deviceHealth.in=" + DEFAULT_DEVICE_HEALTH + "," + UPDATED_DEVICE_HEALTH);
//
//        // Get all the deviceList where deviceHealth equals to UPDATED_DEVICE_HEALTH
//        defaultDeviceShouldNotBeFound("deviceHealth.in=" + UPDATED_DEVICE_HEALTH);
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByDeviceHealthIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        // Get all the deviceList where deviceHealth is not null
//        defaultDeviceShouldBeFound("deviceHealth.specified=true");
//
//        // Get all the deviceList where deviceHealth is null
//        defaultDeviceShouldNotBeFound("deviceHealth.specified=false");
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesByClientIsEqualToSomething() throws Exception {
//        Client client;
//        if (TestUtil.findAll(em, Client.class).isEmpty()) {
//            deviceRepository.saveAndFlush(device);
//            client = ClientResourceIT.createEntity(em);
//        } else {
//            client = TestUtil.findAll(em, Client.class).get(0);
//        }
//        em.persist(client);
//        em.flush();
//        device.setClient(client);
//        deviceRepository.saveAndFlush(device);
//        Long clientId = client.getId();
//        // Get all the deviceList where client equals to clientId
//        defaultDeviceShouldBeFound("clientId.equals=" + clientId);
//
//        // Get all the deviceList where client equals to (clientId + 1)
//        defaultDeviceShouldNotBeFound("clientId.equals=" + (clientId + 1));
//    }
//
//    @Test
//    @Transactional
//    void getAllDevicesBySerialIsEqualToSomething() throws Exception {
//        Serial serial;
//        if (TestUtil.findAll(em, Serial.class).isEmpty()) {
//            deviceRepository.saveAndFlush(device);
//            serial = SerialResourceIT.createEntity(em);
//        } else {
//            serial = TestUtil.findAll(em, Serial.class).get(0);
//        }
//        em.persist(serial);
//        em.flush();
//        device.setSerial(serial);
//        deviceRepository.saveAndFlush(device);
//        Long serialId = serial.getId();
//        // Get all the deviceList where serial equals to serialId
//        defaultDeviceShouldBeFound("serialId.equals=" + serialId);
//
//        // Get all the deviceList where serial equals to (serialId + 1)
//        defaultDeviceShouldNotBeFound("serialId.equals=" + (serialId + 1));
//    }
//
//    /**
//     * Executes the search, and checks that the default entity is returned.
//     */
//    private void defaultDeviceShouldBeFound(String filter) throws Exception {
//        restDeviceMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.[*].id").value(hasItem(device.getId().intValue())))
//            .andExpect(jsonPath("$.[*].lastComunication").value(hasItem(DEFAULT_LAST_COMUNICATION)))
//            .andExpect(jsonPath("$.[*].lastIpUsed").value(hasItem(DEFAULT_LAST_IP_USED)))
//            .andExpect(jsonPath("$.[*].firstStartInDay").value(hasItem(DEFAULT_FIRST_START_IN_DAY)))
//            .andExpect(jsonPath("$.[*].lastStartInDay").value(hasItem(DEFAULT_LAST_START_IN_DAY)))
//            .andExpect(jsonPath("$.[*].deviceHealth").value(hasItem(DEFAULT_DEVICE_HEALTH.toString())));
//
//        // Check, that the count call also returns 1
//        restDeviceMockMvc
//            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(content().string("1"));
//    }
//
//    /**
//     * Executes the search, and checks that the default entity is not returned.
//     */
//    private void defaultDeviceShouldNotBeFound(String filter) throws Exception {
//        restDeviceMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$").isArray())
//            .andExpect(jsonPath("$").isEmpty());
//
//        // Check, that the count call also returns 0
//        restDeviceMockMvc
//            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(content().string("0"));
//    }
//
//    @Test
//    @Transactional
//    void getNonExistingDevice() throws Exception {
//        // Get the device
//        restDeviceMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
//    }
//
//    @Test
//    @Transactional
//    void putExistingDevice() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        int databaseSizeBeforeUpdate = deviceRepository.findAll().size();
//
//        // Update the device
//        Device updatedDevice = deviceRepository.findById(device.getId()).orElseThrow();
//        // Disconnect from session so that the updates on updatedDevice are not directly saved in db
//        em.detach(updatedDevice);
//        updatedDevice
//            .lastComunication(UPDATED_LAST_COMUNICATION)
//            .lastIpUsed(UPDATED_LAST_IP_USED)
//            .firstStartInDay(UPDATED_FIRST_START_IN_DAY)
//            .lastStartInDay(UPDATED_LAST_START_IN_DAY)
//            .deviceHealth(UPDATED_DEVICE_HEALTH);
//        DeviceDTO deviceDTO = deviceMapper.toDto(updatedDevice);
//
//        restDeviceMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, deviceDTO.getId())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(deviceDTO))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the Device in the database
//        List<Device> deviceList = deviceRepository.findAll();
//        assertThat(deviceList).hasSize(databaseSizeBeforeUpdate);
//        Device testDevice = deviceList.get(deviceList.size() - 1);
//        assertThat(testDevice.getLastComunication()).isEqualTo(UPDATED_LAST_COMUNICATION);
//        assertThat(testDevice.getLastIpUsed()).isEqualTo(UPDATED_LAST_IP_USED);
//        assertThat(testDevice.getFirstStartInDay()).isEqualTo(UPDATED_FIRST_START_IN_DAY);
//        assertThat(testDevice.getLastStartInDay()).isEqualTo(UPDATED_LAST_START_IN_DAY);
//        assertThat(testDevice.getDeviceHealth()).isEqualTo(UPDATED_DEVICE_HEALTH);
//    }
//
//    @Test
//    @Transactional
//    void putNonExistingDevice() throws Exception {
//        int databaseSizeBeforeUpdate = deviceRepository.findAll().size();
//        device.setId(longCount.incrementAndGet());
//
//        // Create the Device
//        DeviceDTO deviceDTO = deviceMapper.toDto(device);
//
//        // If the entity doesn't have an ID, it will throw BadRequestAlertException
//        restDeviceMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, deviceDTO.getId())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(deviceDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Device in the database
//        List<Device> deviceList = deviceRepository.findAll();
//        assertThat(deviceList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void putWithIdMismatchDevice() throws Exception {
//        int databaseSizeBeforeUpdate = deviceRepository.findAll().size();
//        device.setId(longCount.incrementAndGet());
//
//        // Create the Device
//        DeviceDTO deviceDTO = deviceMapper.toDto(device);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restDeviceMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(deviceDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Device in the database
//        List<Device> deviceList = deviceRepository.findAll();
//        assertThat(deviceList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void putWithMissingIdPathParamDevice() throws Exception {
//        int databaseSizeBeforeUpdate = deviceRepository.findAll().size();
//        device.setId(longCount.incrementAndGet());
//
//        // Create the Device
//        DeviceDTO deviceDTO = deviceMapper.toDto(device);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restDeviceMockMvc
//            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(deviceDTO)))
//            .andExpect(status().isMethodNotAllowed());
//
//        // Validate the Device in the database
//        List<Device> deviceList = deviceRepository.findAll();
//        assertThat(deviceList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void partialUpdateDeviceWithPatch() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        int databaseSizeBeforeUpdate = deviceRepository.findAll().size();
//
//        // Update the device using partial update
//        Device partialUpdatedDevice = new Device();
//        partialUpdatedDevice.setId(device.getId());
//
//        partialUpdatedDevice.lastIpUsed(UPDATED_LAST_IP_USED);
//
//        restDeviceMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, partialUpdatedDevice.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedDevice))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the Device in the database
//        List<Device> deviceList = deviceRepository.findAll();
//        assertThat(deviceList).hasSize(databaseSizeBeforeUpdate);
//        Device testDevice = deviceList.get(deviceList.size() - 1);
//        assertThat(testDevice.getLastComunication()).isEqualTo(DEFAULT_LAST_COMUNICATION);
//        assertThat(testDevice.getLastIpUsed()).isEqualTo(UPDATED_LAST_IP_USED);
//        assertThat(testDevice.getFirstStartInDay()).isEqualTo(DEFAULT_FIRST_START_IN_DAY);
//        assertThat(testDevice.getLastStartInDay()).isEqualTo(DEFAULT_LAST_START_IN_DAY);
//        assertThat(testDevice.getDeviceHealth()).isEqualTo(DEFAULT_DEVICE_HEALTH);
//    }
//
//    @Test
//    @Transactional
//    void fullUpdateDeviceWithPatch() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        int databaseSizeBeforeUpdate = deviceRepository.findAll().size();
//
//        // Update the device using partial update
//        Device partialUpdatedDevice = new Device();
//        partialUpdatedDevice.setId(device.getId());
//
//        partialUpdatedDevice
//            .lastComunication(UPDATED_LAST_COMUNICATION)
//            .lastIpUsed(UPDATED_LAST_IP_USED)
//            .firstStartInDay(UPDATED_FIRST_START_IN_DAY)
//            .lastStartInDay(UPDATED_LAST_START_IN_DAY)
//            .deviceHealth(UPDATED_DEVICE_HEALTH);
//
//        restDeviceMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, partialUpdatedDevice.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedDevice))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the Device in the database
//        List<Device> deviceList = deviceRepository.findAll();
//        assertThat(deviceList).hasSize(databaseSizeBeforeUpdate);
//        Device testDevice = deviceList.get(deviceList.size() - 1);
//        assertThat(testDevice.getLastComunication()).isEqualTo(UPDATED_LAST_COMUNICATION);
//        assertThat(testDevice.getLastIpUsed()).isEqualTo(UPDATED_LAST_IP_USED);
//        assertThat(testDevice.getFirstStartInDay()).isEqualTo(UPDATED_FIRST_START_IN_DAY);
//        assertThat(testDevice.getLastStartInDay()).isEqualTo(UPDATED_LAST_START_IN_DAY);
//        assertThat(testDevice.getDeviceHealth()).isEqualTo(UPDATED_DEVICE_HEALTH);
//    }
//
//    @Test
//    @Transactional
//    void patchNonExistingDevice() throws Exception {
//        int databaseSizeBeforeUpdate = deviceRepository.findAll().size();
//        device.setId(longCount.incrementAndGet());
//
//        // Create the Device
//        DeviceDTO deviceDTO = deviceMapper.toDto(device);
//
//        // If the entity doesn't have an ID, it will throw BadRequestAlertException
//        restDeviceMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, deviceDTO.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(deviceDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Device in the database
//        List<Device> deviceList = deviceRepository.findAll();
//        assertThat(deviceList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void patchWithIdMismatchDevice() throws Exception {
//        int databaseSizeBeforeUpdate = deviceRepository.findAll().size();
//        device.setId(longCount.incrementAndGet());
//
//        // Create the Device
//        DeviceDTO deviceDTO = deviceMapper.toDto(device);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restDeviceMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(deviceDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Device in the database
//        List<Device> deviceList = deviceRepository.findAll();
//        assertThat(deviceList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void patchWithMissingIdPathParamDevice() throws Exception {
//        int databaseSizeBeforeUpdate = deviceRepository.findAll().size();
//        device.setId(longCount.incrementAndGet());
//
//        // Create the Device
//        DeviceDTO deviceDTO = deviceMapper.toDto(device);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restDeviceMockMvc
//            .perform(
//                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(TestUtil.convertObjectToJsonBytes(deviceDTO))
//            )
//            .andExpect(status().isMethodNotAllowed());
//
//        // Validate the Device in the database
//        List<Device> deviceList = deviceRepository.findAll();
//        assertThat(deviceList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void deleteDevice() throws Exception {
//        // Initialize the database
//        deviceRepository.saveAndFlush(device);
//
//        int databaseSizeBeforeDelete = deviceRepository.findAll().size();
//
//        // Delete the device
//        restDeviceMockMvc
//            .perform(delete(ENTITY_API_URL_ID, device.getId()).accept(MediaType.APPLICATION_JSON))
//            .andExpect(status().isNoContent());
//
//        // Validate the database contains one less item
//        List<Device> deviceList = deviceRepository.findAll();
//        assertThat(deviceList).hasSize(databaseSizeBeforeDelete - 1);
//    }
//}
