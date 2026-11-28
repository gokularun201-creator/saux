package com.wangzan101.mika.voice.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.voice.LiveAsrProtocol;
import com.wangzan101.mika.voice.SpeechOptions;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: SpeechModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelScreen$probeThen$1", f = "SpeechModelScreen.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
final class SpeechModelScreenKt$SpeechModelScreen$probeThen$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<String, String> $headers;
    final /* synthetic */ MutableState<LiveProbeUi> $liveProbe$delegate;
    final /* synthetic */ LiveAsrProtocol $protocol;
    final /* synthetic */ Function0<Unit> $save;
    final /* synthetic */ String $url;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpeechModelScreenKt$SpeechModelScreen$probeThen$1(Function0<Unit> function0, LiveAsrProtocol liveAsrProtocol, String str, Map<String, String> map, MutableState<LiveProbeUi> mutableState, Continuation<? super SpeechModelScreenKt$SpeechModelScreen$probeThen$1> continuation) {
        super(2, continuation);
        this.$save = function0;
        this.$protocol = liveAsrProtocol;
        this.$url = str;
        this.$headers = map;
        this.$liveProbe$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpeechModelScreenKt$SpeechModelScreen$probeThen$1(this.$save, this.$protocol, this.$url, this.$headers, this.$liveProbe$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SpeechModelScreenKt$SpeechModelScreen$probeThen$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LiveProbeUi liveProbeUi;
        Object objM9749constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new SpeechModelScreenKt$SpeechModelScreen$probeThen$1$error$1(this.$protocol, this.$url, this.$headers, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Throwable th = (Throwable) obj;
        MutableState<LiveProbeUi> mutableState = this.$liveProbe$delegate;
        if (th == null) {
            Function0<Unit> function0 = this.$save;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(function0.invoke());
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            liveProbeUi = Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null ? new LiveProbeUi(false, UiTextKt.tr(R.string.speech_doubao_save_failed, new Object[0]), 1, null) : new LiveProbeUi(false, null, 3, null);
        } else {
            liveProbeUi = new LiveProbeUi(false, SpeechOptions.INSTANCE.probeFailure(th), 1, null);
        }
        mutableState.setValue(liveProbeUi);
        return Unit.INSTANCE;
    }
}
