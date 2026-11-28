package com.wangzan101.mika.core.cap.image;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImagePort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/cap/image/SavedImage;", "", "savedAs", "", "uri", "bytes", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getSavedAs", "()Ljava/lang/String;", "getUri", "getBytes", "()J", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SavedImage {
    private final long bytes;
    private final String savedAs;
    private final String uri;

    public SavedImage(String savedAs, String uri, long j) {
        Intrinsics.checkNotNullParameter(savedAs, "savedAs");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.savedAs = savedAs;
        this.uri = uri;
        this.bytes = j;
    }

    public final long getBytes() {
        return this.bytes;
    }

    public final String getSavedAs() {
        return this.savedAs;
    }

    public final String getUri() {
        return this.uri;
    }
}
