package com.wangzan101.mika.core.cap.phone;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.SystemAction;
import com.wangzan101.mika.core.screen.uistate.SystemActionResult;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SystemActionTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\u001a \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a1\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0002\b\u0017H\u0002\u001a*\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\fH\u0002\u001a\u0010\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001eH\u0002\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"WEEKDAYS", "", "", "LOCAL_TIME", "Ljava/time/format/DateTimeFormatter;", "calendarEvent", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction$AddCalendarEvent;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "zone", "Ljava/time/ZoneId;", "utcAllDay", "", "systemResult", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "res", "Lcom/wangzan101/mika/core/screen/uistate/SystemActionResult;", "more", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "hint", "b", "normal", NotificationCompat.GROUP_KEY_SILENT, "local", "ms", "", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SystemActionToolsKt {
    private static final DateTimeFormatter LOCAL_TIME;
    private static final List<String> WEEKDAYS = CollectionsKt.listOf((Object[]) new String[]{"SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT"});

    static {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterOfPattern, "ofPattern(...)");
        LOCAL_TIME = dateTimeFormatterOfPattern;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SystemAction.AddCalendarEvent calendarEvent(Args args, ZoneId zoneId, boolean z) throws ArgError {
        Long lValueOf;
        String strStr$default = Args.str$default(args, TerminalActivity.EXTRA_TITLE, 0, 200, 2, null);
        Intrinsics.checkNotNull(strStr$default);
        boolean zBool = args.bool("allDay", false);
        CalendarTime calendarTime = CalendarTime.INSTANCE;
        String strStr$default2 = Args.str$default(args, RootControl.KEY_START, 0, 0, 6, null);
        Intrinsics.checkNotNull(strStr$default2);
        Long l = calendarTime.parse(strStr$default2, zBool, zoneId, z);
        if (l == null) {
            throw new ArgError(RootControl.KEY_START, "must look like 2026-11-02T14:30 (or 2026-11-02 with allDay=true)");
        }
        long jLongValue = l.longValue();
        String strStr$default3 = Args.str$default(args, "end", 0, 0, 6, null);
        if (strStr$default3 != null) {
            Long l2 = CalendarTime.INSTANCE.parse(strStr$default3, zBool, zoneId, z);
            if (l2 == null) {
                throw new ArgError("end", "must use the same format as start");
            }
            lValueOf = Long.valueOf(l2.longValue());
        } else {
            lValueOf = null;
        }
        if (lValueOf == null || lValueOf.longValue() >= jLongValue) {
            return new SystemAction.AddCalendarEvent(strStr$default, jLongValue, Long.valueOf(lValueOf != null ? lValueOf.longValue() : CalendarTime.INSTANCE.defaultEnd(jLongValue, zBool)), zBool, Args.str$default(args, "location", 0, 200, 2, null), Args.str$default(args, "description", 0, 2000, 2, null));
        }
        throw new ArgError("end", "must not be before start");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecution systemResult(ToolContext toolContext, SystemActionResult systemActionResult, Function1<? super JsonObjectBuilder, Unit> function1) {
        ToolExecution toolExecutionAction = ScreenContextKt.action(toolContext, systemActionResult.getResult());
        if (!Intrinsics.areEqual(toolExecutionAction.getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            return toolExecutionAction;
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        String handledBy = systemActionResult.getHandledBy();
        if (handledBy != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "handledBy", handledBy);
        }
        if (systemActionResult.getShowing()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "screenOpened", (Boolean) true);
        }
        function1.invoke(jsonObjectBuilder);
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        String[] strArr = new String[2];
        Object obj = toolExecutionAction.getContent().get((Object) "hint");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        strArr[0] = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
        Object obj2 = jsonObjectBuild.get((Object) "hint");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        strArr[1] = jsonPrimitive2 != null ? jsonPrimitive2.getContent() : null;
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr);
        return new ToolExecution(new JsonObject(MapsKt.plus(MapsKt.plus(toolExecutionAction.getContent(), jsonObjectBuild), listListOfNotNull.isEmpty() ? MapsKt.emptyMap() : MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(CollectionsKt.joinToString$default(listListOfNotNull, StringUtils.SPACE, null, null, 0, null, null, 62, null)))))), null, toolExecutionAction.getChanged(), null, null, null, null, null, null, null, null, 0L, null, null, 16378, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hint(JsonObjectBuilder jsonObjectBuilder, String str, SystemActionResult systemActionResult, boolean z) {
        if (z && systemActionResult.getShowing()) {
            str = Feedback.INSTANCE.get("system_action.screen_opened");
        }
        if (str != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "hint", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String local(long j) {
        String str = Instant.ofEpochMilli(j).atZone(ZoneId.systemDefault()).format(LOCAL_TIME);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
