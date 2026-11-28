package io.opentelemetry.proto.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface InstrumentationScopeOrBuilder extends MessageLiteOrBuilder {
    KeyValue getAttributes(int i);

    int getAttributesCount();

    List<KeyValue> getAttributesList();

    int getDroppedAttributesCount();

    String getName();

    ByteString getNameBytes();

    String getVersion();

    ByteString getVersionBytes();
}
