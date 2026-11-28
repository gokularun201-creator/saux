package com.wangzan101.mika.calls;

import android.media.AudioManager;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.os.SystemClock;
import android.telecom.Call;
import android.telecom.PhoneAccountHandle;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.agent.DeskTurn;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.shell.IMikaShell;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonObject;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: CallMediaOps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0080@¢\u0006\u0002\u0010\u0003\u001a>\u0010\u0004\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\u0001H\u0080@¢\u0006\u0002\u0010\u000e\u001a*\u0010\u000f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0080@¢\u0006\u0002\u0010\u0012\u001a*\u0010\u0013\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0000\u001a*\u0010\u001a\u001a\u00020\u001b*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\tH\u0080@¢\u0006\u0002\u0010\u001e\u001a\u001c\u0010\u001f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001dH\u0000\u001a\u001c\u0010 \u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001dH\u0000\u001a\u0013\u0010!\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000¢\u0006\u0002\u0010\"\u001a \u0010#\u001a\u00020\u0001*\u00020\u00022\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010%H\u0080@¢\u0006\u0002\u0010&\u001a\u001c\u0010'\u001a\u0004\u0018\u00010\u0018*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0080@¢\u0006\u0002\u0010(\u001a\u001a\u0010)\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0080@¢\u0006\u0002\u0010(\u001a\u001a\u0010*\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0080@¢\u0006\u0002\u0010(\u001a\u001a\u0010+\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0080@¢\u0006\u0002\u0010(\u001a\u001c\u0010,\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010-\u001a\u00020.H\u0000\u001a\u001c\u0010/\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u0014\u00100\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¨\u00061"}, d2 = {"probeAudio", "", "Lcom/wangzan101/mika/calls/CallRuntime;", "(Lcom/wangzan101/mika/calls/CallRuntime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runAudio", "", "w", "Lcom/wangzan101/mika/calls/CallRuntime$Work;", "helper", "Lcom/wangzan101/mika/shell/IMikaShell;", "session", "Lcom/wangzan101/mika/calls/CallRealtimeSession;", "pushOwnerTask", "canCue", "(Lcom/wangzan101/mika/calls/CallRuntime;Lcom/wangzan101/mika/calls/CallRuntime$Work;Lcom/wangzan101/mika/shell/IMikaShell;Lcom/wangzan101/mika/calls/CallRealtimeSession;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitFarewellPlayback", "fence", "Lcom/wangzan101/mika/calls/CallFarewellFence;", "(Lcom/wangzan101/mika/calls/CallRuntime;Lcom/wangzan101/mika/shell/IMikaShell;Lcom/wangzan101/mika/calls/CallRuntime$Work;Lcom/wangzan101/mika/calls/CallFarewellFence;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "appendTranscript", "lines", "", "Lcom/wangzan101/mika/calls/CallTranscriptLine;", InterfacesKt.DESCRIBED_ROLE, "", "text", "acquireTelecomMute", "Lcom/wangzan101/mika/calls/TelecomMuteLease;", "target", "Lcom/wangzan101/mika/calls/CallRuntime$Tracked;", "(Lcom/wangzan101/mika/calls/CallRuntime;Lcom/wangzan101/mika/calls/CallRuntime$Work;Lcom/wangzan101/mika/calls/CallRuntime$Tracked;Lcom/wangzan101/mika/shell/IMikaShell;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sameActiveMuteTarget", "sameMuteTarget", "microphoneMuted", "(Lcom/wangzan101/mika/calls/CallRuntime;)Ljava/lang/Boolean;", "awaitMute", "ready", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/calls/CallRuntime;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shellAudioFailure", "(Lcom/wangzan101/mika/calls/CallRuntime;Lcom/wangzan101/mika/calls/CallRuntime$Work;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreAudio", "restoreTelecomMute", "restoreShellAudio", "debugMediaException", "error", "", "validateSessionTarget", "validateTarget", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallMediaOpsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$acquireTelecomMute$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallMediaOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt", f = "CallMediaOps.kt", i = {0, 0, 0, 0, 1}, l = {277, 298}, m = "acquireTelecomMute", n = {"$this$acquireTelecomMute", "w", "target", NotificationCompat.CATEGORY_SERVICE, "lease"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallMediaOpsKt.acquireTelecomMute(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$awaitFarewellPlayback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallMediaOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt", f = "CallMediaOps.kt", i = {}, l = {259}, m = "awaitFarewellPlayback", n = {}, s = {})
    static final class C08381 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C08381(Continuation<? super C08381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallMediaOpsKt.awaitFarewellPlayback(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$awaitMute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallMediaOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt", f = "CallMediaOps.kt", i = {}, l = {317}, m = "awaitMute", n = {}, s = {})
    static final class C08391 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C08391(Continuation<? super C08391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallMediaOpsKt.awaitMute(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$probeAudio$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallMediaOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt", f = "CallMediaOps.kt", i = {0, 0, 0, 0}, l = {31}, m = "probeAudio", n = {"$this$probeAudio", "helper", "mode", "epoch"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class C08411 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C08411(Continuation<? super C08411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallMediaOpsKt.probeAudio(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$restoreAudio$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallMediaOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt", f = "CallMediaOps.kt", i = {0, 0, 1}, l = {330, 331}, m = "restoreAudio", n = {"$this$restoreAudio", "w", "shellRestored"}, s = {"L$0", "L$1", "Z$0"})
    static final class C08421 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C08421(Continuation<? super C08421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallMediaOpsKt.restoreAudio(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$restoreTelecomMute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallMediaOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt", f = "CallMediaOps.kt", i = {0}, l = {TarConstants.XSTAR_PREFIX_OFFSET}, m = "restoreTelecomMute", n = {"w"}, s = {"L$0"})
    static final class C08441 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08441(Continuation<? super C08441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallMediaOpsKt.restoreTelecomMute(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallMediaOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt", f = "CallMediaOps.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4}, l = {59, 67, 122, 232, 241}, m = "runAudio", n = {"$this$runAudio", "w", "helper", "session", "greeting", "notification", "target", "pushOwnerTask", "canCue", "$this$runAudio", "w", "helper", "session", "greeting", "notification", "target", "mute", "pushOwnerTask", "canCue", "$this$runAudio", "w", "target", DeskTurn.STATUS, "$this$runAudio", "w", "target", "ending", "$this$runAudio", "w", "target", "ending", "ended"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C08451 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C08451(Continuation<? super C08451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallMediaOpsKt.runAudio(null, null, null, null, false, false, this);
        }
    }

    public static final void debugMediaException(CallRuntime callRuntime, CallRuntime.Work w, Throwable error) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(w, "w");
        Intrinsics.checkNotNullParameter(error, "error");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object probeAudio(CallRuntime callRuntime, Continuation<? super Boolean> continuation) {
        C08411 c08411;
        IMikaShell shell;
        int probeEpoch;
        CallAudioMode callAudioMode;
        String str;
        String string;
        String strTake;
        if (continuation instanceof C08411) {
            c08411 = (C08411) continuation;
            if ((c08411.label & Integer.MIN_VALUE) != 0) {
                c08411.label -= Integer.MIN_VALUE;
            } else {
                c08411 = new C08411(continuation);
            }
        } else {
            c08411 = new C08411(continuation);
        }
        Object obj = c08411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08411.label;
        boolean z = false;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            shell = callRuntime.getShell();
            if (shell == null) {
                return Boxing.boxBoolean(false);
            }
            CallAudioMode audioMode = callRuntime.getSettings().getState().getValue().getAudioMode();
            callRuntime.setProbeEpoch$app_release(callRuntime.getProbeEpoch() + 1);
            probeEpoch = callRuntime.getProbeEpoch();
            CoroutineDispatcher io2 = Dispatchers.getIO();
            CallMediaOpsKt$probeAudio$probe$1 callMediaOpsKt$probeAudio$probe$1 = new CallMediaOpsKt$probeAudio$probe$1(shell, callRuntime, audioMode, null);
            c08411.L$0 = callRuntime;
            c08411.L$1 = shell;
            c08411.L$2 = audioMode;
            c08411.I$0 = probeEpoch;
            c08411.label = 1;
            Object objWithContext = BuildersKt.withContext(io2, callMediaOpsKt$probeAudio$probe$1, c08411);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            callAudioMode = audioMode;
            obj = objWithContext;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c08411.I$0;
            callAudioMode = (CallAudioMode) c08411.L$2;
            shell = (IMikaShell) c08411.L$1;
            CallRuntime callRuntime2 = (CallRuntime) c08411.L$0;
            ResultKt.throwOnFailure(obj);
            probeEpoch = i2;
            callRuntime = callRuntime2;
        }
        Bundle bundle = (Bundle) obj;
        if (shell != callRuntime.getShell() || callAudioMode != callRuntime.getSettings().getState().getValue().getAudioMode()) {
            return Boxing.boxBoolean(false);
        }
        if (bundle != null && bundle.getBoolean("ready")) {
            z = true;
        }
        if (probeEpoch == callRuntime.getProbeEpoch()) {
            callRuntime.setAudioReady$app_release(z);
            if (z) {
                str = "音频路径具备运行条件，仍需双向实机验证";
            } else if (bundle == null || (string = bundle.getString(HelperHandoff.KEY_REASON)) == null || (strTake = StringsKt.take(string, 160)) == null) {
                str = "内置助手无法检测电话音频";
            } else {
                String str2 = StringsKt.isBlank(strTake) ? null : strTake;
                if (str2 == null) {
                    str = "内置助手无法检测电话音频";
                } else {
                    str = str2;
                }
            }
            callRuntime.setAudioDetail$app_release(str);
            CallStateOpsKt.publish(callRuntime);
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:124:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:153:0x0458  */
    /* JADX WARN: Code duplicated, block: B:155:0x0460  */
    /* JADX WARN: Code duplicated, block: B:156:0x0463  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [com.wangzan101.mika.calls.CallRuntime$Work, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.wangzan101.mika.calls.CallRuntime$Work] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.wangzan101.mika.calls.CallRuntime$Work, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.wangzan101.mika.calls.PhoneDesk] */
    /* JADX WARN: Type inference failed for: r1v16, types: [com.wangzan101.mika.calls.PhoneDesk] */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r32v0, types: [com.wangzan101.mika.calls.CallRuntime$Work] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26, types: [com.wangzan101.mika.calls.CallRuntime$Work, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r47v1, types: [com.wangzan101.mika.calls.CallRuntime$Work] */
    /* JADX WARN: Type inference failed for: r8v10, types: [com.wangzan101.mika.calls.CallRuntime$Work, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v11, types: [com.wangzan101.mika.calls.CallRuntime$Work] */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [com.wangzan101.mika.calls.CallRuntime$Work, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:140:0x041f -> B:141:0x0426). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x043f -> B:149:0x0444). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:151:0x0453 -> B:152:0x0455). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object runAudio(com.wangzan101.mika.calls.CallRuntime r44, com.wangzan101.mika.calls.CallRuntime.Work r45, com.wangzan101.mika.shell.IMikaShell r46, com.wangzan101.mika.calls.CallRealtimeSession r47, boolean r48, boolean r49, kotlin.coroutines.Continuation<? super kotlin.Unit> r50) {
        /*
            Method dump skipped, instruction units count: 1178
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.CallMediaOpsKt.runAudio(com.wangzan101.mika.calls.CallRuntime, com.wangzan101.mika.calls.CallRuntime$Work, com.wangzan101.mika.shell.IMikaShell, com.wangzan101.mika.calls.CallRealtimeSession, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object runAudio$default(CallRuntime callRuntime, CallRuntime.Work work, IMikaShell iMikaShell, CallRealtimeSession callRealtimeSession, boolean z, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = true;
        }
        return runAudio(callRuntime, work, iMikaShell, callRealtimeSession, z3, z2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    public static final boolean runAudio$lambda$1(CallRuntime callRuntime, CallRuntime.Work work, CallRuntime.Tracked tracked, IMikaShell iMikaShell, PhoneAccountHandle phoneAccountHandle, TelecomMuteLease telecomMuteLease) {
        if (sameActiveMuteTarget(callRuntime, work, tracked) && !tracked.getSuppressed() && callRuntime.getShell() == iMikaShell) {
            Call.Details details = tracked.getCall().getDetails();
            if (Intrinsics.areEqual(details != null ? details.getAccountHandle() : null, phoneAccountHandle)) {
                if (work.getDirection() != CallDirection.OUTGOING) {
                    if (!callRuntime.getSettings().getState().getValue().getEnabled() && work.getConfig().getAudioMode() == callRuntime.getSettings().getState().getValue().getAudioMode() && telecomMuteLease.isConfirmed(tracked.getService().getTelecomMuted$app_release(), microphoneMuted(callRuntime))) {
                        return true;
                    }
                } else if (phoneAccountHandle != null) {
                    CallRuntime.CarrierSim sim = work.getSim();
                    if (Intrinsics.areEqual(phoneAccountHandle, sim != null ? sim.getHandle() : null)) {
                        if (!callRuntime.getSettings().getState().getValue().getEnabled()) {
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean runAudio$lambda$5(CallRealtimeSession callRealtimeSession, String text, Function1 ended) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(ended, "ended");
        return callRealtimeSession.sendCue(text, ended);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runAudio$lambda$7(CallRuntime callRuntime, CallRuntime.Work work, String reply) {
        Intrinsics.checkNotNullParameter(reply, "reply");
        BuildersKt__Builders_commonKt.launch$default(callRuntime.getScope(), null, null, new CallMediaOpsKt$runAudio$desk$4$1(callRuntime, work, reply, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean runAudio$lambda$6(CallRealtimeSession callRealtimeSession, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return callRealtimeSession.sendContext(text);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallMediaOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2", f = "CallMediaOps.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
    static final class C08462 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CallPcmBridge $channel;
        final /* synthetic */ PhoneDesk $desk;
        final /* synthetic */ String $greeting;
        final /* synthetic */ IMikaShell $helper;
        final /* synthetic */ TelecomMuteLease $mute;
        final /* synthetic */ String $notification;
        final /* synthetic */ boolean $pushOwnerTask;
        final /* synthetic */ Long $remaining;
        final /* synthetic */ CallRealtimeSession $session;
        final /* synthetic */ CallRuntime.Tracked $target;
        final /* synthetic */ CallRuntime $this_runAudio;
        final /* synthetic */ CallRuntime.Work $w;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08462(boolean z, Long l, CallRuntime.Work work, PhoneDesk phoneDesk, CallPcmBridge callPcmBridge, CallRealtimeSession callRealtimeSession, String str, CallRuntime callRuntime, CallRuntime.Tracked tracked, String str2, IMikaShell iMikaShell, TelecomMuteLease telecomMuteLease, Continuation<? super C08462> continuation) {
            super(2, continuation);
            this.$pushOwnerTask = z;
            this.$remaining = l;
            this.$w = work;
            this.$desk = phoneDesk;
            this.$channel = callPcmBridge;
            this.$session = callRealtimeSession;
            this.$greeting = str;
            this.$this_runAudio = callRuntime;
            this.$target = tracked;
            this.$notification = str2;
            this.$helper = iMikaShell;
            this.$mute = telecomMuteLease;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08462(this.$pushOwnerTask, this.$remaining, this.$w, this.$desk, this.$channel, this.$session, this.$greeting, this.$this_runAudio, this.$target, this.$notification, this.$helper, this.$mute, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08462) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: CallMediaOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1", f = "CallMediaOps.kt", i = {0, 0, 0}, l = {173}, m = "invokeSuspend", n = {"ownerTaskPush", "closingJob", "watchdog"}, s = {"L$0", "L$1", "L$2"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CallPcmBridge $channel;
            final /* synthetic */ PhoneDesk $desk;
            final /* synthetic */ String $greeting;
            final /* synthetic */ IMikaShell $helper;
            final /* synthetic */ TelecomMuteLease $mute;
            final /* synthetic */ String $notification;
            final /* synthetic */ boolean $pushOwnerTask;
            final /* synthetic */ Long $remaining;
            final /* synthetic */ CallRealtimeSession $session;
            final /* synthetic */ CallRuntime.Tracked $target;
            final /* synthetic */ CallRuntime $this_runAudio;
            final /* synthetic */ CallRuntime.Work $w;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(boolean z, Long l, CallRuntime.Work work, PhoneDesk phoneDesk, CallPcmBridge callPcmBridge, CallRealtimeSession callRealtimeSession, String str, CallRuntime callRuntime, CallRuntime.Tracked tracked, String str2, IMikaShell iMikaShell, TelecomMuteLease telecomMuteLease, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$pushOwnerTask = z;
                this.$remaining = l;
                this.$w = work;
                this.$desk = phoneDesk;
                this.$channel = callPcmBridge;
                this.$session = callRealtimeSession;
                this.$greeting = str;
                this.$this_runAudio = callRuntime;
                this.$target = tracked;
                this.$notification = str2;
                this.$helper = iMikaShell;
                this.$mute = telecomMuteLease;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$pushOwnerTask, this.$remaining, this.$w, this.$desk, this.$channel, this.$session, this.$greeting, this.$this_runAudio, this.$target, this.$notification, this.$helper, this.$mute, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:27:0x0159  */
            /* JADX WARN: Code duplicated, block: B:29:0x015e  */
            /* JADX WARN: Code duplicated, block: B:36:0x016f  */
            /* JADX WARN: Code duplicated, block: B:38:0x0174  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Job jobLaunch$default;
                Job job;
                Job job2;
                Job job3;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                int i2 = 1;
                CancellationException cancellationException = null;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    job3 = (Job) this.L$2;
                    job2 = (Job) this.L$1;
                    job = (Job) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Job.DefaultImpls.cancel$default(job3, cancellationException, i2, (Object) cancellationException);
                        if (job2 != null) {
                            Job.DefaultImpls.cancel$default(job2, cancellationException, i2, (Object) cancellationException);
                        }
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, cancellationException, i2, (Object) cancellationException);
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        Job.DefaultImpls.cancel$default(job3, cancellationException, i2, (Object) cancellationException);
                        if (job2 != null) {
                            Job.DefaultImpls.cancel$default(job2, cancellationException, i2, (Object) cancellationException);
                        }
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, cancellationException, i2, (Object) cancellationException);
                        }
                        throw th;
                    }
                }
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Job jobLaunch$default2 = this.$pushOwnerTask ? BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallMediaOpsKt$runAudio$2$1$ownerTaskPush$1(this.$desk, null), 3, null) : null;
                Long lClosingDelayMs = CallPolicy.INSTANCE.closingDelayMs(this.$remaining);
                if (lClosingDelayMs != null) {
                    jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallMediaOpsKt$runAudio$2$1$closingJob$1$1(lClosingDelayMs.longValue(), this.$this_runAudio, this.$w, this.$target, this.$session, null), 3, null);
                } else {
                    jobLaunch$default = null;
                }
                Job jobLaunch$default3 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallMediaOpsKt$runAudio$2$1$watchdog$1(this.$w, this.$this_runAudio, this.$greeting, this.$notification, this.$helper, null), 3, null);
                try {
                    CallMediaCounters mediaCounters = this.$w.getMediaCounters();
                    C01351 c01351 = new C01351(this.$desk);
                    CallPcmBridge callPcmBridge = this.$channel;
                    CallRealtimeSession callRealtimeSession = this.$session;
                    String str = this.$greeting;
                    final CallRuntime callRuntime = this.$this_runAudio;
                    final CallRuntime.Work work = this.$w;
                    Function2<? super String, ? super String, Unit> function2 = new Function2() { // from class: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return CallMediaOpsKt.C08462.AnonymousClass1.invokeSuspend$lambda$1(callRuntime, work, (String) obj2, (String) obj3);
                        }
                    };
                    final CallRuntime callRuntime2 = this.$this_runAudio;
                    final CallRuntime.Work work2 = this.$w;
                    final CallRuntime.Tracked tracked = this.$target;
                    Function2<? super String, ? super String, Unit> function3 = new Function2() { // from class: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return CallMediaOpsKt.C08462.AnonymousClass1.invokeSuspend$lambda$2(callRuntime2, work2, tracked, (String) obj2, (String) obj3);
                        }
                    };
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$helper, this.$w, null);
                    AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$this_runAudio, this.$w, this.$target, this.$helper, null);
                    final CallRuntime.Tracked tracked2 = this.$target;
                    final CallRuntime.Work work3 = this.$w;
                    final CallRuntime callRuntime3 = this.$this_runAudio;
                    final IMikaShell iMikaShell = this.$helper;
                    final TelecomMuteLease telecomMuteLease = this.$mute;
                    Function0<Boolean> function0 = new Function0() { // from class: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(CallMediaOpsKt.C08462.AnonymousClass1.invokeSuspend$lambda$4(tracked2, work3, callRuntime3, iMikaShell, telecomMuteLease, coroutineScope));
                        }
                    };
                    AnonymousClass7 anonymousClass7 = new AnonymousClass7(this.$this_runAudio, this.$target, this.$w, null);
                    final CallRuntime callRuntime4 = this.$this_runAudio;
                    final CallRuntime.Work work4 = this.$w;
                    this.L$0 = jobLaunch$default2;
                    this.L$1 = jobLaunch$default;
                    this.L$2 = jobLaunch$default3;
                    this.label = 1;
                    if (callPcmBridge.run(callRealtimeSession, str, mediaCounters, function2, function3, anonymousClass4, anonymousClass5, function0, anonymousClass7, new Function1() { // from class: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return CallMediaOpsKt.C08462.AnonymousClass1.invokeSuspend$lambda$5(callRuntime4, work4, (CallVoiceStage) obj2);
                        }
                    }, c01351, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    job = jobLaunch$default2;
                    job2 = jobLaunch$default;
                    job3 = jobLaunch$default3;
                    i2 = 1;
                    cancellationException = null;
                    Job.DefaultImpls.cancel$default(job3, cancellationException, i2, (Object) cancellationException);
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, cancellationException, i2, (Object) cancellationException);
                    }
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, cancellationException, i2, (Object) cancellationException);
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    job = jobLaunch$default2;
                    job2 = jobLaunch$default;
                    job3 = jobLaunch$default3;
                    i2 = 1;
                    cancellationException = null;
                    Job.DefaultImpls.cancel$default(job3, cancellationException, i2, (Object) cancellationException);
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, cancellationException, i2, (Object) cancellationException);
                    }
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, cancellationException, i2, (Object) cancellationException);
                    }
                    throw th;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$1(CallRuntime callRuntime, CallRuntime.Work work, String str, String str2) {
                CallMediaOpsKt.appendTranscript(callRuntime, work.getTranscript(), str, str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$5(CallRuntime callRuntime, CallRuntime.Work work, CallVoiceStage callVoiceStage) {
                if (callRuntime.getWork() == work && work.getVoiceStage() != callVoiceStage) {
                    work.setVoiceStage(callVoiceStage);
                    CallStateOpsKt.publish(callRuntime);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$7, reason: invalid class name */
            /* JADX INFO: compiled from: CallMediaOps.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallDtmfResult;", "digits", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$7", f = "CallMediaOps.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass7 extends SuspendLambda implements Function2<String, Continuation<? super CallDtmfResult>, Object> {
                final /* synthetic */ CallRuntime.Tracked $target;
                final /* synthetic */ CallRuntime $this_runAudio;
                final /* synthetic */ CallRuntime.Work $w;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass7(CallRuntime callRuntime, CallRuntime.Tracked tracked, CallRuntime.Work work, Continuation<? super AnonymousClass7> continuation) {
                    super(2, continuation);
                    this.$this_runAudio = callRuntime;
                    this.$target = tracked;
                    this.$w = work;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass7 anonymousClass7 = new AnonymousClass7(this.$this_runAudio, this.$target, this.$w, continuation);
                    anonymousClass7.L$0 = obj;
                    return anonymousClass7;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(String str, Continuation<? super CallDtmfResult> continuation) {
                    return ((AnonymousClass7) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$7$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: CallMediaOps.kt */
                @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallDtmfResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$7$1", f = "CallMediaOps.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
                static final class C01371 extends SuspendLambda implements Function1<Continuation<? super CallDtmfResult>, Object> {
                    final /* synthetic */ String $digits;
                    final /* synthetic */ CallRuntime.Tracked $target;
                    final /* synthetic */ CallRuntime $this_runAudio;
                    final /* synthetic */ CallRuntime.Work $w;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C01371(CallRuntime callRuntime, CallRuntime.Tracked tracked, String str, CallRuntime.Work work, Continuation<? super C01371> continuation) {
                        super(1, continuation);
                        this.$this_runAudio = callRuntime;
                        this.$target = tracked;
                        this.$digits = str;
                        this.$w = work;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Continuation<?> continuation) {
                        return new C01371(this.$this_runAudio, this.$target, this.$digits, this.$w, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Continuation<? super CallDtmfResult> continuation) {
                        return ((C01371) create(continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            this.label = 1;
                            obj = CallControlOpsKt.sendCallDtmf(this.$this_runAudio, this.$target, this.$digits, this.$w, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        return obj;
                    }
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        String str = (String) this.L$0;
                        this.label = 1;
                        obj = this.$this_runAudio.onMain$app_release(new C01371(this.$this_runAudio, this.$target, str, this.$w, null), this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return obj;
                }
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: CallMediaOps.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            /* synthetic */ class C01351 extends FunctionReferenceImpl implements Function3<String, JsonObject, Continuation<? super JsonObject>, Object>, SuspendFunction {
                C01351(Object obj) {
                    super(3, obj, PhoneDesk.class, "execute", "execute(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
                    return ((PhoneDesk) this.receiver).execute(str, jsonObject, continuation);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$2(CallRuntime callRuntime, CallRuntime.Work work, CallRuntime.Tracked tracked, String str, String str2) {
                if (callRuntime.getWork() == work && work.getStopReason().getValue() == null && tracked.getPhase() == CallPhase.ACTIVE && CollectionsKt.singleOrNull((List) CallStateOpsKt.liveCalls(callRuntime)) == tracked && Intrinsics.areEqual(callRuntime.getLiveTranscriptCallId(), tracked.getId()) && CallMediaOpsKt.appendTranscript(callRuntime, callRuntime.getLiveTranscript$app_release(), str, str2)) {
                    CallStateOpsKt.publish(callRuntime);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: CallMediaOps.kt */
            @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$4", f = "CallMediaOps.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass4 extends SuspendLambda implements Function1<Continuation<? super Long>, Object> {
                final /* synthetic */ IMikaShell $helper;
                final /* synthetic */ CallRuntime.Work $w;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass4(IMikaShell iMikaShell, CallRuntime.Work work, Continuation<? super AnonymousClass4> continuation) {
                    super(1, continuation);
                    this.$helper = iMikaShell;
                    this.$w = work;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Continuation<?> continuation) {
                    return new AnonymousClass4(this.$helper, this.$w, continuation);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Continuation<? super Long> continuation) {
                    return ((AnonymousClass4) create(continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$4$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: CallMediaOps.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$4$1", f = "CallMediaOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class C01361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
                    final /* synthetic */ IMikaShell $helper;
                    final /* synthetic */ CallRuntime.Work $w;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C01361(IMikaShell iMikaShell, CallRuntime.Work work, Continuation<? super C01361> continuation) {
                        super(2, continuation);
                        this.$helper = iMikaShell;
                        this.$w = work;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C01361(this.$helper, this.$w, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
                        return ((C01361) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) throws RemoteException {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        Bundle bundleCallAudioStats = this.$helper.callAudioStats(this.$w.getAudioOwner());
                        return Boxing.boxLong((bundleCallAudioStats != null && bundleCallAudioStats.getBoolean("upPlaybackHeadFresh") && bundleCallAudioStats.getBoolean("upPlaybackRouteReady")) ? RangesKt.coerceIn(bundleCallAudioStats.getLong("upPlaybackHeadFrames") - bundleCallAudioStats.getLong("upPlaybackPrimeFrames"), 0L, bundleCallAudioStats.getLong("upPlaybackEpochDataBytes") / 2) : 0L);
                    }
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        obj = BuildersKt.withContext(Dispatchers.getIO(), new C01361(this.$helper, this.$w, null), this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return obj;
                }
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$5, reason: invalid class name */
            /* JADX INFO: compiled from: CallMediaOps.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "fence", "Lcom/wangzan101/mika/calls/CallFarewellFence;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$5", f = "CallMediaOps.kt", i = {}, l = {202}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass5 extends SuspendLambda implements Function2<CallFarewellFence, Continuation<? super Boolean>, Object> {
                final /* synthetic */ IMikaShell $helper;
                final /* synthetic */ CallRuntime.Tracked $target;
                final /* synthetic */ CallRuntime $this_runAudio;
                final /* synthetic */ CallRuntime.Work $w;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass5(CallRuntime callRuntime, CallRuntime.Work work, CallRuntime.Tracked tracked, IMikaShell iMikaShell, Continuation<? super AnonymousClass5> continuation) {
                    super(2, continuation);
                    this.$this_runAudio = callRuntime;
                    this.$w = work;
                    this.$target = tracked;
                    this.$helper = iMikaShell;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$this_runAudio, this.$w, this.$target, this.$helper, continuation);
                    anonymousClass5.L$0 = obj;
                    return anonymousClass5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CallFarewellFence callFarewellFence, Continuation<? super Boolean> continuation) {
                    return ((AnonymousClass5) create(callFarewellFence, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    boolean zBooleanValue;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        CallFarewellFence callFarewellFence = (CallFarewellFence) this.L$0;
                        if (CallMediaOpsKt.sameActiveMuteTarget(this.$this_runAudio, this.$w, this.$target) && !this.$target.getSuppressed()) {
                            CallRuntime.Work work = this.$this_runAudio.getWork();
                            CallRuntime.Work work2 = this.$w;
                            if (work == work2) {
                                this.label = 1;
                                obj = CallMediaOpsKt.awaitFarewellPlayback(this.$this_runAudio, this.$helper, work2, callFarewellFence, this);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            return Boxing.boxBoolean(zBooleanValue);
                        }
                        zBooleanValue = false;
                        return Boxing.boxBoolean(zBooleanValue);
                    }
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    return Boxing.boxBoolean(zBooleanValue);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invokeSuspend$lambda$4(CallRuntime.Tracked tracked, CallRuntime.Work work, CallRuntime callRuntime, IMikaShell iMikaShell, TelecomMuteLease telecomMuteLease, CoroutineScope coroutineScope) {
                Object objM9749constructorimpl;
                if (tracked.getSuppressed() || work.getStopReason().getValue() != null || callRuntime.getShell() != iMikaShell || !callRuntime.getSettings().getState().getValue().getEnabled() || !CallMediaOpsKt.sameActiveMuteTarget(callRuntime, work, tracked) || !telecomMuteLease.isConfirmed(tracked.getService().getTelecomMuted$app_release(), CallMediaOpsKt.microphoneMuted(callRuntime))) {
                    return false;
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    tracked.getCall().disconnect();
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9756isSuccessimpl(objM9749constructorimpl)) {
                    return work.getStopReason().record(CallRuntime.FAREWELL_ENDING);
                }
                return false;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CoroutineScopeKt.coroutineScope(new AnonymousClass1(this.$pushOwnerTask, this.$remaining, this.$w, this.$desk, this.$channel, this.$session, this.$greeting, this.$this_runAudio, this.$target, this.$notification, this.$helper, this.$mute, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object awaitFarewellPlayback(CallRuntime callRuntime, IMikaShell iMikaShell, CallRuntime.Work work, CallFarewellFence callFarewellFence, Continuation<? super Boolean> continuation) {
        C08381 c08381;
        if (continuation instanceof C08381) {
            c08381 = (C08381) continuation;
            if ((c08381.label & Integer.MIN_VALUE) != 0) {
                c08381.label -= Integer.MIN_VALUE;
            } else {
                c08381 = new C08381(continuation);
            }
        } else {
            c08381 = new C08381(continuation);
        }
        Object objWithTimeoutOrNull = c08381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08381.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(callFarewellFence, iMikaShell, work, null);
            c08381.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(10000L, anonymousClass2, c08381);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        return Boxing.boxBoolean(Intrinsics.areEqual(objWithTimeoutOrNull, Boxing.boxBoolean(true)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object awaitFarewellPlayback$reached(CallFarewellFence callFarewellFence, IMikaShell iMikaShell, CallRuntime.Work work, Continuation<? super Boolean> continuation) {
        CallMediaOpsKt$awaitFarewellPlayback$reached$1 callMediaOpsKt$awaitFarewellPlayback$reached$1;
        CallFarewellFence callFarewellFence2;
        if (continuation instanceof CallMediaOpsKt$awaitFarewellPlayback$reached$1) {
            callMediaOpsKt$awaitFarewellPlayback$reached$1 = (CallMediaOpsKt$awaitFarewellPlayback$reached$1) continuation;
            if ((callMediaOpsKt$awaitFarewellPlayback$reached$1.label & Integer.MIN_VALUE) != 0) {
                callMediaOpsKt$awaitFarewellPlayback$reached$1.label -= Integer.MIN_VALUE;
            } else {
                callMediaOpsKt$awaitFarewellPlayback$reached$1 = new CallMediaOpsKt$awaitFarewellPlayback$reached$1(continuation);
            }
        } else {
            callMediaOpsKt$awaitFarewellPlayback$reached$1 = new CallMediaOpsKt$awaitFarewellPlayback$reached$1(continuation);
        }
        Object objWithContext = callMediaOpsKt$awaitFarewellPlayback$reached$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = callMediaOpsKt$awaitFarewellPlayback$reached$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            CallMediaOpsKt$awaitFarewellPlayback$reached$stats$1 callMediaOpsKt$awaitFarewellPlayback$reached$stats$1 = new CallMediaOpsKt$awaitFarewellPlayback$reached$stats$1(iMikaShell, work, null);
            callFarewellFence2 = callFarewellFence;
            callMediaOpsKt$awaitFarewellPlayback$reached$1.L$0 = callFarewellFence2;
            callMediaOpsKt$awaitFarewellPlayback$reached$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, callMediaOpsKt$awaitFarewellPlayback$reached$stats$1, callMediaOpsKt$awaitFarewellPlayback$reached$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            CallFarewellFence callFarewellFence3 = (CallFarewellFence) callMediaOpsKt$awaitFarewellPlayback$reached$1.L$0;
            ResultKt.throwOnFailure(objWithContext);
            callFarewellFence2 = callFarewellFence3;
        }
        Bundle bundle = (Bundle) objWithContext;
        return Boxing.boxBoolean(bundle != null && bundle.getBoolean("active") && callFarewellFence2.reached(bundle.getLong("upPlaybackEpoch", -1L), bundle.getLong("upPlaybackEpochDataBytes", -1L), bundle.getLong("upPlaybackPrimeFrames", -1L), bundle.getLong("upPlaybackHeadFrames", -1L), bundle.getBoolean("upPlaybackHeadFresh"), bundle.getBoolean("upPlaybackRouteReady")));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$awaitFarewellPlayback$2, reason: invalid class name */
    /* JADX INFO: compiled from: CallMediaOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$awaitFarewellPlayback$2", f = "CallMediaOps.kt", i = {}, l = {260, 260, 262, TarConstants.VERSION_OFFSET}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ CallFarewellFence $fence;
        final /* synthetic */ IMikaShell $helper;
        final /* synthetic */ CallRuntime.Work $w;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CallFarewellFence callFarewellFence, IMikaShell iMikaShell, CallRuntime.Work work, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$fence = callFarewellFence;
            this.$helper = iMikaShell;
            this.$w = work;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$fence, this.$helper, this.$w, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x003c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x0045  */
        /* JADX WARN: Code duplicated, block: B:21:0x0052 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0050 -> B:14:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L28
                if (r1 == r5) goto L24
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r9)
                goto L7e
            L18:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L20:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L6c
            L24:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L3d
            L28:
                kotlin.ResultKt.throwOnFailure(r9)
            L2b:
                com.wangzan101.mika.calls.CallFarewellFence r9 = r8.$fence
                com.wangzan101.mika.shell.IMikaShell r1 = r8.$helper
                com.wangzan101.mika.calls.CallRuntime$Work r6 = r8.$w
                r7 = r8
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r8.label = r5
                java.lang.Object r9 = com.wangzan101.mika.calls.CallMediaOpsKt.access$awaitFarewellPlayback$reached(r9, r1, r6, r7)
                if (r9 != r0) goto L3d
                return r0
            L3d:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 != 0) goto L53
                r9 = r8
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                r8.label = r4
                r6 = 100
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r6, r9)
                if (r9 != r0) goto L2b
                return r0
            L53:
                com.wangzan101.mika.calls.CallFarewellFence r9 = r8.$fence
                boolean r9 = r9.getExplicit()
                if (r9 == 0) goto L5e
                r4 = 1000(0x3e8, double:4.94E-321)
                goto L60
            L5e:
                r4 = 3500(0xdac, double:1.729E-320)
            L60:
                r9 = r8
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                r8.label = r3
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r4, r9)
                if (r9 != r0) goto L6c
                return r0
            L6c:
                com.wangzan101.mika.calls.CallFarewellFence r9 = r8.$fence
                com.wangzan101.mika.shell.IMikaShell r1 = r8.$helper
                com.wangzan101.mika.calls.CallRuntime$Work r3 = r8.$w
                r4 = r8
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r8.label = r2
                java.lang.Object r9 = com.wangzan101.mika.calls.CallMediaOpsKt.access$awaitFarewellPlayback$reached(r9, r1, r3, r4)
                if (r9 != r0) goto L7e
                return r0
            L7e:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.CallMediaOpsKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final boolean appendTranscript(CallRuntime callRuntime, List<CallTranscriptLine> lines, String role, String text) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(lines, "lines");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        CallTranscriptLine callTranscriptLine = new CallTranscriptLine(role, StringsKt.take(StringsKt.trim((CharSequence) text).toString(), 600));
        if (callTranscriptLine.getText().length() == 0 || Intrinsics.areEqual(CollectionsKt.lastOrNull((List) lines), callTranscriptLine)) {
            return false;
        }
        if (lines.size() >= 128) {
            lines.remove(0);
        }
        lines.add(callTranscriptLine);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object acquireTelecomMute(final CallRuntime callRuntime, final CallRuntime.Work work, final CallRuntime.Tracked tracked, final IMikaShell iMikaShell, Continuation<? super TelecomMuteLease> continuation) throws CallRuntime.CallProblem {
        AnonymousClass1 anonymousClass1;
        final CallRuntime.Work work2;
        final CallRuntime.Tracked tracked2;
        final MikaInCallService mikaInCallService;
        TelecomMuteLease telecomMuteLease;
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
        Object objAwaitMute = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                MikaInCallService mikaInCallService2 = (MikaInCallService) anonymousClass1.L$3;
                CallRuntime.Tracked tracked3 = (CallRuntime.Tracked) anonymousClass1.L$2;
                CallRuntime.Work work3 = (CallRuntime.Work) anonymousClass1.L$1;
                CallRuntime callRuntime2 = (CallRuntime) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objAwaitMute);
                mikaInCallService = mikaInCallService2;
                work2 = work3;
                tracked2 = tracked3;
                callRuntime = callRuntime2;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                telecomMuteLease = (TelecomMuteLease) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objAwaitMute);
            }
            if (((Boolean) objAwaitMute).booleanValue()) {
                return telecomMuteLease;
            }
            throw new CallRuntime.CallProblem("Android 未确认通话麦克风静音，AI 未接入音频");
        }
        ResultKt.throwOnFailure(objAwaitMute);
        final MikaInCallService service = tracked.getService();
        Function0 function0 = new Function0() { // from class: com.wangzan101.mika.calls.CallMediaOpsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(CallMediaOpsKt.acquireTelecomMute$lambda$12(callRuntime, work, tracked, iMikaShell));
            }
        };
        CallMediaOpsKt$acquireTelecomMute$lease$2 callMediaOpsKt$acquireTelecomMute$lease$2 = CallMediaOpsKt$acquireTelecomMute$lease$2.INSTANCE;
        Function0 function1 = new Function0() { // from class: com.wangzan101.mika.calls.CallMediaOpsKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CallMediaOpsKt.acquireTelecomMute$lambda$14(callRuntime, service);
            }
        };
        anonymousClass1.L$0 = callRuntime;
        anonymousClass1.L$1 = work;
        anonymousClass1.L$2 = tracked;
        anonymousClass1.L$3 = service;
        anonymousClass1.label = 1;
        Object objAwaitTelecomMuteBaseline = TelecomMuteLeaseKt.awaitTelecomMuteBaseline(function0, callMediaOpsKt$acquireTelecomMute$lease$2, function1, anonymousClass1);
        if (objAwaitTelecomMuteBaseline == coroutine_suspended) {
            return coroutine_suspended;
        }
        work2 = work;
        tracked2 = tracked;
        mikaInCallService = service;
        objAwaitMute = objAwaitTelecomMuteBaseline;
        final TelecomMuteLease telecomMuteLease2 = (TelecomMuteLease) objAwaitMute;
        work2.setMuteLease(telecomMuteLease2);
        if (telecomMuteLease2.getNeedsMuteRequest()) {
            telecomMuteLease2.markMuteRequested();
            if (!mikaInCallService.requestMute$app_release(tracked2.getCall(), true)) {
                throw new CallRuntime.CallProblem("Android 未接受本次通话静音请求");
            }
        }
        final CallRuntime callRuntime3 = callRuntime;
        Function0 function2 = new Function0() { // from class: com.wangzan101.mika.calls.CallMediaOpsKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(CallMediaOpsKt.acquireTelecomMute$lambda$15(callRuntime3, work2, tracked2, telecomMuteLease2, mikaInCallService));
            }
        };
        anonymousClass1.L$0 = telecomMuteLease2;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.label = 2;
        objAwaitMute = awaitMute(callRuntime, function2, anonymousClass1);
        if (objAwaitMute == coroutine_suspended) {
            return coroutine_suspended;
        }
        telecomMuteLease = telecomMuteLease2;
        if (((Boolean) objAwaitMute).booleanValue()) {
            return telecomMuteLease;
        }
        throw new CallRuntime.CallProblem("Android 未确认通话麦克风静音，AI 未接入音频");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean acquireTelecomMute$lambda$12(CallRuntime callRuntime, CallRuntime.Work work, CallRuntime.Tracked tracked, IMikaShell iMikaShell) {
        Object objM9749constructorimpl;
        if (!sameActiveMuteTarget(callRuntime, work, tracked) || tracked.getSuppressed() || !callRuntime.getSettings().getState().getValue().getEnabled() || callRuntime.getShell() != iMikaShell) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(iMikaShell.asBinder().isBinderAlive()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue() && callRuntime.getSettings().getState().getValue().getCredentialsConfigured() && work.getConfig().getAudioMode() == callRuntime.getSettings().getState().getValue().getAudioMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TelecomMuteBaseline acquireTelecomMute$lambda$14(CallRuntime callRuntime, MikaInCallService mikaInCallService) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            AudioManager audioManager = (AudioManager) callRuntime.getApp().getSystemService(AudioManager.class);
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(audioManager != null && audioManager.getMode() == 2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return new TelecomMuteBaseline(((Boolean) objM9749constructorimpl).booleanValue(), mikaInCallService.getTelecomMuted$app_release(), microphoneMuted(callRuntime), mikaInCallService.getMuteObservationRevision());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean acquireTelecomMute$lambda$15(CallRuntime callRuntime, CallRuntime.Work work, CallRuntime.Tracked tracked, TelecomMuteLease telecomMuteLease, MikaInCallService mikaInCallService) {
        return sameActiveMuteTarget(callRuntime, work, tracked) && !tracked.getSuppressed() && telecomMuteLease.isConfirmed(mikaInCallService.getTelecomMuted$app_release(), microphoneMuted(callRuntime));
    }

    public static final boolean sameActiveMuteTarget(CallRuntime callRuntime, CallRuntime.Work w, CallRuntime.Tracked target) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(w, "w");
        Intrinsics.checkNotNullParameter(target, "target");
        return target.getPhase() == CallPhase.ACTIVE && sameMuteTarget(callRuntime, w, target);
    }

    public static final boolean sameMuteTarget(CallRuntime callRuntime, CallRuntime.Work w, CallRuntime.Tracked target) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(w, "w");
        Intrinsics.checkNotNullParameter(target, "target");
        return callRuntime.getWork() == w && w.getTrack() == target && CallStateOpsKt.isCurrentCall(callRuntime, target, target.getId()) && (target.getPhase() == CallPhase.ACTIVE || target.getPhase() == CallPhase.HOLDING) && target.getService().tracks$app_release(target.getCall());
    }

    public static final Boolean microphoneMuted(CallRuntime callRuntime) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            AudioManager audioManager = (AudioManager) callRuntime.getApp().getSystemService(AudioManager.class);
            objM9749constructorimpl = Result.m9749constructorimpl(audioManager != null ? Boolean.valueOf(audioManager.isMicrophoneMute()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (Boolean) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$awaitMute$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallMediaOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$awaitMute$2", f = "CallMediaOps.kt", i = {}, l = {318}, m = "invokeSuspend", n = {}, s = {})
    static final class C08402 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Function0<Boolean> $ready;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08402(Function0<Boolean> function0, Continuation<? super C08402> continuation) {
            super(2, continuation);
            this.$ready = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08402(this.$ready, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C08402) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            while (!this.$ready.invoke().booleanValue()) {
                this.label = 1;
                if (DelayKt.delay(40L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object awaitMute(CallRuntime callRuntime, Function0<Boolean> function0, Continuation<? super Boolean> continuation) {
        C08391 c08391;
        if (continuation instanceof C08391) {
            c08391 = (C08391) continuation;
            if ((c08391.label & Integer.MIN_VALUE) != 0) {
                c08391.label -= Integer.MIN_VALUE;
            } else {
                c08391 = new C08391(continuation);
            }
        } else {
            c08391 = new C08391(continuation);
        }
        Object objWithTimeoutOrNull = c08391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08391.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            C08402 c08402 = new C08402(function0, null);
            c08391.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(2000L, c08402, c08391);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        return Boxing.boxBoolean(Intrinsics.areEqual(objWithTimeoutOrNull, Boxing.boxBoolean(true)));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$shellAudioFailure$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallMediaOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$shellAudioFailure$2", f = "CallMediaOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08472 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ CallRuntime.Work $w;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08472(CallRuntime.Work work, Continuation<? super C08472> continuation) {
            super(2, continuation);
            this.$w = work;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08472 c08472 = new C08472(this.$w, continuation);
            c08472.L$0 = obj;
            return c08472;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C08472) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            IMikaShell audioHelper = this.$w.getAudioHelper();
            if (audioHelper == null) {
                return null;
            }
            CallRuntime.Work work = this.$w;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(audioHelper.callAudioStats(work.getAudioOwner()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            Bundle bundle = (Bundle) objM9749constructorimpl;
            if (bundle == null || bundle.getBoolean("active")) {
                return null;
            }
            return TelecomMuteLeaseKt.shellAudioStopDiagnostic(bundle.getString(HelperHandoff.KEY_REASON));
        }
    }

    public static final Object shellAudioFailure(CallRuntime callRuntime, CallRuntime.Work work, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08472(work, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object restoreAudio(CallRuntime callRuntime, CallRuntime.Work work, Continuation<? super Boolean> continuation) {
        C08421 c08421;
        boolean z;
        if (continuation instanceof C08421) {
            c08421 = (C08421) continuation;
            if ((c08421.label & Integer.MIN_VALUE) != 0) {
                c08421.label -= Integer.MIN_VALUE;
            } else {
                c08421 = new C08421(continuation);
            }
        } else {
            c08421 = new C08421(continuation);
        }
        Object objRestoreShellAudio = c08421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08421.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRestoreShellAudio);
            c08421.L$0 = callRuntime;
            c08421.L$1 = work;
            c08421.label = 1;
            objRestoreShellAudio = restoreShellAudio(callRuntime, work, c08421);
            if (objRestoreShellAudio == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                work = (CallRuntime.Work) c08421.L$1;
                callRuntime = (CallRuntime) c08421.L$0;
                ResultKt.throwOnFailure(objRestoreShellAudio);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = c08421.Z$0;
                ResultKt.throwOnFailure(objRestoreShellAudio);
            }
            return Boxing.boxBoolean(!z && ((Boolean) objRestoreShellAudio).booleanValue());
        }
        boolean zBooleanValue = ((Boolean) objRestoreShellAudio).booleanValue();
        c08421.L$0 = null;
        c08421.L$1 = null;
        c08421.Z$0 = zBooleanValue;
        c08421.label = 2;
        Object objRestoreTelecomMute = restoreTelecomMute(callRuntime, work, c08421);
        if (objRestoreTelecomMute == coroutine_suspended) {
            return coroutine_suspended;
        }
        objRestoreShellAudio = objRestoreTelecomMute;
        z = zBooleanValue;
        return Boxing.boxBoolean(!z && ((Boolean) objRestoreShellAudio).booleanValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object restoreTelecomMute(final CallRuntime callRuntime, final CallRuntime.Work work, Continuation<? super Boolean> continuation) {
        C08441 c08441;
        if (continuation instanceof C08441) {
            c08441 = (C08441) continuation;
            if ((c08441.label & Integer.MIN_VALUE) != 0) {
                c08441.label -= Integer.MIN_VALUE;
            } else {
                c08441 = new C08441(continuation);
            }
        } else {
            c08441 = new C08441(continuation);
        }
        Object objAwaitMute = c08441.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08441.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwaitMute);
            TelecomMuteLease muteLease = work.getMuteLease();
            if (muteLease == null) {
                return Boxing.boxBoolean(true);
            }
            final CallRuntime.Tracked track = work.getTrack();
            final TelecomMuteLease.Release releaseBeginRelease = muteLease.beginRelease(restoreTelecomMute$sameCall(track, callRuntime, work));
            if (releaseBeginRelease == TelecomMuteLease.Release.REQUEST_UNMUTE && track != null) {
                track.getService().requestMute$app_release(track.getCall(), false);
            }
            Function0 function0 = new Function0() { // from class: com.wangzan101.mika.calls.CallMediaOpsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(CallMediaOpsKt.restoreTelecomMute$lambda$17(releaseBeginRelease, track, callRuntime, work));
                }
            };
            c08441.L$0 = work;
            c08441.label = 1;
            objAwaitMute = awaitMute(callRuntime, function0, c08441);
            if (objAwaitMute == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            work = (CallRuntime.Work) c08441.L$0;
            ResultKt.throwOnFailure(objAwaitMute);
        }
        boolean zBooleanValue = ((Boolean) objAwaitMute).booleanValue();
        if (zBooleanValue) {
            work.setMuteLease(null);
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    private static final boolean restoreTelecomMute$sameCall(CallRuntime.Tracked tracked, CallRuntime callRuntime, CallRuntime.Work work) {
        return tracked != null && sameMuteTarget(callRuntime, work, tracked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean restoreTelecomMute$lambda$17(TelecomMuteLease.Release release, CallRuntime.Tracked tracked, CallRuntime callRuntime, CallRuntime.Work work) {
        MikaInCallService service;
        return release.confirmed(restoreTelecomMute$sameCall(tracked, callRuntime, work), (tracked == null || (service = tracked.getService()) == null) ? null : service.getTelecomMuted$app_release(), microphoneMuted(callRuntime));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallMediaOpsKt$restoreShellAudio$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallMediaOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$restoreShellAudio$2", f = "CallMediaOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08432 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ CallRuntime $this_restoreShellAudio;
        final /* synthetic */ CallRuntime.Work $w;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08432(CallRuntime.Work work, CallRuntime callRuntime, Continuation<? super C08432> continuation) {
            super(2, continuation);
            this.$w = work;
            this.$this_restoreShellAudio = callRuntime;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08432 c08432 = new C08432(this.$w, this.$this_restoreShellAudio, continuation);
            c08432.L$0 = obj;
            return c08432;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C08432) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x009f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            Object objM9749constructorimpl2;
            Object objM9749constructorimpl3;
            boolean z;
            Unit unit;
            Unit unit2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            IMikaShell audioHelper = this.$w.getAudioHelper();
            CallRuntime.Work work = this.$w;
            try {
                Result.Companion companion = Result.INSTANCE;
                ParcelFileDescriptor.AutoCloseInputStream capture = work.getCapture();
                if (capture != null) {
                    capture.close();
                    unit2 = Unit.INSTANCE;
                } else {
                    unit2 = null;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(unit2);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            CallRuntime callRuntime = this.$this_restoreShellAudio;
            CallRuntime.Work work2 = this.$w;
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                CallMediaOpsKt.debugMediaException(callRuntime, work2, thM9752exceptionOrNullimpl);
            }
            CallRuntime.Work work3 = this.$w;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ParcelFileDescriptor.AutoCloseOutputStream playback = work3.getPlayback();
                if (playback != null) {
                    playback.close();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                objM9749constructorimpl2 = Result.m9749constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            CallRuntime callRuntime2 = this.$this_restoreShellAudio;
            CallRuntime.Work work4 = this.$w;
            Throwable thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
            if (thM9752exceptionOrNullimpl2 != null) {
                CallMediaOpsKt.debugMediaException(callRuntime2, work4, thM9752exceptionOrNullimpl2);
            }
            this.$w.setCapture(null);
            this.$w.setPlayback(null);
            if (audioHelper == null) {
                return Boxing.boxBoolean(true);
            }
            CallRuntime.Work work5 = this.$w;
            try {
                Result.Companion companion5 = Result.INSTANCE;
                audioHelper.stopCallAudio(work5.getAudioOwner());
                Bundle bundleCallAudioStats = audioHelper.callAudioStats(work5.getAudioOwner());
                if (bundleCallAudioStats != null) {
                    work5.getMediaCounters().outputShellAccepted(bundleCallAudioStats.getLong("upBytes", -1L), bundleCallAudioStats.getLong("upWriteZeroCount", -1L), bundleCallAudioStats.getLong("upWriteZeroMaxMs", -1L), bundleCallAudioStats.getLong("upLastWriteAgeMs", -1L), bundleCallAudioStats.getLong("upPlaybackHeadFrames", -1L), bundleCallAudioStats.getLong("upFlushMaxMs", -1L), bundleCallAudioStats.getBoolean("clientSilencedKnown") ? bundleCallAudioStats.getLong("clientSilencedMaxMs", -1L) : -1L, bundleCallAudioStats.getLong("upPlaybackRebuilds", -1L), bundleCallAudioStats.getLong("upRebuildDroppedBytes", -1L));
                    z = !bundleCallAudioStats.getBoolean("active") && bundleCallAudioStats.getBoolean("microphoneRestored");
                }
                objM9749constructorimpl3 = Result.m9749constructorimpl(Boxing.boxBoolean(z));
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
            CallRuntime callRuntime3 = this.$this_restoreShellAudio;
            CallRuntime.Work work6 = this.$w;
            Throwable thM9752exceptionOrNullimpl3 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl3);
            if (thM9752exceptionOrNullimpl3 != null) {
                CallMediaOpsKt.debugMediaException(callRuntime3, work6, thM9752exceptionOrNullimpl3);
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
                objM9749constructorimpl3 = boolBoxBoolean;
            }
            CallRuntime.Work work7 = this.$w;
            if (((Boolean) objM9749constructorimpl3).booleanValue()) {
                work7.setAudioHelper(null);
            }
            return objM9749constructorimpl3;
        }
    }

    public static final Object restoreShellAudio(CallRuntime callRuntime, CallRuntime.Work work, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08432(work, callRuntime, null), continuation);
    }

    public static final void validateSessionTarget(CallRuntime callRuntime, CallRuntime.Work w, IMikaShell helper) throws CallRuntime.CallProblem {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(w, "w");
        Intrinsics.checkNotNullParameter(helper, "helper");
        String strPrerequisite$default = CallStateOpsKt.prerequisite$default(callRuntime, true, null, 2, null);
        if (strPrerequisite$default != null) {
            throw new CallRuntime.CallProblem(strPrerequisite$default);
        }
        if (callRuntime.getShell() != helper || w.getConfig().getAudioMode() != callRuntime.getSettings().getState().getValue().getAudioMode()) {
            throw new CallRuntime.CallProblem("通话音频设置或内置助手已变化，AI 未接入");
        }
        if (w.getDirection() == CallDirection.INCOMING) {
            validateTarget(callRuntime, w);
            return;
        }
        CallWorkRunKt.requireOutgoingForegroundService(callRuntime, w);
        CallRuntime.Tracked track = w.getTrack();
        if (track == null) {
            throw new CallRuntime.CallProblem("外呼通话已结束，AI 未接入");
        }
        Call.Details details = track.getCall().getDetails();
        PhoneAccountHandle accountHandle = details != null ? details.getAccountHandle() : null;
        if (sameActiveMuteTarget(callRuntime, w, track) && !track.getSuppressed() && CallStateOpsKt.carrierCall(callRuntime, track.getCall()) && track.getDirection() == CallDirection.OUTGOING && accountHandle != null) {
            CallRuntime.CarrierSim sim = w.getSim();
            if (Intrinsics.areEqual(accountHandle, sim != null ? sim.getHandle() : null)) {
                return;
            }
        }
        throw new CallRuntime.CallProblem("外呼通话已变化，AI 未接入");
    }

    public static final void validateTarget(CallRuntime callRuntime, CallRuntime.Work w) throws CallRuntime.CallProblem {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(w, "w");
        if (w.getDirection() == CallDirection.INCOMING) {
            CallRuntime.Tracked track = w.getTrack();
            if (track == null || !CallStateOpsKt.isCurrentCall(callRuntime, track, w.getExpectedCallId()) || track.getPhase() != CallPhase.RINGING || track.getDirection() != CallDirection.INCOMING || track.getSuppressed() || !track.getService().tracks$app_release(track.getCall()) || !CallStateOpsKt.carrierCall(callRuntime, track.getCall())) {
                throw new CallRuntime.CallProblem("来电已变化，AI 未接听");
            }
            if (w.getAutomatic()) {
                if (!CallStandbyOpsKt.canAutomaticallyAnswerHere(callRuntime)) {
                    throw new CallRuntime.CallProblem("后台待命不可用，本次来电由系统电话处理");
                }
                CallConfig value = callRuntime.getSettings().getState().getValue();
                CallConfig initialRingPolicy = track.getInitialRingPolicy();
                if (callRuntime.getAutoPauseWriting() || initialRingPolicy == null || !CallPolicy.INSTANCE.callerAllowed(initialRingPolicy, track.getNumber(), track.getRingObservedWallMs(), track.getType(), CallStateOpsKt.confirmedStranger(callRuntime, track)) || !CallPolicy.callerAllowed$default(CallPolicy.INSTANCE, value, track.getNumber(), 0L, track.getType(), CallStateOpsKt.confirmedStranger(callRuntime, track), 4, null) || value.getAudioMode() != w.getConfig().getAudioMode() || SystemClock.elapsedRealtime() - track.getRingObservedAt() > CallPolicy.AUTO_ANSWER_WINDOW_MS) {
                    throw new CallRuntime.CallProblem("来电已超时或不再符合自动接听规则");
                }
                return;
            }
            return;
        }
        if (!CallStateOpsKt.liveCalls(callRuntime).isEmpty()) {
            throw new CallRuntime.CallProblem("已有通话，未拨号");
        }
        CallLockedDialKt.validateLockedDial(callRuntime, w);
    }
}
