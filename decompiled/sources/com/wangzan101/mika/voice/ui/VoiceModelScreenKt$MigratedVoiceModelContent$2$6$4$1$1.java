package com.wangzan101.mika.voice.ui;

import com.wangzan101.mika.settings.VoiceSettings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: VoiceModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class VoiceModelScreenKt$MigratedVoiceModelContent$2$6$4$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    VoiceModelScreenKt$MigratedVoiceModelContent$2$6$4$1$1(Object obj) {
        super(1, obj, VoiceSettings.class, "setAskBeforeSave", "setAskBeforeSave(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ((VoiceSettings) this.receiver).setAskBeforeSave(z);
    }
}
