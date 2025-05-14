//package com.alodiga.rfidscanner.web.rest;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.hamcrest.Matchers.hasItem;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//import com.alodiga.rfidscanner.IntegrationTest;
//import com.alodiga.rfidscanner.domain.SessionSettings;
//import com.alodiga.rfidscanner.repository.SessionSettingsRepository;
//import com.alodiga.rfidscanner.service.dto.SessionSettingsDTO;
//import com.alodiga.rfidscanner.service.mapper.SessionSettingsMapper;
//import jakarta.persistence.EntityManager;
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
// * Integration tests for the {@link SessionSettingsResource} REST controller.
// */
//@IntegrationTest
//@AutoConfigureMockMvc
//@WithMockUser
//class SessionSettingsResourceIT {
//
//    private static final Integer DEFAULT_SESSION_TIMELONG_HOURS = 1;
//    private static final Integer UPDATED_SESSION_TIMELONG_HOURS = 2;
//    private static final Integer SMALLER_SESSION_TIMELONG_HOURS = 1 - 1;
//
//    private static final String ENTITY_API_URL = "/api/session-settings";
//    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";
//
//    private static Random random = new Random();
//    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
//
//    @Autowired
//    private SessionSettingsRepository sessionSettingsRepository;
//
//    @Autowired
//    private SessionSettingsMapper sessionSettingsMapper;
//
//    @Autowired
//    private EntityManager em;
//
//    @Autowired
//    private MockMvc restSessionSettingsMockMvc;
//
//    private SessionSettings sessionSettings;
//
//    /**
//     * Create an entity for this test.
//     *
//     * This is a static method, as tests for other entities might also need it,
//     * if they test an entity which requires the current entity.
//     */
//    public static SessionSettings createEntity(EntityManager em) {
//        SessionSettings sessionSettings = new SessionSettings().sessionTimelongHours(DEFAULT_SESSION_TIMELONG_HOURS);
//        return sessionSettings;
//    }
//
//    /**
//     * Create an updated entity for this test.
//     *
//     * This is a static method, as tests for other entities might also need it,
//     * if they test an entity which requires the current entity.
//     */
//    public static SessionSettings createUpdatedEntity(EntityManager em) {
//        SessionSettings sessionSettings = new SessionSettings().sessionTimelongHours(UPDATED_SESSION_TIMELONG_HOURS);
//        return sessionSettings;
//    }
//
//    @BeforeEach
//    public void initTest() {
//        sessionSettings = createEntity(em);
//    }
//
//    @Test
//    @Transactional
//    void createSessionSettings() throws Exception {
//        int databaseSizeBeforeCreate = sessionSettingsRepository.findAll().size();
//        // Create the SessionSettings
//        SessionSettingsDTO sessionSettingsDTO = sessionSettingsMapper.toDto(sessionSettings);
//        restSessionSettingsMockMvc
//            .perform(
//                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(sessionSettingsDTO))
//            )
//            .andExpect(status().isCreated());
//
//        // Validate the SessionSettings in the database
//        List<SessionSettings> sessionSettingsList = sessionSettingsRepository.findAll();
//        assertThat(sessionSettingsList).hasSize(databaseSizeBeforeCreate + 1);
//        SessionSettings testSessionSettings = sessionSettingsList.get(sessionSettingsList.size() - 1);
//        assertThat(testSessionSettings.getSessionTimelongHours()).isEqualTo(DEFAULT_SESSION_TIMELONG_HOURS);
//    }
//
//    @Test
//    @Transactional
//    void createSessionSettingsWithExistingId() throws Exception {
//        // Create the SessionSettings with an existing ID
//        sessionSettings.setId(1L);
//        SessionSettingsDTO sessionSettingsDTO = sessionSettingsMapper.toDto(sessionSettings);
//
//        int databaseSizeBeforeCreate = sessionSettingsRepository.findAll().size();
//
//        // An entity with an existing ID cannot be created, so this API call must fail
//        restSessionSettingsMockMvc
//            .perform(
//                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(sessionSettingsDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the SessionSettings in the database
//        List<SessionSettings> sessionSettingsList = sessionSettingsRepository.findAll();
//        assertThat(sessionSettingsList).hasSize(databaseSizeBeforeCreate);
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionSettings() throws Exception {
//        // Initialize the database
//        sessionSettingsRepository.saveAndFlush(sessionSettings);
//
//        // Get all the sessionSettingsList
//        restSessionSettingsMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.[*].id").value(hasItem(sessionSettings.getId().intValue())))
//            .andExpect(jsonPath("$.[*].sessionTimelongHours").value(hasItem(DEFAULT_SESSION_TIMELONG_HOURS)));
//    }
//
//    @Test
//    @Transactional
//    void getSessionSettings() throws Exception {
//        // Initialize the database
//        sessionSettingsRepository.saveAndFlush(sessionSettings);
//
//        // Get the sessionSettings
//        restSessionSettingsMockMvc
//            .perform(get(ENTITY_API_URL_ID, sessionSettings.getId()))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.id").value(sessionSettings.getId().intValue()))
//            .andExpect(jsonPath("$.sessionTimelongHours").value(DEFAULT_SESSION_TIMELONG_HOURS));
//    }
//
//    @Test
//    @Transactional
//    void getSessionSettingsByIdFiltering() throws Exception {
//        // Initialize the database
//        sessionSettingsRepository.saveAndFlush(sessionSettings);
//
//        Long id = sessionSettings.getId();
//
//        defaultSessionSettingsShouldBeFound("id.equals=" + id);
//        defaultSessionSettingsShouldNotBeFound("id.notEquals=" + id);
//
//        defaultSessionSettingsShouldBeFound("id.greaterThanOrEqual=" + id);
//        defaultSessionSettingsShouldNotBeFound("id.greaterThan=" + id);
//
//        defaultSessionSettingsShouldBeFound("id.lessThanOrEqual=" + id);
//        defaultSessionSettingsShouldNotBeFound("id.lessThan=" + id);
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionSettingsBySessionTimelongHoursIsEqualToSomething() throws Exception {
//        // Initialize the database
//        sessionSettingsRepository.saveAndFlush(sessionSettings);
//
//        // Get all the sessionSettingsList where sessionTimelongHours equals to DEFAULT_SESSION_TIMELONG_HOURS
//        defaultSessionSettingsShouldBeFound("sessionTimelongHours.equals=" + DEFAULT_SESSION_TIMELONG_HOURS);
//
//        // Get all the sessionSettingsList where sessionTimelongHours equals to UPDATED_SESSION_TIMELONG_HOURS
//        defaultSessionSettingsShouldNotBeFound("sessionTimelongHours.equals=" + UPDATED_SESSION_TIMELONG_HOURS);
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionSettingsBySessionTimelongHoursIsInShouldWork() throws Exception {
//        // Initialize the database
//        sessionSettingsRepository.saveAndFlush(sessionSettings);
//
//        // Get all the sessionSettingsList where sessionTimelongHours in DEFAULT_SESSION_TIMELONG_HOURS or UPDATED_SESSION_TIMELONG_HOURS
//        defaultSessionSettingsShouldBeFound(
//            "sessionTimelongHours.in=" + DEFAULT_SESSION_TIMELONG_HOURS + "," + UPDATED_SESSION_TIMELONG_HOURS
//        );
//
//        // Get all the sessionSettingsList where sessionTimelongHours equals to UPDATED_SESSION_TIMELONG_HOURS
//        defaultSessionSettingsShouldNotBeFound("sessionTimelongHours.in=" + UPDATED_SESSION_TIMELONG_HOURS);
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionSettingsBySessionTimelongHoursIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        sessionSettingsRepository.saveAndFlush(sessionSettings);
//
//        // Get all the sessionSettingsList where sessionTimelongHours is not null
//        defaultSessionSettingsShouldBeFound("sessionTimelongHours.specified=true");
//
//        // Get all the sessionSettingsList where sessionTimelongHours is null
//        defaultSessionSettingsShouldNotBeFound("sessionTimelongHours.specified=false");
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionSettingsBySessionTimelongHoursIsGreaterThanOrEqualToSomething() throws Exception {
//        // Initialize the database
//        sessionSettingsRepository.saveAndFlush(sessionSettings);
//
//        // Get all the sessionSettingsList where sessionTimelongHours is greater than or equal to DEFAULT_SESSION_TIMELONG_HOURS
//        defaultSessionSettingsShouldBeFound("sessionTimelongHours.greaterThanOrEqual=" + DEFAULT_SESSION_TIMELONG_HOURS);
//
//        // Get all the sessionSettingsList where sessionTimelongHours is greater than or equal to UPDATED_SESSION_TIMELONG_HOURS
//        defaultSessionSettingsShouldNotBeFound("sessionTimelongHours.greaterThanOrEqual=" + UPDATED_SESSION_TIMELONG_HOURS);
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionSettingsBySessionTimelongHoursIsLessThanOrEqualToSomething() throws Exception {
//        // Initialize the database
//        sessionSettingsRepository.saveAndFlush(sessionSettings);
//
//        // Get all the sessionSettingsList where sessionTimelongHours is less than or equal to DEFAULT_SESSION_TIMELONG_HOURS
//        defaultSessionSettingsShouldBeFound("sessionTimelongHours.lessThanOrEqual=" + DEFAULT_SESSION_TIMELONG_HOURS);
//
//        // Get all the sessionSettingsList where sessionTimelongHours is less than or equal to SMALLER_SESSION_TIMELONG_HOURS
//        defaultSessionSettingsShouldNotBeFound("sessionTimelongHours.lessThanOrEqual=" + SMALLER_SESSION_TIMELONG_HOURS);
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionSettingsBySessionTimelongHoursIsLessThanSomething() throws Exception {
//        // Initialize the database
//        sessionSettingsRepository.saveAndFlush(sessionSettings);
//
//        // Get all the sessionSettingsList where sessionTimelongHours is less than DEFAULT_SESSION_TIMELONG_HOURS
//        defaultSessionSettingsShouldNotBeFound("sessionTimelongHours.lessThan=" + DEFAULT_SESSION_TIMELONG_HOURS);
//
//        // Get all the sessionSettingsList where sessionTimelongHours is less than UPDATED_SESSION_TIMELONG_HOURS
//        defaultSessionSettingsShouldBeFound("sessionTimelongHours.lessThan=" + UPDATED_SESSION_TIMELONG_HOURS);
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionSettingsBySessionTimelongHoursIsGreaterThanSomething() throws Exception {
//        // Initialize the database
//        sessionSettingsRepository.saveAndFlush(sessionSettings);
//
//        // Get all the sessionSettingsList where sessionTimelongHours is greater than DEFAULT_SESSION_TIMELONG_HOURS
//        defaultSessionSettingsShouldNotBeFound("sessionTimelongHours.greaterThan=" + DEFAULT_SESSION_TIMELONG_HOURS);
//
//        // Get all the sessionSettingsList where sessionTimelongHours is greater than SMALLER_SESSION_TIMELONG_HOURS
//        defaultSessionSettingsShouldBeFound("sessionTimelongHours.greaterThan=" + SMALLER_SESSION_TIMELONG_HOURS);
//    }
//
//    /**
//     * Executes the search, and checks that the default entity is returned.
//     */
//    private void defaultSessionSettingsShouldBeFound(String filter) throws Exception {
//        restSessionSettingsMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.[*].id").value(hasItem(sessionSettings.getId().intValue())))
//            .andExpect(jsonPath("$.[*].sessionTimelongHours").value(hasItem(DEFAULT_SESSION_TIMELONG_HOURS)));
//
//        // Check, that the count call also returns 1
//        restSessionSettingsMockMvc
//            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(content().string("1"));
//    }
//
//    /**
//     * Executes the search, and checks that the default entity is not returned.
//     */
//    private void defaultSessionSettingsShouldNotBeFound(String filter) throws Exception {
//        restSessionSettingsMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$").isArray())
//            .andExpect(jsonPath("$").isEmpty());
//
//        // Check, that the count call also returns 0
//        restSessionSettingsMockMvc
//            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(content().string("0"));
//    }
//
//    @Test
//    @Transactional
//    void getNonExistingSessionSettings() throws Exception {
//        // Get the sessionSettings
//        restSessionSettingsMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
//    }
//
//    @Test
//    @Transactional
//    void putExistingSessionSettings() throws Exception {
//        // Initialize the database
//        sessionSettingsRepository.saveAndFlush(sessionSettings);
//
//        int databaseSizeBeforeUpdate = sessionSettingsRepository.findAll().size();
//
//        // Update the sessionSettings
//        SessionSettings updatedSessionSettings = sessionSettingsRepository.findById(sessionSettings.getId()).orElseThrow();
//        // Disconnect from session so that the updates on updatedSessionSettings are not directly saved in db
//        em.detach(updatedSessionSettings);
//        updatedSessionSettings.sessionTimelongHours(UPDATED_SESSION_TIMELONG_HOURS);
//        SessionSettingsDTO sessionSettingsDTO = sessionSettingsMapper.toDto(updatedSessionSettings);
//
//        restSessionSettingsMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, sessionSettingsDTO.getId())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(sessionSettingsDTO))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the SessionSettings in the database
//        List<SessionSettings> sessionSettingsList = sessionSettingsRepository.findAll();
//        assertThat(sessionSettingsList).hasSize(databaseSizeBeforeUpdate);
//        SessionSettings testSessionSettings = sessionSettingsList.get(sessionSettingsList.size() - 1);
//        assertThat(testSessionSettings.getSessionTimelongHours()).isEqualTo(UPDATED_SESSION_TIMELONG_HOURS);
//    }
//
//    @Test
//    @Transactional
//    void putNonExistingSessionSettings() throws Exception {
//        int databaseSizeBeforeUpdate = sessionSettingsRepository.findAll().size();
//        sessionSettings.setId(longCount.incrementAndGet());
//
//        // Create the SessionSettings
//        SessionSettingsDTO sessionSettingsDTO = sessionSettingsMapper.toDto(sessionSettings);
//
//        // If the entity doesn't have an ID, it will throw BadRequestAlertException
//        restSessionSettingsMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, sessionSettingsDTO.getId())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(sessionSettingsDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the SessionSettings in the database
//        List<SessionSettings> sessionSettingsList = sessionSettingsRepository.findAll();
//        assertThat(sessionSettingsList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void putWithIdMismatchSessionSettings() throws Exception {
//        int databaseSizeBeforeUpdate = sessionSettingsRepository.findAll().size();
//        sessionSettings.setId(longCount.incrementAndGet());
//
//        // Create the SessionSettings
//        SessionSettingsDTO sessionSettingsDTO = sessionSettingsMapper.toDto(sessionSettings);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restSessionSettingsMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(sessionSettingsDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the SessionSettings in the database
//        List<SessionSettings> sessionSettingsList = sessionSettingsRepository.findAll();
//        assertThat(sessionSettingsList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void putWithMissingIdPathParamSessionSettings() throws Exception {
//        int databaseSizeBeforeUpdate = sessionSettingsRepository.findAll().size();
//        sessionSettings.setId(longCount.incrementAndGet());
//
//        // Create the SessionSettings
//        SessionSettingsDTO sessionSettingsDTO = sessionSettingsMapper.toDto(sessionSettings);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restSessionSettingsMockMvc
//            .perform(
//                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(sessionSettingsDTO))
//            )
//            .andExpect(status().isMethodNotAllowed());
//
//        // Validate the SessionSettings in the database
//        List<SessionSettings> sessionSettingsList = sessionSettingsRepository.findAll();
//        assertThat(sessionSettingsList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void partialUpdateSessionSettingsWithPatch() throws Exception {
//        // Initialize the database
//        sessionSettingsRepository.saveAndFlush(sessionSettings);
//
//        int databaseSizeBeforeUpdate = sessionSettingsRepository.findAll().size();
//
//        // Update the sessionSettings using partial update
//        SessionSettings partialUpdatedSessionSettings = new SessionSettings();
//        partialUpdatedSessionSettings.setId(sessionSettings.getId());
//
//        restSessionSettingsMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, partialUpdatedSessionSettings.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedSessionSettings))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the SessionSettings in the database
//        List<SessionSettings> sessionSettingsList = sessionSettingsRepository.findAll();
//        assertThat(sessionSettingsList).hasSize(databaseSizeBeforeUpdate);
//        SessionSettings testSessionSettings = sessionSettingsList.get(sessionSettingsList.size() - 1);
//        assertThat(testSessionSettings.getSessionTimelongHours()).isEqualTo(DEFAULT_SESSION_TIMELONG_HOURS);
//    }
//
//    @Test
//    @Transactional
//    void fullUpdateSessionSettingsWithPatch() throws Exception {
//        // Initialize the database
//        sessionSettingsRepository.saveAndFlush(sessionSettings);
//
//        int databaseSizeBeforeUpdate = sessionSettingsRepository.findAll().size();
//
//        // Update the sessionSettings using partial update
//        SessionSettings partialUpdatedSessionSettings = new SessionSettings();
//        partialUpdatedSessionSettings.setId(sessionSettings.getId());
//
//        partialUpdatedSessionSettings.sessionTimelongHours(UPDATED_SESSION_TIMELONG_HOURS);
//
//        restSessionSettingsMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, partialUpdatedSessionSettings.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedSessionSettings))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the SessionSettings in the database
//        List<SessionSettings> sessionSettingsList = sessionSettingsRepository.findAll();
//        assertThat(sessionSettingsList).hasSize(databaseSizeBeforeUpdate);
//        SessionSettings testSessionSettings = sessionSettingsList.get(sessionSettingsList.size() - 1);
//        assertThat(testSessionSettings.getSessionTimelongHours()).isEqualTo(UPDATED_SESSION_TIMELONG_HOURS);
//    }
//
//    @Test
//    @Transactional
//    void patchNonExistingSessionSettings() throws Exception {
//        int databaseSizeBeforeUpdate = sessionSettingsRepository.findAll().size();
//        sessionSettings.setId(longCount.incrementAndGet());
//
//        // Create the SessionSettings
//        SessionSettingsDTO sessionSettingsDTO = sessionSettingsMapper.toDto(sessionSettings);
//
//        // If the entity doesn't have an ID, it will throw BadRequestAlertException
//        restSessionSettingsMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, sessionSettingsDTO.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(sessionSettingsDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the SessionSettings in the database
//        List<SessionSettings> sessionSettingsList = sessionSettingsRepository.findAll();
//        assertThat(sessionSettingsList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void patchWithIdMismatchSessionSettings() throws Exception {
//        int databaseSizeBeforeUpdate = sessionSettingsRepository.findAll().size();
//        sessionSettings.setId(longCount.incrementAndGet());
//
//        // Create the SessionSettings
//        SessionSettingsDTO sessionSettingsDTO = sessionSettingsMapper.toDto(sessionSettings);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restSessionSettingsMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(sessionSettingsDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the SessionSettings in the database
//        List<SessionSettings> sessionSettingsList = sessionSettingsRepository.findAll();
//        assertThat(sessionSettingsList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void patchWithMissingIdPathParamSessionSettings() throws Exception {
//        int databaseSizeBeforeUpdate = sessionSettingsRepository.findAll().size();
//        sessionSettings.setId(longCount.incrementAndGet());
//
//        // Create the SessionSettings
//        SessionSettingsDTO sessionSettingsDTO = sessionSettingsMapper.toDto(sessionSettings);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restSessionSettingsMockMvc
//            .perform(
//                patch(ENTITY_API_URL)
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(sessionSettingsDTO))
//            )
//            .andExpect(status().isMethodNotAllowed());
//
//        // Validate the SessionSettings in the database
//        List<SessionSettings> sessionSettingsList = sessionSettingsRepository.findAll();
//        assertThat(sessionSettingsList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void deleteSessionSettings() throws Exception {
//        // Initialize the database
//        sessionSettingsRepository.saveAndFlush(sessionSettings);
//
//        int databaseSizeBeforeDelete = sessionSettingsRepository.findAll().size();
//
//        // Delete the sessionSettings
//        restSessionSettingsMockMvc
//            .perform(delete(ENTITY_API_URL_ID, sessionSettings.getId()).accept(MediaType.APPLICATION_JSON))
//            .andExpect(status().isNoContent());
//
//        // Validate the database contains one less item
//        List<SessionSettings> sessionSettingsList = sessionSettingsRepository.findAll();
//        assertThat(sessionSettingsList).hasSize(databaseSizeBeforeDelete - 1);
//    }
//}
