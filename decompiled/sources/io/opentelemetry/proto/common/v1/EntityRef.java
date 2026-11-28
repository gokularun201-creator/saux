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
public final class EntityRef extends GeneratedMessageLite<EntityRef, Builder> implements EntityRefOrBuilder {
    private static final EntityRef DEFAULT_INSTANCE;
    public static final int DESCRIPTION_KEYS_FIELD_NUMBER = 4;
    public static final int ID_KEYS_FIELD_NUMBER = 3;
    private static volatile Parser<EntityRef> PARSER = null;
    public static final int SCHEMA_URL_FIELD_NUMBER = 1;
    public static final int TYPE_FIELD_NUMBER = 2;
    private String schemaUrl_ = "";
    private String type_ = "";
    private Internal.ProtobufList<String> idKeys_ = emptyProtobufList();
    private Internal.ProtobufList<String> descriptionKeys_ = emptyProtobufList();

    private EntityRef() {
    }

    @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
    public String getSchemaUrl() {
        return this.schemaUrl_;
    }

    @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
    public ByteString getSchemaUrlBytes() {
        return ByteString.copyFromUtf8(this.schemaUrl_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSchemaUrl(String str) {
        Objects.requireNonNull(str);
        this.schemaUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSchemaUrl() {
        this.schemaUrl_ = getDefaultInstance().getSchemaUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSchemaUrlBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.schemaUrl_ = byteString.toStringUtf8();
    }

    @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
    public String getType() {
        return this.type_;
    }

    @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
    public ByteString getTypeBytes() {
        return ByteString.copyFromUtf8(this.type_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(String str) {
        Objects.requireNonNull(str);
        this.type_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = getDefaultInstance().getType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.type_ = byteString.toStringUtf8();
    }

    @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
    public List<String> getIdKeysList() {
        return this.idKeys_;
    }

    @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
    public int getIdKeysCount() {
        return this.idKeys_.size();
    }

    @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
    public String getIdKeys(int i) {
        return this.idKeys_.get(i);
    }

    @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
    public ByteString getIdKeysBytes(int i) {
        return ByteString.copyFromUtf8(this.idKeys_.get(i));
    }

    private void ensureIdKeysIsMutable() {
        Internal.ProtobufList<String> protobufList = this.idKeys_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.idKeys_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIdKeys(int i, String str) {
        Objects.requireNonNull(str);
        ensureIdKeysIsMutable();
        this.idKeys_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addIdKeys(String str) {
        Objects.requireNonNull(str);
        ensureIdKeysIsMutable();
        this.idKeys_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllIdKeys(Iterable<String> iterable) {
        ensureIdKeysIsMutable();
        AbstractMessageLite.addAll(iterable, this.idKeys_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIdKeys() {
        this.idKeys_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addIdKeysBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        ensureIdKeysIsMutable();
        this.idKeys_.add(byteString.toStringUtf8());
    }

    @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
    public List<String> getDescriptionKeysList() {
        return this.descriptionKeys_;
    }

    @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
    public int getDescriptionKeysCount() {
        return this.descriptionKeys_.size();
    }

    @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
    public String getDescriptionKeys(int i) {
        return this.descriptionKeys_.get(i);
    }

    @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
    public ByteString getDescriptionKeysBytes(int i) {
        return ByteString.copyFromUtf8(this.descriptionKeys_.get(i));
    }

    private void ensureDescriptionKeysIsMutable() {
        Internal.ProtobufList<String> protobufList = this.descriptionKeys_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.descriptionKeys_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDescriptionKeys(int i, String str) {
        Objects.requireNonNull(str);
        ensureDescriptionKeysIsMutable();
        this.descriptionKeys_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDescriptionKeys(String str) {
        Objects.requireNonNull(str);
        ensureDescriptionKeysIsMutable();
        this.descriptionKeys_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDescriptionKeys(Iterable<String> iterable) {
        ensureDescriptionKeysIsMutable();
        AbstractMessageLite.addAll(iterable, this.descriptionKeys_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDescriptionKeys() {
        this.descriptionKeys_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDescriptionKeysBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        ensureDescriptionKeysIsMutable();
        this.descriptionKeys_.add(byteString.toStringUtf8());
    }

    public static EntityRef parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (EntityRef) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static EntityRef parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EntityRef) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static EntityRef parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (EntityRef) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static EntityRef parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EntityRef) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static EntityRef parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (EntityRef) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static EntityRef parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (EntityRef) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static EntityRef parseFrom(InputStream inputStream) throws IOException {
        return (EntityRef) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static EntityRef parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EntityRef) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static EntityRef parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (EntityRef) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static EntityRef parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EntityRef) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static EntityRef parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (EntityRef) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static EntityRef parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (EntityRef) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(EntityRef entityRef) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(entityRef);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<EntityRef, Builder> implements EntityRefOrBuilder {
        private Builder() {
            super(EntityRef.DEFAULT_INSTANCE);
        }

        @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
        public String getSchemaUrl() {
            return ((EntityRef) this.instance).getSchemaUrl();
        }

        @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
        public ByteString getSchemaUrlBytes() {
            return ((EntityRef) this.instance).getSchemaUrlBytes();
        }

        public Builder setSchemaUrl(String str) {
            copyOnWrite();
            ((EntityRef) this.instance).setSchemaUrl(str);
            return this;
        }

        public Builder clearSchemaUrl() {
            copyOnWrite();
            ((EntityRef) this.instance).clearSchemaUrl();
            return this;
        }

        public Builder setSchemaUrlBytes(ByteString byteString) {
            copyOnWrite();
            ((EntityRef) this.instance).setSchemaUrlBytes(byteString);
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
        public String getType() {
            return ((EntityRef) this.instance).getType();
        }

        @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
        public ByteString getTypeBytes() {
            return ((EntityRef) this.instance).getTypeBytes();
        }

        public Builder setType(String str) {
            copyOnWrite();
            ((EntityRef) this.instance).setType(str);
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((EntityRef) this.instance).clearType();
            return this;
        }

        public Builder setTypeBytes(ByteString byteString) {
            copyOnWrite();
            ((EntityRef) this.instance).setTypeBytes(byteString);
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
        public List<String> getIdKeysList() {
            return Collections.unmodifiableList(((EntityRef) this.instance).getIdKeysList());
        }

        @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
        public int getIdKeysCount() {
            return ((EntityRef) this.instance).getIdKeysCount();
        }

        @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
        public String getIdKeys(int i) {
            return ((EntityRef) this.instance).getIdKeys(i);
        }

        @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
        public ByteString getIdKeysBytes(int i) {
            return ((EntityRef) this.instance).getIdKeysBytes(i);
        }

        public Builder setIdKeys(int i, String str) {
            copyOnWrite();
            ((EntityRef) this.instance).setIdKeys(i, str);
            return this;
        }

        public Builder addIdKeys(String str) {
            copyOnWrite();
            ((EntityRef) this.instance).addIdKeys(str);
            return this;
        }

        public Builder addAllIdKeys(Iterable<String> iterable) {
            copyOnWrite();
            ((EntityRef) this.instance).addAllIdKeys(iterable);
            return this;
        }

        public Builder clearIdKeys() {
            copyOnWrite();
            ((EntityRef) this.instance).clearIdKeys();
            return this;
        }

        public Builder addIdKeysBytes(ByteString byteString) {
            copyOnWrite();
            ((EntityRef) this.instance).addIdKeysBytes(byteString);
            return this;
        }

        @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
        public List<String> getDescriptionKeysList() {
            return Collections.unmodifiableList(((EntityRef) this.instance).getDescriptionKeysList());
        }

        @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
        public int getDescriptionKeysCount() {
            return ((EntityRef) this.instance).getDescriptionKeysCount();
        }

        @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
        public String getDescriptionKeys(int i) {
            return ((EntityRef) this.instance).getDescriptionKeys(i);
        }

        @Override // io.opentelemetry.proto.common.v1.EntityRefOrBuilder
        public ByteString getDescriptionKeysBytes(int i) {
            return ((EntityRef) this.instance).getDescriptionKeysBytes(i);
        }

        public Builder setDescriptionKeys(int i, String str) {
            copyOnWrite();
            ((EntityRef) this.instance).setDescriptionKeys(i, str);
            return this;
        }

        public Builder addDescriptionKeys(String str) {
            copyOnWrite();
            ((EntityRef) this.instance).addDescriptionKeys(str);
            return this;
        }

        public Builder addAllDescriptionKeys(Iterable<String> iterable) {
            copyOnWrite();
            ((EntityRef) this.instance).addAllDescriptionKeys(iterable);
            return this;
        }

        public Builder clearDescriptionKeys() {
            copyOnWrite();
            ((EntityRef) this.instance).clearDescriptionKeys();
            return this;
        }

        public Builder addDescriptionKeysBytes(ByteString byteString) {
            copyOnWrite();
            ((EntityRef) this.instance).addDescriptionKeysBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: io.opentelemetry.proto.common.v1.EntityRef$1, reason: invalid class name */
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
                return new EntityRef();
            case 2:
                return new Builder();
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0002\u0000\u0001Ȉ\u0002Ȉ\u0003Ț\u0004Ț", new Object[]{"schemaUrl_", "type_", "idKeys_", "descriptionKeys_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<EntityRef> defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (EntityRef.class) {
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
        EntityRef entityRef = new EntityRef();
        DEFAULT_INSTANCE = entityRef;
        GeneratedMessageLite.registerDefaultInstance(EntityRef.class, entityRef);
    }

    public static EntityRef getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<EntityRef> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
