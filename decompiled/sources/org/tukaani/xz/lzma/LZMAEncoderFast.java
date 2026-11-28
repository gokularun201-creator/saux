package org.tukaani.xz.lzma;

import org.tukaani.xz.ArrayCache;
import org.tukaani.xz.LZMA2Options;
import org.tukaani.xz.lz.LZEncoder;
import org.tukaani.xz.lz.Matches;
import org.tukaani.xz.rangecoder.RangeEncoder;

/* JADX INFO: loaded from: classes5.dex */
final class LZMAEncoderFast extends LZMAEncoder {
    private static final int EXTRA_SIZE_AFTER = 272;
    private static final int EXTRA_SIZE_BEFORE = 1;
    private Matches matches;

    private boolean changePair(int i, int i2) {
        return i < (i2 >>> 7);
    }

    static int getMemoryUsage(int i, int i2, int i3) {
        return LZEncoder.getMemoryUsage(i, Math.max(i2, 1), EXTRA_SIZE_AFTER, LZMA2Options.NICE_LEN_MAX, i3);
    }

    LZMAEncoderFast(RangeEncoder rangeEncoder, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, ArrayCache arrayCache) {
        super(rangeEncoder, LZEncoder.getInstance(i4, Math.max(i5, 1), EXTRA_SIZE_AFTER, i6, LZMA2Options.NICE_LEN_MAX, i7, i8, arrayCache), i, i2, i3, i4, i6);
        this.matches = null;
    }

    @Override // org.tukaani.xz.lzma.LZMAEncoder
    int getNextSymbol() {
        int i;
        int i2;
        int i3;
        if (this.readAhead == -1) {
            this.matches = getMatches();
        }
        this.back = -1;
        int iMin = Math.min(this.lz.getAvail(), LZMA2Options.NICE_LEN_MAX);
        if (iMin < 2) {
            return 1;
        }
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < 4; i6++) {
            int matchLen = this.lz.getMatchLen(this.reps[i6], iMin);
            if (matchLen >= 2) {
                if (matchLen >= this.niceLen) {
                    this.back = i6;
                    skip(matchLen - 1);
                    return matchLen;
                }
                if (matchLen > i4) {
                    i5 = i6;
                    i4 = matchLen;
                }
            }
        }
        if (this.matches.count > 0) {
            i = this.matches.len[this.matches.count - 1];
            i2 = this.matches.dist[this.matches.count - 1];
            if (i >= this.niceLen) {
                this.back = i2 + 4;
                skip(i - 1);
                return i;
            }
            while (this.matches.count > 1 && i == this.matches.len[this.matches.count - 2] + 1 && changePair(this.matches.dist[this.matches.count - 2], i2)) {
                this.matches.count--;
                i = this.matches.len[this.matches.count - 1];
                i2 = this.matches.dist[this.matches.count - 1];
            }
            if (i == 2 && i2 >= 128) {
                i = 1;
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i4 >= 2 && (i4 + 1 >= i || ((i4 + 2 >= i && i2 >= 512) || (i4 + 3 >= i && i2 >= 32768)))) {
            this.back = i5;
            skip(i4 - 1);
            return i4;
        }
        if (i < 2 || iMin <= 2) {
            return 1;
        }
        Matches matches = getMatches();
        this.matches = matches;
        if (matches.count > 0) {
            int i7 = this.matches.len[this.matches.count - 1];
            int i8 = this.matches.dist[this.matches.count - 1];
            if ((i7 >= i && i8 < i2) || ((i7 == (i3 = i + 1) && !changePair(i2, i8)) || i7 > i3 || (i7 + 1 >= i && i >= 3 && changePair(i8, i2)))) {
                return 1;
            }
        }
        int iMax = Math.max(i - 1, 2);
        for (int i9 = 0; i9 < 4; i9++) {
            if (this.lz.getMatchLen(this.reps[i9], iMax) == iMax) {
                return 1;
            }
        }
        this.back = i2 + 4;
        skip(i - 2);
        return i;
    }
}
