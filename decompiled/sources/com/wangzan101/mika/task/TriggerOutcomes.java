package com.wangzan101.mika.task;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Metadata;

/* JADX INFO: compiled from: RunRecovery.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/task/TriggerOutcomes;", "", "interrupted", "", "key", "", HelperHandoff.KEY_REASON, "delivered", "actionFailed", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TriggerOutcomes {
    void actionFailed(String key, String reason);

    void delivered(String key);

    void interrupted(String key, String reason);
}
