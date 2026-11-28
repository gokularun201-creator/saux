package com.wangzan101.mika.task;

import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.takeover.HandoverActivityCounter;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: RunAgentStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$handover$1$watchInput$1", f = "RunAgentStage.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {})
final class RunAgentStageKt$assembleTakeover$handover$1$watchInput$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ScreenAccessibility $a11y;
    final /* synthetic */ HandoverActivityCounter $c;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunAgentStageKt$assembleTakeover$handover$1$watchInput$1(ScreenAccessibility screenAccessibility, HandoverActivityCounter handoverActivityCounter, Continuation<? super RunAgentStageKt$assembleTakeover$handover$1$watchInput$1> continuation) {
        super(2, continuation);
        this.$a11y = screenAccessibility;
        this.$c = handoverActivityCounter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RunAgentStageKt$assembleTakeover$handover$1$watchInput$1(this.$a11y, this.$c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RunAgentStageKt$assembleTakeover$handover$1$watchInput$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<AccessibilityEvent> flowEventsFor = this.$a11y.eventsFor(0);
            final HandoverActivityCounter handoverActivityCounter = this.$c;
            this.label = 1;
            if (flowEventsFor.collect(new FlowCollector() { // from class: com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$handover$1$watchInput$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((AccessibilityEvent) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(AccessibilityEvent accessibilityEvent, Continuation<? super Unit> continuation) {
                    HandoverActivityCounter handoverActivityCounter2 = handoverActivityCounter;
                    CharSequence packageName = accessibilityEvent.getPackageName();
                    int eventType = accessibilityEvent.getEventType();
                    CharSequence className = accessibilityEvent.getClassName();
                    long eventTime = accessibilityEvent.getEventTime();
                    Integer numBoxInt = Boxing.boxInt(accessibilityEvent.getWindowId());
                    AccessibilityNodeInfo source = accessibilityEvent.getSource();
                    handoverActivityCounter2.onEvent(0, packageName, eventType, className, eventTime, TuplesKt.to(numBoxInt, source != null ? Boxing.boxInt(source.hashCode()) : null));
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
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
