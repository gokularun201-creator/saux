package com.wangzan101.mika.task;

import com.wangzan101.mika.core.agent.FailKind;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.settings.Provider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RetestHint.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/task/RetestHint;", "", "<init>", "()V", "apply", "Lcom/wangzan101/mika/core/agent/TaskState;", "end", "untested", "Lcom/wangzan101/mika/settings/Provider;", "hint", "Lkotlin/Function1;", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RetestHint {
    public static final int $stable = 0;
    public static final RetestHint INSTANCE = new RetestHint();

    private RetestHint() {
    }

    public final TaskState apply(TaskState end, Provider untested, Function1<? super String, String> hint) {
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(hint, "hint");
        if (!(end instanceof TaskState.Failed)) {
            return end;
        }
        TaskState.Failed failed = (TaskState.Failed) end;
        if (failed.getKind() != FailKind.Model || untested == null) {
            return end;
        }
        return TaskState.Failed.copy$default(failed, failed.getReason() + StringUtils.LF + ((Object) hint.invoke(untested.getName())), null, null, 6, null);
    }
}
