package com.wangzan101.mika.memory.ui;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.assembly.TaskToolsKt;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraftStore;
import com.wangzan101.mika.core.learn.memory.MemoryContext;
import com.wangzan101.mika.core.learn.memory.MemoryIndex;
import com.wangzan101.mika.core.learn.memory.MemoryItem;
import com.wangzan101.mika.core.learn.memory.MemoryKind;
import com.wangzan101.mika.core.learn.memory.MemoryRejected;
import com.wangzan101.mika.core.learn.memory.MemorySource;
import com.wangzan101.mika.core.learn.memory.MemoryStatus;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.memory.TaskMemory;
import com.wangzan101.mika.core.learn.memory.TaskMemoryStore;
import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.core.learn.skills.PersonalSkills;
import com.wangzan101.mika.core.learn.skills.SkillDrafter;
import com.wangzan101.mika.core.learn.skills.SkillImport;
import com.wangzan101.mika.core.learn.skills.SkillRevision;
import com.wangzan101.mika.core.learn.skills.SkillStatus;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.MemorySettings;
import com.wangzan101.mika.settings.MemorySwitches;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: MemoryViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 c2\u00020\u0001:\u0001cBÛ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u0013\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u0015\u0012\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000f0\u0013\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 J\u000e\u0010-\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020/J\u000e\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\fJ\u0006\u00102\u001a\u00020\u000fJ$\u00103\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\f2\u0006\u00105\u001a\u00020\f2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\f0'J\u0016\u00107\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\f2\u0006\u00108\u001a\u000209J\u000e\u0010:\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\fJ\u000e\u0010;\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\fJ\u000e\u0010<\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\fJ$\u0010=\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020?2\u0006\u00105\u001a\u00020\f2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\f0'J\u0006\u0010@\u001a\u00020\u000fJ\u0006\u0010A\u001a\u00020\u000fJ\u0006\u0010B\u001a\u00020\u000fJ\u001a\u0010C\u001a\u00020\u000f2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020E0\u0013J\u000e\u0010F\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\fJ\u0012\u0010G\u001a\u00020\u000f2\b\u0010H\u001a\u0004\u0018\u00010IH\u0002J$\u0010J\u001a\b\u0012\u0004\u0012\u00020K0'2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020K0'2\u0006\u0010M\u001a\u00020\fH\u0002J\u0010\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020KH\u0002J\b\u0010Q\u001a\u00020RH\u0002J\b\u0010S\u001a\u00020\u000fH\u0002J\u001a\u0010T\u001a\u00020\u000f2\u0006\u0010U\u001a\u00020\f2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\fJ\u000e\u0010W\u001a\u00020\u000f2\u0006\u0010U\u001a\u00020\fJ\u0010\u0010X\u001a\u0004\u0018\u00010\f2\u0006\u0010Y\u001a\u00020\fJ\u000e\u0010Z\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\fJ\u000e\u0010[\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\fJ\u000e\u0010\\\u001a\u00020\u000f2\u0006\u0010]\u001a\u00020\fJ\u000e\u0010^\u001a\u00020\u000f2\u0006\u0010]\u001a\u00020\fJ\u000e\u0010_\u001a\u00020\u000f2\u0006\u0010]\u001a\u00020\fJ\u000e\u0010`\u001a\u00020\u000f2\u0006\u0010]\u001a\u00020\fJ$\u0010a\u001a\u00020\u000f2\u0006\u0010]\u001a\u00020\f2\u0012\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000f0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020#0\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*¨\u0006d"}, d2 = {"Lcom/wangzan101/mika/memory/ui/MemoryViewModel;", "", "store", "Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", "settings", "Lcom/wangzan101/mika/settings/MemorySettings;", "skills", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "brokenNotice", "Lkotlinx/coroutines/flow/StateFlow;", "", "wipe", "Lkotlin/Function0;", "", "clock", "", "onForgotten", "Lkotlin/Function1;", "toolNames", "", "scriptTool", "runnableScripts", "appDrafts", "Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDraftStore;", "builtinSkillNames", "onSkillRetired", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "taskMemory", "Lcom/wangzan101/mika/core/learn/memory/TaskMemoryStore;", "<init>", "(Lcom/wangzan101/mika/core/learn/memory/MemoryStore;Lcom/wangzan101/mika/settings/MemorySettings;Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/util/Set;Ljava/lang/String;Ljava/util/Set;Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDraftStore;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/learn/memory/TaskMemoryStore;)V", "local", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/memory/ui/MemoryUi;", "skillsVersion", "", "tasks", "", "Lcom/wangzan101/mika/core/learn/memory/TaskMemory;", "getTasks", "()Lkotlinx/coroutines/flow/StateFlow;", "ui", "getUi", "select", "s", "Lcom/wangzan101/mika/memory/ui/Segment;", "search", "q", "dismissMessage", "edit", "id", "content", "keywords", "setPinned", "pinned", "", "delete", "approve", "reject", "add", "kind", "Lcom/wangzan101/mika/core/learn/memory/MemoryKind;", "requestClear", "cancelClear", "confirmClear", "setSwitches", "transform", "Lcom/wangzan101/mika/settings/MemorySwitches;", "deleteTask", "report", "e", "", "filtered", "Lcom/wangzan101/mika/core/learn/memory/MemoryItem;", "items", SearchIntents.EXTRA_QUERY, "row", "Lcom/wangzan101/mika/memory/ui/Row;", "m", "skillsUi", "Lcom/wangzan101/mika/memory/ui/SkillsUi;", "skillsChanged", "approveSkill", "draftId", "edited", "rejectSkill", "importSkill", "text", "approveAppDraft", "rejectAppDraft", "suspendSkill", "name", "restoreSkill", "deleteSkill", "restorePreviousSkill", "changeSkill", "change", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryViewModel {
    private final AppKnowledgeDraftStore appDrafts;
    private final Set<String> builtinSkillNames;
    private final Function0<Long> clock;
    private final MutableStateFlow<MemoryUi> local;
    private final Function1<String, Unit> onForgotten;
    private final Function1<PersonalSkill, Unit> onSkillRetired;
    private final Set<String> runnableScripts;
    private final String scriptTool;
    private final MemorySettings settings;
    private final PersonalSkills skills;
    private final MutableStateFlow<Integer> skillsVersion;
    private final MemoryStore store;
    private final TaskMemoryStore taskMemory;
    private final StateFlow<List<TaskMemory>> tasks;
    private final Set<String> toolNames;
    private final StateFlow<MemoryUi> ui;
    private final Function0<Unit> wipe;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public MemoryViewModel(MemoryStore store, MemorySettings settings, PersonalSkills personalSkills, CoroutineScope scope, StateFlow<String> brokenNotice, Function0<Unit> wipe, Function0<Long> clock, Function1<? super String, Unit> onForgotten, Set<String> toolNames, String str, Set<String> runnableScripts, AppKnowledgeDraftStore appKnowledgeDraftStore, Set<String> builtinSkillNames, Function1<? super PersonalSkill, Unit> onSkillRetired, TaskMemoryStore taskMemoryStore) {
        MutableStateFlow items;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(brokenNotice, "brokenNotice");
        Intrinsics.checkNotNullParameter(wipe, "wipe");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(onForgotten, "onForgotten");
        Intrinsics.checkNotNullParameter(toolNames, "toolNames");
        Intrinsics.checkNotNullParameter(runnableScripts, "runnableScripts");
        Intrinsics.checkNotNullParameter(builtinSkillNames, "builtinSkillNames");
        Intrinsics.checkNotNullParameter(onSkillRetired, "onSkillRetired");
        this.store = store;
        this.settings = settings;
        this.skills = personalSkills;
        this.wipe = wipe;
        this.clock = clock;
        this.onForgotten = onForgotten;
        this.toolNames = toolNames;
        this.scriptTool = str;
        this.runnableScripts = runnableScripts;
        this.appDrafts = appKnowledgeDraftStore;
        this.builtinSkillNames = builtinSkillNames;
        this.onSkillRetired = onSkillRetired;
        this.taskMemory = taskMemoryStore;
        MutableStateFlow<MemoryUi> MutableStateFlow = StateFlowKt.MutableStateFlow(new MemoryUi(null, null, null, null, null, null, null, 0, null, 511, null));
        this.local = MutableStateFlow;
        MutableStateFlow<Integer> MutableStateFlow2 = StateFlowKt.MutableStateFlow(0);
        this.skillsVersion = MutableStateFlow2;
        this.tasks = (taskMemoryStore == null || (items = taskMemoryStore.getItems()) == null) ? StateFlowKt.MutableStateFlow(CollectionsKt.emptyList()) : items;
        this.ui = FlowKt.stateIn(FlowKt.combine(MutableStateFlow, store.getItems(), settings.getSwitches(), brokenNotice, MutableStateFlow2, new MemoryViewModel$ui$1(this, null)), scope, SharingStarted.INSTANCE.getEagerly(), new MemoryUi(null, null, null, null, null, null, null, 0, null, 511, null));
    }

    public /* synthetic */ MemoryViewModel(final MemoryStore memoryStore, MemorySettings memorySettings, PersonalSkills personalSkills, CoroutineScope coroutineScope, StateFlow stateFlow, Function0 function0, Function0 function1, Function1 function2, Set set, String str, Set set2, AppKnowledgeDraftStore appKnowledgeDraftStore, Set set3, Function1 function3, TaskMemoryStore taskMemoryStore, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(memoryStore, memorySettings, personalSkills, coroutineScope, (i & 16) != 0 ? StateFlowKt.MutableStateFlow(null) : stateFlow, (i & 32) != 0 ? new Function0() { // from class: com.wangzan101.mika.memory.ui.MemoryViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MemoryViewModel._init_$lambda$0(memoryStore);
            }
        } : function0, (i & 64) != 0 ? AnonymousClass2.INSTANCE : function1, (i & 128) != 0 ? new Function1() { // from class: com.wangzan101.mika.memory.ui.MemoryViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MemoryViewModel._init_$lambda$1((String) obj);
            }
        } : function2, (i & 256) != 0 ? TaskToolsKt.knownToolNames() : set, (i & 512) != 0 ? ToolIndex.nameOf$default(TaskToolsKt.knownTools(), Verb.RunBundledScript, null, 2, null) : str, (i & 1024) != 0 ? SetsKt.emptySet() : set2, (i & 2048) != 0 ? null : appKnowledgeDraftStore, (i & 4096) != 0 ? SetsKt.emptySet() : set3, (i & 8192) != 0 ? new Function1() { // from class: com.wangzan101.mika.memory.ui.MemoryViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MemoryViewModel._init_$lambda$2((PersonalSkill) obj);
            }
        } : function3, (i & 16384) != 0 ? null : taskMemoryStore);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.memory.ui.MemoryViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: MemoryViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(MemoryStore memoryStore) {
        memoryStore.clearAll();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(PersonalSkill it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final StateFlow<List<TaskMemory>> getTasks() {
        return this.tasks;
    }

    public final StateFlow<MemoryUi> getUi() {
        return this.ui;
    }

    public final void select(Segment s) {
        MemoryUi value;
        MemoryUi memoryUi;
        Intrinsics.checkNotNullParameter(s, "s");
        MutableStateFlow<MemoryUi> mutableStateFlow = this.local;
        do {
            value = mutableStateFlow.getValue();
            memoryUi = value;
        } while (!mutableStateFlow.compareAndSet(value, memoryUi.copy((447 & 1) != 0 ? memoryUi.segment : s, (447 & 2) != 0 ? memoryUi.query : null, (447 & 4) != 0 ? memoryUi.pending : null, (447 & 8) != 0 ? memoryUi.rows : null, (447 & 16) != 0 ? memoryUi.brokenNotice : null, (447 & 32) != 0 ? memoryUi.switches : null, (447 & 64) != 0 ? memoryUi.message : null, (447 & 128) != 0 ? memoryUi.clearStage : 0, (447 & 256) != 0 ? memoryUi.skills : null)));
    }

    public final void search(String q) {
        MemoryUi value;
        MemoryUi memoryUi;
        Intrinsics.checkNotNullParameter(q, "q");
        MutableStateFlow<MemoryUi> mutableStateFlow = this.local;
        do {
            value = mutableStateFlow.getValue();
            memoryUi = value;
        } while (!mutableStateFlow.compareAndSet(value, memoryUi.copy((447 & 1) != 0 ? memoryUi.segment : null, (447 & 2) != 0 ? memoryUi.query : q, (447 & 4) != 0 ? memoryUi.pending : null, (447 & 8) != 0 ? memoryUi.rows : null, (447 & 16) != 0 ? memoryUi.brokenNotice : null, (447 & 32) != 0 ? memoryUi.switches : null, (447 & 64) != 0 ? memoryUi.message : null, (447 & 128) != 0 ? memoryUi.clearStage : 0, (447 & 256) != 0 ? memoryUi.skills : null)));
    }

    public final void dismissMessage() {
        MemoryUi value;
        MemoryUi memoryUi;
        MutableStateFlow<MemoryUi> mutableStateFlow = this.local;
        do {
            value = mutableStateFlow.getValue();
            memoryUi = value;
        } while (!mutableStateFlow.compareAndSet(value, memoryUi.copy((447 & 1) != 0 ? memoryUi.segment : null, (447 & 2) != 0 ? memoryUi.query : null, (447 & 4) != 0 ? memoryUi.pending : null, (447 & 8) != 0 ? memoryUi.rows : null, (447 & 16) != 0 ? memoryUi.brokenNotice : null, (447 & 32) != 0 ? memoryUi.switches : null, (447 & 64) != 0 ? memoryUi.message : null, (447 & 128) != 0 ? memoryUi.clearStage : 0, (447 & 256) != 0 ? memoryUi.skills : null)));
    }

    public final void edit(String id, String content, List<String> keywords) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        report(Result.m9752exceptionOrNullimpl(this.store.m7693updateBWLJW6A(id, content, keywords, new MemorySource("manual", (String) null, (String) null, this.clock.invoke().longValue(), (String) null, 22, (DefaultConstructorMarker) null))));
    }

    public final void setPinned(String id, boolean pinned) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.store.setPinned(id, pinned);
    }

    public final void delete(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (Result.m9756isSuccessimpl(this.store.m7692forgetIoAF18A(id))) {
            this.onForgotten.invoke(id);
        }
    }

    public final void approve(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.store.approve(id);
    }

    public final void reject(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        delete(id);
    }

    public final void add(MemoryKind kind, String content, List<String> keywords) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        report(Result.m9752exceptionOrNullimpl(this.store.m7691addBWLJW6A(kind, content, keywords, new MemorySource("manual", (String) null, (String) null, this.clock.invoke().longValue(), (String) null, 22, (DefaultConstructorMarker) null))));
    }

    public final void requestClear() {
        MemoryUi value;
        MemoryUi memoryUi;
        MutableStateFlow<MemoryUi> mutableStateFlow = this.local;
        do {
            value = mutableStateFlow.getValue();
            memoryUi = value;
        } while (!mutableStateFlow.compareAndSet(value, memoryUi.copy((447 & 1) != 0 ? memoryUi.segment : null, (447 & 2) != 0 ? memoryUi.query : null, (447 & 4) != 0 ? memoryUi.pending : null, (447 & 8) != 0 ? memoryUi.rows : null, (447 & 16) != 0 ? memoryUi.brokenNotice : null, (447 & 32) != 0 ? memoryUi.switches : null, (447 & 64) != 0 ? memoryUi.message : null, (447 & 128) != 0 ? memoryUi.clearStage : 1, (447 & 256) != 0 ? memoryUi.skills : null)));
    }

    public final void cancelClear() {
        MemoryUi value;
        MemoryUi memoryUi;
        MutableStateFlow<MemoryUi> mutableStateFlow = this.local;
        do {
            value = mutableStateFlow.getValue();
            memoryUi = value;
        } while (!mutableStateFlow.compareAndSet(value, memoryUi.copy((447 & 1) != 0 ? memoryUi.segment : null, (447 & 2) != 0 ? memoryUi.query : null, (447 & 4) != 0 ? memoryUi.pending : null, (447 & 8) != 0 ? memoryUi.rows : null, (447 & 16) != 0 ? memoryUi.brokenNotice : null, (447 & 32) != 0 ? memoryUi.switches : null, (447 & 64) != 0 ? memoryUi.message : null, (447 & 128) != 0 ? memoryUi.clearStage : 0, (447 & 256) != 0 ? memoryUi.skills : null)));
    }

    public final void confirmClear() {
        MemoryUi value;
        MemoryUi memoryUi;
        Integer value2;
        int clearStage = this.local.getValue().getClearStage();
        if (clearStage == 2) {
            this.wipe.invoke();
        }
        MutableStateFlow<MemoryUi> mutableStateFlow = this.local;
        do {
            value = mutableStateFlow.getValue();
            memoryUi = value;
        } while (!mutableStateFlow.compareAndSet(value, memoryUi.copy((447 & 1) != 0 ? memoryUi.segment : null, (447 & 2) != 0 ? memoryUi.query : null, (447 & 4) != 0 ? memoryUi.pending : null, (447 & 8) != 0 ? memoryUi.rows : null, (447 & 16) != 0 ? memoryUi.brokenNotice : null, (447 & 32) != 0 ? memoryUi.switches : null, (447 & 64) != 0 ? memoryUi.message : null, (447 & 128) != 0 ? memoryUi.clearStage : clearStage == 1 ? 2 : 0, (447 & 256) != 0 ? memoryUi.skills : null)));
        MutableStateFlow<Integer> mutableStateFlow2 = this.skillsVersion;
        do {
            value2 = mutableStateFlow2.getValue();
        } while (!mutableStateFlow2.compareAndSet(value2, Integer.valueOf(value2.intValue() + 1)));
    }

    public final void setSwitches(Function1<? super MemorySwitches, MemorySwitches> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        this.settings.update(transform);
    }

    public final void deleteTask(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        TaskMemoryStore taskMemoryStore = this.taskMemory;
        if (taskMemoryStore != null) {
            taskMemoryStore.forget(id);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    private final void report(Throwable e) {
        MemoryUi value;
        MemoryUi memoryUi;
        String strTr = null;
        MemoryRejected memoryRejected = e instanceof MemoryRejected ? (MemoryRejected) e : null;
        String code = memoryRejected != null ? memoryRejected.getCode() : null;
        if (code != null) {
            switch (code) {
                case "too_long":
                    strTr = UiTextKt.tr(R.string.memory_too_long, new Object[0]);
                    break;
                case "unavailable":
                    strTr = UiTextKt.tr(R.string.memory_unavailable, new Object[0]);
                    break;
                case "sensitive":
                    strTr = UiTextKt.tr(R.string.memory_sensitive, new Object[0]);
                    break;
                case "memory_full":
                    strTr = UiTextKt.tr(R.string.memory_full, new Object[0]);
                    break;
                default:
                    strTr = UiTextKt.tr(R.string.memory_not_changed, new Object[0]);
                    break;
            }
        }
        if (strTr != null) {
            MutableStateFlow<MemoryUi> mutableStateFlow = this.local;
            do {
                value = mutableStateFlow.getValue();
                memoryUi = value;
            } while (!mutableStateFlow.compareAndSet(value, memoryUi.copy((447 & 1) != 0 ? memoryUi.segment : null, (447 & 2) != 0 ? memoryUi.query : null, (447 & 4) != 0 ? memoryUi.pending : null, (447 & 8) != 0 ? memoryUi.rows : null, (447 & 16) != 0 ? memoryUi.brokenNotice : null, (447 & 32) != 0 ? memoryUi.switches : null, (447 & 64) != 0 ? memoryUi.message : strTr, (447 & 128) != 0 ? memoryUi.clearStage : 0, (447 & 256) != 0 ? memoryUi.skills : null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<MemoryItem> filtered(List<MemoryItem> items, String query) {
        if (!StringsKt.isBlank(query)) {
            List<Pair<MemoryItem, Double>> listSearch = new MemoryIndex(items).search(query, RangesKt.coerceAtLeast(items.size(), 1), true);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSearch, 10));
            Iterator<T> it = listSearch.iterator();
            while (it.hasNext()) {
                arrayList.add((MemoryItem) ((Pair) it.next()).getFirst());
            }
            return arrayList;
        }
        return CollectionsKt.sortedWith(items, new Comparator() { // from class: com.wangzan101.mika.memory.ui.MemoryViewModel$filtered$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((MemoryItem) t2).getUpdatedAt()), Long.valueOf(((MemoryItem) t).getUpdatedAt()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Row row(MemoryItem m) {
        return new Row(m.getId(), m.getKind(), m.getContent(), m.getKeywords(), INSTANCE.sourceLine(m.getSource()), m.getPinned(), m.getStatus() == MemoryStatus.pending, m.getReplaces());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SkillsUi skillsUi() {
        SkillsUi skillsUiOf;
        PersonalSkills personalSkills = this.skills;
        return (personalSkills == null || (skillsUiOf = SkillsUi.INSTANCE.of(personalSkills, this.appDrafts)) == null) ? new SkillsUi(null, null, null, 7, null) : skillsUiOf;
    }

    private final void skillsChanged() {
        Integer value;
        MutableStateFlow<Integer> mutableStateFlow = this.skillsVersion;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, Integer.valueOf(value.intValue() + 1)));
    }

    public static /* synthetic */ void approveSkill$default(MemoryViewModel memoryViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        memoryViewModel.approveSkill(str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    public final void approveSkill(String draftId, String edited) {
        String markdown;
        MemoryUi value;
        MemoryUi memoryUi;
        MemoryUi value2;
        MemoryUi memoryUi2;
        String strTr;
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        PersonalSkills personalSkills = this.skills;
        if (personalSkills == null) {
            return;
        }
        if (edited == null) {
            PersonalSkill personalSkill = personalSkills.drafts().get(draftId);
            if (personalSkill == null) {
                markdown = null;
            } else {
                if (!personalSkill.getImported()) {
                    personalSkill = null;
                }
                if (personalSkill != null) {
                    markdown = personalSkill.getMarkdown();
                } else {
                    markdown = null;
                }
            }
        } else {
            markdown = edited;
        }
        String strValidate = markdown != null ? SkillDrafter.INSTANCE.validate(markdown, this.toolNames, this.scriptTool, this.runnableScripts) : null;
        if (strValidate != null) {
            MutableStateFlow<MemoryUi> mutableStateFlow = this.local;
            do {
                value2 = mutableStateFlow.getValue();
                memoryUi2 = value2;
                strTr = (String) INSTANCE.getSKILL_PROBLEMS().get(strValidate);
                if (strTr == null) {
                    strTr = UiTextKt.tr(R.string.skill_bad_format, new Object[0]);
                }
            } while (!mutableStateFlow.compareAndSet(value2, memoryUi2.copy((447 & 1) != 0 ? memoryUi2.segment : null, (447 & 2) != 0 ? memoryUi2.query : null, (447 & 4) != 0 ? memoryUi2.pending : null, (447 & 8) != 0 ? memoryUi2.rows : null, (447 & 16) != 0 ? memoryUi2.brokenNotice : null, (447 & 32) != 0 ? memoryUi2.switches : null, (447 & 64) != 0 ? memoryUi2.message : strTr, (447 & 128) != 0 ? memoryUi2.clearStage : 0, (447 & 256) != 0 ? memoryUi2.skills : null)));
            return;
        }
        PersonalSkill personalSkill2 = personalSkills.drafts().get(draftId);
        if (personalSkills.approve(draftId, edited) == null) {
            MutableStateFlow<MemoryUi> mutableStateFlow2 = this.local;
            do {
                value = mutableStateFlow2.getValue();
                memoryUi = value;
            } while (!mutableStateFlow2.compareAndSet(value, memoryUi.copy((447 & 1) != 0 ? memoryUi.segment : null, (447 & 2) != 0 ? memoryUi.query : null, (447 & 4) != 0 ? memoryUi.pending : null, (447 & 8) != 0 ? memoryUi.rows : null, (447 & 16) != 0 ? memoryUi.brokenNotice : null, (447 & 32) != 0 ? memoryUi.switches : null, (447 & 64) != 0 ? memoryUi.message : UiTextKt.tr(R.string.skill_changed, new Object[0]), (447 & 128) != 0 ? memoryUi.clearStage : 0, (447 & 256) != 0 ? memoryUi.skills : null)));
        } else if (personalSkill2 != null) {
            this.onSkillRetired.invoke(personalSkill2);
        }
        skillsChanged();
    }

    public final void rejectSkill(String draftId) {
        Map<String, PersonalSkill> mapDrafts;
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        PersonalSkills personalSkills = this.skills;
        PersonalSkill personalSkill = (personalSkills == null || (mapDrafts = personalSkills.drafts()) == null) ? null : mapDrafts.get(draftId);
        PersonalSkills personalSkills2 = this.skills;
        if (personalSkills2 != null) {
            personalSkills2.reject(draftId);
        }
        if (personalSkill != null) {
            this.onSkillRetired.invoke(personalSkill);
        }
        skillsChanged();
    }

    public final String importSkill(String text) {
        MemoryUi value;
        MemoryUi memoryUi;
        Intrinsics.checkNotNullParameter(text, "text");
        PersonalSkills personalSkills = this.skills;
        if (personalSkills == null) {
            return UiTextKt.tr(R.string.skill_bad_format, new Object[0]);
        }
        SkillImport skillImport = SkillImport.INSTANCE;
        Set<String> set = this.builtinSkillNames;
        Set<String> set2 = this.toolNames;
        String str = this.scriptTool;
        Set<String> set3 = this.runnableScripts;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        SkillImport.Result resultPrepare = skillImport.prepare(text, personalSkills, set, set2, str, set3, string, this.clock.invoke().longValue());
        if (resultPrepare instanceof SkillImport.Result.Ready) {
            SkillImport.Result.Ready ready = (SkillImport.Result.Ready) resultPrepare;
            personalSkills.putPending(ready.getId(), ready.getSkill());
            skillsChanged();
            MutableStateFlow<MemoryUi> mutableStateFlow = this.local;
            do {
                value = mutableStateFlow.getValue();
                memoryUi = value;
            } while (!mutableStateFlow.compareAndSet(value, memoryUi.copy((447 & 1) != 0 ? memoryUi.segment : Segment.Pending, (447 & 2) != 0 ? memoryUi.query : null, (447 & 4) != 0 ? memoryUi.pending : null, (447 & 8) != 0 ? memoryUi.rows : null, (447 & 16) != 0 ? memoryUi.brokenNotice : null, (447 & 32) != 0 ? memoryUi.switches : null, (447 & 64) != 0 ? memoryUi.message : UiTextKt.tr(R.string.skill_imported, new Object[0]), (447 & 128) != 0 ? memoryUi.clearStage : 0, (447 & 256) != 0 ? memoryUi.skills : null)));
            return null;
        }
        if (!(resultPrepare instanceof SkillImport.Result.Rejected)) {
            throw new NoWhenBranchMatchedException();
        }
        String str2 = (String) INSTANCE.getSKILL_PROBLEMS().get(((SkillImport.Result.Rejected) resultPrepare).getProblem());
        return str2 == null ? UiTextKt.tr(R.string.skill_bad_format, new Object[0]) : str2;
    }

    public final void approveAppDraft(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        AppKnowledgeDraftStore appKnowledgeDraftStore = this.appDrafts;
        if (appKnowledgeDraftStore != null) {
            appKnowledgeDraftStore.approve(id);
        }
        skillsChanged();
    }

    public final void rejectAppDraft(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        AppKnowledgeDraftStore appKnowledgeDraftStore = this.appDrafts;
        if (appKnowledgeDraftStore != null) {
            appKnowledgeDraftStore.reject(id);
        }
        skillsChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PersonalSkill suspendSkill$lambda$20(PersonalSkill it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((507 & 1) != 0 ? it.name : null, (507 & 2) != 0 ? it.markdown : null, (507 & 4) != 0 ? it.status : SkillStatus.suspended, (507 & 8) != 0 ? it.learnedFrom : null, (507 & 16) != 0 ? it.replacesDraftOf : null, (507 & 32) != 0 ? it.createdAt : 0L, (507 & 64) != 0 ? it.outcomes : null, (507 & 128) != 0 ? it.baseHash : null, (507 & 256) != 0 ? it.source : null);
    }

    public final void suspendSkill(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        changeSkill(name, new Function1() { // from class: com.wangzan101.mika.memory.ui.MemoryViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MemoryViewModel.suspendSkill$lambda$20((PersonalSkill) obj);
            }
        });
    }

    public final void restoreSkill(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        changeSkill(name, new Function1() { // from class: com.wangzan101.mika.memory.ui.MemoryViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MemoryViewModel.restoreSkill$lambda$21((PersonalSkill) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PersonalSkill restoreSkill$lambda$21(PersonalSkill it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((507 & 1) != 0 ? it.name : null, (507 & 2) != 0 ? it.markdown : null, (507 & 4) != 0 ? it.status : it.restoredStatus(), (507 & 8) != 0 ? it.learnedFrom : null, (507 & 16) != 0 ? it.replacesDraftOf : null, (507 & 32) != 0 ? it.createdAt : 0L, (507 & 64) != 0 ? it.outcomes : CollectionsKt.emptyList(), (507 & 128) != 0 ? it.baseHash : null, (507 & 256) != 0 ? it.source : null);
    }

    public final void deleteSkill(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        PersonalSkills personalSkills = this.skills;
        PersonalSkill personalSkill = personalSkills != null ? personalSkills.get(name) : null;
        PersonalSkills personalSkills2 = this.skills;
        if (personalSkills2 != null) {
            personalSkills2.remove(name);
        }
        if (personalSkill != null) {
            this.onSkillRetired.invoke(personalSkill);
        }
        skillsChanged();
    }

    public final void restorePreviousSkill(String name) {
        SkillRevision skillRevision;
        MemoryUi value;
        MemoryUi memoryUi;
        Intrinsics.checkNotNullParameter(name, "name");
        PersonalSkills personalSkills = this.skills;
        if (personalSkills == null || (skillRevision = (SkillRevision) CollectionsKt.firstOrNull((List) personalSkills.revisions(name))) == null) {
            return;
        }
        if (!personalSkills.restore(skillRevision.getId())) {
            MutableStateFlow<MemoryUi> mutableStateFlow = this.local;
            do {
                value = mutableStateFlow.getValue();
                memoryUi = value;
            } while (!mutableStateFlow.compareAndSet(value, memoryUi.copy((447 & 1) != 0 ? memoryUi.segment : null, (447 & 2) != 0 ? memoryUi.query : null, (447 & 4) != 0 ? memoryUi.pending : null, (447 & 8) != 0 ? memoryUi.rows : null, (447 & 16) != 0 ? memoryUi.brokenNotice : null, (447 & 32) != 0 ? memoryUi.switches : null, (447 & 64) != 0 ? memoryUi.message : UiTextKt.tr(R.string.skill_restore_failed, new Object[0]), (447 & 128) != 0 ? memoryUi.clearStage : 0, (447 & 256) != 0 ? memoryUi.skills : null)));
        }
        skillsChanged();
    }

    private final void changeSkill(String name, Function1<? super PersonalSkill, PersonalSkill> change) {
        PersonalSkills personalSkills = this.skills;
        if (personalSkills == null) {
            return;
        }
        PersonalSkill personalSkill = personalSkills.get(name);
        if (personalSkill != null) {
            personalSkills.put(change.invoke(personalSkill));
        }
        skillsChanged();
    }

    /* JADX INFO: compiled from: MemoryViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bR \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/memory/ui/MemoryViewModel$Companion;", "", "<init>", "()V", "SKILL_PROBLEMS", "", "", "getSKILL_PROBLEMS", "()Ljava/util/Map;", "sourceLine", "s", "Lcom/wangzan101/mika/core/learn/memory/MemorySource;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, String> getSKILL_PROBLEMS() {
            return MapsKt.mapOf(TuplesKt.to("sensitive", UiTextKt.tr(R.string.memory_sensitive, new Object[0])), TuplesKt.to("invalid_name", UiTextKt.tr(R.string.skill_invalid_name, new Object[0])), TuplesKt.to("missing_description", UiTextKt.tr(R.string.skill_missing_description, new Object[0])), TuplesKt.to("missing_section", UiTextKt.tr(R.string.skill_missing_section, new Object[0])), TuplesKt.to("too_long", UiTextKt.tr(R.string.skill_too_long, new Object[0])), TuplesKt.to("unknown_tool", UiTextKt.tr(R.string.skill_unknown_tool, new Object[0])), TuplesKt.to("builtin_name", UiTextKt.tr(R.string.skill_builtin_name, new Object[0])), TuplesKt.to("draft_pending", UiTextKt.tr(R.string.skill_draft_pending, new Object[0])));
        }

        public final String sourceLine(MemorySource s) {
            Intrinsics.checkNotNullParameter(s, "s");
            if (Intrinsics.areEqual(s.getType(), "manual")) {
                return UiTextKt.tr(R.string.memory_manual, new Object[0]);
            }
            String str = new SimpleDateFormat(UiTextKt.tr(R.string.date_pattern_md, new Object[0]), UiTextKt.uiLocale()).format(new Date(s.getAtMs()));
            if (Intrinsics.areEqual(s.getType(), MemoryContext.INFERRED)) {
                int i = R.string.memory_inferred;
                String quote = s.getQuote();
                return UiTextKt.tr(i, str, quote != null ? quote : "");
            }
            if (s.getChannel() == null || Intrinsics.areEqual(s.getChannel(), "Ui")) {
                int i2 = R.string.memory_said;
                String quote2 = s.getQuote();
                return UiTextKt.tr(i2, str, quote2 != null ? quote2 : "");
            }
            int i3 = R.string.memory_said_via;
            String channel = s.getChannel();
            String quote3 = s.getQuote();
            return UiTextKt.tr(i3, str, channel, quote3 != null ? quote3 : "");
        }
    }
}
