package com.wangzan101.mika.teach;

import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.learn.teach.TeachEventKind;
import com.wangzan101.mika.core.learn.teach.TeachObservation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TeachEvents.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/teach/TeachEvents;", "", "<init>", "()V", "capture", "Lcom/wangzan101/mika/core/learn/teach/TeachObservation;", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "displayId", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachEvents {
    public static final int $stable = 0;
    public static final TeachEvents INSTANCE = new TeachEvents();

    private TeachEvents() {
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5  */
    public final TeachObservation capture(AccessibilityEvent event, int displayId) {
        TeachEventKind teachEventKind;
        AccessibilityNodeInfo source;
        List<CharSequence> text;
        String strJoinToString$default;
        String strTake;
        CharSequence className;
        String string;
        CharSequence contentDescription;
        String string2;
        Intrinsics.checkNotNullParameter(event, "event");
        int eventType = event.getEventType();
        boolean z = true;
        String viewIdResourceName = null;
        if (eventType == 1) {
            teachEventKind = TeachEventKind.Click;
        } else if (eventType == 2) {
            teachEventKind = TeachEventKind.LongClick;
        } else if (eventType == 16) {
            teachEventKind = TeachEventKind.Text;
        } else if (eventType == 32) {
            teachEventKind = TeachEventKind.Window;
        } else {
            if (eventType != 4096) {
                return null;
            }
            teachEventKind = TeachEventKind.Scroll;
        }
        TeachEventKind teachEventKind2 = teachEventKind;
        try {
            source = event.getSource();
        } catch (Exception unused) {
            source = null;
        }
        try {
            if (!event.isPassword() && (source == null || !source.isPassword())) {
                z = false;
            }
            boolean z2 = z;
            String str = (z2 || (text = event.getText()) == null || (strJoinToString$default = CollectionsKt.joinToString$default(text, StringUtils.SPACE, null, null, 0, null, null, 62, null)) == null || (strTake = StringsKt.take(strJoinToString$default, 200)) == null || StringsKt.isBlank(strTake)) ? null : strTake;
            long eventTime = event.getEventTime();
            CharSequence packageName = event.getPackageName();
            String string3 = packageName != null ? packageName.toString() : null;
            if (z2) {
                string = null;
            } else {
                if (source == null || (className = source.getClassName()) == null) {
                    className = event.getClassName();
                }
                if (className != null) {
                    string = className.toString();
                } else {
                    string = null;
                }
            }
            String str2 = teachEventKind2 == TeachEventKind.Window ? str : null;
            if (z2) {
                string2 = null;
            } else {
                if (source == null || (contentDescription = source.getContentDescription()) == null) {
                    contentDescription = event.getContentDescription();
                }
                if (contentDescription != null) {
                    string2 = contentDescription.toString();
                } else {
                    string2 = null;
                }
            }
            if (!z2 && source != null) {
                viewIdResourceName = source.getViewIdResourceName();
            }
            return new TeachObservation(eventTime, teachEventKind2, string3, string, str2, str, string2, viewIdResourceName, z2, displayId);
        } finally {
            if (source != null) {
                try {
                    source.recycle();
                } catch (Exception unused2) {
                }
            }
        }
    }
}
