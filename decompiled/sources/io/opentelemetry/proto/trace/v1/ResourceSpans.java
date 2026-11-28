package io.opentelemetry.proto.trace.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import io.opentelemetry.proto.resource.v1.Resource;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ResourceSpans extends GeneratedMessageLite<ResourceSpans, Builder> implements ResourceSpansOrBuilder {
    private static final ResourceSpans DEFAULT_INSTANCE;
    private static volatile Parser<ResourceSpans> PARSER = null;
    public static final int RESOURCE_FIELD_NUMBER = 1;
    public static final int SCHEMA_URL_FIELD_NUMBER = 3;
    public static final int SCOPE_SPANS_FIELD_NUMBER = 2;
    private int bitField0_;
    private Resource resource_;
    private Internal.ProtobufList<ScopeSpans> scopeSpans_ = emptyProtobufList();
    private String schemaUrl_ = "";

    private ResourceSpans() {
    }

    @Override // io.opentelemetry.proto.trace.v1.ResourceSpansOrBuilder
    public boolean hasResource() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // io.opentelemetry.proto.trace.v1.ResourceSpansOrBuilder
    public Resource getResource() {
        Resource resource = this.resource_;
        return resource == null ? Resource.getDefaultInstance() : resource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResource(Resource resource) {
        Objects.requireNonNull(resource);
        this.resource_ = resource;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeResource(Resource resource) {
        Objects.requireNonNull(resource);
        Resource resource2 = this.resource_;
        if (resource2 != null && resource2 != Resource.getDefaultInstance()) {
            this.resource_ = Resource.newBuilder(this.resource_).mergeFrom(resource).buildPartial();
        } else {
            this.resource_ = resource;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResource() {
        this.resource_ = null;
        this.bitField0_ &= -2;
    }

    @Override // io.opentelemetry.proto.trace.v1.ResourceSpansOrBuilder
    public List<ScopeSpans> getScopeSpansList() {
        return this.scopeSpans_;
    }

    public List<? extends ScopeSpansOrBuilder> getScopeSpansOrBuilderList() {
        return this.scopeSpans_;
    }

    @Override // io.opentelemetry.proto.trace.v1.ResourceSpansOrBuilder
    public int getScopeSpansCount() {
        return this.scopeSpans_.size();
    }

    @Override // io.opentelemetry.proto.trace.v1.ResourceSpansOrBuilder
    public ScopeSpans getScopeSpans(int i) {
        return this.scopeSpans_.get(i);
    }

    public ScopeSpansOrBuilder getScopeSpansOrBuilder(int i) {
        return this.scopeSpans_.get(i);
    }

    private void ensureScopeSpansIsMutable() {
        Internal.ProtobufList<ScopeSpans> protobufList = this.scopeSpans_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.scopeSpans_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScopeSpans(int i, ScopeSpans scopeSpans) {
        Objects.requireNonNull(scopeSpans);
        ensureScopeSpansIsMutable();
        this.scopeSpans_.set(i, scopeSpans);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addScopeSpans(ScopeSpans scopeSpans) {
        Objects.requireNonNull(scopeSpans);
        ensureScopeSpansIsMutable();
        this.scopeSpans_.add(scopeSpans);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addScopeSpans(int i, ScopeSpans scopeSpans) {
        Objects.requireNonNull(scopeSpans);
        ensureScopeSpansIsMutable();
        this.scopeSpans_.add(i, scopeSpans);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllScopeSpans(Iterable<? extends ScopeSpans> iterable) {
        ensureScopeSpansIsMutable();
        AbstractMessageLite.addAll(iterable, this.scopeSpans_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearScopeSpans() {
        this.scopeSpans_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeScopeSpans(int i) {
        ensureScopeSpansIsMutable();
        this.scopeSpans_.remove(i);
    }

    @Override // io.opentelemetry.proto.trace.v1.ResourceSpansOrBuilder
    public String getSchemaUrl() {
        return this.schemaUrl_;
    }

    @Override // io.opentelemetry.proto.trace.v1.ResourceSpansOrBuilder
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

    public static ResourceSpans parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ResourceSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ResourceSpans parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ResourceSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ResourceSpans parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ResourceSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ResourceSpans parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ResourceSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ResourceSpans parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ResourceSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ResourceSpans parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ResourceSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ResourceSpans parseFrom(InputStream inputStream) throws IOException {
        return (ResourceSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ResourceSpans parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ResourceSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ResourceSpans parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ResourceSpans) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ResourceSpans parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ResourceSpans) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ResourceSpans parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ResourceSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ResourceSpans parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ResourceSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(ResourceSpans resourceSpans) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(resourceSpans);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<ResourceSpans, Builder> implements ResourceSpansOrBuilder {
        private Builder() {
            super(ResourceSpans.DEFAULT_INSTANCE);
        }

        @Override // io.opentelemetry.proto.trace.v1.ResourceSpansOrBuilder
        public boolean hasResource() {
            return ((ResourceSpans) this.instance).hasResource();
        }

        @Override // io.opentelemetry.proto.trace.v1.ResourceSpansOrBuilder
        public Resource getResource() {
            return ((ResourceSpans) this.instance).getResource();
        }

        public Builder setResource(Resource resource) {
            copyOnWrite();
            ((ResourceSpans) this.instance).setResource(resource);
            return this;
        }

        public Builder setResource(Resource.Builder builder) {
            copyOnWrite();
            ((ResourceSpans) this.instance).setResource(builder.build());
            return this;
        }

        public Builder mergeResource(Resource resource) {
            copyOnWrite();
            ((ResourceSpans) this.instance).mergeResource(resource);
            return this;
        }

        public Builder clearResource() {
            copyOnWrite();
            ((ResourceSpans) this.instance).clearResource();
            return this;
        }

        @Override // io.opentelemetry.proto.trace.v1.ResourceSpansOrBuilder
        public List<ScopeSpans> getScopeSpansList() {
            return Collections.unmodifiableList(((ResourceSpans) this.instance).getScopeSpansList());
        }

        @Override // io.opentelemetry.proto.trace.v1.ResourceSpansOrBuilder
        public int getScopeSpansCount() {
            return ((ResourceSpans) this.instance).getScopeSpansCount();
        }

        @Override // io.opentelemetry.proto.trace.v1.ResourceSpansOrBuilder
        public ScopeSpans getScopeSpans(int i) {
            return ((ResourceSpans) this.instance).getScopeSpans(i);
        }

        public Builder setScopeSpans(int i, ScopeSpans scopeSpans) {
            copyOnWrite();
            ((ResourceSpans) this.instance).setScopeSpans(i, scopeSpans);
            return this;
        }

        public Builder setScopeSpans(int i, ScopeSpans.Builder builder) {
            copyOnWrite();
            ((ResourceSpans) this.instance).setScopeSpans(i, builder.build());
            return this;
        }

        public Builder addScopeSpans(ScopeSpans scopeSpans) {
            copyOnWrite();
            ((ResourceSpans) this.instance).addScopeSpans(scopeSpans);
            return this;
        }

        public Builder addScopeSpans(int i, ScopeSpans scopeSpans) {
            copyOnWrite();
            ((ResourceSpans) this.instance).addScopeSpans(i, scopeSpans);
            return this;
        }

        public Builder addScopeSpans(ScopeSpans.Builder builder) {
            copyOnWrite();
            ((ResourceSpans) this.instance).addScopeSpans(builder.build());
            return this;
        }

        public Builder addScopeSpans(int i, ScopeSpans.Builder builder) {
            copyOnWrite();
            ((ResourceSpans) this.instance).addScopeSpans(i, builder.build());
            return this;
        }

        public Builder addAllScopeSpans(Iterable<? extends ScopeSpans> iterable) {
            copyOnWrite();
            ((ResourceSpans) this.instance).addAllScopeSpans(iterable);
            return this;
        }

        public Builder clearScopeSpans() {
            copyOnWrite();
            ((ResourceSpans) this.instance).clearScopeSpans();
            return this;
        }

        public Builder removeScopeSpans(int i) {
            copyOnWrite();
            ((ResourceSpans) this.instance).removeScopeSpans(i);
            return this;
        }

        @Override // io.opentelemetry.proto.trace.v1.ResourceSpansOrBuilder
        public String getSchemaUrl() {
            return ((ResourceSpans) this.instance).getSchemaUrl();
        }

        @Override // io.opentelemetry.proto.trace.v1.ResourceSpansOrBuilder
        public ByteString getSchemaUrlBytes() {
            return ((ResourceSpans) this.instance).getSchemaUrlBytes();
        }

        public Builder setSchemaUrl(String str) {
            copyOnWrite();
            ((ResourceSpans) this.instance).setSchemaUrl(str);
            return this;
        }

        public Builder clearSchemaUrl() {
            copyOnWrite();
            ((ResourceSpans) this.instance).clearSchemaUrl();
            return this;
        }

        public Builder setSchemaUrlBytes(ByteString byteString) {
            copyOnWrite();
            ((ResourceSpans) this.instance).setSchemaUrlBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: io.opentelemetry.proto.trace.v1.ResourceSpans$1, reason: invalid class name */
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
                return new ResourceSpans();
            case 2:
                return new Builder();
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003Ȉ", new Object[]{"bitField0_", "resource_", "scopeSpans_", ScopeSpans.class, "schemaUrl_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ResourceSpans> defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (ResourceSpans.class) {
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
        ResourceSpans resourceSpans = new ResourceSpans();
        DEFAULT_INSTANCE = resourceSpans;
        GeneratedMessageLite.registerDefaultInstance(ResourceSpans.class, resourceSpans);
    }

    public static ResourceSpans getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ResourceSpans> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
