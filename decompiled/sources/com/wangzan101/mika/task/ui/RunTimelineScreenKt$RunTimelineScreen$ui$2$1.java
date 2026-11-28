package com.wangzan101.mika.task.ui;

import androidx.compose.runtime.ProduceStateScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: RunTimelineScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lcom/wangzan101/mika/task/ui/TimelineUi;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.RunTimelineScreenKt$RunTimelineScreen$ui$2$1", f = "RunTimelineScreen.kt", i = {0, 1}, l = {97, 100}, m = "invokeSuspend", n = {"$this$produceState", "$this$produceState"}, s = {"L$0", "L$0"})
final class RunTimelineScreenKt$RunTimelineScreen$ui$2$1 extends SuspendLambda implements Function2<ProduceStateScope<TimelineUi>, Continuation<? super Unit>, Object> {
    final /* synthetic */ RunTimelineViewModel $vm;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunTimelineScreenKt$RunTimelineScreen$ui$2$1(RunTimelineViewModel runTimelineViewModel, Continuation<? super RunTimelineScreenKt$RunTimelineScreen$ui$2$1> continuation) {
        super(2, continuation);
        this.$vm = runTimelineViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RunTimelineScreenKt$RunTimelineScreen$ui$2$1 runTimelineScreenKt$RunTimelineScreen$ui$2$1 = new RunTimelineScreenKt$RunTimelineScreen$ui$2$1(this.$vm, continuation);
        runTimelineScreenKt$RunTimelineScreen$ui$2$1.L$0 = obj;
        return runTimelineScreenKt$RunTimelineScreen$ui$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<TimelineUi> produceStateScope, Continuation<? super Unit> continuation) {
        return ((RunTimelineScreenKt$RunTimelineScreen$ui$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x004c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0077 -> B:7:0x0016). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        ProduceStateScope produceStateScope2;
        TimelineUi timelineUi;
        TimelineUi.Ready ready;
        TimelineHeader header;
        Object objWithContext;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            produceStateScope = (ProduceStateScope) this.L$0;
            this.L$0 = produceStateScope;
            this.label = 1;
            objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RunTimelineScreenKt$RunTimelineScreen$ui$2$1$next$1(this.$vm, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            produceStateScope2 = produceStateScope;
            obj = objWithContext;
            timelineUi = (TimelineUi) obj;
            produceStateScope2.setValue(timelineUi);
            if (timelineUi instanceof TimelineUi.Ready) {
                ready = (TimelineUi.Ready) timelineUi;
            } else {
                ready = null;
            }
            if (ready == null) {
            }
            return Unit.INSTANCE;
        }
        if (i == 1) {
            produceStateScope2 = (ProduceStateScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            timelineUi = (TimelineUi) obj;
            produceStateScope2.setValue(timelineUi);
            if (timelineUi instanceof TimelineUi.Ready) {
                ready = (TimelineUi.Ready) timelineUi;
            } else {
                ready = null;
            }
            if (ready == null && (header = ready.getHeader()) != null && header.getRunning()) {
                this.L$0 = produceStateScope2;
                this.label = 2;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            produceStateScope2 = (ProduceStateScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        produceStateScope = produceStateScope2;
        this.L$0 = produceStateScope;
        this.label = 1;
        objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RunTimelineScreenKt$RunTimelineScreen$ui$2$1$next$1(this.$vm, null), this);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        produceStateScope2 = produceStateScope;
        obj = objWithContext;
        timelineUi = (TimelineUi) obj;
        produceStateScope2.setValue(timelineUi);
        if (timelineUi instanceof TimelineUi.Ready) {
            ready = (TimelineUi.Ready) timelineUi;
        } else {
            ready = null;
        }
        if (ready == null) {
        }
        return Unit.INSTANCE;
    }
}
