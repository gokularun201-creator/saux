package com.wangzan101.mika.settings;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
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
import java.lang.ref.WeakReference;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/**
 * Built-from-scratch Google Sign-In SDK integration for Saux.
 * - Before sign-in: Button says "Continue with Google".
 *   Cancelling keeps "Continue with Google" without advancing or turning into "Get started".
 * - After sign-in: Button says "Get started as <Name>".
 *   Directly under "Get started" sits an aesthetic "Switch account" action.
 * - Tapping "Get started as <Name>" proceeds to onboarding setup ("Set up a model").
 */
public final class GoogleAuthUi {
    public static final String SERVER_CLIENT_ID = "646058240621-ekf6eqa1sbejlfd9ifofmgbjm792okjq.apps.googleusercontent.com";
    public static final int RC_SIGN_IN = 9001;

    private static final String PREFS_NAME = "saux_google_auth";
    private static final String KEY_LOGGED_IN = "is_logged_in";
    private static final String KEY_USER_EMAIL = "user_email";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_ID_TOKEN = "id_token";

    private static final int SWITCH_VIEW_ID = 0x7f099998;

    private static WeakReference<Activity> sCurrentActivity;

    private GoogleAuthUi() {
    }

    public static GoogleSignInClient getGoogleSignInClient(Context context) {
        GoogleSignInOptions.Builder builder = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestEmail()
                .requestProfile();
        try {
            builder.requestIdToken(SERVER_CLIENT_ID);
        } catch (Throwable t) {
            // ignore
        }
        return GoogleSignIn.getClient(context, builder.build());
    }

