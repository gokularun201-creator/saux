package com.wangzan101.mika.core.run;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Interaction.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/run/LocalInteraction;", "Lcom/wangzan101/mika/core/run/Interaction;", "<init>", "()V", "publish", "Lcom/wangzan101/mika/core/run/DeliveryState;", "ask", "Lcom/wangzan101/mika/core/run/Delivery$Ask;", "(Lcom/wangzan101/mika/core/run/Delivery$Ask;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolved", "", "askId", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocalInteraction implements Interaction {
    public static final LocalInteraction INSTANCE = new LocalInteraction();

    @Override // com.wangzan101.mika.core.run.Interaction
    public void resolved(String askId) {
        Intrinsics.checkNotNullParameter(askId, "askId");
    }

    private LocalInteraction() {
    }

    @Override // com.wangzan101.mika.core.run.Interaction
    public Object publish(Delivery.Ask ask, Continuation<? super DeliveryState> continuation) {
        return DeliveryState.Delivered;
    }
}
