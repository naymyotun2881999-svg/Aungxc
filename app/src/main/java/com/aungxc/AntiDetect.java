package com.aungxc;

import java.util.Random;

public class AntiDetect {
    private static final Random r = new Random();

    public static void randomDelay() {
        try {
            Thread.sleep(12 + r.nextInt(16));
        } catch (InterruptedException ignored) {}
    }

    public static float jitter(float v) {
        return v + (r.nextFloat() - 0.5f) * 2.0f;
    }

    public static boolean shouldAct() {
        return r.nextInt(100) < 70;
    }
}