package com.wangzan101.mika.core.general;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.BundledScripts;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalogKt;
import com.wangzan101.mika.core.learn.knowledge.GuideInfo;
import com.wangzan101.mika.core.learn.knowledge.GuideView;
import com.wangzan101.mika.core.learn.knowledge.ScriptState;
import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.core.learn.skills.PersonalSkills;
import com.wangzan101.mika.core.learn.skills.PluginSkillsKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: LookupTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a0\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0000\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002\u001a,\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0082@¢\u0006\u0002\u0010\u000f\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {SearchIntents.EXTRA_QUERY, "Lkotlinx/serialization/json/JsonObject;", "description", "", "FILE_PATH", "matches", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "kind", "among", "", "read", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LookupToolsKt {
    private static final JsonObject FILE_PATH = ToolDefKt.str$default("Optional relative path of an attachment listed in files, e.g. references/stations.md.", null, 2, null);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.general.LookupToolsKt$read$1, reason: invalid class name */
    /* JADX INFO: compiled from: LookupTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.general.LookupToolsKt", f = "LookupTools.kt", i = {0, 0, 0, 0, 0, 0}, l = {123}, m = "read", n = {"ctx", "among", "name", "file", "catalog", "runner"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return LookupToolsKt.read(null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecution matches(ToolContext toolContext, String str, String str2, Set<String> set) {
        GuideCatalog skills = toolContext.getConfig().getSkills();
        Intrinsics.checkNotNull(skills);
        final List listFind$default = GuideCatalog.find$default(skills, str, str2, 0, 0, set, 12, null);
        return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.general.LookupToolsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LookupToolsKt.matches$lambda$3(listFind$default, (JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit matches$lambda$3(List list, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        List<GuideInfo> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (GuideInfo guideInfo : list2) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "name", guideInfo.getName());
            JsonElementBuildersKt.put(jsonObjectBuilder, "display", guideInfo.getDisplay());
            JsonElementBuildersKt.put(jsonObjectBuilder, "kind", guideInfo.getKind());
            JsonElementBuildersKt.put(jsonObjectBuilder, "description", guideInfo.getDescription());
            arrayList.add(jsonObjectBuilder.build());
        }
        ok.put("matches", new JsonArray(arrayList));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:46:0x0114  */
    /* JADX WARN: Code duplicated, block: B:49:0x0122  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object read(Args args, final ToolContext toolContext, Set<String> set, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        String strStr$default;
        String strStr$default2;
        GuideCatalog skills;
        BundledScripts scripts;
        String str;
        ToolContext toolContext2;
        GuideCatalog guideCatalog;
        Set<String> set2;
        String str2;
        BundledScripts bundledScripts;
        boolean z;
        final GuideView guideViewView;
        GuideView.Found found;
        final String strScriptSource;
        final List<ScriptState> listEmptyList;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            strStr$default = Args.str$default(args, "name", 0, 200, 2, null);
            Intrinsics.checkNotNull(strStr$default);
            strStr$default2 = Args.str$default(args, "file_path", 0, 500, 2, null);
            skills = toolContext.getConfig().getSkills();
            Intrinsics.checkNotNull(skills);
            scripts = toolContext.getScripts();
            if (scripts != null) {
                anonymousClass1.L$0 = toolContext;
                anonymousClass1.L$1 = set;
                anonymousClass1.L$2 = strStr$default;
                anonymousClass1.L$3 = strStr$default2;
                anonymousClass1.L$4 = skills;
                anonymousClass1.L$5 = scripts;
                anonymousClass1.label = 1;
                Object yVar = scripts.ready(anonymousClass1);
                if (yVar == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = strStr$default;
                obj = yVar;
                toolContext2 = toolContext;
                guideCatalog = skills;
                set2 = set;
                str2 = strStr$default2;
                bundledScripts = scripts;
            } else {
                z = false;
            }
            guideViewView = skills.view(strStr$default, strStr$default2, GuideCatalogKt.toolsNote(scripts == null && scripts.offered()), set);
            if (guideViewView instanceof GuideView.Failed) {
                GuideView.Failed failed = (GuideView.Failed) guideViewView;
                return ToolResultsKt.fail$default(failed.getError(), failed.getMessage(), false, 4, null);
            }
            if (guideViewView instanceof GuideView.Found) {
                throw new NoWhenBranchMatchedException();
            }
            found = (GuideView.Found) guideViewView;
            if (!Intrinsics.areEqual(found.getInfo().getKind(), GuideCatalogKt.PERSONAL_KIND) || Intrinsics.areEqual(found.getInfo().getKind(), PluginSkillsKt.PLUGIN_KIND)) {
                strScriptSource = "";
            } else {
                strScriptSource = skills.scriptSource(found.getInfo());
            }
            if (z || strScriptSource.length() <= 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                Intrinsics.checkNotNull(scripts);
                listEmptyList = scripts.scripts(strScriptSource);
            }
            return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.general.LookupToolsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LookupToolsKt.read$lambda$8(guideViewView, toolContext, listEmptyList, strScriptSource, (JsonObjectBuilder) obj2);
                }
            });
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        bundledScripts = (BundledScripts) anonymousClass1.L$5;
        guideCatalog = (GuideCatalog) anonymousClass1.L$4;
        str2 = (String) anonymousClass1.L$3;
        str = (String) anonymousClass1.L$2;
        set2 = (Set) anonymousClass1.L$1;
        toolContext2 = (ToolContext) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        scripts = bundledScripts;
        strStr$default2 = str2;
        if (((Boolean) obj).booleanValue()) {
            strStr$default = str;
            set = set2;
            skills = guideCatalog;
            toolContext = toolContext2;
            z = true;
        } else {
            strStr$default = str;
            set = set2;
            skills = guideCatalog;
            toolContext = toolContext2;
            z = false;
        }
        guideViewView = skills.view(strStr$default, strStr$default2, GuideCatalogKt.toolsNote(scripts == null && scripts.offered()), set);
        if (guideViewView instanceof GuideView.Failed) {
            GuideView.Failed failed2 = (GuideView.Failed) guideViewView;
            return ToolResultsKt.fail$default(failed2.getError(), failed2.getMessage(), false, 4, null);
        }
        if (guideViewView instanceof GuideView.Found) {
            throw new NoWhenBranchMatchedException();
        }
        found = (GuideView.Found) guideViewView;
        if (Intrinsics.areEqual(found.getInfo().getKind(), GuideCatalogKt.PERSONAL_KIND)) {
            strScriptSource = "";
        } else {
            strScriptSource = "";
        }
        if (z) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.general.LookupToolsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return LookupToolsKt.read$lambda$8(guideViewView, toolContext, listEmptyList, strScriptSource, (JsonObjectBuilder) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit read$lambda$8(GuideView guideView, ToolContext toolContext, List list, String str, JsonObjectBuilder ok) {
        PersonalSkills personalSkills;
        PersonalSkill personalSkill;
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        GuideView.Found found = (GuideView.Found) guideView;
        JsonElementBuildersKt.put(ok, "name", found.getInfo().getName());
        JsonElementBuildersKt.put(ok, "kind", found.getInfo().getKind());
        JsonElementBuildersKt.put(ok, "file", found.getFile());
        JsonElementBuildersKt.put(ok, "content", found.getContent());
        JsonElementBuildersKt.put(ok, "truncated", Boolean.valueOf(found.getTruncated()));
        List<String> files = found.getInfo().getFiles();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(files, 10));
        Iterator<T> it = files.iterator();
        while (it.hasNext()) {
            arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
        }
        ok.put("files", new JsonArray(arrayList));
        if (Intrinsics.areEqual(found.getInfo().getKind(), GuideCatalogKt.PERSONAL_KIND) && Intrinsics.areEqual(found.getFile(), CollectionsKt.firstOrNull((List) found.getInfo().getFiles())) && (personalSkills = toolContext.getConfig().getPersonalSkills()) != null && (personalSkill = personalSkills.get(found.getInfo().getName())) != null) {
            JsonElementBuildersKt.put(ok, "version", PersonalSkills.INSTANCE.version(personalSkill.getMarkdown()));
        }
        if (!list.isEmpty()) {
            JsonElementBuildersKt.put(ok, "scriptSource", str);
            List<ScriptState> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (ScriptState scriptState : list2) {
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "file", scriptState.getFile());
                JsonElementBuildersKt.put(jsonObjectBuilder, "runnable", Boolean.valueOf(scriptState.getRunnable()));
                String reason = scriptState.getReason();
                if (reason != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_REASON, reason);
                }
                arrayList2.add(jsonObjectBuilder.build());
            }
            ok.put("scripts", new JsonArray(arrayList2));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonObject query(String str) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "string");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", str);
        JsonElementBuildersKt.put(jsonObjectBuilder, "minLength", (Number) 1);
        JsonElementBuildersKt.put(jsonObjectBuilder, "maxLength", (Number) 200);
        return jsonObjectBuilder.build();
    }
}
