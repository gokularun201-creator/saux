package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.proactive.LearnRunner;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: QuoteMessage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u000f\u0010\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0018\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/agent/QuoteMessage;", "", "<init>", "()V", "MAX_CHARS", "", "clip", "", "text", "compose", "quote", "Lcom/wangzan101/mika/core/agent/QuoteMessage$Quote;", "words", "parse", "Lcom/wangzan101/mika/core/agent/QuoteMessage$Parsed;", "From", "Quote", "Parsed", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QuoteMessage {
    public static final QuoteMessage INSTANCE = new QuoteMessage();
    public static final int MAX_CHARS = 1000;

    private QuoteMessage() {
    }

    /* JADX INFO: compiled from: QuoteMessage.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/agent/QuoteMessage$From;", "", "header", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "Mika", "You", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum From {
        Mika("> [Quoting your earlier reply]"),
        You("> [Quoting my earlier message]");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String header;

        public static EnumEntries<From> getEntries() {
            return $ENTRIES;
        }

        From(String str) {
            this.header = str;
        }

        public final String getHeader() {
            return this.header;
        }
    }

    /* JADX INFO: compiled from: QuoteMessage.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/agent/QuoteMessage$Quote;", "", MainScreenWatch.KEY_FROM, "Lcom/wangzan101/mika/core/agent/QuoteMessage$From;", "text", "", "<init>", "(Lcom/wangzan101/mika/core/agent/QuoteMessage$From;Ljava/lang/String;)V", "getFrom", "()Lcom/wangzan101/mika/core/agent/QuoteMessage$From;", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Quote {
        private final From from;
        private final String text;

        public static /* synthetic */ Quote copy$default(Quote quote, From from, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                from = quote.from;
            }
            if ((i & 2) != 0) {
                str = quote.text;
            }
            return quote.copy(from, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final From getFrom() {
            return this.from;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Quote copy(From from, String text) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Quote(from, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Quote)) {
                return false;
            }
            Quote quote = (Quote) other;
            return this.from == quote.from && Intrinsics.areEqual(this.text, quote.text);
        }

        public int hashCode() {
            return (this.from.hashCode() * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Quote(from=" + this.from + ", text=" + this.text + ")";
        }

        public Quote(From from, String text) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(text, "text");
            this.from = from;
            this.text = text;
        }

        public final From getFrom() {
            return this.from;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: QuoteMessage.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/agent/QuoteMessage$Parsed;", "", "quote", "Lcom/wangzan101/mika/core/agent/QuoteMessage$Quote;", "words", "", "<init>", "(Lcom/wangzan101/mika/core/agent/QuoteMessage$Quote;Ljava/lang/String;)V", "getQuote", "()Lcom/wangzan101/mika/core/agent/QuoteMessage$Quote;", "getWords", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Parsed {
        private final Quote quote;
        private final String words;

        public static /* synthetic */ Parsed copy$default(Parsed parsed, Quote quote, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                quote = parsed.quote;
            }
            if ((i & 2) != 0) {
                str = parsed.words;
            }
            return parsed.copy(quote, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Quote getQuote() {
            return this.quote;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getWords() {
            return this.words;
        }

        public final Parsed copy(Quote quote, String words) {
            Intrinsics.checkNotNullParameter(words, "words");
            return new Parsed(quote, words);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Parsed)) {
                return false;
            }
            Parsed parsed = (Parsed) other;
            return Intrinsics.areEqual(this.quote, parsed.quote) && Intrinsics.areEqual(this.words, parsed.words);
        }

        public int hashCode() {
            Quote quote = this.quote;
            return ((quote == null ? 0 : quote.hashCode()) * 31) + this.words.hashCode();
        }

        public String toString() {
            return "Parsed(quote=" + this.quote + ", words=" + this.words + ")";
        }

        public Parsed(Quote quote, String words) {
            Intrinsics.checkNotNullParameter(words, "words");
            this.quote = quote;
            this.words = words;
        }

        public final Quote getQuote() {
            return this.quote;
        }

        public final String getWords() {
            return this.words;
        }
    }

    public final String clip(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String string = StringsKt.trim((CharSequence) text).toString();
        if (string.length() <= 1000) {
            return string;
        }
        return StringsKt.trimEnd((CharSequence) StringsKt.take(string, 1000)).toString() + "…";
    }

    public final String compose(Quote quote, String words) {
        String strClip;
        Intrinsics.checkNotNullParameter(words, "words");
        if (quote != null && (strClip = INSTANCE.clip(quote.getText())) != null) {
            if (strClip.length() <= 0) {
                strClip = null;
            }
            if (strClip != null) {
                List listListOf = CollectionsKt.listOf(quote.getFrom().getHeader());
                List<String> listLines = StringsKt.lines(strClip);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLines, 10));
                for (String str : listLines) {
                    arrayList.add(StringsKt.isBlank(str) ? LearnRunner.MERGE_INTO : "> " + str);
                }
                String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), StringUtils.LF, null, null, 0, null, null, 62, null);
                return words.length() == 0 ? strJoinToString$default : strJoinToString$default + "\n\n" + words;
            }
        }
        return words;
    }

    public final Parsed parse(String text) {
        From next;
        String header;
        String str;
        Intrinsics.checkNotNullParameter(text, "text");
        List<String> listLines = StringsKt.lines(text);
        Iterator<From> it = From.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            header = next.getHeader();
            str = (String) CollectionsKt.firstOrNull((List) listLines);
        } while (!Intrinsics.areEqual(header, str != null ? StringsKt.trim((CharSequence) str).toString() : null));
        From from = next;
        if (from == null) {
            return new Parsed(null, text);
        }
        ArrayList arrayList = new ArrayList();
        int i = 1;
        while (i < listLines.size() && StringsKt.startsWith$default(listLines.get(i), LearnRunner.MERGE_INTO, false, 2, (Object) null)) {
            arrayList.add(StringsKt.removePrefix(StringsKt.removePrefix(listLines.get(i), (CharSequence) LearnRunner.MERGE_INTO), (CharSequence) StringUtils.SPACE));
            i++;
        }
        return new Parsed(new Quote(from, StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null)).toString()), StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(CollectionsKt.drop(listLines, i), StringUtils.LF, null, null, 0, null, null, 62, null)).toString());
    }

    public final String words(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return parse(text).getWords();
    }
}
