package com.wangzan101.mika.calls.briefing;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VoiceBriefingController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001JL\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\n2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\nH¦@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000bH&J\b\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0003H&J\u000e\u0010\u0014\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/calls/briefing/VoiceBriefingAudio;", "", RootControl.KEY_START, "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "mayUseAudio", "Lkotlin/Function0;", "", "send", "Lkotlin/Function1;", "", "onFailure", "", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enqueue", "pcm", "interrupt", "", "stopImmediately", AppAfterTask.CLOSE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoiceBriefingAudio {
    Object close(Continuation<? super Unit> continuation);

    void enqueue(byte[] pcm);

    long interrupt();

    Object start(CoroutineScope coroutineScope, Function0<Boolean> function0, Function1<? super byte[], Boolean> function1, Function1<? super String, Unit> function2, Continuation<? super Unit> continuation);

    void stopImmediately();
}
