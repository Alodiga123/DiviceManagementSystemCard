//package com.alodiga.rfidscanner.domain;
//
//import java.util.Random;
//import java.util.UUID;
//import java.util.concurrent.atomic.AtomicLong;
//
//public class SessionTestSamples {
//
//    private static final Random random = new Random();
//    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
//
//    public static Session getSessionSample1() {
//        return new Session().id(1L).sesionUUID(UUID.fromString("23d8dc04-a48b-45d9-a01d-4b728f0ad4aa"));
//    }
//
//    public static Session getSessionSample2() {
//        return new Session().id(2L).sesionUUID(UUID.fromString("ad79f240-3727-46c3-b89f-2cf6ebd74367"));
//    }
//
//    public static Session getSessionRandomSampleGenerator() {
//        return new Session().id(longCount.incrementAndGet()).sesionUUID(UUID.randomUUID());
//    }
//}
