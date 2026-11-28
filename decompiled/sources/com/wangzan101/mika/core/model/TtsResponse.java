package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TtsModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/model/TtsResponse;", "", "bytes", "", "mime", "", "sampleRate", "", "durationMs", "", "<init>", "([BLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)V", "getBytes", "()[B", "getMime", "()Ljava/lang/String;", "getSampleRate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TtsResponse {
    private final byte[] bytes;
    private final Long durationMs;
    private final String mime;
    private final Integer sampleRate;

    public TtsResponse(byte[] bytes, String mime, Integer num, Long l) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(mime, "mime");
        this.bytes = bytes;
        this.mime = mime;
        this.sampleRate = num;
        this.durationMs = l;
    }

    public /* synthetic */ TtsResponse(byte[] bArr, String str, Integer num, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, str, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : l);
    }

    public final byte[] getBytes() {
        return this.bytes;
    }

    public final Long getDurationMs() {
        return this.durationMs;
    }

    public final String getMime() {
        return this.mime;
    }

    public final Integer getSampleRate() {
        return this.sampleRate;
    }
}
