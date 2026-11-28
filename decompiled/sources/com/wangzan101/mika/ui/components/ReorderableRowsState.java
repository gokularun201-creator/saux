package com.wangzan101.mika.ui.components;

import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.geometry.Rect;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ReorderableRows.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010V\u001a\u00020GH\u0000¢\u0006\u0002\bWR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u001b8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R/\u0010#\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\u001a\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R+\u0010)\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u001b8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\"\u001a\u0004\b*\u0010\u001e\"\u0004\b+\u0010 R+\u0010-\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R;\u00105\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001042\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001048@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010\u001a\u001a\u0004\b6\u00107\"\u0004\b8\u00109R+\u0010<\u001a\u00020;2\u0006\u0010\u0012\u001a\u00020;8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010\u001a\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R \u0010B\u001a\b\u0012\u0004\u0012\u00020\u000e04X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u00107\"\u0004\bD\u00109R \u0010E\u001a\b\u0012\u0004\u0012\u00020G0FX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR>\u0010L\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e04\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0N\u0012\u0006\u0012\u0004\u0018\u00010\u00010MX\u0080\u000e¢\u0006\u0010\n\u0002\u0010S\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0011\u0010T\u001a\u00020;8F¢\u0006\u0006\u001a\u0004\bU\u0010>¨\u0006X"}, d2 = {"Lcom/wangzan101/mika/ui/components/ReorderableRowsState;", "", "scroll", "Landroidx/compose/foundation/ScrollState;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Landroidx/compose/foundation/ScrollState;Lkotlinx/coroutines/CoroutineScope;)V", "getScroll$app_release", "()Landroidx/compose/foundation/ScrollState;", "getScope$app_release", "()Lkotlinx/coroutines/CoroutineScope;", "heights", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "", "", "getHeights$app_release", "()Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "<set-?>", "Landroidx/compose/ui/geometry/Rect;", "viewport", "getViewport", "()Landroidx/compose/ui/geometry/Rect;", "setViewport", "(Landroidx/compose/ui/geometry/Rect;)V", "viewport$delegate", "Landroidx/compose/runtime/MutableState;", "", "pointerY", "getPointerY$app_release", "()F", "setPointerY$app_release", "(F)V", "pointerY$delegate", "Landroidx/compose/runtime/MutableFloatState;", "draggedId", "getDraggedId$app_release", "()Ljava/lang/String;", "setDraggedId$app_release", "(Ljava/lang/String;)V", "draggedId$delegate", "dragDistance", "getDragDistance$app_release", "setDragDistance$app_release", "dragDistance$delegate", "startScroll", "getStartScroll$app_release", "()I", "setStartScroll$app_release", "(I)V", "startScroll$delegate", "Landroidx/compose/runtime/MutableIntState;", "", "previewOrder", "getPreviewOrder$app_release", "()Ljava/util/List;", "setPreviewOrder$app_release", "(Ljava/util/List;)V", "previewOrder$delegate", "", "saving", "getSaving$app_release", "()Z", "setSaving$app_release", "(Z)V", "saving$delegate", "ids", "getIds$app_release", "setIds$app_release", "onStart", "Lkotlin/Function0;", "", "getOnStart$app_release", "()Lkotlin/jvm/functions/Function0;", "setOnStart$app_release", "(Lkotlin/jvm/functions/Function0;)V", "onSave", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "getOnSave$app_release", "()Lkotlin/jvm/functions/Function2;", "setOnSave$app_release", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "busy", "getBusy", "updatePreview", "updatePreview$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReorderableRowsState {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: dragDistance$delegate, reason: from kotlin metadata */
    private final MutableFloatState dragDistance;

    /* JADX INFO: renamed from: draggedId$delegate, reason: from kotlin metadata */
    private final MutableState draggedId;
    private final SnapshotStateMap<String, Integer> heights;
    private List<String> ids;
    private Function2<? super List<String>, ? super Continuation<? super Boolean>, ? extends Object> onSave;
    private Function0<Unit> onStart;

    /* JADX INFO: renamed from: pointerY$delegate, reason: from kotlin metadata */
    private final MutableFloatState pointerY;

    /* JADX INFO: renamed from: previewOrder$delegate, reason: from kotlin metadata */
    private final MutableState previewOrder;

    /* JADX INFO: renamed from: saving$delegate, reason: from kotlin metadata */
    private final MutableState saving;
    private final CoroutineScope scope;
    private final ScrollState scroll;

    /* JADX INFO: renamed from: startScroll$delegate, reason: from kotlin metadata */
    private final MutableIntState startScroll;

    /* JADX INFO: renamed from: viewport$delegate, reason: from kotlin metadata */
    private final MutableState viewport;

    public ReorderableRowsState(ScrollState scroll, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scroll, "scroll");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scroll = scroll;
        this.scope = scope;
        this.heights = SnapshotStateKt.mutableStateMapOf();
        this.viewport = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
        this.pointerY = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.draggedId = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.dragDistance = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.startScroll = SnapshotIntStateKt.mutableIntStateOf(0);
        this.previewOrder = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.saving = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.ids = CollectionsKt.emptyList();
        this.onStart = new Function0() { // from class: com.wangzan101.mika.ui.components.ReorderableRowsState$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.onSave = new ReorderableRowsState$onSave$1(null);
    }

    /* JADX INFO: renamed from: getScroll$app_release, reason: from getter */
    public final ScrollState getScroll() {
        return this.scroll;
    }

    /* JADX INFO: renamed from: getScope$app_release, reason: from getter */
    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final SnapshotStateMap<String, Integer> getHeights$app_release() {
        return this.heights;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Rect getViewport() {
        return (Rect) this.viewport.getValue();
    }

    public final void setViewport(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.viewport.setValue(rect);
    }

    public final float getPointerY$app_release() {
        return this.pointerY.getFloatValue();
    }

    public final void setPointerY$app_release(float f) {
        this.pointerY.setFloatValue(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getDraggedId$app_release() {
        return (String) this.draggedId.getValue();
    }

    public final void setDraggedId$app_release(String str) {
        this.draggedId.setValue(str);
    }

    public final float getDragDistance$app_release() {
        return this.dragDistance.getFloatValue();
    }

    public final void setDragDistance$app_release(float f) {
        this.dragDistance.setFloatValue(f);
    }

    public final int getStartScroll$app_release() {
        return this.startScroll.getIntValue();
    }

    public final void setStartScroll$app_release(int i) {
        this.startScroll.setIntValue(i);
    }

    public final List<String> getPreviewOrder$app_release() {
        return (List) this.previewOrder.getValue();
    }

    public final void setPreviewOrder$app_release(List<String> list) {
        this.previewOrder.setValue(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getSaving$app_release() {
        return ((Boolean) this.saving.getValue()).booleanValue();
    }

    public final void setSaving$app_release(boolean z) {
        this.saving.setValue(Boolean.valueOf(z));
    }

    public final List<String> getIds$app_release() {
        return this.ids;
    }

    public final void setIds$app_release(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.ids = list;
    }

    public final Function0<Unit> getOnStart$app_release() {
        return this.onStart;
    }

    public final void setOnStart$app_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onStart = function0;
    }

    public final Function2<List<String>, Continuation<? super Boolean>, Object> getOnSave$app_release() {
        return this.onSave;
    }

    public final void setOnSave$app_release(Function2<? super List<String>, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.onSave = function2;
    }

    public final boolean getBusy() {
        return getSaving$app_release() || getDraggedId$app_release() != null;
    }

    public final void updatePreview$app_release() {
        int iIndexOf;
        String draggedId$app_release = getDraggedId$app_release();
        if (draggedId$app_release != null && (iIndexOf = this.ids.indexOf(draggedId$app_release)) >= 0) {
            Iterator it = CollectionsKt.take(this.ids, iIndexOf).iterator();
            int iIntValue = 0;
            while (it.hasNext()) {
                Integer num = this.heights.get((String) it.next());
                iIntValue += num != null ? num.intValue() : 0;
            }
            float f = iIntValue;
            Integer num2 = this.heights.get(draggedId$app_release);
            float fIntValue = (((f + ((num2 != null ? num2.intValue() : 0) / 2.0f)) + getDragDistance$app_release()) + this.scroll.getValue()) - getStartScroll$app_release();
            List<String> previewOrder$app_release = getPreviewOrder$app_release();
            if (previewOrder$app_release == null) {
                previewOrder$app_release = this.ids;
            }
            int lastIndex = CollectionsKt.getLastIndex(previewOrder$app_release);
            Iterator<T> it2 = previewOrder$app_release.iterator();
            float f2 = 0.0f;
            int i = 0;
            while (it2.hasNext()) {
                int i2 = i + 1;
                Integer num3 = this.heights.get((String) it2.next());
                float fIntValue2 = num3 != null ? num3.intValue() : 0;
                if (fIntValue < (fIntValue2 / 2.0f) + f2) {
                    lastIndex = i;
                    break;
                } else {
                    f2 += fIntValue2;
                    i = i2;
                }
            }
            int iIndexOf2 = previewOrder$app_release.indexOf(draggedId$app_release);
            if (iIndexOf2 < 0 || lastIndex == iIndexOf2) {
                return;
            }
            List<String> mutableList = CollectionsKt.toMutableList((Collection) previewOrder$app_release);
            mutableList.add(lastIndex, mutableList.remove(iIndexOf2));
            setPreviewOrder$app_release(mutableList);
        }
    }
}
