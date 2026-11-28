package com.wangzan101.mika.ui.viewer;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: ViewerFind.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020$J\u000e\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020\rJ\u0006\u0010(\u001a\u00020$J\u0006\u0010)\u001a\u00020$J\u0016\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0005R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R+\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R+\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\f\u001a\u0004\b \u0010\b\"\u0004\b!\u0010\n¨\u0006,"}, d2 = {"Lcom/wangzan101/mika/ui/viewer/FindState;", "", "<init>", "()V", "<set-?>", "", "active", "getActive", "()Z", "setActive", "(Z)V", "active$delegate", "Landroidx/compose/runtime/MutableState;", "", SearchIntents.EXTRA_QUERY, "getQuery", "()Ljava/lang/String;", "setQuery", "(Ljava/lang/String;)V", "query$delegate", "", "count", "getCount", "()I", "setCount", "(I)V", "count$delegate", "index", "getIndex", "setIndex", "index$delegate", "more", "getMore", "setMore", "more$delegate", AbstractCircuitBreaker.PROPERTY_NAME, "", AppAfterTask.CLOSE, "updateQuery", "value", HelperHandoff.KEY_NEXT, "prev", "report", "hits", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FindState {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: active$delegate, reason: from kotlin metadata */
    private final MutableState active = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: query$delegate, reason: from kotlin metadata */
    private final MutableState query = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: count$delegate, reason: from kotlin metadata */
    private final MutableState count = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);

    /* JADX INFO: renamed from: index$delegate, reason: from kotlin metadata */
    private final MutableState index = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);

    /* JADX INFO: renamed from: more$delegate, reason: from kotlin metadata */
    private final MutableState more = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    private final void setActive(boolean z) {
        this.active.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getActive() {
        return ((Boolean) this.active.getValue()).booleanValue();
    }

    private final void setQuery(String str) {
        this.query.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getQuery() {
        return (String) this.query.getValue();
    }

    private final void setCount(int i) {
        this.count.setValue(Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int getCount() {
        return ((Number) this.count.getValue()).intValue();
    }

    private final void setIndex(int i) {
        this.index.setValue(Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int getIndex() {
        return ((Number) this.index.getValue()).intValue();
    }

    private final void setMore(boolean z) {
        this.more.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getMore() {
        return ((Boolean) this.more.getValue()).booleanValue();
    }

    public final void open() {
        setActive(true);
    }

    public final void close() {
        setActive(false);
        setQuery("");
        setCount(0);
        setIndex(0);
        setMore(false);
    }

    public final void updateQuery(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(value, getQuery())) {
            return;
        }
        setQuery(value);
        setIndex(0);
    }

    public final void next() {
        if (getCount() > 0) {
            setIndex((getIndex() + 1) % getCount());
        }
    }

    public final void prev() {
        if (getCount() > 0) {
            setIndex(((getIndex() + getCount()) - 1) % getCount());
        }
    }

    public final void report(int hits, boolean more) {
        setCount(hits);
        setMore(more);
        if (getIndex() >= getCount()) {
            setIndex(0);
        }
    }
}
