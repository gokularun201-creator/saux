package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VolcRealtimeClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class VolcRealtimeSession$playbackTruncation$1 extends FunctionReferenceImpl implements Function3<String, Integer, Integer, Boolean> {
    VolcRealtimeSession$playbackTruncation$1(Object obj) {
        super(3, obj, VolcRealtimeSession.class, "truncateAudio", "truncateAudio(Ljava/lang/String;II)Z", 0);
    }

    public final Boolean invoke(String p0, int i, int i2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((VolcRealtimeSession) this.receiver).truncateAudio(p0, i, i2));
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Boolean invoke(String str, Integer num, Integer num2) {
        return invoke(str, num.intValue(), num2.intValue());
    }
}
