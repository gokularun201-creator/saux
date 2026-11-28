package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.capsule.CapsuleController;
import com.wangzan101.mika.voicecall.VoiceCallTone;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zbvp<T> implements zbvx<T> {
    private static final int[] zba = new int[0];
    private static final Unsafe zbb = zbws.zbg();
    private final int[] zbc;
    private final Object[] zbd;
    private final int zbe;
    private final int zbf;
    private final zbvm zbg;
    private final boolean zbh;
    private final int[] zbi;
    private final int zbj;
    private final int zbk;
    private final zbwl zbl;
    private final zbtq zbm;

    private zbvp(int[] iArr, Object[] objArr, int i, int i2, zbvm zbvmVar, boolean z, int[] iArr2, int i3, int i4, zbvs zbvsVar, zbuy zbuyVar, zbwl zbwlVar, zbtq zbtqVar, zbvh zbvhVar) {
        this.zbc = iArr;
        this.zbd = objArr;
        this.zbe = i;
        this.zbf = i2;
        boolean z2 = false;
        if (zbtqVar != null && (zbvmVar instanceof zbub)) {
            z2 = true;
        }
        this.zbh = z2;
        this.zbi = iArr2;
        this.zbj = i3;
        this.zbk = i4;
        this.zbl = zbwlVar;
        this.zbm = zbtqVar;
        this.zbg = zbvmVar;
    }

    private static void zbA(Object obj) {
        if (!zbL(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
    }

    private final void zbB(Object obj, Object obj2, int i) {
        if (zbI(obj2, i)) {
            int iZbs = zbs(i) & 1048575;
            Unsafe unsafe = zbb;
            long j = iZbs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zbc[i] + " is present but null: " + obj2.toString());
            }
            zbvx zbvxVarZbv = zbv(i);
            if (!zbI(obj, i)) {
                if (zbL(object)) {
                    Object objZbe = zbvxVarZbv.zbe();
                    zbvxVarZbv.zbg(objZbe, object);
                    unsafe.putObject(obj, j, objZbe);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zbD(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zbL(object2)) {
                Object objZbe2 = zbvxVarZbv.zbe();
                zbvxVarZbv.zbg(objZbe2, object2);
                unsafe.putObject(obj, j, objZbe2);
                object2 = objZbe2;
            }
            zbvxVarZbv.zbg(object2, object);
        }
    }

    private final void zbC(Object obj, Object obj2, int i) {
        int i2 = this.zbc[i];
        if (zbM(obj2, i2, i)) {
            int iZbs = zbs(i) & 1048575;
            Unsafe unsafe = zbb;
            long j = iZbs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zbc[i] + " is present but null: " + obj2.toString());
            }
            zbvx zbvxVarZbv = zbv(i);
            if (!zbM(obj, i2, i)) {
                if (zbL(object)) {
                    Object objZbe = zbvxVarZbv.zbe();
                    zbvxVarZbv.zbg(objZbe, object);
                    unsafe.putObject(obj, j, objZbe);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zbE(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zbL(object2)) {
                Object objZbe2 = zbvxVarZbv.zbe();
                zbvxVarZbv.zbg(objZbe2, object2);
                unsafe.putObject(obj, j, objZbe2);
                object2 = objZbe2;
            }
            zbvxVarZbv.zbg(object2, object);
        }
    }

    private final void zbD(Object obj, int i) {
        int iZbp = zbp(i);
        long j = 1048575 & iZbp;
        if (j == 1048575) {
            return;
        }
        zbws.zbq(obj, j, (1 << (iZbp >>> 20)) | zbws.zbc(obj, j));
    }

    private final void zbE(Object obj, int i, int i2) {
        zbws.zbq(obj, zbp(i2) & 1048575, i);
    }

    private final void zbF(Object obj, int i, Object obj2) {
        zbb.putObject(obj, zbs(i) & 1048575, obj2);
        zbD(obj, i);
    }

    private final void zbG(Object obj, int i, int i2, Object obj2) {
        zbb.putObject(obj, zbs(i2) & 1048575, obj2);
        zbE(obj, i, i2);
    }

    private final boolean zbH(Object obj, Object obj2, int i) {
        return zbI(obj, i) == zbI(obj2, i);
    }

    private final boolean zbI(Object obj, int i) {
        int iZbp = zbp(i);
        long j = iZbp & 1048575;
        if (j != 1048575) {
            return ((1 << (iZbp >>> 20)) & zbws.zbc(obj, j)) != 0;
        }
        int iZbs = zbs(i);
        long j2 = iZbs & 1048575;
        switch (zbr(iZbs)) {
            case 0:
                return Double.doubleToRawLongBits(zbws.zba(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zbws.zbb(obj, j2)) != 0;
            case 2:
                return zbws.zbd(obj, j2) != 0;
            case 3:
                return zbws.zbd(obj, j2) != 0;
            case 4:
                return zbws.zbc(obj, j2) != 0;
            case 5:
                return zbws.zbd(obj, j2) != 0;
            case 6:
                return zbws.zbc(obj, j2) != 0;
            case 7:
                return zbws.zbw(obj, j2);
            case 8:
                Object objZbf = zbws.zbf(obj, j2);
                if (objZbf instanceof String) {
                    return !((String) objZbf).isEmpty();
                }
                if (objZbf instanceof zbtc) {
                    return !zbtc.zbb.equals(objZbf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zbws.zbf(obj, j2) != null;
            case 10:
                return !zbtc.zbb.equals(zbws.zbf(obj, j2));
            case 11:
                return zbws.zbc(obj, j2) != 0;
            case 12:
                return zbws.zbc(obj, j2) != 0;
            case 13:
                return zbws.zbc(obj, j2) != 0;
            case 14:
                return zbws.zbd(obj, j2) != 0;
            case 15:
                return zbws.zbc(obj, j2) != 0;
            case 16:
                return zbws.zbd(obj, j2) != 0;
            case 17:
                return zbws.zbf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zbJ(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zbI(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zbK(Object obj, int i, zbvx zbvxVar) {
        return zbvxVar.zbk(zbws.zbf(obj, i & 1048575));
    }

    private static boolean zbL(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zbuf) {
            return ((zbuf) obj).zbG();
        }
        return true;
    }

    private final boolean zbM(Object obj, int i, int i2) {
        return zbws.zbc(obj, (long) (zbp(i2) & 1048575)) == i;
    }

    private static boolean zbN(Object obj, long j) {
        return ((Boolean) zbws.zbf(obj, j)).booleanValue();
    }

    private static final int zbO(byte[] bArr, int i, int i2, zbww zbwwVar, Class cls, zbsq zbsqVar) throws IOException {
        int i3;
        zbww zbwwVar2 = zbww.DOUBLE;
        switch (zbwwVar) {
            case DOUBLE:
                i3 = i + 8;
                zbsqVar.zbc = Double.valueOf(Double.longBitsToDouble(zbsr.zbr(bArr, i)));
                break;
            case FLOAT:
                i3 = i + 4;
                zbsqVar.zbc = Float.valueOf(Float.intBitsToFloat(zbsr.zbc(bArr, i)));
                break;
            case INT64:
            case UINT64:
                int iZbn = zbsr.zbn(bArr, i, zbsqVar);
                zbsqVar.zbc = Long.valueOf(zbsqVar.zbb);
                return iZbn;
            case INT32:
            case UINT32:
            case ENUM:
                int iZbk = zbsr.zbk(bArr, i, zbsqVar);
                zbsqVar.zbc = Integer.valueOf(zbsqVar.zba);
                return iZbk;
            case FIXED64:
            case SFIXED64:
                i3 = i + 8;
                zbsqVar.zbc = Long.valueOf(zbsr.zbr(bArr, i));
                break;
            case FIXED32:
            case SFIXED32:
                i3 = i + 4;
                zbsqVar.zbc = Integer.valueOf(zbsr.zbc(bArr, i));
                break;
            case BOOL:
                int iZbn2 = zbsr.zbn(bArr, i, zbsqVar);
                zbsqVar.zbc = Boolean.valueOf(zbsqVar.zbb != 0);
                return iZbn2;
            case STRING:
                return zbsr.zbi(bArr, i, zbsqVar);
            case GROUP:
            default:
                throw new RuntimeException("unsupported field type.");
            case MESSAGE:
                return zbsr.zbe(zbvu.zba().zbb(cls), bArr, i, i2, zbsqVar);
            case BYTES:
                return zbsr.zba(bArr, i, zbsqVar);
            case SINT32:
                int iZbk2 = zbsr.zbk(bArr, i, zbsqVar);
                zbsqVar.zbc = Integer.valueOf(zbtg.zbb(zbsqVar.zba));
                return iZbk2;
            case SINT64:
                int iZbn3 = zbsr.zbn(bArr, i, zbsqVar);
                zbsqVar.zbc = Long.valueOf(zbtg.zbc(zbsqVar.zbb));
                return iZbn3;
        }
        return i3;
    }

    private static final void zbP(int i, Object obj, zbwy zbwyVar) throws IOException {
        if (obj instanceof String) {
            zbwyVar.zbH(i, (String) obj);
        } else {
            zbwyVar.zbd(i, (zbtc) obj);
        }
    }

    static zbwm zbd(Object obj) {
        zbuf zbufVar = (zbuf) obj;
        zbwm zbwmVar = zbufVar.zbc;
        if (zbwmVar != zbwm.zbc()) {
            return zbwmVar;
        }
        zbwm zbwmVarZbf = zbwm.zbf();
        zbufVar.zbc = zbwmVarZbf;
        return zbwmVarZbf;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0265  */
    /* JADX WARN: Code duplicated, block: B:126:0x0268  */
    /* JADX WARN: Code duplicated, block: B:129:0x027f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0282  */
    /* JADX WARN: Code duplicated, block: B:169:0x0345  */
    /* JADX WARN: Code duplicated, block: B:183:0x0391  */
    /* JADX WARN: Code duplicated, block: B:186:0x039a  */
    static zbvp zbl(Class cls, zbvj zbvjVar, zbvs zbvsVar, zbuy zbuyVar, zbwl zbwlVar, zbtq zbtqVar, zbvh zbvhVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i19;
        int i20;
        int i21;
        Field fieldZbz;
        int i22;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        Object obj;
        Field fieldZbz2;
        int i28;
        Object obj2;
        Field fieldZbz3;
        int i29;
        char cCharAt10;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        int i32;
        char cCharAt13;
        if (!(zbvjVar instanceof zbvw)) {
            throw null;
        }
        zbvw zbvwVar = (zbvw) zbvjVar;
        String strZbd = zbvwVar.zbd();
        int length = strZbd.length();
        char c = 55296;
        if (strZbd.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (strZbd.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int iCharAt3 = strZbd.charAt(i);
        if (iCharAt3 >= 55296) {
            int i35 = iCharAt3 & 8191;
            int i36 = 13;
            while (true) {
                i32 = i34 + 1;
                cCharAt13 = strZbd.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i32;
            }
            iCharAt3 = i35 | (cCharAt13 << i36);
            i34 = i32;
        }
        if (iCharAt3 == 0) {
            i4 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i2 = 0;
            i5 = 0;
            i3 = 0;
            iArr = zba;
            i6 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt4 = strZbd.charAt(i34);
            if (iCharAt4 >= 55296) {
                int i38 = iCharAt4 & 8191;
                int i39 = 13;
                while (true) {
                    i14 = i37 + 1;
                    cCharAt8 = strZbd.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i14;
                }
                iCharAt4 = i38 | (cCharAt8 << i39);
                i37 = i14;
            }
            int i40 = i37 + 1;
            int iCharAt5 = strZbd.charAt(i37);
            if (iCharAt5 >= 55296) {
                int i41 = iCharAt5 & 8191;
                int i42 = 13;
                while (true) {
                    i13 = i40 + 1;
                    cCharAt7 = strZbd.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i13;
                }
                iCharAt5 = i41 | (cCharAt7 << i42);
                i40 = i13;
            }
            int i43 = i40 + 1;
            int iCharAt6 = strZbd.charAt(i40);
            if (iCharAt6 >= 55296) {
                int i44 = iCharAt6 & 8191;
                int i45 = 13;
                while (true) {
                    i12 = i43 + 1;
                    cCharAt6 = strZbd.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i12;
                }
                iCharAt6 = i44 | (cCharAt6 << i45);
                i43 = i12;
            }
            int i46 = i43 + 1;
            int iCharAt7 = strZbd.charAt(i43);
            if (iCharAt7 >= 55296) {
                int i47 = iCharAt7 & 8191;
                int i48 = 13;
                while (true) {
                    i11 = i46 + 1;
                    cCharAt5 = strZbd.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i11;
                }
                iCharAt7 = i47 | (cCharAt5 << i48);
                i46 = i11;
            }
            int i49 = i46 + 1;
            iCharAt = strZbd.charAt(i46);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & 8191;
                int i51 = 13;
                while (true) {
                    i10 = i49 + 1;
                    cCharAt4 = strZbd.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i10;
                }
                iCharAt = i50 | (cCharAt4 << i51);
                i49 = i10;
            }
            int i52 = i49 + 1;
            iCharAt2 = strZbd.charAt(i49);
            if (iCharAt2 >= 55296) {
                int i53 = iCharAt2 & 8191;
                int i54 = 13;
                while (true) {
                    i9 = i52 + 1;
                    cCharAt3 = strZbd.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i9;
                }
                iCharAt2 = i53 | (cCharAt3 << i54);
                i52 = i9;
            }
            int i55 = i52 + 1;
            int iCharAt8 = strZbd.charAt(i52);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & 8191;
                int i57 = 13;
                while (true) {
                    i8 = i55 + 1;
                    cCharAt2 = strZbd.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i8;
                }
                iCharAt8 = i56 | (cCharAt2 << i57);
                i55 = i8;
            }
            int i58 = i55 + 1;
            int iCharAt9 = strZbd.charAt(i55);
            if (iCharAt9 >= 55296) {
                int i59 = iCharAt9 & 8191;
                int i60 = 13;
                while (true) {
                    i7 = i58 + 1;
                    cCharAt = strZbd.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i7;
                }
                iCharAt9 = i59 | (cCharAt << i60);
                i58 = i7;
            }
            int i61 = iCharAt4 + iCharAt4 + iCharAt5;
            int[] iArr2 = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i2 = iCharAt6;
            i3 = iCharAt9;
            i4 = i61;
            iArr = iArr2;
            i5 = iCharAt7;
            i6 = iCharAt4;
            i34 = i58;
        }
        Unsafe unsafe = zbb;
        Object[] objArrZbe = zbvwVar.zbe();
        Class<?> cls2 = zbvwVar.zba().getClass();
        int i62 = i3 + iCharAt2;
        int i63 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i63];
        int i64 = i3;
        int i65 = i62;
        int i66 = 0;
        int i67 = 0;
        while (i34 < length) {
            int i68 = i34 + 1;
            int iCharAt10 = strZbd.charAt(i34);
            if (iCharAt10 >= c) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i31 = i70 + 1;
                    cCharAt12 = strZbd.charAt(i70);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i31;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i15 = i31;
            } else {
                i15 = i68;
            }
            int i72 = i15 + 1;
            int iCharAt11 = strZbd.charAt(i15);
            if (iCharAt11 >= c) {
                int i73 = iCharAt11 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i30 = i74 + 1;
                    cCharAt11 = strZbd.charAt(i74);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i75;
                    i75 += 13;
                    i74 = i30;
                }
                iCharAt11 = i73 | (cCharAt11 << i75);
                i16 = i30;
            } else {
                i16 = i72;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int i76 = iCharAt11 & 255;
            int i77 = length;
            int i78 = iCharAt11 & 2048;
            int i79 = i5;
            if (i76 >= 51) {
                int i80 = i16 + 1;
                int iCharAt12 = strZbd.charAt(i16);
                if (iCharAt12 >= 55296) {
                    int i81 = iCharAt12 & 8191;
                    int i82 = i80;
                    int i83 = 13;
                    while (true) {
                        i29 = i82 + 1;
                        cCharAt10 = strZbd.charAt(i82);
                        i17 = i2;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i81 |= (cCharAt10 & 8191) << i83;
                        i83 += 13;
                        i82 = i29;
                        i2 = i17;
                    }
                    iCharAt12 = i81 | (cCharAt10 << i83);
                    i25 = i29;
                } else {
                    i17 = i2;
                    i25 = i80;
                }
                int i84 = i76 - 51;
                int i85 = i25;
                if (i84 == 9 || i84 == 17) {
                    i26 = i4 + 1;
                    int i86 = i67 / 3;
                    objArr[i86 + i86 + 1] = objArrZbe[i4];
                } else {
                    if (i84 == 12) {
                        if (zbvwVar.zbc() == 1 || i78 != 0) {
                            i26 = i4 + 1;
                            int i87 = i67 / 3;
                            objArr[i87 + i87 + 1] = objArrZbe[i4];
                        } else {
                            i78 = 0;
                        }
                    }
                    i27 = iCharAt12 + iCharAt12;
                    obj = objArrZbe[i27];
                    if (obj instanceof Field) {
                        fieldZbz2 = (Field) obj;
                    } else {
                        fieldZbz2 = zbz(cls2, (String) obj);
                        objArrZbe[i27] = fieldZbz2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZbz2);
                    i28 = i27 + 1;
                    obj2 = objArrZbe[i28];
                    int i88 = i78;
                    if (obj2 instanceof Field) {
                        fieldZbz3 = (Field) obj2;
                    } else {
                        fieldZbz3 = zbz(cls2, (String) obj2);
                        objArrZbe[i28] = fieldZbz3;
                    }
                    i18 = i4;
                    i19 = i85;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZbz3);
                    i20 = 0;
                    strZbd = strZbd;
                    zbvwVar = zbvwVar;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i21 = i88;
                }
                i4 = i26;
                i27 = iCharAt12 + iCharAt12;
                obj = objArrZbe[i27];
                if (obj instanceof Field) {
                    fieldZbz2 = (Field) obj;
                } else {
                    fieldZbz2 = zbz(cls2, (String) obj);
                    objArrZbe[i27] = fieldZbz2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZbz2);
                i28 = i27 + 1;
                obj2 = objArrZbe[i28];
                int i89 = i78;
                if (obj2 instanceof Field) {
                    fieldZbz3 = (Field) obj2;
                } else {
                    fieldZbz3 = zbz(cls2, (String) obj2);
                    objArrZbe[i28] = fieldZbz3;
                }
                i18 = i4;
                i19 = i85;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZbz3);
                i20 = 0;
                strZbd = strZbd;
                zbvwVar = zbvwVar;
                iObjectFieldOffset = iObjectFieldOffset4;
                i21 = i89;
            } else {
                i17 = i2;
                i18 = i4 + 1;
                Field fieldZbz4 = zbz(cls2, (String) objArrZbe[i4]);
                if (i76 == 9 || i76 == 17) {
                    int i90 = i67 / 3;
                    objArr[i90 + i90 + 1] = fieldZbz4.getType();
                } else {
                    if (i76 != 27) {
                        if (i76 == 49) {
                            i24 = i4 + 2;
                            i23 = 1;
                        } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                            zbvwVar = zbvwVar;
                            if (zbvwVar.zbc() == 1 || i78 != 0) {
                                i24 = i4 + 2;
                                int i91 = i67 / 3;
                                objArr[i91 + i91 + 1] = objArrZbe[i18];
                                i18 = i24;
                            } else {
                                i78 = 0;
                            }
                        } else if (i76 == 50) {
                            int i92 = i4 + 2;
                            int i93 = i64 + 1;
                            iArr[i64] = i67;
                            int i94 = i67 / 3;
                            int i95 = i94 + i94;
                            objArr[i95] = objArrZbe[i18];
                            if (i78 != 0) {
                                i18 = i4 + 3;
                                objArr[i95 + 1] = objArrZbe[i92];
                                i64 = i93;
                                zbvwVar = zbvwVar;
                            } else {
                                i18 = i92;
                                i64 = i93;
                                i78 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZbz4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i76 > 17) {
                            i19 = i16;
                            i20 = 0;
                        } else {
                            int i96 = i16 + 1;
                            int iCharAt13 = strZbd.charAt(i16);
                            if (iCharAt13 >= 55296) {
                                int i97 = iCharAt13 & 8191;
                                int i98 = 13;
                                while (true) {
                                    i22 = i96 + 1;
                                    cCharAt9 = strZbd.charAt(i96);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i97 |= (cCharAt9 & 8191) << i98;
                                    i98 += 13;
                                    i96 = i22;
                                }
                                iCharAt13 = i97 | (cCharAt9 << i98);
                                i96 = i22;
                            }
                            int i99 = i6 + i6 + (iCharAt13 / 32);
                            Object obj3 = objArrZbe[i99];
                            i19 = i96;
                            if (obj3 instanceof Field) {
                                fieldZbz = (Field) obj3;
                            } else {
                                fieldZbz = zbz(cls2, (String) obj3);
                                objArrZbe[i99] = fieldZbz;
                            }
                            i20 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZbz);
                        }
                        if (i76 >= 18 && i76 <= 49) {
                            iArr[i65] = iObjectFieldOffset;
                            i65++;
                        }
                        i21 = i78;
                    } else {
                        i23 = 1;
                        i24 = i4 + 2;
                    }
                    int i100 = i67 / 3;
                    objArr[i100 + i100 + i23] = objArrZbe[i18];
                    i18 = i24;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZbz4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) != 0) {
                        i19 = i16;
                        i20 = 0;
                    } else {
                        i19 = i16;
                        i20 = 0;
                    }
                    if (i76 >= 18) {
                        iArr[i65] = iObjectFieldOffset;
                        i65++;
                    }
                    i21 = i78;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZbz4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    i19 = i16;
                    i20 = 0;
                } else {
                    i19 = i16;
                    i20 = 0;
                }
                if (i76 >= 18) {
                    iArr[i65] = iObjectFieldOffset;
                    i65++;
                }
                i21 = i78;
            }
            int i101 = i67 + 1;
            iArr3[i67] = iCharAt10;
            int i102 = i67 + 2;
            Class<?> cls3 = cls2;
            iArr3[i101] = iObjectFieldOffset | (i21 != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i76 << 20);
            i67 += 3;
            iArr3[i102] = (i20 << 20) | iObjectFieldOffset2;
            strZbd = strZbd;
            i4 = i18;
            length = i77;
            i5 = i79;
            cls2 = cls3;
            zbvwVar = zbvwVar;
            i34 = i19;
            i2 = i17;
            c = 55296;
        }
        return new zbvp(iArr3, objArr, i2, i5, zbvwVar.zba(), false, iArr, i3, i62, zbvsVar, zbuyVar, zbwlVar, zbtqVar, zbvhVar);
    }

    private static double zbm(Object obj, long j) {
        return ((Double) zbws.zbf(obj, j)).doubleValue();
    }

    private static float zbn(Object obj, long j) {
        return ((Float) zbws.zbf(obj, j)).floatValue();
    }

    private static int zbo(Object obj, long j) {
        return ((Integer) zbws.zbf(obj, j)).intValue();
    }

    private final int zbp(int i) {
        return this.zbc[i + 2];
    }

    private final int zbq(int i, int i2) {
        int length = (this.zbc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zbc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zbr(int i) {
        return (i >>> 20) & 255;
    }

    private final int zbs(int i) {
        return this.zbc[i + 1];
    }

    private static long zbt(Object obj, long j) {
        return ((Long) zbws.zbf(obj, j)).longValue();
    }

    private final zbuj zbu(int i) {
        int i2 = i / 3;
        return (zbuj) this.zbd[i2 + i2 + 1];
    }

    private final zbvx zbv(int i) {
        Object[] objArr = this.zbd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zbvx zbvxVar = (zbvx) objArr[i3];
        if (zbvxVar != null) {
            return zbvxVar;
        }
        zbvx zbvxVarZbb = zbvu.zba().zbb((Class) objArr[i3 + 1]);
        this.zbd[i3] = zbvxVarZbb;
        return zbvxVarZbb;
    }

    private final Object zbw(int i) {
        int i2 = i / 3;
        return this.zbd[i2 + i2];
    }

    private final Object zbx(Object obj, int i) {
        zbvx zbvxVarZbv = zbv(i);
        int iZbs = zbs(i) & 1048575;
        if (!zbI(obj, i)) {
            return zbvxVarZbv.zbe();
        }
        Object object = zbb.getObject(obj, iZbs);
        if (zbL(object)) {
            return object;
        }
        Object objZbe = zbvxVarZbv.zbe();
        if (object != null) {
            zbvxVarZbv.zbg(objZbe, object);
        }
        return objZbe;
    }

    private final Object zby(Object obj, int i, int i2) {
        zbvx zbvxVarZbv = zbv(i2);
        if (!zbM(obj, i, i2)) {
            return zbvxVarZbv.zbe();
        }
        Object object = zbb.getObject(obj, zbs(i2) & 1048575);
        if (zbL(object)) {
            return object;
        }
        Object objZbe = zbvxVarZbv.zbe();
        if (object != null) {
            zbvxVarZbv.zbg(objZbe, object);
        }
        return objZbe;
    }

    private static Field zbz(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0394  */
    /* JADX WARN: Code duplicated, block: B:207:0x0555  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v115, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v118, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v120, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v137 */
    /* JADX WARN: Type inference failed for: r0v185, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v253, types: [int] */
    /* JADX WARN: Type inference failed for: r0v261 */
    /* JADX WARN: Type inference failed for: r0v263 */
    /* JADX WARN: Type inference failed for: r0v264 */
    /* JADX WARN: Type inference failed for: r0v265 */
    /* JADX WARN: Type inference failed for: r0v266 */
    /* JADX WARN: Type inference failed for: r0v267 */
    /* JADX WARN: Type inference failed for: r0v268 */
    /* JADX WARN: Type inference failed for: r0v269 */
    /* JADX WARN: Type inference failed for: r0v270 */
    /* JADX WARN: Type inference failed for: r0v271 */
    /* JADX WARN: Type inference failed for: r0v272 */
    /* JADX WARN: Type inference failed for: r0v273 */
    /* JADX WARN: Type inference failed for: r0v274 */
    /* JADX WARN: Type inference failed for: r0v275 */
    /* JADX WARN: Type inference failed for: r0v276 */
    /* JADX WARN: Type inference failed for: r0v277 */
    /* JADX WARN: Type inference failed for: r0v278 */
    /* JADX WARN: Type inference failed for: r0v279 */
    /* JADX WARN: Type inference failed for: r0v280 */
    /* JADX WARN: Type inference failed for: r12v4, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5, types: [int] */
    /* JADX WARN: Type inference failed for: r12v6, types: [int] */
    /* JADX WARN: Type inference failed for: r12v7, types: [int] */
    /* JADX WARN: Type inference failed for: r12v9, types: [int] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v120, types: [int] */
    /* JADX WARN: Type inference failed for: r1v123, types: [int] */
    /* JADX WARN: Type inference failed for: r1v160 */
    /* JADX WARN: Type inference failed for: r1v163 */
    /* JADX WARN: Type inference failed for: r1v164 */
    /* JADX WARN: Type inference failed for: r1v166 */
    /* JADX WARN: Type inference failed for: r1v167 */
    /* JADX WARN: Type inference failed for: r1v168 */
    /* JADX WARN: Type inference failed for: r1v80, types: [int] */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r2v32, types: [int] */
    /* JADX WARN: Type inference failed for: r2v40, types: [int] */
    /* JADX WARN: Type inference failed for: r2v44, types: [int] */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53, types: [int] */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v82, types: [int] */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85, types: [int] */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r2v95 */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27, types: [int] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30, types: [int] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v39, types: [int] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v46, types: [int] */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31, types: [int] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v38, types: [int] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final int zba(Object obj) {
        int i;
        ?? r16;
        ?? r5;
        int iZbD;
        int iZbD2;
        int iZbD3;
        int iZbE;
        int iZbD4;
        int iZbD5;
        int iZbd;
        int iZbD6;
        ?? Zbg;
        int size;
        int iZbD7;
        int iZbC;
        int iZbC2;
        ?? ZbD;
        int iZbB;
        ?? ZbD2;
        ?? Zbh;
        int iZbe;
        int iZbD8;
        int iZbD9;
        ?? r4;
        Unsafe unsafe = zbb;
        boolean z = false;
        int i2 = 1048575;
        ?? r1 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < this.zbc.length) {
            int iZbs = zbs(i3);
            int iZbr = zbr(iZbs);
            int[] iArr = this.zbc;
            int i6 = iArr[i3];
            int i7 = iArr[i3 + 2];
            int i8 = i7 & i2;
            ?? r2 = r1;
            if (iZbr <= 17) {
                if (i8 != i5) {
                    r2 = i8 == i2 ? z : unsafe.getInt(obj, i8);
                    i5 = i8;
                }
                i = i5;
                r16 = r2;
                r5 = 1 << (i7 >>> 20);
            } else {
                i = i5;
                r16 = r1 == true ? 1 : 0;
                r5 = z;
            }
            int i9 = iZbs & i2;
            if (iZbr >= zbtv.DOUBLE_LIST_PACKED.zba()) {
                zbtv.SINT64_LIST_PACKED.zba();
            }
            long j = i9;
            switch (iZbr) {
                case 0:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZbD = zbtk.zbD(i6 << 3);
                        Zbh = iZbD + 8;
                        i4 += Zbh;
                    }
                    break;
                case 1:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZbD2 = zbtk.zbD(i6 << 3);
                        Zbh = iZbD2 + 4;
                        i4 += Zbh;
                    }
                    break;
                case 2:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZbD3 = zbtk.zbD(i6 << 3);
                        iZbE = zbtk.zbE(j2);
                        Zbh = iZbD3 + iZbE;
                        i4 += Zbh;
                    }
                    break;
                case 3:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j3 = unsafe.getLong(obj, j);
                        iZbD3 = zbtk.zbD(i6 << 3);
                        iZbE = zbtk.zbE(j3);
                        Zbh = iZbD3 + iZbE;
                        i4 += Zbh;
                    }
                    break;
                case 4:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j4 = unsafe.getInt(obj, j);
                        iZbD3 = zbtk.zbD(i6 << 3);
                        iZbE = zbtk.zbE(j4);
                        Zbh = iZbD3 + iZbE;
                        i4 += Zbh;
                    }
                    break;
                case 5:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZbD = zbtk.zbD(i6 << 3);
                        Zbh = iZbD + 8;
                        i4 += Zbh;
                    }
                    break;
                case 6:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZbD2 = zbtk.zbD(i6 << 3);
                        Zbh = iZbD2 + 4;
                        i4 += Zbh;
                    }
                    break;
                case 7:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZbD4 = zbtk.zbD(i6 << 3);
                        Zbh = iZbD4 + 1;
                        i4 += Zbh;
                    }
                    break;
                case 8:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i10 = i6 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zbtc) {
                            iZbD5 = zbtk.zbD(i10);
                            iZbd = ((zbtc) object).zbd();
                            iZbD6 = zbtk.zbD(iZbd);
                            Zbh = iZbD5 + iZbD6 + iZbd;
                            i4 += Zbh;
                        } else {
                            iZbD3 = zbtk.zbD(i10);
                            iZbE = zbtk.zbC((String) object);
                            Zbh = iZbD3 + iZbE;
                            i4 += Zbh;
                        }
                    }
                    break;
                case 9:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Zbh = zbvz.zbh(i6, unsafe.getObject(obj, j), zbv(i3));
                        i4 += Zbh;
                    }
                    break;
                case 10:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        zbtc zbtcVar = (zbtc) unsafe.getObject(obj, j);
                        iZbD5 = zbtk.zbD(i6 << 3);
                        iZbd = zbtcVar.zbd();
                        iZbD6 = zbtk.zbD(iZbd);
                        Zbh = iZbD5 + iZbD6 + iZbd;
                        i4 += Zbh;
                    }
                    break;
                case 11:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i11 = unsafe.getInt(obj, j);
                        iZbD3 = zbtk.zbD(i6 << 3);
                        iZbE = zbtk.zbD(i11);
                        Zbh = iZbD3 + iZbE;
                        i4 += Zbh;
                    }
                    break;
                case 12:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j5 = unsafe.getInt(obj, j);
                        iZbD3 = zbtk.zbD(i6 << 3);
                        iZbE = zbtk.zbE(j5);
                        Zbh = iZbD3 + iZbE;
                        i4 += Zbh;
                    }
                    break;
                case 13:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZbD2 = zbtk.zbD(i6 << 3);
                        Zbh = iZbD2 + 4;
                        i4 += Zbh;
                    }
                    break;
                case 14:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZbD = zbtk.zbD(i6 << 3);
                        Zbh = iZbD + 8;
                        i4 += Zbh;
                    }
                    break;
                case 15:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i12 = unsafe.getInt(obj, j);
                        iZbD3 = zbtk.zbD(i6 << 3);
                        iZbE = zbtk.zbD((i12 >> 31) ^ (i12 + i12));
                        Zbh = iZbD3 + iZbE;
                        i4 += Zbh;
                    }
                    break;
                case 16:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j6 = unsafe.getLong(obj, j);
                        iZbD3 = zbtk.zbD(i6 << 3);
                        iZbE = zbtk.zbE((j6 >> 63) ^ (j6 + j6));
                        Zbh = iZbD3 + iZbE;
                        i4 += Zbh;
                    }
                    break;
                case 17:
                    if (zbJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Zbh = zbtk.zbz(i6, (zbvm) unsafe.getObject(obj, j), zbv(i3));
                        i4 += Zbh;
                    }
                    break;
                case 18:
                    Zbh = zbvz.zbd(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zbh;
                    break;
                case 19:
                    Zbh = zbvz.zbb(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zbh;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i13 = zbvz.zba;
                    if (list.size() == 0) {
                        Zbg = z;
                    } else {
                        Zbg = zbvz.zbg(list) + (list.size() * zbtk.zbD(i6 << 3));
                    }
                    i4 += Zbg;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i14 = zbvz.zba;
                    size = list2.size();
                    if (size == 0) {
                        Zbh = z;
                    } else {
                        iZbD3 = zbvz.zbl(list2);
                        iZbD7 = zbtk.zbD(i6 << 3);
                        iZbE = size * iZbD7;
                        Zbh = iZbD3 + iZbE;
                    }
                    i4 += Zbh;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i15 = zbvz.zba;
                    size = list3.size();
                    if (size == 0) {
                        Zbh = z;
                    } else {
                        iZbD3 = zbvz.zbf(list3);
                        iZbD7 = zbtk.zbD(i6 << 3);
                        iZbE = size * iZbD7;
                        Zbh = iZbD3 + iZbE;
                    }
                    i4 += Zbh;
                    break;
                case 23:
                    Zbh = zbvz.zbd(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zbh;
                    break;
                case 24:
                    Zbh = zbvz.zbb(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zbh;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i16 = zbvz.zba;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        Zbh = z;
                    } else {
                        Zbh = size2 * (zbtk.zbD(i6 << 3) + 1);
                    }
                    i4 += Zbh;
                    break;
                case 26:
                    ?? r0 = (List) unsafe.getObject(obj, j);
                    int i17 = zbvz.zba;
                    int size3 = r0.size();
                    if (size3 == 0) {
                        Zbg = z;
                    } else {
                        int iZbD10 = zbtk.zbD(i6 << 3) * size3;
                        if (r0 instanceof zbux) {
                            zbux zbuxVar = (zbux) r0;
                            Zbg = iZbD10;
                            for (?? r3 = z; r3 < size3; r3++) {
                                Object objZba = zbuxVar.zba();
                                if (objZba instanceof zbtc) {
                                    int iZbd2 = ((zbtc) objZba).zbd();
                                    iZbC2 = Zbg + zbtk.zbD(iZbd2) + iZbd2;
                                } else {
                                    iZbC2 = Zbg + zbtk.zbC((String) objZba);
                                }
                                Zbg = iZbC2;
                            }
                        } else {
                            Zbg = iZbD10;
                            for (?? r6 = z; r6 < size3; r6++) {
                                Object obj2 = r0.get(r6);
                                if (obj2 instanceof zbtc) {
                                    int iZbd3 = ((zbtc) obj2).zbd();
                                    iZbC = Zbg + zbtk.zbD(iZbd3) + iZbd3;
                                } else {
                                    iZbC = Zbg + zbtk.zbC((String) obj2);
                                }
                                Zbg = iZbC;
                            }
                        }
                    }
                    i4 += Zbg;
                    break;
                case 27:
                    ?? r7 = (List) unsafe.getObject(obj, j);
                    zbvx zbvxVarZbv = zbv(i3);
                    int i18 = zbvz.zba;
                    int size4 = r7.size();
                    if (size4 == 0) {
                        ZbD = z;
                    } else {
                        ZbD = zbtk.zbD(i6 << 3) * size4;
                        for (?? r8 = z; r8 < size4; r8++) {
                            Object obj3 = r7.get(r8);
                            if (obj3 instanceof zbuw) {
                                int iZba = ((zbuw) obj3).zba();
                                iZbB = (ZbD == true ? 1 : 0) + zbtk.zbD(iZba) + iZba;
                            } else {
                                iZbB = (ZbD == true ? 1 : 0) + zbtk.zbB((zbvm) obj3, zbvxVarZbv);
                            }
                            ZbD = iZbB;
                        }
                    }
                    i4 += ZbD;
                    break;
                case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                    ?? r9 = (List) unsafe.getObject(obj, j);
                    int i19 = zbvz.zba;
                    int size5 = r9.size();
                    if (size5 == 0) {
                        ZbD2 = z;
                    } else {
                        ZbD2 = size5 * zbtk.zbD(i6 << 3);
                        for (?? r10 = z; r10 < r9.size(); r10++) {
                            int iZbd4 = ((zbtc) r9.get(r10)).zbd();
                            ZbD2 += zbtk.zbD(iZbd4) + iZbd4;
                        }
                    }
                    i4 += ZbD2;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i20 = zbvz.zba;
                    size = list5.size();
                    if (size == 0) {
                        Zbh = z;
                    } else {
                        iZbD3 = zbvz.zbk(list5);
                        iZbD7 = zbtk.zbD(i6 << 3);
                        iZbE = size * iZbD7;
                        Zbh = iZbD3 + iZbE;
                    }
                    i4 += Zbh;
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int i21 = zbvz.zba;
                    size = list6.size();
                    if (size == 0) {
                        Zbh = z;
                    } else {
                        iZbD3 = zbvz.zba(list6);
                        iZbD7 = zbtk.zbD(i6 << 3);
                        iZbE = size * iZbD7;
                        Zbh = iZbD3 + iZbE;
                    }
                    i4 += Zbh;
                    break;
                case 31:
                    Zbh = zbvz.zbb(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zbh;
                    break;
                case 32:
                    Zbh = zbvz.zbd(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zbh;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i22 = zbvz.zba;
                    size = list7.size();
                    if (size == 0) {
                        Zbh = z;
                    } else {
                        iZbD3 = zbvz.zbi(list7);
                        iZbD7 = zbtk.zbD(i6 << 3);
                        iZbE = size * iZbD7;
                        Zbh = iZbD3 + iZbE;
                    }
                    i4 += Zbh;
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i23 = zbvz.zba;
                    size = list8.size();
                    if (size == 0) {
                        Zbh = z;
                    } else {
                        iZbD3 = zbvz.zbj(list8);
                        iZbD7 = zbtk.zbD(i6 << 3);
                        iZbE = size * iZbD7;
                        Zbh = iZbD3 + iZbE;
                    }
                    i4 += Zbh;
                    break;
                case 35:
                    iZbe = zbvz.zbe((List) unsafe.getObject(obj, j));
                    if (iZbe > 0) {
                        iZbD8 = zbtk.zbD(i6 << 3);
                        iZbD9 = zbtk.zbD(iZbe);
                        ZbD2 = iZbD8 + iZbD9 + iZbe;
                        i4 += ZbD2;
                    }
                    break;
                case 36:
                    iZbe = zbvz.zbc((List) unsafe.getObject(obj, j));
                    if (iZbe > 0) {
                        iZbD8 = zbtk.zbD(i6 << 3);
                        iZbD9 = zbtk.zbD(iZbe);
                        ZbD2 = iZbD8 + iZbD9 + iZbe;
                        i4 += ZbD2;
                    }
                    break;
                case 37:
                    iZbe = zbvz.zbg((List) unsafe.getObject(obj, j));
                    if (iZbe > 0) {
                        iZbD8 = zbtk.zbD(i6 << 3);
                        iZbD9 = zbtk.zbD(iZbe);
                        ZbD2 = iZbD8 + iZbD9 + iZbe;
                        i4 += ZbD2;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                    iZbe = zbvz.zbl((List) unsafe.getObject(obj, j));
                    if (iZbe > 0) {
                        iZbD8 = zbtk.zbD(i6 << 3);
                        iZbD9 = zbtk.zbD(iZbe);
                        ZbD2 = iZbD8 + iZbD9 + iZbe;
                        i4 += ZbD2;
                    }
                    break;
                case 39:
                    iZbe = zbvz.zbf((List) unsafe.getObject(obj, j));
                    if (iZbe > 0) {
                        iZbD8 = zbtk.zbD(i6 << 3);
                        iZbD9 = zbtk.zbD(iZbe);
                        ZbD2 = iZbD8 + iZbD9 + iZbe;
                        i4 += ZbD2;
                    }
                    break;
                case 40:
                    iZbe = zbvz.zbe((List) unsafe.getObject(obj, j));
                    if (iZbe > 0) {
                        iZbD8 = zbtk.zbD(i6 << 3);
                        iZbD9 = zbtk.zbD(iZbe);
                        ZbD2 = iZbD8 + iZbD9 + iZbe;
                        i4 += ZbD2;
                    }
                    break;
                case 41:
                    iZbe = zbvz.zbc((List) unsafe.getObject(obj, j));
                    if (iZbe > 0) {
                        iZbD8 = zbtk.zbD(i6 << 3);
                        iZbD9 = zbtk.zbD(iZbe);
                        ZbD2 = iZbD8 + iZbD9 + iZbe;
                        i4 += ZbD2;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i24 = zbvz.zba;
                    iZbe = list9.size();
                    if (iZbe > 0) {
                        iZbD8 = zbtk.zbD(i6 << 3);
                        iZbD9 = zbtk.zbD(iZbe);
                        ZbD2 = iZbD8 + iZbD9 + iZbe;
                        i4 += ZbD2;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                    iZbe = zbvz.zbk((List) unsafe.getObject(obj, j));
                    if (iZbe > 0) {
                        iZbD8 = zbtk.zbD(i6 << 3);
                        iZbD9 = zbtk.zbD(iZbe);
                        ZbD2 = iZbD8 + iZbD9 + iZbe;
                        i4 += ZbD2;
                    }
                    break;
                case 44:
                    iZbe = zbvz.zba((List) unsafe.getObject(obj, j));
                    if (iZbe > 0) {
                        iZbD8 = zbtk.zbD(i6 << 3);
                        iZbD9 = zbtk.zbD(iZbe);
                        ZbD2 = iZbD8 + iZbD9 + iZbe;
                        i4 += ZbD2;
                    }
                    break;
                case 45:
                    iZbe = zbvz.zbc((List) unsafe.getObject(obj, j));
                    if (iZbe > 0) {
                        iZbD8 = zbtk.zbD(i6 << 3);
                        iZbD9 = zbtk.zbD(iZbe);
                        ZbD2 = iZbD8 + iZbD9 + iZbe;
                        i4 += ZbD2;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                    iZbe = zbvz.zbe((List) unsafe.getObject(obj, j));
                    if (iZbe > 0) {
                        iZbD8 = zbtk.zbD(i6 << 3);
                        iZbD9 = zbtk.zbD(iZbe);
                        ZbD2 = iZbD8 + iZbD9 + iZbe;
                        i4 += ZbD2;
                    }
                    break;
                case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                    iZbe = zbvz.zbi((List) unsafe.getObject(obj, j));
                    if (iZbe > 0) {
                        iZbD8 = zbtk.zbD(i6 << 3);
                        iZbD9 = zbtk.zbD(iZbe);
                        ZbD2 = iZbD8 + iZbD9 + iZbe;
                        i4 += ZbD2;
                    }
                    break;
                case 48:
                    iZbe = zbvz.zbj((List) unsafe.getObject(obj, j));
                    if (iZbe > 0) {
                        iZbD8 = zbtk.zbD(i6 << 3);
                        iZbD9 = zbtk.zbD(iZbe);
                        ZbD2 = iZbD8 + iZbD9 + iZbe;
                        i4 += ZbD2;
                    }
                    break;
                case 49:
                    ?? r11 = (List) unsafe.getObject(obj, j);
                    zbvx zbvxVarZbv2 = zbv(i3);
                    int i25 = zbvz.zba;
                    int size6 = r11.size();
                    if (size6 == 0) {
                        r4 = z;
                    } else {
                        boolean z2 = z;
                        r4 = z2;
                        ?? r12 = z2;
                        while (r12 < size6) {
                            int iZbz = zbtk.zbz(i6, (zbvm) r11.get(r12), zbvxVarZbv2);
                            r12++;
                            r4 = (r4 == true ? 1 : 0) + iZbz;
                        }
                    }
                    i4 += r4;
                    break;
                case 50:
                    zbvg zbvgVar = (zbvg) unsafe.getObject(obj, j);
                    zbvf zbvfVar = (zbvf) zbw(i3);
                    if (zbvgVar.isEmpty()) {
                        Zbg = z;
                    } else {
                        Zbg = z;
                        for (Map.Entry entry : zbvgVar.entrySet()) {
                            Zbg += zbvfVar.zba(i6, entry.getKey(), entry.getValue());
                        }
                    }
                    i4 += Zbg;
                    break;
                case 51:
                    if (zbM(obj, i6, i3)) {
                        iZbD = zbtk.zbD(i6 << 3);
                        Zbh = iZbD + 8;
                        i4 += Zbh;
                    }
                    break;
                case BuildConfig.VERSION_CODE /* 52 */:
                    if (zbM(obj, i6, i3)) {
                        iZbD2 = zbtk.zbD(i6 << 3);
                        Zbh = iZbD2 + 4;
                        i4 += Zbh;
                    }
                    break;
                case 53:
                    if (zbM(obj, i6, i3)) {
                        long jZbt = zbt(obj, j);
                        iZbD3 = zbtk.zbD(i6 << 3);
                        iZbE = zbtk.zbE(jZbt);
                        Zbh = iZbD3 + iZbE;
                        i4 += Zbh;
                    }
                    break;
                case 54:
                    if (zbM(obj, i6, i3)) {
                        long jZbt2 = zbt(obj, j);
                        iZbD3 = zbtk.zbD(i6 << 3);
                        iZbE = zbtk.zbE(jZbt2);
                        Zbh = iZbD3 + iZbE;
                        i4 += Zbh;
                    }
                    break;
                case 55:
                    if (zbM(obj, i6, i3)) {
                        long jZbo = zbo(obj, j);
                        iZbD3 = zbtk.zbD(i6 << 3);
                        iZbE = zbtk.zbE(jZbo);
                        Zbh = iZbD3 + iZbE;
                        i4 += Zbh;
                    }
                    break;
                case CapsuleController.PILL_DP /* 56 */:
                    if (zbM(obj, i6, i3)) {
                        iZbD = zbtk.zbD(i6 << 3);
                        Zbh = iZbD + 8;
                        i4 += Zbh;
                    }
                    break;
                case 57:
                    if (zbM(obj, i6, i3)) {
                        iZbD2 = zbtk.zbD(i6 << 3);
                        Zbh = iZbD2 + 4;
                        i4 += Zbh;
                    }
                    break;
                case 58:
                    if (zbM(obj, i6, i3)) {
                        iZbD4 = zbtk.zbD(i6 << 3);
                        Zbh = iZbD4 + 1;
                        i4 += Zbh;
                    }
                    break;
                case 59:
                    if (zbM(obj, i6, i3)) {
                        int i26 = i6 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zbtc) {
                            iZbD5 = zbtk.zbD(i26);
                            iZbd = ((zbtc) object2).zbd();
                            iZbD6 = zbtk.zbD(iZbd);
                            Zbh = iZbD5 + iZbD6 + iZbd;
                            i4 += Zbh;
                        } else {
                            iZbD3 = zbtk.zbD(i26);
                            iZbE = zbtk.zbC((String) object2);
                            Zbh = iZbD3 + iZbE;
                            i4 += Zbh;
                        }
                    }
                    break;
                case 60:
                    if (zbM(obj, i6, i3)) {
                        Zbh = zbvz.zbh(i6, unsafe.getObject(obj, j), zbv(i3));
                        i4 += Zbh;
                    }
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zbM(obj, i6, i3)) {
                        zbtc zbtcVar2 = (zbtc) unsafe.getObject(obj, j);
                        iZbD5 = zbtk.zbD(i6 << 3);
                        iZbd = zbtcVar2.zbd();
                        iZbD6 = zbtk.zbD(iZbd);
                        Zbh = iZbD5 + iZbD6 + iZbd;
                        i4 += Zbh;
                    }
                    break;
                case 62:
                    if (zbM(obj, i6, i3)) {
                        int iZbo = zbo(obj, j);
                        iZbD3 = zbtk.zbD(i6 << 3);
                        iZbE = zbtk.zbD(iZbo);
                        Zbh = iZbD3 + iZbE;
                        i4 += Zbh;
                    }
                    break;
                case 63:
                    if (zbM(obj, i6, i3)) {
                        long jZbo2 = zbo(obj, j);
                        iZbD3 = zbtk.zbD(i6 << 3);
                        iZbE = zbtk.zbE(jZbo2);
                        Zbh = iZbD3 + iZbE;
                        i4 += Zbh;
                    }
                    break;
                case 64:
                    if (zbM(obj, i6, i3)) {
                        iZbD2 = zbtk.zbD(i6 << 3);
                        Zbh = iZbD2 + 4;
                        i4 += Zbh;
                    }
                    break;
                case VoiceCallTone.TONE_MS /* 65 */:
                    if (zbM(obj, i6, i3)) {
                        iZbD = zbtk.zbD(i6 << 3);
                        Zbh = iZbD + 8;
                        i4 += Zbh;
                    }
                    break;
                case 66:
                    if (zbM(obj, i6, i3)) {
                        int iZbo2 = zbo(obj, j);
                        iZbD3 = zbtk.zbD(i6 << 3);
                        iZbE = zbtk.zbD((iZbo2 >> 31) ^ (iZbo2 + iZbo2));
                        Zbh = iZbD3 + iZbE;
                        i4 += Zbh;
                    }
                    break;
                case 67:
                    if (zbM(obj, i6, i3)) {
                        long jZbt3 = zbt(obj, j);
                        iZbD3 = zbtk.zbD(i6 << 3);
                        iZbE = zbtk.zbE((jZbt3 >> 63) ^ (jZbt3 + jZbt3));
                        Zbh = iZbD3 + iZbE;
                        i4 += Zbh;
                    }
                    break;
                case 68:
                    if (zbM(obj, i6, i3)) {
                        Zbh = zbtk.zbz(i6, (zbvm) unsafe.getObject(obj, j), zbv(i3));
                        i4 += Zbh;
                    }
                    break;
            }
            i3 += 3;
            i5 = i;
            r1 = r16;
            z = false;
            i2 = 1048575;
        }
        int iZba2 = i4 + ((zbuf) obj).zbc.zba();
        if (!this.zbh) {
            return iZba2;
        }
        zbtu zbtuVar = ((zbub) obj).zbb;
        int iZbc = zbtuVar.zba.zbc();
        int iZbb = 0;
        for (int i27 = 0; i27 < iZbc; i27++) {
            Map.Entry entryZbg = zbtuVar.zba.zbg(i27);
            iZbb += zbtu.zbb((zbtt) ((zbwb) entryZbg).zba(), entryZbg.getValue());
        }
        for (Map.Entry entry2 : zbtuVar.zba.zbd()) {
            iZbb += zbtu.zbb((zbtt) entry2.getKey(), entry2.getValue());
        }
        return iZba2 + iZbb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final int zbb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < this.zbc.length; i4 += 3) {
            int iZbs = zbs(i4);
            int[] iArr = this.zbc;
            int i5 = 1048575 & iZbs;
            int iZbr = zbr(iZbs);
            int i6 = iArr[i4];
            long j = i5;
            int iHashCode = 37;
            switch (iZbr) {
                case 0:
                    i = i3 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zbws.zba(obj, j));
                    byte[] bArr = zbuo.zbb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i3 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zbws.zbb(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i3 * 53;
                    jDoubleToLongBits = zbws.zbd(obj, j);
                    byte[] bArr2 = zbuo.zbb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i3 * 53;
                    jDoubleToLongBits = zbws.zbd(obj, j);
                    byte[] bArr3 = zbuo.zbb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i3 * 53;
                    iFloatToIntBits = zbws.zbc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i3 * 53;
                    jDoubleToLongBits = zbws.zbd(obj, j);
                    byte[] bArr4 = zbuo.zbb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i3 * 53;
                    iFloatToIntBits = zbws.zbc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i3 * 53;
                    iFloatToIntBits = zbuo.zba(zbws.zbw(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i3 * 53;
                    iFloatToIntBits = ((String) zbws.zbf(obj, j)).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i3 * 53;
                    Object objZbf = zbws.zbf(obj, j);
                    if (objZbf != null) {
                        iHashCode = objZbf.hashCode();
                    }
                    i3 = i2 + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iFloatToIntBits = zbws.zbf(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i3 * 53;
                    iFloatToIntBits = zbws.zbc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i3 * 53;
                    iFloatToIntBits = zbws.zbc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i3 * 53;
                    iFloatToIntBits = zbws.zbc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i3 * 53;
                    jDoubleToLongBits = zbws.zbd(obj, j);
                    byte[] bArr5 = zbuo.zbb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i3 * 53;
                    iFloatToIntBits = zbws.zbc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i3 * 53;
                    jDoubleToLongBits = zbws.zbd(obj, j);
                    byte[] bArr6 = zbuo.zbb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i3 * 53;
                    Object objZbf2 = zbws.zbf(obj, j);
                    if (objZbf2 != null) {
                        iHashCode = objZbf2.hashCode();
                    }
                    i3 = i2 + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                case 39:
                case 40:
                case 41:
                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                case 44:
                case 45:
                case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                case 48:
                case 49:
                    i = i3 * 53;
                    iFloatToIntBits = zbws.zbf(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i3 * 53;
                    iFloatToIntBits = zbws.zbf(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zbm(obj, j));
                        byte[] bArr7 = zbuo.zbb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case BuildConfig.VERSION_CODE /* 52 */:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zbn(obj, j));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zbt(obj, j);
                        byte[] bArr8 = zbuo.zbb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zbt(obj, j);
                        byte[] bArr9 = zbuo.zbb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zbo(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case CapsuleController.PILL_DP /* 56 */:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zbt(obj, j);
                        byte[] bArr10 = zbuo.zbb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zbo(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zbuo.zba(zbN(obj, j));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = ((String) zbws.zbf(obj, j)).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zbws.zbf(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zbws.zbf(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zbo(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zbo(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zbo(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case VoiceCallTone.TONE_MS /* 65 */:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zbt(obj, j);
                        byte[] bArr11 = zbuo.zbb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zbo(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zbt(obj, j);
                        byte[] bArr12 = zbuo.zbb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (zbM(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zbws.zbf(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
            }
        }
        int iHashCode2 = (i3 * 53) + ((zbuf) obj).zbc.hashCode();
        return this.zbh ? (iHashCode2 * 53) + ((zbub) obj).zbb.zba.hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:526:0x0d8f A[PHI: r7 r9 r12 r29 r38
  0x0d8f: PHI (r7v87 int) = 
  (r7v63 int)
  (r7v64 int)
  (r7v65 int)
  (r7v66 int)
  (r7v67 int)
  (r7v68 int)
  (r7v70 int)
  (r7v71 int)
  (r7v77 int)
  (r7v82 int)
  (r7v88 int)
 binds: [B:523:0x0d77, B:520:0x0d53, B:517:0x0d33, B:514:0x0d14, B:511:0x0cf4, B:508:0x0cd3, B:501:0x0ca9, B:499:0x0c99, B:484:0x0c54, B:458:0x0b60, B:454:0x0b1f] A[DONT_GENERATE, DONT_INLINE]
  0x0d8f: PHI (r9v123 com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq) = 
  (r9v98 com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq)
  (r9v99 com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq)
  (r9v100 com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq)
  (r9v101 com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq)
  (r9v102 com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq)
  (r9v103 com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq)
  (r9v105 com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq)
  (r9v106 com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq)
  (r9v115 com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq)
  (r9v119 com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq)
  (r9v124 com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsq)
 binds: [B:523:0x0d77, B:520:0x0d53, B:517:0x0d33, B:514:0x0d14, B:511:0x0cf4, B:508:0x0cd3, B:501:0x0ca9, B:499:0x0c99, B:484:0x0c54, B:458:0x0b60, B:454:0x0b1f] A[DONT_GENERATE, DONT_INLINE]
  0x0d8f: PHI (r12v74 int) = 
  (r12v51 int)
  (r12v52 int)
  (r12v53 int)
  (r12v54 int)
  (r12v55 int)
  (r12v56 int)
  (r12v58 int)
  (r12v59 int)
  (r12v64 int)
  (r12v69 int)
  (r12v75 int)
 binds: [B:523:0x0d77, B:520:0x0d53, B:517:0x0d33, B:514:0x0d14, B:511:0x0cf4, B:508:0x0cd3, B:501:0x0ca9, B:499:0x0c99, B:484:0x0c54, B:458:0x0b60, B:454:0x0b1f] A[DONT_GENERATE, DONT_INLINE]
  0x0d8f: PHI (r29v31 int) = 
  (r29v13 int)
  (r29v14 int)
  (r29v15 int)
  (r29v16 int)
  (r29v17 int)
  (r29v18 int)
  (r29v20 int)
  (r29v21 int)
  (r29v24 int)
  (r29v28 int)
  (r29v32 int)
 binds: [B:523:0x0d77, B:520:0x0d53, B:517:0x0d33, B:514:0x0d14, B:511:0x0cf4, B:508:0x0cd3, B:501:0x0ca9, B:499:0x0c99, B:484:0x0c54, B:458:0x0b60, B:454:0x0b1f] A[DONT_GENERATE, DONT_INLINE]
  0x0d8f: PHI (r38v24 java.lang.String) = 
  (r38v8 java.lang.String)
  (r38v9 java.lang.String)
  (r38v10 java.lang.String)
  (r38v11 java.lang.String)
  (r38v12 java.lang.String)
  (r38v13 java.lang.String)
  (r38v15 java.lang.String)
  (r38v16 java.lang.String)
  (r21v1 java.lang.String)
  (r38v22 java.lang.String)
  (r38v25 java.lang.String)
 binds: [B:523:0x0d77, B:520:0x0d53, B:517:0x0d33, B:514:0x0d14, B:511:0x0cf4, B:508:0x0cd3, B:501:0x0ca9, B:499:0x0c99, B:484:0x0c54, B:458:0x0b60, B:454:0x0b1f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:541:0x0e07  */
    /* JADX WARN: Code duplicated, block: B:621:0x09b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x0d92 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:0x09c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:0x0da6 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v197 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwm] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    final int zbc(Object obj, byte[] bArr, int i, int i2, int i3, zbsq zbsqVar) throws IOException {
        String str;
        Unsafe unsafe;
        zbvp<T> zbvpVar;
        Object obj2;
        zbuj zbujVarZbu;
        int i4;
        int iZbl;
        int i5;
        int iZbq;
        int i6;
        int i7;
        int i8;
        int i9;
        zbsq zbsqVar2;
        int i10;
        int i11;
        Object obj3;
        zbvp<T> zbvpVar2;
        int i12;
        char c;
        zbvp<T> zbvpVar3;
        int i13;
        int i14;
        int iZbn;
        int i15;
        int i16;
        int i17;
        zbsq zbsqVar3;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        String str2;
        Unsafe unsafe2;
        Unsafe unsafe3;
        int iZbg;
        int iZbk;
        Object obj4;
        int i23;
        int iZbm;
        int i24;
        int iZbk2;
        int i25;
        int i26;
        Unsafe unsafe4;
        char c2;
        int i27;
        int iZbn2;
        int i28;
        zbsq zbsqVar4;
        int i29;
        int iZba;
        zbvp<T> zbvpVar4 = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        i2 = i2;
        i3 = i3;
        zbsq zbsqVar5 = zbsqVar;
        zbA(obj);
        Unsafe unsafe5 = zbb;
        int iZbj = i;
        int i30 = -1;
        int i31 = 0;
        int i32 = 0;
        int i33 = 0;
        int i34 = 1048575;
        while (true) {
            if (iZbj < i2) {
                int i35 = iZbj + 1;
                int i36 = bArr2[iZbj];
                if (i36 < 0) {
                    iZbl = zbsr.zbl(i36, bArr2, i35, zbsqVar5);
                    i4 = zbsqVar5.zba;
                } else {
                    i4 = i36;
                    iZbl = i35;
                }
                int i37 = i4 >>> 3;
                if (i37 > i30) {
                    iZbq = (i37 < zbvpVar4.zbe || i37 > zbvpVar4.zbf) ? -1 : zbvpVar4.zbq(i37, i31 / 3);
                    i5 = 0;
                } else if (i37 < zbvpVar4.zbe || i37 > zbvpVar4.zbf) {
                    i5 = 0;
                    iZbq = -1;
                } else {
                    i5 = 0;
                    iZbq = zbvpVar4.zbq(i37, 0);
                }
                if (iZbq != -1) {
                    int i38 = i4 & 7;
                    int[] iArr = zbvpVar4.zbc;
                    int i39 = i4;
                    int i40 = iArr[iZbq + 1];
                    str = "Failed to parse the message.";
                    int iZbr = zbr(i40);
                    long j = i40 & 1048575;
                    i11 = i37;
                    if (iZbr <= 17) {
                        int i41 = iArr[iZbq + 2];
                        int i42 = 1 << (i41 >>> 20);
                        int i43 = 1048575;
                        int i44 = i41 & 1048575;
                        int i45 = iZbl;
                        if (i44 != i34) {
                            if (i34 != 1048575) {
                                unsafe5.putInt(obj5, i34, i33);
                                i43 = 1048575;
                            }
                            i33 = i44 == i43 ? 0 : unsafe5.getInt(obj5, i44);
                            i9 = i44;
                        } else {
                            i9 = i34;
                        }
                        switch (iZbr) {
                            case 0:
                                zbvpVar3 = this;
                                i13 = iZbq;
                                i12 = i45;
                                i7 = i39 == true ? 1 : 0;
                                if (i38 != 1) {
                                    iZbq = i13;
                                    c = 3;
                                    i33 = i33;
                                    i15 = i12;
                                    unsafe5 = unsafe5;
                                    i6 = iZbq;
                                    unsafe = unsafe5;
                                    obj = obj5;
                                    i8 = i33;
                                    i10 = i15;
                                    str = str;
                                    i3 = i3;
                                    zbsqVar2 = zbsqVar5;
                                } else {
                                    iZbj = i12 + 8;
                                    i33 |= i42;
                                    zbws.zbo(obj5, j, Double.longBitsToDouble(zbsr.zbr(bArr2, i12)));
                                    i32 = i7;
                                    zbvpVar4 = zbvpVar3;
                                    i31 = i13;
                                    i30 = i11;
                                    i34 = i9;
                                }
                                break;
                            case 1:
                                zbvpVar3 = this;
                                i13 = iZbq;
                                i12 = i45;
                                i7 = i39 == true ? 1 : 0;
                                if (i38 != 5) {
                                    iZbq = i13;
                                    c = 3;
                                    i33 = i33;
                                    i15 = i12;
                                    unsafe5 = unsafe5;
                                    i6 = iZbq;
                                    unsafe = unsafe5;
                                    obj = obj5;
                                    i8 = i33;
                                    i10 = i15;
                                    str = str;
                                    i3 = i3;
                                    zbsqVar2 = zbsqVar5;
                                } else {
                                    iZbj = i12 + 4;
                                    i33 |= i42;
                                    zbws.zbp(obj5, j, Float.intBitsToFloat(zbsr.zbc(bArr2, i12)));
                                    i32 = i7;
                                    zbvpVar4 = zbvpVar3;
                                    i31 = i13;
                                    i30 = i11;
                                    i34 = i9;
                                }
                                break;
                            case 2:
                            case 3:
                                zbvpVar3 = this;
                                i13 = iZbq;
                                i12 = i45;
                                i7 = i39 == true ? 1 : 0;
                                if (i38 != 0) {
                                    iZbq = i13;
                                    c = 3;
                                    i33 = i33;
                                    i15 = i12;
                                    unsafe5 = unsafe5;
                                    i6 = iZbq;
                                    unsafe = unsafe5;
                                    obj = obj5;
                                    i8 = i33;
                                    i10 = i15;
                                    str = str;
                                    i3 = i3;
                                    zbsqVar2 = zbsqVar5;
                                } else {
                                    i14 = i42 | i33;
                                    iZbn = zbsr.zbn(bArr2, i12, zbsqVar5);
                                    unsafe5.putLong(obj, j, zbsqVar5.zbb);
                                    i32 = i7;
                                    zbvpVar4 = zbvpVar3;
                                    i31 = i13;
                                    i33 = i14;
                                    iZbj = iZbn;
                                    i30 = i11;
                                    i34 = i9;
                                }
                                break;
                            case 4:
                            case 11:
                                zbvpVar3 = this;
                                i13 = iZbq;
                                i12 = i45;
                                i7 = i39 == true ? 1 : 0;
                                if (i38 != 0) {
                                    iZbq = i13;
                                    c = 3;
                                    i33 = i33;
                                    i15 = i12;
                                    unsafe5 = unsafe5;
                                    i6 = iZbq;
                                    unsafe = unsafe5;
                                    obj = obj5;
                                    i8 = i33;
                                    i10 = i15;
                                    str = str;
                                    i3 = i3;
                                    zbsqVar2 = zbsqVar5;
                                } else {
                                    i33 |= i42;
                                    iZbj = zbsr.zbk(bArr2, i12, zbsqVar5);
                                    unsafe5.putInt(obj5, j, zbsqVar5.zba);
                                    i32 = i7;
                                    zbvpVar4 = zbvpVar3;
                                    i31 = i13;
                                    i30 = i11;
                                    i34 = i9;
                                }
                                break;
                            case 5:
                            case 14:
                                zbvpVar3 = this;
                                i13 = iZbq;
                                i12 = i45;
                                i7 = i39 == true ? 1 : 0;
                                if (i38 != 1) {
                                    iZbq = i13;
                                    c = 3;
                                    i33 = i33;
                                    i15 = i12;
                                    unsafe5 = unsafe5;
                                    i6 = iZbq;
                                    unsafe = unsafe5;
                                    obj = obj5;
                                    i8 = i33;
                                    i10 = i15;
                                    str = str;
                                    i3 = i3;
                                    zbsqVar2 = zbsqVar5;
                                } else {
                                    iZbn = i12 + 8;
                                    i14 = i42 | i33;
                                    unsafe5.putLong(obj, j, zbsr.zbr(bArr2, i12));
                                    i32 = i7;
                                    zbvpVar4 = zbvpVar3;
                                    i31 = i13;
                                    i33 = i14;
                                    iZbj = iZbn;
                                    i30 = i11;
                                    i34 = i9;
                                }
                                break;
                            case 6:
                            case 13:
                                zbvpVar3 = this;
                                i13 = iZbq;
                                i12 = i45;
                                i7 = i39 == true ? 1 : 0;
                                if (i38 != 5) {
                                    iZbq = i13;
                                    c = 3;
                                    i33 = i33;
                                    i15 = i12;
                                    unsafe5 = unsafe5;
                                    i6 = iZbq;
                                    unsafe = unsafe5;
                                    obj = obj5;
                                    i8 = i33;
                                    i10 = i15;
                                    str = str;
                                    i3 = i3;
                                    zbsqVar2 = zbsqVar5;
                                } else {
                                    iZbj = i12 + 4;
                                    i33 |= i42;
                                    unsafe5.putInt(obj5, j, zbsr.zbc(bArr2, i12));
                                    i32 = i7;
                                    zbvpVar4 = zbvpVar3;
                                    i31 = i13;
                                    i30 = i11;
                                    i34 = i9;
                                }
                                break;
                            case 7:
                                zbvpVar3 = this;
                                i13 = iZbq;
                                i12 = i45;
                                i7 = i39 == true ? 1 : 0;
                                if (i38 != 0) {
                                    iZbq = i13;
                                    c = 3;
                                    i33 = i33;
                                    i15 = i12;
                                    unsafe5 = unsafe5;
                                    i6 = iZbq;
                                    unsafe = unsafe5;
                                    obj = obj5;
                                    i8 = i33;
                                    i10 = i15;
                                    str = str;
                                    i3 = i3;
                                    zbsqVar2 = zbsqVar5;
                                } else {
                                    i33 |= i42;
                                    iZbj = zbsr.zbn(bArr2, i12, zbsqVar5);
                                    zbws.zbm(obj5, j, zbsqVar5.zbb != 0);
                                    i32 = i7;
                                    zbvpVar4 = zbvpVar3;
                                    i31 = i13;
                                    i30 = i11;
                                    i34 = i9;
                                }
                                break;
                            case 8:
                                zbvpVar3 = this;
                                i13 = iZbq;
                                i12 = i45;
                                i7 = i39 == true ? 1 : 0;
                                if (i38 != 2) {
                                    iZbq = i13;
                                    c = 3;
                                    i33 = i33;
                                    i15 = i12;
                                    unsafe5 = unsafe5;
                                    i6 = iZbq;
                                    unsafe = unsafe5;
                                    obj = obj5;
                                    i8 = i33;
                                    i10 = i15;
                                    str = str;
                                    i3 = i3;
                                    zbsqVar2 = zbsqVar5;
                                } else {
                                    i33 |= i42;
                                    iZbj = (i40 & 536870912) != 0 ? zbsr.zbi(bArr2, i12, zbsqVar5) : zbsr.zbh(bArr2, i12, zbsqVar5);
                                    unsafe5.putObject(obj5, j, zbsqVar5.zbc);
                                    i32 = i7;
                                    zbvpVar4 = zbvpVar3;
                                    i31 = i13;
                                    i30 = i11;
                                    i34 = i9;
                                }
                                break;
                            case 9:
                                zbvpVar3 = this;
                                i13 = iZbq;
                                i16 = i45;
                                i7 = i39 == true ? 1 : 0;
                                if (i38 != 2) {
                                    iZbq = i13;
                                    c = 3;
                                    i15 = i16;
                                    i33 = i33;
                                    unsafe5 = unsafe5;
                                    zbsqVar5 = zbsqVar5;
                                    i11 = i11;
                                    i6 = iZbq;
                                    unsafe = unsafe5;
                                    obj = obj5;
                                    i8 = i33;
                                    i10 = i15;
                                    str = str;
                                    i3 = i3;
                                    zbsqVar2 = zbsqVar5;
                                } else {
                                    Object objZbx = zbvpVar3.zbx(obj5, i13);
                                    iZbj = zbsr.zbp(objZbx, zbvpVar3.zbv(i13), bArr, i16, i2, zbsqVar);
                                    zbvpVar3.zbF(obj5, i13, objZbx);
                                    i32 = i7 == true ? 1 : 0;
                                    zbvpVar4 = zbvpVar3;
                                    i31 = i13;
                                    i33 = i42 | i33;
                                    i30 = i11;
                                    i34 = i9;
                                }
                                break;
                            case 10:
                                zbvpVar3 = this;
                                i13 = iZbq;
                                i16 = i45;
                                i7 = i39 == true ? 1 : 0;
                                if (i38 != 2) {
                                    iZbq = i13;
                                    c = 3;
                                    i15 = i16;
                                    i33 = i33;
                                    unsafe5 = unsafe5;
                                    zbsqVar5 = zbsqVar5;
                                    i11 = i11;
                                    i6 = iZbq;
                                    unsafe = unsafe5;
                                    obj = obj5;
                                    i8 = i33;
                                    i10 = i15;
                                    str = str;
                                    i3 = i3;
                                    zbsqVar2 = zbsqVar5;
                                } else {
                                    i33 |= i42;
                                    iZbj = zbsr.zba(bArr2, i16, zbsqVar5);
                                    unsafe5.putObject(obj5, j, zbsqVar5.zbc);
                                    i32 = i7;
                                    zbvpVar4 = zbvpVar3;
                                    i31 = i13;
                                    i30 = i11;
                                    i34 = i9;
                                }
                                break;
                            case 12:
                                i13 = iZbq;
                                i17 = i45;
                                i7 = i39 == true ? 1 : 0;
                                if (i38 != 0) {
                                    iZbq = i13;
                                    c = 3;
                                    i15 = i17;
                                    zbsqVar5 = zbsqVar5;
                                    i11 = i11;
                                    i6 = iZbq;
                                    unsafe = unsafe5;
                                    obj = obj5;
                                    i8 = i33;
                                    i10 = i15;
                                    str = str;
                                    i3 = i3;
                                    zbsqVar2 = zbsqVar5;
                                } else {
                                    iZbj = zbsr.zbk(bArr2, i17, zbsqVar5);
                                    int i46 = zbsqVar5.zba;
                                    zbvpVar3 = this;
                                    zbuj zbujVarZbu2 = zbvpVar3.zbu(i13);
                                    if ((i40 & Integer.MIN_VALUE) == 0 || zbujVarZbu2 == null || zbujVarZbu2.zba(i46)) {
                                        i33 |= i42;
                                        unsafe5.putInt(obj5, j, i46);
                                    } else {
                                        zbd(obj).zbj(i7 == true ? 1 : 0, Long.valueOf(i46));
                                    }
                                    i32 = i7;
                                    zbvpVar4 = zbvpVar3;
                                    i31 = i13;
                                    i30 = i11;
                                    i34 = i9;
                                }
                                break;
                            case 15:
                                int i47 = iZbq;
                                i17 = i45;
                                i7 = i39 == true ? 1 : 0;
                                if (i38 != 0) {
                                    iZbq = i47;
                                    c = 3;
                                    i15 = i17;
                                    zbsqVar5 = zbsqVar5;
                                    i11 = i11;
                                    i6 = iZbq;
                                    unsafe = unsafe5;
                                    obj = obj5;
                                    i8 = i33;
                                    i10 = i15;
                                    str = str;
                                    i3 = i3;
                                    zbsqVar2 = zbsqVar5;
                                } else {
                                    i33 |= i42;
                                    iZbj = zbsr.zbk(bArr2, i17, zbsqVar5);
                                    unsafe5.putInt(obj5, j, zbtg.zbb(zbsqVar5.zba));
                                    i32 = i7 == true ? 1 : 0;
                                    i31 = i47;
                                    i30 = i11;
                                    i34 = i9;
                                    zbvpVar4 = this;
                                }
                                break;
                            case 16:
                                if (i38 != 0) {
                                    i7 = i39 == true ? 1 : 0;
                                    i15 = i45;
                                    i33 = i33;
                                    unsafe5 = unsafe5;
                                    zbsqVar5 = zbsqVar5;
                                    i11 = i11;
                                    c = 3;
                                    i6 = iZbq;
                                    unsafe = unsafe5;
                                    obj = obj5;
                                    i8 = i33;
                                    i10 = i15;
                                    str = str;
                                    i3 = i3;
                                    zbsqVar2 = zbsqVar5;
                                } else {
                                    int iZbn3 = zbsr.zbn(bArr2, i45, zbsqVar5);
                                    unsafe5.putLong(obj, j, zbtg.zbc(zbsqVar5.zbb));
                                    i32 = i39 == true ? 1 : 0;
                                    i33 |= i42;
                                    iZbj = iZbn3;
                                    i31 = iZbq;
                                    i30 = i11;
                                    i34 = i9;
                                    zbvpVar4 = this;
                                }
                                break;
                            default:
                                int i48 = iZbq;
                                i12 = i45;
                                i7 = i39 == true ? 1 : 0;
                                if (i38 != 3) {
                                    c = 3;
                                    iZbq = i48;
                                    i33 = i33;
                                    i15 = i12;
                                    unsafe5 = unsafe5;
                                    i6 = iZbq;
                                    unsafe = unsafe5;
                                    obj = obj5;
                                    i8 = i33;
                                    i10 = i15;
                                    str = str;
                                    i3 = i3;
                                    zbsqVar2 = zbsqVar5;
                                } else {
                                    Object objZbx2 = zbx(obj5, i48);
                                    int iZbo = zbsr.zbo(objZbx2, zbv(i48), bArr, i12, i2, (i11 << 3) | 4, zbsqVar);
                                    zbF(obj5, i48, objZbx2);
                                    i3 = i3;
                                    zbsqVar5 = zbsqVar;
                                    i32 = i7 == true ? 1 : 0;
                                    zbvpVar4 = this;
                                    unsafe5 = unsafe5;
                                    i2 = i2;
                                    iZbj = iZbo;
                                    i34 = i9;
                                    i33 |= i42;
                                    i31 = i48;
                                    i30 = i11;
                                }
                                break;
                        }
                    } else {
                        int i49 = iZbl;
                        i8 = i33;
                        i9 = i34;
                        Unsafe unsafe6 = unsafe5;
                        zbsq zbsqVar6 = zbsqVar5;
                        int i50 = i2;
                        zbvp<T> zbvpVar5 = zbvpVar4;
                        i7 = i39 == true ? 1 : 0;
                        if (iZbr != 27) {
                            zbvp<T> zbvpVar6 = zbvpVar5;
                            i18 = i11;
                            int i51 = iZbq;
                            Unsafe unsafe7 = unsafe6;
                            if (iZbr <= 49) {
                                long j2 = i40;
                                Unsafe unsafe8 = zbb;
                                zbun zbunVarZbd = (zbun) unsafe8.getObject(obj5, j);
                                if (!zbunVarZbd.zbc()) {
                                    int size = zbunVarZbd.size();
                                    zbunVarZbd = zbunVarZbd.zbd(size != 0 ? size + size : 10);
                                    unsafe8.putObject(obj5, j, zbunVarZbd);
                                }
                                zbun zbunVar = zbunVarZbd;
                                switch (iZbr) {
                                    case 18:
                                    case 35:
                                        i21 = i50;
                                        i18 = i18;
                                        i22 = i49;
                                        str2 = str;
                                        i20 = i51;
                                        unsafe2 = unsafe7;
                                        zbsqVar3 = zbsqVar6;
                                        if (i38 != 2) {
                                            if (i38 == 1) {
                                                iZbj = i22 + 8;
                                                int i52 = zbsr.zba;
                                                zbtm zbtmVar = (zbtm) zbunVar;
                                                zbtmVar.zbf(Double.longBitsToDouble(zbsr.zbr(bArr2, i22)));
                                                while (iZbj < i21) {
                                                    int iZbk3 = zbsr.zbk(bArr2, iZbj, zbsqVar3);
                                                    if (i7 == zbsqVar3.zba) {
                                                        zbtmVar.zbf(Double.longBitsToDouble(zbsr.zbr(bArr2, iZbk3)));
                                                        iZbj = iZbk3 + 8;
                                                    }
                                                }
                                            }
                                            str = str2;
                                            zbvpVar6 = this;
                                            iZbj = i22;
                                            if (iZbj != i22) {
                                                i10 = iZbj;
                                                unsafe = unsafe2;
                                                zbsqVar2 = zbsqVar3;
                                                i6 = i20;
                                                str = str;
                                                i11 = i18;
                                            } else {
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                zbvpVar4 = zbvpVar6;
                                                i2 = i21;
                                                i31 = i20;
                                                i33 = i8;
                                                i34 = i9;
                                                i30 = i18;
                                                obj5 = obj;
                                                zbsqVar5 = zbsqVar3;
                                                unsafe5 = unsafe2;
                                            }
                                        } else {
                                            int i53 = zbsr.zba;
                                            zbtm zbtmVar2 = (zbtm) zbunVar;
                                            iZbj = zbsr.zbk(bArr2, i22, zbsqVar3);
                                            int i54 = zbsqVar3.zba + iZbj;
                                            while (iZbj < i54) {
                                                zbtmVar2.zbf(Double.longBitsToDouble(zbsr.zbr(bArr2, iZbj)));
                                                iZbj += 8;
                                            }
                                            if (iZbj != i54) {
                                                throw new zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str = str2;
                                        zbvpVar6 = this;
                                        if (iZbj != i22) {
                                            i10 = iZbj;
                                            unsafe = unsafe2;
                                            zbsqVar2 = zbsqVar3;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                        } else {
                                            i3 = i3;
                                            i32 = i7 == true ? 1 : 0;
                                            zbvpVar4 = zbvpVar6;
                                            i2 = i21;
                                            i31 = i20;
                                            i33 = i8;
                                            i34 = i9;
                                            i30 = i18;
                                            obj5 = obj;
                                            zbsqVar5 = zbsqVar3;
                                            unsafe5 = unsafe2;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        i21 = i50;
                                        i18 = i18;
                                        i22 = i49;
                                        str2 = str;
                                        i20 = i51;
                                        unsafe2 = unsafe7;
                                        zbsqVar3 = zbsqVar6;
                                        if (i38 != 2) {
                                            if (i38 == 5) {
                                                iZbj = i22 + 4;
                                                int i55 = zbsr.zba;
                                                zbtw zbtwVar = (zbtw) zbunVar;
                                                zbtwVar.zbg(Float.intBitsToFloat(zbsr.zbc(bArr2, i22)));
                                                while (iZbj < i21) {
                                                    int iZbk4 = zbsr.zbk(bArr2, iZbj, zbsqVar3);
                                                    if (i7 == zbsqVar3.zba) {
                                                        zbtwVar.zbg(Float.intBitsToFloat(zbsr.zbc(bArr2, iZbk4)));
                                                        iZbj = iZbk4 + 4;
                                                    }
                                                }
                                            }
                                            str = str2;
                                            zbvpVar6 = this;
                                            iZbj = i22;
                                            if (iZbj != i22) {
                                                i10 = iZbj;
                                                unsafe = unsafe2;
                                                zbsqVar2 = zbsqVar3;
                                                i6 = i20;
                                                str = str;
                                                i11 = i18;
                                            } else {
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                zbvpVar4 = zbvpVar6;
                                                i2 = i21;
                                                i31 = i20;
                                                i33 = i8;
                                                i34 = i9;
                                                i30 = i18;
                                                obj5 = obj;
                                                zbsqVar5 = zbsqVar3;
                                                unsafe5 = unsafe2;
                                            }
                                        } else {
                                            int i56 = zbsr.zba;
                                            zbtw zbtwVar2 = (zbtw) zbunVar;
                                            iZbj = zbsr.zbk(bArr2, i22, zbsqVar3);
                                            int i57 = zbsqVar3.zba + iZbj;
                                            while (iZbj < i57) {
                                                zbtwVar2.zbg(Float.intBitsToFloat(zbsr.zbc(bArr2, iZbj)));
                                                iZbj += 4;
                                            }
                                            if (iZbj != i57) {
                                                throw new zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str = str2;
                                        zbvpVar6 = this;
                                        if (iZbj != i22) {
                                            i10 = iZbj;
                                            unsafe = unsafe2;
                                            zbsqVar2 = zbsqVar3;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                        } else {
                                            i3 = i3;
                                            i32 = i7 == true ? 1 : 0;
                                            zbvpVar4 = zbvpVar6;
                                            i2 = i21;
                                            i31 = i20;
                                            i33 = i8;
                                            i34 = i9;
                                            i30 = i18;
                                            obj5 = obj;
                                            zbsqVar5 = zbsqVar3;
                                            unsafe5 = unsafe2;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                                        i21 = i50;
                                        i18 = i18;
                                        i22 = i49;
                                        str2 = str;
                                        i20 = i51;
                                        unsafe2 = unsafe7;
                                        zbsqVar3 = zbsqVar6;
                                        if (i38 != 2) {
                                            if (i38 == 0) {
                                                int i58 = zbsr.zba;
                                                zbva zbvaVar = (zbva) zbunVar;
                                                iZbj = zbsr.zbn(bArr2, i22, zbsqVar3);
                                                zbvaVar.zbg(zbsqVar3.zbb);
                                                while (iZbj < i21) {
                                                    int iZbk5 = zbsr.zbk(bArr2, iZbj, zbsqVar3);
                                                    if (i7 == zbsqVar3.zba) {
                                                        iZbj = zbsr.zbn(bArr2, iZbk5, zbsqVar3);
                                                        zbvaVar.zbg(zbsqVar3.zbb);
                                                    }
                                                }
                                            }
                                            str = str2;
                                            zbvpVar6 = this;
                                            iZbj = i22;
                                            if (iZbj != i22) {
                                                i10 = iZbj;
                                                unsafe = unsafe2;
                                                zbsqVar2 = zbsqVar3;
                                                i6 = i20;
                                                str = str;
                                                i11 = i18;
                                            } else {
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                zbvpVar4 = zbvpVar6;
                                                i2 = i21;
                                                i31 = i20;
                                                i33 = i8;
                                                i34 = i9;
                                                i30 = i18;
                                                obj5 = obj;
                                                zbsqVar5 = zbsqVar3;
                                                unsafe5 = unsafe2;
                                            }
                                        } else {
                                            int i59 = zbsr.zba;
                                            zbva zbvaVar2 = (zbva) zbunVar;
                                            iZbj = zbsr.zbk(bArr2, i22, zbsqVar3);
                                            int i60 = zbsqVar3.zba + iZbj;
                                            while (iZbj < i60) {
                                                iZbj = zbsr.zbn(bArr2, iZbj, zbsqVar3);
                                                zbvaVar2.zbg(zbsqVar3.zbb);
                                            }
                                            if (iZbj != i60) {
                                                throw new zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str = str2;
                                        zbvpVar6 = this;
                                        if (iZbj != i22) {
                                            i10 = iZbj;
                                            unsafe = unsafe2;
                                            zbsqVar2 = zbsqVar3;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                        } else {
                                            i3 = i3;
                                            i32 = i7 == true ? 1 : 0;
                                            zbvpVar4 = zbvpVar6;
                                            i2 = i21;
                                            i31 = i20;
                                            i33 = i8;
                                            i34 = i9;
                                            i30 = i18;
                                            obj5 = obj;
                                            zbsqVar5 = zbsqVar3;
                                            unsafe5 = unsafe2;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                                        i18 = i18;
                                        i22 = i49;
                                        str2 = str;
                                        i20 = i51;
                                        unsafe3 = unsafe7;
                                        if (i38 != 2) {
                                            if (i38 == 0) {
                                                zbsqVar3 = zbsqVar6;
                                                unsafe2 = unsafe3;
                                                i21 = i50;
                                                iZbj = zbsr.zbm(i7 == true ? 1 : 0, bArr, i22, i2, zbunVar, zbsqVar);
                                            }
                                            zbsqVar3 = zbsqVar6;
                                            unsafe2 = unsafe3;
                                            i21 = i50;
                                            str = str2;
                                            zbvpVar6 = this;
                                            iZbj = i22;
                                            if (iZbj != i22) {
                                                i10 = iZbj;
                                                unsafe = unsafe2;
                                                zbsqVar2 = zbsqVar3;
                                                i6 = i20;
                                                str = str;
                                                i11 = i18;
                                            } else {
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                zbvpVar4 = zbvpVar6;
                                                i2 = i21;
                                                i31 = i20;
                                                i33 = i8;
                                                i34 = i9;
                                                i30 = i18;
                                                obj5 = obj;
                                                zbsqVar5 = zbsqVar3;
                                                unsafe5 = unsafe2;
                                            }
                                        } else {
                                            iZbg = zbsr.zbg(bArr2, i22, zbunVar, zbsqVar6);
                                            zbsqVar3 = zbsqVar6;
                                            iZbj = iZbg;
                                            unsafe2 = unsafe3;
                                            i21 = i50;
                                        }
                                        str = str2;
                                        zbvpVar6 = this;
                                        if (iZbj != i22) {
                                            i10 = iZbj;
                                            unsafe = unsafe2;
                                            zbsqVar2 = zbsqVar3;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                        } else {
                                            i3 = i3;
                                            i32 = i7 == true ? 1 : 0;
                                            zbvpVar4 = zbvpVar6;
                                            i2 = i21;
                                            i31 = i20;
                                            i33 = i8;
                                            i34 = i9;
                                            i30 = i18;
                                            obj5 = obj;
                                            zbsqVar5 = zbsqVar3;
                                            unsafe5 = unsafe2;
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                                        i18 = i18;
                                        i22 = i49;
                                        str2 = str;
                                        i20 = i51;
                                        unsafe3 = unsafe7;
                                        if (i38 != 2) {
                                            if (i38 == 1) {
                                                iZbg = i22 + 8;
                                                int i61 = zbsr.zba;
                                                zbva zbvaVar3 = (zbva) zbunVar;
                                                zbvaVar3.zbg(zbsr.zbr(bArr2, i22));
                                                while (iZbg < i50) {
                                                    int iZbk6 = zbsr.zbk(bArr2, iZbg, zbsqVar6);
                                                    if (i7 == zbsqVar6.zba) {
                                                        zbvaVar3.zbg(zbsr.zbr(bArr2, iZbk6));
                                                        iZbg = iZbk6 + 8;
                                                    }
                                                }
                                            }
                                            zbsqVar3 = zbsqVar6;
                                            unsafe2 = unsafe3;
                                            i21 = i50;
                                            str = str2;
                                            zbvpVar6 = this;
                                            iZbj = i22;
                                            if (iZbj != i22) {
                                                i10 = iZbj;
                                                unsafe = unsafe2;
                                                zbsqVar2 = zbsqVar3;
                                                i6 = i20;
                                                str = str;
                                                i11 = i18;
                                            } else {
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                zbvpVar4 = zbvpVar6;
                                                i2 = i21;
                                                i31 = i20;
                                                i33 = i8;
                                                i34 = i9;
                                                i30 = i18;
                                                obj5 = obj;
                                                zbsqVar5 = zbsqVar3;
                                                unsafe5 = unsafe2;
                                            }
                                        } else {
                                            int i62 = zbsr.zba;
                                            zbva zbvaVar4 = (zbva) zbunVar;
                                            iZbg = zbsr.zbk(bArr2, i22, zbsqVar6);
                                            int i63 = zbsqVar6.zba + iZbg;
                                            while (iZbg < i63) {
                                                zbvaVar4.zbg(zbsr.zbr(bArr2, iZbg));
                                                iZbg += 8;
                                            }
                                            if (iZbg != i63) {
                                                throw new zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        zbsqVar3 = zbsqVar6;
                                        iZbj = iZbg;
                                        unsafe2 = unsafe3;
                                        i21 = i50;
                                        str = str2;
                                        zbvpVar6 = this;
                                        if (iZbj != i22) {
                                            i10 = iZbj;
                                            unsafe = unsafe2;
                                            zbsqVar2 = zbsqVar3;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                        } else {
                                            i3 = i3;
                                            i32 = i7 == true ? 1 : 0;
                                            zbvpVar4 = zbvpVar6;
                                            i2 = i21;
                                            i31 = i20;
                                            i33 = i8;
                                            i34 = i9;
                                            i30 = i18;
                                            obj5 = obj;
                                            zbsqVar5 = zbsqVar3;
                                            unsafe5 = unsafe2;
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        i18 = i18;
                                        i22 = i49;
                                        str2 = str;
                                        i20 = i51;
                                        unsafe3 = unsafe7;
                                        if (i38 != 2) {
                                            if (i38 == 5) {
                                                iZbg = i22 + 4;
                                                int i64 = zbsr.zba;
                                                zbug zbugVar = (zbug) zbunVar;
                                                zbugVar.zbg(zbsr.zbc(bArr2, i22));
                                                while (iZbg < i50) {
                                                    int iZbk7 = zbsr.zbk(bArr2, iZbg, zbsqVar6);
                                                    if (i7 == zbsqVar6.zba) {
                                                        zbugVar.zbg(zbsr.zbc(bArr2, iZbk7));
                                                        iZbg = iZbk7 + 4;
                                                    }
                                                }
                                            }
                                            zbsqVar3 = zbsqVar6;
                                            unsafe2 = unsafe3;
                                            i21 = i50;
                                            str = str2;
                                            zbvpVar6 = this;
                                            iZbj = i22;
                                            if (iZbj != i22) {
                                                i10 = iZbj;
                                                unsafe = unsafe2;
                                                zbsqVar2 = zbsqVar3;
                                                i6 = i20;
                                                str = str;
                                                i11 = i18;
                                            } else {
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                zbvpVar4 = zbvpVar6;
                                                i2 = i21;
                                                i31 = i20;
                                                i33 = i8;
                                                i34 = i9;
                                                i30 = i18;
                                                obj5 = obj;
                                                zbsqVar5 = zbsqVar3;
                                                unsafe5 = unsafe2;
                                            }
                                        } else {
                                            int i65 = zbsr.zba;
                                            zbug zbugVar2 = (zbug) zbunVar;
                                            iZbg = zbsr.zbk(bArr2, i22, zbsqVar6);
                                            int i66 = zbsqVar6.zba + iZbg;
                                            while (iZbg < i66) {
                                                zbugVar2.zbg(zbsr.zbc(bArr2, iZbg));
                                                iZbg += 4;
                                            }
                                            if (iZbg != i66) {
                                                throw new zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        zbsqVar3 = zbsqVar6;
                                        iZbj = iZbg;
                                        unsafe2 = unsafe3;
                                        i21 = i50;
                                        str = str2;
                                        zbvpVar6 = this;
                                        if (iZbj != i22) {
                                            i10 = iZbj;
                                            unsafe = unsafe2;
                                            zbsqVar2 = zbsqVar3;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                        } else {
                                            i3 = i3;
                                            i32 = i7 == true ? 1 : 0;
                                            zbvpVar4 = zbvpVar6;
                                            i2 = i21;
                                            i31 = i20;
                                            i33 = i8;
                                            i34 = i9;
                                            i30 = i18;
                                            obj5 = obj;
                                            zbsqVar5 = zbsqVar3;
                                            unsafe5 = unsafe2;
                                        }
                                        break;
                                    case 25:
                                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                                        i18 = i18;
                                        i22 = i49;
                                        str2 = str;
                                        i20 = i51;
                                        unsafe3 = unsafe7;
                                        if (i38 != 2) {
                                            if (i38 == 0) {
                                                int i67 = zbsr.zba;
                                                zbss zbssVar = (zbss) zbunVar;
                                                iZbg = zbsr.zbn(bArr2, i22, zbsqVar6);
                                                zbssVar.zbe(zbsqVar6.zbb != 0);
                                                while (iZbg < i50) {
                                                    int iZbk8 = zbsr.zbk(bArr2, iZbg, zbsqVar6);
                                                    if (i7 == zbsqVar6.zba) {
                                                        iZbg = zbsr.zbn(bArr2, iZbk8, zbsqVar6);
                                                        zbssVar.zbe(zbsqVar6.zbb != 0);
                                                    }
                                                }
                                            }
                                            zbsqVar3 = zbsqVar6;
                                            unsafe2 = unsafe3;
                                            i21 = i50;
                                            str = str2;
                                            zbvpVar6 = this;
                                            iZbj = i22;
                                            if (iZbj != i22) {
                                                i10 = iZbj;
                                                unsafe = unsafe2;
                                                zbsqVar2 = zbsqVar3;
                                                i6 = i20;
                                                str = str;
                                                i11 = i18;
                                            } else {
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                zbvpVar4 = zbvpVar6;
                                                i2 = i21;
                                                i31 = i20;
                                                i33 = i8;
                                                i34 = i9;
                                                i30 = i18;
                                                obj5 = obj;
                                                zbsqVar5 = zbsqVar3;
                                                unsafe5 = unsafe2;
                                            }
                                        } else {
                                            int i68 = zbsr.zba;
                                            zbss zbssVar2 = (zbss) zbunVar;
                                            iZbg = zbsr.zbk(bArr2, i22, zbsqVar6);
                                            int i69 = zbsqVar6.zba + iZbg;
                                            while (iZbg < i69) {
                                                iZbg = zbsr.zbn(bArr2, iZbg, zbsqVar6);
                                                zbssVar2.zbe(zbsqVar6.zbb != 0);
                                            }
                                            if (iZbg != i69) {
                                                throw new zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        zbsqVar3 = zbsqVar6;
                                        iZbj = iZbg;
                                        unsafe2 = unsafe3;
                                        i21 = i50;
                                        str = str2;
                                        zbvpVar6 = this;
                                        if (iZbj != i22) {
                                            i10 = iZbj;
                                            unsafe = unsafe2;
                                            zbsqVar2 = zbsqVar3;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                        } else {
                                            i3 = i3;
                                            i32 = i7 == true ? 1 : 0;
                                            zbvpVar4 = zbvpVar6;
                                            i2 = i21;
                                            i31 = i20;
                                            i33 = i8;
                                            i34 = i9;
                                            i30 = i18;
                                            obj5 = obj;
                                            zbsqVar5 = zbsqVar3;
                                            unsafe5 = unsafe2;
                                        }
                                        break;
                                    case 26:
                                        i18 = i18;
                                        i20 = i51;
                                        if (i38 == 2) {
                                            if ((j2 & 536870912) == 0) {
                                                i22 = i49;
                                                iZbk = zbsr.zbk(bArr2, i22, zbsqVar6);
                                                int i70 = zbsqVar6.zba;
                                                if (i70 < 0) {
                                                    throw new zbuq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i70 == 0) {
                                                    obj4 = "";
                                                    zbunVar.add(obj4);
                                                } else {
                                                    obj4 = "";
                                                    zbunVar.add(new String(bArr2, iZbk, i70, zbuo.zba));
                                                    iZbk += i70;
                                                }
                                                while (iZbk < i50) {
                                                    int iZbk9 = zbsr.zbk(bArr2, iZbk, zbsqVar6);
                                                    if (i7 == zbsqVar6.zba) {
                                                        iZbk = zbsr.zbk(bArr2, iZbk9, zbsqVar6);
                                                        int i71 = zbsqVar6.zba;
                                                        if (i71 < 0) {
                                                            throw new zbuq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i71 == 0) {
                                                            zbunVar.add(obj4);
                                                        } else {
                                                            zbunVar.add(new String(bArr2, iZbk, i71, zbuo.zba));
                                                            iZbk += i71;
                                                        }
                                                    }
                                                }
                                            } else {
                                                i22 = i49;
                                                iZbk = zbsr.zbk(bArr2, i22, zbsqVar6);
                                                int i72 = zbsqVar6.zba;
                                                if (i72 < 0) {
                                                    throw new zbuq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i72 == 0) {
                                                    zbunVar.add("");
                                                } else {
                                                    int i73 = iZbk + i72;
                                                    if (!zbwv.zbd(bArr2, iZbk, i73)) {
                                                        throw new zbuq("Protocol message had invalid UTF-8.");
                                                    }
                                                    zbunVar.add(new String(bArr2, iZbk, i72, zbuo.zba));
                                                    iZbk = i73;
                                                }
                                                while (iZbk < i50) {
                                                    int iZbk10 = zbsr.zbk(bArr2, iZbk, zbsqVar6);
                                                    if (i7 == zbsqVar6.zba) {
                                                        iZbk = zbsr.zbk(bArr2, iZbk10, zbsqVar6);
                                                        int i74 = zbsqVar6.zba;
                                                        if (i74 < 0) {
                                                            throw new zbuq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i74 == 0) {
                                                            zbunVar.add("");
                                                        } else {
                                                            int i75 = iZbk + i74;
                                                            if (!zbwv.zbd(bArr2, iZbk, i75)) {
                                                                throw new zbuq("Protocol message had invalid UTF-8.");
                                                            }
                                                            zbunVar.add(new String(bArr2, iZbk, i74, zbuo.zba));
                                                            iZbk = i75;
                                                        }
                                                    }
                                                }
                                            }
                                            zbvpVar6 = this;
                                            zbsqVar3 = zbsqVar6;
                                            iZbj = iZbk;
                                            unsafe2 = unsafe7;
                                            str = str;
                                            i21 = i50;
                                        } else {
                                            i22 = i49;
                                            zbvpVar6 = this;
                                            zbsqVar3 = zbsqVar6;
                                            unsafe2 = unsafe7;
                                            str = str;
                                            i21 = i50;
                                            iZbj = i22;
                                        }
                                        if (iZbj != i22) {
                                            i10 = iZbj;
                                            unsafe = unsafe2;
                                            zbsqVar2 = zbsqVar3;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                        } else {
                                            i3 = i3;
                                            i32 = i7 == true ? 1 : 0;
                                            zbvpVar4 = zbvpVar6;
                                            i2 = i21;
                                            i31 = i20;
                                            i33 = i8;
                                            i34 = i9;
                                            i30 = i18;
                                            obj5 = obj;
                                            zbsqVar5 = zbsqVar3;
                                            unsafe5 = unsafe2;
                                        }
                                        break;
                                    case 27:
                                        if (i38 == 2) {
                                            i18 = i18;
                                            int iZbf = zbsr.zbf(zbvpVar6.zbv(i51), i7 == true ? 1 : 0, bArr, i49, i2, zbunVar, zbsqVar);
                                            zbvpVar6 = this;
                                            zbsqVar3 = zbsqVar6;
                                            i20 = i51;
                                            i21 = i50;
                                            iZbj = iZbf;
                                            i22 = i49;
                                            unsafe2 = unsafe7;
                                        } else {
                                            i18 = i18;
                                            zbvpVar6 = this;
                                            i21 = i50;
                                            zbsqVar3 = zbsqVar6;
                                            i22 = i49;
                                            i20 = i51;
                                            unsafe2 = unsafe7;
                                            iZbj = i22;
                                        }
                                        if (iZbj != i22) {
                                            i10 = iZbj;
                                            unsafe = unsafe2;
                                            zbsqVar2 = zbsqVar3;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                        } else {
                                            i3 = i3;
                                            i32 = i7 == true ? 1 : 0;
                                            zbvpVar4 = zbvpVar6;
                                            i2 = i21;
                                            i31 = i20;
                                            i33 = i8;
                                            i34 = i9;
                                            i30 = i18;
                                            obj5 = obj;
                                            zbsqVar5 = zbsqVar3;
                                            unsafe5 = unsafe2;
                                        }
                                        break;
                                    case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                                        zbsqVar6 = zbsqVar6;
                                        i23 = i49;
                                        if (i38 != 2) {
                                            i21 = i50;
                                            i18 = i18;
                                            zbvpVar6 = zbvpVar6;
                                            i20 = i51;
                                            unsafe2 = unsafe7;
                                            zbsqVar3 = zbsqVar6;
                                            i22 = i23;
                                            iZbj = i22;
                                            if (iZbj != i22) {
                                                i10 = iZbj;
                                                unsafe = unsafe2;
                                                zbsqVar2 = zbsqVar3;
                                                i6 = i20;
                                                str = str;
                                                i11 = i18;
                                            } else {
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                zbvpVar4 = zbvpVar6;
                                                i2 = i21;
                                                i31 = i20;
                                                i33 = i8;
                                                i34 = i9;
                                                i30 = i18;
                                                obj5 = obj;
                                                zbsqVar5 = zbsqVar3;
                                                unsafe5 = unsafe2;
                                            }
                                        } else {
                                            iZbj = zbsr.zbk(bArr2, i23, zbsqVar6);
                                            int i76 = zbsqVar6.zba;
                                            if (i76 < 0) {
                                                throw new zbuq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i76 > bArr2.length - iZbj) {
                                                throw new zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            if (i76 == 0) {
                                                zbunVar.add(zbtc.zbb);
                                            } else {
                                                zbunVar.add(zbtc.zbj(bArr2, iZbj, i76));
                                                iZbj += i76;
                                            }
                                            while (iZbj < i50) {
                                                int iZbk11 = zbsr.zbk(bArr2, iZbj, zbsqVar6);
                                                if (i7 != zbsqVar6.zba) {
                                                    i21 = i50;
                                                    i20 = i51;
                                                    unsafe2 = unsafe7;
                                                    zbsqVar3 = zbsqVar6;
                                                    i22 = i23;
                                                    if (iZbj != i22) {
                                                        i10 = iZbj;
                                                        unsafe = unsafe2;
                                                        zbsqVar2 = zbsqVar3;
                                                        i6 = i20;
                                                        str = str;
                                                        i11 = i18;
                                                    } else {
                                                        i3 = i3;
                                                        i32 = i7 == true ? 1 : 0;
                                                        zbvpVar4 = zbvpVar6;
                                                        i2 = i21;
                                                        i31 = i20;
                                                        i33 = i8;
                                                        i34 = i9;
                                                        i30 = i18;
                                                        obj5 = obj;
                                                        zbsqVar5 = zbsqVar3;
                                                        unsafe5 = unsafe2;
                                                    }
                                                    break;
                                                } else {
                                                    iZbj = zbsr.zbk(bArr2, iZbk11, zbsqVar6);
                                                    int i77 = zbsqVar6.zba;
                                                    if (i77 < 0) {
                                                        throw new zbuq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i77 > bArr2.length - iZbj) {
                                                        throw new zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    if (i77 == 0) {
                                                        zbunVar.add(zbtc.zbb);
                                                    } else {
                                                        zbunVar.add(zbtc.zbj(bArr2, iZbj, i77));
                                                        iZbj += i77;
                                                    }
                                                }
                                            }
                                            i21 = i50;
                                            i20 = i51;
                                            unsafe2 = unsafe7;
                                            zbsqVar3 = zbsqVar6;
                                            i22 = i23;
                                            if (iZbj != i22) {
                                                i10 = iZbj;
                                                unsafe = unsafe2;
                                                zbsqVar2 = zbsqVar3;
                                                i6 = i20;
                                                str = str;
                                                i11 = i18;
                                            } else {
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                zbvpVar4 = zbvpVar6;
                                                i2 = i21;
                                                i31 = i20;
                                                i33 = i8;
                                                i34 = i9;
                                                i30 = i18;
                                                obj5 = obj;
                                                zbsqVar5 = zbsqVar3;
                                                unsafe5 = unsafe2;
                                            }
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i23 = i49;
                                        if (i38 != 2) {
                                            if (i38 == 0) {
                                                iZbm = zbsr.zbm(i7 == true ? 1 : 0, bArr, i23, i2, zbunVar, zbsqVar);
                                            }
                                            i21 = i50;
                                            i18 = i18;
                                            zbvpVar6 = zbvpVar6;
                                            i22 = i23;
                                            i20 = i51;
                                            unsafe2 = unsafe7;
                                            zbsqVar3 = zbsqVar6;
                                            iZbj = i22;
                                            if (iZbj != i22) {
                                                i10 = iZbj;
                                                unsafe = unsafe2;
                                                zbsqVar2 = zbsqVar3;
                                                i6 = i20;
                                                str = str;
                                                i11 = i18;
                                            } else {
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                zbvpVar4 = zbvpVar6;
                                                i2 = i21;
                                                i31 = i20;
                                                i33 = i8;
                                                i34 = i9;
                                                i30 = i18;
                                                obj5 = obj;
                                                zbsqVar5 = zbsqVar3;
                                                unsafe5 = unsafe2;
                                            }
                                        } else {
                                            iZbm = zbsr.zbg(bArr2, i23, zbunVar, zbsqVar6);
                                        }
                                        zbuj zbujVarZbu3 = zbvpVar6.zbu(i51);
                                        zbwl zbwlVar = zbvpVar6.zbl;
                                        int i78 = zbvz.zba;
                                        if (zbujVarZbu3 == null) {
                                            i24 = iZbm;
                                            i51 = i51;
                                        } else if (zbunVar instanceof RandomAccess) {
                                            int size2 = zbunVar.size();
                                            i24 = iZbm;
                                            Object objZbn = null;
                                            int i79 = 0;
                                            int i80 = 0;
                                            while (i79 < size2) {
                                                int i81 = i51;
                                                int iIntValue = ((Integer) zbunVar.get(i79)).intValue();
                                                if (zbujVarZbu3.zba(iIntValue)) {
                                                    if (i79 != i80) {
                                                        zbunVar.set(i80, Integer.valueOf(iIntValue));
                                                    }
                                                    i80++;
                                                } else {
                                                    objZbn = zbvz.zbn(obj5, i18, iIntValue, objZbn, zbwlVar);
                                                }
                                                i79++;
                                                i51 = i81;
                                            }
                                            i51 = i51;
                                            if (i80 != size2) {
                                                zbunVar.subList(i80, size2).clear();
                                            }
                                        } else {
                                            i24 = iZbm;
                                            i51 = i51;
                                            Iterator it = zbunVar.iterator();
                                            Object objZbn2 = null;
                                            while (it.hasNext()) {
                                                int iIntValue2 = ((Integer) it.next()).intValue();
                                                if (!zbujVarZbu3.zba(iIntValue2)) {
                                                    objZbn2 = zbvz.zbn(obj5, i18, iIntValue2, objZbn2, zbwlVar);
                                                    it.remove();
                                                }
                                            }
                                        }
                                        i21 = i50;
                                        iZbj = i24;
                                        i20 = i51;
                                        unsafe2 = unsafe7;
                                        zbsqVar3 = zbsqVar6;
                                        i22 = i23;
                                        if (iZbj != i22) {
                                            i10 = iZbj;
                                            unsafe = unsafe2;
                                            zbsqVar2 = zbsqVar3;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                        } else {
                                            i3 = i3;
                                            i32 = i7 == true ? 1 : 0;
                                            zbvpVar4 = zbvpVar6;
                                            i2 = i21;
                                            i31 = i20;
                                            i33 = i8;
                                            i34 = i9;
                                            i30 = i18;
                                            obj5 = obj;
                                            zbsqVar5 = zbsqVar3;
                                            unsafe5 = unsafe2;
                                        }
                                        break;
                                    case 33:
                                    case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                        i23 = i49;
                                        if (i38 != 2) {
                                            if (i38 == 0) {
                                                int i82 = zbsr.zba;
                                                zbug zbugVar3 = (zbug) zbunVar;
                                                iZbk2 = zbsr.zbk(bArr2, i23, zbsqVar6);
                                                zbugVar3.zbg(zbtg.zbb(zbsqVar6.zba));
                                                while (iZbk2 < i50) {
                                                    int iZbk12 = zbsr.zbk(bArr2, iZbk2, zbsqVar6);
                                                    if (i7 == zbsqVar6.zba) {
                                                        iZbk2 = zbsr.zbk(bArr2, iZbk12, zbsqVar6);
                                                        zbugVar3.zbg(zbtg.zbb(zbsqVar6.zba));
                                                    }
                                                }
                                            }
                                            i21 = i50;
                                            i18 = i18;
                                            zbvpVar6 = zbvpVar6;
                                            i22 = i23;
                                            i20 = i51;
                                            unsafe2 = unsafe7;
                                            zbsqVar3 = zbsqVar6;
                                            iZbj = i22;
                                            if (iZbj != i22) {
                                                i10 = iZbj;
                                                unsafe = unsafe2;
                                                zbsqVar2 = zbsqVar3;
                                                i6 = i20;
                                                str = str;
                                                i11 = i18;
                                            } else {
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                zbvpVar4 = zbvpVar6;
                                                i2 = i21;
                                                i31 = i20;
                                                i33 = i8;
                                                i34 = i9;
                                                i30 = i18;
                                                obj5 = obj;
                                                zbsqVar5 = zbsqVar3;
                                                unsafe5 = unsafe2;
                                            }
                                        } else {
                                            int i83 = zbsr.zba;
                                            zbug zbugVar4 = (zbug) zbunVar;
                                            iZbk2 = zbsr.zbk(bArr2, i23, zbsqVar6);
                                            int i84 = zbsqVar6.zba + iZbk2;
                                            while (iZbk2 < i84) {
                                                iZbk2 = zbsr.zbk(bArr2, iZbk2, zbsqVar6);
                                                zbugVar4.zbg(zbtg.zbb(zbsqVar6.zba));
                                            }
                                            if (iZbk2 != i84) {
                                                throw new zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i21 = i50;
                                        i18 = i18;
                                        zbvpVar6 = zbvpVar6;
                                        i22 = i23;
                                        i20 = i51;
                                        unsafe2 = unsafe7;
                                        zbsqVar3 = zbsqVar6;
                                        iZbj = iZbk2;
                                        if (iZbj != i22) {
                                            i10 = iZbj;
                                            unsafe = unsafe2;
                                            zbsqVar2 = zbsqVar3;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                        } else {
                                            i3 = i3;
                                            i32 = i7 == true ? 1 : 0;
                                            zbvpVar4 = zbvpVar6;
                                            i2 = i21;
                                            i31 = i20;
                                            i33 = i8;
                                            i34 = i9;
                                            i30 = i18;
                                            obj5 = obj;
                                            zbsqVar5 = zbsqVar3;
                                            unsafe5 = unsafe2;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        if (i38 != 2) {
                                            i23 = i49;
                                            if (i38 == 0) {
                                                int i85 = zbsr.zba;
                                                zbva zbvaVar5 = (zbva) zbunVar;
                                                iZbk2 = zbsr.zbn(bArr2, i23, zbsqVar6);
                                                zbvaVar5.zbg(zbtg.zbc(zbsqVar6.zbb));
                                                while (iZbk2 < i50) {
                                                    int iZbk13 = zbsr.zbk(bArr2, iZbk2, zbsqVar6);
                                                    if (i7 == zbsqVar6.zba) {
                                                        iZbk2 = zbsr.zbn(bArr2, iZbk13, zbsqVar6);
                                                        zbvaVar5.zbg(zbtg.zbc(zbsqVar6.zbb));
                                                    }
                                                }
                                            }
                                            i21 = i50;
                                            i18 = i18;
                                            zbvpVar6 = zbvpVar6;
                                            i22 = i23;
                                            i20 = i51;
                                            unsafe2 = unsafe7;
                                            zbsqVar3 = zbsqVar6;
                                            iZbj = i22;
                                            if (iZbj != i22) {
                                                i10 = iZbj;
                                                unsafe = unsafe2;
                                                zbsqVar2 = zbsqVar3;
                                                i6 = i20;
                                                str = str;
                                                i11 = i18;
                                            } else {
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                zbvpVar4 = zbvpVar6;
                                                i2 = i21;
                                                i31 = i20;
                                                i33 = i8;
                                                i34 = i9;
                                                i30 = i18;
                                                obj5 = obj;
                                                zbsqVar5 = zbsqVar3;
                                                unsafe5 = unsafe2;
                                            }
                                        } else {
                                            int i86 = zbsr.zba;
                                            zbva zbvaVar6 = (zbva) zbunVar;
                                            i23 = i49;
                                            iZbk2 = zbsr.zbk(bArr2, i23, zbsqVar6);
                                            int i87 = zbsqVar6.zba + iZbk2;
                                            while (iZbk2 < i87) {
                                                iZbk2 = zbsr.zbn(bArr2, iZbk2, zbsqVar6);
                                                zbvaVar6.zbg(zbtg.zbc(zbsqVar6.zbb));
                                            }
                                            if (iZbk2 != i87) {
                                                throw new zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i21 = i50;
                                        i18 = i18;
                                        zbvpVar6 = zbvpVar6;
                                        i22 = i23;
                                        i20 = i51;
                                        unsafe2 = unsafe7;
                                        zbsqVar3 = zbsqVar6;
                                        iZbj = iZbk2;
                                        if (iZbj != i22) {
                                            i10 = iZbj;
                                            unsafe = unsafe2;
                                            zbsqVar2 = zbsqVar3;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                        } else {
                                            i3 = i3;
                                            i32 = i7 == true ? 1 : 0;
                                            zbvpVar4 = zbvpVar6;
                                            i2 = i21;
                                            i31 = i20;
                                            i33 = i8;
                                            i34 = i9;
                                            i30 = i18;
                                            obj5 = obj;
                                            zbsqVar5 = zbsqVar3;
                                            unsafe5 = unsafe2;
                                        }
                                        break;
                                    default:
                                        i21 = i50;
                                        i18 = i18;
                                        i22 = i49;
                                        str2 = str;
                                        i20 = i51;
                                        unsafe2 = unsafe7;
                                        zbsqVar3 = zbsqVar6;
                                        if (i38 == 3) {
                                            int i88 = ((i7 == true ? 1 : 0) & (-8)) | 4;
                                            zbvx zbvxVarZbv = zbv(i20);
                                            str = str2;
                                            zbvpVar6 = this;
                                            iZbj = zbsr.zbd(zbvxVarZbv, bArr, i22, i2, i88, zbsqVar);
                                            zbunVar.add(zbsqVar3.zbc);
                                            while (iZbj < i21) {
                                                int iZbk14 = zbsr.zbk(bArr2, iZbj, zbsqVar3);
                                                if (i7 == zbsqVar3.zba) {
                                                    iZbj = zbsr.zbd(zbvxVarZbv, bArr, iZbk14, i2, i88, zbsqVar);
                                                    zbunVar.add(zbsqVar3.zbc);
                                                }
                                            }
                                        } else {
                                            str = str2;
                                            zbvpVar6 = this;
                                            iZbj = i22;
                                        }
                                        if (iZbj != i22) {
                                            i10 = iZbj;
                                            unsafe = unsafe2;
                                            zbsqVar2 = zbsqVar3;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                        } else {
                                            i3 = i3;
                                            i32 = i7 == true ? 1 : 0;
                                            zbvpVar4 = zbvpVar6;
                                            i2 = i21;
                                            i31 = i20;
                                            i33 = i8;
                                            i34 = i9;
                                            i30 = i18;
                                            obj5 = obj;
                                            zbsqVar5 = zbsqVar3;
                                            unsafe5 = unsafe2;
                                        }
                                        break;
                                }
                            } else {
                                i18 = i18;
                                i19 = i49;
                                i20 = i51;
                                zbsqVar3 = zbsqVar6;
                                if (iZbr != 50) {
                                    obj = obj;
                                    unsafe = unsafe7;
                                    Unsafe unsafe9 = zbb;
                                    long j3 = iArr[i20 + 2] & 1048575;
                                    switch (iZbr) {
                                        case 51:
                                            zbsqVar2 = zbsqVar;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                            i27 = i19;
                                            if (i38 == 1) {
                                                iZbn2 = i27 + 8;
                                                unsafe9.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zbsr.zbr(bArr2, i27))));
                                                unsafe9.putInt(obj, j3, i11);
                                                iZbj = iZbn2;
                                            } else {
                                                iZbj = i27;
                                            }
                                            if (iZbj != i27) {
                                                i3 = i3;
                                                i10 = iZbj;
                                            } else {
                                                i2 = i2;
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                obj5 = obj;
                                                i30 = i11;
                                                i33 = i8;
                                                i34 = i9;
                                                i31 = i6;
                                                unsafe5 = unsafe;
                                                zbvpVar4 = this;
                                                zbsqVar5 = zbsqVar2;
                                            }
                                            break;
                                        case BuildConfig.VERSION_CODE /* 52 */:
                                            zbsqVar2 = zbsqVar;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                            i27 = i19;
                                            if (i38 == 5) {
                                                iZbn2 = i27 + 4;
                                                unsafe9.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zbsr.zbc(bArr2, i27))));
                                                unsafe9.putInt(obj, j3, i11);
                                                iZbj = iZbn2;
                                            } else {
                                                iZbj = i27;
                                            }
                                            if (iZbj != i27) {
                                                i3 = i3;
                                                i10 = iZbj;
                                            } else {
                                                i2 = i2;
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                obj5 = obj;
                                                i30 = i11;
                                                i33 = i8;
                                                i34 = i9;
                                                i31 = i6;
                                                unsafe5 = unsafe;
                                                zbvpVar4 = this;
                                                zbsqVar5 = zbsqVar2;
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            zbsqVar2 = zbsqVar;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                            i27 = i19;
                                            if (i38 == 0) {
                                                iZbn2 = zbsr.zbn(bArr2, i27, zbsqVar2);
                                                unsafe9.putObject(obj, j, Long.valueOf(zbsqVar2.zbb));
                                                unsafe9.putInt(obj, j3, i11);
                                                iZbj = iZbn2;
                                            } else {
                                                iZbj = i27;
                                            }
                                            if (iZbj != i27) {
                                                i3 = i3;
                                                i10 = iZbj;
                                            } else {
                                                i2 = i2;
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                obj5 = obj;
                                                i30 = i11;
                                                i33 = i8;
                                                i34 = i9;
                                                i31 = i6;
                                                unsafe5 = unsafe;
                                                zbvpVar4 = this;
                                                zbsqVar5 = zbsqVar2;
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            zbsqVar2 = zbsqVar;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                            i27 = i19;
                                            if (i38 == 0) {
                                                iZbn2 = zbsr.zbk(bArr2, i27, zbsqVar2);
                                                unsafe9.putObject(obj, j, Integer.valueOf(zbsqVar2.zba));
                                                unsafe9.putInt(obj, j3, i11);
                                                iZbj = iZbn2;
                                            } else {
                                                iZbj = i27;
                                            }
                                            if (iZbj != i27) {
                                                i3 = i3;
                                                i10 = iZbj;
                                            } else {
                                                i2 = i2;
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                obj5 = obj;
                                                i30 = i11;
                                                i33 = i8;
                                                i34 = i9;
                                                i31 = i6;
                                                unsafe5 = unsafe;
                                                zbvpVar4 = this;
                                                zbsqVar5 = zbsqVar2;
                                            }
                                            break;
                                        case CapsuleController.PILL_DP /* 56 */:
                                        case VoiceCallTone.TONE_MS /* 65 */:
                                            zbsqVar2 = zbsqVar;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                            i27 = i19;
                                            if (i38 == 1) {
                                                iZbn2 = i27 + 8;
                                                unsafe9.putObject(obj, j, Long.valueOf(zbsr.zbr(bArr2, i27)));
                                                unsafe9.putInt(obj, j3, i11);
                                                iZbj = iZbn2;
                                            } else {
                                                iZbj = i27;
                                            }
                                            if (iZbj != i27) {
                                                i3 = i3;
                                                i10 = iZbj;
                                            } else {
                                                i2 = i2;
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                obj5 = obj;
                                                i30 = i11;
                                                i33 = i8;
                                                i34 = i9;
                                                i31 = i6;
                                                unsafe5 = unsafe;
                                                zbvpVar4 = this;
                                                zbsqVar5 = zbsqVar2;
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            zbsqVar2 = zbsqVar;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                            i27 = i19;
                                            if (i38 == 5) {
                                                iZbn2 = i27 + 4;
                                                unsafe9.putObject(obj, j, Integer.valueOf(zbsr.zbc(bArr2, i27)));
                                                unsafe9.putInt(obj, j3, i11);
                                                iZbj = iZbn2;
                                            } else {
                                                iZbj = i27;
                                            }
                                            if (iZbj != i27) {
                                                i3 = i3;
                                                i10 = iZbj;
                                            } else {
                                                i2 = i2;
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                obj5 = obj;
                                                i30 = i11;
                                                i33 = i8;
                                                i34 = i9;
                                                i31 = i6;
                                                unsafe5 = unsafe;
                                                zbvpVar4 = this;
                                                zbsqVar5 = zbsqVar2;
                                            }
                                            break;
                                        case 58:
                                            zbsqVar2 = zbsqVar;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                            i27 = i19;
                                            if (i38 == 0) {
                                                iZbn2 = zbsr.zbn(bArr2, i27, zbsqVar2);
                                                unsafe9.putObject(obj, j, Boolean.valueOf(zbsqVar2.zbb != 0));
                                                unsafe9.putInt(obj, j3, i11);
                                                iZbj = iZbn2;
                                            } else {
                                                iZbj = i27;
                                            }
                                            if (iZbj != i27) {
                                                i3 = i3;
                                                i10 = iZbj;
                                            } else {
                                                i2 = i2;
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                obj5 = obj;
                                                i30 = i11;
                                                i33 = i8;
                                                i34 = i9;
                                                i31 = i6;
                                                unsafe5 = unsafe;
                                                zbvpVar4 = this;
                                                zbsqVar5 = zbsqVar2;
                                            }
                                            break;
                                        case 59:
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                            i27 = i19;
                                            if (i38 == 2) {
                                                int iZbk15 = zbsr.zbk(bArr2, i27, zbsqVar);
                                                int i89 = zbsqVar.zba;
                                                if (i89 == 0) {
                                                    unsafe9.putObject(obj, j, "");
                                                } else {
                                                    int i90 = iZbk15 + i89;
                                                    if ((i40 & 536870912) != 0 && !zbwv.zbd(bArr2, iZbk15, i90)) {
                                                        throw new zbuq("Protocol message had invalid UTF-8.");
                                                    }
                                                    unsafe9.putObject(obj, j, new String(bArr2, iZbk15, i89, zbuo.zba));
                                                    iZbk15 = i90;
                                                }
                                                unsafe9.putInt(obj, j3, i11);
                                                zbsqVar2 = zbsqVar;
                                                iZbj = iZbk15;
                                            } else {
                                                zbsqVar2 = zbsqVar;
                                                iZbj = i27;
                                            }
                                            if (iZbj != i27) {
                                                i3 = i3;
                                                i10 = iZbj;
                                            } else {
                                                i2 = i2;
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                obj5 = obj;
                                                i30 = i11;
                                                i33 = i8;
                                                i34 = i9;
                                                i31 = i6;
                                                unsafe5 = unsafe;
                                                zbvpVar4 = this;
                                                zbsqVar5 = zbsqVar2;
                                            }
                                            break;
                                        case 60:
                                            i11 = i18;
                                            i28 = i19;
                                            if (i38 == 2) {
                                                Object objZby = zby(obj, i11, i20);
                                                str = str;
                                                iZbj = zbsr.zbp(objZby, zbv(i20), bArr, i28, i2, zbsqVar);
                                                zbG(obj, i11, i20, objZby);
                                                zbsqVar2 = zbsqVar;
                                                i6 = i20;
                                                i27 = i28;
                                                obj = obj;
                                            } else {
                                                zbsqVar2 = zbsqVar;
                                                i6 = i20;
                                                i27 = i28;
                                                iZbj = i27;
                                            }
                                            if (iZbj != i27) {
                                                i3 = i3;
                                                i10 = iZbj;
                                            } else {
                                                i2 = i2;
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                obj5 = obj;
                                                i30 = i11;
                                                i33 = i8;
                                                i34 = i9;
                                                i31 = i6;
                                                unsafe5 = unsafe;
                                                zbvpVar4 = this;
                                                zbsqVar5 = zbsqVar2;
                                            }
                                            break;
                                        case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                            zbsqVar4 = zbsqVar;
                                            i29 = i20;
                                            i11 = i18;
                                            i28 = i19;
                                            if (i38 == 2) {
                                                iZba = zbsr.zba(bArr2, i28, zbsqVar4);
                                                unsafe9.putObject(obj, j, zbsqVar4.zbc);
                                                unsafe9.putInt(obj, j3, i11);
                                                iZbj = iZba;
                                                zbsqVar2 = zbsqVar4;
                                                i6 = i29;
                                                str = str;
                                                i27 = i28;
                                                if (iZbj != i27) {
                                                    i3 = i3;
                                                    i10 = iZbj;
                                                } else {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i32 = i7 == true ? 1 : 0;
                                                    obj5 = obj;
                                                    i30 = i11;
                                                    i33 = i8;
                                                    i34 = i9;
                                                    i31 = i6;
                                                    unsafe5 = unsafe;
                                                    zbvpVar4 = this;
                                                    zbsqVar5 = zbsqVar2;
                                                }
                                            }
                                            zbsqVar2 = zbsqVar4;
                                            i6 = i29;
                                            i27 = i28;
                                            iZbj = i27;
                                            if (iZbj != i27) {
                                                i3 = i3;
                                                i10 = iZbj;
                                            } else {
                                                i2 = i2;
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                obj5 = obj;
                                                i30 = i11;
                                                i33 = i8;
                                                i34 = i9;
                                                i31 = i6;
                                                unsafe5 = unsafe;
                                                zbvpVar4 = this;
                                                zbsqVar5 = zbsqVar2;
                                            }
                                            break;
                                        case 63:
                                            zbsqVar4 = zbsqVar;
                                            i29 = i20;
                                            i11 = i18;
                                            i28 = i19;
                                            if (i38 == 0) {
                                                iZba = zbsr.zbk(bArr2, i28, zbsqVar4);
                                                int i91 = zbsqVar4.zba;
                                                zbuj zbujVarZbu4 = zbu(i29);
                                                if (zbujVarZbu4 == null || zbujVarZbu4.zba(i91)) {
                                                    unsafe9.putObject(obj, j, Integer.valueOf(i91));
                                                    unsafe9.putInt(obj, j3, i11);
                                                } else {
                                                    zbd(obj).zbj(i7 == true ? 1 : 0, Long.valueOf(i91));
                                                }
                                                iZbj = iZba;
                                                zbsqVar2 = zbsqVar4;
                                                i6 = i29;
                                                str = str;
                                                i27 = i28;
                                                if (iZbj != i27) {
                                                    i3 = i3;
                                                    i10 = iZbj;
                                                } else {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i32 = i7 == true ? 1 : 0;
                                                    obj5 = obj;
                                                    i30 = i11;
                                                    i33 = i8;
                                                    i34 = i9;
                                                    i31 = i6;
                                                    unsafe5 = unsafe;
                                                    zbvpVar4 = this;
                                                    zbsqVar5 = zbsqVar2;
                                                }
                                            }
                                            zbsqVar2 = zbsqVar4;
                                            i6 = i29;
                                            i27 = i28;
                                            iZbj = i27;
                                            if (iZbj != i27) {
                                                i3 = i3;
                                                i10 = iZbj;
                                            } else {
                                                i2 = i2;
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                obj5 = obj;
                                                i30 = i11;
                                                i33 = i8;
                                                i34 = i9;
                                                i31 = i6;
                                                unsafe5 = unsafe;
                                                zbvpVar4 = this;
                                                zbsqVar5 = zbsqVar2;
                                            }
                                            break;
                                        case 66:
                                            zbsqVar4 = zbsqVar;
                                            i29 = i20;
                                            i11 = i18;
                                            i28 = i19;
                                            if (i38 == 0) {
                                                iZba = zbsr.zbk(bArr2, i28, zbsqVar4);
                                                unsafe9.putObject(obj, j, Integer.valueOf(zbtg.zbb(zbsqVar4.zba)));
                                                unsafe9.putInt(obj, j3, i11);
                                                iZbj = iZba;
                                                zbsqVar2 = zbsqVar4;
                                                i6 = i29;
                                                str = str;
                                                i27 = i28;
                                                if (iZbj != i27) {
                                                    i3 = i3;
                                                    i10 = iZbj;
                                                } else {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i32 = i7 == true ? 1 : 0;
                                                    obj5 = obj;
                                                    i30 = i11;
                                                    i33 = i8;
                                                    i34 = i9;
                                                    i31 = i6;
                                                    unsafe5 = unsafe;
                                                    zbvpVar4 = this;
                                                    zbsqVar5 = zbsqVar2;
                                                }
                                            }
                                            zbsqVar2 = zbsqVar4;
                                            i6 = i29;
                                            i27 = i28;
                                            iZbj = i27;
                                            if (iZbj != i27) {
                                                i3 = i3;
                                                i10 = iZbj;
                                            } else {
                                                i2 = i2;
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                obj5 = obj;
                                                i30 = i11;
                                                i33 = i8;
                                                i34 = i9;
                                                i31 = i6;
                                                unsafe5 = unsafe;
                                                zbvpVar4 = this;
                                                zbsqVar5 = zbsqVar2;
                                            }
                                            break;
                                        case 67:
                                            zbsqVar4 = zbsqVar;
                                            i29 = i20;
                                            i11 = i18;
                                            i28 = i19;
                                            if (i38 == 0) {
                                                iZba = zbsr.zbn(bArr2, i28, zbsqVar4);
                                                unsafe9.putObject(obj, j, Long.valueOf(zbtg.zbc(zbsqVar4.zbb)));
                                                unsafe9.putInt(obj, j3, i11);
                                                iZbj = iZba;
                                                zbsqVar2 = zbsqVar4;
                                                i6 = i29;
                                                str = str;
                                                i27 = i28;
                                                if (iZbj != i27) {
                                                    i3 = i3;
                                                    i10 = iZbj;
                                                } else {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i32 = i7 == true ? 1 : 0;
                                                    obj5 = obj;
                                                    i30 = i11;
                                                    i33 = i8;
                                                    i34 = i9;
                                                    i31 = i6;
                                                    unsafe5 = unsafe;
                                                    zbvpVar4 = this;
                                                    zbsqVar5 = zbsqVar2;
                                                }
                                            }
                                            zbsqVar2 = zbsqVar4;
                                            i6 = i29;
                                            i27 = i28;
                                            iZbj = i27;
                                            if (iZbj != i27) {
                                                i3 = i3;
                                                i10 = iZbj;
                                            } else {
                                                i2 = i2;
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                obj5 = obj;
                                                i30 = i11;
                                                i33 = i8;
                                                i34 = i9;
                                                i31 = i6;
                                                unsafe5 = unsafe;
                                                zbvpVar4 = this;
                                                zbsqVar5 = zbsqVar2;
                                            }
                                            break;
                                        case 68:
                                            if (i38 != 3) {
                                                zbsqVar2 = zbsqVar;
                                                i6 = i20;
                                                str = str;
                                                i11 = i18;
                                                i27 = i19;
                                                iZbj = i27;
                                                if (iZbj != i27) {
                                                    i3 = i3;
                                                    i10 = iZbj;
                                                } else {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i32 = i7 == true ? 1 : 0;
                                                    obj5 = obj;
                                                    i30 = i11;
                                                    i33 = i8;
                                                    i34 = i9;
                                                    i31 = i6;
                                                    unsafe5 = unsafe;
                                                    zbvpVar4 = this;
                                                    zbsqVar5 = zbsqVar2;
                                                }
                                            } else {
                                                int i92 = ((i7 == true ? 1 : 0) & (-8)) | 4;
                                                Object objZby2 = zby(obj, i18, i20);
                                                i28 = i19;
                                                int iZbo2 = zbsr.zbo(objZby2, zbv(i20), bArr, i19, i2, i92, zbsqVar);
                                                zbG(obj, i18, i20, objZby2);
                                                i11 = i18;
                                                zbsqVar2 = zbsqVar;
                                                i6 = i20;
                                                iZbj = iZbo2;
                                                str = str;
                                                i27 = i28;
                                                if (iZbj != i27) {
                                                    i3 = i3;
                                                    i10 = iZbj;
                                                } else {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i32 = i7 == true ? 1 : 0;
                                                    obj5 = obj;
                                                    i30 = i11;
                                                    i33 = i8;
                                                    i34 = i9;
                                                    i31 = i6;
                                                    unsafe5 = unsafe;
                                                    zbvpVar4 = this;
                                                    zbsqVar5 = zbsqVar2;
                                                }
                                            }
                                            break;
                                        default:
                                            zbsqVar2 = zbsqVar;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                            i27 = i19;
                                            iZbj = i27;
                                            if (iZbj != i27) {
                                                i3 = i3;
                                                i10 = iZbj;
                                            } else {
                                                i2 = i2;
                                                i3 = i3;
                                                i32 = i7 == true ? 1 : 0;
                                                obj5 = obj;
                                                i30 = i11;
                                                i33 = i8;
                                                i34 = i9;
                                                i31 = i6;
                                                unsafe5 = unsafe;
                                                zbvpVar4 = this;
                                                zbsqVar5 = zbsqVar2;
                                            }
                                            break;
                                    }
                                } else {
                                    if (i38 == 2) {
                                        Unsafe unsafe10 = zbb;
                                        Object objZbw = zbvpVar6.zbw(i20);
                                        char c3 = 2;
                                        Object object = unsafe10.getObject(obj, j);
                                        if (!((zbvg) object).zbe()) {
                                            zbvg zbvgVarZbb = zbvg.zba().zbb();
                                            zbvh.zba(zbvgVarZbb, object);
                                            unsafe10.putObject(obj, j, zbvgVarZbb);
                                            object = zbvgVarZbb;
                                        }
                                        zbve zbveVarZbc = ((zbvf) objZbw).zbc();
                                        zbvg zbvgVar = (zbvg) object;
                                        int iZbk16 = zbsr.zbk(bArr2, i19, zbsqVar3);
                                        int i93 = zbsqVar3.zba;
                                        if (i93 < 0 || i93 > i50 - iZbk16) {
                                            throw new zbuq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                        }
                                        int i94 = iZbk16 + i93;
                                        Object obj6 = zbveVarZbc.zbb;
                                        Object obj7 = zbveVarZbc.zbd;
                                        Object obj8 = obj6;
                                        while (iZbk16 < i94) {
                                            int iZbl2 = iZbk16 + 1;
                                            int i95 = bArr2[iZbk16];
                                            if (i95 < 0) {
                                                iZbl2 = zbsr.zbl(i95, bArr2, iZbl2, zbsqVar3);
                                                i95 = zbsqVar3.zba;
                                            }
                                            int i96 = i95 >>> 3;
                                            obj7 = obj7;
                                            int i97 = i95 & 7;
                                            Object obj9 = obj8;
                                            if (i96 != 1) {
                                                if (i96 != 2) {
                                                    i25 = i94;
                                                    i26 = i50;
                                                    obj9 = obj9;
                                                    unsafe4 = unsafe7;
                                                    c2 = 2;
                                                    iZbk16 = zbsr.zbq(i95, bArr2, iZbl2, i26, zbsqVar3);
                                                } else if (i97 == zbveVarZbc.zbc.zba()) {
                                                    unsafe4 = unsafe7;
                                                    obj9 = obj9;
                                                    c2 = 2;
                                                    i25 = i94;
                                                    i26 = i50;
                                                    iZbk16 = zbO(bArr, iZbl2, i2, zbveVarZbc.zbc, zbveVarZbc.zbd.getClass(), zbsqVar);
                                                    obj7 = zbsqVar3.zbc;
                                                } else {
                                                    i25 = i94;
                                                    i26 = i50;
                                                    unsafe4 = unsafe7;
                                                    c2 = 2;
                                                }
                                                i50 = i26;
                                                obj8 = obj9;
                                                i94 = i25;
                                                c3 = c2;
                                                unsafe7 = unsafe4;
                                            } else {
                                                i25 = i94;
                                                i26 = i50;
                                                unsafe4 = unsafe7;
                                                c2 = 2;
                                                if (i97 == zbveVarZbc.zba.zba()) {
                                                    iZbk16 = zbO(bArr, iZbl2, i2, zbveVarZbc.zba, null, zbsqVar);
                                                    obj8 = zbsqVar3.zbc;
                                                    i50 = i26;
                                                    obj7 = obj7;
                                                }
                                                i94 = i25;
                                                c3 = c2;
                                                unsafe7 = unsafe4;
                                            }
                                            iZbk16 = zbsr.zbq(i95, bArr2, iZbl2, i26, zbsqVar3);
                                            i50 = i26;
                                            obj8 = obj9;
                                            i94 = i25;
                                            c3 = c2;
                                            unsafe7 = unsafe4;
                                        }
                                        Object obj10 = obj8;
                                        int i98 = i50;
                                        unsafe = unsafe7;
                                        int i99 = i94;
                                        if (iZbk16 != i99) {
                                            throw new zbuq(str);
                                        }
                                        zbvgVar.put(obj10, obj7);
                                        if (i99 != i19) {
                                            i3 = i3;
                                            i32 = i7 == true ? 1 : 0;
                                            i2 = i98;
                                            iZbj = i99;
                                            i31 = i20;
                                            i33 = i8;
                                            i34 = i9;
                                            i30 = i18;
                                            zbvpVar4 = this;
                                            obj5 = obj;
                                            zbsqVar5 = zbsqVar3;
                                        } else {
                                            i10 = i99;
                                            zbsqVar2 = zbsqVar3;
                                            i6 = i20;
                                            str = str;
                                            i11 = i18;
                                        }
                                    } else {
                                        unsafe = unsafe7;
                                        obj = obj;
                                        i3 = i3;
                                        str = str;
                                        i10 = i19;
                                        zbsqVar2 = zbsqVar3;
                                        i6 = i20;
                                        i11 = i18;
                                    }
                                    unsafe5 = unsafe;
                                }
                            }
                        } else if (i38 == 2) {
                            zbun zbunVarZbd2 = (zbun) unsafe6.getObject(obj5, j);
                            if (!zbunVarZbd2.zbc()) {
                                int size3 = zbunVarZbd2.size();
                                zbunVarZbd2 = zbunVarZbd2.zbd(size3 != 0 ? size3 + size3 : 10);
                                unsafe6.putObject(obj5, j, zbunVarZbd2);
                            }
                            int iZbf2 = zbsr.zbf(zbvpVar5.zbv(iZbq), i7 == true ? 1 : 0, bArr, i49, i2, zbunVarZbd2, zbsqVar);
                            i3 = i3;
                            zbsqVar5 = zbsqVar6;
                            unsafe5 = unsafe6;
                            i2 = i50;
                            iZbj = iZbf2;
                            i33 = i8;
                            i34 = i9;
                            i32 = i7 == true ? 1 : 0;
                            zbvpVar4 = zbvpVar5;
                            i31 = iZbq;
                            i30 = i11;
                        } else {
                            zbsqVar3 = zbsqVar6;
                            unsafe = unsafe6;
                            i18 = i11;
                            i19 = i49;
                            i20 = iZbq;
                            obj = obj;
                            i3 = i3;
                            str = str;
                            i10 = i19;
                            zbsqVar2 = zbsqVar3;
                            i6 = i20;
                            i11 = i18;
                        }
                    }
                } else {
                    i6 = i5;
                    i7 = i4;
                    i8 = i33;
                    i9 = i34;
                    obj = obj5;
                    str = "Failed to parse the message.";
                    unsafe = unsafe5;
                    zbsqVar2 = zbsqVar5;
                    i3 = i3;
                    i10 = iZbl;
                    i11 = i37;
                }
                if (i7 != i3 || i3 == 0) {
                    if (this.zbh) {
                        zbtp zbtpVar = zbsqVar2.zbd;
                        int i100 = zbtp.zbb;
                        int i101 = zbvu.zba;
                        if (zbtpVar != zbtp.zba) {
                            zbvm zbvmVar = this.zbg;
                            zbwl zbwlVar2 = this.zbl;
                            zbtp zbtpVar2 = zbsqVar2.zbd;
                            int i102 = zbsr.zba;
                            zbud zbudVarZbc = zbtpVar2.zbc(zbvmVar, i11);
                            if (zbudVarZbc == null) {
                                iZbj = zbsr.zbj(i7 == true ? 1 : 0, bArr, i10, i2, zbd(obj), zbsqVar);
                                zbvpVar2 = this;
                                obj3 = obj;
                            } else {
                                zbub zbubVar = (zbub) obj;
                                zbubVar.zbg();
                                iZbj = zbsr.zbb(i7 == true ? 1 : 0, bArr, i10, i2, zbubVar, zbudVarZbc, zbwlVar2, zbsqVar);
                                obj3 = obj;
                                zbvpVar2 = this;
                            }
                        } else {
                            obj3 = obj;
                            zbvpVar2 = this;
                            iZbj = zbsr.zbj(i7 == true ? 1 : 0, bArr, i10, i2, zbd(obj), zbsqVar);
                        }
                    } else {
                        obj3 = obj;
                        zbvpVar2 = this;
                        iZbj = zbsr.zbj(i7 == true ? 1 : 0, bArr, i10, i2, zbd(obj), zbsqVar);
                    }
                    bArr2 = bArr;
                    i2 = i2;
                    zbsqVar5 = zbsqVar;
                    i32 = i7;
                    i3 = i3;
                    zbvpVar4 = zbvpVar2;
                    obj5 = obj3;
                    i33 = i8;
                    i30 = i11;
                    i34 = i9;
                    i31 = i6;
                    unsafe5 = unsafe;
                } else {
                    zbvpVar = this;
                    i32 = i7;
                    iZbj = i10;
                    obj2 = obj;
                    i33 = i8;
                    i34 = i9;
                }
            } else {
                str = "Failed to parse the message.";
                unsafe = unsafe5;
                zbvpVar = zbvpVar4;
                obj2 = obj5;
                i3 = i3;
            }
        }
        if (i34 != 1048575) {
            unsafe.putInt(obj2, i34, i33);
        }
        int i103 = zbvpVar.zbj;
        ?? Zba = 0;
        while (i103 < zbvpVar.zbk) {
            int[] iArr2 = zbvpVar.zbi;
            zbwl zbwlVar3 = zbvpVar.zbl;
            int[] iArr3 = zbvpVar.zbc;
            int i104 = iArr2[i103];
            int i105 = iArr3[i104];
            Object objZbf = zbws.zbf(obj2, zbvpVar.zbs(i104) & 1048575);
            if (objZbf != null && (zbujVarZbu = zbvpVar.zbu(i104)) != null) {
                zbve zbveVarZbc2 = ((zbvf) zbvpVar.zbw(i104)).zbc();
                Iterator it2 = ((zbvg) objZbf).entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!zbujVarZbu.zba(((Integer) entry.getValue()).intValue())) {
                        if (Zba == 0) {
                            Zba = zbwlVar3.zba(obj2);
                        }
                        int iZbb = zbvf.zbb(zbveVarZbc2, entry.getKey(), entry.getValue());
                        zbtc zbtcVar = zbtc.zbb;
                        byte[] bArr3 = new byte[iZbb];
                        zbwl zbwlVar4 = zbwlVar3;
                        zbth zbthVar = new zbth(bArr3, 0, iZbb);
                        try {
                            zbvf.zbe(zbthVar, zbveVarZbc2, entry.getKey(), entry.getValue());
                            ((zbwm) Zba).zbj((i105 << 3) | 2, zbsy.zba(zbthVar, bArr3));
                            it2.remove();
                            zbwlVar3 = zbwlVar4;
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }
            i103++;
            Zba = (zbwm) Zba;
        }
        if (Zba != 0) {
            ((zbuf) obj2).zbc = Zba;
        }
        if (i3 != 0) {
            String str3 = str;
            if (iZbj > i2 || i32 != i3) {
                throw new zbuq(str3);
            }
        } else if (iZbj != i2) {
            throw new zbuq(str);
        }
        return iZbj;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final Object zbe() {
        return ((zbuf) this.zbg).zbt();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final void zbf(Object obj) {
        if (zbL(obj)) {
            if (obj instanceof zbuf) {
                zbuf zbufVar = (zbuf) obj;
                zbufVar.zbE(Integer.MAX_VALUE);
                zbufVar.zba = 0;
                zbufVar.zbC();
            }
            int[] iArr = this.zbc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZbs = zbs(i);
                int i2 = 1048575 & iZbs;
                int iZbr = zbr(iZbs);
                long j = i2;
                if (iZbr != 9) {
                    if (iZbr != 60 && iZbr != 68) {
                        switch (iZbr) {
                            case 17:
                                if (zbI(obj, i)) {
                                    zbv(i).zbf(zbb.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                            case 39:
                            case 40:
                            case 41:
                            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                            case 44:
                            case 45:
                            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                            case 48:
                            case 49:
                                ((zbun) zbws.zbf(obj, j)).zbb();
                                break;
                            case 50:
                                Unsafe unsafe = zbb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zbvg) object).zbc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zbM(obj, this.zbc[i], i)) {
                        zbv(i).zbf(zbb.getObject(obj, j));
                    }
                } else if (zbI(obj, i)) {
                    zbv(i).zbf(zbb.getObject(obj, j));
                }
            }
            this.zbl.zbb(obj);
            if (this.zbh) {
                this.zbm.zba(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final void zbg(Object obj, Object obj2) {
        zbA(obj);
        obj2.getClass();
        for (int i = 0; i < this.zbc.length; i += 3) {
            int iZbs = zbs(i);
            int i2 = 1048575 & iZbs;
            int[] iArr = this.zbc;
            int iZbr = zbr(iZbs);
            int i3 = iArr[i];
            long j = i2;
            switch (iZbr) {
                case 0:
                    if (zbI(obj2, i)) {
                        zbws.zbo(obj, j, zbws.zba(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 1:
                    if (zbI(obj2, i)) {
                        zbws.zbp(obj, j, zbws.zbb(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 2:
                    if (zbI(obj2, i)) {
                        zbws.zbr(obj, j, zbws.zbd(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 3:
                    if (zbI(obj2, i)) {
                        zbws.zbr(obj, j, zbws.zbd(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 4:
                    if (zbI(obj2, i)) {
                        zbws.zbq(obj, j, zbws.zbc(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 5:
                    if (zbI(obj2, i)) {
                        zbws.zbr(obj, j, zbws.zbd(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 6:
                    if (zbI(obj2, i)) {
                        zbws.zbq(obj, j, zbws.zbc(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 7:
                    if (zbI(obj2, i)) {
                        zbws.zbm(obj, j, zbws.zbw(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 8:
                    if (zbI(obj2, i)) {
                        zbws.zbs(obj, j, zbws.zbf(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 9:
                    zbB(obj, obj2, i);
                    break;
                case 10:
                    if (zbI(obj2, i)) {
                        zbws.zbs(obj, j, zbws.zbf(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 11:
                    if (zbI(obj2, i)) {
                        zbws.zbq(obj, j, zbws.zbc(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 12:
                    if (zbI(obj2, i)) {
                        zbws.zbq(obj, j, zbws.zbc(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 13:
                    if (zbI(obj2, i)) {
                        zbws.zbq(obj, j, zbws.zbc(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 14:
                    if (zbI(obj2, i)) {
                        zbws.zbr(obj, j, zbws.zbd(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 15:
                    if (zbI(obj2, i)) {
                        zbws.zbq(obj, j, zbws.zbc(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 16:
                    if (zbI(obj2, i)) {
                        zbws.zbr(obj, j, zbws.zbd(obj2, j));
                        zbD(obj, i);
                    }
                    break;
                case 17:
                    zbB(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                case 39:
                case 40:
                case 41:
                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                case 44:
                case 45:
                case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                case 48:
                case 49:
                    zbun zbunVarZbd = (zbun) zbws.zbf(obj, j);
                    zbun zbunVar = (zbun) zbws.zbf(obj2, j);
                    int size = zbunVarZbd.size();
                    int size2 = zbunVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zbunVarZbd.zbc()) {
                            zbunVarZbd = zbunVarZbd.zbd(size2 + size);
                        }
                        zbunVarZbd.addAll(zbunVar);
                    }
                    if (size > 0) {
                        zbunVar = zbunVarZbd;
                    }
                    zbws.zbs(obj, j, zbunVar);
                    break;
                case 50:
                    int i4 = zbvz.zba;
                    zbws.zbs(obj, j, zbvh.zba(zbws.zbf(obj, j), zbws.zbf(obj2, j)));
                    break;
                case 51:
                case BuildConfig.VERSION_CODE /* 52 */:
                case 53:
                case 54:
                case 55:
                case CapsuleController.PILL_DP /* 56 */:
                case 57:
                case 58:
                case 59:
                    if (zbM(obj2, i3, i)) {
                        zbws.zbs(obj, j, zbws.zbf(obj2, j));
                        zbE(obj, i3, i);
                    }
                    break;
                case 60:
                    zbC(obj, obj2, i);
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                case 62:
                case 63:
                case 64:
                case VoiceCallTone.TONE_MS /* 65 */:
                case 66:
                case 67:
                    if (zbM(obj2, i3, i)) {
                        zbws.zbs(obj, j, zbws.zbf(obj2, j));
                        zbE(obj, i3, i);
                    }
                    break;
                case 68:
                    zbC(obj, obj2, i);
                    break;
            }
        }
        zbvz.zbp(this.zbl, obj, obj2);
        if (this.zbh) {
            zbvz.zbo(this.zbm, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final void zbh(Object obj, byte[] bArr, int i, int i2, zbsq zbsqVar) throws IOException {
        zbc(obj, bArr, i, i2, 0, zbsqVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0222  */
    /* JADX WARN: Code duplicated, block: B:101:0x0232  */
    /* JADX WARN: Code duplicated, block: B:102:0x0242  */
    /* JADX WARN: Code duplicated, block: B:103:0x0252  */
    /* JADX WARN: Code duplicated, block: B:104:0x0262  */
    /* JADX WARN: Code duplicated, block: B:105:0x0272  */
    /* JADX WARN: Code duplicated, block: B:106:0x0282  */
    /* JADX WARN: Code duplicated, block: B:107:0x0292  */
    /* JADX WARN: Code duplicated, block: B:108:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:109:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:110:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:112:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:113:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:115:0x030e  */
    /* JADX WARN: Code duplicated, block: B:116:0x031d  */
    /* JADX WARN: Code duplicated, block: B:118:0x032f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0348  */
    /* JADX WARN: Code duplicated, block: B:130:0x0367 A[LOOP:3: B:128:0x0361->B:130:0x0367, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x0374  */
    /* JADX WARN: Code duplicated, block: B:136:0x038d  */
    /* JADX WARN: Code duplicated, block: B:137:0x039c  */
    /* JADX WARN: Code duplicated, block: B:138:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:139:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:140:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:141:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:142:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:143:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:146:0x040c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0424  */
    /* JADX WARN: Code duplicated, block: B:149:0x0431  */
    /* JADX WARN: Code duplicated, block: B:151:0x0448  */
    /* JADX WARN: Code duplicated, block: B:152:0x0451  */
    /* JADX WARN: Code duplicated, block: B:154:0x0468  */
    /* JADX WARN: Code duplicated, block: B:155:0x0471  */
    /* JADX WARN: Code duplicated, block: B:157:0x0488  */
    /* JADX WARN: Code duplicated, block: B:158:0x0491  */
    /* JADX WARN: Code duplicated, block: B:160:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:161:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:163:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:164:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:166:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:167:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:169:0x0508  */
    /* JADX WARN: Code duplicated, block: B:170:0x0513  */
    /* JADX WARN: Code duplicated, block: B:172:0x052a  */
    /* JADX WARN: Code duplicated, block: B:173:0x0537  */
    /* JADX WARN: Code duplicated, block: B:175:0x054e  */
    /* JADX WARN: Code duplicated, block: B:176:0x0557  */
    /* JADX WARN: Code duplicated, block: B:178:0x056e  */
    /* JADX WARN: Code duplicated, block: B:179:0x0577  */
    /* JADX WARN: Code duplicated, block: B:181:0x058e  */
    /* JADX WARN: Code duplicated, block: B:182:0x0597  */
    /* JADX WARN: Code duplicated, block: B:184:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:185:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:187:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:188:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:190:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:191:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:193:0x060e  */
    /* JADX WARN: Code duplicated, block: B:194:0x0616  */
    /* JADX WARN: Code duplicated, block: B:196:0x062d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0635  */
    /* JADX WARN: Code duplicated, block: B:199:0x064c  */
    /* JADX WARN: Code duplicated, block: B:213:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x0653 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0097  */
    /* JADX WARN: Code duplicated, block: B:32:0x009f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00db  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:53:0x0105  */
    /* JADX WARN: Code duplicated, block: B:55:0x010b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0115  */
    /* JADX WARN: Code duplicated, block: B:58:0x011b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0128  */
    /* JADX WARN: Code duplicated, block: B:61:0x012e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0137  */
    /* JADX WARN: Code duplicated, block: B:64:0x013d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0146  */
    /* JADX WARN: Code duplicated, block: B:67:0x014c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0155  */
    /* JADX WARN: Code duplicated, block: B:70:0x015b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0164  */
    /* JADX WARN: Code duplicated, block: B:73:0x016a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0173  */
    /* JADX WARN: Code duplicated, block: B:76:0x0179  */
    /* JADX WARN: Code duplicated, block: B:77:0x0182  */
    /* JADX WARN: Code duplicated, block: B:79:0x0188  */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Code duplicated, block: B:80:0x0191  */
    /* JADX WARN: Code duplicated, block: B:82:0x0197  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:86:0x01af  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e5 A[LOOP:2: B:94:0x01df->B:96:0x01e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:98:0x0202  */
    /* JADX WARN: Code duplicated, block: B:99:0x0212  */
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final void zbi(Object obj, zbwy zbwyVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i;
        int i2;
        int i3;
        long j;
        Iterator it2;
        int[] iArr;
        boolean z;
        int i4;
        List list;
        int i5;
        List list2;
        zbvx zbvxVarZbv;
        int i6;
        int i7;
        List list3;
        boolean z2;
        int i8;
        List list4;
        zbvx zbvxVarZbv2;
        int i9;
        Object object;
        if (this.zbh) {
            zbtu zbtuVar = ((zbub) obj).zbb;
            if (zbtuVar.zba.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZbg = zbtuVar.zbg();
                entry = (Map.Entry) itZbg.next();
                it = itZbg;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr2 = this.zbc;
        Unsafe unsafe = zbb;
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 0;
        while (i12 < iArr2.length) {
            int iZbs = zbs(i12);
            int[] iArr3 = this.zbc;
            int iZbr = zbr(iZbs);
            int i13 = iArr3[i12];
            if (iZbr <= 17) {
                int i14 = iArr3[i12 + 2];
                int i15 = i14 & 1048575;
                if (i15 != i10) {
                    i11 = i15 == 1048575 ? 0 : unsafe.getInt(obj, i15);
                    i10 = i15;
                } else {
                    entry = entry;
                }
                i = i10;
                i3 = 1 << (i14 >>> 20);
                i2 = i11;
            } else {
                entry = entry;
                i = i10;
                i2 = i11;
                i3 = 0;
            }
            while (entry != null) {
                if (i13 >= 32149011) {
                    this.zbm.zbb(zbwyVar, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                } else {
                    j = iZbs & 1048575;
                    switch (iZbr) {
                        case 0:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbf(i13, zbws.zba(obj, j));
                            }
                            break;
                        case 1:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbo(i13, zbws.zbb(obj, j));
                            }
                            break;
                        case 2:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbt(i13, unsafe.getLong(obj, j));
                            }
                            break;
                        case 3:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbL(i13, unsafe.getLong(obj, j));
                            }
                            break;
                        case 4:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbr(i13, unsafe.getInt(obj, j));
                            }
                            break;
                        case 5:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbm(i13, unsafe.getLong(obj, j));
                            }
                            break;
                        case 6:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbk(i13, unsafe.getInt(obj, j));
                            }
                            break;
                        case 7:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbb(i13, zbws.zbw(obj, j));
                            }
                            break;
                        case 8:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbP(i13, unsafe.getObject(obj, j), zbwyVar);
                            }
                            break;
                        case 9:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbw(i13, unsafe.getObject(obj, j), zbv(i12));
                            }
                            break;
                        case 10:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbd(i13, (zbtc) unsafe.getObject(obj, j));
                            }
                            break;
                        case 11:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbJ(i13, unsafe.getInt(obj, j));
                            }
                            break;
                        case 12:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbi(i13, unsafe.getInt(obj, j));
                            }
                            break;
                        case 13:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zby(i13, unsafe.getInt(obj, j));
                            }
                            break;
                        case 14:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbA(i13, unsafe.getLong(obj, j));
                            }
                            break;
                        case 15:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbC(i13, unsafe.getInt(obj, j));
                            }
                            break;
                        case 16:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbE(i13, unsafe.getLong(obj, j));
                            }
                            break;
                        case 17:
                            it2 = it;
                            iArr = iArr2;
                            if (zbJ(obj, i12, i, i2, i3)) {
                                zbwyVar.zbq(i13, unsafe.getObject(obj, j), zbv(i12));
                            }
                            break;
                        case 18:
                            z = false;
                            zbvz.zbr(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 19:
                            z = false;
                            zbvz.zbv(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 20:
                            z = false;
                            zbvz.zbx(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 21:
                            z = false;
                            zbvz.zbD(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 22:
                            z = false;
                            zbvz.zbw(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 23:
                            z = false;
                            zbvz.zbu(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 24:
                            z = false;
                            zbvz.zbt(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 25:
                            z = false;
                            zbvz.zbq(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 26:
                            i4 = this.zbc[i12];
                            list = (List) unsafe.getObject(obj, j);
                            int i16 = zbvz.zba;
                            if (list != null && !list.isEmpty()) {
                                zbwyVar.zbI(i4, list);
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 27:
                            i5 = this.zbc[i12];
                            list2 = (List) unsafe.getObject(obj, j);
                            zbvxVarZbv = zbv(i12);
                            int i17 = zbvz.zba;
                            if (list2 != null && !list2.isEmpty()) {
                                for (i6 = 0; i6 < list2.size(); i6++) {
                                    ((zbtl) zbwyVar).zbw(i5, list2.get(i6), zbvxVarZbv);
                                }
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                            i7 = this.zbc[i12];
                            list3 = (List) unsafe.getObject(obj, j);
                            int i18 = zbvz.zba;
                            if (list3 != null && !list3.isEmpty()) {
                                zbwyVar.zbe(i7, list3);
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 29:
                            z2 = false;
                            zbvz.zbC(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 30:
                            z2 = false;
                            zbvz.zbs(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 31:
                            z2 = false;
                            zbvz.zby(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 32:
                            z2 = false;
                            zbvz.zbz(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 33:
                            z2 = false;
                            zbvz.zbA(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 34:
                            z2 = false;
                            zbvz.zbB(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 35:
                            zbvz.zbr(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 36:
                            zbvz.zbv(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 37:
                            zbvz.zbx(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                            zbvz.zbD(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 39:
                            zbvz.zbw(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 40:
                            zbvz.zbu(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 41:
                            zbvz.zbt(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                            zbvz.zbq(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                            zbvz.zbC(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 44:
                            zbvz.zbs(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 45:
                            zbvz.zby(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                            zbvz.zbz(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                            zbvz.zbA(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 48:
                            zbvz.zbB(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 49:
                            i8 = this.zbc[i12];
                            list4 = (List) unsafe.getObject(obj, j);
                            zbvxVarZbv2 = zbv(i12);
                            int i19 = zbvz.zba;
                            if (list4 != null && !list4.isEmpty()) {
                                for (i9 = 0; i9 < list4.size(); i9++) {
                                    ((zbtl) zbwyVar).zbq(i8, list4.get(i9), zbvxVarZbv2);
                                }
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 50:
                            object = unsafe.getObject(obj, j);
                            if (object != null) {
                                zbwyVar.zbv(i13, ((zbvf) zbw(i12)).zbc(), (zbvg) object);
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 51:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbf(i13, zbm(obj, j));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case BuildConfig.VERSION_CODE /* 52 */:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbo(i13, zbn(obj, j));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 53:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbt(i13, zbt(obj, j));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 54:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbL(i13, zbt(obj, j));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 55:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbr(i13, zbo(obj, j));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case CapsuleController.PILL_DP /* 56 */:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbm(i13, zbt(obj, j));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 57:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbk(i13, zbo(obj, j));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 58:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbb(i13, zbN(obj, j));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 59:
                            if (zbM(obj, i13, i12)) {
                                zbP(i13, unsafe.getObject(obj, j), zbwyVar);
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 60:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbw(i13, unsafe.getObject(obj, j), zbv(i12));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbd(i13, (zbtc) unsafe.getObject(obj, j));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 62:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbJ(i13, zbo(obj, j));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 63:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbi(i13, zbo(obj, j));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 64:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zby(i13, zbo(obj, j));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case VoiceCallTone.TONE_MS /* 65 */:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbA(i13, zbt(obj, j));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 66:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbC(i13, zbo(obj, j));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 67:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbE(i13, zbt(obj, j));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        case 68:
                            if (zbM(obj, i13, i12)) {
                                zbwyVar.zbq(i13, unsafe.getObject(obj, j), zbv(i12));
                            }
                            it2 = it;
                            iArr = iArr2;
                            break;
                        default:
                            it2 = it;
                            iArr = iArr2;
                            break;
                    }
                    i12 += 3;
                    i10 = i;
                    entry = entry;
                    it = it2;
                    iArr2 = iArr;
                    i11 = i2;
                }
            }
            j = iZbs & 1048575;
            switch (iZbr) {
                case 0:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbf(i13, zbws.zba(obj, j));
                    }
                    break;
                case 1:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbo(i13, zbws.zbb(obj, j));
                    }
                    break;
                case 2:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbt(i13, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbL(i13, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbr(i13, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbm(i13, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbk(i13, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbb(i13, zbws.zbw(obj, j));
                    }
                    break;
                case 8:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbP(i13, unsafe.getObject(obj, j), zbwyVar);
                    }
                    break;
                case 9:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbw(i13, unsafe.getObject(obj, j), zbv(i12));
                    }
                    break;
                case 10:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbd(i13, (zbtc) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbJ(i13, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbi(i13, unsafe.getInt(obj, j));
                    }
                    break;
                case 13:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zby(i13, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbA(i13, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbC(i13, unsafe.getInt(obj, j));
                    }
                    break;
                case 16:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbE(i13, unsafe.getLong(obj, j));
                    }
                    break;
                case 17:
                    it2 = it;
                    iArr = iArr2;
                    if (zbJ(obj, i12, i, i2, i3)) {
                        zbwyVar.zbq(i13, unsafe.getObject(obj, j), zbv(i12));
                    }
                    break;
                case 18:
                    z = false;
                    zbvz.zbr(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 19:
                    z = false;
                    zbvz.zbv(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 20:
                    z = false;
                    zbvz.zbx(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 21:
                    z = false;
                    zbvz.zbD(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 22:
                    z = false;
                    zbvz.zbw(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 23:
                    z = false;
                    zbvz.zbu(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 24:
                    z = false;
                    zbvz.zbt(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 25:
                    z = false;
                    zbvz.zbq(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 26:
                    i4 = this.zbc[i12];
                    list = (List) unsafe.getObject(obj, j);
                    int i110 = zbvz.zba;
                    if (list != null) {
                        zbwyVar.zbI(i4, list);
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 27:
                    i5 = this.zbc[i12];
                    list2 = (List) unsafe.getObject(obj, j);
                    zbvxVarZbv = zbv(i12);
                    int i111 = zbvz.zba;
                    if (list2 != null) {
                        while (i6 < list2.size()) {
                            ((zbtl) zbwyVar).zbw(i5, list2.get(i6), zbvxVarZbv);
                        }
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                    i7 = this.zbc[i12];
                    list3 = (List) unsafe.getObject(obj, j);
                    int i112 = zbvz.zba;
                    if (list3 != null) {
                        zbwyVar.zbe(i7, list3);
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 29:
                    z2 = false;
                    zbvz.zbC(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 30:
                    z2 = false;
                    zbvz.zbs(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 31:
                    z2 = false;
                    zbvz.zby(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 32:
                    z2 = false;
                    zbvz.zbz(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 33:
                    z2 = false;
                    zbvz.zbA(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 34:
                    z2 = false;
                    zbvz.zbB(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, false);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 35:
                    zbvz.zbr(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 36:
                    zbvz.zbv(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 37:
                    zbvz.zbx(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                    zbvz.zbD(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 39:
                    zbvz.zbw(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 40:
                    zbvz.zbu(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 41:
                    zbvz.zbt(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                    zbvz.zbq(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                    zbvz.zbC(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 44:
                    zbvz.zbs(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 45:
                    zbvz.zby(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                    zbvz.zbz(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                    zbvz.zbA(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 48:
                    zbvz.zbB(this.zbc[i12], (List) unsafe.getObject(obj, j), zbwyVar, true);
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 49:
                    i8 = this.zbc[i12];
                    list4 = (List) unsafe.getObject(obj, j);
                    zbvxVarZbv2 = zbv(i12);
                    int i113 = zbvz.zba;
                    if (list4 != null) {
                        while (i9 < list4.size()) {
                            ((zbtl) zbwyVar).zbq(i8, list4.get(i9), zbvxVarZbv2);
                        }
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 50:
                    object = unsafe.getObject(obj, j);
                    if (object != null) {
                        zbwyVar.zbv(i13, ((zbvf) zbw(i12)).zbc(), (zbvg) object);
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 51:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbf(i13, zbm(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case BuildConfig.VERSION_CODE /* 52 */:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbo(i13, zbn(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 53:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbt(i13, zbt(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 54:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbL(i13, zbt(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 55:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbr(i13, zbo(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case CapsuleController.PILL_DP /* 56 */:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbm(i13, zbt(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 57:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbk(i13, zbo(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 58:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbb(i13, zbN(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 59:
                    if (zbM(obj, i13, i12)) {
                        zbP(i13, unsafe.getObject(obj, j), zbwyVar);
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 60:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbw(i13, unsafe.getObject(obj, j), zbv(i12));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbd(i13, (zbtc) unsafe.getObject(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 62:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbJ(i13, zbo(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 63:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbi(i13, zbo(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 64:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zby(i13, zbo(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case VoiceCallTone.TONE_MS /* 65 */:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbA(i13, zbt(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 66:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbC(i13, zbo(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 67:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbE(i13, zbt(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                case 68:
                    if (zbM(obj, i13, i12)) {
                        zbwyVar.zbq(i13, unsafe.getObject(obj, j), zbv(i12));
                    }
                    it2 = it;
                    iArr = iArr2;
                    break;
                default:
                    it2 = it;
                    iArr = iArr2;
                    break;
            }
            i12 += 3;
            i10 = i;
            entry = entry;
            it = it2;
            iArr2 = iArr;
            i11 = i2;
        }
        Iterator it3 = it;
        while (entry != null) {
            this.zbm.zbb(zbwyVar, entry);
            entry = it3.hasNext() ? (Map.Entry) it3.next() : null;
        }
        ((zbuf) obj).zbc.zbl(zbwyVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final boolean zbj(Object obj, Object obj2) {
        boolean zZbE;
        for (int i = 0; i < this.zbc.length; i += 3) {
            int iZbs = zbs(i);
            long j = iZbs & 1048575;
            switch (zbr(iZbs)) {
                case 0:
                    if (!zbH(obj, obj2, i) || Double.doubleToLongBits(zbws.zba(obj, j)) != Double.doubleToLongBits(zbws.zba(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zbH(obj, obj2, i) || Float.floatToIntBits(zbws.zbb(obj, j)) != Float.floatToIntBits(zbws.zbb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zbH(obj, obj2, i) || zbws.zbd(obj, j) != zbws.zbd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zbH(obj, obj2, i) || zbws.zbd(obj, j) != zbws.zbd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zbH(obj, obj2, i) || zbws.zbc(obj, j) != zbws.zbc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zbH(obj, obj2, i) || zbws.zbd(obj, j) != zbws.zbd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zbH(obj, obj2, i) || zbws.zbc(obj, j) != zbws.zbc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zbH(obj, obj2, i) || zbws.zbw(obj, j) != zbws.zbw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zbH(obj, obj2, i) || !zbvz.zbE(zbws.zbf(obj, j), zbws.zbf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zbH(obj, obj2, i) || !zbvz.zbE(zbws.zbf(obj, j), zbws.zbf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zbH(obj, obj2, i) || !zbvz.zbE(zbws.zbf(obj, j), zbws.zbf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zbH(obj, obj2, i) || zbws.zbc(obj, j) != zbws.zbc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zbH(obj, obj2, i) || zbws.zbc(obj, j) != zbws.zbc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zbH(obj, obj2, i) || zbws.zbc(obj, j) != zbws.zbc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zbH(obj, obj2, i) || zbws.zbd(obj, j) != zbws.zbd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zbH(obj, obj2, i) || zbws.zbc(obj, j) != zbws.zbc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zbH(obj, obj2, i) || zbws.zbd(obj, j) != zbws.zbd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zbH(obj, obj2, i) || !zbvz.zbE(zbws.zbf(obj, j), zbws.zbf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                case 39:
                case 40:
                case 41:
                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                case 44:
                case 45:
                case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                case 48:
                case 49:
                    zZbE = zbvz.zbE(zbws.zbf(obj, j), zbws.zbf(obj2, j));
                    break;
                case 50:
                    zZbE = zbvz.zbE(zbws.zbf(obj, j), zbws.zbf(obj2, j));
                    break;
                case 51:
                case BuildConfig.VERSION_CODE /* 52 */:
                case 53:
                case 54:
                case 55:
                case CapsuleController.PILL_DP /* 56 */:
                case 57:
                case 58:
                case 59:
                case 60:
                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                case 62:
                case 63:
                case 64:
                case VoiceCallTone.TONE_MS /* 65 */:
                case 66:
                case 67:
                case 68:
                    long jZbp = zbp(i) & 1048575;
                    if (zbws.zbc(obj, jZbp) != zbws.zbc(obj2, jZbp) || !zbvz.zbE(zbws.zbf(obj, j), zbws.zbf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZbE) {
                return false;
            }
        }
        if (!((zbuf) obj).zbc.equals(((zbuf) obj2).zbc)) {
            return false;
        }
        if (this.zbh) {
            return ((zbub) obj).zbb.equals(((zbub) obj2).zbb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3 A[LOOP:2: B:53:0x00e2->B:58:0x00f3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0110 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final boolean zbk(Object obj) {
        int i;
        int i2;
        List list;
        zbvx zbvxVarZbv;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zbj) {
            int[] iArr = this.zbi;
            int[] iArr2 = this.zbc;
            int i7 = iArr[i5];
            int i8 = iArr2[i7];
            int iZbs = zbs(i7);
            int i9 = this.zbc[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = zbb.getInt(obj, i10);
                }
                i2 = i4;
                i = i10;
            } else {
                i = i6;
                i2 = i4;
            }
            if ((268435456 & iZbs) != 0 && !zbJ(obj, i7, i, i2, i11)) {
                return false;
            }
            int iZbr = zbr(iZbs);
            if (iZbr == 9 || iZbr == 17) {
                if (zbJ(obj, i7, i, i2, i11) && !zbK(obj, iZbs, zbv(i7))) {
                    return false;
                }
            } else if (iZbr == 27) {
                list = (List) zbws.zbf(obj, iZbs & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zbvxVarZbv = zbv(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zbvxVarZbv.zbk(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZbr == 60 || iZbr == 68) {
                if (zbM(obj, i8, i7) && !zbK(obj, iZbs, zbv(i7))) {
                    return false;
                }
            } else if (iZbr == 49) {
                list = (List) zbws.zbf(obj, iZbs & 1048575);
                if (list.isEmpty()) {
                    zbvxVarZbv = zbv(i7);
                    while (i3 < list.size()) {
                        if (!zbvxVarZbv.zbk(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZbr != 50) {
                continue;
            } else {
                zbvg zbvgVar = (zbvg) zbws.zbf(obj, iZbs & 1048575);
                if (!zbvgVar.isEmpty() && ((zbvf) zbw(i7)).zbc().zbc.zbb() == zbwx.MESSAGE) {
                    zbvx zbvxVarZbb = null;
                    for (Object obj2 : zbvgVar.values()) {
                        if (zbvxVarZbb == null) {
                            zbvxVarZbb = zbvu.zba().zbb(obj2.getClass());
                        }
                        if (!zbvxVarZbb.zbk(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i5++;
            i6 = i;
            i4 = i2;
        }
        return !this.zbh || ((zbub) obj).zbb.zbm();
    }
}
