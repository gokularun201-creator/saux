package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: AgentPip.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.AgentPipKt$PipWindow$1$1", f = "AgentPip.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AgentPipKt$PipWindow$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<PipPhysics.Corner> $corner$delegate;
    final /* synthetic */ State<PipPhysics.Bounds> $currentBounds$delegate;
    final /* synthetic */ MutableState<Offset> $free$delegate;
    final /* synthetic */ State<Boolean> $motionOff$delegate;
    final /* synthetic */ PipUi $pip;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<Job> $settle$delegate;
    int label;

    /* JADX INFO: compiled from: AgentPip.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PipPhysics.Corner.values().length];
            try {
                iArr[PipPhysics.Corner.BottomStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PipPhysics.Corner.BottomEnd.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentPipKt$PipWindow$1$1(PipUi pipUi, MutableState<PipPhysics.Corner> mutableState, MutableState<Offset> mutableState2, State<PipPhysics.Bounds> state, CoroutineScope coroutineScope, MutableState<Job> mutableState3, State<Boolean> state2, Continuation<? super AgentPipKt$PipWindow$1$1> continuation) {
        super(2, continuation);
        this.$pip = pipUi;
        this.$corner$delegate = mutableState;
        this.$free$delegate = mutableState2;
        this.$currentBounds$delegate = state;
        this.$scope = coroutineScope;
        this.$settle$delegate = mutableState3;
        this.$motionOff$delegate = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AgentPipKt$PipWindow$1$1(this.$pip, this.$corner$delegate, this.$free$delegate, this.$currentBounds$delegate, this.$scope, this.$settle$delegate, this.$motionOff$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AgentPipKt$PipWindow$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PipPhysics.Corner corner;
        long jOffset;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$pip.getMode() != PipMode.Done) {
            return Unit.INSTANCE;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[AgentPipKt.PipWindow$lambda$40(this.$corner$delegate).ordinal()];
        if (i == 1) {
            corner = PipPhysics.Corner.TopStart;
        } else if (i == 2) {
            corner = PipPhysics.Corner.TopEnd;
        } else {
            return Unit.INSTANCE;
        }
        PipPhysics.Corner corner2 = corner;
        CoroutineScope coroutineScope = this.$scope;
        MutableState<Job> mutableState = this.$settle$delegate;
        MutableState<PipPhysics.Corner> mutableState2 = this.$corner$delegate;
        State<Boolean> state = this.$motionOff$delegate;
        MutableState<Offset> mutableState3 = this.$free$delegate;
        State<PipPhysics.Bounds> state2 = this.$currentBounds$delegate;
        Offset offsetPipWindow$lambda$43 = AgentPipKt.PipWindow$lambda$43(mutableState3);
        if (offsetPipWindow$lambda$43 != null) {
            jOffset = offsetPipWindow$lambda$43.getPackedValue();
        } else {
            Pair<Float, Float> pairPosition = AgentPipKt.PipWindow$lambda$32(this.$currentBounds$delegate).position(AgentPipKt.PipWindow$lambda$40(this.$corner$delegate));
            jOffset = OffsetKt.Offset(pairPosition.component1().floatValue(), pairPosition.component2().floatValue());
        }
        AgentPipKt.PipWindow$springTo(coroutineScope, mutableState, mutableState2, state, mutableState3, state2, corner2, jOffset, 0.0f, 0.0f);
        return Unit.INSTANCE;
    }
}
