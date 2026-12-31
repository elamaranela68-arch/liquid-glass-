package com.liquidglass.app;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(60, 60, 60, 60);
        root.setBackground(new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{0xFF020B24, 0xFF001F54, 0xFF003A8C}));

        root.addView(getLayoutInflater()
            .inflate(R.layout.clock_widget, root, false),
            new LinearLayout.LayoutParams(-1, 700));

        Button button = new Button(this);
        button.setText("Wallpaper மாற்று");
        button.setTextColor(0xFFFFFFFF);
        button.setTextSize(18);
        button.setAllCaps(false);
        button.setBackgroundResource(R.drawable.glass);
        button.setOnClickListener(v -> startActivity(Intent.createChooser(
            new Intent(Intent.ACTION_SET_WALLPAPER), "Wallpaper")));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, 160);
        p.topMargin = 60;
        root.addView(button, p);
        setContentView(root);
    }
}
