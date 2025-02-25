package com.alodiga.rfidscanner.service.mapper;

import com.alodiga.rfidscanner.domain.Serial;
import com.alodiga.rfidscanner.service.dto.SerialDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Serial} and its DTO {@link SerialDTO}.
 */
@Mapper(componentModel = "spring")
public interface SerialMapper extends EntityMapper<SerialDTO, Serial> {}
