package com.wangzan101.mika.voicecall.ui;

import kotlin.Metadata;
import org.apache.commons.compress.compressors.CompressorStreamFactory;

/* JADX INFO: compiled from: VoiceCallBall.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/voicecall/ui/Dot;", "", "x", "", "y", CompressorStreamFactory.Z, "theta", "orbit", "", "orbitAngle", "<init>", "(FFFFIF)V", "getX", "()F", "getY", "getZ", "getTheta", "getOrbit", "()I", "getOrbitAngle", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class Dot {
    private final int orbit;
    private final float orbitAngle;
    private final float theta;
    private final float x;
    private final float y;
    private final float z;

    public Dot(float f, float f2, float f3, float f4, int i, float f5) {
        this.x = f;
        this.y = f2;
        this.z = f3;
        this.theta = f4;
        this.orbit = i;
        this.orbitAngle = f5;
    }

    public final int getOrbit() {
        return this.orbit;
    }

    public final float getOrbitAngle() {
        return this.orbitAngle;
    }

    public final float getTheta() {
        return this.theta;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final float getZ() {
        return this.z;
    }
}
