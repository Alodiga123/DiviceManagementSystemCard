//package com.alodiga.rfidscanner.domain;
//
//import static com.alodiga.rfidscanner.domain.SerialTestSamples.*;
//import static com.alodiga.rfidscanner.domain.SessionTestSamples.*;
//import static org.assertj.core.api.Assertions.assertThat;
//
//import com.alodiga.rfidscanner.web.rest.TestUtil;
//import org.junit.jupiter.api.Test;
//
//class SessionTest {
//
//    @Test
//    void equalsVerifier() throws Exception {
//        TestUtil.equalsVerifier(Session.class);
//        Session session1 = getSessionSample1();
//        Session session2 = new Session();
//        assertThat(session1).isNotEqualTo(session2);
//
//        session2.setId(session1.getId());
//        assertThat(session1).isEqualTo(session2);
//
//        session2 = getSessionSample2();
//        assertThat(session1).isNotEqualTo(session2);
//    }
//
//    @Test
//    void serialTest() throws Exception {
//        Session session = getSessionRandomSampleGenerator();
//        Serial serialBack = getSerialRandomSampleGenerator();
//
//        session.setSerial(serialBack);
//        assertThat(session.getSerial()).isEqualTo(serialBack);
//
//        session.serial(null);
//        assertThat(session.getSerial()).isNull();
//    }
//}
