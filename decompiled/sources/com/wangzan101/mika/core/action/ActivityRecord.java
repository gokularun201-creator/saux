package com.wangzan101.mika.core.action;

import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ActivityRecord.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JR\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/action/ActivityRecord;", "", "<init>", "()V", "controls", "", "Lcom/wangzan101/mika/core/tool/Verb;", "targetKeys", "", "", "of", "Lcom/wangzan101/mika/core/run/record/RunEvent$Activity;", "tools", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "tool", "args", "Lkotlinx/serialization/json/JsonObject;", "exec", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "step", "", TaskService.EXTRA_SOURCE, "callId", "atMs", "", "outward", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActivityRecord {
    public static final ActivityRecord INSTANCE = new ActivityRecord();
    private static final Set<Verb> controls = SetsKt.setOf((Object[]) new Verb[]{Verb.Wait, Verb.AskUser, Verb.RequestConfirmation, Verb.HandToUser, Verb.HandleObstacle, Verb.EndNotDone});
    private static final List<String> targetKeys = CollectionsKt.listOf((Object[]) new String[]{MainScreenWatch.KEY_PACKAGE, ImagesContract.URL, "path", SearchIntents.EXTRA_QUERY});

    private ActivityRecord() {
    }

    public final RunEvent.Activity of(ToolDispatcher tools, String tool, JsonObject args, ToolExecution exec, int step, String source, String callId, long atMs, boolean outward) {
        String strPlaceLabel;
        String contentOrNull;
        String contentOrNull2;
        Observation observationPrevious;
        String contentOrNull3;
        String title;
        String title2;
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(exec, "exec");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callId, "callId");
        Verb verb = tools.verb(tool);
        if (CollectionsKt.contains(controls, verb)) {
            return null;
        }
        if (verb == Verb.NoticesRead) {
            strPlaceLabel = null;
            break;
        }
        strPlaceLabel = RunEvent.INSTANCE.placeLabel(exec.getPlace());
        if (strPlaceLabel == null) {
            Iterator<T> it = targetKeys.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strPlaceLabel = null;
                    break;
                }
                Object obj = args.get(it.next());
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || StringsKt.isBlank(contentOrNull)) {
                    contentOrNull = null;
                }
                if (contentOrNull != null) {
                    strPlaceLabel = contentOrNull;
                    break;
                }
            }
        }
        JsonObject content = exec.getContent();
        boolean zAreEqual = Intrinsics.areEqual(content.get("ok"), JsonElementKt.JsonPrimitive((Boolean) false));
        if (zAreEqual) {
            Object obj2 = content.get("error");
            JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            if (jsonPrimitive2 == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                contentOrNull2 = "failed";
            }
        } else {
            Object obj3 = content.get("effect");
            JsonObject jsonObject = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
            JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "kind") : null;
            JsonPrimitive jsonPrimitive3 = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive3 == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null) {
                Boolean changed = exec.getChanged();
                if (Intrinsics.areEqual((Object) changed, (Object) true)) {
                    contentOrNull2 = "changed";
                } else if (Intrinsics.areEqual((Object) changed, (Object) false)) {
                    contentOrNull2 = "unchanged";
                } else {
                    if (changed != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    contentOrNull2 = "completed";
                }
            }
        }
        String str = contentOrNull2;
        String str2 = tools.declaredRisk(tool) == com.wangzan101.mika.core.tool.Risk.Read ? "observe" : "act";
        String strClip = strPlaceLabel != null ? RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(strPlaceLabel)) : null;
        List<Observation> observations = exec.getObservations();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(observations, 10));
        Iterator<T> it2 = observations.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((Observation) it2.next()).getId()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : arrayList) {
            if (((Number) obj4).intValue() > 0) {
                arrayList2.add(obj4);
            }
        }
        List listDistinct = CollectionsKt.distinct(arrayList2);
        List<Observation> observations2 = exec.getObservations();
        ListIterator<Observation> listIterator = observations2.listIterator(observations2.size());
        do {
            if (!listIterator.hasPrevious()) {
                observationPrevious = null;
                break;
            }
            observationPrevious = listIterator.previous();
            title2 = observationPrevious.getTitle();
        } while (title2 == null || StringsKt.isBlank(title2));
        Observation observation = observationPrevious;
        String strClip2 = (observation == null || (title = observation.getTitle()) == null) ? null : RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(title));
        Object obj5 = exec.getRecord().get("mcpConnector");
        JsonPrimitive jsonPrimitive4 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
        return new RunEvent.Activity(atMs, step, str2, tool, strClip, str, listDistinct, source, callId, strClip2, zAreEqual, outward, (jsonPrimitive4 == null || (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive4)) == null) ? null : RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(contentOrNull3)));
    }
}
