package com.wangzan101.mika.calls;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockedDialGate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 \u001f2\u00020\u0001:\u0006\u001a\u001b\u001c\u001d\u001e\u001fB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\n2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003J\u000e\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\nR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/calls/LockedDialGate;", "", "nowMs", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "pending", "Lcom/wangzan101/mika/calls/LockedDialGate$Pending;", "arm", "Lcom/wangzan101/mika/calls/LockedDialGate$Ticket;", "number", "", "simId", "task", "Lcom/wangzan101/mika/calls/CallTaskBrief;", "poll", "Lcom/wangzan101/mika/calls/LockedDialGate$Decision;", "ticket", "deviceLocked", "", "eligible", "submissionRejection", "Lcom/wangzan101/mika/calls/LockedDialGate$Rejection;", "stillEligible", "cancel", "Ticket", "Request", "Rejection", "Decision", "Pending", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LockedDialGate {

    @Deprecated
    public static final long WAIT_MS = 45000;
    private final Function0<Long> nowMs;
    private Pending pending;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: LockedDialGate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/calls/LockedDialGate$Rejection;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_PENDING", "EXPIRED", "INELIGIBLE", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Rejection {
        NOT_PENDING,
        EXPIRED,
        INELIGIBLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Rejection> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: LockedDialGate.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/calls/LockedDialGate$Ticket;", "", "id", "", "expiresAtMs", "", "<init>", "(Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getExpiresAtMs", "()J", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Ticket {
        public static final int $stable = 0;
        private final long expiresAtMs;
        private final String id;

        public Ticket(String id, long j) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.expiresAtMs = j;
        }

        public final long getExpiresAtMs() {
            return this.expiresAtMs;
        }

        public final String getId() {
            return this.id;
        }
    }

    public LockedDialGate(Function0<Long> nowMs) {
        Intrinsics.checkNotNullParameter(nowMs, "nowMs");
        this.nowMs = nowMs;
    }

    /* JADX INFO: compiled from: LockedDialGate.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/calls/LockedDialGate$Request;", "", "number", "", "simId", "task", "Lcom/wangzan101/mika/calls/CallTaskBrief;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/calls/CallTaskBrief;)V", "getNumber", "()Ljava/lang/String;", "getSimId", "getTask", "()Lcom/wangzan101/mika/calls/CallTaskBrief;", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Request {
        public static final int $stable = 8;
        private final String number;
        private final String simId;
        private final CallTaskBrief task;

        public Request(String number, String simId, CallTaskBrief task) {
            Intrinsics.checkNotNullParameter(number, "number");
            Intrinsics.checkNotNullParameter(simId, "simId");
            Intrinsics.checkNotNullParameter(task, "task");
            this.number = number;
            this.simId = simId;
            this.task = task;
        }

        public final String getNumber() {
            return this.number;
        }

        public final String getSimId() {
            return this.simId;
        }

        public final CallTaskBrief getTask() {
            return this.task;
        }

        public String toString() {
            return "LockedDialRequest";
        }
    }

    /* JADX INFO: compiled from: LockedDialGate.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/calls/LockedDialGate$Decision;", "", "WaitingForLock", "Claimed", "Rejected", "Lcom/wangzan101/mika/calls/LockedDialGate$Decision$Claimed;", "Lcom/wangzan101/mika/calls/LockedDialGate$Decision$Rejected;", "Lcom/wangzan101/mika/calls/LockedDialGate$Decision$WaitingForLock;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Decision {

        /* JADX INFO: compiled from: LockedDialGate.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/calls/LockedDialGate$Decision$WaitingForLock;", "Lcom/wangzan101/mika/calls/LockedDialGate$Decision;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class WaitingForLock implements Decision {
            public static final int $stable = 0;
            public static final WaitingForLock INSTANCE = new WaitingForLock();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WaitingForLock)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 860615122;
            }

            public String toString() {
                return "WaitingForLock";
            }

            private WaitingForLock() {
            }
        }

        /* JADX INFO: compiled from: LockedDialGate.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/calls/LockedDialGate$Decision$Claimed;", "Lcom/wangzan101/mika/calls/LockedDialGate$Decision;", "request", "Lcom/wangzan101/mika/calls/LockedDialGate$Request;", "<init>", "(Lcom/wangzan101/mika/calls/LockedDialGate$Request;)V", "getRequest", "()Lcom/wangzan101/mika/calls/LockedDialGate$Request;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Claimed implements Decision {
            public static final int $stable = 8;
            private final Request request;

            public static /* synthetic */ Claimed copy$default(Claimed claimed, Request request, int i, Object obj) {
                if ((i & 1) != 0) {
                    request = claimed.request;
                }
                return claimed.copy(request);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Request getRequest() {
                return this.request;
            }

            public final Claimed copy(Request request) {
                Intrinsics.checkNotNullParameter(request, "request");
                return new Claimed(request);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Claimed) && Intrinsics.areEqual(this.request, ((Claimed) other).request);
            }

            public int hashCode() {
                return this.request.hashCode();
            }

            public String toString() {
                return "Claimed(request=" + this.request + ")";
            }

            public Claimed(Request request) {
                Intrinsics.checkNotNullParameter(request, "request");
                this.request = request;
            }

            public final Request getRequest() {
                return this.request;
            }
        }

        /* JADX INFO: compiled from: LockedDialGate.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/calls/LockedDialGate$Decision$Rejected;", "Lcom/wangzan101/mika/calls/LockedDialGate$Decision;", HelperHandoff.KEY_REASON, "Lcom/wangzan101/mika/calls/LockedDialGate$Rejection;", "<init>", "(Lcom/wangzan101/mika/calls/LockedDialGate$Rejection;)V", "getReason", "()Lcom/wangzan101/mika/calls/LockedDialGate$Rejection;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Rejected implements Decision {
            public static final int $stable = 0;
            private final Rejection reason;

            public static /* synthetic */ Rejected copy$default(Rejected rejected, Rejection rejection, int i, Object obj) {
                if ((i & 1) != 0) {
                    rejection = rejected.reason;
                }
                return rejected.copy(rejection);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Rejection getReason() {
                return this.reason;
            }

            public final Rejected copy(Rejection reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Rejected(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Rejected) && this.reason == ((Rejected) other).reason;
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Rejected(reason=" + this.reason + ")";
            }

            public Rejected(Rejection reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final Rejection getReason() {
                return this.reason;
            }
        }
    }

    /* JADX INFO: compiled from: LockedDialGate.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/calls/LockedDialGate$Pending;", "", "ticket", "Lcom/wangzan101/mika/calls/LockedDialGate$Ticket;", "request", "Lcom/wangzan101/mika/calls/LockedDialGate$Request;", "armedAtMs", "", "<init>", "(Lcom/wangzan101/mika/calls/LockedDialGate$Ticket;Lcom/wangzan101/mika/calls/LockedDialGate$Request;J)V", "getTicket", "()Lcom/wangzan101/mika/calls/LockedDialGate$Ticket;", "getRequest", "()Lcom/wangzan101/mika/calls/LockedDialGate$Request;", "getArmedAtMs", "()J", "withinWindow", "", MainScreenWatch.KEY_NOW, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Pending {
        private final long armedAtMs;
        private final Request request;
        private final Ticket ticket;

        public Pending(Ticket ticket, Request request, long j) {
            Intrinsics.checkNotNullParameter(ticket, "ticket");
            Intrinsics.checkNotNullParameter(request, "request");
            this.ticket = ticket;
            this.request = request;
            this.armedAtMs = j;
        }

        public final long getArmedAtMs() {
            return this.armedAtMs;
        }

        public final Request getRequest() {
            return this.request;
        }

        public final Ticket getTicket() {
            return this.ticket;
        }

        public final boolean withinWindow(long now) {
            return now >= this.armedAtMs && now < this.ticket.getExpiresAtMs();
        }
    }

    public final synchronized Ticket arm(String number, String simId, CallTaskBrief task) {
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(simId, "simId");
        Intrinsics.checkNotNullParameter(task, "task");
        long jLongValue = this.nowMs.invoke().longValue();
        Pending pending = this.pending;
        if (pending != null && pending.withinWindow(jLongValue)) {
            return null;
        }
        this.pending = null;
        if (jLongValue >= 0 && jLongValue <= 9223372036854730807L) {
            String strOutgoingNumber = CallPolicy.INSTANCE.outgoingNumber(number);
            if (strOutgoingNumber == null) {
                return null;
            }
            if (!CallPolicy.INSTANCE.isRememberedSimId(simId)) {
                return null;
            }
            try {
                CallTaskBrief callTaskBriefValidatedSnapshot = task.validatedSnapshot();
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Ticket ticket = new Ticket(string, 45000 + jLongValue);
                this.pending = new Pending(ticket, new Request(strOutgoingNumber, simId, callTaskBriefValidatedSnapshot), jLongValue);
                return ticket;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        return null;
    }

    public final synchronized Decision poll(Ticket ticket, boolean deviceLocked, boolean eligible) {
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Pending pending = this.pending;
        if (pending != null) {
            if (pending.getTicket() != ticket) {
                pending = null;
            }
            if (pending != null) {
                if (!pending.withinWindow(this.nowMs.invoke().longValue())) {
                    this.pending = null;
                    return new Decision.Rejected(Rejection.EXPIRED);
                }
                if (!eligible) {
                    this.pending = null;
                    return new Decision.Rejected(Rejection.INELIGIBLE);
                }
                if (!deviceLocked) {
                    return Decision.WaitingForLock.INSTANCE;
                }
                this.pending = null;
                return new Decision.Claimed(pending.getRequest());
            }
        }
        return new Decision.Rejected(Rejection.NOT_PENDING);
    }

    public final Rejection submissionRejection(Ticket ticket, Function0<Boolean> stillEligible) {
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(stillEligible, "stillEligible");
        if (this.nowMs.invoke().longValue() >= ticket.getExpiresAtMs()) {
            return Rejection.EXPIRED;
        }
        if (!stillEligible.invoke().booleanValue()) {
            return Rejection.INELIGIBLE;
        }
        Rejection rejection = Rejection.EXPIRED;
        if (this.nowMs.invoke().longValue() >= ticket.getExpiresAtMs()) {
            return rejection;
        }
        return null;
    }

    public final synchronized boolean cancel(Ticket ticket) {
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Pending pending = this.pending;
        if ((pending != null ? pending.getTicket() : null) != ticket) {
            return false;
        }
        this.pending = null;
        return true;
    }

    /* JADX INFO: compiled from: LockedDialGate.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/calls/LockedDialGate$Companion;", "", "<init>", "()V", "WAIT_MS", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
