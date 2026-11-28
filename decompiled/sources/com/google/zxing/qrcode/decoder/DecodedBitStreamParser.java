package com.google.zxing.qrcode.decoder;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitSource;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.StringUtils;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class DecodedBitStreamParser {
    private static final char[] ALPHANUMERIC_CHARS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();
    private static final int GB2312_SUBSET = 1;

    private DecodedBitStreamParser() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:48:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0104  */
    /* JADX WARN: Code duplicated, block: B:51:0x0107  */
    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    /* JADX WARN: Code duplicated, block: B:55:0x0116  */
    /* JADX WARN: Code duplicated, block: B:58:0x011a  */
    /* JADX WARN: Code duplicated, block: B:61:0x012b A[LOOP:0: B:64:0x0022->B:61:0x012b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v5 */
    static DecoderResult decode(byte[] bArr, Version version, ErrorCorrectionLevel errorCorrectionLevel, Map<DecodeHintType, ?> map) throws FormatException {
        Mode modeForBits;
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        ?? r13;
        int i2;
        int i3;
        ArrayList arrayList;
        BitSource bitSource = new BitSource(bArr);
        StringBuilder sb = new StringBuilder(50);
        int i4 = 1;
        ArrayList arrayList2 = new ArrayList(1);
        boolean z5 = 0;
        boolean z6 = false;
        boolean z7 = false;
        int i5 = -1;
        int bits = -1;
        CharacterSetECI characterSetECIByValue = null;
        while (true) {
            try {
                int i6 = 4;
                if (bitSource.available() < 4) {
                    modeForBits = Mode.TERMINATOR;
                } else {
                    modeForBits = Mode.forBits(bitSource.readBits(4));
                }
                Mode mode = modeForBits;
                int i7 = 2;
                int i8 = 3;
                switch (mode) {
                    case TERMINATOR:
                        i8 = 3;
                        i7 = 2;
                        i6 = 4;
                        r13 = z5;
                        z4 = z6;
                        z3 = z7;
                        if (mode == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z4) {
                                    i2 = i6;
                                } else if (z3) {
                                    i3 = 6;
                                    i2 = i3;
                                } else {
                                    i2 = i7;
                                }
                            } else if (z4) {
                                i2 = i8;
                            } else if (z3) {
                                i3 = 5;
                                i2 = i3;
                            } else {
                                i2 = 1;
                            }
                            String string = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            return new DecoderResult(bArr, string, arrayList, errorCorrectionLevel != null ? errorCorrectionLevel.toString() : null, i5, bits, i2);
                        }
                        i4 = 1;
                        z5 = r13;
                        z6 = z4;
                        z7 = z3;
                        break;
                    case FNC1_FIRST_POSITION:
                        int i9 = i4;
                        z = i9 == true ? 1 : 0;
                        i = i9;
                        z2 = z7;
                        r13 = i;
                        z4 = z;
                        z3 = z2;
                        if (mode == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z4) {
                                    i2 = i6;
                                } else if (z3) {
                                    i3 = 6;
                                    i2 = i3;
                                } else {
                                    i2 = i7;
                                }
                            } else if (z4) {
                                i2 = i8;
                            } else if (z3) {
                                i3 = 5;
                                i2 = i3;
                            } else {
                                i2 = 1;
                            }
                            String string2 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            return new DecoderResult(bArr, string2, arrayList, errorCorrectionLevel != null ? errorCorrectionLevel.toString() : null, i5, bits, i2);
                        }
                        i4 = 1;
                        z5 = r13;
                        z6 = z4;
                        z7 = z3;
                        break;
                    case FNC1_SECOND_POSITION:
                        int i10 = i4;
                        z2 = i10 == true ? 1 : 0;
                        i = i10;
                        z = z6;
                        r13 = i;
                        z4 = z;
                        z3 = z2;
                        if (mode == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z4) {
                                    i2 = i6;
                                } else if (z3) {
                                    i3 = 6;
                                    i2 = i3;
                                } else {
                                    i2 = i7;
                                }
                            } else if (z4) {
                                i2 = i8;
                            } else if (z3) {
                                i3 = 5;
                                i2 = i3;
                            } else {
                                i2 = 1;
                            }
                            String string3 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            return new DecoderResult(bArr, string3, arrayList, errorCorrectionLevel != null ? errorCorrectionLevel.toString() : null, i5, bits, i2);
                        }
                        i4 = 1;
                        z5 = r13;
                        z6 = z4;
                        z7 = z3;
                        break;
                    case STRUCTURED_APPEND:
                        if (bitSource.available() < 16) {
                            throw FormatException.getFormatInstance();
                        }
                        int bits2 = bitSource.readBits(8);
                        bits = bitSource.readBits(8);
                        i5 = bits2;
                        i8 = 3;
                        i7 = 2;
                        i6 = 4;
                        r13 = z5;
                        z4 = z6;
                        z3 = z7;
                        if (mode == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z4) {
                                    i2 = i6;
                                } else if (z3) {
                                    i3 = 6;
                                    i2 = i3;
                                } else {
                                    i2 = i7;
                                }
                            } else if (z4) {
                                i2 = i8;
                            } else if (z3) {
                                i3 = 5;
                                i2 = i3;
                            } else {
                                i2 = 1;
                            }
                            String string4 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            return new DecoderResult(bArr, string4, arrayList, errorCorrectionLevel != null ? errorCorrectionLevel.toString() : null, i5, bits, i2);
                        }
                        i4 = 1;
                        z5 = r13;
                        z6 = z4;
                        z7 = z3;
                        break;
                        break;
                    case ECI:
                        characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(parseECIValue(bitSource));
                        if (characterSetECIByValue == null) {
                            throw FormatException.getFormatInstance();
                        }
                        i8 = 3;
                        i7 = 2;
                        i6 = 4;
                        r13 = z5;
                        z4 = z6;
                        z3 = z7;
                        if (mode == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z4) {
                                    i2 = i6;
                                } else if (z3) {
                                    i3 = 6;
                                    i2 = i3;
                                } else {
                                    i2 = i7;
                                }
                            } else if (z4) {
                                i2 = i8;
                            } else if (z3) {
                                i3 = 5;
                                i2 = i3;
                            } else {
                                i2 = 1;
                            }
                            String string5 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            return new DecoderResult(bArr, string5, arrayList, errorCorrectionLevel != null ? errorCorrectionLevel.toString() : null, i5, bits, i2);
                        }
                        i4 = 1;
                        z5 = r13;
                        z6 = z4;
                        z7 = z3;
                        break;
                    case HANZI:
                        int bits3 = bitSource.readBits(4);
                        int bits4 = bitSource.readBits(mode.getCharacterCountBits(version));
                        if (bits3 == i4) {
                            decodeHanziSegment(bitSource, sb, bits4);
                        }
                        i8 = 3;
                        i7 = 2;
                        i6 = 4;
                        r13 = z5;
                        z4 = z6;
                        z3 = z7;
                        if (mode == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z4) {
                                    i2 = i6;
                                } else if (z3) {
                                    i3 = 6;
                                    i2 = i3;
                                } else {
                                    i2 = i7;
                                }
                            } else if (z4) {
                                i2 = i8;
                            } else if (z3) {
                                i3 = 5;
                                i2 = i3;
                            } else {
                                i2 = 1;
                            }
                            String string6 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            return new DecoderResult(bArr, string6, arrayList, errorCorrectionLevel != null ? errorCorrectionLevel.toString() : null, i5, bits, i2);
                        }
                        i4 = 1;
                        z5 = r13;
                        z6 = z4;
                        z7 = z3;
                        break;
                    default:
                        int bits5 = bitSource.readBits(mode.getCharacterCountBits(version));
                        int i11 = AnonymousClass1.$SwitchMap$com$google$zxing$qrcode$decoder$Mode[mode.ordinal()];
                        if (i11 == i4) {
                            i8 = 3;
                            i7 = 2;
                            i6 = 4;
                            decodeNumericSegment(bitSource, sb, bits5);
                            r13 = z5;
                            z4 = z6;
                            z3 = z7;
                        } else if (i11 == 2) {
                            i8 = 3;
                            i7 = 2;
                            i6 = 4;
                            decodeAlphanumericSegment(bitSource, sb, bits5, z5);
                            r13 = z5;
                            z4 = z6;
                            z3 = z7;
                        } else if (i11 == 3) {
                            i8 = 3;
                            i7 = 2;
                            i6 = 4;
                            decodeByteSegment(bitSource, sb, bits5, characterSetECIByValue, arrayList2, map);
                            r13 = z5;
                            z4 = z6;
                            z3 = z7;
                        } else if (i11 == 4) {
                            decodeKanjiSegment(bitSource, sb, bits5);
                            i8 = 3;
                            i7 = 2;
                            i6 = 4;
                            r13 = z5;
                            z4 = z6;
                            z3 = z7;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                        if (mode == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z4) {
                                    i2 = i6;
                                } else if (z3) {
                                    i3 = 6;
                                    i2 = i3;
                                } else {
                                    i2 = i7;
                                }
                            } else if (z4) {
                                i2 = i8;
                            } else if (z3) {
                                i3 = 5;
                                i2 = i3;
                            } else {
                                i2 = 1;
                            }
                            String string7 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            return new DecoderResult(bArr, string7, arrayList, errorCorrectionLevel != null ? errorCorrectionLevel.toString() : null, i5, bits, i2);
                        }
                        i4 = 1;
                        z5 = r13;
                        z6 = z4;
                        z7 = z3;
                        break;
                }
            } catch (IllegalArgumentException unused) {
                throw FormatException.getFormatInstance();
            }
        }
    }

    private static void decodeHanziSegment(BitSource bitSource, StringBuilder sb, int i) throws FormatException {
        if (StringUtils.GB2312_CHARSET == null) {
            throw FormatException.getFormatInstance();
        }
        if (i * 13 > bitSource.available()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int bits = bitSource.readBits(13);
            int i3 = (bits % 96) | ((bits / 96) << 8);
            int i4 = i3 + (i3 < 2560 ? 41377 : 42657);
            bArr[i2] = (byte) ((i4 >> 8) & 255);
            bArr[i2 + 1] = (byte) (i4 & 255);
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, StringUtils.GB2312_CHARSET));
    }

    private static void decodeKanjiSegment(BitSource bitSource, StringBuilder sb, int i) throws FormatException {
        if (StringUtils.SHIFT_JIS_CHARSET == null) {
            throw FormatException.getFormatInstance();
        }
        if (i * 13 > bitSource.available()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int bits = bitSource.readBits(13);
            int i3 = (bits % 192) | ((bits / 192) << 8);
            int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
            bArr[i2] = (byte) (i4 >> 8);
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, StringUtils.SHIFT_JIS_CHARSET));
    }

    private static void decodeByteSegment(BitSource bitSource, StringBuilder sb, int i, CharacterSetECI characterSetECI, Collection<byte[]> collection, Map<DecodeHintType, ?> map) throws FormatException {
        Charset charset;
        if (i * 8 > bitSource.available()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) bitSource.readBits(8);
        }
        if (characterSetECI == null) {
            charset = StringUtils.guessCharset(bArr, map);
        } else {
            charset = characterSetECI.getCharset();
        }
        sb.append(new String(bArr, charset));
        collection.add(bArr);
    }

    private static char toAlphaNumericChar(int i) throws FormatException {
        char[] cArr = ALPHANUMERIC_CHARS;
        if (i >= cArr.length) {
            throw FormatException.getFormatInstance();
        }
        return cArr[i];
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    private static void decodeAlphanumericSegment(BitSource bitSource, StringBuilder sb, int i, boolean z) throws FormatException {
        while (i > 1) {
            if (bitSource.available() < 11) {
                throw FormatException.getFormatInstance();
            }
            int bits = bitSource.readBits(11);
            sb.append(toAlphaNumericChar(bits / 45));
            sb.append(toAlphaNumericChar(bits % 45));
            i -= 2;
        }
        if (i == 1) {
            if (bitSource.available() < 6) {
                throw FormatException.getFormatInstance();
            }
            sb.append(toAlphaNumericChar(bitSource.readBits(6)));
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        } else {
                            sb.setCharAt(length, (char) 29);
                        }
                    } else {
                        sb.setCharAt(length, (char) 29);
                    }
                }
            }
        }
    }

    private static void decodeNumericSegment(BitSource bitSource, StringBuilder sb, int i) throws FormatException {
        while (i >= 3) {
            if (bitSource.available() < 10) {
                throw FormatException.getFormatInstance();
            }
            int bits = bitSource.readBits(10);
            if (bits >= 1000) {
                throw FormatException.getFormatInstance();
            }
            sb.append(toAlphaNumericChar(bits / 100));
            sb.append(toAlphaNumericChar((bits / 10) % 10));
            sb.append(toAlphaNumericChar(bits % 10));
            i -= 3;
        }
        if (i == 2) {
            if (bitSource.available() < 7) {
                throw FormatException.getFormatInstance();
            }
            int bits2 = bitSource.readBits(7);
            if (bits2 >= 100) {
                throw FormatException.getFormatInstance();
            }
            sb.append(toAlphaNumericChar(bits2 / 10));
            sb.append(toAlphaNumericChar(bits2 % 10));
            return;
        }
        if (i == 1) {
            if (bitSource.available() < 4) {
                throw FormatException.getFormatInstance();
            }
            int bits3 = bitSource.readBits(4);
            if (bits3 >= 10) {
                throw FormatException.getFormatInstance();
            }
            sb.append(toAlphaNumericChar(bits3));
        }
    }

    private static int parseECIValue(BitSource bitSource) throws FormatException {
        int bits = bitSource.readBits(8);
        if ((bits & 128) == 0) {
            return bits & 127;
        }
        if ((bits & 192) == 128) {
            return bitSource.readBits(8) | ((bits & 63) << 8);
        }
        if ((bits & 224) == 192) {
            return bitSource.readBits(16) | ((bits & 31) << 16);
        }
        throw FormatException.getFormatInstance();
    }
}
