package io.opentelemetry.proto.common.v1;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface ArrayValueOrBuilder extends MessageLiteOrBuilder {
    AnyValue getValues(int i);

    int getValuesCount();

    List<AnyValue> getValuesList();
}
