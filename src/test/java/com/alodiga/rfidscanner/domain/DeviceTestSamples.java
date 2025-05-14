//package com.alodiga.rfidscanner.domain;
//
//import java.util.Random;
//import java.util.UUID;
//import java.util.concurrent.atomic.AtomicLong;
//
//public class DeviceTestSamples {
//
//    private static final Random random = new Random();
//    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
//
//    public static Device getDeviceSample1() {
//        return new Device()
//            .id(1L)
//            .lastComunication("lastComunication1")
//            .lastIpUsed("lastIpUsed1")
//            .firstStartInDay("firstStartInDay1")
//            .lastStartInDay("lastStartInDay1");
//    }
//
//    public static Device getDeviceSample2() {
//        return new Device()
//            .id(2L)
//            .lastComunication("lastComunication2")
//            .lastIpUsed("lastIpUsed2")
//            .firstStartInDay("firstStartInDay2")
//            .lastStartInDay("lastStartInDay2");
//    }
//
//    public static Device getDeviceRandomSampleGenerator() {
//        return new Device()
//            .id(longCount.incrementAndGet())
//            .lastComunication(UUID.randomUUID().toString())
//            .lastIpUsed(UUID.randomUUID().toString())
//            .firstStartInDay(UUID.randomUUID().toString())
//            .lastStartInDay(UUID.randomUUID().toString());
//    }
//}
