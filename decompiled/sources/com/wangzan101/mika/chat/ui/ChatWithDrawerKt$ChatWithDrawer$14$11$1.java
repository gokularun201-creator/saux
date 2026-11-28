package com.wangzan101.mika.chat.ui;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Rect;
import com.wangzan101.mika.chat.Project;
import com.wangzan101.mika.ui.theme.MikaMotion;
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
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatWithDrawerKt$ChatWithDrawer$14$11$1", f = "ChatWithDrawer.kt", i = {}, l = {272, 272}, m = "invokeSuspend", n = {}, s = {})
final class ChatWithDrawerKt$ChatWithDrawer$14$11$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Pair<DrawerConversation, Rect>> $acting$delegate;
    final /* synthetic */ MutableState<Pair<Project, Rect>> $actingProject$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $lift;
    final /* synthetic */ boolean $reduceMotion;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatWithDrawerKt$ChatWithDrawer$14$11$1(boolean z, Animatable<Float, AnimationVector1D> animatable, MutableState<Pair<DrawerConversation, Rect>> mutableState, MutableState<Pair<Project, Rect>> mutableState2, Continuation<? super ChatWithDrawerKt$ChatWithDrawer$14$11$1> continuation) {
        super(2, continuation);
        this.$reduceMotion = z;
        this.$lift = animatable;
        this.$acting$delegate = mutableState;
        this.$actingProject$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatWithDrawerKt$ChatWithDrawer$14$11$1(this.$reduceMotion, this.$lift, this.$acting$delegate, this.$actingProject$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatWithDrawerKt$ChatWithDrawer$14$11$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (ChatWithDrawerKt.AnonymousClass14.invoke$lambda$57(this.$acting$delegate) != null || ChatWithDrawerKt.AnonymousClass14.invoke$lambda$60(this.$actingProject$delegate) != null) {
                if (this.$reduceMotion) {
                    this.label = 1;
                    if (this.$lift.snapTo(Boxing.boxFloat(1.0f), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit = Unit.INSTANCE;
                } else {
                    this.label = 2;
                    if (Animatable.animateTo$default(this.$lift, Boxing.boxFloat(1.0f), AnimationSpecKt.tween$default(200, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
            Unit unit2 = Unit.INSTANCE;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
