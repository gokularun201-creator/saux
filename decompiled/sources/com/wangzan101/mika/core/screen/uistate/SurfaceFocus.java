package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Surface.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0086\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/SurfaceFocus;", "", "surfaces", "", "Lcom/wangzan101/mika/core/screen/uistate/Surface;", "<init>", "(Ljava/util/List;)V", "getSurfaces", "()Ljava/util/List;", "settled", "acting", "Lkotlin/collections/ArrayDeque;", "current", "getCurrent", "()Lcom/wangzan101/mika/core/screen/uistate/Surface;", "get", "id", "", "enter", "", "leave", "succeeded", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SurfaceFocus {
    private final ArrayDeque<Surface> acting;
    private volatile Surface settled;
    private final List<Surface> surfaces;

    public SurfaceFocus(List<Surface> surfaces) {
        Intrinsics.checkNotNullParameter(surfaces, "surfaces");
        this.surfaces = surfaces;
        if (surfaces.isEmpty()) {
            throw new IllegalArgumentException("need at least one surface".toString());
        }
        this.settled = (Surface) CollectionsKt.first((List) surfaces);
        this.acting = new ArrayDeque<>();
    }

    public final List<Surface> getSurfaces() {
        return this.surfaces;
    }

    public final Surface getCurrent() {
        Surface surfaceLastOrNull;
        synchronized (this.acting) {
            surfaceLastOrNull = this.acting.lastOrNull();
        }
        return surfaceLastOrNull == null ? this.settled : surfaceLastOrNull;
    }

    public final Surface get(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this.surfaces.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((Surface) next).getId(), id)) {
                return (Surface) next;
            }
        }
        next = null;
        return (Surface) next;
    }

    public final void enter(String id) {
        Surface current;
        if (id == null || (current = get(id)) == null) {
            current = getCurrent();
        }
        synchronized (this.acting) {
            this.acting.addLast(current);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void leave(boolean succeeded) {
        Surface surfaceRemoveLastOrNull;
        synchronized (this.acting) {
            surfaceRemoveLastOrNull = this.acting.removeLastOrNull();
        }
        if (surfaceRemoveLastOrNull != null && succeeded) {
            this.settled = surfaceRemoveLastOrNull;
        }
    }
}
