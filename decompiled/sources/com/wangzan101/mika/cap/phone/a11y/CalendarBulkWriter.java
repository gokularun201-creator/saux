package com.wangzan101.mika.cap.phone.a11y;

import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import androidx.compose.ui.layout.LayoutKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.SystemAction;
import com.wangzan101.mika.core.screen.uistate.SystemActionResult;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: CalendarBulkWriter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0011H\u0002R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/CalendarBulkWriter;", "", "<init>", "()V", "insert", "Lcom/wangzan101/mika/core/screen/uistate/SystemActionResult;", "context", "Landroid/content/Context;", "events", "", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction$AddCalendarEvent;", "writableCalendar", "", "(Landroid/content/Context;)Ljava/lang/Long;", "validEventUri", "", "uri", "", "failed", HelperHandoff.KEY_REASON, CalendarBulkWriter.UTC, "HOUR_MS", "DAY_MS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CalendarBulkWriter {
    public static final int $stable = 0;
    private static final long DAY_MS = 86400000;
    private static final long HOUR_MS = 3600000;
    public static final CalendarBulkWriter INSTANCE = new CalendarBulkWriter();
    private static final String UTC = "UTC";

    private CalendarBulkWriter() {
    }

    public final SystemActionResult insert(Context context, List<SystemAction.AddCalendarEvent> events) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(events, "events");
        if (context.checkSelfPermission("android.permission.READ_CALENDAR") != 0 || context.checkSelfPermission("android.permission.WRITE_CALENDAR") != 0) {
            return failed("calendar_permission_required");
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            Long lWritableCalendar = writableCalendar(context);
            if (lWritableCalendar != null) {
                long jLongValue = lWritableCalendar.longValue();
                String id = TimeZone.getDefault().getID();
                List<SystemAction.AddCalendarEvent> list = events;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (SystemAction.AddCalendarEvent addCalendarEvent : list) {
                    ContentProviderOperation.Builder builderWithValue = ContentProviderOperation.newInsert(CalendarContract.Events.CONTENT_URI).withValue("calendar_id", Long.valueOf(jLongValue)).withValue(TerminalActivity.EXTRA_TITLE, addCalendarEvent.getTitle()).withValue("dtstart", Long.valueOf(addCalendarEvent.getBeginMs()));
                    Long endMs = addCalendarEvent.getEndMs();
                    arrayList.add(builderWithValue.withValue("dtend", Long.valueOf(endMs != null ? endMs.longValue() : addCalendarEvent.getBeginMs() + (addCalendarEvent.getAllDay() ? 86400000L : 3600000L))).withValue("allDay", Integer.valueOf(addCalendarEvent.getAllDay() ? 1 : 0)).withValue("eventTimezone", addCalendarEvent.getAllDay() ? UTC : id).withValue("eventLocation", addCalendarEvent.getLocation()).withValue("description", addCalendarEvent.getDescription()).build());
                }
                try {
                    ContentProviderResult[] contentProviderResultArrApplyBatch = contentResolver.applyBatch("com.android.calendar", new ArrayList<>(arrayList));
                    Intrinsics.checkNotNullExpressionValue(contentProviderResultArrApplyBatch, "applyBatch(...)");
                    ContentProviderResult[] contentProviderResultArr = contentProviderResultArrApplyBatch;
                    ArrayList arrayList2 = new ArrayList(contentProviderResultArr.length);
                    for (ContentProviderResult contentProviderResult : contentProviderResultArr) {
                        Uri uri = contentProviderResult.uri;
                        arrayList2.add(uri != null ? uri.toString() : null);
                    }
                    ArrayList arrayList3 = arrayList2;
                    if (arrayList3.size() == events.size()) {
                        ArrayList<String> arrayList4 = arrayList3;
                        if (!(arrayList4 instanceof Collection) || !arrayList4.isEmpty()) {
                            for (String str : arrayList4) {
                                if (str == null || !INSTANCE.validEventUri(str)) {
                                }
                            }
                        }
                        return new SystemActionResult(new ActionResult.Ok(null, null, false, null, false, null, null, false, null, null, null, null, null, null, null, LayoutKt.LargeDimension, null), null, null, null, false, false, CollectionsKt.filterNotNull(arrayList4), 62, null);
                    }
                    return failed("calendar_write_unconfirmed");
                } catch (Exception unused) {
                    return failed("calendar_write_unconfirmed");
                }
            }
            return failed("no_writable_calendar");
        } catch (SecurityException unused2) {
            return failed("calendar_permission_required");
        } catch (RuntimeException unused3) {
            return failed("calendar_unavailable");
        }
    }

    private final Long writableCalendar(Context context) throws IOException {
        Cursor cursorQuery = context.getContentResolver().query(CalendarContract.Calendars.CONTENT_URI, new String[]{"_id", "calendar_access_level", "visible"}, "calendar_access_level >= 500", null, "isPrimary DESC, _id ASC");
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("_id");
                int columnIndexOrThrow2 = cursor2.getColumnIndexOrThrow("visible");
                while (cursor2.moveToNext()) {
                    if (cursor2.getInt(columnIndexOrThrow2) != 0) {
                        Long lValueOf = Long.valueOf(cursor2.getLong(columnIndexOrThrow));
                        CloseableKt.closeFinally(cursor, null);
                        return lValueOf;
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        }
        return null;
    }

    private final boolean validEventUri(String uri) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            CalendarBulkWriter calendarBulkWriter = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(ContentUris.parseId(Uri.parse(uri)) > 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    private final SystemActionResult failed(String reason) {
        return new SystemActionResult(new ActionResult.Failed(reason, null, 2, null), null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
    }
}
