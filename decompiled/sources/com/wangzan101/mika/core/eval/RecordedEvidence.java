package com.wangzan101.mika.core.eval;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.safety.verify.EvidenceLedger;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.PlaceKind;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.ToolInfo;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RecordedEvidence.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\u001a\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001e\u0010\u0010\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\\\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\rH\u0002J\u0012\u0010!\u001a\u0004\u0018\u00010\u00162\u0006\u0010\"\u001a\u00020\rH\u0002J\u0016\u0010\"\u001a\u0004\u0018\u00010\r*\u00020\u00162\u0006\u0010#\u001a\u00020\rH\u0002J\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007*\u00020\u00162\u0006\u0010#\u001a\u00020\rH\u0002R\u000e\u0010\u001d\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/core/eval/RecordedEvidence;", "", "<init>", "()V", "ledger", "Lcom/wangzan101/mika/core/safety/verify/EvidenceLedger;", "events", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "restored", "typed", "", "e", "Lcom/wangzan101/mika/core/run/record/RunEvent$ModelReply;", "legacy", AppsAfterTask.KEY_NOTE, "", "l", "Lcom/wangzan101/mika/core/run/record/RunEvent$ToolResult;", "r", "Lkotlinx/serialization/json/JsonObject;", "a", "labels", "", "written", "", KnowledgeIndex.SITE, "TAKEOVER_STATE", "PAGE_CHANGING", "", "Lcom/wangzan101/mika/core/tool/Verb;", "obj", "s", "k", "list", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecordedEvidence {
    public static final RecordedEvidence INSTANCE = new RecordedEvidence();
    private static final Set<Verb> PAGE_CHANGING = SetsKt.setOf((Object[]) new Verb[]{Verb.Tap, Verb.Back, Verb.PressKey, Verb.TypeText, Verb.Swipe, Verb.Interact, Verb.Script, Verb.OpenLink, Verb.LaunchApp, Verb.ShareText, Verb.ShowAlarms, Verb.AddCalendarEvent, Verb.SetWheel});
    private static final String TAKEOVER_STATE = "waiting_takeover";

    /* JADX INFO: compiled from: RecordedEvidence.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Verb.values().length];
            try {
                iArr[Verb.Navigate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Verb.ReadPage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Verb.Tabs.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Verb.EvaluateJs.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Verb.SiteCommand.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Verb.Script.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Verb.Downloads.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Verb.Capture.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Verb.RunCommand.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Verb.RunBundledScript.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Verb.ReadFile.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Verb.WriteFile.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Verb.SearchFiles.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[Verb.ShareFile.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[Verb.ListApps.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[Verb.LaunchApp.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[Verb.ShareText.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private RecordedEvidence() {
    }

    public final EvidenceLedger ledger(List<? extends RunEvent> events, ToolIndex tools) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        List<? extends RunEvent> list = events;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (RunEvent runEvent : list) {
                if ((runEvent instanceof RunEvent.Observed) && ((RunEvent.Observed) runEvent).getId() > 0) {
                    return restored(events, tools);
                }
            }
        }
        return legacy(events, tools);
    }

    private final EvidenceLedger restored(List<? extends RunEvent> events, ToolIndex tools) {
        EvidenceLedger evidenceLedger = new EvidenceLedger(0, 1, null);
        for (RunEvent runEvent : events) {
            if (runEvent instanceof RunEvent.ModelReply) {
                String strTyped = typed((RunEvent.ModelReply) runEvent, tools);
                if (strTyped != null) {
                    evidenceLedger.noteTyped(strTyped);
                }
            } else if (runEvent instanceof RunEvent.State) {
                if (Intrinsics.areEqual(((RunEvent.State) runEvent).getName(), TAKEOVER_STATE)) {
                    evidenceLedger.noteTakeover();
                }
            } else if (runEvent instanceof RunEvent.Observed) {
                RunEvent.Observed observed = (RunEvent.Observed) runEvent;
                if (observed.getId() > 0) {
                    evidenceLedger.restore(observed.observation());
                }
            }
        }
        return evidenceLedger;
    }

    private final String typed(RunEvent.ModelReply e, ToolIndex tools) {
        String strS;
        if (!e.getActed() || tools.verb(e.getTool()) != Verb.TypeText) {
            return null;
        }
        String argsJson = e.getArgsJson();
        if (argsJson == null) {
            argsJson = "";
        }
        JsonObject jsonObjectObj = obj(argsJson);
        if (jsonObjectObj == null || (strS = s(jsonObjectObj, "text")) == null || Intrinsics.areEqual(strS, "***")) {
            return null;
        }
        return strS;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x0161  */
    /* JADX WARN: Code duplicated, block: B:79:0x0170  */
    private final EvidenceLedger legacy(List<? extends RunEvent> events, ToolIndex tools) {
        String strS;
        String str;
        Pair pair;
        JsonObject jsonObject;
        EvidenceLedger evidenceLedger = new EvidenceLedger(0, 1, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Pair pair2 = null;
        String name = null;
        for (RunEvent runEvent : events) {
            if (runEvent instanceof RunEvent.ModelReply) {
                RunEvent.ModelReply modelReply = (RunEvent.ModelReply) runEvent;
                if (modelReply.getActed()) {
                    String argsJson = modelReply.getArgsJson();
                    if (argsJson == null) {
                        argsJson = "";
                    }
                    JsonObject jsonObjectObj = obj(argsJson);
                    if (jsonObjectObj == null) {
                        jsonObjectObj = new JsonObject(MapsKt.emptyMap());
                    }
                    String tool = modelReply.getTool();
                    if (tool != null) {
                        linkedHashMap.put(tool, jsonObjectObj);
                    }
                    if (tools.verb(modelReply.getTool()) == Verb.TypeText && (strS = s(jsonObjectObj, "text")) != null) {
                        evidenceLedger.noteTyped(strS);
                    }
                }
            } else if (runEvent instanceof RunEvent.State) {
                if (Intrinsics.areEqual(((RunEvent.State) runEvent).getName(), TAKEOVER_STATE)) {
                    evidenceLedger.noteTakeover();
                }
            } else if (runEvent instanceof RunEvent.Observed) {
                RunEvent.Observed observed = (RunEvent.Observed) runEvent;
                Place place = observed.getPlace();
                boolean z = (place != null ? place.getKind() : null) == PlaceKind.Site;
                if (z) {
                    Place place2 = observed.getPlace();
                    name = place2 != null ? place2.getName() : null;
                }
                if (pair2 == null) {
                    str = null;
                } else {
                    Pair pair3 = z ? pair2 : null;
                    if (pair3 != null) {
                        str = (String) pair3.getFirst();
                    } else {
                        str = null;
                    }
                }
                Observation observation = observed.observation();
                evidenceLedger.add(observation.copy((4091 & 1) != 0 ? observation.kind : null, (4091 & 2) != 0 ? observation.text : null, (4091 & 4) != 0 ? observation.source : null, (4091 & 8) != 0 ? observation.place : null, (4091 & 16) != 0 ? observation.title : str, (4091 & 32) != 0 ? observation.media : null, (4091 & 64) != 0 ? observation.trust : null, (4091 & 128) != 0 ? observation.authored : null, (4091 & 256) != 0 ? observation.inputs : null, (4091 & 512) != 0 ? observation.step : 0, (4091 & 1024) != 0 ? observation.atMs : 0L, (4091 & 2048) != 0 ? observation.id : 0), observed.getStep(), observed.getAtMs());
            } else if (runEvent instanceof RunEvent.ToolResult) {
                RunEvent.ToolResult toolResult = (RunEvent.ToolResult) runEvent;
                JsonObject jsonObjectObj2 = obj(toolResult.getResultJson());
                if (jsonObjectObj2 != null) {
                    Verb verb = tools.verb(toolResult.getTool());
                    if (verb == Verb.Navigate || verb == Verb.ReadPage || verb == Verb.Tabs) {
                        String strS2 = s(jsonObjectObj2, TerminalActivity.EXTRA_TITLE);
                        if (strS2 == null) {
                            pair2 = null;
                        } else {
                            if (!Intrinsics.areEqual(jsonObjectObj2.get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
                                strS2 = null;
                            }
                            if (strS2 != null) {
                                pair2 = TuplesKt.to(strS2, Integer.valueOf(toolResult.getStep()));
                            } else {
                                pair2 = null;
                            }
                        }
                    } else {
                        if (CollectionsKt.contains(PAGE_CHANGING, verb)) {
                            pair = null;
                        }
                        jsonObject = (JsonObject) linkedHashMap.get(toolResult.getTool());
                        if (jsonObject == null) {
                            jsonObject = new JsonObject(MapsKt.emptyMap());
                        }
                        note(evidenceLedger, toolResult, tools, jsonObjectObj2, jsonObject, linkedHashMap2, linkedHashSet, name);
                        pair2 = pair;
                    }
                    pair = pair2;
                    jsonObject = (JsonObject) linkedHashMap.get(toolResult.getTool());
                    if (jsonObject == null) {
                        jsonObject = new JsonObject(MapsKt.emptyMap());
                    }
                    note(evidenceLedger, toolResult, tools, jsonObjectObj2, jsonObject, linkedHashMap2, linkedHashSet, name);
                    pair2 = pair;
                }
            }
        }
        return evidenceLedger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void note(EvidenceLedger l, RunEvent.ToolResult e, ToolIndex tools, JsonObject r, JsonObject a, Map<String, String> labels, Set<String> written, String site) {
        String tool;
        EvidenceLedger evidenceLedger;
        RunEvent.ToolResult toolResult;
        Object objPage;
        String strS;
        String strS2;
        String strS3;
        String strS4;
        String strS5;
        String str;
        String strS6;
        String str2;
        boolean zAreEqual = Intrinsics.areEqual(r.get("ok"), JsonElementKt.JsonPrimitive((Boolean) true));
        ToolInfo toolInfo = tools.get(e.getTool());
        if (toolInfo == null || (tool = toolInfo.getName()) == null) {
            tool = e.getTool();
        }
        String str3 = tool;
        Verb verb = tools.verb(e.getTool());
        int i = verb == null ? -1 : WhenMappings.$EnumSwitchMapping$0[verb.ordinal()];
        String str4 = TerminalActivity.EXTRA_TITLE;
        switch (i) {
            case 1:
                if (zAreEqual) {
                    note$page(str3, r, l, e);
                }
                Unit unit = Unit.INSTANCE;
                break;
            case 2:
                if (zAreEqual) {
                    String strJoinToString$default = CollectionsKt.joinToString$default(list(r, "links"), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.eval.RecordedEvidence$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RecordedEvidence.note$lambda$8((JsonObject) obj);
                        }
                    }, 30, null);
                    List<JsonObject> list = list(r, "images");
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            String strS7 = INSTANCE.s((JsonObject) next, "alt");
                            if (!(strS7 == null || StringsKt.isBlank(strS7))) {
                                arrayList.add(next);
                            }
                        } else {
                            String strJoinToString$default2 = CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.eval.RecordedEvidence$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RecordedEvidence.note$lambda$10((JsonObject) obj);
                                }
                            }, 30, null);
                            String[] strArr = new String[3];
                            String strS8 = s(r, "text");
                            strArr[0] = strS8 != null ? strS8 : "";
                            strArr[1] = strJoinToString$default;
                            strArr[2] = strJoinToString$default2;
                            List listListOf = CollectionsKt.listOf((Object[]) strArr);
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj : listListOf) {
                                if (!StringsKt.isBlank((String) obj)) {
                                    arrayList2.add(obj);
                                }
                            }
                            String strJoinToString$default3 = CollectionsKt.joinToString$default(arrayList2, StringUtils.LF, null, null, 0, null, null, 62, null);
                            if (StringsKt.isBlank(strJoinToString$default3)) {
                                evidenceLedger = l;
                                toolResult = e;
                            } else {
                                ObsKind obsKind = ObsKind.Read;
                                String strS9 = s(r, ImagesContract.URL);
                                String strS10 = s(a, "offset");
                                if (strS10 == null) {
                                    strS10 = "0";
                                }
                                String str5 = "网页正文(" + strS9 + ",从第 " + strS10 + " 字起)\n" + strJoinToString$default3;
                                String strS11 = s(r, ImagesContract.URL);
                                objPage = strS11 != null ? Place.INSTANCE.page(strS11) : null;
                                evidenceLedger = l;
                                toolResult = e;
                                note$add$default(evidenceLedger, toolResult, obsKind, str5, objPage, null, s(r, str4), 32, null);
                            }
                            note$page(str3, r, evidenceLedger, toolResult);
                        }
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                break;
            case 3:
                if (zAreEqual) {
                    List<JsonObject> list2 = list(r, "tabs");
                    if (list2.isEmpty()) {
                        list2 = CollectionsKt.listOf(r);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : list2) {
                        String str6 = str4;
                        if (INSTANCE.s((JsonObject) obj2, str6) != null) {
                            arrayList3.add(obj2);
                        }
                        str4 = str6;
                    }
                    ArrayList arrayList4 = arrayList3;
                    if (!arrayList4.isEmpty()) {
                        note$add$default(l, e, ObsKind.Fact, CollectionsKt.joinToString$default(arrayList4, StringUtils.LF, str3 + ":\n", null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.eval.RecordedEvidence$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return RecordedEvidence.note$lambda$15((JsonObject) obj3);
                            }
                        }, 28, null), null, null, null, 112, null);
                    }
                }
                Unit unit3 = Unit.INSTANCE;
                break;
            case 4:
                if (zAreEqual && (strS = s(r, "result")) != null) {
                    note$add$default(l, e, ObsKind.Read, "网页数据脚本的结果(" + (site == null ? "当前网页" : site) + ")\n" + strS, site != null ? Place.INSTANCE.site(site) : null, null, null, 96, null);
                }
                Unit unit4 = Unit.INSTANCE;
                break;
            case 5:
                if (zAreEqual && (strS2 = s(r, "result")) != null) {
                    note$add$default(l, e, ObsKind.Read, "站点命令 " + INSTANCE.s(a, "name") + " 的结果(" + (site == null ? "当前网页" : site) + ")\n" + strS2, site != null ? Place.INSTANCE.site(site) : null, null, null, 96, null);
                }
                Unit unit5 = Unit.INSTANCE;
                break;
            case 6:
                String strS12 = s(r, "result");
                if (strS12 != null) {
                    if (Intrinsics.areEqual(strS12, AbstractJsonLexerKt.NULL)) {
                        strS12 = null;
                    }
                    if (strS12 != null) {
                        note$add$default(l, e, ObsKind.Read, "页面脚本的结果(" + (site == null ? "当前网页" : site) + ")\n" + strS12, site != null ? Place.INSTANCE.site(site) : null, null, null, 96, null);
                    }
                }
                break;
            case 7:
                if (zAreEqual) {
                    Object list3 = list(r, "downloads");
                    objPage = ((Collection) list3).isEmpty() ? null : list3;
                    if (objPage != null) {
                        note$add$default(l, e, ObsKind.Read, CollectionsKt.joinToString$default((Iterable) objPage, StringUtils.LF, "下载列表(文件名来自网页):\n", null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.eval.RecordedEvidence$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return RecordedEvidence.note$lambda$27$lambda$26((JsonObject) obj3);
                            }
                        }, 28, null), null, null, null, 112, null);
                    }
                }
                Unit unit6 = Unit.INSTANCE;
                break;
            case 8:
                if (zAreEqual && (strS3 = s(r, "body")) != null) {
                    ObsKind obsKind2 = ObsKind.Read;
                    RecordedEvidence recordedEvidence = INSTANCE;
                    String str7 = "网络响应(" + recordedEvidence.s(r, ImagesContract.URL) + ",HTTP " + recordedEvidence.s(r, NotificationCompat.CATEGORY_STATUS) + ")\n" + strS3;
                    String strS13 = recordedEvidence.s(r, ImagesContract.URL);
                    note$add$default(l, e, obsKind2, str7, strS13 != null ? Place.INSTANCE.page(strS13) : null, null, null, 96, null);
                }
                Unit unit7 = Unit.INSTANCE;
                break;
            case 9:
                String strS14 = s(r, "output");
                if (strS14 != null) {
                    ObsKind obsKind3 = ObsKind.Output;
                    RecordedEvidence recordedEvidence2 = INSTANCE;
                    String str8 = "退出码 " + recordedEvidence2.s(r, "exitCode") + ":\n" + strS14;
                    Place.Companion companion = Place.INSTANCE;
                    String strS15 = recordedEvidence2.s(a, "command");
                    note$add$default(l, e, obsKind3, str8, companion.command("run_command「" + ((String) (strS15 != null ? StringsKt.take(strS15, 200) : null)) + "」"), recordedEvidence2.s(a, "command"), null, 64, null);
                }
                break;
            case 10:
                String strS16 = s(r, "output");
                if (strS16 != null) {
                    ObsKind obsKind4 = ObsKind.Output;
                    RecordedEvidence recordedEvidence3 = INSTANCE;
                    String str9 = "退出码 " + recordedEvidence3.s(r, "exitCode") + ":\n" + strS16;
                    Place.Companion companion2 = Place.INSTANCE;
                    String strS17 = recordedEvidence3.s(a, TaskService.EXTRA_SOURCE);
                    if (strS17 == null) {
                        strS17 = recordedEvidence3.s(a, KnowledgeIndex.SKILL);
                    }
                    Place placeCommand = companion2.command("run_bundled_script " + strS17 + "/" + recordedEvidence3.s(a, "script"));
                    JsonElement jsonElement = (JsonElement) a.get("args");
                    note$add$default(l, e, obsKind4, str9, placeCommand, jsonElement != null ? jsonElement.toString() : null, null, 64, null);
                }
                break;
            case 11:
                if (zAreEqual && !CollectionsKt.contains(written, s(r, "path")) && (strS4 = s(r, "content")) != null) {
                    note$add$default(l, e, ObsKind.Output, strS4, Place.INSTANCE.file("read_file " + INSTANCE.s(r, "path")), null, null, 96, null);
                }
                Unit unit8 = Unit.INSTANCE;
                break;
            case 12:
                if (zAreEqual) {
                    String strS18 = s(r, "path");
                    if (strS18 != null) {
                        written.add(strS18);
                        Unit unit9 = Unit.INSTANCE;
                        Unit unit10 = Unit.INSTANCE;
                    }
                    note$add$default(l, e, ObsKind.Output, "write_file 写入 " + s(r, "path") + "(" + s(r, "bytesWritten") + " 字节,文件现为 " + s(r, "size") + " 字节)", null, null, null, 112, null);
                }
                Unit unit11 = Unit.INSTANCE;
                break;
            case 13:
                if (zAreEqual) {
                    List<JsonObject> list4 = list(r, "matches");
                    ObsKind obsKind5 = ObsKind.Output;
                    String strJoinToString$default4 = CollectionsKt.joinToString$default(list4, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.eval.RecordedEvidence$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return RecordedEvidence.note$lambda$35$lambda$34((JsonObject) obj3);
                        }
                    }, 30, null);
                    Place.Companion companion3 = Place.INSTANCE;
                    String strS19 = INSTANCE.s(a, "pattern");
                    note$add$default(l, e, obsKind5, strJoinToString$default4, companion3.command("search_files「" + ((String) (strS19 != null ? StringsKt.take(strS19, 100) : null)) + "」"), null, null, 96, null);
                }
                Unit unit12 = Unit.INSTANCE;
                break;
            case 14:
                if (zAreEqual) {
                    note$add$default(l, e, ObsKind.Output, "share_file 已存到 " + s(r, "savedAs"), null, null, null, 112, null);
                }
                Unit unit13 = Unit.INSTANCE;
                break;
            case 15:
                if (zAreEqual) {
                    for (JsonObject jsonObject : list(r, "apps")) {
                        RecordedEvidence recordedEvidence4 = INSTANCE;
                        String strS20 = recordedEvidence4.s(jsonObject, MainScreenWatch.KEY_PACKAGE);
                        if (strS20 != null) {
                            String strS21 = recordedEvidence4.s(jsonObject, "label");
                            if (strS21 != null) {
                                labels.put(strS20, strS21);
                                Unit unit14 = Unit.INSTANCE;
                                Unit unit15 = Unit.INSTANCE;
                            }
                            Unit unit16 = Unit.INSTANCE;
                            Unit unit17 = Unit.INSTANCE;
                        }
                    }
                }
                Unit unit18 = Unit.INSTANCE;
                break;
            case 16:
                if (zAreEqual && (strS5 = s(a, MainScreenWatch.KEY_PACKAGE)) != null) {
                    ObsKind obsKind6 = ObsKind.Fact;
                    String str10 = labels.get(strS5);
                    if (str10 == null || (str = "(App 名字「" + str10 + "」)") == null) {
                        str = "";
                    }
                    note$add$default(l, e, obsKind6, str3 + " 打开了 " + strS5 + str, null, null, null, 112, null);
                }
                Unit unit19 = Unit.INSTANCE;
                break;
            case 17:
                if (zAreEqual && (strS6 = s(a, MainScreenWatch.KEY_PACKAGE)) != null) {
                    ObsKind obsKind7 = ObsKind.Fact;
                    String str11 = labels.get(strS6);
                    if (str11 == null || (str2 = "(App 名字「" + str11 + "」)") == null) {
                        str2 = "";
                    }
                    note$add$default(l, e, obsKind7, str3 + " 打开了 " + strS6 + " 的分享页(还没发出)" + str2, null, null, null, 112, null);
                }
                Unit unit20 = Unit.INSTANCE;
                break;
            default:
                Unit unit21 = Unit.INSTANCE;
                break;
        }
    }

    static /* synthetic */ Observation note$add$default(EvidenceLedger evidenceLedger, RunEvent.ToolResult toolResult, ObsKind obsKind, String str, Place place, String str2, String str3, int i, Object obj) {
        return note$add(evidenceLedger, toolResult, obsKind, str, (i & 16) != 0 ? null : place, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : str3);
    }

    private static final Observation note$add(EvidenceLedger evidenceLedger, RunEvent.ToolResult toolResult, ObsKind obsKind, String str, Place place, String str2, String str3) {
        return evidenceLedger.add(new Observation(obsKind, str, null, place, str3, null, null, str2, null, 0, 0L, 0, 3940, null), toolResult.getStep(), toolResult.getAtMs());
    }

    private static final Observation note$page(String str, JsonObject jsonObject, EvidenceLedger evidenceLedger, RunEvent.ToolResult toolResult) {
        String str2;
        ObsKind obsKind = ObsKind.Fact;
        RecordedEvidence recordedEvidence = INSTANCE;
        String strS = recordedEvidence.s(jsonObject, ImagesContract.URL);
        String strS2 = recordedEvidence.s(jsonObject, TerminalActivity.EXTRA_TITLE);
        String str3 = "";
        if (strS2 == null) {
            strS2 = "";
        }
        String strS3 = recordedEvidence.s(jsonObject, "httpStatus");
        if (strS3 != null && (str2 = ",HTTP 状态 " + strS3) != null) {
            str3 = str2;
        }
        return note$add$default(evidenceLedger, toolResult, obsKind, str + ":网址 " + strS + ",网页标题「" + strS2 + "」" + str3, null, null, null, 112, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence note$lambda$8(JsonObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecordedEvidence recordedEvidence = INSTANCE;
        return "链接「" + recordedEvidence.s(it, "text") + "」" + recordedEvidence.s(it, ImagesContract.URL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence note$lambda$10(JsonObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecordedEvidence recordedEvidence = INSTANCE;
        return "图片「" + recordedEvidence.s(it, "alt") + "」" + recordedEvidence.s(it, ImagesContract.URL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence note$lambda$15(JsonObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecordedEvidence recordedEvidence = INSTANCE;
        return "标签 " + recordedEvidence.s(it, "tabId") + ":网址 " + recordedEvidence.s(it, ImagesContract.URL) + ",网页标题「" + recordedEvidence.s(it, TerminalActivity.EXTRA_TITLE) + "」";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence note$lambda$27$lambda$26(JsonObject d) {
        Intrinsics.checkNotNullParameter(d, "d");
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"file", NotificationCompat.CATEGORY_STATUS, "bytes", "error"});
        ArrayList arrayList = new ArrayList();
        for (String str : listListOf) {
            String strS = INSTANCE.s(d, str);
            String str2 = strS != null ? str + "=" + strS : null;
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, StringUtils.SPACE, null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence note$lambda$35$lambda$34(JsonObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecordedEvidence recordedEvidence = INSTANCE;
        return recordedEvidence.s(it, "file") + ":" + recordedEvidence.s(it, "line") + ": " + recordedEvidence.s(it, "text");
    }

    private final JsonObject obj(String s) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            RecordedEvidence recordedEvidence = this;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(s);
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (JsonObject) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    private final String s(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    private final List<JsonObject> list(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        ArrayList arrayList = null;
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray != null) {
            ArrayList arrayList2 = new ArrayList();
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject2 != null) {
                    arrayList2.add(jsonObject2);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }
}
