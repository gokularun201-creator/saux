package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.MutableState;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatWithDrawer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatWithDrawerKt$ChatWithDrawer$14$13$3$2$1", f = "ChatWithDrawer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatWithDrawerKt$ChatWithDrawer$14$13$3$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<String> $selectableIds;
    final /* synthetic */ MutableState<Set<String>> $selected$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatWithDrawerKt$ChatWithDrawer$14$13$3$2$1(Set<String> set, MutableState<Set<String>> mutableState, Continuation<? super ChatWithDrawerKt$ChatWithDrawer$14$13$3$2$1> continuation) {
        super(2, continuation);
        this.$selectableIds = set;
        this.$selected$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatWithDrawerKt$ChatWithDrawer$14$13$3$2$1(this.$selectableIds, this.$selected$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatWithDrawerKt$ChatWithDrawer$14$13$3$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MutableState<Set<String>> mutableState = this.$selected$delegate;
        ChatWithDrawerKt.AnonymousClass14.invoke$lambda$30(mutableState, CollectionsKt.intersect(ChatWithDrawerKt.AnonymousClass14.invoke$lambda$29(mutableState), this.$selectableIds));
        return Unit.INSTANCE;
    }
}
