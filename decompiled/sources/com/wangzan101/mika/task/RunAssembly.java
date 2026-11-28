package com.wangzan101.mika.task;

import android.os.IBinder;
import com.wangzan101.mika.cap.phone.shell.ShellBinding;
import com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin;
import com.wangzan101.mika.cap.web.WebStack;
import com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen;
import com.wangzan101.mika.core.device.access.AppAccessDenied;
import com.wangzan101.mika.core.model.usage.DeepSeekRunCost;
import com.wangzan101.mika.core.model.usage.RunUsageTally;
import com.wangzan101.mika.core.run.ResourceScope;
import com.wangzan101.mika.core.screen.uistate.AfterTaskMarks;
import com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.record.DetailedTraces;
import com.wangzan101.mika.record.RunHandle;
import com.wangzan101.mika.record.RunStore;
import com.wangzan101.mika.settings.ApprovalControl;
import com.wangzan101.mika.settings.RunApproval;
import com.wangzan101.mika.settings.SkinSpec;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RunAssembly.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u007f\u001a\u00020\u0007H\u0086@¢\u0006\u0003\u0010\u0080\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001c\u0010\u0011R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00103\u001a\u0004\u0018\u000104X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u00109\u001a\u0004\u0018\u00010:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010?\u001a\u0004\u0018\u00010@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010E\u001a\u0004\u0018\u00010FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001c\u0010K\u001a\u0004\u0018\u00010LX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u001c\u0010Q\u001a\u0004\u0018\u00010RX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001c\u0010W\u001a\u0004\u0018\u00010XX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u001c\u0010]\u001a\u0004\u0018\u00010^X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010c\u001a\n\u0018\u00010dj\u0004\u0018\u0001`eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010j\u001a\n\u0018\u00010dj\u0004\u0018\u0001`eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010g\"\u0004\bl\u0010iR\u001c\u0010m\u001a\u0004\u0018\u00010nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u001c\u0010s\u001a\u0004\u0018\u00010tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u001c\u0010y\u001a\u0004\u0018\u00010zX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~¨\u0006\u0081\u0001"}, d2 = {"Lcom/wangzan101/mika/task/RunAssembly;", "", "traces", "Lcom/wangzan101/mika/record/DetailedTraces;", "tokenBudget", "", "showCost", "", "approvalControl", "Lcom/wangzan101/mika/settings/ApprovalControl;", "side", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/wangzan101/mika/record/DetailedTraces;Ljava/lang/Long;ZLcom/wangzan101/mika/settings/ApprovalControl;Lkotlinx/coroutines/CoroutineScope;)V", "getTraces", "()Lcom/wangzan101/mika/record/DetailedTraces;", "getTokenBudget", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getApprovalControl", "()Lcom/wangzan101/mika/settings/ApprovalControl;", "getSide", "()Lkotlinx/coroutines/CoroutineScope;", "resources", "Lcom/wangzan101/mika/core/run/ResourceScope;", "getResources", "()Lcom/wangzan101/mika/core/run/ResourceScope;", "traceTicket", "getTraceTicket", "tally", "Lcom/wangzan101/mika/core/model/usage/RunUsageTally;", "getTally", "()Lcom/wangzan101/mika/core/model/usage/RunUsageTally;", "connection", "Lcom/wangzan101/mika/cap/phone/shell/ShellBinding;", "getConnection", "()Lcom/wangzan101/mika/cap/phone/shell/ShellBinding;", "setConnection", "(Lcom/wangzan101/mika/cap/phone/shell/ShellBinding;)V", "smsLogin", "Lcom/wangzan101/mika/cap/phone/sms/AndroidSmsLogin;", "getSmsLogin", "()Lcom/wangzan101/mika/cap/phone/sms/AndroidSmsLogin;", "setSmsLogin", "(Lcom/wangzan101/mika/cap/phone/sms/AndroidSmsLogin;)V", "watcher", "Lcom/wangzan101/mika/task/DeviceStateWatcher;", "getWatcher", "()Lcom/wangzan101/mika/task/DeviceStateWatcher;", "setWatcher", "(Lcom/wangzan101/mika/task/DeviceStateWatcher;)V", "mute", "Lcom/wangzan101/mika/task/AudioMute;", "getMute", "()Lcom/wangzan101/mika/task/AudioMute;", "setMute", "(Lcom/wangzan101/mika/task/AudioMute;)V", "afterTask", "Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;", "getAfterTask", "()Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;", "setAfterTask", "(Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;)V", "shellDeath", "Landroid/os/IBinder$DeathRecipient;", "getShellDeath", "()Landroid/os/IBinder$DeathRecipient;", "setShellDeath", "(Landroid/os/IBinder$DeathRecipient;)V", "shellBinder", "Landroid/os/IBinder;", "getShellBinder", "()Landroid/os/IBinder;", "setShellBinder", "(Landroid/os/IBinder;)V", "record", "Lcom/wangzan101/mika/record/RunHandle;", "getRecord", "()Lcom/wangzan101/mika/record/RunHandle;", "setRecord", "(Lcom/wangzan101/mika/record/RunHandle;)V", "runStore", "Lcom/wangzan101/mika/record/RunStore;", "getRunStore", "()Lcom/wangzan101/mika/record/RunStore;", "setRunStore", "(Lcom/wangzan101/mika/record/RunStore;)V", "webStack", "Lcom/wangzan101/mika/cap/web/WebStack;", "getWebStack", "()Lcom/wangzan101/mika/cap/web/WebStack;", "setWebStack", "(Lcom/wangzan101/mika/cap/web/WebStack;)V", "dispatcher", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "getDispatcher", "()Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "setDispatcher", "(Lcom/wangzan101/mika/core/tool/ToolDispatcher;)V", "mcpEvents", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "getMcpEvents", "()Ljava/lang/AutoCloseable;", "setMcpEvents", "(Ljava/lang/AutoCloseable;)V", "liveFeed", "getLiveFeed", "setLiveFeed", "approval", "Lcom/wangzan101/mika/settings/RunApproval;", "getApproval", "()Lcom/wangzan101/mika/settings/RunApproval;", "setApproval", "(Lcom/wangzan101/mika/settings/RunApproval;)V", "accessGuard", "Lcom/wangzan101/mika/core/screen/uistate/AppAccessScreenPort;", "getAccessGuard", "()Lcom/wangzan101/mika/core/screen/uistate/AppAccessScreenPort;", "setAccessGuard", "(Lcom/wangzan101/mika/core/screen/uistate/AppAccessScreenPort;)V", "smsPrivacy", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsPrivateScreen;", "getSmsPrivacy", "()Lcom/wangzan101/mika/core/cap/phone/sms/SmsPrivateScreen;", "setSmsPrivacy", "(Lcom/wangzan101/mika/core/cap/phone/sms/SmsPrivateScreen;)V", "previewAllowed", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunAssembly {
    public static final int $stable = 8;
    private AppAccessScreenPort accessGuard;
    private AfterTaskMarks afterTask;
    private RunApproval approval;
    private final ApprovalControl approvalControl;
    private ShellBinding connection;
    private ToolDispatcher dispatcher;
    private AutoCloseable liveFeed;
    private AutoCloseable mcpEvents;
    private AudioMute mute;
    private RunHandle record;
    private final ResourceScope resources;
    private RunStore runStore;
    private IBinder shellBinder;
    private IBinder.DeathRecipient shellDeath;
    private final CoroutineScope side;
    private AndroidSmsLogin smsLogin;
    private SmsPrivateScreen smsPrivacy;
    private final RunUsageTally tally;
    private final Long tokenBudget;
    private final Long traceTicket;
    private final DetailedTraces traces;
    private DeviceStateWatcher watcher;
    private WebStack webStack;

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunAssembly$previewAllowed$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunAssembly.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunAssembly", f = "RunAssembly.kt", i = {}, l = {SkinSpec.DEFAULT_SCRIM}, m = "previewAllowed", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunAssembly.this.previewAllowed(this);
        }
    }

    public RunAssembly(DetailedTraces traces, Long l, boolean z, ApprovalControl approvalControl, CoroutineScope side) {
        Intrinsics.checkNotNullParameter(traces, "traces");
        Intrinsics.checkNotNullParameter(approvalControl, "approvalControl");
        Intrinsics.checkNotNullParameter(side, "side");
        this.traces = traces;
        this.tokenBudget = l;
        this.approvalControl = approvalControl;
        this.side = side;
        this.resources = new ResourceScope();
        this.traceTicket = traces.ticket();
        this.tally = new RunUsageTally(l, z ? new DeepSeekRunCost() : null);
    }

    public final DetailedTraces getTraces() {
        return this.traces;
    }

    public final Long getTokenBudget() {
        return this.tokenBudget;
    }

    public final ApprovalControl getApprovalControl() {
        return this.approvalControl;
    }

    public final CoroutineScope getSide() {
        return this.side;
    }

    public final ResourceScope getResources() {
        return this.resources;
    }

    public final Long getTraceTicket() {
        return this.traceTicket;
    }

    public final RunUsageTally getTally() {
        return this.tally;
    }

    public final ShellBinding getConnection() {
        return this.connection;
    }

    public final void setConnection(ShellBinding shellBinding) {
        this.connection = shellBinding;
    }

    public final AndroidSmsLogin getSmsLogin() {
        return this.smsLogin;
    }

    public final void setSmsLogin(AndroidSmsLogin androidSmsLogin) {
        this.smsLogin = androidSmsLogin;
    }

    public final DeviceStateWatcher getWatcher() {
        return this.watcher;
    }

    public final void setWatcher(DeviceStateWatcher deviceStateWatcher) {
        this.watcher = deviceStateWatcher;
    }

    public final AudioMute getMute() {
        return this.mute;
    }

    public final void setMute(AudioMute audioMute) {
        this.mute = audioMute;
    }

    public final AfterTaskMarks getAfterTask() {
        return this.afterTask;
    }

    public final void setAfterTask(AfterTaskMarks afterTaskMarks) {
        this.afterTask = afterTaskMarks;
    }

    public final IBinder.DeathRecipient getShellDeath() {
        return this.shellDeath;
    }

    public final void setShellDeath(IBinder.DeathRecipient deathRecipient) {
        this.shellDeath = deathRecipient;
    }

    public final IBinder getShellBinder() {
        return this.shellBinder;
    }

    public final void setShellBinder(IBinder iBinder) {
        this.shellBinder = iBinder;
    }

    public final RunHandle getRecord() {
        return this.record;
    }

    public final void setRecord(RunHandle runHandle) {
        this.record = runHandle;
    }

    public final RunStore getRunStore() {
        return this.runStore;
    }

    public final void setRunStore(RunStore runStore) {
        this.runStore = runStore;
    }

    public final WebStack getWebStack() {
        return this.webStack;
    }

    public final void setWebStack(WebStack webStack) {
        this.webStack = webStack;
    }

    public final ToolDispatcher getDispatcher() {
        return this.dispatcher;
    }

    public final void setDispatcher(ToolDispatcher toolDispatcher) {
        this.dispatcher = toolDispatcher;
    }

    public final AutoCloseable getMcpEvents() {
        return this.mcpEvents;
    }

    public final void setMcpEvents(AutoCloseable autoCloseable) {
        this.mcpEvents = autoCloseable;
    }

    public final AutoCloseable getLiveFeed() {
        return this.liveFeed;
    }

    public final void setLiveFeed(AutoCloseable autoCloseable) {
        this.liveFeed = autoCloseable;
    }

    public final RunApproval getApproval() {
        return this.approval;
    }

    public final void setApproval(RunApproval runApproval) {
        this.approval = runApproval;
    }

    public final AppAccessScreenPort getAccessGuard() {
        return this.accessGuard;
    }

    public final void setAccessGuard(AppAccessScreenPort appAccessScreenPort) {
        this.accessGuard = appAccessScreenPort;
    }

    public final SmsPrivateScreen getSmsPrivacy() {
        return this.smsPrivacy;
    }

    public final void setSmsPrivacy(SmsPrivateScreen smsPrivateScreen) {
        this.smsPrivacy = smsPrivateScreen;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object previewAllowed(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        AppAccessScreenPort appAccessScreenPort;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        boolean z = false;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SmsPrivateScreen smsPrivateScreen = this.smsPrivacy;
                if ((smsPrivateScreen == null || !smsPrivateScreen.getImagesPrivate()) && (appAccessScreenPort = this.accessGuard) != null) {
                    anonymousClass1.label = 1;
                    if (appAccessScreenPort.checkAppAccess(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxBoolean(false);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            z = true;
        } catch (AppAccessDenied unused) {
        } catch (CancellationException e) {
            throw e;
        }
        return Boxing.boxBoolean(z);
    }
}
