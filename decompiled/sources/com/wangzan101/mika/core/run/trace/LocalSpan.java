package com.wangzan101.mika.core.run.trace;

import com.google.protobuf.ByteString;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import io.opentelemetry.proto.common.v1.AnyValue;
import io.opentelemetry.proto.common.v1.KeyValue;
import io.opentelemetry.proto.trace.v1.Span;
import io.opentelemetry.proto.trace.v1.Status;
import java.security.SecureRandom;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalSpan.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001(BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005J\u0016\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\nJ\u0016\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020$J\u0010\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0016\u0010\u0018\u001a\n \u001a*\u0004\u0018\u00010\u00190\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d0\u001cj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d`\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/core/run/trace/LocalSpan;", "", "traceId", "Lcom/google/protobuf/ByteString;", "name", "", "parent", "kind", "Lio/opentelemetry/proto/trace/v1/Span$SpanKind;", "step", "", RootControl.KEY_START, "<init>", "(Lcom/google/protobuf/ByteString;Ljava/lang/String;Lcom/wangzan101/mika/core/run/trace/LocalSpan;Lio/opentelemetry/proto/trace/v1/Span$SpanKind;Ljava/lang/Long;J)V", "getTraceId", "()Lcom/google/protobuf/ByteString;", "getName", "()Ljava/lang/String;", "getStep", "()Ljava/lang/Long;", "Ljava/lang/Long;", "spanId", "id", "getId", "span", "Lio/opentelemetry/proto/trace/v1/Span$Builder;", "kotlin.jvm.PlatformType", "attributes", "Ljava/util/LinkedHashMap;", "Lio/opentelemetry/proto/common/v1/AnyValue;", "Lkotlin/collections/LinkedHashMap;", "setAttribute", "key", "value", "", "error", "", "snapshot", "Lio/opentelemetry/proto/trace/v1/Span;", "end", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocalSpan {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SecureRandom random = new SecureRandom();
    private final LinkedHashMap<String, AnyValue> attributes;
    private final String id;
    private final String name;
    private final Span.Builder span;
    private final ByteString spanId;
    private final long start;
    private final Long step;
    private final ByteString traceId;

    public LocalSpan(ByteString traceId, String name, LocalSpan localSpan, Span.SpanKind kind, Long l, long j) {
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.traceId = traceId;
        this.name = name;
        this.step = l;
        this.start = j;
        ByteString byteStringRandomId = INSTANCE.randomId(8);
        this.spanId = byteStringRandomId;
        okio.ByteString.Companion companion = okio.ByteString.INSTANCE;
        byte[] byteArray = byteStringRandomId.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        this.id = okio.ByteString.Companion.of$default(companion, byteArray, 0, 0, 3, null).hex();
        Span.Builder startTimeUnixNano = Span.newBuilder().setTraceId(traceId).setSpanId(byteStringRandomId).setFlags(1).setName(name).setKind(kind).setStartTimeUnixNano(j);
        if (localSpan != null) {
            startTimeUnixNano.setParentSpanId(localSpan.spanId);
        }
        this.span = startTimeUnixNano;
        this.attributes = new LinkedHashMap<>();
    }

    public final String getName() {
        return this.name;
    }

    public final ByteString getTraceId() {
        return this.traceId;
    }

    public /* synthetic */ LocalSpan(ByteString byteString, String str, LocalSpan localSpan, Span.SpanKind spanKind, Long l, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteString, str, (i & 4) != 0 ? null : localSpan, (i & 8) != 0 ? Span.SpanKind.SPAN_KIND_INTERNAL : spanKind, (i & 16) != 0 ? null : l, j);
    }

    public final Long getStep() {
        return this.step;
    }

    public final String getId() {
        return this.id;
    }

    public final LocalSpan setAttribute(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.attributes.put(key, AnyValue.newBuilder().setStringValue(value).build());
        return this;
    }

    public final LocalSpan setAttribute(String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.attributes.put(key, AnyValue.newBuilder().setIntValue(value).build());
        return this;
    }

    public final LocalSpan setAttribute(String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.attributes.put(key, AnyValue.newBuilder().setBoolValue(value).build());
        return this;
    }

    public final void error() {
        this.span.setStatus(Status.newBuilder().setCode(Status.StatusCode.STATUS_CODE_ERROR).build());
    }

    public static /* synthetic */ Span snapshot$default(LocalSpan localSpan, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = localSpan.start;
        }
        return localSpan.snapshot(j);
    }

    public final Span snapshot(long end) {
        this.span.setEndTimeUnixNano(Math.max(this.start, end));
        this.span.clearAttributes();
        for (Map.Entry<String, AnyValue> entry : this.attributes.entrySet()) {
            String key = entry.getKey();
            this.span.addAttributes(KeyValue.newBuilder().setKey(key).setValue(entry.getValue()));
        }
        Span spanBuild = this.span.build();
        Intrinsics.checkNotNullExpressionValue(spanBuild, "build(...)");
        return spanBuild;
    }

    /* JADX INFO: compiled from: LocalSpan.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/run/trace/LocalSpan$Companion;", "", "<init>", "()V", "random", "Ljava/security/SecureRandom;", "randomId", "Lcom/google/protobuf/ByteString;", "size", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ByteString randomId(int size) {
            byte[] bArr = new byte[size];
            while (true) {
                LocalSpan.random.nextBytes(bArr);
                for (int i = 0; i < size; i++) {
                    if (bArr[i] != 0) {
                        ByteString byteStringCopyFrom = ByteString.copyFrom(bArr);
                        Intrinsics.checkNotNullExpressionValue(byteStringCopyFrom, "copyFrom(...)");
                        return byteStringCopyFrom;
                    }
                }
            }
        }
    }
}
