package com.wangzan101.mika.capsule;

import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.web.KeptPage;
import com.wangzan101.mika.core.agent.RunProgress;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ui.StatusCopy;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.task.ConfirmationCopy;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: CapsuleModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 S2\u00020\u0001:\u0004PQRSB\u001f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\tJ\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0004J\u0016\u0010.\u001a\u00020,2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000400H\u0002J\u001c\u00101\u001a\b\u0012\u0004\u0012\u00020\u0014002\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\f\u00103\u001a\u00020\u0014*\u00020\u0019H\u0002J\u0018\u00104\u001a\u0004\u0018\u0001052\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u0012\u00106\u001a\u0004\u0018\u0001052\u0006\u0010*\u001a\u00020\tH\u0002J\u001c\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0004082\u0006\u00109\u001a\u00020:H\u0002J\f\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u0018J\u000e\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020\u0019J\u001e\u0010C\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u0001082\u0006\u0010>\u001a\u00020\u0019H\u0002J\u0014\u0010D\u001a\u0004\u0018\u0001052\b\u0010E\u001a\u0004\u0018\u00010FH\u0002J\u0012\u0010G\u001a\u0004\u0018\u0001052\u0006\u0010(\u001a\u00020)H\u0002J\u0012\u0010H\u001a\u0004\u0018\u0001052\u0006\u0010I\u001a\u00020JH\u0002J\u0018\u0010K\u001a\u0002052\u0006\u0010L\u001a\u0002052\u0006\u0010*\u001a\u00020\tH\u0002J\u0010\u0010M\u001a\u00020,2\u0006\u0010N\u001a\u00020\tH\u0002J\u0010\u0010O\u001a\u00020A2\u0006\u0010>\u001a\u00020\u0019H\u0002R\u001c\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u000ej\b\u0012\u0004\u0012\u00020\u0004`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0011j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u000ej\b\u0012\u0004\u0012\u00020\u0014`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010#\u001a\u0004\u0018\u00010\t2\b\u0010\"\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b$\u0010%R6\u0010?\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020A080@j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020A08`BX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006T"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleModel;", "", "reasonLabel", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "firstSeen", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "ended", "Lcom/wangzan101/mika/capsule/CapsuleModel$Ended;", "dropped", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "takeoverSince", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "seen", "Lcom/wangzan101/mika/capsule/CapsuleModel$Mark;", "frozenSince", "Ljava/lang/Long;", "lastRuns", "", "Lcom/wangzan101/mika/capsule/CapsuleRun;", "shownIdentity", "Lkotlin/Triple;", "Lcom/wangzan101/mika/capsule/CapsuleKind;", "", "shownText", "shownAt", "epoch", "", "value", "nextChangeAt", "getNextChangeAt", "()Ljava/lang/Long;", "update", "Lcom/wangzan101/mika/capsule/CapsuleView;", "inputs", "Lcom/wangzan101/mika/capsule/CapsuleInputs;", MainScreenWatch.KEY_NOW, "forget", "", TerminalActivity.EXTRA_CONVERSATION, "drop", "keys", "", "needMarks", "runs", "mark", "activeView", "Lcom/wangzan101/mika/capsule/CapsuleView$Shown;", "endedView", "endedLine", "Lkotlin/Pair;", "s", "Lcom/wangzan101/mika/core/agent/TaskState;", "cardRuns", "Lcom/wangzan101/mika/capsule/CardRun;", "cardRunOf", "r", "order", "Ljava/util/Comparator;", "Lcom/wangzan101/mika/capsule/CapsuleModel$Line;", "Lkotlin/Comparator;", "spot", "keptView", AppsAfterTask.KEY_KEPT, "Lcom/wangzan101/mika/cap/web/KeptPage;", "noticeView", "idleView", "mode", "Lcom/wangzan101/mika/capsule/CapsuleMode;", "throttle", "v", "later", MainScreenWatch.KEY_AT, "describe", "Ended", "Mark", "Line", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleModel {
    public static final long LINGER_MS = 10000;
    public static final long MIN_SENTENCE_MS = 1500;
    public static final long PILL_MS = 4000;
    private final HashSet<String> dropped;
    private final HashMap<String, Ended> ended;
    private int epoch;
    private final HashMap<String, Long> firstSeen;
    private Long frozenSince;
    private List<CapsuleRun> lastRuns;
    private Long nextChangeAt;
    private final Comparator<Pair<CapsuleRun, Line>> order;
    private final Function1<String, String> reasonLabel;
    private final HashSet<Mark> seen;
    private long shownAt;
    private Triple<? extends CapsuleKind, String, Boolean> shownIdentity;
    private String shownText;
    private final LinkedHashMap<String, Long> takeoverSince;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: CapsuleModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Takeover.Stage.values().length];
            try {
                iArr[Takeover.Stage.HandedOver.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Takeover.Stage.Waiting.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Takeover.Stage.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CapsuleModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CapsuleModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleModel$Ended;", "", "run", "Lcom/wangzan101/mika/capsule/CapsuleRun;", MainScreenWatch.KEY_AT, "", "<init>", "(Lcom/wangzan101/mika/capsule/CapsuleRun;J)V", "getRun", "()Lcom/wangzan101/mika/capsule/CapsuleRun;", "getAt", "()J", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Ended {
        private final long at;
        private final CapsuleRun run;

        public Ended(CapsuleRun run, long j) {
            Intrinsics.checkNotNullParameter(run, "run");
            this.run = run;
            this.at = j;
        }

        public final long getAt() {
            return this.at;
        }

        public final CapsuleRun getRun() {
            return this.run;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CapsuleModel(Function1<? super String, String> reasonLabel) {
        Intrinsics.checkNotNullParameter(reasonLabel, "reasonLabel");
        this.reasonLabel = reasonLabel;
        this.firstSeen = new HashMap<>();
        this.ended = new HashMap<>();
        this.dropped = new HashSet<>();
        this.takeoverSince = new LinkedHashMap<>();
        this.seen = new HashSet<>();
        this.lastRuns = CollectionsKt.emptyList();
        this.order = ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CapsuleModel.order$lambda$32((Pair) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CapsuleModel.order$lambda$33(this.f$0, (Pair) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CapsuleModel.order$lambda$34(this.f$0, (Pair) obj);
            }
        });
    }

    public /* synthetic */ CapsuleModel(AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleModel.1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        } : anonymousClass1);
    }

    /* JADX INFO: compiled from: CapsuleModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleModel$Mark;", "", "key", "", "state", "Lcom/wangzan101/mika/core/agent/TaskState;", "stage", "Lcom/wangzan101/mika/takeover/Takeover$Stage;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/agent/TaskState;Lcom/wangzan101/mika/takeover/Takeover$Stage;)V", "getKey", "()Ljava/lang/String;", "getState", "()Lcom/wangzan101/mika/core/agent/TaskState;", "getStage", "()Lcom/wangzan101/mika/takeover/Takeover$Stage;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Mark {
        private final String key;
        private final Takeover.Stage stage;
        private final TaskState state;

        public static /* synthetic */ Mark copy$default(Mark mark, String str, TaskState taskState, Takeover.Stage stage, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mark.key;
            }
            if ((i & 2) != 0) {
                taskState = mark.state;
            }
            if ((i & 4) != 0) {
                stage = mark.stage;
            }
            return mark.copy(str, taskState, stage);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TaskState getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Takeover.Stage getStage() {
            return this.stage;
        }

        public final Mark copy(String key, TaskState state, Takeover.Stage stage) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(stage, "stage");
            return new Mark(key, state, stage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Mark)) {
                return false;
            }
            Mark mark = (Mark) other;
            return Intrinsics.areEqual(this.key, mark.key) && Intrinsics.areEqual(this.state, mark.state) && this.stage == mark.stage;
        }

        public int hashCode() {
            return (((this.key.hashCode() * 31) + this.state.hashCode()) * 31) + this.stage.hashCode();
        }

        public String toString() {
            return "Mark(key=" + this.key + ", state=" + this.state + ", stage=" + this.stage + ")";
        }

        public Mark(String key, TaskState state, Takeover.Stage stage) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(stage, "stage");
            this.key = key;
            this.state = state;
            this.stage = stage;
        }

        public final String getKey() {
            return this.key;
        }

        public final Takeover.Stage getStage() {
            return this.stage;
        }

        public final TaskState getState() {
            return this.state;
        }
    }

    public final Long getNextChangeAt() {
        return this.nextChangeAt;
    }

    public final CapsuleView update(CapsuleInputs inputs, long now) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        this.nextChangeAt = null;
        this.lastRuns = inputs.getRuns();
        List<CapsuleRun> runs = inputs.getRuns();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(runs, 10));
        Iterator<T> it = runs.iterator();
        while (it.hasNext()) {
            arrayList.add(((CapsuleRun) it.next()).getKey());
        }
        Set set = CollectionsKt.toSet(arrayList);
        for (CapsuleRun capsuleRun : inputs.getRuns()) {
            HashMap<String, Long> map = this.firstSeen;
            String key = capsuleRun.getKey();
            if (map.get(key) == null) {
                map.put(key, Long.valueOf(now));
            }
        }
        if (!inputs.getCardOpen()) {
            Long l = this.frozenSince;
            if (l != null) {
                final long jLongValue = now - l.longValue();
                HashMap<String, Ended> map2 = this.ended;
                final Function2 function2 = new Function2() { // from class: com.wangzan101.mika.capsule.CapsuleModel$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CapsuleModel.update$lambda$5$lambda$3(jLongValue, (String) obj, (CapsuleModel.Ended) obj2);
                    }
                };
                map2.replaceAll(new BiFunction() { // from class: com.wangzan101.mika.capsule.CapsuleModel$$ExternalSyntheticLambda4
                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        return CapsuleModel.update$lambda$5$lambda$4(function2, obj, obj2);
                    }
                });
                this.frozenSince = null;
            }
        } else if (this.frozenSince == null) {
            this.frozenSince = Long.valueOf(now);
        }
        this.dropped.retainAll(set);
        List<CapsuleRun> runs2 = inputs.getRuns();
        ArrayList<CapsuleRun> arrayList2 = new ArrayList();
        for (Object obj : runs2) {
            CapsuleRun capsuleRun2 = (CapsuleRun) obj;
            if (INSTANCE.ended(capsuleRun2.getState()) && !this.dropped.contains(capsuleRun2.getKey())) {
                arrayList2.add(obj);
            }
        }
        for (CapsuleRun capsuleRun3 : arrayList2) {
            HashMap<String, Ended> map3 = this.ended;
            String key2 = capsuleRun3.getKey();
            if (map3.get(key2) == null) {
                Long l2 = this.frozenSince;
                map3.put(key2, new Ended(capsuleRun3, l2 != null ? l2.longValue() : now));
            }
        }
        if (this.frozenSince == null) {
            HashMap<String, Ended> map4 = this.ended;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Ended> entry : map4.entrySet()) {
                if (now - entry.getValue().getAt() >= 10000) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            drop(linkedHashMap.keySet());
        }
        Set<String> setKeySet = this.firstSeen.keySet();
        Set<String> setKeySet2 = this.ended.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        setKeySet.retainAll(SetsKt.plus(set, (Iterable) setKeySet2));
        List<CapsuleRun> runs3 = inputs.getRuns();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : runs3) {
            CapsuleRun capsuleRun4 = (CapsuleRun) obj2;
            if ((capsuleRun4.getState() instanceof TaskState.WaitingTakeover) && capsuleRun4.getStage() != Takeover.Stage.None) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            arrayList5.add(((CapsuleRun) it2.next()).getKey());
        }
        ArrayList<String> arrayList6 = arrayList5;
        this.takeoverSince.keySet().retainAll(CollectionsKt.toSet(arrayList6));
        for (String str : arrayList6) {
            LinkedHashMap<String, Long> linkedHashMap2 = this.takeoverSince;
            if (linkedHashMap2.get(str) == null) {
                linkedHashMap2.put(str, Long.valueOf(now));
            }
        }
        Set<Mark> setNeedMarks = needMarks(inputs.getRuns());
        Collection<Ended> collectionValues = this.ended.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<Ended> collection = collectionValues;
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        Iterator<T> it3 = collection.iterator();
        while (it3.hasNext()) {
            arrayList7.add(mark(((Ended) it3.next()).getRun()));
        }
        Set setPlus = SetsKt.plus((Set) setNeedMarks, (Iterable) arrayList7);
        this.seen.retainAll(setPlus);
        if (inputs.getCardOpen()) {
            CollectionsKt.addAll(this.seen, setPlus);
        }
        if (inputs.getMode() == CapsuleMode.Off || !inputs.getServiceAvailable() || inputs.getFullscreen() || inputs.getMikaInForeground() || !inputs.getScreenInteractive()) {
            this.shownIdentity = null;
            this.shownText = null;
            return CapsuleView.Hidden.INSTANCE;
        }
        CapsuleView.Shown shownActiveView = activeView(inputs.getRuns());
        if (shownActiveView != null || (shownActiveView = endedView(now)) != null || (shownActiveView = keptView(inputs.getKept())) != null || (shownActiveView = noticeView(inputs)) != null || (shownActiveView = idleView(inputs.getMode())) != null) {
            return throttle(shownActiveView, now);
        }
        this.shownIdentity = null;
        this.shownText = null;
        return CapsuleView.Hidden.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ended update$lambda$5$lambda$3(long j, String str, Ended e) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(e, "e");
        return new Ended(e.getRun(), e.getAt() + j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ended update$lambda$5$lambda$4(Function2 function2, Object obj, Object obj2) {
        return (Ended) function2.invoke(obj, obj2);
    }

    public final void forget(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        HashMap<String, Ended> map = this.ended;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Ended> entry : map.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue().getRun().getConversationId(), conversationId)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        drop(linkedHashMap.keySet());
    }

    private final void drop(Set<String> keys) {
        this.ended.keySet().removeAll(keys);
        CollectionsKt.addAll(this.dropped, keys);
    }

    private final Set<Mark> needMarks(List<CapsuleRun> runs) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : runs) {
            CapsuleRun capsuleRun = (CapsuleRun) obj;
            if (!Intrinsics.areEqual(capsuleRun.getState(), TaskState.Idle.INSTANCE) && !INSTANCE.ended(capsuleRun.getState()) && describe(capsuleRun).getKind().getNeedsYou()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(mark((CapsuleRun) it.next()));
        }
        return CollectionsKt.toSet(arrayList3);
    }

    private final Mark mark(CapsuleRun capsuleRun) {
        return new Mark(capsuleRun.getKey(), capsuleRun.getState(), capsuleRun.getStage());
    }

    private final CapsuleView.Shown activeView(List<CapsuleRun> runs) {
        int i;
        String text;
        boolean z;
        int iIntValue;
        ArrayList arrayList = new ArrayList();
        for (Object obj : runs) {
            CapsuleRun capsuleRun = (CapsuleRun) obj;
            if (!Intrinsics.areEqual(capsuleRun.getState(), TaskState.Idle.INSTANCE) && !INSTANCE.ended(capsuleRun.getState())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        String strTrPlural = null;
        if (arrayList2.isEmpty()) {
            return null;
        }
        ArrayList<CapsuleRun> arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (CapsuleRun capsuleRun2 : arrayList3) {
            arrayList4.add(TuplesKt.to(capsuleRun2, describe(capsuleRun2)));
        }
        ArrayList<Pair> arrayList5 = arrayList4;
        Pair pair = (Pair) CollectionsKt.minWithOrThrow(arrayList5, this.order);
        CapsuleRun capsuleRun3 = (CapsuleRun) pair.component1();
        Line line = (Line) pair.component2();
        int size = arrayList2.size();
        boolean z2 = arrayList5 instanceof Collection;
        if (z2 && arrayList5.isEmpty()) {
            i = 0;
        } else {
            Iterator it = arrayList5.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                if (((Line) ((Pair) it.next()).getSecond()).getKind().getNeedsYou() && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i = i2;
        }
        if (line.getKind() == CapsuleKind.HandedOver) {
            Pair<Integer, Integer> pairSpot = spot(capsuleRun3);
            if (pairSpot != null) {
                iIntValue = pairSpot.getSecond().intValue();
            } else if (z2 && arrayList5.isEmpty()) {
                iIntValue = 0;
            } else {
                int i3 = 0;
                for (Pair pair2 : arrayList5) {
                    if (pair2.getFirst() != capsuleRun3 && ((Line) pair2.getSecond()).getKind() == CapsuleKind.NeedTakeover && (i3 = i3 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                iIntValue = i3;
            }
            strTrPlural = iIntValue > 0 ? UiTextKt.trPlural(R.plurals.capsule_behind, iIntValue, new Object[0]) : CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{line.getReason(), UiTextKt.tr(R.string.capsule_then_tap_right, new Object[0])}), " · ", null, null, 0, null, null, 62, null);
            text = line.getText();
        } else if (size >= 2 && i > 0) {
            text = UiTextKt.tr(R.string.capsule_need_of_total, Integer.valueOf(i), Integer.valueOf(size));
        } else if (size >= 2) {
            text = UiTextKt.tr(R.string.capsule_of_total, line.getText(), Integer.valueOf(size));
        } else {
            text = line.getText();
        }
        String str = strTrPlural;
        String str2 = text;
        if (!line.getKind().getNeedsYou() || (z2 && arrayList5.isEmpty())) {
            z = false;
        } else {
            for (Pair pair3 : arrayList5) {
                CapsuleRun capsuleRun4 = (CapsuleRun) pair3.component1();
                if (((Line) pair3.component2()).getKind().getNeedsYou() && !this.seen.contains(mark(capsuleRun4))) {
                    z = true;
                }
            }
            z = false;
        }
        return new CapsuleView.Shown(line.getKind(), str2, str, size, i, capsuleRun3.getKey(), capsuleRun3.getConversationId(), z, 0, 256, null);
    }

    private final CapsuleView.Shown endedView(long now) {
        Object next;
        Collection<Ended> collectionValues = this.ended.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long at = ((Ended) next).getAt();
                do {
                    Object next2 = it.next();
                    long at2 = ((Ended) next2).getAt();
                    if (at < at2) {
                        next = next2;
                        at = at2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Ended ended = (Ended) next;
        if (ended == null) {
            return null;
        }
        Long l = this.frozenSince;
        boolean z = (l != null ? l.longValue() : now) - ended.getAt() < 4000 && !this.seen.contains(mark(ended.getRun()));
        if (this.frozenSince == null) {
            later(ended.getAt() + (z ? 4000L : 10000L));
        }
        Pair<CapsuleKind, String> pairEndedLine = endedLine(ended.getRun().getState());
        return new CapsuleView.Shown(pairEndedLine.component1(), pairEndedLine.component2(), null, 0, 0, ended.getRun().getKey(), ended.getRun().getConversationId(), z, 0, 284, null);
    }

    private final Pair<CapsuleKind, String> endedLine(TaskState s) {
        if (s instanceof TaskState.Succeeded) {
            return TuplesKt.to(CapsuleKind.Done, UiTextKt.tr(R.string.capsule_done_tap, new Object[0]));
        }
        return s instanceof TaskState.Failed ? TuplesKt.to(CapsuleKind.Failed, UiTextKt.tr(R.string.capsule_failed_tap, new Object[0])) : TuplesKt.to(CapsuleKind.Cancelled, UiTextKt.tr(R.string.capsule_stopped, new Object[0]));
    }

    public final List<CardRun> cardRuns() {
        List<CapsuleRun> list = this.lastRuns;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            CapsuleRun capsuleRun = (CapsuleRun) obj;
            if (!Intrinsics.areEqual(capsuleRun.getState(), TaskState.Idle.INSTANCE) && !INSTANCE.ended(capsuleRun.getState())) {
                arrayList.add(obj);
            }
        }
        ArrayList<CapsuleRun> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (CapsuleRun capsuleRun2 : arrayList2) {
            arrayList3.add(TuplesKt.to(capsuleRun2, describe(capsuleRun2)));
        }
        List<Pair> listSortedWith = CollectionsKt.sortedWith(arrayList3, this.order);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList4.add(((CapsuleRun) ((Pair) it.next()).getFirst()).getKey());
        }
        Set set = CollectionsKt.toSet(arrayList4);
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Pair pair : listSortedWith) {
            CapsuleRun capsuleRun3 = (CapsuleRun) pair.component1();
            Line line = (Line) pair.component2();
            Pair<Integer, Integer> pairSpot = spot(capsuleRun3);
            if (pairSpot == null) {
                pairSpot = TuplesKt.to(0, 0);
            }
            arrayList5.add(new CardRun(capsuleRun3, line.getKind(), line.getText(), line.getKind() == CapsuleKind.Running || line.getKind() == CapsuleKind.Held ? this.firstSeen.get(capsuleRun3.getKey()) : null, pairSpot.component1().intValue(), pairSpot.component2().intValue()));
        }
        ArrayList arrayList6 = arrayList5;
        Collection<Ended> collectionValues = this.ended.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList7 = new ArrayList();
        for (Object obj2 : collectionValues) {
            if (!set.contains(((Ended) obj2).getRun().getKey())) {
                arrayList7.add(obj2);
            }
        }
        List<Ended> listSortedWith2 = CollectionsKt.sortedWith(arrayList7, new Comparator() { // from class: com.wangzan101.mika.capsule.CapsuleModel$cardRuns$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((CapsuleModel.Ended) t2).getAt()), Long.valueOf(((CapsuleModel.Ended) t).getAt()));
            }
        });
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith2, 10));
        for (Ended ended : listSortedWith2) {
            Pair<CapsuleKind, String> pairEndedLine = endedLine(ended.getRun().getState());
            arrayList8.add(new CardRun(ended.getRun(), pairEndedLine.component1(), pairEndedLine.component2(), null, 0, 0, 56, null));
        }
        return CollectionsKt.plus((Collection) arrayList6, (Iterable) arrayList8);
    }

    public final CardRun cardRunOf(CapsuleRun r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (INSTANCE.ended(r.getState())) {
            Pair<CapsuleKind, String> pairEndedLine = endedLine(r.getState());
            return new CardRun(r, pairEndedLine.component1(), pairEndedLine.component2(), null, 0, 0, 56, null);
        }
        Line lineDescribe = describe(r);
        return new CardRun(r, lineDescribe.getKind(), lineDescribe.getText(), null, RangesKt.coerceAtLeast(r.getQueueAhead(), 0), r.getQueueBehind(), 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable order$lambda$32(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(((Line) it.getSecond()).getKind().ordinal());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable order$lambda$33(CapsuleModel capsuleModel, Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Pair<Integer, Integer> pairSpot = capsuleModel.spot((CapsuleRun) it.getFirst());
        return Integer.valueOf(pairSpot != null ? pairSpot.getFirst().intValue() : Integer.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable order$lambda$34(CapsuleModel capsuleModel, Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Long l = capsuleModel.firstSeen.get(((CapsuleRun) it.getFirst()).getKey());
        if (l == null) {
            l = 0L;
        }
        return l;
    }

    private final Pair<Integer, Integer> spot(CapsuleRun r) {
        if (r.getQueueAhead() >= 0) {
            return TuplesKt.to(Integer.valueOf(r.getQueueAhead()), Integer.valueOf(r.getQueueBehind()));
        }
        Set<String> setKeySet = this.takeoverSince.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        List list = CollectionsKt.toList(setKeySet);
        int iIndexOf = list.indexOf(r.getKey());
        if (iIndexOf < 0) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(iIndexOf), Integer.valueOf((list.size() - 1) - iIndexOf));
    }

    private final CapsuleView.Shown keptView(KeptPage kept) {
        if (kept != null) {
            return new CapsuleView.Shown(CapsuleKind.KeptPage, INSTANCE.getKEPT(), null, 0, 0, null, kept.getConversationId(), true, 0, 316, null);
        }
        return null;
    }

    private final CapsuleView.Shown noticeView(CapsuleInputs inputs) {
        if (inputs.getMode() != CapsuleMode.Always || inputs.getNotices() <= 0) {
            return null;
        }
        return new CapsuleView.Shown(CapsuleKind.Notice, "", null, inputs.getNotices(), 0, null, null, false, 0, 500, null);
    }

    private final CapsuleView.Shown idleView(CapsuleMode mode) {
        if (mode == CapsuleMode.Always) {
            return new CapsuleView.Shown(CapsuleKind.Idle, "", null, 0, 0, null, null, false, 0, TarConstants.XSTAR_MAGIC_OFFSET, null);
        }
        return null;
    }

    private final CapsuleView.Shown throttle(CapsuleView.Shown v, long now) {
        Triple<? extends CapsuleKind, String, Boolean> triple = new Triple<>(v.getKind(), v.getRunKey(), Boolean.valueOf(v.getPill()));
        if (!Intrinsics.areEqual(triple, this.shownIdentity)) {
            this.shownIdentity = triple;
            this.shownText = v.getText();
            this.shownAt = now;
            int i = this.epoch + 1;
            this.epoch = i;
            return v.copy((255 & 1) != 0 ? v.kind : null, (255 & 2) != 0 ? v.text : null, (255 & 4) != 0 ? v.detail : null, (255 & 8) != 0 ? v.count : 0, (255 & 16) != 0 ? v.needCount : 0, (255 & 32) != 0 ? v.runKey : null, (255 & 64) != 0 ? v.conversationId : null, (255 & 128) != 0 ? v.pill : false, (255 & 256) != 0 ? v.widthEpoch : i);
        }
        if (!Intrinsics.areEqual(v.getText(), this.shownText)) {
            long j = this.shownAt;
            if (now - j >= 1500) {
                this.shownText = v.getText();
                this.shownAt = now;
            } else {
                later(j + 1500);
            }
        }
        String text = this.shownText;
        if (text == null) {
            text = v.getText();
        }
        return v.copy((255 & 1) != 0 ? v.kind : null, (255 & 2) != 0 ? v.text : text, (255 & 4) != 0 ? v.detail : null, (255 & 8) != 0 ? v.count : 0, (255 & 16) != 0 ? v.needCount : 0, (255 & 32) != 0 ? v.runKey : null, (255 & 64) != 0 ? v.conversationId : null, (255 & 128) != 0 ? v.pill : false, (255 & 256) != 0 ? v.widthEpoch : this.epoch);
    }

    private final void later(long at) {
        Long l = this.nextChangeAt;
        if (l != null) {
            at = RangesKt.coerceAtMost(l.longValue(), at);
        }
        this.nextChangeAt = Long.valueOf(at);
    }

    /* JADX INFO: compiled from: CapsuleModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleModel$Line;", "", "kind", "Lcom/wangzan101/mika/capsule/CapsuleKind;", "text", "", HelperHandoff.KEY_REASON, "<init>", "(Lcom/wangzan101/mika/capsule/CapsuleKind;Ljava/lang/String;Ljava/lang/String;)V", "getKind", "()Lcom/wangzan101/mika/capsule/CapsuleKind;", "getText", "()Ljava/lang/String;", "getReason", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Line {
        private final CapsuleKind kind;
        private final String reason;
        private final String text;

        public Line(CapsuleKind kind, String text, String str) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(text, "text");
            this.kind = kind;
            this.text = text;
            this.reason = str;
        }

        public /* synthetic */ Line(CapsuleKind capsuleKind, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(capsuleKind, str, (i & 4) != 0 ? null : str2);
        }

        public final CapsuleKind getKind() {
            return this.kind;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getText() {
            return this.text;
        }
    }

    private final Line describe(CapsuleRun r) {
        TaskState state = r.getState();
        if (state instanceof TaskState.WaitingTakeover) {
            int i = WhenMappings.$EnumSwitchMapping$0[r.getStage().ordinal()];
            if (i == 1) {
                return new Line(CapsuleKind.HandedOver, INSTANCE.getHANDED_OVER(), this.reasonLabel.invoke(((TaskState.WaitingTakeover) state).getReason()));
            }
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return new Line(CapsuleKind.Running, INSTANCE.getCONTINUING(), null, 4, null);
            }
            CapsuleKind capsuleKind = CapsuleKind.NeedTakeover;
            int i2 = R.string.capsule_needs_you;
            TaskState.WaitingTakeover waitingTakeover = (TaskState.WaitingTakeover) state;
            String strInvoke = this.reasonLabel.invoke(waitingTakeover.getReason());
            if (strInvoke == null) {
                String strOneLine = INSTANCE.oneLine(waitingTakeover.getMessage());
                if (strOneLine.length() == 0) {
                    strOneLine = UiTextKt.tr(R.string.capsule_handle_it, new Object[0]);
                }
                strInvoke = strOneLine;
            }
            return new Line(capsuleKind, UiTextKt.tr(i2, strInvoke), null, 4, null);
        }
        if (state instanceof TaskState.WaitingConfirmation) {
            return new Line(CapsuleKind.NeedConfirm, UiTextKt.tr(R.string.capsule_needs_ok, ConfirmationCopy.INSTANCE.actionLabel(((TaskState.WaitingConfirmation) state).getRequest().getAction())), null, 4, null);
        }
        if (!(state instanceof TaskState.WaitingInput)) {
            if (!(state instanceof TaskState.Held)) {
                if (state instanceof TaskState.Running) {
                    return new Line(CapsuleKind.Running, INSTANCE.runningText((TaskState.Running) state), null, 4, null);
                }
                return new Line(CapsuleKind.Running, INSTANCE.getTHINKING(), null, 4, null);
            }
            TaskState.Held held = (TaskState.Held) state;
            if (!held.getReason().getNeedsYou()) {
                CapsuleKind capsuleKind2 = CapsuleKind.Held;
                String strOneLine2 = INSTANCE.oneLine(held.getReason().getWhy());
                return new Line(capsuleKind2, strOneLine2.length() == 0 ? UiTextKt.tr(R.string.capsule_hold, new Object[0]) : UiTextKt.tr(R.string.capsule_hold_why, strOneLine2), null, 4, null);
            }
            CapsuleKind capsuleKind3 = CapsuleKind.NeedStep;
            int i3 = R.string.capsule_needs_you;
            String strOneLine3 = INSTANCE.oneLine(held.getReason().getWhy());
            if (strOneLine3.length() == 0) {
                strOneLine3 = UiTextKt.tr(R.string.capsule_handle_it, new Object[0]);
            }
            return new Line(capsuleKind3, UiTextKt.tr(i3, strOneLine3), null, 4, null);
        }
        return new Line(CapsuleKind.NeedAnswer, UiTextKt.tr(R.string.capsule_asks, INSTANCE.oneLine(((TaskState.WaitingInput) state).getPrompt())), null, 4, null);
    }

    /* JADX INFO: compiled from: CapsuleModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0002J\f\u0010\u001b\u001a\u00020\u001c*\u00020\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleModel$Companion;", "", "<init>", "()V", "MIN_SENTENCE_MS", "", "PILL_MS", "LINGER_MS", "HANDED_OVER", "", "getHANDED_OVER", "()Ljava/lang/String;", "THINKING", "getTHINKING", "PREPARING", "getPREPARING", "CONTINUING", "getCONTINUING", "KEPT", "getKEPT", "runningText", "s", "Lcom/wangzan101/mika/core/agent/TaskState$Running;", "progressText", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/core/agent/RunProgress;", "oneLine", "ended", "", "Lcom/wangzan101/mika/core/agent/TaskState;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getHANDED_OVER() {
            return UiTextKt.tr(R.string.capsule_you_handle, new Object[0]);
        }

        public final String getTHINKING() {
            return UiTextKt.tr(R.string.capsule_thinking, new Object[0]);
        }

        public final String getPREPARING() {
            return UiTextKt.tr(R.string.runtime_preparing, new Object[0]);
        }

        public final String getCONTINUING() {
            return UiTextKt.tr(R.string.capsule_continuing, new Object[0]);
        }

        public final String getKEPT() {
            return UiTextKt.tr(R.string.kept_capsule, new Object[0]);
        }

        public final String runningText(TaskState.Running s) {
            Object next;
            Intrinsics.checkNotNullParameter(s, "s");
            String mcpConnector = s.getMcpConnector();
            if (mcpConnector != null) {
                return StatusCopy.INSTANCE.callingMcp(mcpConnector);
            }
            RunProgress progress = s.getProgress();
            if (progress != null) {
                return CapsuleModel.INSTANCE.progressText(progress);
            }
            List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new String[]{s.getNarration(), s.getReason()});
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOfNotNull, 10));
            Iterator it = listListOfNotNull.iterator();
            while (it.hasNext()) {
                arrayList.add(oneLine((String) it.next()));
            }
            Iterator it2 = arrayList.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((String) next).length() <= 0);
            String str = (String) next;
            if (str == null) {
                return s.getStep() == 0 ? getPREPARING() : getTHINKING();
            }
            return str;
        }

        public final String progressText(RunProgress p) {
            Intrinsics.checkNotNullParameter(p, "p");
            if (p instanceof RunProgress.Replay) {
                RunProgress.Replay replay = (RunProgress.Replay) p;
                return UiTextKt.tr(R.string.capsule_replay, Integer.valueOf(replay.getStep()), Integer.valueOf(replay.getTotal()));
            }
            if (p instanceof RunProgress.Batch) {
                return UiTextKt.trPlural(R.plurals.capsule_batch, ((RunProgress.Batch) p).getSteps(), new Object[0]);
            }
            if (p instanceof RunProgress.Task) {
                return StatusCopy.INSTANCE.progress(p);
            }
            if (p instanceof RunProgress.WaitingForApp) {
                return UiTextKt.tr(R.string.progress_waiting_app, ((RunProgress.WaitingForApp) p).getApp());
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String oneLine(String s) {
            return StringsKt.trim((CharSequence) new Regex("\\s+").replace(s, StringUtils.SPACE)).toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean ended(TaskState taskState) {
            return (taskState instanceof TaskState.Succeeded) || (taskState instanceof TaskState.Failed) || Intrinsics.areEqual(taskState, TaskState.Cancelled.INSTANCE);
        }
    }
}
