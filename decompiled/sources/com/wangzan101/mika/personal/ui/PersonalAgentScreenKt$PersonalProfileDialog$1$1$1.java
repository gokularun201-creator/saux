package com.wangzan101.mika.personal.ui;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonalAgentScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.personal.ui.PersonalAgentScreenKt$PersonalProfileDialog$1$1$1", f = "PersonalAgentScreen.kt", i = {}, l = {337}, m = "invokeSuspend", n = {}, s = {})
final class PersonalAgentScreenKt$PersonalProfileDialog$1$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Function0<Unit>> $dismiss$delegate;
    final /* synthetic */ MutableState<Rect> $panelBounds$delegate;
    final /* synthetic */ long $radius;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PersonalAgentScreenKt$PersonalProfileDialog$1$1$1(long j, MutableState<Rect> mutableState, State<? extends Function0<Unit>> state, Continuation<? super PersonalAgentScreenKt$PersonalProfileDialog$1$1$1> continuation) {
        super(2, continuation);
        this.$radius = j;
        this.$panelBounds$delegate = mutableState;
        this.$dismiss$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PersonalAgentScreenKt$PersonalProfileDialog$1$1$1 personalAgentScreenKt$PersonalProfileDialog$1$1$1 = new PersonalAgentScreenKt$PersonalProfileDialog$1$1$1(this.$radius, this.$panelBounds$delegate, this.$dismiss$delegate, continuation);
        personalAgentScreenKt$PersonalProfileDialog$1$1$1.L$0 = obj;
        return personalAgentScreenKt$PersonalProfileDialog$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((PersonalAgentScreenKt$PersonalProfileDialog$1$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.personal.ui.PersonalAgentScreenKt$PersonalProfileDialog$1$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: PersonalAgentScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.personal.ui.PersonalAgentScreenKt$PersonalProfileDialog$1$1$1$1", f = "PersonalAgentScreen.kt", i = {0, 1}, l = {338, 343}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "panel"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ State<Function0<Unit>> $dismiss$delegate;
        final /* synthetic */ MutableState<Rect> $panelBounds$delegate;
        final /* synthetic */ long $radius;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(long j, MutableState<Rect> mutableState, State<? extends Function0<Unit>> state, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$radius = j;
            this.$panelBounds$delegate = mutableState;
            this.$dismiss$delegate = state;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$radius, this.$panelBounds$delegate, this.$dismiss$delegate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AwaitPointerEventScope awaitPointerEventScope;
            RoundRect roundRect;
            PointerInputChange pointerInputChange;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    roundRect = (RoundRect) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange != null && !roundRect.m3647containsk4lQ0M(pointerInputChange.getPosition())) {
                    pointerInputChange.consume();
                    PersonalAgentScreenKt.PersonalProfileDialog$lambda$117(this.$dismiss$delegate).invoke();
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
            this.L$0 = awaitPointerEventScope;
            this.label = 1;
            obj = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, false, null, this, 2, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
            Rect rectPersonalProfileDialog$lambda$119 = PersonalAgentScreenKt.PersonalProfileDialog$lambda$119(this.$panelBounds$delegate);
            RoundRect roundRectM3656RoundRectsniSvfs = RoundRectKt.m3656RoundRectsniSvfs(rectPersonalProfileDialog$lambda$119, this.$radius);
            if (Intrinsics.areEqual(rectPersonalProfileDialog$lambda$119, Rect.INSTANCE.getZero()) || roundRectM3656RoundRectsniSvfs.m3647containsk4lQ0M(pointerInputChange2.getPosition())) {
                return Unit.INSTANCE;
            }
            pointerInputChange2.consume();
            this.L$0 = roundRectM3656RoundRectsniSvfs;
            this.label = 2;
            obj = TapGestureDetectorKt.waitForUpOrCancellation$default(awaitPointerEventScope, null, this, 1, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            roundRect = roundRectM3656RoundRectsniSvfs;
            pointerInputChange = (PointerInputChange) obj;
            if (pointerInputChange != null) {
                pointerInputChange.consume();
                PersonalAgentScreenKt.PersonalProfileDialog$lambda$117(this.$dismiss$delegate).invoke();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (ForEachGestureKt.awaitEachGesture((PointerInputScope) this.L$0, new AnonymousClass1(this.$radius, this.$panelBounds$delegate, this.$dismiss$delegate, null), this) == coroutine_suspended) {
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
