package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.proactive.DigestData;
import com.wangzan101.mika.core.proactive.DigestPool;
import com.wangzan101.mika.core.proactive.NotesResult;
import com.wangzan101.mika.core.proactive.NoticeEntry;
import com.wangzan101.mika.core.proactive.NoticeJournal;
import com.wangzan101.mika.core.proactive.NoticeNotes;
import com.wangzan101.mika.core.proactive.TriageConsent;
import java.time.ZoneId;
import java.util.List;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: LearnDigestSend.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.proactive.LearnDigestSendKt$sendNotes$job$1", f = "LearnDigestSend.kt", i = {0}, l = {127}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class LearnDigestSendKt$sendNotes$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<NoticeEntry> $batch;
    final /* synthetic */ TriageConsent $consented;
    final /* synthetic */ NoticeJournal $j;
    final /* synthetic */ String $lang;
    final /* synthetic */ ChatModel $model;
    final /* synthetic */ String $packageName;
    final /* synthetic */ DigestPool $pool;
    final /* synthetic */ LearnRunner $this_sendNotes;
    final /* synthetic */ ZoneId $z;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LearnDigestSendKt$sendNotes$job$1(ChatModel chatModel, String str, String str2, List<NoticeEntry> list, ZoneId zoneId, LearnRunner learnRunner, NoticeJournal noticeJournal, DigestPool digestPool, TriageConsent triageConsent, Continuation<? super LearnDigestSendKt$sendNotes$job$1> continuation) {
        super(2, continuation);
        this.$model = chatModel;
        this.$lang = str;
        this.$packageName = str2;
        this.$batch = list;
        this.$z = zoneId;
        this.$this_sendNotes = learnRunner;
        this.$j = noticeJournal;
        this.$pool = digestPool;
        this.$consented = triageConsent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LearnDigestSendKt$sendNotes$job$1 learnDigestSendKt$sendNotes$job$1 = new LearnDigestSendKt$sendNotes$job$1(this.$model, this.$lang, this.$packageName, this.$batch, this.$z, this.$this_sendNotes, this.$j, this.$pool, this.$consented, continuation);
        learnDigestSendKt$sendNotes$job$1.L$0 = obj;
        return learnDigestSendKt$sendNotes$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LearnDigestSendKt$sendNotes$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:70:0x02db A[Catch: Exception -> 0x02e7, CancellationException -> 0x032e, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x032e, Exception -> 0x02e7, blocks: (B:23:0x00b0, B:25:0x00ba, B:27:0x00c4, B:44:0x0134, B:47:0x013f, B:49:0x0147, B:51:0x014b, B:53:0x0197, B:57:0x01f6, B:56:0x01e9, B:58:0x021c, B:59:0x0258, B:61:0x025c, B:63:0x0278, B:64:0x0284, B:65:0x02b1, B:67:0x02b9, B:68:0x02d5, B:69:0x02da, B:43:0x012a, B:70:0x02db), top: B:84:0x00b0 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.wangzan101.mika.proactive.LearnRunner] */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.wangzan101.mika.proactive.LearnRunner] */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [kotlinx.coroutines.CoroutineScope] */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.String, kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? r7;
        NotesResult failed;
        ?? r6;
        Object objM9749constructorimpl;
        Object objNote;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r8 = this.label;
        boolean z = true;
        try {
            if (r8 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                this.L$0 = coroutineScope;
                this.label = 1;
                objNote = new NoticeNotes(this.$model, this.$lang, 0L, 4, null).note(this.$packageName, this.$batch, this.$z, this);
                r8 = coroutineScope;
                if (objNote == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (r8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                objNote = obj;
                r8 = coroutineScope2;
            }
            failed = (NotesResult) objNote;
            r7 = 0;
            r6 = r8;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.$this_sendNotes.getLog$app_release().invoke("notes request failed: " + e2.getClass().getSimpleName());
            r7 = 0;
            failed = new NotesResult.Failed(false, 1, null);
            r6 = r8;
        }
        if (this.$this_sendNotes.getInFlight() != JobKt.getJob(r6.getCoroutineContext())) {
            return Unit.INSTANCE;
        }
        this.$this_sendNotes.setInFlight$app_release(r7);
        this.$this_sendNotes.getSlot().release(this.$this_sendNotes);
        this.$this_sendNotes.setNotesApp$app_release(r7);
        try {
            if (this.$this_sendNotes.getJournal() == this.$j && this.$this_sendNotes.getDigestPool() == this.$pool) {
                LearnRunner learnRunner = this.$this_sendNotes;
                String str = this.$packageName;
                TriageConsent triageConsent = this.$consented;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    if (!learnRunner.getOn$app_release().invoke().booleanValue() || !learnRunner.getDigest$app_release().invoke().booleanValue() || !learnRunner.getEligible$app_release().invoke(str).booleanValue() || !Intrinsics.areEqual(learnRunner.getConsent$app_release().invoke(), triageConsent) || !triageConsent.covers(learnRunner.getHooks().getTarget().invoke())) {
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
                    this.$this_sendNotes.getLog$app_release().invoke("notes result dropped: switch, app or consent changed");
                } else if (failed instanceof NotesResult.Noted) {
                    DigestData digestDataData = this.$pool.data();
                    int iAdd = this.$pool.add(this.$packageName, this.$batch, ((NotesResult.Noted) failed).getNotes(), this.$z, this.$this_sendNotes.getClock$app_release().invoke().longValue());
                    DigestPool digestPool = this.$pool;
                    LearnRunner learnRunner2 = this.$this_sendNotes;
                    digestPool.expire(LearnPoolOpsKt.dayOf(learnRunner2, learnRunner2.getClock$app_release().invoke().longValue()));
                    if (LearnDigestOpsKt.saveDigest(this.$this_sendNotes, this.$pool)) {
                        this.$j.markNoted(this.$batch);
                        LearnJournalOpsKt.saveJournal(this.$this_sendNotes);
                        this.$this_sendNotes.setFailures$app_release(0);
                        this.$this_sendNotes.setHoldUntilMs$app_release(0L);
                        String strJoinToString$default = CollectionsKt.joinToString$default(((NotesResult.Noted) failed).getDropped().entrySet(), ",", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.proactive.LearnDigestSendKt$sendNotes$job$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return LearnDigestSendKt$sendNotes$job$1.invokeSuspend$lambda$1((Map.Entry) obj2);
                            }
                        }, 30, null);
                        this.$this_sendNotes.getLog$app_release().invoke("notes batch: " + this.$batch.size() + " entries, " + iAdd + " notes" + (strJoinToString$default.length() == 0 ? "" : ", dropped " + strJoinToString$default));
                    } else {
                        LearnDigestOpsKt.restoreDigest(this.$this_sendNotes, digestDataData);
                        LearnRunner learnRunner3 = this.$this_sendNotes;
                        LearnDistillKt.failed(learnRunner3, learnRunner3.getClock$app_release().invoke().longValue());
                        this.$this_sendNotes.getLog$app_release().invoke("notes batch not kept: " + this.$batch.size() + " entries, digest save failed");
                    }
                } else if (failed instanceof NotesResult.Failed) {
                    LearnRunner learnRunner4 = this.$this_sendNotes;
                    LearnDistillKt.failed(learnRunner4, learnRunner4.getClock$app_release().invoke().longValue());
                    if (!((NotesResult.Failed) failed).getUnreachable()) {
                        this.$j.markNoted(this.$batch);
                        LearnJournalOpsKt.saveJournal(this.$this_sendNotes);
                    }
                    this.$this_sendNotes.getLog$app_release().invoke("notes batch failed: " + this.$batch.size() + " entries, unreachable=" + ((NotesResult.Failed) failed).getUnreachable());
                } else {
                    if (!Intrinsics.areEqual(failed, NotesResult.BudgetExhausted.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    LearnRunner learnRunner5 = this.$this_sendNotes;
                    learnRunner5.setBudgetOutDay$app_release(Boxing.boxLong(LearnPoolOpsKt.dayOf(learnRunner5, learnRunner5.getClock$app_release().invoke().longValue())));
                }
            } else {
                this.$this_sendNotes.getLog$app_release().invoke("notes result dropped: switch, app or consent changed");
            }
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
            this.$this_sendNotes.getLog$app_release().invoke("notes apply failed: " + e4.getClass().getSimpleName());
            LearnRunner learnRunner6 = this.$this_sendNotes;
            LearnDistillKt.failed(learnRunner6, learnRunner6.getClock$app_release().invoke().longValue());
        }
        this.$this_sendNotes.getSlot().wakeOthers(this.$this_sendNotes);
        LearnDistillKt.evaluate(this.$this_sendNotes);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$1(Map.Entry entry) {
        return entry.getKey() + "=" + entry.getValue();
    }
}
