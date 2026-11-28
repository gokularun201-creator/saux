package com.wangzan101.mika.voice.vendors;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VendorTts.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/vendors/PcmAudio;", "", "pcm", "", "sampleRate", "", "<init>", "([BI)V", "getPcm", "()[B", "getSampleRate", "()I", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PcmAudio {
    public static final int $stable = 8;
    private final byte[] pcm;
    private final int sampleRate;

    public PcmAudio(byte[] pcm, int i) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        this.pcm = pcm;
        this.sampleRate = i;
    }

    public final byte[] getPcm() {
        return this.pcm;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }
}
