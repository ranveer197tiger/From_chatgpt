package com.ranveer.gmailmaker;

import android.app.Activity;
import android.os.Bundle;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Set;

public class MainActivity extends Activity {
    private final SecureRandom random = new SecureRandom();
    private EditText firstName, lastName;
    private TextView usernameValue, passwordValue;
    private String username = "", password = "";
    private final Set<String> usedUsernames = new HashSet<>();

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(0xFF101827);
        getWindow().setNavigationBarColor(0xFF101827);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(0xFFF4F6FA);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(22), dp(28), dp(22), dp(28));
        scroll.addView(root);

        TextView title = text("Gmail Maker Helper", 27, 0xFF172033, true);
        root.addView(title);
        TextView subtitle = text("A simple helper for setting up one Google account.", 14, 0xFF5C667A, false);
        subtitle.setPadding(0, dp(7), 0, dp(20));
        root.addView(subtitle);

        root.addView(text("Your details", 18, 0xFF172033, true));
        firstName = field("First name");
        lastName = field("Last name");
        root.addView(firstName);
        root.addView(lastName);

        Button generate = button("Generate username + password");
        root.addView(generate);
        generate.setOnClickListener(v -> generateCredentials());

        root.addView(text("Suggested Gmail username", 14, 0xFF5C667A, true));
        usernameValue = valueBox("Tap generate to create a suggestion");
        root.addView(usernameValue);
        Button anotherUsername = button("Try another username");
        root.addView(anotherUsername);
        anotherUsername.setOnClickListener(v -> generateAnotherUsername());
        Button copyUsername = button("Copy username");
        root.addView(copyUsername);
        copyUsername.setOnClickListener(v -> copy(username, "Username"));

        root.addView(text("Strong password", 14, 0xFF5C667A, true));
        passwordValue = valueBox("A password will appear here");
        root.addView(passwordValue);
        Button copyPassword = button("Copy password");
        root.addView(copyPassword);
        copyPassword.setOnClickListener(v -> copy(password, "Password"));

        TextView note = text("Next steps", 18, 0xFF172033, true);
        note.setPadding(0, dp(22), 0, dp(8));
        root.addView(note);
        root.addView(text("1. Open Google's official signup page.\n2. Enter your details and choose an available username.\n3. Complete any CAPTCHA or phone verification yourself.\n4. Review the form and submit it yourself.\n\nThis app does not create accounts, fill or submit Google's form, solve CAPTCHA, or bypass verification. Google may reject a username or require extra checks.", 14, 0xFF465166, false));

        Button open = button("Open official Google signup");
        root.addView(open);
        open.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://accounts.google.com/signup"));
            startActivity(intent);
        });

        TextView footer = text("Your generated password stays on this device until you close the app. Save it somewhere secure after creating your account.", 12, 0xFF737D90, false);
        footer.setPadding(0, dp(18), 0, 0);
        root.addView(footer);
        setContentView(scroll);
    }

    private void generateCredentials() {
        String first = firstName.getText().toString().trim().toLowerCase().replaceAll("[^a-z0-9]", "");
        String last = lastName.getText().toString().trim().toLowerCase().replaceAll("[^a-z0-9]", "");
        if (first.isEmpty()) first = "user";
        if (last.isEmpty()) last = "account";
        username = makeUniqueUsername(first, last);
        password = makePassword(18);
        usernameValue.setText(username + "@gmail.com\n(Check availability on Google's page)");
        passwordValue.setText(password);
    }

    private void generateAnotherUsername() {
        String first = firstName.getText().toString().trim().toLowerCase().replaceAll("[^a-z0-9]", "");
        String last = lastName.getText().toString().trim().toLowerCase().replaceAll("[^a-z0-9]", "");
        if (first.isEmpty()) first = "user";
        if (last.isEmpty()) last = "account";
        username = makeUniqueUsername(first, last);
        usernameValue.setText(username + "@gmail.com\\n(Check availability on Google's page)");
    }

    private String makeUniqueUsername(String first, String last) {
        String candidate;
        do {
            int suffix = 100 + random.nextInt(9900);
            candidate = first + "." + last + suffix;
        } while (usedUsernames.contains(candidate));
        usedUsernames.add(candidate);
        return candidate;
    }

    private String makePassword(int length) {
        String chars = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz23456789!@#$%&*";
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < length; i++) out.append(chars.charAt(random.nextInt(chars.length())));
        return out.toString();
    }

    private void copy(String value, String label) {
        if (value.isEmpty()) {
            Toast.makeText(this, "Generate it first", Toast.LENGTH_SHORT).show();
            return;
        }
        ClipboardManager cm = (ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText(label, value));
        Toast.makeText(this, label + " copied", Toast.LENGTH_SHORT).show();
    }

    private EditText field(String hint) {
        EditText e = new EditText(this);
        e.setSingleLine(true);
        e.setHint(hint);
        e.setTextSize(16);
        e.setPadding(dp(14), dp(8), dp(14), dp(8));
        LinearLayout.LayoutParams p = params();
        p.bottomMargin = dp(10);
        e.setLayoutParams(p);
        return e;
    }

    private TextView valueBox(String value) {
        TextView t = text(value, 15, 0xFF172033, true);
        t.setBackgroundColor(0xFFE7EBF3);
        t.setPadding(dp(14), dp(13), dp(14), dp(13));
        LinearLayout.LayoutParams p = params();
        p.bottomMargin = dp(8);
        t.setLayoutParams(p);
        return t;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private Button button(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setAllCaps(false);
        b.setTextSize(15);
        b.setTextColor(0xFFFFFFFF);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFF2457C5));
        LinearLayout.LayoutParams p = params();
        p.topMargin = dp(10);
        p.bottomMargin = dp(12);
        b.setLayoutParams(p);
        return b;
    }

    private LinearLayout.LayoutParams params() {
        return new LinearLayout.LayoutParams(-1, -2);
    }
    private int dp(int n) { return (int)(n * getResources().getDisplayMetrics().density + 0.5f); }
}
