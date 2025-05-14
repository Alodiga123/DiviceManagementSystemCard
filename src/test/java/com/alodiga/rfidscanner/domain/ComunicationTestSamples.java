//package com.alodiga.rfidscanner.domain;
//
//import java.util.Random;
//import java.util.UUID;
//import java.util.concurrent.atomic.AtomicLong;
//
//public class ComunicationTestSamples {
//
//    private static final Random random = new Random();
//    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
//
//    public static Comunication getComunicationSample1() {
//        return new Comunication().id(1L).cardData("cardData1").cipher("cipher1");
//    }
//
//    public static Comunication getComunicationSample2() {
//        return new Comunication().id(2L).cardData("cardData2").cipher("cipher2");
//    }
//
//    public static Comunication getComunicationRandomSampleGenerator() {
//        return new Comunication()
//            .id(longCount.incrementAndGet())
//            .cardData(UUID.randomUUID().toString())
//            .cipher(UUID.randomUUID().toString());
//    }
//}
