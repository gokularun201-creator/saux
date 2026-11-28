package io.opentelemetry.proto.collector.trace.v1;

import com.google.protobuf.MessageLiteOrBuilder;
import io.opentelemetry.proto.trace.v1.ResourceSpans;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface ExportTraceServiceRequestOrBuilder extends MessageLiteOrBuilder {
    ResourceSpans getResourceSpans(int i);

    int getResourceSpansCount();

    List<ResourceSpans> getResourceSpansList();
}
