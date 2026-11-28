package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TtsModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/model/TtsAudioPart;", "", "Pcm", "Complete", "Lcom/wangzan101/mika/core/model/TtsAudioPart$Complete;", "Lcom/wangzan101/mika/core/model/TtsAudioPart$Pcm;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TtsAudioPart {

    /* JADX INFO: compiled from: TtsModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/model/TtsAudioPart$Pcm;", "Lcom/wangzan101/mika/core/model/TtsAudioPart;", "bytes", "", "sampleRate", "", "channels", "<init>", "([BII)V", "getBytes", "()[B", "getSampleRate", "()I", "getChannels", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Pcm implements TtsAudioPart {
        private final byte[] bytes;
        private final int channels;
        private final int sampleRate;

        public static /* synthetic */ Pcm copy$default(Pcm pcm, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                bArr = pcm.bytes;
            }
            if ((i3 & 2) != 0) {
                i = pcm.sampleRate;
            }
            if ((i3 & 4) != 0) {
                i2 = pcm.channels;
            }
            return pcm.copy(bArr, i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getBytes() {
            return this.bytes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSampleRate() {
            return this.sampleRate;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getChannels() {
            return this.channels;
        }

        public final Pcm copy(byte[] bytes, int sampleRate, int channels) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            return new Pcm(bytes, sampleRate, channels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pcm)) {
                return false;
            }
            Pcm pcm = (Pcm) other;
            return Intrinsics.areEqual(this.bytes, pcm.bytes) && this.sampleRate == pcm.sampleRate && this.channels == pcm.channels;
        }

        public int hashCode() {
            return (((Arrays.hashCode(this.bytes) * 31) + Integer.hashCode(this.sampleRate)) * 31) + Integer.hashCode(this.channels);
        }

        public String toString() {
            return "Pcm(bytes=" + Arrays.toString(this.bytes) + ", sampleRate=" + this.sampleRate + ", channels=" + this.channels + ")";
        }

        public Pcm(byte[] bytes, int i, int i2) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            this.bytes = bytes;
            this.sampleRate = i;
            this.channels = i2;
        }

        public final byte[] getBytes() {
            return this.bytes;
        }

        public final int getChannels() {
            return this.channels;
        }

        public final int getSampleRate() {
            return this.sampleRate;
        }
    }

    /* JADX INFO: compiled from: TtsModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/model/TtsAudioPart$Complete;", "Lcom/wangzan101/mika/core/model/TtsAudioPart;", "response", "Lcom/wangzan101/mika/core/model/TtsResponse;", "<init>", "(Lcom/wangzan101/mika/core/model/TtsResponse;)V", "getResponse", "()Lcom/wangzan101/mika/core/model/TtsResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Complete implements TtsAudioPart {
        private final TtsResponse response;

        public static /* synthetic */ Complete copy$default(Complete complete, TtsResponse ttsResponse, int i, Object obj) {
            if ((i & 1) != 0) {
                ttsResponse = complete.response;
            }
            return complete.copy(ttsResponse);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TtsResponse getResponse() {
            return this.response;
        }

        public final Complete copy(TtsResponse response) {
            Intrinsics.checkNotNullParameter(response, "response");
            return new Complete(response);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.response, ((Complete) other).response);
        }

        public int hashCode() {
            return this.response.hashCode();
        }

        public String toString() {
            return "Complete(response=" + this.response + ")";
        }

        public Complete(TtsResponse response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.response = response;
        }

        public final TtsResponse getResponse() {
            return this.response;
        }
    }
}
