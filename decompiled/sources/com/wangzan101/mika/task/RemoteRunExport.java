package com.wangzan101.mika.task;

import com.wangzan101.mika.core.remote.RemoteTask;
import com.wangzan101.mika.core.remote.RunExportLookup;
import com.wangzan101.mika.core.remote.RunExportRecord;
import com.wangzan101.mika.core.remote.RunExportSource;
import com.wangzan101.mika.core.remote.RunRecordExport;
import com.wangzan101.mika.core.run.record.RunSummary;
import com.wangzan101.mika.record.RunStore;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RemoteRunExport.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/task/RemoteRunExport;", "Lcom/wangzan101/mika/core/remote/RunExportSource;", "index", "Lcom/wangzan101/mika/task/RemoteRunIndex;", "store", "Lkotlin/Function0;", "Lcom/wangzan101/mika/record/RunStore;", "<init>", "(Lcom/wangzan101/mika/task/RemoteRunIndex;Lkotlin/jvm/functions/Function0;)V", "scope", "owner", "", "load", "Lcom/wangzan101/mika/core/remote/RunExportLookup;", "id", "forTask", "task", "Lcom/wangzan101/mika/core/remote/RemoteTask;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteRunExport implements RunExportSource {
    public static final int $stable = 8;
    private final RemoteRunIndex index;
    private final Function0<RunStore> store;

    public RemoteRunExport(RemoteRunIndex index, Function0<RunStore> store) {
        Intrinsics.checkNotNullParameter(index, "index");
        Intrinsics.checkNotNullParameter(store, "store");
        this.index = index;
        this.store = store;
    }

    @Override // com.wangzan101.mika.core.remote.RunExportSource
    public RunExportSource scope(String owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new RemoteRunExport(this.index.scopeIndex(owner), this.store);
    }

    @Override // com.wangzan101.mika.core.remote.RunExportSource
    public RunExportLookup load(String id) {
        RunStore runStoreInvoke;
        RunSummary runSummarySummary;
        RemoteTask remoteTaskTaskForRun;
        Intrinsics.checkNotNullParameter(id, "id");
        String string = StringsKt.trim((CharSequence) id).toString();
        String str = string;
        if (str.length() == 0) {
            return RunExportLookup.Missing.INSTANCE;
        }
        RemoteTask remoteTaskTask = this.index.task(string);
        if (remoteTaskTask != null) {
            return forTask(remoteTaskTask);
        }
        if (RunRecordExport.INSTANCE.getRUN_ID().matches(str) && (runSummarySummary = (runStoreInvoke = this.store.invoke()).summary(string)) != null && (remoteTaskTaskForRun = this.index.taskForRun(string)) != null) {
            return new RunExportLookup.Found(new RunExportRecord(remoteTaskTaskForRun.getId(), remoteTaskTaskForRun.getConversation(), string, runSummarySummary, runStoreInvoke.events(string)));
        }
        return RunExportLookup.Missing.INSTANCE;
    }

    private final RunExportLookup forTask(RemoteTask task) {
        String strRememberedRunId = this.index.rememberedRunId(task.getId());
        if (strRememberedRunId == null) {
            return new RunExportLookup.Found(new RunExportRecord(task.getId(), task.getConversation(), null, null, CollectionsKt.emptyList()));
        }
        RunStore runStoreInvoke = this.store.invoke();
        RunSummary runSummarySummary = runStoreInvoke.summary(strRememberedRunId);
        return runSummarySummary == null ? new RunExportLookup.Gone(task.getId(), strRememberedRunId) : new RunExportLookup.Found(new RunExportRecord(task.getId(), task.getConversation(), strRememberedRunId, runSummarySummary, runStoreInvoke.events(strRememberedRunId)));
    }
}
