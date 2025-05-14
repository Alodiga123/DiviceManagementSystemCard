//package com.alodiga.rfidscanner.domain;
//
//import static com.alodiga.rfidscanner.domain.ClientTestSamples.*;
//import static com.alodiga.rfidscanner.domain.DeviceTestSamples.*;
//import static com.alodiga.rfidscanner.domain.SerialTestSamples.*;
//import static org.assertj.core.api.Assertions.assertThat;
//
//import com.alodiga.rfidscanner.web.rest.TestUtil;
//import org.junit.jupiter.api.Test;
//
//class DeviceTest {
//
//    @Test
//    void equalsVerifier() throws Exception {
//        TestUtil.equalsVerifier(Device.class);
//        Device device1 = getDeviceSample1();
//        Device device2 = new Device();
//        assertThat(device1).isNotEqualTo(device2);
//
//        device2.setId(device1.getId());
//        assertThat(device1).isEqualTo(device2);
//
//        device2 = getDeviceSample2();
//        assertThat(device1).isNotEqualTo(device2);
//    }
//
//    @Test
//    void clientTest() throws Exception {
//        Device device = getDeviceRandomSampleGenerator();
//        Client clientBack = getClientRandomSampleGenerator();
//
//        device.setClient(clientBack);
//        assertThat(device.getClient()).isEqualTo(clientBack);
//
//        device.client(null);
//        assertThat(device.getClient()).isNull();
//    }
//
//    @Test
//    void serialTest() throws Exception {
//        Device device = getDeviceRandomSampleGenerator();
//        Serial serialBack = getSerialRandomSampleGenerator();
//
//        device.setSerial(serialBack);
//        assertThat(device.getSerial()).isEqualTo(serialBack);
//
//        device.serial(null);
//        assertThat(device.getSerial()).isNull();
//    }
//}
