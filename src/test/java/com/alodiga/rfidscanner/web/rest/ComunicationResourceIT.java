//package com.alodiga.rfidscanner.web.rest;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.hamcrest.Matchers.hasItem;
//import static org.mockito.Mockito.*;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//import com.alodiga.rfidscanner.IntegrationTest;
//import com.alodiga.rfidscanner.domain.Comunication;
//import com.alodiga.rfidscanner.domain.Serial;
//import com.alodiga.rfidscanner.domain.Session;
//import com.alodiga.rfidscanner.repository.ComunicationRepository;
//import com.alodiga.rfidscanner.service.ComunicationService;
//import com.alodiga.rfidscanner.service.dto.ComunicationDTO;
//import com.alodiga.rfidscanner.service.mapper.ComunicationMapper;
//import jakarta.persistence.EntityManager;
//import java.time.Instant;
//import java.time.temporal.ChronoUnit;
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
// * Integration tests for the {@link ComunicationResource} REST controller.
// */
//@IntegrationTest
//@ExtendWith(MockitoExtension.class)
//@AutoConfigureMockMvc
//@WithMockUser
//class ComunicationResourceIT {
//
//    private static final String DEFAULT_CARD_DATA = "AAAAAAAAAA";
//    private static final String UPDATED_CARD_DATA = "BBBBBBBBBB";
//
//    private static final String DEFAULT_CIPHER = "AAAAAAAAAA";
//    private static final String UPDATED_CIPHER = "BBBBBBBBBB";
//
//    private static final Instant DEFAULT_DATE = Instant.ofEpochMilli(0L);
//    private static final Instant UPDATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);
//
//    private static final String ENTITY_API_URL = "/api/comunications";
//    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";
//
//    private static Random random = new Random();
//    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
//
//    @Autowired
//    private ComunicationRepository comunicationRepository;
//
//    @Mock
//    private ComunicationRepository comunicationRepositoryMock;
//
//    @Autowired
//    private ComunicationMapper comunicationMapper;
//
//    @Mock
//    private ComunicationService comunicationServiceMock;
//
//    @Autowired
//    private EntityManager em;
//
//    @Autowired
//    private MockMvc restComunicationMockMvc;
//
//    private Comunication comunication;
//
//    /**
//     * Create an entity for this test.
//     *
//     * This is a static method, as tests for other entities might also need it,
//     * if they test an entity which requires the current entity.
//     */
//    public static Comunication createEntity(EntityManager em) {
//        Comunication comunication = new Comunication().cardData(DEFAULT_CARD_DATA).cipher(DEFAULT_CIPHER).date(DEFAULT_DATE);
//        return comunication;
//    }
//
//    /**
//     * Create an updated entity for this test.
//     *
//     * This is a static method, as tests for other entities might also need it,
//     * if they test an entity which requires the current entity.
//     */
//    public static Comunication createUpdatedEntity(EntityManager em) {
//        Comunication comunication = new Comunication().cardData(UPDATED_CARD_DATA).cipher(UPDATED_CIPHER).date(UPDATED_DATE);
//        return comunication;
//    }
//
//    @BeforeEach
//    public void initTest() {
//        comunication = createEntity(em);
//    }
//
//    @Test
//    @Transactional
//    void createComunication() throws Exception {
//        int databaseSizeBeforeCreate = comunicationRepository.findAll().size();
//        // Create the Comunication
//        ComunicationDTO comunicationDTO = comunicationMapper.toDto(comunication);
//        restComunicationMockMvc
//            .perform(
//                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(comunicationDTO))
//            )
//            .andExpect(status().isCreated());
//
//        // Validate the Comunication in the database
//        List<Comunication> comunicationList = comunicationRepository.findAll();
//        assertThat(comunicationList).hasSize(databaseSizeBeforeCreate + 1);
//        Comunication testComunication = comunicationList.get(comunicationList.size() - 1);
//        assertThat(testComunication.getCardData()).isEqualTo(DEFAULT_CARD_DATA);
//        assertThat(testComunication.getCipher()).isEqualTo(DEFAULT_CIPHER);
//        assertThat(testComunication.getDate()).isEqualTo(DEFAULT_DATE);
//    }
//
//    @Test
//    @Transactional
//    void createComunicationWithExistingId() throws Exception {
//        // Create the Comunication with an existing ID
//        comunication.setId(1L);
//        ComunicationDTO comunicationDTO = comunicationMapper.toDto(comunication);
//
//        int databaseSizeBeforeCreate = comunicationRepository.findAll().size();
//
//        // An entity with an existing ID cannot be created, so this API call must fail
//        restComunicationMockMvc
//            .perform(
//                post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(comunicationDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Comunication in the database
//        List<Comunication> comunicationList = comunicationRepository.findAll();
//        assertThat(comunicationList).hasSize(databaseSizeBeforeCreate);
//    }
//
//    @Test
//    @Transactional
//    void getAllComunications() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        // Get all the comunicationList
//        restComunicationMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.[*].id").value(hasItem(comunication.getId().intValue())))
//            .andExpect(jsonPath("$.[*].cardData").value(hasItem(DEFAULT_CARD_DATA)))
//            .andExpect(jsonPath("$.[*].cipher").value(hasItem(DEFAULT_CIPHER)))
//            .andExpect(jsonPath("$.[*].date").value(hasItem(DEFAULT_DATE.toString())));
//    }
//
//    @SuppressWarnings({ "unchecked" })
//    void getAllComunicationsWithEagerRelationshipsIsEnabled() throws Exception {
//        when(comunicationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));
//
//        restComunicationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());
//
//        verify(comunicationServiceMock, times(1)).findAllWithEagerRelationships(any());
//    }
//
//    @SuppressWarnings({ "unchecked" })
//    void getAllComunicationsWithEagerRelationshipsIsNotEnabled() throws Exception {
//        when(comunicationServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));
//
//        restComunicationMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
//        verify(comunicationRepositoryMock, times(1)).findAll(any(Pageable.class));
//    }
//
//    @Test
//    @Transactional
//    void getComunication() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        // Get the comunication
//        restComunicationMockMvc
//            .perform(get(ENTITY_API_URL_ID, comunication.getId()))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.id").value(comunication.getId().intValue()))
//            .andExpect(jsonPath("$.cardData").value(DEFAULT_CARD_DATA))
//            .andExpect(jsonPath("$.cipher").value(DEFAULT_CIPHER))
//            .andExpect(jsonPath("$.date").value(DEFAULT_DATE.toString()));
//    }
//
//    @Test
//    @Transactional
//    void getComunicationsByIdFiltering() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        Long id = comunication.getId();
//
//        defaultComunicationShouldBeFound("id.equals=" + id);
//        defaultComunicationShouldNotBeFound("id.notEquals=" + id);
//
//        defaultComunicationShouldBeFound("id.greaterThanOrEqual=" + id);
//        defaultComunicationShouldNotBeFound("id.greaterThan=" + id);
//
//        defaultComunicationShouldBeFound("id.lessThanOrEqual=" + id);
//        defaultComunicationShouldNotBeFound("id.lessThan=" + id);
//    }
//
//    @Test
//    @Transactional
//    void getAllComunicationsByCardDataIsEqualToSomething() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        // Get all the comunicationList where cardData equals to DEFAULT_CARD_DATA
//        defaultComunicationShouldBeFound("cardData.equals=" + DEFAULT_CARD_DATA);
//
//        // Get all the comunicationList where cardData equals to UPDATED_CARD_DATA
//        defaultComunicationShouldNotBeFound("cardData.equals=" + UPDATED_CARD_DATA);
//    }
//
//    @Test
//    @Transactional
//    void getAllComunicationsByCardDataIsInShouldWork() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        // Get all the comunicationList where cardData in DEFAULT_CARD_DATA or UPDATED_CARD_DATA
//        defaultComunicationShouldBeFound("cardData.in=" + DEFAULT_CARD_DATA + "," + UPDATED_CARD_DATA);
//
//        // Get all the comunicationList where cardData equals to UPDATED_CARD_DATA
//        defaultComunicationShouldNotBeFound("cardData.in=" + UPDATED_CARD_DATA);
//    }
//
//    @Test
//    @Transactional
//    void getAllComunicationsByCardDataIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        // Get all the comunicationList where cardData is not null
//        defaultComunicationShouldBeFound("cardData.specified=true");
//
//        // Get all the comunicationList where cardData is null
//        defaultComunicationShouldNotBeFound("cardData.specified=false");
//    }
//
//    @Test
//    @Transactional
//    void getAllComunicationsByCardDataContainsSomething() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        // Get all the comunicationList where cardData contains DEFAULT_CARD_DATA
//        defaultComunicationShouldBeFound("cardData.contains=" + DEFAULT_CARD_DATA);
//
//        // Get all the comunicationList where cardData contains UPDATED_CARD_DATA
//        defaultComunicationShouldNotBeFound("cardData.contains=" + UPDATED_CARD_DATA);
//    }
//
//    @Test
//    @Transactional
//    void getAllComunicationsByCardDataNotContainsSomething() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        // Get all the comunicationList where cardData does not contain DEFAULT_CARD_DATA
//        defaultComunicationShouldNotBeFound("cardData.doesNotContain=" + DEFAULT_CARD_DATA);
//
//        // Get all the comunicationList where cardData does not contain UPDATED_CARD_DATA
//        defaultComunicationShouldBeFound("cardData.doesNotContain=" + UPDATED_CARD_DATA);
//    }
//
//    @Test
//    @Transactional
//    void getAllComunicationsByCipherIsEqualToSomething() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        // Get all the comunicationList where cipher equals to DEFAULT_CIPHER
//        defaultComunicationShouldBeFound("cipher.equals=" + DEFAULT_CIPHER);
//
//        // Get all the comunicationList where cipher equals to UPDATED_CIPHER
//        defaultComunicationShouldNotBeFound("cipher.equals=" + UPDATED_CIPHER);
//    }
//
//    @Test
//    @Transactional
//    void getAllComunicationsByCipherIsInShouldWork() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        // Get all the comunicationList where cipher in DEFAULT_CIPHER or UPDATED_CIPHER
//        defaultComunicationShouldBeFound("cipher.in=" + DEFAULT_CIPHER + "," + UPDATED_CIPHER);
//
//        // Get all the comunicationList where cipher equals to UPDATED_CIPHER
//        defaultComunicationShouldNotBeFound("cipher.in=" + UPDATED_CIPHER);
//    }
//
//    @Test
//    @Transactional
//    void getAllComunicationsByCipherIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        // Get all the comunicationList where cipher is not null
//        defaultComunicationShouldBeFound("cipher.specified=true");
//
//        // Get all the comunicationList where cipher is null
//        defaultComunicationShouldNotBeFound("cipher.specified=false");
//    }
//
//    @Test
//    @Transactional
//    void getAllComunicationsByCipherContainsSomething() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        // Get all the comunicationList where cipher contains DEFAULT_CIPHER
//        defaultComunicationShouldBeFound("cipher.contains=" + DEFAULT_CIPHER);
//
//        // Get all the comunicationList where cipher contains UPDATED_CIPHER
//        defaultComunicationShouldNotBeFound("cipher.contains=" + UPDATED_CIPHER);
//    }
//
//    @Test
//    @Transactional
//    void getAllComunicationsByCipherNotContainsSomething() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        // Get all the comunicationList where cipher does not contain DEFAULT_CIPHER
//        defaultComunicationShouldNotBeFound("cipher.doesNotContain=" + DEFAULT_CIPHER);
//
//        // Get all the comunicationList where cipher does not contain UPDATED_CIPHER
//        defaultComunicationShouldBeFound("cipher.doesNotContain=" + UPDATED_CIPHER);
//    }
//
//    @Test
//    @Transactional
//    void getAllComunicationsByDateIsEqualToSomething() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        // Get all the comunicationList where date equals to DEFAULT_DATE
//        defaultComunicationShouldBeFound("date.equals=" + DEFAULT_DATE);
//
//        // Get all the comunicationList where date equals to UPDATED_DATE
//        defaultComunicationShouldNotBeFound("date.equals=" + UPDATED_DATE);
//    }
//
//    @Test
//    @Transactional
//    void getAllComunicationsByDateIsInShouldWork() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        // Get all the comunicationList where date in DEFAULT_DATE or UPDATED_DATE
//        defaultComunicationShouldBeFound("date.in=" + DEFAULT_DATE + "," + UPDATED_DATE);
//
//        // Get all the comunicationList where date equals to UPDATED_DATE
//        defaultComunicationShouldNotBeFound("date.in=" + UPDATED_DATE);
//    }
//
//    @Test
//    @Transactional
//    void getAllComunicationsByDateIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        // Get all the comunicationList where date is not null
//        defaultComunicationShouldBeFound("date.specified=true");
//
//        // Get all the comunicationList where date is null
//        defaultComunicationShouldNotBeFound("date.specified=false");
//    }
//
//    @Test
//    @Transactional
//    void getAllComunicationsBySerialIsEqualToSomething() throws Exception {
//        Serial serial;
//        if (TestUtil.findAll(em, Serial.class).isEmpty()) {
//            comunicationRepository.saveAndFlush(comunication);
//            serial = SerialResourceIT.createEntity(em);
//        } else {
//            serial = TestUtil.findAll(em, Serial.class).get(0);
//        }
//        em.persist(serial);
//        em.flush();
//        comunication.setSerial(serial);
//        comunicationRepository.saveAndFlush(comunication);
//        Long serialId = serial.getId();
//        // Get all the comunicationList where serial equals to serialId
//        defaultComunicationShouldBeFound("serialId.equals=" + serialId);
//
//        // Get all the comunicationList where serial equals to (serialId + 1)
//        defaultComunicationShouldNotBeFound("serialId.equals=" + (serialId + 1));
//    }
//
//    @Test
//    @Transactional
//    void getAllComunicationsBySessionIsEqualToSomething() throws Exception {
//        Session session;
//        if (TestUtil.findAll(em, Session.class).isEmpty()) {
//            comunicationRepository.saveAndFlush(comunication);
//            session = SessionResourceIT.createEntity(em);
//        } else {
//            session = TestUtil.findAll(em, Session.class).get(0);
//        }
//        em.persist(session);
//        em.flush();
//        comunication.setSession(session);
//        comunicationRepository.saveAndFlush(comunication);
//        Long sessionId = session.getId();
//        // Get all the comunicationList where session equals to sessionId
//        defaultComunicationShouldBeFound("sessionId.equals=" + sessionId);
//
//        // Get all the comunicationList where session equals to (sessionId + 1)
//        defaultComunicationShouldNotBeFound("sessionId.equals=" + (sessionId + 1));
//    }
//
//    /**
//     * Executes the search, and checks that the default entity is returned.
//     */
//    private void defaultComunicationShouldBeFound(String filter) throws Exception {
//        restComunicationMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.[*].id").value(hasItem(comunication.getId().intValue())))
//            .andExpect(jsonPath("$.[*].cardData").value(hasItem(DEFAULT_CARD_DATA)))
//            .andExpect(jsonPath("$.[*].cipher").value(hasItem(DEFAULT_CIPHER)))
//            .andExpect(jsonPath("$.[*].date").value(hasItem(DEFAULT_DATE.toString())));
//
//        // Check, that the count call also returns 1
//        restComunicationMockMvc
//            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(content().string("1"));
//    }
//
//    /**
//     * Executes the search, and checks that the default entity is not returned.
//     */
//    private void defaultComunicationShouldNotBeFound(String filter) throws Exception {
//        restComunicationMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$").isArray())
//            .andExpect(jsonPath("$").isEmpty());
//
//        // Check, that the count call also returns 0
//        restComunicationMockMvc
//            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(content().string("0"));
//    }
//
//    @Test
//    @Transactional
//    void getNonExistingComunication() throws Exception {
//        // Get the comunication
//        restComunicationMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
//    }
//
//    @Test
//    @Transactional
//    void putExistingComunication() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        int databaseSizeBeforeUpdate = comunicationRepository.findAll().size();
//
//        // Update the comunication
//        Comunication updatedComunication = comunicationRepository.findById(comunication.getId()).orElseThrow();
//        // Disconnect from session so that the updates on updatedComunication are not directly saved in db
//        em.detach(updatedComunication);
//        updatedComunication.cardData(UPDATED_CARD_DATA).cipher(UPDATED_CIPHER).date(UPDATED_DATE);
//        ComunicationDTO comunicationDTO = comunicationMapper.toDto(updatedComunication);
//
//        restComunicationMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, comunicationDTO.getId())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(comunicationDTO))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the Comunication in the database
//        List<Comunication> comunicationList = comunicationRepository.findAll();
//        assertThat(comunicationList).hasSize(databaseSizeBeforeUpdate);
//        Comunication testComunication = comunicationList.get(comunicationList.size() - 1);
//        assertThat(testComunication.getCardData()).isEqualTo(UPDATED_CARD_DATA);
//        assertThat(testComunication.getCipher()).isEqualTo(UPDATED_CIPHER);
//        assertThat(testComunication.getDate()).isEqualTo(UPDATED_DATE);
//    }
//
//    @Test
//    @Transactional
//    void putNonExistingComunication() throws Exception {
//        int databaseSizeBeforeUpdate = comunicationRepository.findAll().size();
//        comunication.setId(longCount.incrementAndGet());
//
//        // Create the Comunication
//        ComunicationDTO comunicationDTO = comunicationMapper.toDto(comunication);
//
//        // If the entity doesn't have an ID, it will throw BadRequestAlertException
//        restComunicationMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, comunicationDTO.getId())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(comunicationDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Comunication in the database
//        List<Comunication> comunicationList = comunicationRepository.findAll();
//        assertThat(comunicationList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void putWithIdMismatchComunication() throws Exception {
//        int databaseSizeBeforeUpdate = comunicationRepository.findAll().size();
//        comunication.setId(longCount.incrementAndGet());
//
//        // Create the Comunication
//        ComunicationDTO comunicationDTO = comunicationMapper.toDto(comunication);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restComunicationMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(comunicationDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Comunication in the database
//        List<Comunication> comunicationList = comunicationRepository.findAll();
//        assertThat(comunicationList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void putWithMissingIdPathParamComunication() throws Exception {
//        int databaseSizeBeforeUpdate = comunicationRepository.findAll().size();
//        comunication.setId(longCount.incrementAndGet());
//
//        // Create the Comunication
//        ComunicationDTO comunicationDTO = comunicationMapper.toDto(comunication);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restComunicationMockMvc
//            .perform(
//                put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(comunicationDTO))
//            )
//            .andExpect(status().isMethodNotAllowed());
//
//        // Validate the Comunication in the database
//        List<Comunication> comunicationList = comunicationRepository.findAll();
//        assertThat(comunicationList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void partialUpdateComunicationWithPatch() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        int databaseSizeBeforeUpdate = comunicationRepository.findAll().size();
//
//        // Update the comunication using partial update
//        Comunication partialUpdatedComunication = new Comunication();
//        partialUpdatedComunication.setId(comunication.getId());
//
//        partialUpdatedComunication.cipher(UPDATED_CIPHER).date(UPDATED_DATE);
//
//        restComunicationMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, partialUpdatedComunication.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedComunication))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the Comunication in the database
//        List<Comunication> comunicationList = comunicationRepository.findAll();
//        assertThat(comunicationList).hasSize(databaseSizeBeforeUpdate);
//        Comunication testComunication = comunicationList.get(comunicationList.size() - 1);
//        assertThat(testComunication.getCardData()).isEqualTo(DEFAULT_CARD_DATA);
//        assertThat(testComunication.getCipher()).isEqualTo(UPDATED_CIPHER);
//        assertThat(testComunication.getDate()).isEqualTo(UPDATED_DATE);
//    }
//
//    @Test
//    @Transactional
//    void fullUpdateComunicationWithPatch() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        int databaseSizeBeforeUpdate = comunicationRepository.findAll().size();
//
//        // Update the comunication using partial update
//        Comunication partialUpdatedComunication = new Comunication();
//        partialUpdatedComunication.setId(comunication.getId());
//
//        partialUpdatedComunication.cardData(UPDATED_CARD_DATA).cipher(UPDATED_CIPHER).date(UPDATED_DATE);
//
//        restComunicationMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, partialUpdatedComunication.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedComunication))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the Comunication in the database
//        List<Comunication> comunicationList = comunicationRepository.findAll();
//        assertThat(comunicationList).hasSize(databaseSizeBeforeUpdate);
//        Comunication testComunication = comunicationList.get(comunicationList.size() - 1);
//        assertThat(testComunication.getCardData()).isEqualTo(UPDATED_CARD_DATA);
//        assertThat(testComunication.getCipher()).isEqualTo(UPDATED_CIPHER);
//        assertThat(testComunication.getDate()).isEqualTo(UPDATED_DATE);
//    }
//
//    @Test
//    @Transactional
//    void patchNonExistingComunication() throws Exception {
//        int databaseSizeBeforeUpdate = comunicationRepository.findAll().size();
//        comunication.setId(longCount.incrementAndGet());
//
//        // Create the Comunication
//        ComunicationDTO comunicationDTO = comunicationMapper.toDto(comunication);
//
//        // If the entity doesn't have an ID, it will throw BadRequestAlertException
//        restComunicationMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, comunicationDTO.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(comunicationDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Comunication in the database
//        List<Comunication> comunicationList = comunicationRepository.findAll();
//        assertThat(comunicationList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void patchWithIdMismatchComunication() throws Exception {
//        int databaseSizeBeforeUpdate = comunicationRepository.findAll().size();
//        comunication.setId(longCount.incrementAndGet());
//
//        // Create the Comunication
//        ComunicationDTO comunicationDTO = comunicationMapper.toDto(comunication);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restComunicationMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(comunicationDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Comunication in the database
//        List<Comunication> comunicationList = comunicationRepository.findAll();
//        assertThat(comunicationList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void patchWithMissingIdPathParamComunication() throws Exception {
//        int databaseSizeBeforeUpdate = comunicationRepository.findAll().size();
//        comunication.setId(longCount.incrementAndGet());
//
//        // Create the Comunication
//        ComunicationDTO comunicationDTO = comunicationMapper.toDto(comunication);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restComunicationMockMvc
//            .perform(
//                patch(ENTITY_API_URL)
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(comunicationDTO))
//            )
//            .andExpect(status().isMethodNotAllowed());
//
//        // Validate the Comunication in the database
//        List<Comunication> comunicationList = comunicationRepository.findAll();
//        assertThat(comunicationList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void deleteComunication() throws Exception {
//        // Initialize the database
//        comunicationRepository.saveAndFlush(comunication);
//
//        int databaseSizeBeforeDelete = comunicationRepository.findAll().size();
//
//        // Delete the comunication
//        restComunicationMockMvc
//            .perform(delete(ENTITY_API_URL_ID, comunication.getId()).accept(MediaType.APPLICATION_JSON))
//            .andExpect(status().isNoContent());
//
//        // Validate the database contains one less item
//        List<Comunication> comunicationList = comunicationRepository.findAll();
//        assertThat(comunicationList).hasSize(databaseSizeBeforeDelete - 1);
//    }
//}
