package com.wangzan101.mika.browser;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PageLoans.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u0002,-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006J\u0006\u0010\u0018\u001a\u00020\u0013J-\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u001cJ\"\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000!J\u000e\u0010\"\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0006J\u001b\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00028\u00002\u0006\u0010%\u001a\u00028\u0000¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00028\u0000¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00028\u0000¢\u0006\u0002\u0010*J\b\u0010+\u001a\u00020\u0013H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006."}, d2 = {"Lcom/wangzan101/mika/browser/PageLoans;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "offered", "", "loan", "Lcom/wangzan101/mika/browser/PageLoans$Loan;", "_lentTo", "Lkotlinx/coroutines/flow/MutableStateFlow;", "lentTo", "Lkotlinx/coroutines/flow/StateFlow;", "getLentTo", "()Lkotlinx/coroutines/flow/StateFlow;", "current", "getCurrent", "()Lcom/wangzan101/mika/browser/PageLoans$Loan;", "offer", "", TerminalActivity.EXTRA_CONVERSATION, "offeredTo", "getOfferedTo", "()Ljava/lang/String;", "withdraw", "claim", "runKey", "tab", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/wangzan101/mika/browser/PageLoans$Loan;", "bind", "", "l", "borrower", "Lcom/wangzan101/mika/browser/PageLoans$Borrower;", "end", "swapped", "prev", HelperHandoff.KEY_NEXT, "(Ljava/lang/Object;Ljava/lang/Object;)V", "closing", "(Ljava/lang/Object;)Z", "touched", "(Ljava/lang/Object;)V", "clear", "Borrower", "Loan", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageLoans<T> {
    public static final int $stable = 8;
    private final MutableStateFlow<String> _lentTo;
    private final StateFlow<String> lentTo;
    private Loan<T> loan;
    private String offered;

    /* JADX INFO: compiled from: PageLoans.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00028\u0001H&¢\u0006\u0002\u0010\tJ\u001d\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00028\u00012\u0006\u0010\f\u001a\u00028\u0001H&¢\u0006\u0002\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u0006J\b\u0010\u000f\u001a\u00020\bH&¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/browser/PageLoans$Borrower;", ExifInterface.GPS_DIRECTION_TRUE, "", "take", "", "tab", "(Ljava/lang/Object;)Z", "giveBack", "", "(Ljava/lang/Object;)V", "swap", "prev", HelperHandoff.KEY_NEXT, "(Ljava/lang/Object;Ljava/lang/Object;)V", "adopt", "touched", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Borrower<T> {
        boolean adopt(T tab);

        void giveBack(T tab);

        void swap(T prev, T next);

        boolean take(T tab);

        void touched();
    }

    public PageLoans() {
        MutableStateFlow<String> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._lentTo = MutableStateFlow;
        this.lentTo = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX INFO: compiled from: PageLoans.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\u00020\u0002B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR&\u0010\u0006\u001a\u00028\u00012\u0006\u0010\f\u001a\u00028\u0001@@X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0012@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0019X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/browser/PageLoans$Loan;", ExifInterface.GPS_DIRECTION_TRUE, "", TerminalActivity.EXTRA_CONVERSATION, "", "runKey", "tab", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getConversationId", "()Ljava/lang/String;", "getRunKey", "value", "getTab", "()Ljava/lang/Object;", "setTab$app_release", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "", "touches", "getTouches", "()I", "setTouches$app_release", "(I)V", "borrower", "Lcom/wangzan101/mika/browser/PageLoans$Borrower;", "getBorrower$app_release", "()Lcom/wangzan101/mika/browser/PageLoans$Borrower;", "setBorrower$app_release", "(Lcom/wangzan101/mika/browser/PageLoans$Borrower;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Loan<T> {
        public static final int $stable = 8;
        private Borrower<T> borrower;
        private final String conversationId;
        private final String runKey;
        private T tab;
        private int touches;

        public Loan(String conversationId, String runKey, T tab) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(runKey, "runKey");
            Intrinsics.checkNotNullParameter(tab, "tab");
            this.conversationId = conversationId;
            this.runKey = runKey;
            this.tab = tab;
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final String getRunKey() {
            return this.runKey;
        }

        public final T getTab() {
            return this.tab;
        }

        public final void setTab$app_release(T t) {
            Intrinsics.checkNotNullParameter(t, "<set-?>");
            this.tab = t;
        }

        public final int getTouches() {
            return this.touches;
        }

        public final void setTouches$app_release(int i) {
            this.touches = i;
        }

        public final Borrower<T> getBorrower$app_release() {
            return this.borrower;
        }

        public final void setBorrower$app_release(Borrower<T> borrower) {
            this.borrower = borrower;
        }
    }

    public final StateFlow<String> getLentTo() {
        return this.lentTo;
    }

    public final Loan<T> getCurrent() {
        return this.loan;
    }

    public final void offer(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.offered = conversationId;
    }

    /* JADX INFO: renamed from: getOfferedTo, reason: from getter */
    public final String getOffered() {
        return this.offered;
    }

    public final void withdraw() {
        this.offered = null;
    }

    public final Loan<T> claim(String conversationId, String runKey, T tab) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(runKey, "runKey");
        if (!Intrinsics.areEqual(this.offered, conversationId) || tab == null || this.loan != null) {
            return null;
        }
        this.offered = null;
        Loan<T> loan = new Loan<>(conversationId, runKey, tab);
        this.loan = loan;
        this._lentTo.setValue(conversationId);
        return loan;
    }

    public final boolean bind(Loan<T> l, Borrower<T> borrower) {
        Intrinsics.checkNotNullParameter(l, "l");
        Intrinsics.checkNotNullParameter(borrower, "borrower");
        if (this.loan != l) {
            return false;
        }
        if (!borrower.take(l.getTab())) {
            clear();
            return false;
        }
        l.setBorrower$app_release(borrower);
        return true;
    }

    public final void end(String runKey) {
        Intrinsics.checkNotNullParameter(runKey, "runKey");
        Loan<T> loan = this.loan;
        if (loan != null) {
            if (!Intrinsics.areEqual(loan.getRunKey(), runKey)) {
                loan = null;
            }
            if (loan == null) {
                return;
            }
            clear();
            Borrower<T> borrower$app_release = loan.getBorrower$app_release();
            if (borrower$app_release != null) {
                borrower$app_release.giveBack(loan.getTab());
            }
        }
    }

    public final void swapped(T prev, T next) {
        Intrinsics.checkNotNullParameter(prev, "prev");
        Intrinsics.checkNotNullParameter(next, "next");
        Loan<T> loan = this.loan;
        if (loan != null) {
            if (!Intrinsics.areEqual(loan.getTab(), prev)) {
                loan = null;
            }
            if (loan == null) {
                return;
            }
            loan.setTab$app_release(next);
            Borrower<T> borrower$app_release = loan.getBorrower$app_release();
            if (borrower$app_release != null) {
                borrower$app_release.swap(prev, next);
            }
        }
    }

    public final boolean closing(T tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.offered = null;
        Loan<T> loan = this.loan;
        if (loan != null) {
            Loan<T> loan2 = Intrinsics.areEqual(loan.getTab(), tab) ? loan : null;
            if (loan2 != null) {
                clear();
                Borrower<T> borrower$app_release = loan2.getBorrower$app_release();
                if (borrower$app_release == null) {
                    return false;
                }
                if (borrower$app_release.adopt(tab)) {
                    return true;
                }
                borrower$app_release.giveBack(tab);
            }
        }
        return false;
    }

    public final void touched(T tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Loan<T> loan = this.loan;
        if (loan != null) {
            if (!Intrinsics.areEqual(loan.getTab(), tab)) {
                loan = null;
            }
            if (loan == null) {
                return;
            }
            loan.setTouches$app_release(loan.getTouches() + 1);
            Borrower<T> borrower$app_release = loan.getBorrower$app_release();
            if (borrower$app_release != null) {
                borrower$app_release.touched();
            }
        }
    }

    private final void clear() {
        this.loan = null;
        this._lentTo.setValue(null);
    }
}
