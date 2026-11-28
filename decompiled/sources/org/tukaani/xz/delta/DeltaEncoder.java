package org.tukaani.xz.delta;

/* JADX INFO: loaded from: classes5.dex */
public class DeltaEncoder extends DeltaCoder {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    public DeltaEncoder(int i) {
        super(i);
    }

    public void encode(byte[] bArr, int i, int i2, byte[] bArr2) {
        int iMin = Math.min(i2, this.distance);
        int i3 = 0;
        while (i3 < iMin) {
            bArr2[i3] = (byte) (bArr[i + i3] - this.history[i3]);
            i3++;
        }
        if (i2 >= this.distance) {
            System.arraycopy(bArr, (i + i2) - this.distance, this.history, 0, this.distance);
        } else {
            System.arraycopy(this.history, i3, this.history, 0, this.distance - i3);
            System.arraycopy(bArr, i, this.history, this.distance - i3, i2);
        }
        while (i3 < i2) {
            int i4 = i + i3;
            bArr2[i3] = (byte) (bArr[i4] - bArr[i4 - this.distance]);
            i3++;
        }
    }
}
