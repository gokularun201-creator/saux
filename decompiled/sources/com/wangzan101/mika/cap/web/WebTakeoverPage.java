package com.wangzan101.mika.cap.web;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.web.WebTakeoverActivity;
import kotlin.Deprecated;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: WebTakeoverPage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u000f\b\u0017\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u0012\u0010\u0015\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u0012H\u0017J\b\u0010&\u001a\u00020\u0012H\u0002J\b\u0010'\u001a\u00020\u0012H\u0002J\b\u0010(\u001a\u00020\u0012H\u0014J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebTakeoverPage;", "Landroid/app/Activity;", "<init>", "()V", "session", "Lcom/wangzan101/mika/cap/web/WebHandover$Session;", "container", "Landroid/widget/FrameLayout;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "ticker", "Landroid/os/Handler;", "pageRect", "Landroid/graphics/Rect;", "recordPage", "com/wangzan101/mika/cap/web/WebTakeoverPage$recordPage$1", "Lcom/wangzan101/mika/cap/web/WebTakeoverPage$recordPage$1;", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "header", "Landroid/widget/LinearLayout;", "s", "act", "action", "Lcom/wangzan101/mika/cap/web/WebHandover$Action;", "dispatchTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "dispatchKeyEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "onBackPressed", "record", "leave", "onDestroy", "dp", "", "v", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class WebTakeoverPage extends Activity {
    private static final long RECORD_INTERVAL_MS = 1000;
    private FrameLayout container;
    private WebHandover.Session session;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
    private final Handler ticker = new Handler(Looper.getMainLooper());
    private final Rect pageRect = new Rect();
    private final WebTakeoverPage$recordPage$1 recordPage = new Runnable() { // from class: com.wangzan101.mika.cap.web.WebTakeoverPage$recordPage$1
        @Override // java.lang.Runnable
        public void run() {
            this.this$0.record();
            this.this$0.ticker.postDelayed(this, 1000L);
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
        WebHandover.Session value = WebHandover.INSTANCE.getSession().getValue();
        if (value == null || value.getTab().getCrashed()) {
            finish();
            return;
        }
        this.session = value;
        WebTakeoverPage webTakeoverPage = this;
        this.container = new FrameLayout(webTakeoverPage);
        LinearLayout linearLayout = new LinearLayout(webTakeoverPage);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(-1);
        linearLayout.setFitsSystemWindows(true);
        linearLayout.addView(header(value), new LinearLayout.LayoutParams(-1, -2));
        FrameLayout frameLayout = this.container;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            frameLayout = null;
        }
        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        setContentView(linearLayout);
        WebView view = value.getTab().getView();
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        FrameLayout frameLayout2 = this.container;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            frameLayout2 = null;
        }
        frameLayout2.addView(view, new FrameLayout.LayoutParams(-1, -1));
        view.requestFocus();
        this.ticker.post(this.recordPage);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(value, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebTakeoverPage$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebTakeoverPage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebTakeoverPage$onCreate$2", f = "WebTakeoverPage.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WebHandover.Session $s;
        int label;
        final /* synthetic */ WebTakeoverPage this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WebHandover.Session session, WebTakeoverPage webTakeoverPage, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$s = session;
            this.this$0 = webTakeoverPage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$s, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<WebHandover.Session> session = WebHandover.INSTANCE.getSession();
                final WebHandover.Session session2 = this.$s;
                final WebTakeoverPage webTakeoverPage = this.this$0;
                this.label = 1;
                if (session.collect(new FlowCollector() { // from class: com.wangzan101.mika.cap.web.WebTakeoverPage.onCreate.2.1
                    public final Object emit(WebHandover.Session session3, Continuation<? super Unit> continuation) {
                        if (session3 != session2) {
                            webTakeoverPage.leave();
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((WebHandover.Session) obj2, (Continuation<? super Unit>) continuation);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    private final LinearLayout header(WebHandover.Session s) {
        WebTakeoverPage webTakeoverPage = this;
        LinearLayout linearLayout = new LinearLayout(webTakeoverPage);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(16), dp(10), dp(16), dp(8));
        linearLayout.setBackgroundColor(Color.rgb(242, 242, 247));
        TextView textView = new TextView(webTakeoverPage);
        textView.setText(s.getLoginMode() ? UiTextKt.tr(R.string.web_takeover_login, new Object[0]) : UiTextKt.tr(R.string.web_takeover_waiting, INSTANCE.reasonLabel(s.getReason())));
        textView.setTextSize(15.0f);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        linearLayout.addView(textView);
        String message = s.getMessage();
        if (message != null) {
            if (StringsKt.isBlank(message)) {
                message = null;
            }
            if (message != null) {
                TextView textView2 = new TextView(webTakeoverPage);
                textView2.setText(message);
                textView2.setTextSize(13.0f);
                textView2.setTextColor(-12303292);
                linearLayout.addView(textView2);
            }
        }
        LinearLayout linearLayout2 = new LinearLayout(webTakeoverPage);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(GravityCompat.END);
        if (s.getLoginMode()) {
            header$add(linearLayout2, this, UiTextKt.tr(R.string.done, new Object[0]), WebHandover.Action.Done);
        } else {
            header$add(linearLayout2, this, UiTextKt.tr(R.string.action_hand_back, new Object[0]), WebHandover.Action.HandBack);
            header$add(linearLayout2, this, UiTextKt.tr(R.string.action_finished_myself, new Object[0]), WebHandover.Action.FinishedMyself);
            header$add(linearLayout2, this, UiTextKt.tr(R.string.action_cancel_task, new Object[0]), WebHandover.Action.Cancel);
        }
        linearLayout.addView(linearLayout2);
        return linearLayout;
    }

    private static final void header$add(LinearLayout linearLayout, final WebTakeoverPage webTakeoverPage, String str, final WebHandover.Action action) {
        Button button = new Button(webTakeoverPage);
        button.setText(str);
        button.setAllCaps(false);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.wangzan101.mika.cap.web.WebTakeoverPage$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.act(action);
            }
        });
        linearLayout.addView(button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void act(WebHandover.Action action) {
        WebHandover.Session session = this.session;
        if (session == null) {
            return;
        }
        record();
        session.getOnAction().invoke(action);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(ev, "ev");
        WebHandover.Session session = this.session;
        if (session != null && ev.getActionMasked() == 0 && (frameLayout = this.container) != null) {
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                frameLayout = null;
            }
            frameLayout.getGlobalVisibleRect(this.pageRect);
            if (this.pageRect.contains((int) ev.getRawX(), (int) ev.getRawY())) {
                session.setInputs$app_release(session.getInputs() + 1);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        WebHandover.Session session = this.session;
        if (session != null && event.getAction() == 0 && event.getKeyCode() != 4 && event.getRepeatCount() == 0) {
            session.setInputs$app_release(session.getInputs() + 1);
        }
        return super.dispatchKeyEvent(event);
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        Function1<WebHandover.Action, Unit> onAction;
        WebHandover.Action action;
        WebHandover.Session session = this.session;
        if (session == null) {
            super.onBackPressed();
            return;
        }
        record();
        if (session.getLoginMode()) {
            onAction = session.getOnAction();
            action = WebHandover.Action.Cancel;
        } else {
            onAction = session.getOnAction();
            action = WebHandover.Action.PutAside;
        }
        onAction.invoke(action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x0035  */
    public final void record() {
        WebHandover.Session session = this.session;
        if (session == null) {
            return;
        }
        String url = session.getTab().getView().getUrl();
        if (url == null) {
            url = session.getUrl();
        }
        session.setUrl$app_release(url);
        String title = session.getTab().getView().getTitle();
        if (title == null) {
            title = session.getTitle();
        } else {
            if (StringsKt.isBlank(title)) {
                title = null;
            }
            if (title == null) {
                title = session.getTitle();
            }
        }
        session.setTitle$app_release(title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void leave() {
        if (isFinishing()) {
            return;
        }
        record();
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.ticker.removeCallbacks(this.recordPage);
        FrameLayout frameLayout = null;
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        FrameLayout frameLayout2 = this.container;
        if (frameLayout2 != null) {
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
            } else {
                frameLayout = frameLayout2;
            }
            frameLayout.removeAllViews();
        }
        WebHandover.Session session = this.session;
        if (session != null && WebHandover.INSTANCE.getSession().getValue() == session && isFinishing() && !isChangingConfigurations()) {
            if (session.getLoginMode()) {
                WebHandover.end$default(WebHandover.INSTANCE, false, null, null, 7, null);
            } else {
                session.getOnAction().invoke(WebHandover.Action.PutAside);
            }
        }
        super.onDestroy();
    }

    private final int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: compiled from: WebTakeoverPage.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebTakeoverPage$Companion;", "", "<init>", "()V", "RECORD_INTERVAL_MS", "", "intent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "reasonLabel", "", HelperHandoff.KEY_REASON, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Intent intent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentAddFlags = new Intent(context, (Class<?>) WebTakeoverActivity.class).addFlags(LZMA2Options.DICT_SIZE_MAX);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
            return intentAddFlags;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final String reasonLabel(String reason) {
            if (reason != null) {
                switch (reason.hashCode()) {
                    case -786681338:
                        if (reason.equals(AgentLoop.PAYMENT)) {
                            return UiTextKt.tr(R.string.takeover_reason_payment, new Object[0]);
                        }
                        break;
                    case 103149417:
                        if (reason.equals("login")) {
                            return UiTextKt.tr(R.string.takeover_reason_login, new Object[0]);
                        }
                        break;
                    case 552567418:
                        if (reason.equals("captcha")) {
                            return UiTextKt.tr(R.string.takeover_reason_captcha, new Object[0]);
                        }
                        break;
                    case 565719004:
                        if (reason.equals("decision")) {
                            return UiTextKt.tr(R.string.takeover_reason_decision, new Object[0]);
                        }
                        break;
                    case 1822857745:
                        if (reason.equals("access_blocked")) {
                            return UiTextKt.tr(R.string.web_reason_security, new Object[0]);
                        }
                        break;
                }
            }
            return UiTextKt.tr(R.string.takeover_title, new Object[0]);
        }
    }
}
