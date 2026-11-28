package com.wangzan101.mika.proactive;

import androidx.compose.foundation.lazy.LazyListState;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$6$1", f = "ProactiveLearnScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ProactiveLearnScreenKt$ProactiveLearnScreen$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ HashMap<KnowPage, LazyListState> $listStates;
    final /* synthetic */ List<KnowPage> $shown;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ProactiveLearnScreenKt$ProactiveLearnScreen$6$1(HashMap<KnowPage, LazyListState> map, List<? extends KnowPage> list, Continuation<? super ProactiveLearnScreenKt$ProactiveLearnScreen$6$1> continuation) {
        super(2, continuation);
        this.$listStates = map;
        this.$shown = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProactiveLearnScreenKt$ProactiveLearnScreen$6$1(this.$listStates, this.$shown, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProactiveLearnScreenKt$ProactiveLearnScreen$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$listStates.keySet().retainAll(CollectionsKt.toSet(this.$shown));
        return Unit.INSTANCE;
    }
}
