package com.google.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class Protobuf {
    private static final Protobuf INSTANCE = new Protobuf();
    private final ConcurrentMap<Class<?>, Schema<?>> schemaCache = new ConcurrentHashMap();
    private final ManifestSchemaFactory schemaFactory = new ManifestSchemaFactory();

    static Protobuf getInstance() {
        return INSTANCE;
    }

    <T extends GeneratedMessageLite<?, ?>> void writeTo(T message, CodedOutputStreamWriter writer) throws IOException {
        schemaFor(message).writeTo(message, writer);
    }

    <T extends GeneratedMessageLite<?, ?>> void mergeFrom(T message, CodedInputStreamReader reader, ExtensionRegistryLite extensionRegistry) throws IOException {
        schemaFor(message).mergeFrom(message, reader, extensionRegistry);
    }

    <T extends GeneratedMessageLite<?, ?>> boolean isInitialized(T message) {
        return schemaFor(message).isInitialized(message);
    }

    <T extends GeneratedMessageLite<?, ?>> Schema<T> schemaFor(Class<T> messageType) {
        Object obj = this.schemaCache.get(messageType);
        if (obj == null) {
            return registerSchema(messageType);
        }
        return (Schema) obj;
    }

    @DoNotInline
    private <T extends GeneratedMessageLite<?, ?>> Schema<T> registerSchema(Class<T> messageType) {
        Schema<T> schemaCreateSchema = this.schemaFactory.createSchema(messageType);
        Internal.checkNotNull(schemaCreateSchema, "schema");
        Schema<T> schema = (Schema) this.schemaCache.putIfAbsent(messageType, schemaCreateSchema);
        return schema != null ? schema : schemaCreateSchema;
    }

    <T extends GeneratedMessageLite<?, ?>> Schema<T> schemaFor(T message) {
        return schemaFor(message.getClass());
    }

    private Protobuf() {
    }
}
