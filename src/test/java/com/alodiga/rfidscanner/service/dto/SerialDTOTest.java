//package com.alodiga.rfidscanner.service.dto;
//
//import static org.assertj.core.api.Assertions.assertThat;
//
//import com.alodiga.rfidscanner.web.rest.TestUtil;
//import org.junit.jupiter.api.Test;
//
//class SerialDTOTest {
//
//    @Test
//    void dtoEqualsVerifier() throws Exception {
//        TestUtil.equalsVerifier(SerialDTO.class);
//        SerialDTO serialDTO1 = new SerialDTO();
//        serialDTO1.setId(1L);
//        SerialDTO serialDTO2 = new SerialDTO();
//        assertThat(serialDTO1).isNotEqualTo(serialDTO2);
//        serialDTO2.setId(serialDTO1.getId());
//        assertThat(serialDTO1).isEqualTo(serialDTO2);
//        serialDTO2.setId(2L);
//        assertThat(serialDTO1).isNotEqualTo(serialDTO2);
//        serialDTO1.setId(null);
//        assertThat(serialDTO1).isNotEqualTo(serialDTO2);
//    }
//}
