package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.MutableIntState;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AdvancedSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSettings$clearing$1", f = "AdvancedSection.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
final class AdvancedSectionKt$AdvancedSettings$clearing$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
    final /* synthetic */ MutableIntState $reload$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AdvancedSectionKt$AdvancedSettings$clearing$1(Function1<? super Continuation<? super Unit>, ? extends Object> function1, MutableIntState mutableIntState, Continuation<? super AdvancedSectionKt$AdvancedSettings$clearing$1> continuation) {
        super(2, continuation);
        this.$block = function1;
        this.$reload$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AdvancedSectionKt$AdvancedSettings$clearing$1 advancedSectionKt$AdvancedSettings$clearing$1 = new AdvancedSectionKt$AdvancedSettings$clearing$1(this.$block, this.$reload$delegate, continuation);
        advancedSectionKt$AdvancedSettings$clearing$1.L$0 = obj;
        return advancedSectionKt$AdvancedSettings$clearing$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AdvancedSectionKt$AdvancedSettings$clearing$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.$block;
                Result.Companion companion = Result.INSTANCE;
                this.label = 1;
                if (function1.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        this.$reload$delegate.setIntValue(AdvancedSectionKt.AdvancedSettings$lambda$13(this.$reload$delegate) + 1);
        return Unit.INSTANCE;
    }
}
