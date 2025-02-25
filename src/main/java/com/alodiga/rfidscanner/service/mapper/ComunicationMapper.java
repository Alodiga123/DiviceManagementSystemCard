package com.alodiga.rfidscanner.service.mapper;

import com.alodiga.rfidscanner.domain.Comunication;
import com.alodiga.rfidscanner.domain.Serial;
import com.alodiga.rfidscanner.domain.Session;
import com.alodiga.rfidscanner.service.dto.ComunicationDTO;
import com.alodiga.rfidscanner.service.dto.SerialDTO;
import com.alodiga.rfidscanner.service.dto.SessionDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Comunication} and its DTO {@link ComunicationDTO}.
 */
@Mapper(componentModel = "spring")
public interface ComunicationMapper extends EntityMapper<ComunicationDTO, Comunication> {
    @Mapping(target = "serial", source = "serial", qualifiedByName = "serialSerialDevice")
    @Mapping(target = "session", source = "session", qualifiedByName = "sessionSesionUUID")
    ComunicationDTO toDto(Comunication s);

    @Named("serialSerialDevice")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "serialDevice", source = "serialDevice")
    SerialDTO toDtoSerialSerialDevice(Serial serial);

    @Named("sessionSesionUUID")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "sesionUUID", source = "sesionUUID")
    SessionDTO toDtoSessionSesionUUID(Session session);
}
