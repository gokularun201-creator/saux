package com.wangzan101.mika.voice.ui;

import com.wangzan101.mika.voice.LiveAsrKt;
import com.wangzan101.mika.voice.LiveAsrProtocol;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SpeechModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelScreen$probeThen$1$error$1", f = "SpeechModelScreen.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
final class SpeechModelScreenKt$SpeechModelScreen$probeThen$1$error$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Throwable>, Object> {
    final /* synthetic */ Map<String, String> $headers;
    final /* synthetic */ LiveAsrProtocol $protocol;
    final /* synthetic */ String $url;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpeechModelScreenKt$SpeechModelScreen$probeThen$1$error$1(LiveAsrProtocol liveAsrProtocol, String str, Map<String, String> map, Continuation<? super SpeechModelScreenKt$SpeechModelScreen$probeThen$1$error$1> continuation) {
        super(2, continuation);
        this.$protocol = liveAsrProtocol;
        this.$url = str;
        this.$headers = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SpeechModelScreenKt$SpeechModelScreen$probeThen$1$error$1 speechModelScreenKt$SpeechModelScreen$probeThen$1$error$1 = new SpeechModelScreenKt$SpeechModelScreen$probeThen$1$error$1(this.$protocol, this.$url, this.$headers, continuation);
        speechModelScreenKt$SpeechModelScreen$probeThen$1$error$1.L$0 = obj;
        return speechModelScreenKt$SpeechModelScreen$probeThen$1$error$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Throwable> continuation) {
        return ((SpeechModelScreenKt$SpeechModelScreen$probeThen$1$error$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LiveAsrProtocol liveAsrProtocol = this.$protocol;
                String str = this.$url;
                Map<String, String> map = this.$headers;
                Result.Companion companion = Result.INSTANCE;
                SpeechModelScreenKt$SpeechModelScreen$probeThen$1$error$1$1$1 speechModelScreenKt$SpeechModelScreen$probeThen$1$error$1$1$1 = new SpeechModelScreenKt$SpeechModelScreen$probeThen$1$error$1$1$1(str, map, null);
                this.label = 1;
                if (LiveAsrKt.probeLiveAsr$default(liveAsrProtocol, speechModelScreenKt$SpeechModelScreen$probeThen$1$error$1$1$1, 0L, this, 4, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
    }
}
