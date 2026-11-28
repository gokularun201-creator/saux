package com.wangzan101.mika.personal.ui;

import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PersonalAgentScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.personal.ui.PersonalAgentScreenKt$PersonalAgentScreen$3$1", f = "PersonalAgentScreen.kt", i = {}, l = {191}, m = "invokeSuspend", n = {}, s = {})
final class PersonalAgentScreenKt$PersonalAgentScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableIntState $composerHeight$delegate;
    final /* synthetic */ MutableState<Boolean> $followLatest$delegate;
    final /* synthetic */ LazyListState $list;
    final /* synthetic */ MutableIntState $previousComposerHeight$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PersonalAgentScreenKt$PersonalAgentScreen$3$1(LazyListState lazyListState, MutableIntState mutableIntState, MutableIntState mutableIntState2, MutableState<Boolean> mutableState, Continuation<? super PersonalAgentScreenKt$PersonalAgentScreen$3$1> continuation) {
        super(2, continuation);
        this.$list = lazyListState;
        this.$composerHeight$delegate = mutableIntState;
        this.$previousComposerHeight$delegate = mutableIntState2;
        this.$followLatest$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PersonalAgentScreenKt$PersonalAgentScreen$3$1(this.$list, this.$composerHeight$delegate, this.$previousComposerHeight$delegate, this.$followLatest$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PersonalAgentScreenKt$PersonalAgentScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iPersonalAgentScreen$lambda$33 = PersonalAgentScreenKt.PersonalAgentScreen$lambda$33(this.$composerHeight$delegate) - PersonalAgentScreenKt.PersonalAgentScreen$lambda$36(this.$previousComposerHeight$delegate);
            this.$previousComposerHeight$delegate.setIntValue(PersonalAgentScreenKt.PersonalAgentScreen$lambda$33(this.$composerHeight$delegate));
            if (iPersonalAgentScreen$lambda$33 > 0 && PersonalAgentScreenKt.PersonalAgentScreen$lambda$30(this.$followLatest$delegate) && !this.$list.isScrollInProgress()) {
                this.label = 1;
                if (ScrollExtensionsKt.scrollBy(this.$list, iPersonalAgentScreen$lambda$33, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
