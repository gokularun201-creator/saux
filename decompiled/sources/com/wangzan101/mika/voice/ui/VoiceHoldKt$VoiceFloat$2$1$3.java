package com.wangzan101.mika.voice.ui;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.geometry.Rect;
import com.wangzan101.mika.ui.components.GlassBackdrop;
import com.wangzan101.mika.voice.HoldToTalk;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceHold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class VoiceHoldKt$VoiceFloat$2$1$3 implements Function3<AnimatedVisibilityScope, Composer, Integer, Unit> {
    final /* synthetic */ GlassBackdrop $backdrop;
    final /* synthetic */ HoldToTalk.State.Listening[] $last;
    final /* synthetic */ String $title;
    final /* synthetic */ VoiceHold $vh;

    VoiceHoldKt$VoiceFloat$2$1$3(HoldToTalk.State.Listening[] listeningArr, String str, VoiceHold voiceHold, GlassBackdrop glassBackdrop) {
        this.$last = listeningArr;
        this.$title = str;
        this.$vh = voiceHold;
        this.$backdrop = glassBackdrop;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
        invoke(animatedVisibilityScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(VoiceHold voiceHold, Rect at) {
        Intrinsics.checkNotNullParameter(at, "at");
        voiceHold.setCardAt$app_release(at);
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1854944568, i, -1, "com.wangzan101.mika.voice.ui.VoiceFloat.<anonymous>.<anonymous>.<anonymous> (VoiceHold.kt:583)");
        }
        HoldToTalk.State.Listening listening = this.$last[0];
        if (listening != null) {
            String str = this.$title;
            final VoiceHold voiceHold = this.$vh;
            GlassBackdrop glassBackdrop = this.$backdrop;
            String engine = voiceHold.getEngine();
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(voiceHold);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceHoldKt$VoiceFloat$2$1$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceHoldKt$VoiceFloat$2$1$3.invoke$lambda$2$lambda$1$lambda$0(voiceHold, (Rect) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            VoiceHoldKt.ListenCard(listening, str, engine, glassBackdrop, (Function1) objRememberedValue, composer, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
