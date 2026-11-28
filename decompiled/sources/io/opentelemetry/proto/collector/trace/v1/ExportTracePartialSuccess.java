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
public final class ExportTracePartialSuccess extends GeneratedMessageLite<ExportTracePartialSuccess, Builder> implements ExportTracePartialSuccessOrBuilder {
    private static final ExportTracePartialSuccess DEFAULT_INSTANCE;
    public static final int ERROR_MESSAGE_FIELD_NUMBER = 2;
    private static volatile Parser<ExportTracePartialSuccess> PARSER = null;
    public static final int REJECTED_SPANS_FIELD_NUMBER = 1;
    private String errorMessage_ = "";
    private long rejectedSpans_;

    private ExportTracePartialSuccess() {
    }

    @Override // io.opentelemetry.proto.collector.trace.v1.ExportTracePartialSuccessOrBuilder
    public long getRejectedSpans() {
        return this.rejectedSpans_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRejectedSpans(long j) {
        this.rejectedSpans_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRejectedSpans() {
        this.rejectedSpans_ = 0L;
    }

    @Override // io.opentelemetry.proto.collector.trace.v1.ExportTracePartialSuccessOrBuilder
    public String getErrorMessage() {
        return this.errorMessage_;
    }

    @Override // io.opentelemetry.proto.collector.trace.v1.ExportTracePartialSuccessOrBuilder
    public ByteString getErrorMessageBytes() {
        return ByteString.copyFromUtf8(this.errorMessage_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorMessage(String str) {
        Objects.requireNonNull(str);
        this.errorMessage_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearErrorMessage() {
        this.errorMessage_ = getDefaultInstance().getErrorMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorMessageBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.errorMessage_ = byteString.toStringUtf8();
    }

    public static ExportTracePartialSuccess parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ExportTracePartialSuccess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ExportTracePartialSuccess parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ExportTracePartialSuccess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ExportTracePartialSuccess parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ExportTracePartialSuccess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ExportTracePartialSuccess parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ExportTracePartialSuccess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ExportTracePartialSuccess parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ExportTracePartialSuccess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ExportTracePartialSuccess parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ExportTracePartialSuccess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ExportTracePartialSuccess parseFrom(InputStream inputStream) throws IOException {
        return (ExportTracePartialSuccess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ExportTracePartialSuccess parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ExportTracePartialSuccess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ExportTracePartialSuccess parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ExportTracePartialSuccess) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ExportTracePartialSuccess parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ExportTracePartialSuccess) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ExportTracePartialSuccess parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ExportTracePartialSuccess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ExportTracePartialSuccess parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ExportTracePartialSuccess) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(ExportTracePartialSuccess exportTracePartialSuccess) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(exportTracePartialSuccess);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<ExportTracePartialSuccess, Builder> implements ExportTracePartialSuccessOrBuilder {
        private Builder() {
            super(ExportTracePartialSuccess.DEFAULT_INSTANCE);
        }

        @Override // io.opentelemetry.proto.collector.trace.v1.ExportTracePartialSuccessOrBuilder
        public long getRejectedSpans() {
            return ((ExportTracePartialSuccess) this.instance).getRejectedSpans();
        }

        public Builder setRejectedSpans(long j) {
            copyOnWrite();
            ((ExportTracePartialSuccess) this.instance).setRejectedSpans(j);
            return this;
        }

        public Builder clearRejectedSpans() {
            copyOnWrite();
            ((ExportTracePartialSuccess) this.instance).clearRejectedSpans();
            return this;
        }

        @Override // io.opentelemetry.proto.collector.trace.v1.ExportTracePartialSuccessOrBuilder
        public String getErrorMessage() {
            return ((ExportTracePartialSuccess) this.instance).getErrorMessage();
        }

        @Override // io.opentelemetry.proto.collector.trace.v1.ExportTracePartialSuccessOrBuilder
        public ByteString getErrorMessageBytes() {
            return ((ExportTracePartialSuccess) this.instance).getErrorMessageBytes();
        }

        public Builder setErrorMessage(String str) {
            copyOnWrite();
            ((ExportTracePartialSuccess) this.instance).setErrorMessage(str);
            return this;
        }

        public Builder clearErrorMessage() {
            copyOnWrite();
            ((ExportTracePartialSuccess) this.instance).clearErrorMessage();
            return this;
        }

        public Builder setErrorMessageBytes(ByteString byteString) {
            copyOnWrite();
            ((ExportTracePartialSuccess) this.instance).setErrorMessageBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: io.opentelemetry.proto.collector.trace.v1.ExportTracePartialSuccess$1, reason: invalid class name */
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
                return new ExportTracePartialSuccess();
            case 2:
                return new Builder();
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002Ȉ", new Object[]{"rejectedSpans_", "errorMessage_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ExportTracePartialSuccess> defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (ExportTracePartialSuccess.class) {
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
        ExportTracePartialSuccess exportTracePartialSuccess = new ExportTracePartialSuccess();
        DEFAULT_INSTANCE = exportTracePartialSuccess;
        GeneratedMessageLite.registerDefaultInstance(ExportTracePartialSuccess.class, exportTracePartialSuccess);
    }

    public static ExportTracePartialSuccess getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ExportTracePartialSuccess> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
