package com.wangzan101.mika.core.learn.skills;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.net.UrlHost;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.PlaceKind;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u0015H\u0002J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/learn/skills/ActionDigest;", "", "<init>", "()V", "ELEMENT", "Lkotlin/text/Regex;", "CURRENT_APP", "CURRENT_SITE", "READS", "", "Lcom/wangzan101/mika/core/tool/Verb;", "of", "", "Lcom/wangzan101/mika/core/learn/skills/ActionLine;", "events", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "maxLines", "", "render", "", "lines", "parse", "Lkotlinx/serialization/json/JsonObject;", "s", "unquote", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionDigest {
    public static final ActionDigest INSTANCE = new ActionDigest();
    private static final Regex ELEMENT = new Regex("\"ref\":\"(@e\\d+)\",\"role\":\"[^\"]*\",\"name\":(\"(?:[^\"\\\\]|\\\\.)*\")");
    private static final Regex CURRENT_APP = new Regex("\"currentApp\":\"([^\"]+)\"");
    private static final Regex CURRENT_SITE = new Regex("\"currentSite\":\"([^\"]+)\"");
    private static final Set<Verb> READS = SetsKt.setOf((Object[]) new Verb[]{Verb.Observe, Verb.ListElements});

    /* JADX INFO: compiled from: SkillDrafter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PlaceKind.values().length];
            try {
                iArr[PlaceKind.Site.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlaceKind.Page.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlaceKind.App.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Verb.values().length];
            try {
                iArr2[Verb.LaunchApp.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Verb.ShareText.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Verb.PressKey.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Verb.Navigate.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Verb.Tabs.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[Verb.RunCommand.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[Verb.RunBundledScript.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[Verb.WriteFile.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[Verb.ShareFile.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[Verb.Upload.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private ActionDigest() {
    }

    public static /* synthetic */ List of$default(ActionDigest actionDigest, List list, ToolIndex toolIndex, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 60;
        }
        return actionDigest.of(list, toolIndex, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:118:0x0293  */
    /* JADX WARN: Code duplicated, block: B:119:0x0296  */
    /* JADX WARN: Code duplicated, block: B:86:0x0208  */
    public final List<ActionLine> of(List<? extends RunEvent> events, ToolIndex tools, int maxLines) {
        JsonObject jsonObject;
        int i;
        String strOf$arg;
        String strOf$arg2;
        String str;
        String str2;
        String str3;
        boolean z;
        String strOf$arg3;
        String strOf;
        ToolIndex tools2 = tools;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools2, "tools");
        HashMap map = new HashMap();
        Map mapEmptyMap = MapsKt.emptyMap();
        ArrayList arrayList = new ArrayList();
        PlaceKind placeKind = null;
        int i2 = 0;
        String name = null;
        String name2 = null;
        while (true) {
            int i3 = i2;
            for (RunEvent runEvent : events) {
                if (runEvent instanceof RunEvent.ModelReply) {
                    RunEvent.ModelReply modelReply = (RunEvent.ModelReply) runEvent;
                    String argsJson = modelReply.getArgsJson();
                    if (argsJson != null && (jsonObject = parse(argsJson)) != null) {
                        map.put(Integer.valueOf(modelReply.getStep()), jsonObject);
                    }
                } else {
                    int i4 = 1;
                    if (runEvent instanceof RunEvent.Observed) {
                        RunEvent.Observed observed = (RunEvent.Observed) runEvent;
                        if (Intrinsics.areEqual(observed.getKind(), ObsKind.Read.getWire())) {
                            Place place = observed.getPlace();
                            PlaceKind kind = place != null ? place.getKind() : placeKind;
                            int i5 = kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
                            if (i5 == 1) {
                                name2 = observed.getPlace().getName();
                            } else if (i5 == 2) {
                                String strOf2 = UrlHost.INSTANCE.of(observed.getPlace().getName());
                                if (strOf2 != null) {
                                    name2 = strOf2;
                                }
                            } else if (i5 == 3) {
                                name = observed.getPlace().getName();
                            }
                            i3 = 1;
                        }
                    } else {
                        if (runEvent instanceof RunEvent.ToolResult) {
                            RunEvent.ToolResult toolResult = (RunEvent.ToolResult) runEvent;
                            Verb verb = tools2.verb(toolResult.getTool());
                            if (CollectionsKt.contains(READS, verb)) {
                                Sequence<MatchResult> sequenceFindAll$default = Regex.findAll$default(ELEMENT, toolResult.getResultJson(), i2, 2, placeKind);
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (MatchResult matchResult : sequenceFindAll$default) {
                                    Pair pair = TuplesKt.to(matchResult.getGroupValues().get(i4), INSTANCE.unquote(matchResult.getGroupValues().get(2)));
                                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                                    i4 = 1;
                                }
                                i = 0;
                                MatchResult matchResultFind$default = Regex.find$default(CURRENT_APP, toolResult.getResultJson(), 0, 2, null);
                                if (matchResultFind$default != null) {
                                    name = matchResultFind$default.getGroupValues().get(1);
                                    i3 = 0;
                                }
                                MatchResult matchResultFind$default2 = Regex.find$default(CURRENT_SITE, toolResult.getResultJson(), 0, 2, null);
                                if (matchResultFind$default2 != null) {
                                    name2 = matchResultFind$default2.getGroupValues().get(1);
                                    i3 = 1;
                                    mapEmptyMap = linkedHashMap;
                                } else {
                                    mapEmptyMap = linkedHashMap;
                                }
                            } else {
                                int i6 = i2;
                                PlaceKind placeKind2 = placeKind;
                                i = i6;
                                MatchResult matchResultFind$default3 = Regex.find$default(CURRENT_SITE, toolResult.getResultJson(), i, 2, placeKind2);
                                if (matchResultFind$default3 != null) {
                                    name2 = matchResultFind$default3.getGroupValues().get(1);
                                    i3 = 1;
                                } else {
                                    MatchResult matchResultFind$default4 = Regex.find$default(CURRENT_APP, toolResult.getResultJson(), i, 2, placeKind2);
                                    if (matchResultFind$default4 != null) {
                                        name = matchResultFind$default4.getGroupValues().get(1);
                                        i3 = i;
                                    }
                                }
                            }
                            if (CollectionsKt.contains(SkillDrafterKt.getACTION_VERBS(), verb)) {
                                if (arrayList.size() < maxLines) {
                                    JsonObject jsonObject2 = (JsonObject) map.get(Integer.valueOf(toolResult.getStep()));
                                    if ((verb == Verb.LaunchApp || verb == Verb.ShareText) && (strOf$arg = of$arg(jsonObject2, MainScreenWatch.KEY_PACKAGE)) != null) {
                                        name = strOf$arg;
                                        i3 = i;
                                    }
                                    if (verb == Verb.Navigate && (strOf$arg3 = of$arg(jsonObject2, ImagesContract.URL)) != null && (strOf = UrlHost.INSTANCE.of(strOf$arg3)) != null) {
                                        name2 = strOf;
                                        i3 = 1;
                                    }
                                    switch (verb == null ? -1 : WhenMappings.$EnumSwitchMapping$1[verb.ordinal()]) {
                                        case 1:
                                        case 2:
                                            strOf$arg2 = of$arg(jsonObject2, MainScreenWatch.KEY_PACKAGE);
                                            str = strOf$arg2;
                                            break;
                                        case 3:
                                            strOf$arg2 = of$arg(jsonObject2, "key");
                                            if (strOf$arg2 == null) {
                                                strOf$arg2 = of$arg(jsonObject2, "keys");
                                            }
                                            str = strOf$arg2;
                                            break;
                                        case 4:
                                            String strOf$arg4 = of$arg(jsonObject2, ImagesContract.URL);
                                            if (strOf$arg4 != null) {
                                                strOf$arg2 = UrlHost.INSTANCE.of(strOf$arg4);
                                                str = strOf$arg2;
                                            } else {
                                                str = null;
                                            }
                                            break;
                                        case 5:
                                            strOf$arg2 = of$arg(jsonObject2, "action");
                                            str = strOf$arg2;
                                            break;
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 9:
                                        case 10:
                                            str = null;
                                            break;
                                        default:
                                            String strOf$arg5 = of$arg(jsonObject2, "ref");
                                            if (strOf$arg5 == null || (strOf$arg2 = (String) mapEmptyMap.get(strOf$arg5)) == null || StringsKt.isBlank(strOf$arg2)) {
                                                str = null;
                                            } else {
                                                str = strOf$arg2;
                                            }
                                            break;
                                    }
                                    JsonObject jsonObject3 = parse(toolResult.getResultJson());
                                    JsonElement jsonElement = jsonObject3 != null ? (JsonElement) jsonObject3.get("error") : null;
                                    JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                                    String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                                    if (i3 != 0) {
                                        String str4 = name2;
                                        if (str4 != null) {
                                            str2 = "网站 " + str4;
                                        } else {
                                            str3 = null;
                                        }
                                        ArrayList arrayList2 = arrayList;
                                        int step = toolResult.getStep();
                                        String tool = toolResult.getTool();
                                        Boolean changed = toolResult.getChanged();
                                        if (verb == Verb.TypeText) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        arrayList2.add(new ActionLine(step, tool, str, str3, changed, contentOrNull, z));
                                    } else {
                                        str2 = name;
                                    }
                                    str3 = str2;
                                    ArrayList arrayList3 = arrayList;
                                    int step2 = toolResult.getStep();
                                    String tool2 = toolResult.getTool();
                                    Boolean changed2 = toolResult.getChanged();
                                    if (verb == Verb.TypeText) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    arrayList3.add(new ActionLine(step2, tool2, str, str3, changed2, contentOrNull, z));
                                }
                            }
                        }
                        tools2 = tools;
                        placeKind = null;
                        i2 = 0;
                    }
                }
                tools2 = tools;
                placeKind = null;
                i2 = 0;
            }
            return arrayList;
        }
    }

    private static final String of$arg(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) str) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    public final String render(List<ActionLine> lines) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        return CollectionsKt.joinToString$default(lines, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.skills.ActionDigest$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ActionDigest.render$lambda$17((ActionLine) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence render$lambda$17(ActionLine l) {
        Intrinsics.checkNotNullParameter(l, "l");
        StringBuilder sb = new StringBuilder();
        sb.append(l.getStep()).append(". ").append(l.getTool());
        String target = l.getTarget();
        if (target != null) {
            sb.append(" 「").append(target).append("」");
        }
        if (l.getTyped()) {
            sb.append(" 输入 <输入内容>");
        }
        String where = l.getWhere();
        if (where != null) {
            sb.append(" 在 ").append(where);
        }
        if (l.getError() != null) {
            sb.append(" 出错:").append(l.getError());
        } else if (Intrinsics.areEqual((Object) l.getChanged(), (Object) true)) {
            sb.append(" 生效");
        } else if (Intrinsics.areEqual((Object) l.getChanged(), (Object) false)) {
            sb.append(" 画面没变");
        }
        return sb.toString();
    }

    private final JsonObject parse(String s) {
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(s);
            if (toJsonElement instanceof JsonObject) {
                return (JsonObject) toJsonElement;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private final String unquote(String s) {
        String contentOrNull;
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(s);
            JsonPrimitive jsonPrimitive = toJsonElement instanceof JsonPrimitive ? (JsonPrimitive) toJsonElement : null;
            return (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) ? "" : contentOrNull;
        } catch (Exception unused) {
            return "";
        }
    }
}
