package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.agent.AttachedPage;
import com.wangzan101.mika.core.agent.QuoteMessage;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatCopy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003CDEB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00170\u0010J \u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00170\u00102\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010\u001c\u001a\u00020\u00052\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0010J\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005J \u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020\u0007J(\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020(\u0018\u00010\u00172\b\u0010)\u001a\u0004\u0018\u00010\u001e2\b\u0010*\u001a\u0004\u0018\u00010\u0005J\u000e\u0010+\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u001eJ\u000e\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020.J\u000e\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u000201J\u000e\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0007J\u0010\u00107\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u00010\u0005J\u0012\u00109\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\u0005J\u000e\u0010;\u001a\u00020\u00052\u0006\u0010<\u001a\u00020=J\u0016\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u000eJ\u000e\u0010B\u001a\u00020\u00052\u0006\u0010?\u001a\u00020@R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010%\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b&\u0010\nR\u000e\u00102\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u00105\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b6\u0010\n¨\u0006F"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatCopy;", "", "<init>", "()V", "greeting", "", "hour", "", "EMPTY_PROMPT", "getEMPTY_PROMPT", "()Ljava/lang/String;", "EMPTY_VALUE", "getEMPTY_VALUE", "chineseUi", "", "promos", "", "Lcom/wangzan101/mika/chat/ui/ChatCopy$Example;", "getPromos", "()Ljava/util/List;", "examples", "getExamples", "recommendationSeeds", "Lkotlin/Pair;", "retiredRecommendationSeeds", "context", "Landroid/content/Context;", "APP_TITLE", TerminalActivity.EXTRA_TITLE, "exchanges", "Lcom/wangzan101/mika/chat/ui/Exchange;", "plainTitle", "text", "branchTitle", "base", "suffix", "max", "KEPT_PAGE", "getKEPT_PAGE", "subtitle", "Lcom/wangzan101/mika/chat/ui/ChatCopy$Tone;", "ex", "place", "progressLine", RemoteStatus.PAUSED, NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", "clock", "ms", "", "VISIBLE_STEPS", "earlierSteps", "n", "BACKGROUND_NOTE", "getBACKGROUND_NOTE", "effectLabel", "effect", "declinedLabel", "code", "actionLine", "a", "Lcom/wangzan101/mika/chat/ui/StepAction;", "placeholder", "mode", "Lcom/wangzan101/mika/chat/ui/ComposerMode;", "hasHistory", "voicePlaceholder", "ExampleKind", "Example", "Tone", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatCopy {
    public static final int $stable = 0;
    public static final String APP_TITLE = "Mika";
    public static final ChatCopy INSTANCE = new ChatCopy();
    public static final int VISIBLE_STEPS = 5;

    /* JADX INFO: compiled from: ChatCopy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatCopy$ExampleKind;", "", "<init>", "(Ljava/lang/String;I)V", "Web", "Follow", "GroupChat", "Share", "Alarm", "Schedule", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum ExampleKind {
        Web,
        Follow,
        GroupChat,
        Share,
        Alarm,
        Schedule;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ExampleKind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ChatCopy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatCopy$Tone;", "", "<init>", "(Ljava/lang/String;I)V", "Accent", "Warn", "Ok", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Tone {
        Accent,
        Warn,
        Ok;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Tone> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ChatCopy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ComposerMode.values().length];
            try {
                iArr[ComposerMode.Busy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ComposerMode.Answer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ComposerMode.Idle.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ChatCopy() {
    }

    public final String greeting(int hour) {
        if (5 <= hour && hour < 11) {
            return UiTextKt.tr(R.string.chat_greeting_morning, new Object[0]);
        }
        if (11 <= hour && hour < 13) {
            return UiTextKt.tr(R.string.chat_greeting_noon, new Object[0]);
        }
        if (13 <= hour && hour < 18) {
            return UiTextKt.tr(R.string.chat_greeting_afternoon, new Object[0]);
        }
        if (18 <= hour && hour < 23) {
            return UiTextKt.tr(R.string.chat_greeting_evening, new Object[0]);
        }
        return UiTextKt.tr(R.string.chat_greeting_night, new Object[0]);
    }

    public final String getEMPTY_PROMPT() {
        return UiTextKt.tr(R.string.chat_empty_prompt, new Object[0]);
    }

    public final String getEMPTY_VALUE() {
        return UiTextKt.tr(R.string.chat_empty_value, new Object[0]);
    }

    /* JADX INFO: compiled from: ChatCopy.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatCopy$Example;", "", "kind", "Lcom/wangzan101/mika/chat/ui/ChatCopy$ExampleKind;", TerminalActivity.EXTRA_TITLE, "", PageDialog.PROMPT, "blurb", "<init>", "(Lcom/wangzan101/mika/chat/ui/ChatCopy$ExampleKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getKind", "()Lcom/wangzan101/mika/chat/ui/ChatCopy$ExampleKind;", "getTitle", "()Ljava/lang/String;", "getPrompt", "getBlurb", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Example {
        public static final int $stable = 0;
        private final String blurb;
        private final ExampleKind kind;
        private final String prompt;
        private final String title;

        public static /* synthetic */ Example copy$default(Example example, ExampleKind exampleKind, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                exampleKind = example.kind;
            }
            if ((i & 2) != 0) {
                str = example.title;
            }
            if ((i & 4) != 0) {
                str2 = example.prompt;
            }
            if ((i & 8) != 0) {
                str3 = example.blurb;
            }
            return example.copy(exampleKind, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ExampleKind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPrompt() {
            return this.prompt;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBlurb() {
            return this.blurb;
        }

        public final Example copy(ExampleKind kind, String title, String prompt, String blurb) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            return new Example(kind, title, prompt, blurb);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Example)) {
                return false;
            }
            Example example = (Example) other;
            return this.kind == example.kind && Intrinsics.areEqual(this.title, example.title) && Intrinsics.areEqual(this.prompt, example.prompt) && Intrinsics.areEqual(this.blurb, example.blurb);
        }

        public int hashCode() {
            int iHashCode = ((((this.kind.hashCode() * 31) + this.title.hashCode()) * 31) + this.prompt.hashCode()) * 31;
            String str = this.blurb;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Example(kind=" + this.kind + ", title=" + this.title + ", prompt=" + this.prompt + ", blurb=" + this.blurb + ")";
        }

        public Example(ExampleKind kind, String title, String prompt, String str) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(prompt, "prompt");
            this.kind = kind;
            this.title = title;
            this.prompt = prompt;
            this.blurb = str;
        }

        public /* synthetic */ Example(ExampleKind exampleKind, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(exampleKind, str, str2, (i & 8) != 0 ? null : str3);
        }

        public final String getBlurb() {
            return this.blurb;
        }

        public final ExampleKind getKind() {
            return this.kind;
        }

        public final String getPrompt() {
            return this.prompt;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    private final boolean chineseUi() {
        return Intrinsics.areEqual(UiTextKt.uiLocale().getLanguage(), "zh");
    }

    public final List<Example> getPromos() {
        Example[] exampleArr = new Example[3];
        exampleArr[0] = new Example(ExampleKind.Web, UiTextKt.tr(R.string.chat_example_github_star_title, new Object[0]), UiTextKt.tr(R.string.chat_example_github_star, new Object[0]), UiTextKt.tr(R.string.chat_example_github_star_blurb, new Object[0]));
        exampleArr[1] = new Example(ExampleKind.Follow, UiTextKt.tr(R.string.chat_example_follow_title, new Object[0]), UiTextKt.tr(R.string.chat_example_follow, new Object[0]), UiTextKt.tr(R.string.chat_example_follow_blurb, new Object[0]));
        exampleArr[2] = chineseUi() ? new Example(ExampleKind.GroupChat, UiTextKt.tr(R.string.chat_example_group_summary_title, new Object[0]), UiTextKt.tr(R.string.chat_example_group_summary, new Object[0]), UiTextKt.tr(R.string.chat_example_group_summary_blurb, new Object[0])) : new Example(ExampleKind.Share, UiTextKt.tr(R.string.chat_example_share_title, new Object[0]), UiTextKt.tr(R.string.chat_example_share, new Object[0]), UiTextKt.tr(R.string.chat_example_share_blurb, new Object[0]));
        return CollectionsKt.listOf((Object[]) exampleArr);
    }

    public final List<Example> getExamples() {
        return CollectionsKt.listOf((Object[]) new Example[]{new Example(ExampleKind.Alarm, UiTextKt.tr(R.string.chat_example_alarms_title, new Object[0]), UiTextKt.tr(R.string.chat_example_alarms, new Object[0]), null, 8, null), new Example(ExampleKind.Schedule, UiTextKt.tr(R.string.chat_example_schedule_title, new Object[0]), UiTextKt.tr(R.string.chat_example_schedule, new Object[0]), null, 8, null)});
    }

    public final List<Pair<String, String>> recommendationSeeds() {
        List<Example> examples = getExamples();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(examples, 10));
        for (Example example : examples) {
            arrayList.add(TuplesKt.to(example.getTitle(), example.getPrompt()));
        }
        return arrayList;
    }

    public final List<Pair<String, String>> retiredRecommendationSeeds(Context context) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        List<Pair> listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Integer.valueOf(R.string.chat_example_pdf_title), Integer.valueOf(R.string.chat_example_pdf)), TuplesKt.to(Integer.valueOf(R.string.chat_example_github_star_title), Integer.valueOf(R.string.chat_example_github_star)), TuplesKt.to(Integer.valueOf(R.string.chat_example_follow_title), Integer.valueOf(R.string.chat_example_follow)), TuplesKt.to(Integer.valueOf(R.string.chat_example_group_summary_title), Integer.valueOf(R.string.chat_example_group_summary))});
        EnumEntries<AppLanguage> entries = AppLanguage.getEntries();
        ArrayList<String> arrayList = new ArrayList();
        Iterator<AppLanguage> it = entries.iterator();
        while (it.hasNext()) {
            String tag = it.next().getTag();
            if (tag != null) {
                arrayList.add(tag);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(Locale.forLanguageTag(str));
            Resources resources = context.createConfigurationContext(configuration).getResources();
            ArrayList arrayList3 = new ArrayList();
            for (Pair pair : listListOf) {
                int iIntValue = ((Number) pair.component1()).intValue();
                int iIntValue2 = ((Number) pair.component2()).intValue();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(TuplesKt.to(resources.getString(iIntValue), resources.getString(iIntValue2)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                Pair pair2 = (Pair) objM9749constructorimpl;
                if (pair2 != null) {
                    arrayList3.add(pair2);
                }
            }
            CollectionsKt.addAll(arrayList2, arrayList3);
        }
        return CollectionsKt.distinct(arrayList2);
    }

    public final String title(List<Exchange> exchanges) {
        String strPlainTitle;
        Object next;
        String goal;
        Intrinsics.checkNotNullParameter(exchanges, "exchanges");
        Iterator<T> it = exchanges.iterator();
        do {
            strPlainTitle = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (StringsKt.isBlank(((Exchange) next).getGoal()));
        Exchange exchange = (Exchange) next;
        if (exchange != null && (goal = exchange.getGoal()) != null) {
            strPlainTitle = plainTitle(goal);
        }
        return strPlainTitle == null ? "" : strPlainTitle;
    }

    public final String plainTitle(String text) {
        String next;
        Intrinsics.checkNotNullParameter(text, "text");
        Iterator<String> it = StringsKt.lineSequence(ScreenCopy.INSTANCE.plain(AttachmentMessage.INSTANCE.plain(QuoteMessage.INSTANCE.words(AttachedPage.INSTANCE.words(text))))).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (StringsKt.isBlank(next));
        String str = next;
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        return string == null ? "" : string;
    }

    public static /* synthetic */ String branchTitle$default(ChatCopy chatCopy, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 24;
        }
        return chatCopy.branchTitle(str, str2, i);
    }

    public final String branchTitle(String base, String suffix, int max) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(max - suffix.length(), 0);
        int iCharCount = 0;
        for (int i = 0; iCharCount < base.length() && i < iCoerceAtLeast; i++) {
            iCharCount += Character.charCount(base.codePointAt(iCharCount));
        }
        String strSubstring = base.substring(0, iCharCount);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return StringsKt.trimEnd((CharSequence) strSubstring).toString() + suffix;
    }

    public final String getKEPT_PAGE() {
        return UiTextKt.tr(R.string.kept_chat_sub, new Object[0]);
    }

    public final Pair<String, Tone> subtitle(Exchange ex, String place) {
        ExchangeStatus status = ex != null ? ex.getStatus() : null;
        if (status == null) {
            return null;
        }
        if (Intrinsics.areEqual(status, ExchangeStatus.Working.INSTANCE)) {
            String str = place;
            return TuplesKt.to((str == null || StringsKt.isBlank(str)) ? UiTextKt.tr(R.string.chat_working, new Object[0]) : UiTextKt.tr(R.string.chat_working_on, place), Tone.Accent);
        }
        if (Intrinsics.areEqual(status, ExchangeStatus.WaitingUnlock.INSTANCE)) {
            return TuplesKt.to(UiTextKt.tr(R.string.chat_wait_unlock, new Object[0]), Tone.Warn);
        }
        if (status instanceof ExchangeStatus.Queued) {
            return TuplesKt.to(UiTextKt.tr(R.string.chat_queued, new Object[0]), Tone.Accent);
        }
        if ((status instanceof ExchangeStatus.NeedsTakeover) || (status instanceof ExchangeStatus.NeedsInput) || (status instanceof ExchangeStatus.NeedsConfirmation) || (status instanceof ExchangeStatus.Paused)) {
            return TuplesKt.to(UiTextKt.tr(R.string.chat_waiting_for_you, new Object[0]), Tone.Warn);
        }
        return null;
    }

    public final String progressLine(Exchange ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        if (paused(ex.getStatus())) {
            return UiTextKt.tr(R.string.chat_paused, new Object[0]);
        }
        String strLiveLine = ChatUiStateKt.liveLine(ex);
        return strLiveLine == null ? UiTextKt.tr(R.string.chat_working, new Object[0]) : strLiveLine;
    }

    public final boolean paused(ExchangeStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return (status instanceof ExchangeStatus.NeedsTakeover) || (status instanceof ExchangeStatus.NeedsInput) || (status instanceof ExchangeStatus.NeedsConfirmation) || (status instanceof ExchangeStatus.Paused) || Intrinsics.areEqual(status, ExchangeStatus.WaitingUnlock.INSTANCE);
    }

    public final String clock(long ms) {
        long jCoerceAtLeast = RangesKt.coerceAtLeast(ms / ((long) 1000), 0L);
        long j = 3600;
        long j2 = jCoerceAtLeast / j;
        long j3 = 60;
        long j4 = (jCoerceAtLeast % j) / j3;
        long j5 = jCoerceAtLeast % j3;
        String str = j2 > 0 ? String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j4), Long.valueOf(j5)}, 3)) : String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j5)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String earlierSteps(int n) {
        return UiTextKt.trPlural(R.plurals.chat_earlier_steps, n, new Object[0]);
    }

    public final String getBACKGROUND_NOTE() {
        return UiTextKt.tr(R.string.chat_background_note, new Object[0]);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r4.equals(com.wangzan101.mika.core.safety.guard.OperationGuards.NO_EFFECT) == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r4.equals("done") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        if (r4.equals("place_changed") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006d, code lost:
    
        if (r4.equals("unchanged") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
    
        return com.wangzan101.mika.i18n.UiTextKt.tr(com.wangzan101.mika.R.string.result_effective, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return com.wangzan101.mika.i18n.UiTextKt.tr(com.wangzan101.mika.R.string.result_unchanged, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        if (r4.equals("changed") == false) goto L35;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String effectLabel(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = ""
            if (r4 == 0) goto L87
            int r1 = r4.hashCode()
            r2 = 0
            switch(r1) {
                case -1844222469: goto L67;
                case -1402931637: goto L55;
                case -1293030532: goto L43;
                case 0: goto L3c;
                case 3089282: goto L33;
                case 329309647: goto L2a;
                case 438703592: goto L18;
                case 738943668: goto Le;
                default: goto Lc;
            }
        Lc:
            goto L79
        Le:
            java.lang.String r0 = "changed"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L4c
            goto L79
        L18:
            java.lang.String r0 = "small_change"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L21
            goto L79
        L21:
            int r3 = com.wangzan101.mika.R.string.effect_small_change
            java.lang.Object[] r4 = new java.lang.Object[r2]
            java.lang.String r0 = com.wangzan101.mika.i18n.UiTextKt.tr(r3, r4)
            goto L87
        L2a:
            java.lang.String r0 = "no_effect"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L70
            goto L79
        L33:
            java.lang.String r0 = "done"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L4c
            goto L79
        L3c:
            boolean r1 = r4.equals(r0)
            if (r1 != 0) goto L87
            goto L79
        L43:
            java.lang.String r0 = "place_changed"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L4c
            goto L79
        L4c:
            int r3 = com.wangzan101.mika.R.string.result_effective
            java.lang.Object[] r4 = new java.lang.Object[r2]
            java.lang.String r0 = com.wangzan101.mika.i18n.UiTextKt.tr(r3, r4)
            goto L87
        L55:
            java.lang.String r0 = "completed"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L5e
            goto L79
        L5e:
            int r3 = com.wangzan101.mika.R.string.result_completed
            java.lang.Object[] r4 = new java.lang.Object[r2]
            java.lang.String r0 = com.wangzan101.mika.i18n.UiTextKt.tr(r3, r4)
            goto L87
        L67:
            java.lang.String r0 = "unchanged"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L70
            goto L79
        L70:
            int r3 = com.wangzan101.mika.R.string.result_unchanged
            java.lang.Object[] r4 = new java.lang.Object[r2]
            java.lang.String r0 = com.wangzan101.mika.i18n.UiTextKt.tr(r3, r4)
            goto L87
        L79:
            java.lang.String r0 = r3.declinedLabel(r4)
            if (r0 != 0) goto L87
            int r3 = com.wangzan101.mika.R.string.step_failed
            java.lang.Object[] r4 = new java.lang.Object[r2]
            java.lang.String r0 = com.wangzan101.mika.i18n.UiTextKt.tr(r3, r4)
        L87:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.ui.ChatCopy.effectLabel(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (r2.equals("quote_not_from_user") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if (r2.equals("content_not_from_user") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return com.wangzan101.mika.i18n.UiTextKt.tr(com.wangzan101.mika.R.string.step_declined_not_said, new java.lang.Object[0]);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String declinedLabel(java.lang.String r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L5c
            int r1 = r2.hashCode()
            r0 = 0
            switch(r1) {
                case -32211058: goto L4a;
                case 159729745: goto L41;
                case 182333276: goto L2f;
                case 465391254: goto L1d;
                case 940111757: goto Lb;
                default: goto La;
            }
        La:
            goto L5c
        Lb:
            java.lang.String r1 = "edit_not_requested"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L14
            goto L5c
        L14:
            int r1 = com.wangzan101.mika.R.string.step_declined_not_asked
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.String r1 = com.wangzan101.mika.i18n.UiTextKt.tr(r1, r2)
            goto L5d
        L1d:
            java.lang.String r1 = "sensitive"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L26
            goto L5c
        L26:
            int r1 = com.wangzan101.mika.R.string.step_declined_sensitive
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.String r1 = com.wangzan101.mika.i18n.UiTextKt.tr(r1, r2)
            goto L5d
        L2f:
            java.lang.String r1 = "inference_not_requested"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L38
            goto L5c
        L38:
            int r1 = com.wangzan101.mika.R.string.step_declined_not_requested
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.String r1 = com.wangzan101.mika.i18n.UiTextKt.tr(r1, r2)
            goto L5d
        L41:
            java.lang.String r1 = "quote_not_from_user"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L53
            goto L5c
        L4a:
            java.lang.String r1 = "content_not_from_user"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L53
            goto L5c
        L53:
            int r1 = com.wangzan101.mika.R.string.step_declined_not_said
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.String r1 = com.wangzan101.mika.i18n.UiTextKt.tr(r1, r2)
            goto L5d
        L5c:
            r1 = 0
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.ui.ChatCopy.declinedLabel(java.lang.String):java.lang.String");
    }

    public final String actionLine(StepAction a) {
        Intrinsics.checkNotNullParameter(a, "a");
        String[] strArr = new String[3];
        strArr[0] = a.getLabel();
        String target = a.getTarget();
        if (target == null || StringsKt.isBlank(target)) {
            target = null;
        }
        strArr[1] = target;
        String strEffectLabel = effectLabel(a.getEffect());
        strArr[2] = StringsKt.isBlank(strEffectLabel) ? null : strEffectLabel;
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null);
    }

    public final String placeholder(ComposerMode mode, boolean hasHistory) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.chat_placeholder_busy, new Object[0]);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.chat_placeholder_answer, new Object[0]);
        }
        if (i == 3) {
            return hasHistory ? UiTextKt.tr(R.string.chat_placeholder_more, new Object[0]) : getEMPTY_PROMPT();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String voicePlaceholder(ComposerMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.voice_placeholder_busy, new Object[0]);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.voice_placeholder_answer, new Object[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.voice_placeholder_idle, new Object[0]);
    }
}
