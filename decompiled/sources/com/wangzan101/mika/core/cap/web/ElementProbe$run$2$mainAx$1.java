package com.wangzan101.mika.core.cap.web;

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
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: ElementProbe.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$AxNode;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe$run$2$mainAx$1", f = "ElementProbe.kt", i = {}, l = {87, 87}, m = "invokeSuspend", n = {}, s = {})
final class ElementProbe$run$2$mainAx$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ElementFusion.AxNode>>, Object> {
    final /* synthetic */ Deferred<List<ElementFusion.Frame>> $frames;
    int label;
    final /* synthetic */ ElementProbe this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ElementProbe$run$2$mainAx$1(Deferred<? extends List<ElementFusion.Frame>> deferred, ElementProbe elementProbe, Continuation<? super ElementProbe$run$2$mainAx$1> continuation) {
        super(2, continuation);
        this.$frames = deferred;
        this.this$0 = elementProbe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ElementProbe$run$2$mainAx$1(this.$frames, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends ElementFusion.AxNode>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<ElementFusion.AxNode>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<ElementFusion.AxNode>> continuation) {
        return ((ElementProbe$run$2$mainAx$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            list = (List) obj;
            if (list == null) {
                return CollectionsKt.emptyList();
            }
            return list;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        obj = this.$frames.await(this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        ElementFusion.Frame frame = (ElementFusion.Frame) CollectionsKt.firstOrNull((List) obj);
        if (frame != null) {
            ElementProbe elementProbe = this.this$0;
            String id = frame.getId();
            this.label = 2;
            obj = elementProbe.axTree(id, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = (List) obj;
        } else {
            list = null;
        }
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }
}
