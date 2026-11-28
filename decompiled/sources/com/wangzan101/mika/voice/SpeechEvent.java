package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechEvent;", "", "Level", "Partial", "Converting", "Final", "Failed", "Lcom/wangzan101/mika/voice/SpeechEvent$Converting;", "Lcom/wangzan101/mika/voice/SpeechEvent$Failed;", "Lcom/wangzan101/mika/voice/SpeechEvent$Final;", "Lcom/wangzan101/mika/voice/SpeechEvent$Level;", "Lcom/wangzan101/mika/voice/SpeechEvent$Partial;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SpeechEvent {

    /* JADX INFO: compiled from: SpeechSession.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechEvent$Level;", "Lcom/wangzan101/mika/voice/SpeechEvent;", "value", "", "<init>", "(F)V", "getValue", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Level implements SpeechEvent {
        public static final int $stable = 0;
        private final float value;

        public static /* synthetic */ Level copy$default(Level level, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = level.value;
            }
            return level.copy(f);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getValue() {
            return this.value;
        }

        public final Level copy(float value) {
            return new Level(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Level) && Float.compare(this.value, ((Level) other).value) == 0;
        }

        public int hashCode() {
            return Float.hashCode(this.value);
        }

        public String toString() {
            return "Level(value=" + this.value + ")";
        }

        public Level(float f) {
            this.value = f;
        }

        public final float getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: SpeechSession.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechEvent$Partial;", "Lcom/wangzan101/mika/voice/SpeechEvent;", "stable", "", "tail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStable", "()Ljava/lang/String;", "getTail", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Partial implements SpeechEvent {
        public static final int $stable = 0;
        private final String stable;
        private final String tail;

        public static /* synthetic */ Partial copy$default(Partial partial, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = partial.stable;
            }
            if ((i & 2) != 0) {
                str2 = partial.tail;
            }
            return partial.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStable() {
            return this.stable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTail() {
            return this.tail;
        }

        public final Partial copy(String stable, String tail) {
            Intrinsics.checkNotNullParameter(stable, "stable");
            Intrinsics.checkNotNullParameter(tail, "tail");
            return new Partial(stable, tail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Partial)) {
                return false;
            }
            Partial partial = (Partial) other;
            return Intrinsics.areEqual(this.stable, partial.stable) && Intrinsics.areEqual(this.tail, partial.tail);
        }

        public int hashCode() {
            return (this.stable.hashCode() * 31) + this.tail.hashCode();
        }

        public String toString() {
            return "Partial(stable=" + this.stable + ", tail=" + this.tail + ")";
        }

        public Partial(String stable, String tail) {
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

    /* JADX INFO: compiled from: SpeechSession.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechEvent$Converting;", "Lcom/wangzan101/mika/voice/SpeechEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Converting implements SpeechEvent {
        public static final int $stable = 0;
        public static final Converting INSTANCE = new Converting();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Converting)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -959237462;
        }

        public String toString() {
            return "Converting";
        }

        private Converting() {
        }
    }

    /* JADX INFO: compiled from: SpeechSession.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechEvent$Final;", "Lcom/wangzan101/mika/voice/SpeechEvent;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Final implements SpeechEvent {
        public static final int $stable = 0;
        private final String text;

        public static /* synthetic */ Final copy$default(Final r0, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = r0.text;
            }
            return r0.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Final copy(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Final(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Final) && Intrinsics.areEqual(this.text, ((Final) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "Final(text=" + this.text + ")";
        }

        public Final(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: SpeechSession.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechEvent$Failed;", "Lcom/wangzan101/mika/voice/SpeechEvent;", "why", "Lcom/wangzan101/mika/voice/SpeechFailure;", "<init>", "(Lcom/wangzan101/mika/voice/SpeechFailure;)V", "getWhy", "()Lcom/wangzan101/mika/voice/SpeechFailure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements SpeechEvent {
        public static final int $stable = 8;
        private final SpeechFailure why;

        public static /* synthetic */ Failed copy$default(Failed failed, SpeechFailure speechFailure, int i, Object obj) {
            if ((i & 1) != 0) {
                speechFailure = failed.why;
            }
            return failed.copy(speechFailure);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SpeechFailure getWhy() {
            return this.why;
        }

        public final Failed copy(SpeechFailure why) {
            Intrinsics.checkNotNullParameter(why, "why");
            return new Failed(why);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.areEqual(this.why, ((Failed) other).why);
        }

        public int hashCode() {
            return this.why.hashCode();
        }

        public String toString() {
            return "Failed(why=" + this.why + ")";
        }

        public Failed(SpeechFailure why) {
            Intrinsics.checkNotNullParameter(why, "why");
            this.why = why;
        }

        public final SpeechFailure getWhy() {
            return this.why;
        }
    }
}
