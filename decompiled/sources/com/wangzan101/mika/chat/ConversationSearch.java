package com.wangzan101.mika.chat;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.chat.ui.AttachmentMessage;
import com.wangzan101.mika.chat.ui.ChatTarget;
import com.wangzan101.mika.core.agent.AttachedPage;
import com.wangzan101.mika.core.agent.AttachmentLines;
import com.wangzan101.mika.core.agent.QuoteMessage;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.core.screen.user.UserScreenMessage;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ConversationSearch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u0000 <2\u00020\u0001:\u000589:;<B7\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0003¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\u0006\u0010\u0012\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007H\u0086@¢\u0006\u0002\u0010\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0014H\u0002J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00072\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020!H\u0002J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010#\u001a\u00020\u0004H\u0002J&\u0010$\u001a\u0004\u0018\u00010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00072\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0002J\u0010\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020%H\u0002J\u0018\u0010*\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010+\u001a\u00020!H\u0002J\u0018\u0010,\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010+\u001a\u00020!H\u0002J(\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020!2\u0006\u00102\u001a\u00020/H\u0002J\u0018\u00103\u001a\u00020/2\u0006\u00104\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u0004H\u0002J*\u00106\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007H\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\rj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/wangzan101/mika/chat/ConversationSearch;", "", "fileOf", "Lkotlin/Function1;", "", "Ljava/io/File;", "turnsOf", "", "Lcom/wangzan101/mika/core/agent/Turn;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "lock", "cache", "Ljava/util/HashMap;", "Lcom/wangzan101/mika/chat/ConversationSearch$Entry;", "Lkotlin/collections/HashMap;", "titleMatches", "Lcom/wangzan101/mika/chat/ConversationHit;", SearchIntents.EXTRA_QUERY, "candidates", "Lcom/wangzan101/mika/chat/ConversationSummary;", "search", "Lcom/wangzan101/mika/chat/SearchResult;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "", "body", "Lcom/wangzan101/mika/chat/ConversationSearch$Body;", "c", "visibleText", "Lcom/wangzan101/mika/chat/ConversationSearch$Segment;", "t", "turnIndex", "", "shown", "text", "bestSegment", "Lcom/wangzan101/mika/chat/ConversationSearch$Best;", "segments", "terms", "window", "best", "safeStart", "index", "safeEnd", "score", "titleAll", "", "bodyAll", "titleCount", "titlePrefix", "prefix", TerminalActivity.EXTRA_TITLE, "term", "ranked", "hits", "Entry", "Segment", "Body", "Best", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConversationSearch {
    public static final int MAX_HITS = 100;
    private static final int MAX_TERMS = 8;
    private static final int SNIPPET_AFTER = 48;
    private static final int SNIPPET_BEFORE = 24;
    private final HashMap<String, Entry> cache;
    private final Function1<String, File> fileOf;
    private final Object lock;
    private final Function1<File, List<Turn>> turnsOf;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex SPACE = new Regex("[\\s\\u3000\\u00A0]+");

    private final int score(boolean titleAll, boolean bodyAll, int titleCount, boolean titlePrefix) {
        int i;
        if (titleAll) {
            i = 100;
        } else {
            i = titleCount > 0 ? 40 : 0;
        }
        return i + (bodyAll ? 30 : 0) + (titleCount * 5) + (titlePrefix ? 15 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConversationSearch(Function1<? super String, ? extends File> fileOf, Function1<? super File, ? extends List<Turn>> turnsOf) {
        Intrinsics.checkNotNullParameter(fileOf, "fileOf");
        Intrinsics.checkNotNullParameter(turnsOf, "turnsOf");
        this.fileOf = fileOf;
        this.turnsOf = turnsOf;
        this.lock = new Object();
        this.cache = new HashMap<>();
    }

    /* JADX INFO: compiled from: ConversationSearch.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/chat/ConversationSearch$Entry;", "", "updatedAt", "", "body", "Lcom/wangzan101/mika/chat/ConversationSearch$Body;", "<init>", "(JLcom/wangzan101/mika/chat/ConversationSearch$Body;)V", "getUpdatedAt", "()J", "getBody", "()Lcom/wangzan101/mika/chat/ConversationSearch$Body;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Entry {
        private final Body body;
        private final long updatedAt;

        public static /* synthetic */ Entry copy$default(Entry entry, long j, Body body, int i, Object obj) {
            if ((i & 1) != 0) {
                j = entry.updatedAt;
            }
            if ((i & 2) != 0) {
                body = entry.body;
            }
            return entry.copy(j, body);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getUpdatedAt() {
            return this.updatedAt;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Body getBody() {
            return this.body;
        }

        public final Entry copy(long updatedAt, Body body) {
            Intrinsics.checkNotNullParameter(body, "body");
            return new Entry(updatedAt, body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return this.updatedAt == entry.updatedAt && Intrinsics.areEqual(this.body, entry.body);
        }

        public int hashCode() {
            return (Long.hashCode(this.updatedAt) * 31) + this.body.hashCode();
        }

        public String toString() {
            return "Entry(updatedAt=" + this.updatedAt + ", body=" + this.body + ")";
        }

        public Entry(long j, Body body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.updatedAt = j;
            this.body = body;
        }

        public final Body getBody() {
            return this.body;
        }

        public final long getUpdatedAt() {
            return this.updatedAt;
        }
    }

    /* JADX INFO: compiled from: ConversationSearch.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/chat/ConversationSearch$Segment;", "", "text", "", "target", "Lcom/wangzan101/mika/chat/ui/ChatTarget;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/chat/ui/ChatTarget;)V", "getText", "()Ljava/lang/String;", "getTarget", "()Lcom/wangzan101/mika/chat/ui/ChatTarget;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Segment {
        private final ChatTarget target;
        private final String text;

        public static /* synthetic */ Segment copy$default(Segment segment, String str, ChatTarget chatTarget, int i, Object obj) {
            if ((i & 1) != 0) {
                str = segment.text;
            }
            if ((i & 2) != 0) {
                chatTarget = segment.target;
            }
            return segment.copy(str, chatTarget);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ChatTarget getTarget() {
            return this.target;
        }

        public final Segment copy(String text, ChatTarget target) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(target, "target");
            return new Segment(text, target);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Segment)) {
                return false;
            }
            Segment segment = (Segment) other;
            return Intrinsics.areEqual(this.text, segment.text) && Intrinsics.areEqual(this.target, segment.target);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.target.hashCode();
        }

        public String toString() {
            return "Segment(text=" + this.text + ", target=" + this.target + ")";
        }

        public Segment(String text, ChatTarget target) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(target, "target");
            this.text = text;
            this.target = target;
        }

        public final ChatTarget getTarget() {
            return this.target;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: ConversationSearch.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/chat/ConversationSearch$Body;", "", "segments", "", "Lcom/wangzan101/mika/chat/ConversationSearch$Segment;", "firstUser", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getSegments", "()Ljava/util/List;", "getFirstUser", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Body {
        private final String firstUser;
        private final List<Segment> segments;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Body copy$default(Body body, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = body.segments;
            }
            if ((i & 2) != 0) {
                str = body.firstUser;
            }
            return body.copy(list, str);
        }

        public final List<Segment> component1() {
            return this.segments;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFirstUser() {
            return this.firstUser;
        }

        public final Body copy(List<Segment> segments, String firstUser) {
            Intrinsics.checkNotNullParameter(segments, "segments");
            return new Body(segments, firstUser);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Body)) {
                return false;
            }
            Body body = (Body) other;
            return Intrinsics.areEqual(this.segments, body.segments) && Intrinsics.areEqual(this.firstUser, body.firstUser);
        }

        public int hashCode() {
            int iHashCode = this.segments.hashCode() * 31;
            String str = this.firstUser;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Body(segments=" + this.segments + ", firstUser=" + this.firstUser + ")";
        }

        public Body(List<Segment> segments, String str) {
            Intrinsics.checkNotNullParameter(segments, "segments");
            this.segments = segments;
            this.firstUser = str;
        }

        public final String getFirstUser() {
            return this.firstUser;
        }

        public final List<Segment> getSegments() {
            return this.segments;
        }
    }

    public final List<ConversationHit> titleMatches(String query, List<ConversationSummary> candidates) {
        ConversationHit conversationHit;
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        List<String> listTermsOf = INSTANCE.termsOf(query);
        if (listTermsOf.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (ConversationSummary conversationSummary : candidates) {
            List<String> list = listTermsOf;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boolean.valueOf(StringsKt.contains((CharSequence) conversationSummary.getTitle(), (CharSequence) it.next(), true)));
            }
            ArrayList arrayList3 = arrayList2;
            if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
                conversationHit = new ConversationHit(conversationSummary.getId(), true, null, score(true, false, listTermsOf.size(), prefix(conversationSummary.getTitle(), (String) CollectionsKt.first((List) listTermsOf))), null, 16, null);
                break;
            }
            Iterator it2 = arrayList3.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    conversationHit = new ConversationHit(conversationSummary.getId(), true, null, score(true, false, listTermsOf.size(), prefix(conversationSummary.getTitle(), (String) CollectionsKt.first((List) listTermsOf))), null, 16, null);
                    break;
                }
                if (!((Boolean) it2.next()).booleanValue()) {
                    conversationHit = null;
                    break;
                }
            }
            if (conversationHit != null) {
                arrayList.add(conversationHit);
            }
        }
        return CollectionsKt.take(ranked(arrayList, candidates), 100);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0233  */
    /* JADX WARN: Code duplicated, block: B:107:0x023a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0217 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0205 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:? A[LOOP:5: B:87:0x01e0->B:141:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:? A[LOOP:6: B:76:0x01b8->B:144:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:? A[LOOP:7: B:52:0x0155->B:147:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0151  */
    /* JADX WARN: Code duplicated, block: B:54:0x015b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0172  */
    /* JADX WARN: Code duplicated, block: B:66:0x0193  */
    /* JADX WARN: Code duplicated, block: B:68:0x0196  */
    /* JADX WARN: Code duplicated, block: B:69:0x019d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01be  */
    /* JADX WARN: Code duplicated, block: B:86:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:96:0x0200  */
    /* JADX WARN: Code duplicated, block: B:99:0x020b  */
    public final Object search(String str, List<ConversationSummary> list, Continuation<? super SearchResult> continuation) {
        ArrayList arrayList;
        boolean z;
        Iterator it;
        boolean z2;
        Best bestBestSegment;
        String strWindow;
        Iterator it2;
        boolean z3;
        ArrayList arrayList2;
        Iterator it3;
        Iterator it4;
        int i;
        ChatTarget target;
        Best best;
        boolean z4;
        List<String> listTermsOf = INSTANCE.termsOf(str);
        String str2 = null;
        if (listTermsOf.isEmpty()) {
            return new SearchResult(CollectionsKt.emptyList(), false, 2, null);
        }
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet(list.size());
        Iterator<ConversationSummary> it5 = list.iterator();
        while (true) {
            boolean z5 = true;
            if (!it5.hasNext()) {
                break;
            }
            ConversationSummary next = it5.next();
            JobKt.ensureActive(continuation.getContext());
            hashSet.add(next.getId());
            Body body = next.getUpdatedAt() == 0 ? new Body(CollectionsKt.emptyList(), str2) : body(next);
            List<String> list2 = listTermsOf;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it6 = list2.iterator();
            while (it6.hasNext()) {
                arrayList4.add(Boxing.boxBoolean(StringsKt.contains((CharSequence) next.getTitle(), (CharSequence) it6.next(), true)));
            }
            ArrayList arrayList5 = arrayList4;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (String str3 : list2) {
                List<Segment> segments = body.getSegments();
                if (!(segments instanceof Collection) || !segments.isEmpty()) {
                    Iterator<T> it7 = segments.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            z4 = false;
                            break;
                        }
                        if (StringsKt.contains((CharSequence) ((Segment) it7.next()).getText(), (CharSequence) str3, true)) {
                            z4 = true;
                            break;
                        }
                    }
                } else {
                    z4 = false;
                    break;
                    break;
                }
                arrayList6.add(Boxing.boxBoolean(z4));
            }
            ArrayList arrayList7 = arrayList6;
            Iterable indices = CollectionsKt.getIndices(arrayList5);
            if ((indices instanceof Collection) && ((Collection) indices).isEmpty()) {
                arrayList = arrayList5;
                z = arrayList instanceof Collection;
                if (!z) {
                    it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z2 = true;
                            break;
                        }
                        if (!((Boolean) it.next()).booleanValue()) {
                            z2 = false;
                            break;
                        }
                    }
                } else {
                    it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z2 = true;
                            break;
                        }
                        if (!((Boolean) it.next()).booleanValue()) {
                            z2 = false;
                            break;
                        }
                    }
                }
                bestBestSegment = bestSegment(body.getSegments(), listTermsOf);
                if (bestBestSegment == null) {
                    strWindow = null;
                } else {
                    if (z2) {
                        best = bestBestSegment;
                    } else {
                        best = bestBestSegment;
                    }
                    if (best != null) {
                        strWindow = window(best);
                    } else {
                        strWindow = null;
                    }
                }
                ArrayList arrayList8 = arrayList3;
                String id = next.getId();
                if (!z) {
                    it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z3 = false;
                            break;
                        }
                        if (((Boolean) it2.next()).booleanValue()) {
                            z3 = true;
                            break;
                        }
                    }
                } else {
                    it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z3 = false;
                            break;
                        }
                        if (((Boolean) it2.next()).booleanValue()) {
                            z3 = true;
                            break;
                        }
                    }
                }
                arrayList2 = arrayList7;
                if (arrayList2 instanceof Collection) {
                    it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        if (!((Boolean) it3.next()).booleanValue()) {
                            z5 = false;
                            break;
                        }
                    }
                } else {
                    it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        if (!((Boolean) it3.next()).booleanValue()) {
                            z5 = false;
                            break;
                        }
                    }
                }
                if (z) {
                    it4 = arrayList.iterator();
                    i = 0;
                    while (it4.hasNext()) {
                        if (!((Boolean) it4.next()).booleanValue()) {
                        }
                    }
                } else {
                    it4 = arrayList.iterator();
                    i = 0;
                    while (it4.hasNext()) {
                        if (!((Boolean) it4.next()).booleanValue()) {
                        }
                    }
                }
                int iScore = score(z2, z5, i, prefix(next.getTitle(), (String) CollectionsKt.first((List) listTermsOf)));
                if (bestBestSegment != null) {
                    target = bestBestSegment.getTarget();
                } else {
                    target = null;
                }
                arrayList8.add(new ConversationHit(id, z3, strWindow, iScore, target));
            } else {
                Iterator it8 = indices.iterator();
                while (true) {
                    if (it8.hasNext()) {
                        int iNextInt = ((IntIterator) it8).nextInt();
                        if (((Boolean) arrayList5.get(iNextInt)).booleanValue() || ((Boolean) arrayList7.get(iNextInt)).booleanValue()) {
                        }
                    } else {
                        arrayList = arrayList5;
                        z = arrayList instanceof Collection;
                        if (!z && arrayList.isEmpty()) {
                            z2 = true;
                            break;
                        }
                        it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = true;
                                break;
                            }
                            if (!((Boolean) it.next()).booleanValue()) {
                                z2 = false;
                                break;
                            }
                        }
                        bestBestSegment = bestSegment(body.getSegments(), listTermsOf);
                        if (bestBestSegment == null) {
                            strWindow = null;
                        } else {
                            if (z2 || !(Intrinsics.areEqual(bestBestSegment.getText(), body.getFirstUser()) || Intrinsics.areEqual(bestBestSegment.getText(), next.getTitle()))) {
                                best = bestBestSegment;
                            } else {
                                best = null;
                            }
                            if (best != null) {
                                strWindow = window(best);
                            } else {
                                strWindow = null;
                            }
                        }
                        ArrayList arrayList9 = arrayList3;
                        String id2 = next.getId();
                        if (!z && arrayList.isEmpty()) {
                            z3 = false;
                            break;
                        }
                        it2 = arrayList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z3 = false;
                                break;
                            }
                            if (((Boolean) it2.next()).booleanValue()) {
                                z3 = true;
                                break;
                            }
                        }
                        arrayList2 = arrayList7;
                        if ((arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                            it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                if (!((Boolean) it3.next()).booleanValue()) {
                                    z5 = false;
                                    break;
                                }
                            }
                        }
                        if (z || !arrayList.isEmpty()) {
                            it4 = arrayList.iterator();
                            i = 0;
                            while (it4.hasNext()) {
                                if (!((Boolean) it4.next()).booleanValue() && (i = i + 1) < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        } else {
                            i = 0;
                        }
                        int iScore2 = score(z2, z5, i, prefix(next.getTitle(), (String) CollectionsKt.first((List) listTermsOf)));
                        if (bestBestSegment != null) {
                            target = bestBestSegment.getTarget();
                        } else {
                            target = null;
                        }
                        arrayList9.add(new ConversationHit(id2, z3, strWindow, iScore2, target));
                    }
                }
            }
            str2 = null;
        }
        synchronized (this.lock) {
            this.cache.keySet().retainAll(hashSet);
        }
        List<ConversationHit> listRanked = ranked(arrayList3, list);
        return new SearchResult(CollectionsKt.take(listRanked, 100), listRanked.size() > 100);
    }

    public final void clear() {
        synchronized (this.lock) {
            this.cache.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final Body body(ConversationSummary c) {
        Entry entry;
        Object objM9749constructorimpl;
        String str;
        synchronized (this.lock) {
            entry = this.cache.get(c.getId());
        }
        if (entry != null && entry.getUpdatedAt() == c.getUpdatedAt()) {
            return entry.getBody();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationSearch conversationSearch = this;
            objM9749constructorimpl = Result.m9749constructorimpl(this.turnsOf.invoke(this.fileOf.invoke(c.getId())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        String str2 = null;
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        List listEmptyList = (List) objM9749constructorimpl;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listEmptyList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            CollectionsKt.addAll(arrayList, visibleText((Turn) obj, i));
            i = i2;
        }
        Turn turn = (Turn) CollectionsKt.firstOrNull(listEmptyList);
        if (turn != null && (str = (String) CollectionsKt.first((List) shown(turn.getUserText()))) != null && !StringsKt.isBlank(str)) {
            str2 = str;
        }
        Body body = new Body(arrayList, str2);
        synchronized (this.lock) {
            this.cache.put(c.getId(), new Entry(c.getUpdatedAt(), body));
            Unit unit = Unit.INSTANCE;
        }
        return body;
    }

    private final List<Segment> visibleText(Turn t, int turnIndex) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        Iterator<T> it = shown(t.getUserText()).iterator();
        while (it.hasNext()) {
            visibleText$lambda$27$put(listCreateListBuilder, (String) it.next(), new ChatTarget.Message(turnIndex, null));
        }
        int i = 0;
        int i2 = 0;
        for (Object obj : t.getSteers()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Iterator<T> it2 = shown((String) obj).iterator();
            while (it2.hasNext()) {
                visibleText$lambda$27$put(listCreateListBuilder, (String) it2.next(), new ChatTarget.Message(turnIndex, Integer.valueOf(i2)));
            }
            i2 = i3;
        }
        int i4 = 0;
        for (Object obj2 : t.getFinishedReplies()) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            visibleText$lambda$27$put(listCreateListBuilder, (String) obj2, new ChatTarget.Reply(turnIndex, i4, false));
            i4 = i5;
        }
        for (Object obj3 : t.getInterruptedReplies()) {
            int i6 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            visibleText$lambda$27$put(listCreateListBuilder, (String) obj3, new ChatTarget.Reply(turnIndex, i, true));
            i = i6;
        }
        visibleText$lambda$27$put(listCreateListBuilder, t.getOutcome(), new ChatTarget.Status(turnIndex));
        visibleText$lambda$27$put(listCreateListBuilder, t.getNote(), new ChatTarget.Status(turnIndex));
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : listBuild) {
            if (hashSet.add(((Segment) obj4).getText())) {
                arrayList.add(obj4);
            }
        }
        return arrayList;
    }

    private static final void visibleText$lambda$27$put(List<Segment> list, String str, ChatTarget chatTarget) {
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                list.add(new Segment(str, chatTarget));
            }
        }
    }

    private final List<String> shown(String text) {
        String strHost;
        AttachedPage.Parsed parsed = AttachedPage.INSTANCE.parse(text);
        QuoteMessage.Parsed parsed2 = QuoteMessage.INSTANCE.parse(parsed.getWords());
        AttachmentLines.Parsed parsed3 = AttachmentLines.INSTANCE.parse(parsed2.getWords());
        String words = UserScreenMessage.INSTANCE.parse(parsed3.getWords()).getWords();
        AttachedPage.Page page = parsed.getPage();
        List<Pair<String, String>> files = parsed3.getFiles();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(files, 10));
        Iterator<T> it = files.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            arrayList.add(StringsKt.substringAfterLast$default((String) ((Pair) it.next()).component1(), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null));
        }
        AttachmentMessage attachmentMessage = AttachmentMessage.INSTANCE;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!attachmentMessage.isPhoto((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        List listListOf = CollectionsKt.listOf(words);
        String[] strArr = new String[3];
        if (page != null) {
            strHost = WebUrlPolicy.INSTANCE.host(page.getUrl());
            if (strHost == null) {
                strHost = page.getUrl();
            }
        } else {
            strHost = null;
        }
        strArr[0] = strHost;
        strArr[1] = page != null ? page.getSelection() : null;
        QuoteMessage.Quote quote = parsed2.getQuote();
        strArr[2] = quote != null ? quote.getText() : null;
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listListOf, (Iterable) CollectionsKt.listOfNotNull((Object[]) strArr)), (Iterable) arrayList3);
    }

    /* JADX INFO: compiled from: ConversationSearch.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/chat/ConversationSearch$Best;", "", "text", "", "target", "Lcom/wangzan101/mika/chat/ui/ChatTarget;", "index", "", "length", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/chat/ui/ChatTarget;II)V", "getText", "()Ljava/lang/String;", "getTarget", "()Lcom/wangzan101/mika/chat/ui/ChatTarget;", "getIndex", "()I", "getLength", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Best {
        private final int index;
        private final int length;
        private final ChatTarget target;
        private final String text;

        public static /* synthetic */ Best copy$default(Best best, String str, ChatTarget chatTarget, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = best.text;
            }
            if ((i3 & 2) != 0) {
                chatTarget = best.target;
            }
            if ((i3 & 4) != 0) {
                i = best.index;
            }
            if ((i3 & 8) != 0) {
                i2 = best.length;
            }
            return best.copy(str, chatTarget, i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ChatTarget getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getLength() {
            return this.length;
        }

        public final Best copy(String text, ChatTarget target, int index, int length) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(target, "target");
            return new Best(text, target, index, length);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Best)) {
                return false;
            }
            Best best = (Best) other;
            return Intrinsics.areEqual(this.text, best.text) && Intrinsics.areEqual(this.target, best.target) && this.index == best.index && this.length == best.length;
        }

        public int hashCode() {
            return (((((this.text.hashCode() * 31) + this.target.hashCode()) * 31) + Integer.hashCode(this.index)) * 31) + Integer.hashCode(this.length);
        }

        public String toString() {
            return "Best(text=" + this.text + ", target=" + this.target + ", index=" + this.index + ", length=" + this.length + ")";
        }

        public Best(String text, ChatTarget target, int i, int i2) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(target, "target");
            this.text = text;
            this.target = target;
            this.index = i;
            this.length = i2;
        }

        public final int getIndex() {
            return this.index;
        }

        public final int getLength() {
            return this.length;
        }

        public final ChatTarget getTarget() {
            return this.target;
        }

        public final String getText() {
            return this.text;
        }
    }

    private final Best bestSegment(List<Segment> segments, List<String> terms) {
        Best best = null;
        int i = 0;
        for (Segment segment : segments) {
            int i2 = -1;
            int i3 = 0;
            int length = 0;
            for (String str : terms) {
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) segment.getText(), str, 0, true, 2, (Object) null);
                if (iIndexOf$default >= 0) {
                    i3++;
                    if (i2 < 0 || iIndexOf$default < i2) {
                        length = str.length();
                        i2 = iIndexOf$default;
                    }
                }
            }
            if (i3 != 0 && (i3 > i || (i3 == i && (best == null || i2 < best.getIndex())))) {
                best = new Best(segment.getText(), segment.getTarget(), i2, length);
                i = i3;
            }
        }
        return best;
    }

    private final String window(Best best) {
        String text = best.getText();
        int iCoerceAtLeast = RangesKt.coerceAtLeast(best.getIndex() - 24, 0);
        int iCoerceAtMost = RangesKt.coerceAtMost(best.getIndex() + best.getLength() + 48, text.length());
        String str = iCoerceAtLeast > 0 ? "…" : "";
        String str2 = iCoerceAtMost >= text.length() ? "" : "…";
        String strSubstring = text.substring(safeStart(text, iCoerceAtLeast), safeEnd(text, iCoerceAtMost));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return str + StringsKt.trim((CharSequence) SPACE.replace(strSubstring, StringUtils.SPACE)).toString() + str2;
    }

    private final int safeStart(String text, int index) {
        int iCoerceIn = RangesKt.coerceIn(index, 0, text.length());
        return (1 > iCoerceIn || iCoerceIn >= text.length() || !Character.isLowSurrogate(text.charAt(iCoerceIn)) || !Character.isHighSurrogate(text.charAt(iCoerceIn + (-1)))) ? iCoerceIn : iCoerceIn - 1;
    }

    private final int safeEnd(String text, int index) {
        int iCoerceIn = RangesKt.coerceIn(index, 0, text.length());
        return (1 > iCoerceIn || iCoerceIn >= text.length() || !Character.isLowSurrogate(text.charAt(iCoerceIn)) || !Character.isHighSurrogate(text.charAt(iCoerceIn + (-1)))) ? iCoerceIn : iCoerceIn + 1;
    }

    private final boolean prefix(String title, String term) {
        return StringsKt.startsWith(title, term, true);
    }

    private final List<ConversationHit> ranked(List<ConversationHit> hits, List<ConversationSummary> candidates) {
        List<ConversationSummary> list = candidates;
        final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((ConversationSummary) obj).getId(), obj);
        }
        final Comparator comparator = new Comparator() { // from class: com.wangzan101.mika.chat.ConversationSearch$ranked$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((ConversationHit) t2).getScore()), Integer.valueOf(((ConversationHit) t).getScore()));
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: com.wangzan101.mika.chat.ConversationSearch$ranked$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                if (iCompare != 0) {
                    return iCompare;
                }
                ConversationSummary conversationSummary = (ConversationSummary) linkedHashMap.get(((ConversationHit) t2).getId());
                Boolean boolValueOf = Boolean.valueOf((conversationSummary != null ? conversationSummary.getPinnedAt() : null) != null);
                ConversationSummary conversationSummary2 = (ConversationSummary) linkedHashMap.get(((ConversationHit) t).getId());
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf((conversationSummary2 != null ? conversationSummary2.getPinnedAt() : null) != null));
            }
        };
        final Comparator comparator3 = new Comparator() { // from class: com.wangzan101.mika.chat.ConversationSearch$ranked$$inlined$thenByDescending$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator2.compare(t, t2);
                if (iCompare != 0) {
                    return iCompare;
                }
                ConversationSummary conversationSummary = (ConversationSummary) linkedHashMap.get(((ConversationHit) t2).getId());
                Long lValueOf = conversationSummary != null ? Long.valueOf(conversationSummary.getUpdatedAt()) : 0L;
                ConversationSummary conversationSummary2 = (ConversationSummary) linkedHashMap.get(((ConversationHit) t).getId());
                return ComparisonsKt.compareValues(lValueOf, conversationSummary2 != null ? Long.valueOf(conversationSummary2.getUpdatedAt()) : 0L);
            }
        };
        return CollectionsKt.sortedWith(hits, new Comparator() { // from class: com.wangzan101.mika.chat.ConversationSearch$ranked$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator3.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((ConversationHit) t).getId(), ((ConversationHit) t2).getId());
            }
        });
    }

    /* JADX INFO: compiled from: ConversationSearch.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/chat/ConversationSearch$Companion;", "", "<init>", "()V", "MAX_HITS", "", "MAX_TERMS", "SNIPPET_BEFORE", "SNIPPET_AFTER", "SPACE", "Lkotlin/text/Regex;", "termsOf", "", "", SearchIntents.EXTRA_QUERY, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> termsOf(String query) {
            Intrinsics.checkNotNullParameter(query, "query");
            List<String> listSplit = ConversationSearch.SPACE.split(StringsKt.trim((CharSequence) query).toString(), 0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt.take(CollectionsKt.distinct(arrayList), 8);
        }
    }
}
