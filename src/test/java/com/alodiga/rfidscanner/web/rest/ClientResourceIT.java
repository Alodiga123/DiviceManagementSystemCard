//package com.alodiga.rfidscanner.web.rest;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.hamcrest.Matchers.hasItem;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//import com.alodiga.rfidscanner.IntegrationTest;
//import com.alodiga.rfidscanner.domain.Client;
//import com.alodiga.rfidscanner.repository.ClientRepository;
//import com.alodiga.rfidscanner.service.dto.ClientDTO;
//import com.alodiga.rfidscanner.service.mapper.ClientMapper;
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
// * Integration tests for the {@link ClientResource} REST controller.
// */
//@IntegrationTest
//@AutoConfigureMockMvc
//@WithMockUser
//class ClientResourceIT {
//
//    private static final String DEFAULT_NAME_CLIENT = "AAAAAAAAAA";
//    private static final String UPDATED_NAME_CLIENT = "BBBBBBBBBB";
//
//    private static final Integer DEFAULT_DEVICES_ASOCIATED = 1;
//    private static final Integer UPDATED_DEVICES_ASOCIATED = 2;
//    private static final Integer SMALLER_DEVICES_ASOCIATED = 1 - 1;
//
//    private static final String ENTITY_API_URL = "/api/clients";
//    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";
//
//    private static Random random = new Random();
//    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
//
//    @Autowired
//    private ClientRepository clientRepository;
//
//    @Autowired
//    private ClientMapper clientMapper;
//
//    @Autowired
//    private EntityManager em;
//
//    @Autowired
//    private MockMvc restClientMockMvc;
//
//    private Client client;
//
//    /**
//     * Create an entity for this test.
//     *
//     * This is a static method, as tests for other entities might also need it,
//     * if they test an entity which requires the current entity.
//     */
//    public static Client createEntity(EntityManager em) {
//        Client client = new Client().nameClient(DEFAULT_NAME_CLIENT).devicesAsociated(DEFAULT_DEVICES_ASOCIATED);
//        return client;
//    }
//
//    /**
//     * Create an updated entity for this test.
//     *
//     * This is a static method, as tests for other entities might also need it,
//     * if they test an entity which requires the current entity.
//     */
//    public static Client createUpdatedEntity(EntityManager em) {
//        Client client = new Client().nameClient(UPDATED_NAME_CLIENT).devicesAsociated(UPDATED_DEVICES_ASOCIATED);
//        return client;
//    }
//
//    @BeforeEach
//    public void initTest() {
//        client = createEntity(em);
//    }
//
//    @Test
//    @Transactional
//    void createClient() throws Exception {
//        int databaseSizeBeforeCreate = clientRepository.findAll().size();
//        // Create the Client
//        ClientDTO clientDTO = clientMapper.toDto(client);
//        restClientMockMvc
//            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(clientDTO)))
//            .andExpect(status().isCreated());
//
//        // Validate the Client in the database
//        List<Client> clientList = clientRepository.findAll();
//        assertThat(clientList).hasSize(databaseSizeBeforeCreate + 1);
//        Client testClient = clientList.get(clientList.size() - 1);
//        assertThat(testClient.getNameClient()).isEqualTo(DEFAULT_NAME_CLIENT);
//        assertThat(testClient.getDevicesAsociated()).isEqualTo(DEFAULT_DEVICES_ASOCIATED);
//    }
//
//    @Test
//    @Transactional
//    void createClientWithExistingId() throws Exception {
//        // Create the Client with an existing ID
//        client.setId(1L);
//        ClientDTO clientDTO = clientMapper.toDto(client);
//
//        int databaseSizeBeforeCreate = clientRepository.findAll().size();
//
//        // An entity with an existing ID cannot be created, so this API call must fail
//        restClientMockMvc
//            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(clientDTO)))
//            .andExpect(status().isBadRequest());
//
//        // Validate the Client in the database
//        List<Client> clientList = clientRepository.findAll();
//        assertThat(clientList).hasSize(databaseSizeBeforeCreate);
//    }
//
//    @Test
//    @Transactional
//    void getAllClients() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        // Get all the clientList
//        restClientMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.[*].id").value(hasItem(client.getId().intValue())))
//            .andExpect(jsonPath("$.[*].nameClient").value(hasItem(DEFAULT_NAME_CLIENT)))
//            .andExpect(jsonPath("$.[*].devicesAsociated").value(hasItem(DEFAULT_DEVICES_ASOCIATED)));
//    }
//
//    @Test
//    @Transactional
//    void getClient() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        // Get the client
//        restClientMockMvc
//            .perform(get(ENTITY_API_URL_ID, client.getId()))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.id").value(client.getId().intValue()))
//            .andExpect(jsonPath("$.nameClient").value(DEFAULT_NAME_CLIENT))
//            .andExpect(jsonPath("$.devicesAsociated").value(DEFAULT_DEVICES_ASOCIATED));
//    }
//
//    @Test
//    @Transactional
//    void getClientsByIdFiltering() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        Long id = client.getId();
//
//        defaultClientShouldBeFound("id.equals=" + id);
//        defaultClientShouldNotBeFound("id.notEquals=" + id);
//
//        defaultClientShouldBeFound("id.greaterThanOrEqual=" + id);
//        defaultClientShouldNotBeFound("id.greaterThan=" + id);
//
//        defaultClientShouldBeFound("id.lessThanOrEqual=" + id);
//        defaultClientShouldNotBeFound("id.lessThan=" + id);
//    }
//
//    @Test
//    @Transactional
//    void getAllClientsByNameClientIsEqualToSomething() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        // Get all the clientList where nameClient equals to DEFAULT_NAME_CLIENT
//        defaultClientShouldBeFound("nameClient.equals=" + DEFAULT_NAME_CLIENT);
//
//        // Get all the clientList where nameClient equals to UPDATED_NAME_CLIENT
//        defaultClientShouldNotBeFound("nameClient.equals=" + UPDATED_NAME_CLIENT);
//    }
//
//    @Test
//    @Transactional
//    void getAllClientsByNameClientIsInShouldWork() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        // Get all the clientList where nameClient in DEFAULT_NAME_CLIENT or UPDATED_NAME_CLIENT
//        defaultClientShouldBeFound("nameClient.in=" + DEFAULT_NAME_CLIENT + "," + UPDATED_NAME_CLIENT);
//
//        // Get all the clientList where nameClient equals to UPDATED_NAME_CLIENT
//        defaultClientShouldNotBeFound("nameClient.in=" + UPDATED_NAME_CLIENT);
//    }
//
//    @Test
//    @Transactional
//    void getAllClientsByNameClientIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        // Get all the clientList where nameClient is not null
//        defaultClientShouldBeFound("nameClient.specified=true");
//
//        // Get all the clientList where nameClient is null
//        defaultClientShouldNotBeFound("nameClient.specified=false");
//    }
//
//    @Test
//    @Transactional
//    void getAllClientsByNameClientContainsSomething() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        // Get all the clientList where nameClient contains DEFAULT_NAME_CLIENT
//        defaultClientShouldBeFound("nameClient.contains=" + DEFAULT_NAME_CLIENT);
//
//        // Get all the clientList where nameClient contains UPDATED_NAME_CLIENT
//        defaultClientShouldNotBeFound("nameClient.contains=" + UPDATED_NAME_CLIENT);
//    }
//
//    @Test
//    @Transactional
//    void getAllClientsByNameClientNotContainsSomething() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        // Get all the clientList where nameClient does not contain DEFAULT_NAME_CLIENT
//        defaultClientShouldNotBeFound("nameClient.doesNotContain=" + DEFAULT_NAME_CLIENT);
//
//        // Get all the clientList where nameClient does not contain UPDATED_NAME_CLIENT
//        defaultClientShouldBeFound("nameClient.doesNotContain=" + UPDATED_NAME_CLIENT);
//    }
//
//    @Test
//    @Transactional
//    void getAllClientsByDevicesAsociatedIsEqualToSomething() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        // Get all the clientList where devicesAsociated equals to DEFAULT_DEVICES_ASOCIATED
//        defaultClientShouldBeFound("devicesAsociated.equals=" + DEFAULT_DEVICES_ASOCIATED);
//
//        // Get all the clientList where devicesAsociated equals to UPDATED_DEVICES_ASOCIATED
//        defaultClientShouldNotBeFound("devicesAsociated.equals=" + UPDATED_DEVICES_ASOCIATED);
//    }
//
//    @Test
//    @Transactional
//    void getAllClientsByDevicesAsociatedIsInShouldWork() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        // Get all the clientList where devicesAsociated in DEFAULT_DEVICES_ASOCIATED or UPDATED_DEVICES_ASOCIATED
//        defaultClientShouldBeFound("devicesAsociated.in=" + DEFAULT_DEVICES_ASOCIATED + "," + UPDATED_DEVICES_ASOCIATED);
//
//        // Get all the clientList where devicesAsociated equals to UPDATED_DEVICES_ASOCIATED
//        defaultClientShouldNotBeFound("devicesAsociated.in=" + UPDATED_DEVICES_ASOCIATED);
//    }
//
//    @Test
//    @Transactional
//    void getAllClientsByDevicesAsociatedIsNullOrNotNull() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        // Get all the clientList where devicesAsociated is not null
//        defaultClientShouldBeFound("devicesAsociated.specified=true");
//
//        // Get all the clientList where devicesAsociated is null
//        defaultClientShouldNotBeFound("devicesAsociated.specified=false");
//    }
//
//    @Test
//    @Transactional
//    void getAllClientsByDevicesAsociatedIsGreaterThanOrEqualToSomething() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        // Get all the clientList where devicesAsociated is greater than or equal to DEFAULT_DEVICES_ASOCIATED
//        defaultClientShouldBeFound("devicesAsociated.greaterThanOrEqual=" + DEFAULT_DEVICES_ASOCIATED);
//
//        // Get all the clientList where devicesAsociated is greater than or equal to UPDATED_DEVICES_ASOCIATED
//        defaultClientShouldNotBeFound("devicesAsociated.greaterThanOrEqual=" + UPDATED_DEVICES_ASOCIATED);
//    }
//
//    @Test
//    @Transactional
//    void getAllClientsByDevicesAsociatedIsLessThanOrEqualToSomething() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        // Get all the clientList where devicesAsociated is less than or equal to DEFAULT_DEVICES_ASOCIATED
//        defaultClientShouldBeFound("devicesAsociated.lessThanOrEqual=" + DEFAULT_DEVICES_ASOCIATED);
//
//        // Get all the clientList where devicesAsociated is less than or equal to SMALLER_DEVICES_ASOCIATED
//        defaultClientShouldNotBeFound("devicesAsociated.lessThanOrEqual=" + SMALLER_DEVICES_ASOCIATED);
//    }
//
//    @Test
//    @Transactional
//    void getAllClientsByDevicesAsociatedIsLessThanSomething() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        // Get all the clientList where devicesAsociated is less than DEFAULT_DEVICES_ASOCIATED
//        defaultClientShouldNotBeFound("devicesAsociated.lessThan=" + DEFAULT_DEVICES_ASOCIATED);
//
//        // Get all the clientList where devicesAsociated is less than UPDATED_DEVICES_ASOCIATED
//        defaultClientShouldBeFound("devicesAsociated.lessThan=" + UPDATED_DEVICES_ASOCIATED);
//    }
//
//    @Test
//    @Transactional
//    void getAllClientsByDevicesAsociatedIsGreaterThanSomething() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        // Get all the clientList where devicesAsociated is greater than DEFAULT_DEVICES_ASOCIATED
//        defaultClientShouldNotBeFound("devicesAsociated.greaterThan=" + DEFAULT_DEVICES_ASOCIATED);
//
//        // Get all the clientList where devicesAsociated is greater than SMALLER_DEVICES_ASOCIATED
//        defaultClientShouldBeFound("devicesAsociated.greaterThan=" + SMALLER_DEVICES_ASOCIATED);
//    }
//
//    /**
//     * Executes the search, and checks that the default entity is returned.
//     */
//    private void defaultClientShouldBeFound(String filter) throws Exception {
//        restClientMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$.[*].id").value(hasItem(client.getId().intValue())))
//            .andExpect(jsonPath("$.[*].nameClient").value(hasItem(DEFAULT_NAME_CLIENT)))
//            .andExpect(jsonPath("$.[*].devicesAsociated").value(hasItem(DEFAULT_DEVICES_ASOCIATED)));
//
//        // Check, that the count call also returns 1
//        restClientMockMvc
//            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(content().string("1"));
//    }
//
//    /**
//     * Executes the search, and checks that the default entity is not returned.
//     */
//    private void defaultClientShouldNotBeFound(String filter) throws Exception {
//        restClientMockMvc
//            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(jsonPath("$").isArray())
//            .andExpect(jsonPath("$").isEmpty());
//
//        // Check, that the count call also returns 0
//        restClientMockMvc
//            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
//            .andExpect(status().isOk())
//            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
//            .andExpect(content().string("0"));
//    }
//
//    @Test
//    @Transactional
//    void getNonExistingClient() throws Exception {
//        // Get the client
//        restClientMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
//    }
//
//    @Test
//    @Transactional
//    void putExistingClient() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        int databaseSizeBeforeUpdate = clientRepository.findAll().size();
//
//        // Update the client
//        Client updatedClient = clientRepository.findById(client.getId()).orElseThrow();
//        // Disconnect from session so that the updates on updatedClient are not directly saved in db
//        em.detach(updatedClient);
//        updatedClient.nameClient(UPDATED_NAME_CLIENT).devicesAsociated(UPDATED_DEVICES_ASOCIATED);
//        ClientDTO clientDTO = clientMapper.toDto(updatedClient);
//
//        restClientMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, clientDTO.getId())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(clientDTO))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the Client in the database
//        List<Client> clientList = clientRepository.findAll();
//        assertThat(clientList).hasSize(databaseSizeBeforeUpdate);
//        Client testClient = clientList.get(clientList.size() - 1);
//        assertThat(testClient.getNameClient()).isEqualTo(UPDATED_NAME_CLIENT);
//        assertThat(testClient.getDevicesAsociated()).isEqualTo(UPDATED_DEVICES_ASOCIATED);
//    }
//
//    @Test
//    @Transactional
//    void putNonExistingClient() throws Exception {
//        int databaseSizeBeforeUpdate = clientRepository.findAll().size();
//        client.setId(longCount.incrementAndGet());
//
//        // Create the Client
//        ClientDTO clientDTO = clientMapper.toDto(client);
//
//        // If the entity doesn't have an ID, it will throw BadRequestAlertException
//        restClientMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, clientDTO.getId())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(clientDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Client in the database
//        List<Client> clientList = clientRepository.findAll();
//        assertThat(clientList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void putWithIdMismatchClient() throws Exception {
//        int databaseSizeBeforeUpdate = clientRepository.findAll().size();
//        client.setId(longCount.incrementAndGet());
//
//        // Create the Client
//        ClientDTO clientDTO = clientMapper.toDto(client);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restClientMockMvc
//            .perform(
//                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
//                    .contentType(MediaType.APPLICATION_JSON)
//                    .content(TestUtil.convertObjectToJsonBytes(clientDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Client in the database
//        List<Client> clientList = clientRepository.findAll();
//        assertThat(clientList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void putWithMissingIdPathParamClient() throws Exception {
//        int databaseSizeBeforeUpdate = clientRepository.findAll().size();
//        client.setId(longCount.incrementAndGet());
//
//        // Create the Client
//        ClientDTO clientDTO = clientMapper.toDto(client);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restClientMockMvc
//            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(TestUtil.convertObjectToJsonBytes(clientDTO)))
//            .andExpect(status().isMethodNotAllowed());
//
//        // Validate the Client in the database
//        List<Client> clientList = clientRepository.findAll();
//        assertThat(clientList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void partialUpdateClientWithPatch() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        int databaseSizeBeforeUpdate = clientRepository.findAll().size();
//
//        // Update the client using partial update
//        Client partialUpdatedClient = new Client();
//        partialUpdatedClient.setId(client.getId());
//
//        restClientMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, partialUpdatedClient.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedClient))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the Client in the database
//        List<Client> clientList = clientRepository.findAll();
//        assertThat(clientList).hasSize(databaseSizeBeforeUpdate);
//        Client testClient = clientList.get(clientList.size() - 1);
//        assertThat(testClient.getNameClient()).isEqualTo(DEFAULT_NAME_CLIENT);
//        assertThat(testClient.getDevicesAsociated()).isEqualTo(DEFAULT_DEVICES_ASOCIATED);
//    }
//
//    @Test
//    @Transactional
//    void fullUpdateClientWithPatch() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        int databaseSizeBeforeUpdate = clientRepository.findAll().size();
//
//        // Update the client using partial update
//        Client partialUpdatedClient = new Client();
//        partialUpdatedClient.setId(client.getId());
//
//        partialUpdatedClient.nameClient(UPDATED_NAME_CLIENT).devicesAsociated(UPDATED_DEVICES_ASOCIATED);
//
//        restClientMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, partialUpdatedClient.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(partialUpdatedClient))
//            )
//            .andExpect(status().isOk());
//
//        // Validate the Client in the database
//        List<Client> clientList = clientRepository.findAll();
//        assertThat(clientList).hasSize(databaseSizeBeforeUpdate);
//        Client testClient = clientList.get(clientList.size() - 1);
//        assertThat(testClient.getNameClient()).isEqualTo(UPDATED_NAME_CLIENT);
//        assertThat(testClient.getDevicesAsociated()).isEqualTo(UPDATED_DEVICES_ASOCIATED);
//    }
//
//    @Test
//    @Transactional
//    void patchNonExistingClient() throws Exception {
//        int databaseSizeBeforeUpdate = clientRepository.findAll().size();
//        client.setId(longCount.incrementAndGet());
//
//        // Create the Client
//        ClientDTO clientDTO = clientMapper.toDto(client);
//
//        // If the entity doesn't have an ID, it will throw BadRequestAlertException
//        restClientMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, clientDTO.getId())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(clientDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Client in the database
//        List<Client> clientList = clientRepository.findAll();
//        assertThat(clientList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void patchWithIdMismatchClient() throws Exception {
//        int databaseSizeBeforeUpdate = clientRepository.findAll().size();
//        client.setId(longCount.incrementAndGet());
//
//        // Create the Client
//        ClientDTO clientDTO = clientMapper.toDto(client);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restClientMockMvc
//            .perform(
//                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
//                    .contentType("application/merge-patch+json")
//                    .content(TestUtil.convertObjectToJsonBytes(clientDTO))
//            )
//            .andExpect(status().isBadRequest());
//
//        // Validate the Client in the database
//        List<Client> clientList = clientRepository.findAll();
//        assertThat(clientList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void patchWithMissingIdPathParamClient() throws Exception {
//        int databaseSizeBeforeUpdate = clientRepository.findAll().size();
//        client.setId(longCount.incrementAndGet());
//
//        // Create the Client
//        ClientDTO clientDTO = clientMapper.toDto(client);
//
//        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
//        restClientMockMvc
//            .perform(
//                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(TestUtil.convertObjectToJsonBytes(clientDTO))
//            )
//            .andExpect(status().isMethodNotAllowed());
//
//        // Validate the Client in the database
//        List<Client> clientList = clientRepository.findAll();
//        assertThat(clientList).hasSize(databaseSizeBeforeUpdate);
//    }
//
//    @Test
//    @Transactional
//    void deleteClient() throws Exception {
//        // Initialize the database
//        clientRepository.saveAndFlush(client);
//
//        int databaseSizeBeforeDelete = clientRepository.findAll().size();
//
//        // Delete the client
//        restClientMockMvc
//            .perform(delete(ENTITY_API_URL_ID, client.getId()).accept(MediaType.APPLICATION_JSON))
//            .andExpect(status().isNoContent());
//
//        // Validate the database contains one less item
//        List<Client> clientList = clientRepository.findAll();
//        assertThat(clientList).hasSize(databaseSizeBeforeDelete - 1);
//    }
//}
