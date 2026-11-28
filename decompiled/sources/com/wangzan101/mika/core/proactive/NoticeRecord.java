package com.wangzan101.mika.core.proactive;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NoticeRecord.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b;\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\r\u0012\b\b\u0002\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0006HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u00109\u001a\u00020\rHÆ\u0003J\t\u0010:\u001a\u00020\rHÆ\u0003J\t\u0010;\u001a\u00020\rHÆ\u0003J\t\u0010<\u001a\u00020\rHÆ\u0003J\t\u0010=\u001a\u00020\rHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010,J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\rHÆ\u0003J\t\u0010C\u001a\u00020\rHÆ\u0003JÆ\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\rHÆ\u0001¢\u0006\u0002\u0010EJ\u0013\u0010F\u001a\u00020\r2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0015\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001bR\u0011\u0010\u0016\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b/\u0010$R\u0011\u0010\u0017\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0011\u00101\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b2\u0010\u001b¨\u0006K"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "", "key", "", "packageName", "postedAtMs", "", TerminalActivity.EXTRA_TITLE, "text", "messages", "", "Lcom/wangzan101/mika/core/proactive/NoticeMessage;", TaskService.EXTRA_CONVERSATION, "", "ongoing", "groupSummary", "foregroundService", "clearable", "category", "sender", ProviderStore.USE_GROUP, "conversationTitle", "titleIsSpeaker", NotificationCompat.GROUP_KEY_SILENT, "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;ZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;ZZ)V", "getKey", "()Ljava/lang/String;", "getPackageName", "getPostedAtMs", "()J", "getTitle", "getText", "getMessages", "()Ljava/util/List;", "getConversation", "()Z", "getOngoing", "getGroupSummary", "getForegroundService", "getClearable", "getCategory", "getSender", "getGroup", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getConversationTitle", "getTitleIsSpeaker", "getSilent", "said", "getSaid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;ZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;ZZ)Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NoticeRecord {
    private final String category;
    private final boolean clearable;
    private final boolean conversation;
    private final String conversationTitle;
    private final boolean foregroundService;
    private final Boolean group;
    private final boolean groupSummary;
    private final String key;
    private final List<NoticeMessage> messages;
    private final boolean ongoing;
    private final String packageName;
    private final long postedAtMs;
    private final String sender;
    private final boolean silent;
    private final String text;
    private final String title;
    private final boolean titleIsSpeaker;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getForegroundService() {
        return this.foregroundService;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getClearable() {
        return this.clearable;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSender() {
        return this.sender;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getConversationTitle() {
        return this.conversationTitle;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getTitleIsSpeaker() {
        return this.titleIsSpeaker;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getSilent() {
        return this.silent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getPostedAtMs() {
        return this.postedAtMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<NoticeMessage> component6() {
        return this.messages;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getConversation() {
        return this.conversation;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getOngoing() {
        return this.ongoing;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getGroupSummary() {
        return this.groupSummary;
    }

    public final NoticeRecord copy(String key, String packageName, long postedAtMs, String title, String text, List<NoticeMessage> messages, boolean conversation, boolean ongoing, boolean groupSummary, boolean foregroundService, boolean clearable, String category, String sender, Boolean group, String conversationTitle, boolean titleIsSpeaker, boolean silent) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(messages, "messages");
        return new NoticeRecord(key, packageName, postedAtMs, title, text, messages, conversation, ongoing, groupSummary, foregroundService, clearable, category, sender, group, conversationTitle, titleIsSpeaker, silent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoticeRecord)) {
            return false;
        }
        NoticeRecord noticeRecord = (NoticeRecord) other;
        return Intrinsics.areEqual(this.key, noticeRecord.key) && Intrinsics.areEqual(this.packageName, noticeRecord.packageName) && this.postedAtMs == noticeRecord.postedAtMs && Intrinsics.areEqual(this.title, noticeRecord.title) && Intrinsics.areEqual(this.text, noticeRecord.text) && Intrinsics.areEqual(this.messages, noticeRecord.messages) && this.conversation == noticeRecord.conversation && this.ongoing == noticeRecord.ongoing && this.groupSummary == noticeRecord.groupSummary && this.foregroundService == noticeRecord.foregroundService && this.clearable == noticeRecord.clearable && Intrinsics.areEqual(this.category, noticeRecord.category) && Intrinsics.areEqual(this.sender, noticeRecord.sender) && Intrinsics.areEqual(this.group, noticeRecord.group) && Intrinsics.areEqual(this.conversationTitle, noticeRecord.conversationTitle) && this.titleIsSpeaker == noticeRecord.titleIsSpeaker && this.silent == noticeRecord.silent;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((this.key.hashCode() * 31) + this.packageName.hashCode()) * 31) + Long.hashCode(this.postedAtMs)) * 31) + this.title.hashCode()) * 31) + this.text.hashCode()) * 31) + this.messages.hashCode()) * 31) + Boolean.hashCode(this.conversation)) * 31) + Boolean.hashCode(this.ongoing)) * 31) + Boolean.hashCode(this.groupSummary)) * 31) + Boolean.hashCode(this.foregroundService)) * 31) + Boolean.hashCode(this.clearable)) * 31;
        String str = this.category;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sender;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.group;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.conversationTitle;
        return ((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.titleIsSpeaker)) * 31) + Boolean.hashCode(this.silent);
    }

    public String toString() {
        return "NoticeRecord(key=" + this.key + ", packageName=" + this.packageName + ", postedAtMs=" + this.postedAtMs + ", title=" + this.title + ", text=" + this.text + ", messages=" + this.messages + ", conversation=" + this.conversation + ", ongoing=" + this.ongoing + ", groupSummary=" + this.groupSummary + ", foregroundService=" + this.foregroundService + ", clearable=" + this.clearable + ", category=" + this.category + ", sender=" + this.sender + ", group=" + this.group + ", conversationTitle=" + this.conversationTitle + ", titleIsSpeaker=" + this.titleIsSpeaker + ", silent=" + this.silent + ")";
    }

    public NoticeRecord(String key, String packageName, long j, String title, String text, List<NoticeMessage> messages, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, String str2, Boolean bool, String str3, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.key = key;
        this.packageName = packageName;
        this.postedAtMs = j;
        this.title = title;
        this.text = text;
        this.messages = messages;
        this.conversation = z;
        this.ongoing = z2;
        this.groupSummary = z3;
        this.foregroundService = z4;
        this.clearable = z5;
        this.category = str;
        this.sender = str2;
        this.group = bool;
        this.conversationTitle = str3;
        this.titleIsSpeaker = z6;
        this.silent = z7;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getPostedAtMs() {
        return this.postedAtMs;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getText() {
        return this.text;
    }

    public /* synthetic */ NoticeRecord(String str, String str2, long j, String str3, String str4, List list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str5, String str6, Boolean bool, String str7, boolean z6, boolean z7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, str3, str4, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? false : z, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? false : z3, (i & 512) != 0 ? false : z4, (i & 1024) != 0 ? true : z5, (i & 2048) != 0 ? null : str5, (i & 4096) != 0 ? null : str6, (i & 8192) != 0 ? null : bool, (i & 16384) != 0 ? null : str7, (32768 & i) != 0 ? false : z6, (i & 65536) != 0 ? false : z7);
    }

    public final List<NoticeMessage> getMessages() {
        return this.messages;
    }

    public final boolean getConversation() {
        return this.conversation;
    }

    public final boolean getOngoing() {
        return this.ongoing;
    }

    public final boolean getGroupSummary() {
        return this.groupSummary;
    }

    public final boolean getForegroundService() {
        return this.foregroundService;
    }

    public final boolean getClearable() {
        return this.clearable;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getSender() {
        return this.sender;
    }

    public final Boolean getGroup() {
        return this.group;
    }

    public final String getConversationTitle() {
        return this.conversationTitle;
    }

    public final boolean getTitleIsSpeaker() {
        return this.titleIsSpeaker;
    }

    public final boolean getSilent() {
        return this.silent;
    }

    public final String getSaid() {
        String str = this.sender;
        if (str == null || StringsKt.isBlank(str)) {
            return this.text;
        }
        return this.sender + ": " + this.text;
    }
}
