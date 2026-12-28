package com.aungxc;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

import java.util.List;

public class ModService extends Service {
    private volatile boolean running = true;
    private Thread loop;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        OverlayMenu.show(this);
        loop = new Thread(() -> {
            while (running) {
                int pid = GameReader.findPid();
                if (pid > 0) {
                    List<Unit> units = GameReader.readUnits(pid);
                    float[] matrix = GameReader.readMatrix(pid);
                    int sw = 1920, sh = 1080;
                    float cx = sw / 2f, cy = sh / 2f;

                    if (OverlayMenu.mapHack) {
                        EspOverlay.show(getApplicationContext(), units, matrix, sw, sh);
                    } else {
                        EspOverlay.hide(getApplicationContext());
                    }

                    if (OverlayMenu.autoAim && AntiDetect.shouldAct()) {
                        Unit t = AutoAim.selectTarget(units, cx, cy, 0, matrix, sw, sh);
                        if (t != null) {
                            float[] sp = WorldToScreen.project(t.x, t.y, t.z, matrix, sw, sh);
                            if (sp != null) {
                                AutoAim.apply(AntiDetect.jitter(cx), AntiDetect.jitter(cy), sp[0], sp[1]);
                            }
                        }
                    }
                    AntiDetect.randomDelay();
                }
                try { Thread.sleep(16); } catch (InterruptedException e) { break; }
            }
        });
        loop.start();
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        running = false;
        if (loop != null) loop.interrupt();
        OverlayMenu.hide(this);
        EspOverlay.hide(this);
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}