package io.opentelemetry.proto.common.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class KeyValue extends GeneratedMessageLite<KeyValue, Builder> implements KeyValueOrBuilder {
    private static final KeyValue DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 1;
    public static final int KEY_STRINDEX_FIELD_NUMBER = 3;
    private static volatile Parser<KeyValue> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int bitField0_;
    private int keyStrindex_;
    private String key_ = "";
    private AnyValue value_;

    private KeyValue() {
    }

    @Override // io.opentelemetry.proto.common.v1.KeyValueOrBuilder
    public String getKey() {
        return this.key_;
    }

    @Override // io.opentelemetry.proto.common.v1.KeyValueOrBuilder
    public ByteString getKeyBytes() {
        return ByteString.copyFromUtf8(this.key_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKey(String str) {
        Objects.requireNonNull(str);
        this.key_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKey() {
        this.key_ = getDefaultInstance().getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeyBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.key_ = byteString.toStringUtf8();
    }

    @Override // io.opentelemetry.proto.common.v1.KeyValueOrBuilder
    public boolean hasValue() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // io.opentelemetry.proto.common.v1.KeyValueOrBuilder
    public AnyValue getValue() {
        AnyValue anyValue = this.value_;
        return anyValue == null ? AnyValue.getDefaultInstance() : anyValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(AnyValue anyValue) {
        Objects.requireNonNull(anyValue);
        this.value_ = anyValue;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeValue(AnyValue anyValue) {
        Objects.requireNonNull(anyValue);
        AnyValue anyValue2 = this.value_;
        if (anyValue2 != null && anyValue2 != AnyValue.getDefaultInstance()) {
            this.value_ = AnyValue.newBuilder(this.value_).mergeFrom(anyValue).buildPartial();
        } else {
            this.value_ = anyValue;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = null;
        this.bitField0_ &= -2;
    }

    @Override // io.opentelemetry.proto.common.v1.KeyValueOrBuilder
    public int getKeyStrindex() {
        return this.keyStrindex_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeyStrindex(int i) {
        this.keyStrindex_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKeyStrindex() {
        this.keyStrindex_ = 0;
    }

    public static KeyValue parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (KeyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static KeyValue parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (KeyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static KeyValue parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (KeyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static KeyValue parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (KeyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static KeyValue parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (KeyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static KeyValue parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (KeyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static KeyValue parseFrom(InputStream inputStream) throws IOException {
        return (KeyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static KeyValue parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (KeyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static KeyValue parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (KeyValue) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static KeyValue parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (KeyValue) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static KeyValue parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (KeyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static KeyValue parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (KeyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(KeyValue keyValue) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(keyValue);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<KeyValue, Builder> implements KeyValueOrBuilder {
        private Builder() {
            super(KeyValue.DEFAULT_INSTANCE);
        }

        @Override // io.opentelemetry.proto.common.v1.KeyValueOrBuilder
        public String getKey() {
            return ((KeyValue) this.instance).getKey();
        }

        @Override // io.opentelemetry.proto.common.v1.KeyValueOrBuilder
        public ByteString getKeyBytes() {
            return ((KeyValue) this.instance).getKeyBytes();
        }

        public Builder setKey(String str) {
            copyOnWrite();
            ((KeyValue) this.instance).setKey(str);
            return this;
        }

        public Builder clearKey() {
            copyOnWrite();
            ((KeyValue) this.instance).clearKey();
            return this;
        }

        public Builder setKeyBytes(ByteString byteString) {
            copyOnWrite();
            ((KeyValue) this.instance).setKeyBytes(byteString);
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.KeyValueOrBuilder
        public boolean hasValue() {
            return ((KeyValue) this.instance).hasValue();
        }

        @Override // io.opentelemetry.proto.common.v1.KeyValueOrBuilder
        public AnyValue getValue() {
            return ((KeyValue) this.instance).getValue();
        }

        public Builder setValue(AnyValue anyValue) {
            copyOnWrite();
            ((KeyValue) this.instance).setValue(anyValue);
            return this;
        }

        public Builder setValue(AnyValue.Builder builder) {
            copyOnWrite();
            ((KeyValue) this.instance).setValue(builder.build());
            return this;
        }

        public Builder mergeValue(AnyValue anyValue) {
            copyOnWrite();
            ((KeyValue) this.instance).mergeValue(anyValue);
            return this;
        }

        public Builder clearValue() {
            copyOnWrite();
            ((KeyValue) this.instance).clearValue();
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.KeyValueOrBuilder
        public int getKeyStrindex() {
            return ((KeyValue) this.instance).getKeyStrindex();
        }

        public Builder setKeyStrindex(int i) {
            copyOnWrite();
            ((KeyValue) this.instance).setKeyStrindex(i);
            return this;
        }

        public Builder clearKeyStrindex() {
            copyOnWrite();
            ((KeyValue) this.instance).clearKeyStrindex();
            return this;
        }
    }

    /* JADX INFO: renamed from: io.opentelemetry.proto.common.v1.KeyValue$1, reason: invalid class name */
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
                return new KeyValue();
            case 2:
                return new Builder();
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003\u0004", new Object[]{"bitField0_", "key_", "value_", "keyStrindex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<KeyValue> defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (KeyValue.class) {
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
        KeyValue keyValue = new KeyValue();
        DEFAULT_INSTANCE = keyValue;
        GeneratedMessageLite.registerDefaultInstance(KeyValue.class, keyValue);
    }

    public static KeyValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<KeyValue> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
