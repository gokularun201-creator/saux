package com.wangzan101.mika.skills.ui;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SkillMarketScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ,\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/skills/ui/MarketLoad;", ExifInterface.GPS_DIRECTION_TRUE, "", "value", "error", "", "<init>", "(Ljava/lang/Object;Ljava/lang/Integer;)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/Integer;)Lcom/wangzan101/mika/skills/ui/MarketLoad;", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class MarketLoad<T> {
    private final Integer error;
    private final T value;

    /* JADX WARN: Multi-variable type inference failed */
    public MarketLoad() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MarketLoad copy$default(MarketLoad marketLoad, Object obj, Integer num, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = marketLoad.value;
        }
        if ((i & 2) != 0) {
            num = marketLoad.error;
        }
        return marketLoad.copy(obj, num);
    }

    public final T component1() {
        return this.value;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getError() {
        return this.error;
    }

    public final MarketLoad<T> copy(T value, Integer error) {
        return new MarketLoad<>(value, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketLoad)) {
            return false;
        }
        MarketLoad marketLoad = (MarketLoad) other;
        return Intrinsics.areEqual(this.value, marketLoad.value) && Intrinsics.areEqual(this.error, marketLoad.error);
    }

    public int hashCode() {
        T t = this.value;
        int iHashCode = (t == null ? 0 : t.hashCode()) * 31;
        Integer num = this.error;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "MarketLoad(value=" + this.value + ", error=" + this.error + ")";
    }

    public MarketLoad(T t, Integer num) {
        this.value = t;
        this.error = num;
    }

    public /* synthetic */ MarketLoad(Object obj, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? null : num);
    }

    public final Integer getError() {
        return this.error;
    }

    public final T getValue() {
        return this.value;
    }
}
