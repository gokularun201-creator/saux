package com.wangzan101.mika.cap.phone.a11y;

import android.view.accessibility.AccessibilityEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$withEventClock$2$job$1", f = "AndroidScreen.kt", i = {}, l = {1037}, m = "invokeSuspend", n = {}, s = {})
final class AndroidScreen$withEventClock$2$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AndroidScreen.EventClock $clock;
    int label;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$withEventClock$2$job$1(AndroidScreen androidScreen, AndroidScreen.EventClock eventClock, Continuation<? super AndroidScreen$withEventClock$2$job$1> continuation) {
        super(2, continuation);
        this.this$0 = androidScreen;
        this.$clock = eventClock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidScreen$withEventClock$2$job$1(this.this$0, this.$clock, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AndroidScreen$withEventClock$2$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<AccessibilityEvent> flowEventsFor = this.this$0.getA11y().eventsFor(this.this$0.getDisplayId$app_release());
            final AndroidScreen.EventClock eventClock = this.$clock;
            this.label = 1;
            if (flowEventsFor.collect(new FlowCollector() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$withEventClock$2$job$1.1
                public final Object emit(AccessibilityEvent accessibilityEvent, Continuation<? super Unit> continuation) {
                    if ((accessibilityEvent.getEventType() & AndroidScreen.IGNORED_EVENTS) == 0) {
                        eventClock.mark();
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((AccessibilityEvent) obj2, (Continuation<? super Unit>) continuation);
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
