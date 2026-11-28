package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListenerGrant.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/proactive/GrantResult;", "", "Granted", "HelperUnavailable", "Refused", "TimedOut", "Lcom/wangzan101/mika/core/proactive/GrantResult$Granted;", "Lcom/wangzan101/mika/core/proactive/GrantResult$HelperUnavailable;", "Lcom/wangzan101/mika/core/proactive/GrantResult$Refused;", "Lcom/wangzan101/mika/core/proactive/GrantResult$TimedOut;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface GrantResult {

    /* JADX INFO: compiled from: ListenerGrant.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/proactive/GrantResult$Granted;", "Lcom/wangzan101/mika/core/proactive/GrantResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Granted implements GrantResult {
        public static final Granted INSTANCE = new Granted();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Granted)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1803615579;
        }

        public String toString() {
            return "Granted";
        }

        private Granted() {
        }
    }

    /* JADX INFO: compiled from: ListenerGrant.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/proactive/GrantResult$HelperUnavailable;", "Lcom/wangzan101/mika/core/proactive/GrantResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class HelperUnavailable implements GrantResult {
        public static final HelperUnavailable INSTANCE = new HelperUnavailable();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HelperUnavailable)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -71817428;
        }

        public String toString() {
            return "HelperUnavailable";
        }

        private HelperUnavailable() {
        }
    }

    /* JADX INFO: compiled from: ListenerGrant.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/proactive/GrantResult$Refused;", "Lcom/wangzan101/mika/core/proactive/GrantResult;", "output", "", "<init>", "(Ljava/lang/String;)V", "getOutput", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Refused implements GrantResult {
        private final String output;

        public static /* synthetic */ Refused copy$default(Refused refused, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = refused.output;
            }
            return refused.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOutput() {
            return this.output;
        }

        public final Refused copy(String output) {
            Intrinsics.checkNotNullParameter(output, "output");
            return new Refused(output);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Refused) && Intrinsics.areEqual(this.output, ((Refused) other).output);
        }

        public int hashCode() {
            return this.output.hashCode();
        }

        public String toString() {
            return "Refused(output=" + this.output + ")";
        }

        public Refused(String output) {
            Intrinsics.checkNotNullParameter(output, "output");
            this.output = output;
        }

        public final String getOutput() {
            return this.output;
        }
    }

    /* JADX INFO: compiled from: ListenerGrant.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/proactive/GrantResult$TimedOut;", "Lcom/wangzan101/mika/core/proactive/GrantResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TimedOut implements GrantResult {
        public static final TimedOut INSTANCE = new TimedOut();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimedOut)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2041332205;
        }

        public String toString() {
            return "TimedOut";
        }

        private TimedOut() {
        }
    }
}
