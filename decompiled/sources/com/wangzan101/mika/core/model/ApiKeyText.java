package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiKeyText.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/model/ApiKeyText;", "", "<init>", "()V", "accept", "Lcom/wangzan101/mika/core/model/ApiKeyText$Accepted;", "raw", "", "isHeaderLegal", "", "value", "isInvisible", "c", "", "Notice", "Accepted", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApiKeyText {
    public static final ApiKeyText INSTANCE = new ApiKeyText();

    /* JADX INFO: compiled from: ApiKeyText.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/model/ApiKeyText$Notice;", "", "<init>", "(Ljava/lang/String;I)V", "None", "InvisibleRemoved", "IllegalCharacters", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Notice {
        None,
        InvisibleRemoved,
        IllegalCharacters;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Notice> getEntries() {
            return $ENTRIES;
        }
    }

    private final boolean isInvisible(char c) {
        if (c == 1564 || c == 6158 || c == 65279) {
            return true;
        }
        if (8203 <= c && c < 8208) {
            return true;
        }
        if (8234 > c || c >= 8239) {
            return 8288 <= c && c < 8298;
        }
        return true;
    }

    private ApiKeyText() {
    }

    /* JADX INFO: compiled from: ApiKeyText.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/model/ApiKeyText$Accepted;", "", "text", "", HistoryRead.NOTICE, "Lcom/wangzan101/mika/core/model/ApiKeyText$Notice;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/model/ApiKeyText$Notice;)V", "getText", "()Ljava/lang/String;", "getNotice", "()Lcom/wangzan101/mika/core/model/ApiKeyText$Notice;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Accepted {
        private final Notice notice;
        private final String text;

        public static /* synthetic */ Accepted copy$default(Accepted accepted, String str, Notice notice, int i, Object obj) {
            if ((i & 1) != 0) {
                str = accepted.text;
            }
            if ((i & 2) != 0) {
                notice = accepted.notice;
            }
            return accepted.copy(str, notice);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Notice getNotice() {
            return this.notice;
        }

        public final Accepted copy(String text, Notice notice) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(notice, "notice");
            return new Accepted(text, notice);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Accepted)) {
                return false;
            }
            Accepted accepted = (Accepted) other;
            return Intrinsics.areEqual(this.text, accepted.text) && this.notice == accepted.notice;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.notice.hashCode();
        }

        public String toString() {
            return "Accepted(text=" + this.text + ", notice=" + this.notice + ")";
        }

        public Accepted(String text, Notice notice) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(notice, "notice");
            this.text = text;
            this.notice = notice;
        }

        public final Notice getNotice() {
            return this.notice;
        }

        public final String getText() {
            return this.text;
        }
    }

    public final Accepted accept(String raw) {
        Notice notice;
        Intrinsics.checkNotNullParameter(raw, "raw");
        StringBuilder sb = new StringBuilder(raw.length());
        int length = raw.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = raw.charAt(i);
            if (isInvisible(cCharAt)) {
                z = true;
            } else {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!isHeaderLegal(string)) {
            notice = Notice.IllegalCharacters;
        } else if (z) {
            notice = Notice.InvisibleRemoved;
        } else {
            notice = Notice.None;
        }
        return new Accepted(string, notice);
    }

    public final boolean isHeaderLegal(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        String str = value;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                return false;
            }
        }
        return true;
    }
}
