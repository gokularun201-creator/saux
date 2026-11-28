package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: VoiceInput.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class VoiceInput$startMigrated$hooks$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    VoiceInput$startMigrated$hooks$2(Object obj) {
        super(1, obj, SpeechSettings.class, "noteSystemAnswered", "noteSystemAnswered(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        ((SpeechSettings) this.receiver).noteSystemAnswered(str);
    }
}
