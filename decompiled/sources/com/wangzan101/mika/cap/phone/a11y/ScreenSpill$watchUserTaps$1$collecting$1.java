package com.wangzan101.mika.cap.phone.a11y;

import android.os.SystemClock;
import android.view.accessibility.AccessibilityEvent;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ScreenSpill.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenSpill$watchUserTaps$1$collecting$1", f = "ScreenSpill.kt", i = {}, l = {TarConstants.SPARSELEN_GNU}, m = "invokeSuspend", n = {}, s = {})
final class ScreenSpill$watchUserTaps$1$collecting$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ScreenSpill this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenSpill$watchUserTaps$1$collecting$1(ScreenSpill screenSpill, Continuation<? super ScreenSpill$watchUserTaps$1$collecting$1> continuation) {
        super(2, continuation);
        this.this$0 = screenSpill;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScreenSpill$watchUserTaps$1$collecting$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ScreenSpill$watchUserTaps$1$collecting$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<AccessibilityEvent> flowEventsFor = this.this$0.screen.getA11y().eventsFor(0);
            final ScreenSpill screenSpill = this.this$0;
            this.label = 1;
            if (flowEventsFor.collect(new FlowCollector() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenSpill$watchUserTaps$1$collecting$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((AccessibilityEvent) obj2, (Continuation<? super Unit>) continuation);
                }

                /* JADX WARN: Code duplicated, block: B:16:0x003a A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:17:0x003c  */
                /* JADX WARN: Code duplicated, block: B:18:0x0041  */
                /* JADX WARN: Code duplicated, block: B:21:0x0053  */
                /* JADX WARN: Code duplicated, block: B:25:0x006b A[LOOP:0: B:23:0x005d->B:25:0x006b, LOOP_END] */
                public final Object emit(AccessibilityEvent accessibilityEvent, Continuation<? super Unit> continuation) {
                    long jUptimeMillis;
                    boolean z = accessibilityEvent.getEventType() == 1048576;
                    if (MainScreenSpill.INSTANCE.isUserTap(accessibilityEvent.getEventType())) {
                        if (!z) {
                            CharSequence packageName = accessibilityEvent.getPackageName();
                            if (!Intrinsics.areEqual(packageName != null ? packageName.toString() : null, screenSpill.screen.getA11y().getPackageName())) {
                                if (z) {
                                    jUptimeMillis = accessibilityEvent.getEventTime();
                                } else {
                                    jUptimeMillis = SystemClock.uptimeMillis();
                                }
                                ConcurrentLinkedDeque<MainScreenSpill.Tap> userTaps$app_release = screenSpill.getUserTaps$app_release();
                                CharSequence packageName2 = accessibilityEvent.getPackageName();
                                userTaps$app_release.addLast(new MainScreenSpill.Tap(jUptimeMillis, packageName2 != null ? packageName2.toString() : null));
                                while (screenSpill.getUserTaps$app_release().size() > 32) {
                                    screenSpill.getUserTaps$app_release().pollFirst();
                                }
                            }
                        } else {
                            if (z) {
                                jUptimeMillis = accessibilityEvent.getEventTime();
                            } else {
                                jUptimeMillis = SystemClock.uptimeMillis();
                            }
                            ConcurrentLinkedDeque<MainScreenSpill.Tap> userTaps$app_release2 = screenSpill.getUserTaps$app_release();
                            CharSequence packageName3 = accessibilityEvent.getPackageName();
                            userTaps$app_release2.addLast(new MainScreenSpill.Tap(jUptimeMillis, packageName3 != null ? packageName3.toString() : null));
                            while (screenSpill.getUserTaps$app_release().size() > 32) {
                                screenSpill.getUserTaps$app_release().pollFirst();
                            }
                        }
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
