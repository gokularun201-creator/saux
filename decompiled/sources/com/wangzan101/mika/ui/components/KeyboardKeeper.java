package com.wangzan101.mika.ui.components;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyboardDismiss.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR-\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR!\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u000bj\b\u0012\u0004\u0012\u00020\u0001`\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/ui/components/KeyboardKeeper;", "", "<init>", "()V", "bounds", "Ljava/util/HashMap;", "Landroidx/compose/ui/geometry/Rect;", "Lkotlin/collections/HashMap;", "getBounds", "()Ljava/util/HashMap;", "focused", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "getFocused", "()Ljava/util/HashSet;", "area", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getArea", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "setArea", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "contains", "", MainScreenWatch.KEY_AT, "Landroidx/compose/ui/geometry/Offset;", "contains-k-4lQ0M", "(J)Z", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class KeyboardKeeper {
    private LayoutCoordinates area;
    private final HashMap<Object, Rect> bounds = new HashMap<>();
    private final HashSet<Object> focused = new HashSet<>();

    public final HashMap<Object, Rect> getBounds() {
        return this.bounds;
    }

    public final HashSet<Object> getFocused() {
        return this.focused;
    }

    public final LayoutCoordinates getArea() {
        return this.area;
    }

    public final void setArea(LayoutCoordinates layoutCoordinates) {
        this.area = layoutCoordinates;
    }

    /* JADX INFO: renamed from: contains-k-4lQ0M, reason: not valid java name */
    public final boolean m9146containsk4lQ0M(long at) {
        Collection<Rect> collectionValues = this.bounds.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<Rect> collection = collectionValues;
        if (collection.isEmpty()) {
            return false;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (((Rect) it.next()).m3627containsk4lQ0M(at)) {
                return true;
            }
        }
        return false;
    }
}
