package com.wangzan101.mika.cap.phone.shell;

import android.media.AudioAttributes;
import android.media.AudioTrack;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellCallAudio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ShellCallAudio$start$trackFactory$1$built$2 extends FunctionReferenceImpl implements Function1<AudioAttributes, AudioTrack.Builder> {
    ShellCallAudio$start$trackFactory$1$built$2(Object obj) {
        super(1, obj, ShellCallAudio.class, "trackBuilder", "trackBuilder(Landroid/media/AudioAttributes;)Landroid/media/AudioTrack$Builder;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final AudioTrack.Builder invoke(AudioAttributes p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((ShellCallAudio) this.receiver).trackBuilder(p0);
    }
}
