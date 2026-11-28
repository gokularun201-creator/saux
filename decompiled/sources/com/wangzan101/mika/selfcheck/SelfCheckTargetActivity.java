package com.wangzan101.mika.selfcheck;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.SystemIntents;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.i18n.UiTextKt;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfCheckTargetActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0013\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014J\u0012\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u000fH\u0014J\b\u0010\u001c\u001a\u00020\u000fH\u0014J\b\u0010\u001d\u001a\u00020\u000fH\u0014J\b\u0010\u001e\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/selfcheck/SelfCheckTargetActivity;", "Landroid/app/Activity;", "<init>", "()V", "main", "Landroid/os/Handler;", "taps", "", "ticks", "count", "Landroid/widget/TextView;", "tick", "strip", "Landroid/view/View;", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "ticker", "com/wangzan101/mika/selfcheck/SelfCheckTargetActivity$ticker$1", "Lcom/wangzan101/mika/selfcheck/SelfCheckTargetActivity$ticker$1;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onStart", "onStop", "onDestroy", "content", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelfCheckTargetActivity extends Activity {
    private static final int ROWS = 60;
    private static final long TICK_MS = 250;
    private static volatile WeakReference<SelfCheckTargetActivity> current;
    private TextView count;
    private View strip;
    private int taps;
    private TextView tick;
    private int ticks;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int STRIP_DARK = Color.rgb(51, 51, 51);
    private static final int STRIP_LIGHT = Color.rgb(238, 238, 238);
    private final Handler main = new Handler(Looper.getMainLooper());
    private final SelfCheckTargetActivity$ticker$1 ticker = new Runnable() { // from class: com.wangzan101.mika.selfcheck.SelfCheckTargetActivity$ticker$1
        @Override // java.lang.Runnable
        public void run() {
            this.this$0.ticks++;
            TextView textView = this.this$0.tick;
            View view = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tick");
                textView = null;
            }
            textView.setText(UiTextKt.tr(R.string.selfcheck_target_tick, Integer.valueOf(this.this$0.ticks)));
            View view2 = this.this$0.strip;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("strip");
            } else {
                view = view2;
            }
            view.setBackgroundColor(this.this$0.ticks % 2 == 0 ? SelfCheckTargetActivity.STRIP_DARK : SelfCheckTargetActivity.STRIP_LIGHT);
            this.this$0.main.postDelayed(this, 250L);
        }
    };

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(AppLanguage.INSTANCE.wrap(newBase));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Display display = getDisplay();
        if ((display != null ? display.getDisplayId() : 0) == 0) {
            finish();
        } else {
            current = new WeakReference<>(this);
            setContentView(content());
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setContentView(content());
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        this.main.removeCallbacks(this.ticker);
        if (this.tick != null) {
            this.main.post(this.ticker);
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.main.removeCallbacks(this.ticker);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.main.removeCallbacks(this.ticker);
        WeakReference<SelfCheckTargetActivity> weakReference = current;
        if ((weakReference != null ? weakReference.get() : null) == this) {
            current = null;
        }
        super.onDestroy();
    }

    private final View content() {
        this.taps = 0;
        int i = (int) (16 * getResources().getDisplayMetrics().density);
        SelfCheckTargetActivity selfCheckTargetActivity = this;
        LinearLayout linearLayout = new LinearLayout(selfCheckTargetActivity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(i, i, i, i);
        linearLayout.setBackgroundColor(-1);
        linearLayout.addView(content$text(this, i, R.id.selfcheck_title, UiTextKt.tr(R.string.selfcheck_target_title, new Object[0]), 20.0f));
        linearLayout.addView(content$text(this, i, R.id.selfcheck_note, UiTextKt.tr(R.string.selfcheck_target_note, new Object[0]), 14.0f));
        TextView textViewContent$text = content$text(this, i, R.id.selfcheck_count, UiTextKt.tr(R.string.selfcheck_target_taps, 0), 16.0f);
        this.count = textViewContent$text;
        TextView textView = null;
        if (textViewContent$text == null) {
            Intrinsics.throwUninitializedPropertyAccessException("count");
            textViewContent$text = null;
        }
        linearLayout.addView(textViewContent$text);
        Button button = new Button(selfCheckTargetActivity);
        button.setId(R.id.selfcheck_button);
        button.setText(UiTextKt.tr(R.string.selfcheck_target_button, new Object[0]));
        button.setAllCaps(false);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.wangzan101.mika.selfcheck.SelfCheckTargetActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelfCheckTargetActivity.content$lambda$3$lambda$2(this.f$0, view);
            }
        });
        linearLayout.addView(button);
        EditText editText = new EditText(selfCheckTargetActivity);
        editText.setId(R.id.selfcheck_input);
        editText.setHint(UiTextKt.tr(R.string.selfcheck_target_input, new Object[0]));
        editText.setInputType(1);
        editText.setSingleLine(true);
        linearLayout.addView(editText, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewContent$text2 = content$text(this, i, R.id.selfcheck_tick, UiTextKt.tr(R.string.selfcheck_target_tick, Integer.valueOf(this.ticks)), 14.0f);
        this.tick = textViewContent$text2;
        if (textViewContent$text2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tick");
        } else {
            textView = textViewContent$text2;
        }
        linearLayout.addView(textView);
        View view = new View(selfCheckTargetActivity);
        view.setBackgroundColor(STRIP_DARK);
        this.strip = view;
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, i * 4));
        LinearLayout linearLayout2 = new LinearLayout(selfCheckTargetActivity);
        linearLayout2.setOrientation(1);
        for (int i2 = 1; i2 < 61; i2++) {
            TextView textViewContent$text3 = content$text(this, i, -1, UiTextKt.tr(R.string.selfcheck_target_row, Integer.valueOf(i2)), 16.0f);
            textViewContent$text3.setPadding(0, i, 0, i);
            linearLayout2.addView(textViewContent$text3);
        }
        ScrollView scrollView = new ScrollView(selfCheckTargetActivity);
        scrollView.setId(R.id.selfcheck_list);
        scrollView.addView(linearLayout2);
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        return linearLayout;
    }

    private static final TextView content$text(SelfCheckTargetActivity selfCheckTargetActivity, int i, int i2, String str, float f) {
        TextView textView = new TextView(selfCheckTargetActivity);
        textView.setId(i2);
        textView.setText(str);
        textView.setTextSize(f);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        int i3 = i / 4;
        textView.setPadding(0, i3, 0, i3);
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void content$lambda$3$lambda$2(SelfCheckTargetActivity selfCheckTargetActivity, View view) {
        selfCheckTargetActivity.taps++;
        TextView textView = selfCheckTargetActivity.count;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("count");
            textView = null;
        }
        textView.setText(UiTextKt.tr(R.string.selfcheck_target_taps, Integer.valueOf(selfCheckTargetActivity.taps)));
    }

    /* JADX INFO: compiled from: SelfCheckTargetActivity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/selfcheck/SelfCheckTargetActivity$Companion;", "", "<init>", "()V", "TICK_MS", "", "ROWS", "", "STRIP_DARK", "STRIP_LIGHT", "current", "Ljava/lang/ref/WeakReference;", "Lcom/wangzan101/mika/selfcheck/SelfCheckTargetActivity;", "intent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "finishOpen", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Intent intent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentAddFlags = new Intent().setClassName(context.getPackageName(), SystemIntents.OWN_PAGE_CLASS).addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
            return intentAddFlags;
        }

        public final void finishOpen() {
            SelfCheckTargetActivity selfCheckTargetActivity;
            WeakReference weakReference = SelfCheckTargetActivity.current;
            if (weakReference != null && (selfCheckTargetActivity = (SelfCheckTargetActivity) weakReference.get()) != null) {
                selfCheckTargetActivity.finish();
            }
            SelfCheckTargetActivity.current = null;
        }
    }
}
