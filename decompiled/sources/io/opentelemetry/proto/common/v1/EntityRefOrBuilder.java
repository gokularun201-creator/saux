package io.opentelemetry.proto.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface EntityRefOrBuilder extends MessageLiteOrBuilder {
    String getDescriptionKeys(int i);

    ByteString getDescriptionKeysBytes(int i);

    int getDescriptionKeysCount();

    List<String> getDescriptionKeysList();

    String getIdKeys(int i);

    ByteString getIdKeysBytes(int i);

    int getIdKeysCount();

    List<String> getIdKeysList();

    String getSchemaUrl();

    ByteString getSchemaUrlBytes();

    String getType();

    ByteString getTypeBytes();
}
