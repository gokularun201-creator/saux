package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AgentPip.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.AgentPipKt$PipWindow$springTo$1", f = "AgentPip.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {279, 281}, m = "invokeSuspend", n = {"spring", "mx", "my", "spring", "mx", "my", "last"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "J$0"})
final class AgentPipKt$PipWindow$springTo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PipPhysics.Corner $c;
    final /* synthetic */ State<PipPhysics.Bounds> $currentBounds$delegate;
    final /* synthetic */ MutableState<Offset> $free$delegate;
    final /* synthetic */ long $start;
    final /* synthetic */ float $vx;
    final /* synthetic */ float $vy;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentPipKt$PipWindow$springTo$1(long j, float f, float f2, PipPhysics.Corner corner, State<PipPhysics.Bounds> state, MutableState<Offset> mutableState, Continuation<? super AgentPipKt$PipWindow$springTo$1> continuation) {
        super(2, continuation);
        this.$start = j;
        this.$vx = f;
        this.$vy = f2;
        this.$c = corner;
        this.$currentBounds$delegate = state;
        this.$free$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long invokeSuspend$lambda$0(long j) {
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long invokeSuspend$lambda$1(long j) {
        return j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AgentPipKt$PipWindow$springTo$1(this.$start, this.$vx, this.$vy, this.$c, this.$currentBounds$delegate, this.$free$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AgentPipKt$PipWindow$springTo$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00eb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0098 -> B:18:0x009b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:24:0x00f9
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.ui.AgentPipKt$PipWindow$springTo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
