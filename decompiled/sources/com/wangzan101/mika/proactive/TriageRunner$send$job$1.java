package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.proactive.NoticeTriage;
import com.wangzan101.mika.core.proactive.TargetedModel;
import com.wangzan101.mika.core.proactive.TriageConsent;
import com.wangzan101.mika.core.proactive.TriageItem;
import com.wangzan101.mika.core.proactive.TriagePlanner;
import com.wangzan101.mika.core.proactive.TriageResult;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: TriageRunner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.proactive.TriageRunner$send$job$1", f = "TriageRunner.kt", i = {0}, l = {StatusLine.HTTP_PERM_REDIRECT}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class TriageRunner$send$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TargetedModel $built;
    final /* synthetic */ TriageConsent $consented;
    final /* synthetic */ List<TriageItem> $items;
    final /* synthetic */ String $lang;
    final /* synthetic */ ChatModel $model;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TriageRunner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TriageRunner$send$job$1(ChatModel chatModel, String str, List<TriageItem> list, TriageRunner triageRunner, TargetedModel targetedModel, TriageConsent triageConsent, Continuation<? super TriageRunner$send$job$1> continuation) {
        super(2, continuation);
        this.$model = chatModel;
        this.$lang = str;
        this.$items = list;
        this.this$0 = triageRunner;
        this.$built = targetedModel;
        this.$consented = triageConsent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TriageRunner$send$job$1 triageRunner$send$job$1 = new TriageRunner$send$job$1(this.$model, this.$lang, this.$items, this.this$0, this.$built, this.$consented, continuation);
        triageRunner$send$job$1.L$0 = obj;
        return triageRunner$send$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TriageRunner$send$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Exception e;
        TriageResult.Failed failed;
        Object objM9749constructorimpl;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                try {
                    this.L$0 = coroutineScope2;
                    this.label = 1;
                    Object objTriage = new NoticeTriage(this.$model, this.$lang, 0L, 4, null).triage(this.$items, this);
                    if (objTriage == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope = coroutineScope2;
                    obj = objTriage;
                } catch (Exception e2) {
                    coroutineScope = coroutineScope2;
                    e = e2;
                    this.this$0.log.invoke("triage request failed: " + e.getClass().getSimpleName());
                    failed = new TriageResult.Failed(false, false, false, 7, null);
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
                    this.this$0.log.invoke("triage request failed: " + e.getClass().getSimpleName());
                    failed = new TriageResult.Failed(false, false, false, 7, null);
                }
            }
            failed = (TriageResult) obj;
            if (this.this$0.inFlight != JobKt.getJob(coroutineScope.getCoroutineContext())) {
                return Unit.INSTANCE;
            }
            String str2 = null;
            this.this$0.inFlight = null;
            this.this$0.slot.release(this.this$0);
            try {
                long jLongValue = ((Number) this.this$0.clock.invoke()).longValue();
                this.this$0.planner.sync(this.this$0.inbox.getState().getValue(), jLongValue);
                TriageRunner triageRunner = this.this$0;
                TriageConsent triageConsent = this.$consented;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(((Boolean) triageRunner.on.invoke()).booleanValue() && Intrinsics.areEqual(triageRunner.consent.invoke(), triageConsent) && triageConsent.covers(triageRunner.hooks.getTarget().invoke())));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = boolBoxBoolean;
                }
                if (!((Boolean) objM9749constructorimpl).booleanValue()) {
                    this.this$0.planner.abort();
                    this.this$0.log.invoke("triage result dropped: consent or switch changed");
                } else if (failed instanceof TriageResult.Judged) {
                    this.this$0.planner.setSurfaceCap(((Number) this.this$0.surfaceCap.invoke()).intValue());
                    this.this$0.planner.finish(((TriageResult.Judged) failed).getVerdicts(), jLongValue);
                    this.this$0.reachableAgain();
                } else if (failed instanceof TriageResult.Failed) {
                    if (((TriageResult.Failed) failed).getUnreachable()) {
                        this.this$0.planner.abort();
                    } else {
                        this.this$0.planner.fail(jLongValue);
                    }
                    if (((TriageResult.Failed) failed).getUnreachable() || ((TriageResult.Failed) failed).getUnanswered()) {
                        this.this$0.unreachable++;
                        this.this$0.unreachableUntilMs = jLongValue + TriagePlanner.INSTANCE.failureHoldMs(this.this$0.unreachable);
                        this.this$0.unreachableTarget = TriageConsent.INSTANCE.of(this.$built.getTarget());
                    }
                } else if (Intrinsics.areEqual(failed, TriageResult.BudgetExhausted.INSTANCE)) {
                    this.this$0.planner.budgetExhausted(jLongValue);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                TriageResult.Failed failed2 = failed instanceof TriageResult.Failed ? (TriageResult.Failed) failed : null;
                String str3 = "";
                if (failed2 != null) {
                    if (failed2.getUnreachable()) {
                        str = " unreachable";
                    } else if (failed2.getUnanswered()) {
                        str = " unanswered";
                    } else if (failed2.getUnreadable()) {
                        str = " unreadable";
                    } else {
                        str2 = "";
                    }
                    str2 = str;
                }
                if (str2 != null) {
                    str3 = str2;
                }
                this.this$0.log.invoke("triage batch: " + failed.getClass().getSimpleName() + str3 + ", " + this.$items.size() + " items");
            } catch (CancellationException e4) {
                throw e4;
            } catch (Exception e5) {
                this.this$0.log.invoke("triage apply failed: " + e5.getClass().getSimpleName());
                if (this.this$0.planner.getInFlightNow()) {
                    this.this$0.planner.fail(((Number) this.this$0.clock.invoke()).longValue());
                }
            }
            this.this$0.evaluate();
            this.this$0.slot.wakeOthers(this.this$0);
            return Unit.INSTANCE;
        } catch (CancellationException e6) {
            throw e6;
        }
    }
}
