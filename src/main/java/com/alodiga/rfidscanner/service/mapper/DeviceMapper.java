package com.alodiga.rfidscanner.service.mapper;

import com.alodiga.rfidscanner.domain.Client;
import com.alodiga.rfidscanner.domain.Device;
import com.alodiga.rfidscanner.domain.Serial;
import com.alodiga.rfidscanner.service.dto.ClientDTO;
import com.alodiga.rfidscanner.service.dto.DeviceDTO;
import com.alodiga.rfidscanner.service.dto.SerialDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Device} and its DTO {@link DeviceDTO}.
 */
@Mapper(componentModel = "spring")
public interface DeviceMapper extends EntityMapper<DeviceDTO, Device> {
    @Mapping(target = "client", source = "client", qualifiedByName = "clientNameClient")
    @Mapping(target = "serial", source = "serial", qualifiedByName = "serialSerialDevice")
    DeviceDTO toDto(Device s);

    @Named("clientNameClient")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nameClient", source = "nameClient")
    ClientDTO toDtoClientNameClient(Client client);

    @Named("serialSerialDevice")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "serialDevice", source = "serialDevice")
    SerialDTO toDtoSerialSerialDevice(Serial serial);
}
