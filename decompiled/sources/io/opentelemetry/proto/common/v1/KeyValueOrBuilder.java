package io.opentelemetry.proto.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes4.dex */
public interface KeyValueOrBuilder extends MessageLiteOrBuilder {
    String getKey();

    ByteString getKeyBytes();

    int getKeyStrindex();

    AnyValue getValue();

    boolean hasValue();
}
