package com.aungxc;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.view.View;
import android.view.WindowManager;

import java.util.List;

public class EspOverlay {
    private static View view;

    public static void show(final Context ctx, final List<Unit> units,
                            final float[] matrix, final int sw, final int sh) {
        if (view != null) return;
        WindowManager wm = (WindowManager) ctx.getSystemService(Context.WINDOW_SERVICE);

        view = new View(ctx) {
            Paint box = new Paint();
            Paint hp = new Paint();

            {
                box.setColor(Color.RED);
                box.setStyle(Paint.Style.STROKE);
                box.setStrokeWidth(3f);
                hp.setColor(Color.GREEN);
            }

            @Override
            protected void onDraw(Canvas c) {
                if (!OverlayMenu.mapHack) { invalidate(); return; }

                for (Unit u : units) {
                    if (u.hp <= 0) continue;
                    float[] sp = WorldToScreen.project(u.x, u.y, u.z, matrix, sw, sh);
                    if (sp == null) continue;

                    float x = sp[0], y = sp[1];
                    c.drawRect(x - 25, y - 70, x + 25, y, box);
                    c.drawRect(x - 25, y, x - 25 + 50 * (u.hp / u.maxHp), y + 4, hp);
                }
                invalidate();
            }
        };

        WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE |
            WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE,
            PixelFormat.TRANSLUCENT);

        wm.addView(view, lp);
    }

    public static void hide(Context ctx) {
        if (view == null) return;
        WindowManager wm = (WindowManager) ctx.getSystemService(Context.WINDOW_SERVICE);
        wm.removeView(view);
        view = null;
    }
}