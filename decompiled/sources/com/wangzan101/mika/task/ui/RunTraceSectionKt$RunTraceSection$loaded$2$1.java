package com.wangzan101.mika.task.ui;

import androidx.compose.runtime.ProduceStateScope;
import com.wangzan101.mika.core.run.trace.TraceArchive;
import com.wangzan101.mika.core.run.trace.TraceRow;
import com.wangzan101.mika.core.run.trace.TraceStore;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RunTraceSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/run/trace/TraceArchive;", "", "Lcom/wangzan101/mika/core/run/trace/TraceRow;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.RunTraceSectionKt$RunTraceSection$loaded$2$1", f = "RunTraceSection.kt", i = {0, 0, 0, 1, 1}, l = {55, 59}, m = "invokeSuspend", n = {"$this$produceState", "archive", "live", "$this$produceState", "archive"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1"})
final class RunTraceSectionKt$RunTraceSection$loaded$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Pair<? extends TraceArchive, ? extends List<? extends TraceRow>>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $runId;
    final /* synthetic */ TraceStore $store;
    private /* synthetic */ Object L$0;
    Object L$1;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunTraceSectionKt$RunTraceSection$loaded$2$1(TraceStore traceStore, String str, Continuation<? super RunTraceSectionKt$RunTraceSection$loaded$2$1> continuation) {
        super(2, continuation);
        this.$store = traceStore;
        this.$runId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RunTraceSectionKt$RunTraceSection$loaded$2$1 runTraceSectionKt$RunTraceSection$loaded$2$1 = new RunTraceSectionKt$RunTraceSection$loaded$2$1(this.$store, this.$runId, continuation);
        runTraceSectionKt$RunTraceSection$loaded$2$1.L$0 = obj;
        return runTraceSectionKt$RunTraceSection$loaded$2$1;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProduceStateScope<Pair<TraceArchive, List<TraceRow>>> produceStateScope, Continuation<? super Unit> continuation) {
        return ((RunTraceSectionKt$RunTraceSection$loaded$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProduceStateScope<Pair<? extends TraceArchive, ? extends List<? extends TraceRow>>> produceStateScope, Continuation<? super Unit> continuation) {
        return invoke2((ProduceStateScope<Pair<TraceArchive, List<TraceRow>>>) produceStateScope, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x006c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:19:0x007e  */
    /* JADX WARN: Code duplicated, block: B:21:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0090  */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0090 -> B:11:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L34
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r1 = r11.L$1
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            java.lang.Object r4 = r11.L$0
            androidx.compose.runtime.ProduceStateScope r4 = (androidx.compose.runtime.ProduceStateScope) r4
            kotlin.ResultKt.throwOnFailure(r12)
            r12 = r4
            goto L40
        L1b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L23:
            boolean r1 = r11.Z$0
            java.lang.Object r4 = r11.L$1
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
            java.lang.Object r5 = r11.L$0
            androidx.compose.runtime.ProduceStateScope r5 = (androidx.compose.runtime.ProduceStateScope) r5
            kotlin.ResultKt.throwOnFailure(r12)
            r10 = r4
            r4 = r1
            r1 = r10
            goto L6f
        L34:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.L$0
            androidx.compose.runtime.ProduceStateScope r12 = (androidx.compose.runtime.ProduceStateScope) r12
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
        L40:
            com.wangzan101.mika.core.run.trace.TraceStore r4 = r11.$store
            java.lang.String r5 = r11.$runId
            boolean r4 = r4.recording(r5)
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            com.wangzan101.mika.task.ui.RunTraceSectionKt$RunTraceSection$loaded$2$1$1 r6 = new com.wangzan101.mika.task.ui.RunTraceSectionKt$RunTraceSection$loaded$2$1$1
            com.wangzan101.mika.core.run.trace.TraceStore r7 = r11.$store
            java.lang.String r8 = r11.$runId
            r9 = 0
            r6.<init>(r1, r7, r8, r9)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = r11
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r11.L$0 = r12
            r11.L$1 = r1
            r11.Z$0 = r4
            r11.label = r3
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r7)
            if (r5 != r0) goto L6c
            return r0
        L6c:
            r10 = r5
            r5 = r12
            r12 = r10
        L6f:
            kotlin.Pair r12 = (kotlin.Pair) r12
            if (r12 == 0) goto L7c
            java.lang.Object r6 = r12.getFirst()
            r1.element = r6
            r5.setValue(r12)
        L7c:
            if (r4 == 0) goto L92
            r12 = r11
            kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
            r11.L$0 = r5
            r11.L$1 = r1
            r11.label = r2
            r6 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r6, r12)
            if (r12 != r0) goto L90
            return r0
        L90:
            r12 = r5
            goto L40
        L92:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.task.ui.RunTraceSectionKt$RunTraceSection$loaded$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RunTraceSectionKt$RunTraceSection$loaded$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunTraceSection.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/run/trace/TraceArchive;", "", "Lcom/wangzan101/mika/core/run/trace/TraceRow;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.ui.RunTraceSectionKt$RunTraceSection$loaded$2$1$1", f = "RunTraceSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends TraceArchive, ? extends List<? extends TraceRow>>>, Object> {
        final /* synthetic */ Ref.ObjectRef<TraceArchive> $archive;
        final /* synthetic */ String $runId;
        final /* synthetic */ TraceStore $store;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Ref.ObjectRef<TraceArchive> objectRef, TraceStore traceStore, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$archive = objectRef;
            this.$store = traceStore;
            this.$runId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$archive, this.$store, this.$runId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends TraceArchive, ? extends List<? extends TraceRow>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<TraceArchive, ? extends List<TraceRow>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<TraceArchive, ? extends List<TraceRow>>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<TraceRow> listEmptyList;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TraceArchive traceArchiveArchive = this.$archive.element;
            if (traceArchiveArchive == null) {
                traceArchiveArchive = this.$store.archive(this.$runId);
            }
            if (traceArchiveArchive == null) {
                return null;
            }
            try {
                listEmptyList = traceArchiveArchive.rows();
            } catch (IOException unused) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return TuplesKt.to(traceArchiveArchive, listEmptyList);
        }
    }
}
