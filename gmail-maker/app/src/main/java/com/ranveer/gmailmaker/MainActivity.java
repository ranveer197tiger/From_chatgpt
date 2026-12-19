package com.ranveer.gmailmaker;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(246,248,252));
        getWindow().setNavigationBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        LinearLayout root = new LinearLayout(this); root.setOrientation(1);
        root.setPadding(dp(24), dp(34), dp(24), dp(24)); root.setBackgroundColor(Color.rgb(246,248,252));
        TextView brand = text("Gmail Maker", 29, Color.rgb(32,43,60), true);
        root.addView(brand);
        TextView sub = text("A simple companion for setting up Gmail accounts.", 15, Color.rgb(93,105,122), false);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1,-2); sp.topMargin=dp(8); root.addView(sub,sp);
        LinearLayout card = new LinearLayout(this); card.setOrientation(1); card.setPadding(dp(20),dp(22),dp(20),dp(22));
        card.setBackgroundColor(Color.WHITE);
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1,-2); cp.topMargin=dp(30); root.addView(card,cp);
        card.addView(text("Create a Google Account",20,Color.rgb(32,43,60),true));
        TextView info = text("Continue to Google's official signup page to create an account. Complete any verification Google requests. This app does not automate registrations or bypass verification.",14,Color.rgb(93,105,122),false);
        LinearLayout.LayoutParams ip = new LinearLayout.LayoutParams(-1,-2); ip.topMargin=dp(12); card.addView(info,ip);
        Button start = new Button(this); start.setText("Open Google signup");
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1,-2); bp.topMargin=dp(22); card.addView(start,bp);
        start.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://accounts.google.com/signup"));
            startActivity(i);
        });
        TextView footer = text("Privacy first  •  No passwords stored  •  No background account creation",12,Color.rgb(120,130,145),false);
        LinearLayout.LayoutParams fp = new LinearLayout.LayoutParams(-1,-2); fp.topMargin=dp(24); root.addView(footer,fp);
        setContentView(root);
    }
}
