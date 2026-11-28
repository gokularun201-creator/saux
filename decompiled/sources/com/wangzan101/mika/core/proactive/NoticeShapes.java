package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NoticeShapes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J(\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeShapes;", "", "<init>", "()V", "QQ", "", "", "WECHAT", "UNREAD_PREFIX", "Lkotlin/text/Regex;", "SAID", "apply", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "r", "styled", "chat", TerminalActivity.EXTRA_TITLE, "text", "privateWithoutPrefix", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeShapes {
    private static final String WECHAT = "com.tencent.mm";
    public static final NoticeShapes INSTANCE = new NoticeShapes();
    private static final Set<String> QQ = SetsKt.setOf((Object[]) new String[]{"com.tencent.mobileqq", "com.tencent.tim", "com.tencent.qqlite", "com.tencent.mobileqqi"});
    private static final Regex UNREAD_PREFIX = new Regex("^\\[[0-9]+条\\]\\s*");
    private static final Regex SAID = new Regex("^([^:：]{1,40}): (.+)$");

    private NoticeShapes() {
    }

    public final NoticeRecord apply(NoticeRecord r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (r.getConversation() || !r.getMessages().isEmpty()) {
            return styled(r);
        }
        if (QQ.contains(r.getPackageName())) {
            return chat(r, ContactIdentity.INSTANCE.withoutUnreadCount$core(r.getTitle()), r.getText(), true);
        }
        return Intrinsics.areEqual(r.getPackageName(), WECHAT) ? chat(r, r.getTitle(), UNREAD_PREFIX.replace(r.getText(), ""), false) : r;
    }

    private final NoticeRecord styled(NoticeRecord r) {
        String conversationTitle = r.getConversationTitle();
        String string = conversationTitle != null ? StringsKt.trim((CharSequence) conversationTitle).toString() : null;
        String str = string == null ? "" : string;
        String str2 = str;
        if (str2.length() == 0) {
            return Intrinsics.areEqual((Object) r.getGroup(), (Object) true) ? r.copy((114631 & 1) != 0 ? r.key : null, (114631 & 2) != 0 ? r.packageName : null, (114631 & 4) != 0 ? r.postedAtMs : 0L, (114631 & 8) != 0 ? r.title : null, (114631 & 16) != 0 ? r.text : null, (114631 & 32) != 0 ? r.messages : null, (114631 & 64) != 0 ? r.conversation : false, (114631 & 128) != 0 ? r.ongoing : false, (114631 & 256) != 0 ? r.groupSummary : false, (114631 & 512) != 0 ? r.foregroundService : false, (114631 & 1024) != 0 ? r.clearable : false, (114631 & 2048) != 0 ? r.category : null, (114631 & 4096) != 0 ? r.sender : null, (114631 & 8192) != 0 ? r.group : null, (114631 & 16384) != 0 ? r.conversationTitle : null, (114631 & 32768) != 0 ? r.titleIsSpeaker : true, (114631 & 65536) != 0 ? r.silent : false) : r;
        }
        String string2 = StringsKt.trimStart((CharSequence) StringsKt.removePrefix(StringsKt.trim((CharSequence) r.getTitle()).toString(), (CharSequence) str2)).toString();
        String string3 = (StringsKt.startsWith$default(string2, ":", false, 2, (Object) null) || StringsKt.startsWith$default(string2, "：", false, 2, (Object) null)) ? StringsKt.trim((CharSequence) StringsKt.drop(string2, 1)).toString() : "";
        return r.copy((114631 & 1) != 0 ? r.key : null, (114631 & 2) != 0 ? r.packageName : null, (114631 & 4) != 0 ? r.postedAtMs : 0L, (114631 & 8) != 0 ? r.title : str, (114631 & 16) != 0 ? r.text : null, (114631 & 32) != 0 ? r.messages : null, (114631 & 64) != 0 ? r.conversation : false, (114631 & 128) != 0 ? r.ongoing : false, (114631 & 256) != 0 ? r.groupSummary : false, (114631 & 512) != 0 ? r.foregroundService : false, (114631 & 1024) != 0 ? r.clearable : false, (114631 & 2048) != 0 ? r.category : null, (114631 & 4096) != 0 ? r.sender : (string3.length() <= 0 || Intrinsics.areEqual(string3, str)) ? null : string3, (114631 & 8192) != 0 ? r.group : Intrinsics.areEqual((Object) r.getGroup(), (Object) false) ? null : true, (114631 & 16384) != 0 ? r.conversationTitle : null, (114631 & 32768) != 0 ? r.titleIsSpeaker : false, (114631 & 65536) != 0 ? r.silent : false);
    }

    private final NoticeRecord chat(NoticeRecord r, String title, String text, boolean privateWithoutPrefix) {
        List<String> groupValues;
        String str;
        String str2 = title;
        MatchResult matchResultMatchEntire = StringsKt.isBlank(str2) ? null : SAID.matchEntire(text);
        String string = (matchResultMatchEntire == null || (groupValues = matchResultMatchEntire.getGroupValues()) == null || (str = groupValues.get(1)) == null) ? null : StringsKt.trim((CharSequence) str).toString();
        if (string == null) {
            string = "";
        }
        String str3 = string;
        if (matchResultMatchEntire == null || str3.length() == 0) {
            return r.copy((114631 & 1) != 0 ? r.key : null, (114631 & 2) != 0 ? r.packageName : null, (114631 & 4) != 0 ? r.postedAtMs : 0L, (114631 & 8) != 0 ? r.title : title, (114631 & 16) != 0 ? r.text : text, (114631 & 32) != 0 ? r.messages : null, (114631 & 64) != 0 ? r.conversation : false, (114631 & 128) != 0 ? r.ongoing : false, (114631 & 256) != 0 ? r.groupSummary : false, (114631 & 512) != 0 ? r.foregroundService : false, (114631 & 1024) != 0 ? r.clearable : false, (114631 & 2048) != 0 ? r.category : null, (114631 & 4096) != 0 ? r.sender : null, (114631 & 8192) != 0 ? r.group : (!privateWithoutPrefix || StringsKt.isBlank(str2)) ? null : false, (114631 & 16384) != 0 ? r.conversationTitle : null, (114631 & 32768) != 0 ? r.titleIsSpeaker : false, (114631 & 65536) != 0 ? r.silent : false);
        }
        return Intrinsics.areEqual(str3, StringsKt.trim((CharSequence) str2).toString()) ? r.copy((114631 & 1) != 0 ? r.key : null, (114631 & 2) != 0 ? r.packageName : null, (114631 & 4) != 0 ? r.postedAtMs : 0L, (114631 & 8) != 0 ? r.title : title, (114631 & 16) != 0 ? r.text : StringsKt.trim((CharSequence) matchResultMatchEntire.getGroupValues().get(2)).toString(), (114631 & 32) != 0 ? r.messages : null, (114631 & 64) != 0 ? r.conversation : false, (114631 & 128) != 0 ? r.ongoing : false, (114631 & 256) != 0 ? r.groupSummary : false, (114631 & 512) != 0 ? r.foregroundService : false, (114631 & 1024) != 0 ? r.clearable : false, (114631 & 2048) != 0 ? r.category : null, (114631 & 4096) != 0 ? r.sender : null, (114631 & 8192) != 0 ? r.group : false, (114631 & 16384) != 0 ? r.conversationTitle : null, (114631 & 32768) != 0 ? r.titleIsSpeaker : false, (114631 & 65536) != 0 ? r.silent : false) : r.copy((114631 & 1) != 0 ? r.key : null, (114631 & 2) != 0 ? r.packageName : null, (114631 & 4) != 0 ? r.postedAtMs : 0L, (114631 & 8) != 0 ? r.title : title, (114631 & 16) != 0 ? r.text : StringsKt.trim((CharSequence) matchResultMatchEntire.getGroupValues().get(2)).toString(), (114631 & 32) != 0 ? r.messages : null, (114631 & 64) != 0 ? r.conversation : false, (114631 & 128) != 0 ? r.ongoing : false, (114631 & 256) != 0 ? r.groupSummary : false, (114631 & 512) != 0 ? r.foregroundService : false, (114631 & 1024) != 0 ? r.clearable : false, (114631 & 2048) != 0 ? r.category : null, (114631 & 4096) != 0 ? r.sender : str3, (114631 & 8192) != 0 ? r.group : true, (114631 & 16384) != 0 ? r.conversationTitle : null, (114631 & 32768) != 0 ? r.titleIsSpeaker : false, (114631 & 65536) != 0 ? r.silent : false);
    }
}
