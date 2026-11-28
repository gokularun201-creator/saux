package com.wangzan101.mika.settings;

import com.wangzan101.mika.about.Diagnostics;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.chatgpt.SignInException;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ChatGptSignIns.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 E2\u00020\u0001:\u0001EBK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020)J\u000e\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u000202J\u000e\u00107\u001a\u00020\u00062\u0006\u00106\u001a\u000202JV\u00108\u001a\u00020\u00112\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\t2'\u00109\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060:\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0002\b;¢\u0006\u0002\u0010<J\u0006\u0010=\u001a\u00020\u0006J\u000e\u0010>\u001a\u00020\u00062\u0006\u0010?\u001a\u00020@J \u0010A\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\t2\u0006\u0010C\u001a\u00020\t2\b\u0010D\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u001e\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\"\u0010#\u001a\u0004\u0018\u00010\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\"\u0010&\u001a\u0004\u0018\u00010\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0016\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0015R\u0013\u0010,\u001a\u0004\u0018\u00010)8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0016\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u0013¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0015¨\u0006F"}, d2 = {"Lcom/wangzan101/mika/settings/ChatGptSignIns;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "keepAlive", "Lkotlin/Function0;", "", "log", "Lkotlin/Function2;", "", "", MainScreenWatch.KEY_NOW, "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "_running", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "running", "Lkotlinx/coroutines/flow/StateFlow;", "getRunning", "()Lkotlinx/coroutines/flow/StateFlow;", "job", "Lkotlinx/coroutines/Job;", "value", "Lcom/wangzan101/mika/settings/ChatGptSignInFailureRecord;", "lastFailure", "getLastFailure", "()Lcom/wangzan101/mika/settings/ChatGptSignInFailureRecord;", "lastAccountFailure", "getLastAccountFailure", "Lcom/wangzan101/mika/settings/SignInTarget;", "target", "getTarget", "()Lcom/wangzan101/mika/settings/SignInTarget;", "noticeTitle", "getNoticeTitle", "()Ljava/lang/String;", "noticeBody", "getNoticeBody", "_device", "Lcom/wangzan101/mika/settings/DevicePrompt;", "device", "getDevice", "devicePrompt", "getDevicePrompt", "()Lcom/wangzan101/mika/settings/DevicePrompt;", "showDevice", PageDialog.PROMPT, "_outcome", "Lcom/wangzan101/mika/settings/AccountOutcome;", "outcome", "getOutcome", "finishAccount", "o", "consumeOutcome", RootControl.KEY_START, "block", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Lcom/wangzan101/mika/settings/SignInTarget;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Z", "cancel", "recordFailure", "e", "Lcom/wangzan101/mika/core/model/chatgpt/SignInException;", "recordAccountFailure", "provider", HelperHandoff.KEY_REASON, "code", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatGptSignIns {

    @Deprecated
    public static final int MAX_DETAIL = 160;
    private final MutableStateFlow<DevicePrompt> _device;
    private final MutableStateFlow<AccountOutcome> _outcome;
    private final MutableStateFlow<Boolean> _running;
    private final StateFlow<DevicePrompt> device;
    private Job job;
    private final Function0<Unit> keepAlive;
    private volatile ChatGptSignInFailureRecord lastAccountFailure;
    private volatile ChatGptSignInFailureRecord lastFailure;
    private final Function2<String, Throwable, Unit> log;
    private volatile String noticeBody;
    private volatile String noticeTitle;
    private final Function0<Long> now;
    private final StateFlow<AccountOutcome> outcome;
    private final StateFlow<Boolean> running;
    private final CoroutineScope scope;
    private volatile SignInTarget target;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatGptSignIns(CoroutineScope scope, Function0<Unit> keepAlive, Function2<? super String, ? super Throwable, Unit> log, Function0<Long> now) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(keepAlive, "keepAlive");
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(now, "now");
        this.scope = scope;
        this.keepAlive = keepAlive;
        this.log = log;
        this.now = now;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._running = MutableStateFlow;
        this.running = FlowKt.asStateFlow(MutableStateFlow);
        this.target = SignInTarget.None;
        MutableStateFlow<DevicePrompt> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._device = MutableStateFlow2;
        this.device = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<AccountOutcome> MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._outcome = MutableStateFlow3;
        this.outcome = FlowKt.asStateFlow(MutableStateFlow3);
    }

    public /* synthetic */ ChatGptSignIns(CoroutineScope coroutineScope, Function0 function0, Function2 function2, AnonymousClass3 anonymousClass3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, (i & 2) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ChatGptSignIns$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i & 4) != 0 ? new Function2() { // from class: com.wangzan101.mika.settings.ChatGptSignIns$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ChatGptSignIns._init_$lambda$1((String) obj, (Throwable) obj2);
            }
        } : function2, (i & 8) != 0 ? AnonymousClass3.INSTANCE : anonymousClass3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ChatGptSignIns$3, reason: invalid class name */
    /* JADX INFO: compiled from: ChatGptSignIns.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        AnonymousClass3() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(String str, Throwable th) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(th, "<unused var>");
        return Unit.INSTANCE;
    }

    public final StateFlow<Boolean> getRunning() {
        return this.running;
    }

    public final ChatGptSignInFailureRecord getLastFailure() {
        return this.lastFailure;
    }

    public final ChatGptSignInFailureRecord getLastAccountFailure() {
        return this.lastAccountFailure;
    }

    public final SignInTarget getTarget() {
        return this.target;
    }

    public final String getNoticeTitle() {
        return this.noticeTitle;
    }

    public final String getNoticeBody() {
        return this.noticeBody;
    }

    public final StateFlow<DevicePrompt> getDevice() {
        return this.device;
    }

    public final DevicePrompt getDevicePrompt() {
        return this._device.getValue();
    }

    public final void showDevice(DevicePrompt prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        this._device.setValue(prompt);
    }

    public final StateFlow<AccountOutcome> getOutcome() {
        return this.outcome;
    }

    public final void finishAccount(AccountOutcome o) {
        Intrinsics.checkNotNullParameter(o, "o");
        this._outcome.setValue(o);
    }

    public final void consumeOutcome(AccountOutcome o) {
        Intrinsics.checkNotNullParameter(o, "o");
        this._outcome.compareAndSet(o, null);
    }

    public static /* synthetic */ boolean start$default(ChatGptSignIns chatGptSignIns, SignInTarget signInTarget, String str, String str2, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            signInTarget = SignInTarget.ChatGpt;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return chatGptSignIns.start(signInTarget, str, str2, function2);
    }

    public final boolean start(SignInTarget target, String noticeTitle, String noticeBody, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(block, "block");
        synchronized (this) {
            if (this._running.getValue().booleanValue()) {
                return false;
            }
            this.target = target;
            this.noticeTitle = noticeTitle;
            this.noticeBody = noticeBody;
            this._device.setValue(null);
            this._outcome.setValue(null);
            this._running.setValue(true);
            Function0<Unit> function0 = this.keepAlive;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(function0.invoke());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                this.log.invoke("sign-in keep-alive could not start", thM9752exceptionOrNullimpl);
            }
            final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ChatGptSignIns$start$1$j$1(block, this, null), 3, null);
            this.job = jobLaunch$default;
            jobLaunch$default.invokeOnCompletion(new Function1() { // from class: com.wangzan101.mika.settings.ChatGptSignIns$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatGptSignIns.start$lambda$5$lambda$4(this.f$0, jobLaunch$default, (Throwable) obj);
                }
            });
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$5$lambda$4(ChatGptSignIns chatGptSignIns, Job job, Throwable th) {
        synchronized (chatGptSignIns) {
            if (chatGptSignIns.job == job) {
                chatGptSignIns.job = null;
                chatGptSignIns._running.setValue(false);
                chatGptSignIns.target = SignInTarget.None;
                chatGptSignIns._device.setValue(null);
                chatGptSignIns.noticeTitle = null;
                chatGptSignIns.noticeBody = null;
            }
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final void cancel() {
        Job job;
        synchronized (this) {
            job = this.job;
        }
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final void recordFailure(SignInException e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Diagnostics diagnostics = Diagnostics.INSTANCE;
        String message = e.getMessage();
        if (message == null) {
            message = "";
        }
        this.lastFailure = new ChatGptSignInFailureRecord(this.now.invoke().longValue(), e.getReason().name(), e.getCode(), StringsKt.take(diagnostics.sanitize(message), 160));
    }

    public final void recordAccountFailure(String provider, String reason, String code) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.lastAccountFailure = new ChatGptSignInFailureRecord(this.now.invoke().longValue(), provider, code, StringsKt.take(Diagnostics.INSTANCE.sanitize(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{reason, code}), ": ", null, null, 0, null, null, 62, null)), 160));
    }

    /* JADX INFO: compiled from: ChatGptSignIns.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/settings/ChatGptSignIns$Companion;", "", "<init>", "()V", "MAX_DETAIL", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
