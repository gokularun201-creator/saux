package io.opentelemetry.proto.common.v1;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface KeyValueListOrBuilder extends MessageLiteOrBuilder {
    KeyValue getValues(int i);

    int getValuesCount();

    List<KeyValue> getValuesList();
}
