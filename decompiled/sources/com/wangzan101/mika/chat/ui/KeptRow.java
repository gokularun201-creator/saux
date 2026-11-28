package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.cap.web.KeptPage;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeptPageRow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00042\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/chat/ui/KeptRow;", "", "Live", "Closed", "Companion", "Lcom/wangzan101/mika/chat/ui/KeptRow$Closed;", "Lcom/wangzan101/mika/chat/ui/KeptRow$Live;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface KeptRow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: KeptPageRow.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/chat/ui/KeptRow$Live;", "Lcom/wangzan101/mika/chat/ui/KeptRow;", "page", "Lcom/wangzan101/mika/cap/web/KeptPage;", "<init>", "(Lcom/wangzan101/mika/cap/web/KeptPage;)V", "getPage", "()Lcom/wangzan101/mika/cap/web/KeptPage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Live implements KeptRow {
        public static final int $stable = 0;
        private final KeptPage page;

        public static /* synthetic */ Live copy$default(Live live, KeptPage keptPage, int i, Object obj) {
            if ((i & 1) != 0) {
                keptPage = live.page;
            }
            return live.copy(keptPage);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final KeptPage getPage() {
            return this.page;
        }

        public final Live copy(KeptPage page) {
            Intrinsics.checkNotNullParameter(page, "page");
            return new Live(page);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Live) && Intrinsics.areEqual(this.page, ((Live) other).page);
        }

        public int hashCode() {
            return this.page.hashCode();
        }

        public String toString() {
            return "Live(page=" + this.page + ")";
        }

        public Live(KeptPage page) {
            Intrinsics.checkNotNullParameter(page, "page");
            this.page = page;
        }

        public final KeptPage getPage() {
            return this.page;
        }
    }

    /* JADX INFO: compiled from: KeptPageRow.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/chat/ui/KeptRow$Closed;", "Lcom/wangzan101/mika/chat/ui/KeptRow;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Closed implements KeptRow {
        public static final int $stable = 0;
        private final String reason;

        public static /* synthetic */ Closed copy$default(Closed closed, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = closed.reason;
            }
            return closed.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Closed copy(String reason) {
            return new Closed(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Closed) && Intrinsics.areEqual(this.reason, ((Closed) other).reason);
        }

        public int hashCode() {
            String str = this.reason;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "Closed(reason=" + this.reason + ")";
        }

        public Closed(String str) {
            this.reason = str;
        }

        public final String getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: KeptPageRow.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/chat/ui/KeptRow$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/chat/ui/KeptRow;", "ex", "Lcom/wangzan101/mika/chat/ui/Exchange;", "live", "Lcom/wangzan101/mika/cap/web/KeptPage;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KeptRow of(Exchange ex, KeptPage live) {
            Intrinsics.checkNotNullParameter(ex, "ex");
            if (live != null && ex.getRunId() != null && Intrinsics.areEqual(live.getRunId(), ex.getRunId())) {
                return new Live(live);
            }
            if (ex.getKeptPage() != null) {
                return new Closed(ex.getKeptPageClosed());
            }
            return null;
        }
    }
}
