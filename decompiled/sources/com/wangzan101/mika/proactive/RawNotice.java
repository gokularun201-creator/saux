package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.proactive.NoticeMessage;
import com.wangzan101.mika.core.proactive.NoticeRecord;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: NoticeMapper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0087\b\u0018\u0000 H2\u00020\u0001:\u0001HB\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0006\u00101\u001a\u000202J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010:\u001a\u00020\u000eHÆ\u0003J\t\u0010;\u001a\u00020\u0010HÆ\u0003J\t\u0010<\u001a\u00020\u000eHÆ\u0003J\t\u0010=\u001a\u00020\u000eHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010,J\u0010\u0010A\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010/J¸\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010CJ\u0013\u0010D\u001a\u00020\u000e2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020\u0010HÖ\u0001J\t\u0010G\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0011\u0010\u0012\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001aR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/¨\u0006I"}, d2 = {"Lcom/wangzan101/mika/proactive/RawNotice;", "", "key", "", "packageName", "postTime", "", TerminalActivity.EXTRA_TITLE, "bigText", "text", "messages", "", "Lcom/wangzan101/mika/core/proactive/NoticeMessage;", "messagingStyle", "", "flags", "", "ongoing", "clearable", "category", "conversationTitle", "groupConversation", "importance", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZIZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getKey", "()Ljava/lang/String;", "getPackageName", "getPostTime", "()J", "getTitle", "getBigText", "getText", "getMessages", "()Ljava/util/List;", "getMessagingStyle", "()Z", "getFlags", "()I", "getOngoing", "getClearable", "getCategory", "getConversationTitle", "getGroupConversation", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getImportance", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "toRecord", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZIZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/wangzan101/mika/proactive/RawNotice;", "equals", "other", "hashCode", "toString", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RawNotice {

    @Deprecated
    public static final int IMPORTANCE_DEFAULT = 3;
    private final String bigText;
    private final String category;
    private final boolean clearable;
    private final String conversationTitle;
    private final int flags;
    private final Boolean groupConversation;
    private final Integer importance;
    private final String key;
    private final List<NoticeMessage> messages;
    private final boolean messagingStyle;
    private final boolean ongoing;
    private final String packageName;
    private final long postTime;
    private final String text;
    private final String title;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getOngoing() {
        return this.ongoing;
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
    public final String getConversationTitle() {
        return this.conversationTitle;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getGroupConversation() {
        return this.groupConversation;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getImportance() {
        return this.importance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getPostTime() {
        return this.postTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBigText() {
        return this.bigText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<NoticeMessage> component7() {
        return this.messages;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getMessagingStyle() {
        return this.messagingStyle;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getFlags() {
        return this.flags;
    }

    public final RawNotice copy(String key, String packageName, long postTime, String title, String bigText, String text, List<NoticeMessage> messages, boolean messagingStyle, int flags, boolean ongoing, boolean clearable, String category, String conversationTitle, Boolean groupConversation, Integer importance) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(messages, "messages");
        return new RawNotice(key, packageName, postTime, title, bigText, text, messages, messagingStyle, flags, ongoing, clearable, category, conversationTitle, groupConversation, importance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RawNotice)) {
            return false;
        }
        RawNotice rawNotice = (RawNotice) other;
        return Intrinsics.areEqual(this.key, rawNotice.key) && Intrinsics.areEqual(this.packageName, rawNotice.packageName) && this.postTime == rawNotice.postTime && Intrinsics.areEqual(this.title, rawNotice.title) && Intrinsics.areEqual(this.bigText, rawNotice.bigText) && Intrinsics.areEqual(this.text, rawNotice.text) && Intrinsics.areEqual(this.messages, rawNotice.messages) && this.messagingStyle == rawNotice.messagingStyle && this.flags == rawNotice.flags && this.ongoing == rawNotice.ongoing && this.clearable == rawNotice.clearable && Intrinsics.areEqual(this.category, rawNotice.category) && Intrinsics.areEqual(this.conversationTitle, rawNotice.conversationTitle) && Intrinsics.areEqual(this.groupConversation, rawNotice.groupConversation) && Intrinsics.areEqual(this.importance, rawNotice.importance);
    }

    public int hashCode() {
        int iHashCode = ((((this.key.hashCode() * 31) + this.packageName.hashCode()) * 31) + Long.hashCode(this.postTime)) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bigText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode4 = (((((((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.messages.hashCode()) * 31) + Boolean.hashCode(this.messagingStyle)) * 31) + Integer.hashCode(this.flags)) * 31) + Boolean.hashCode(this.ongoing)) * 31) + Boolean.hashCode(this.clearable)) * 31;
        String str4 = this.category;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.conversationTitle;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.groupConversation;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.importance;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "RawNotice(key=" + this.key + ", packageName=" + this.packageName + ", postTime=" + this.postTime + ", title=" + this.title + ", bigText=" + this.bigText + ", text=" + this.text + ", messages=" + this.messages + ", messagingStyle=" + this.messagingStyle + ", flags=" + this.flags + ", ongoing=" + this.ongoing + ", clearable=" + this.clearable + ", category=" + this.category + ", conversationTitle=" + this.conversationTitle + ", groupConversation=" + this.groupConversation + ", importance=" + this.importance + ")";
    }

    public RawNotice(String key, String packageName, long j, String str, String str2, String str3, List<NoticeMessage> messages, boolean z, int i, boolean z2, boolean z3, String str4, String str5, Boolean bool, Integer num) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.key = key;
        this.packageName = packageName;
        this.postTime = j;
        this.title = str;
        this.bigText = str2;
        this.text = str3;
        this.messages = messages;
        this.messagingStyle = z;
        this.flags = i;
        this.ongoing = z2;
        this.clearable = z3;
        this.category = str4;
        this.conversationTitle = str5;
        this.groupConversation = bool;
        this.importance = num;
    }

    public /* synthetic */ RawNotice(String str, String str2, long j, String str3, String str4, String str5, List list, boolean z, int i, boolean z2, boolean z3, String str6, String str7, Boolean bool, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, str3, str4, str5, list, z, i, z2, z3, str6, (i2 & 4096) != 0 ? null : str7, (i2 & 8192) != 0 ? null : bool, (i2 & 16384) != 0 ? null : num);
    }

    public final String getKey() {
        return this.key;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getPostTime() {
        return this.postTime;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getBigText() {
        return this.bigText;
    }

    public final String getText() {
        return this.text;
    }

    public final List<NoticeMessage> getMessages() {
        return this.messages;
    }

    public final boolean getMessagingStyle() {
        return this.messagingStyle;
    }

    public final int getFlags() {
        return this.flags;
    }

    public final boolean getOngoing() {
        return this.ongoing;
    }

    public final boolean getClearable() {
        return this.clearable;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getConversationTitle() {
        return this.conversationTitle;
    }

    public final Boolean getGroupConversation() {
        return this.groupConversation;
    }

    public final Integer getImportance() {
        return this.importance;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    /* JADX WARN: Code duplicated, block: B:15:0x0025 A[PHI: r7
  0x0025: PHI (r7v3 java.lang.String) = (r7v1 java.lang.String), (r7v4 java.lang.String) binds: [B:13:0x0022, B:11:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    public final NoticeRecord toRecord() {
        String str;
        String str2 = this.key;
        String str3 = this.packageName;
        long j = this.postTime;
        String str4 = this.title;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = this.bigText;
        if (str5 == null) {
            str5 = this.text;
            str = str5 != null ? str5 : "";
        } else {
            if (StringsKt.isBlank(str5)) {
                str5 = null;
            }
            if (str5 == null) {
                str5 = this.text;
                if (str5 != null) {
                }
            }
        }
        List<NoticeMessage> list = this.messages;
        boolean z = this.messagingStyle || !list.isEmpty();
        boolean z2 = this.ongoing || (this.flags & 2) != 0;
        int i = this.flags;
        boolean z3 = (i & 512) != 0;
        boolean z4 = (i & 64) != 0;
        boolean z5 = this.clearable;
        String str6 = this.category;
        Boolean bool = (this.messagingStyle || !this.messages.isEmpty()) ? this.groupConversation : null;
        String str7 = this.conversationTitle;
        String str8 = (str7 == null || (!this.messagingStyle && this.messages.isEmpty())) ? null : str7;
        Integer num = this.importance;
        return new NoticeRecord(str2, str3, j, str4, str, list, z, z2, z3, z4, z5, str6, null, bool, str8, false, num != null && num.intValue() < 3, CpioConstants.C_ISNWK, null);
    }

    /* JADX INFO: compiled from: NoticeMapper.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/proactive/RawNotice$Companion;", "", "<init>", "()V", "IMPORTANCE_DEFAULT", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
