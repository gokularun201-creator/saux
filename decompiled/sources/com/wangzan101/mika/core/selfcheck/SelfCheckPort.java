package com.wangzan101.mika.core.selfcheck;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SelfCheck.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/selfcheck/SelfCheckPort;", "", "facts", "Lcom/wangzan101/mika/core/selfcheck/DeviceFacts;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "check", "Lcom/wangzan101/mika/core/selfcheck/CheckOutcome;", "Lcom/wangzan101/mika/core/selfcheck/SelfCheck;", "(Lcom/wangzan101/mika/core/selfcheck/SelfCheck;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "release", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SelfCheckPort {
    Object check(SelfCheck selfCheck, Continuation<? super CheckOutcome> continuation);

    Object facts(Continuation<? super DeviceFacts> continuation);

    Object release(Continuation<? super Unit> continuation);
}
