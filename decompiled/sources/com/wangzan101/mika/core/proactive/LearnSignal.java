package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TopicPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001J\t\u0010 \u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LearnSignal;", "", "events", "", "", "topicId", "", "newKind", "Lcom/wangzan101/mika/core/proactive/TopicKind;", "newLabel", "sensitive", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/wangzan101/mika/core/proactive/TopicKind;Ljava/lang/String;Z)V", "getEvents", "()Ljava/util/List;", "getTopicId", "()Ljava/lang/String;", "getNewKind", "()Lcom/wangzan101/mika/core/proactive/TopicKind;", "getNewLabel", "getSensitive", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LearnSignal {
    private final List<Integer> events;
    private final TopicKind newKind;
    private final String newLabel;
    private final boolean sensitive;
    private final String topicId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LearnSignal copy$default(LearnSignal learnSignal, List list, String str, TopicKind topicKind, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = learnSignal.events;
        }
        if ((i & 2) != 0) {
            str = learnSignal.topicId;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            topicKind = learnSignal.newKind;
        }
        TopicKind topicKind2 = topicKind;
        if ((i & 8) != 0) {
            str2 = learnSignal.newLabel;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            z = learnSignal.sensitive;
        }
        return learnSignal.copy(list, str3, topicKind2, str4, z);
    }

    public final List<Integer> component1() {
        return this.events;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTopicId() {
        return this.topicId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TopicKind getNewKind() {
        return this.newKind;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNewLabel() {
        return this.newLabel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSensitive() {
        return this.sensitive;
    }

    public final LearnSignal copy(List<Integer> events, String topicId, TopicKind newKind, String newLabel, boolean sensitive) {
        Intrinsics.checkNotNullParameter(events, "events");
        return new LearnSignal(events, topicId, newKind, newLabel, sensitive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearnSignal)) {
            return false;
        }
        LearnSignal learnSignal = (LearnSignal) other;
        return Intrinsics.areEqual(this.events, learnSignal.events) && Intrinsics.areEqual(this.topicId, learnSignal.topicId) && this.newKind == learnSignal.newKind && Intrinsics.areEqual(this.newLabel, learnSignal.newLabel) && this.sensitive == learnSignal.sensitive;
    }

    public int hashCode() {
        int iHashCode = this.events.hashCode() * 31;
        String str = this.topicId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TopicKind topicKind = this.newKind;
        int iHashCode3 = (iHashCode2 + (topicKind == null ? 0 : topicKind.hashCode())) * 31;
        String str2 = this.newLabel;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.sensitive);
    }

    public String toString() {
        return "LearnSignal(events=" + this.events + ", topicId=" + this.topicId + ", newKind=" + this.newKind + ", newLabel=" + this.newLabel + ", sensitive=" + this.sensitive + ")";
    }

    public LearnSignal(List<Integer> events, String str, TopicKind topicKind, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.events = events;
        this.topicId = str;
        this.newKind = topicKind;
        this.newLabel = str2;
        this.sensitive = z;
    }

    public /* synthetic */ LearnSignal(List list, String str, TopicKind topicKind, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : topicKind, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z);
    }

    public final List<Integer> getEvents() {
        return this.events;
    }

    public final String getTopicId() {
        return this.topicId;
    }

    public final TopicKind getNewKind() {
        return this.newKind;
    }

    public final String getNewLabel() {
        return this.newLabel;
    }

    public final boolean getSensitive() {
        return this.sensitive;
    }
}
