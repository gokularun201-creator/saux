package com.wangzan101.mika.calls;

import android.os.PowerManager;
import android.os.SystemClock;
import androidx.core.view.MotionEventCompat;
import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.voice.model.VoiceErrorCategory;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: CallWorkRun.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u001a\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0080@¢\u0006\u0002\u0010\u0007\u001a\u001a\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0080@¢\u0006\u0002\u0010\u0007\u001a\u0014\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0000\u001a\u001a\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0080@¢\u0006\u0002\u0010\u0007\u001a\u001e\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\rH\u0000\u001a\u0014\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0000\u001a\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0000\u001a\u001c\u0010\u0012\u001a\u00020\u0013*\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0080@¢\u0006\u0002\u0010\u0007\u001a\u001a\u0010\u0014\u001a\u00020\u0015*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0080@¢\u0006\u0002\u0010\u0007\u001a(\u0010\u0016\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0019H\u0080@¢\u0006\u0002\u0010\u001a¨\u0006\u001b"}, d2 = {"startWork", "", "Lcom/wangzan101/mika/calls/CallRuntime;", "attempt", "Lcom/wangzan101/mika/calls/CallRuntime$Work;", "waitAutoAnswerDelay", "w", "(Lcom/wangzan101/mika/calls/CallRuntime;Lcom/wangzan101/mika/calls/CallRuntime$Work;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureOutgoingForegroundService", "requireOutgoingForegroundService", "runWork", "acquireCallWakeLock", "timeoutMs", "", "releaseCallWakeLock", "cancelWork", HelperHandoff.KEY_REASON, "", "awaitCleanup", "", "awaitResult", "Lcom/wangzan101/mika/calls/CallActionResult;", "waitFor", "timeout", "test", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/calls/CallRuntime;JLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallWorkRunKt {

    /* JADX INFO: compiled from: CallWorkRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[VolcRealtimeException.Kind.values().length];
            try {
                iArr[VolcRealtimeException.Kind.AUTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VolcRealtimeException.Kind.RATE_LIMITED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VolcRealtimeException.Kind.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VolcRealtimeException.Kind.NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VolcRealtimeException.Kind.BACKPRESSURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VoiceErrorCategory.values().length];
            try {
                iArr2[VoiceErrorCategory.AUTH_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[VoiceErrorCategory.RATE_LIMITED.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[VoiceErrorCategory.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[VoiceErrorCategory.NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallWorkRunKt$awaitCleanup$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallWorkRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt", f = "CallWorkRun.kt", i = {}, l = {342}, m = "awaitCleanup", n = {}, s = {})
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
            return CallWorkRunKt.awaitCleanup(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallWorkRunKt$awaitResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallWorkRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt", f = "CallWorkRun.kt", i = {0, 0}, l = {TarConstants.XSTAR_PREFIX_OFFSET}, m = "awaitResult", n = {"$this$awaitResult", "w"}, s = {"L$0", "L$1"})
    static final class C08621 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08621(Continuation<? super C08621> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallWorkRunKt.awaitResult(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallWorkRunKt$ensureOutgoingForegroundService$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallWorkRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt", f = "CallWorkRun.kt", i = {0, 0}, l = {66}, m = "ensureOutgoingForegroundService", n = {"$this$ensureOutgoingForegroundService", "w"}, s = {"L$0", "L$1"})
    static final class C08631 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08631(Continuation<? super C08631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallWorkRunKt.ensureOutgoingForegroundService(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallWorkRunKt$runWork$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallWorkRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt", f = "CallWorkRun.kt", i = {0, 0, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 9, 9, 9}, l = {89, 90, 118, 121, WebSocketProtocol.PAYLOAD_SHORT, 145, 233, 267, 267, 244, 267, 267, 267, 267, 267}, m = "runWork", n = {"$this$runWork", "w", "$this$runWork", "w", "$this$runWork", "w", "helper", "provider", Scopes.PROFILE, "standard", "$this$runWork", "w", "helper", "provider", Scopes.PROFILE, "credentials", "standard", "$this$runWork", "w", "helper", "provider", Scopes.PROFILE, "credentials", "standard", "$this$runWork", "w", "helper", Scopes.PROFILE, "standard", "$this$runWork", "w", "$this$runWork", "w", "e"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C08641 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C08641(Continuation<? super C08641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallWorkRunKt.runWork(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallWorkRunKt$waitAutoAnswerDelay$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallWorkRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt", f = "CallWorkRun.kt", i = {0, 0}, l = {BuildConfig.VERSION_CODE}, m = "waitAutoAnswerDelay", n = {"$this$waitAutoAnswerDelay", "w"}, s = {"L$0", "L$1"})
    static final class C08661 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08661(Continuation<? super C08661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallWorkRunKt.waitAutoAnswerDelay(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallWorkRunKt$waitFor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallWorkRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt", f = "CallWorkRun.kt", i = {}, l = {352}, m = "waitFor", n = {}, s = {})
    static final class C08681 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C08681(Continuation<? super C08681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallWorkRunKt.waitFor(null, 0L, null, this);
        }
    }

    public static final void startWork(CallRuntime callRuntime, CallRuntime.Work attempt) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        if (callRuntime.getWork() != null) {
            throw new IllegalStateException("Check failed.");
        }
        callRuntime.setWork$app_release(attempt);
        callRuntime.setDetail$app_release(callRuntime.getApp().getString(attempt.getAutomatic() ? R.string.calls_answer_pending : R.string.calls_notification_preparing));
        if (attempt.getAutomatic()) {
            attempt.setAutoDelayEndsAt(Long.valueOf(SystemClock.elapsedRealtime() + (((long) attempt.getConfig().getAutoAnswerDelaySeconds()) * 1000)));
        }
        attempt.setJob(BuildersKt__Builders_commonKt.launch$default(callRuntime.getScope(), null, CoroutineStart.LAZY, new C08651(callRuntime, attempt, null), 1, null));
        CallStateOpsKt.publish(callRuntime);
        Job job = attempt.getJob();
        if (job != null) {
            job.start();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallWorkRunKt$startWork$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallWorkRun.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt$startWork$1", f = "CallWorkRun.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {}, s = {})
    static final class C08651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CallRuntime.Work $attempt;
        final /* synthetic */ CallRuntime $this_startWork;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08651(CallRuntime callRuntime, CallRuntime.Work work, Continuation<? super C08651> continuation) {
            super(2, continuation);
            this.$this_startWork = callRuntime;
            this.$attempt = work;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08651(this.$this_startWork, this.$attempt, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CallWorkRunKt.runWork(this.$this_startWork, this.$attempt, this) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0075 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0073 -> B:24:0x0076). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object waitAutoAnswerDelay(com.wangzan101.mika.calls.CallRuntime r9, com.wangzan101.mika.calls.CallRuntime.Work r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            boolean r0 = r11 instanceof com.wangzan101.mika.calls.CallWorkRunKt.C08661
            if (r0 == 0) goto L14
            r0 = r11
            com.wangzan101.mika.calls.CallWorkRunKt$waitAutoAnswerDelay$1 r0 = (com.wangzan101.mika.calls.CallWorkRunKt.C08661) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            com.wangzan101.mika.calls.CallWorkRunKt$waitAutoAnswerDelay$1 r0 = new com.wangzan101.mika.calls.CallWorkRunKt$waitAutoAnswerDelay$1
            r0.<init>(r11)
        L19:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r9 = r0.L$1
            com.wangzan101.mika.calls.CallRuntime$Work r9 = (com.wangzan101.mika.calls.CallRuntime.Work) r9
            java.lang.Object r10 = r0.L$0
            com.wangzan101.mika.calls.CallRuntime r10 = (com.wangzan101.mika.calls.CallRuntime) r10
            kotlin.ResultKt.throwOnFailure(r11)
            r8 = r10
            r10 = r9
            r9 = r8
            goto L76
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            kotlin.ResultKt.throwOnFailure(r11)
        L40:
            boolean r11 = r10.getAutomatic()
            r2 = 0
            if (r11 == 0) goto L7a
            java.lang.Long r11 = r10.getAutoDelayEndsAt()
            if (r11 == 0) goto L7a
            long r4 = r11.longValue()
            long r6 = android.os.SystemClock.elapsedRealtime()
            long r4 = r4 - r6
            r6 = 0
            int r11 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r11 <= 0) goto L7a
            r6 = 1000(0x3e8, double:4.94E-321)
            long r4 = java.lang.Math.min(r6, r4)
            com.wangzan101.mika.calls.CallWorkRunKt$waitAutoAnswerDelay$2 r11 = new com.wangzan101.mika.calls.CallWorkRunKt$waitAutoAnswerDelay$2
            r11.<init>(r10, r2)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r0.L$0 = r9
            r0.L$1 = r10
            r0.label = r3
            java.lang.Object r11 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r4, r11, r0)
            if (r11 != r1) goto L76
            return r1
        L76:
            com.wangzan101.mika.calls.CallStateOpsKt.publish(r9)
            goto L40
        L7a:
            r10.setAutoDelayEndsAt(r2)
            com.wangzan101.mika.MikaApp r10 = r9.getApp()
            int r11 = com.wangzan101.mika.R.string.calls_notification_answer_preparing
            java.lang.String r10 = r10.getString(r11)
            r9.setDetail$app_release(r10)
            com.wangzan101.mika.calls.CallStateOpsKt.publish(r9)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.CallWorkRunKt.waitAutoAnswerDelay(com.wangzan101.mika.calls.CallRuntime, com.wangzan101.mika.calls.CallRuntime$Work, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallWorkRunKt$waitAutoAnswerDelay$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallWorkRun.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt$waitAutoAnswerDelay$2", f = "CallWorkRun.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
    static final class C08672 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CallRuntime.Work $w;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08672(CallRuntime.Work work, Continuation<? super C08672> continuation) {
            super(2, continuation);
            this.$w = work;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08672(this.$w, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08672) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$w.getSkipAutoDelay().await(this) == coroutine_suspended) {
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
    public static final Object ensureOutgoingForegroundService(final CallRuntime callRuntime, final CallRuntime.Work work, Continuation<? super Unit> continuation) throws CallRuntime.CallProblem {
        C08631 c08631;
        if (continuation instanceof C08631) {
            c08631 = (C08631) continuation;
            if ((c08631.label & Integer.MIN_VALUE) != 0) {
                c08631.label -= Integer.MIN_VALUE;
            } else {
                c08631 = new C08631(continuation);
            }
        } else {
            c08631 = new C08631(continuation);
        }
        Object objAwaitCallForegroundReady = c08631.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08631.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwaitCallForegroundReady);
            if (callRuntime.getStandbyService() == null) {
                if (!CallStandbyOpsKt.requestCallForegroundService(callRuntime, false)) {
                    String standbyStartError = callRuntime.getStandbyStartError();
                    if (standbyStartError == null) {
                        standbyStartError = "外呼后台电话服务未能启动，未拨号";
                    }
                    throw new CallRuntime.CallProblem(standbyStartError);
                }
                Function0 function0 = new Function0() { // from class: com.wangzan101.mika.calls.CallWorkRunKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(callRuntime.getStandbyStarting());
                    }
                };
                Function0 function1 = new Function0() { // from class: com.wangzan101.mika.calls.CallWorkRunKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(CallWorkRunKt.ensureOutgoingForegroundService$lambda$1(callRuntime, work));
                    }
                };
                c08631.L$0 = callRuntime;
                c08631.L$1 = work;
                c08631.label = 1;
                objAwaitCallForegroundReady = CallStandbyPolicyKt.awaitCallForegroundReady(function0, function1, c08631);
                if (objAwaitCallForegroundReady == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            requireOutgoingForegroundService(callRuntime, work);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        CallRuntime.Work work2 = (CallRuntime.Work) c08631.L$1;
        CallRuntime callRuntime2 = (CallRuntime) c08631.L$0;
        ResultKt.throwOnFailure(objAwaitCallForegroundReady);
        work = work2;
        callRuntime = callRuntime2;
        if (!((Boolean) objAwaitCallForegroundReady).booleanValue()) {
            String standbyStartError2 = callRuntime.getStandbyStartError();
            if (standbyStartError2 == null) {
                standbyStartError2 = "Android 未确认外呼后台电话服务启动，未拨号";
            }
            throw new CallRuntime.CallProblem(standbyStartError2);
        }
        requireOutgoingForegroundService(callRuntime, work);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ensureOutgoingForegroundService$lambda$1(CallRuntime callRuntime, CallRuntime.Work work) {
        CallStandbyService standbyService;
        return callRuntime.getWork() == work && (standbyService = callRuntime.getStandbyService()) != null && standbyService.getLeaseAvailable$app_release();
    }

    public static final void requireOutgoingForegroundService(CallRuntime callRuntime, CallRuntime.Work w) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(w, "w");
        CallStandbyService standbyService = callRuntime.getStandbyService();
        boolean z = false;
        if (standbyService != null && standbyService.getLeaseAvailable$app_release() && CallStandbyService.Companion.notificationsAvailable$app_release$default(CallStandbyService.INSTANCE, callRuntime.getApp(), false, 2, null)) {
            z = true;
        }
        if (callRuntime.getWork() == w && z && CallStandbyOpsKt.hasOutgoingForegroundWork(callRuntime)) {
            return;
        }
        String standbyStartError = callRuntime.getStandbyStartError();
        if (standbyStartError == null) {
            standbyStartError = "外呼后台电话服务不可用，AI 未执行后续操作";
        }
        throw new CallRuntime.CallProblem(standbyStartError);
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0140: MOVE (r1 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:49:0x013e */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0147: MOVE (r1 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:52:0x0145 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x014e: MOVE (r1 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:55:0x014c */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x015b: MOVE (r1 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:58:0x0159 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0168: MOVE (r1 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:61:0x0166 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x016f: MOVE (r1 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:64:0x016d */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0176: MOVE (r1 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:67:0x0174 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x013f: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:49:0x013e */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0146: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:52:0x0145 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x014d: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:55:0x014c */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x015a: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:58:0x0159 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0167: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:61:0x0166 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x016e: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:64:0x016d */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0175: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:67:0x0174 */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20021. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final java.lang.Object runWork(com.wangzan101.mika.calls.CallRuntime r32, com.wangzan101.mika.calls.CallRuntime.Work r33, kotlin.coroutines.Continuation<? super kotlin.Unit> r34) {
        /*
            Method dump skipped, instruction units count: 2002
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.CallWorkRunKt.runWork(com.wangzan101.mika.calls.CallRuntime, com.wangzan101.mika.calls.CallRuntime$Work, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallWorkRunKt$runWork$6, reason: invalid class name */
    /* JADX INFO: compiled from: CallWorkRun.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt$runWork$6", f = "CallWorkRun.kt", i = {1, 1}, l = {270, 274}, m = "invokeSuspend", n = {"target", "restored"}, s = {"L$0", "Z$0"})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ CallRuntime $this_runWork;
        final /* synthetic */ CallRuntime.Work $w;
        private /* synthetic */ Object L$0;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(CallRuntime.Work work, CallRuntime callRuntime, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$w = work;
            this.$this_runWork = callRuntime;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$w, this.$this_runWork, continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0225  */
        /* JADX WARN: Code duplicated, block: B:103:0x022f  */
        /* JADX WARN: Code duplicated, block: B:108:0x024c  */
        /* JADX WARN: Code duplicated, block: B:43:0x00d5 A[PHI: r0
  0x00d5: PHI (r0v21 boolean) = (r0v20 boolean), (r0v28 boolean), (r0v28 boolean) binds: [B:34:0x00a9, B:40:0x00cb, B:42:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:44:0x00d7 A[PHI: r0
  0x00d7: PHI (r0v27 boolean) = (r0v20 boolean), (r0v28 boolean) binds: [B:32:0x00a1, B:42:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:47:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:48:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:52:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:55:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:57:0x0108  */
        /* JADX WARN: Code duplicated, block: B:62:0x0119  */
        /* JADX WARN: Code duplicated, block: B:68:0x013c  */
        /* JADX WARN: Code duplicated, block: B:71:0x0151  */
        /* JADX WARN: Code duplicated, block: B:72:0x0156  */
        /* JADX WARN: Code duplicated, block: B:75:0x0176  */
        /* JADX WARN: Code duplicated, block: B:76:0x0179  */
        /* JADX WARN: Code duplicated, block: B:80:0x01b9  */
        /* JADX WARN: Code duplicated, block: B:82:0x01c1  */
        /* JADX WARN: Code duplicated, block: B:85:0x01ce  */
        /* JADX WARN: Code duplicated, block: B:87:0x01d1  */
        /* JADX WARN: Code duplicated, block: B:90:0x01df  */
        /* JADX WARN: Code duplicated, block: B:91:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:94:0x01ff  */
        /* JADX WARN: Code duplicated, block: B:97:0x0215  */
        /* JADX WARN: Code duplicated, block: B:99:0x021d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            Object objRestoreAudio;
            Unit unit;
            boolean zBooleanValue;
            Object objWaitFor;
            CallRuntime.Tracked tracked;
            boolean z;
            String value;
            CallRuntime.Tracked track;
            String detail;
            CallRuntime.PendingLockedDial lockedDial;
            String str;
            CallRuntime.Tracked track2;
            CallRuntime.Work work;
            CallRuntime callRuntime;
            boolean z2;
            boolean z3;
            Long activeAt;
            long createdAt;
            SummaryStatus summaryStatus;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$w.setMediaStage(CallRuntime.MediaStage.RELEASE);
                    CallRuntime.Work work2 = this.$w;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        CallRealtimeSession session = work2.getSession();
                        if (session != null) {
                            session.close();
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        objM9749constructorimpl = Result.m9749constructorimpl(unit);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    CallRuntime callRuntime2 = this.$this_runWork;
                    CallRuntime.Work work3 = this.$w;
                    Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                    if (thM9752exceptionOrNullimpl != null) {
                        CallMediaOpsKt.debugMediaException(callRuntime2, work3, thM9752exceptionOrNullimpl);
                    }
                    this.label = 1;
                    objRestoreAudio = CallMediaOpsKt.restoreAudio(this.$this_runWork, this.$w, this);
                    if (objRestoreAudio == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        objRestoreAudio = obj;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        zBooleanValue = this.Z$0;
                        tracked = (CallRuntime.Tracked) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objWaitFor = obj;
                    }
                    if (!((Boolean) objWaitFor).booleanValue() || CallStateOpsKt.confirmedEnded(this.$this_runWork, tracked)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    CallStopReason stopReason = this.$w.getStopReason();
                    if (z) {
                        str2 = "通话已收尾，Android 已挂断";
                    } else {
                        str2 = "通话已收尾，Android 未确认挂断，已交还系统";
                    }
                    stopReason.refine(CallRuntime.FAREWELL_ENDING, str2);
                    value = this.$w.getStopReason().getValue();
                    if (value == null) {
                        value = "AI 已退出，电话由系统处理";
                    }
                    track = this.$w.getTrack();
                    if (track != null) {
                        work = this.$w;
                        callRuntime = this.$this_runWork;
                        if (work.getTelecomActionIssued()) {
                            if (work.getAiActive() || work.getDirection() != CallDirection.INCOMING) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            z3 = (callRuntime.getSettings().getState().getValue().getSummaryEnabled() || work.getTranscript().isEmpty()) ? false : true;
                            String id = work.getId();
                            String number = track.getNumber();
                            CallDirection direction = work.getDirection();
                            activeAt = work.getActiveAt();
                            if (activeAt != null) {
                                createdAt = activeAt.longValue();
                            } else {
                                createdAt = track.getCreatedAt();
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            List list = CollectionsKt.toList(work.getTranscript());
                            CallTaskBrief task = work.getTask();
                            CallAudioReport callAudioReportRecordReport = work.getMediaCounters().recordReport();
                            if (z3) {
                                summaryStatus = SummaryStatus.PENDING;
                            } else {
                                summaryStatus = SummaryStatus.NOT_REQUESTED;
                            }
                            BuildersKt__Builders_commonKt.launch$default(callRuntime.getScope(), null, null, new CallWorkRunKt$runWork$6$4$1(callRuntime, new CallRecord(id, number, direction, createdAt, jCurrentTimeMillis, value, list, false, task, callAudioReportRecordReport, (CallSummary) null, summaryStatus, 1152, (DefaultConstructorMarker) null), z2, work, z3, null), 3, null);
                        }
                    }
                    if (this.$this_runWork.getWork() == this.$w) {
                        lockedDial = this.$this_runWork.getLockedDial();
                        if (lockedDial != null) {
                            if (lockedDial.getTicket() != this.$w.getLockedDialTicket()) {
                                lockedDial = null;
                            }
                            if (lockedDial != null) {
                                CallLockedDialKt.finishLockedDial(this.$this_runWork, lockedDial, value, false);
                            }
                        }
                        this.$this_runWork.setWork$app_release(null);
                        CallRuntime callRuntime3 = this.$this_runWork;
                        if (zBooleanValue) {
                            str = value;
                        } else {
                            str = value + "；音频恢复尚未确认";
                        }
                        callRuntime3.setDetail$app_release(str);
                        if (this.$w.getLockedDialTicket() != null) {
                            CallRuntime callRuntime4 = this.$this_runWork;
                            callRuntime4.setLockedDialDetail$app_release(callRuntime4.getDetail());
                        }
                        CallStandbyOpsKt.stopBackgroundStandbyIfUnneeded(this.$this_runWork);
                        if (this.$w.getTelecomActionIssued()) {
                            track2 = this.$w.getTrack();
                            if ((track2 != null ? track2.getPhase() : null) == CallPhase.ACTIVE) {
                                this.$this_runWork.getNotifications().handoff();
                            } else {
                                this.$this_runWork.getNotifications().clear();
                            }
                        } else {
                            this.$this_runWork.getNotifications().clear();
                        }
                        CallStateOpsKt.publish(this.$this_runWork);
                    }
                    CompletableDeferred<CallActionResult> result = this.$w.getResult();
                    CallRuntime callRuntime5 = this.$this_runWork;
                    detail = callRuntime5.getDetail();
                    if (detail != null) {
                        value = detail;
                    }
                    result.complete(callRuntime5.fail$app_release(value));
                    return Boxing.boxBoolean(this.$w.getCleaned().complete(Boxing.boxBoolean(zBooleanValue)));
                }
                zBooleanValue = ((Boolean) objRestoreAudio).booleanValue();
                CallWorkRunKt.releaseCallWakeLock(this.$this_runWork, this.$w);
                if (Intrinsics.areEqual(this.$w.getStopReason().getValue(), CallRuntime.FAREWELL_ENDING)) {
                    final CallRuntime.Tracked track3 = this.$w.getTrack();
                    if (track3 == null) {
                        z = false;
                    } else if (CallStateOpsKt.confirmedEnded(this.$this_runWork, track3)) {
                        z = true;
                    } else {
                        final CallRuntime callRuntime6 = this.$this_runWork;
                        this.L$0 = track3;
                        this.Z$0 = zBooleanValue;
                        this.label = 2;
                        objWaitFor = CallWorkRunKt.waitFor(callRuntime6, 5000L, new Function0() { // from class: com.wangzan101.mika.calls.CallWorkRunKt$runWork$6$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(CallStateOpsKt.confirmedEnded(callRuntime6, track3));
                            }
                        }, this);
                        if (objWaitFor == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        tracked = track3;
                        if (((Boolean) objWaitFor).booleanValue()) {
                        }
                        z = true;
                    }
                    CallStopReason stopReason2 = this.$w.getStopReason();
                    if (z) {
                        str2 = "通话已收尾，Android 已挂断";
                    } else {
                        str2 = "通话已收尾，Android 未确认挂断，已交还系统";
                    }
                    stopReason2.refine(CallRuntime.FAREWELL_ENDING, str2);
                }
                value = this.$w.getStopReason().getValue();
                if (value == null) {
                    value = "AI 已退出，电话由系统处理";
                }
                track = this.$w.getTrack();
                if (track != null) {
                    work = this.$w;
                    callRuntime = this.$this_runWork;
                    if (work.getTelecomActionIssued()) {
                        if (work.getAiActive()) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (callRuntime.getSettings().getState().getValue().getSummaryEnabled()) {
                        }
                        String id2 = work.getId();
                        String number2 = track.getNumber();
                        CallDirection direction2 = work.getDirection();
                        activeAt = work.getActiveAt();
                        if (activeAt != null) {
                            createdAt = activeAt.longValue();
                        } else {
                            createdAt = track.getCreatedAt();
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        List list2 = CollectionsKt.toList(work.getTranscript());
                        CallTaskBrief task2 = work.getTask();
                        CallAudioReport callAudioReportRecordReport2 = work.getMediaCounters().recordReport();
                        if (z3) {
                            summaryStatus = SummaryStatus.PENDING;
                        } else {
                            summaryStatus = SummaryStatus.NOT_REQUESTED;
                        }
                        BuildersKt__Builders_commonKt.launch$default(callRuntime.getScope(), null, null, new CallWorkRunKt$runWork$6$4$1(callRuntime, new CallRecord(id2, number2, direction2, createdAt, jCurrentTimeMillis2, value, list2, false, task2, callAudioReportRecordReport2, (CallSummary) null, summaryStatus, 1152, (DefaultConstructorMarker) null), z2, work, z3, null), 3, null);
                    }
                }
                if (this.$this_runWork.getWork() == this.$w) {
                    lockedDial = this.$this_runWork.getLockedDial();
                    if (lockedDial != null) {
                        if (lockedDial.getTicket() != this.$w.getLockedDialTicket()) {
                            lockedDial = null;
                        }
                        if (lockedDial != null) {
                            CallLockedDialKt.finishLockedDial(this.$this_runWork, lockedDial, value, false);
                        }
                    }
                    this.$this_runWork.setWork$app_release(null);
                    CallRuntime callRuntime7 = this.$this_runWork;
                    if (zBooleanValue) {
                        str = value;
                    } else {
                        str = value + "；音频恢复尚未确认";
                    }
                    callRuntime7.setDetail$app_release(str);
                    if (this.$w.getLockedDialTicket() != null) {
                        CallRuntime callRuntime8 = this.$this_runWork;
                        callRuntime8.setLockedDialDetail$app_release(callRuntime8.getDetail());
                    }
                    CallStandbyOpsKt.stopBackgroundStandbyIfUnneeded(this.$this_runWork);
                    if (this.$w.getTelecomActionIssued()) {
                        this.$this_runWork.getNotifications().clear();
                    } else {
                        track2 = this.$w.getTrack();
                        if ((track2 != null ? track2.getPhase() : null) == CallPhase.ACTIVE) {
                            this.$this_runWork.getNotifications().handoff();
                        } else {
                            this.$this_runWork.getNotifications().clear();
                        }
                    }
                    CallStateOpsKt.publish(this.$this_runWork);
                }
                CompletableDeferred<CallActionResult> result2 = this.$w.getResult();
                CallRuntime callRuntime9 = this.$this_runWork;
                detail = callRuntime9.getDetail();
                if (detail != null) {
                    value = detail;
                }
                result2.complete(callRuntime9.fail$app_release(value));
                return Boxing.boxBoolean(this.$w.getCleaned().complete(Boxing.boxBoolean(zBooleanValue)));
            } catch (Throwable th2) {
                CallWorkRunKt.releaseCallWakeLock(this.$this_runWork, this.$w);
                throw th2;
            }
        }
    }

    public static /* synthetic */ void acquireCallWakeLock$default(CallRuntime callRuntime, CallRuntime.Work work, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = CallStandbyPolicy.INSTANCE.activeWakeBudgetMs(work.getConfig().getMaxCallSeconds());
        }
        acquireCallWakeLock(callRuntime, work, j);
    }

    public static final void acquireCallWakeLock(CallRuntime callRuntime, CallRuntime.Work w, long j) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(w, "w");
        releaseCallWakeLock(callRuntime, w);
        try {
            Result.Companion companion = Result.INSTANCE;
            PowerManager powerManager = (PowerManager) callRuntime.getApp().getSystemService(PowerManager.class);
            if (powerManager == null) {
                return;
            }
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "Mika:ActiveCall");
            wakeLockNewWakeLock.setReferenceCounted(false);
            w.setWakeLock(wakeLockNewWakeLock);
            wakeLockNewWakeLock.acquire(j);
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            CallMediaOpsKt.debugMediaException(callRuntime, w, thM9752exceptionOrNullimpl);
        }
    }

    public static final void releaseCallWakeLock(CallRuntime callRuntime, CallRuntime.Work w) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(w, "w");
        PowerManager.WakeLock wakeLock = w.getWakeLock();
        if (wakeLock == null) {
            return;
        }
        w.setWakeLock(null);
        try {
            Result.Companion companion = Result.INSTANCE;
            if (wakeLock.isHeld()) {
                wakeLock.release();
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            CallMediaOpsKt.debugMediaException(callRuntime, w, thM9752exceptionOrNullimpl);
        }
    }

    public static final CallRuntime.Work cancelWork(CallRuntime callRuntime, String reason) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        CallRuntime.Work work = callRuntime.getWork();
        if (work == null) {
            return null;
        }
        work.getStopReason().record(reason);
        CallRuntime.Tracked track = work.getTrack();
        if (track != null) {
            track.setSuppressed(true);
        }
        Job job = work.getJob();
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        CallStateOpsKt.publish(callRuntime);
        return work;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallWorkRunKt$awaitCleanup$2, reason: invalid class name */
    /* JADX INFO: compiled from: CallWorkRun.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt$awaitCleanup$2", f = "CallWorkRun.kt", i = {}, l = {342}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ CallRuntime.Work $w;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CallRuntime.Work work, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$w = work;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$w, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$w.getCleaned().await(this);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object awaitCleanup(CallRuntime callRuntime, CallRuntime.Work work, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objWithTimeoutOrNull = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            if (work != null) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(work, null);
                anonymousClass1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(5000L, anonymousClass2, anonymousClass1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(z);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objWithTimeoutOrNull);
        if (!Intrinsics.areEqual(objWithTimeoutOrNull, Boxing.boxBoolean(true))) {
            z = false;
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object awaitResult(CallRuntime callRuntime, CallRuntime.Work work, Continuation<? super CallActionResult> continuation) {
        C08621 c08621;
        if (continuation instanceof C08621) {
            c08621 = (C08621) continuation;
            if ((c08621.label & Integer.MIN_VALUE) != 0) {
                c08621.label -= Integer.MIN_VALUE;
            } else {
                c08621 = new C08621(continuation);
            }
        } else {
            c08621 = new C08621(continuation);
        }
        Object objAwait = c08621.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08621.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objAwait);
                CompletableDeferred<CallActionResult> result = work.getResult();
                c08621.L$0 = callRuntime;
                c08621.L$1 = work;
                c08621.label = 1;
                objAwait = result.await(c08621);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                work = (CallRuntime.Work) c08621.L$1;
                callRuntime = (CallRuntime) c08621.L$0;
                ResultKt.throwOnFailure(objAwait);
            }
            return (CallActionResult) objAwait;
        } catch (CancellationException e) {
            if (!work.getTelecomActionIssued() && !work.getAutomatic() && callRuntime.getWork() == work) {
                cancelWork(callRuntime, "操作已取消，电话由系统处理");
            }
            throw e;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallWorkRunKt$waitFor$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallWorkRun.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt$waitFor$2", f = "CallWorkRun.kt", i = {}, l = {352}, m = "invokeSuspend", n = {}, s = {})
    static final class C08692 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Function0<Boolean> $test;
        final /* synthetic */ CallRuntime $this_waitFor;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08692(CallRuntime callRuntime, Function0<Boolean> function0, Continuation<? super C08692> continuation) {
            super(2, continuation);
            this.$this_waitFor = callRuntime;
            this.$test = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08692(this.$this_waitFor, this.$test, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C08692) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallWorkRunKt$waitFor$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: CallWorkRun.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt$waitFor$2$1", f = "CallWorkRun.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Long, Continuation<? super Boolean>, Object> {
            final /* synthetic */ Function0<Boolean> $test;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Function0<Boolean> function0, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$test = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$test, continuation);
            }

            public final Object invoke(long j, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Boolean> continuation) {
                return invoke(l.longValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.$test.invoke();
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.first(this.$this_waitFor.getChanges$app_release(), new AnonymousClass1(this.$test, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object waitFor(CallRuntime callRuntime, long j, Function0<Boolean> function0, Continuation<? super Boolean> continuation) {
        C08681 c08681;
        if (continuation instanceof C08681) {
            c08681 = (C08681) continuation;
            if ((c08681.label & Integer.MIN_VALUE) != 0) {
                c08681.label -= Integer.MIN_VALUE;
            } else {
                c08681 = new C08681(continuation);
            }
        } else {
            c08681 = new C08681(continuation);
        }
        Object objWithTimeoutOrNull = c08681.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08681.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            C08692 c08692 = new C08692(callRuntime, function0, null);
            c08681.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, c08692, c08681);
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
}
