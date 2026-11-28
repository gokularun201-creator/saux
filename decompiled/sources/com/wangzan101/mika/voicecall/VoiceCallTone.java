package com.wangzan101.mika.voicecall;

import kotlin.Metadata;

/* JADX INFO: compiled from: VoiceCallTone.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0005J8\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallTone;", "", "<init>", "()V", "TONE_MS", "", "FIRST_TONE_HZ", "SECOND_TONE_HZ", "FADE_MS", "AMPLITUDE", "", "connectTonePcm", "", "sampleRate", "synth", "", "pcm", "offsetSamples", "count", "hz", "fadeSamples", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallTone {
    public static final int $stable = 0;
    private static final double AMPLITUDE = 11468.449999999999d;
    private static final int FADE_MS = 5;
    public static final int FIRST_TONE_HZ = 720;
    public static final VoiceCallTone INSTANCE = new VoiceCallTone();
    public static final int SECOND_TONE_HZ = 960;
    public static final int TONE_MS = 65;

    private VoiceCallTone() {
    }

    public static /* synthetic */ byte[] connectTonePcm$default(VoiceCallTone voiceCallTone, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 24000;
        }
        return voiceCallTone.connectTonePcm(i);
    }

    public final byte[] connectTonePcm(int sampleRate) {
        if (sampleRate <= 0) {
            throw new IllegalArgumentException("sampleRate must be positive".toString());
        }
        int i = (sampleRate * 65) / 1000;
        int iMin = Math.min((sampleRate * 5) / 1000, i / 2);
        byte[] bArr = new byte[i * 4];
        synth(bArr, 0, i, FIRST_TONE_HZ, sampleRate, iMin);
        synth(bArr, i, i, 960, sampleRate, iMin);
        return bArr;
    }

    private final void synth(byte[] pcm, int offsetSamples, int count, int hz, int sampleRate, int fadeSamples) {
        double d;
        for (int i = 0; i < count; i++) {
            double d2 = 1.0d;
            if (fadeSamples > 0) {
                if (i < fadeSamples) {
                    d = i;
                } else if (i >= count - fadeSamples) {
                    d = (count - 1) - i;
                }
                d2 = d / ((double) fadeSamples);
            }
            int iSin = (int) (d2 * AMPLITUDE * Math.sin(((((double) hz) * 6.283185307179586d) * ((double) i)) / ((double) sampleRate)));
            int i2 = (offsetSamples + i) * 2;
            pcm[i2] = (byte) (iSin & 255);
            pcm[i2 + 1] = (byte) ((iSin >> 8) & 255);
        }
    }
}
