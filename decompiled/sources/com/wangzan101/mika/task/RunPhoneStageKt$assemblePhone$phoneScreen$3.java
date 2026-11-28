package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.phone.a11y.CalendarBulkWriter;
import com.wangzan101.mika.core.screen.uistate.SystemAction;
import com.wangzan101.mika.core.screen.uistate.SystemActionResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/SystemActionResult;", "events", "", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction$AddCalendarEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$assemblePhone$phoneScreen$3", f = "RunPhoneStage.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
final class RunPhoneStageKt$assemblePhone$phoneScreen$3 extends SuspendLambda implements Function2<List<? extends SystemAction.AddCalendarEvent>, Continuation<? super SystemActionResult>, Object> {
    final /* synthetic */ TaskRun $this_assemblePhone;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPhoneStageKt$assemblePhone$phoneScreen$3(TaskRun taskRun, Continuation<? super RunPhoneStageKt$assemblePhone$phoneScreen$3> continuation) {
        super(2, continuation);
        this.$this_assemblePhone = taskRun;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RunPhoneStageKt$assemblePhone$phoneScreen$3 runPhoneStageKt$assemblePhone$phoneScreen$3 = new RunPhoneStageKt$assemblePhone$phoneScreen$3(this.$this_assemblePhone, continuation);
        runPhoneStageKt$assemblePhone$phoneScreen$3.L$0 = obj;
        return runPhoneStageKt$assemblePhone$phoneScreen$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
        return invoke2((List<SystemAction.AddCalendarEvent>) list, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
        return ((RunPhoneStageKt$assemblePhone$phoneScreen$3) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPhoneStageKt$assemblePhone$phoneScreen$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunPhoneStage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/SystemActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$assemblePhone$phoneScreen$3$1", f = "RunPhoneStage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SystemActionResult>, Object> {
        final /* synthetic */ List<SystemAction.AddCalendarEvent> $events;
        final /* synthetic */ TaskRun $this_assemblePhone;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TaskRun taskRun, List<SystemAction.AddCalendarEvent> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_assemblePhone = taskRun;
            this.$events = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_assemblePhone, this.$events, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SystemActionResult> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return CalendarBulkWriter.INSTANCE.insert(this.$this_assemblePhone.getService(), this.$events);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List list = (List) this.L$0;
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$this_assemblePhone, list, null), this);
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
