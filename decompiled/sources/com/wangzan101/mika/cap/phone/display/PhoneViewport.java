package com.wangzan101.mika.cap.phone.display;

import kotlin.Metadata;

/* JADX INFO: compiled from: PhoneViewport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/cap/phone/display/PhoneViewport;", "", "width", "", "height", "dpi", "<init>", "(III)V", "getWidth", "()I", "getHeight", "getDpi", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhoneViewport {
    public static final int $stable = 0;
    private final int dpi;
    private final int height;
    private final int width;

    public static /* synthetic */ PhoneViewport copy$default(PhoneViewport phoneViewport, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = phoneViewport.width;
        }
        if ((i4 & 2) != 0) {
            i2 = phoneViewport.height;
        }
        if ((i4 & 4) != 0) {
            i3 = phoneViewport.dpi;
        }
        return phoneViewport.copy(i, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDpi() {
        return this.dpi;
    }

    public final PhoneViewport copy(int width, int height, int dpi) {
        return new PhoneViewport(width, height, dpi);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneViewport)) {
            return false;
        }
        PhoneViewport phoneViewport = (PhoneViewport) other;
        return this.width == phoneViewport.width && this.height == phoneViewport.height && this.dpi == phoneViewport.dpi;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.dpi);
    }

    public String toString() {
        return "PhoneViewport(width=" + this.width + ", height=" + this.height + ", dpi=" + this.dpi + ")";
    }

    public PhoneViewport(int i, int i2, int i3) {
        this.width = i;
        this.height = i2;
        this.dpi = i3;
    }

    public final int getDpi() {
        return this.dpi;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }
}
