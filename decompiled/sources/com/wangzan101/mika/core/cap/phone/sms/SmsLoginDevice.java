package com.wangzan101.mika.core.cap.phone.sms;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SmsLoginAutomation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J.\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH¦@¢\u0006\u0002\u0010\nJ\u000e\u0010\u0007\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0006H&¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginDevice;", "", "prepare", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receive", "", "request", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fill", "code", "([CLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submit", "outcome", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginOutcome;", "resumeVerified", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SmsLoginDevice {
    Object fill(char[] cArr, Continuation<? super Boolean> continuation);

    Object outcome(char[] cArr, Continuation<? super SmsLoginOutcome> continuation);

    Object prepare(Continuation<? super Boolean> continuation);

    Object receive(Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super char[]> continuation);

    Object request(Continuation<? super Boolean> continuation);

    void resumeVerified(char[] code);

    Object submit(char[] cArr, Continuation<? super Boolean> continuation);
}
