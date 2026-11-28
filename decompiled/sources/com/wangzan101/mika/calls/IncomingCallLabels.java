package com.wangzan101.mika.calls;

import android.accessibilityservice.AccessibilityService;
import android.app.Notification;
import android.app.Person;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.telecom.TelecomManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: IncomingCallLabels.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0012J\"\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J*\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000bH\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/calls/IncomingCallLabels;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dialer", "", "phoneUis", "", "read", "", NotificationCompat.CATEGORY_SERVICE, "Landroid/accessibilityservice/AccessibilityService;", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "number", "evidence", "Lcom/wangzan101/mika/calls/IncomingTypeEvidence;", "fromNotification", HistoryRead.NOTICE, "Landroid/app/Notification;", "fromCard", "root", "Landroid/view/accessibility/AccessibilityNodeInfo;", "callSurface", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IncomingCallLabels {
    private final String dialer;
    private final Set<String> phoneUis;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final List<String> excluded = CollectionsKt.listOf((Object[]) new String[]{"contact_name", "caller_name", "primary_name", "button", "action"});
    private static final Set<String> answerActions = SetsKt.setOf((Object[]) new String[]{"接听", "接聽", "Answer"});
    private static final List<String> tagFields = CollectionsKt.listOf((Object[]) new String[]{"number_mark", "number_tag", "caller_tag", "spam_label", "spam_type", "mark_category"});

    public IncomingCallLabels(Context context) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(context, "context");
        TelecomManager telecomManager = (TelecomManager) context.getSystemService(TelecomManager.class);
        this.dialer = telecomManager != null ? telecomManager.getDefaultDialerPackage() : null;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent("android.telecom.InCallService"), 128);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentServices, "queryIntentServices(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listQueryIntentServices.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = ((ResolveInfo) it.next()).serviceInfo;
            String str = ((serviceInfo.applicationInfo.flags & 1) == 0 || (bundle = serviceInfo.metaData) == null || !bundle.getBoolean("android.telecom.IN_CALL_SERVICE_UI")) ? null : serviceInfo.packageName;
            if (str != null) {
                arrayList.add(str);
            }
        }
        this.phoneUis = CollectionsKt.toSet(arrayList);
    }

    public final boolean read(AccessibilityService service, AccessibilityEvent event, String number, IncomingTypeEvidence evidence) {
        String string;
        Object next;
        AccessibilityNodeInfo root;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(evidence, "evidence");
        CharSequence packageName = event.getPackageName();
        boolean z = false;
        if (packageName == null || (string = packageName.toString()) == null || !(Intrinsics.areEqual(string, this.dialer) || this.phoneUis.contains(string))) {
            return false;
        }
        if (event.getEventType() == 64) {
            Parcelable parcelableData = event.getParcelableData();
            Notification notification = parcelableData instanceof Notification ? (Notification) parcelableData : null;
            if (notification == null) {
                return false;
            }
            return fromNotification(notification, number, evidence);
        }
        List<AccessibilityWindowInfo> windows = service.getWindows();
        Intrinsics.checkNotNullExpressionValue(windows, "getWindows(...)");
        Iterator<T> it = windows.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((AccessibilityWindowInfo) next).getId() != event.getWindowId());
        AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) next;
        if (accessibilityWindowInfo != null && (root = accessibilityWindowInfo.getRoot()) != null) {
            CharSequence packageName2 = root.getPackageName();
            if (!Intrinsics.areEqual(packageName2 != null ? packageName2.toString() : null, string)) {
                return false;
            }
            if (StringsKt.endsWith$default(string, ".incallui", false, 2, (Object) null) && this.phoneUis.contains(string)) {
                z = true;
            }
            return fromCard(root, number, evidence, z);
        }
        return false;
    }

    private final boolean fromNotification(Notification notice, String number, IncomingTypeEvidence evidence) {
        int i;
        Person person;
        String string;
        String strRemovePrefix;
        String strIncomingMatchKey;
        if (Intrinsics.areEqual(notice.category, NotificationCompat.CATEGORY_MISSED_CALL) || (i = notice.extras.getInt(NotificationCompat.EXTRA_CALL_TYPE, 0)) < 0 || i >= 2 || !(Intrinsics.areEqual(notice.category, NotificationCompat.CATEGORY_CALL) || StringsKt.equals(notice.getChannelId(), "incall", true))) {
            return false;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        if (Build.VERSION.SDK_INT >= 31 && (person = (Person) notice.extras.getParcelable(NotificationCompat.EXTRA_CALL_PERSON)) != null) {
            String uri = person.getUri();
            if (uri != null) {
                if (!StringsKt.startsWith$default(uri, "tel:", false, 2, (Object) null)) {
                    uri = null;
                }
                if (uri != null && (strRemovePrefix = StringsKt.removePrefix(uri, (CharSequence) "tel:")) != null && (strIncomingMatchKey = CallPolicy.INSTANCE.incomingMatchKey(strRemovePrefix)) != null) {
                    linkedHashSet.add(strIncomingMatchKey);
                }
            }
            CharSequence name = person.getName();
            if (name != null) {
                if (name.length() > 80) {
                    name = null;
                }
                if (name != null && (string = name.toString()) != null) {
                    String strIncomingMatchKey2 = CallPolicy.INSTANCE.incomingMatchKey(string);
                    if (strIncomingMatchKey2 != null) {
                        linkedHashSet.add(strIncomingMatchKey2);
                    }
                    IncomingCallType incomingCallTypeFromLabel$app_release = IncomingCallType.INSTANCE.fromLabel$app_release(string, true);
                    if (incomingCallTypeFromLabel$app_release != null) {
                        linkedHashSet2.add(incomingCallTypeFromLabel$app_release);
                    }
                }
            }
        }
        for (String str : CollectionsKt.listOf((Object[]) new String[]{NotificationCompat.EXTRA_TITLE, NotificationCompat.EXTRA_TEXT, NotificationCompat.EXTRA_SUB_TEXT, NotificationCompat.EXTRA_BIG_TEXT})) {
            CharSequence charSequence = notice.extras.getCharSequence(str);
            if (charSequence != null) {
                if (charSequence.length() > 512) {
                    charSequence = null;
                }
                if (charSequence != null) {
                    for (String str2 : SequencesKt.take(StringsKt.lineSequence(charSequence), 8)) {
                        String strIncomingMatchKey3 = CallPolicy.INSTANCE.incomingMatchKey(str2);
                        if (strIncomingMatchKey3 != null) {
                            linkedHashSet.add(strIncomingMatchKey3);
                        }
                        IncomingCallType incomingCallTypeFromLabel$app_release2 = IncomingCallType.INSTANCE.fromLabel$app_release(str2, Intrinsics.areEqual(str, NotificationCompat.EXTRA_TITLE));
                        if (incomingCallTypeFromLabel$app_release2 != null) {
                            linkedHashSet2.add(incomingCallTypeFromLabel$app_release2);
                        }
                    }
                }
            }
        }
        return evidence.accept(number, linkedHashSet, linkedHashSet2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:? A[LOOP:2: B:62:0x0114->B:102:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0110  */
    /* JADX WARN: Code duplicated, block: B:64:0x011a  */
    /* JADX WARN: Code duplicated, block: B:69:0x012d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0130 A[SYNTHETIC] */
    private final boolean fromCard(AccessibilityNodeInfo root, String number, IncomingTypeEvidence evidence, boolean callSurface) {
        String string;
        List<String> list;
        Iterator<T> it;
        boolean z;
        IncomingCallType incomingCallTypeFromLabel$app_release;
        ArrayDeque arrayDeque = new ArrayDeque();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        arrayDeque.add(root);
        boolean z2 = callSurface;
        int i = 0;
        while (true) {
            boolean z3 = true;
            if (arrayDeque.isEmpty()) {
                return z2 && evidence.accept(number, linkedHashSet, linkedHashSet2);
            }
            i++;
            if (i > 220) {
                return false;
            }
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) arrayDeque.removeFirst();
            if (accessibilityNodeInfo.isVisibleToUser()) {
                String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
                if (viewIdResourceName == null) {
                    viewIdResourceName = "";
                }
                String lowerCase = StringsKt.substringAfterLast$default(viewIdResourceName, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String str = lowerCase;
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) "incoming_call", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) TaskService.EXTRA_ANSWER, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "accept_call", false, 2, (Object) null)) {
                    z2 = true;
                }
                if (!accessibilityNodeInfo.isEditable()) {
                    for (CharSequence charSequence : CollectionsKt.listOf((Object[]) new CharSequence[]{accessibilityNodeInfo.getText(), accessibilityNodeInfo.getContentDescription()})) {
                        if (charSequence != null) {
                            if (charSequence.length() > 80) {
                                charSequence = null;
                            }
                            if (charSequence != null && (string = charSequence.toString()) != null) {
                                String strIncomingMatchKey = CallPolicy.INSTANCE.incomingMatchKey(string);
                                if (strIncomingMatchKey != null) {
                                    linkedHashSet.add(strIncomingMatchKey);
                                }
                                if (accessibilityNodeInfo.isClickable() && answerActions.contains(string)) {
                                    z2 = z3;
                                }
                                if (!accessibilityNodeInfo.isClickable()) {
                                    List<String> list2 = excluded;
                                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                                        IncomingCallType.Companion companion = IncomingCallType.INSTANCE;
                                        list = tagFields;
                                        if (!(list instanceof Collection)) {
                                            it = list.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    z = true;
                                                    break;
                                                }
                                                if (StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                                                    z = false;
                                                    break;
                                                }
                                            }
                                        } else {
                                            it = list.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    z = true;
                                                    break;
                                                }
                                                if (StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                                                    z = false;
                                                    break;
                                                }
                                            }
                                        }
                                        incomingCallTypeFromLabel$app_release = companion.fromLabel$app_release(string, z);
                                        if (incomingCallTypeFromLabel$app_release != null) {
                                            linkedHashSet2.add(incomingCallTypeFromLabel$app_release);
                                        }
                                    } else {
                                        Iterator<T> it2 = list2.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                if (StringsKt.contains$default((CharSequence) str, (CharSequence) it2.next(), false, 2, (Object) null)) {
                                                }
                                            } else {
                                                IncomingCallType.Companion companion2 = IncomingCallType.INSTANCE;
                                                list = tagFields;
                                                if (!(list instanceof Collection) && list.isEmpty()) {
                                                    z = true;
                                                    break;
                                                }
                                                it = list.iterator();
                                                while (true) {
                                                    if (!it.hasNext()) {
                                                        z = true;
                                                        break;
                                                    }
                                                    if (StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                                                        z = false;
                                                        break;
                                                    }
                                                }
                                                incomingCallTypeFromLabel$app_release = companion2.fromLabel$app_release(string, z);
                                                if (incomingCallTypeFromLabel$app_release != null) {
                                                    linkedHashSet2.add(incomingCallTypeFromLabel$app_release);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z3 = true;
                    }
                }
                if (arrayDeque.size() + i + accessibilityNodeInfo.getChildCount() > 220) {
                    return false;
                }
                int childCount = accessibilityNodeInfo.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i2);
                    if (child != null) {
                        arrayDeque.addLast(child);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: IncomingCallLabels.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/calls/IncomingCallLabels$Companion;", "", "<init>", "()V", "excluded", "", "", "getExcluded", "()Ljava/util/List;", "answerActions", "", "getAnswerActions", "()Ljava/util/Set;", "tagFields", "getTagFields", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getExcluded() {
            return IncomingCallLabels.excluded;
        }

        public final Set<String> getAnswerActions() {
            return IncomingCallLabels.answerActions;
        }

        public final List<String> getTagFields() {
            return IncomingCallLabels.tagFields;
        }
    }
}
