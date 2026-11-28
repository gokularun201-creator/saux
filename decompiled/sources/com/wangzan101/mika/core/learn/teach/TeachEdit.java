package com.wangzan101.mika.core.learn.teach;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Teach.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachEdit;", "", "Ok", "Secret", "Missing", "Lcom/wangzan101/mika/core/learn/teach/TeachEdit$Missing;", "Lcom/wangzan101/mika/core/learn/teach/TeachEdit$Ok;", "Lcom/wangzan101/mika/core/learn/teach/TeachEdit$Secret;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TeachEdit {

    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachEdit$Ok;", "Lcom/wangzan101/mika/core/learn/teach/TeachEdit;", "session", "Lcom/wangzan101/mika/core/learn/teach/TeachSession;", "<init>", "(Lcom/wangzan101/mika/core/learn/teach/TeachSession;)V", "getSession", "()Lcom/wangzan101/mika/core/learn/teach/TeachSession;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Ok implements TeachEdit {
        private final TeachSession session;

        public static /* synthetic */ Ok copy$default(Ok ok, TeachSession teachSession, int i, Object obj) {
            if ((i & 1) != 0) {
                teachSession = ok.session;
            }
            return ok.copy(teachSession);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TeachSession getSession() {
            return this.session;
        }

        public final Ok copy(TeachSession session) {
            Intrinsics.checkNotNullParameter(session, "session");
            return new Ok(session);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ok) && Intrinsics.areEqual(this.session, ((Ok) other).session);
        }

        public int hashCode() {
            return this.session.hashCode();
        }

        public String toString() {
            return "Ok(session=" + this.session + ")";
        }

        public Ok(TeachSession session) {
            Intrinsics.checkNotNullParameter(session, "session");
            this.session = session;
        }

        public final TeachSession getSession() {
            return this.session;
        }
    }

    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachEdit$Secret;", "Lcom/wangzan101/mika/core/learn/teach/TeachEdit;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Secret implements TeachEdit {
        public static final Secret INSTANCE = new Secret();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Secret)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1089522584;
        }

        public String toString() {
            return "Secret";
        }

        private Secret() {
        }
    }

    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachEdit$Missing;", "Lcom/wangzan101/mika/core/learn/teach/TeachEdit;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Missing implements TeachEdit {
        public static final Missing INSTANCE = new Missing();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Missing)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -316190034;
        }

        public String toString() {
            return "Missing";
        }

        private Missing() {
        }
    }
}
