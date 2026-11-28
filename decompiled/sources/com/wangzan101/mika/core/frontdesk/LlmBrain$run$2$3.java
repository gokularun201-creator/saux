package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DeskBrain.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.frontdesk.LlmBrain$run$2$3", f = "DeskBrain.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class LlmBrain$run$2$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Part.ToolCall> $calls;
    final /* synthetic */ List<Part> $results;
    int label;
    final /* synthetic */ LlmBrain this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LlmBrain$run$2$3(List<Part> list, List<Part.ToolCall> list2, LlmBrain llmBrain, Continuation<? super LlmBrain$run$2$3> continuation) {
        super(2, continuation);
        this.$results = list;
        this.$calls = list2;
        this.this$0 = llmBrain;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LlmBrain$run$2$3(this.$results, this.$calls, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LlmBrain$run$2$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<Part> list = this.$results;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Part part : list) {
            Intrinsics.checkNotNull(part, "null cannot be cast to non-null type com.wangzan101.mika.core.model.Part.ToolResult");
            arrayList.add(((Part.ToolResult) part).getCallId());
        }
        Set set = CollectionsKt.toSet(arrayList);
        List<Part.ToolCall> list2 = this.$calls;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (!set.contains(((Part.ToolCall) obj2).getId())) {
                arrayList2.add(obj2);
            }
        }
        List<Part> list3 = this.$results;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            list3.add(new Part.ToolResult(((Part.ToolCall) it.next()).getId(), "{\"status\":\"interrupted\"}", true, (List) null, 8, (DefaultConstructorMarker) null));
        }
        this.this$0.add(new Message(Role.Tool, this.$results, Author.Mika, false, 8, null));
        return Unit.INSTANCE;
    }
}
