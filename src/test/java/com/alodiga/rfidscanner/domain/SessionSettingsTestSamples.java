//package com.alodiga.rfidscanner.domain;
//
//import java.util.Random;
//import java.util.concurrent.atomic.AtomicInteger;
//import java.util.concurrent.atomic.AtomicLong;
//
//public class SessionSettingsTestSamples {
//
//    private static final Random random = new Random();
//    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
//    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));
//
//    public static SessionSettings getSessionSettingsSample1() {
//        return new SessionSettings().id(1L).sessionTimelongHours(1);
//    }
//
//    public static SessionSettings getSessionSettingsSample2() {
//        return new SessionSettings().id(2L).sessionTimelongHours(2);
//    }
//
//    public static SessionSettings getSessionSettingsRandomSampleGenerator() {
//        return new SessionSettings().id(longCount.incrementAndGet()).sessionTimelongHours(intCount.incrementAndGet());
//    }
//}
