package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class ListFieldSchemas {
    private static final ListFieldSchema LITE_SCHEMA = new ListFieldSchemaLite();

    static ListFieldSchema lite() {
        return LITE_SCHEMA;
    }

    private ListFieldSchemas() {
    }
}