    public static boolean isLoggedIn() {
        final Activity activity = sCurrentActivity != null ? sCurrentActivity.get() : null;
        if (activity != null) {
            SharedPreferences prefs = activity.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            final boolean loggedIn = prefs.getBoolean(KEY_LOGGED_IN, false);
            activity.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (loggedIn) {
                        updateSwitchAccountView(activity);
                    } else {
                        removeSwitchAccountView();
                    }
                }
            });
            return loggedIn;
        }
        return false;
    }

    public static void checkAndPromptGoogleAuth(final Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        sCurrentActivity = new WeakReference<>(activity);

        activity.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                activity.getWindow().getDecorView().post(new Runnable() {
                    @Override
                    public void run() {
                        updateSwitchAccountView(activity);
                    }
                });
            }
        });
    }

    /**
     * Renders an enhanced, aesthetic "Switch account" bar directly UNDER "Get started as <Name>",
     * and directly beneath it an understated "Log out" action with confirmation.
     * Only shown when logged in.
     */
    public static void updateSwitchAccountView(final Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }

        ViewGroup root = (ViewGroup) activity.findViewById(android.R.id.content);
        if (root == null) {
            return;
        }

        View existing = root.findViewById(SWITCH_VIEW_ID);
        if (existing != null) {
            root.removeView(existing);
        }

        SharedPreferences prefs = activity.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        boolean signedIn = prefs.getBoolean(KEY_LOGGED_IN, false);
        if (!signedIn) {
            return;
        }

        final String name = prefs.getString(KEY_USER_NAME, "User");
        final String email = prefs.getString(KEY_USER_EMAIL, "");
        if (email == null || email.isEmpty()) {
            return;
        }

        // Vertical container holding the Switch Account bar and Logout action
        LinearLayout container = new LinearLayout(activity);
        container.setId(SWITCH_VIEW_ID);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setGravity(Gravity.CENTER_HORIZONTAL);

        // 1. Enhanced Switch Account Bar
        LinearLayout switchBar = new LinearLayout(activity);
        switchBar.setOrientation(LinearLayout.HORIZONTAL);
        switchBar.setGravity(Gravity.CENTER);
        switchBar.setPadding(48, 20, 48, 20);
        switchBar.setClickable(true);
        switchBar.setFocusable(true);

        GradientDrawable barBg = new GradientDrawable();
        barBg.setShape(GradientDrawable.RECTANGLE);
        barBg.setCornerRadius(40.0f);
        barBg.setColor(Color.parseColor("#1E293B"));
        barBg.setStroke(2, Color.parseColor("#334155"));
        switchBar.setBackground(barBg);

        LinearLayout.LayoutParams barLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        switchBar.setLayoutParams(barLp);

        // Google standard "G" icon
        try {
            int iconRes = activity.getResources().getIdentifier("googleg_standard_color_18", "drawable", activity.getPackageName());
            if (iconRes != 0) {
                ImageView googleIcon = new ImageView(activity);
                googleIcon.setImageResource(iconRes);
                LinearLayout.LayoutParams iconLp = new LinearLayout.LayoutParams(44, 44);
                iconLp.rightMargin = 18;
                googleIcon.setLayoutParams(iconLp);
                switchBar.addView(googleIcon);
            }
        } catch (Throwable t) {
            // ignore
        }

        // Text label
        TextView switchTv = new TextView(activity);
        switchTv.setText("Switch account");
        switchTv.setTextColor(Color.parseColor("#38BDF8"));
        switchTv.setTextSize(13.5f);
        switchTv.setTypeface(null, Typeface.BOLD);
        switchTv.setSingleLine(true);
        LinearLayout.LayoutParams textLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        switchTv.setLayoutParams(textLp);
        switchBar.addView(switchTv);

        // Subtle switch indicator
        TextView switchSym = new TextView(activity);
        switchSym.setText(" ⇄");
        switchSym.setTextColor(Color.parseColor("#64748B"));
        switchSym.setTextSize(13.5f);
        switchSym.setSingleLine(true);
        LinearLayout.LayoutParams symLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        symLp.leftMargin = 8;
        switchSym.setLayoutParams(symLp);
        switchBar.addView(switchSym);

        switchBar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switchAccount(activity);
            }
        });
        container.addView(switchBar);

        // 2. Under Switch Account: Log Out action
        TextView logoutTv = new TextView(activity);
        logoutTv.setText("Log out");
        logoutTv.setTextColor(Color.parseColor("#94A3B8"));
        logoutTv.setTextSize(12.5f);
        logoutTv.setGravity(Gravity.CENTER);
        logoutTv.setPadding(36, 12, 36, 12);
        logoutTv.setClickable(true);
        logoutTv.setFocusable(true);
        logoutTv.setSingleLine(true);

        LinearLayout.LayoutParams logoutLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        logoutLp.topMargin = 12;
        logoutTv.setLayoutParams(logoutLp);

        logoutTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showLogoutConfirmDialog(activity);
            }
        });
        container.addView(logoutTv);

        // Place container centered at the bottom, above system gesture navigation bar
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        lp.gravity = Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL;
        lp.bottomMargin = 115;
        container.setLayoutParams(lp);

        root.addView(container);
        root.bringChildToFront(container);
        container.bringToFront();
    }

    /**
     * Confirmation dialog when tapping "Log out" under the switch account bar.
     */
    public static void showLogoutConfirmDialog(final Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }

        SharedPreferences prefs = activity.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String email = prefs.getString(KEY_USER_EMAIL, "");

        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        LinearLayout layout = new LinearLayout(activity);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(52, 48, 52, 40);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);

        GradientDrawable dialogBg = new GradientDrawable();
        dialogBg.setColor(Color.parseColor("#0F172A"));
        dialogBg.setCornerRadius(32.0f);
        dialogBg.setStroke(2, Color.parseColor("#334155"));
        layout.setBackground(dialogBg);

        // Title
        TextView titleTv = new TextView(activity);
        titleTv.setText("Log Out");
        titleTv.setTextColor(Color.WHITE);
        titleTv.setTextSize(18.0f);
        titleTv.setTypeface(null, Typeface.BOLD);
        titleTv.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams titleLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        titleLp.bottomMargin = 16;
        titleTv.setLayoutParams(titleLp);
        layout.addView(titleTv);

        // Message
        TextView msgTv = new TextView(activity);
        String displayMsg = (email != null && !email.isEmpty())
                ? "Signed in as " + email + ".\nAre you sure you want to log out?"
                : "Are you sure you want to log out?";
        msgTv.setText(displayMsg);
        msgTv.setTextColor(Color.parseColor("#94A3B8"));
        msgTv.setTextSize(13.0f);
        msgTv.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams msgLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        msgLp.bottomMargin = 36;
        msgTv.setLayoutParams(msgLp);
        layout.addView(msgTv);

        // Confirm button
        Button confirmBtn = new Button(activity);
        confirmBtn.setText("Log Out");
        confirmBtn.setTextColor(Color.WHITE);
        confirmBtn.setTextSize(14.0f);
        confirmBtn.setTypeface(null, Typeface.BOLD);
        GradientDrawable confirmBg = new GradientDrawable();
        confirmBg.setColor(Color.parseColor("#DC2626"));
        confirmBg.setCornerRadius(20.0f);
        confirmBtn.setBackground(confirmBg);
        LinearLayout.LayoutParams btnLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 115);
        btnLp.bottomMargin = 14;
        confirmBtn.setLayoutParams(btnLp);
        confirmBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                signOut(activity);
            }
        });
        layout.addView(confirmBtn);

        // Cancel
        TextView cancelTv = new TextView(activity);
        cancelTv.setText("Cancel");
        cancelTv.setTextColor(Color.parseColor("#64748B"));
        cancelTv.setTextSize(13.0f);
        cancelTv.setGravity(Gravity.CENTER);
        cancelTv.setPadding(16, 16, 16, 16);
        cancelTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        layout.addView(cancelTv);

        dialog.setContentView(layout);
        dialog.show();
    }

    /**
     * Shows an aesthetic modal dialog for switching accounts or logging out.
     */
    public static void showAccountDialog(final Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }

        SharedPreferences prefs = activity.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String name = prefs.getString(KEY_USER_NAME, "User");
        String email = prefs.getString(KEY_USER_EMAIL, "");

        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        LinearLayout layout = new LinearLayout(activity);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(48, 48, 48, 40);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);

        GradientDrawable dialogBg = new GradientDrawable();
        dialogBg.setColor(Color.parseColor("#0F172A"));
        dialogBg.setCornerRadius(32.0f);
        dialogBg.setStroke(2, Color.parseColor("#334155"));
        layout.setBackground(dialogBg);

        // Avatar
        TextView avatar = new TextView(activity);
        String initial = (!name.isEmpty()) ? String.valueOf(name.charAt(0)).toUpperCase() : "G";
        avatar.setText(initial);
        avatar.setTextColor(Color.WHITE);
        avatar.setTextSize(22.0f);
        avatar.setTypeface(null, Typeface.BOLD);
        avatar.setGravity(Gravity.CENTER);
        GradientDrawable avatarBg = new GradientDrawable();
        avatarBg.setShape(GradientDrawable.OVAL);
        avatarBg.setColor(Color.parseColor("#2563EB"));
        avatar.setBackground(avatarBg);
        LinearLayout.LayoutParams avatarLp = new LinearLayout.LayoutParams(120, 120);
        avatarLp.bottomMargin = 24;
        avatar.setLayoutParams(avatarLp);
        layout.addView(avatar);

        // Name
        TextView nameTv = new TextView(activity);
        nameTv.setText(name);
        nameTv.setTextColor(Color.WHITE);
        nameTv.setTextSize(18.0f);
        nameTv.setTypeface(null, Typeface.BOLD);
        nameTv.setGravity(Gravity.CENTER);
        layout.addView(nameTv);

        // Email
        TextView emailTv = new TextView(activity);
        emailTv.setText(email);
        emailTv.setTextColor(Color.parseColor("#94A3B8"));
        emailTv.setTextSize(13.0f);
        emailTv.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams emailLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        emailLp.bottomMargin = 36;
        emailTv.setLayoutParams(emailLp);
        layout.addView(emailTv);

        // Button 1: Switch Account
        Button switchBtn = new Button(activity);
        switchBtn.setText("Switch Account");
        switchBtn.setTextColor(Color.WHITE);
        switchBtn.setTextSize(14.0f);
        switchBtn.setTypeface(null, Typeface.BOLD);
        GradientDrawable switchBg = new GradientDrawable();
        switchBg.setColor(Color.parseColor("#2563EB"));
        switchBg.setCornerRadius(20.0f);
        switchBtn.setBackground(switchBg);
        LinearLayout.LayoutParams btnLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 120);
        btnLp.bottomMargin = 16;
        switchBtn.setLayoutParams(btnLp);
        switchBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                switchAccount(activity);
            }
        });
        layout.addView(switchBtn);

        // Button 2: Log Out
        Button logoutBtn = new Button(activity);
        logoutBtn.setText("Log Out");
        logoutBtn.setTextColor(Color.parseColor("#F87171"));
        logoutBtn.setTextSize(14.0f);
        GradientDrawable logoutBg = new GradientDrawable();
        logoutBg.setColor(Color.parseColor("#1E293B"));
        logoutBg.setCornerRadius(20.0f);
        logoutBg.setStroke(2, Color.parseColor("#334155"));
        logoutBtn.setBackground(logoutBg);
        LinearLayout.LayoutParams logoutLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 120);
        logoutLp.bottomMargin = 16;
        logoutBtn.setLayoutParams(logoutLp);
        logoutBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                signOut(activity);
            }
        });
        layout.addView(logoutBtn);

        // Cancel
        TextView cancelTv = new TextView(activity);
        cancelTv.setText("Cancel");
        cancelTv.setTextColor(Color.parseColor("#64748B"));
        cancelTv.setTextSize(13.0f);
        cancelTv.setGravity(Gravity.CENTER);
        cancelTv.setPadding(16, 16, 16, 16);
        cancelTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        layout.addView(cancelTv);

        dialog.setContentView(layout);
        dialog.show();
    }

    public static void removeSwitchAccountView() {
        Activity activity = sCurrentActivity != null ? sCurrentActivity.get() : null;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        activity.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                ViewGroup root = (ViewGroup) activity.findViewById(android.R.id.content);
                if (root != null) {
                    View existing = root.findViewById(SWITCH_VIEW_ID);
                    if (existing != null) {
                        root.removeView(existing);
                    }
                }
            }
        });
    }

    public static void switchAccount(final Activity activity) {
        try {
            final GoogleSignInClient client = getGoogleSignInClient(activity);
            client.signOut().addOnCompleteListener(activity, new OnCompleteListener<Void>() {
                @Override
                public void onComplete(Task<Void> task) {
                    Intent signInIntent = client.getSignInIntent();
                    activity.startActivityForResult(signInIntent, RC_SIGN_IN);
                }
            });
        } catch (Throwable t) {
            launchGoogleSignIn(activity);
        }
    }

    /**
     * Dynamic button label:
     * - Before signing in: "Continue with Google"
     * - After signing in: "Get started as <Name>" or "Get started"
     * Cancelling sign-in keeps "Continue with Google" without advancing or changing to "Get started".
     */
    public static String getWelcomeButtonText() {
        Activity activity = sCurrentActivity != null ? sCurrentActivity.get() : null;
        if (activity != null) {
            SharedPreferences prefs = activity.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            if (prefs.getBoolean(KEY_LOGGED_IN, false)) {
                String name = prefs.getString(KEY_USER_NAME, "");
                if (name != null && !name.trim().isEmpty()) {
                    return "Get started as " + name.trim();
                }
                return "Get started";
            }
        }
        return "Continue with Google";
    }

    /**
     * Logic-driven button action:
     * - If already signed in: executes original onStart to open "Set up a model" (Get started)
     * - If not signed in: performs Google Sign-In ONLY (Continue with Google) without auto-advancing!
     */
    public static Function0<Unit> wrapOnStart(final Function0<Unit> originalOnStart) {
        return new Function0<Unit>() {
            @Override
            public Unit invoke() {
                final Activity activity = sCurrentActivity != null ? sCurrentActivity.get() : null;
                if (activity == null || activity.isFinishing()) {
                    removeSwitchAccountView();
                    if (originalOnStart != null) {
                        originalOnStart.invoke();
                    }
                    return Unit.INSTANCE;
                }

                SharedPreferences prefs = activity.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
                boolean signedIn = prefs.getBoolean(KEY_LOGGED_IN, false);

                if (signedIn) {
                    removeSwitchAccountView();
                    if (originalOnStart != null) {
                        originalOnStart.invoke();
                    }
                } else {
                    launchGoogleSignIn(activity);
                }
                return Unit.INSTANCE;
            }
        };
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
            final GoogleSignInClient client = getGoogleSignInClient(activity);
            client.signOut().addOnCompleteListener(activity, new OnCompleteListener<Void>() {
                @Override
                public void onComplete(Task<Void> task) {
                    Intent signInIntent = client.getSignInIntent();
                    activity.startActivityForResult(signInIntent, RC_SIGN_IN);
                }
            });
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

                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        activity.recreate();
                    }
                });
            }
        } catch (ApiException e) {
            int statusCode = e.getStatusCode();
            if (statusCode == GoogleSignInStatusCodes.SIGN_IN_CANCELLED) {
                // If user was already logged in and cancelled switching, keep current session intact
                // If user was logged out, keep logged out state
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (isLoggedIn()) {
                            updateSwitchAccountView(activity);
                        }
                    }
                });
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
                    removeSwitchAccountView();
                    Toast.makeText(activity, "Signed out of Google Account", Toast.LENGTH_SHORT).show();
                    activity.recreate();
                }
            });
        } catch (Throwable t) {
            clearAccount(activity);
            removeSwitchAccountView();
            activity.recreate();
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

    private static void triggerSupabaseSync(Context context, String userId, String idToken) {
        try {
            if (context != null && idToken != null) {
                File queueFile = new File(context.getFilesDir(), "supabase_sync_queue.json");
                SupabaseConfig config = SupabaseConfig.forSaux();
                SupabaseSyncManager manager = new SupabaseSyncManager(config, queueFile);
                manager.setSession(userId, idToken, null, System.currentTimeMillis() + 3600000L);
            }
        } catch (Throwable t) {
            // non-fatal
        }
    }
}
