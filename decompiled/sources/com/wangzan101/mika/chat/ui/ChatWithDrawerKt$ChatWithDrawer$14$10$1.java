package com.wangzan101.mika.chat.ui;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Rect;
import com.wangzan101.mika.chat.Project;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatWithDrawer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatWithDrawerKt$ChatWithDrawer$14$10$1", f = "ChatWithDrawer.kt", i = {}, l = {268}, m = "invokeSuspend", n = {}, s = {})
final class ChatWithDrawerKt$ChatWithDrawer$14$10$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Pair<DrawerConversation, Rect>> $acting$delegate;
    final /* synthetic */ MutableState<Pair<Project, Rect>> $actingProject$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $lift;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatWithDrawerKt$ChatWithDrawer$14$10$1(Animatable<Float, AnimationVector1D> animatable, MutableState<Pair<DrawerConversation, Rect>> mutableState, MutableState<Pair<Project, Rect>> mutableState2, Continuation<? super ChatWithDrawerKt$ChatWithDrawer$14$10$1> continuation) {
        super(2, continuation);
        this.$lift = animatable;
        this.$acting$delegate = mutableState;
        this.$actingProject$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatWithDrawerKt$ChatWithDrawer$14$10$1(this.$lift, this.$acting$delegate, this.$actingProject$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatWithDrawerKt$ChatWithDrawer$14$10$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ChatWithDrawerKt.AnonymousClass14.invoke$lambda$58(this.$acting$delegate, null);
            ChatWithDrawerKt.AnonymousClass14.invoke$lambda$61(this.$actingProject$delegate, null);
            this.label = 1;
            if (this.$lift.snapTo(Boxing.boxFloat(0.0f), this) == coroutine_suspended) {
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
