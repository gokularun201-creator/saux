package com.wangzan101.mika.capsule;

import com.wangzan101.mika.core.agent.Turn;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleThread.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/capsule/PastTurn;", "", "turn", "Lcom/wangzan101/mika/core/agent/Turn;", "places", "", "", "<init>", "(Lcom/wangzan101/mika/core/agent/Turn;Ljava/util/List;)V", "getTurn", "()Lcom/wangzan101/mika/core/agent/Turn;", "getPlaces", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PastTurn {
    public static final int $stable = 8;
    private final List<String> places;
    private final Turn turn;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PastTurn copy$default(PastTurn pastTurn, Turn turn, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            turn = pastTurn.turn;
        }
        if ((i & 2) != 0) {
            list = pastTurn.places;
        }
        return pastTurn.copy(turn, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Turn getTurn() {
        return this.turn;
    }

    public final List<String> component2() {
        return this.places;
    }

    public final PastTurn copy(Turn turn, List<String> places) {
        Intrinsics.checkNotNullParameter(turn, "turn");
        Intrinsics.checkNotNullParameter(places, "places");
        return new PastTurn(turn, places);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PastTurn)) {
            return false;
        }
        PastTurn pastTurn = (PastTurn) other;
        return Intrinsics.areEqual(this.turn, pastTurn.turn) && Intrinsics.areEqual(this.places, pastTurn.places);
    }

    public int hashCode() {
        return (this.turn.hashCode() * 31) + this.places.hashCode();
    }

    public String toString() {
        return "PastTurn(turn=" + this.turn + ", places=" + this.places + ")";
    }

    public PastTurn(Turn turn, List<String> places) {
        Intrinsics.checkNotNullParameter(turn, "turn");
        Intrinsics.checkNotNullParameter(places, "places");
        this.turn = turn;
        this.places = places;
    }

    public /* synthetic */ PastTurn(Turn turn, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(turn, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<String> getPlaces() {
        return this.places;
    }

    public final Turn getTurn() {
        return this.turn;
    }
}
