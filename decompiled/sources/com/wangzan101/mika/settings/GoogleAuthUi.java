package com.wangzan101.mika.settings;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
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
 * Separates "Continue with Google" (authentication & cloud sync)
 * from "Get started" (onboarding setup navigation).
 */
public final class GoogleAuthUi {
    public static final String SERVER_CLIENT_ID = "646058240621-ekf6eqa1sbejlfd9ifofmgbjm792okjq.apps.googleusercontent.com";
    public static final int RC_SIGN_IN = 9001;

    private static final String PREFS_NAME = "saux_google_auth";
    private static final String KEY_LOGGED_IN = "is_logged_in";
    private static final String KEY_USER_EMAIL = "user_email";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_ID_TOKEN = "id_token";

    private static WeakReference<Activity> sCurrentActivity;
    private static boolean sSkipGoogleAuth = false;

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

    public static void checkAndPromptGoogleAuth(final Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        sCurrentActivity = new WeakReference<>(activity);
    }

    /**
     * Dynamic button label:
     * - Before signing in: "Continue with Google"
     * - After signing in: "Get started as <Name>" or "Get started"
     * - If user cancelled picker: "Get started"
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
        if (sSkipGoogleAuth) {
            return "Get started";
        }
        return "Continue with Google";
    }

    /**
     * Logic-driven button action:
     * - If already signed in (or skipped): executes original onStart to open "Set up a model" (Get started)
     * - If not signed in: performs Google Sign-In ONLY (Continue with Google) without auto-advancing!
     */
    public static Function0<Unit> wrapOnStart(final Function0<Unit> originalOnStart) {
        return new Function0<Unit>() {
            @Override
            public Unit invoke() {
                final Activity activity = sCurrentActivity != null ? sCurrentActivity.get() : null;
                if (activity == null || activity.isFinishing()) {
                    if (originalOnStart != null) {
                        originalOnStart.invoke();
                    }
                    return Unit.INSTANCE;
                }

                SharedPreferences prefs = activity.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
                boolean signedIn = prefs.getBoolean(KEY_LOGGED_IN, false);

                if (signedIn || sSkipGoogleAuth) {
                    // Signed in or skipped: do the "Get started" job to advance!
                    if (originalOnStart != null) {
                        originalOnStart.invoke();
                    }
                } else {
                    // Not signed in: do the "Continue with Google" job!
                    launchGoogleSignIn(activity);
                }
                return Unit.INSTANCE;
            }
        };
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
            // Sign out cached session so account picker always appears fresh
            client.signOut().addOnCompleteListener(activity, new OnCompleteListener<Void>() {
                @Override
                public void onComplete(Task<Void> task) {
                    Intent signInIntent = client.getSignInIntent();
                    activity.startActivityForResult(signInIntent, RC_SIGN_IN);
                }
            });
        } catch (Throwable t) {
            Toast.makeText(activity, "Google Sign-In error: " + t.getMessage(), Toast.LENGTH_LONG).show();
            sSkipGoogleAuth = true;
            activity.recreate();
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
                Toast.makeText(activity, "✓ Signed in as " + account.getEmail(), Toast.LENGTH_SHORT).show();

                // DO NOT auto-navigate! Update UI so button becomes "Get started as <Name>"!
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
                sSkipGoogleAuth = true;
                Toast.makeText(activity, "Sign-in cancelled. Tap 'Get started' to continue without account.", Toast.LENGTH_SHORT).show();
                activity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        activity.recreate();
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
                    sSkipGoogleAuth = false;
                    Toast.makeText(activity, "Signed out of Google Account", Toast.LENGTH_SHORT).show();
                    activity.recreate();
                }
            });
        } catch (Throwable t) {
            clearAccount(activity);
            sSkipGoogleAuth = false;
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
}
