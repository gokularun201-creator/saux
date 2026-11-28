package com.wangzan101.mika.workflow;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: WorkflowRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001:\u0001'B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000eJ\u000e\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u000eJ \u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u000eJ(\u0010!\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u000e2\b\b\u0002\u0010#\u001a\u00020\u000eJ\u0006\u0010$\u001a\u00020\u0007J\u0010\u0010%\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u000eH\u0002J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u000eH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006("}, d2 = {"Lcom/wangzan101/mika/workflow/WorkflowRuntime;", "", "store", "Lcom/wangzan101/mika/workflow/WorkflowStore;", "launch", "Lkotlin/Function1;", "Lcom/wangzan101/mika/workflow/WorkflowDispatch;", "", "<init>", "(Lcom/wangzan101/mika/workflow/WorkflowStore;Lkotlin/jvm/functions/Function1;)V", "getStore", "()Lcom/wangzan101/mika/workflow/WorkflowStore;", "pending", "Ljava/util/LinkedHashMap;", "", "Lcom/wangzan101/mika/workflow/WorkflowRuntime$Completion;", "Lkotlin/collections/LinkedHashMap;", "_saveError", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "saveError", "Lkotlinx/coroutines/flow/StateFlow;", "getSaveError", "()Lkotlinx/coroutines/flow/StateFlow;", RootControl.KEY_START, "template", "Lcom/wangzan101/mika/workflow/WorkflowTemplate;", "input", "resume", "id", "resolve", "attemptId", "result", "complete", "successful", "problem", "retrySave", "advanceOrReport", "advance", "Completion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WorkflowRuntime {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> _saveError;
    private final Function1<WorkflowDispatch, Unit> launch;
    private final LinkedHashMap<String, Completion> pending;
    private final StateFlow<Boolean> saveError;
    private final WorkflowStore store;

    /* JADX INFO: compiled from: WorkflowRuntime.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/workflow/WorkflowRuntime$Completion;", "", "id", "", "successful", "", "result", "problem", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getSuccessful", "()Z", "getResult", "getProblem", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Completion {
        private final String id;
        private final String problem;
        private final String result;
        private final boolean successful;

        public static /* synthetic */ Completion copy$default(Completion completion, String str, boolean z, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = completion.id;
            }
            if ((i & 2) != 0) {
                z = completion.successful;
            }
            if ((i & 4) != 0) {
                str2 = completion.result;
            }
            if ((i & 8) != 0) {
                str3 = completion.problem;
            }
            return completion.copy(str, z, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSuccessful() {
            return this.successful;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getProblem() {
            return this.problem;
        }

        public final Completion copy(String id, boolean successful, String result, String problem) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(problem, "problem");
            return new Completion(id, successful, result, problem);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Completion)) {
                return false;
            }
            Completion completion = (Completion) other;
            return Intrinsics.areEqual(this.id, completion.id) && this.successful == completion.successful && Intrinsics.areEqual(this.result, completion.result) && Intrinsics.areEqual(this.problem, completion.problem);
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + Boolean.hashCode(this.successful)) * 31) + this.result.hashCode()) * 31) + this.problem.hashCode();
        }

        public String toString() {
            return "Completion(id=" + this.id + ", successful=" + this.successful + ", result=" + this.result + ", problem=" + this.problem + ")";
        }

        public Completion(String id, boolean z, String result, String problem) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(problem, "problem");
            this.id = id;
            this.successful = z;
            this.result = result;
            this.problem = problem;
        }

        public final String getId() {
            return this.id;
        }

        public final String getProblem() {
            return this.problem;
        }

        public final String getResult() {
            return this.result;
        }

        public final boolean getSuccessful() {
            return this.successful;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WorkflowRuntime(WorkflowStore store, Function1<? super WorkflowDispatch, Unit> launch) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(launch, "launch");
        this.store = store;
        this.launch = launch;
        this.pending = new LinkedHashMap<>();
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._saveError = MutableStateFlow;
        this.saveError = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final WorkflowStore getStore() {
        return this.store;
    }

    public final StateFlow<Boolean> getSaveError() {
        return this.saveError;
    }

    public final synchronized String start(WorkflowTemplate template, String input) {
        WorkflowRun workflowRunStart;
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(input, "input");
        workflowRunStart = this.store.start(template.getId(), template.getRevision(), input);
        advanceOrReport(workflowRunStart.getId());
        return workflowRunStart.getId();
    }

    public final synchronized void resume(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.store.resume(id);
        advanceOrReport(id);
    }

    public final synchronized void resolve(String id, String attemptId, String result) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(attemptId, "attemptId");
        this.store.resolve(id, attemptId, result);
        advanceOrReport(id);
    }

    public static /* synthetic */ void complete$default(WorkflowRuntime workflowRuntime, String str, boolean z, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = "";
        }
        workflowRuntime.complete(str, z, str2, str3);
    }

    public final synchronized void complete(String id, boolean successful, String result, String problem) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(problem, "problem");
        this.pending.put(id, new Completion(id, successful, result, problem));
        retrySave();
    }

    public final synchronized void retrySave() {
        try {
            this.store.load();
            Collection<Completion> collectionValues = this.pending.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (Completion completion : CollectionsKt.toList(collectionValues)) {
                String strFinish = this.store.finish(completion.getId(), completion.getSuccessful(), completion.getResult(), completion.getProblem());
                this.pending.remove(completion.getId());
                if (strFinish != null) {
                    advance(strFinish);
                }
            }
            List<WorkflowRun> runs = this.store.getData().getValue().getRuns();
            ArrayList arrayList = new ArrayList();
            for (Object obj : runs) {
                WorkflowRun workflowRun = (WorkflowRun) obj;
                if (workflowRun.getPhase() == WorkflowPhase.Active && workflowRun.getCurrent() == null) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                advance(((WorkflowRun) it.next()).getId());
            }
            this._saveError.setValue(false);
        } catch (Exception unused) {
            this._saveError.setValue(true);
        }
    }

    private final void advanceOrReport(String id) {
        try {
            advance(id);
        } catch (WorkflowException unused) {
            this._saveError.setValue(true);
        }
    }

    private final void advance(String id) {
        WorkflowDispatch workflowDispatchPendingDispatch = this.store.pendingDispatch(id);
        if (workflowDispatchPendingDispatch == null && (workflowDispatchPendingDispatch = this.store.prepare(id)) == null) {
            return;
        }
        try {
            this.launch.invoke(workflowDispatchPendingDispatch);
        } catch (Exception unused) {
            this.pending.put(workflowDispatchPendingDispatch.getAttemptId(), new Completion(workflowDispatchPendingDispatch.getAttemptId(), false, "", "start_failed"));
            this.store.finish(workflowDispatchPendingDispatch.getAttemptId(), false, "", "start_failed");
            this.pending.remove(workflowDispatchPendingDispatch.getAttemptId());
        }
    }
}
