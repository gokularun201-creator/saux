package io.opentelemetry.proto.trace.v1;

import com.google.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public enum SpanFlags implements Internal.EnumLite {
    SPAN_FLAGS_DO_NOT_USE(0),
    SPAN_FLAGS_TRACE_FLAGS_MASK(255),
    SPAN_FLAGS_CONTEXT_HAS_IS_REMOTE_MASK(256),
    SPAN_FLAGS_CONTEXT_IS_REMOTE_MASK(512),
    UNRECOGNIZED(-1);

    public static final int SPAN_FLAGS_CONTEXT_HAS_IS_REMOTE_MASK_VALUE = 256;
    public static final int SPAN_FLAGS_CONTEXT_IS_REMOTE_MASK_VALUE = 512;
    public static final int SPAN_FLAGS_DO_NOT_USE_VALUE = 0;
    public static final int SPAN_FLAGS_TRACE_FLAGS_MASK_VALUE = 255;
    private static final Internal.EnumLiteMap<SpanFlags> internalValueMap = new Internal.EnumLiteMap<SpanFlags>() { // from class: io.opentelemetry.proto.trace.v1.SpanFlags.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public SpanFlags findValueByNumber(int i) {
            return SpanFlags.forNumber(i);
        }
    };
    private final int value;

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            return Internal.throwCannotGetNumberOfUnrecognized();
        }
        return this.value;
    }

    @Deprecated
    public static SpanFlags valueOf(int i) {
        return forNumber(i);
    }

    public static SpanFlags forNumber(int i) {
        if (i == 0) {
            return SPAN_FLAGS_DO_NOT_USE;
        }
        if (i == 512) {
            return SPAN_FLAGS_CONTEXT_IS_REMOTE_MASK;
        }
        if (i == 255) {
            return SPAN_FLAGS_TRACE_FLAGS_MASK;
        }
        if (i != 256) {
            return null;
        }
        return SPAN_FLAGS_CONTEXT_HAS_IS_REMOTE_MASK;
    }

    public static Internal.EnumLiteMap<SpanFlags> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return SpanFlagsVerifier.INSTANCE;
    }

    private static final class SpanFlagsVerifier implements Internal.EnumVerifier {
        static final Internal.EnumVerifier INSTANCE = new SpanFlagsVerifier();

        private SpanFlagsVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return SpanFlags.forNumber(i) != null;
        }
    }

    SpanFlags(int i) {
        this.value = i;
    }
}
