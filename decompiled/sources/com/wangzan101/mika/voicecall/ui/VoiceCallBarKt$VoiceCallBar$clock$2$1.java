package com.wangzan101.mika.voicecall.ui;

import androidx.compose.runtime.ProduceStateScope;
import com.wangzan101.mika.chat.ui.ChatCopy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: VoiceCallBar.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voicecall.ui.VoiceCallBarKt$VoiceCallBar$clock$2$1", f = "VoiceCallBar.kt", i = {0}, l = {55}, m = "invokeSuspend", n = {"$this$produceState"}, s = {"L$0"})
final class VoiceCallBarKt$VoiceCallBar$clock$2$1 extends SuspendLambda implements Function2<ProduceStateScope<String>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Long $startedAt;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceCallBarKt$VoiceCallBar$clock$2$1(Long l, Continuation<? super VoiceCallBarKt$VoiceCallBar$clock$2$1> continuation) {
        super(2, continuation);
        this.$startedAt = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VoiceCallBarKt$VoiceCallBar$clock$2$1 voiceCallBarKt$VoiceCallBar$clock$2$1 = new VoiceCallBarKt$VoiceCallBar$clock$2$1(this.$startedAt, continuation);
        voiceCallBarKt$VoiceCallBar$clock$2$1.L$0 = obj;
        return voiceCallBarKt$VoiceCallBar$clock$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<String> produceStateScope, Continuation<? super Unit> continuation) {
        return ((VoiceCallBarKt$VoiceCallBar$clock$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProduceStateScope produceStateScope2 = (ProduceStateScope) this.L$0;
            if (this.$startedAt == null) {
                return Unit.INSTANCE;
            }
            produceStateScope = produceStateScope2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            produceStateScope = (ProduceStateScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        do {
            produceStateScope.setValue(ChatCopy.INSTANCE.clock(System.currentTimeMillis() - this.$startedAt.longValue()));
            this.L$0 = produceStateScope;
            this.label = 1;
        } while (DelayKt.delay(500L, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
