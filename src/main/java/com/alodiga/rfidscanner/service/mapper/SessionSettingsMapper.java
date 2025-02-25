package com.alodiga.rfidscanner.service.mapper;

import com.alodiga.rfidscanner.domain.SessionSettings;
import com.alodiga.rfidscanner.service.dto.SessionSettingsDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link SessionSettings} and its DTO {@link SessionSettingsDTO}.
 */
@Mapper(componentModel = "spring")
public interface SessionSettingsMapper extends EntityMapper<SessionSettingsDTO, SessionSettings> {}
