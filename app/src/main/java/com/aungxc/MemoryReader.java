package com.aungxc;

public class MemoryReader {
    private static int attachedPid = -1;

    static {
        System.loadLibrary("memreader");
    }

    public native int attach(int pid);
    public native byte[] read(long addr, int size);
    public native void write(long addr, byte[] data);
    public native void detach();

    public static byte[] intToBytes(int v) {
        return new byte[]{
            (byte)(v & 0xff),
            (byte)((v >> 8) & 0xff),
            (byte)((v >> 16) & 0xff),
            (byte)((v >> 24) & 0xff)
        };
    }

    public static int readInt(int pid, long addr) {
        MemoryReader mr = new MemoryReader();
        if (mr.attach(pid) != 0) return 0;
        byte[] b = mr.read(addr, 4);
        mr.detach();
        return (b[0] & 0xff) | ((b[1] & 0xff) << 8) |
               ((b[2] & 0xff) << 16) | ((b[3] & 0xff) << 24);
    }

    public static float readFloat(int pid, long addr) {
        return Float.intBitsToFloat(readInt(pid, addr));
    }

    public static long readPtr(int pid, long addr) {
        MemoryReader mr = new MemoryReader();
        if (mr.attach(pid) != 0) return 0L;
        byte[] b = mr.read(addr, 8);
        mr.detach();
        long v = 0;
        for (int i = 0; i < 8; i++) v |= ((long)(b[i] & 0xff)) << (8 * i);
        return v;
    }

    public static long moduleBase(int pid, String name) {
        return 0L;
    }
}