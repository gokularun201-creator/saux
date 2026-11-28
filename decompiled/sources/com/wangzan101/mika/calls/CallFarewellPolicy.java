package com.wangzan101.mika.calls;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CallFarewellPolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005J\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/calls/CallFarewellPolicy;", "", "<init>", "()V", "THANKS", "", "COURTESY", "CLOSING_CONTEXT", "GOODBYE", "SELF_HANGUP", "REQUEST_HANGUP", "splitClause", "Lkotlin/text/Regex;", "spaces", "closing", "beforeClosing", "afterClosing", "quoteOrQuestion", "reportedSpeech", "settledEnding", "isAssistantClosing", "", "text", "isExplicitCallerFarewell", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallFarewellPolicy {
    private static final String CLOSING_CONTEXT = "(?:那)?就(?:先)?这样吧|(?:我这边|我)?没(?:有)?别的事了|不打扰了|(?:改天|回头)再聊";
    private static final String COURTESY = "好(?:的|吧|啊)?|行(?:吧|啊)?|嗯{1,3}|那(?:好吧?)?|谢谢(?:你|您)?(?:啊|了)?|多谢|辛苦了";
    private static final String GOODBYE = "(?:再见|拜拜)(?:啊|啦|了)?";
    private static final String REQUEST_HANGUP = "(?:(?:麻烦|请)(?:你|您)?(?:帮我)?(?:先)?(?:挂断(?:电话)?(?:吧|了|一下)?|挂(?:一下)?电话(?:吧|了)?)|(?:你|您)(?:可以|先)?挂(?:断)?(?:电话)?(?:了|吧|了吧)|(?:可以|请)(?:直接)?结束(?:这次)?通话(?:了|吧)?|(?:可以|请)(?:直接)?挂断(?:电话)?(?:了|吧)?|挂(?:断)?电话吧|挂断吧|可以挂了)";
    private static final String SELF_HANGUP = "(?:我(?:们|这边)?)(?:就)?(?:先)?挂(?:断)?(?:电话)?了(?:啊|啦|吧)?";
    public static final CallFarewellPolicy INSTANCE = new CallFarewellPolicy();
    private static final Regex splitClause = new Regex("[,，、。.!！；;]+");
    private static final Regex spaces = new Regex("[ \\t\\r\\n\u3000]+");
    private static final Regex closing = new Regex("(?:好(?:的|吧|啊)?|行(?:吧|啊)?|嗯{1,3}|那(?:好吧?)?|谢谢(?:你|您)?(?:啊|了)?|多谢|辛苦了){0,4}(?:(?:(?:再见|拜拜)(?:啊|啦|了)?){1,2}|(?:我(?:们|这边)?)(?:就)?(?:先)?挂(?:断)?(?:电话)?了(?:啊|啦|吧)?|(?:(?:麻烦|请)(?:你|您)?(?:帮我)?(?:先)?(?:挂断(?:电话)?(?:吧|了|一下)?|挂(?:一下)?电话(?:吧|了)?)|(?:你|您)(?:可以|先)?挂(?:断)?(?:电话)?(?:了|吧|了吧)|(?:可以|请)(?:直接)?结束(?:这次)?通话(?:了|吧)?|(?:可以|请)(?:直接)?挂断(?:电话)?(?:了|吧)?|挂(?:断)?电话吧|挂断吧|可以挂了))(?:谢谢(?:你|您)?(?:啊|了)?|多谢|辛苦了)?");
    private static final Regex beforeClosing = new Regex("(?:好(?:的|吧|啊)?|行(?:吧|啊)?|嗯{1,3}|那(?:好吧?)?|谢谢(?:你|您)?(?:啊|了)?|多谢|辛苦了)|(?:(?:那)?就(?:先)?这样吧|(?:我这边|我)?没(?:有)?别的事了|不打扰了|(?:改天|回头)再聊)");
    private static final String THANKS = "谢谢(?:你|您)?(?:啊|了)?|多谢|辛苦了";
    private static final Regex afterClosing = new Regex(THANKS);
    private static final String quoteOrQuestion = "?？\"'“”‘’「」『』《》〈〉＂＇";
    private static final Regex reportedSpeech = new Regex("例如|比如|举例|示例|假如|假设|假设说|引用|原话|(?:的|这)句(?:话)?|(?:可以|可|建议|不妨|就|应该|请|要|试着|用来)(?:先|直接|跟\\S{1,8}|对\\S{1,8}|这么|这样)?(?:说|回答|回复|念)|(?:他说|她说|对方说|他当时说|她当时说|转述|复述)[：:]?");
    private static final Regex settledEnding = new Regex("(?:那|好|行)?(?:我们)?(?:就(?:先)?这样|先这样|(?:就|先)(?:到这里|聊到这里|说到这里))(?:吧|了)?|(?:那)?(?:我)?(?:就)?(?:先)?不打扰(?:您|你)?了|祝您(?:顺利|生活愉快)");
    public static final int $stable = 8;

    private CallFarewellPolicy() {
    }

    public final boolean isAssistantClosing(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (isExplicitCallerFarewell(text)) {
            return true;
        }
        int length = text.length();
        if (1 <= length && length < 181) {
            String str = text;
            int i = 0;
            while (true) {
                String str2 = null;
                if (i < str.length()) {
                    if (!StringsKt.contains$default((CharSequence) quoteOrQuestion, str.charAt(i), false, 2, (Object) null)) {
                        i++;
                    }
                } else {
                    String strReplace = spaces.replace(str, "");
                    if (reportedSpeech.containsMatchIn(strReplace)) {
                        return false;
                    }
                    List<String> listSplit = splitClause.split(strReplace, 0);
                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                    while (listIterator.hasPrevious()) {
                        String strPrevious = listIterator.previous();
                        if (strPrevious.length() > 0) {
                            str2 = strPrevious;
                            break;
                        }
                    }
                    String str3 = str2;
                    if (str3 == null) {
                        return false;
                    }
                    return settledEnding.matches(str3);
                }
            }
        }
        return false;
    }

    public final boolean isExplicitCallerFarewell(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int length = text.length();
        if (1 <= length && length < 101) {
            String str = text;
            for (int i = 0; i < str.length(); i++) {
                if (!StringsKt.contains$default((CharSequence) quoteOrQuestion, str.charAt(i), false, 2, (Object) null)) {
                }
            }
            List<String> listSplit = splitClause.split(str, 0);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit, 10));
            Iterator<T> it = listSplit.iterator();
            while (it.hasNext()) {
                arrayList.add(spaces.replace((String) it.next(), ""));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            ArrayList<String> arrayList3 = arrayList2;
            int size = arrayList3.size();
            if (1 <= size && size < 9) {
                boolean z = false;
                for (String str2 : arrayList3) {
                    if (closing.matches(str2)) {
                        z = true;
                    } else if (z || !beforeClosing.matches(str2)) {
                        if (!z || !afterClosing.matches(str2)) {
                            return false;
                        }
                    }
                }
                return z;
            }
        }
        return false;
    }
}
