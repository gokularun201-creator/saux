package com.wangzan101.mika.core.general;

import com.wangzan101.mika.core.learn.memory.TaskMemory;
import com.wangzan101.mika.core.learn.memory.TaskMemoryStore;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskMemoryTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002\u001a\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"TASK_SEARCH_LIMIT", "", "TASK_TIME", "Ljava/time/format/DateTimeFormatter;", "taskTime", "", "ms", "", "zone", "Ljava/time/ZoneId;", "task", "Lcom/wangzan101/mika/core/learn/memory/TaskMemory;", "id", "store", "Lcom/wangzan101/mika/core/learn/memory/TaskMemoryStore;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskMemoryToolsKt {
    private static final int TASK_SEARCH_LIMIT = 10;
    private static final DateTimeFormatter TASK_TIME;

    static {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm", Locale.ENGLISH);
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterOfPattern, "ofPattern(...)");
        TASK_TIME = dateTimeFormatterOfPattern;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String taskTime(long j, ZoneId zoneId) {
        String str = TASK_TIME.format(Instant.ofEpochMilli(j).atZone(zoneId));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TaskMemory task(String str, TaskMemoryStore taskMemoryStore) {
        Object next;
        Iterator<T> it = taskMemoryStore.getItems().getValue().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((TaskMemory) next).getId(), str)) {
                return (TaskMemory) next;
            }
        }
        next = null;
        return (TaskMemory) next;
    }
}
