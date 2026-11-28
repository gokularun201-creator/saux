package com.wangzan101.mika.core.screen.map;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenRecognizer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\"\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/screen/map/Recognition;", "", "id", "", "confidence", "", "matched", "", "<init>", "(Ljava/lang/String;DLjava/util/Set;)V", "getId", "()Ljava/lang/String;", "getConfidence", "()D", "getMatched", "()Ljava/util/Set;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Recognition {
    private final double confidence;
    private final String id;
    private final Set<String> matched;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Recognition copy$default(Recognition recognition, String str, double d, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recognition.id;
        }
        if ((i & 2) != 0) {
            d = recognition.confidence;
        }
        if ((i & 4) != 0) {
            set = recognition.matched;
        }
        return recognition.copy(str, d, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getConfidence() {
        return this.confidence;
    }

    public final Set<String> component3() {
        return this.matched;
    }

    public final Recognition copy(String id, double confidence, Set<String> matched) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(matched, "matched");
        return new Recognition(id, confidence, matched);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Recognition)) {
            return false;
        }
        Recognition recognition = (Recognition) other;
        return Intrinsics.areEqual(this.id, recognition.id) && Double.compare(this.confidence, recognition.confidence) == 0 && Intrinsics.areEqual(this.matched, recognition.matched);
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + Double.hashCode(this.confidence)) * 31) + this.matched.hashCode();
    }

    public String toString() {
        return "Recognition(id=" + this.id + ", confidence=" + this.confidence + ", matched=" + this.matched + ")";
    }

    public Recognition(String id, double d, Set<String> matched) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(matched, "matched");
        this.id = id;
        this.confidence = d;
        this.matched = matched;
    }

    public final double getConfidence() {
        return this.confidence;
    }

    public final String getId() {
        return this.id;
    }

    public final Set<String> getMatched() {
        return this.matched;
    }
}
