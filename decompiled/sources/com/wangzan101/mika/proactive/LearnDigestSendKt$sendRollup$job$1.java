package com.wangzan101.mika.proactive;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.proactive.DayResult;
import com.wangzan101.mika.core.proactive.DigestPool;
import com.wangzan101.mika.core.proactive.TriageConsent;
import java.time.ZoneId;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: LearnDigestSend.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.proactive.LearnDigestSendKt$sendRollup$job$1", f = "LearnDigestSend.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class LearnDigestSendKt$sendRollup$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<DayResult.Done, String> $apply;
    final /* synthetic */ TriageConsent $consented;
    final /* synthetic */ String $lang;
    final /* synthetic */ ChatModel $model;
    final /* synthetic */ DigestPool $pool;
    final /* synthetic */ Function4<ChatModel, String, ZoneId, Continuation<? super DayResult>, Object> $request;
    final /* synthetic */ LearnRunner $this_sendRollup;
    final /* synthetic */ Function0<Unit> $tried;
    final /* synthetic */ String $what;
    final /* synthetic */ ZoneId $z;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    LearnDigestSendKt$sendRollup$job$1(Function4<? super ChatModel, ? super String, ? super ZoneId, ? super Continuation<? super DayResult>, ? extends Object> function4, ChatModel chatModel, String str, ZoneId zoneId, LearnRunner learnRunner, String str2, DigestPool digestPool, Function1<? super DayResult.Done, String> function1, Function0<Unit> function0, TriageConsent triageConsent, Continuation<? super LearnDigestSendKt$sendRollup$job$1> continuation) {
        super(2, continuation);
        this.$request = function4;
        this.$model = chatModel;
        this.$lang = str;
        this.$z = zoneId;
        this.$this_sendRollup = learnRunner;
        this.$what = str2;
        this.$pool = digestPool;
        this.$apply = function1;
        this.$tried = function0;
        this.$consented = triageConsent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LearnDigestSendKt$sendRollup$job$1 learnDigestSendKt$sendRollup$job$1 = new LearnDigestSendKt$sendRollup$job$1(this.$request, this.$model, this.$lang, this.$z, this.$this_sendRollup, this.$what, this.$pool, this.$apply, this.$tried, this.$consented, continuation);
        learnDigestSendKt$sendRollup$job$1.L$0 = obj;
        return learnDigestSendKt$sendRollup$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LearnDigestSendKt$sendRollup$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0218 A[Catch: Exception -> 0x0237, CancellationException -> 0x028d, TRY_LEAVE, TryCatch #6 {CancellationException -> 0x028d, Exception -> 0x0237, blocks: (B:27:0x00a2, B:29:0x00ac, B:44:0x010a, B:47:0x0115, B:49:0x011d, B:51:0x0121, B:55:0x017f, B:54:0x0172, B:56:0x019f, B:58:0x01a3, B:60:0x01bf, B:61:0x01c4, B:62:0x01ee, B:64:0x01f6, B:65:0x0212, B:66:0x0217, B:43:0x0100, B:67:0x0218), top: B:84:0x00a2 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Exception e;
        DayResult.Failed failed;
        Object objM9749constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                try {
                    Function4<ChatModel, String, ZoneId, Continuation<? super DayResult>, Object> function4 = this.$request;
                    ChatModel chatModel = this.$model;
                    String str = this.$lang;
                    ZoneId zoneId = this.$z;
                    this.L$0 = coroutineScope2;
                    this.label = 1;
                    Object objInvoke = function4.invoke(chatModel, str, zoneId, this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope = coroutineScope2;
                    obj = objInvoke;
                } catch (Exception e2) {
                    coroutineScope = coroutineScope2;
                    e = e2;
                    this.$this_sendRollup.getLog$app_release().invoke(this.$what + " request failed: " + e.getClass().getSimpleName());
                    failed = new DayResult.Failed(false, 1, null);
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e3) {
                    e = e3;
                    this.$this_sendRollup.getLog$app_release().invoke(this.$what + " request failed: " + e.getClass().getSimpleName());
                    failed = new DayResult.Failed(false, 1, null);
                }
            }
            failed = (DayResult) obj;
            if (this.$this_sendRollup.getInFlight() != JobKt.getJob(coroutineScope.getCoroutineContext())) {
                return Unit.INSTANCE;
            }
            this.$this_sendRollup.setInFlight$app_release(null);
            this.$this_sendRollup.getSlot().release(this.$this_sendRollup);
            this.$this_sendRollup.setDayInFlight$app_release(null);
            this.$this_sendRollup.setSpanInFlight$app_release(null);
            try {
                if (this.$this_sendRollup.getDigestPool() == this.$pool) {
                    LearnRunner learnRunner = this.$this_sendRollup;
                    TriageConsent triageConsent = this.$consented;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        if (!learnRunner.getOn$app_release().invoke().booleanValue() || !learnRunner.getDigest$app_release().invoke().booleanValue() || !Intrinsics.areEqual(learnRunner.getConsent$app_release().invoke(), triageConsent) || !triageConsent.covers(learnRunner.getHooks().getTarget().invoke())) {
                            z = false;
                        }
                        objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(z));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = boolBoxBoolean;
                    }
                    if (!((Boolean) objM9749constructorimpl).booleanValue()) {
                        this.$this_sendRollup.getLog$app_release().invoke(this.$what + " dropped: switch or consent changed");
                    } else if (failed instanceof DayResult.Done) {
                        String strInvoke = this.$apply.invoke((DayResult.Done) failed);
                        LearnDigestOpsKt.saveDigest(this.$this_sendRollup, this.$pool);
                        this.$this_sendRollup.setFailures$app_release(0);
                        this.$this_sendRollup.setHoldUntilMs$app_release(0L);
                        String strJoinToString$default = CollectionsKt.joinToString$default(((DayResult.Done) failed).getDropped().entrySet(), ",", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.proactive.LearnDigestSendKt$sendRollup$job$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return LearnDigestSendKt$sendRollup$job$1.invokeSuspend$lambda$1((Map.Entry) obj2);
                            }
                        }, 30, null);
                        this.$this_sendRollup.getLog$app_release().invoke(this.$what + ": " + strInvoke + (strJoinToString$default.length() == 0 ? "" : ", dropped " + strJoinToString$default));
                    } else if (failed instanceof DayResult.Failed) {
                        LearnRunner learnRunner2 = this.$this_sendRollup;
                        LearnDistillKt.failed(learnRunner2, learnRunner2.getClock$app_release().invoke().longValue());
                        if (!((DayResult.Failed) failed).getUnreachable()) {
                            this.$tried.invoke();
                        }
                        this.$this_sendRollup.getLog$app_release().invoke(this.$what + " failed: unreachable=" + ((DayResult.Failed) failed).getUnreachable());
                    } else {
                        if (!Intrinsics.areEqual(failed, DayResult.BudgetExhausted.INSTANCE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        LearnRunner learnRunner3 = this.$this_sendRollup;
                        learnRunner3.setBudgetOutDay$app_release(Boxing.boxLong(LearnPoolOpsKt.dayOf(learnRunner3, learnRunner3.getClock$app_release().invoke().longValue())));
                    }
                } else {
                    this.$this_sendRollup.getLog$app_release().invoke(this.$what + " dropped: switch or consent changed");
                }
            } catch (CancellationException e4) {
                throw e4;
            } catch (Exception e5) {
                this.$this_sendRollup.getLog$app_release().invoke(this.$what + " apply failed: " + e5.getClass().getSimpleName());
                LearnRunner learnRunner4 = this.$this_sendRollup;
                LearnDistillKt.failed(learnRunner4, learnRunner4.getClock$app_release().invoke().longValue());
                this.$tried.invoke();
            }
            this.$this_sendRollup.getSlot().wakeOthers(this.$this_sendRollup);
            LearnDistillKt.evaluate(this.$this_sendRollup);
            return Unit.INSTANCE;
        } catch (CancellationException e6) {
            throw e6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$1(Map.Entry entry) {
        return entry.getKey() + "=" + entry.getValue();
    }
}
