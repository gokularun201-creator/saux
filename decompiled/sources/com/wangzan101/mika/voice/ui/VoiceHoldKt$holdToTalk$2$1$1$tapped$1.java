package com.wangzan101.mika.voice.ui;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: VoiceHold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceHoldKt$holdToTalk$2$1$1$tapped$1", f = "VoiceHold.kt", i = {0}, l = {463}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"})
final class VoiceHoldKt$holdToTalk$2$1$1$tapped$1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ PointerInputChange $down;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceHoldKt$holdToTalk$2$1$1$tapped$1(PointerInputChange pointerInputChange, Continuation<? super VoiceHoldKt$holdToTalk$2$1$1$tapped$1> continuation) {
        super(2, continuation);
        this.$down = pointerInputChange;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VoiceHoldKt$holdToTalk$2$1$1$tapped$1 voiceHoldKt$holdToTalk$2$1$1$tapped$1 = new VoiceHoldKt$holdToTalk$2$1$1$tapped$1(this.$down, continuation);
        voiceHoldKt$holdToTalk$2$1$1$tapped$1.L$0 = obj;
        return voiceHoldKt$holdToTalk$2$1$1$tapped$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Boolean> continuation) {
        return ((VoiceHoldKt$holdToTalk$2$1$1$tapped$1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    /* JADX WARN: Code duplicated, block: B:29:0x0096  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0024 A[PHI: r1
  0x0024: PHI (r1v2 androidx.compose.ui.input.pointer.AwaitPointerEventScope) = 
  (r1v1 androidx.compose.ui.input.pointer.AwaitPointerEventScope)
  (r1v4 androidx.compose.ui.input.pointer.AwaitPointerEventScope)
 binds: [B:8:0x001c, B:28:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0032 -> B:14:0x0035). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:31:0x005f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r1 = r10.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L35
        L14:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1c:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r11 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r11
            r1 = r11
        L24:
            r11 = r3
        L25:
            if (r11 != 0) goto L9b
            r11 = r10
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            r10.L$0 = r1
            r10.label = r2
            java.lang.Object r11 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r1, r3, r11, r2, r3)
            if (r11 != r0) goto L35
            return r0
        L35:
            androidx.compose.ui.input.pointer.PointerEvent r11 = (androidx.compose.ui.input.pointer.PointerEvent) r11
            java.util.List r11 = r11.getChanges()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            androidx.compose.ui.input.pointer.PointerInputChange r4 = r10.$down
            java.util.Iterator r11 = r11.iterator()
        L43:
            boolean r5 = r11.hasNext()
            if (r5 == 0) goto L5f
            java.lang.Object r5 = r11.next()
            r6 = r5
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            long r6 = r6.getId()
            long r8 = r4.getId()
            boolean r6 = androidx.compose.ui.input.pointer.PointerId.m5031equalsimpl0(r6, r8)
            if (r6 == 0) goto L43
            goto L60
        L5f:
            r5 = r3
        L60:
            androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
            r11 = 0
            if (r5 != 0) goto L6a
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r11)
            goto L25
        L6a:
            boolean r4 = r5.getPressed()
            if (r4 != 0) goto L78
            r5.consume()
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            goto L25
        L78:
            long r4 = r5.getPosition()
            androidx.compose.ui.input.pointer.PointerInputChange r6 = r10.$down
            long r6 = r6.getPosition()
            long r4 = androidx.compose.ui.geometry.Offset.m3605minusMKHz9U(r4, r6)
            float r4 = androidx.compose.ui.geometry.Offset.m3599getDistanceimpl(r4)
            androidx.compose.ui.platform.ViewConfiguration r5 = r1.getViewConfiguration()
            float r5 = r5.getTouchSlop()
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L24
            java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r11)
            goto L25
        L9b:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.ui.VoiceHoldKt$holdToTalk$2$1$1$tapped$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
