//package com.alodiga.rfidscanner.domain;
//
//import static com.alodiga.rfidscanner.domain.SerialTestSamples.*;
//import static org.assertj.core.api.Assertions.assertThat;
//
//import com.alodiga.rfidscanner.web.rest.TestUtil;
//import org.junit.jupiter.api.Test;
//
//class SerialTest {
//
//    @Test
//    void equalsVerifier() throws Exception {
//        TestUtil.equalsVerifier(Serial.class);
//        Serial serial1 = getSerialSample1();
//        Serial serial2 = new Serial();
//        assertThat(serial1).isNotEqualTo(serial2);
//
//        serial2.setId(serial1.getId());
//        assertThat(serial1).isEqualTo(serial2);
//
//        serial2 = getSerialSample2();
//        assertThat(serial1).isNotEqualTo(serial2);
//    }
//}
