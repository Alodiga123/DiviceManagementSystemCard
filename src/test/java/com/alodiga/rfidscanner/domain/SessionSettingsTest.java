//package com.alodiga.rfidscanner.domain;
//
//import static com.alodiga.rfidscanner.domain.SessionSettingsTestSamples.*;
//import static org.assertj.core.api.Assertions.assertThat;
//
//import com.alodiga.rfidscanner.web.rest.TestUtil;
//import org.junit.jupiter.api.Test;
//
//class SessionSettingsTest {
//
//    @Test
//    void equalsVerifier() throws Exception {
//        TestUtil.equalsVerifier(SessionSettings.class);
//        SessionSettings sessionSettings1 = getSessionSettingsSample1();
//        SessionSettings sessionSettings2 = new SessionSettings();
//        assertThat(sessionSettings1).isNotEqualTo(sessionSettings2);
//
//        sessionSettings2.setId(sessionSettings1.getId());
//        assertThat(sessionSettings1).isEqualTo(sessionSettings2);
//
//        sessionSettings2 = getSessionSettingsSample2();
//        assertThat(sessionSettings1).isNotEqualTo(sessionSettings2);
//    }
//}
