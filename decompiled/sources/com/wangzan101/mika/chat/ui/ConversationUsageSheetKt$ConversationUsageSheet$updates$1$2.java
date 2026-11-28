package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.core.model.usage.ConversationUsage;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: ConversationUsageSheet.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Result;", "Lcom/wangzan101/mika/core/model/usage/ConversationUsage;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ConversationUsageSheetKt$ConversationUsageSheet$updates$1$2", f = "ConversationUsageSheet.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
final class ConversationUsageSheetKt$ConversationUsageSheet$updates$1$2 extends SuspendLambda implements Function3<FlowCollector<? super Result<? extends ConversationUsage>>, Throwable, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    ConversationUsageSheetKt$ConversationUsageSheet$updates$1$2(Continuation<? super ConversationUsageSheetKt$ConversationUsageSheet$updates$1$2> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends ConversationUsage>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<ConversationUsage>>) flowCollector, th, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<ConversationUsage>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        ConversationUsageSheetKt$ConversationUsageSheet$updates$1$2 conversationUsageSheetKt$ConversationUsageSheet$updates$1$2 = new ConversationUsageSheetKt$ConversationUsageSheet$updates$1$2(continuation);
        conversationUsageSheetKt$ConversationUsageSheet$updates$1$2.L$0 = flowCollector;
        conversationUsageSheetKt$ConversationUsageSheet$updates$1$2.L$1 = th;
        return conversationUsageSheetKt$ConversationUsageSheet$updates$1$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Throwable th = (Throwable) this.L$1;
            Result.Companion companion = Result.INSTANCE;
            this.L$0 = null;
            this.label = 1;
            if (flowCollector.emit(Result.m9748boximpl(Result.m9749constructorimpl(ResultKt.createFailure(th))), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
