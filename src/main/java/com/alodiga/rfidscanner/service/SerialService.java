package com.alodiga.rfidscanner.service;

import com.alodiga.rfidscanner.domain.Serial;
import com.alodiga.rfidscanner.repository.SerialRepository;
import com.alodiga.rfidscanner.service.dto.SerialDTO;
import com.alodiga.rfidscanner.service.mapper.SerialMapper;
import java.util.Optional;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.alodiga.rfidscanner.domain.Serial}.
 */
@Service
@Transactional
public class SerialService {

    private final Logger log = LoggerFactory.getLogger(SerialService.class);

    private final SerialRepository serialRepository;

    private final SerialMapper serialMapper;

    public SerialService(SerialRepository serialRepository, SerialMapper serialMapper) {
        this.serialRepository = serialRepository;
        this.serialMapper = serialMapper;
    }

    /**
     * Save a serial.
     *
     * @param serialDTO the entity to save.
     * @return the persisted entity.
     */
    public SerialDTO save(SerialDTO serialDTO) {
        log.debug("Request to save Serial : {}", serialDTO);
        Serial serial = serialMapper.toEntity(serialDTO);
        serial = serialRepository.save(serial);
        return serialMapper.toDto(serial);
    }

    /**
     * Update a serial.
     *
     * @param serialDTO the entity to save.
     * @return the persisted entity.
     */
    public SerialDTO update(SerialDTO serialDTO) {
        log.debug("Request to update Serial : {}", serialDTO);
        Serial serial = serialMapper.toEntity(serialDTO);
        serial = serialRepository.save(serial);
        return serialMapper.toDto(serial);
    }

    /**
     * Partially update a serial.
     *
     * @param serialDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<SerialDTO> partialUpdate(SerialDTO serialDTO) {
        log.debug("Request to partially update Serial : {}", serialDTO);

        return serialRepository
            .findById(serialDTO.getId())
            .map(existingSerial -> {
                serialMapper.partialUpdate(existingSerial, serialDTO);

                return existingSerial;
            })
            .map(serialRepository::save)
            .map(serialMapper::toDto);
    }

    /**
     * Get all the serials.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<SerialDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Serials");
        return serialRepository.findAll(pageable).map(serialMapper::toDto);
    }

    /**
     * Get one serial by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<SerialDTO> findOne(Long id) {
        log.debug("Request to get Serial : {}", id);
        return serialRepository.findById(id).map(serialMapper::toDto);
    }

    /**
     * Delete the serial by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        log.debug("Request to delete Serial : {}", id);
        serialRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Optional<SerialDTO> findSerial(String serial) {
        log.debug("Request to get Serial : {}", serial);
        return serialRepository.findOneSerial(serial).map(serialMapper::toDto);
    }
}
