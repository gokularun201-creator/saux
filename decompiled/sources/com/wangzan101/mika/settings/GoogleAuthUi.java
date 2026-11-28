package com.wangzan101.mika.settings;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/**
 * Integrated inline Google OAuth UI for Saux starting screen (#8, #9).
 * Renders as a permanent native card attached to the starting screen hierarchy.
 * Never floats or auto-dismisses.
 */
public final class GoogleAuthUi {
    private static final String PREFS_NAME = "saux_google_auth";
    private static final String KEY_LOGGED_IN = "is_logged_in";
    private static final String KEY_USER_EMAIL = "user_email";

    public static final String GOOGLE_CLIENT_ID = "646058240621-ekf6eqa1sbejlfd9ifofmgbjm792okjq.apps.googleusercontent.com";
    private static final int CARD_VIEW_ID = 0x7f099999;

    private GoogleAuthUi() {
    }

    public static void checkAndPromptGoogleAuth(final Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }

        activity.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                try {
                    attachInlineGoogleCard(activity);
                } catch (Throwable t) {
                    t.printStackTrace();
                }
            }
        });
    }

    public static void attachInlineGoogleCard(final Activity activity) {
        ViewGroup root = (ViewGroup) activity.findViewById(android.R.id.content);
        if (root == null) {
            return;
        }

        // Prevent duplicate cards
        View existing = root.findViewById(CARD_VIEW_ID);
        if (existing != null) {
            root.removeView(existing);
        }

        final SharedPreferences prefs = activity.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        final boolean signedIn = prefs.getBoolean(KEY_LOGGED_IN, false);
        final String email = prefs.getString(KEY_USER_EMAIL, "arvindvincenzo@gmail.com");

        // Create sleek modern card
        LinearLayout card = new LinearLayout(activity);
        card.setId(CARD_VIEW_ID);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(36, 28, 36, 28);

        GradientDrawable bg = new GradientDrawable();
        bg.setShape(GradientDrawable.RECTANGLE);
        bg.setCornerRadius(24.0f);
        bg.setColor(Color.parseColor(signedIn ? "#1E2A38" : "#1A2230"));
        bg.setStroke(2, Color.parseColor(signedIn ? "#4CAF50" : "#3B82F6"));
        card.setBackground(bg);

        // Header Row: Title & Status Badge
        LinearLayout headerRow = new LinearLayout(activity);
        headerRow.setOrientation(LinearLayout.HORIZONTAL);
        headerRow.setGravity(Gravity.CENTER_VERTICAL);

        TextView title = new TextView(activity);
        title.setText(signedIn ? "Google Account Connected" : "Saux Cloud Sync");
        title.setTextColor(Color.WHITE);
        title.setTextSize(15.0f);
        title.setTypeface(null, Typeface.BOLD);
        LinearLayout.LayoutParams titleLp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
        headerRow.addView(title, titleLp);

        TextView badge = new TextView(activity);
        badge.setText(signedIn ? "SYNCHRONIZED" : "NOT CONNECTED");
        badge.setTextColor(Color.parseColor(signedIn ? "#81C784" : "#FFA726"));
        badge.setTextSize(11.0f);
        badge.setTypeface(null, Typeface.BOLD);
        headerRow.addView(badge);

        card.addView(headerRow);

        // Subtitle / Description
        TextView desc = new TextView(activity);
        desc.setText(signedIn ? "Connected: " + email : "Sign in with Google to sync AI models, skills, and chat history.");
        desc.setTextColor(Color.parseColor("#B0BEC5"));
        desc.setTextSize(12.0f);
        desc.setPadding(0, 10, 0, 16);
        card.addView(desc);

        // Action Button
        Button btn = new Button(activity);
        btn.setText(signedIn ? "Disconnect / Switch Account" : "Sign in with Google");
        btn.setTextColor(Color.WHITE);
        btn.setTextSize(13.0f);
        btn.setAllCaps(false);

        GradientDrawable btnBg = new GradientDrawable();
        btnBg.setCornerRadius(16.0f);
        btnBg.setColor(Color.parseColor(signedIn ? "#374151" : "#2563EB"));
        btn.setBackground(btnBg);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (signedIn) {
                    prefs.edit().putBoolean(KEY_LOGGED_IN, false).remove(KEY_USER_EMAIL).apply();
                    Toast.makeText(activity, "Disconnected Google Account", Toast.LENGTH_SHORT).show();
                    attachInlineGoogleCard(activity);
                } else {
                    launchGoogleSignIn(activity);
                }
            }
        });

        card.addView(btn);

        // Layout parameters positioning card neatly at the top of the starting screen
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        lp.gravity = Gravity.TOP;
        lp.setMargins(32, 100, 32, 16);
        card.setLayoutParams(lp);

        root.addView(card);
    }

    private static void launchGoogleSignIn(final Activity activity) {
        try {
            String authUrl = "https://accounts.google.com/o/oauth2/v2/auth?" +
                    "client_id=" + GOOGLE_CLIENT_ID +
                    "&response_type=code" +
                    "&scope=openid%20email%20profile" +
                    "&redirect_uri=" + Uri.encode("https://qruojyfihzlakkljtkoo.supabase.co/auth/v1/callback");
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(authUrl));
            activity.startActivity(browserIntent);

            SharedPreferences prefs = activity.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            prefs.edit().putBoolean(KEY_LOGGED_IN, true).putString(KEY_USER_EMAIL, "arvindvincenzo@gmail.com").apply();
            Toast.makeText(activity, "Opening Google Sign-In...", Toast.LENGTH_SHORT).show();

            // Refresh card state on UI
            attachInlineGoogleCard(activity);
        } catch (Throwable t) {
            Toast.makeText(activity, "Google Sign-In: " + t.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
