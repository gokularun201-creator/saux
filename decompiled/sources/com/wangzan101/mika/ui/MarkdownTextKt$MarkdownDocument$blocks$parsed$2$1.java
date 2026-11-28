package com.wangzan101.mika.ui;

import androidx.compose.runtime.ProduceStateScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: MarkdownText.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "", "Lcom/wangzan101/mika/ui/MdBlock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1", f = "MarkdownText.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
final class MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1 extends SuspendLambda implements Function2<ProduceStateScope<List<? extends MdBlock>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $markdown;
    final /* synthetic */ MarkdownModel.Styles $styles;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1(String str, MarkdownModel.Styles styles, Continuation<? super MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1> continuation) {
        super(2, continuation);
        this.$markdown = str;
        this.$styles = styles;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1 markdownTextKt$MarkdownDocument$blocks$parsed$2$1 = new MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1(this.$markdown, this.$styles, continuation);
        markdownTextKt$MarkdownDocument$blocks$parsed$2$1.L$0 = obj;
        return markdownTextKt$MarkdownDocument$blocks$parsed$2$1;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProduceStateScope<List<MdBlock>> produceStateScope, Continuation<? super Unit> continuation) {
        return ((MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProduceStateScope<List<? extends MdBlock>> produceStateScope, Continuation<? super Unit> continuation) {
        return invoke2((ProduceStateScope<List<MdBlock>>) produceStateScope, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: MarkdownText.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/ui/MdBlock;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.ui.MarkdownTextKt$MarkdownDocument$blocks$parsed$2$1$1", f = "MarkdownText.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends MdBlock>>, Object> {
        final /* synthetic */ String $markdown;
        final /* synthetic */ MarkdownModel.Styles $styles;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, MarkdownModel.Styles styles, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$markdown = str;
            this.$styles = styles;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$markdown, this.$styles, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends MdBlock>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return MarkdownModel.INSTANCE.parseStreaming(this.$markdown, this.$styles);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProduceStateScope produceStateScope2 = (ProduceStateScope) this.L$0;
            this.L$0 = produceStateScope2;
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass1(this.$markdown, this.$styles, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objWithContext;
            produceStateScope = produceStateScope2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            produceStateScope = (ProduceStateScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        produceStateScope.setValue(obj);
        return Unit.INSTANCE;
    }
}
