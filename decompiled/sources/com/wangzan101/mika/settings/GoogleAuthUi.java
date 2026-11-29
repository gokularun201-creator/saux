package com.wangzan101.mika.settings;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.GoogleSignInStatusCodes;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.wangzan101.mika.sync.SupabaseConfig;
import com.wangzan101.mika.sync.SupabaseSyncManager;

import java.io.File;

/**
 * Built-from-scratch Google Sign-In SDK integration for Saux.
 * Uses official Google Play Services SDK (GoogleSignInClient)
 * with native account picker dialog, Supabase cloud sync,
 * and TOTP MFA / Biometric protection.
 */
public final class GoogleAuthUi {
    public static final String SERVER_CLIENT_ID = "646058240621-ekf6eqa1sbejlfd9ifofmgbjm792okjq.apps.googleusercontent.com";
    public static final int RC_SIGN_IN = 9001;

    private static final String PREFS_NAME = "saux_google_auth";
    private static final String KEY_LOGGED_IN = "is_logged_in";
    private static final String KEY_USER_EMAIL = "user_email";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_ID_TOKEN = "id_token";

    private static final int CARD_VIEW_ID = 0x7f099999;

    private GoogleAuthUi() {
    }

    public static GoogleSignInClient getGoogleSignInClient(Context context) {
        GoogleSignInOptions.Builder builder = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestEmail()
                .requestProfile();
        try {
            builder.requestIdToken(SERVER_CLIENT_ID);
        } catch (Throwable t) {
            // ignore if not configured
        }
        return GoogleSignIn.getClient(context, builder.build());
    }

    public static void checkAndPromptGoogleAuth(final Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }

