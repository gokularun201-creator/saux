package io.opentelemetry.proto.trace.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import io.opentelemetry.proto.common.v1.InstrumentationScope;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface ScopeSpansOrBuilder extends MessageLiteOrBuilder {
    String getSchemaUrl();

    ByteString getSchemaUrlBytes();

    InstrumentationScope getScope();

    Span getSpans(int i);

    int getSpansCount();

    List<Span> getSpansList();

    boolean hasScope();
}
