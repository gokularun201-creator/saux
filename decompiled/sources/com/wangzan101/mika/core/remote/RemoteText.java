package com.wangzan101.mika.core.remote;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RemoteCompanion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteText;", "", "<init>", "()V", "clip", "Lcom/wangzan101/mika/core/remote/RemoteText$Clipped;", "text", "", "max", "", "Clipped", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteText {
    public static final RemoteText INSTANCE = new RemoteText();

    /* JADX INFO: compiled from: RemoteCompanion.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteText$Clipped;", "", "text", "", "truncated", "", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getTruncated", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Clipped {
        private final String text;
        private final boolean truncated;

        public static /* synthetic */ Clipped copy$default(Clipped clipped, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = clipped.text;
            }
            if ((i & 2) != 0) {
                z = clipped.truncated;
            }
            return clipped.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getTruncated() {
            return this.truncated;
        }

        public final Clipped copy(String text, boolean truncated) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Clipped(text, truncated);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Clipped)) {
                return false;
            }
            Clipped clipped = (Clipped) other;
            return Intrinsics.areEqual(this.text, clipped.text) && this.truncated == clipped.truncated;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + Boolean.hashCode(this.truncated);
        }

        public String toString() {
            return "Clipped(text=" + this.text + ", truncated=" + this.truncated + ")";
        }

        public Clipped(String text, boolean z) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.truncated = z;
        }

        public final String getText() {
            return this.text;
        }

        public final boolean getTruncated() {
            return this.truncated;
        }
    }

    private RemoteText() {
    }

    public final Clipped clip(String text, int max) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() <= max) {
            return new Clipped(text, false);
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(max, 0);
        if (iCoerceAtLeast > 0 && Character.isHighSurrogate(text.charAt(iCoerceAtLeast - 1))) {
            iCoerceAtLeast--;
        }
        String strSubstring = text.substring(0, iCoerceAtLeast);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return new Clipped(strSubstring + "…", true);
    }
}
