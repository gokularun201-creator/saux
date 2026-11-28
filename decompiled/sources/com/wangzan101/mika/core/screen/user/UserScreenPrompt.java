package com.wangzan101.mika.core.screen.user;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: UserScreenPrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ(\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eJ&\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000eJ \u0010\u0018\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u0012J,\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u001d2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/core/screen/user/UserScreenPrompt;", "", "<init>", "()V", "GIST_CHARS", "", "TIME", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "time", "", MainScreenWatch.KEY_AT, "", "zone", "Ljava/time/ZoneId;", "said", "id", "screen", "Lcom/wangzan101/mika/core/screen/user/UserScreen;", "words", "detail", "noWords", "", "askVision", "earlier", "gist", "collapse", "text", "lookup", "Lkotlin/Function1;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserScreenPrompt {
    public static final int GIST_CHARS = 40;
    public static final UserScreenPrompt INSTANCE = new UserScreenPrompt();
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("MMM d HH:mm", Locale.ENGLISH);

    private UserScreenPrompt() {
    }

    public final String time(long at, ZoneId zone) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        String str = TIME.format(Instant.ofEpochMilli(at).atZone(zone));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String said(String id, UserScreen screen, String words, ZoneId zone) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(zone, "zone");
        if (screen == null) {
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{Feedback.INSTANCE.format("user_screen.missing", TuplesKt.to("id", id)), words});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listListOf) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
        }
        Pair[] pairArr = {TuplesKt.to(KnowledgeIndex.APP, screen.getApp()), TuplesKt.to("time", time(screen.getTakenAt(), zone)), TuplesKt.to("words", words)};
        if (screen.getBlocked() && words.length() == 0) {
            return Feedback.INSTANCE.format("user_screen.blocked", (Pair[]) Arrays.copyOf(pairArr, 3));
        }
        if (screen.getBlocked()) {
            return Feedback.INSTANCE.format("user_screen.blocked_with_words", (Pair[]) Arrays.copyOf(pairArr, 3));
        }
        return words.length() == 0 ? Feedback.INSTANCE.format("user_screen.sent", (Pair[]) Arrays.copyOf(pairArr, 3)) : Feedback.INSTANCE.format("user_screen.sent_with_words", (Pair[]) Arrays.copyOf(pairArr, 3));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0098  */
    public final String detail(UserScreen screen, boolean noWords, boolean askVision, ZoneId zone) {
        String str;
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(zone, "zone");
        if (screen.getBlocked()) {
            return Feedback.INSTANCE.get("user_screen.blocked_reply");
        }
        String strWrap = screen.getLines().isEmpty() ? Feedback.INSTANCE.get("user_screen.no_text") : Untrusted.INSTANCE.wrap(CollectionsKt.joinToString$default(screen.getLines(), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.screen.user.UserScreenPrompt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserScreenPrompt.detail$lambda$0((ScreenLine) obj);
            }
        }, 30, null));
        Feedback feedback = Feedback.INSTANCE;
        Pair<String, ? extends Object>[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("id", screen.getId());
        pairArr[1] = TuplesKt.to(KnowledgeIndex.APP, screen.getApp());
        String packageName = screen.getPackageName();
        if (packageName == null) {
            str = null;
        } else {
            if (Intrinsics.areEqual(packageName, screen.getApp())) {
                packageName = null;
            }
            if (packageName != null) {
                str = "(" + packageName + ")";
            } else {
                str = null;
            }
        }
        if (str == null) {
            str = "";
        }
        pairArr[2] = TuplesKt.to(MainScreenWatch.KEY_PACKAGE, str);
        pairArr[3] = TuplesKt.to("time", time(screen.getTakenAt(), zone));
        pairArr[4] = TuplesKt.to("lines", strWrap);
        String[] strArr = new String[3];
        strArr[0] = feedback.format("user_screen.detail", pairArr);
        String str2 = Feedback.INSTANCE.get("user_screen.ask_vision");
        if (!askVision) {
            str2 = null;
        }
        strArr[1] = str2;
        strArr[2] = noWords ? Feedback.INSTANCE.get("user_screen.no_words") : null;
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), "\n\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence detail$lambda$0(ScreenLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "(" + it.getX() + "," + it.getY() + ") " + it.getText();
    }

    public final String earlier(String id, UserScreen screen, ZoneId zone) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(zone, "zone");
        if (screen == null) {
            return Feedback.INSTANCE.format("user_screen.missing", TuplesKt.to("id", id));
        }
        Pair[] pairArr = {TuplesKt.to("id", id), TuplesKt.to(KnowledgeIndex.APP, screen.getApp()), TuplesKt.to("time", time(screen.getTakenAt(), zone))};
        if (screen.getBlocked()) {
            return Feedback.INSTANCE.format("user_screen.earlier_blocked", (Pair[]) Arrays.copyOf(pairArr, 3));
        }
        String strGist = gist(screen);
        if (strGist == null) {
            return Feedback.INSTANCE.format("user_screen.earlier_blank", (Pair[]) Arrays.copyOf(pairArr, 3));
        }
        Feedback feedback = Feedback.INSTANCE;
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.addSpread(pairArr);
        spreadBuilder.add(TuplesKt.to("gist", strGist));
        return feedback.format("user_screen.earlier", (Pair[]) spreadBuilder.toArray(new Pair[spreadBuilder.size()]));
    }

    public final String gist(UserScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        List<ScreenLine> lines = screen.getLines();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(lines, 10));
        Iterator<T> it = lines.iterator();
        while (it.hasNext()) {
            arrayList.add(((ScreenLine) it.next()).getText());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() >= 2) {
                arrayList2.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, StringUtils.SPACE, null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() == 0) {
            return null;
        }
        String str = strJoinToString$default;
        if (str.length() <= 40) {
            return str;
        }
        return StringsKt.take(str, 40) + "…";
    }

    public final String collapse(String text, Function1<? super String, UserScreen> lookup, ZoneId zone) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(lookup, "lookup");
        Intrinsics.checkNotNullParameter(zone, "zone");
        UserScreenMessage.Parsed parsed = UserScreenMessage.INSTANCE.parse(text);
        if (!parsed.getHasScreen()) {
            return text;
        }
        List<String> screens = parsed.getScreens();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(screens, 10));
        for (String str : screens) {
            arrayList.add(INSTANCE.earlier(str, lookup.invoke(str), zone));
        }
        List listPlus = CollectionsKt.plus((Collection<? extends String>) arrayList, StringsKt.replace$default(parsed.getWords(), '\n', ' ', false, 4, (Object) null));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listPlus) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList2, StringUtils.SPACE, null, null, 0, null, null, 62, null);
    }
}
