//package com.alodiga.rfidscanner.domain;
//
//import static com.alodiga.rfidscanner.domain.ComunicationTestSamples.*;
//import static com.alodiga.rfidscanner.domain.SerialTestSamples.*;
//import static com.alodiga.rfidscanner.domain.SessionTestSamples.*;
//import static org.assertj.core.api.Assertions.assertThat;
//
//import com.alodiga.rfidscanner.web.rest.TestUtil;
//import org.junit.jupiter.api.Test;
//
//class ComunicationTest {
//
//    @Test
//    void equalsVerifier() throws Exception {
//        TestUtil.equalsVerifier(Comunication.class);
//        Comunication comunication1 = getComunicationSample1();
//        Comunication comunication2 = new Comunication();
//        assertThat(comunication1).isNotEqualTo(comunication2);
//
//        comunication2.setId(comunication1.getId());
//        assertThat(comunication1).isEqualTo(comunication2);
//
//        comunication2 = getComunicationSample2();
//        assertThat(comunication1).isNotEqualTo(comunication2);
//    }
//
//    @Test
//    void serialTest() throws Exception {
//        Comunication comunication = getComunicationRandomSampleGenerator();
//        Serial serialBack = getSerialRandomSampleGenerator();
//
//        comunication.setSerial(serialBack);
//        assertThat(comunication.getSerial()).isEqualTo(serialBack);
//
//        comunication.serial(null);
//        assertThat(comunication.getSerial()).isNull();
//    }
//
//    @Test
//    void sessionTest() throws Exception {
//        Comunication comunication = getComunicationRandomSampleGenerator();
//        Session sessionBack = getSessionRandomSampleGenerator();
//
//        comunication.setSession(sessionBack);
//        assertThat(comunication.getSession()).isEqualTo(sessionBack);
//
//        comunication.session(null);
//        assertThat(comunication.getSession()).isNull();
//    }
//}
