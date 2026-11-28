package com.wangzan101.mika.teach;

import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.core.learn.teach.TeachPending;
import com.wangzan101.mika.core.learn.teach.TeachSession;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TeachRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.teach.TeachRuntime$restoreDraft$found$1", f = "TeachRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class TeachRuntime$restoreDraft$found$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends PersonalSkill>>, Object> {
    final /* synthetic */ TeachSession $snapshot;
    int label;
    final /* synthetic */ TeachRuntime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TeachRuntime$restoreDraft$found$1(TeachRuntime teachRuntime, TeachSession teachSession, Continuation<? super TeachRuntime$restoreDraft$found$1> continuation) {
        super(2, continuation);
        this.this$0 = teachRuntime;
        this.$snapshot = teachSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TeachRuntime$restoreDraft$found$1(this.this$0, this.$snapshot, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends PersonalSkill>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, PersonalSkill>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, PersonalSkill>> continuation) {
        return ((TeachRuntime$restoreDraft$found$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Map<String, PersonalSkill> mapDrafts = this.this$0.skills().drafts();
            String draftId = this.$snapshot.getDraftId();
            if (draftId != null) {
                PersonalSkill personalSkill = mapDrafts.get(draftId);
                Pair pair = personalSkill != null ? TuplesKt.to(draftId, personalSkill) : null;
                if (pair != null) {
                    return pair;
                }
            }
            return TeachPending.INSTANCE.find(mapDrafts, this.$snapshot.getId());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
