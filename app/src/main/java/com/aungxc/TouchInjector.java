package com.aungxc;

public class TouchInjector {
    public static void move(int x, int y) {
        try {
            Runtime.getRuntime().exec(new String[]{
                "sh", "-c", "input tap " + x + " " + y
            });
        } catch (Exception ignored) {}
    }
}