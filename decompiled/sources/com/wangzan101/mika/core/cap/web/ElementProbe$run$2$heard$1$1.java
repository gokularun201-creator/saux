package com.wangzan101.mika.core.cap.web;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ElementProbe.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe$run$2$heard$1$1", f = "ElementProbe.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
final class ElementProbe$run$2$heard$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    final /* synthetic */ int $i;
    final /* synthetic */ List<ElementProbe.Ref> $refs;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ ElementProbe this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ElementProbe$run$2$heard$1$1(List<ElementProbe.Ref> list, int i, ElementProbe elementProbe, Continuation<? super ElementProbe$run$2$heard$1$1> continuation) {
        super(2, continuation);
        this.$refs = list;
        this.$i = i;
        this.this$0 = elementProbe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ElementProbe$run$2$heard$1$1(this.$refs, this.$i, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((ElementProbe$run$2$heard$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        List<ElementProbe.Ref> list;
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String objectId = this.$refs.get(this.$i).getObjectId();
            if (objectId == null) {
                return null;
            }
            ElementProbe elementProbe = this.this$0;
            List<ElementProbe.Ref> list2 = this.$refs;
            int i3 = this.$i;
            this.L$0 = list2;
            this.I$0 = i3;
            this.label = 1;
            obj = elementProbe.listens(objectId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = list2;
            i = i3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            list = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return list.get(i).getBackendId();
        }
        return null;
    }
}
