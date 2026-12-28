package com.aungxc;

import android.content.Context;
import android.graphics.PixelFormat;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.Switch;

public class OverlayMenu {
    public static boolean autoAim = false;
    public static boolean mapHack = false;
    private static LinearLayout panel;

    public static void show(Context ctx) {
        if (panel != null) return;
        WindowManager wm = (WindowManager) ctx.getSystemService(Context.WINDOW_SERVICE);
        panel = new LinearLayout(ctx);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setBackgroundColor(0x88000000);

        Switch swAim = new Switch(ctx);
        swAim.setText("Auto Aim");
        swAim.setTextColor(0xFFFFFFFF);
        swAim.setOnCheckedChangeListener((b, v) -> autoAim = v);

        Switch swMap = new Switch(ctx);
        swMap.setText("Map Hack");
        swMap.setTextColor(0xFFFFFFFF);
        swMap.setOnCheckedChangeListener((b, v) -> mapHack = v);

        panel.addView(swAim);
        panel.addView(swMap);

        WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT);
        lp.gravity = Gravity.TOP | Gravity.START;
        lp.x = 60;
        lp.y = 120;

        wm.addView(panel, lp);
    }

    public static void hide(Context ctx) {
        if (panel == null) return;
        WindowManager wm = (WindowManager) ctx.getSystemService(Context.WINDOW_SERVICE);
        wm.removeView(panel);
        panel = null;
    }
}