package io.opentelemetry.proto.common.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class KeyValueList extends GeneratedMessageLite<KeyValueList, Builder> implements KeyValueListOrBuilder {
    private static final KeyValueList DEFAULT_INSTANCE;
    private static volatile Parser<KeyValueList> PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private Internal.ProtobufList<KeyValue> values_ = emptyProtobufList();

    private KeyValueList() {
    }

    @Override // io.opentelemetry.proto.common.v1.KeyValueListOrBuilder
    public List<KeyValue> getValuesList() {
        return this.values_;
    }

    public List<? extends KeyValueOrBuilder> getValuesOrBuilderList() {
        return this.values_;
    }

    @Override // io.opentelemetry.proto.common.v1.KeyValueListOrBuilder
    public int getValuesCount() {
        return this.values_.size();
    }

    @Override // io.opentelemetry.proto.common.v1.KeyValueListOrBuilder
    public KeyValue getValues(int i) {
        return this.values_.get(i);
    }

    public KeyValueOrBuilder getValuesOrBuilder(int i) {
        return this.values_.get(i);
    }

    private void ensureValuesIsMutable() {
        Internal.ProtobufList<KeyValue> protobufList = this.values_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.values_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValues(int i, KeyValue keyValue) {
        Objects.requireNonNull(keyValue);
        ensureValuesIsMutable();
        this.values_.set(i, keyValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addValues(KeyValue keyValue) {
        Objects.requireNonNull(keyValue);
        ensureValuesIsMutable();
        this.values_.add(keyValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addValues(int i, KeyValue keyValue) {
        Objects.requireNonNull(keyValue);
        ensureValuesIsMutable();
        this.values_.add(i, keyValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllValues(Iterable<? extends KeyValue> iterable) {
        ensureValuesIsMutable();
        AbstractMessageLite.addAll(iterable, this.values_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValues() {
        this.values_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeValues(int i) {
        ensureValuesIsMutable();
        this.values_.remove(i);
    }

    public static KeyValueList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (KeyValueList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static KeyValueList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (KeyValueList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static KeyValueList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (KeyValueList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static KeyValueList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (KeyValueList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static KeyValueList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (KeyValueList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static KeyValueList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (KeyValueList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static KeyValueList parseFrom(InputStream inputStream) throws IOException {
        return (KeyValueList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static KeyValueList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (KeyValueList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static KeyValueList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (KeyValueList) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static KeyValueList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (KeyValueList) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static KeyValueList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (KeyValueList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static KeyValueList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (KeyValueList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(KeyValueList keyValueList) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(keyValueList);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<KeyValueList, Builder> implements KeyValueListOrBuilder {
        private Builder() {
            super(KeyValueList.DEFAULT_INSTANCE);
        }

        @Override // io.opentelemetry.proto.common.v1.KeyValueListOrBuilder
        public List<KeyValue> getValuesList() {
            return Collections.unmodifiableList(((KeyValueList) this.instance).getValuesList());
        }

        @Override // io.opentelemetry.proto.common.v1.KeyValueListOrBuilder
        public int getValuesCount() {
            return ((KeyValueList) this.instance).getValuesCount();
        }

        @Override // io.opentelemetry.proto.common.v1.KeyValueListOrBuilder
        public KeyValue getValues(int i) {
            return ((KeyValueList) this.instance).getValues(i);
        }

        public Builder setValues(int i, KeyValue keyValue) {
            copyOnWrite();
            ((KeyValueList) this.instance).setValues(i, keyValue);
            return this;
        }

        public Builder setValues(int i, KeyValue.Builder builder) {
            copyOnWrite();
            ((KeyValueList) this.instance).setValues(i, builder.build());
            return this;
        }

        public Builder addValues(KeyValue keyValue) {
            copyOnWrite();
            ((KeyValueList) this.instance).addValues(keyValue);
            return this;
        }

        public Builder addValues(int i, KeyValue keyValue) {
            copyOnWrite();
            ((KeyValueList) this.instance).addValues(i, keyValue);
            return this;
        }

        public Builder addValues(KeyValue.Builder builder) {
            copyOnWrite();
            ((KeyValueList) this.instance).addValues(builder.build());
            return this;
        }

        public Builder addValues(int i, KeyValue.Builder builder) {
            copyOnWrite();
            ((KeyValueList) this.instance).addValues(i, builder.build());
            return this;
        }

        public Builder addAllValues(Iterable<? extends KeyValue> iterable) {
            copyOnWrite();
            ((KeyValueList) this.instance).addAllValues(iterable);
            return this;
        }

        public Builder clearValues() {
            copyOnWrite();
            ((KeyValueList) this.instance).clearValues();
            return this;
        }

        public Builder removeValues(int i) {
            copyOnWrite();
            ((KeyValueList) this.instance).removeValues(i);
            return this;
        }
    }

    /* JADX INFO: renamed from: io.opentelemetry.proto.common.v1.KeyValueList$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new KeyValueList();
            case 2:
                return new Builder();
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", KeyValue.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<KeyValueList> defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (KeyValueList.class) {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                        break;
                    }
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    static {
        KeyValueList keyValueList = new KeyValueList();
        DEFAULT_INSTANCE = keyValueList;
        GeneratedMessageLite.registerDefaultInstance(KeyValueList.class, keyValueList);
    }

    public static KeyValueList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<KeyValueList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
