package com.wangzan101.mika.capsule;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CapsuleCardContent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleCardContentKt$OverlayMotion$2$1", f = "CapsuleCardContent.kt", i = {1, 1, 2}, l = {218, 223, 232, 236, 242}, m = "invokeSuspend", n = {"openedCalled", "finished", "openedCalled"}, s = {"L$0", "L$1", "L$0"})
final class CapsuleCardContentKt$OverlayMotion$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Function0<Unit>> $closed$delegate;
    final /* synthetic */ boolean $open;
    final /* synthetic */ State<Function0<Unit>> $opened$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $shown;
    final /* synthetic */ boolean $still;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CapsuleCardContentKt$OverlayMotion$2$1(boolean z, boolean z2, Animatable<Float, AnimationVector1D> animatable, State<? extends Function0<Unit>> state, State<? extends Function0<Unit>> state2, Continuation<? super CapsuleCardContentKt$OverlayMotion$2$1> continuation) {
        super(2, continuation);
        this.$open = z;
        this.$still = z2;
        this.$shown = animatable;
        this.$opened$delegate = state;
        this.$closed$delegate = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CapsuleCardContentKt$OverlayMotion$2$1(this.$open, this.$still, this.$shown, this.$opened$delegate, this.$closed$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CapsuleCardContentKt$OverlayMotion$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b5 A[PHI: r15
  0x00b5: PHI (r15v9 kotlin.jvm.internal.Ref$BooleanRef) = (r15v8 kotlin.jvm.internal.Ref$BooleanRef), (r15v11 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:28:0x009b, B:33:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        Ref.BooleanRef booleanRef2;
        Ref.BooleanRef booleanRef3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$open) {
                if (this.$still) {
                    this.label = 1;
                    if (this.$shown.snapTo(Boxing.boxFloat(1.0f), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    CapsuleCardContentKt.OverlayMotion$lambda$11(this.$opened$delegate).invoke();
                } else {
                    booleanRef = new Ref.BooleanRef();
                    booleanRef2 = new Ref.BooleanRef();
                    this.L$0 = booleanRef;
                    this.L$1 = booleanRef2;
                    this.label = 2;
                    if (CapsuleCardContentKt.runOverlayOpen(this.$still, new AnonymousClass1(this.$shown, booleanRef, booleanRef2, this.$opened$delegate, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!booleanRef2.element) {
                        this.L$0 = booleanRef;
                        this.L$1 = null;
                        this.label = 3;
                        if (this.$shown.snapTo(Boxing.boxFloat(1.0f), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        booleanRef3 = booleanRef;
                        booleanRef = booleanRef3;
                        if (!booleanRef.element) {
                            CapsuleCardContentKt.OverlayMotion$lambda$11(this.$opened$delegate).invoke();
                        }
                    } else if (!booleanRef.element) {
                        CapsuleCardContentKt.OverlayMotion$lambda$11(this.$opened$delegate).invoke();
                    }
                }
            } else {
                this.label = 4;
                if (CapsuleCardContentKt.runOverlayClose(this.$still, new AnonymousClass2(this.$shown, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!this.$still) {
                    this.label = 5;
                    if (this.$shown.snapTo(Boxing.boxFloat(0.0f), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                CapsuleCardContentKt.OverlayMotion$lambda$10(this.$closed$delegate).invoke();
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
            CapsuleCardContentKt.OverlayMotion$lambda$11(this.$opened$delegate).invoke();
        } else {
            if (i == 2) {
                booleanRef2 = (Ref.BooleanRef) this.L$1;
                Ref.BooleanRef booleanRef4 = (Ref.BooleanRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                booleanRef = booleanRef4;
                if (!booleanRef2.element) {
                    this.L$0 = booleanRef;
                    this.L$1 = null;
                    this.label = 3;
                    if (this.$shown.snapTo(Boxing.boxFloat(1.0f), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    booleanRef3 = booleanRef;
                } else if (!booleanRef.element) {
                    CapsuleCardContentKt.OverlayMotion$lambda$11(this.$opened$delegate).invoke();
                }
            } else if (i != 3) {
                if (i == 4) {
                    ResultKt.throwOnFailure(obj);
                    if (!this.$still) {
                        this.label = 5;
                        if (this.$shown.snapTo(Boxing.boxFloat(0.0f), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                CapsuleCardContentKt.OverlayMotion$lambda$10(this.$closed$delegate).invoke();
            } else {
                booleanRef3 = (Ref.BooleanRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            booleanRef = booleanRef3;
            if (!booleanRef.element) {
                CapsuleCardContentKt.OverlayMotion$lambda$11(this.$opened$delegate).invoke();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleCardContentKt$OverlayMotion$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleCardContent.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleCardContentKt$OverlayMotion$2$1$1", f = "CapsuleCardContent.kt", i = {}, l = {225, 228}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $finished;
        final /* synthetic */ State<Function0<Unit>> $opened$delegate;
        final /* synthetic */ Ref.BooleanRef $openedCalled;
        final /* synthetic */ Animatable<Float, AnimationVector1D> $shown;
        int I$0;
        int I$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Animatable<Float, AnimationVector1D> animatable, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, State<? extends Function0<Unit>> state, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$shown = animatable;
            this.$openedCalled = booleanRef;
            this.$finished = booleanRef2;
            this.$opened$delegate = state;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$shown, this.$openedCalled, this.$finished, this.$opened$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x003c  */
        /* JADX WARN: Code duplicated, block: B:16:0x004d A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004b -> B:17:0x004e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L24
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                kotlin.ResultKt.throwOnFailure(r14)
                goto L86
            L14:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L1c:
                int r1 = r13.I$1
                int r5 = r13.I$0
                kotlin.ResultKt.throwOnFailure(r14)
                goto L4e
            L24:
                kotlin.ResultKt.throwOnFailure(r14)
                androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r14 = r13.$shown
                java.lang.Object r14 = r14.getValue()
                java.lang.Number r14 = (java.lang.Number) r14
                float r14 = r14.floatValue()
                r1 = 0
                int r14 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
                if (r14 != 0) goto L50
                r1 = r2
                r5 = r3
            L3a:
                if (r1 >= r5) goto L50
                com.wangzan101.mika.capsule.CapsuleCardContentKt$OverlayMotion$2$1$1$$ExternalSyntheticLambda0 r14 = new com.wangzan101.mika.capsule.CapsuleCardContentKt$OverlayMotion$2$1$1$$ExternalSyntheticLambda0
                r14.<init>()
                r13.I$0 = r5
                r13.I$1 = r1
                r13.label = r4
                java.lang.Object r14 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r14, r13)
                if (r14 != r0) goto L4e
                return r0
            L4e:
                int r1 = r1 + r4
                goto L3a
            L50:
                kotlin.jvm.internal.Ref$BooleanRef r14 = r13.$openedCalled
                r14.element = r4
                androidx.compose.runtime.State<kotlin.jvm.functions.Function0<kotlin.Unit>> r14 = r13.$opened$delegate
                kotlin.jvm.functions.Function0 r14 = com.wangzan101.mika.capsule.CapsuleCardContentKt.access$OverlayMotion$lambda$11(r14)
                r14.invoke()
                androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r5 = r13.$shown
                r14 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r6 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r14)
                com.wangzan101.mika.ui.theme.MikaMotion r14 = com.wangzan101.mika.ui.theme.MikaMotion.INSTANCE
                androidx.compose.animation.core.Easing r14 = r14.getDecelerate()
                r1 = 0
                r7 = 240(0xf0, float:3.36E-43)
                androidx.compose.animation.core.TweenSpec r14 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r7, r2, r14, r3, r1)
                r7 = r14
                androidx.compose.animation.core.AnimationSpec r7 = (androidx.compose.animation.core.AnimationSpec) r7
                r10 = r13
                kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
                r13.label = r3
                r8 = 0
                r9 = 0
                r11 = 12
                r12 = 0
                java.lang.Object r14 = androidx.compose.animation.core.Animatable.animateTo$default(r5, r6, r7, r8, r9, r10, r11, r12)
                if (r14 != r0) goto L86
                return r0
            L86:
                kotlin.jvm.internal.Ref$BooleanRef r13 = r13.$finished
                r13.element = r4
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.capsule.CapsuleCardContentKt$OverlayMotion$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$lambda$0(long j) {
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleCardContentKt$OverlayMotion$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleCardContent.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleCardContentKt$OverlayMotion$2$1$2", f = "CapsuleCardContent.kt", i = {}, l = {237, 239}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Animatable<Float, AnimationVector1D> $shown;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Animatable<Float, AnimationVector1D> animatable, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$shown = animatable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$shown, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (Animatable.animateTo$default(this.$shown, Boxing.boxFloat(0.0f), AnimationSpecKt.tween$default(180, 0, EasingKt.getFastOutLinearInEasing(), 2, null), null, null, this, 12, null) == coroutine_suspended) {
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
            if (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$OverlayMotion$2$1$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CapsuleCardContentKt$OverlayMotion$2$1.AnonymousClass2.invokeSuspend$lambda$0(((Long) obj2).longValue());
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(long j) {
            return Unit.INSTANCE;
        }
    }
}
