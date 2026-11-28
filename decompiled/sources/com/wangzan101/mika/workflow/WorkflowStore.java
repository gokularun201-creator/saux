package com.wangzan101.mika.workflow;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.KeyCipher;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: WorkflowStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 A2\u00020\u0001:\u0001AB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0018\u001a\u00020\u0019J,\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"J\u0016\u0010$\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u001e\u0010%\u001a\u00020&2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001dJ\u0010\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010+\u001a\u00020\u001dJ*\u0010,\u001a\u0004\u0018\u00010\u001d2\u0006\u0010+\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u001d2\b\b\u0002\u0010/\u001a\u00020\u001dJ\u000e\u00100\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u00101\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ \u00102\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001d2\b\u00103\u001a\u0004\u0018\u00010\u001dJ\u0010\u00104\u001a\u0004\u0018\u00010)2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u00105\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u00106\u001a\u00020\u0019H\u0002J\u0010\u00107\u001a\u00020&2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u00108\u001a\u00020\u00192\u0006\u00109\u001a\u00020&H\u0002J\u0018\u0010:\u001a\u00020&2\u0006\u00109\u001a\u00020&2\u0006\u0010;\u001a\u00020<H\u0002J\u0018\u0010=\u001a\u00020)2\u0006\u00109\u001a\u00020&2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010>\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\u0010\u0010?\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\u0010\u0010@\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015¨\u0006B"}, d2 = {"Lcom/wangzan101/mika/workflow/WorkflowStore;", "", "file", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "clock", "Lkotlin/Function0;", "", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;Lkotlin/jvm/functions/Function0;)V", "json", "Lkotlinx/serialization/json/Json;", "_data", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/workflow/WorkflowData;", "_loaded", "", McpCategory.DATA, "Lkotlinx/coroutines/flow/StateFlow;", "getData", "()Lkotlinx/coroutines/flow/StateFlow;", "loaded", "getLoaded", "load", "", "saveTemplate", "Lcom/wangzan101/mika/workflow/WorkflowTemplate;", "id", "", "expected", "", TerminalActivity.EXTRA_TITLE, "steps", "", "Lcom/wangzan101/mika/workflow/WorkflowStep;", "deleteTemplate", RootControl.KEY_START, "Lcom/wangzan101/mika/workflow/WorkflowRun;", "input", "prepare", "Lcom/wangzan101/mika/workflow/WorkflowDispatch;", "claim", "attemptId", RunFacts.LEGACY_FINISH, "successful", "result", "problem", "pause", "resume", "resolve", "completedResult", "pendingDispatch", "deleteRun", "requireIdle", "get", "update", "run", "replaceAttempt", "attempt", "Lcom/wangzan101/mika/workflow/StepAttempt;", "dispatch", "commit", "persist", "validate", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WorkflowStore {
    public static final String FILE = "workflows-v1.bin";
    public static final int MAX_ATTEMPTS = 10;
    public static final int MAX_INPUT = 4000;
    public static final int MAX_RESULT = 12000;
    public static final int MAX_RUNS = 50;
    public static final int MAX_STEPS = 8;
    public static final int MAX_TEMPLATES = 30;
    private final MutableStateFlow<WorkflowData> _data;
    private final MutableStateFlow<Boolean> _loaded;
    private final KeyCipher cipher;
    private final Function0<Long> clock;
    private final StateFlow<WorkflowData> data;
    private final File file;
    private final Json json;
    private final StateFlow<Boolean> loaded;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.workflow.WorkflowStore$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkflowStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WorkflowStore(File file, KeyCipher cipher, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.file = file;
        this.cipher = cipher;
        this.clock = clock;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.workflow.WorkflowStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkflowStore.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        MutableStateFlow<WorkflowData> MutableStateFlow = StateFlowKt.MutableStateFlow(new WorkflowData((List) null, (List) (null == true ? 1 : 0), 3, (DefaultConstructorMarker) (null == true ? 1 : 0)));
        this._data = MutableStateFlow;
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this._loaded = MutableStateFlow2;
        this.data = FlowKt.asStateFlow(MutableStateFlow);
        this.loaded = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public /* synthetic */ WorkflowStore(File file, KeyCipher keyCipher, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, keyCipher, (i & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final StateFlow<WorkflowData> getData() {
        return this.data;
    }

    public final StateFlow<Boolean> getLoaded() {
        return this.loaded;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void load() {
        WorkflowData workflowData;
        if (this._loaded.getValue().booleanValue()) {
            return;
        }
        try {
            List list = null;
            if (this.file.exists()) {
                Json json = this.json;
                String str = new String(this.cipher.decrypt(FilesKt.readBytes(this.file)), Charsets.UTF_8);
                json.getSerializersModule();
                Object objDecodeFromString = json.decodeFromString(WorkflowData.INSTANCE.serializer(), str);
                validate((WorkflowData) objDecodeFromString);
                workflowData = (WorkflowData) objDecodeFromString;
            } else {
                workflowData = new WorkflowData(list, (List) (null == true ? 1 : 0), 3, (DefaultConstructorMarker) (null == true ? 1 : 0));
            }
            List<WorkflowRun> runs = workflowData.getRuns();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(runs, 10));
            for (WorkflowRun workflowRunCopy$default : runs) {
                if (CollectionsKt.listOf((Object[]) new WorkflowPhase[]{WorkflowPhase.Active, WorkflowPhase.Pausing}).contains(workflowRunCopy$default.getPhase())) {
                    if (workflowRunCopy$default.getCurrent() != null) {
                        StepAttempt current = workflowRunCopy$default.getCurrent();
                        Intrinsics.checkNotNull(current);
                        workflowRunCopy$default = WorkflowRun.copy$default(replaceAttempt(workflowRunCopy$default, StepAttempt.copy$default(current, null, null, AttemptPhase.Review, null, "interrupted", false, 43, null)), null, null, null, 0L, WorkflowPhase.Review, null, 47, null);
                    } else {
                        workflowRunCopy$default = WorkflowRun.copy$default(workflowRunCopy$default, null, null, null, 0L, WorkflowPhase.Paused, null, 47, null);
                    }
                }
                arrayList.add(workflowRunCopy$default);
            }
            WorkflowData workflowDataCopy$default = WorkflowData.copy$default(workflowData, null, arrayList, 1, null);
            if (!Intrinsics.areEqual(workflowDataCopy$default, workflowData)) {
                persist(workflowDataCopy$default);
            }
            this._data.setValue(workflowDataCopy$default);
            this._loaded.setValue(true);
        } catch (Exception unused) {
            throw new WorkflowException(WorkflowProblem.Read);
        }
    }

    public final synchronized WorkflowTemplate saveTemplate(String id, int expected, String title, List<WorkflowStep> steps) {
        Object next;
        WorkflowTemplate workflowTemplate;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(steps, "steps");
        load();
        List<WorkflowStep> list = steps;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (WorkflowStep workflowStep : list) {
            arrayList.add(WorkflowStep.copy$default(workflowStep, null, StringsKt.trim((CharSequence) workflowStep.getTitle()).toString(), StringsKt.trim((CharSequence) workflowStep.getInstruction()).toString(), 1, null));
        }
        ArrayList arrayList2 = arrayList;
        INSTANCE.checkTemplate(StringsKt.trim((CharSequence) title).toString(), arrayList2);
        Iterator<T> it = this._data.getValue().getTemplates().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((WorkflowTemplate) next).getId(), id));
        WorkflowTemplate workflowTemplate2 = (WorkflowTemplate) next;
        Companion companion = INSTANCE;
        companion.requireProblem((workflowTemplate2 != null ? workflowTemplate2.getRevision() : 0) == expected, WorkflowProblem.Changed);
        companion.requireProblem(workflowTemplate2 != null || this._data.getValue().getTemplates().size() < 30, WorkflowProblem.Full);
        workflowTemplate = new WorkflowTemplate(id, expected + 1, StringsKt.trim((CharSequence) title).toString(), arrayList2);
        WorkflowData value = this._data.getValue();
        List listListOf = CollectionsKt.listOf(workflowTemplate);
        List<WorkflowTemplate> templates = this._data.getValue().getTemplates();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : templates) {
            if (!Intrinsics.areEqual(((WorkflowTemplate) obj).getId(), id)) {
                arrayList3.add(obj);
            }
        }
        commit(WorkflowData.copy$default(value, CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList3), null, 2, null));
        return workflowTemplate;
    }

    public final synchronized void deleteTemplate(String id, int expected) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        load();
        Companion companion = INSTANCE;
        Iterator<T> it = this._data.getValue().getTemplates().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((WorkflowTemplate) next).getId(), id));
        WorkflowTemplate workflowTemplate = (WorkflowTemplate) next;
        boolean z = false;
        if (workflowTemplate != null && workflowTemplate.getRevision() == expected) {
            z = true;
        }
        companion.requireProblem(z, WorkflowProblem.Changed);
        WorkflowData value = this._data.getValue();
        List<WorkflowTemplate> templates = this._data.getValue().getTemplates();
        ArrayList arrayList = new ArrayList();
        for (Object obj : templates) {
            if (!Intrinsics.areEqual(((WorkflowTemplate) obj).getId(), id)) {
                arrayList.add(obj);
            }
        }
        commit(WorkflowData.copy$default(value, arrayList, null, 2, null));
    }

    public final synchronized WorkflowRun start(String id, int expected, String input) {
        Object next;
        WorkflowRun workflowRun;
        int iNextIndex;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(input, "input");
        load();
        int i = 0;
        INSTANCE.requireProblem(input.length() <= 4000, WorkflowProblem.Invalid);
        requireIdle();
        Iterator<T> it = this._data.getValue().getTemplates().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            WorkflowTemplate workflowTemplate = (WorkflowTemplate) next;
            if (Intrinsics.areEqual(workflowTemplate.getId(), id) && workflowTemplate.getRevision() == expected) {
                break;
            }
        }
        WorkflowTemplate workflowTemplate2 = (WorkflowTemplate) next;
        if (workflowTemplate2 == null) {
            throw new WorkflowException(WorkflowProblem.Changed);
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        workflowRun = new WorkflowRun(string, workflowTemplate2, StringsKt.trim((CharSequence) input).toString(), this.clock.invoke().longValue(), (WorkflowPhase) null, (List) null, 48, (DefaultConstructorMarker) null);
        ArrayList runs = this._data.getValue().getRuns();
        if (runs.size() >= 50) {
            ListIterator<WorkflowRun> listIterator = runs.listIterator(runs.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                if (listIterator.previous().getPhase() == WorkflowPhase.Completed) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(iNextIndex);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                throw new WorkflowException(WorkflowProblem.Full);
            }
            int iIntValue = numValueOf.intValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : runs) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i != iIntValue) {
                    arrayList.add(obj);
                }
                i = i2;
            }
            runs = arrayList;
        }
        commit(WorkflowData.copy$default(this._data.getValue(), null, CollectionsKt.plus((Collection) CollectionsKt.listOf(workflowRun), (Iterable) runs), 1, null));
        return workflowRun;
    }

    public final synchronized WorkflowDispatch prepare(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        load();
        WorkflowRun workflowRun = get(id);
        if (workflowRun.getPhase() == WorkflowPhase.Active && workflowRun.getCurrent() == null) {
            int completed = workflowRun.getCompleted();
            if (completed >= workflowRun.getTemplate().getSteps().size()) {
                return null;
            }
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            StepAttempt stepAttempt = new StepAttempt(string, string2, AttemptPhase.Dispatching, (String) null, (String) null, false, 56, (DefaultConstructorMarker) null);
            List<List<StepAttempt>> attempts = workflowRun.getAttempts();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(attempts, 10));
            int i = 0;
            for (Object obj : attempts) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List listPlus = (List) obj;
                if (i == completed) {
                    listPlus = CollectionsKt.plus((Collection<? extends StepAttempt>) listPlus, stepAttempt);
                }
                arrayList.add(listPlus);
                i = i2;
            }
            WorkflowRun workflowRunCopy$default = WorkflowRun.copy$default(workflowRun, null, null, null, 0L, null, arrayList, 31, null);
            update(workflowRunCopy$default);
            return dispatch(workflowRunCopy$default, stepAttempt);
        }
        return null;
    }

    public final synchronized WorkflowDispatch claim(String attemptId) {
        Object next;
        StepAttempt current;
        Intrinsics.checkNotNullParameter(attemptId, "attemptId");
        load();
        Iterator<T> it = this._data.getValue().getRuns().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            current = ((WorkflowRun) next).getCurrent();
        } while (!Intrinsics.areEqual(current != null ? current.getId() : null, attemptId));
        WorkflowRun workflowRun = (WorkflowRun) next;
        if (workflowRun == null) {
            return null;
        }
        StepAttempt current2 = workflowRun.getCurrent();
        if (current2 == null) {
            return null;
        }
        if (current2.getPhase() == AttemptPhase.Dispatching && CollectionsKt.listOf((Object[]) new WorkflowPhase[]{WorkflowPhase.Active, WorkflowPhase.Pausing}).contains(workflowRun.getPhase())) {
            WorkflowRun workflowRunReplaceAttempt = replaceAttempt(workflowRun, StepAttempt.copy$default(current2, null, null, AttemptPhase.Running, null, null, false, 59, null));
            update(workflowRunReplaceAttempt);
            StepAttempt current3 = workflowRunReplaceAttempt.getCurrent();
            Intrinsics.checkNotNull(current3);
            return dispatch(workflowRunReplaceAttempt, current3);
        }
        return null;
    }

    public static /* synthetic */ String finish$default(WorkflowStore workflowStore, String str, boolean z, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = "";
        }
        return workflowStore.finish(str, z, str2, str3);
    }

    public final synchronized String finish(String attemptId, boolean successful, String result, String problem) {
        Object next;
        WorkflowPhase workflowPhase;
        StepAttempt current;
        Intrinsics.checkNotNullParameter(attemptId, "attemptId");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(problem, "problem");
        load();
        Iterator<T> it = this._data.getValue().getRuns().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            current = ((WorkflowRun) next).getCurrent();
        } while (!Intrinsics.areEqual(current != null ? current.getId() : null, attemptId));
        WorkflowRun workflowRun = (WorkflowRun) next;
        if (workflowRun == null) {
            return null;
        }
        StepAttempt current2 = workflowRun.getCurrent();
        Intrinsics.checkNotNull(current2);
        if (!CollectionsKt.listOf((Object[]) new AttemptPhase[]{AttemptPhase.Dispatching, AttemptPhase.Running}).contains(current2.getPhase())) {
            return null;
        }
        boolean z = successful && !StringsKt.isBlank(result) && result.length() <= 12000;
        WorkflowRun workflowRunReplaceAttempt = replaceAttempt(workflowRun, StepAttempt.copy$default(current2, null, null, z ? AttemptPhase.Done : AttemptPhase.Review, StringsKt.take(result, 12000), result.length() > 12000 ? "result_too_long" : StringsKt.take(problem, 1000), false, 35, null));
        if (!z) {
            workflowPhase = WorkflowPhase.Review;
        } else if (workflowRunReplaceAttempt.getCompleted() == workflowRunReplaceAttempt.getTemplate().getSteps().size()) {
            workflowPhase = WorkflowPhase.Completed;
        } else {
            workflowPhase = workflowRun.getPhase() == WorkflowPhase.Pausing ? WorkflowPhase.Paused : WorkflowPhase.Active;
        }
        update(WorkflowRun.copy$default(workflowRunReplaceAttempt, null, null, null, 0L, workflowPhase, null, 47, null));
        return workflowRun.getId();
    }

    public final synchronized void pause(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        load();
        WorkflowRun workflowRun = get(id);
        if (workflowRun.getPhase() != WorkflowPhase.Active) {
            return;
        }
        update(WorkflowRun.copy$default(workflowRun, null, null, null, 0L, workflowRun.getCurrent() == null ? WorkflowPhase.Paused : WorkflowPhase.Pausing, null, 47, null));
    }

    public final synchronized void resume(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        load();
        requireIdle();
        WorkflowRun workflowRun = get(id);
        INSTANCE.requireProblem(workflowRun.getPhase() == WorkflowPhase.Paused, WorkflowProblem.Changed);
        update(WorkflowRun.copy$default(workflowRun, null, null, null, 0L, WorkflowPhase.Active, null, 47, null));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    public final synchronized void resolve(String id, String attemptId, String completedResult) {
        boolean z;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(attemptId, "attemptId");
        load();
        requireIdle();
        WorkflowRun workflowRun = get(id);
        Companion companion = INSTANCE;
        boolean z2 = true;
        int i = 0;
        if (workflowRun.getPhase() != WorkflowPhase.Review) {
            z = false;
        } else {
            StepAttempt current = workflowRun.getCurrent();
            if (Intrinsics.areEqual(current != null ? current.getId() : null, attemptId)) {
                z = true;
            } else {
                z = false;
            }
        }
        companion.requireProblem(z, WorkflowProblem.Changed);
        if (completedResult != null) {
            if (StringsKt.isBlank(completedResult) || completedResult.length() > 12000) {
                z2 = false;
            }
            companion.requireProblem(z2, WorkflowProblem.Invalid);
            StepAttempt current2 = workflowRun.getCurrent();
            Intrinsics.checkNotNull(current2);
            WorkflowRun workflowRunReplaceAttempt = replaceAttempt(workflowRun, StepAttempt.copy$default(current2, null, null, AttemptPhase.Done, StringsKt.trim((CharSequence) completedResult).toString(), null, true, 19, null));
            update(WorkflowRun.copy$default(workflowRunReplaceAttempt, null, null, null, 0L, workflowRunReplaceAttempt.getCompleted() == workflowRunReplaceAttempt.getTemplate().getSteps().size() ? WorkflowPhase.Completed : WorkflowPhase.Active, null, 47, null));
        } else {
            if (workflowRun.getAttempts().get(workflowRun.getCompleted()).size() >= 10) {
                z2 = false;
            }
            companion.requireProblem(z2, WorkflowProblem.Full);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            StepAttempt stepAttempt = new StepAttempt(string, string2, AttemptPhase.Dispatching, (String) null, (String) null, false, 56, (DefaultConstructorMarker) null);
            WorkflowPhase workflowPhase = WorkflowPhase.Active;
            List<List<StepAttempt>> attempts = workflowRun.getAttempts();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(attempts, 10));
            for (Object obj : attempts) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List listPlus = (List) obj;
                if (i == workflowRun.getCompleted()) {
                    listPlus = CollectionsKt.plus((Collection<? extends StepAttempt>) listPlus, stepAttempt);
                }
                arrayList.add(listPlus);
                i = i2;
            }
            update(WorkflowRun.copy$default(workflowRun, null, null, null, 0L, workflowPhase, arrayList, 15, null));
        }
    }

    public final synchronized WorkflowDispatch pendingDispatch(String id) {
        WorkflowDispatch workflowDispatchDispatch;
        Intrinsics.checkNotNullParameter(id, "id");
        load();
        WorkflowRun workflowRun = get(id);
        StepAttempt current = workflowRun.getCurrent();
        workflowDispatchDispatch = null;
        if (current != null) {
            if (current.getPhase() != AttemptPhase.Dispatching) {
                current = null;
            }
            if (current != null) {
                workflowDispatchDispatch = dispatch(workflowRun, current);
            }
        }
        return workflowDispatchDispatch;
    }

    public final synchronized void deleteRun(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        load();
        INSTANCE.requireProblem(!CollectionsKt.listOf((Object[]) new WorkflowPhase[]{WorkflowPhase.Active, WorkflowPhase.Pausing}).contains(get(id).getPhase()), WorkflowProblem.Busy);
        WorkflowData value = this._data.getValue();
        List<WorkflowRun> runs = this._data.getValue().getRuns();
        ArrayList arrayList = new ArrayList();
        for (Object obj : runs) {
            if (!Intrinsics.areEqual(((WorkflowRun) obj).getId(), id)) {
                arrayList.add(obj);
            }
        }
        commit(WorkflowData.copy$default(value, null, arrayList, 1, null));
    }

    private final void requireIdle() throws WorkflowException {
        Companion companion = INSTANCE;
        List<WorkflowRun> runs = this._data.getValue().getRuns();
        boolean z = true;
        if (!(runs instanceof Collection) || !runs.isEmpty()) {
            Iterator<T> it = runs.iterator();
            while (it.hasNext()) {
                if (CollectionsKt.listOf((Object[]) new WorkflowPhase[]{WorkflowPhase.Active, WorkflowPhase.Pausing}).contains(((WorkflowRun) it.next()).getPhase())) {
                    z = false;
                    break;
                }
            }
        }
        companion.requireProblem(z, WorkflowProblem.Busy);
    }

    private final WorkflowRun get(String id) throws WorkflowException {
        Object next;
        Iterator<T> it = this._data.getValue().getRuns().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((WorkflowRun) next).getId(), id));
        WorkflowRun workflowRun = (WorkflowRun) next;
        if (workflowRun != null) {
            return workflowRun;
        }
        throw new WorkflowException(WorkflowProblem.Changed);
    }

    private final void update(WorkflowRun run) {
        WorkflowData value = this._data.getValue();
        List<WorkflowRun> runs = this._data.getValue().getRuns();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(runs, 10));
        for (WorkflowRun workflowRun : runs) {
            if (Intrinsics.areEqual(workflowRun.getId(), run.getId())) {
                workflowRun = run;
            }
            arrayList.add(workflowRun);
        }
        commit(WorkflowData.copy$default(value, null, arrayList, 1, null));
    }

    private final WorkflowRun replaceAttempt(WorkflowRun run, StepAttempt attempt) {
        List<List<StepAttempt>> attempts = run.getAttempts();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(attempts, 10));
        int i = 0;
        for (Object obj : attempts) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List listPlus = (List) obj;
            if (i == run.getCompleted()) {
                listPlus = CollectionsKt.plus((Collection<? extends StepAttempt>) CollectionsKt.dropLast(listPlus, 1), attempt);
            }
            arrayList.add(listPlus);
            i = i2;
        }
        return WorkflowRun.copy$default(run, null, null, null, 0L, null, arrayList, 31, null);
    }

    private final WorkflowDispatch dispatch(WorkflowRun run, StepAttempt attempt) {
        StepAttempt stepAttempt;
        String id = run.getId();
        String id2 = attempt.getId();
        String conversationId = attempt.getConversationId();
        WorkflowStep workflowStep = run.getTemplate().getSteps().get(run.getCompleted());
        String input = run.getInput();
        List list = (List) CollectionsKt.getOrNull(run.getAttempts(), run.getCompleted() - 1);
        String result = (list == null || (stepAttempt = (StepAttempt) CollectionsKt.lastOrNull(list)) == null) ? null : stepAttempt.getResult();
        if (result == null) {
            result = "";
        }
        return new WorkflowDispatch(id, id2, conversationId, workflowStep, input, result);
    }

    private final void commit(WorkflowData data) {
        persist(data);
        this._data.setValue(data);
    }

    private final void persist(WorkflowData data) {
        File file = new File(this.file.getParentFile(), this.file.getName() + ".tmp");
        try {
            try {
                File parentFile = this.file.getParentFile();
                if (parentFile == null || (!parentFile.isDirectory() && !parentFile.mkdirs())) {
                    throw new IllegalStateException("Check failed.");
                }
                KeyCipher keyCipher = this.cipher;
                Json json = this.json;
                json.getSerializersModule();
                byte[] bytes = json.encodeToString(WorkflowData.INSTANCE.serializer(), data).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrEncrypt = keyCipher.encrypt(bytes);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    FileOutputStream fileOutputStream2 = fileOutputStream;
                    fileOutputStream2.write(bArrEncrypt);
                    fileOutputStream2.getFD().sync();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, null);
                    Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                    file.delete();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                file.delete();
                throw th3;
            }
        } catch (Exception unused) {
            throw new WorkflowException(WorkflowProblem.Write);
        }
    }

    private final void validate(WorkflowData data) throws WorkflowException {
        if (data.getTemplates().size() > 30 || data.getRuns().size() > 50) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        List<WorkflowTemplate> templates = data.getTemplates();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(templates, 10));
        Iterator<T> it = templates.iterator();
        while (it.hasNext()) {
            arrayList.add(((WorkflowTemplate) it.next()).getId());
        }
        if (CollectionsKt.distinct(arrayList).size() != data.getTemplates().size()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        List<WorkflowRun> runs = data.getRuns();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(runs, 10));
        Iterator<T> it2 = runs.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((WorkflowRun) it2.next()).getId());
        }
        if (CollectionsKt.distinct(arrayList2).size() != data.getRuns().size()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        for (WorkflowTemplate workflowTemplate : data.getTemplates()) {
            if (StringsKt.isBlank(workflowTemplate.getId()) || workflowTemplate.getRevision() <= 0) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            INSTANCE.checkTemplate(workflowTemplate.getTitle(), workflowTemplate.getSteps());
        }
        for (WorkflowRun workflowRun : data.getRuns()) {
            INSTANCE.checkTemplate(workflowRun.getTemplate().getTitle(), workflowRun.getTemplate().getSteps());
            if (workflowRun.getInput().length() > 4000 || workflowRun.getAttempts().size() != workflowRun.getTemplate().getSteps().size()) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            Iterator<T> it3 = workflowRun.getAttempts().iterator();
            while (it3.hasNext()) {
                List<StepAttempt> list = (List) it3.next();
                if (list.size() > 10) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                for (StepAttempt stepAttempt : list) {
                    if (StringsKt.isBlank(stepAttempt.getId()) || StringsKt.isBlank(stepAttempt.getConversationId()) || stepAttempt.getResult().length() > 12000) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
            }
            boolean z = true;
            List listDrop = CollectionsKt.drop(workflowRun.getAttempts(), workflowRun.getCompleted() + 1);
            if (!(listDrop instanceof Collection) || !listDrop.isEmpty()) {
                Iterator it4 = listDrop.iterator();
                while (it4.hasNext()) {
                    if (!((List) it4.next()).isEmpty()) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
            }
            boolean z2 = workflowRun.getPhase() == WorkflowPhase.Completed;
            if (workflowRun.getCompleted() != workflowRun.getTemplate().getSteps().size()) {
                z = false;
            }
            if (z2 != z) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
    }

    /* JADX INFO: compiled from: WorkflowStore.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/workflow/WorkflowStore$Companion;", "", "<init>", "()V", "FILE", "", "MAX_TEMPLATES", "", "MAX_RUNS", "MAX_STEPS", "MAX_ATTEMPTS", "MAX_INPUT", "MAX_RESULT", "requireProblem", "", "ok", "", "problem", "Lcom/wangzan101/mika/workflow/WorkflowProblem;", "checkTemplate", TerminalActivity.EXTRA_TITLE, "steps", "", "Lcom/wangzan101/mika/workflow/WorkflowStep;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void requireProblem(boolean ok, WorkflowProblem problem) throws WorkflowException {
            if (!ok) {
                throw new WorkflowException(problem);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
        public final void checkTemplate(String title, List<WorkflowStep> steps) throws WorkflowException {
            boolean z;
            int size;
            if (StringsKt.isBlank(title) || title.length() > 100 || 2 > (size = steps.size()) || size >= 9) {
                z = false;
            } else {
                List<WorkflowStep> list = steps;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((WorkflowStep) it.next()).getId());
                }
                if (CollectionsKt.distinct(arrayList).size() != steps.size()) {
                    z = false;
                } else {
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                WorkflowStep workflowStep = (WorkflowStep) it2.next();
                                if (StringsKt.isBlank(workflowStep.getId()) || StringsKt.isBlank(workflowStep.getTitle()) || workflowStep.getTitle().length() > 100 || StringsKt.isBlank(workflowStep.getInstruction()) || workflowStep.getInstruction().length() > 2000) {
                                    z = false;
                                }
                            }
                        }
                    }
                    z = true;
                }
            }
            requireProblem(z, WorkflowProblem.Invalid);
        }
    }
}
