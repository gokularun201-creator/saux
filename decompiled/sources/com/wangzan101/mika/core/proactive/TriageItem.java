package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeTriage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriageItem;", "", "record", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "history", "", "Lcom/wangzan101/mika/core/proactive/NoticeLine;", "<init>", "(Lcom/wangzan101/mika/core/proactive/NoticeRecord;Ljava/util/List;)V", "getRecord", "()Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "getHistory", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TriageItem {
    private final List<NoticeLine> history;
    private final NoticeRecord record;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TriageItem copy$default(TriageItem triageItem, NoticeRecord noticeRecord, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            noticeRecord = triageItem.record;
        }
        if ((i & 2) != 0) {
            list = triageItem.history;
        }
        return triageItem.copy(noticeRecord, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NoticeRecord getRecord() {
        return this.record;
    }

    public final List<NoticeLine> component2() {
        return this.history;
    }

    public final TriageItem copy(NoticeRecord record, List<NoticeLine> history) {
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(history, "history");
        return new TriageItem(record, history);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriageItem)) {
            return false;
        }
        TriageItem triageItem = (TriageItem) other;
        return Intrinsics.areEqual(this.record, triageItem.record) && Intrinsics.areEqual(this.history, triageItem.history);
    }

    public int hashCode() {
        return (this.record.hashCode() * 31) + this.history.hashCode();
    }

    public String toString() {
        return "TriageItem(record=" + this.record + ", history=" + this.history + ")";
    }

    public TriageItem(NoticeRecord record, List<NoticeLine> history) {
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(history, "history");
        this.record = record;
        this.history = history;
    }

    public /* synthetic */ TriageItem(NoticeRecord noticeRecord, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(noticeRecord, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<NoticeLine> getHistory() {
        return this.history;
    }

    public final NoticeRecord getRecord() {
        return this.record;
    }
}
