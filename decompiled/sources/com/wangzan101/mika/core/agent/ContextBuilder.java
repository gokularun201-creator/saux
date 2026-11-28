package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeEntry;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.learn.knowledge.Link;
import com.wangzan101.mika.core.learn.knowledge.SiteCommandDecl;
import com.wangzan101.mika.core.learn.knowledge.SiteCommandFile;
import com.wangzan101.mika.core.learn.knowledge.Surface;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.PlaceKind;
import com.wangzan101.mika.task.TaskService;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ContextBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 C2\u00020\u0001:\u0003ABCB\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J¦\u0001\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00102\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001c2\u001a\b\u0002\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f0\u001cJ\"\u0010\u001b\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010\u001d2\u0006\u0010'\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020\u0010J\u0016\u0010*\u001a\u00020%2\u0006\u0010)\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0010J\u0016\u0010,\u001a\u00020%2\u0006\u0010-\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u0010J\u0016\u0010/\u001a\u00020%2\u0006\u0010-\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u0010JT\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u00010\u00102\b\u00106\u001a\u0004\u0018\u00010\u00102\u0006\u00107\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000b2\u0006\u00109\u001a\u00020:2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0010J \u0010=\u001a\u00020>2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 H\u0002J\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\u001c2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020>0\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/wangzan101/mika/core/agent/ContextBuilder;", "", "budget", "Lcom/wangzan101/mika/core/agent/ContextBudget;", "zone", "Ljava/time/ZoneId;", "<init>", "(Lcom/wangzan101/mika/core/agent/ContextBudget;Ljava/time/ZoneId;)V", "used", "", "Lcom/wangzan101/mika/core/agent/ContextLayer;", "", "usedTotal", "injected", "", "Lkotlin/Pair;", "", "Lcom/wangzan101/mika/core/learn/knowledge/Surface;", "screenMapped", RootControl.KEY_START, "Lcom/wangzan101/mika/core/agent/ContextBuilder$Start;", "task", "priorTurns", "memory", "observed", "deskNote", "channel", "knowledge", "", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;", "knowledgeNote", "withLinks", "", "skillsIndex", "taskImages", "Lcom/wangzan101/mika/core/model/Part;", "screens", "Lcom/wangzan101/mika/core/model/Message;", "e", AppsAfterTask.KEY_NOTE, "firstScreenMapAttempt", KnowledgeIndex.APP, "screenMap", "map", "userScreen", TaskService.EXTRA_SOURCE, "body", HistoryRead.NOTICE, "text", "runtimeState", "Lcom/wangzan101/mika/core/model/Part$Text;", "place", "Lcom/wangzan101/mika/core/screen/observation/Place;", "label", "siteMode", "step", "maxSteps", "nowMs", "", "userWords", "pending", "knowledgePiece", "Lcom/wangzan101/mika/core/agent/ContextBuilder$Piece;", "fit", "pieces", "Start", "Piece", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextBuilder {
    public static final String CLIPPED_HINT = "…(truncated)";
    private static final String CLOSE = "</context>";
    public static final String COMMANDS_HEADER = "Site commands for this site (they run read-only on the current page; call one by name with web_run_site_command; if the page is not the right one, open that page first):";
    private static final int EXCERPT_CHARS = 60;
    public static final String LINKS_HEADER = "Pages phone_open_link can open directly (after opening one, look at the screen before acting):";
    private static final String OPEN = "<context kind=\"";
    private final ContextBudget budget;
    private final Set<Pair<String, Surface>> injected;
    private final Set<String> screenMapped;
    private final Map<ContextLayer, Integer> used;
    private int usedTotal;
    private final ZoneId zone;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<ContextLayer> PRIORITY = CollectionsKt.listOf((Object[]) new ContextLayer[]{ContextLayer.Task, ContextLayer.Knowledge, ContextLayer.Skills});
    private static final Set<ContextKind> BEFORE_TASK = SetsKt.setOf((Object[]) new ContextKind[]{ContextKind.PriorTurns, ContextKind.Memory, ContextKind.Observed, ContextKind.DeskNote});
    private static final List<ContextKind> RANK = CollectionsKt.listOf((Object[]) new ContextKind[]{ContextKind.Memory, ContextKind.PriorTurns, ContextKind.Observed, ContextKind.DeskNote, ContextKind.AppKnowledge, ContextKind.SiteKnowledge, ContextKind.SkillsIndex});
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final List<String> WEEKDAYS = CollectionsKt.listOf((Object[]) new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"});

    /* JADX WARN: Multi-variable type inference failed */
    public ContextBuilder() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public ContextBuilder(ContextBudget budget, ZoneId zone) {
        Intrinsics.checkNotNullParameter(budget, "budget");
        Intrinsics.checkNotNullParameter(zone, "zone");
        this.budget = budget;
        this.zone = zone;
        this.used = new LinkedHashMap();
        this.injected = new LinkedHashSet();
        this.screenMapped = new LinkedHashSet();
    }

    public /* synthetic */ ContextBuilder(ContextBudget contextBudget, ZoneId zoneId, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ContextBudget(0, null, 0, 0, 0, 31, null) : contextBudget, (i & 2) != 0 ? ZoneId.systemDefault() : zoneId);
    }

    /* JADX INFO: compiled from: ContextBuilder.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/agent/ContextBuilder$Start;", "", "messages", "", "Lcom/wangzan101/mika/core/model/Message;", "knowledge", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getMessages", "()Ljava/util/List;", "getKnowledge", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Start {
        private final List<KnowledgeEntry> knowledge;
        private final List<Message> messages;

        public Start(List<Message> messages, List<KnowledgeEntry> knowledge) {
            Intrinsics.checkNotNullParameter(messages, "messages");
            Intrinsics.checkNotNullParameter(knowledge, "knowledge");
            this.messages = messages;
            this.knowledge = knowledge;
        }

        public final List<KnowledgeEntry> getKnowledge() {
            return this.knowledge;
        }

        public final List<Message> getMessages() {
            return this.messages;
        }
    }

    public final Start start(String task, String priorTurns, String memory, String observed, String deskNote, String channel, List<KnowledgeEntry> knowledge, String knowledgeNote, boolean withLinks, String skillsIndex, List<? extends Part> taskImages, List<Pair<String, String>> screens) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(knowledge, "knowledge");
        Intrinsics.checkNotNullParameter(knowledgeNote, "knowledgeNote");
        Intrinsics.checkNotNullParameter(taskImages, "taskImages");
        Intrinsics.checkNotNullParameter(screens, "screens");
        ArrayList arrayList = new ArrayList();
        if (priorTurns != null) {
            arrayList.add(new Piece(ContextKind.PriorTurns, "earlier turns of this conversation", null, priorTurns, null, Integer.MAX_VALUE, null, null, 212, null));
        }
        if (memory != null) {
            arrayList.add(new Piece(ContextKind.Memory, "memory", null, memory, null, null, null, null, 244, null));
        }
        if (observed != null) {
            arrayList.add(new Piece(ContextKind.Observed, "notifications", null, observed, null, null, null, null, 244, null));
        }
        if (deskNote != null) {
            arrayList.add(new Piece(ContextKind.DeskNote, "Mika's notes", null, deskNote, null, null, null, null, 244, null));
        }
        if (channel != null) {
            arrayList.add(new Piece(ContextKind.Channel, "installed apps and websites", null, channel, null, null, null, null, 244, null));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : knowledge) {
            KnowledgeEntry knowledgeEntry = (KnowledgeEntry) obj;
            if (knowledgeEntry.getBody() != null && this.injected.size() < this.budget.getMaxKnowledge() && this.injected.add(TuplesKt.to(knowledgeEntry.getName(), knowledgeEntry.getSurface()))) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList.add(knowledgePiece((KnowledgeEntry) it.next(), knowledgeNote, withLinks));
        }
        if (skillsIndex != null) {
            arrayList.add(new Piece(ContextKind.SkillsIndex, "knowledge and skills index", null, skillsIndex, null, null, null, null, 244, null));
        }
        List<Piece> listFit = fit(arrayList);
        Iterator<Piece> it2 = listFit.iterator();
        int size = 0;
        while (true) {
            if (!it2.hasNext()) {
                size = -1;
                break;
            }
            if (!BEFORE_TASK.contains(it2.next().getKind())) {
                break;
            }
            size++;
        }
        if (size < 0) {
            size = listFit.size();
        }
        List<Piece> list = listFit;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((Piece) it3.next()).message());
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList4);
        mutableList.add(size, new Message(Role.User, CollectionsKt.plus((Collection) CollectionsKt.listOf(new Part.Text(task)), (Iterable) taskImages), Author.User, false, 8, null));
        int i = size + 1;
        List<Pair<String, String>> list2 = screens;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            Pair pair = (Pair) it4.next();
            arrayList5.add(userScreen((String) pair.component1(), (String) pair.component2()));
        }
        mutableList.addAll(i, arrayList5);
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : arrayList3) {
            KnowledgeEntry knowledgeEntry2 = (KnowledgeEntry) obj2;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it5 = list.iterator();
                while (it5.hasNext()) {
                    if (((Piece) it5.next()).getEntry() == knowledgeEntry2) {
                        arrayList6.add(obj2);
                        break;
                    }
                }
            }
        }
        return new Start(mutableList, arrayList6);
    }

    public final Message knowledge(KnowledgeEntry e, String note, boolean withLinks) {
        Piece piece;
        Intrinsics.checkNotNullParameter(note, "note");
        if (e == null || e.getBody() == null || this.injected.size() >= this.budget.getMaxKnowledge() || !this.injected.add(TuplesKt.to(e.getName(), e.getSurface())) || (piece = (Piece) CollectionsKt.firstOrNull((List) fit(CollectionsKt.listOf(knowledgePiece(e, note, withLinks))))) == null) {
            return null;
        }
        return piece.message();
    }

    public final boolean firstScreenMapAttempt(String app) {
        Intrinsics.checkNotNullParameter(app, "app");
        return this.screenMapped.add(app);
    }

    public final Message screenMap(String app, String map) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(map, "map");
        return new Piece(ContextKind.ScreenMap, app, null, map, null, null, null, null, 244, null).message();
    }

    public final Message userScreen(String source, String body) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(body, "body");
        return new Piece(ContextKind.UserScreen, source, null, body, null, null, null, null, 244, null).message();
    }

    public final Message notice(String source, String text) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(text, "text");
        return new Piece(ContextKind.Notice, source, null, text, null, null, null, null, 244, null).message();
    }

    public final Part.Text runtimeState(Place place, String label, String siteMode, int step, int maxSteps, long nowMs, String userWords, String pending) {
        String str;
        String str2;
        String strValueOf;
        String strExcerpt$core;
        if (place == null) {
            str = "no screen or page read yet";
        } else if (place.getKind() == PlaceKind.Site) {
            String name = place.getName();
            if (Intrinsics.areEqual(siteMode, "mobile")) {
                str2 = " (mobile version)";
            } else {
                str2 = Intrinsics.areEqual(siteMode, "desktop") ? " (desktop version)" : "";
            }
            str = "website " + name + str2;
        } else {
            str = (label == null || Intrinsics.areEqual(label, place.getName())) ? "app " + place.getName() : "app " + label + " (" + place.getName() + ")";
        }
        if (maxSteps == Integer.MAX_VALUE) {
            strValueOf = String.valueOf(step);
        } else if (step > maxSteps) {
            strValueOf = "used up (limit " + maxSteps + " steps)";
        } else {
            strValueOf = step + " of at most " + maxSteps;
        }
        ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(nowMs).atZone(this.zone);
        String str3 = TIME.format(zonedDateTimeAtZone) + StringUtils.SPACE + ((Object) WEEKDAYS.get(zonedDateTimeAtZone.getDayOfWeek().getValue() - 1));
        String str4 = (userWords == null || (strExcerpt$core = INSTANCE.excerpt$core(userWords)) == null) ? null : "\nWrite to the user in the language of their latest message: \"" + strExcerpt$core + "\"";
        if (str4 == null) {
            str4 = "";
        }
        String str5 = pending != null ? StringUtils.LF + pending : null;
        return new Part.Text(INSTANCE.envelope(ContextKind.RuntimeState, "runtime", "Current place: " + str + "\nStep: " + strValueOf + "\nLocal time: " + str3 + (str5 != null ? str5 : "") + str4));
    }

    private final Piece knowledgePiece(KnowledgeEntry e, String note, boolean withLinks) {
        List<Link> links = e.getLinks();
        if (!withLinks || links.isEmpty()) {
            links = null;
        }
        String strJoinToString$default = links != null ? CollectionsKt.joinToString$default(links, StringUtils.LF, "\n\nPages phone_open_link can open directly (after opening one, look at the screen before acting):\n", null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.ContextBuilder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContextBuilder.knowledgePiece$lambda$18((Link) obj);
            }
        }, 28, null) : null;
        if (strJoinToString$default == null) {
            strJoinToString$default = "";
        }
        List<SiteCommandDecl> commands = e.getCommands();
        if (commands.isEmpty()) {
            commands = null;
        }
        String strJoinToString$default2 = commands != null ? CollectionsKt.joinToString$default(commands, StringUtils.LF, "\n\nSite commands for this site (they run read-only on the current page; call one by name with web_run_site_command; if the page is not the right one, open that page first):\n", null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.ContextBuilder$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContextBuilder.knowledgePiece$lambda$20((SiteCommandDecl) obj);
            }
        }, 28, null) : null;
        if (strJoinToString$default2 == null) {
            strJoinToString$default2 = "";
        }
        String str = strJoinToString$default + strJoinToString$default2;
        String str2 = (String) CollectionsKt.firstOrNull((List) e.getPackages());
        if (str2 == null) {
            str2 = (String) CollectionsKt.firstOrNull((List) e.getDomains());
        }
        String str3 = str2 != null ? " · " + str2 : null;
        if (str3 == null) {
            str3 = "";
        }
        ContextKind contextKind = e.getSurface() == Surface.Web ? ContextKind.SiteKnowledge : ContextKind.AppKnowledge;
        String str4 = e.getDisplay() + str3;
        String str5 = note.length() > 0 ? note : null;
        String str6 = str5 != null ? str5 + StringUtils.LF : null;
        String str7 = str6 == null ? "" : str6;
        String body = e.getBody();
        return new Piece(contextKind, str4, str7, body == null ? "" : body, str, Integer.valueOf(this.budget.getKnowledgeItem()), ContextBuilderKt.KNOWLEDGE_TRUNCATED_HINT, e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence knowledgePiece$lambda$18(Link l) {
        String str;
        Intrinsics.checkNotNullParameter(l, "l");
        String name = l.getName();
        String uri = l.getUri();
        String packageName = l.getPackageName();
        if (packageName == null || (str = " (package " + packageName + ")") == null) {
            str = "";
        }
        return "- " + name + ": " + uri + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence knowledgePiece$lambda$20(SiteCommandDecl it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return SiteCommandFile.INSTANCE.line(it);
    }

    private final List<Piece> fit(final List<Piece> pieces) {
        Piece[] pieceArr = new Piece[pieces.size()];
        List<Piece> list = pieces;
        IntRange indices = CollectionsKt.getIndices(list);
        ArrayList arrayList = new ArrayList();
        for (Integer num : indices) {
            if (pieces.get(num.intValue()).getKind().getLayer() != ContextLayer.Runtime) {
                arrayList.add(num);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.core.agent.ContextBuilder$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContextBuilder.fit$lambda$25(pieces, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.agent.ContextBuilder$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContextBuilder.fit$lambda$26(pieces, ((Integer) obj).intValue());
            }
        }));
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!listSortedWith.contains(Integer.valueOf(i))) {
                pieceArr[i] = pieces.get(i);
            }
        }
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Piece pieceCapped = pieces.get(iIntValue).capped();
            ContextLayer layer = pieceCapped.getKind().getLayer();
            Integer num2 = this.budget.getLayers().get(layer);
            int iIntValue2 = num2 != null ? num2.intValue() : Integer.MAX_VALUE;
            Integer num3 = this.used.get(layer);
            int iMin = Math.min(iIntValue2 - (num3 != null ? num3.intValue() : 0), this.budget.getTotal() - this.usedTotal);
            if (pieceCapped.getSize() > iMin) {
                if (pieceCapped.getClip() != null && iMin - pieceCapped.getFixed() >= this.budget.getMinKeep()) {
                    pieceCapped = pieceCapped.clipTo(iMin);
                } else if (layer != ContextLayer.Task && pieceCapped.getKind() != ContextKind.SkillsIndex) {
                    pieceCapped = null;
                }
            }
            if (pieceCapped != null) {
                Map<ContextLayer, Integer> map = this.used;
                Integer num4 = map.get(layer);
                map.put(layer, Integer.valueOf((num4 != null ? num4.intValue() : 0) + pieceCapped.getSize()));
                this.usedTotal += pieceCapped.getSize();
                pieceArr[iIntValue] = pieceCapped;
            }
        }
        return ArraysKt.filterNotNull(pieceArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable fit$lambda$25(List list, int i) {
        return Integer.valueOf(PRIORITY.indexOf(((Piece) list.get(i)).getKind().getLayer()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable fit$lambda$26(List list, int i) {
        return Integer.valueOf(RANK.indexOf(((Piece) list.get(i)).getKind()));
    }

    /* JADX INFO: compiled from: ContextBuilder.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\"\u001a\u00020\u0000J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\nJ\u0010\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0005H\u0002J\u0006\u0010'\u001a\u00020(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001f¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/core/agent/ContextBuilder$Piece;", "", "kind", "Lcom/wangzan101/mika/core/agent/ContextKind;", TaskService.EXTRA_SOURCE, "", "head", "body", "tail", "clip", "", "hint", "entry", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;", "<init>", "(Lcom/wangzan101/mika/core/agent/ContextKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;)V", "getKind", "()Lcom/wangzan101/mika/core/agent/ContextKind;", "getSource", "()Ljava/lang/String;", "getHead", "getBody", "getTail", "getClip", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHint", "getEntry", "()Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;", "fixed", "getFixed", "()I", "size", "getSize", "capped", "clipTo", "n", "withBody", "b", "message", "Lcom/wangzan101/mika/core/model/Message;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Piece {
        private final String body;
        private final Integer clip;
        private final KnowledgeEntry entry;
        private final String head;
        private final String hint;
        private final ContextKind kind;
        private final String source;
        private final String tail;

        public Piece(ContextKind kind, String source, String head, String body, String tail, Integer num, String hint, KnowledgeEntry knowledgeEntry) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(head, "head");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(tail, "tail");
            Intrinsics.checkNotNullParameter(hint, "hint");
            this.kind = kind;
            this.source = source;
            this.head = head;
            this.body = body;
            this.tail = tail;
            this.clip = num;
            this.hint = hint;
            this.entry = knowledgeEntry;
        }

        public /* synthetic */ Piece(ContextKind contextKind, String str, String str2, String str3, String str4, Integer num, String str5, KnowledgeEntry knowledgeEntry, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(contextKind, str, (i & 4) != 0 ? "" : str2, str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? null : num, (i & 64) != 0 ? ContextBuilder.CLIPPED_HINT : str5, (i & 128) != 0 ? null : knowledgeEntry);
        }

        public final String getBody() {
            return this.body;
        }

        public final String getHead() {
            return this.head;
        }

        public final ContextKind getKind() {
            return this.kind;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getTail() {
            return this.tail;
        }

        public final Integer getClip() {
            return this.clip;
        }

        public final KnowledgeEntry getEntry() {
            return this.entry;
        }

        public final String getHint() {
            return this.hint;
        }

        public final int getFixed() {
            return TokenEstimate.INSTANCE.of(this.head) + TokenEstimate.INSTANCE.of(this.tail);
        }

        public final int getSize() {
            return getFixed() + TokenEstimate.INSTANCE.of(this.body);
        }

        public final Piece capped() {
            if (this.clip == null || TokenEstimate.INSTANCE.of(this.body) <= this.clip.intValue()) {
                return this;
            }
            return withBody(TokenEstimate.INSTANCE.clip(this.body, this.clip.intValue(), StringUtils.LF + this.hint));
        }

        public final Piece clipTo(int n) {
            int fixed = n - getFixed();
            if (TokenEstimate.INSTANCE.of(this.body) <= fixed) {
                return this;
            }
            return withBody(TokenEstimate.INSTANCE.clip(this.body, fixed, StringUtils.LF + this.hint));
        }

        private final Piece withBody(String b) {
            return new Piece(this.kind, this.source, this.head, b, this.tail, this.clip, this.hint, this.entry);
        }

        public final Message message() {
            return new Message(Role.User, CollectionsKt.listOf(new Part.Text(ContextBuilder.INSTANCE.envelope(this.kind, this.source, this.head + this.body + this.tail))), Author.Mika, false, 8, null);
        }
    }

    /* JADX INFO: compiled from: ContextBuilder.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0018J\u001e\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010!\u001a\u00020\u0005J\u000e\u0010\"\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010#\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010$\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/core/agent/ContextBuilder$Companion;", "", "<init>", "()V", "COMMANDS_HEADER", "", "LINKS_HEADER", "CLIPPED_HINT", "OPEN", "CLOSE", "PRIORITY", "", "Lcom/wangzan101/mika/core/agent/ContextLayer;", "BEFORE_TASK", "", "Lcom/wangzan101/mika/core/agent/ContextKind;", "RANK", "TIME", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "EXCERPT_CHARS", "", "excerpt", "words", "excerpt$core", "WEEKDAYS", "envelope", "kind", TaskService.EXTRA_SOURCE, "body", "kindOf", "m", "Lcom/wangzan101/mika/core/model/Message;", "text", "withoutRuntimeState", "bodyOf", "sourceOf", "attr", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String excerpt$core(String words) {
            Intrinsics.checkNotNullParameter(words, "words");
            String strReplace = new Regex("\\s+").replace(StringsKt.trim((CharSequence) words).toString(), StringUtils.SPACE);
            if (strReplace.length() <= 0) {
                strReplace = null;
            }
            if (strReplace == null) {
                return null;
            }
            if (strReplace.length() <= 60) {
                return strReplace;
            }
            return StringsKt.trimEnd((CharSequence) StringsKt.take(strReplace, 60)).toString() + "…";
        }

        public final String envelope(ContextKind kind, String source, String body) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(body, "body");
            return ContextBuilder.OPEN + kind.getWire() + "\" source=\"" + attr(source) + "\" trust=\"" + kind.getTrust().getLabel() + "\">\n" + StringsKt.replace$default(body, ContextBuilder.CLOSE, "<\\/context>", false, 4, (Object) null) + "\n</context>";
        }

        public final ContextKind kindOf(Message m) {
            String text;
            Intrinsics.checkNotNullParameter(m, "m");
            if (m.getRole() != Role.User) {
                return null;
            }
            Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) m.getParts());
            Part.Text text2 = objFirstOrNull instanceof Part.Text ? (Part.Text) objFirstOrNull : null;
            if (text2 == null || (text = text2.getText()) == null) {
                return null;
            }
            return kindOf(text);
        }

        public final ContextKind kindOf(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            if (!StringsKt.startsWith$default(text, ContextBuilder.OPEN, false, 2, (Object) null)) {
                return null;
            }
            ContextKind.Companion companion = ContextKind.INSTANCE;
            String strSubstring = text.substring(15);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return companion.ofWire(StringsKt.substringBefore$default(strSubstring, '\"', (String) null, 2, (Object) null));
        }

        public final Message withoutRuntimeState(Message m) {
            Intrinsics.checkNotNullParameter(m, "m");
            List<Part> parts = m.getParts();
            if (!(parts instanceof Collection) || !parts.isEmpty()) {
                for (Part part : parts) {
                    if ((part instanceof Part.Text) && ContextBuilder.INSTANCE.kindOf(((Part.Text) part).getText()) == ContextKind.RuntimeState) {
                        List<Part> parts2 = m.getParts();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : parts2) {
                            Part part2 = (Part) obj;
                            if (!(part2 instanceof Part.Text) || ContextBuilder.INSTANCE.kindOf(((Part.Text) part2).getText()) != ContextKind.RuntimeState) {
                                arrayList.add(obj);
                            }
                        }
                        return Message.copy$default(m, null, arrayList, null, false, 13, null);
                    }
                }
            }
            return m;
        }

        public final String bodyOf(Message m) {
            Intrinsics.checkNotNullParameter(m, "m");
            if (kindOf(m) == null) {
                return null;
            }
            Object objFirst = CollectionsKt.first((List<? extends Object>) m.getParts());
            Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type com.wangzan101.mika.core.model.Part.Text");
            return StringsKt.removeSuffix(StringsKt.substringAfter$default(((Part.Text) objFirst).getText(), ">\n", (String) null, 2, (Object) null), (CharSequence) "\n</context>");
        }

        public final String sourceOf(Message m) {
            Intrinsics.checkNotNullParameter(m, "m");
            if (kindOf(m) == null) {
                return null;
            }
            Object objFirst = CollectionsKt.first((List<? extends Object>) m.getParts());
            Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type com.wangzan101.mika.core.model.Part.Text");
            return StringsKt.substringBefore$default(StringsKt.substringAfter$default(((Part.Text) objFirst).getText(), " source=\"", (String) null, 2, (Object) null), '\"', (String) null, 2, (Object) null);
        }

        private final String attr(String s) {
            return StringsKt.replace$default(StringsKt.replace$default(s, "\"", "'", false, 4, (Object) null), StringUtils.LF, StringUtils.SPACE, false, 4, (Object) null);
        }
    }
}
