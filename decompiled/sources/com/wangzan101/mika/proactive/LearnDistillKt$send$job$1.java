package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.proactive.ExistingTopic;
import com.wangzan101.mika.core.proactive.LearnDrop;
import com.wangzan101.mika.core.proactive.LearnEvent;
import com.wangzan101.mika.core.proactive.LearnResult;
import com.wangzan101.mika.core.proactive.NoticeLearn;
import com.wangzan101.mika.core.proactive.TopicPool;
import com.wangzan101.mika.core.proactive.TriageConsent;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: LearnDistill.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.proactive.LearnDistillKt$send$job$1", f = "LearnDistill.kt", i = {0}, l = {114}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class LearnDistillKt$send$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $allowSensitive;
    final /* synthetic */ TriageConsent $consented;
    final /* synthetic */ boolean $contactsOn;
    final /* synthetic */ List<LearnEvent> $events;
    final /* synthetic */ String $lang;
    final /* synthetic */ ChatModel $model;
    final /* synthetic */ TopicPool $p;
    final /* synthetic */ String $packageName;
    final /* synthetic */ List<ExistingTopic> $shown;
    final /* synthetic */ LearnRunner $this_send;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LearnDistillKt$send$job$1(ChatModel chatModel, String str, boolean z, boolean z2, String str2, List<LearnEvent> list, List<ExistingTopic> list2, LearnRunner learnRunner, TopicPool topicPool, TriageConsent triageConsent, Continuation<? super LearnDistillKt$send$job$1> continuation) {
        super(2, continuation);
        this.$model = chatModel;
        this.$lang = str;
        this.$allowSensitive = z;
        this.$contactsOn = z2;
        this.$packageName = str2;
        this.$events = list;
        this.$shown = list2;
        this.$this_send = learnRunner;
        this.$p = topicPool;
        this.$consented = triageConsent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LearnDistillKt$send$job$1 learnDistillKt$send$job$1 = new LearnDistillKt$send$job$1(this.$model, this.$lang, this.$allowSensitive, this.$contactsOn, this.$packageName, this.$events, this.$shown, this.$this_send, this.$p, this.$consented, continuation);
        learnDistillKt$send$job$1.L$0 = obj;
        return learnDistillKt$send$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LearnDistillKt$send$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [kotlinx.coroutines.CoroutineScope] */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LearnResult.Failed failed;
        ?? r4;
        Object objM9749constructorimpl;
        String str;
        Object objLearn;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r5 = this.label;
        boolean z = true;
        String str2 = null;
        try {
            if (r5 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                this.L$0 = coroutineScope;
                this.label = 1;
                objLearn = new NoticeLearn(this.$model, this.$lang, this.$allowSensitive, this.$contactsOn, 0L, 16, null).learn(this.$packageName, this.$events, this.$shown, this);
                r5 = coroutineScope;
                if (objLearn == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (r5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                objLearn = obj;
                r5 = coroutineScope2;
            }
            failed = (LearnResult) objLearn;
            r4 = r5;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.$this_send.getLog$app_release().invoke("learn request failed: " + e2.getClass().getSimpleName());
            failed = new LearnResult.Failed(false, false, 3, null);
            r4 = r5;
        }
        if (this.$this_send.getInFlight() != JobKt.getJob(r4.getCoroutineContext())) {
            return Unit.INSTANCE;
        }
        this.$this_send.setInFlight$app_release(null);
        this.$this_send.getSlot().release(this.$this_send);
        try {
            LearnRunner learnRunner = this.$this_send;
            String str3 = this.$packageName;
            TriageConsent triageConsent = this.$consented;
            try {
                Result.Companion companion = Result.INSTANCE;
                if (!learnRunner.getOn$app_release().invoke().booleanValue() || !learnRunner.getEligible$app_release().invoke(str3).booleanValue() || !Intrinsics.areEqual(learnRunner.getConsent$app_release().invoke(), triageConsent) || !triageConsent.covers(learnRunner.getHooks().getTarget().invoke())) {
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
                this.$this_send.getBuffer().abort();
                this.$this_send.getLog$app_release().invoke("learn result dropped: switch, app or consent changed");
            } else if (failed instanceof LearnResult.Learned) {
                LearnDistillKt.applyResult(this.$this_send, this.$p, this.$packageName, (LearnResult.Learned) failed);
                this.$this_send.setFailures$app_release(0);
                this.$this_send.setHoldUntilMs$app_release(0L);
            } else if (failed instanceof LearnResult.Failed) {
                if (((LearnResult.Failed) failed).getUnreachable()) {
                    LearnRunner learnRunner2 = this.$this_send;
                    LearnDistillKt.keepBatch(learnRunner2, learnRunner2.getClock$app_release().invoke().longValue());
                } else {
                    LearnRunner learnRunner3 = this.$this_send;
                    LearnDistillKt.dropBatch(learnRunner3, learnRunner3.getClock$app_release().invoke().longValue());
                }
            } else {
                if (!Intrinsics.areEqual(failed, LearnResult.BudgetExhausted.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.$this_send.getBuffer().abort();
                LearnRunner learnRunner4 = this.$this_send;
                learnRunner4.setBudgetOutDay$app_release(Boxing.boxLong(LearnPoolOpsKt.dayOf(learnRunner4, learnRunner4.getClock$app_release().invoke().longValue())));
            }
            LearnResult.Learned learned = failed instanceof LearnResult.Learned ? (LearnResult.Learned) failed : null;
            Map<LearnDrop, Integer> dropped = learned != null ? learned.getDropped() : null;
            if (dropped == null) {
                dropped = MapsKt.emptyMap();
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(dropped.entrySet(), ",", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.proactive.LearnDistillKt$send$job$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LearnDistillKt$send$job$1.invokeSuspend$lambda$1((Map.Entry) obj2);
                }
            }, 30, null);
            LearnResult.Failed failed2 = failed instanceof LearnResult.Failed ? (LearnResult.Failed) failed : null;
            String str4 = "";
            if (failed2 != null) {
                if (failed2.getUnreachable()) {
                    str = " unreachable";
                } else if (failed2.getUnreadable()) {
                    str = " unreadable";
                } else {
                    str2 = "";
                }
                str2 = str;
            }
            if (str2 == null) {
                str2 = "";
            }
            Function1<String, Unit> log$app_release = this.$this_send.getLog$app_release();
            String simpleName = failed.getClass().getSimpleName();
            int size = this.$events.size();
            if (strJoinToString$default.length() != 0) {
                str4 = ", dropped " + strJoinToString$default;
            }
            log$app_release.invoke("learn batch: " + simpleName + str2 + ", " + size + " events" + str4);
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
            this.$this_send.getLog$app_release().invoke("learn apply failed: " + e4.getClass().getSimpleName());
            if (!this.$this_send.getBuffer().sending().isEmpty()) {
                LearnRunner learnRunner5 = this.$this_send;
                LearnDistillKt.dropBatch(learnRunner5, learnRunner5.getClock$app_release().invoke().longValue());
            }
        }
        this.$this_send.getSlot().wakeOthers(this.$this_send);
        LearnDistillKt.evaluate(this.$this_send);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$1(Map.Entry entry) {
        return entry.getKey() + "=" + entry.getValue();
    }
}
