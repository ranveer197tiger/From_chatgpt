package com.ranveer.gmailmaker;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.security.SecureRandom;

public class MainActivity extends Activity {
    private final int ink = Color.rgb(32,43,60);
    private final int muted = Color.rgb(93,105,122);
    private EditText emailInput, passwordInput;
    private TextView result;
    private String generatedPassword = "";

    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    private LinearLayout card(LinearLayout parent) {
        LinearLayout c = new LinearLayout(this); c.setOrientation(1);
        c.setPadding(dp(18),dp(20),dp(18),dp(20)); c.setBackgroundColor(Color.WHITE);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2); p.topMargin=dp(18); parent.addView(c,p); return c;
    }
    private EditText field(String hint, boolean secret) {
        EditText e = new EditText(this); e.setSingleLine(true); e.setTextSize(16); e.setHint(hint);
        if (secret) e.setInputType(129); else e.setInputType(33);
        return e;
    }
    private Button button(String label) { Button b = new Button(this); b.setText(label); return b; }
    private void copy(String value) {
        ClipboardManager cm = (ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText("Gmail credentials", value));
        Toast.makeText(this,"Copied to clipboard",Toast.LENGTH_SHORT).show();
    }
    private String makePassword() {
        final String chars = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz23456789!@#$%";
        SecureRandom random = new SecureRandom(); StringBuilder s = new StringBuilder();
        for (int i=0;i<18;i++) s.append(chars.charAt(random.nextInt(chars.length())));
        return s.toString();
    }
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(246,248,252));
        getWindow().setNavigationBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this); root.setOrientation(1);
        root.setPadding(dp(22),dp(28),dp(22),dp(28)); root.setBackgroundColor(Color.rgb(246,248,252));
        scroll.addView(root);

        root.addView(text("Gmail Maker",29,ink,true));
        TextView sub = text("Your signup companion",15,muted,false);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1,-2); sp.topMargin=dp(6); root.addView(sub,sp);

        LinearLayout signup = card(root);
        signup.addView(text("1. Create your Google account",19,ink,true));
        signup.addView(text("Generate a strong password, then open Google's official signup page. Choose an available Gmail address and complete any verification Google requires.",14,muted,false));
        Button gen = button("Generate strong password");
        LinearLayout.LayoutParams gp = new LinearLayout.LayoutParams(-1,-2); gp.topMargin=dp(12); signup.addView(gen,gp);
        TextView passPreview = text("No password generated yet",14,muted,false);
        LinearLayout.LayoutParams pp = new LinearLayout.LayoutParams(-1,-2); pp.topMargin=dp(8); signup.addView(passPreview,pp);
        gen.setOnClickListener(v -> {
            generatedPassword = makePassword(); passPreview.setText("Generated password: " + generatedPassword);
            passwordInput.setText(generatedPassword);
        });
        Button open = button("Open Google signup");
        LinearLayout.LayoutParams op = new LinearLayout.LayoutParams(-1,-2); op.topMargin=dp(8); signup.addView(open,op);
        open.setOnClickListener(v -> startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://accounts.google.com/signup"))));

        LinearLayout finish = card(root);
        finish.addView(text("2. Enter your completed account",19,ink,true));
        finish.addView(text("After Google confirms the account is created, enter the Gmail address and the password you actually used. This app cannot read the signup page automatically.",14,muted,false));
        emailInput = field("yourname@gmail.com",false);
        LinearLayout.LayoutParams ep = new LinearLayout.LayoutParams(-1,-2); ep.topMargin=dp(10); finish.addView(emailInput,ep);
        passwordInput = field("Account password",true);
        LinearLayout.LayoutParams xp = new LinearLayout.LayoutParams(-1,-2); xp.topMargin=dp(6); finish.addView(passwordInput,xp);
        Button show = button("Show my Gmail and password");
        LinearLayout.LayoutParams sh = new LinearLayout.LayoutParams(-1,-2); sh.topMargin=dp(12); finish.addView(show,sh);
        result = text("",15,ink,true);
        LinearLayout.LayoutParams rp = new LinearLayout.LayoutParams(-1,-2); rp.topMargin=dp(12); finish.addView(result,rp);
        Button copyEmail = button("Copy Gmail address");
        LinearLayout.LayoutParams ce = new LinearLayout.LayoutParams(-1,-2); ce.topMargin=dp(8); finish.addView(copyEmail,ce);
        Button copyBoth = button("Copy email + password");
        LinearLayout.LayoutParams cb = new LinearLayout.LayoutParams(-1,-2); cb.topMargin=dp(4); finish.addView(copyBoth,cb);

        show.setOnClickListener(v -> {
            String e=emailInput.getText().toString().trim(), p=passwordInput.getText().toString();
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches() || p.length()==0) {
                Toast.makeText(this,"Enter a valid Gmail address and its password",Toast.LENGTH_LONG).show(); return;
            }
            result.setText("Gmail: " + e + "\nPassword: " + p);
        });
        copyEmail.setOnClickListener(v -> {
            String e=emailInput.getText().toString().trim();
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches()) { Toast.makeText(this,"Enter a valid email first",Toast.LENGTH_SHORT).show(); return; }
            copy(e);
        });
        copyBoth.setOnClickListener(v -> {
            String e=emailInput.getText().toString().trim(), p=passwordInput.getText().toString();
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches() || p.length()==0) { Toast.makeText(this,"Enter the Gmail and password first",Toast.LENGTH_SHORT).show(); return; }
            copy("Gmail: "+e+"\nPassword: "+p);
        });

        TextView privacy = text("Privacy: credentials stay on this screen only and are not saved by the app. Anyone with access to your phone or clipboard may see copied credentials. Keep them private.",12,muted,false);
        LinearLayout.LayoutParams fp = new LinearLayout.LayoutParams(-1,-2); fp.topMargin=dp(18); root.addView(privacy,fp);
        setContentView(scroll);
    }
}