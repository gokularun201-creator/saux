package io.opentelemetry.proto.trace.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes4.dex */
public interface StatusOrBuilder extends MessageLiteOrBuilder {
    Status.StatusCode getCode();

    int getCodeValue();

    String getMessage();

    ByteString getMessageBytes();
}
