package com.wangzan101.mika.teach;

import com.wangzan101.mika.core.learn.teach.TeachRoute;
import com.wangzan101.mika.core.learn.teach.TeachSession;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TeachRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/learn/teach/TeachRoute;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.teach.TeachRuntime$summarize$route$1", f = "TeachRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class TeachRuntime$summarize$route$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TeachRoute>, Object> {
    final /* synthetic */ TeachSession $snapshot;
    int label;
    final /* synthetic */ TeachRuntime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TeachRuntime$summarize$route$1(TeachRuntime teachRuntime, TeachSession teachSession, Continuation<? super TeachRuntime$summarize$route$1> continuation) {
        super(2, continuation);
        this.this$0 = teachRuntime;
        this.$snapshot = teachSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TeachRuntime$summarize$route$1(this.this$0, this.$snapshot, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TeachRoute> continuation) {
        return ((TeachRuntime$summarize$route$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                return this.this$0.foldRoute(this.$snapshot);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
