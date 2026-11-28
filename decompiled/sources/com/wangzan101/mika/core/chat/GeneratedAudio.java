package com.wangzan101.mika.core.chat;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeneratedAudio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ<\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/chat/GeneratedAudio;", "", "path", "", "durationMs", "", "text", "atMs", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;)V", "getPath", "()Ljava/lang/String;", "getDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getText", "getAtMs", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;)Lcom/wangzan101/mika/core/chat/GeneratedAudio;", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GeneratedAudio {
    private final Long atMs;
    private final Long durationMs;
    private final String path;
    private final String text;

    public static /* synthetic */ GeneratedAudio copy$default(GeneratedAudio generatedAudio, String str, Long l, String str2, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = generatedAudio.path;
        }
        if ((i & 2) != 0) {
            l = generatedAudio.durationMs;
        }
        if ((i & 4) != 0) {
            str2 = generatedAudio.text;
        }
        if ((i & 8) != 0) {
            l2 = generatedAudio.atMs;
        }
        return generatedAudio.copy(str, l, str2, l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getDurationMs() {
        return this.durationMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getAtMs() {
        return this.atMs;
    }

    public final GeneratedAudio copy(String path, Long durationMs, String text, Long atMs) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new GeneratedAudio(path, durationMs, text, atMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeneratedAudio)) {
            return false;
        }
        GeneratedAudio generatedAudio = (GeneratedAudio) other;
        return Intrinsics.areEqual(this.path, generatedAudio.path) && Intrinsics.areEqual(this.durationMs, generatedAudio.durationMs) && Intrinsics.areEqual(this.text, generatedAudio.text) && Intrinsics.areEqual(this.atMs, generatedAudio.atMs);
    }

    public int hashCode() {
        int iHashCode = this.path.hashCode() * 31;
        Long l = this.durationMs;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.text;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.atMs;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "GeneratedAudio(path=" + this.path + ", durationMs=" + this.durationMs + ", text=" + this.text + ", atMs=" + this.atMs + ")";
    }

    public GeneratedAudio(String path, Long l, String str, Long l2) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.durationMs = l;
        this.text = str;
        this.atMs = l2;
    }

    public /* synthetic */ GeneratedAudio(String str, Long l, String str2, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : l2);
    }

    public final String getPath() {
        return this.path;
    }

    public final Long getDurationMs() {
        return this.durationMs;
    }

    public final String getText() {
        return this.text;
    }

    public final Long getAtMs() {
        return this.atMs;
    }
}
