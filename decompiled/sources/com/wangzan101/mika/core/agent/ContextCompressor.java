package com.wangzan101.mika.core.agent;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ContextCompressor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 X2\u00020\u0001:\u0003VWXBE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005J\u0006\u0010\u001c\u001a\u00020\u0019J\u0016\u0010\u001d\u001a\u00020\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\"\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010#\u001a\u00020\u0005JK\u0010$\u001a\u00020%2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010#\u001a\u00020\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010'\u001a\u00020\u00072\b\b\u0002\u0010(\u001a\u00020\u00052\b\b\u0002\u0010)\u001a\u00020\u0005¢\u0006\u0002\u0010*J&\u0010+\u001a\u00020\u00072\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010#\u001a\u00020\u00052\b\b\u0002\u0010(\u001a\u00020\u0005J\"\u0010,\u001a\u0004\u0018\u00010\u00162\b\u0010-\u001a\u0004\u0018\u00010\u00162\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J&\u0010.\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\u0010/\u001a\u0004\u0018\u00010\u00162\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J.\u00100\u001a\u00020\u00162\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u00101\u001a\u0002022\u0006\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0007H\u0002J\u0016\u00103\u001a\u00020\u00162\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0016\u00104\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J&\u00105\u001a\u00020%2\f\u00106\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u00107\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0007H\u0002J\u0016\u00108\u001a\u0002092\f\u0010:\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0016\u0010;\u001a\u00020\u00072\f\u0010<\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0016\u0010=\u001a\u00020 2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u001fH\u0002J\u0010\u0010@\u001a\u00020 2\u0006\u0010A\u001a\u00020?H\u0002J\u0016\u0010B\u001a\u00020?2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u001f2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0018\u0010F\u001a\u0004\u0018\u00010?2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0010\u0010G\u001a\u00020\u00072\u0006\u0010H\u001a\u00020 H\u0002J&\u0010I\u001a\u00020?2\u0006\u0010J\u001a\u00020\u00052\u0006\u0010K\u001a\u00020L2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0012\u0010M\u001a\u00020?2\b\u0010N\u001a\u0004\u0018\u00010OH\u0002J\u0014\u0010P\u001a\u0004\u0018\u00010?2\b\u0010Q\u001a\u0004\u0018\u00010EH\u0002J\u0010\u0010R\u001a\u00020?2\u0006\u0010S\u001a\u00020?H\u0002J\u0012\u0010T\u001a\u0004\u0018\u00010E2\u0006\u0010U\u001a\u00020?H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0012\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R*\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u0015j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0016`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Y"}, d2 = {"Lcom/wangzan101/mika/core/agent/ContextCompressor;", "", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "keepRecent", "", "structured", "", "diffScreens", "triggerOverride", "foldEvery", "<init>", "(Lcom/wangzan101/mika/core/tool/ToolIndex;IZZLjava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "observed", "", "Ljava/lang/Double;", "scale", "getScale$core", "()D", "views", "Ljava/util/HashMap;", "Lcom/wangzan101/mika/core/agent/ContextCompressor$View;", "Lkotlin/collections/HashMap;", "calibrate", "", "estimated", "actual", "forget", "tokens", "ms", "", "Lcom/wangzan101/mika/core/model/Message;", "current", "history", "contextTokens", "compress", "Lcom/wangzan101/mika/core/agent/Compressed;", "currentTokens", "aggressive", "fixedOverhead", "maxImages", "(Ljava/util/List;ILjava/lang/Integer;ZII)Lcom/wangzan101/mika/core/agent/Compressed;", "overflow", "valid", "v", "sent", "view", "compact", "limits", "Lcom/wangzan101/mika/core/agent/ContextLimits;", "foldToRecent", "toolRounds", "fold", "pruned", "keep", "screenKind", "Lcom/wangzan101/mika/core/agent/ContextCompressor$ScreenKind;", "round", "selfContained", AppsAfterTask.KEY_KEPT, ShellService.KEY_COPY_SUMMARY, "lines", "", HistoryRead.NOTICE, "text", TaskService.EXTRA_GOAL, "head", "okResults", "Lkotlinx/serialization/json/JsonObject;", "said", "isPinnedContext", "m", "line", "step", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/core/model/Part$ToolCall;", "outcome", "r", "Lcom/wangzan101/mika/core/model/Part$ToolResult;", "target", "args", "clip", "s", "parse", "json", "View", "ScreenKind", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextCompressor {
    public static final int AGGRESSIVE_KEEP = 6;
    private static final String APPLIED = "applied";
    private static final String FAILED = "failed";
    private static final int GOAL_LIMIT = 120;
    public static final String HEADER = "Earlier steps (compressed):";
    private static final String NO_RESULT = "no result";
    public static final String SUMMARY_REMINDER = "Only the latest user message is the current task, and the tools are still available; earlier user messages are for reference only.";
    private static final String SUMMARY_SOURCE = "earlier steps";
    private static final int TARGET_LIMIT = 20;
    public static final double UNCALIBRATED_SCALE = 1.2d;
    private static final String UNCHANGED = "no change";
    private final boolean diffScreens;
    private final Integer foldEvery;
    private final int keepRecent;
    private Double observed;
    private final boolean structured;
    private final ToolIndex tools;
    private final Integer triggerOverride;
    private final HashMap<Integer, View> views;
    private static final Regex CODE = new Regex("[a-z][a-z0-9_:]{0,63}");
    private static final Set<Verb> OBSERVATIONS = SetsKt.setOf((Object[]) new Verb[]{Verb.Observe, Verb.ListElements});
    private static final Set<Verb> PINNED_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.HandToUser, Verb.AskUser, Verb.RequestConfirmation});
    private static final List<String> TARGET_KEYS = CollectionsKt.listOf((Object[]) new String[]{"target", "text", MainScreenWatch.KEY_PACKAGE, SearchIntents.EXTRA_QUERY, "direction", "key", "name", "ref", "seconds"});

    /* JADX INFO: compiled from: ContextCompressor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/agent/ContextCompressor$ScreenKind;", "", "<init>", "(Ljava/lang/String;I)V", AppKnowledgeDrafter.NOTHING, "FULL", "DIFF", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private enum ScreenKind {
        NONE,
        FULL,
        DIFF;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ScreenKind> getEntries() {
            return $ENTRIES;
        }
    }

    public ContextCompressor(ToolIndex tools, int i, boolean z, boolean z2, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.tools = tools;
        this.keepRecent = i;
        this.structured = z;
        this.diffScreens = z2;
        this.triggerOverride = num;
        this.foldEvery = num2;
        this.views = new HashMap<>();
    }

    public /* synthetic */ ContextCompressor(ToolIndex toolIndex, int i, boolean z, boolean z2, Integer num, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(toolIndex, (i2 & 2) != 0 ? 12 : i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : num2);
    }

    public final double getScale$core() {
        Double d = this.observed;
        if (d != null) {
            return RangesKt.coerceAtLeast(d.doubleValue(), 1.2d);
        }
        return 1.2d;
    }

    /* JADX INFO: compiled from: ContextCompressor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/agent/ContextCompressor$View;", "", "covered", "", "Lcom/wangzan101/mika/core/model/Message;", "base", "folded", "", "aggressive", "", "<init>", "(Ljava/util/List;Ljava/util/List;IZ)V", "getCovered", "()Ljava/util/List;", "getBase", "getFolded", "()I", "getAggressive", "()Z", "estimate", "getEstimate", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class View {
        private final boolean aggressive;
        private final List<Message> base;
        private final List<Message> covered;
        private final int estimate;
        private final int folded;

        public View(List<Message> covered, List<Message> base, int i, boolean z) {
            Intrinsics.checkNotNullParameter(covered, "covered");
            Intrinsics.checkNotNullParameter(base, "base");
            this.covered = covered;
            this.base = base;
            this.folded = i;
            this.aggressive = z;
            this.estimate = TokenEstimate.INSTANCE.of(base);
        }

        public final boolean getAggressive() {
            return this.aggressive;
        }

        public final List<Message> getBase() {
            return this.base;
        }

        public final List<Message> getCovered() {
            return this.covered;
        }

        public final int getFolded() {
            return this.folded;
        }

        public final int getEstimate() {
            return this.estimate;
        }
    }

    public final void calibrate(int estimated, int actual) {
        this.observed = Double.valueOf(TokenEstimate.INSTANCE.calibrated(this.observed, estimated, actual));
    }

    public final void forget() {
        this.views.clear();
    }

    private final double tokens(List<Message> ms) {
        return ((double) TokenEstimate.INSTANCE.of(ms)) * getScale$core();
    }

    public final List<Message> current(List<Message> history, int contextTokens) {
        Intrinsics.checkNotNullParameter(history, "history");
        return sent(valid(this.views.get(Integer.valueOf(contextTokens)), history), history);
    }

    public static /* synthetic */ Compressed compress$default(ContextCompressor contextCompressor, List list, int i, Integer num, boolean z, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            num = null;
        }
        Integer num2 = num;
        boolean z2 = (i4 & 8) != 0 ? false : z;
        int i5 = (i4 & 16) != 0 ? 0 : i2;
        if ((i4 & 32) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return contextCompressor.compress(list, i, num2, z2, i5, i3);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00dc  */
    public final Compressed compress(List<Message> history, int contextTokens, Integer currentTokens, boolean aggressive, int fixedOverhead, int maxImages) {
        int trigger;
        List<Message> list;
        View viewFoldToRecent;
        Intrinsics.checkNotNullParameter(history, "history");
        ContextLimits contextLimitsOf = ContextLimits.INSTANCE.of(contextTokens, this.triggerOverride);
        View view = this.views.get(Integer.valueOf(contextTokens));
        View viewValid = valid(view, history);
        List<Message> listSent = sent(viewValid, history);
        int iIntValue = currentTokens != null ? currentTokens.intValue() : UsageMeter.of$default(UsageMeter.INSTANCE, listSent, fixedOverhead, getScale$core(), null, 8, null);
        if (viewValid != 0) {
            trigger = RangesKt.coerceAtMost(Math.max(contextLimitsOf.getTrigger(), UsageMeter.INSTANCE.estimate(viewValid.getEstimate() + fixedOverhead, getScale$core()) + contextLimitsOf.getMargin()), contextLimitsOf.getUsable());
        } else {
            trigger = contextLimitsOf.getTrigger();
        }
        boolean z = true;
        boolean z2 = (view != null && viewValid == 0) || (aggressive && (viewValid == 0 || !viewValid.getAggressive())) || iIntValue > trigger;
        if (this.foldEvery != null) {
            list = listSent;
            if (toolRounds(list) <= this.keepRecent + this.foldEvery.intValue()) {
            }
            if (z2 && !z) {
                return new Compressed(HistoryPruner.INSTANCE.limitImages(list, maxImages), viewValid != 0 ? viewValid.getFolded() : 0, 0, false, 12, null);
            }
            if (z2) {
                viewFoldToRecent = compact(history, contextLimitsOf, fixedOverhead, aggressive);
            } else {
                viewFoldToRecent = foldToRecent(history);
            }
            this.views.put(Integer.valueOf(contextTokens), viewFoldToRecent);
            return new Compressed(HistoryPruner.INSTANCE.limitImages(viewFoldToRecent.getBase(), maxImages), viewFoldToRecent.getFolded(), 0, true, 4, null);
        }
        list = listSent;
        z = false;
        if (z2) {
        }
        if (z2) {
            viewFoldToRecent = compact(history, contextLimitsOf, fixedOverhead, aggressive);
        } else {
            viewFoldToRecent = foldToRecent(history);
        }
        this.views.put(Integer.valueOf(contextTokens), viewFoldToRecent);
        return new Compressed(HistoryPruner.INSTANCE.limitImages(viewFoldToRecent.getBase(), maxImages), viewFoldToRecent.getFolded(), 0, true, 4, null);
    }

    public static /* synthetic */ boolean overflow$default(ContextCompressor contextCompressor, List list, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return contextCompressor.overflow(list, i, i2);
    }

    public final boolean overflow(List<Message> history, int contextTokens, int fixedOverhead) {
        Intrinsics.checkNotNullParameter(history, "history");
        List<Message> listSent = sent(valid(this.views.get(Integer.valueOf(contextTokens)), history), history);
        View viewCompact = compact(history, ContextLimits.INSTANCE.of(contextTokens, this.triggerOverride), fixedOverhead, true);
        if (viewCompact.getEstimate() >= TokenEstimate.INSTANCE.of(listSent)) {
            return false;
        }
        this.views.put(Integer.valueOf(contextTokens), viewCompact);
        return true;
    }

    private final View valid(View v, List<Message> history) {
        if (v == null || v.getCovered().size() > history.size() || !Intrinsics.areEqual(history.subList(0, v.getCovered().size()), v.getCovered())) {
            return null;
        }
        return v;
    }

    private final List<Message> sent(View view, List<Message> history) {
        return view == null ? CollectionsKt.toList(history) : CollectionsKt.plus((Collection) view.getBase(), (Iterable) history.subList(view.getCovered().size(), history.size()));
    }

    private final View compact(List<Message> history, ContextLimits limits, int fixedOverhead, boolean aggressive) {
        int iEstimate = UsageMeter.INSTANCE.estimate(fixedOverhead, getScale$core());
        int target = limits.getTarget() - iEstimate;
        final int usable = limits.getUsable() - iEstimate;
        Sequence<Compressed> sequence = SequencesKt.sequence(new ContextCompressor$compact$ladder$1(aggressive, history, this, null));
        compressed = new Compressed(history, 0, 0, false, 12, null);
        for (Compressed compressed : sequence) {
            if (tokens(compressed.getMessages()) <= target) {
                break;
            }
        }
        Compressed compressedCopy$default = compressed;
        if (tokens(compressedCopy$default.getMessages()) > usable) {
            compressedCopy$default = Compressed.copy$default(compressedCopy$default, HistoryPruner.INSTANCE.shrinkOversized(compressedCopy$default.getMessages(), new Function1() { // from class: com.wangzan101.mika.core.agent.ContextCompressor$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ContextCompressor.compact$lambda$2(this.f$0, usable, (List) obj));
                }
            }), 0, 0, false, 14, null);
        }
        return new View(CollectionsKt.toList(history), CollectionsKt.toList(compressedCopy$default.getMessages()), compressedCopy$default.getFoldedSteps(), aggressive);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean compact$lambda$2(ContextCompressor contextCompressor, int i, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return contextCompressor.tokens(it) <= ((double) i);
    }

    private final View foldToRecent(List<Message> history) {
        Compressed compressedFold = fold(HistoryPruner.INSTANCE.prune(history, this.tools, new HistoryPruner.Cut(this.keepRecent)), this.keepRecent, false);
        return new View(CollectionsKt.toList(history), CollectionsKt.toList(compressedFold.getMessages()), compressedFold.getFoldedSteps(), false);
    }

    private final int toolRounds(List<Message> ms) {
        List<Message> list = ms;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Message message : list) {
                if (message.getRole() == Role.Assistant) {
                    List<Part> parts = message.getParts();
                    if (!(parts instanceof Collection) || !parts.isEmpty()) {
                        Iterator<T> it = parts.iterator();
                        while (it.hasNext()) {
                            if (((Part) it.next()) instanceof Part.ToolCall) {
                                i++;
                                if (i >= 0) {
                                    break;
                                }
                                CollectionsKt.throwCountOverflow();
                                break;
                            }
                        }
                    }
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:134:0x0364 A[PHI: r18
  0x0364: PHI (r18v3 int) = (r18v1 int), (r18v5 int) binds: [B:124:0x030d, B:126:0x031d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v21, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r3v19 */
    public final Compressed fold(List<Message> pruned, int keep, boolean aggressive) {
        int i;
        boolean z;
        char c;
        Iterator it;
        IntRange indices = CollectionsKt.getIndices(pruned);
        ArrayList arrayList = new ArrayList();
        for (Integer num : indices) {
            if (pruned.get(num.intValue()).getRole() == Role.Assistant) {
                arrayList.add(num);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return new Compressed(pruned, 0, 0, false, 12, null);
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            List<Part> parts = pruned.get(((Number) obj).intValue()).getParts();
            if (!(parts instanceof Collection) || !parts.isEmpty()) {
                Iterator it2 = parts.iterator();
                while (it2.hasNext()) {
                    if (((Part) it2.next()) instanceof Part.ToolCall) {
                        arrayList4.add(obj);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList5 = arrayList4;
        if (arrayList5.size() <= keep) {
            return new Compressed(pruned, 0, 0, false, 12, null);
        }
        int iIntValue = ((Number) arrayList5.get(arrayList5.size() - keep)).intValue();
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        int i2 = 0;
        for (Object obj2 : arrayList3) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList6.add(pruned.subList(((Number) obj2).intValue(), ((Number) ((i3 < 0 || i3 >= arrayList2.size()) ? Integer.valueOf(pruned.size()) : arrayList2.get(i3))).intValue()));
            i2 = i3;
        }
        ArrayList arrayList7 = arrayList6;
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
        Iterator it3 = arrayList7.iterator();
        while (it3.hasNext()) {
            arrayList8.add(screenKind((List) it3.next()));
        }
        ArrayList arrayList9 = arrayList8;
        if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
            i = 0;
        } else {
            Iterator it4 = arrayList3.iterator();
            i = 0;
            while (it4.hasNext()) {
                if (((Number) it4.next()).intValue() < iIntValue && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int iIntValue2 = -1;
        if (!aggressive && this.diffScreens && !selfContained(pruned.subList(iIntValue, pruned.size()))) {
            Integer num2 = null;
            for (Integer num3 : RangesKt.until(0, i)) {
                if (arrayList9.get(num3.intValue()) == ScreenKind.FULL) {
                    num2 = num3;
                }
            }
            Integer num4 = num2;
            if (num4 != null) {
                iIntValue2 = num4.intValue();
            }
        }
        ArrayList arrayList10 = new ArrayList(pruned.subList(0, ((Number) CollectionsKt.first((List) arrayList2)).intValue()));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.IntRef intRef = new Ref.IntRef();
        ArrayList arrayList11 = new ArrayList();
        for (Object obj3 : arrayList3) {
            if (((Number) obj3).intValue() >= iIntValue) {
                break;
            }
            arrayList11.add(obj3);
        }
        Iterator it5 = arrayList11.iterator();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        StepSummary next = null;
        while (it5.hasNext()) {
            Object next2 = it5.next();
            int i7 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List<Message> listSubList = pruned.subList(((Number) next2).intValue(), ((Number) ((i7 < 0 || i7 >= arrayList2.size()) ? Integer.valueOf(pruned.size()) : arrayList2.get(i7))).intValue());
            Part.ToolCall toolCallFirstActionCall = ReplyCallsKt.firstActionCall(((Message) CollectionsKt.first((List) listSubList)).getParts());
            Iterator it6 = it5;
            int i8 = iIntValue;
            if (CollectionsKt.contains(PINNED_VERBS, this.tools.verb(toolCallFirstActionCall != null ? toolCallFirstActionCall.getName() : null))) {
                z = false;
                c = '\n';
            } else {
                if (iIntValue2 < 0 || i4 < iIntValue2 || arrayList9.get(i4) == ScreenKind.NONE) {
                    List list = (List) objectRef.element;
                    ?? r2 = list;
                    if (list == null) {
                        ArrayList arrayList12 = new ArrayList();
                        objectRef.element = arrayList12;
                        intRef.element = arrayList10.size();
                        r2 = arrayList12;
                    }
                    ArrayList arrayList13 = arrayList10;
                    ArrayList arrayList14 = new ArrayList();
                    Iterator it7 = listSubList.iterator();
                    while (it7.hasNext()) {
                        int i9 = iIntValue2;
                        Object next3 = it7.next();
                        ArrayList arrayList15 = arrayList9;
                        Message message = (Message) next3;
                        if (isPinnedContext(message)) {
                            it = it7;
                        } else {
                            it = it7;
                            if (message.getAuthor() == Author.User) {
                            }
                            iIntValue2 = i9;
                            arrayList9 = arrayList15;
                            it7 = it;
                        }
                        arrayList14.add(next3);
                        iIntValue2 = i9;
                        arrayList9 = arrayList15;
                        it7 = it;
                    }
                    iIntValue2 = iIntValue2;
                    arrayList9 = arrayList9;
                    ArrayList arrayList16 = arrayList14;
                    ContextBuilder.Companion companion = ContextBuilder.INSTANCE;
                    ArrayList arrayList17 = arrayList10;
                    c = '\n';
                    ArrayList arrayList18 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList16, 10));
                    Iterator it8 = arrayList16.iterator();
                    while (it8.hasNext()) {
                        arrayList18.add(companion.withoutRuntimeState((Message) it8.next()));
                    }
                    CollectionsKt.addAll(arrayList13, arrayList18);
                    if (toolCallFirstActionCall != null) {
                        ((Collection) r2).add(line(i7, toolCallFirstActionCall, listSubList));
                        i6++;
                        if (this.structured) {
                            i5 = next == null ? intRef.element : i5;
                            if (next == null) {
                                z = false;
                                next = new StepSummary(goal(pruned.subList(0, ((Number) CollectionsKt.first((List) arrayList2)).intValue())), null, null, null, null, 30, null);
                            } else {
                                z = false;
                            }
                            next = next.next((String) CollectionsKt.last((List) r2), okResults(listSubList), said(listSubList));
                        } else {
                            z = false;
                            i5 = i5;
                        }
                    } else {
                        z = false;
                        i5 = i5;
                    }
                    arrayList10 = arrayList17;
                } else {
                    z = false;
                    c = '\n';
                }
                it5 = it6;
                arrayList10 = arrayList10;
                iIntValue = i8;
                iIntValue2 = iIntValue2;
                arrayList9 = arrayList9;
                i4 = i7;
            }
            fold$closeBlock(this, objectRef, arrayList10, intRef);
            CollectionsKt.addAll(arrayList10, listSubList);
            i5 = i5;
            it5 = it6;
            arrayList10 = arrayList10;
            iIntValue = i8;
            iIntValue2 = iIntValue2;
            arrayList9 = arrayList9;
            i4 = i7;
        }
        int i10 = iIntValue;
        ArrayList arrayList19 = arrayList10;
        int i11 = i5;
        fold$closeBlock(this, objectRef, arrayList19, intRef);
        if (next != null) {
            arrayList19.add(i11, notice(next.render(HEADER)));
        }
        CollectionsKt.addAll(arrayList19, pruned.subList(i10, pruned.size()));
        return new Compressed(arrayList19, i6, 0, false, 12, null);
    }

    private static final void fold$closeBlock(ContextCompressor contextCompressor, Ref.ObjectRef<List<String>> objectRef, ArrayList<Message> arrayList, Ref.IntRef intRef) {
        List<String> list;
        if (!contextCompressor.structured && (list = objectRef.element) != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                arrayList.add(intRef.element, contextCompressor.summary(list));
            }
        }
        objectRef.element = null;
    }

    private final ScreenKind screenKind(List<Message> round) {
        List<Message> list = round;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((Message) it.next()).getParts());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof Part.ToolCall) {
                arrayList2.add(obj);
            }
        }
        ArrayList<Part.ToolCall> arrayList3 = arrayList2;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList3, 10)), 16));
        for (Part.ToolCall toolCall : arrayList3) {
            Pair pair = TuplesKt.to(toolCall.getId(), this.tools.verb(toolCall.getName()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        ScreenKind screenKind = ScreenKind.NONE;
        ArrayList arrayList4 = new ArrayList();
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList4, ((Message) it2.next()).getParts());
        }
        ArrayList<Part.ToolResult> arrayList5 = new ArrayList();
        for (Object obj2 : arrayList4) {
            if (obj2 instanceof Part.ToolResult) {
                arrayList5.add(obj2);
            }
        }
        for (Part.ToolResult toolResult : arrayList5) {
            JsonObject jsonObject = (StringsKt.contains$default((CharSequence) toolResult.getContent(), (CharSequence) "\"elements\":[", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) toolResult.getContent(), (CharSequence) "\"elementTables\":[", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) toolResult.getContent(), (CharSequence) "\"screen\":{", false, 2, (Object) null)) ? parse(toolResult.getContent()) : null;
            if (jsonObject != null) {
                Object obj3 = jsonObject.get("screen");
                JsonObject jsonObject2 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                if (CollectionsKt.contains(OBSERVATIONS, linkedHashMap.get(toolResult.getCallId())) && ScreenElementTable.INSTANCE.hasRows(jsonObject)) {
                    return ScreenKind.FULL;
                }
                if (jsonObject2 != null && Intrinsics.areEqual(jsonObject2.get((Object) "full"), JsonElementKt.JsonPrimitive((Boolean) true))) {
                    return ScreenKind.FULL;
                }
                if (jsonObject2 != null) {
                    screenKind = ScreenKind.DIFF;
                }
            }
        }
        return screenKind;
    }

    private final boolean selfContained(List<Message> kept) {
        String contentOrNull;
        String contentOrNull2;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = kept.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((Message) it.next()).getParts());
        }
        ArrayList<Part.ToolResult> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof Part.ToolResult) {
                arrayList2.add(obj);
            }
        }
        for (Part.ToolResult toolResult : arrayList2) {
            JsonObject jsonObject = StringsKt.contains$default((CharSequence) toolResult.getContent(), (CharSequence) "\"snapshotId\"", false, 2, (Object) null) ? parse(toolResult.getContent()) : null;
            if (jsonObject != null) {
                JsonObject[] jsonObjectArr = new JsonObject[2];
                jsonObjectArr[0] = ScreenElementTable.INSTANCE.hasRows(jsonObject) ? jsonObject : null;
                Object obj2 = jsonObject.get("screen");
                jsonObjectArr[1] = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                for (JsonObject jsonObject2 : CollectionsKt.listOfNotNull((Object[]) jsonObjectArr)) {
                    Object obj3 = jsonObject2.get((Object) "snapshotId");
                    JsonPrimitive jsonPrimitive = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                    if (jsonPrimitive != null && (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                        hashSet.add(contentOrNull2);
                    }
                    Object obj4 = jsonObject2.get((Object) "base");
                    JsonPrimitive jsonPrimitive2 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                    if (jsonPrimitive2 != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null) {
                        hashSet2.add(contentOrNull);
                    }
                }
            }
        }
        return !hashSet.isEmpty() && hashSet.containsAll(hashSet2);
    }

    private final Message summary(List<String> lines) {
        return notice(CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{HEADER, SUMMARY_REMINDER}), (Iterable) lines), StringUtils.LF, null, null, 0, null, null, 62, null));
    }

    private final Message notice(String text) {
        return new Message(Role.User, CollectionsKt.listOf(new Part.Text(ContextBuilder.INSTANCE.envelope(ContextKind.Notice, SUMMARY_SOURCE, text))), Author.Mika, false, 8, null);
    }

    private final String goal(List<Message> head) {
        String str;
        Object next;
        List<Part> parts;
        String text;
        String strReplace$default;
        String string;
        Iterator<T> it = head.iterator();
        do {
            str = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Message) next).getAuthor() != Author.User);
        Message message = (Message) next;
        if (message != null && (parts = message.getParts()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : parts) {
                if (obj instanceof Part.Text) {
                    arrayList.add(obj);
                }
            }
            Part.Text text2 = (Part.Text) CollectionsKt.firstOrNull((List) arrayList);
            if (text2 != null && (text = text2.getText()) != null && (strReplace$default = StringsKt.replace$default(text, '\n', ' ', false, 4, (Object) null)) != null && (string = StringsKt.trim((CharSequence) strReplace$default).toString()) != null) {
                if (string.length() > 120) {
                    string = StringsKt.take(string, 120) + "…";
                }
                str = string;
            }
        }
        return str == null ? "" : str;
    }

    private final List<JsonObject> okResults(List<Message> round) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = round.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((Message) it.next()).getParts());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof Part.ToolResult) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (!((Part.ToolResult) obj2).isError()) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            JsonObject jsonObject = parse(((Part.ToolResult) it2.next()).getContent());
            if (jsonObject != null) {
                arrayList4.add(jsonObject);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : arrayList4) {
            Object obj4 = ((JsonObject) obj3).get((Object) "ok");
            JsonPrimitive jsonPrimitive = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
            if (!(jsonPrimitive != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive), (Object) false) : false)) {
                arrayList5.add(obj3);
            }
        }
        return arrayList5;
    }

    private final String said(List<Message> round) {
        List<Part> parts = ((Message) CollectionsKt.first((List) round)).getParts();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parts) {
            if (obj instanceof Part.Text) {
                arrayList.add(obj);
            }
        }
        String string = StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(arrayList, StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.ContextCompressor$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ContextCompressor.said$lambda$34((Part.Text) obj2);
            }
        }, 30, null)).toString();
        if (string.length() > 0) {
            return string;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence said$lambda$34(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final boolean isPinnedContext(Message m) {
        ContextKind contextKindKindOf = ContextBuilder.INSTANCE.kindOf(m);
        return contextKindKindOf != null && contextKindKindOf.getPinned();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009b  */
    private final String line(int step, Part.ToolCall call, List<Message> round) {
        Part.ToolResult toolResult;
        JsonObject jsonObject;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        String contentOrNull;
        String strTarget = target(parse(call.getArgsJson()));
        String str = null;
        String str2 = strTarget != null ? "(" + clip(strTarget) + ")" : null;
        if (str2 == null) {
            str2 = "";
        }
        Iterator<T> it = round.iterator();
        do {
            if (!it.hasNext()) {
                toolResult = null;
                break;
            }
            Iterator<T> it2 = ((Message) it.next()).getParts().iterator();
            do {
                if (!it2.hasNext()) {
                    toolResult = null;
                    break;
                }
                Part part = (Part) it2.next();
                toolResult = part instanceof Part.ToolResult ? (Part.ToolResult) part : null;
                if (toolResult == null || !Intrinsics.areEqual(toolResult.getCallId(), call.getId())) {
                    toolResult = null;
                }
            } while (toolResult == null);
        } while (toolResult == null);
        if (toolResult != null && (jsonObject = parse(toolResult.getContent())) != null) {
            if (CollectionsKt.contains(OBSERVATIONS, this.tools.verb(call.getName()))) {
                jsonElement2 = (JsonElement) jsonObject.get("screenshotId");
            } else {
                Object obj = jsonObject.get("screen");
                JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
                if (jsonObject2 == null || (jsonElement = (JsonElement) jsonObject2.get((Object) "screenshotId")) == null) {
                    jsonElement2 = (JsonElement) jsonObject.get("screenshotId");
                } else {
                    jsonElement2 = jsonElement;
                }
            }
            if (jsonElement2 != null) {
                JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                    str = " #" + contentOrNull;
                }
            }
        }
        return "Step " + step + StringUtils.SPACE + clip(call.getName()) + str2 + (str != null ? str : "") + " → " + outcome(toolResult);
    }

    private final String outcome(Part.ToolResult r) {
        if (r == null) {
            return NO_RESULT;
        }
        JsonObject jsonObject = parse(r.getContent());
        if (jsonObject == null) {
            String string = StringsKt.trim((CharSequence) r.getContent()).toString();
            String str = CODE.matches(string) ? string : null;
            if (r.isError()) {
                return str == null ? "failed" : str;
            }
            return APPLIED;
        }
        if (!r.isError()) {
            Object obj = jsonObject.get("ok");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (!(jsonPrimitive != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive), (Object) false) : false)) {
                Object obj2 = jsonObject.get("changed");
                JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                return jsonPrimitive2 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive2), (Object) false) : false ? UNCHANGED : APPLIED;
            }
        }
        String strOutcome$s = outcome$s(jsonObject, "error");
        if (strOutcome$s == null) {
            strOutcome$s = outcome$s(jsonObject, HelperHandoff.KEY_REASON);
        }
        if (strOutcome$s != null) {
            String str2 = CODE.matches(strOutcome$s) ? strOutcome$s : null;
            if (str2 != null) {
                return str2;
            }
        }
        return "failed";
    }

    private static final String outcome$s(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    private final String target(JsonObject args) {
        String contentOrNull;
        if (args == null) {
            return null;
        }
        Iterator<T> it = TARGET_KEYS.iterator();
        while (it.hasNext()) {
            Object obj = args.get(it.next());
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                if (StringsKt.isBlank(contentOrNull)) {
                    contentOrNull = null;
                }
                if (contentOrNull != null) {
                    return contentOrNull;
                }
            }
        }
        Object obj2 = args.get("x");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        Object obj3 = args.get("y");
        JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
        String contentOrNull3 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
        if (contentOrNull2 == null || contentOrNull3 == null) {
            return null;
        }
        return contentOrNull2 + "," + contentOrNull3;
    }

    private final String clip(String s) {
        String string = StringsKt.trim((CharSequence) StringsKt.replace$default(s, '\n', ' ', false, 4, (Object) null)).toString();
        if (string.length() <= 20) {
            return string;
        }
        return StringsKt.take(string, 20) + "…";
    }

    private final JsonObject parse(String json) {
        try {
            Json.Companion companion = Json.INSTANCE;
            String str = json;
            if (StringsKt.isBlank(str)) {
                str = "{}";
            }
            JsonElement toJsonElement = companion.parseToJsonElement(str);
            if (toJsonElement instanceof JsonObject) {
                return (JsonObject) toJsonElement;
            }
            return null;
        } catch (SerializationException unused) {
            return null;
        }
    }
}
