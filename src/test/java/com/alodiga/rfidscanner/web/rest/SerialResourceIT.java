//package com.alodiga.rfidscanner.web.rest;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.hamcrest.Matchers.hasItem;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//import com.alodiga.rfidscanner.IntegrationTest;
//import com.alodiga.rfidscanner.domain.Serial;
//import com.alodiga.rfidscanner.repository.SerialRepository;
//import com.alodiga.rfidscanner.service.dto.SerialDTO;
//import com.alodiga.rfidscanner.service.mapper.SerialMapper;
//import jakarta.persistence.EntityManager;
//import java.time.Instant;
//import java.time.temporal.ChronoUnit;
//import java.util.List;
//import java.util.Random;
//import java.util.concurrent.atomic.AtomicLong;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.http.MediaType;
//import org.springframework.security.test.context.support.WithMockUser;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.transaction.annotation.Transactional;
//
///**
// * Integration tests for the {@link SerialResource} REST controller.
// */
//@IntegrationTest
//@AutoConfigureMockMvc
//@WithMockUser
//class SerialResourceIT {
//
//    private static final String DEFAULT_SERIAL_DEVICE = "AAAAAAAAAA";
//    private static final String UPDATED_SERIAL_DEVICE = "BBBBBBBBBB";
//
//    private static final Instant DEFAULT_ACTIVATION_DATE = Instant.ofEpochMilli(0L);
//    private static final Instant UPDATED_ACTIVATION_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);
//
//    private static final String ENTITY_API_URL = "/api/serials";
//    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";
//
//    private static Random random = new Random();
//    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
//
//    @Autowired
//    private SerialRepository serialRepository;
//
//    @Autowired
//    private SerialMapper serialMapper;
//
//    @Autowired
//    private EntityManager em;
//
//    @Autowired
//    private MockMvc restSerialMockMvc;
//
//    private Serial serial;
//
//    /**
//     * Create an entity for this test.
//     *
//     * This is a static method, as tests for other entities might also need it,
//     * if they test an entity which requires the current entity.
//     */
//    public static Serial createEntity(EntityManager em) {
//        Serial serial = new Serial().serialDevice(DEFAULT_SERIAL_DEVICE).activationDate(DEFAULT_ACTIVATION_DATE);
//        return serial;
//    }
//
//    /**
//     * Create an updated entity for this test.
//     *
//     * This is a static method, as tests for other entities might also need it,
//     * if they test an entity which requires the current entity.
//     */
//    public static Serial createUpdatedEntity(EntityManager em) {
//        Serial serial = new Serial().serialDevice(UPDATED_SERIAL_DEVICE).activationDate(UPDATED_ACTIVATION_DATE);
//        return serial;
//    }
//
//    @BeforeEach
//    public void initTest() {
//        serial = createEntity(em);
//    }
//
//    @Test
//    @Transactional
//    void createSerial() throws Exception {
//        int databaseSizeBeforeCreate = serialRepository.findAll().size();
//        // Create the Serial
//        SerialDTO serialDTO = serialMapper.toDto(serial);
//        restSerialMockMvc
//            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(serialDTO)))
//            .andExpect(status().isCreated());
//
//        // Validate the Serial in the database
//        List<Serial> serialList = serialRepository.findAll();
//        assertThat(serialList).hasSize(databaseSizeBeforeCreate + 1);
//        Serial testSerial = serialList.get(serialList.size() - 1);
//        assertThat(testSerial.getSerialDevice()).isEqualTo(DEFAULT_SERIAL_DEVICE);
//        assertThat(testSerial.getActivationDate()).isEqualTo(DEFAULT_ACTIVATION_DATE);
//    }
//
//    @Test
//    @Transactional
//    void createSerialWithExistingId() throws Exception {
//        // Create the Serial with an existing ID
//        serial.setId(1L);
//        SerialDTO serialDTO = serialMapper.toDto(serial);
//
//        int databaseSizeBeforeCreate = serialRepository.findAll().size();
//
//        // An entity with an existing ID cannot be created, so this API call must fail
//        restSerialMockMvc
//            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(serialDTO)))
//            .andExpect(status().isBadRequest());
//
//        // Validate the Serial in the database
//        List<Serial> serialList = serialRepository.findAll();
//        assertThat(serialList).hasSize(databaseSizeBeforeCreate);
//    }
//
//    @Test
//    @Transactional
//    void getAllSerials() throws Exception {
//        // Initialize the database
//        serialRepository.saveAndFlush(serial);
//
//        // Get all the serialList
//        restSerialMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.[*].id").value(hasItem(serial.getId().intValue())))
//            .andExpect(jsonPath("$.[*].serialDevice").value(hasItem(DEFAULT_SERIAL_DEVICE)))
//            .andExpect(jsonPath("$.[*].activationDate").value(hasItem(DEFAULT_ACTIVATION_DATE.toString())));
//    }
//
//    @Test
//    @Transactional
//    void getSerial() throws Exception {
//        // Initialize the database
//        serialRepository.saveAndFlush(serial);
//
//        // Get the serial
//        restSerialMockMvc
//            .perform(get(ENTITY_API_URL_ID, serial.getId()))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.id").value(serial.getId().intValue()))
//            .andExpect(jsonPath("$.serialDevice").value(DEFAULT_SERIAL_DEVICE))
//            .andExpect(jsonPath("$.activationDate").value(DEFAULT_ACTIVATION_DATE.toString()));
//    }
//
//    @Test
//    @Transactional
//    void getSerialsByIdFiltering() throws Exception {
//        // Initialize the database
//        serialRepository.saveAndFlush(serial);
//
//        Long id = serial.getId();
//
//        defaultSerialShouldBeFound("id.equals=" + id);
//        defaultSerialShouldNotBeFound("id.notEquals=" + id);
//
//        defaultSerialShouldBeFound("id.greaterThanOrEqual=" + id);
//        defaultSerialShouldNotBeFound("id.greaterThan=" + id);
//
//        defaultSerialShouldBeFound("id.lessThanOrEqual=" + id);
//        defaultSerialShouldNotBeFound("id.lessThan=" + id);
//    }
//
//    @Test
//    @Transactional
//    void getAllSerialsBySerialDeviceIsEqualToSomething() throws Exception {
//        // Initialize the database
//        serialRepository.saveAndFlush(serial);
//
//        // Get all the serialList where serialDevice equals to DEFAULT_SERIAL_DEVICE
//        defaultSerialShouldBeFound("serialDevice.equals=" + DEFAULT_SERIAL_DEVICE);
//
//        // Get all the serialList where serialDevice equals to UPDATED_SERIAL_DEVICE
//        defaultSerialShouldNotBeFound("serialDevice.equals=" + UPDATED_SERIAL_DEVICE);
//    }
//
//    @Test
//    @Transactional
//    void getAllSerialsBySerialDeviceIsInShouldWork() throws Exception {
//        // Initialize the database
//        serialRepository.saveAndFlush(serial);
//
//        // Get all the serialList where serialDevice in DEFAULT_SERIAL_DEVICE or UPDATED_SERIAL_DEVICE
//        defaultSerialShouldBeFound("serialDevice.in=" + DEFAULT_SERIAL_DEVICE + "," + UPDATED_SERIAL_DEVICE);
//
//        // Get all the serialList where serialDevice equals to UPDATED_SERIAL_DEVICE
//        defaultSerialShouldNotBeFound("serialDevice.in=" + UPDATED_SERIAL_DEVICE);
//    }
//
//    @Test
//    @Transactional
//    void getAllSerialsBySerialDeviceIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        serialRepository.saveAndFlush(serial);
//
//        // Get all the serialList where serialDevice is not null
//        defaultSerialShouldBeFound("serialDevice.specified=true");
//
//        // Get all the serialList where serialDevice is null
//        defaultSerialShouldNotBeFound("serialDevice.specified=false");
//    }
//
//    @Test
//    @Transactional
//    void getAllSerialsBySerialDeviceContainsSomething() throws Exception {
//        // Initialize the database
//        serialRepository.saveAndFlush(serial);
//
//        // Get all the serialList where serialDevice contains DEFAULT_SERIAL_DEVICE
//        defaultSerialShouldBeFound("serialDevice.contains=" + DEFAULT_SERIAL_DEVICE);
//
//        // Get all the serialList where serialDevice contains UPDATED_SERIAL_DEVICE
//        defaultSerialShouldNotBeFound("serialDevice.contains=" + UPDATED_SERIAL_DEVICE);
//    }
//
//    @Test
//    @Transactional
//    void getAllSerialsBySerialDeviceNotContainsSomething() throws Exception {
//        // Initialize the database
//        serialRepository.saveAndFlush(serial);
//
//        // Get all the serialList where serialDevice does not contain DEFAULT_SERIAL_DEVICE
//        defaultSerialShouldNotBeFound("serialDevice.doesNotContain=" + DEFAULT_SERIAL_DEVICE);
//
//        // Get all the serialList where serialDevice does not contain UPDATED_SERIAL_DEVICE
//        defaultSerialShouldBeFound("serialDevice.doesNotContain=" + UPDATED_SERIAL_DEVICE);
//    }
//
//    @Test
//    @Transactional
//    void getAllSerialsByActivationDateIsEqualToSomething() throws Exception {
//        // Initialize the database
//        serialRepository.saveAndFlush(serial);
//
//        // Get all the serialList where activationDate equals to DEFAULT_ACTIVATION_DATE
//        defaultSerialShouldBeFound("activationDate.equals=" + DEFAULT_ACTIVATION_DATE);
//
//        // Get all the serialList where activationDate equals to UPDATED_ACTIVATION_DATE
//        defaultSerialShouldNotBeFound("activationDate.equals=" + UPDATED_ACTIVATION_DATE);
//    }
//
//    @Test
//    @Transactional
//    void getAllSerialsByActivationDateIsInShouldWork() throws Exception {
//        // Initialize the database
//        serialRepository.saveAndFlush(serial);
//
//        // Get all the serialList where activationDate in DEFAULT_ACTIVATION_DATE or UPDATED_ACTIVATION_DATE
//        defaultSerialShouldBeFound("activationDate.in=" + DEFAULT_ACTIVATION_DATE + "," + UPDATED_ACTIVATION_DATE);
//
//        // Get all the serialList where activationDate equals to UPDATED_ACTIVATION_DATE
//        defaultSerialShouldNotBeFound("activationDate.in=" + UPDATED_ACTIVATION_DATE);
//    }
//
//    @Test
//    @Transactional
//    void getAllSerialsByActivationDateIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        serialRepository.saveAndFlush(serial);
//
//        // Get all the serialList where activationDate is not null
//        defaultSerialShouldBeFound("activationDate.specified=true");
//
//        // Get all the serialList where activationDate is null
//        defaultSerialShouldNotBeFound("activationDate.specified=false");
//    }
//
//    /**
//     * Executes the search, and checks that the default entity is returned.
//     */
//    private void defaultSerialShouldBeFound(String filter) throws Exception {
//        restSerialMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.[*].id").value(hasItem(serial.getId().intValue())))
//            .andExpect(jsonPath("$.[*].serialDevice").value(hasItem(DEFAULT_SERIAL_DEVICE)))
//            .andExpect(jsonPath("$.[*].activationDate").value(hasItem(DEFAULT_ACTIVATION_DATE.toString())));
//
//        // Check, that the count call also returns 1
//        restSerialMockMvc
//            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(content().string("1"));
//    }
//
//    /**
//     * Executes the search, and checks that the default entity is not returned.
//     */
//    private void defaultSerialShouldNotBeFound(String filter) throws Exception {
//        restSerialMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$").isArray())
//            .andExpect(jsonPath("$").isEmpty());
//
//        // Check, that the count call also returns 0
//        restSerialMockMvc
//            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(content().string("0"));
//    }
//
//    @Test
//    @Transactional
//    void getNonExistingSerial() throws Exception {
//        // Get the serial
//        restSerialMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
//    }
//
//    @Test
//    @Transactional
//    void putExistingSerial() throws Exception {
//        // Initialize the database
//        serialRepository.saveAndFlush(serial);
//
//        int databaseSizeBeforeUpdate = serialRepository.findAll().size();
//
//        // Update the serial
//        Serial updatedSerial = serialRepository.findById(serial.getId()).orElseThrow();
//        // Disconnect from session so that the updates on updatedSerial are not directly saved in db
//        em.detach(updatedSerial);
//        updatedSerial.serialDevice(UPDATED_SERIAL_DEVICE).activationDate(UPDATED_ACTIVATION_DATE);
//        SerialDTO serialDTO = serialMapper.toDto(updatedSerial);
//
//        restSerialMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, serialDTO.getId())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(serialDTO))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the Serial in the database
//        List<Serial> serialList = serialRepository.findAll();
//        assertThat(serialList).hasSize(databaseSizeBeforeUpdate);
//        Serial testSerial = serialList.get(serialList.size() - 1);
//        assertThat(testSerial.getSerialDevice()).isEqualTo(UPDATED_SERIAL_DEVICE);
//        assertThat(testSerial.getActivationDate()).isEqualTo(UPDATED_ACTIVATION_DATE);
//    }
//
//    @Test
//    @Transactional
//    void putNonExistingSerial() throws Exception {
//        int databaseSizeBeforeUpdate = serialRepository.findAll().size();
//        serial.setId(longCount.incrementAndGet());
//
//        // Create the Serial
//        SerialDTO serialDTO = serialMapper.toDto(serial);
//
//        // If the entity doesn't have an ID, it will throw BadRequestAlertException
//        restSerialMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, serialDTO.getId())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(serialDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Serial in the database
//        List<Serial> serialList = serialRepository.findAll();
//        assertThat(serialList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void putWithIdMismatchSerial() throws Exception {
//        int databaseSizeBeforeUpdate = serialRepository.findAll().size();
//        serial.setId(longCount.incrementAndGet());
//
//        // Create the Serial
//        SerialDTO serialDTO = serialMapper.toDto(serial);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restSerialMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(serialDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Serial in the database
//        List<Serial> serialList = serialRepository.findAll();
//        assertThat(serialList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void putWithMissingIdPathParamSerial() throws Exception {
//        int databaseSizeBeforeUpdate = serialRepository.findAll().size();
//        serial.setId(longCount.incrementAndGet());
//
//        // Create the Serial
//        SerialDTO serialDTO = serialMapper.toDto(serial);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restSerialMockMvc
//            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(serialDTO)))
//            .andExpect(status().isMethodNotAllowed());
//
//        // Validate the Serial in the database
//        List<Serial> serialList = serialRepository.findAll();
//        assertThat(serialList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void partialUpdateSerialWithPatch() throws Exception {
//        // Initialize the database
//        serialRepository.saveAndFlush(serial);
//
//        int databaseSizeBeforeUpdate = serialRepository.findAll().size();
//
//        // Update the serial using partial update
//        Serial partialUpdatedSerial = new Serial();
//        partialUpdatedSerial.setId(serial.getId());
//
//        partialUpdatedSerial.serialDevice(UPDATED_SERIAL_DEVICE);
//
//        restSerialMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, partialUpdatedSerial.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedSerial))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the Serial in the database
//        List<Serial> serialList = serialRepository.findAll();
//        assertThat(serialList).hasSize(databaseSizeBeforeUpdate);
//        Serial testSerial = serialList.get(serialList.size() - 1);
//        assertThat(testSerial.getSerialDevice()).isEqualTo(UPDATED_SERIAL_DEVICE);
//        assertThat(testSerial.getActivationDate()).isEqualTo(DEFAULT_ACTIVATION_DATE);
//    }
//
//    @Test
//    @Transactional
//    void fullUpdateSerialWithPatch() throws Exception {
//        // Initialize the database
//        serialRepository.saveAndFlush(serial);
//
//        int databaseSizeBeforeUpdate = serialRepository.findAll().size();
//
//        // Update the serial using partial update
//        Serial partialUpdatedSerial = new Serial();
//        partialUpdatedSerial.setId(serial.getId());
//
//        partialUpdatedSerial.serialDevice(UPDATED_SERIAL_DEVICE).activationDate(UPDATED_ACTIVATION_DATE);
//
//        restSerialMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, partialUpdatedSerial.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedSerial))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the Serial in the database
//        List<Serial> serialList = serialRepository.findAll();
//        assertThat(serialList).hasSize(databaseSizeBeforeUpdate);
//        Serial testSerial = serialList.get(serialList.size() - 1);
//        assertThat(testSerial.getSerialDevice()).isEqualTo(UPDATED_SERIAL_DEVICE);
//        assertThat(testSerial.getActivationDate()).isEqualTo(UPDATED_ACTIVATION_DATE);
//    }
//
//    @Test
//    @Transactional
//    void patchNonExistingSerial() throws Exception {
//        int databaseSizeBeforeUpdate = serialRepository.findAll().size();
//        serial.setId(longCount.incrementAndGet());
//
//        // Create the Serial
//        SerialDTO serialDTO = serialMapper.toDto(serial);
//
//        // If the entity doesn't have an ID, it will throw BadRequestAlertException
//        restSerialMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, serialDTO.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(serialDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Serial in the database
//        List<Serial> serialList = serialRepository.findAll();
//        assertThat(serialList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void patchWithIdMismatchSerial() throws Exception {
//        int databaseSizeBeforeUpdate = serialRepository.findAll().size();
//        serial.setId(longCount.incrementAndGet());
//
//        // Create the Serial
//        SerialDTO serialDTO = serialMapper.toDto(serial);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restSerialMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(serialDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Serial in the database
//        List<Serial> serialList = serialRepository.findAll();
//        assertThat(serialList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void patchWithMissingIdPathParamSerial() throws Exception {
//        int databaseSizeBeforeUpdate = serialRepository.findAll().size();
//        serial.setId(longCount.incrementAndGet());
//
//        // Create the Serial
//        SerialDTO serialDTO = serialMapper.toDto(serial);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restSerialMockMvc
//            .perform(
//                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(TestUtil.convertObjectToJsonBytes(serialDTO))
//            )
//            .andExpect(status().isMethodNotAllowed());
//
//        // Validate the Serial in the database
//        List<Serial> serialList = serialRepository.findAll();
//        assertThat(serialList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void deleteSerial() throws Exception {
//        // Initialize the database
//        serialRepository.saveAndFlush(serial);
//
//        int databaseSizeBeforeDelete = serialRepository.findAll().size();
//
//        // Delete the serial
//        restSerialMockMvc
//            .perform(delete(ENTITY_API_URL_ID, serial.getId()).accept(MediaType.APPLICATION_JSON))
//            .andExpect(status().isNoContent());
//
//        // Validate the database contains one less item
//        List<Serial> serialList = serialRepository.findAll();
//        assertThat(serialList).hasSize(databaseSizeBeforeDelete - 1);
//    }
//}
