//package com.alodiga.rfidscanner.domain;
//
//import java.util.Random;
//import java.util.UUID;
//import java.util.concurrent.atomic.AtomicLong;
//
//public class SerialTestSamples {
//
//    private static final Random random = new Random();
//    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
//
//    public static Serial getSerialSample1() {
//        return new Serial().id(1L).serialDevice("serialDevice1");
//    }
//
//    public static Serial getSerialSample2() {
//        return new Serial().id(2L).serialDevice("serialDevice2");
//    }
//
//    public static Serial getSerialRandomSampleGenerator() {
//        return new Serial().id(longCount.incrementAndGet()).serialDevice(UUID.randomUUID().toString());
//    }
//}
