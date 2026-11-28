package com.wangzan101.mika.chat.ui;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.AnchoredDraggableKt;
import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.foundation.gestures.DragScope;
import androidx.compose.foundation.gestures.DraggableAnchorsConfig;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.material3.DrawerValue;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.ui.theme.MikaMotion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: ChatDrawerMotion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010.J\u000e\u0010/\u001a\u00020,2\u0006\u00100\u001a\u00020\u000fJ\u000e\u00101\u001a\u00020,H\u0086@¢\u0006\u0002\u00102J\u000e\u00103\u001a\u00020,H\u0086@¢\u0006\u0002\u00102J\u0016\u00104\u001a\u00020,2\u0006\u00105\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u00106R+\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001d\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010'\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u00067"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatDrawerState;", "", "initial", "Landroidx/compose/material3/DrawerValue;", "density", "Landroidx/compose/ui/unit/Density;", "<init>", "(Landroidx/compose/material3/DrawerValue;Landroidx/compose/ui/unit/Density;)V", "<set-?>", "getDensity", "()Landroidx/compose/ui/unit/Density;", "setDensity", "(Landroidx/compose/ui/unit/Density;)V", "density$delegate", "Landroidx/compose/runtime/MutableState;", "", "widthPx", "getWidthPx", "()I", "setWidthPx", "(I)V", "widthPx$delegate", "Landroidx/compose/runtime/MutableIntState;", "drag", "Landroidx/compose/foundation/gestures/AnchoredDraggableState;", "getDrag", "()Landroidx/compose/foundation/gestures/AnchoredDraggableState;", "isCurrentAnchorOpen", "", "currentOffset", "", "getCurrentOffset", "()F", "targetValue", "getTargetValue", "()Landroidx/compose/material3/DrawerValue;", "isOpen", "()Z", "gestureStartOffset", "touch", "Landroidx/compose/foundation/gestures/DraggableState;", "getTouch", "()Landroidx/compose/foundation/gestures/DraggableState;", "settle", "", "velocity", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resize", "width", AbstractCircuitBreaker.PROPERTY_NAME, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "snapTo", "value", "(Landroidx/compose/material3/DrawerValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatDrawerState {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: density$delegate, reason: from kotlin metadata */
    private final MutableState density;
    private final AnchoredDraggableState<DrawerValue> drag;
    private float gestureStartOffset;
    private final DraggableState touch;

    /* JADX INFO: renamed from: widthPx$delegate, reason: from kotlin metadata */
    private final MutableIntState widthPx;

    public ChatDrawerState(DrawerValue initial, Density density) {
        Intrinsics.checkNotNullParameter(initial, "initial");
        Intrinsics.checkNotNullParameter(density, "density");
        this.density = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(density, null, 2, null);
        this.widthPx = SnapshotIntStateKt.mutableIntStateOf(0);
        this.drag = new AnchoredDraggableState<>(initial, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerState$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(ChatDrawerState.drag$lambda$0(this.f$0, ((Float) obj).floatValue()));
            }
        }, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerState$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(ChatDrawerState.drag$lambda$2(this.f$0));
            }
        }, AnimationSpecKt.tween$default(256, 0, MikaMotion.INSTANCE.getDecelerate(), 2, null), DecayAnimationSpecKt.exponentialDecay$default(0.0f, 0.0f, 3, null), null, 32, null);
        this.touch = new DraggableState() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerState$touch$1
            @Override // androidx.compose.foundation.gestures.DraggableState
            public Object drag(MutatePriority mutatePriority, Function2<? super DragScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
                Object objAnchoredDrag = this.this$0.getDrag().anchoredDrag(mutatePriority, new ChatDrawerState$touch$1$drag$2(this.this$0, function2, null), continuation);
                return objAnchoredDrag == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnchoredDrag : Unit.INSTANCE;
            }

            @Override // androidx.compose.foundation.gestures.DraggableState
            public void dispatchRawDelta(float delta) {
                this.this$0.getDrag().dispatchRawDelta(delta);
            }
        };
    }

    public final Density getDensity() {
        return (Density) this.density.getValue();
    }

    public final void setDensity(Density density) {
        Intrinsics.checkNotNullParameter(density, "<set-?>");
        this.density.setValue(density);
    }

    private final void setWidthPx(int i) {
        this.widthPx.setIntValue(i);
    }

    public final int getWidthPx() {
        return this.widthPx.getIntValue();
    }

    public final AnchoredDraggableState<DrawerValue> getDrag() {
        return this.drag;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float drag$lambda$0(ChatDrawerState chatDrawerState, float f) {
        return f * (chatDrawerState.isCurrentAnchorOpen() ? 0.6f : 0.4f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float drag$lambda$2(ChatDrawerState chatDrawerState) {
        return chatDrawerState.getDensity().mo375toPx0680j_4(Dp.m6302constructorimpl(400));
    }

    private final boolean isCurrentAnchorOpen() {
        return this.drag.getCurrentValue() == DrawerValue.Open;
    }

    public final float getCurrentOffset() {
        return this.drag.getOffset();
    }

    public final DrawerValue getTargetValue() {
        return this.drag.getTargetValue();
    }

    public final boolean isOpen() {
        return this.drag.getSettledValue() == DrawerValue.Open;
    }

    public final DraggableState getTouch() {
        return this.touch;
    }

    public final Object settle(float f, Continuation<? super Unit> continuation) {
        DrawerValue drawerValue;
        float fCoerceIn = RangesKt.coerceIn(getWidthPx() + getCurrentOffset(), 0.0f, getWidthPx());
        float fMax = Math.max(getWidthPx() * 0.15f, getDensity().mo375toPx0680j_4(Dp.m6302constructorimpl(24)));
        if (Math.abs(f) >= getDensity().mo375toPx0680j_4(Dp.m6302constructorimpl(400)) && Math.abs(getCurrentOffset() - this.gestureStartOffset) >= fMax) {
            drawerValue = f > 0.0f ? DrawerValue.Open : DrawerValue.Closed;
        } else {
            drawerValue = fCoerceIn >= ((float) getWidthPx()) * 0.4f ? DrawerValue.Open : DrawerValue.Closed;
        }
        Object objAnimateTo = AnchoredDraggableKt.animateTo(this.drag, drawerValue, continuation);
        return objAnimateTo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo : Unit.INSTANCE;
    }

    public final void resize(final int width) {
        setWidthPx(width);
        AnchoredDraggableState.updateAnchors$default(this.drag, AnchoredDraggableKt.DraggableAnchors(new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerState$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatDrawerState.resize$lambda$5(width, (DraggableAnchorsConfig) obj);
            }
        }), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resize$lambda$5(int i, DraggableAnchorsConfig DraggableAnchors) {
        Intrinsics.checkNotNullParameter(DraggableAnchors, "$this$DraggableAnchors");
        DraggableAnchors.at(DrawerValue.Closed, -i);
        DraggableAnchors.at(DrawerValue.Open, 0.0f);
        return Unit.INSTANCE;
    }

    public final Object open(Continuation<? super Unit> continuation) {
        Object objAnimateTo = AnchoredDraggableKt.animateTo(this.drag, DrawerValue.Open, continuation);
        return objAnimateTo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo : Unit.INSTANCE;
    }

    public final Object close(Continuation<? super Unit> continuation) {
        Object objAnimateTo = AnchoredDraggableKt.animateTo(this.drag, DrawerValue.Closed, continuation);
        return objAnimateTo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo : Unit.INSTANCE;
    }

    public final Object snapTo(DrawerValue drawerValue, Continuation<? super Unit> continuation) {
        Object objSnapTo = AnchoredDraggableKt.snapTo(this.drag, drawerValue, continuation);
        return objSnapTo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSnapTo : Unit.INSTANCE;
    }
}
