package io.opentelemetry.proto.common.v1;

import com.google.protobuf.AbstractMessageLite;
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
public final class AnyValue extends GeneratedMessageLite<AnyValue, Builder> implements AnyValueOrBuilder {
    public static final int ARRAY_VALUE_FIELD_NUMBER = 5;
    public static final int BOOL_VALUE_FIELD_NUMBER = 2;
    public static final int BYTES_VALUE_FIELD_NUMBER = 7;
    private static final AnyValue DEFAULT_INSTANCE;
    public static final int DOUBLE_VALUE_FIELD_NUMBER = 4;
    public static final int INT_VALUE_FIELD_NUMBER = 3;
    public static final int KVLIST_VALUE_FIELD_NUMBER = 6;
    private static volatile Parser<AnyValue> PARSER = null;
    public static final int STRING_VALUE_FIELD_NUMBER = 1;
    public static final int STRING_VALUE_STRINDEX_FIELD_NUMBER = 8;
    private int valueCase_ = 0;
    private Object value_;

    private AnyValue() {
    }

    public enum ValueCase implements AbstractMessageLite.InternalOneOfEnum {
        STRING_VALUE(1),
        BOOL_VALUE(2),
        INT_VALUE(3),
        DOUBLE_VALUE(4),
        ARRAY_VALUE(5),
        KVLIST_VALUE(6),
        BYTES_VALUE(7),
        STRING_VALUE_STRINDEX(8),
        VALUE_NOT_SET(0);

        private final int value;

        ValueCase(int i) {
            this.value = i;
        }

        @Deprecated
        public static ValueCase valueOf(int i) {
            return forNumber(i);
        }

        public static ValueCase forNumber(int i) {
            switch (i) {
                case 0:
                    return VALUE_NOT_SET;
                case 1:
                    return STRING_VALUE;
                case 2:
                    return BOOL_VALUE;
                case 3:
                    return INT_VALUE;
                case 4:
                    return DOUBLE_VALUE;
                case 5:
                    return ARRAY_VALUE;
                case 6:
                    return KVLIST_VALUE;
                case 7:
                    return BYTES_VALUE;
                case 8:
                    return STRING_VALUE_STRINDEX;
                default:
                    return null;
            }
        }

