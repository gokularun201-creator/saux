package com.wangzan101.mika.calls;

import android.app.KeyguardManager;
import android.os.PowerManager;
import android.os.SystemClock;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: CallLockedDial.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a.\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\b\u001a\u001a\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\u000b\u001a\f\u0010\f\u001a\u00020\r*\u00020\u0002H\u0000\u001a\u0018\u0010\u000e\u001a\u00020\r*\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0000\u001a\u0014\u0010\u0011\u001a\u00020\r*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\u001a\u001a\u0010\u0012\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0080@¢\u0006\u0002\u0010\u0014\u001a\u0014\u0010\u0015\u001a\u00020\u0016*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\u001a&\u0010\u0017\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\rH\u0000\u001a\u0014\u0010\u001a\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001cH\u0000¨\u0006\u001d"}, d2 = {"queueLockedDial", "Lcom/wangzan101/mika/calls/CallActionResult;", "Lcom/wangzan101/mika/calls/CallRuntime;", "number", "", "simId", "task", "Lcom/wangzan101/mika/calls/CallTaskBrief;", "(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/calls/CallTaskBrief;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelLockedDial", "requestId", "(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "secureDeviceLock", "", "lockedDialIdle", "pending", "Lcom/wangzan101/mika/calls/CallRuntime$PendingLockedDial;", "lockedDialEligible", "observeLockedDial", "", "(Lcom/wangzan101/mika/calls/CallRuntime;Lcom/wangzan101/mika/calls/CallRuntime$PendingLockedDial;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remainingSeconds", "", "finishLockedDial", HelperHandoff.KEY_REASON, "cancelUnplacedWork", "validateLockedDial", "w", "Lcom/wangzan101/mika/calls/CallRuntime$Work;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallLockedDialKt {

    /* JADX INFO: compiled from: CallLockedDial.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LockedDialGate.Rejection.values().length];
            try {
                iArr[LockedDialGate.Rejection.EXPIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallLockedDialKt$observeLockedDial$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallLockedDial.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallLockedDialKt", f = "CallLockedDial.kt", i = {0, 0}, l = {118}, m = "observeLockedDial", n = {"$this$observeLockedDial", "pending"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallLockedDialKt.observeLockedDial(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallLockedDialKt$queueLockedDial$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallLockedDial.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallLockedDialKt$queueLockedDial$2", f = "CallLockedDial.kt", i = {0, 0, 1, 1}, l = {29, 30}, m = "invokeSuspend", n = {"snapshot", "normalized", "snapshot", "normalized"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C08372 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ String $number;
        final /* synthetic */ String $simId;
        final /* synthetic */ CallTaskBrief $task;
        final /* synthetic */ CallRuntime $this_queueLockedDial;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08372(CallRuntime callRuntime, CallTaskBrief callTaskBrief, String str, String str2, Continuation<? super C08372> continuation) {
            super(1, continuation);
            this.$this_queueLockedDial = callRuntime;
            this.$task = callTaskBrief;
            this.$number = str;
            this.$simId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08372(this.$this_queueLockedDial, this.$task, this.$number, this.$simId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08372) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:50:0x0100  */
        /* JADX WARN: Code duplicated, block: B:52:0x0109  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CallTaskBrief callTaskBrief;
            String str;
            Object objWithContext;
            String str2;
            CallTaskBrief callTaskBrief2;
            Object objM9749constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    str = (String) this.L$1;
                    callTaskBrief = (CallTaskBrief) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = (String) this.L$1;
                    callTaskBrief2 = (CallTaskBrief) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                }
                if (!((Boolean) objWithContext).booleanValue()) {
                    return this.$this_queueLockedDial.fail$app_release("系统通话管理权限不可用");
                }
                if (CallStandbyOpsKt.interactiveForeground(this.$this_queueLockedDial) || !CallStandbyOpsKt.userUnlocked(this.$this_queueLockedDial) || !CallLockedDialKt.secureDeviceLock(this.$this_queueLockedDial)) {
                    return this.$this_queueLockedDial.fail$app_release("请在手机解锁时确认安排锁屏拨出");
                }
                String strPrerequisite$default = CallStateOpsKt.prerequisite$default(this.$this_queueLockedDial, false, null, 3, null);
                if (strPrerequisite$default != null) {
                    return this.$this_queueLockedDial.fail$app_release(strPrerequisite$default);
                }
                if (this.$this_queueLockedDial.getLockedDial() != null || !CallLockedDialKt.lockedDialIdle$default(this.$this_queueLockedDial, null, 1, null)) {
                    return this.$this_queueLockedDial.fail$app_release("已有拨号安排或通话，未安排拨号");
                }
                CallConfig value = this.$this_queueLockedDial.getSettings().getState().getValue();
                CallPolicy callPolicy = CallPolicy.INSTANCE;
                List<CallRuntime.CarrierSim> sims$app_release = this.$this_queueLockedDial.getSims$app_release();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sims$app_release, 10));
                Iterator<T> it = sims$app_release.iterator();
                while (it.hasNext()) {
                    arrayList.add(((CallRuntime.CarrierSim) it.next()).getInfo());
                }
                CallSim callSimChooseOutgoingSim = callPolicy.chooseOutgoingSim(arrayList, this.$simId, value.getDefaultOutgoingSimId());
                if (callSimChooseOutgoingSim == null) {
                    return this.$this_queueLockedDial.fail$app_release((this.$simId != null || value.getDefaultOutgoingSimId() == null) ? "请选择一张有效的 SIM，或明确选择可用的系统默认 SIM" : "保存的默认拨号 SIM 已不可用，请重新选择");
                }
                boolean z = false;
                Object obj2 = null;
                for (Object obj3 : this.$this_queueLockedDial.getSims$app_release()) {
                    if (Intrinsics.areEqual(((CallRuntime.CarrierSim) obj3).getInfo().getId(), callSimChooseOutgoingSim.getId())) {
                        if (z) {
                            throw new IllegalArgumentException("Collection contains more than one matching element.");
                        }
                        z = true;
                        obj2 = obj3;
                    }
                }
                if (!z) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                CallRuntime.CarrierSim carrierSim = (CallRuntime.CarrierSim) obj2;
                if (!CallStandbyService.INSTANCE.notificationsAvailable$app_release(this.$this_queueLockedDial.getApp(), true)) {
                    return this.$this_queueLockedDial.fail$app_release("请允许后台待命通知，以便取消锁屏拨出");
                }
                LockedDialGate.Ticket ticketArm = this.$this_queueLockedDial.getLockedDialGate().arm(str2, callSimChooseOutgoingSim.getId(), callTaskBrief2);
                if (ticketArm == null) {
                    return this.$this_queueLockedDial.fail$app_release("未能安排本次锁屏拨出");
                }
                CallRuntime.PendingLockedDial pendingLockedDial = new CallRuntime.PendingLockedDial(ticketArm, value, carrierSim, this.$this_queueLockedDial.getSettings().getCredentialsRevision$app_release().getValue().longValue());
                this.$this_queueLockedDial.setLockedDial$app_release(pendingLockedDial);
                this.$this_queueLockedDial.setLockedDialDetail$app_release("已安排锁屏拨出，请在 45 秒内锁屏");
                CallRuntime callRuntime = this.$this_queueLockedDial;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Object systemService = callRuntime.getApp().getSystemService(PowerManager.class);
                    if (systemService == null) {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, "Mika:LockedDial");
                    wakeLockNewWakeLock.setReferenceCounted(false);
                    wakeLockNewWakeLock.acquire(RangesKt.coerceIn((ticketArm.getExpiresAtMs() - SystemClock.elapsedRealtime()) + 1000, 1L, 46000L));
                    objM9749constructorimpl = Result.m9749constructorimpl(wakeLockNewWakeLock);
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = null;
                    }
                    pendingLockedDial.setWakeLock((PowerManager.WakeLock) objM9749constructorimpl);
                    if (pendingLockedDial.getWakeLock() == null) {
                        CallLockedDialKt.finishLockedDial$default(this.$this_queueLockedDial, pendingLockedDial, "无法保持锁屏拨号确认窗口，未安排拨号", false, 4, null);
                        CallRuntime callRuntime2 = this.$this_queueLockedDial;
                        String lockedDialDetail = callRuntime2.getLockedDialDetail();
                        if (lockedDialDetail == null) {
                            lockedDialDetail = "";
                        }
                        return callRuntime2.fail$app_release(lockedDialDetail);
                    }
                    if (this.$this_queueLockedDial.getStandbyService() == null && !CallStandbyOpsKt.requestCallForegroundService(this.$this_queueLockedDial, false)) {
                        CallRuntime callRuntime3 = this.$this_queueLockedDial;
                        String lockedDialDetail2 = callRuntime3.getLockedDialDetail();
                        if (lockedDialDetail2 == null) {
                            lockedDialDetail2 = "后台电话服务未启动";
                        }
                        return callRuntime3.fail$app_release(lockedDialDetail2);
                    }
                    pendingLockedDial.setJob(BuildersKt__Builders_commonKt.launch$default(this.$this_queueLockedDial.getScope(), null, CoroutineStart.LAZY, new AnonymousClass5(this.$this_queueLockedDial, pendingLockedDial, null), 1, null));
                    Job job = pendingLockedDial.getJob();
                    if (job != null) {
                        Boxing.boxBoolean(job.start());
                    }
                    CallStateOpsKt.publish(this.$this_queueLockedDial);
                    if (this.$this_queueLockedDial.getLockedDial() == pendingLockedDial) {
                        return this.$this_queueLockedDial.ok$app_release("已安排一次锁屏拨出；Android 尚未拨号");
                    }
                    CallRuntime callRuntime4 = this.$this_queueLockedDial;
                    String lockedDialDetail3 = callRuntime4.getLockedDialDetail();
                    if (lockedDialDetail3 == null) {
                        lockedDialDetail3 = "本次锁屏拨出未安排";
                    }
                    return callRuntime4.fail$app_release(lockedDialDetail3);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            } else {
                ResultKt.throwOnFailure(obj);
                if (!CallStandbyOpsKt.interactiveForeground(this.$this_queueLockedDial) || !CallStandbyOpsKt.userUnlocked(this.$this_queueLockedDial)) {
                    return this.$this_queueLockedDial.fail$app_release("请解锁手机并在电话页面确认本次拨号");
                }
                if (!CallLockedDialKt.secureDeviceLock(this.$this_queueLockedDial)) {
                    return this.$this_queueLockedDial.fail$app_release("请先为手机设置 PIN、图案或密码锁");
                }
                if (this.$this_queueLockedDial.getLockedDial() != null) {
                    return this.$this_queueLockedDial.fail$app_release("已有一次锁屏拨出，请先取消");
                }
                try {
                    CallTaskBrief callTaskBriefValidatedSnapshot = this.$task.validatedSnapshot();
                    String strPrerequisite$default2 = CallStateOpsKt.prerequisite$default(this.$this_queueLockedDial, false, null, 3, null);
                    if (strPrerequisite$default2 != null) {
                        return this.$this_queueLockedDial.fail$app_release(strPrerequisite$default2);
                    }
                    String strOutgoingNumber = CallPolicy.INSTANCE.outgoingNumber(this.$number);
                    if (strOutgoingNumber == null) {
                        return this.$this_queueLockedDial.fail$app_release("仅支持普通号码，不支持紧急号码、短号或控制代码");
                    }
                    if (!Intrinsics.areEqual(CallStateOpsKt.isEmergency(this.$this_queueLockedDial, strOutgoingNumber), Boxing.boxBoolean(false))) {
                        return this.$this_queueLockedDial.fail$app_release("紧急号码或无法确认安全的号码不能拨打");
                    }
                    if (!CallLockedDialKt.lockedDialIdle$default(this.$this_queueLockedDial, null, 1, null)) {
                        return this.$this_queueLockedDial.fail$app_release("已有通话或无法确认空闲，未安排拨号");
                    }
                    this.L$0 = callTaskBriefValidatedSnapshot;
                    this.L$1 = strOutgoingNumber;
                    this.label = 1;
                    if (CallStateOpsKt.readSims(this.$this_queueLockedDial, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    callTaskBrief = callTaskBriefValidatedSnapshot;
                    str = strOutgoingNumber;
                } catch (IllegalArgumentException e) {
                    CallRuntime callRuntime5 = this.$this_queueLockedDial;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "本次拨打交代无效";
                    }
                    return callRuntime5.fail$app_release(message);
                }
            }
            this.L$0 = callTaskBrief;
            this.L$1 = str;
            this.label = 2;
            objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C01342(this.$this_queueLockedDial, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            callTaskBrief2 = callTaskBrief;
            if (!((Boolean) objWithContext).booleanValue()) {
                return this.$this_queueLockedDial.fail$app_release("系统通话管理权限不可用");
            }
            if (CallStandbyOpsKt.interactiveForeground(this.$this_queueLockedDial)) {
            }
            return this.$this_queueLockedDial.fail$app_release("请在手机解锁时确认安排锁屏拨出");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallLockedDialKt$queueLockedDial$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: CallLockedDial.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.calls.CallLockedDialKt$queueLockedDial$2$2", f = "CallLockedDial.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01342 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ CallRuntime $this_queueLockedDial;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01342(CallRuntime callRuntime, Continuation<? super C01342> continuation) {
                super(2, continuation);
                this.$this_queueLockedDial = callRuntime;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01342(this.$this_queueLockedDial, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((C01342) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.$this_queueLockedDial.getAccess().ready());
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallLockedDialKt$queueLockedDial$2$5, reason: invalid class name */
        /* JADX INFO: compiled from: CallLockedDial.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.calls.CallLockedDialKt$queueLockedDial$2$5", f = "CallLockedDial.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CallRuntime.PendingLockedDial $pending;
            final /* synthetic */ CallRuntime $this_queueLockedDial;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(CallRuntime callRuntime, CallRuntime.PendingLockedDial pendingLockedDial, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.$this_queueLockedDial = callRuntime;
                this.$pending = pendingLockedDial;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.$this_queueLockedDial, this.$pending, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (CallLockedDialKt.observeLockedDial(this.$this_queueLockedDial, this.$pending, this) == coroutine_suspended) {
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
    }

    public static final Object queueLockedDial(CallRuntime callRuntime, String str, String str2, CallTaskBrief callTaskBrief, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08372(callRuntime, callTaskBrief, str, str2, null), continuation);
    }

    public static /* synthetic */ Object queueLockedDial$default(CallRuntime callRuntime, String str, String str2, CallTaskBrief callTaskBrief, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return queueLockedDial(callRuntime, str, str2, callTaskBrief, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallLockedDialKt$cancelLockedDial$2, reason: invalid class name */
    /* JADX INFO: compiled from: CallLockedDial.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallLockedDialKt$cancelLockedDial$2", f = "CallLockedDial.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ String $requestId;
        final /* synthetic */ CallRuntime $this_cancelLockedDial;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CallRuntime callRuntime, String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$this_cancelLockedDial = callRuntime;
            this.$requestId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_cancelLockedDial, this.$requestId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CallRuntime.PendingLockedDial lockedDial = this.$this_cancelLockedDial.getLockedDial();
            if (lockedDial != null) {
                if (!Intrinsics.areEqual(lockedDial.getTicket().getId(), this.$requestId)) {
                    lockedDial = null;
                }
                CallRuntime.PendingLockedDial pendingLockedDial = lockedDial;
                if (pendingLockedDial != null) {
                    CallLockedDialKt.finishLockedDial$default(this.$this_cancelLockedDial, pendingLockedDial, "已取消本次锁屏拨出", false, 4, null);
                    return this.$this_cancelLockedDial.ok$app_release("已取消本次锁屏拨出");
                }
            }
            return this.$this_cancelLockedDial.fail$app_release("该锁屏拨出已结束或已提交系统");
        }
    }

    public static final Object cancelLockedDial(CallRuntime callRuntime, String str, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new AnonymousClass2(callRuntime, str, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public static final boolean secureDeviceLock(CallRuntime callRuntime) {
        Object objM9749constructorimpl;
        boolean z;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            KeyguardManager keyguardManager = (KeyguardManager) callRuntime.getApp().getSystemService(KeyguardManager.class);
            if (keyguardManager != null) {
                z = true;
                if (!keyguardManager.isDeviceSecure()) {
                    z = false;
                }
            } else {
                z = false;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    public static /* synthetic */ boolean lockedDialIdle$default(CallRuntime callRuntime, CallRuntime.PendingLockedDial pendingLockedDial, int i, Object obj) {
        if ((i & 1) != 0) {
            pendingLockedDial = null;
        }
        return lockedDialIdle(callRuntime, pendingLockedDial);
    }

    public static final boolean lockedDialIdle(CallRuntime callRuntime, CallRuntime.PendingLockedDial pendingLockedDial) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        if (callRuntime.getWork() != null) {
            if (pendingLockedDial == null) {
                return false;
            }
            CallRuntime.Work work = callRuntime.getWork();
            if ((work != null ? work.getLockedDialTicket() : null) != pendingLockedDial.getTicket()) {
                return false;
            }
        }
        return CallStateOpsKt.liveCalls(callRuntime).isEmpty() && Intrinsics.areEqual((Object) CallStateOpsKt.managedCallPresent(callRuntime), (Object) false);
    }

    public static final boolean lockedDialEligible(CallRuntime callRuntime, CallRuntime.PendingLockedDial pending) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(pending, "pending");
        if (CallStandbyOpsKt.userUnlocked(callRuntime) && secureDeviceLock(callRuntime)) {
            return (callRuntime.getStandbyService() != null || callRuntime.getStandbyStarting()) && callRuntime.getSettings().getState().getValue().getAudioMode() == pending.getConfig().getAudioMode() && callRuntime.getSettings().getCredentialsRevision$app_release().getValue().longValue() == pending.getCredentialsRevision() && CallStateOpsKt.prerequisite$default(callRuntime, true, null, 2, null) == null && CallStandbyService.Companion.notificationsAvailable$app_release$default(CallStandbyService.INSTANCE, callRuntime.getApp(), false, 2, null) && lockedDialIdle(callRuntime, pending);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0079  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:48:0x010b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0126  */
    /* JADX WARN: Code duplicated, block: B:55:0x012c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0142 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0140 -> B:59:0x0143). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object observeLockedDial(com.wangzan101.mika.calls.CallRuntime r22, com.wangzan101.mika.calls.CallRuntime.PendingLockedDial r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.CallLockedDialKt.observeLockedDial(com.wangzan101.mika.calls.CallRuntime, com.wangzan101.mika.calls.CallRuntime$PendingLockedDial, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final int remainingSeconds(CallRuntime callRuntime, CallRuntime.PendingLockedDial pending) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(pending, "pending");
        return (int) ((RangesKt.coerceAtLeast(pending.getTicket().getExpiresAtMs() - SystemClock.elapsedRealtime(), 0L) + 999) / 1000);
    }

    public static /* synthetic */ void finishLockedDial$default(CallRuntime callRuntime, CallRuntime.PendingLockedDial pendingLockedDial, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        finishLockedDial(callRuntime, pendingLockedDial, str, z);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    public static final void finishLockedDial(CallRuntime callRuntime, CallRuntime.PendingLockedDial pending, String reason, boolean z) {
        CallRuntime.Work work;
        Unit unit;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(pending, "pending");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (callRuntime.getLockedDial() != pending) {
            return;
        }
        callRuntime.setLockedDial$app_release(null);
        callRuntime.getLockedDialGate().cancel(pending.getTicket());
        Job job = pending.getJob();
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PowerManager.WakeLock wakeLock = pending.getWakeLock();
            if (wakeLock == null) {
                unit = null;
            } else {
                if (!wakeLock.isHeld()) {
                    wakeLock = null;
                }
                if (wakeLock != null) {
                    wakeLock.release();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
            }
            Result.m9749constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        pending.setWakeLock(null);
        callRuntime.setLockedDialDetail$app_release(reason);
        if (z && (work = callRuntime.getWork()) != null && work.getLockedDialTicket() == pending.getTicket() && !work.getPlaced()) {
            CallWorkRunKt.cancelWork(callRuntime, reason);
        }
        CallStandbyOpsKt.stopBackgroundStandbyIfUnneeded(callRuntime);
        CallStateOpsKt.publish(callRuntime);
    }

    public static final void validateLockedDial(final CallRuntime callRuntime, CallRuntime.Work w) throws CallRuntime.CallProblem {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(w, "w");
        LockedDialGate.Ticket lockedDialTicket = w.getLockedDialTicket();
        if (lockedDialTicket == null) {
            return;
        }
        final CallRuntime.PendingLockedDial lockedDial = callRuntime.getLockedDial();
        if (lockedDial != null) {
            if (lockedDial.getTicket() != lockedDialTicket || !lockedDial.getClaimed()) {
                lockedDial = null;
            }
            if (lockedDial != null) {
                LockedDialGate.Rejection rejectionSubmissionRejection = callRuntime.getLockedDialGate().submissionRejection(lockedDialTicket, new Function0() { // from class: com.wangzan101.mika.calls.CallLockedDialKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(CallLockedDialKt.validateLockedDial$lambda$5(callRuntime, lockedDial));
                    }
                });
                int i = rejectionSubmissionRejection == null ? -1 : WhenMappings.$EnumSwitchMapping$0[rejectionSubmissionRejection.ordinal()];
                if (i != -1) {
                    if (i == 1) {
                        throw new CallRuntime.CallProblem("锁屏拨出安排已过期，未拨号");
                    }
                    throw new CallRuntime.CallProblem("手机已解锁或通话条件变化，未执行锁屏拨出");
                }
                return;
            }
        }
        throw new CallRuntime.CallProblem("锁屏拨出已取消，未拨号");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean validateLockedDial$lambda$5(CallRuntime callRuntime, CallRuntime.PendingLockedDial pendingLockedDial) {
        return callRuntime.getStandbyService() != null && lockedDialEligible(callRuntime, pendingLockedDial) && CallStandbyOpsKt.keyguardLocked(callRuntime);
    }
}
