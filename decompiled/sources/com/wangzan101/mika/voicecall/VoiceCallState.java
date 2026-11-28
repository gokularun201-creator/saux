package com.wangzan101.mika.voicecall;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCallSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallState;", "", "Connecting", "MicCheck", "Active", "Ended", "Failed", "Lcom/wangzan101/mika/voicecall/VoiceCallState$Active;", "Lcom/wangzan101/mika/voicecall/VoiceCallState$Connecting;", "Lcom/wangzan101/mika/voicecall/VoiceCallState$Ended;", "Lcom/wangzan101/mika/voicecall/VoiceCallState$Failed;", "Lcom/wangzan101/mika/voicecall/VoiceCallState$MicCheck;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoiceCallState {

    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallState$Connecting;", "Lcom/wangzan101/mika/voicecall/VoiceCallState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Connecting implements VoiceCallState {
        public static final int $stable = 0;
        public static final Connecting INSTANCE = new Connecting();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Connecting)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1838834434;
        }

        public String toString() {
            return "Connecting";
        }

        private Connecting() {
        }
    }

    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallState$MicCheck;", "Lcom/wangzan101/mika/voicecall/VoiceCallState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MicCheck implements VoiceCallState {
        public static final int $stable = 0;
        public static final MicCheck INSTANCE = new MicCheck();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MicCheck)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1965090105;
        }

        public String toString() {
            return "MicCheck";
        }

        private MicCheck() {
        }
    }

    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallState$Active;", "Lcom/wangzan101/mika/voicecall/VoiceCallState;", "startedAt", "", "<init>", "(J)V", "getStartedAt", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Active implements VoiceCallState {
        public static final int $stable = 0;
        private final long startedAt;

        public static /* synthetic */ Active copy$default(Active active, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = active.startedAt;
            }
            return active.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getStartedAt() {
            return this.startedAt;
        }

        public final Active copy(long startedAt) {
            return new Active(startedAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Active) && this.startedAt == ((Active) other).startedAt;
        }

        public int hashCode() {
            return Long.hashCode(this.startedAt);
        }

        public String toString() {
            return "Active(startedAt=" + this.startedAt + ")";
        }

        public Active(long j) {
            this.startedAt = j;
        }

        public final long getStartedAt() {
            return this.startedAt;
        }
    }

    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallState$Ended;", "Lcom/wangzan101/mika/voicecall/VoiceCallState;", HelperHandoff.KEY_REASON, "Lcom/wangzan101/mika/voicecall/EndReason;", "idleMinutes", "", "<init>", "(Lcom/wangzan101/mika/voicecall/EndReason;I)V", "getReason", "()Lcom/wangzan101/mika/voicecall/EndReason;", "getIdleMinutes", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Ended implements VoiceCallState {
        public static final int $stable = 0;
        private final int idleMinutes;
        private final EndReason reason;

        public static /* synthetic */ Ended copy$default(Ended ended, EndReason endReason, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                endReason = ended.reason;
            }
            if ((i2 & 2) != 0) {
                i = ended.idleMinutes;
            }
            return ended.copy(endReason, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EndReason getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIdleMinutes() {
            return this.idleMinutes;
        }

        public final Ended copy(EndReason reason, int idleMinutes) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Ended(reason, idleMinutes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ended)) {
                return false;
            }
            Ended ended = (Ended) other;
            return this.reason == ended.reason && this.idleMinutes == ended.idleMinutes;
        }

        public int hashCode() {
            return (this.reason.hashCode() * 31) + Integer.hashCode(this.idleMinutes);
        }

        public String toString() {
            return "Ended(reason=" + this.reason + ", idleMinutes=" + this.idleMinutes + ")";
        }

        public Ended(EndReason reason, int i) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
            this.idleMinutes = i;
        }

        public /* synthetic */ Ended(EndReason endReason, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(endReason, (i2 & 2) != 0 ? 0 : i);
        }

        public final int getIdleMinutes() {
            return this.idleMinutes;
        }

        public final EndReason getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallState$Failed;", "Lcom/wangzan101/mika/voicecall/VoiceCallState;", "error", "Lcom/wangzan101/mika/voicecall/VoiceCallError;", "attempt", "", "<init>", "(Lcom/wangzan101/mika/voicecall/VoiceCallError;I)V", "getError", "()Lcom/wangzan101/mika/voicecall/VoiceCallError;", "getAttempt", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements VoiceCallState {
        public static final int $stable = 0;
        private final int attempt;
        private final VoiceCallError error;

        public static /* synthetic */ Failed copy$default(Failed failed, VoiceCallError voiceCallError, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                voiceCallError = failed.error;
            }
            if ((i2 & 2) != 0) {
                i = failed.attempt;
            }
            return failed.copy(voiceCallError, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VoiceCallError getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAttempt() {
            return this.attempt;
        }

        public final Failed copy(VoiceCallError error, int attempt) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failed(error, attempt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return this.error == failed.error && this.attempt == failed.attempt;
        }

        public int hashCode() {
            return (this.error.hashCode() * 31) + Integer.hashCode(this.attempt);
        }

        public String toString() {
            return "Failed(error=" + this.error + ", attempt=" + this.attempt + ")";
        }

        public Failed(VoiceCallError error, int i) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
            this.attempt = i;
        }

        public final int getAttempt() {
            return this.attempt;
        }

        public final VoiceCallError getError() {
            return this.error;
        }
    }
}
