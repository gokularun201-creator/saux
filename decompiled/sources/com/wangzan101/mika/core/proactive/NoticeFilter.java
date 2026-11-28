package com.wangzan101.mika.core.proactive;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: NoticeFilter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bJ*\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bJ\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0017J\u001d\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0007H\u0000¢\u0006\u0002\b J\u000e\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005J\u0016\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u001d\u0010%\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0007H\u0000¢\u0006\u0002\b&R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeFilter;", "", "<init>", "()V", "SELF_PREFIX", "", "TITLE_MAX", "", "TEXT_MAX", "MESSAGES_MAX", "DROPPED_CATEGORIES", "", "getDROPPED_CATEGORIES", "()Ljava/util/Set;", "isSelf", "", "packageName", "decidePackage", "Lcom/wangzan101/mika/core/proactive/NoticeDecision;", "whitelist", "blocked", "decide", "record", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "sanitize", "BIDI", "Lkotlin/text/Regex;", "INVISIBLE", "SPACES", "clean", "s", "max", "clean$core", "appName", "raw", "APP_NAME_MAX", "APP_NAME_MARKUP", "cap", "cap$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeFilter {
    private static final String APP_NAME_MARKUP = "<>[]{}\"'`:：,，;；";
    public static final int APP_NAME_MAX = 40;
    public static final int MESSAGES_MAX = 20;
    public static final String SELF_PREFIX = "com.wangzan101.mika";
    public static final int TEXT_MAX = 2000;
    public static final int TITLE_MAX = 200;
    public static final NoticeFilter INSTANCE = new NoticeFilter();
    private static final Set<String> DROPPED_CATEGORIES = SetsKt.setOf((Object[]) new String[]{NotificationCompat.CATEGORY_PROGRESS, NotificationCompat.CATEGORY_TRANSPORT, NotificationCompat.CATEGORY_SERVICE, NotificationCompat.CATEGORY_CALL, NotificationCompat.CATEGORY_ALARM, NotificationCompat.CATEGORY_NAVIGATION, NotificationCompat.CATEGORY_STOPWATCH});
    private static final Regex BIDI = new Regex("[\\u202A-\\u202E\\u2066-\\u2069\\u200E\\u200F\\u061C]");
    private static final Regex INVISIBLE = new Regex("[\\u00AD\\u180E\\u2060-\\u2064]");
    private static final Regex SPACES = new Regex("[\\s\\p{Z}\\u200B\\uFEFF]+");

    private NoticeFilter() {
    }

    public final Set<String> getDROPPED_CATEGORIES() {
        return DROPPED_CATEGORIES;
    }

    public final boolean isSelf(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return StringsKt.startsWith$default(packageName, "com.wangzan101.mika", false, 2, (Object) null);
    }

    public final NoticeDecision decidePackage(String packageName, Set<String> whitelist, Set<String> blocked) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(whitelist, "whitelist");
        Intrinsics.checkNotNullParameter(blocked, "blocked");
        if (!whitelist.contains(packageName)) {
            return NoticeDecision.NotWhitelisted;
        }
        if (isSelf(packageName)) {
            return NoticeDecision.SelfPackage;
        }
        return blocked.contains(packageName) ? NoticeDecision.AppBlocked : NoticeDecision.Keep;
    }

    public final NoticeDecision decide(NoticeRecord record, Set<String> whitelist, Set<String> blocked) {
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(whitelist, "whitelist");
        Intrinsics.checkNotNullParameter(blocked, "blocked");
        NoticeDecision noticeDecisionDecidePackage = decidePackage(record.getPackageName(), whitelist, blocked);
        if (noticeDecisionDecidePackage != NoticeDecision.Keep) {
            return noticeDecisionDecidePackage;
        }
        if (LearnText.INSTANCE.sensitive(CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{record.getTitle(), record.getText(), CollectionsKt.joinToString$default(record.getMessages(), StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.proactive.NoticeFilter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NoticeFilter.decide$lambda$0((NoticeMessage) obj);
            }
        }, 30, null)}), StringUtils.SPACE, null, null, 0, null, null, 62, null))) {
            return NoticeDecision.AuthenticationSecret;
        }
        if (record.getOngoing()) {
            return NoticeDecision.Ongoing;
        }
        if (record.getGroupSummary()) {
            return NoticeDecision.GroupSummary;
        }
        if (record.getForegroundService()) {
            return NoticeDecision.ForegroundService;
        }
        if (!record.getClearable()) {
            return NoticeDecision.NotClearable;
        }
        if (CollectionsKt.contains(DROPPED_CATEGORIES, record.getCategory())) {
            return NoticeDecision.Category;
        }
        return (StringsKt.isBlank(record.getTitle()) && StringsKt.isBlank(record.getText())) ? NoticeDecision.Blank : NoticeDecision.Keep;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence decide$lambda$0(NoticeMessage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public final NoticeRecord sanitize(NoticeRecord record) {
        String str;
        String str2;
        String strClean$core;
        String strClean$core2;
        Intrinsics.checkNotNullParameter(record, "record");
        String strClean$core3 = clean$core(record.getTitle(), 200);
        String conversationTitle = record.getConversationTitle();
        if (conversationTitle == null || (strClean$core2 = INSTANCE.clean$core(conversationTitle, 200)) == null) {
            str = null;
        } else {
            String str3 = strClean$core2;
            if (StringsKt.isBlank(str3)) {
                str3 = null;
            }
            str = str3;
        }
        String strClean$core4 = clean$core(record.getText(), 2000);
        List<NoticeMessage> messages = record.getMessages();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(messages, 10));
        for (NoticeMessage noticeMessage : messages) {
            String sender = noticeMessage.getSender();
            if (sender == null || (strClean$core = INSTANCE.clean$core(sender, 200)) == null) {
                str2 = null;
            } else {
                String str4 = strClean$core;
                if (StringsKt.isBlank(str4)) {
                    str4 = null;
                }
                str2 = str4;
            }
            arrayList.add(NoticeMessage.copy$default(noticeMessage, str2, INSTANCE.clean$core(noticeMessage.getText(), 2000), 0L, 4, null));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!StringsKt.isBlank(((NoticeMessage) obj).getText())) {
                arrayList2.add(obj);
            }
        }
        return record.copy((114631 & 1) != 0 ? record.key : null, (114631 & 2) != 0 ? record.packageName : null, (114631 & 4) != 0 ? record.postedAtMs : 0L, (114631 & 8) != 0 ? record.title : strClean$core3, (114631 & 16) != 0 ? record.text : strClean$core4, (114631 & 32) != 0 ? record.messages : CollectionsKt.takeLast(arrayList2, 20), (114631 & 64) != 0 ? record.conversation : false, (114631 & 128) != 0 ? record.ongoing : false, (114631 & 256) != 0 ? record.groupSummary : false, (114631 & 512) != 0 ? record.foregroundService : false, (114631 & 1024) != 0 ? record.clearable : false, (114631 & 2048) != 0 ? record.category : null, (114631 & 4096) != 0 ? record.sender : null, (114631 & 8192) != 0 ? record.group : null, (114631 & 16384) != 0 ? record.conversationTitle : str, (114631 & 32768) != 0 ? record.titleIsSpeaker : false, (114631 & 65536) != 0 ? record.silent : false);
    }

    public final String clean$core(String s, int max) {
        Intrinsics.checkNotNullParameter(s, "s");
        StringBuilder sb = new StringBuilder(s.length());
        String str = s;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isISOControl(cCharAt)) {
                cCharAt = ' ';
            }
            sb.append(cCharAt);
        }
        return cap$core(StringsKt.trim((CharSequence) SPACES.replace(INVISIBLE.replace(BIDI.replace(sb.toString(), ""), ""), StringUtils.SPACE)).toString(), max);
    }

    public final String appName(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        StringBuilder sb = new StringBuilder(raw.length());
        int length = raw.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = raw.charAt(i);
            if (StringsKt.contains$default((CharSequence) APP_NAME_MARKUP, cCharAt, false, 2, (Object) null)) {
                cCharAt = ' ';
            }
            sb.append(cCharAt);
        }
        return clean$core(sb.toString(), 40);
    }

    public final String appName(String raw, String packageName) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        String strAppName = appName(raw);
        if (strAppName.length() != 0) {
            packageName = strAppName;
        }
        return packageName;
    }

    public final String cap$core(String s, int max) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.length() <= max) {
            return s;
        }
        int i = max - 1;
        if (Character.isHighSurrogate(s.charAt(i))) {
            max = i;
        }
        String strSubstring = s.substring(0, max);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
