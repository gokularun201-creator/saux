package com.wangzan101.mika.proactive;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.proactive.DayResult;
import com.wangzan101.mika.core.proactive.DigestPool;
import com.wangzan101.mika.core.proactive.NoticeEntry;
import com.wangzan101.mika.core.proactive.NoticeJournal;
import com.wangzan101.mika.core.proactive.ProactiveCall;
import com.wangzan101.mika.core.proactive.TargetedModel;
import com.wangzan101.mika.core.proactive.TriageConsent;
import java.time.ZoneId;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: LearnDigestSend.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0091\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2.\u0010\r\u001a*\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000e2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00060\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0000¢\u0006\u0002\u0010\u0018\u001a\u001c\u0010\u0019\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0006H\u0000¨\u0006\u001b"}, d2 = {"sendRollup", "", "Lcom/wangzan101/mika/proactive/LearnRunner;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "what", "", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/core/proactive/ProactiveCall;", "pool", "Lcom/wangzan101/mika/core/proactive/DigestPool;", "begin", "Lkotlin/Function0;", "request", "Lkotlin/Function4;", "Lcom/wangzan101/mika/core/model/ChatModel;", "Ljava/time/ZoneId;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/core/proactive/DayResult;", "", "apply", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/proactive/DayResult$Done;", "tried", "(Lcom/wangzan101/mika/proactive/LearnRunner;Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Lcom/wangzan101/mika/core/proactive/ProactiveCall;Lcom/wangzan101/mika/core/proactive/DigestPool;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "sendNotes", "packageName", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LearnDigestSendKt {
    public static final void sendRollup(LearnRunner learnRunner, CoroutineScope scope, String what, ProactiveCall call, DigestPool pool, Function0<Unit> begin, Function4<? super ChatModel, ? super String, ? super ZoneId, ? super Continuation<? super DayResult>, ? extends Object> request, Function1<? super DayResult.Done, String> apply, Function0<Unit> tried) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(what, "what");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(begin, "begin");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(apply, "apply");
        Intrinsics.checkNotNullParameter(tried, "tried");
        TriageConsent triageConsentInvoke = learnRunner.getConsent$app_release().invoke();
        if (triageConsentInvoke == null) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.NeedsConsent);
            return;
        }
        try {
            TargetedModel targetedModelInvoke = learnRunner.getHooks().getModel().invoke(call);
            if (targetedModelInvoke == null) {
                LearnPoolOpsKt.publish(learnRunner, LearnStatus.NoModel);
                return;
            }
            if (!triageConsentInvoke.covers(targetedModelInvoke.getTarget())) {
                learnRunner.getLog$app_release().invoke(what + " not sent: target is not the consented one");
                LearnPoolOpsKt.publish(learnRunner, LearnStatus.NeedsConsent);
                return;
            }
            ChatModel model = targetedModelInvoke.getModel();
            String strInvoke = learnRunner.getLanguage$app_release().invoke();
            ZoneId zoneIdInvoke = learnRunner.getZone$app_release().invoke();
            begin.invoke();
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Sending);
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(scope, null, CoroutineStart.LAZY, new LearnDigestSendKt$sendRollup$job$1(request, model, strInvoke, zoneIdInvoke, learnRunner, what, pool, apply, tried, triageConsentInvoke, null), 1, null);
            learnRunner.getSlot().take(learnRunner);
            learnRunner.setInFlight$app_release(jobLaunch$default);
            jobLaunch$default.start();
        } catch (Exception e) {
            learnRunner.getLog$app_release().invoke("learn model unavailable: " + e.getClass().getSimpleName());
            LearnDistillKt.failed(learnRunner, learnRunner.getClock$app_release().invoke().longValue());
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Waiting);
        }
    }

    public static final void sendNotes(LearnRunner learnRunner, CoroutineScope scope, String packageName) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        NoticeJournal journal = learnRunner.getJournal();
        if (journal == null) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Waiting);
            return;
        }
        DigestPool digestPoolLoadedDigest = LearnDigestOpsKt.loadedDigest(learnRunner);
        if (digestPoolLoadedDigest == null) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.StoreUnavailable);
            return;
        }
        TriageConsent triageConsentInvoke = learnRunner.getConsent$app_release().invoke();
        if (triageConsentInvoke == null) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.NeedsConsent);
            return;
        }
        List<NoticeEntry> listPending = journal.pending(packageName, 20);
        if (listPending.isEmpty()) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Idle);
            return;
        }
        try {
            TargetedModel targetedModelInvoke = learnRunner.getHooks().getModel().invoke(ProactiveCall.Notes);
            if (targetedModelInvoke == null) {
                LearnPoolOpsKt.publish(learnRunner, LearnStatus.NoModel);
                return;
            }
            if (!triageConsentInvoke.covers(targetedModelInvoke.getTarget())) {
                learnRunner.getLog$app_release().invoke("notes not sent: target is not the consented one");
                LearnPoolOpsKt.publish(learnRunner, LearnStatus.NeedsConsent);
                return;
            }
            ChatModel model = targetedModelInvoke.getModel();
            String strInvoke = learnRunner.getLanguage$app_release().invoke();
            ZoneId zoneIdInvoke = learnRunner.getZone$app_release().invoke();
            learnRunner.setNotesApp$app_release(packageName);
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Sending);
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(scope, null, CoroutineStart.LAZY, new LearnDigestSendKt$sendNotes$job$1(model, strInvoke, packageName, listPending, zoneIdInvoke, learnRunner, journal, digestPoolLoadedDigest, triageConsentInvoke, null), 1, null);
            learnRunner.getSlot().take(learnRunner);
            learnRunner.setInFlight$app_release(jobLaunch$default);
            jobLaunch$default.start();
        } catch (Exception e) {
            learnRunner.getLog$app_release().invoke("learn model unavailable: " + e.getClass().getSimpleName());
            LearnDistillKt.failed(learnRunner, learnRunner.getClock$app_release().invoke().longValue());
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Waiting);
        }
    }
}
