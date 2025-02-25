package com.alodiga.rfidscanner.service.mapper;

import com.alodiga.rfidscanner.domain.Client;
import com.alodiga.rfidscanner.service.dto.ClientDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Client} and its DTO {@link ClientDTO}.
 */
@Mapper(componentModel = "spring")
public interface ClientMapper extends EntityMapper<ClientDTO, Client> {}
