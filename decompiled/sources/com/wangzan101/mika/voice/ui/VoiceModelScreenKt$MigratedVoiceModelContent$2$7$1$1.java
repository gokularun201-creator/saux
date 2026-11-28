package com.wangzan101.mika.voice.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.model.TtsModel;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.VoiceSettingsState;
import com.wangzan101.mika.voice.VoicePlayer;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VoiceModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceModelScreenKt$MigratedVoiceModelContent$2$7$1$1", f = "VoiceModelScreen.kt", i = {}, l = {336}, m = "invokeSuspend", n = {}, s = {})
final class VoiceModelScreenKt$MigratedVoiceModelContent$2$7$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TtsModel $model;
    final /* synthetic */ VoicePlayer $player;
    final /* synthetic */ State<VoiceSettingsState> $state$delegate;
    final /* synthetic */ MutableState<String> $test$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceModelScreenKt$MigratedVoiceModelContent$2$7$1$1(VoicePlayer voicePlayer, TtsModel ttsModel, MutableState<String> mutableState, State<VoiceSettingsState> state, Continuation<? super VoiceModelScreenKt$MigratedVoiceModelContent$2$7$1$1> continuation) {
        super(2, continuation);
        this.$player = voicePlayer;
        this.$model = ttsModel;
        this.$test$delegate = mutableState;
        this.$state$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceModelScreenKt$MigratedVoiceModelContent$2$7$1$1(this.$player, this.$model, this.$test$delegate, this.$state$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VoiceModelScreenKt$MigratedVoiceModelContent$2$7$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VoiceModelScreenKt.MigratedVoiceModelContent$lambda$32(this.$test$delegate, UiTextKt.tr(R.string.voice_testing, new Object[0]));
                VoicePlayer voicePlayer = this.$player;
                TtsModel ttsModel = this.$model;
                String voice = VoiceModelScreenKt.MigratedVoiceModelContent$lambda$20(this.$state$delegate).getVoice();
                if (StringsKt.isBlank(voice)) {
                    voice = null;
                }
                TtsRequest ttsRequest = new TtsRequest("你好，我是 Mika。这是一段声音测试。", voice, Boxing.boxFloat(VoiceModelScreenKt.MigratedVoiceModelContent$lambda$20(this.$state$delegate).getSpeed()), "wav");
                boolean streaming = VoiceModelScreenKt.MigratedVoiceModelContent$lambda$20(this.$state$delegate).getStreaming();
                final MutableState<String> mutableState = this.$test$delegate;
                this.label = 1;
                Object objPlay = voicePlayer.play(ttsModel, ttsRequest, streaming, new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceModelScreenKt$MigratedVoiceModelContent$2$7$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceModelScreenKt$MigratedVoiceModelContent$2$7$1$1.invokeSuspend$lambda$1(mutableState);
                    }
                }, this);
                this = objPlay;
                if (objPlay == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this = this;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            MutableState<String> mutableState2 = this.$test$delegate;
            int i2 = R.string.voice_test_failed;
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            VoiceModelScreenKt.MigratedVoiceModelContent$lambda$32(mutableState2, UiTextKt.tr(i2, message));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(MutableState mutableState) {
        VoiceModelScreenKt.MigratedVoiceModelContent$lambda$32(mutableState, UiTextKt.tr(R.string.voice_test_ok, new Object[0]));
        return Unit.INSTANCE;
    }
}
