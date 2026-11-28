package com.wangzan101.mika.record;

import kotlin.Metadata;

/* JADX INFO: compiled from: OtlpSender.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/record/OtlpReceipt;", "", "Accepted", "AcceptedWithWarning", "Rejected", "HttpError", "Lcom/wangzan101/mika/record/OtlpReceipt$Accepted;", "Lcom/wangzan101/mika/record/OtlpReceipt$AcceptedWithWarning;", "Lcom/wangzan101/mika/record/OtlpReceipt$HttpError;", "Lcom/wangzan101/mika/record/OtlpReceipt$Rejected;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface OtlpReceipt {

    /* JADX INFO: compiled from: OtlpSender.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/record/OtlpReceipt$Accepted;", "Lcom/wangzan101/mika/record/OtlpReceipt;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Accepted implements OtlpReceipt {
        public static final int $stable = 0;
        public static final Accepted INSTANCE = new Accepted();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Accepted)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -146143366;
        }

        public String toString() {
            return "Accepted";
        }

        private Accepted() {
        }
    }

    /* JADX INFO: compiled from: OtlpSender.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/record/OtlpReceipt$AcceptedWithWarning;", "Lcom/wangzan101/mika/record/OtlpReceipt;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AcceptedWithWarning implements OtlpReceipt {
        public static final int $stable = 0;
        public static final AcceptedWithWarning INSTANCE = new AcceptedWithWarning();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AcceptedWithWarning)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -784901092;
        }

        public String toString() {
            return "AcceptedWithWarning";
        }

        private AcceptedWithWarning() {
        }
    }

    /* JADX INFO: compiled from: OtlpSender.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/record/OtlpReceipt$Rejected;", "Lcom/wangzan101/mika/record/OtlpReceipt;", "spans", "", "<init>", "(J)V", "getSpans", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rejected implements OtlpReceipt {
        public static final int $stable = 0;
        private final long spans;

        public static /* synthetic */ Rejected copy$default(Rejected rejected, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = rejected.spans;
            }
            return rejected.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getSpans() {
            return this.spans;
        }

        public final Rejected copy(long spans) {
            return new Rejected(spans);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Rejected) && this.spans == ((Rejected) other).spans;
        }

        public int hashCode() {
            return Long.hashCode(this.spans);
        }

        public String toString() {
            return "Rejected(spans=" + this.spans + ")";
        }

        public Rejected(long j) {
            this.spans = j;
        }

        public final long getSpans() {
            return this.spans;
        }
    }

    /* JADX INFO: compiled from: OtlpSender.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/record/OtlpReceipt$HttpError;", "Lcom/wangzan101/mika/record/OtlpReceipt;", "code", "", "<init>", "(I)V", "getCode", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class HttpError implements OtlpReceipt {
        public static final int $stable = 0;
        private final int code;

        public static /* synthetic */ HttpError copy$default(HttpError httpError, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = httpError.code;
            }
            return httpError.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        public final HttpError copy(int code) {
            return new HttpError(code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HttpError) && this.code == ((HttpError) other).code;
        }

        public int hashCode() {
            return Integer.hashCode(this.code);
        }

        public String toString() {
            return "HttpError(code=" + this.code + ")";
        }

        public HttpError(int i) {
            this.code = i;
        }

        public final int getCode() {
            return this.code;
        }
    }
}
