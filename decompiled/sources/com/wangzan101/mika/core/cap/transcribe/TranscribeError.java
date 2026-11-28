package com.wangzan101.mika.core.cap.transcribe;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TranscribePort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0003\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/cap/transcribe/TranscribeError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "Unsupported", "TooLarge", "BadAudio", "Lcom/wangzan101/mika/core/cap/transcribe/TranscribeError$BadAudio;", "Lcom/wangzan101/mika/core/cap/transcribe/TranscribeError$TooLarge;", "Lcom/wangzan101/mika/core/cap/transcribe/TranscribeError$Unsupported;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class TranscribeError extends Exception {
    public /* synthetic */ TranscribeError(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: compiled from: TranscribePort.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/cap/transcribe/TranscribeError$Unsupported;", "Lcom/wangzan101/mika/core/cap/transcribe/TranscribeError;", "message", "", "<init>", "(Ljava/lang/String;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Unsupported extends TranscribeError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unsupported(String message) {
            super(message, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    private TranscribeError(String str) {
        super(str);
    }

    /* JADX INFO: compiled from: TranscribePort.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/cap/transcribe/TranscribeError$TooLarge;", "Lcom/wangzan101/mika/core/cap/transcribe/TranscribeError;", "bytes", "", "<init>", "(J)V", "getBytes", "()J", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TooLarge extends TranscribeError {
        private final long bytes;

        public TooLarge(long j) {
            super("audio is too large", null);
            this.bytes = j;
        }

        public final long getBytes() {
            return this.bytes;
        }
    }

    /* JADX INFO: compiled from: TranscribePort.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/cap/transcribe/TranscribeError$BadAudio;", "Lcom/wangzan101/mika/core/cap/transcribe/TranscribeError;", "message", "", "<init>", "(Ljava/lang/String;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BadAudio extends TranscribeError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BadAudio(String message) {
            super(message, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }
}
