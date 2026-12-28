package com.aungxc;

import java.util.List;

public class AutoAim {
    private static final float FOV = 140f;
    private static final float SMOOTH = 0.35f;

    public static Unit selectTarget(List<Unit> units, float cx, float cy,
                                    int myTeam, float[] matrix, int sw, int sh) {
        Unit best = null;
        float bestScore = Float.MAX_VALUE;

        for (Unit u : units) {
            if (u.team == myTeam || u.hp <= 0) continue;
            float[] sp = WorldToScreen.project(u.x, u.y, u.z, matrix, sw, sh);
            if (sp == null) continue;

            float d = (float) Math.hypot(sp[0] - cx, sp[1] - cy);
            if (d > FOV) continue;

            float score = d * 0.6f + (u.hp / u.maxHp) * 100f;
            if (score < bestScore) {
                bestScore = score;
                best = u;
            }
        }
        return best;
    }

    public static void apply(float cx, float cy, float tx, float ty) {
        float nx = cx + (tx - cx) * SMOOTH;
        float ny = cy + (ty - cy) * SMOOTH;
        TouchInjector.move((int) nx, (int) ny);
    }
}