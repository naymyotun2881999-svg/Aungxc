package com.aungxc;

public class WorldToScreen {
    public static float[] project(float x, float y, float z, float[] matrix, int screenW, int screenH) {
        if (matrix == null || matrix.length < 16) return null;

        float clipX = matrix[0] * x + matrix[4] * y + matrix[8] * z + matrix[12];
        float clipY = matrix[1] * x + matrix[5] * y + matrix[9] * z + matrix[13];
        float clipW = matrix[3] * x + matrix[7] * y + matrix[11] * z + matrix[15];

        if (clipW <= 0.01f) return null;

        float ndcX = clipX / clipW;
        float ndcY = clipY / clipW;

        return new float[]{
            (ndcX * 0.5f + 0.5f) * screenW,
            (1.0f - (ndcY * 0.5f + 0.5f)) * screenH
        };
    }
}