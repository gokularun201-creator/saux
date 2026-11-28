package com.wangzan101.mika.task;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskCenterState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/task/SteerJoin;", "", "<init>", "()V", "cut", "", "done", "interrupted", "", "text", "finished", "joined", "", "Lcom/wangzan101/mika/task/SteerNote;", "notes", "id", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SteerJoin {
    public static final int $stable = 8;
    private volatile String cut;
    private volatile String done;

    public final void interrupted(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.cut = text;
    }

    public final void finished(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.done = text;
    }

    public final List<SteerNote> joined(List<SteerNote> notes, String id) {
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(id, "id");
        String str = this.cut;
        this.cut = null;
        String str2 = this.done;
        this.done = null;
        List<SteerNote> list = notes;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (SteerNote steerNoteCopy$default : list) {
            if (Intrinsics.areEqual(steerNoteCopy$default.getId(), id)) {
                steerNoteCopy$default = SteerNote.copy$default(steerNoteCopy$default, null, null, SteerState.Joined, str == null ? steerNoteCopy$default.getInterrupted() : str, str2 == null ? steerNoteCopy$default.getFinished() : str2, false, 35, null);
            }
            arrayList.add(steerNoteCopy$default);
        }
        return arrayList;
    }
}
