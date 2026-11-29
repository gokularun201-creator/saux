package com.wangzan101.mika.settings;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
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
    public static final String SERVER_CLIENT_ID = "445133726239-h4vi57gfog276uid91mmq3cudo0amc91.apps.googleusercontent.com";
    public static final int RC_SIGN_IN = 9001;

    private static final String PREFS_NAME = "saux_google_auth";
    private static final String KEY_LOGGED_IN = "is_logged_in";
    private static final String KEY_USER_EMAIL = "user_email";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_ID_TOKEN = "id_token";

    private static final int SWITCH_VIEW_ID = 0x7f099998;

    private static WeakReference<Activity> sCurrentActivity;
    private static volatile boolean sIsWelcomeScreenActive = false;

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
        Activity activity = sCurrentActivity != null ? sCurrentActivity.get() : null;
        if (activity != null) {
            SharedPreferences prefs = activity.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            return prefs.getBoolean(KEY_LOGGED_IN, false);
        }
        return false;
    }

    /**
     * Checks if the Welcome Screen is actively present in the given view hierarchy.
     * Prevents switch account / logout actions from ever leaking into Chat, Settings, or other screens.
     */
    public static boolean isWelcomeScreenPresent(View view) {
        if (!sIsWelcomeScreenActive) {
            return false;
        }
        if (view == null) {
            return false;
        }
        try {
            android.view.accessibility.AccessibilityNodeInfo info = view.createAccessibilityNodeInfo();
            if (info != null) {
                java.util.List<android.view.accessibility.AccessibilityNodeInfo> nodes =
                        info.findAccessibilityNodeInfosByText("welcome-start");
                if (nodes != null && !nodes.isEmpty()) {
                    return true;
                }
                java.util.List<android.view.accessibility.AccessibilityNodeInfo> startNodes =
                        info.findAccessibilityNodeInfosByText("Get started");
                if (startNodes != null && !startNodes.isEmpty()) {
                    return true;
                }
                java.util.List<android.view.accessibility.AccessibilityNodeInfo> beforeNodes =
                        info.findAccessibilityNodeInfosByText("Before you start");
                if (beforeNodes != null && !beforeNodes.isEmpty()) {
                    return true;
                }
                java.util.List<android.view.accessibility.AccessibilityNodeInfo> googleNodes =
                        info.findAccessibilityNodeInfosByText("Continue with Google");
                if (googleNodes != null && !googleNodes.isEmpty()) {
                    return true;
                }
            }
        } catch (Throwable t) {
            return sIsWelcomeScreenActive;
        }
        return sIsWelcomeScreenActive;
    }

    public static void onWelcomeScreenRendered() {
        sIsWelcomeScreenActive = true;
        final Activity activity = sCurrentActivity != null ? sCurrentActivity.get() : null;
        if (activity != null && !activity.isFinishing()) {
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
                        if (!sIsWelcomeScreenActive) {
                            removeSwitchAccountView();
                        }
                    }
                });
            }
        });
    }

    /**
     * Draws the Lucide RefreshCw icon as a vector on a BitmapDrawable.
     * SVG spec:
     * - M3 12a9 9 0 0 1 9-9 9.75 9.75 0 0 1 6.74 2.74L21 8
     * - M21 3v5h-5
     * - M21 12a9 9 0 0 1-9 9 9.75 9.75 0 0 1-6.74-2.74L3 16
     * - M8 16H3v5
     */
    public static Drawable createRefreshCwDrawable(Context context, int color, int sizePx) {
        Bitmap bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setColor(color);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(sizePx * (2.2f / 24.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);

        float s = sizePx / 24.0f;

        // Top arc and arrow
        Path arc1 = new Path();
        RectF oval = new RectF(3.5f * s, 3.5f * s, 20.5f * s, 20.5f * s);
        arc1.arcTo(oval, 180.0f, 135.0f, false);
        canvas.drawPath(arc1, paint);

        Path arr1 = new Path();
        arr1.moveTo(20.5f * s, 3.0f * s);
        arr1.lineTo(20.5f * s, 8.0f * s);
        arr1.lineTo(15.5f * s, 8.0f * s);
        canvas.drawPath(arr1, paint);

        // Bottom arc and arrow
        Path arc2 = new Path();
        arc2.arcTo(oval, 0.0f, 135.0f, false);
        canvas.drawPath(arc2, paint);

        Path arr2 = new Path();
        arr2.moveTo(8.5f * s, 16.0f * s);
        arr2.lineTo(3.5f * s, 16.0f * s);
        arr2.lineTo(3.5f * s, 21.0f * s);
        canvas.drawPath(arr2, paint);

        return new BitmapDrawable(context.getResources(), bitmap);
    }

    /**
     * Renders the account action section matching exact user CSS specification:
     * - .account-actions: vertical, align-items: center
     * - .switch-account: margin-top: 13px, gap: 8px, transparent, #E0DDF3, RefreshCw svg #A99BFF
     * - .account-divider: width: 100%, height: 1px, background: #29283C, margin-top: 13px
     * - .logout-action: margin-top: 11px, color: #F87171, font-weight: 500
     */
    public static void updateSwitchAccountView(final Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }

        final ViewGroup root = (ViewGroup) activity.findViewById(android.R.id.content);
        if (root == null) {
            return;
        }

        // ABSOLUTE SAFETY GUARD: If the Welcome screen is NOT active / present in the view hierarchy,
        // remove any existing switch/logout view immediately and do NOT show it!
        if (!isWelcomeScreenPresent(root)) {
            removeSwitchAccountView();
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

        // Auto-cleanup listener: when user navigates away from Welcome screen (to setup or chat),
        // automatically detect absence of Welcome screen and remove the view immediately!
        root.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                if (activity.isFinishing() || !isWelcomeScreenPresent(root)) {
                    removeSwitchAccountView();
                    try {
                        root.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    } catch (Throwable t) {
                        // ignore
                    }
                }
            }
        });

        float density = activity.getResources().getDisplayMetrics().density;

        // Container: .account-actions
        LinearLayout container = new LinearLayout(activity);
        container.setId(SWITCH_VIEW_ID);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setGravity(Gravity.CENTER_HORIZONTAL);

        // 1. .switch-account
        LinearLayout switchBtn = new LinearLayout(activity);
        switchBtn.setOrientation(LinearLayout.HORIZONTAL);
        switchBtn.setGravity(Gravity.CENTER);
        switchBtn.setClickable(true);
        switchBtn.setFocusable(true);
        switchBtn.setBackgroundColor(Color.TRANSPARENT);
        switchBtn.setPadding(0, (int) (4 * density), 0, (int) (4 * density));

        LinearLayout.LayoutParams switchBtnLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        switchBtnLp.topMargin = (int) (13 * density);
        switchBtn.setLayoutParams(switchBtnLp);

        // <RefreshCw size={16} /> color #A99BFF
        ImageView refreshIcon = new ImageView(activity);
        int iconPx = (int) (16 * density);
        refreshIcon.setImageDrawable(createRefreshCwDrawable(activity, Color.parseColor("#A99BFF"), iconPx));
        LinearLayout.LayoutParams iconLp = new LinearLayout.LayoutParams(iconPx, iconPx);
        iconLp.rightMargin = (int) (8 * density); // gap: 8px
        refreshIcon.setLayoutParams(iconLp);
        switchBtn.addView(refreshIcon);

        // Text: Switch account color #E0DDF3
        TextView switchTv = new TextView(activity);
        switchTv.setText("Switch account");
        switchTv.setTextColor(Color.parseColor("#E0DDF3"));
        switchTv.setTextSize(14.0f);
        switchTv.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
        switchTv.setSingleLine(true);
        LinearLayout.LayoutParams textLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        switchTv.setLayoutParams(textLp);
        switchBtn.addView(switchTv);

        switchBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switchAccount(activity);
            }
        });
        container.addView(switchBtn);

        // 2. .account-divider
        View divider = new View(activity);
        divider.setBackgroundColor(Color.parseColor("#29283C"));
        int divHeight = Math.max(1, (int) (1 * density));
        LinearLayout.LayoutParams divLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                divHeight
        );
        divLp.topMargin = (int) (13 * density);
        divider.setLayoutParams(divLp);
        container.addView(divider);

        // 3. .logout-action
        TextView logoutTv = new TextView(activity);
        logoutTv.setText("Log out");
        logoutTv.setTextColor(Color.parseColor("#F87171"));
        logoutTv.setTextSize(14.0f);
        logoutTv.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        logoutTv.setGravity(Gravity.CENTER);
        logoutTv.setClickable(true);
        logoutTv.setFocusable(true);
        logoutTv.setBackgroundColor(Color.TRANSPARENT);
        logoutTv.setSingleLine(true);
        logoutTv.setPadding(0, (int) (4 * density), 0, (int) (4 * density));

        LinearLayout.LayoutParams logoutLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        logoutLp.topMargin = (int) (11 * density);
        logoutTv.setLayoutParams(logoutLp);

        logoutTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showLogoutConfirmDialog(activity);
            }
        });
        container.addView(logoutTv);

        // Place container spanning full width of button (16dp left/right margins)
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        lp.gravity = Gravity.BOTTOM;
        int horizMargin = (int) (16 * density);
        lp.leftMargin = horizMargin;
        lp.rightMargin = horizMargin;
        lp.bottomMargin = (int) (22 * density);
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
        dialogBg.setColor(Color.parseColor("#181824"));
        dialogBg.setCornerRadius(32.0f);
        dialogBg.setStroke(2, Color.parseColor("#29283C"));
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
        msgTv.setTextColor(Color.parseColor("#E0DDF3"));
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
        confirmBg.setColor(Color.parseColor("#F87171"));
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
        cancelTv.setTextColor(Color.parseColor("#94A3B8"));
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
                    sIsWelcomeScreenActive = false;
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
        sIsWelcomeScreenActive = false;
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
