package com.wangzan101.mika.calls.briefing;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceBriefingAudioGate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0000¨\u0006\u0006"}, d2 = {"requireVoiceBriefingAudioActive", "", "stopped", "", "allowed", "Lkotlin/Function0;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceBriefingAudioGateKt {
    public static final void requireVoiceBriefingAudioActive(boolean z, Function0<Boolean> allowed) throws VoiceBriefingFailure {
        Intrinsics.checkNotNullParameter(allowed, "allowed");
        if (z) {
            throw new CancellationException("Voice briefing media stopped");
        }
        if (!allowed.invoke().booleanValue()) {
            throw new VoiceBriefingFailure("语音交代已停止，未拨号");
        }
    }
}
