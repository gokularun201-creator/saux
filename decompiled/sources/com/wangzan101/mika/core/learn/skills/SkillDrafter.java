package com.wangzan101.mika.core.learn.skills;

import com.wangzan101.mika.core.learn.knowledge.FrontMatter;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalogKt;
import com.wangzan101.mika.core.learn.knowledge.GuideInfo;
import com.wangzan101.mika.core.learn.memory.SensitiveFilter;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.safety.verify.AnswerSource;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SkillDrafter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0002J$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/learn/skills/SkillDrafter;", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;)V", "draft", "Lcom/wangzan101/mika/core/learn/skills/DraftResult;", "input", "Lcom/wangzan101/mika/core/learn/skills/DraftInput;", "existing", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;", "catalog", "Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "(Lcom/wangzan101/mika/core/learn/skills/DraftInput;Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "existingSkills", "", "typedTexts", "", "events", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "catalogDigits", "", "request", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillDrafter {
    public static final int MAX_CHARS = 4000;
    private final ChatModel model;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> SECTIONS = CollectionsKt.listOf((Object[]) new String[]{"入口", "步骤", "容易出错的地方", "怎样算办成", "什么时候停下交给用户"});
    private static final Regex TOOL_MENTION = new Regex("`([a-z][a-z0-9_]*)`");
    private static final Regex SCRIPT_PATH = new Regex("[A-Za-z0-9_./-]*scripts/[A-Za-z0-9_./-]+\\.(?:py|mjs|js|sh)(?![A-Za-z0-9_])");
    private static final Lazy<String> PROMPT$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.learn.skills.SkillDrafter$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SkillDrafter.PROMPT_delegate$lambda$23();
        }
    });

    /* JADX INFO: renamed from: com.wangzan101.mika.core.learn.skills.SkillDrafter$draft$1, reason: invalid class name */
    /* JADX INFO: compiled from: SkillDrafter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.learn.skills.SkillDrafter", f = "SkillDrafter.kt", i = {0, 0, 0, 0, 0}, l = {195}, m = "draft", n = {"input", "existing", "catalog", "literals", "keepDigits"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SkillDrafter.this.draft(null, null, null, this);
        }
    }

    public SkillDrafter(ChatModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object draft(DraftInput draftInput, PersonalSkills personalSkills, GuideCatalog guideCatalog, Continuation<? super DraftResult> continuation) {
        AnonymousClass1 anonymousClass1;
        Set<String> setPlus;
        DraftInput draftInput2;
        Object obj;
        Set<String> set;
        String replacesDraftOf;
        Map.Entry entry;
        String strFingerprint;
        String markdown;
        PersonalSkill personalSkill;
        String name;
        Object next;
        PersonalSkills personalSkills2 = personalSkills;
        GuideCatalog guideCatalog2 = guideCatalog;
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
        Object obj2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj2);
                setPlus = SetsKt.plus((Set) SkillRedactor.INSTANCE.literals(draftInput.getGoal(), CollectionsKt.emptyList()), (Iterable) SkillRedactor.INSTANCE.textLiterals(typedTexts(draftInput.getEvents(), draftInput.getTools())));
                Set<String> setCatalogDigits = catalogDigits(guideCatalog2);
                String str = SkillRedactor.INSTANCE.scrubNumbers(SkillRedactor.INSTANCE.redact(request(draftInput), setPlus), setCatalogDigits) + StringUtils.LF + existingSkills(personalSkills2);
                ChatModel chatModel = this.model;
                String prompt = INSTANCE.getPROMPT();
                List<Message> listListOf = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(str)), Author.Mika, false, 8, null));
                List<ToolSpec> listEmptyList = CollectionsKt.emptyList();
                draftInput2 = draftInput;
                anonymousClass1.L$0 = draftInput2;
                anonymousClass1.L$1 = personalSkills2;
                anonymousClass1.L$2 = guideCatalog2;
                anonymousClass1.L$3 = setPlus;
                anonymousClass1.L$4 = setCatalogDigits;
                anonymousClass1.label = 1;
                Object objComplete = chatModel.complete(prompt, listListOf, listEmptyList, anonymousClass1);
                if (objComplete == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objComplete;
                set = setCatalogDigits;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                set = (Set) anonymousClass1.L$4;
                Set<String> set2 = (Set) anonymousClass1.L$3;
                guideCatalog2 = (GuideCatalog) anonymousClass1.L$2;
                PersonalSkills personalSkills3 = (PersonalSkills) anonymousClass1.L$1;
                DraftInput draftInput3 = (DraftInput) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj2);
                draftInput2 = draftInput3;
                obj = obj2;
                setPlus = set2;
                personalSkills2 = personalSkills3;
            }
            ModelReply modelReply = (ModelReply) obj;
            SkillRedactor skillRedactor = SkillRedactor.INSTANCE;
            Companion companion = INSTANCE;
            List<Part> parts = modelReply.getParts();
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : parts) {
                if (obj3 instanceof Part.Text) {
                    arrayList.add(obj3);
                }
            }
            String strRedact = skillRedactor.redact(companion.stripFence(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.skills.SkillDrafter$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return SkillDrafter.draft$lambda$0((Part.Text) obj4);
                }
            }, 30, null)), setPlus);
            if (SensitiveFilter.INSTANCE.hit(strRedact) != null) {
                return new DraftResult.Dropped("sensitive");
            }
            Object obj4 = FrontMatter.INSTANCE.parse(strRedact).getFirst().get("updates");
            String str2 = obj4 instanceof String ? (String) obj4 : null;
            if (str2 == null || (replacesDraftOf = StringsKt.trim((CharSequence) str2).toString()) == null || replacesDraftOf.length() <= 0) {
                replacesDraftOf = null;
            }
            String strWithoutField = PersonalSkills.INSTANCE.withoutField(SkillRedactor.INSTANCE.scrubNumbers(strRedact, set), "updates");
            String strValidate = INSTANCE.validate(strWithoutField, draftInput2.getToolNames(), ToolIndex.nameOf$default(draftInput2.getTools(), Verb.RunBundledScript, null, 2, null), guideCatalog2.runnableScripts());
            if (strValidate != null) {
                return new DraftResult.Dropped(strValidate);
            }
            Object obj5 = FrontMatter.INSTANCE.parse(strWithoutField).getFirst().get("name");
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
            String str3 = (String) obj5;
            if (replacesDraftOf != null) {
                Iterator<T> it = personalSkills2.drafts().entrySet().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((PersonalSkill) ((Map.Entry) next).getValue()).getName(), replacesDraftOf));
                entry = (Map.Entry) next;
            } else {
                entry = null;
            }
            if (entry != null) {
                replacesDraftOf = ((PersonalSkill) entry.getValue()).getReplacesDraftOf();
            } else if (replacesDraftOf == null || personalSkills2.get(replacesDraftOf) == null) {
                replacesDraftOf = null;
            }
            if (entry == null && replacesDraftOf == null) {
                if (personalSkills2.get(str3) == null) {
                    List<PersonalSkill> listPending = personalSkills2.pending();
                    if (!(listPending instanceof Collection) || !listPending.isEmpty()) {
                        Iterator<T> it2 = listPending.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual(((PersonalSkill) it2.next()).getName(), str3)) {
                            }
                        }
                    }
                    List<GuideInfo> items = guideCatalog2.getItems();
                    if (!(items instanceof Collection) || !items.isEmpty()) {
                        Iterator<T> it3 = items.iterator();
                        while (it3.hasNext()) {
                            if (Intrinsics.areEqual(((GuideInfo) it3.next()).getName(), str3)) {
                            }
                        }
                    }
                }
                return new DraftResult.Dropped("name_taken");
            }
            String str4 = (entry == null || (personalSkill = (PersonalSkill) entry.getValue()) == null || (name = personalSkill.getName()) == null) ? replacesDraftOf == null ? str3 : replacesDraftOf : name;
            String strWithField = PersonalSkills.INSTANCE.withField(PersonalSkills.INSTANCE.withName(strWithoutField, str4), "learned_from", draftInput2.getRunId());
            SkillStatus skillStatus = SkillStatus.pending;
            String runId = draftInput2.getRunId();
            RunEvent runEvent = (RunEvent) CollectionsKt.lastOrNull((List) draftInput2.getEvents());
            long atMs = runEvent != null ? runEvent.getAtMs() : 0L;
            List listEmptyList2 = CollectionsKt.emptyList();
            if (replacesDraftOf != null) {
                PersonalSkill personalSkill2 = personalSkills2.get(replacesDraftOf);
                strFingerprint = (personalSkill2 == null || (markdown = personalSkill2.getMarkdown()) == null) ? null : PersonalSkills.INSTANCE.fingerprint(markdown);
            } else {
                strFingerprint = null;
            }
            return new DraftResult.Draft(new PersonalSkill(str4, strWithField, skillStatus, runId, replacesDraftOf, atMs, listEmptyList2, strFingerprint, null, 256, null), replacesDraftOf, entry != null ? (String) entry.getKey() : null);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return new DraftResult.Dropped("model_error");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence draft$lambda$0(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final String existingSkills(PersonalSkills existing) {
        List<PersonalSkill> listPlus = CollectionsKt.plus((Collection) CollectionsKt.sortedWith(existing.list(), new Comparator() { // from class: com.wangzan101.mika.core.learn.skills.SkillDrafter$existingSkills$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((PersonalSkill) t).getName(), ((PersonalSkill) t2).getName());
            }
        }), (Iterable) CollectionsKt.sortedWith(existing.pending(), new Comparator() { // from class: com.wangzan101.mika.core.learn.skills.SkillDrafter$existingSkills$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((PersonalSkill) t).getName(), ((PersonalSkill) t2).getName());
            }
        }));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
        for (PersonalSkill personalSkill : listPlus) {
            Map<String, Object> first = FrontMatter.INSTANCE.parse(personalSkill.getMarkdown()).getFirst();
            String name = personalSkill.getName();
            Object obj = first.get("display");
            String name2 = obj instanceof String ? (String) obj : null;
            if (name2 == null) {
                name2 = personalSkill.getName();
            }
            Object obj2 = first.get("description");
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (str == null) {
                str = "";
            }
            arrayList.add("- " + name + "(" + name2 + "):" + str);
        }
        ArrayList arrayList2 = arrayList;
        return "已有的个人技能(含待用户确认的草稿):" + (arrayList2.isEmpty() ? "无" : StringUtils.LF + CollectionsKt.joinToString$default(arrayList2, StringUtils.LF, null, null, 0, null, null, 62, null));
    }

    private final List<String> typedTexts(List<? extends RunEvent> events, ToolIndex tools) {
        String contentOrNull;
        ArrayList arrayList = new ArrayList();
        for (Object obj : events) {
            if (obj instanceof RunEvent.ModelReply) {
                arrayList.add(obj);
            }
        }
        ArrayList<RunEvent.ModelReply> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (tools.verb(((RunEvent.ModelReply) obj2).getTool()) == Verb.TypeText) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (RunEvent.ModelReply modelReply : arrayList2) {
            String str = null;
            try {
                Json.Companion companion = Json.INSTANCE;
                String argsJson = modelReply.getArgsJson();
                if (argsJson != null) {
                    JsonElement toJsonElement = companion.parseToJsonElement(argsJson);
                    JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                    JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "text") : null;
                    JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                    if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null && !Intrinsics.areEqual(contentOrNull, "***")) {
                        str = contentOrNull;
                    }
                }
            } catch (Exception unused) {
            }
            if (str != null) {
                arrayList3.add(str);
            }
        }
        return arrayList3;
    }

    private final Set<String> catalogDigits(GuideCatalog catalog) {
        List<GuideInfo> items = catalog.getItems();
        ArrayList<GuideInfo> arrayList = new ArrayList();
        for (Object obj : items) {
            if (!Intrinsics.areEqual(((GuideInfo) obj).getKind(), GuideCatalogKt.PERSONAL_KIND)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (GuideInfo guideInfo : arrayList) {
            CollectionsKt.addAll(arrayList2, CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{guideInfo.getName(), guideInfo.getDisplay()}), (Iterable) guideInfo.getAliases()));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList3, SequencesKt.toList(SequencesKt.map(Regex.findAll$default(new Regex("\\d{2,}"), SkillRedactor.INSTANCE.norm((String) it.next()), 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.learn.skills.SkillDrafter$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SkillDrafter.catalogDigits$lambda$19$lambda$18((MatchResult) obj2);
                }
            })));
        }
        return CollectionsKt.toSet(arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String catalogDigits$lambda$19$lambda$18(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return m.getValue();
    }

    private final String request(DraftInput input) {
        StringBuilder sb = new StringBuilder();
        sb.append("运行编号:" + input.getRunId()).append('\n');
        sb.append("目标:" + input.getGoal()).append('\n');
        sb.append("最终回答:" + input.getAnswer()).append('\n');
        if (!input.getSources().isEmpty()) {
            sb.append("回答的来源:\n");
            for (AnswerSource answerSource : input.getSources()) {
                int step = answerSource.getStep();
                String kind = answerSource.getKind();
                String place = answerSource.getPlace();
                String str = "";
                if (place == null) {
                    place = "";
                }
                String title = answerSource.getTitle();
                String str2 = title != null ? "「" + title + "」" : null;
                if (str2 != null) {
                    str = str2;
                }
                sb.append("- 第 " + step + " 步 " + kind + StringUtils.SPACE + place + str).append('\n');
            }
        }
        sb.append("动作清单:\n");
        sb.append(ActionDigest.INSTANCE.render(ActionDigest.of$default(ActionDigest.INSTANCE, input.getEvents(), input.getTools(), 0, 4, null))).append("\n可用工具:");
        sb.append(CollectionsKt.joinToString$default(CollectionsKt.sorted(input.getToolNames()), ", ", null, null, 0, null, null, 62, null));
        return sb.toString();
    }

    /* JADX INFO: compiled from: SkillDrafter.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J8\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\fR\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/learn/skills/SkillDrafter$Companion;", "", "<init>", "()V", "stripFence", "", "text", "MAX_CHARS", "", "validate", "md", "toolNames", "", "scriptTool", "runnableScripts", "SECTIONS", "", "getSECTIONS", "()Ljava/util/List;", "TOOL_MENTION", "Lkotlin/text/Regex;", "SCRIPT_PATH", "PROMPT", "getPROMPT", "()Ljava/lang/String;", "PROMPT$delegate", "Lkotlin/Lazy;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String stripFence(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            String string = StringsKt.trim((CharSequence) text).toString();
            return !StringsKt.startsWith$default(string, "```", false, 2, (Object) null) ? string : StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.substringAfter$default(string, '\n', (String) null, 2, (Object) null), (CharSequence) "```")).toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String validate$default(Companion companion, String str, Set set, String str2, Set set2, int i, Object obj) {
            if ((i & 8) != 0) {
                set2 = SetsKt.emptySet();
            }
            return companion.validate(str, set, str2, set2);
        }

        public final String validate(String md, Set<String> toolNames, String scriptTool, Set<String> runnableScripts) {
            Intrinsics.checkNotNullParameter(md, "md");
            Intrinsics.checkNotNullParameter(toolNames, "toolNames");
            Intrinsics.checkNotNullParameter(runnableScripts, "runnableScripts");
            Pair<Map<String, Object>, String> pair = FrontMatter.INSTANCE.parse(md);
            Map<String, Object> mapComponent1 = pair.component1();
            String strComponent2 = pair.component2();
            Object obj = mapComponent1.get("name");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null || !PersonalSkills.INSTANCE.getNAME().matches(str)) {
                return "invalid_name";
            }
            Object obj2 = mapComponent1.get("description");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (str2 == null || StringsKt.isBlank(str2)) {
                return "missing_description";
            }
            List<String> listLines = StringsKt.lines(strComponent2);
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : listLines) {
                if (StringsKt.startsWith$default((String) obj3, "## ", false, 2, (Object) null)) {
                    arrayList.add(obj3);
                }
            }
            ArrayList arrayList2 = arrayList;
            List<String> sections = getSECTIONS();
            if (!(sections instanceof Collection) || !sections.isEmpty()) {
                for (String str3 : sections) {
                    ArrayList arrayList3 = arrayList2;
                    if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
                        return "missing_section";
                    }
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        if (StringsKt.startsWith$default(StringsKt.trim((CharSequence) StringsKt.removePrefix((String) it.next(), (CharSequence) "## ")).toString(), str3, false, 2, (Object) null)) {
                        }
                    }
                    return "missing_section";
                }
            }
            if (md.length() > 4000) {
                return "too_long";
            }
            String str4 = md;
            Iterator it2 = Regex.findAll$default(SkillDrafter.TOOL_MENTION, str4, 0, 2, null).iterator();
            while (it2.hasNext()) {
                if (!toolNames.contains(((MatchResult) it2.next()).getGroupValues().get(1))) {
                    return "unknown_tool";
                }
            }
            if (scriptTool != null) {
                Iterator it3 = Regex.findAll$default(SkillDrafter.TOOL_MENTION, str4, 0, 2, null).iterator();
                while (it3.hasNext()) {
                    if (Intrinsics.areEqual(((MatchResult) it3.next()).getGroupValues().get(1), scriptTool)) {
                        List list = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(SkillDrafter.SCRIPT_PATH, str4, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.learn.skills.SkillDrafter$Companion$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return SkillDrafter.Companion.validate$lambda$5((MatchResult) obj4);
                            }
                        }));
                        if (!list.isEmpty()) {
                            List list2 = list;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it4 = list2.iterator();
                                while (it4.hasNext()) {
                                    if (!validate$runnable(runnableScripts, (String) it4.next())) {
                                        return "unrunnable_script";
                                    }
                                }
                                break;
                            }
                            break;
                        }
                        return "unrunnable_script";
                    }
                }
            }
            if (SensitiveFilter.INSTANCE.hit(md) != null) {
                return "sensitive";
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String validate$lambda$5(MatchResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getValue();
        }

        private static final boolean validate$runnable(Set<String> set, String str) {
            Set<String> set2 = set;
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                return false;
            }
            for (String str2 : set2) {
                if (Intrinsics.areEqual(str2, str) || StringsKt.endsWith$default(str2, "/" + str, false, 2, (Object) null)) {
                    return true;
                }
            }
            return false;
        }

        public final List<String> getSECTIONS() {
            return SkillDrafter.SECTIONS;
        }

        public final String getPROMPT() {
            return (String) SkillDrafter.PROMPT$delegate.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PROMPT_delegate$lambda$23() {
        return Prompts.INSTANCE.role("skill_draft");
    }
}
