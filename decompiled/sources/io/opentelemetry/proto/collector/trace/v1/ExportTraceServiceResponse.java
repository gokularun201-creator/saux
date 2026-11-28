package io.opentelemetry.proto.collector.trace.v1;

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
public final class ExportTraceServiceResponse extends GeneratedMessageLite<ExportTraceServiceResponse, Builder> implements ExportTraceServiceResponseOrBuilder {
    private static final ExportTraceServiceResponse DEFAULT_INSTANCE;
    private static volatile Parser<ExportTraceServiceResponse> PARSER = null;
    public static final int PARTIAL_SUCCESS_FIELD_NUMBER = 1;
    private int bitField0_;
    private ExportTracePartialSuccess partialSuccess_;

    private ExportTraceServiceResponse() {
    }

    @Override // io.opentelemetry.proto.collector.trace.v1.ExportTraceServiceResponseOrBuilder
    public boolean hasPartialSuccess() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // io.opentelemetry.proto.collector.trace.v1.ExportTraceServiceResponseOrBuilder
    public ExportTracePartialSuccess getPartialSuccess() {
        ExportTracePartialSuccess exportTracePartialSuccess = this.partialSuccess_;
        return exportTracePartialSuccess == null ? ExportTracePartialSuccess.getDefaultInstance() : exportTracePartialSuccess;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPartialSuccess(ExportTracePartialSuccess exportTracePartialSuccess) {
        Objects.requireNonNull(exportTracePartialSuccess);
        this.partialSuccess_ = exportTracePartialSuccess;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergePartialSuccess(ExportTracePartialSuccess exportTracePartialSuccess) {
        Objects.requireNonNull(exportTracePartialSuccess);
        ExportTracePartialSuccess exportTracePartialSuccess2 = this.partialSuccess_;
        if (exportTracePartialSuccess2 != null && exportTracePartialSuccess2 != ExportTracePartialSuccess.getDefaultInstance()) {
            this.partialSuccess_ = ExportTracePartialSuccess.newBuilder(this.partialSuccess_).mergeFrom(exportTracePartialSuccess).buildPartial();
        } else {
            this.partialSuccess_ = exportTracePartialSuccess;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPartialSuccess() {
        this.partialSuccess_ = null;
        this.bitField0_ &= -2;
    }

    public static ExportTraceServiceResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ExportTraceServiceResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ExportTraceServiceResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ExportTraceServiceResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ExportTraceServiceResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ExportTraceServiceResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ExportTraceServiceResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ExportTraceServiceResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ExportTraceServiceResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ExportTraceServiceResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ExportTraceServiceResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ExportTraceServiceResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ExportTraceServiceResponse parseFrom(InputStream inputStream) throws IOException {
        return (ExportTraceServiceResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ExportTraceServiceResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ExportTraceServiceResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ExportTraceServiceResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ExportTraceServiceResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ExportTraceServiceResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ExportTraceServiceResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ExportTraceServiceResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ExportTraceServiceResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ExportTraceServiceResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ExportTraceServiceResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(ExportTraceServiceResponse exportTraceServiceResponse) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(exportTraceServiceResponse);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<ExportTraceServiceResponse, Builder> implements ExportTraceServiceResponseOrBuilder {
        private Builder() {
            super(ExportTraceServiceResponse.DEFAULT_INSTANCE);
        }

        @Override // io.opentelemetry.proto.collector.trace.v1.ExportTraceServiceResponseOrBuilder
        public boolean hasPartialSuccess() {
            return ((ExportTraceServiceResponse) this.instance).hasPartialSuccess();
        }

        @Override // io.opentelemetry.proto.collector.trace.v1.ExportTraceServiceResponseOrBuilder
        public ExportTracePartialSuccess getPartialSuccess() {
            return ((ExportTraceServiceResponse) this.instance).getPartialSuccess();
        }

        public Builder setPartialSuccess(ExportTracePartialSuccess exportTracePartialSuccess) {
            copyOnWrite();
            ((ExportTraceServiceResponse) this.instance).setPartialSuccess(exportTracePartialSuccess);
            return this;
        }

        public Builder setPartialSuccess(ExportTracePartialSuccess.Builder builder) {
            copyOnWrite();
            ((ExportTraceServiceResponse) this.instance).setPartialSuccess(builder.build());
            return this;
        }

        public Builder mergePartialSuccess(ExportTracePartialSuccess exportTracePartialSuccess) {
            copyOnWrite();
            ((ExportTraceServiceResponse) this.instance).mergePartialSuccess(exportTracePartialSuccess);
            return this;
        }

        public Builder clearPartialSuccess() {
            copyOnWrite();
            ((ExportTraceServiceResponse) this.instance).clearPartialSuccess();
            return this;
        }
    }

    /* JADX INFO: renamed from: io.opentelemetry.proto.collector.trace.v1.ExportTraceServiceResponse$1, reason: invalid class name */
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
                return new ExportTraceServiceResponse();
            case 2:
                return new Builder();
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "partialSuccess_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ExportTraceServiceResponse> defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (ExportTraceServiceResponse.class) {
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
        ExportTraceServiceResponse exportTraceServiceResponse = new ExportTraceServiceResponse();
        DEFAULT_INSTANCE = exportTraceServiceResponse;
        GeneratedMessageLite.registerDefaultInstance(ExportTraceServiceResponse.class, exportTraceServiceResponse);
    }

    public static ExportTraceServiceResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ExportTraceServiceResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
