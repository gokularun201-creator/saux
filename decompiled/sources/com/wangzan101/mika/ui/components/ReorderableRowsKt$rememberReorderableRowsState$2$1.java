package com.wangzan101.mika.ui.components;

import androidx.compose.foundation.ScrollState;
import androidx.core.location.LocationRequestCompat;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ReorderableRows.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.components.ReorderableRowsKt$rememberReorderableRowsState$2$1", f = "ReorderableRows.kt", i = {}, l = {MlKitException.NOT_ENOUGH_SPACE, LocationRequestCompat.QUALITY_LOW_POWER}, m = "invokeSuspend", n = {}, s = {})
final class ReorderableRowsKt$rememberReorderableRowsState$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $density;
    final /* synthetic */ ScrollState $scroll;
    final /* synthetic */ ReorderableRowsState $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReorderableRowsKt$rememberReorderableRowsState$2$1(ReorderableRowsState reorderableRowsState, float f, ScrollState scrollState, Continuation<? super ReorderableRowsKt$rememberReorderableRowsState$2$1> continuation) {
        super(2, continuation);
        this.$state = reorderableRowsState;
        this.$density = f;
        this.$scroll = scrollState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReorderableRowsKt$rememberReorderableRowsState$2$1(this.$state, this.$density, this.$scroll, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReorderableRowsKt$rememberReorderableRowsState$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:26:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x008e A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x008c -> B:11:0x001e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L1b
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L7c
        L1b:
            kotlin.ResultKt.throwOnFailure(r7)
        L1e:
            com.wangzan101.mika.ui.components.ReorderableRowsState r7 = r6.$state
            java.lang.String r7 = r7.getDraggedId$app_release()
            if (r7 == 0) goto L8f
            r7 = 1116733440(0x42900000, float:72.0)
            float r1 = r6.$density
            float r1 = r1 * r7
            com.wangzan101.mika.ui.components.ReorderableRowsState r7 = r6.$state
            float r7 = r7.getPointerY$app_release()
            com.wangzan101.mika.ui.components.ReorderableRowsState r4 = r6.$state
            androidx.compose.ui.geometry.Rect r4 = r4.getViewport()
            float r4 = r4.getTop()
            float r4 = r4 + r1
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r4 = 0
            if (r7 >= 0) goto L47
            r7 = -1052770304(0xffffffffc1400000, float:-12.0)
            float r1 = r6.$density
        L45:
            float r1 = r1 * r7
            goto L62
        L47:
            com.wangzan101.mika.ui.components.ReorderableRowsState r7 = r6.$state
            float r7 = r7.getPointerY$app_release()
            com.wangzan101.mika.ui.components.ReorderableRowsState r5 = r6.$state
            androidx.compose.ui.geometry.Rect r5 = r5.getViewport()
            float r5 = r5.getBottom()
            float r5 = r5 - r1
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 <= 0) goto L61
            r7 = 1094713344(0x41400000, float:12.0)
            float r1 = r6.$density
            goto L45
        L61:
            r1 = r4
        L62:
            int r7 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r7 != 0) goto L67
            goto L81
        L67:
            androidx.compose.foundation.ScrollState r7 = r6.$scroll
            int r4 = r7.getValue()
            float r4 = (float) r4
            float r4 = r4 + r1
            int r1 = (int) r4
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.label = r3
            java.lang.Object r7 = r7.scrollTo(r1, r4)
            if (r7 != r0) goto L7c
            return r0
        L7c:
            com.wangzan101.mika.ui.components.ReorderableRowsState r7 = r6.$state
            r7.updatePreview$app_release()
        L81:
            r7 = r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r6.label = r2
            r4 = 16
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r7)
            if (r7 != r0) goto L1e
            return r0
        L8f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.ui.components.ReorderableRowsKt$rememberReorderableRowsState$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
