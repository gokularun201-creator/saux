package io.opentelemetry.proto.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes4.dex */
public interface AnyValueOrBuilder extends MessageLiteOrBuilder {
    ArrayValue getArrayValue();

    boolean getBoolValue();

    ByteString getBytesValue();

    double getDoubleValue();

    long getIntValue();

    KeyValueList getKvlistValue();

    String getStringValue();

    ByteString getStringValueBytes();

    int getStringValueStrindex();

    AnyValue.ValueCase getValueCase();

    boolean hasArrayValue();

    boolean hasBoolValue();

    boolean hasBytesValue();

    boolean hasDoubleValue();

    boolean hasIntValue();

    boolean hasKvlistValue();

    boolean hasStringValue();

    boolean hasStringValueStrindex();
}
