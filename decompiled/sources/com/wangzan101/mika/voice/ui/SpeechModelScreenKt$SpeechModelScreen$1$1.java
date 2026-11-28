package com.wangzan101.mika.voice.ui;

import androidx.compose.runtime.State;
import com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt;
import com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt;
import com.wangzan101.mika.settings.ui.models.ModelSetupUi;
import com.wangzan101.mika.settings.ui.models.ModelSetupViewModel;
import kotlin.Metadata;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelScreen$1$1", f = "SpeechModelScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SpeechModelScreenKt$SpeechModelScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<ModelSetupUi> $ui$delegate;
    final /* synthetic */ ModelSetupViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpeechModelScreenKt$SpeechModelScreen$1$1(ModelSetupViewModel modelSetupViewModel, State<ModelSetupUi> state, Continuation<? super SpeechModelScreenKt$SpeechModelScreen$1$1> continuation) {
        super(2, continuation);
        this.$vm = modelSetupViewModel;
        this.$ui$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpeechModelScreenKt$SpeechModelScreen$1$1(this.$vm, this.$ui$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SpeechModelScreenKt$SpeechModelScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (SpeechModelScreenKt.SpeechModelScreen$lambda$25(this.$ui$delegate).getSttCatalog() == null) {
                ModelSetupProviderOpsKt.ensureListed(this.$vm);
            }
            ModelSetupPickOpsKt.clearSpeechProbe(this.$vm);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
