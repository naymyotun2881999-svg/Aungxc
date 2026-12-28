package com.aungxc;

import java.util.ArrayList;
import java.util.List;

public class GameReader {
    public static int findPid() {
        return ProcessHelper.find("com.mobile.legends");
    }

    public static List<Unit> readUnits(int pid) {
        List<Unit> out = new ArrayList<>();
        long base = MemoryReader.moduleBase(pid, "libil2cpp.so");
        if (base == 0) return out;

        long list = MemoryReader.readPtr(pid, base + Offsets.ENTITY_LIST);
        if (list == 0) return out;

        int count = MemoryReader.readInt(pid, list + Offsets.ENTITY_COUNT);
        if (count <= 0 || count > 100) return out;

        for (int i = 0; i < count; i++) {
            long p = MemoryReader.readPtr(pid, list + Offsets.ENTITY_START + i * 8);
            if (p == 0) continue;

            float x = MemoryReader.readFloat(pid, p + Offsets.POS_X);
            float y = MemoryReader.readFloat(pid, p + Offsets.POS_Y);
            float z = MemoryReader.readFloat(pid, p + Offsets.POS_Z);
            float hp = MemoryReader.readFloat(pid, p + Offsets.HP);
            float maxHp = MemoryReader.readFloat(pid, p + Offsets.MAX_HP);
            int team = MemoryReader.readInt(pid, p + Offsets.TEAM);

            out.add(new Unit(p, x, y, z, hp, maxHp, team));
        }
        return out;
    }

    public static float[] readMatrix(int pid) {
        float[] m = new float[16];
        long base = MemoryReader.moduleBase(pid, "libil2cpp.so");
        if (base == 0) return m;

        long ptr = MemoryReader.readPtr(pid, base + Offsets.VIEW_MATRIX);
        if (ptr == 0) return m;

        for (int i = 0; i < 16; i++) {
            m[i] = MemoryReader.readFloat(pid, ptr + i * 4);
        }
        return m;
    }
}