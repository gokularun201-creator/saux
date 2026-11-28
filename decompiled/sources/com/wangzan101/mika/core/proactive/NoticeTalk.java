package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: NoticeTalk.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0017\u0018\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeTalk;", "", "<init>", "()V", "ITEMS_MAX", "", "APP_MAX", "TITLE_MAX", "TEXT_MAX", "REASON_MAX", "compose", "Lcom/wangzan101/mika/core/proactive/NoticeTalk$Composed;", "items", "", "Lcom/wangzan101/mika/core/proactive/NoticeTalk$Item;", "copy", "Lcom/wangzan101/mika/core/proactive/NoticeTalk$Copy;", "field", "", "s", "max", "SPECIAL", "plain", "Item", "Copy", "Composed", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeTalk {
    public static final int APP_MAX = 40;
    public static final NoticeTalk INSTANCE = new NoticeTalk();
    public static final int ITEMS_MAX = 6;
    public static final int REASON_MAX = 80;
    private static final String SPECIAL = "\\`*_[]<>&~#|";
    public static final int TEXT_MAX = 200;
    public static final int TITLE_MAX = 60;

    private NoticeTalk() {
    }

    /* JADX INFO: compiled from: NoticeTalk.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeTalk$Item;", "", KnowledgeIndex.APP, "", "time", TerminalActivity.EXTRA_TITLE, "text", HelperHandoff.KEY_REASON, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApp", "()Ljava/lang/String;", "getTime", "getTitle", "getText", "getReason", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Item {
        private final String app;
        private final String reason;
        private final String text;
        private final String time;
        private final String title;

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = item.app;
            }
            if ((i & 2) != 0) {
                str2 = item.time;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = item.title;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = item.text;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = item.reason;
            }
            return item.copy(str, str6, str7, str8, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getApp() {
            return this.app;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTime() {
            return this.time;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Item copy(String app, String time, String title, String text, String reason) {
            Intrinsics.checkNotNullParameter(app, "app");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Item(app, time, title, text, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.app, item.app) && Intrinsics.areEqual(this.time, item.time) && Intrinsics.areEqual(this.title, item.title) && Intrinsics.areEqual(this.text, item.text) && Intrinsics.areEqual(this.reason, item.reason);
        }

        public int hashCode() {
            return (((((((this.app.hashCode() * 31) + this.time.hashCode()) * 31) + this.title.hashCode()) * 31) + this.text.hashCode()) * 31) + this.reason.hashCode();
        }

        public String toString() {
            return "Item(app=" + this.app + ", time=" + this.time + ", title=" + this.title + ", text=" + this.text + ", reason=" + this.reason + ")";
        }

        public Item(String app, String time, String title, String text, String reason) {
            Intrinsics.checkNotNullParameter(app, "app");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.app = app;
            this.time = time;
            this.title = title;
            this.text = text;
            this.reason = reason;
        }

        public final String getApp() {
            return this.app;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getText() {
            return this.text;
        }

        public final String getTime() {
            return this.time;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: compiled from: NoticeTalk.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001BK\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeTalk$Copy;", "", "intro", "Lkotlin/Function1;", "", "", HelperHandoff.KEY_REASON, "more", "outro", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "getIntro", "()Lkotlin/jvm/functions/Function1;", "getReason", "getMore", "getOutro", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Copy {
        private final Function1<Integer, String> intro;
        private final Function1<Integer, String> more;
        private final String outro;
        private final Function1<String, String> reason;

        /* JADX WARN: Multi-variable type inference failed */
        public Copy(Function1<? super Integer, String> intro, Function1<? super String, String> reason, Function1<? super Integer, String> more, String outro) {
            Intrinsics.checkNotNullParameter(intro, "intro");
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(more, "more");
            Intrinsics.checkNotNullParameter(outro, "outro");
            this.intro = intro;
            this.reason = reason;
            this.more = more;
            this.outro = outro;
        }

        public final Function1<Integer, String> getIntro() {
            return this.intro;
        }

        public final Function1<Integer, String> getMore() {
            return this.more;
        }

        public final String getOutro() {
            return this.outro;
        }

        public final Function1<String, String> getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: NoticeTalk.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeTalk$Composed;", "", "text", "", "shown", "", "<init>", "(Ljava/lang/String;I)V", "getText", "()Ljava/lang/String;", "getShown", "()I", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Composed {
        private final int shown;
        private final String text;

        public Composed(String text, int i) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.shown = i;
        }

        public final int getShown() {
            return this.shown;
        }

        public final String getText() {
            return this.text;
        }
    }

    public final Composed compose(List<Item> items, Copy copy) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(copy, "copy");
        if (items.isEmpty()) {
            return null;
        }
        List listTake = CollectionsKt.take(items, 6);
        StringBuilder sb = new StringBuilder();
        sb.append(copy.getIntro().invoke(Integer.valueOf(listTake.size())));
        int i = 0;
        for (Object obj : listTake) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Item item = (Item) obj;
            sb.append("\n\n**");
            NoticeTalk noticeTalk = INSTANCE;
            String strField = noticeTalk.field(item.getTitle(), 60);
            sb.append(i2).append(". ").append(noticeTalk.field(item.getApp(), 40));
            if (strField.length() > 0) {
                sb.append(" · ").append(strField);
            }
            if (!StringsKt.isBlank(item.getTime())) {
                sb.append(" · ").append(noticeTalk.field(item.getTime(), 40));
            }
            sb.append("**");
            String strField2 = noticeTalk.field(item.getText(), 200);
            if (strField2.length() > 0) {
                sb.append("\n“").append(strField2).append(Typography.rightDoubleQuote);
            }
            String strField3 = noticeTalk.field(item.getReason(), 80);
            if (strField3.length() > 0) {
                sb.append('\n').append(copy.getReason().invoke(strField3));
            }
            i = i2;
        }
        if (items.size() > listTake.size()) {
            sb.append("\n\n").append(copy.getMore().invoke(Integer.valueOf(items.size() - listTake.size())));
        }
        sb.append("\n\n").append(copy.getOutro());
        return new Composed(sb.toString(), listTake.size());
    }

    private final String field(String s, int max) {
        return plain(NoticeFilter.INSTANCE.clean$core(s, max));
    }

    public final String plain(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        StringBuilder sb = new StringBuilder(s.length() + 8);
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = s.charAt(i);
            if (StringsKt.contains$default((CharSequence) SPECIAL, cCharAt, false, 2, (Object) null)) {
                sb.append('\\');
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }
}
