package com.wangzan101.mika.proactive;

import android.app.Notification;
import android.os.Bundle;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import androidx.core.app.Person;
import com.wangzan101.mika.core.proactive.NoticeMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeMapper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/proactive/NoticeMapper;", "", "<init>", "()V", "read", "Lcom/wangzan101/mika/proactive/RawNotice;", "sbn", "Landroid/service/notification/StatusBarNotification;", "readUnsafe", "legacyMessages", "", "Lcom/wangzan101/mika/core/proactive/NoticeMessage;", "extras", "Landroid/os/Bundle;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeMapper {
    public static final int $stable = 0;
    public static final NoticeMapper INSTANCE = new NoticeMapper();

    private NoticeMapper() {
    }

    public final RawNotice read(StatusBarNotification sbn) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        try {
            Result.Companion companion = Result.INSTANCE;
            NoticeMapper noticeMapper = this;
            objM9749constructorimpl = Result.m9749constructorimpl(readUnsafe(sbn));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        return (RawNotice) objM9749constructorimpl;
    }

    private final RawNotice readUnsafe(StatusBarNotification sbn) {
        Object objM9749constructorimpl;
        ArrayList arrayListLegacyMessages;
        CharSequence charSequence;
        Boolean bool;
        List<NotificationCompat.MessagingStyle.Message> messages;
        CharSequence name;
        Notification notification = sbn.getNotification();
        Bundle bundle = notification.extras;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        Bundle bundle2 = bundle;
        try {
            Result.Companion companion = Result.INSTANCE;
            NoticeMapper noticeMapper = this;
            objM9749constructorimpl = Result.m9749constructorimpl(NotificationCompat.MessagingStyle.extractMessagingStyleFromNotification(notification));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Boolean boolValueOf = null;
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        NotificationCompat.MessagingStyle messagingStyle = (NotificationCompat.MessagingStyle) objM9749constructorimpl;
        if (messagingStyle == null || (messages = messagingStyle.getMessages()) == null) {
            Intrinsics.checkNotNull(bundle2);
            arrayListLegacyMessages = legacyMessages(bundle2);
        } else {
            List<NotificationCompat.MessagingStyle.Message> list = messages;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (NotificationCompat.MessagingStyle.Message message : list) {
                Person person = message.getPerson();
                String string = (person == null || (name = person.getName()) == null) ? null : name.toString();
                CharSequence text = message.getText();
                String string2 = text != null ? text.toString() : null;
                if (string2 == null) {
                    string2 = "";
                }
                arrayList.add(new NoticeMessage(string, string2, message.getTimestamp()));
            }
            arrayListLegacyMessages = arrayList;
        }
        List<NoticeMessage> list2 = arrayListLegacyMessages;
        String key = sbn.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        String packageName = sbn.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        long postTime = sbn.getPostTime();
        CharSequence charSequence2 = bundle2.getCharSequence(NotificationCompat.EXTRA_TITLE);
        String string3 = charSequence2 != null ? charSequence2.toString() : null;
        CharSequence charSequence3 = bundle2.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT);
        String string4 = charSequence3 != null ? charSequence3.toString() : null;
        CharSequence charSequence4 = bundle2.getCharSequence(NotificationCompat.EXTRA_TEXT);
        String string5 = charSequence4 != null ? charSequence4.toString() : null;
        boolean z = messagingStyle != null;
        int i = notification.flags;
        boolean zIsOngoing = sbn.isOngoing();
        boolean zIsClearable = sbn.isClearable();
        String str = notification.category;
        if (messagingStyle == null || (charSequence = messagingStyle.getConversationTitle()) == null) {
            charSequence = bundle2.getCharSequence(NotificationCompat.EXTRA_CONVERSATION_TITLE);
        }
        String string6 = charSequence != null ? charSequence.toString() : null;
        if (!bundle2.containsKey(NotificationCompat.EXTRA_IS_GROUP_CONVERSATION)) {
            if (messagingStyle != null) {
                Boolean boolValueOf2 = Boolean.valueOf(messagingStyle.isGroupConversation());
                if (boolValueOf2.booleanValue()) {
                    bool = boolValueOf2;
                }
            }
            return new RawNotice(key, packageName, postTime, string3, string4, string5, list2, z, i, zIsOngoing, zIsClearable, str, string6, bool, null, 16384, null);
        }
        boolValueOf = Boolean.valueOf(bundle2.getBoolean(NotificationCompat.EXTRA_IS_GROUP_CONVERSATION));
        bool = boolValueOf;
        return new RawNotice(key, packageName, postTime, string3, string4, string5, list2, z, i, zIsOngoing, zIsClearable, str, string6, bool, null, 16384, null);
    }

    private final List<NoticeMessage> legacyMessages(Bundle extras) {
        Object objM9749constructorimpl;
        CharSequence charSequence;
        String string;
        NoticeMessage noticeMessage;
        try {
            Result.Companion companion = Result.INSTANCE;
            NoticeMapper noticeMapper = this;
            objM9749constructorimpl = Result.m9749constructorimpl(extras.getParcelableArray(NotificationCompat.EXTRA_MESSAGES));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Object[] objArr = (Object[]) objM9749constructorimpl;
        if (objArr == null) {
            objArr = new Parcelable[0];
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            Parcelable parcelable = (Parcelable) obj;
            Bundle bundle = parcelable instanceof Bundle ? (Bundle) parcelable : null;
            if (bundle == null || (charSequence = bundle.getCharSequence("text")) == null || (string = charSequence.toString()) == null) {
                noticeMessage = null;
            } else {
                CharSequence charSequence2 = bundle.getCharSequence("sender");
                noticeMessage = new NoticeMessage(charSequence2 != null ? charSequence2.toString() : null, string, bundle.getLong("time"));
            }
            if (noticeMessage != null) {
                arrayList.add(noticeMessage);
            }
        }
        return arrayList;
    }
}
