package com.wangzan101.mika.calls;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: TelecomMuteLease.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000\u001a8\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0080@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"shellAudioStopDiagnostic", "", HelperHandoff.KEY_REASON, "awaitTelecomMuteBaseline", "Lcom/wangzan101/mika/calls/TelecomMuteLease;", "isCurrent", "Lkotlin/Function0;", "", "nowMs", "", "sample", "Lcom/wangzan101/mika/calls/TelecomMuteBaseline;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TelecomMuteLeaseKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.TelecomMuteLeaseKt$awaitTelecomMuteBaseline$1, reason: invalid class name */
    /* JADX INFO: compiled from: TelecomMuteLease.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.TelecomMuteLeaseKt", f = "TelecomMuteLease.kt", i = {}, l = {121}, m = "awaitTelecomMuteBaseline", n = {}, s = {})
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
            return TelecomMuteLeaseKt.awaitTelecomMuteBaseline(null, null, null, this);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r4.equals("Helper released.") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        if (r4.equals("Call audio owner died.") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        return "内置助手已释放电话音频，电话由系统处理";
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0043, code lost:
    
        if (r4.equals("Cellular audio ended.") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0059, code lost:
    
        if (r4.equals("Cellular audio mode ended.") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
    
        return "运营商通话音频模式已结束，电话由系统处理";
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String shellAudioStopDiagnostic(java.lang.String r4) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.TelecomMuteLeaseKt.shellAudioStopDiagnostic(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object awaitTelecomMuteBaseline(Function0<Boolean> function0, Function0<Long> function1, Function0<TelecomMuteBaseline> function2, Continuation<? super TelecomMuteLease> continuation) {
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
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(function0, function2, new Ref.BooleanRef(), new Ref.ObjectRef(), new Ref.ObjectRef(), function1, null);
            anonymousClass1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(1500L, anonymousClass2, anonymousClass1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        TelecomMuteLease telecomMuteLease = (TelecomMuteLease) objWithTimeoutOrNull;
        if (telecomMuteLease != null) {
            return telecomMuteLease;
        }
        throw new CallMediaFailure("Android 通话音频或原有静音状态未稳定，AI 未接入音频");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.TelecomMuteLeaseKt$awaitTelecomMuteBaseline$2, reason: invalid class name */
    /* JADX INFO: compiled from: TelecomMuteLease.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/TelecomMuteLease;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.TelecomMuteLeaseKt$awaitTelecomMuteBaseline$2", f = "TelecomMuteLease.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TelecomMuteLease>, Object> {
        final /* synthetic */ Function0<Boolean> $isCurrent;
        final /* synthetic */ Function0<Long> $nowMs;
        final /* synthetic */ Ref.BooleanRef $observedMutedBaseline;
        final /* synthetic */ Ref.ObjectRef<TelecomMuteBaseline> $previous;
        final /* synthetic */ Function0<TelecomMuteBaseline> $sample;
        final /* synthetic */ Ref.ObjectRef<Long> $stableSince;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Function0<Boolean> function0, Function0<TelecomMuteBaseline> function1, Ref.BooleanRef booleanRef, Ref.ObjectRef<Long> objectRef, Ref.ObjectRef<TelecomMuteBaseline> objectRef2, Function0<Long> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$isCurrent = function0;
            this.$sample = function1;
            this.$observedMutedBaseline = booleanRef;
            this.$stableSince = objectRef;
            this.$previous = objectRef2;
            this.$nowMs = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$isCurrent, this.$sample, this.$observedMutedBaseline, this.$stableSince, this.$previous, this.$nowMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TelecomMuteLease> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r6v0, types: [T, java.lang.Long] */
        /* JADX WARN: Type inference failed for: r8v8, types: [T, com.wangzan101.mika.calls.TelecomMuteBaseline, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CallMediaFailure {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            while (this.$isCurrent.invoke().booleanValue()) {
                TelecomMuteBaseline telecomMuteBaselineInvoke = this.$sample.invoke();
                if (this.$observedMutedBaseline.element && (Intrinsics.areEqual(telecomMuteBaselineInvoke.getTelecomMuted(), Boxing.boxBoolean(false)) || Intrinsics.areEqual(telecomMuteBaselineInvoke.getHardwareMuted(), Boxing.boxBoolean(false)))) {
                    throw new CallMediaFailure("接管前通话静音已解除，AI 未接入音频");
                }
                if (Intrinsics.areEqual(telecomMuteBaselineInvoke.getTelecomMuted(), Boxing.boxBoolean(true)) && Intrinsics.areEqual(telecomMuteBaselineInvoke.getHardwareMuted(), Boxing.boxBoolean(true))) {
                    this.$observedMutedBaseline.element = true;
                }
                TelecomMuteLease telecomMuteLeaseFromBaseline = TelecomMuteLease.INSTANCE.fromBaseline(telecomMuteBaselineInvoke.getTelecomMuted(), telecomMuteBaselineInvoke.getHardwareMuted());
                if (!telecomMuteBaselineInvoke.getCellularModeReady() || telecomMuteLeaseFromBaseline == null) {
                    this.$stableSince.element = null;
                    this.$previous.element = null;
                } else {
                    long jLongValue = this.$nowMs.invoke().longValue();
                    if (!Intrinsics.areEqual(this.$previous.element, telecomMuteBaselineInvoke) || this.$stableSince.element == null) {
                        this.$stableSince.element = Boxing.boxLong(jLongValue);
                    }
                    this.$previous.element = telecomMuteBaselineInvoke;
                    Long l = this.$stableSince.element;
                    if (jLongValue - (l != null ? l.longValue() : jLongValue) >= 250) {
                        return telecomMuteLeaseFromBaseline;
                    }
                }
                this.label = 1;
                if (DelayKt.delay(25L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new CallMediaFailure("通话身份或音频助手已变化，AI 未接入音频");
        }
    }
}
