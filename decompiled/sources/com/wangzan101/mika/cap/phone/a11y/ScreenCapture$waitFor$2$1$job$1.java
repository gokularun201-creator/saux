package com.wangzan101.mika.cap.phone.a11y;

import android.view.accessibility.AccessibilityEvent;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: ScreenCapture.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$waitFor$2$1$job$1", f = "ScreenCapture.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
final class ScreenCapture$waitFor$2$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Channel<Boolean> $changed;
    final /* synthetic */ String $condition;
    final /* synthetic */ String $value;
    int label;
    final /* synthetic */ ScreenCapture this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenCapture$waitFor$2$1$job$1(ScreenCapture screenCapture, String str, String str2, Channel<Boolean> channel, Continuation<? super ScreenCapture$waitFor$2$1$job$1> continuation) {
        super(2, continuation);
        this.this$0 = screenCapture;
        this.$condition = str;
        this.$value = str2;
        this.$changed = channel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScreenCapture$waitFor$2$1$job$1(this.this$0, this.$condition, this.$value, this.$changed, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ScreenCapture$waitFor$2$1$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<AccessibilityEvent> flowEventsFor = this.this$0.screen.getA11y().eventsFor(this.this$0.screen.getDisplayId$app_release());
            final String str = this.$condition;
            final String str2 = this.$value;
            final Channel<Boolean> channel = this.$changed;
            this.label = 1;
            if (flowEventsFor.collect(new FlowCollector() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$waitFor$2$1$job$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((AccessibilityEvent) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(AccessibilityEvent accessibilityEvent, Continuation<? super Unit> continuation) {
                    CharSequence className;
                    String string;
                    if (Intrinsics.areEqual(str, MainScreenWatch.KEY_ACTIVITY) && accessibilityEvent.getEventType() == 32 && (className = accessibilityEvent.getClassName()) != null && (string = className.toString()) != null && StringsKt.contains((CharSequence) string, (CharSequence) str2, true)) {
                        channel.mo11252trySendJP2dKIU(Boxing.boxBoolean(true));
                    } else if (!Intrinsics.areEqual(str, MainScreenWatch.KEY_ACTIVITY)) {
                        channel.mo11252trySendJP2dKIU(Boxing.boxBoolean(false));
                    }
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
