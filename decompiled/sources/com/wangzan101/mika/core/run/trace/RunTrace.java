package com.wangzan101.mika.core.run.trace;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.InferenceProtocol;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunSink;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.settings.ProviderStore;
import io.opentelemetry.proto.trace.v1.Span;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okio.ByteString;

/* JADX INFO: compiled from: RunTrace.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001gB\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0014H\u0002J\u001a\u0010*\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00142\b\b\u0002\u0010+\u001a\u00020\u000eH\u0002Jn\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u001d2\u0016\u00100\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0006\u0012\u0004\u0018\u000102012\b\u00103\u001a\u0004\u0018\u00010\u001a2\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\u001e2\u001c\u00106\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020-07\u0012\u0006\u0012\u0004\u0018\u00010801H\u0080@¢\u0006\u0004\b9\u0010:JG\u0010;\u001a\u0004\u0018\u00010\u00142\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\u001e2\b\b\u0002\u0010@\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020CH\u0000¢\u0006\u0002\bDJ0\u0010E\u001a\u0004\u0018\u00010\u00142\u0006\u0010<\u001a\u00020=2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\u001e2\u0006\u0010@\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u001aH\u0002J\u001d\u0010H\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u0005H\u0000¢\u0006\u0002\bJJQ\u0010+\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u00142\u0006\u0010K\u001a\u00020\u001a2\b\u0010L\u001a\u0004\u0018\u00010\u00052\b\u0010M\u001a\u0004\u0018\u00010\u00052\b\u0010N\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010O\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010PH\u0000¢\u0006\u0004\bR\u0010SJ-\u0010T\u001a\u00020(2\u0006\u0010.\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u001a2\u0006\u0010V\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\u000eH\u0000¢\u0006\u0002\bWJ*\u0010X\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u001a2\b\u0010V\u001a\u0004\u0018\u00010\u001a2\u0006\u0010@\u001a\u00020\u000eH\u0002J\u0010\u0010Y\u001a\u00020(2\u0006\u0010Z\u001a\u00020[H\u0016J(\u0010\\\u001a\u00020\u00142\u0006\u0010U\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00052\u0006\u0010]\u001a\u00020^2\u0006\u0010@\u001a\u00020\u000eH\u0002J3\u0010_\u001a\u00020(2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0004\ba\u0010bJ\u0014\u0010c\u001a\u00020\u001a2\n\u0010Z\u001a\u00060\u000bj\u0002`\fH\u0002J.\u0010d\u001a\u0004\u0018\u0001He\"\u0004\b\u0000\u0010e2\b\u0010.\u001a\u0004\u0018\u00010\u000e2\f\u00106\u001a\b\u0012\u0004\u0012\u0002He0PH\u0082\b¢\u0006\u0002\u0010fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0017\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0004\u0012\u00020\u00140\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u001b\u001a \u0012\u0004\u0012\u00020\u001d\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u00190\u001e0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006h"}, d2 = {"Lcom/wangzan101/mika/core/run/trace/RunTrace;", "Lcom/wangzan101/mika/core/run/record/RunSink;", "archive", "Lcom/wangzan101/mika/core/run/trace/TraceArchive;", "byteLimit", "", "<init>", "(Lcom/wangzan101/mika/core/run/trace/TraceArchive;I)V", "getArchive$core", "()Lcom/wangzan101/mika/core/run/trace/TraceArchive;", "writeFailure", "Ljava/lang/Exception;", "Lkotlin/Exception;", "failedWriteStep", "", "Ljava/lang/Long;", "wallStart", "tickStart", "nowNanos", "root", "Lcom/wangzan101/mika/core/run/trace/LocalSpan;", "pending", "", "toolSpans", "", "Lkotlin/Pair;", "", "previous", "Ljava/util/IdentityHashMap;", "Lcom/wangzan101/mika/core/model/ChatModel;", "", "attempts", "toolsOpened", "", "outcome", "count", "bytes", "truncated", "recording", "checkpoint", "", "span", "seal", "end", "modelCall", "Lcom/wangzan101/mika/core/model/ModelReply;", "step", ProviderStore.USE_MODEL, "verb", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/tool/Verb;", "change", "messages", "Lcom/wangzan101/mika/core/model/Message;", "block", "Lkotlin/coroutines/Continuation;", "", "modelCall$core", "(ILcom/wangzan101/mika/core/model/ChatModel;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "begin", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/core/run/trace/TraceCall;", "body", "Lkotlinx/serialization/json/JsonObject;", RootControl.KEY_START, "provider", "protocol", "Lcom/wangzan101/mika/core/model/InferenceProtocol;", "begin$core", "beginPrepared", "blocks", "Lcom/wangzan101/mika/core/run/trace/RequestBlock;", "httpStatus", "code", "httpStatus$core", NotificationCompat.CATEGORY_STATUS, "input", "cached", "output", "replyText", "Lkotlin/Function0;", "Lcom/wangzan101/mika/core/run/trace/CapturedReply;", "end$core", "(Lcom/wangzan101/mika/core/run/trace/LocalSpan;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "toolStarted", "name", "callId", "toolStarted$core", "tool", NotificationCompat.CATEGORY_EVENT, "e", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "child", "kind", "Lio/opentelemetry/proto/trace/v1/Span$SpanKind;", RunFacts.LEGACY_FINISH, HelperHandoff.KEY_REASON, "finish$core", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "failureReason", "record", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/lang/Long;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "SpanLimitReached", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunTrace implements RunSink {
    private final TraceArchive archive;
    private final Map<Integer, Long> attempts;
    private final int byteLimit;
    private int bytes;
    private int count;
    private Long failedWriteStep;
    private String outcome;
    private final Set<LocalSpan> pending;
    private final IdentityHashMap<ChatModel, List<Pair<String, String>>> previous;
    private volatile boolean recording;
    private final LocalSpan root;
    private final long tickStart;
    private final Map<Pair<Integer, String>, LocalSpan> toolSpans;
    private boolean toolsOpened;
    private boolean truncated;
    private final long wallStart;
    private Exception writeFailure;

    /* JADX INFO: compiled from: RunTrace.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/wangzan101/mika/core/run/trace/RunTrace$SpanLimitReached;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class SpanLimitReached extends Exception {
    }

    public RunTrace(TraceArchive archive, int i) {
        Intrinsics.checkNotNullParameter(archive, "archive");
        this.archive = archive;
        this.byteLimit = i;
        this.wallStart = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        this.tickStart = System.nanoTime();
        LocalSpan attribute = new LocalSpan(LocalSpan.INSTANCE.randomId(16), "invoke_agent Mika", null, null, null, nowNanos(), 28, null).setAttribute("gen_ai.operation.name", "invoke_agent").setAttribute("mika.status", "partial").setAttribute("mika.trace.format_version", 2L);
        this.root = attribute;
        this.pending = new LinkedHashSet();
        this.toolSpans = new LinkedHashMap();
        this.previous = new IdentityHashMap<>();
        this.attempts = new LinkedHashMap();
        this.recording = true;
        checkpoint(attribute);
    }

    /* JADX INFO: renamed from: getArchive$core, reason: from getter */
    public final TraceArchive getArchive() {
        return this.archive;
    }

    @Override // com.wangzan101.mika.core.run.record.RunSink
    public void media(int i, byte[] bArr) {
        RunSink.DefaultImpls.media(this, i, bArr);
    }

    private final long nowNanos() {
        return this.wallStart + (System.nanoTime() - this.tickStart);
    }

    private final void checkpoint(LocalSpan span) {
        this.archive.store$core(LocalSpan.snapshot$default(span, 0L, 1, null));
    }

    static /* synthetic */ void seal$default(RunTrace runTrace, LocalSpan localSpan, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = runTrace.nowNanos();
        }
        runTrace.seal(localSpan, j);
    }

    private final void seal(LocalSpan span, long end) {
        try {
            this.archive.store$core(span.snapshot(end));
        } catch (Exception e) {
            if (this.writeFailure == null) {
                this.writeFailure = e;
                this.failedWriteStep = span.getStep();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, com.wangzan101.mika.core.model.ModelReply] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r2v15, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final Object modelCall$core(int i, ChatModel chatModel, Function1<? super String, ? extends Verb> function1, String str, List<Message> list, Function1<? super Continuation<? super ModelReply>, ? extends Object> function2, Continuation<? super ModelReply> continuation) throws Throwable {
        RunTrace$modelCall$1 runTrace$modelCall$1;
        TraceCall traceCall;
        TraceCall traceCall2;
        Ref.ObjectRef objectRef;
        if (continuation instanceof RunTrace$modelCall$1) {
            runTrace$modelCall$1 = (RunTrace$modelCall$1) continuation;
            traceCall = -2147483648;
            if ((runTrace$modelCall$1.label & Integer.MIN_VALUE) != 0) {
                runTrace$modelCall$1.label -= Integer.MIN_VALUE;
            } else {
                runTrace$modelCall$1 = new RunTrace$modelCall$1(this, continuation);
            }
        } else {
            runTrace$modelCall$1 = new RunTrace$modelCall$1(this, continuation);
        }
        RunTrace$modelCall$1 runTrace$modelCall$2 = runTrace$modelCall$1;
        Object objWithContext = runTrace$modelCall$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Ref.ObjectRef objectRef2 = runTrace$modelCall$2.label;
        Ref.ObjectRef objectRef3 = 1;
        try {
            if (objectRef2 != 0) {
                if (objectRef2 == 1) {
                    ResultKt.throwOnFailure(objWithContext);
                }
                if (objectRef2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef2 = (Ref.ObjectRef) runTrace$modelCall$2.L$2;
                Ref.ObjectRef objectRef4 = (Ref.ObjectRef) runTrace$modelCall$2.L$1;
                traceCall2 = (TraceCall) runTrace$modelCall$2.L$0;
                try {
                    ResultKt.throwOnFailure(objWithContext);
                    objectRef2 = objectRef2;
                    objectRef = objectRef4;
                    objectRef.element = (ModelReply) objWithContext;
                    objectRef2.element = "ok";
                    traceCall2.finish((String) objectRef2.element, (ModelReply) objectRef.element);
                    return objWithContext;
                } catch (CancellationException e) {
                    e = e;
                    objectRef2.element = RemoteStatus.CANCELLED;
                    throw e;
                }
            }
            ResultKt.throwOnFailure(objWithContext);
            if (!this.recording) {
                runTrace$modelCall$2.label = 1;
                objWithContext = function2.invoke(runTrace$modelCall$2);
                return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
            }
            TraceCall traceCall3 = new TraceCall(this, i, chatModel, function1, str, list);
            objectRef3 = new Ref.ObjectRef();
            objectRef2 = new Ref.ObjectRef();
            objectRef2.element = "error";
            try {
                RunTrace$modelCall$2 runTrace$modelCall$3 = new RunTrace$modelCall$2(function2, null);
                runTrace$modelCall$2.L$0 = traceCall3;
                runTrace$modelCall$2.L$1 = objectRef3;
                runTrace$modelCall$2.L$2 = objectRef2;
                runTrace$modelCall$2.label = 2;
                objWithContext = BuildersKt.withContext(traceCall3, runTrace$modelCall$3, runTrace$modelCall$2);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                traceCall2 = traceCall3;
                objectRef2 = objectRef2;
                objectRef = objectRef3;
                objectRef.element = (ModelReply) objWithContext;
                objectRef2.element = "ok";
                traceCall2.finish((String) objectRef2.element, (ModelReply) objectRef.element);
                return objWithContext;
            } catch (CancellationException e2) {
                e = e2;
                objectRef2.element = RemoteStatus.CANCELLED;
                throw e;
            } catch (Throwable th) {
                th = th;
                traceCall = traceCall3;
                traceCall.finish((String) objectRef2.element, (ModelReply) objectRef3.element);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final LocalSpan begin$core(TraceCall call, JsonObject body, List<Message> messages, long start, String provider, InferenceProtocol protocol) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        if (!this.recording) {
            return null;
        }
        try {
            return beginPrepared(call, TracePayload.INSTANCE.blocks(body, messages, call.getVerb(), protocol), start, provider);
        } catch (Exception unused) {
            finish$core("capture_error", Long.valueOf(call.getStep()), "request");
            return null;
        } catch (StackOverflowError unused2) {
            finish$core("capture_error", Long.valueOf(call.getStep()), "request");
            return null;
        }
    }

    private final synchronized LocalSpan beginPrepared(TraceCall call, List<RequestBlock> blocks, long start, String provider) {
        LocalSpan localSpan;
        Integer next;
        int iMin;
        int iIntValue;
        String path;
        try {
            Long lValueOf = Long.valueOf(call.getStep());
            localSpan = null;
            if (this.recording) {
                if (this.writeFailure != null) {
                    finish$core$default(this, null, null, null, 7, null);
                } else {
                    try {
                        try {
                            LocalSpan localSpanChild = child("chat " + TracePayload.INSTANCE.label(call.getModel().getName()), call.getStep(), Span.SpanKind.SPAN_KIND_CLIENT, start);
                            Long l = this.attempts.get(Integer.valueOf(call.getStep()));
                            long jLongValue = (l != null ? l.longValue() : 0L) + 1;
                            this.attempts.put(Integer.valueOf(call.getStep()), Long.valueOf(jLongValue));
                            localSpanChild.setAttribute("gen_ai.operation.name", "chat").setAttribute("gen_ai.request.model", TracePayload.INSTANCE.label(call.getModel().getName())).setAttribute("mika.attempt", jLongValue).setAttribute("mika.request.captured", true);
                            localSpanChild.setAttribute("gen_ai.provider.name", provider);
                            String[] strArr = new String[2];
                            String str = "tools_opened";
                            if (!this.toolsOpened) {
                                str = null;
                            }
                            strArr[0] = str;
                            strArr[1] = call.takeChange();
                            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), ",", null, null, 0, null, null, 62, null);
                            if (strJoinToString$default.length() > 0) {
                                localSpanChild.setAttribute("mika.context.change", strJoinToString$default);
                            }
                            this.toolsOpened = false;
                            List<RequestBlock> list = blocks;
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            for (RequestBlock requestBlock : list) {
                                arrayList.add(TuplesKt.to(requestBlock.getPath(), requestBlock.getDigest()));
                            }
                            ArrayList arrayList2 = arrayList;
                            List<Pair<String, String>> listPut = this.previous.put(call.getModel(), arrayList2);
                            if (listPut == null) {
                                iMin = 0;
                            } else {
                                Iterator<Integer> it = RangesKt.until(0, Math.min(listPut.size(), blocks.size())).iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                    iIntValue = next.intValue();
                                } while (Intrinsics.areEqual(listPut.get(iIntValue), arrayList2.get(iIntValue)));
                                Integer num = next;
                                if (num != null) {
                                    iMin = num.intValue();
                                } else {
                                    iMin = Math.min(listPut.size(), blocks.size());
                                }
                            }
                            if (listPut == null) {
                                path = "first";
                            } else if (iMin == blocks.size() && iMin == listPut.size()) {
                                path = "same";
                            } else if (iMin == listPut.size()) {
                                path = "append " + blocks.get(iMin).getPath();
                            } else if (iMin == blocks.size()) {
                                path = "removed " + ((Object) listPut.get(iMin).getFirst());
                            } else if (Intrinsics.areEqual(listPut.get(iMin).getFirst(), blocks.get(iMin).getPath())) {
                                path = blocks.get(iMin).getPath();
                            } else {
                                ArrayList arrayList3 = arrayList2;
                                if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                                    Iterator it2 = arrayList3.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (Intrinsics.areEqual(((Pair) it2.next()).getFirst(), listPut.get(iMin).getFirst())) {
                                                path = blocks.get(iMin).getPath();
                                            }
                                        }
                                    }
                                }
                                path = "removed " + ((Object) listPut.get(iMin).getFirst());
                            }
                            localSpanChild.setAttribute("mika.context.first_changed_block", path);
                            ArrayList arrayList4 = new ArrayList();
                            for (RequestBlock requestBlock2 : blocks) {
                                byte[] bytes = requestBlock2.getText().getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                String strHex = ByteString.Companion.of$default(ByteString.INSTANCE, bytes, 0, 0, 3, null).sha256().hex();
                                if (this.bytes + (this.archive.hasBlock$core(strHex) ? 0 : bytes.length) + ((arrayList4.size() + 1) * 192) > this.byteLimit) {
                                    localSpanChild.setAttribute("mika.status", "truncated");
                                    arrayList4.add(new BodyPart(requestBlock2.getPath(), null, true, "run_body_limit"));
                                    this.bytes += this.archive.writeBody$core(localSpanChild.getId(), arrayList4);
                                    checkpoint(localSpanChild);
                                    finish$core("run_body_limit", Long.valueOf(call.getStep()), requestBlock2.getPath());
                                } else {
                                    if (requestBlock2.getTruncation() != null) {
                                        this.truncated = true;
                                    }
                                    this.bytes += this.archive.putBlock$core(strHex, bytes, requestBlock2.getPath());
                                    arrayList4.add(new BodyPart(requestBlock2.getPath(), strHex, requestBlock2.getTruncation() != null, requestBlock2.getTruncation()));
                                }
                            }
                            this.bytes += this.archive.writeBody$core(localSpanChild.getId(), arrayList4);
                            checkpoint(localSpanChild);
                            localSpan = localSpanChild;
                        } catch (Exception e) {
                            String strFailureReason = failureReason(e);
                            TraceDiskFull traceDiskFull = e instanceof TraceDiskFull ? (TraceDiskFull) e : null;
                            finish$core(strFailureReason, lValueOf, traceDiskFull != null ? traceDiskFull.getBlock() : null);
                        }
                    } catch (StackOverflowError unused) {
                        finish$core$default(this, "capture_error", lValueOf, null, 4, null);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return localSpan;
    }

    public final synchronized void httpStatus$core(LocalSpan span, int code) {
        Intrinsics.checkNotNullParameter(span, "span");
        if (this.pending.contains(span)) {
            span.setAttribute("http.response.status_code", code);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void end$core$default(RunTrace runTrace, LocalSpan localSpan, String str, Integer num, Integer num2, Integer num3, Function0 function0, int i, Object obj) {
        if ((i & 32) != 0) {
            function0 = null;
        }
        runTrace.end$core(localSpan, str, num, num2, num3, function0);
    }

    public final synchronized void end$core(LocalSpan span, String status, Integer input, Integer cached, Integer output, Function0<CapturedReply> replyText) {
        try {
            Intrinsics.checkNotNullParameter(status, "status");
            if (span != null && this.recording && this.pending.contains(span)) {
                Long step = span.getStep();
                if (this.recording) {
                    if (this.writeFailure != null) {
                        finish$core$default(this, null, null, null, 7, null);
                    } else {
                        if (input != null) {
                            try {
                                span.setAttribute("gen_ai.usage.input_tokens", input.intValue());
                            } catch (Exception e) {
                                String strFailureReason = failureReason(e);
                                TraceDiskFull traceDiskFull = e instanceof TraceDiskFull ? (TraceDiskFull) e : null;
                                finish$core(strFailureReason, step, traceDiskFull != null ? traceDiskFull.getBlock() : null);
                            } catch (StackOverflowError unused) {
                                finish$core$default(this, "capture_error", step, null, 4, null);
                            }
                        }
                        if (cached != null) {
                            span.setAttribute("gen_ai.usage.cache_read.input_tokens", cached.intValue());
                        }
                        if (output != null) {
                            span.setAttribute("gen_ai.usage.output_tokens", output.intValue());
                        }
                        if (replyText != null) {
                            CapturedReply capturedReplyInvoke = replyText.invoke();
                            byte[] bytes = capturedReplyInvoke.getText().getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            boolean z = this.bytes + bytes.length <= this.byteLimit;
                            String truncation = z ? capturedReplyInvoke.getTruncation() : "run_body_limit";
                            if (truncation != null) {
                                this.truncated = true;
                                span.setAttribute("mika.trace.reply_truncation", truncation);
                            }
                            if (!z) {
                                bytes = "[truncated]".getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            }
                            this.archive.writeReply$core(span.getId(), bytes);
                            this.bytes += bytes.length;
                        }
                        span.setAttribute("mika.status", status);
                        if (Intrinsics.areEqual(status, "error")) {
                            span.error();
                        }
                        this.pending.remove(span);
                        seal$default(this, span, 0L, 2, null);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void toolStarted$core(int step, String name, String callId, long start) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(callId, "callId");
        Long lValueOf = Long.valueOf(step);
        if (this.recording) {
            if (this.writeFailure != null) {
                finish$core$default(this, null, null, null, 7, null);
            } else {
                try {
                    LocalSpan olVar = tool(step, name, callId, start);
                    this.toolSpans.put(TuplesKt.to(Integer.valueOf(step), callId), olVar);
                    checkpoint(olVar);
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e) {
                    String strFailureReason = failureReason(e);
                    TraceDiskFull traceDiskFull = e instanceof TraceDiskFull ? (TraceDiskFull) e : null;
                    finish$core(strFailureReason, lValueOf, traceDiskFull != null ? traceDiskFull.getBlock() : null);
                } catch (StackOverflowError unused) {
                    finish$core$default(this, "capture_error", lValueOf, null, 4, null);
                }
            }
        }
    }

    private final LocalSpan tool(int step, String name, String callId, long start) throws SpanLimitReached {
        String strLabel = TracePayload.INSTANCE.label(name);
        LocalSpan localSpanChild = child("execute_tool " + strLabel, step, Span.SpanKind.SPAN_KIND_INTERNAL, start);
        localSpanChild.setAttribute("gen_ai.operation.name", "execute_tool");
        localSpanChild.setAttribute("gen_ai.tool.name", strLabel);
        if (callId != null) {
            localSpanChild.setAttribute("gen_ai.tool.call.id", TracePayload.INSTANCE.label(callId));
        }
        return localSpanChild;
    }

    @Override // com.wangzan101.mika.core.run.record.RunSink
    public synchronized void event(RunEvent e) {
        LocalSpan olVar;
        Object objM9749constructorimpl;
        JsonPrimitive jsonPrimitive;
        Intrinsics.checkNotNullParameter(e, "e");
        RunEvent.ToolResult toolResult = e instanceof RunEvent.ToolResult ? (RunEvent.ToolResult) e : null;
        Long lValueOf = toolResult != null ? Long.valueOf(toolResult.getStep()) : null;
        if (this.recording) {
            if (this.writeFailure != null) {
                finish$core$default(this, null, null, null, 7, null);
            } else {
                try {
                    boolean z = true;
                    if (e instanceof RunEvent.ToolResult) {
                        if (Intrinsics.areEqual(((RunEvent.ToolResult) e).getSource(), ProviderStore.USE_MODEL)) {
                            String callId = ((RunEvent.ToolResult) e).getCallId();
                            if (callId == null || (olVar = this.toolSpans.remove(TuplesKt.to(Integer.valueOf(((RunEvent.ToolResult) e).getStep()), callId))) == null) {
                                olVar = tool(((RunEvent.ToolResult) e).getStep(), ((RunEvent.ToolResult) e).getTool(), ((RunEvent.ToolResult) e).getCallId(), ((RunEvent.ToolResult) e).getAtMs() - ((RunEvent.ToolResult) e).getDurationMs());
                            }
                            olVar.setAttribute("mika.tool.duration_ms", ((RunEvent.ToolResult) e).getDurationMs());
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                RunTrace runTrace = this;
                                JsonElement jsonElement = (JsonElement) JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(((RunEvent.ToolResult) e).getResultJson())).get((Object) "ok");
                                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf((jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? false : Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive), (Object) false)));
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                            }
                            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                                objM9749constructorimpl = false;
                            }
                            if (!((Boolean) objM9749constructorimpl).booleanValue() && !new Regex("^\\{\\s*\"ok\"\\s*:\\s*false\\b").containsMatchIn(((RunEvent.ToolResult) e).getResultJson())) {
                                z = false;
                            }
                            olVar.setAttribute("mika.status", z ? "error" : "ok");
                            if (z) {
                                olVar.error();
                            }
                            seal(olVar, TimeUnit.MILLISECONDS.toNanos(((RunEvent.ToolResult) e).getAtMs()));
                            this.pending.remove(olVar);
                        }
                    } else if (e instanceof RunEvent.State) {
                        if (Intrinsics.areEqual(((RunEvent.State) e).getName(), "tools_opened")) {
                            this.toolsOpened = true;
                        }
                    } else if (e instanceof RunEvent.TaskEnded) {
                        this.outcome = ((RunEvent.TaskEnded) e).getOutcome();
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e2) {
                    String strFailureReason = failureReason(e2);
                    TraceDiskFull traceDiskFull = e2 instanceof TraceDiskFull ? (TraceDiskFull) e2 : null;
                    finish$core(strFailureReason, lValueOf, traceDiskFull != null ? traceDiskFull.getBlock() : null);
                } catch (StackOverflowError unused) {
                    finish$core$default(this, "capture_error", lValueOf, null, 4, null);
                }
            }
        }
    }

    private final LocalSpan child(String name, int step, Span.SpanKind kind, long start) throws SpanLimitReached {
        int i = this.count;
        if (i >= 1024) {
            throw new SpanLimitReached();
        }
        this.count = i + 1;
        long j = step;
        LocalSpan attribute = new LocalSpan(this.root.getTraceId(), name, this.root, kind, Long.valueOf(j), TimeUnit.MILLISECONDS.toNanos(start)).setAttribute("mika.step.index", j).setAttribute("mika.sequence", this.count).setAttribute("mika.status", "partial");
        this.pending.add(attribute);
        return attribute;
    }

    public static /* synthetic */ void finish$core$default(RunTrace runTrace, String str, Long l, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            l = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        runTrace.finish$core(str, l, str2);
    }

    public final synchronized void finish$core(String reason, Long step, String block) {
        String str;
        if (this.recording) {
            this.recording = false;
            boolean zIsEmpty = this.pending.isEmpty();
            Iterator<T> it = this.pending.iterator();
            while (it.hasNext()) {
                seal$default(this, (LocalSpan) it.next(), 0L, 2, null);
            }
            this.pending.clear();
            this.toolSpans.clear();
            this.previous.clear();
            Exception exc = this.writeFailure;
            if (reason == null) {
                if (exc != null) {
                    reason = failureReason(exc);
                } else if (Intrinsics.areEqual(this.outcome, RemoteStatus.CANCELLED)) {
                    reason = "run_cancelled";
                } else if (!zIsEmpty) {
                    reason = "unfinished_spans";
                } else {
                    reason = this.outcome == null ? "missing_run_outcome" : null;
                }
            }
            if (reason != null || this.truncated) {
                str = "partial";
            } else {
                str = this.outcome;
                Intrinsics.checkNotNull(str);
            }
            if (reason != null) {
                this.root.setAttribute("mika.trace.stop_reason", reason);
            }
            if (step == null) {
                step = this.failedWriteStep;
            }
            if (step != null) {
                this.root.setAttribute("mika.trace.stopped_step", step.longValue());
            }
            if (block == null) {
                TraceDiskFull traceDiskFull = exc instanceof TraceDiskFull ? (TraceDiskFull) exc : null;
                block = traceDiskFull != null ? traceDiskFull.getBlock() : null;
            }
            if (block != null) {
                this.root.setAttribute("mika.trace.stopped_block", block);
            }
            String str2 = this.outcome;
            if (str2 != null) {
                this.root.setAttribute("mika.run.outcome", str2);
            }
            this.root.setAttribute("mika.status", str);
            if (Intrinsics.areEqual(str, "failed") || Intrinsics.areEqual(str, "error")) {
                this.root.error();
            }
            seal$default(this, this.root, 0L, 2, null);
        }
    }

    private final String failureReason(Exception e) {
        if (e instanceof SpanLimitReached) {
            return "span_limit";
        }
        if (e instanceof TraceDiskFull) {
            return "storage_limit";
        }
        return e instanceof IOException ? "write_error" : "capture_error";
    }

    private final <T> T record(Long step, Function0<? extends T> block) {
        if (!this.recording) {
            return null;
        }
        if (this.writeFailure != null) {
            finish$core$default(this, null, null, null, 7, null);
            return null;
        }
        try {
            return block.invoke();
        } catch (Exception e) {
            String strFailureReason = failureReason(e);
            TraceDiskFull traceDiskFull = e instanceof TraceDiskFull ? (TraceDiskFull) e : null;
            finish$core(strFailureReason, step, traceDiskFull != null ? traceDiskFull.getBlock() : null);
            return null;
        } catch (StackOverflowError unused) {
            finish$core$default(this, "capture_error", step, null, 4, null);
            return null;
        }
    }
}
