//package com.alodiga.rfidscanner.service.dto;
//
//import static org.assertj.core.api.Assertions.assertThat;
//
//import com.alodiga.rfidscanner.web.rest.TestUtil;
//import org.junit.jupiter.api.Test;
//
//class ComunicationDTOTest {
//
//    @Test
//    void dtoEqualsVerifier() throws Exception {
//        TestUtil.equalsVerifier(ComunicationDTO.class);
//        ComunicationDTO comunicationDTO1 = new ComunicationDTO();
//        comunicationDTO1.setId(1L);
//        ComunicationDTO comunicationDTO2 = new ComunicationDTO();
//        assertThat(comunicationDTO1).isNotEqualTo(comunicationDTO2);
//        comunicationDTO2.setId(comunicationDTO1.getId());
//        assertThat(comunicationDTO1).isEqualTo(comunicationDTO2);
//        comunicationDTO2.setId(2L);
//        assertThat(comunicationDTO1).isNotEqualTo(comunicationDTO2);
//        comunicationDTO1.setId(null);
//        assertThat(comunicationDTO1).isNotEqualTo(comunicationDTO2);
//    }
//}
