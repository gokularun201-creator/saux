package com.wangzan101.mika.task;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TaskRecovery.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H&J\u001e\u0010\u0005\u001a\u00020\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H&J\b\u0010\b\u001a\u00020\u0006H&¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/task/MarkerStore;", "", "load", "", "", "save", "", "values", "clear", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MarkerStore {
    void clear();

    Map<String, String> load();

    void save(Map<String, String> values);
}
