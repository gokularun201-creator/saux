package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearnLevel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aB/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LearnLevel;", "", "wire", "", "topicDays", "", "surfaceCap", "intoTasks", "", "Lcom/wangzan101/mika/core/proactive/SourceTier;", "<init>", "(Ljava/lang/String;ILjava/lang/String;IILjava/util/Set;)V", "getWire", "()Ljava/lang/String;", "getTopicDays", "()I", "getSurfaceCap", "getIntoTasks", "()Ljava/util/Set;", "Conservative", "Balanced", "Aggressive", "established", "", "t", "Lcom/wangzan101/mika/core/proactive/ObservedTopic;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum LearnLevel {
    Conservative("conservative", 2, 10, SetsKt.emptySet()),
    Balanced("balanced", 2, 20, SetsKt.setOf(SourceTier.High)),
    Aggressive("aggressive", 1, Integer.MAX_VALUE, SetsKt.setOf((Object[]) new SourceTier[]{SourceTier.Mid, SourceTier.High}));

    private final Set<SourceTier> intoTasks;
    private final int surfaceCap;
    private final int topicDays;
    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<LearnLevel> getEntries() {
        return $ENTRIES;
    }

    LearnLevel(String str, int i, int i2, Set set) {
        this.wire = str;
        this.topicDays = i;
        this.surfaceCap = i2;
        this.intoTasks = set;
    }

    public final Set<SourceTier> getIntoTasks() {
        return this.intoTasks;
    }

    public final int getSurfaceCap() {
        return this.surfaceCap;
    }

    public final int getTopicDays() {
        return this.topicDays;
    }

    public final String getWire() {
        return this.wire;
    }

    public final boolean established(ObservedTopic t) {
        Intrinsics.checkNotNullParameter(t, "t");
        return t.getDays() >= this.topicDays;
    }

    /* JADX INFO: compiled from: LearnLevel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LearnLevel$Companion;", "", "<init>", "()V", "ofWire", "Lcom/wangzan101/mika/core/proactive/LearnLevel;", "s", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LearnLevel ofWire(String s) {
            LearnLevel next;
            Iterator<LearnLevel> it = LearnLevel.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.getWire(), s));
            LearnLevel learnLevel = next;
            return learnLevel == null ? LearnLevel.Conservative : learnLevel;
        }
    }
}
