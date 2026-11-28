package com.wangzan101.mika.voicecall.ui;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: VoiceCallPage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voicecall.ui.VoiceCallPageKt$WatchedScreen$1$1", f = "VoiceCallPage.kt", i = {}, l = {806}, m = "invokeSuspend", n = {}, s = {})
final class VoiceCallPageKt$WatchedScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ VoiceCallHolder $call;
    final /* synthetic */ boolean $live;
    final /* synthetic */ StateFlow<Bitmap> $source;
    final /* synthetic */ String $watching;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceCallPageKt$WatchedScreen$1$1(boolean z, StateFlow<Bitmap> stateFlow, VoiceCallHolder voiceCallHolder, String str, Continuation<? super VoiceCallPageKt$WatchedScreen$1$1> continuation) {
        super(2, continuation);
        this.$live = z;
        this.$source = stateFlow;
        this.$call = voiceCallHolder;
        this.$watching = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceCallPageKt$WatchedScreen$1$1(this.$live, this.$source, this.$call, this.$watching, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VoiceCallPageKt$WatchedScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$live) {
                if (this.$source != null) {
                    this.label = 1;
                    if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (Intrinsics.areEqual(this.$call.getWatching(), this.$watching)) {
            this.$call.setWatching(null);
        }
        return Unit.INSTANCE;
    }
}
