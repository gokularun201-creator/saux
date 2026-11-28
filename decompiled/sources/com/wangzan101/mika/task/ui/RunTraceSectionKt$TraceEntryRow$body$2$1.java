package com.wangzan101.mika.task.ui;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ProduceStateScope;
import com.wangzan101.mika.core.run.trace.TraceArchive;
import com.wangzan101.mika.core.run.trace.TraceRow;
import kotlin.Metadata;
import kotlin.Result;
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

/* JADX INFO: compiled from: RunTraceSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lcom/wangzan101/mika/core/run/trace/TraceArchive$Page;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.RunTraceSectionKt$TraceEntryRow$body$2$1", f = "RunTraceSection.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
final class RunTraceSectionKt$TraceEntryRow$body$2$1 extends SuspendLambda implements Function2<ProduceStateScope<TraceArchive.Page>, Continuation<? super Unit>, Object> {
    final /* synthetic */ TraceArchive $archive;
    final /* synthetic */ MutableIntState $page$delegate;
    final /* synthetic */ TraceRow $row;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunTraceSectionKt$TraceEntryRow$body$2$1(TraceArchive traceArchive, TraceRow traceRow, MutableIntState mutableIntState, Continuation<? super RunTraceSectionKt$TraceEntryRow$body$2$1> continuation) {
        super(2, continuation);
        this.$archive = traceArchive;
        this.$row = traceRow;
        this.$page$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RunTraceSectionKt$TraceEntryRow$body$2$1 runTraceSectionKt$TraceEntryRow$body$2$1 = new RunTraceSectionKt$TraceEntryRow$body$2$1(this.$archive, this.$row, this.$page$delegate, continuation);
        runTraceSectionKt$TraceEntryRow$body$2$1.L$0 = obj;
        return runTraceSectionKt$TraceEntryRow$body$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<TraceArchive.Page> produceStateScope, Continuation<? super Unit> continuation) {
        return ((RunTraceSectionKt$TraceEntryRow$body$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RunTraceSectionKt$TraceEntryRow$body$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunTraceSection.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/run/trace/TraceArchive$Page;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.ui.RunTraceSectionKt$TraceEntryRow$body$2$1$1", f = "RunTraceSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TraceArchive.Page>, Object> {
        final /* synthetic */ TraceArchive $archive;
        final /* synthetic */ MutableIntState $page$delegate;
        final /* synthetic */ TraceRow $row;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TraceArchive traceArchive, TraceRow traceRow, MutableIntState mutableIntState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$archive = traceArchive;
            this.$row = traceRow;
            this.$page$delegate = mutableIntState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$archive, this.$row, this.$page$delegate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TraceArchive.Page> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TraceArchive traceArchive = this.$archive;
            TraceRow traceRow = this.$row;
            MutableIntState mutableIntState = this.$page$delegate;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(TraceArchive.bodyPage$default(traceArchive, traceRow.getId(), RunTraceSectionKt.TraceEntryRow$lambda$21(mutableIntState) * 3000, 0, 4, null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                return null;
            }
            return objM9749constructorimpl;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProduceStateScope produceStateScope2 = (ProduceStateScope) this.L$0;
            this.L$0 = produceStateScope2;
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$archive, this.$row, this.$page$delegate, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objWithContext;
            produceStateScope = produceStateScope2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            produceStateScope = (ProduceStateScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        produceStateScope.setValue(obj);
        return Unit.INSTANCE;
    }
}
