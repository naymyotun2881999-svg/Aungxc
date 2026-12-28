package com.aungxc;

import java.io.File;
import java.io.FileInputStream;

public class ProcessHelper {
    public static int find(String packageName) {
        File[] dirs = new File("/proc").listFiles();
        if (dirs == null) return -1;

        for (File d : dirs) {
            if (!d.getName().matches("\\d+")) continue;
            File cmd = new File(d, "cmdline");
            if (!cmd.exists()) continue;

            try {
                FileInputStream in = new FileInputStream(cmd);
                byte[] buf = new byte[128];
                int n = in.read(buf);
                in.close();

                if (n > 0) {
                    String name = new String(buf, 0, n).trim();
                    if (name.equals(packageName)) {
                        return Integer.parseInt(d.getName());
                    }
                }
            } catch (Exception ignored) {}
        }
        return -1;
    }
}