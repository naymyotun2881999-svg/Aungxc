package com.aungxc;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout ll = new LinearLayout(this);
        ll.setOrientation(LinearLayout.VERTICAL);

        Button start = new Button(this);
        start.setText("Start Mod");
        start.setOnClickListener(v -> startService(new Intent(this, ModService.class)));

        Button stop = new Button(this);
        stop.setText("Stop Mod");
        stop.setOnClickListener(v -> stopService(new Intent(this, ModService.class)));

        ll.addView(start);
        ll.addView(stop);
        setContentView(ll);
    }
}