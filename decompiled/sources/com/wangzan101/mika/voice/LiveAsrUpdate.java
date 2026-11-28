package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LiveAsr.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/voice/LiveAsrUpdate;", "", "Started", "Text", "Ended", "None", "Lcom/wangzan101/mika/voice/LiveAsrUpdate$Ended;", "Lcom/wangzan101/mika/voice/LiveAsrUpdate$None;", "Lcom/wangzan101/mika/voice/LiveAsrUpdate$Started;", "Lcom/wangzan101/mika/voice/LiveAsrUpdate$Text;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LiveAsrUpdate {

    /* JADX INFO: compiled from: LiveAsr.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/LiveAsrUpdate$Started;", "Lcom/wangzan101/mika/voice/LiveAsrUpdate;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Started implements LiveAsrUpdate {
        public static final int $stable = 0;
        public static final Started INSTANCE = new Started();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Started)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 484255307;
        }

        public String toString() {
            return "Started";
        }

        private Started() {
        }
    }

    /* JADX INFO: compiled from: LiveAsr.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/voice/LiveAsrUpdate$Text;", "Lcom/wangzan101/mika/voice/LiveAsrUpdate;", "stable", "", "tail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStable", "()Ljava/lang/String;", "getTail", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Text implements LiveAsrUpdate {
        public static final int $stable = 0;
        private final String stable;
        private final String tail;

        public static /* synthetic */ Text copy$default(Text text, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = text.stable;
            }
            if ((i & 2) != 0) {
                str2 = text.tail;
            }
            return text.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStable() {
            return this.stable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTail() {
            return this.tail;
        }

        public final Text copy(String stable, String tail) {
            Intrinsics.checkNotNullParameter(stable, "stable");
            Intrinsics.checkNotNullParameter(tail, "tail");
            return new Text(stable, tail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Text)) {
                return false;
            }
            Text text = (Text) other;
            return Intrinsics.areEqual(this.stable, text.stable) && Intrinsics.areEqual(this.tail, text.tail);
        }

        public int hashCode() {
            return (this.stable.hashCode() * 31) + this.tail.hashCode();
        }

        public String toString() {
            return "Text(stable=" + this.stable + ", tail=" + this.tail + ")";
        }

        public Text(String stable, String tail) {
            Intrinsics.checkNotNullParameter(stable, "stable");
            Intrinsics.checkNotNullParameter(tail, "tail");
            this.stable = stable;
            this.tail = tail;
        }

        public final String getStable() {
            return this.stable;
        }

        public final String getTail() {
            return this.tail;
        }
    }

    /* JADX INFO: compiled from: LiveAsr.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/voice/LiveAsrUpdate$Ended;", "Lcom/wangzan101/mika/voice/LiveAsrUpdate;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Ended implements LiveAsrUpdate {
        public static final int $stable = 0;
        private final String text;

        /* JADX WARN: Multi-variable type inference failed */
        public Ended() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Ended copy$default(Ended ended, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = ended.text;
            }
            return ended.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Ended copy(String text) {
            return new Ended(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ended) && Intrinsics.areEqual(this.text, ((Ended) other).text);
        }

        public int hashCode() {
            String str = this.text;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "Ended(text=" + this.text + ")";
        }

        public Ended(String str) {
            this.text = str;
        }

        public /* synthetic */ Ended(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: LiveAsr.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/LiveAsrUpdate$None;", "Lcom/wangzan101/mika/voice/LiveAsrUpdate;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class None implements LiveAsrUpdate {
        public static final int $stable = 0;
        public static final None INSTANCE = new None();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof None)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2075045294;
        }

        public String toString() {
            return "None";
        }

        private None() {
        }
    }
}
