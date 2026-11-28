package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.Message;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* JADX INFO: compiled from: ContextCompressor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Lcom/wangzan101/mika/core/agent/Compressed;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.ContextCompressor$compact$ladder$1", f = "ContextCompressor.kt", i = {0, 0, 1, 2, 2}, l = {145, 146, 149}, m = "invokeSuspend", n = {"$this$sequence", "pruned", "$this$sequence", "$this$sequence", "last"}, s = {"L$0", "L$1", "L$0", "L$0", "L$1"})
final class ContextCompressor$compact$ladder$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Compressed>, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $aggressive;
    final /* synthetic */ List<Message> $history;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ContextCompressor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ContextCompressor$compact$ladder$1(boolean z, List<Message> list, ContextCompressor contextCompressor, Continuation<? super ContextCompressor$compact$ladder$1> continuation) {
        super(2, continuation);
        this.$aggressive = z;
        this.$history = list;
        this.this$0 = contextCompressor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContextCompressor$compact$ladder$1 contextCompressor$compact$ladder$1 = new ContextCompressor$compact$ladder$1(this.$aggressive, this.$history, this.this$0, continuation);
        contextCompressor$compact$ladder$1.L$0 = obj;
        return contextCompressor$compact$ladder$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super Compressed> sequenceScope, Continuation<? super Unit> continuation) {
        return ((ContextCompressor$compact$ladder$1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00cf  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SequenceScope sequenceScope;
        List<Message> listPrune;
        ContextCompressor contextCompressor;
        SequenceScope sequenceScope2;
        Iterator it;
        List<Message> list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            sequenceScope = (SequenceScope) this.L$0;
            if (!this.$aggressive) {
                listPrune = HistoryPruner.INSTANCE.prune(this.$history, this.this$0.tools, new HistoryPruner.Cut(this.this$0.keepRecent));
                this.L$0 = sequenceScope;
                this.L$1 = listPrune;
                this.label = 1;
                if (sequenceScope.yield(new Compressed(listPrune, 0, 0, false, 12, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                contextCompressor = this.this$0;
                this.L$0 = sequenceScope;
                this.L$1 = null;
                this.label = 2;
                if (sequenceScope.yield(contextCompressor.fold(listPrune, contextCompressor.keepRecent, false), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List<Message> listPrune2 = HistoryPruner.INSTANCE.prune(this.$history, this.this$0.tools, HistoryPruner.INSTANCE.getLAST());
            Integer[] numArr = new Integer[3];
            Integer numBoxInt = Boxing.boxInt(this.this$0.keepRecent);
            boolean z = this.$aggressive;
            numBoxInt.intValue();
            numArr[0] = z ? null : numBoxInt;
            numArr[1] = Boxing.boxInt(6);
            numArr[2] = Boxing.boxInt(1);
            sequenceScope2 = sequenceScope;
            it = CollectionsKt.distinct(CollectionsKt.listOfNotNull((Object[]) numArr)).iterator();
            list = listPrune2;
        } else if (i == 1) {
            List<Message> list2 = (List) this.L$1;
            SequenceScope sequenceScope3 = (SequenceScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            listPrune = list2;
            sequenceScope = sequenceScope3;
            contextCompressor = this.this$0;
            this.L$0 = sequenceScope;
            this.L$1 = null;
            this.label = 2;
            if (sequenceScope.yield(contextCompressor.fold(listPrune, contextCompressor.keepRecent, false), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            List<Message> listPrune3 = HistoryPruner.INSTANCE.prune(this.$history, this.this$0.tools, HistoryPruner.INSTANCE.getLAST());
            Integer[] numArr2 = new Integer[3];
            Integer numBoxInt2 = Boxing.boxInt(this.this$0.keepRecent);
            boolean z2 = this.$aggressive;
            numBoxInt2.intValue();
            numArr2[0] = z2 ? null : numBoxInt2;
            numArr2[1] = Boxing.boxInt(6);
            numArr2[2] = Boxing.boxInt(1);
            sequenceScope2 = sequenceScope;
            it = CollectionsKt.distinct(CollectionsKt.listOfNotNull((Object[]) numArr2)).iterator();
            list = listPrune3;
        } else if (i == 2) {
            sequenceScope = (SequenceScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            List<Message> listPrune4 = HistoryPruner.INSTANCE.prune(this.$history, this.this$0.tools, HistoryPruner.INSTANCE.getLAST());
            Integer[] numArr3 = new Integer[3];
            Integer numBoxInt3 = Boxing.boxInt(this.this$0.keepRecent);
            boolean z3 = this.$aggressive;
            numBoxInt3.intValue();
            numArr3[0] = z3 ? null : numBoxInt3;
            numArr3[1] = Boxing.boxInt(6);
            numArr3[2] = Boxing.boxInt(1);
            sequenceScope2 = sequenceScope;
            it = CollectionsKt.distinct(CollectionsKt.listOfNotNull((Object[]) numArr3)).iterator();
            list = listPrune4;
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.L$2;
            list = (List) this.L$1;
            sequenceScope2 = (SequenceScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            this.L$0 = sequenceScope2;
            this.L$1 = list;
            this.L$2 = it;
            this.label = 3;
            if (sequenceScope2.yield(this.this$0.fold(list, iIntValue, this.$aggressive), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
