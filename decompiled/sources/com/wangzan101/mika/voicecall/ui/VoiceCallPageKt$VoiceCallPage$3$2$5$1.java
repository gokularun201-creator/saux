package com.wangzan101.mika.voicecall.ui;

import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.voicecall.VoiceCallSession;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: VoiceCallPage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class VoiceCallPageKt$VoiceCallPage$3$2$5$1 extends FunctionReferenceImpl implements Function0<Unit> {
    VoiceCallPageKt$VoiceCallPage$3$2$5$1(Object obj) {
        super(0, obj, VoiceCallSession.class, ConversationCall.END_HANGUP, "hangup()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((VoiceCallSession) this.receiver).hangup();
    }
}
