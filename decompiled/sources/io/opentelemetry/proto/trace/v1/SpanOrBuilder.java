package io.opentelemetry.proto.trace.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import io.opentelemetry.proto.common.v1.KeyValue;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface SpanOrBuilder extends MessageLiteOrBuilder {
    KeyValue getAttributes(int i);

    int getAttributesCount();

    List<KeyValue> getAttributesList();

    int getDroppedAttributesCount();

    int getDroppedEventsCount();

    int getDroppedLinksCount();

    long getEndTimeUnixNano();

    Span.Event getEvents(int i);

    int getEventsCount();

    List<Span.Event> getEventsList();

    int getFlags();

    Span.SpanKind getKind();

    int getKindValue();

    Span.Link getLinks(int i);

    int getLinksCount();

    List<Span.Link> getLinksList();

    String getName();

    ByteString getNameBytes();

    ByteString getParentSpanId();

    ByteString getSpanId();

    long getStartTimeUnixNano();

    Status getStatus();

    ByteString getTraceId();

    String getTraceState();

    ByteString getTraceStateBytes();

    boolean hasStatus();
}
