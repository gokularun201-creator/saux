package io.opentelemetry.proto.trace.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import io.opentelemetry.proto.common.v1.InstrumentationScope;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ScopeSpans extends GeneratedMessageLite<ScopeSpans, Builder> implements ScopeSpansOrBuilder {
    private static final ScopeSpans DEFAULT_INSTANCE;
    private static volatile Parser<ScopeSpans> PARSER = null;
    public static final int SCHEMA_URL_FIELD_NUMBER = 3;
    public static final int SCOPE_FIELD_NUMBER = 1;
    public static final int SPANS_FIELD_NUMBER = 2;
    private int bitField0_;
    private InstrumentationScope scope_;
    private Internal.ProtobufList<Span> spans_ = emptyProtobufList();
    private String schemaUrl_ = "";

    private ScopeSpans() {
    }

    @Override // io.opentelemetry.proto.trace.v1.ScopeSpansOrBuilder
    public boolean hasScope() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // io.opentelemetry.proto.trace.v1.ScopeSpansOrBuilder
    public InstrumentationScope getScope() {
        InstrumentationScope instrumentationScope = this.scope_;
        return instrumentationScope == null ? InstrumentationScope.getDefaultInstance() : instrumentationScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScope(InstrumentationScope instrumentationScope) {
        Objects.requireNonNull(instrumentationScope);
        this.scope_ = instrumentationScope;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeScope(InstrumentationScope instrumentationScope) {
        Objects.requireNonNull(instrumentationScope);
        InstrumentationScope instrumentationScope2 = this.scope_;
        if (instrumentationScope2 != null && instrumentationScope2 != InstrumentationScope.getDefaultInstance()) {
            this.scope_ = InstrumentationScope.newBuilder(this.scope_).mergeFrom(instrumentationScope).buildPartial();
        } else {
            this.scope_ = instrumentationScope;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearScope() {
        this.scope_ = null;
        this.bitField0_ &= -2;
    }

    @Override // io.opentelemetry.proto.trace.v1.ScopeSpansOrBuilder
    public List<Span> getSpansList() {
        return this.spans_;
    }

    public List<? extends SpanOrBuilder> getSpansOrBuilderList() {
        return this.spans_;
    }

    @Override // io.opentelemetry.proto.trace.v1.ScopeSpansOrBuilder
    public int getSpansCount() {
        return this.spans_.size();
    }

    @Override // io.opentelemetry.proto.trace.v1.ScopeSpansOrBuilder
    public Span getSpans(int i) {
        return this.spans_.get(i);
    }

    public SpanOrBuilder getSpansOrBuilder(int i) {
        return this.spans_.get(i);
    }

    private void ensureSpansIsMutable() {
        Internal.ProtobufList<Span> protobufList = this.spans_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.spans_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSpans(int i, Span span) {
        Objects.requireNonNull(span);
        ensureSpansIsMutable();
        this.spans_.set(i, span);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSpans(Span span) {
        Objects.requireNonNull(span);
        ensureSpansIsMutable();
        this.spans_.add(span);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSpans(int i, Span span) {
        Objects.requireNonNull(span);
        ensureSpansIsMutable();
        this.spans_.add(i, span);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllSpans(Iterable<? extends Span> iterable) {
        ensureSpansIsMutable();
        AbstractMessageLite.addAll(iterable, this.spans_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSpans() {
        this.spans_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSpans(int i) {
        ensureSpansIsMutable();
        this.spans_.remove(i);
    }

    @Override // io.opentelemetry.proto.trace.v1.ScopeSpansOrBuilder
    public String getSchemaUrl() {
        return this.schemaUrl_;
    }

    @Override // io.opentelemetry.proto.trace.v1.ScopeSpansOrBuilder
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

    public static ScopeSpans parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ScopeSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ScopeSpans parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ScopeSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ScopeSpans parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ScopeSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ScopeSpans parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ScopeSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ScopeSpans parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ScopeSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ScopeSpans parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ScopeSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ScopeSpans parseFrom(InputStream inputStream) throws IOException {
        return (ScopeSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ScopeSpans parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ScopeSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ScopeSpans parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ScopeSpans) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ScopeSpans parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ScopeSpans) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ScopeSpans parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ScopeSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ScopeSpans parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ScopeSpans) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(ScopeSpans scopeSpans) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(scopeSpans);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<ScopeSpans, Builder> implements ScopeSpansOrBuilder {
        private Builder() {
            super(ScopeSpans.DEFAULT_INSTANCE);
        }

        @Override // io.opentelemetry.proto.trace.v1.ScopeSpansOrBuilder
        public boolean hasScope() {
            return ((ScopeSpans) this.instance).hasScope();
        }

        @Override // io.opentelemetry.proto.trace.v1.ScopeSpansOrBuilder
        public InstrumentationScope getScope() {
            return ((ScopeSpans) this.instance).getScope();
        }

        public Builder setScope(InstrumentationScope instrumentationScope) {
            copyOnWrite();
            ((ScopeSpans) this.instance).setScope(instrumentationScope);
            return this;
        }

        public Builder setScope(InstrumentationScope.Builder builder) {
            copyOnWrite();
            ((ScopeSpans) this.instance).setScope(builder.build());
            return this;
        }

        public Builder mergeScope(InstrumentationScope instrumentationScope) {
            copyOnWrite();
            ((ScopeSpans) this.instance).mergeScope(instrumentationScope);
            return this;
        }

        public Builder clearScope() {
            copyOnWrite();
            ((ScopeSpans) this.instance).clearScope();
            return this;
        }

        @Override // io.opentelemetry.proto.trace.v1.ScopeSpansOrBuilder
        public List<Span> getSpansList() {
            return Collections.unmodifiableList(((ScopeSpans) this.instance).getSpansList());
        }

        @Override // io.opentelemetry.proto.trace.v1.ScopeSpansOrBuilder
        public int getSpansCount() {
            return ((ScopeSpans) this.instance).getSpansCount();
        }

        @Override // io.opentelemetry.proto.trace.v1.ScopeSpansOrBuilder
        public Span getSpans(int i) {
            return ((ScopeSpans) this.instance).getSpans(i);
        }

        public Builder setSpans(int i, Span span) {
            copyOnWrite();
            ((ScopeSpans) this.instance).setSpans(i, span);
            return this;
        }

        public Builder setSpans(int i, Span.Builder builder) {
            copyOnWrite();
            ((ScopeSpans) this.instance).setSpans(i, builder.build());
            return this;
        }

        public Builder addSpans(Span span) {
            copyOnWrite();
            ((ScopeSpans) this.instance).addSpans(span);
            return this;
        }

        public Builder addSpans(int i, Span span) {
            copyOnWrite();
            ((ScopeSpans) this.instance).addSpans(i, span);
            return this;
        }

        public Builder addSpans(Span.Builder builder) {
            copyOnWrite();
            ((ScopeSpans) this.instance).addSpans(builder.build());
            return this;
        }

        public Builder addSpans(int i, Span.Builder builder) {
            copyOnWrite();
            ((ScopeSpans) this.instance).addSpans(i, builder.build());
            return this;
        }

        public Builder addAllSpans(Iterable<? extends Span> iterable) {
            copyOnWrite();
            ((ScopeSpans) this.instance).addAllSpans(iterable);
            return this;
        }

        public Builder clearSpans() {
            copyOnWrite();
            ((ScopeSpans) this.instance).clearSpans();
            return this;
        }

        public Builder removeSpans(int i) {
            copyOnWrite();
            ((ScopeSpans) this.instance).removeSpans(i);
            return this;
        }

        @Override // io.opentelemetry.proto.trace.v1.ScopeSpansOrBuilder
        public String getSchemaUrl() {
            return ((ScopeSpans) this.instance).getSchemaUrl();
        }

        @Override // io.opentelemetry.proto.trace.v1.ScopeSpansOrBuilder
        public ByteString getSchemaUrlBytes() {
            return ((ScopeSpans) this.instance).getSchemaUrlBytes();
        }

        public Builder setSchemaUrl(String str) {
            copyOnWrite();
            ((ScopeSpans) this.instance).setSchemaUrl(str);
            return this;
        }

        public Builder clearSchemaUrl() {
            copyOnWrite();
            ((ScopeSpans) this.instance).clearSchemaUrl();
            return this;
        }

        public Builder setSchemaUrlBytes(ByteString byteString) {
            copyOnWrite();
            ((ScopeSpans) this.instance).setSchemaUrlBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: io.opentelemetry.proto.trace.v1.ScopeSpans$1, reason: invalid class name */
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
                return new ScopeSpans();
            case 2:
                return new Builder();
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003Ȉ", new Object[]{"bitField0_", "scope_", "spans_", Span.class, "schemaUrl_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ScopeSpans> defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (ScopeSpans.class) {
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
        ScopeSpans scopeSpans = new ScopeSpans();
        DEFAULT_INSTANCE = scopeSpans;
        GeneratedMessageLite.registerDefaultInstance(ScopeSpans.class, scopeSpans);
    }

    public static ScopeSpans getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ScopeSpans> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
