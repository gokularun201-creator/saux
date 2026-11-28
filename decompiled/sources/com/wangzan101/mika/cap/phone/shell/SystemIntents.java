package com.wangzan101.mika.cap.phone.shell;

import android.content.Intent;
import android.net.Uri;
import com.wangzan101.mika.core.screen.uistate.SystemAction;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemIntents.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u001a\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/SystemIntents;", "", "<init>", "()V", "EVENTS_TYPE", "", "EVENTS_URI", "OWN_PAGE_CLASS", "choose", "Lcom/wangzan101/mika/cap/phone/shell/SystemIntents$Handler;", "handlers", "", "defaultPackage", "spec", "Lcom/wangzan101/mika/cap/phone/shell/SystemIntents$Spec;", "a", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction;", "allowed", "", "action", McpCategory.DATA, "toIntent", "Landroid/content/Intent;", "s", "Handler", "Spec", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemIntents {
    public static final int $stable = 0;
    public static final String EVENTS_TYPE = "vnd.android.cursor.dir/event";
    public static final String EVENTS_URI = "content://com.android.calendar/events";
    public static final SystemIntents INSTANCE = new SystemIntents();
    public static final String OWN_PAGE_CLASS = "com.wangzan101.mika.selfcheck.SelfCheckTargetActivity";

    private SystemIntents() {
    }

    /* JADX INFO: compiled from: SystemIntents.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/SystemIntents$Handler;", "", "packageName", "", "className", "system", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getPackageName", "()Ljava/lang/String;", "getClassName", "getSystem", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Handler {
        public static final int $stable = 0;
        private final String className;
        private final String packageName;
        private final boolean system;

        public static /* synthetic */ Handler copy$default(Handler handler, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = handler.packageName;
            }
            if ((i & 2) != 0) {
                str2 = handler.className;
            }
            if ((i & 4) != 0) {
                z = handler.system;
            }
            return handler.copy(str, str2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getClassName() {
            return this.className;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getSystem() {
            return this.system;
        }

        public final Handler copy(String packageName, String className, boolean system) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(className, "className");
            return new Handler(packageName, className, system);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Handler)) {
                return false;
            }
            Handler handler = (Handler) other;
            return Intrinsics.areEqual(this.packageName, handler.packageName) && Intrinsics.areEqual(this.className, handler.className) && this.system == handler.system;
        }

        public int hashCode() {
            return (((this.packageName.hashCode() * 31) + this.className.hashCode()) * 31) + Boolean.hashCode(this.system);
        }

        public String toString() {
            return "Handler(packageName=" + this.packageName + ", className=" + this.className + ", system=" + this.system + ")";
        }

        public Handler(String packageName, String className, boolean z) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(className, "className");
            this.packageName = packageName;
            this.className = className;
            this.system = z;
        }

        public final String getClassName() {
            return this.className;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final boolean getSystem() {
            return this.system;
        }
    }

    public final Handler choose(List<Handler> handlers, String defaultPackage) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        Handler handler = (Handler) CollectionsKt.singleOrNull((List) handlers);
        if (handler != null) {
            return handler;
        }
        List<Handler> list = handlers;
        Iterator<T> it = list.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Handler) next).getPackageName(), defaultPackage));
        Handler handler2 = (Handler) next;
        if (handler2 != null) {
            return handler2;
        }
        for (Object obj2 : list) {
            if (((Handler) obj2).getSystem()) {
                obj = obj2;
                break;
            }
        }
        Handler handler3 = (Handler) obj;
        return handler3 == null ? (Handler) CollectionsKt.firstOrNull((List) handlers) : handler3;
    }

    /* JADX INFO: compiled from: SystemIntents.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003JA\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/SystemIntents$Spec;", "", "action", "", McpCategory.DATA, "type", "extras", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getAction", "()Ljava/lang/String;", "getData", "getType", "getExtras", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Spec {
        public static final int $stable = 8;
        private final String action;
        private final String data;
        private final Map<String, Object> extras;
        private final String type;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Spec copy$default(Spec spec, String str, String str2, String str3, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = spec.action;
            }
            if ((i & 2) != 0) {
                str2 = spec.data;
            }
            if ((i & 4) != 0) {
                str3 = spec.type;
            }
            if ((i & 8) != 0) {
                map = spec.extras;
            }
            return spec.copy(str, str2, str3, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getData() {
            return this.data;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getType() {
            return this.type;
        }

        public final Map<String, Object> component4() {
            return this.extras;
        }

        public final Spec copy(String action, String data, String type, Map<String, ? extends Object> extras) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return new Spec(action, data, type, extras);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Spec)) {
                return false;
            }
            Spec spec = (Spec) other;
            return Intrinsics.areEqual(this.action, spec.action) && Intrinsics.areEqual(this.data, spec.data) && Intrinsics.areEqual(this.type, spec.type) && Intrinsics.areEqual(this.extras, spec.extras);
        }

        public int hashCode() {
            int iHashCode = this.action.hashCode() * 31;
            String str = this.data;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.type;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.extras.hashCode();
        }

        public String toString() {
            return "Spec(action=" + this.action + ", data=" + this.data + ", type=" + this.type + ", extras=" + this.extras + ")";
        }

        public Spec(String action, String str, String str2, Map<String, ? extends Object> extras) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(extras, "extras");
            this.action = action;
            this.data = str;
            this.type = str2;
            this.extras = extras;
        }

        public /* synthetic */ Spec(String str, String str2, String str3, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? MapsKt.emptyMap() : map);
        }

        public final String getAction() {
            return this.action;
        }

        public final String getData() {
            return this.data;
        }

        public final Map<String, Object> getExtras() {
            return this.extras;
        }

        public final String getType() {
            return this.type;
        }
    }

    public final Spec spec(SystemAction a) {
        Intrinsics.checkNotNullParameter(a, "a");
        if (a instanceof SystemAction.SetAlarm) {
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            SystemAction.SetAlarm setAlarm = (SystemAction.SetAlarm) a;
            mapCreateMapBuilder.put("android.intent.extra.alarm.HOUR", Integer.valueOf(setAlarm.getHour()));
            mapCreateMapBuilder.put("android.intent.extra.alarm.MINUTES", Integer.valueOf(setAlarm.getMinute()));
            mapCreateMapBuilder.put("android.intent.extra.alarm.SKIP_UI", true);
            String label = setAlarm.getLabel();
            if (label != null) {
                mapCreateMapBuilder.put("android.intent.extra.alarm.MESSAGE", label);
            }
            if (!setAlarm.getDays().isEmpty()) {
                mapCreateMapBuilder.put("android.intent.extra.alarm.DAYS", new ArrayList(setAlarm.getDays()));
            }
            Boolean vibrate = setAlarm.getVibrate();
            if (vibrate != null) {
                mapCreateMapBuilder.put("android.intent.extra.alarm.VIBRATE", Boolean.valueOf(vibrate.booleanValue()));
            }
            Unit unit = Unit.INSTANCE;
            return new Spec("android.intent.action.SET_ALARM", null, null, MapsKt.build(mapCreateMapBuilder), 6, null);
        }
        if (a instanceof SystemAction.SetTimer) {
            Map mapCreateMapBuilder2 = MapsKt.createMapBuilder();
            SystemAction.SetTimer setTimer = (SystemAction.SetTimer) a;
            mapCreateMapBuilder2.put("android.intent.extra.alarm.LENGTH", Integer.valueOf(setTimer.getSeconds()));
            mapCreateMapBuilder2.put("android.intent.extra.alarm.SKIP_UI", true);
            String label2 = setTimer.getLabel();
            if (label2 != null) {
                mapCreateMapBuilder2.put("android.intent.extra.alarm.MESSAGE", label2);
            }
            Unit unit2 = Unit.INSTANCE;
            return new Spec("android.intent.action.SET_TIMER", null, null, MapsKt.build(mapCreateMapBuilder2), 6, null);
        }
        if (Intrinsics.areEqual(a, SystemAction.ShowAlarms.INSTANCE)) {
            return new Spec("android.intent.action.SHOW_ALARMS", null, null, null, 14, null);
        }
        if (!(a instanceof SystemAction.AddCalendarEvent)) {
            throw new NoWhenBranchMatchedException();
        }
        Map mapCreateMapBuilder3 = MapsKt.createMapBuilder();
        SystemAction.AddCalendarEvent addCalendarEvent = (SystemAction.AddCalendarEvent) a;
        mapCreateMapBuilder3.put(TerminalActivity.EXTRA_TITLE, addCalendarEvent.getTitle());
        mapCreateMapBuilder3.put("beginTime", Long.valueOf(addCalendarEvent.getBeginMs()));
        Long endMs = addCalendarEvent.getEndMs();
        if (endMs != null) {
            mapCreateMapBuilder3.put("endTime", Long.valueOf(endMs.longValue()));
        }
        if (addCalendarEvent.getAllDay()) {
            mapCreateMapBuilder3.put("allDay", true);
        }
        String location = addCalendarEvent.getLocation();
        if (location != null) {
            mapCreateMapBuilder3.put("eventLocation", location);
        }
        String description = addCalendarEvent.getDescription();
        if (description != null) {
            mapCreateMapBuilder3.put("description", description);
        }
        Unit unit3 = Unit.INSTANCE;
        return new Spec("android.intent.action.INSERT", EVENTS_URI, EVENTS_TYPE, MapsKt.build(mapCreateMapBuilder3));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean allowed(String action, String data) {
        if (action == null) {
            return false;
        }
        switch (action.hashCode()) {
            case 252113103:
                if (!action.equals("android.intent.action.SET_ALARM")) {
                    return false;
                }
                break;
            case 269581763:
                if (!action.equals("android.intent.action.SET_TIMER")) {
                    return false;
                }
                break;
            case 1112785375:
                if (!action.equals("android.intent.action.SHOW_ALARMS")) {
                    return false;
                }
                break;
            case 1790957502:
                if (action.equals("android.intent.action.INSERT")) {
                    return Intrinsics.areEqual(data, EVENTS_URI);
                }
                return false;
            default:
                return false;
        }
        return data == null;
    }

    public final Intent toIntent(Spec s) {
        Intrinsics.checkNotNullParameter(s, "s");
        Intent intentAddFlags = new Intent(s.getAction()).addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        if (s.getData() != null && s.getType() != null) {
            intentAddFlags.setDataAndType(Uri.parse(s.getData()), s.getType());
        } else if (s.getData() != null) {
            intentAddFlags.setData(Uri.parse(s.getData()));
        } else if (s.getType() != null) {
            intentAddFlags.setType(s.getType());
        }
        for (Map.Entry<String, Object> entry : s.getExtras().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Integer) {
                intentAddFlags.putExtra(key, ((Number) value).intValue());
            } else if (value instanceof Long) {
                intentAddFlags.putExtra(key, ((Number) value).longValue());
            } else if (value instanceof Boolean) {
                intentAddFlags.putExtra(key, ((Boolean) value).booleanValue());
            } else if (value instanceof String) {
                intentAddFlags.putExtra(key, (String) value);
            } else {
                if (!(value instanceof ArrayList)) {
                    throw new IllegalStateException(("unsupported extra " + key).toString());
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : (Iterable) value) {
                    if (obj instanceof Integer) {
                        arrayList.add(obj);
                    }
                }
                intentAddFlags.putIntegerArrayListExtra(key, new ArrayList<>(arrayList));
            }
        }
        return intentAddFlags;
    }
}