        @Override // com.google.protobuf.AbstractMessageLite.InternalOneOfEnum
        public int getNumber() {
            return this.value;
        }
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public ValueCase getValueCase() {
        return ValueCase.forNumber(this.valueCase_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.valueCase_ = 0;
        this.value_ = null;
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public boolean hasStringValue() {
        return this.valueCase_ == 1;
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public String getStringValue() {
        if (this.valueCase_ != 1) {
            return "";
        }
        return (String) this.value_;
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public ByteString getStringValueBytes() {
        String str;
        if (this.valueCase_ != 1) {
            str = "";
        } else {
            str = (String) this.value_;
        }
        return ByteString.copyFromUtf8(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStringValue(String str) {
        Objects.requireNonNull(str);
        this.valueCase_ = 1;
        this.value_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStringValue() {
        if (this.valueCase_ == 1) {
            this.valueCase_ = 0;
            this.value_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStringValueBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.value_ = byteString.toStringUtf8();
        this.valueCase_ = 1;
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public boolean hasBoolValue() {
        return this.valueCase_ == 2;
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public boolean getBoolValue() {
        if (this.valueCase_ == 2) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBoolValue(boolean z) {
        this.valueCase_ = 2;
        this.value_ = Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBoolValue() {
        if (this.valueCase_ == 2) {
            this.valueCase_ = 0;
            this.value_ = null;
        }
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public boolean hasIntValue() {
        return this.valueCase_ == 3;
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public long getIntValue() {
        if (this.valueCase_ == 3) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIntValue(long j) {
        this.valueCase_ = 3;
        this.value_ = Long.valueOf(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIntValue() {
        if (this.valueCase_ == 3) {
            this.valueCase_ = 0;
            this.value_ = null;
        }
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public boolean hasDoubleValue() {
        return this.valueCase_ == 4;
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public double getDoubleValue() {
        if (this.valueCase_ == 4) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDoubleValue(double d) {
        this.valueCase_ = 4;
        this.value_ = Double.valueOf(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDoubleValue() {
        if (this.valueCase_ == 4) {
            this.valueCase_ = 0;
            this.value_ = null;
        }
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public boolean hasArrayValue() {
        return this.valueCase_ == 5;
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public ArrayValue getArrayValue() {
        if (this.valueCase_ == 5) {
            return (ArrayValue) this.value_;
        }
        return ArrayValue.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setArrayValue(ArrayValue arrayValue) {
        Objects.requireNonNull(arrayValue);
        this.value_ = arrayValue;
        this.valueCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeArrayValue(ArrayValue arrayValue) {
        Objects.requireNonNull(arrayValue);
        if (this.valueCase_ == 5 && this.value_ != ArrayValue.getDefaultInstance()) {
            this.value_ = ArrayValue.newBuilder((ArrayValue) this.value_).mergeFrom(arrayValue).buildPartial();
        } else {
            this.value_ = arrayValue;
        }
        this.valueCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearArrayValue() {
        if (this.valueCase_ == 5) {
            this.valueCase_ = 0;
            this.value_ = null;
        }
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public boolean hasKvlistValue() {
        return this.valueCase_ == 6;
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public KeyValueList getKvlistValue() {
        if (this.valueCase_ == 6) {
            return (KeyValueList) this.value_;
        }
        return KeyValueList.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKvlistValue(KeyValueList keyValueList) {
        Objects.requireNonNull(keyValueList);
        this.value_ = keyValueList;
        this.valueCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeKvlistValue(KeyValueList keyValueList) {
        Objects.requireNonNull(keyValueList);
        if (this.valueCase_ == 6 && this.value_ != KeyValueList.getDefaultInstance()) {
            this.value_ = KeyValueList.newBuilder((KeyValueList) this.value_).mergeFrom(keyValueList).buildPartial();
        } else {
            this.value_ = keyValueList;
        }
        this.valueCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKvlistValue() {
        if (this.valueCase_ == 6) {
            this.valueCase_ = 0;
            this.value_ = null;
        }
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public boolean hasBytesValue() {
        return this.valueCase_ == 7;
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public ByteString getBytesValue() {
        if (this.valueCase_ == 7) {
            return (ByteString) this.value_;
        }
        return ByteString.EMPTY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBytesValue(ByteString byteString) {
        Objects.requireNonNull(byteString);
        this.valueCase_ = 7;
        this.value_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBytesValue() {
        if (this.valueCase_ == 7) {
            this.valueCase_ = 0;
            this.value_ = null;
        }
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public boolean hasStringValueStrindex() {
        return this.valueCase_ == 8;
    }

    @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
    public int getStringValueStrindex() {
        if (this.valueCase_ == 8) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStringValueStrindex(int i) {
        this.valueCase_ = 8;
        this.value_ = Integer.valueOf(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStringValueStrindex() {
        if (this.valueCase_ == 8) {
            this.valueCase_ = 0;
            this.value_ = null;
        }
    }

    public static AnyValue parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (AnyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static AnyValue parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (AnyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static AnyValue parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (AnyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static AnyValue parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (AnyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static AnyValue parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (AnyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static AnyValue parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (AnyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static AnyValue parseFrom(InputStream inputStream) throws IOException {
        return (AnyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AnyValue parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AnyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AnyValue parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (AnyValue) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AnyValue parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AnyValue) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AnyValue parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (AnyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static AnyValue parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AnyValue) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(AnyValue anyValue) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(anyValue);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<AnyValue, Builder> implements AnyValueOrBuilder {
        private Builder() {
            super(AnyValue.DEFAULT_INSTANCE);
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public ValueCase getValueCase() {
            return ((AnyValue) this.instance).getValueCase();
        }

        public Builder clearValue() {
            copyOnWrite();
            ((AnyValue) this.instance).clearValue();
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public boolean hasStringValue() {
            return ((AnyValue) this.instance).hasStringValue();
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public String getStringValue() {
            return ((AnyValue) this.instance).getStringValue();
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public ByteString getStringValueBytes() {
            return ((AnyValue) this.instance).getStringValueBytes();
        }

        public Builder setStringValue(String str) {
            copyOnWrite();
            ((AnyValue) this.instance).setStringValue(str);
            return this;
        }

        public Builder clearStringValue() {
            copyOnWrite();
            ((AnyValue) this.instance).clearStringValue();
            return this;
        }

        public Builder setStringValueBytes(ByteString byteString) {
            copyOnWrite();
            ((AnyValue) this.instance).setStringValueBytes(byteString);
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public boolean hasBoolValue() {
            return ((AnyValue) this.instance).hasBoolValue();
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public boolean getBoolValue() {
            return ((AnyValue) this.instance).getBoolValue();
        }

        public Builder setBoolValue(boolean z) {
            copyOnWrite();
            ((AnyValue) this.instance).setBoolValue(z);
            return this;
        }

        public Builder clearBoolValue() {
            copyOnWrite();
            ((AnyValue) this.instance).clearBoolValue();
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public boolean hasIntValue() {
            return ((AnyValue) this.instance).hasIntValue();
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public long getIntValue() {
            return ((AnyValue) this.instance).getIntValue();
        }

        public Builder setIntValue(long j) {
            copyOnWrite();
            ((AnyValue) this.instance).setIntValue(j);
            return this;
        }

        public Builder clearIntValue() {
            copyOnWrite();
            ((AnyValue) this.instance).clearIntValue();
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public boolean hasDoubleValue() {
            return ((AnyValue) this.instance).hasDoubleValue();
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public double getDoubleValue() {
            return ((AnyValue) this.instance).getDoubleValue();
        }

        public Builder setDoubleValue(double d) {
            copyOnWrite();
            ((AnyValue) this.instance).setDoubleValue(d);
            return this;
        }

        public Builder clearDoubleValue() {
            copyOnWrite();
            ((AnyValue) this.instance).clearDoubleValue();
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public boolean hasArrayValue() {
            return ((AnyValue) this.instance).hasArrayValue();
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public ArrayValue getArrayValue() {
            return ((AnyValue) this.instance).getArrayValue();
        }

        public Builder setArrayValue(ArrayValue arrayValue) {
            copyOnWrite();
            ((AnyValue) this.instance).setArrayValue(arrayValue);
            return this;
        }

        public Builder setArrayValue(ArrayValue.Builder builder) {
            copyOnWrite();
            ((AnyValue) this.instance).setArrayValue(builder.build());
            return this;
        }

        public Builder mergeArrayValue(ArrayValue arrayValue) {
            copyOnWrite();
            ((AnyValue) this.instance).mergeArrayValue(arrayValue);
            return this;
        }

        public Builder clearArrayValue() {
            copyOnWrite();
            ((AnyValue) this.instance).clearArrayValue();
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public boolean hasKvlistValue() {
            return ((AnyValue) this.instance).hasKvlistValue();
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public KeyValueList getKvlistValue() {
            return ((AnyValue) this.instance).getKvlistValue();
        }

        public Builder setKvlistValue(KeyValueList keyValueList) {
            copyOnWrite();
            ((AnyValue) this.instance).setKvlistValue(keyValueList);
            return this;
        }

        public Builder setKvlistValue(KeyValueList.Builder builder) {
            copyOnWrite();
            ((AnyValue) this.instance).setKvlistValue(builder.build());
            return this;
        }

        public Builder mergeKvlistValue(KeyValueList keyValueList) {
            copyOnWrite();
            ((AnyValue) this.instance).mergeKvlistValue(keyValueList);
            return this;
        }

        public Builder clearKvlistValue() {
            copyOnWrite();
            ((AnyValue) this.instance).clearKvlistValue();
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public boolean hasBytesValue() {
            return ((AnyValue) this.instance).hasBytesValue();
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public ByteString getBytesValue() {
            return ((AnyValue) this.instance).getBytesValue();
        }

        public Builder setBytesValue(ByteString byteString) {
            copyOnWrite();
            ((AnyValue) this.instance).setBytesValue(byteString);
            return this;
        }

        public Builder clearBytesValue() {
            copyOnWrite();
            ((AnyValue) this.instance).clearBytesValue();
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public boolean hasStringValueStrindex() {
            return ((AnyValue) this.instance).hasStringValueStrindex();
        }

        @Override // io.opentelemetry.proto.common.v1.AnyValueOrBuilder
        public int getStringValueStrindex() {
            return ((AnyValue) this.instance).getStringValueStrindex();
        }

        public Builder setStringValueStrindex(int i) {
            copyOnWrite();
            ((AnyValue) this.instance).setStringValueStrindex(i);
            return this;
        }

        public Builder clearStringValueStrindex() {
            copyOnWrite();
            ((AnyValue) this.instance).clearStringValueStrindex();
            return this;
        }
    }

    /* JADX INFO: renamed from: io.opentelemetry.proto.common.v1.AnyValue$1, reason: invalid class name */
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
                return new AnyValue();
            case 2:
                return new Builder();
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001Ȼ\u0000\u0002:\u0000\u00035\u0000\u00043\u0000\u0005<\u0000\u0006<\u0000\u0007=\u0000\b7\u0000", new Object[]{"value_", "valueCase_", ArrayValue.class, KeyValueList.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<AnyValue> defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (AnyValue.class) {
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
        AnyValue anyValue = new AnyValue();
        DEFAULT_INSTANCE = anyValue;
        GeneratedMessageLite.registerDefaultInstance(AnyValue.class, anyValue);
    }

    public static AnyValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<AnyValue> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
