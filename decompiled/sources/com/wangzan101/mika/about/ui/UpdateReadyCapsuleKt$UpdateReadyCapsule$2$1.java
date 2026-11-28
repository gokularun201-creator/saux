package com.wangzan101.mika.about.ui;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.ui.NavAnim;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: UpdateReadyCapsule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt$UpdateReadyCapsule$2$1", f = "UpdateReadyCapsule.kt", i = {}, l = {87, 88, 90, 91, SkinSpec.MAX_SCRIM}, m = "invokeSuspend", n = {}, s = {})
final class UpdateReadyCapsuleKt$UpdateReadyCapsule$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Function0<Unit>> $dismiss$delegate;
    final /* synthetic */ boolean $held;
    final /* synthetic */ boolean $reduceMotion;
    final /* synthetic */ MutableState<Boolean> $resumed$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $reveal;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    UpdateReadyCapsuleKt$UpdateReadyCapsule$2$1(boolean z, Animatable<Float, AnimationVector1D> animatable, boolean z2, MutableState<Boolean> mutableState, State<? extends Function0<Unit>> state, Continuation<? super UpdateReadyCapsuleKt$UpdateReadyCapsule$2$1> continuation) {
        super(2, continuation);
        this.$reduceMotion = z;
        this.$reveal = animatable;
        this.$held = z2;
        this.$resumed$delegate = mutableState;
        this.$dismiss$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateReadyCapsuleKt$UpdateReadyCapsule$2$1(this.$reduceMotion, this.$reveal, this.$held, this.$resumed$delegate, this.$dismiss$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UpdateReadyCapsuleKt$UpdateReadyCapsule$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$8(this.$resumed$delegate)) {
                return Unit.INSTANCE;
            }
            if (this.$reduceMotion) {
                this.label = 1;
                if (this.$reveal.snapTo(Boxing.boxFloat(1.0f), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Unit unit = Unit.INSTANCE;
            } else {
                this.label = 2;
                if (Animatable.animateTo$default(this.$reveal, Boxing.boxFloat(1.0f), AnimationSpecKt.tween$default(NavAnim.MS, 0, EasingKt.getFastOutSlowInEasing(), 2, null), null, null, this, 12, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (!this.$held) {
                this.label = 3;
                if (DelayKt.delay(5000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (this.$reduceMotion) {
                    this.label = 4;
                    if (this.$reveal.snapTo(Boxing.boxFloat(0.0f), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    this.label = 5;
                    if (Animatable.animateTo$default(this.$reveal, Boxing.boxFloat(0.0f), AnimationSpecKt.tween$default(230, 0, EasingKt.getFastOutLinearInEasing(), 2, null), null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            Unit unit3 = Unit.INSTANCE;
            if (!this.$held) {
                this.label = 3;
                if (DelayKt.delay(5000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (this.$reduceMotion) {
                    this.label = 4;
                    if (this.$reveal.snapTo(Boxing.boxFloat(0.0f), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit4 = Unit.INSTANCE;
                } else {
                    this.label = 5;
                    if (Animatable.animateTo$default(this.$reveal, Boxing.boxFloat(0.0f), AnimationSpecKt.tween$default(230, 0, EasingKt.getFastOutLinearInEasing(), 2, null), null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i == 2) {
            ResultKt.throwOnFailure(obj);
            if (!this.$held) {
                this.label = 3;
                if (DelayKt.delay(5000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (this.$reduceMotion) {
                    this.label = 4;
                    if (this.$reveal.snapTo(Boxing.boxFloat(0.0f), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit5 = Unit.INSTANCE;
                } else {
                    this.label = 5;
                    if (Animatable.animateTo$default(this.$reveal, Boxing.boxFloat(0.0f), AnimationSpecKt.tween$default(230, 0, EasingKt.getFastOutLinearInEasing(), 2, null), null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i == 3) {
            ResultKt.throwOnFailure(obj);
            if (this.$reduceMotion) {
                this.label = 4;
                if (this.$reveal.snapTo(Boxing.boxFloat(0.0f), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Unit unit6 = Unit.INSTANCE;
            } else {
                this.label = 5;
                if (Animatable.animateTo$default(this.$reveal, Boxing.boxFloat(0.0f), AnimationSpecKt.tween$default(230, 0, EasingKt.getFastOutLinearInEasing(), 2, null), null, null, this, 12, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 4) {
            ResultKt.throwOnFailure(obj);
            Unit unit7 = Unit.INSTANCE;
        } else {
            if (i != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        UpdateReadyCapsuleKt.UpdateReadyCapsule$lambda$16(this.$dismiss$delegate).invoke();
        return Unit.INSTANCE;
    }
}
