package com.alodiga.rfidscanner.service.mapper;

import com.alodiga.rfidscanner.domain.Serial;
import com.alodiga.rfidscanner.domain.Session;
import com.alodiga.rfidscanner.service.dto.SerialDTO;
import com.alodiga.rfidscanner.service.dto.SessionDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Session} and its DTO {@link SessionDTO}.
 */
@Mapper(componentModel = "spring")
public interface SessionMapper extends EntityMapper<SessionDTO, Session> {
    @Mapping(target = "serial", source = "serial", qualifiedByName = "serialSerialDevice")
    SessionDTO toDto(Session s);

    @Named("serialSerialDevice")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "serialDevice", source = "serialDevice")
    SerialDTO toDtoSerialSerialDevice(Serial serial);
}
