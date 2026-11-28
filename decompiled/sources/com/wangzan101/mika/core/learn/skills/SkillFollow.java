package com.wangzan101.mika.core.learn.skills;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.learn.knowledge.SiteMatch;
import com.wangzan101.mika.core.learn.knowledge.SkillPlaces;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.PlaceKind;
import com.wangzan101.mika.core.tool.CallJsonKt;
import com.wangzan101.mika.core.tool.EvidenceLogKt;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SkillFollow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\f\u001a\u00020\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fJ.\u0010\u0011\u001a\u00020\u00122\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0010H\u0002J\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/learn/skills/SkillFollow;", "", "<init>", "()V", "followed", "", "", "events", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "used", "Lcom/wangzan101/mika/core/run/record/RunEvent$SkillUsed;", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "places", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/learn/knowledge/SkillPlaces;", "actedAfter", "", MainScreenWatch.KEY_AT, "", "actionPlace", "Lcom/wangzan101/mika/core/screen/observation/Place;", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "content", "Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillFollow {
    public static final SkillFollow INSTANCE = new SkillFollow();

    /* JADX INFO: compiled from: SkillFollow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlaceKind.values().length];
            try {
                iArr[PlaceKind.App.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlaceKind.Site.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private SkillFollow() {
    }

    public final Set<String> followed(List<? extends RunEvent> events, List<RunEvent.SkillUsed> used, ToolIndex tools, Function1<? super String, SkillPlaces> places) {
        long j;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(used, "used");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(places, "places");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : used) {
            String name = ((RunEvent.SkillUsed) obj).getName();
            Object obj2 = linkedHashMap.get(name);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(name, obj2);
            }
            ((List) obj2).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            Iterator it = ((List) entry.getValue()).iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            long atMs = ((RunEvent.SkillUsed) it.next()).getAtMs();
            while (true) {
                j = atMs;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    atMs = ((RunEvent.SkillUsed) it.next()).getAtMs();
                    if (j > atMs) {
                    }
                }
            }
            SkillFollow skillFollow = INSTANCE;
            SkillPlaces skillPlacesInvoke = places.invoke(str);
            if (skillPlacesInvoke == null) {
                skillPlacesInvoke = new SkillPlaces(null, null, 3, null);
            }
            if (skillFollow.actedAfter(events, j, tools, skillPlacesInvoke)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap2.keySet();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
    private final boolean actedAfter(List<? extends RunEvent> events, long at, ToolIndex tools, SkillPlaces places) {
        boolean zContains;
        List<String> list = CollectionsKt.toList(places.getDomains());
        ArrayList arrayList = new ArrayList();
        for (Object obj : events) {
            if (obj instanceof RunEvent.ToolResult) {
                arrayList.add(obj);
            }
        }
        ArrayList<RunEvent.ToolResult> arrayList2 = arrayList;
        if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
            return false;
        }
        for (RunEvent.ToolResult toolResult : arrayList2) {
            Verb verb = tools.verb(toolResult.getTool());
            if (toolResult.getAtMs() <= at || !CollectionsKt.contains(SkillDrafterKt.getACTION_VERBS(), verb)) {
                zContains = false;
            } else {
                JsonObject args = CallJsonKt.parseArgs(toolResult.getResultJson());
                if (!Intrinsics.areEqual(args.get((Object) "ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
                    zContains = false;
                } else if (places.getDeclared()) {
                    Place placeActionPlace = INSTANCE.actionPlace(verb, args);
                    if (placeActionPlace == null) {
                        zContains = false;
                    } else {
                        int i = WhenMappings.$EnumSwitchMapping$0[placeActionPlace.getKind().ordinal()];
                        if (i == 1) {
                            zContains = places.getPackages().contains(placeActionPlace.getName());
                        } else if (i == 2 && SiteMatch.INSTANCE.score(placeActionPlace.getName(), list) != null) {
                            zContains = true;
                        } else {
                            zContains = false;
                        }
                    }
                } else {
                    zContains = true;
                }
            }
            if (zContains) {
                return true;
            }
        }
        return false;
    }

    private final Place actionPlace(Verb verb, JsonObject content) {
        String strArgStr;
        String strArgStr2 = EvidenceLogKt.argStr(content, "actionApp");
        if (strArgStr2 != null) {
            return Place.INSTANCE.app(strArgStr2);
        }
        String strArgStr3 = EvidenceLogKt.argStr(content, "actionSite");
        if (strArgStr3 != null) {
            return Place.INSTANCE.site(strArgStr3);
        }
        if (verb == Verb.LaunchApp) {
            Object obj = content.get("opened");
            JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
            if (jsonObject != null) {
                if (Intrinsics.areEqual(jsonObject.get((Object) "picker"), JsonElementKt.JsonPrimitive((Boolean) true)) || Intrinsics.areEqual(jsonObject.get((Object) "needsUser"), JsonElementKt.JsonPrimitive((Boolean) true))) {
                    jsonObject = null;
                }
                if (jsonObject != null && (strArgStr = EvidenceLogKt.argStr(jsonObject, MainScreenWatch.KEY_PACKAGE)) != null) {
                    return Place.INSTANCE.app(strArgStr);
                }
            }
        }
        if (verb != Verb.LaunchApp && verb != Verb.Navigate) {
            Object obj2 = content.get("effect");
            JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
            if (Intrinsics.areEqual(jsonObject2 != null ? EvidenceLogKt.argStr(jsonObject2, "kind") : null, "place_changed")) {
                return null;
            }
        }
        return CallJsonKt.placeAfter(verb, content);
    }
}
