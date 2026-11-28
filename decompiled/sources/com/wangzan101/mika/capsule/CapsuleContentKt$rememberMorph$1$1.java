package com.wangzan101.mika.capsule;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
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
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleContentKt$rememberMorph$1$1", f = "CapsuleContent.kt", i = {0, 1}, l = {364, 367}, m = "invokeSuspend", n = {"t", "t"}, s = {"I$0", "I$0"})
final class CapsuleContentKt$rememberMorph$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $animate;
    final /* synthetic */ Morph $m;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CapsuleContentKt$rememberMorph$1$1(Morph morph, boolean z, Continuation<? super CapsuleContentKt$rememberMorph$1$1> continuation) {
        super(2, continuation);
        this.$m = morph;
        this.$animate = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CapsuleContentKt$rememberMorph$1$1(this.$m, this.$animate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CapsuleContentKt$rememberMorph$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            int target = this.$m.getTarget();
            if (target == 0) {
                return Unit.INSTANCE;
            }
            if (!this.$animate || this.$m.getWidth().getValue().floatValue() == 0.0f) {
                this.I$0 = target;
                this.label = 1;
                if (this.$m.getWidth().snapTo(Boxing.boxFloat(target), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = target;
                Unit unit = Unit.INSTANCE;
            } else {
                Morph morph = this.$m;
                morph.setHold(Math.max((int) Math.ceil(morph.getWidth().getValue().floatValue()), target));
                this.I$0 = target;
                this.label = 2;
                if (Animatable.animateTo$default(this.$m.getWidth(), Boxing.boxFloat(target), AnimationSpecKt.tween$default(260, 0, null, 6, null), null, null, this, 12, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = target;
            }
        } else if (i2 == 1) {
            i = this.I$0;
            ResultKt.throwOnFailure(obj);
            Unit unit2 = Unit.INSTANCE;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            ResultKt.throwOnFailure(obj);
        }
        this.$m.setHold(i);
        return Unit.INSTANCE;
    }
}
