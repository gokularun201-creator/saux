package com.wangzan101.mika.ui;

import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AdaptiveLayout.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a.\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0002\u0010\u000e\"\u000e\u0010\n\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"adaptiveLayout", "Lcom/wangzan101/mika/ui/AdaptiveLayout;", "width", "", "height", "folds", "", "Lcom/wangzan101/mika/ui/FoldObstacle;", NotificationCompat.CATEGORY_NAVIGATION, "", "SplitHandleWidth", "splitNavigationWidth", "layout", "requested", "(Lcom/wangzan101/mika/ui/AdaptiveLayout;Ljava/lang/Float;)F", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AdaptiveLayoutKt {
    public static final float SplitHandleWidth = 16.0f;

    public static final AdaptiveLayout adaptiveLayout(float f, float f2, List<FoldObstacle> folds, boolean z) {
        Object obj;
        float f3;
        Intrinsics.checkNotNullParameter(folds, "folds");
        float f4 = 0.0f;
        PaneBounds paneBounds = new PaneBounds(0.0f, 0.0f, RangesKt.coerceAtLeast(f, 0.0f), RangesKt.coerceAtLeast(f2, 0.0f));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : folds) {
            FoldObstacle foldObstacle = (FoldObstacle) obj2;
            PaneBounds bounds = foldObstacle.getBounds();
            if (foldObstacle.getVertical()) {
                if (bounds.getLeft() < f && bounds.getRight() > 0.0f && bounds.getBottom() > 0.0f && bounds.getTop() < f2) {
                    arrayList.add(obj2);
                }
            } else if (bounds.getTop() < f2 && bounds.getBottom() > 0.0f && bounds.getRight() > 0.0f && bounds.getLeft() < f) {
                arrayList.add(obj2);
            }
        }
        ArrayList<FoldObstacle> arrayList2 = arrayList;
        if (z && arrayList2.size() == 1) {
            FoldObstacle foldObstacle2 = (FoldObstacle) CollectionsKt.single((List) arrayList2);
            PaneBounds bounds2 = foldObstacle2.getBounds();
            if (foldObstacle2.getVertical() && bounds2.getLeft() >= 280.0f && f - bounds2.getRight() >= 360.0f && f2 >= 480.0f) {
                return new AdaptiveLayout(paneBounds, bounds2.getLeft(), RangesKt.coerceAtLeast(bounds2.getRight() - bounds2.getLeft(), 0.0f), true);
            }
        }
        List<PaneBounds> listListOf = CollectionsKt.listOf(paneBounds);
        for (FoldObstacle foldObstacle3 : arrayList2) {
            PaneBounds bounds3 = foldObstacle3.getBounds();
            ArrayList arrayList3 = new ArrayList();
            for (PaneBounds paneBounds2 : listListOf) {
                CollectionsKt.addAll(arrayList3, (bounds3.getLeft() >= paneBounds2.getRight() || bounds3.getRight() <= paneBounds2.getLeft() || bounds3.getTop() >= paneBounds2.getBottom() || bounds3.getBottom() <= paneBounds2.getTop()) ? CollectionsKt.listOf(paneBounds2) : foldObstacle3.getVertical() ? CollectionsKt.listOf((Object[]) new PaneBounds[]{PaneBounds.copy$default(paneBounds2, 0.0f, 0.0f, RangesKt.coerceIn(bounds3.getLeft(), paneBounds2.getLeft(), paneBounds2.getRight()), 0.0f, 11, null), PaneBounds.copy$default(paneBounds2, RangesKt.coerceIn(bounds3.getRight(), paneBounds2.getLeft(), paneBounds2.getRight()), 0.0f, 0.0f, 0.0f, 14, null)}) : CollectionsKt.listOf((Object[]) new PaneBounds[]{PaneBounds.copy$default(paneBounds2, 0.0f, 0.0f, 0.0f, RangesKt.coerceIn(bounds3.getTop(), paneBounds2.getTop(), paneBounds2.getBottom()), 7, null), PaneBounds.copy$default(paneBounds2, 0.0f, RangesKt.coerceIn(bounds3.getBottom(), paneBounds2.getTop(), paneBounds2.getBottom()), 0.0f, 0.0f, 13, null)}));
            }
            listListOf = arrayList3;
        }
        Iterator it = listListOf.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                PaneBounds paneBounds3 = (PaneBounds) next;
                float width = paneBounds3.getWidth() * paneBounds3.getHeight();
                do {
                    Object next2 = it.next();
                    PaneBounds paneBounds4 = (PaneBounds) next2;
                    float width2 = paneBounds4.getWidth() * paneBounds4.getHeight();
                    if (Float.compare(width, width2) < 0) {
                        next = next2;
                        width = width2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        PaneBounds paneBounds5 = (PaneBounds) obj;
        PaneBounds paneBounds6 = paneBounds5 == null ? paneBounds : paneBounds5;
        if (!z || paneBounds6.getHeight() < 480.0f || paneBounds6.getWidth() < 640.0f) {
            f3 = f4;
        } else if (paneBounds6.getWidth() < 840.0f) {
            f3 = 280.0f;
        } else {
            f4 = 304.0f;
            f3 = f4;
        }
        return new AdaptiveLayout(paneBounds6, f3, 0.0f, false, 12, null);
    }

    public static final float splitNavigationWidth(AdaptiveLayout layout, Float f) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (!layout.getHasNavigation() || layout.getFixedNavigation()) {
            return layout.getNavigationWidth();
        }
        return RangesKt.coerceIn(f != null ? f.floatValue() : layout.getNavigationWidth(), 280.0f, RangesKt.coerceAtLeast((layout.getContent().getWidth() - 320.0f) - 16.0f, 280.0f));
    }
}
