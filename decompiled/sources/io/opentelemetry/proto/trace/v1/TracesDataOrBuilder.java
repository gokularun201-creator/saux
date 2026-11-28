package io.opentelemetry.proto.trace.v1;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface TracesDataOrBuilder extends MessageLiteOrBuilder {
    ResourceSpans getResourceSpans(int i);

    int getResourceSpansCount();

    List<ResourceSpans> getResourceSpansList();
}
