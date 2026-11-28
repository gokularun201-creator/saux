package com.wangzan101.mika.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.cap.web.KeptPageClose;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: KeptPageSlot.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u0000 /*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001/BO\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\"\u001a\u0004\u0018\u00010 ¢\u0006\u0002\u0010#J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\fJ\u0016\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\fJ\u0006\u0010)\u001a\u00020%J\r\u0010*\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010+J\r\u0010\u001c\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010,J \u0010-\u001a\u0012\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u001a2\b\u0010.\u001a\u0004\u0018\u00010 R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/wangzan101/mika/cap/web/KeptPageSlot;", "H", "", "clock", "Lkotlin/Function0;", "", "release", "Lkotlin/Function1;", "", "onClosed", "Lkotlin/Function2;", "Lcom/wangzan101/mika/cap/web/KeptPage;", "Lcom/wangzan101/mika/core/cap/web/KeptPageClose;", "ttlMs", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;J)V", "_page", "Lkotlinx/coroutines/flow/MutableStateFlow;", "page", "Lkotlinx/coroutines/flow/StateFlow;", "getPage", "()Lkotlinx/coroutines/flow/StateFlow;", "held", "Ljava/lang/Object;", "counter", "lastClosed", "Lkotlin/Pair;", "keep", "handle", "origin", "Lcom/wangzan101/mika/cap/web/KeptOrigin;", "host", "", ImagesContract.URL, TerminalActivity.EXTRA_TITLE, "(Ljava/lang/Object;Lcom/wangzan101/mika/cap/web/KeptOrigin;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/wangzan101/mika/cap/web/KeptPage;", AppAfterTask.CLOSE, "", HelperHandoff.KEY_REASON, "closeIf", "id", "expireIfDue", "remainingMs", "()Ljava/lang/Long;", "()Ljava/lang/Object;", "recordFor", "runId", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KeptPageSlot<H> {
    public static final long HOUR_MS = 3600000;
    private final MutableStateFlow<KeptPage> _page;
    private final Function0<Long> clock;
    private long counter;
    private H held;
    private Pair<KeptPage, ? extends KeptPageClose> lastClosed;
    private final Function2<KeptPage, KeptPageClose, Unit> onClosed;
    private final StateFlow<KeptPage> page;
    private final Function1<H, Unit> release;
    private final long ttlMs;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public KeptPageSlot(Function0<Long> clock, Function1<? super H, Unit> release, Function2<? super KeptPage, ? super KeptPageClose, Unit> onClosed, long j) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(release, "release");
        Intrinsics.checkNotNullParameter(onClosed, "onClosed");
        this.clock = clock;
        this.release = release;
        this.onClosed = onClosed;
        this.ttlMs = j;
        MutableStateFlow<KeptPage> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._page = MutableStateFlow;
        this.page = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ KeptPageSlot(Function0 function0, Function1 function1, Function2 function2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function1, (i & 4) != 0 ? new Function2() { // from class: com.wangzan101.mika.cap.web.KeptPageSlot$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KeptPageSlot._init_$lambda$0((KeptPage) obj, (KeptPageClose) obj2);
            }
        } : function2, (i & 8) != 0 ? 7200000L : j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(KeptPage keptPage, KeptPageClose keptPageClose) {
        Intrinsics.checkNotNullParameter(keptPage, "<unused var>");
        Intrinsics.checkNotNullParameter(keptPageClose, "<unused var>");
        return Unit.INSTANCE;
    }

    public final StateFlow<KeptPage> getPage() {
        return this.page;
    }

    public final KeptPage keep(H handle, KeptOrigin origin, String host, String url, String title) {
        KeptPage keptPage;
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(host, "host");
        close(KeptPageClose.Replaced);
        long jLongValue = this.clock.invoke().longValue();
        synchronized (this) {
            this.held = handle;
            long j = this.counter + 1;
            this.counter = j;
            keptPage = new KeptPage(j, origin.getConversationId(), origin.getRunId(), origin.getGoal(), host, url, title, jLongValue, jLongValue + this.ttlMs);
            this._page.setValue(keptPage);
        }
        return keptPage;
    }

    public final boolean close(KeptPageClose reason) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(reason, "reason");
        synchronized (this) {
            KeptPage value = this._page.getValue();
            if (value == null) {
                return false;
            }
            H h = this.held;
            this.held = null;
            this._page.setValue(null);
            this.lastClosed = TuplesKt.to(value, reason);
            Pair pair = TuplesKt.to(value, h);
            KeptPage keptPage = (KeptPage) pair.component1();
            Object objComponent2 = pair.component2();
            if (objComponent2 != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    KeptPageSlot<H> keptPageSlot = this;
                    this.release.invoke((H) objComponent2);
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Result.m9748boximpl(objM9749constructorimpl);
            }
            this.onClosed.invoke(keptPage, reason);
            return true;
        }
    }

    public final boolean closeIf(long id, KeptPageClose reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        KeptPage value = this._page.getValue();
        if (value == null || value.getId() != id) {
            return false;
        }
        return close(reason);
    }

    public final boolean expireIfDue() {
        KeptPage value = this._page.getValue();
        if (value != null && this.clock.invoke().longValue() >= value.getClosesAt()) {
            return closeIf(value.getId(), KeptPageClose.Expired);
        }
        return false;
    }

    public final Long remainingMs() {
        KeptPage value = this._page.getValue();
        if (value != null) {
            return Long.valueOf(RangesKt.coerceAtLeast(value.getClosesAt() - this.clock.invoke().longValue(), 0L));
        }
        return null;
    }

    public final synchronized H handle() {
        return this.held;
    }

    public final synchronized Pair<String, String> recordFor(String runId) {
        Pair<String, String> pair = null;
        if (runId == null) {
            return null;
        }
        KeptPage value = this._page.getValue();
        if (value != null) {
            if (!Intrinsics.areEqual(value.getRunId(), runId)) {
                value = null;
            }
            if (value != null) {
                return TuplesKt.to(value.getHost(), null);
            }
        }
        Pair<KeptPage, ? extends KeptPageClose> pair2 = this.lastClosed;
        if (pair2 != null) {
            if (!Intrinsics.areEqual(pair2.getFirst().getRunId(), runId)) {
                pair2 = null;
            }
            if (pair2 != null) {
                pair = TuplesKt.to(pair2.component1().getHost(), pair2.component2().getWire());
            }
        }
        return pair;
    }
}
