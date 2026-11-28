package com.wangzan101.mika.capsule;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.cap.phone.a11y.OverlayHost;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$start$$inlined$flatMapLatest$1", f = "CapsuleController.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
public final class CapsuleController$start$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, ScreenAccessibility, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public CapsuleController$start$$inlined$flatMapLatest$1(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Boolean> flowCollector, ScreenAccessibility screenAccessibility, Continuation<? super Unit> continuation) {
        CapsuleController$start$$inlined$flatMapLatest$1 capsuleController$start$$inlined$flatMapLatest$1 = new CapsuleController$start$$inlined$flatMapLatest$1(continuation);
        capsuleController$start$$inlined$flatMapLatest$1.L$0 = flowCollector;
        capsuleController$start$$inlined$flatMapLatest$1.L$1 = screenAccessibility;
        return capsuleController$start$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow<Boolean> flowFlowOf;
        OverlayHost overlayHostOverlays;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CapsuleController$start$$inlined$flatMapLatest$1 capsuleController$start$$inlined$flatMapLatest$1 = this;
            ScreenAccessibility screenAccessibility = (ScreenAccessibility) this.L$1;
            if (screenAccessibility == null || (overlayHostOverlays = screenAccessibility.overlays()) == null || (flowFlowOf = overlayHostOverlays.fullscreenChanges()) == null) {
                flowFlowOf = FlowKt.flowOf(Boxing.boxBoolean(false));
            }
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, capsuleController$start$$inlined$flatMapLatest$1) == coroutine_suspended) {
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
