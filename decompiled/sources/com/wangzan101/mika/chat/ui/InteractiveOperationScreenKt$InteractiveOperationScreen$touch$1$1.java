package com.wangzan101.mika.chat.ui;

import android.content.Context;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.run.ManualControl;
import com.wangzan101.mika.task.ScreenControl;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InteractiveOperationScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1", f = "InteractiveOperationScreen.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
final class InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ State<ManualControl.State> $control$delegate;
    final /* synthetic */ int $h;
    final /* synthetic */ boolean $manual;
    final /* synthetic */ MutableState<Boolean> $resizing$delegate;
    final /* synthetic */ ScreenControl $run;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ int $w;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1(int i, int i2, boolean z, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, State<? extends ManualControl.State> state, ScreenControl screenControl, CoroutineScope coroutineScope, Context context, Continuation<? super InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1> continuation) {
        super(2, continuation);
        this.$w = i;
        this.$h = i2;
        this.$manual = z;
        this.$busy$delegate = mutableState;
        this.$resizing$delegate = mutableState2;
        this.$control$delegate = state;
        this.$run = screenControl;
        this.$scope = coroutineScope;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1 interactiveOperationScreenKt$InteractiveOperationScreen$touch$1$1 = new InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1(this.$w, this.$h, this.$manual, this.$busy$delegate, this.$resizing$delegate, this.$control$delegate, this.$run, this.$scope, this.$context, continuation);
        interactiveOperationScreenKt$InteractiveOperationScreen$touch$1$1.L$0 = obj;
        return interactiveOperationScreenKt$InteractiveOperationScreen$touch$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: InteractiveOperationScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1$1", f = "InteractiveOperationScreen.kt", i = {0, 1, 1, 1, 1, 1, 1}, l = {77, 86}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", RootControl.KEY_START, "end", "moved", "multiple"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ State<ManualControl.State> $control$delegate;
        final /* synthetic */ int $h;
        final /* synthetic */ boolean $manual;
        final /* synthetic */ MutableState<Boolean> $resizing$delegate;
        final /* synthetic */ ScreenControl $run;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ int $w;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(int i, int i2, boolean z, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, State<? extends ManualControl.State> state, ScreenControl screenControl, CoroutineScope coroutineScope, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$w = i;
            this.$h = i2;
            this.$manual = z;
            this.$busy$delegate = mutableState;
            this.$resizing$delegate = mutableState2;
            this.$control$delegate = state;
            this.$run = screenControl;
            this.$scope = coroutineScope;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$w, this.$h, this.$manual, this.$busy$delegate, this.$resizing$delegate, this.$control$delegate, this.$run, this.$scope, this.$context, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00ff A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x010c  */
        /* JADX WARN: Code duplicated, block: B:39:0x011d  */
        /* JADX WARN: Code duplicated, block: B:46:0x0139  */
        /* JADX WARN: Code duplicated, block: B:49:0x0140  */
        /* JADX WARN: Code duplicated, block: B:51:0x015e  */
        /* JADX WARN: Code duplicated, block: B:54:0x016d  */
        /* JADX WARN: Code duplicated, block: B:63:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:66:0x0133 A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r19v0, types: [androidx.compose.ui.input.pointer.PointerInputChange] */
        /* JADX WARN: Type inference failed for: r6v3, types: [T, androidx.compose.ui.input.pointer.PointerInputChange] */
        /* JADX WARN: Type inference failed for: r9v12, types: [T, androidx.compose.ui.input.pointer.PointerInputChange] */
        /* JADX WARN: Type inference failed for: r9v13 */
        /* JADX WARN: Type inference failed for: r9v17 */
        /* JADX WARN: Type inference failed for: r9v18 */
        /* JADX WARN: Type inference failed for: r9v6 */
        /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v8 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00fd -> B:7:0x002c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            /*
                Method dump skipped, instruction units count: 473
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: InteractiveOperationScreen.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1$1$1", f = "InteractiveOperationScreen.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
        static final class C02011 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ ScreenControl $run;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02011(ScreenControl screenControl, Continuation<? super C02011> continuation) {
                super(1, continuation);
                this.$run = screenControl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C02011(this.$run, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((C02011) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = this.$run.beginScreenControl(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: InteractiveOperationScreen.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1$1$2", f = "InteractiveOperationScreen.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ PointerInputChange $down;
            final /* synthetic */ Ref.ObjectRef<PointerInputChange> $end;
            final /* synthetic */ Pair<Integer, Integer> $finish;
            final /* synthetic */ int $h;
            final /* synthetic */ Ref.BooleanRef $moved;
            final /* synthetic */ ScreenControl $run;
            final /* synthetic */ Pair<Integer, Integer> $start;
            final /* synthetic */ int $w;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(ScreenControl screenControl, int i, int i2, Pair<Integer, Integer> pair, Pair<Integer, Integer> pair2, Ref.ObjectRef<PointerInputChange> objectRef, PointerInputChange pointerInputChange, Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass2> continuation) {
                super(1, continuation);
                this.$run = screenControl;
                this.$w = i;
                this.$h = i2;
                this.$start = pair;
                this.$finish = pair2;
                this.$end = objectRef;
                this.$down = pointerInputChange;
                this.$moved = booleanRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass2(this.$run, this.$w, this.$h, this.$start, this.$finish, this.$end, this.$down, this.$moved, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = this.$run.touchScreen(this.$w, this.$h, this.$start.getFirst().intValue(), this.$start.getSecond().intValue(), this.$finish.getFirst().intValue(), this.$finish.getSecond().intValue(), this.$end.element.getUptimeMillis() - this.$down.getUptimeMillis(), this.$moved.element, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (ForEachGestureKt.awaitEachGesture((PointerInputScope) this.L$0, new AnonymousClass1(this.$w, this.$h, this.$manual, this.$busy$delegate, this.$resizing$delegate, this.$control$delegate, this.$run, this.$scope, this.$context, null), this) == coroutine_suspended) {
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
