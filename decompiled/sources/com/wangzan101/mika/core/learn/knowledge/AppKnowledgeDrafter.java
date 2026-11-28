package com.wangzan101.mika.core.learn.knowledge;

import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.core.agent.FailKind;
import com.wangzan101.mika.core.agent.LearnGate;
import com.wangzan101.mika.core.agent.RunOutcome;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.learn.memory.SensitiveFilter;
import com.wangzan101.mika.core.learn.skills.ActionDigest;
import com.wangzan101.mika.core.learn.skills.ActionLine;
import com.wangzan101.mika.core.learn.skills.Eligibility;
import com.wangzan101.mika.core.learn.skills.SkillDrafter;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AppKnowledgeLearning.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JD\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDrafter;", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;)V", "draft", "Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDraft;", "run", "Lcom/wangzan101/mika/core/learn/knowledge/AppRunInput;", KnowledgeIndex.APP, "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;", "builtIn", "", "current", "id", "atMs", "", "(Lcom/wangzan101/mika/core/learn/knowledge/AppRunInput;Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;Ljava/lang/String;Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDraft;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppKnowledgeDrafter {
    public static final int BUMPY_BACKS = 2;
    public static final int BUMPY_MISSES = 2;
    public static final int MAX_CHARS = 1500;
    public static final int MAX_FACTS = 12;
    public static final int MIN_DONE_ACTIONS = 5;
    public static final int MIN_LESSON_ACTIONS = 3;
    public static final String NOTHING = "NONE";
    private final ChatModel model;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<String> PROMPT$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AppKnowledgeDrafter.PROMPT_delegate$lambda$6();
        }
    });
    private static final Lazy<String> INPUT$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AppKnowledgeDrafter.INPUT_delegate$lambda$7();
        }
    });
    private static final Regex TOOL_MENTION = new Regex("`([a-z][a-z0-9_]*)`");

    /* JADX INFO: renamed from: com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter$draft$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppKnowledgeLearning.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter", f = "AppKnowledgeLearning.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {128}, m = "draft", n = {"run", KnowledgeIndex.APP, "current", "id", "kind", "existing", "atMs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppKnowledgeDrafter.this.draft(null, null, null, null, null, 0L, this);
        }
    }

    public AppKnowledgeDrafter(ChatModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object draft(AppRunInput appRunInput, KnowledgeEntry knowledgeEntry, String str, AppKnowledgeDraft appKnowledgeDraft, String str2, long j, Continuation<? super AppKnowledgeDraft> continuation) {
        AnonymousClass1 anonymousClass1;
        String reason;
        AppRunInput appRunInput2;
        KnowledgeEntry knowledgeEntry2;
        AppRunKind appRunKind;
        String str3;
        String str4;
        long j2;
        AppKnowledgeDraft appKnowledgeDraft2 = appKnowledgeDraft;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objComplete = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objComplete);
                if (knowledgeEntry.getSurface() != Surface.Android || knowledgeEntry.getPackages().isEmpty()) {
                    return null;
                }
                if (Eligibility.INSTANCE.interrupted(appRunInput.getEvents()) == null) {
                    List<RunEvent> events = appRunInput.getEvents();
                    if (!(events instanceof Collection) || !events.isEmpty()) {
                        for (RunEvent runEvent : events) {
                            if (!(runEvent instanceof RunEvent.Replay) || !((RunEvent.Replay) runEvent).getMatched()) {
                            }
                        }
                    }
                    List listOf$default = ActionDigest.of$default(ActionDigest.INSTANCE, appRunInput.getEvents(), appRunInput.getTools(), 0, 4, null);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listOf$default) {
                        if (CollectionsKt.contains(knowledgeEntry.getPackages(), ((ActionLine) obj).getWhere())) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = arrayList;
                    Companion companion = INSTANCE;
                    AppRunKind appRunKindKind = companion.kind(appRunInput.getEnd(), appRunInput.getOutcome(), arrayList2, appRunInput.getTools());
                    if (appRunKindKind == null) {
                        return null;
                    }
                    if (appRunKindKind == AppRunKind.Done) {
                        if ((appKnowledgeDraft2 != null ? appKnowledgeDraft.getStage() : null) == AppKnowledgeStage.Verified) {
                            return null;
                        }
                    }
                    TaskState end = appRunInput.getEnd();
                    if (end instanceof TaskState.Succeeded) {
                        reason = ((TaskState.Succeeded) end).getAnswer();
                    } else {
                        if (!(end instanceof TaskState.Failed)) {
                            return null;
                        }
                        reason = ((TaskState.Failed) end).getReason();
                    }
                    String strFacts = appKnowledgeDraft2 != null ? companion.facts(appKnowledgeDraft.getMarkdown()) : null;
                    Prompts prompts = Prompts.INSTANCE;
                    String input = companion.getINPUT();
                    Pair[] pairArr = new Pair[7];
                    pairArr[0] = TuplesKt.to(KnowledgeIndex.APP, knowledgeEntry.getDisplay() + " (" + CollectionsKt.joinToString$default(knowledgeEntry.getPackages(), ", ", null, null, 0, null, null, 62, null) + ")");
                    pairArr[1] = TuplesKt.to("outcome", appRunKindKind.getWire());
                    pairArr[2] = TuplesKt.to(TaskService.EXTRA_GOAL, appRunInput.getGoal());
                    pairArr[3] = TuplesKt.to("said", reason);
                    pairArr[4] = TuplesKt.to("built_in", str == null ? "" : str);
                    pairArr[5] = TuplesKt.to("current", strFacts == null ? "" : strFacts);
                    pairArr[6] = TuplesKt.to("actions", ActionDigest.INSTANCE.render(arrayList2));
                    String strFill = prompts.fill(input, MapsKt.mapOf(pairArr));
                    try {
                        ChatModel chatModel = this.model;
                        String prompt = companion.getPROMPT();
                        List<Message> listListOf = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(strFill)), Author.Mika, false, 8, null));
                        List<ToolSpec> listEmptyList = CollectionsKt.emptyList();
                        appRunInput2 = appRunInput;
                        anonymousClass1.L$0 = appRunInput2;
                        knowledgeEntry2 = knowledgeEntry;
                        anonymousClass1.L$1 = knowledgeEntry2;
                        anonymousClass1.L$2 = appKnowledgeDraft2;
                        anonymousClass1.L$3 = str2;
                        anonymousClass1.L$4 = appRunKindKind;
                        anonymousClass1.L$5 = strFacts;
                        anonymousClass1.J$0 = j;
                        anonymousClass1.label = 1;
                        objComplete = chatModel.complete(prompt, listListOf, listEmptyList, anonymousClass1);
                        if (objComplete == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        appRunKind = appRunKindKind;
                        str3 = strFacts;
                        str4 = str2;
                        j2 = j;
                    } catch (Exception unused) {
                        return null;
                    }
                }
                return null;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = anonymousClass1.J$0;
            str3 = (String) anonymousClass1.L$5;
            appRunKind = (AppRunKind) anonymousClass1.L$4;
            String str5 = (String) anonymousClass1.L$3;
            AppKnowledgeDraft appKnowledgeDraft3 = (AppKnowledgeDraft) anonymousClass1.L$2;
            KnowledgeEntry knowledgeEntry3 = (KnowledgeEntry) anonymousClass1.L$1;
            AppRunInput appRunInput3 = (AppRunInput) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(objComplete);
                j2 = j3;
                appRunInput2 = appRunInput3;
                str4 = str5;
                appKnowledgeDraft2 = appKnowledgeDraft3;
                knowledgeEntry2 = knowledgeEntry3;
            } catch (Exception unused2) {
                return null;
            }
            ModelReply modelReply = (ModelReply) objComplete;
            SkillDrafter.Companion companion2 = SkillDrafter.INSTANCE;
            List<Part> parts = modelReply.getParts();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : parts) {
                if (obj2 instanceof Part.Text) {
                    arrayList3.add(obj2);
                }
            }
            String strStripFence = companion2.stripFence(CollectionsKt.joinToString$default(arrayList3, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return AppKnowledgeDrafter.draft$lambda$3((Part.Text) obj3);
                }
            }, 30, null));
            String str6 = strStripFence;
            if (str6.length() == 0 || StringsKt.equals(strStripFence, NOTHING, true) || !INSTANCE.valid(strStripFence, appRunInput2.getTools())) {
                return null;
            }
            List<String> listLines = StringsKt.lines(str6);
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLines, 10));
            Iterator<T> it = listLines.iterator();
            while (it.hasNext()) {
                arrayList4.add(StringsKt.trim((CharSequence) it.next()).toString());
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : arrayList4) {
                if (((String) obj3).length() > 0) {
                    arrayList5.add(obj3);
                }
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList5, StringUtils.LF, null, null, 0, null, null, 62, null);
            if (Intrinsics.areEqual(strJoinToString$default, str3)) {
                return null;
            }
            return new AppKnowledgeDraft(str4, knowledgeEntry2.getName(), (String) CollectionsKt.first((List) knowledgeEntry2.getPackages()), strJoinToString$default, appRunInput2.getRunId(), AppKnowledgeStage.Draft, j2, (List) null, appRunKind != AppRunKind.Done, appKnowledgeDraft2 != null ? appKnowledgeDraft2.getId() : null, knowledgeEntry2.getDisplay(), 128, (DefaultConstructorMarker) null);
        } catch (CancellationException e) {
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence draft$lambda$3(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: compiled from: AppKnowledgeLearning.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fJ.\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#J*\u0010$\u001a\b\u0012\u0004\u0012\u00020%0 2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010(\u001a\u00020)J\u0018\u0010*\u001a\u00020+2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\"\u001a\u00020#H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0013\u0010\u000fR\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDrafter$Companion;", "", "<init>", "()V", "MIN_DONE_ACTIONS", "", "MIN_LESSON_ACTIONS", "BUMPY_MISSES", "BUMPY_BACKS", "MAX_FACTS", "MAX_CHARS", "NOTHING", "", "PROMPT", "getPROMPT", "()Ljava/lang/String;", "PROMPT$delegate", "Lkotlin/Lazy;", "INPUT", "getINPUT", "INPUT$delegate", "TOOL_MENTION", "Lkotlin/text/Regex;", "facts", "markdown", "kind", "Lcom/wangzan101/mika/core/learn/knowledge/AppRunKind;", "end", "Lcom/wangzan101/mika/core/agent/TaskState;", "outcome", "Lcom/wangzan101/mika/core/agent/RunOutcome;", "lines", "", "Lcom/wangzan101/mika/core/learn/skills/ActionLine;", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "touched", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;", "events", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "knowledge", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;", "valid", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getPROMPT() {
            return (String) AppKnowledgeDrafter.PROMPT$delegate.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getINPUT() {
            return (String) AppKnowledgeDrafter.INPUT$delegate.getValue();
        }

        public final String facts(String markdown) {
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            List<String> listLines = StringsKt.lines(FrontMatter.INSTANCE.parse(markdown).getSecond());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLines, 10));
            Iterator<T> it = listLines.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                String str = (String) obj;
                if (str.length() > 0 && !StringsKt.startsWith$default(str, "#", false, 2, (Object) null)) {
                    arrayList2.add(obj);
                }
            }
            return CollectionsKt.joinToString$default(arrayList2, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AppKnowledgeDrafter.Companion.facts$lambda$2((String) obj2);
                }
            }, 30, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence facts$lambda$2(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (!StringsKt.startsWith$default(it, "- ", false, 2, (Object) null)) {
                it = "- " + StringsKt.trim((CharSequence) StringsKt.removePrefix(StringsKt.removePrefix(it, (CharSequence) "-"), (CharSequence) ProxyConfig.MATCH_ALL_SCHEMES)).toString();
            }
            return it;
        }

        /* JADX WARN: Code duplicated, block: B:50:0x00c1  */
        public final AppRunKind kind(TaskState end, RunOutcome outcome, List<ActionLine> lines, ToolIndex tools) {
            int i;
            int i2;
            boolean z;
            Intrinsics.checkNotNullParameter(end, "end");
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            Intrinsics.checkNotNullParameter(lines, "lines");
            Intrinsics.checkNotNullParameter(tools, "tools");
            List<ActionLine> list = lines;
            boolean z2 = list instanceof Collection;
            int i3 = 0;
            if (z2 && list.isEmpty()) {
                i = 0;
            } else {
                i = 0;
                for (ActionLine actionLine : list) {
                    if (actionLine.getError() != null || Intrinsics.areEqual((Object) actionLine.getChanged(), (Object) false)) {
                        i++;
                        if (i < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            }
            if (z2 && list.isEmpty()) {
                i2 = 0;
            } else {
                Iterator<T> it = list.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (tools.verb(((ActionLine) it.next()).getTool()) == Verb.Back && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            boolean z3 = lines.size() >= 3 && (i >= 2 || i2 >= 2);
            if (!(end instanceof TaskState.Succeeded) || (outcome != RunOutcome.Partial && outcome != RunOutcome.NotPossible)) {
                if (end instanceof TaskState.Failed) {
                    TaskState.Failed failed = (TaskState.Failed) end;
                    z = failed.getKind() == FailKind.GaveUp || failed.getKind() == FailKind.StepLimit || failed.getKind() == FailKind.TokenLimit;
                }
            }
            if (!LearnGate.INSTANCE.done(end, outcome)) {
                if (!z || lines.size() < 3) {
                    return null;
                }
                return AppRunKind.NotDone;
            }
            if (z3) {
                return AppRunKind.Bumpy;
            }
            if (!z2 || !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                int i4 = 0;
                while (it2.hasNext()) {
                    if ((((ActionLine) it2.next()).getError() == null) && (i4 = i4 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                i3 = i4;
            }
            if (i3 >= 5) {
                return AppRunKind.Done;
            }
            return null;
        }

        public final List<KnowledgeEntry> touched(List<? extends RunEvent> events, ToolIndex tools, KnowledgeStore knowledge) {
            Intrinsics.checkNotNullParameter(events, "events");
            Intrinsics.checkNotNullParameter(tools, "tools");
            Intrinsics.checkNotNullParameter(knowledge, "knowledge");
            List listOf$default = ActionDigest.of$default(ActionDigest.INSTANCE, events, tools, 0, 4, null);
            ArrayList arrayList = new ArrayList();
            Iterator it = listOf$default.iterator();
            while (it.hasNext()) {
                String where = ((ActionLine) it.next()).getWhere();
                if (where != null) {
                    arrayList.add(where);
                }
            }
            List listDistinct = CollectionsKt.distinct(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listDistinct.iterator();
            while (it2.hasNext()) {
                KnowledgeEntry knowledgeEntryByPackage = knowledge.byPackage((String) it2.next());
                if (knowledgeEntryByPackage == null || knowledgeEntryByPackage.getSurface() != Surface.Android) {
                    knowledgeEntryByPackage = null;
                }
                if (knowledgeEntryByPackage != null) {
                    arrayList2.add(knowledgeEntryByPackage);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (hashSet.add(((KnowledgeEntry) obj).getName())) {
                    arrayList3.add(obj);
                }
            }
            return arrayList3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean valid(String facts, ToolIndex tools) {
            String str = facts;
            List<String> listLines = StringsKt.lines(str);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLines) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.isEmpty() || arrayList2.size() > 12 || facts.length() > 1500) {
                return false;
            }
            ArrayList<String> arrayList3 = arrayList2;
            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                for (String str2 : arrayList3) {
                    if (!StringsKt.startsWith$default(str2, "- ", false, 2, (Object) null) || str2.length() <= 4) {
                        return false;
                    }
                }
            }
            Iterator it = Regex.findAll$default(AppKnowledgeDrafter.TOOL_MENTION, str, 0, 2, null).iterator();
            while (it.hasNext()) {
                if (!tools.getNames().contains(((MatchResult) it.next()).getGroupValues().get(1))) {
                    return false;
                }
            }
            return SensitiveFilter.INSTANCE.hit(facts) == null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PROMPT_delegate$lambda$6() {
        return Prompts.INSTANCE.role("app_knowledge");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String INPUT_delegate$lambda$7() {
        return Prompts.INSTANCE.role("app_knowledge_input");
    }
}
