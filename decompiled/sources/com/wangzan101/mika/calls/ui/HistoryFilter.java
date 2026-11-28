package com.wangzan101.mika.calls.ui;

import com.wangzan101.mika.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.commons.codec.language.bm.Rule;

/* JADX INFO: compiled from: CallHistorySection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/calls/ui/HistoryFilter;", "", "label", "", "<init>", "(Ljava/lang/String;II)V", "getLabel", "()I", Rule.ALL, "OPEN", "DONE", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
enum HistoryFilter {
    ALL(R.string.calls_history_all),
    OPEN(R.string.calls_history_open),
    DONE(R.string.calls_history_done);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int label;

    public static EnumEntries<HistoryFilter> getEntries() {
        return $ENTRIES;
    }

    HistoryFilter(int i) {
        this.label = i;
    }

    public final int getLabel() {
        return this.label;
    }
}
