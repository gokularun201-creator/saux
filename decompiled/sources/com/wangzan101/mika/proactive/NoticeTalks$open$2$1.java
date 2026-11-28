package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.proactive.NoticeHint;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: NoticeTalks.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.proactive.NoticeTalks$open$2$1", f = "NoticeTalks.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class NoticeTalks$open$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ Function1<List<NoticeHint>, NoticeTalks.Draft> $draft;
    final /* synthetic */ List<NoticeHint> $fresh;
    final /* synthetic */ long $nowMs;
    final /* synthetic */ Ref.IntRef $shown;
    int label;
    final /* synthetic */ NoticeTalks this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    NoticeTalks$open$2$1(Function1<? super List<NoticeHint>, NoticeTalks.Draft> function1, List<NoticeHint> list, NoticeTalks noticeTalks, long j, Ref.IntRef intRef, Continuation<? super NoticeTalks$open$2$1> continuation) {
        super(2, continuation);
        this.$draft = function1;
        this.$fresh = list;
        this.this$0 = noticeTalks;
        this.$nowMs = j;
        this.$shown = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoticeTalks$open$2$1(this.$draft, this.$fresh, this.this$0, this.$nowMs, this.$shown, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((NoticeTalks$open$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        NoticeTalks.Draft draftInvoke = this.$draft.invoke(this.$fresh);
        if (draftInvoke == null) {
            return this.this$0.today(this.$nowMs);
        }
        String strPost = this.this$0.post(draftInvoke.getMessage(), draftInvoke.getTitle(), this.$nowMs);
        this.$shown.element = RangesKt.coerceIn(draftInvoke.getShown(), 0, this.$fresh.size());
        return strPost;
    }
}
