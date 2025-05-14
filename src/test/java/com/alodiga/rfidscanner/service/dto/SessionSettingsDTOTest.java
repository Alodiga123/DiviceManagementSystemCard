//package com.alodiga.rfidscanner.service.dto;
//
//import static org.assertj.core.api.Assertions.assertThat;
//
//import com.alodiga.rfidscanner.web.rest.TestUtil;
//import org.junit.jupiter.api.Test;
//
//class SessionSettingsDTOTest {
//
//    @Test
//    void dtoEqualsVerifier() throws Exception {
//        TestUtil.equalsVerifier(SessionSettingsDTO.class);
//        SessionSettingsDTO sessionSettingsDTO1 = new SessionSettingsDTO();
//        sessionSettingsDTO1.setId(1L);
//        SessionSettingsDTO sessionSettingsDTO2 = new SessionSettingsDTO();
//        assertThat(sessionSettingsDTO1).isNotEqualTo(sessionSettingsDTO2);
//        sessionSettingsDTO2.setId(sessionSettingsDTO1.getId());
//        assertThat(sessionSettingsDTO1).isEqualTo(sessionSettingsDTO2);
//        sessionSettingsDTO2.setId(2L);
//        assertThat(sessionSettingsDTO1).isNotEqualTo(sessionSettingsDTO2);
//        sessionSettingsDTO1.setId(null);
//        assertThat(sessionSettingsDTO1).isNotEqualTo(sessionSettingsDTO2);
//    }
//}
