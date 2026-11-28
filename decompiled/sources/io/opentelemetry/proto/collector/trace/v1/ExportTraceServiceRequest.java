package io.opentelemetry.proto.collector.trace.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import io.opentelemetry.proto.trace.v1.ResourceSpans;
import io.opentelemetry.proto.trace.v1.ResourceSpansOrBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ExportTraceServiceRequest extends GeneratedMessageLite<ExportTraceServiceRequest, Builder> implements ExportTraceServiceRequestOrBuilder {
    private static final ExportTraceServiceRequest DEFAULT_INSTANCE;
    private static volatile Parser<ExportTraceServiceRequest> PARSER = null;
    public static final int RESOURCE_SPANS_FIELD_NUMBER = 1;
    private Internal.ProtobufList<ResourceSpans> resourceSpans_ = emptyProtobufList();

    private ExportTraceServiceRequest() {
    }

    @Override // io.opentelemetry.proto.collector.trace.v1.ExportTraceServiceRequestOrBuilder
    public List<ResourceSpans> getResourceSpansList() {
        return this.resourceSpans_;
    }

    public List<? extends ResourceSpansOrBuilder> getResourceSpansOrBuilderList() {
        return this.resourceSpans_;
    }

    @Override // io.opentelemetry.proto.collector.trace.v1.ExportTraceServiceRequestOrBuilder
    public int getResourceSpansCount() {
        return this.resourceSpans_.size();
    }

    @Override // io.opentelemetry.proto.collector.trace.v1.ExportTraceServiceRequestOrBuilder
    public ResourceSpans getResourceSpans(int i) {
        return this.resourceSpans_.get(i);
    }

    public ResourceSpansOrBuilder getResourceSpansOrBuilder(int i) {
        return this.resourceSpans_.get(i);
    }

    private void ensureResourceSpansIsMutable() {
        Internal.ProtobufList<ResourceSpans> protobufList = this.resourceSpans_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.resourceSpans_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResourceSpans(int i, ResourceSpans resourceSpans) {
        Objects.requireNonNull(resourceSpans);
        ensureResourceSpansIsMutable();
        this.resourceSpans_.set(i, resourceSpans);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addResourceSpans(ResourceSpans resourceSpans) {
        Objects.requireNonNull(resourceSpans);
        ensureResourceSpansIsMutable();
        this.resourceSpans_.add(resourceSpans);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addResourceSpans(int i, ResourceSpans resourceSpans) {
        Objects.requireNonNull(resourceSpans);
        ensureResourceSpansIsMutable();
        this.resourceSpans_.add(i, resourceSpans);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllResourceSpans(Iterable<? extends ResourceSpans> iterable) {
        ensureResourceSpansIsMutable();
        AbstractMessageLite.addAll(iterable, this.resourceSpans_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResourceSpans() {
        this.resourceSpans_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeResourceSpans(int i) {
        ensureResourceSpansIsMutable();
        this.resourceSpans_.remove(i);
    }

    public static ExportTraceServiceRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ExportTraceServiceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ExportTraceServiceRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ExportTraceServiceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ExportTraceServiceRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ExportTraceServiceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ExportTraceServiceRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ExportTraceServiceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ExportTraceServiceRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ExportTraceServiceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ExportTraceServiceRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ExportTraceServiceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ExportTraceServiceRequest parseFrom(InputStream inputStream) throws IOException {
        return (ExportTraceServiceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ExportTraceServiceRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ExportTraceServiceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ExportTraceServiceRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ExportTraceServiceRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ExportTraceServiceRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ExportTraceServiceRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ExportTraceServiceRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ExportTraceServiceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ExportTraceServiceRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ExportTraceServiceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(ExportTraceServiceRequest exportTraceServiceRequest) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(exportTraceServiceRequest);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<ExportTraceServiceRequest, Builder> implements ExportTraceServiceRequestOrBuilder {
        private Builder() {
            super(ExportTraceServiceRequest.DEFAULT_INSTANCE);
        }

        @Override // io.opentelemetry.proto.collector.trace.v1.ExportTraceServiceRequestOrBuilder
        public List<ResourceSpans> getResourceSpansList() {
            return Collections.unmodifiableList(((ExportTraceServiceRequest) this.instance).getResourceSpansList());
        }

        @Override // io.opentelemetry.proto.collector.trace.v1.ExportTraceServiceRequestOrBuilder
        public int getResourceSpansCount() {
            return ((ExportTraceServiceRequest) this.instance).getResourceSpansCount();
        }

        @Override // io.opentelemetry.proto.collector.trace.v1.ExportTraceServiceRequestOrBuilder
        public ResourceSpans getResourceSpans(int i) {
            return ((ExportTraceServiceRequest) this.instance).getResourceSpans(i);
        }

        public Builder setResourceSpans(int i, ResourceSpans resourceSpans) {
            copyOnWrite();
            ((ExportTraceServiceRequest) this.instance).setResourceSpans(i, resourceSpans);
            return this;
        }

        public Builder setResourceSpans(int i, ResourceSpans.Builder builder) {
            copyOnWrite();
            ((ExportTraceServiceRequest) this.instance).setResourceSpans(i, builder.build());
            return this;
        }

        public Builder addResourceSpans(ResourceSpans resourceSpans) {
            copyOnWrite();
            ((ExportTraceServiceRequest) this.instance).addResourceSpans(resourceSpans);
            return this;
        }

        public Builder addResourceSpans(int i, ResourceSpans resourceSpans) {
            copyOnWrite();
            ((ExportTraceServiceRequest) this.instance).addResourceSpans(i, resourceSpans);
            return this;
        }

        public Builder addResourceSpans(ResourceSpans.Builder builder) {
            copyOnWrite();
            ((ExportTraceServiceRequest) this.instance).addResourceSpans(builder.build());
            return this;
        }

        public Builder addResourceSpans(int i, ResourceSpans.Builder builder) {
            copyOnWrite();
            ((ExportTraceServiceRequest) this.instance).addResourceSpans(i, builder.build());
            return this;
        }

        public Builder addAllResourceSpans(Iterable<? extends ResourceSpans> iterable) {
            copyOnWrite();
            ((ExportTraceServiceRequest) this.instance).addAllResourceSpans(iterable);
            return this;
        }

        public Builder clearResourceSpans() {
            copyOnWrite();
            ((ExportTraceServiceRequest) this.instance).clearResourceSpans();
            return this;
        }

        public Builder removeResourceSpans(int i) {
            copyOnWrite();
            ((ExportTraceServiceRequest) this.instance).removeResourceSpans(i);
            return this;
        }
    }

    /* JADX INFO: renamed from: io.opentelemetry.proto.collector.trace.v1.ExportTraceServiceRequest$1, reason: invalid class name */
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
                return new ExportTraceServiceRequest();
            case 2:
                return new Builder();
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"resourceSpans_", ResourceSpans.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ExportTraceServiceRequest> defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (ExportTraceServiceRequest.class) {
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
        ExportTraceServiceRequest exportTraceServiceRequest = new ExportTraceServiceRequest();
        DEFAULT_INSTANCE = exportTraceServiceRequest;
        GeneratedMessageLite.registerDefaultInstance(ExportTraceServiceRequest.class, exportTraceServiceRequest);
    }

    public static ExportTraceServiceRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ExportTraceServiceRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
