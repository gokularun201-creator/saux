package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: AgentPip.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.AgentPipKt$PipWindow$3$1$1", f = "AgentPip.kt", i = {}, l = {341}, m = "invokeSuspend", n = {}, s = {})
final class AgentPipKt$PipWindow$3$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<PipPhysics.Corner> $corner$delegate;
    final /* synthetic */ State<PipPhysics.Bounds> $currentBounds$delegate;
    final /* synthetic */ State<Boolean> $expanded$delegate;
    final /* synthetic */ MutableState<Float> $expandedScale$delegate;
    final /* synthetic */ MutableState<Offset> $free$delegate;
    final /* synthetic */ State<Boolean> $motionOff$delegate;
    final /* synthetic */ MutableState<Boolean> $pinching$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<Job> $settle$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentPipKt$PipWindow$3$1$1(MutableState<Offset> mutableState, State<PipPhysics.Bounds> state, MutableState<PipPhysics.Corner> mutableState2, State<Boolean> state2, MutableState<Boolean> mutableState3, MutableState<Job> mutableState4, MutableState<Float> mutableState5, CoroutineScope coroutineScope, State<Boolean> state3, Continuation<? super AgentPipKt$PipWindow$3$1$1> continuation) {
        super(2, continuation);
        this.$free$delegate = mutableState;
        this.$currentBounds$delegate = state;
        this.$corner$delegate = mutableState2;
        this.$expanded$delegate = state2;
        this.$pinching$delegate = mutableState3;
        this.$settle$delegate = mutableState4;
        this.$expandedScale$delegate = mutableState5;
        this.$scope = coroutineScope;
        this.$motionOff$delegate = state3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AgentPipKt$PipWindow$3$1$1 agentPipKt$PipWindow$3$1$1 = new AgentPipKt$PipWindow$3$1$1(this.$free$delegate, this.$currentBounds$delegate, this.$corner$delegate, this.$expanded$delegate, this.$pinching$delegate, this.$settle$delegate, this.$expandedScale$delegate, this.$scope, this.$motionOff$delegate, continuation);
        agentPipKt$PipWindow$3$1$1.L$0 = obj;
        return agentPipKt$PipWindow$3$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((AgentPipKt$PipWindow$3$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (ForEachGestureKt.awaitEachGesture((PointerInputScope) this.L$0, new AnonymousClass1(new VelocityTracker(), this.$free$delegate, this.$currentBounds$delegate, this.$corner$delegate, this.$expanded$delegate, this.$pinching$delegate, this.$settle$delegate, this.$expandedScale$delegate, this.$scope, this.$motionOff$delegate, null), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.AgentPipKt$PipWindow$3$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AgentPip.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.AgentPipKt$PipWindow$3$1$1$1", f = "AgentPip.kt", i = {0, 1, 1, 1, 1, 1, 1}, l = {342, 351}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "origin", "total", "dragging", "resized"}, s = {"L$0", "L$0", "L$1", "J$0", "J$1", "I$0", "I$1"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<PipPhysics.Corner> $corner$delegate;
        final /* synthetic */ State<PipPhysics.Bounds> $currentBounds$delegate;
        final /* synthetic */ State<Boolean> $expanded$delegate;
        final /* synthetic */ MutableState<Float> $expandedScale$delegate;
        final /* synthetic */ MutableState<Offset> $free$delegate;
        final /* synthetic */ State<Boolean> $motionOff$delegate;
        final /* synthetic */ MutableState<Boolean> $pinching$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Job> $settle$delegate;
        final /* synthetic */ VelocityTracker $tracker;
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(VelocityTracker velocityTracker, MutableState<Offset> mutableState, State<PipPhysics.Bounds> state, MutableState<PipPhysics.Corner> mutableState2, State<Boolean> state2, MutableState<Boolean> mutableState3, MutableState<Job> mutableState4, MutableState<Float> mutableState5, CoroutineScope coroutineScope, State<Boolean> state3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$tracker = velocityTracker;
            this.$free$delegate = mutableState;
            this.$currentBounds$delegate = state;
            this.$corner$delegate = mutableState2;
            this.$expanded$delegate = state2;
            this.$pinching$delegate = mutableState3;
            this.$settle$delegate = mutableState4;
            this.$expandedScale$delegate = mutableState5;
            this.$scope = coroutineScope;
            this.$motionOff$delegate = state3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$tracker, this.$free$delegate, this.$currentBounds$delegate, this.$corner$delegate, this.$expanded$delegate, this.$pinching$delegate, this.$settle$delegate, this.$expandedScale$delegate, this.$scope, this.$motionOff$delegate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:116:0x019d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:117:0x0185 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:118:? A[LOOP:3: B:61:0x018b->B:118:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:63:0x0191 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:7:0x0020, B:25:0x00cb, B:27:0x00d5, B:29:0x00df, B:41:0x010b, B:43:0x0118, B:45:0x011e, B:46:0x0143, B:48:0x0149, B:22:0x00b2, B:32:0x00ea, B:33:0x00ef, B:35:0x00f5, B:37:0x0101, B:39:0x0105, B:51:0x0158, B:52:0x0162, B:54:0x0168, B:55:0x0172, B:57:0x017c, B:60:0x0187, B:61:0x018b, B:63:0x0191, B:69:0x01a6, B:70:0x01b0, B:72:0x01b6, B:77:0x01da, B:80:0x01df, B:82:0x01e5, B:84:0x01ef, B:86:0x01ff, B:88:0x0207, B:93:0x0217), top: B:105:0x0020 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00c8 -> B:25:0x00cb). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 632
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.ui.AgentPipKt$PipWindow$3$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
