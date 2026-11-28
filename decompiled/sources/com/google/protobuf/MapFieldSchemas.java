package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class MapFieldSchemas {
    private static final MapFieldSchema LITE_SCHEMA = new MapFieldSchemaLite();

    static MapFieldSchema lite() {
        return LITE_SCHEMA;
    }

    private MapFieldSchemas() {
    }
}
