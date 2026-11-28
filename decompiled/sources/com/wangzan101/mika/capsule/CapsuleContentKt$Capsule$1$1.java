package com.wangzan101.mika.capsule;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CapsuleContent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleContentKt$Capsule$1$1", f = "CapsuleContent.kt", i = {}, l = {180, 181}, m = "invokeSuspend", n = {}, s = {})
final class CapsuleContentKt$Capsule$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $flash;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $glow;
    final /* synthetic */ boolean $still;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CapsuleContentKt$Capsule$1$1(int i, boolean z, Animatable<Float, AnimationVector1D> animatable, Continuation<? super CapsuleContentKt$Capsule$1$1> continuation) {
        super(2, continuation);
        this.$flash = i;
        this.$still = z;
        this.$glow = animatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CapsuleContentKt$Capsule$1$1(this.$flash, this.$still, this.$glow, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CapsuleContentKt$Capsule$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$flash == 0 || this.$still) {
                return Unit.INSTANCE;
            }
            this.label = 1;
            if (this.$glow.snapTo(Boxing.boxFloat(0.8f), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        this.label = 2;
        if (Animatable.animateTo$default(this.$glow, Boxing.boxFloat(0.0f), AnimationSpecKt.tween$default(320, 0, null, 6, null), null, null, this, 12, null) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
