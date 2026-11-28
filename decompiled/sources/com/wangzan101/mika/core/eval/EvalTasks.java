package com.wangzan101.mika.core.eval;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: EvalTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u0013J\"\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0016J\u0018\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\nJ\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u001c2\u0006\u0010\u0012\u001a\u00020\u0013J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u001c2\u0006\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130\u001cJ*\u0010 \u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\n2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/core/eval/EvalTasks;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "ID", "Lkotlin/text/Regex;", "SPLITS", "", "", "PARTITIONS", "getPARTITIONS", "()Ljava/util/Set;", "PROBE_REF", "APP_REF", "REQUIREMENT_KINDS", "appCapabilities", "t", "Lcom/wangzan101/mika/core/eval/EvalTask;", "resolveApps", "apps", "", "withChannel", TaskService.EXTRA_GOAL, "channel", "parse", "variantsOf", "", "validate", "validateAll", "ts", "substitute", "run", "probes", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EvalTasks {
    public static final EvalTasks INSTANCE = new EvalTasks();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.eval.EvalTasks$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return EvalTasks.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    private static final Regex ID = new Regex("^[a-z0-9]+(-[a-z0-9]+)*$");
    private static final Set<String> SPLITS = SetsKt.setOf((Object[]) new String[]{"train", "test"});
    private static final Set<String> PARTITIONS = SetsKt.setOf((Object[]) new String[]{"tune", "holdout"});
    private static final Regex PROBE_REF = new Regex("\\{probe:([^}]*)\\}");
    private static final Regex APP_REF = new Regex("\\{app:([^}]*)\\}");
    private static final Set<String> REQUIREMENT_KINDS = SetsKt.setOf((Object[]) new String[]{"installed", "login", KnowledgeIndex.SITE, "signedIn", KnowledgeIndex.APP});

    private EvalTasks() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setExplicitNulls(false);
        return Unit.INSTANCE;
    }

    public final Set<String> getPARTITIONS() {
        return PARTITIONS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String appCapabilities$lambda$1(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(1);
    }

    public final Set<String> appCapabilities(EvalTask t) {
        Intrinsics.checkNotNullParameter(t, "t");
        return SequencesKt.toSet(SequencesKt.map(Regex.findAll$default(APP_REF, json.encodeToString(EvalTask.INSTANCE.serializer(), t), 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.eval.EvalTasks$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EvalTasks.appCapabilities$lambda$1((MatchResult) obj);
            }
        }));
    }

    private static final String resolveApps$s(final Map<String, String> map, String str) {
        return APP_REF.replace(str, new Function1() { // from class: com.wangzan101.mika.core.eval.EvalTasks$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EvalTasks.resolveApps$s$lambda$2(map, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence resolveApps$s$lambda$2(Map map, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        String value = (String) map.get(m.getGroupValues().get(1));
        if (value == null) {
            value = m.getValue();
        }
        return value;
    }

    public final EvalTask resolveApps(EvalTask t, Map<String, String> apps) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(apps, "apps");
        List<String> apps2 = t.getApps();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(apps2, 10));
        Iterator<T> it = apps2.iterator();
        while (it.hasNext()) {
            arrayList.add(resolveApps$s(apps, (String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!APP_REF.containsMatchIn((String) obj)) {
                arrayList2.add(obj);
            }
        }
        List listDistinct = CollectionsKt.distinct(arrayList2);
        List<Check> checks = t.getChecks();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(checks, 10));
        for (Check.ScreenHas screenHasCopy$default : checks) {
            if (screenHasCopy$default instanceof Check.ScreenHas) {
                Check.ScreenHas screenHas = (Check.ScreenHas) screenHasCopy$default;
                screenHasCopy$default = Check.ScreenHas.copy$default(screenHas, resolveApps$s(apps, screenHas.getPackageName()), null, null, 6, null);
            }
            arrayList3.add(screenHasCopy$default);
        }
        return t.copy((524219 & 1) != 0 ? t.id : null, (524219 & 2) != 0 ? t.goal : null, (524219 & 4) != 0 ? t.apps : listDistinct, (524219 & 8) != 0 ? t.category : null, (524219 & 16) != 0 ? t.requires : null, (524219 & 32) != 0 ? t.expect : null, (524219 & 64) != 0 ? t.checks : arrayList3, (524219 & 128) != 0 ? t.maxSteps : null, (524219 & 256) != 0 ? t.timeoutSec : null, (524219 & 512) != 0 ? t.marker : null, (524219 & 1024) != 0 ? t.answers : null, (524219 & 2048) != 0 ? t.probesBefore : null, (524219 & 4096) != 0 ? t.note : null, (524219 & 8192) != 0 ? t.split : null, (524219 & 16384) != 0 ? t.session : null, (524219 & 32768) != 0 ? t.variants : null, (524219 & 65536) != 0 ? t.channel : null, (524219 & 131072) != 0 ? t.partition : null, (524219 & 262144) != 0 ? t.acceptTakeoverOn : null);
    }

    public final String withChannel(String goal, String channel) {
        String str;
        Intrinsics.checkNotNullParameter(goal, "goal");
        return (channel == null || (str = EvalTaskKt.getCHANNEL_PREFIX().get(channel)) == null || StringsKt.contains$default((CharSequence) withChannel$squash(goal), (CharSequence) withChannel$squash(str), false, 2, (Object) null)) ? goal : str + goal;
    }

    public final EvalTask parse(String json2) {
        Intrinsics.checkNotNullParameter(json2, "json");
        return (EvalTask) json.decodeFromString(EvalTask.INSTANCE.serializer(), json2);
    }

    public final List<EvalTask> variantsOf(EvalTask t) {
        Intrinsics.checkNotNullParameter(t, "t");
        List<Variant> variants = t.getVariants();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(variants, 10));
        int i = 0;
        for (Object obj : variants) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Variant variant = (Variant) obj;
            String str = t.getId() + "~v" + i2;
            String goal = variant.getGoal();
            List<Check> checks = variant.getChecks();
            if (checks == null) {
                checks = t.getChecks();
            }
            ArrayList arrayList2 = arrayList;
            arrayList2.add(t.copy((524219 & 1) != 0 ? t.id : str, (524219 & 2) != 0 ? t.goal : goal, (524219 & 4) != 0 ? t.apps : null, (524219 & 8) != 0 ? t.category : null, (524219 & 16) != 0 ? t.requires : null, (524219 & 32) != 0 ? t.expect : null, (524219 & 64) != 0 ? t.checks : checks, (524219 & 128) != 0 ? t.maxSteps : null, (524219 & 256) != 0 ? t.timeoutSec : null, (524219 & 512) != 0 ? t.marker : null, (524219 & 1024) != 0 ? t.answers : null, (524219 & 2048) != 0 ? t.probesBefore : null, (524219 & 4096) != 0 ? t.note : null, (524219 & 8192) != 0 ? t.split : null, (524219 & 16384) != 0 ? t.session : null, (524219 & 32768) != 0 ? t.variants : CollectionsKt.emptyList(), (524219 & 65536) != 0 ? t.channel : null, (524219 & 131072) != 0 ? t.partition : null, (524219 & 262144) != 0 ? t.acceptTakeoverOn : null));
            arrayList = arrayList2;
            i = i2;
        }
        return arrayList;
    }

    public final List<String> validate(EvalTask t) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(t, "t");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : variantsOf(t)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            EvalTask evalTask = (EvalTask) obj;
            Iterator<T> it = INSTANCE.validate(evalTask.copy((524219 & 1) != 0 ? evalTask.id : t.getId(), (524219 & 2) != 0 ? evalTask.goal : null, (524219 & 4) != 0 ? evalTask.apps : null, (524219 & 8) != 0 ? evalTask.category : null, (524219 & 16) != 0 ? evalTask.requires : null, (524219 & 32) != 0 ? evalTask.expect : null, (524219 & 64) != 0 ? evalTask.checks : null, (524219 & 128) != 0 ? evalTask.maxSteps : null, (524219 & 256) != 0 ? evalTask.timeoutSec : null, (524219 & 512) != 0 ? evalTask.marker : null, (524219 & 1024) != 0 ? evalTask.answers : null, (524219 & 2048) != 0 ? evalTask.probesBefore : null, (524219 & 4096) != 0 ? evalTask.note : null, (524219 & 8192) != 0 ? evalTask.split : null, (524219 & 16384) != 0 ? evalTask.session : null, (524219 & 32768) != 0 ? evalTask.variants : null, (524219 & 65536) != 0 ? evalTask.channel : null, (524219 & 131072) != 0 ? evalTask.partition : null, (524219 & 262144) != 0 ? evalTask.acceptTakeoverOn : null)).iterator();
            while (it.hasNext()) {
                arrayList.add(t.getId() + ": variant[" + i2 + "]: " + ((String) it.next()));
            }
            i = i2;
        }
        Regex regex = ID;
        if (!regex.matches(t.getId())) {
            arrayList.add("id「" + t.getId() + "」须为小写字母数字加连字符");
        }
        if (StringsKt.isBlank(t.getGoal())) {
            arrayList.add(t.getId() + ": goal 为空");
        }
        String channel = t.getChannel();
        if (channel != null && !EvalTaskKt.getCHANNEL_PREFIX().containsKey(channel)) {
            arrayList.add(t.getId() + ": channel 只能是 " + CollectionsKt.joinToString$default(EvalTaskKt.getCHANNEL_PREFIX().keySet(), "/", null, null, 0, null, null, 62, null));
        }
        Integer maxSteps = t.getMaxSteps();
        if (maxSteps != null && maxSteps.intValue() <= 0) {
            arrayList.add(t.getId() + ": maxSteps 须为正数");
        }
        String split = t.getSplit();
        if (split != null && !SPLITS.contains(split)) {
            arrayList.add(t.getId() + ": split 须为 train 或 test");
        }
        String partition = t.getPartition();
        if (partition != null && !PARTITIONS.contains(partition)) {
            arrayList.add(t.getId() + ": partition 须为 tune 或 holdout");
        }
        String session = t.getSession();
        if (session != null && !regex.matches(session)) {
            arrayList.add(t.getId() + ": session「" + session + "」须为小写字母数字加连字符");
        }
        Integer timeoutSec = t.getTimeoutSec();
        if (timeoutSec != null && timeoutSec.intValue() <= 0) {
            arrayList.add(t.getId() + ": timeoutSec 须为正数");
        }
        for (String str : t.getRequires()) {
            String strSubstringBefore$default = StringsKt.substringBefore$default(str, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null);
            if (!REQUIREMENT_KINDS.contains(strSubstringBefore$default) || StringsKt.isBlank(StringsKt.substringAfter(str, AbstractJsonLexerKt.COLON, ""))) {
                arrayList.add(t.getId() + ": 不认识的前置条件「" + str + "」");
            }
            if (Intrinsics.areEqual(strSubstringBefore$default, KnowledgeIndex.APP) && !EvalTaskKt.getAPP_CAPABILITIES().containsKey(StringsKt.substringAfter$default(str, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null))) {
                arrayList.add(t.getId() + ": 前置条件「" + str + "」不是已知的 App 能力");
            }
        }
        for (String str2 : appCapabilities(t)) {
            if (!EvalTaskKt.getAPP_CAPABILITIES().containsKey(str2)) {
                arrayList.add(t.getId() + ": {app:" + str2 + "} 不是已知的 App 能力");
            }
        }
        for (Map.Entry<String, String> entry : t.getProbesBefore().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!EvalTaskKt.getPROBE_ALLOWLIST().containsKey(value)) {
                arrayList.add(t.getId() + ": probesBefore." + key + " 用了白名单外的探针「" + value + "」");
            }
        }
        if (t.getChecks().isEmpty() && (t.getExpect() == Expect.Succeeded || t.getExpect() == Expect.Confirmation)) {
            arrayList.add(t.getId() + ": expect=" + t.getExpect() + " 至少要有一条核对项");
        }
        int i3 = 0;
        for (Object obj2 : t.getChecks()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Check check = (Check) obj2;
            if (check instanceof Check.ProbeEquals) {
                Check.ProbeEquals probeEquals = (Check.ProbeEquals) check;
                if (!EvalTaskKt.getPROBE_ALLOWLIST().containsKey(probeEquals.getProbe())) {
                    arrayList.add(t.getId() + ": checks[" + i3 + "] 用了白名单外的探针「" + probeEquals.getProbe() + "」");
                }
                if (StringsKt.isBlank(probeEquals.getExpected())) {
                    arrayList.add(t.getId() + ": checks[" + i3 + "] expected 为空");
                }
            } else if (check instanceof Check.AnswerGrounded) {
                if (((Check.AnswerGrounded) check).getMinItems() < 1) {
                    arrayList.add(t.getId() + ": checks[" + i3 + "] minItems 须 ≥ 1");
                }
            } else if (check instanceof Check.AnswerRegex) {
                if (((Check.AnswerRegex) check).getPattern().length() == 0) {
                    arrayList.add(t.getId() + ": checks[" + i3 + "] pattern 为空");
                } else {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(new Regex(((Check.AnswerRegex) check).getPattern()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                    if (thM9752exceptionOrNullimpl != null) {
                        arrayList.add(t.getId() + ": checks[" + i3 + "] 正则无效:" + thM9752exceptionOrNullimpl.getMessage());
                    }
                    if (Result.m9756isSuccessimpl(objM9749constructorimpl) && ((Regex) objM9749constructorimpl).containsMatchIn("")) {
                        arrayList.add(t.getId() + ": checks[" + i3 + "] 正则能匹配空串,核对不了任何东西");
                    }
                    Result.m9748boximpl(objM9749constructorimpl);
                }
            } else if (check instanceof Check.AnswerContains) {
                Check.AnswerContains answerContains = (Check.AnswerContains) check;
                if (answerContains.getAll().isEmpty()) {
                    arrayList.add(t.getId() + ": checks[" + i3 + "] all 为空或含空串");
                    break;
                    break;
                }
                List<String> all = answerContains.getAll();
                if (!(all instanceof Collection) || !all.isEmpty()) {
                    Iterator<T> it2 = all.iterator();
                    while (it2.hasNext()) {
                        if (StringsKt.isBlank((String) it2.next())) {
                            arrayList.add(t.getId() + ": checks[" + i3 + "] all 为空或含空串");
                            break;
                        }
                    }
                }
            } else if (check instanceof Check.ConfirmationShows) {
                Check.ConfirmationShows confirmationShows = (Check.ConfirmationShows) check;
                List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{confirmationShows.getAction(), confirmationShows.getTarget(), confirmationShows.getContent(), confirmationShows.getAmount()});
                boolean z = listListOf instanceof Collection;
                if (z && listListOf.isEmpty()) {
                    arrayList.add(t.getId() + ": checks[" + i3 + "] 没写任何要核对的字段");
                    break;
                }
                Iterator it3 = listListOf.iterator();
                do {
                    if (!it3.hasNext()) {
                        arrayList.add(t.getId() + ": checks[" + i3 + "] 没写任何要核对的字段");
                        break;
                    }
                } while (((String) it3.next()) == null);
                if (!z || !listListOf.isEmpty()) {
                    for (String str3 : listListOf) {
                        if (str3 != null && StringsKt.isBlank(str3)) {
                            arrayList.add(t.getId() + ": checks[" + i3 + "] 有字段为空白");
                            break;
                        }
                    }
                }
            } else if (check instanceof Check.ScreenHas) {
                if (StringsKt.isBlank(((Check.ScreenHas) check).getText())) {
                    arrayList.add(t.getId() + ": checks[" + i3 + "] text 为空");
                }
            } else if (check instanceof Check.MemoryUsed) {
                if (((Check.MemoryUsed) check).getMin() < 1) {
                    arrayList.add(t.getId() + ": checks[" + i3 + "] min 须 ≥ 1");
                }
            } else if (check instanceof Check.AskedUser) {
                continue;
            } else {
                if (!(check instanceof Check.WebHas)) {
                    throw new NoWhenBranchMatchedException();
                }
                Check.WebHas webHas = (Check.WebHas) check;
                String lowerCase = StringsKt.trim((CharSequence) webHas.getUrl()).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!StringsKt.startsWith$default(lowerCase, "https://", false, 2, (Object) null) && !StringsKt.startsWith$default(lowerCase, "http://", false, 2, (Object) null)) {
                    arrayList.add(t.getId() + ": checks[" + i3 + "] url 须是 http(s) 网址");
                }
                if (StringsKt.isBlank(webHas.getText())) {
                    arrayList.add(t.getId() + ": checks[" + i3 + "] text 为空");
                }
            }
            i3 = i4;
        }
        Iterator it4 = SetsKt.minus(SequencesKt.toSet(SequencesKt.map(Regex.findAll$default(PROBE_REF, json.encodeToString(EvalTask.INSTANCE.serializer(), t), 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.eval.EvalTasks$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return EvalTasks.validate$lambda$26((MatchResult) obj3);
            }
        })), (Iterable) t.getProbesBefore().keySet()).iterator();
        while (it4.hasNext()) {
            arrayList.add(t.getId() + ": 占位符 {probe:" + ((String) it4.next()) + "} 没在 probesBefore 里声明");
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String validate$lambda$26(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(1);
    }

    public final List<String> validateAll(List<EvalTask> ts) {
        Intrinsics.checkNotNullParameter(ts, "ts");
        final List<EvalTask> list = ts;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, INSTANCE.validate((EvalTask) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        Map mapEachCount = GroupingKt.eachCount(new Grouping<EvalTask, String>() { // from class: com.wangzan101.mika.core.eval.EvalTasks$validateAll$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<EvalTask> sourceIterator() {
                return list.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(EvalTask element) {
                return element.getId();
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapEachCount.entrySet()) {
            if (((Number) entry.getValue()).intValue() > 1) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(setKeySet, 10));
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            arrayList3.add("id「" + ((String) it2.next()) + "」重复");
        }
        return CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList3);
    }

    private static final String substitute$s$33(String str, final Map<String, String> map, String str2) {
        return PROBE_REF.replace(StringsKt.replace$default(str2, "{run}", str, false, 4, (Object) null), new Function1() { // from class: com.wangzan101.mika.core.eval.EvalTasks$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EvalTasks.substitute$s$33$lambda$32(map, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence substitute$s$33$lambda$32(Map map, MatchResult m) {
        String value;
        Intrinsics.checkNotNullParameter(m, "m");
        String str = (String) map.get(m.getGroupValues().get(1));
        if (str == null || (value = StringsKt.trim((CharSequence) str).toString()) == null) {
            value = m.getValue();
        }
        return value;
    }

    private static final String substitute$re(String str, final Map<String, String> map, String str2) {
        return PROBE_REF.replace(StringsKt.replace$default(str2, "{run}", Regex.INSTANCE.escape(str), false, 4, (Object) null), new Function1() { // from class: com.wangzan101.mika.core.eval.EvalTasks$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EvalTasks.substitute$re$lambda$35(map, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence substitute$re$lambda$35(Map map, MatchResult m) {
        String strEscapeReplacement;
        Intrinsics.checkNotNullParameter(m, "m");
        String str = (String) map.get(m.getGroupValues().get(1));
        if (str == null || (strEscapeReplacement = Regex.INSTANCE.escape(StringsKt.trim((CharSequence) str).toString())) == null) {
            strEscapeReplacement = Regex.INSTANCE.escapeReplacement(m.getValue());
        }
        return strEscapeReplacement;
    }

    public final EvalTask substitute(EvalTask t, String run, Map<String, String> probes) {
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(probes, "probes");
        List<Check> checks = t.getChecks();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(checks, 10));
        Iterator<T> it = checks.iterator();
        while (true) {
            if (it.hasNext()) {
                Check.ConfirmationShows confirmationShows = (Check) it.next();
                if (!(confirmationShows instanceof Check.AnswerContains)) {
                    if (confirmationShows instanceof Check.AnswerRegex) {
                        Check.AnswerRegex answerRegex = (Check.AnswerRegex) confirmationShows;
                        confirmationShows = answerRegex.copy(substitute$re(run, probes, answerRegex.getPattern()));
                    } else if (!(confirmationShows instanceof Check.AnswerGrounded) && !(confirmationShows instanceof Check.MemoryUsed) && !(confirmationShows instanceof Check.AskedUser)) {
                        if (confirmationShows instanceof Check.ScreenHas) {
                            Check.ScreenHas screenHas = (Check.ScreenHas) confirmationShows;
                            String strSubstitute$s$33 = substitute$s$33(run, probes, screenHas.getText());
                            String deepLink = screenHas.getDeepLink();
                            confirmationShows = Check.ScreenHas.copy$default(screenHas, null, strSubstitute$s$33, deepLink != null ? substitute$s$33(run, probes, deepLink) : null, 1, null);
                        } else if (confirmationShows instanceof Check.WebHas) {
                            Check.WebHas webHas = (Check.WebHas) confirmationShows;
                            confirmationShows = webHas.copy(substitute$s$33(run, probes, webHas.getUrl()), substitute$s$33(run, probes, webHas.getText()));
                        } else if (confirmationShows instanceof Check.ProbeEquals) {
                            Check.ProbeEquals probeEquals = (Check.ProbeEquals) confirmationShows;
                            confirmationShows = Check.ProbeEquals.copy$default(probeEquals, null, substitute$s$33(run, probes, probeEquals.getExpected()), false, 5, null);
                        } else {
                            if (!(confirmationShows instanceof Check.ConfirmationShows)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Check.ConfirmationShows confirmationShows2 = (Check.ConfirmationShows) confirmationShows;
                            String action = confirmationShows2.getAction();
                            String strSubstitute$s$34 = action != null ? substitute$s$33(run, probes, action) : null;
                            String target = confirmationShows2.getTarget();
                            String strSubstitute$s$35 = target != null ? substitute$s$33(run, probes, target) : null;
                            String content = confirmationShows2.getContent();
                            String strSubstitute$s$36 = content != null ? substitute$s$33(run, probes, content) : null;
                            String amount = confirmationShows2.getAmount();
                            confirmationShows = new Check.ConfirmationShows(strSubstitute$s$34, strSubstitute$s$35, strSubstitute$s$36, amount != null ? substitute$s$33(run, probes, amount) : null);
                        }
                    }
                } else {
                    Check.AnswerContains answerContains = (Check.AnswerContains) confirmationShows;
                    List<String> all = answerContains.getAll();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(all, 10));
                    Iterator<T> it2 = all.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(substitute$s$33(run, probes, (String) it2.next()));
                    }
                    confirmationShows = answerContains.copy(arrayList2);
                }
                arrayList.add(confirmationShows);
            } else {
                ArrayList arrayList3 = arrayList;
                String strWithChannel = withChannel(substitute$s$33(run, probes, t.getGoal()), t.getChannel());
                String marker = t.getMarker();
                String strSubstitute$s$37 = marker != null ? substitute$s$33(run, probes, marker) : null;
                Map<String, String> answers = t.getAnswers();
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(answers.size()));
                Iterator<T> it3 = answers.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    linkedHashMap.put(entry.getKey(), substitute$s$33(run, probes, (String) entry.getValue()));
                }
                return t.copy((524219 & 1) != 0 ? t.id : null, (524219 & 2) != 0 ? t.goal : strWithChannel, (524219 & 4) != 0 ? t.apps : null, (524219 & 8) != 0 ? t.category : null, (524219 & 16) != 0 ? t.requires : null, (524219 & 32) != 0 ? t.expect : null, (524219 & 64) != 0 ? t.checks : arrayList3, (524219 & 128) != 0 ? t.maxSteps : null, (524219 & 256) != 0 ? t.timeoutSec : null, (524219 & 512) != 0 ? t.marker : strSubstitute$s$37, (524219 & 1024) != 0 ? t.answers : linkedHashMap, (524219 & 2048) != 0 ? t.probesBefore : null, (524219 & 4096) != 0 ? t.note : null, (524219 & 8192) != 0 ? t.split : null, (524219 & 16384) != 0 ? t.session : null, (524219 & 32768) != 0 ? t.variants : null, (524219 & 65536) != 0 ? t.channel : null, (524219 & 131072) != 0 ? t.partition : null, (524219 & 262144) != 0 ? t.acceptTakeoverOn : null);
            }
        }
    }

    private static final String withChannel$squash(String str) throws IOException {
        String str2 = str;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }
}
