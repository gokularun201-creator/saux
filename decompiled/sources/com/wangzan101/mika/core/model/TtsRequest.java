package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TtsModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J:\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/model/TtsRequest;", "", "text", "", "voice", "speed", "", "format", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getVoice", "getSpeed", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getFormat", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)Lcom/wangzan101/mika/core/model/TtsRequest;", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TtsRequest {
    private final String format;
    private final Float speed;
    private final String text;
    private final String voice;

    public static /* synthetic */ TtsRequest copy$default(TtsRequest ttsRequest, String str, String str2, Float f, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ttsRequest.text;
        }
        if ((i & 2) != 0) {
            str2 = ttsRequest.voice;
        }
        if ((i & 4) != 0) {
            f = ttsRequest.speed;
        }
        if ((i & 8) != 0) {
            str3 = ttsRequest.format;
        }
        return ttsRequest.copy(str, str2, f, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVoice() {
        return this.voice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFormat() {
        return this.format;
    }

    public final TtsRequest copy(String text, String voice, Float speed, String format) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(format, "format");
        return new TtsRequest(text, voice, speed, format);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TtsRequest)) {
            return false;
        }
        TtsRequest ttsRequest = (TtsRequest) other;
        return Intrinsics.areEqual(this.text, ttsRequest.text) && Intrinsics.areEqual(this.voice, ttsRequest.voice) && Intrinsics.areEqual((Object) this.speed, (Object) ttsRequest.speed) && Intrinsics.areEqual(this.format, ttsRequest.format);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.voice;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Float f = this.speed;
        return ((iHashCode2 + (f != null ? f.hashCode() : 0)) * 31) + this.format.hashCode();
    }

    public String toString() {
        return "TtsRequest(text=" + this.text + ", voice=" + this.voice + ", speed=" + this.speed + ", format=" + this.format + ")";
    }

    public TtsRequest(String text, String str, Float f, String format) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(format, "format");
        this.text = text;
        this.voice = str;
        this.speed = f;
        this.format = format;
    }

    public final String getText() {
        return this.text;
    }

    public final String getVoice() {
        return this.voice;
    }

    public final Float getSpeed() {
        return this.speed;
    }

    public /* synthetic */ TtsRequest(String str, String str2, Float f, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : f, (i & 8) != 0 ? "wav" : str3);
    }

    public final String getFormat() {
        return this.format;
    }
}
