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
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.security.SecureRandom;
import java.util.Locale;

public class MainActivity extends Activity {
    private final int ink = Color.rgb(30, 41, 59);
    private final int muted = Color.rgb(100, 116, 139);
    private final int blue = Color.rgb(26, 115, 232);
    private EditText firstName, lastName, birthDay, birthMonth, birthYear, username, password, actualEmail;
    private TextView status;
    private final SecureRandom random = new SecureRandom();

    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }

    private TextView label(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private LinearLayout vertical() {
        LinearLayout l = new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL); return l;
    }

    private LinearLayout card(LinearLayout parent) {
        LinearLayout c = vertical();
        c.setPadding(dp(18), dp(18), dp(18), dp(18));
        c.setBackgroundColor(Color.WHITE);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(14); parent.addView(c, p); return c;
    }

    private EditText field(String hint, boolean secret) {
        EditText e = new EditText(this); e.setSingleLine(true); e.setTextSize(16);
        e.setHint(hint); e.setPadding(dp(10), dp(8), dp(10), dp(8));
        e.setInputType(secret ? 129 : 1);
        return e;
    }

    private Button button(String value) {
        Button b = new Button(this); b.setText(value); b.setAllCaps(false); return b;
    }

    private void addField(LinearLayout parent, EditText e) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(5); parent.addView(e, p);
    }

    private void copy(String value, String label) {
        ClipboardManager cm = (ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText(label, value));
        Toast.makeText(this, label + " copied", Toast.LENGTH_SHORT).show();
    }

    private String passwordValue() {
        String chars = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz23456789!@#$%";
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < 18; i++) s.append(chars.charAt(random.nextInt(chars.length())));
        return s.toString();
    }

    private String usernameValue() {
        String first = firstName.getText().toString().toLowerCase(Locale.US).replaceAll("[^a-z0-9]", "");
        String last = lastName.getText().toString().toLowerCase(Locale.US).replaceAll("[^a-z0-9]", "");
        String base = (first + last);
        if (base.isEmpty()) base = "newuser";
        if (base.length() > 18) base = base.substring(0, 18);
        return base + (1000 + random.nextInt(9000));
    }

    private void sectionTitle(LinearLayout parent, String title, String desc) {
        parent.addView(label(title, 18, ink, true));
        TextView d = label(desc, 14, muted, false);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(5); parent.addView(d, p);
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(246, 248, 252));
        getWindow().setNavigationBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = vertical();
        root.setPadding(dp(20), dp(25), dp(20), dp(28));
        root.setBackgroundColor(Color.rgb(246, 248, 252));
        scroll.addView(root);

        root.addView(label("Gmail Maker", 29, ink, true));
        TextView tagline = label("A simple assistant for your Google signup", 14, muted, false);
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(-1, -2);
        tp.topMargin = dp(4); root.addView(tagline, tp);

        LinearLayout details = card(root);
        sectionTitle(details, "1  Your signup details", "Prepare details here, then copy each one into Google's official signup form.");
        firstName = field("First name", false); addField(details, firstName);
        lastName = field("Last name", false); addField(details, lastName);

        LinearLayout birthday = new LinearLayout(this);
        birthday.setOrientation(LinearLayout.HORIZONTAL);
        birthDay = field("Day", false); birthDay.setInputType(2);
        birthMonth = field("Month", false); birthMonth.setInputType(2);
        birthYear = field("Birth year", false); birthYear.setInputType(2);
        LinearLayout.LayoutParams part = new LinearLayout.LayoutParams(0, -2, 1);
        part.setMargins(0, dp(5), dp(5), 0); birthday.addView(birthDay, part);
        LinearLayout.LayoutParams part2 = new LinearLayout.LayoutParams(0, -2, 1);
        part2.setMargins(dp(3), dp(5), dp(3), 0); birthday.addView(birthMonth, part2);
        LinearLayout.LayoutParams part3 = new LinearLayout.LayoutParams(0, -2, 1);
        part3.setMargins(dp(5), dp(5), 0, 0); birthday.addView(birthYear, part3);
        details.addView(birthday);
        TextView dateHint = label("Enter your real date of birth. Do not use 2000 unless that is your actual birth year.", 12, muted, false);
        LinearLayout.LayoutParams dh = new LinearLayout.LayoutParams(-1, -2);
        dh.topMargin = dp(4); details.addView(dateHint, dh);

        username = field("Suggested Gmail username (without @gmail.com)", false);
        addField(details, username);
        Button suggest = button("Suggest username");
        details.addView(suggest);
        suggest.setOnClickListener(v -> username.setText(usernameValue()));

        password = field("Generated password", true); addField(details, password);
        Button genPass = button("Generate strong password");
        details.addView(genPass);
        genPass.setOnClickListener(v -> password.setText(passwordValue()));

        Button copyName = button("Copy name");
        details.addView(copyName);
        copyName.setOnClickListener(v -> {
            String n = (firstName.getText().toString().trim() + " " + lastName.getText().toString().trim()).trim();
            if (n.isEmpty()) toast("Enter your name first"); else copy(n, "Name");
        });
        Button copyBirthday = button("Copy birthday");
        details.addView(copyBirthday);
        copyBirthday.setOnClickListener(v -> {
            String d = birthDay.getText().toString().trim(), m = birthMonth.getText().toString().trim(), y = birthYear.getText().toString().trim();
            if (d.isEmpty() || m.isEmpty() || y.isEmpty()) toast("Enter your real birthday first");
            else copy(d + "/" + m + "/" + y, "Birthday");
        });
        Button copyUsername = button("Copy suggested username");
        details.addView(copyUsername);
        copyUsername.setOnClickListener(v -> {
            String u = username.getText().toString().trim();
            if (u.isEmpty()) toast("Suggest a username first"); else copy(u, "Username");
        });
        Button copyPassword = button("Copy generated password");
        details.addView(copyPassword);
        copyPassword.setOnClickListener(v -> {
            String p = password.getText().toString();
            if (p.isEmpty()) toast("Generate a password first"); else copy(p, "Password");
        });

        Button open = button("Open official Google signup");
        open.setTextColor(blue);
        LinearLayout.LayoutParams op = new LinearLayout.LayoutParams(-1, -2);
        op.topMargin = dp(12); details.addView(open, op);
        open.setOnClickListener(v -> startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://accounts.google.com/signup"))));

        LinearLayout finish = card(root);
        sectionTitle(finish, "2  Save the account you created", "After Google confirms signup, enter the actual Gmail address and password you used.");
        actualEmail = field("yourname@gmail.com", false); addField(finish, actualEmail);
        EditText actualPassword = field("Password used on Google", true); addField(finish, actualPassword);
        Button show = button("Show account details"); finish.addView(show);
        status = label("", 15, ink, true);
        LinearLayout.LayoutParams st = new LinearLayout.LayoutParams(-1, -2);
        st.topMargin = dp(10); finish.addView(status, st);
        show.setOnClickListener(v -> {
            String e = actualEmail.getText().toString().trim();
            String p = actualPassword.getText().toString();
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches() || !e.toLowerCase(Locale.US).endsWith("@gmail.com") || p.isEmpty()) {
                toast("Enter your created Gmail address and its password"); return;
            }
            status.setText("Gmail: " + e + "\nPassword: " + p);
        });
        Button copyAccount = button("Copy Gmail + password"); finish.addView(copyAccount);
        copyAccount.setOnClickListener(v -> {
            String e = actualEmail.getText().toString().trim(), p = actualPassword.getText().toString();
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches() || !e.toLowerCase(Locale.US).endsWith("@gmail.com") || p.isEmpty()) {
                toast("Enter your Gmail and password first"); return;
            }
            copy("Gmail: " + e + "\nPassword: " + p, "Account details");
        });

        TextView note = label("Important: this app does not create or submit Google accounts, bypass verification, or read Google's page. You review and submit every field yourself. Username suggestions may already be taken. Credentials are not saved by this app; copied text may remain on your clipboard.", 12, muted, false);
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(-1, -2);
        np.topMargin = dp(16); root.addView(note, np);
        setContentView(scroll);
    }

    private void toast(String value) {
        Toast.makeText(this, value, Toast.LENGTH_LONG).show();
    }
}
