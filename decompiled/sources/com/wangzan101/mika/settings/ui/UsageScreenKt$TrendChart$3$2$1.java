package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.IntSize;
import com.wangzan101.mika.core.model.usage.UsageBucket;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: UsageScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.UsageScreenKt$TrendChart$3$2$1", f = "UsageScreen.kt", i = {}, l = {583}, m = "invokeSuspend", n = {}, s = {})
final class UsageScreenKt$TrendChart$3$2$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $gutter;
    final /* synthetic */ boolean $rtl;
    final /* synthetic */ List<UsageBucket> $series;
    final /* synthetic */ MutableState<Integer> $tapped$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UsageScreenKt$TrendChart$3$2$1(float f, boolean z, List<UsageBucket> list, MutableState<Integer> mutableState, Continuation<? super UsageScreenKt$TrendChart$3$2$1> continuation) {
        super(2, continuation);
        this.$gutter = f;
        this.$rtl = z;
        this.$series = list;
        this.$tapped$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UsageScreenKt$TrendChart$3$2$1 usageScreenKt$TrendChart$3$2$1 = new UsageScreenKt$TrendChart$3$2$1(this.$gutter, this.$rtl, this.$series, this.$tapped$delegate, continuation);
        usageScreenKt$TrendChart$3$2$1.L$0 = obj;
        return usageScreenKt$TrendChart$3$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((UsageScreenKt$TrendChart$3$2$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            final float f = this.$gutter;
            final boolean z = this.$rtl;
            final List<UsageBucket> list = this.$series;
            final MutableState<Integer> mutableState = this.$tapped$delegate;
            this.label = 1;
            if (TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageScreenKt$TrendChart$3$2$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return UsageScreenKt$TrendChart$3$2$1.invokeSuspend$lambda$0(pointerInputScope, f, z, list, mutableState, (Offset) obj2);
                }
            }, this, 7, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(PointerInputScope pointerInputScope, float f, boolean z, List list, MutableState mutableState, Offset offset) {
        float fM6472getWidthimpl = IntSize.m6472getWidthimpl(pointerInputScope.getBoundsSize()) - pointerInputScope.mo375toPx0680j_4(f);
        float fM6472getWidthimpl2 = z ? IntSize.m6472getWidthimpl(pointerInputScope.getBoundsSize()) - Offset.m3601getXimpl(offset.getPackedValue()) : Offset.m3601getXimpl(offset.getPackedValue());
        if (fM6472getWidthimpl2 > fM6472getWidthimpl) {
            return Unit.INSTANCE;
        }
        int iCoerceIn = RangesKt.coerceIn((int) (fM6472getWidthimpl2 / (fM6472getWidthimpl / list.size())), 0, CollectionsKt.getLastIndex(list));
        Integer numTrendChart$lambda$71 = UsageScreenKt.TrendChart$lambda$71(mutableState);
        mutableState.setValue((numTrendChart$lambda$71 != null && numTrendChart$lambda$71.intValue() == iCoerceIn) ? null : Integer.valueOf(iCoerceIn));
        return Unit.INSTANCE;
    }
}