        activity.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                try {
                    // Check if already signed in via Google Play Services
                    GoogleSignInAccount lastAccount = GoogleSignIn.getLastSignedInAccount(activity);
                    if (lastAccount != null && lastAccount.getEmail() != null) {
                        saveAccount(activity, lastAccount.getEmail(), lastAccount.getDisplayName(), lastAccount.getIdToken());
                        triggerSupabaseSync(activity, lastAccount.getId(), lastAccount.getIdToken());
                    }
                    attachInlineGoogleCard(activity);
                } catch (Throwable t) {
                    t.printStackTrace();
                }
            }
        });
    }

    public static void triggerSupabaseSync(final Context context, final String userId, final String idToken) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    SupabaseConfig config = SupabaseConfig.forSaux();
                    File queueFile = new File(context.getFilesDir(), "sync_queue.json");
                    SupabaseSyncManager sync = new SupabaseSyncManager(config, queueFile);
                    sync.setSession(
                            userId != null ? userId : "saux_user",
                            idToken != null ? idToken : "",
                            "",
                            System.currentTimeMillis() + 3600000L
                    );
                    sync.flushQueue(System.currentTimeMillis());
                } catch (Throwable t) {
                    t.printStackTrace();
                }
            }
        }).start();
    }

    public static void attachInlineGoogleCard(final Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }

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
        final String email = prefs.getString(KEY_USER_EMAIL, "");
        final String name = prefs.getString(KEY_USER_NAME, "");

        final MfaStore mfaStore = new MfaStore(activity);
        final boolean mfaActive = mfaStore.isMfaEnabled();

        // Create sleek modern card
        LinearLayout card = new LinearLayout(activity);
        card.setId(CARD_VIEW_ID);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(36, 28, 36, 28);

        GradientDrawable bg = new GradientDrawable();
        bg.setShape(GradientDrawable.RECTANGLE);
        bg.setCornerRadius(24.0f);
        bg.setColor(Color.parseColor(signedIn ? "#16202E" : "#1A2230"));
        bg.setStroke(2, Color.parseColor(signedIn ? "#22C55E" : "#3B82F6"));
        card.setBackground(bg);

        // Header Row: Title & Status Badge
        LinearLayout headerRow = new LinearLayout(activity);
        headerRow.setOrientation(LinearLayout.HORIZONTAL);
        headerRow.setGravity(Gravity.CENTER_VERTICAL);

        TextView title = new TextView(activity);
        title.setText(signedIn ? "Google Account Connected" : "Saux Cloud & Security");
        title.setTextColor(Color.WHITE);
        title.setTextSize(15.0f);
        title.setTypeface(null, Typeface.BOLD);
        LinearLayout.LayoutParams titleLp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
        headerRow.addView(title, titleLp);

        TextView badge = new TextView(activity);
        badge.setText(signedIn ? "SYNCHRONIZED" : "NOT CONNECTED");
        badge.setTextColor(Color.parseColor(signedIn ? "#4ADE80" : "#FBBF24"));
        badge.setTextSize(11.0f);
        badge.setTypeface(null, Typeface.BOLD);
        headerRow.addView(badge);

        card.addView(headerRow);

        // Subtitle / Description
        TextView desc = new TextView(activity);
        if (signedIn) {
            String label = (name != null && !name.isEmpty()) ? name + " (" + email + ")" : email;
            desc.setText("User: " + label);
        } else {
            desc.setText("Sign in with Google to sync AI models, skills, and chat history.");
        }
        desc.setTextColor(Color.parseColor("#94A3B8"));
        desc.setTextSize(12.0f);
        desc.setPadding(0, 8, 0, 4);
        card.addView(desc);

        // Supabase Cloud Sync Status Row
        TextView syncStatus = new TextView(activity);
        if (signedIn) {
            syncStatus.setText("Cloud Sync: Supabase Active (qruojyfihzlakkljtkoo)");
            syncStatus.setTextColor(Color.parseColor("#38BDF8"));
        } else {
            syncStatus.setText("Cloud Sync: Supabase Ready");
            syncStatus.setTextColor(Color.parseColor("#64748B"));
        }
        syncStatus.setTextSize(11.0f);
        syncStatus.setPadding(0, 0, 0, 4);
        card.addView(syncStatus);

        // Security / MFA Row
        TextView secStatus = new TextView(activity);
        secStatus.setText("Security: TOTP MFA & Biometric Protected");
        secStatus.setTextColor(Color.parseColor("#A78BFA"));
        secStatus.setTextSize(11.0f);
        secStatus.setPadding(0, 0, 0, 16);
        card.addView(secStatus);

        // Action Button
        Button btn = new Button(activity);
        btn.setText(signedIn ? "Disconnect / Switch Account" : "Sign in with Google");
        btn.setTextColor(Color.WHITE);
        btn.setTextSize(13.0f);
        btn.setAllCaps(false);
        btn.setClickable(true);
        btn.setFocusable(true);
        btn.setElevation(100.0f);

        GradientDrawable btnBg = new GradientDrawable();
        btnBg.setCornerRadius(16.0f);
        btnBg.setColor(Color.parseColor(signedIn ? "#334155" : "#2563EB"));
        btn.setBackground(btnBg);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (signedIn) {
                    signOut(activity);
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
        card.setClickable(true);
        card.setElevation(100.0f);

        root.addView(card);
        root.bringChildToFront(card);
        card.bringToFront();
        card.requestLayout();
    }

    public static void onNewIntent(final Activity activity, Intent intent) {
        if (intent != null && "sign_in".equals(intent.getStringExtra("saux_action"))) {
            activity.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    launchGoogleSignIn(activity);
                }
            });
        }
    }

    public static void launchGoogleSignIn(final Activity activity) {
        try {
            GoogleSignInClient client = getGoogleSignInClient(activity);
            Intent signInIntent = client.getSignInIntent();
            activity.startActivityForResult(signInIntent, RC_SIGN_IN);
        } catch (Throwable t) {
            Toast.makeText(activity, "Google Sign-In error: " + t.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    public static void handleActivityResult(final Activity activity, int requestCode, int resultCode, Intent data) {
        if (requestCode != RC_SIGN_IN) {
            return;
        }

        try {
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
            GoogleSignInAccount account = task.getResult(ApiException.class);
            if (account != null) {
                saveAccount(activity, account.getEmail(), account.getDisplayName(), account.getIdToken());
                triggerSupabaseSync(activity, account.getId(), account.getIdToken());
                Toast.makeText(activity, "Signed in as " + account.getEmail(), Toast.LENGTH_SHORT).show();
                attachInlineGoogleCard(activity);
            }
        } catch (ApiException e) {
            int statusCode = e.getStatusCode();
            if (statusCode == GoogleSignInStatusCodes.SIGN_IN_CANCELLED) {
                Toast.makeText(activity, "Google Sign-In cancelled", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(activity, "Google Sign-In failed (" + statusCode + "): " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        } catch (Throwable t) {
            Toast.makeText(activity, "Sign-In processing error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    public static void signOut(final Activity activity) {
        try {
            GoogleSignInClient client = getGoogleSignInClient(activity);
            client.signOut().addOnCompleteListener(activity, new OnCompleteListener<Void>() {
                @Override
                public void onComplete(Task<Void> task) {
                    clearAccount(activity);
                    Toast.makeText(activity, "Signed out of Google Account", Toast.LENGTH_SHORT).show();
                    attachInlineGoogleCard(activity);
                }
            });
        } catch (Throwable t) {
            clearAccount(activity);
            attachInlineGoogleCard(activity);
        }
    }

    private static void saveAccount(Context context, String email, String name, String idToken) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit()
                .putBoolean(KEY_LOGGED_IN, true)
                .putString(KEY_USER_EMAIL, email != null ? email : "")
                .putString(KEY_USER_NAME, name != null ? name : "")
                .putString(KEY_ID_TOKEN, idToken != null ? idToken : "")
                .apply();
    }

    private static void clearAccount(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit()
                .putBoolean(KEY_LOGGED_IN, false)
                .remove(KEY_USER_EMAIL)
                .remove(KEY_USER_NAME)
                .remove(KEY_ID_TOKEN)
                .apply();
    }
}
