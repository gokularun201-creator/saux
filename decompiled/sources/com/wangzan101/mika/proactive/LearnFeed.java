package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.proactive.ContactDrop;
import com.wangzan101.mika.core.proactive.LearnDrop;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearnTypes.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u0015\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0015\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003Jq\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\u001c\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/proactive/LearnFeed;", "", "captured", "", "distilled", "batches", "failed", HelperHandoff.KEY_ACCEPTED, "dropped", "", "Lcom/wangzan101/mika/core/proactive/LearnDrop;", "contactsAccepted", "contactDropped", "Lcom/wangzan101/mika/core/proactive/ContactDrop;", "<init>", "(IIIIILjava/util/Map;ILjava/util/Map;)V", "getCaptured", "()I", "getDistilled", "getBatches", "getFailed", "getAccepted", "getDropped", "()Ljava/util/Map;", "getContactsAccepted", "getContactDropped", "droppedTotal", "getDroppedTotal", "contactDroppedTotal", "getContactDroppedTotal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LearnFeed {
    public static final int $stable = 8;
    private final int accepted;
    private final int batches;
    private final int captured;
    private final Map<ContactDrop, Integer> contactDropped;
    private final int contactsAccepted;
    private final int distilled;
    private final Map<LearnDrop, Integer> dropped;
    private final int failed;

    public LearnFeed() {
        this(0, 0, 0, 0, 0, null, 0, null, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCaptured() {
        return this.captured;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDistilled() {
        return this.distilled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBatches() {
        return this.batches;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFailed() {
        return this.failed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getAccepted() {
        return this.accepted;
    }

    public final Map<LearnDrop, Integer> component6() {
        return this.dropped;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getContactsAccepted() {
        return this.contactsAccepted;
    }

    public final Map<ContactDrop, Integer> component8() {
        return this.contactDropped;
    }

    public final LearnFeed copy(int captured, int distilled, int batches, int failed, int accepted, Map<LearnDrop, Integer> dropped, int contactsAccepted, Map<ContactDrop, Integer> contactDropped) {
        Intrinsics.checkNotNullParameter(dropped, "dropped");
        Intrinsics.checkNotNullParameter(contactDropped, "contactDropped");
        return new LearnFeed(captured, distilled, batches, failed, accepted, dropped, contactsAccepted, contactDropped);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearnFeed)) {
            return false;
        }
        LearnFeed learnFeed = (LearnFeed) other;
        return this.captured == learnFeed.captured && this.distilled == learnFeed.distilled && this.batches == learnFeed.batches && this.failed == learnFeed.failed && this.accepted == learnFeed.accepted && Intrinsics.areEqual(this.dropped, learnFeed.dropped) && this.contactsAccepted == learnFeed.contactsAccepted && Intrinsics.areEqual(this.contactDropped, learnFeed.contactDropped);
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.captured) * 31) + Integer.hashCode(this.distilled)) * 31) + Integer.hashCode(this.batches)) * 31) + Integer.hashCode(this.failed)) * 31) + Integer.hashCode(this.accepted)) * 31) + this.dropped.hashCode()) * 31) + Integer.hashCode(this.contactsAccepted)) * 31) + this.contactDropped.hashCode();
    }

    public String toString() {
        return "LearnFeed(captured=" + this.captured + ", distilled=" + this.distilled + ", batches=" + this.batches + ", failed=" + this.failed + ", accepted=" + this.accepted + ", dropped=" + this.dropped + ", contactsAccepted=" + this.contactsAccepted + ", contactDropped=" + this.contactDropped + ")";
    }

    public LearnFeed(int i, int i2, int i3, int i4, int i5, Map<LearnDrop, Integer> dropped, int i6, Map<ContactDrop, Integer> contactDropped) {
        Intrinsics.checkNotNullParameter(dropped, "dropped");
        Intrinsics.checkNotNullParameter(contactDropped, "contactDropped");
        this.captured = i;
        this.distilled = i2;
        this.batches = i3;
        this.failed = i4;
        this.accepted = i5;
        this.dropped = dropped;
        this.contactsAccepted = i6;
        this.contactDropped = contactDropped;
    }

    public final int getCaptured() {
        return this.captured;
    }

    public final int getDistilled() {
        return this.distilled;
    }

    public final int getBatches() {
        return this.batches;
    }

    public final int getFailed() {
        return this.failed;
    }

    public final int getAccepted() {
        return this.accepted;
    }

    public /* synthetic */ LearnFeed(int i, int i2, int i3, int i4, int i5, Map map, int i6, Map map2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i, (i7 & 2) != 0 ? 0 : i2, (i7 & 4) != 0 ? 0 : i3, (i7 & 8) != 0 ? 0 : i4, (i7 & 16) != 0 ? 0 : i5, (i7 & 32) != 0 ? MapsKt.emptyMap() : map, (i7 & 64) != 0 ? 0 : i6, (i7 & 128) != 0 ? MapsKt.emptyMap() : map2);
    }

    public final Map<LearnDrop, Integer> getDropped() {
        return this.dropped;
    }

    public final int getContactsAccepted() {
        return this.contactsAccepted;
    }

    public final Map<ContactDrop, Integer> getContactDropped() {
        return this.contactDropped;
    }

    public final int getDroppedTotal() {
        return CollectionsKt.sumOfInt(this.dropped.values());
    }

    public final int getContactDroppedTotal() {
        return CollectionsKt.sumOfInt(this.contactDropped.values());
    }
}
