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
public final class InstrumentationScope extends GeneratedMessageLite<InstrumentationScope, Builder> implements InstrumentationScopeOrBuilder {
    public static final int ATTRIBUTES_FIELD_NUMBER = 3;
    private static final InstrumentationScope DEFAULT_INSTANCE;
    public static final int DROPPED_ATTRIBUTES_COUNT_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile Parser<InstrumentationScope> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 2;
    private int droppedAttributesCount_;
    private String name_ = "";
    private String version_ = "";
    private Internal.ProtobufList<KeyValue> attributes_ = emptyProtobufList();

    private InstrumentationScope() {
    }

    @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        Objects.requireNonNull(str);
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
    public String getVersion() {
        return this.version_;
    }

    @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
    public ByteString getVersionBytes() {
        return ByteString.copyFromUtf8(this.version_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVersion(String str) {
        Objects.requireNonNull(str);
        this.version_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVersion() {
        this.version_ = getDefaultInstance().getVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVersionBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.version_ = byteString.toStringUtf8();
    }

    @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
    public List<KeyValue> getAttributesList() {
        return this.attributes_;
    }

    public List<? extends KeyValueOrBuilder> getAttributesOrBuilderList() {
        return this.attributes_;
    }

    @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
    public int getAttributesCount() {
        return this.attributes_.size();
    }

    @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
    public KeyValue getAttributes(int i) {
        return this.attributes_.get(i);
    }

    public KeyValueOrBuilder getAttributesOrBuilder(int i) {
        return this.attributes_.get(i);
    }

    private void ensureAttributesIsMutable() {
        Internal.ProtobufList<KeyValue> protobufList = this.attributes_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.attributes_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAttributes(int i, KeyValue keyValue) {
        Objects.requireNonNull(keyValue);
        ensureAttributesIsMutable();
        this.attributes_.set(i, keyValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAttributes(KeyValue keyValue) {
        Objects.requireNonNull(keyValue);
        ensureAttributesIsMutable();
        this.attributes_.add(keyValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAttributes(int i, KeyValue keyValue) {
        Objects.requireNonNull(keyValue);
        ensureAttributesIsMutable();
        this.attributes_.add(i, keyValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAttributes(Iterable<? extends KeyValue> iterable) {
        ensureAttributesIsMutable();
        AbstractMessageLite.addAll(iterable, this.attributes_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAttributes() {
        this.attributes_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAttributes(int i) {
        ensureAttributesIsMutable();
        this.attributes_.remove(i);
    }

    @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
    public int getDroppedAttributesCount() {
        return this.droppedAttributesCount_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDroppedAttributesCount(int i) {
        this.droppedAttributesCount_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDroppedAttributesCount() {
        this.droppedAttributesCount_ = 0;
    }

    public static InstrumentationScope parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (InstrumentationScope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static InstrumentationScope parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (InstrumentationScope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static InstrumentationScope parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (InstrumentationScope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static InstrumentationScope parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (InstrumentationScope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static InstrumentationScope parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (InstrumentationScope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static InstrumentationScope parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (InstrumentationScope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static InstrumentationScope parseFrom(InputStream inputStream) throws IOException {
        return (InstrumentationScope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InstrumentationScope parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InstrumentationScope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InstrumentationScope parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (InstrumentationScope) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InstrumentationScope parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InstrumentationScope) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InstrumentationScope parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (InstrumentationScope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static InstrumentationScope parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InstrumentationScope) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(InstrumentationScope instrumentationScope) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(instrumentationScope);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<InstrumentationScope, Builder> implements InstrumentationScopeOrBuilder {
        private Builder() {
            super(InstrumentationScope.DEFAULT_INSTANCE);
        }

        @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
        public String getName() {
            return ((InstrumentationScope) this.instance).getName();
        }

        @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
        public ByteString getNameBytes() {
            return ((InstrumentationScope) this.instance).getNameBytes();
        }

        public Builder setName(String str) {
            copyOnWrite();
            ((InstrumentationScope) this.instance).setName(str);
            return this;
        }

        public Builder clearName() {
            copyOnWrite();
            ((InstrumentationScope) this.instance).clearName();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            copyOnWrite();
            ((InstrumentationScope) this.instance).setNameBytes(byteString);
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
        public String getVersion() {
            return ((InstrumentationScope) this.instance).getVersion();
        }

        @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
        public ByteString getVersionBytes() {
            return ((InstrumentationScope) this.instance).getVersionBytes();
        }

        public Builder setVersion(String str) {
            copyOnWrite();
            ((InstrumentationScope) this.instance).setVersion(str);
            return this;
        }

        public Builder clearVersion() {
            copyOnWrite();
            ((InstrumentationScope) this.instance).clearVersion();
            return this;
        }

        public Builder setVersionBytes(ByteString byteString) {
            copyOnWrite();
            ((InstrumentationScope) this.instance).setVersionBytes(byteString);
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
        public List<KeyValue> getAttributesList() {
            return Collections.unmodifiableList(((InstrumentationScope) this.instance).getAttributesList());
        }

        @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
        public int getAttributesCount() {
            return ((InstrumentationScope) this.instance).getAttributesCount();
        }

        @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
        public KeyValue getAttributes(int i) {
            return ((InstrumentationScope) this.instance).getAttributes(i);
        }

        public Builder setAttributes(int i, KeyValue keyValue) {
            copyOnWrite();
            ((InstrumentationScope) this.instance).setAttributes(i, keyValue);
            return this;
        }

        public Builder setAttributes(int i, KeyValue.Builder builder) {
            copyOnWrite();
            ((InstrumentationScope) this.instance).setAttributes(i, builder.build());
            return this;
        }

        public Builder addAttributes(KeyValue keyValue) {
            copyOnWrite();
            ((InstrumentationScope) this.instance).addAttributes(keyValue);
            return this;
        }

        public Builder addAttributes(int i, KeyValue keyValue) {
            copyOnWrite();
            ((InstrumentationScope) this.instance).addAttributes(i, keyValue);
            return this;
        }

        public Builder addAttributes(KeyValue.Builder builder) {
            copyOnWrite();
            ((InstrumentationScope) this.instance).addAttributes(builder.build());
            return this;
        }

        public Builder addAttributes(int i, KeyValue.Builder builder) {
            copyOnWrite();
            ((InstrumentationScope) this.instance).addAttributes(i, builder.build());
            return this;
        }

        public Builder addAllAttributes(Iterable<? extends KeyValue> iterable) {
            copyOnWrite();
            ((InstrumentationScope) this.instance).addAllAttributes(iterable);
            return this;
        }

        public Builder clearAttributes() {
            copyOnWrite();
            ((InstrumentationScope) this.instance).clearAttributes();
            return this;
        }

        public Builder removeAttributes(int i) {
            copyOnWrite();
            ((InstrumentationScope) this.instance).removeAttributes(i);
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.InstrumentationScopeOrBuilder
        public int getDroppedAttributesCount() {
            return ((InstrumentationScope) this.instance).getDroppedAttributesCount();
        }

        public Builder setDroppedAttributesCount(int i) {
            copyOnWrite();
            ((InstrumentationScope) this.instance).setDroppedAttributesCount(i);
            return this;
        }

        public Builder clearDroppedAttributesCount() {
            copyOnWrite();
            ((InstrumentationScope) this.instance).clearDroppedAttributesCount();
            return this;
        }
    }

    /* JADX INFO: renamed from: io.opentelemetry.proto.common.v1.InstrumentationScope$1, reason: invalid class name */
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
                return new InstrumentationScope();
            case 2:
                return new Builder();
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u001b\u0004\u000b", new Object[]{"name_", "version_", "attributes_", KeyValue.class, "droppedAttributesCount_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<InstrumentationScope> defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (InstrumentationScope.class) {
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
        InstrumentationScope instrumentationScope = new InstrumentationScope();
        DEFAULT_INSTANCE = instrumentationScope;
        GeneratedMessageLite.registerDefaultInstance(InstrumentationScope.class, instrumentationScope);
    }

    public static InstrumentationScope getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<InstrumentationScope> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
