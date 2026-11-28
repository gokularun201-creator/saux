package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.learn.replay.Anchors;
import com.wangzan101.mika.core.learn.replay.RouteAnchors;
import com.wangzan101.mika.core.learn.replay.Selector;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.vision.Point;
import com.wangzan101.mika.core.tool.ArgsKt;
import com.wangzan101.mika.core.tool.EvidenceLogKt;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: GateView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ \u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\tJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\tJ\"\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\tJ(\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u0005J\u001e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\tR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/GateView;", "", "<init>", "()V", "snapshotFor", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "session", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSession;", "args", "Lkotlinx/serialization/json/JsonObject;", "portRecord", "gateArgs", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "visionSourced", "", "confirmedSeen", "", "locatedRef", "Lkotlin/Pair;", "capture", "Lcom/wangzan101/mika/core/screen/uistate/GateView$Capture;", "getCapture", "()Lcom/wangzan101/mika/core/screen/uistate/GateView$Capture;", "setCapture", "(Lcom/wangzan101/mika/core/screen/uistate/GateView$Capture;)V", "anchorsAfter", "Lcom/wangzan101/mika/core/learn/replay/Anchors;", "after", "captureTarget", "o", "Capture", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GateView {
    private Capture capture;

    public final ScreenSnapshot snapshotFor(ScreenSession session, JsonObject args) {
        ScreenSnapshot screenSnapshotPrevious;
        ModelSnapshot latest;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(args, "args");
        String strArgStr = EvidenceLogKt.argStr(args, "snapshotId");
        String strArgStr2 = EvidenceLogKt.argStr(args, "ref");
        RefStabilizer stabilizer = session.getStabilizer();
        if (stabilizer != null && strArgStr != null && strArgStr2 != null && !ArgsKt.getLOCATED_REF().matches(strArgStr2)) {
            Resolved resolvedResolve = stabilizer.resolve(strArgStr2, strArgStr);
            if ((resolvedResolve instanceof Resolved.Current) && ((Resolved.Current) resolvedResolve).getRelocated() && (latest = stabilizer.getLatest()) != null) {
                ScreenSnapshot screen = latest.getScreen();
                return screen.copy((7161 & 1) != 0 ? screen.snapshotId : strArgStr, (7161 & 2) != 0 ? screen.packageName : null, (7161 & 4) != 0 ? screen.elements : null, (7161 & 8) != 0 ? screen.width : 0, (7161 & 16) != 0 ? screen.height : 0, (7161 & 32) != 0 ? screen.changedDuringRead : false, (7161 & 64) != 0 ? screen.protected : false, (7161 & 128) != 0 ? screen.hasWindow : false, (7161 & 256) != 0 ? screen.web : null, (7161 & 512) != 0 ? screen.unreadableApp : null, (7161 & 1024) != 0 ? screen.windows : null, (7161 & 2048) != 0 ? screen.opened : null, (7161 & 4096) != 0 ? screen.captureError : null);
            }
        }
        if (strArgStr != null) {
            ArrayDeque<ScreenSnapshot> recentSnapshots = session.getRecentSnapshots();
            ListIterator<ScreenSnapshot> listIterator = recentSnapshots.listIterator(recentSnapshots.size());
            while (listIterator.hasPrevious()) {
                screenSnapshotPrevious = listIterator.previous();
                if (Intrinsics.areEqual(screenSnapshotPrevious.getSnapshotId(), strArgStr)) {
                    return screenSnapshotPrevious;
                }
            }
            screenSnapshotPrevious = null;
            return screenSnapshotPrevious;
        }
        return session.getLastSnapshot();
    }

    public final JsonObject portRecord(ScreenSession session, JsonObject args) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(args, "args");
        RefStabilizer stabilizer = session.getStabilizer();
        if (stabilizer == null) {
            return new JsonObject(MapsKt.emptyMap());
        }
        String strArgStr = EvidenceLogKt.argStr(args, "ref");
        String strArgStr2 = EvidenceLogKt.argStr(args, "snapshotId");
        if (strArgStr == null || strArgStr2 == null || ArgsKt.getLOCATED_REF().matches(strArgStr)) {
            return new JsonObject(MapsKt.emptyMap());
        }
        Resolved resolvedResolve = stabilizer.resolve(strArgStr, strArgStr2);
        Resolved.Current current = resolvedResolve instanceof Resolved.Current ? (Resolved.Current) resolvedResolve : null;
        if (current == null) {
            return new JsonObject(MapsKt.emptyMap());
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "portRef", current.getPortRef());
        JsonElementBuildersKt.put(jsonObjectBuilder, "portSnapshotId", current.getPortSnapshotId());
        return jsonObjectBuilder.build();
    }

    public final JsonObject gateArgs(ScreenSession session, Verb verb, JsonObject args) {
        Pair<Point, Long> pair;
        String content;
        String seen;
        String text;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(args, "args");
        Pair<String, String> pairLocatedRef = locatedRef(verb, args);
        if (pairLocatedRef == null || (pair = session.getLocated().get(pairLocatedRef.getFirst(), pairLocatedRef.getSecond())) == null) {
            return args;
        }
        Point pointComponent1 = pair.component1();
        Located located = session.getLocatedInfo().get(pairLocatedRef.getFirst());
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        if (verb != Verb.Tap) {
            for (Map.Entry<String, JsonElement> entry : args.entrySet()) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                if (!Intrinsics.areEqual(key, "ref") && !Intrinsics.areEqual(key, "snapshotId")) {
                    jsonObjectBuilder.put(key, value);
                }
            }
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "x", Integer.valueOf(pointComponent1.getX()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "y", Integer.valueOf(pointComponent1.getY()));
        if (located == null || (content = located.getTarget()) == null) {
            Object obj = args.get("target");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
        }
        if (content != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "target", content);
        }
        if (located != null && (text = located.getText()) != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "text", text);
        }
        if (located != null && (seen = located.getSeen()) != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "seen", seen);
        }
        return jsonObjectBuilder.build();
    }

    public final boolean visionSourced(ScreenSession session, Verb verb, JsonObject args) {
        String str;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(args, "args");
        if (verb != Verb.Tap) {
            return false;
        }
        Pair<String, String> pairLocatedRef = locatedRef(verb, args);
        if (pairLocatedRef != null) {
            return session.getLocated().get(pairLocatedRef.getFirst(), pairLocatedRef.getSecond()) != null;
        }
        return (!session.getDescribed() || args.get("ref") != null || args.get("x") == null || (str = EvidenceLogKt.argStr(args, "target")) == null || StringsKt.isBlank(str)) ? false : true;
    }

    public final String confirmedSeen(ScreenSession session, Verb verb, JsonObject args) {
        Located located;
        String seen;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(args, "args");
        Pair<String, String> pairLocatedRef = locatedRef(verb, args);
        if (pairLocatedRef == null || session.getLocated().get(pairLocatedRef.getFirst(), pairLocatedRef.getSecond()) == null || (located = session.getLocatedInfo().get(pairLocatedRef.getFirst())) == null || (seen = located.getSeen()) == null || StringsKt.isBlank(seen)) {
            return null;
        }
        return seen;
    }

    private final Pair<String, String> locatedRef(Verb verb, JsonObject args) {
        String strArgStr;
        String strArgStr2;
        if ((verb == Verb.Tap || verb == Verb.TypeText || verb == Verb.ClearText) && (strArgStr = EvidenceLogKt.argStr(args, "ref")) != null) {
            if (!ArgsKt.getLOCATED_REF().matches(strArgStr)) {
                strArgStr = null;
            }
            if (strArgStr == null || (strArgStr2 = EvidenceLogKt.argStr(args, "snapshotId")) == null) {
                return null;
            }
            return TuplesKt.to(strArgStr, strArgStr2);
        }
        return null;
    }

    /* JADX INFO: compiled from: GateView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/GateView$Capture;", "", "target", "Lcom/wangzan101/mika/core/learn/replay/Selector;", "before", "Lcom/wangzan101/mika/core/learn/replay/Anchors;", "snapshot", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "<init>", "(Lcom/wangzan101/mika/core/learn/replay/Selector;Lcom/wangzan101/mika/core/learn/replay/Anchors;Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;)V", "getTarget", "()Lcom/wangzan101/mika/core/learn/replay/Selector;", "getBefore", "()Lcom/wangzan101/mika/core/learn/replay/Anchors;", "getSnapshot", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Capture {
        private final Anchors before;
        private final ScreenSnapshot snapshot;
        private final Selector target;

        public Capture(Selector selector, Anchors before, ScreenSnapshot screenSnapshot) {
            Intrinsics.checkNotNullParameter(before, "before");
            this.target = selector;
            this.before = before;
            this.snapshot = screenSnapshot;
        }

        public final Anchors getBefore() {
            return this.before;
        }

        public final ScreenSnapshot getSnapshot() {
            return this.snapshot;
        }

        public final Selector getTarget() {
            return this.target;
        }
    }

    public final Capture getCapture() {
        return this.capture;
    }

    public final void setCapture(Capture capture) {
        this.capture = capture;
    }

    public final Anchors anchorsAfter(ScreenSnapshot after) {
        Intrinsics.checkNotNullParameter(after, "after");
        Capture capture = this.capture;
        if (capture != null) {
            return RouteAnchors.INSTANCE.after(capture.getSnapshot(), after);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    public final Capture captureTarget(ScreenSession session, Verb verb, JsonObject o) {
        List<UiElement> elements;
        Object next;
        UiElement uiElementElementAt;
        List<UiElement> elements2;
        Object next2;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(verb, "verb");
        Intrinsics.checkNotNullParameter(o, "o");
        JsonObject jsonObjectGateArgs = gateArgs(session, verb, o);
        String strArgStr = EvidenceLogKt.argStr(jsonObjectGateArgs, "ref");
        ScreenSnapshot screenSnapshotSnapshotFor = snapshotFor(session, jsonObjectGateArgs);
        ScreenSnapshot lastSnapshot = screenSnapshotSnapshotFor == null ? session.getLastSnapshot() : screenSnapshotSnapshotFor;
        Integer numCaptureTarget$coord = captureTarget$coord(jsonObjectGateArgs, "x");
        Integer numCaptureTarget$coord2 = captureTarget$coord(jsonObjectGateArgs, "y");
        Selector selector = null;
        if (strArgStr != null) {
            if (screenSnapshotSnapshotFor == null || (elements2 = screenSnapshotSnapshotFor.getElements()) == null) {
                uiElementElementAt = null;
            } else {
                Iterator<T> it = elements2.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!Intrinsics.areEqual(((UiElement) next2).getRef(), strArgStr));
                uiElementElementAt = (UiElement) next2;
            }
        } else if (verb != Verb.Tap || numCaptureTarget$coord == null || numCaptureTarget$coord2 == null) {
            if ((verb != Verb.TypeText && verb != Verb.ClearText) || lastSnapshot == null || (elements = lastSnapshot.getElements()) == null) {
                uiElementElementAt = null;
            } else {
                Iterator<T> it2 = elements.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    UiElement uiElement = (UiElement) next;
                    if (uiElement.getFocused() && uiElement.getEditable()) {
                        break;
                    }
                }
                uiElementElementAt = (UiElement) next;
            }
        } else if (lastSnapshot != null) {
            uiElementElementAt = RouteAnchors.INSTANCE.elementAt(lastSnapshot, numCaptureTarget$coord.intValue(), numCaptureTarget$coord2.intValue());
        } else {
            uiElementElementAt = null;
        }
        if (uiElementElementAt != null) {
            RouteAnchors routeAnchors = RouteAnchors.INSTANCE;
            Intrinsics.checkNotNull(lastSnapshot);
            selector = routeAnchors.selector(lastSnapshot, uiElementElementAt);
        }
        return new Capture(selector, RouteAnchors.INSTANCE.before(lastSnapshot, uiElementElementAt), lastSnapshot);
    }

    private static final Integer captureTarget$coord(JsonObject jsonObject, String str) {
        String content;
        Object obj = (JsonElement) jsonObject.get((Object) str);
        if (obj instanceof JsonPrimitive) {
            Double doubleOrNull = StringsKt.toDoubleOrNull(((JsonPrimitive) obj).getContent());
            if (doubleOrNull != null) {
                return Integer.valueOf(MathKt.roundToInt(doubleOrNull.doubleValue()));
            }
            return null;
        }
        if (!(obj instanceof JsonArray)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : (Iterable) obj) {
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            Double doubleOrNull2 = (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null) ? null : StringsKt.toDoubleOrNull(content);
            if (doubleOrNull2 != null) {
                arrayList.add(doubleOrNull2);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.size() != 2) {
            arrayList2 = null;
        }
        if (arrayList2 != null) {
            return Integer.valueOf(MathKt.roundToInt(CollectionsKt.averageOfDouble(arrayList2)));
        }
        return null;
    }
}
