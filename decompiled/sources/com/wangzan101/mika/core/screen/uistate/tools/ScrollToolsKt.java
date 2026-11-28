package com.wangzan101.mika.core.screen.uistate.tools;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.ScreenSessionKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ScrollTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\u001a@\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u0082@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"swipeNormalized", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "x1", "", "y1", "x2", "y2", "durationMs", "", "(Lcom/wangzan101/mika/core/tool/ToolContext;IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScrollToolsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.ScrollToolsKt$swipeNormalized$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScrollTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.ScrollToolsKt", f = "ScrollTools.kt", i = {0, 0, 0, 0, 0, 0}, l = {TaskService.REQUEST_CLOSE_KEPT, 100}, m = "swipeNormalized", n = {"ctx", "x1", "y1", "x2", "y2", "durationMs"}, s = {"L$0", "I$0", "I$1", "I$2", "I$3", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScrollToolsKt.swipeNormalized(null, 0, 0, 0, 0, 0L, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object swipeNormalized(ToolContext toolContext, int i, int i2, int i3, int i4, long j, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        ToolContext toolContext2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objLastOrSnapshot = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = anonymousClass2.label;
        if (i5 != 0) {
            if (i5 == 1) {
                j = anonymousClass2.J$0;
                i4 = anonymousClass2.I$3;
                i3 = anonymousClass2.I$2;
                i2 = anonymousClass2.I$1;
                i = anonymousClass2.I$0;
                toolContext = (ToolContext) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objLastOrSnapshot);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                toolContext2 = (ToolContext) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objLastOrSnapshot);
            }
            return ScreenContextKt.action(toolContext2, (ActionResult) objLastOrSnapshot);
        }
        ResultKt.throwOnFailure(objLastOrSnapshot);
        anonymousClass2.L$0 = toolContext;
        anonymousClass2.I$0 = i;
        anonymousClass2.I$1 = i2;
        anonymousClass2.I$2 = i3;
        anonymousClass2.I$3 = i4;
        anonymousClass2.J$0 = j;
        anonymousClass2.label = 1;
        objLastOrSnapshot = ScreenContextKt.lastOrSnapshot(toolContext, anonymousClass2);
        if (objLastOrSnapshot == coroutine_suspended) {
            return coroutine_suspended;
        }
        Object obj = objLastOrSnapshot;
        ToolContext toolContext3 = toolContext;
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) obj;
        ScreenPort screen = ScreenContextKt.getScreen(toolContext3);
        int px = ScreenSessionKt.toPx(i, screenSnapshot.getWidth());
        int px2 = ScreenSessionKt.toPx(i2, screenSnapshot.getHeight());
        int px3 = ScreenSessionKt.toPx(i3, screenSnapshot.getWidth());
        int px4 = ScreenSessionKt.toPx(i4, screenSnapshot.getHeight());
        anonymousClass2.L$0 = toolContext3;
        anonymousClass2.label = 2;
        Object objSwipe = screen.swipe(px, px2, px3, px4, j, anonymousClass2);
        if (objSwipe == coroutine_suspended) {
            return coroutine_suspended;
        }
        objLastOrSnapshot = objSwipe;
        toolContext2 = toolContext3;
        return ScreenContextKt.action(toolContext2, (ActionResult) objLastOrSnapshot);
    }
}
