//package com.alodiga.rfidscanner.web.rest;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.hamcrest.Matchers.hasItem;
//import static org.mockito.Mockito.*;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//import com.alodiga.rfidscanner.IntegrationTest;
//import com.alodiga.rfidscanner.domain.Serial;
//import com.alodiga.rfidscanner.domain.Session;
//import com.alodiga.rfidscanner.repository.SessionRepository;
//import com.alodiga.rfidscanner.service.SessionService;
//import com.alodiga.rfidscanner.service.dto.SessionDTO;
//import com.alodiga.rfidscanner.service.mapper.SessionMapper;
//import jakarta.persistence.EntityManager;
//import java.time.Instant;
//import java.time.temporal.ChronoUnit;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Random;
//import java.util.UUID;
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
// * Integration tests for the {@link SessionResource} REST controller.
// */
//@IntegrationTest
//@ExtendWith(MockitoExtension.class)
//@AutoConfigureMockMvc
//@WithMockUser
//class SessionResourceIT {
//
//    private static final UUID DEFAULT_SESION_UUID = UUID.randomUUID();
//    private static final UUID UPDATED_SESION_UUID = UUID.randomUUID();
//
//    private static final Instant DEFAULT_ACTIVE_UUID = Instant.ofEpochMilli(0L);
//    private static final Instant UPDATED_ACTIVE_UUID = Instant.now().truncatedTo(ChronoUnit.MILLIS);
//
//    private static final Instant DEFAULT_VALID_UNTIL = Instant.ofEpochMilli(0L);
//    private static final Instant UPDATED_VALID_UNTIL = Instant.now().truncatedTo(ChronoUnit.MILLIS);
//
//    private static final String ENTITY_API_URL = "/api/sessions";
//    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";
//
//    private static Random random = new Random();
//    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
//
//    @Autowired
//    private SessionRepository sessionRepository;
//
//    @Mock
//    private SessionRepository sessionRepositoryMock;
//
//    @Autowired
//    private SessionMapper sessionMapper;
//
//    @Mock
//    private SessionService sessionServiceMock;
//
//    @Autowired
//    private EntityManager em;
//
//    @Autowired
//    private MockMvc restSessionMockMvc;
//
//    private Session session;
//
//    /**
//     * Create an entity for this test.
//     *
//     * This is a static method, as tests for other entities might also need it,
//     * if they test an entity which requires the current entity.
//     */
//    public static Session createEntity(EntityManager em) {
//        Session session = new Session().sesionUUID(DEFAULT_SESION_UUID).activeUUID(DEFAULT_ACTIVE_UUID).validUntil(DEFAULT_VALID_UNTIL);
//        return session;
//    }
//
//    /**
//     * Create an updated entity for this test.
//     *
//     * This is a static method, as tests for other entities might also need it,
//     * if they test an entity which requires the current entity.
//     */
//    public static Session createUpdatedEntity(EntityManager em) {
//        Session session = new Session().sesionUUID(UPDATED_SESION_UUID).activeUUID(UPDATED_ACTIVE_UUID).validUntil(UPDATED_VALID_UNTIL);
//        return session;
//    }
//
//    @BeforeEach
//    public void initTest() {
//        session = createEntity(em);
//    }
//
//    @Test
//    @Transactional
//    void createSession() throws Exception {
//        int databaseSizeBeforeCreate = sessionRepository.findAll().size();
//        // Create the Session
//        SessionDTO sessionDTO = sessionMapper.toDto(session);
//        restSessionMockMvc
//            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(sessionDTO)))
//            .andExpect(status().isCreated());
//
//        // Validate the Session in the database
//        List<Session> sessionList = sessionRepository.findAll();
//        assertThat(sessionList).hasSize(databaseSizeBeforeCreate + 1);
//        Session testSession = sessionList.get(sessionList.size() - 1);
//        assertThat(testSession.getSesionUUID()).isEqualTo(DEFAULT_SESION_UUID);
//        assertThat(testSession.getActiveUUID()).isEqualTo(DEFAULT_ACTIVE_UUID);
//        assertThat(testSession.getValidUntil()).isEqualTo(DEFAULT_VALID_UNTIL);
//    }
//
//    @Test
//    @Transactional
//    void createSessionWithExistingId() throws Exception {
//        // Create the Session with an existing ID
//        session.setId(1L);
//        SessionDTO sessionDTO = sessionMapper.toDto(session);
//
//        int databaseSizeBeforeCreate = sessionRepository.findAll().size();
//
//        // An entity with an existing ID cannot be created, so this API call must fail
//        restSessionMockMvc
//            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(sessionDTO)))
//            .andExpect(status().isBadRequest());
//
//        // Validate the Session in the database
//        List<Session> sessionList = sessionRepository.findAll();
//        assertThat(sessionList).hasSize(databaseSizeBeforeCreate);
//    }
//
//    @Test
//    @Transactional
//    void getAllSessions() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        // Get all the sessionList
//        restSessionMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.[*].id").value(hasItem(session.getId().intValue())))
//            .andExpect(jsonPath("$.[*].sesionUUID").value(hasItem(DEFAULT_SESION_UUID.toString())))
//            .andExpect(jsonPath("$.[*].activeUUID").value(hasItem(DEFAULT_ACTIVE_UUID.toString())))
//            .andExpect(jsonPath("$.[*].validUntil").value(hasItem(DEFAULT_VALID_UNTIL.toString())));
//    }
//
//    @SuppressWarnings({ "unchecked" })
//    void getAllSessionsWithEagerRelationshipsIsEnabled() throws Exception {
//        when(sessionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));
//
//        restSessionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());
//
//        verify(sessionServiceMock, times(1)).findAllWithEagerRelationships(any());
//    }
//
//    @SuppressWarnings({ "unchecked" })
//    void getAllSessionsWithEagerRelationshipsIsNotEnabled() throws Exception {
//        when(sessionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));
//
//        restSessionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
//        verify(sessionRepositoryMock, times(1)).findAll(any(Pageable.class));
//    }
//
//    @Test
//    @Transactional
//    void getSession() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        // Get the session
//        restSessionMockMvc
//            .perform(get(ENTITY_API_URL_ID, session.getId()))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.id").value(session.getId().intValue()))
//            .andExpect(jsonPath("$.sesionUUID").value(DEFAULT_SESION_UUID.toString()))
//            .andExpect(jsonPath("$.activeUUID").value(DEFAULT_ACTIVE_UUID.toString()))
//            .andExpect(jsonPath("$.validUntil").value(DEFAULT_VALID_UNTIL.toString()));
//    }
//
//    @Test
//    @Transactional
//    void getSessionsByIdFiltering() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        Long id = session.getId();
//
//        defaultSessionShouldBeFound("id.equals=" + id);
//        defaultSessionShouldNotBeFound("id.notEquals=" + id);
//
//        defaultSessionShouldBeFound("id.greaterThanOrEqual=" + id);
//        defaultSessionShouldNotBeFound("id.greaterThan=" + id);
//
//        defaultSessionShouldBeFound("id.lessThanOrEqual=" + id);
//        defaultSessionShouldNotBeFound("id.lessThan=" + id);
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionsBySesionUUIDIsEqualToSomething() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        // Get all the sessionList where sesionUUID equals to DEFAULT_SESION_UUID
//        defaultSessionShouldBeFound("sesionUUID.equals=" + DEFAULT_SESION_UUID);
//
//        // Get all the sessionList where sesionUUID equals to UPDATED_SESION_UUID
//        defaultSessionShouldNotBeFound("sesionUUID.equals=" + UPDATED_SESION_UUID);
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionsBySesionUUIDIsInShouldWork() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        // Get all the sessionList where sesionUUID in DEFAULT_SESION_UUID or UPDATED_SESION_UUID
//        defaultSessionShouldBeFound("sesionUUID.in=" + DEFAULT_SESION_UUID + "," + UPDATED_SESION_UUID);
//
//        // Get all the sessionList where sesionUUID equals to UPDATED_SESION_UUID
//        defaultSessionShouldNotBeFound("sesionUUID.in=" + UPDATED_SESION_UUID);
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionsBySesionUUIDIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        // Get all the sessionList where sesionUUID is not null
//        defaultSessionShouldBeFound("sesionUUID.specified=true");
//
//        // Get all the sessionList where sesionUUID is null
//        defaultSessionShouldNotBeFound("sesionUUID.specified=false");
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionsByActiveUUIDIsEqualToSomething() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        // Get all the sessionList where activeUUID equals to DEFAULT_ACTIVE_UUID
//        defaultSessionShouldBeFound("activeUUID.equals=" + DEFAULT_ACTIVE_UUID);
//
//        // Get all the sessionList where activeUUID equals to UPDATED_ACTIVE_UUID
//        defaultSessionShouldNotBeFound("activeUUID.equals=" + UPDATED_ACTIVE_UUID);
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionsByActiveUUIDIsInShouldWork() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        // Get all the sessionList where activeUUID in DEFAULT_ACTIVE_UUID or UPDATED_ACTIVE_UUID
//        defaultSessionShouldBeFound("activeUUID.in=" + DEFAULT_ACTIVE_UUID + "," + UPDATED_ACTIVE_UUID);
//
//        // Get all the sessionList where activeUUID equals to UPDATED_ACTIVE_UUID
//        defaultSessionShouldNotBeFound("activeUUID.in=" + UPDATED_ACTIVE_UUID);
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionsByActiveUUIDIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        // Get all the sessionList where activeUUID is not null
//        defaultSessionShouldBeFound("activeUUID.specified=true");
//
//        // Get all the sessionList where activeUUID is null
//        defaultSessionShouldNotBeFound("activeUUID.specified=false");
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionsByValidUntilIsEqualToSomething() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        // Get all the sessionList where validUntil equals to DEFAULT_VALID_UNTIL
//        defaultSessionShouldBeFound("validUntil.equals=" + DEFAULT_VALID_UNTIL);
//
//        // Get all the sessionList where validUntil equals to UPDATED_VALID_UNTIL
//        defaultSessionShouldNotBeFound("validUntil.equals=" + UPDATED_VALID_UNTIL);
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionsByValidUntilIsInShouldWork() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        // Get all the sessionList where validUntil in DEFAULT_VALID_UNTIL or UPDATED_VALID_UNTIL
//        defaultSessionShouldBeFound("validUntil.in=" + DEFAULT_VALID_UNTIL + "," + UPDATED_VALID_UNTIL);
//
//        // Get all the sessionList where validUntil equals to UPDATED_VALID_UNTIL
//        defaultSessionShouldNotBeFound("validUntil.in=" + UPDATED_VALID_UNTIL);
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionsByValidUntilIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        // Get all the sessionList where validUntil is not null
//        defaultSessionShouldBeFound("validUntil.specified=true");
//
//        // Get all the sessionList where validUntil is null
//        defaultSessionShouldNotBeFound("validUntil.specified=false");
//    }
//
//    @Test
//    @Transactional
//    void getAllSessionsBySerialIsEqualToSomething() throws Exception {
//        Serial serial;
//        if (TestUtil.findAll(em, Serial.class).isEmpty()) {
//            sessionRepository.saveAndFlush(session);
//            serial = SerialResourceIT.createEntity(em);
//        } else {
//            serial = TestUtil.findAll(em, Serial.class).get(0);
//        }
//        em.persist(serial);
//        em.flush();
//        session.setSerial(serial);
//        sessionRepository.saveAndFlush(session);
//        Long serialId = serial.getId();
//        // Get all the sessionList where serial equals to serialId
//        defaultSessionShouldBeFound("serialId.equals=" + serialId);
//
//        // Get all the sessionList where serial equals to (serialId + 1)
//        defaultSessionShouldNotBeFound("serialId.equals=" + (serialId + 1));
//    }
//
//    /**
//     * Executes the search, and checks that the default entity is returned.
//     */
//    private void defaultSessionShouldBeFound(String filter) throws Exception {
//        restSessionMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.[*].id").value(hasItem(session.getId().intValue())))
//            .andExpect(jsonPath("$.[*].sesionUUID").value(hasItem(DEFAULT_SESION_UUID.toString())))
//            .andExpect(jsonPath("$.[*].activeUUID").value(hasItem(DEFAULT_ACTIVE_UUID.toString())))
//            .andExpect(jsonPath("$.[*].validUntil").value(hasItem(DEFAULT_VALID_UNTIL.toString())));
//
//        // Check, that the count call also returns 1
//        restSessionMockMvc
//            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(content().string("1"));
//    }
//
//    /**
//     * Executes the search, and checks that the default entity is not returned.
//     */
//    private void defaultSessionShouldNotBeFound(String filter) throws Exception {
//        restSessionMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$").isArray())
//            .andExpect(jsonPath("$").isEmpty());
//
//        // Check, that the count call also returns 0
//        restSessionMockMvc
//            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(content().string("0"));
//    }
//
//    @Test
//    @Transactional
//    void getNonExistingSession() throws Exception {
//        // Get the session
//        restSessionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
//    }
//
//    @Test
//    @Transactional
//    void putExistingSession() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        int databaseSizeBeforeUpdate = sessionRepository.findAll().size();
//
//        // Update the session
//        Session updatedSession = sessionRepository.findById(session.getId()).orElseThrow();
//        // Disconnect from session so that the updates on updatedSession are not directly saved in db
//        em.detach(updatedSession);
//        updatedSession.sesionUUID(UPDATED_SESION_UUID).activeUUID(UPDATED_ACTIVE_UUID).validUntil(UPDATED_VALID_UNTIL);
//        SessionDTO sessionDTO = sessionMapper.toDto(updatedSession);
//
//        restSessionMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, sessionDTO.getId())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(sessionDTO))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the Session in the database
//        List<Session> sessionList = sessionRepository.findAll();
//        assertThat(sessionList).hasSize(databaseSizeBeforeUpdate);
//        Session testSession = sessionList.get(sessionList.size() - 1);
//        assertThat(testSession.getSesionUUID()).isEqualTo(UPDATED_SESION_UUID);
//        assertThat(testSession.getActiveUUID()).isEqualTo(UPDATED_ACTIVE_UUID);
//        assertThat(testSession.getValidUntil()).isEqualTo(UPDATED_VALID_UNTIL);
//    }
//
//    @Test
//    @Transactional
//    void putNonExistingSession() throws Exception {
//        int databaseSizeBeforeUpdate = sessionRepository.findAll().size();
//        session.setId(longCount.incrementAndGet());
//
//        // Create the Session
//        SessionDTO sessionDTO = sessionMapper.toDto(session);
//
//        // If the entity doesn't have an ID, it will throw BadRequestAlertException
//        restSessionMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, sessionDTO.getId())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(sessionDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Session in the database
//        List<Session> sessionList = sessionRepository.findAll();
//        assertThat(sessionList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void putWithIdMismatchSession() throws Exception {
//        int databaseSizeBeforeUpdate = sessionRepository.findAll().size();
//        session.setId(longCount.incrementAndGet());
//
//        // Create the Session
//        SessionDTO sessionDTO = sessionMapper.toDto(session);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restSessionMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(sessionDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Session in the database
//        List<Session> sessionList = sessionRepository.findAll();
//        assertThat(sessionList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void putWithMissingIdPathParamSession() throws Exception {
//        int databaseSizeBeforeUpdate = sessionRepository.findAll().size();
//        session.setId(longCount.incrementAndGet());
//
//        // Create the Session
//        SessionDTO sessionDTO = sessionMapper.toDto(session);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restSessionMockMvc
//            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(sessionDTO)))
//            .andExpect(status().isMethodNotAllowed());
//
//        // Validate the Session in the database
//        List<Session> sessionList = sessionRepository.findAll();
//        assertThat(sessionList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void partialUpdateSessionWithPatch() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        int databaseSizeBeforeUpdate = sessionRepository.findAll().size();
//
//        // Update the session using partial update
//        Session partialUpdatedSession = new Session();
//        partialUpdatedSession.setId(session.getId());
//
//        partialUpdatedSession.activeUUID(UPDATED_ACTIVE_UUID);
//
//        restSessionMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, partialUpdatedSession.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedSession))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the Session in the database
//        List<Session> sessionList = sessionRepository.findAll();
//        assertThat(sessionList).hasSize(databaseSizeBeforeUpdate);
//        Session testSession = sessionList.get(sessionList.size() - 1);
//        assertThat(testSession.getSesionUUID()).isEqualTo(DEFAULT_SESION_UUID);
//        assertThat(testSession.getActiveUUID()).isEqualTo(UPDATED_ACTIVE_UUID);
//        assertThat(testSession.getValidUntil()).isEqualTo(DEFAULT_VALID_UNTIL);
//    }
//
//    @Test
//    @Transactional
//    void fullUpdateSessionWithPatch() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        int databaseSizeBeforeUpdate = sessionRepository.findAll().size();
//
//        // Update the session using partial update
//        Session partialUpdatedSession = new Session();
//        partialUpdatedSession.setId(session.getId());
//
//        partialUpdatedSession.sesionUUID(UPDATED_SESION_UUID).activeUUID(UPDATED_ACTIVE_UUID).validUntil(UPDATED_VALID_UNTIL);
//
//        restSessionMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, partialUpdatedSession.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedSession))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the Session in the database
//        List<Session> sessionList = sessionRepository.findAll();
//        assertThat(sessionList).hasSize(databaseSizeBeforeUpdate);
//        Session testSession = sessionList.get(sessionList.size() - 1);
//        assertThat(testSession.getSesionUUID()).isEqualTo(UPDATED_SESION_UUID);
//        assertThat(testSession.getActiveUUID()).isEqualTo(UPDATED_ACTIVE_UUID);
//        assertThat(testSession.getValidUntil()).isEqualTo(UPDATED_VALID_UNTIL);
//    }
//
//    @Test
//    @Transactional
//    void patchNonExistingSession() throws Exception {
//        int databaseSizeBeforeUpdate = sessionRepository.findAll().size();
//        session.setId(longCount.incrementAndGet());
//
//        // Create the Session
//        SessionDTO sessionDTO = sessionMapper.toDto(session);
//
//        // If the entity doesn't have an ID, it will throw BadRequestAlertException
//        restSessionMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, sessionDTO.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(sessionDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Session in the database
//        List<Session> sessionList = sessionRepository.findAll();
//        assertThat(sessionList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void patchWithIdMismatchSession() throws Exception {
//        int databaseSizeBeforeUpdate = sessionRepository.findAll().size();
//        session.setId(longCount.incrementAndGet());
//
//        // Create the Session
//        SessionDTO sessionDTO = sessionMapper.toDto(session);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restSessionMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(sessionDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Session in the database
//        List<Session> sessionList = sessionRepository.findAll();
//        assertThat(sessionList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void patchWithMissingIdPathParamSession() throws Exception {
//        int databaseSizeBeforeUpdate = sessionRepository.findAll().size();
//        session.setId(longCount.incrementAndGet());
//
//        // Create the Session
//        SessionDTO sessionDTO = sessionMapper.toDto(session);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restSessionMockMvc
//            .perform(
//                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(TestUtil.convertObjectToJsonBytes(sessionDTO))
//            )
//            .andExpect(status().isMethodNotAllowed());
//
//        // Validate the Session in the database
//        List<Session> sessionList = sessionRepository.findAll();
//        assertThat(sessionList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void deleteSession() throws Exception {
//        // Initialize the database
//        sessionRepository.saveAndFlush(session);
//
//        int databaseSizeBeforeDelete = sessionRepository.findAll().size();
//
//        // Delete the session
//        restSessionMockMvc
//            .perform(delete(ENTITY_API_URL_ID, session.getId()).accept(MediaType.APPLICATION_JSON))
//            .andExpect(status().isNoContent());
//
//        // Validate the database contains one less item
//        List<Session> sessionList = sessionRepository.findAll();
//        assertThat(sessionList).hasSize(databaseSizeBeforeDelete - 1);
//    }
//}
