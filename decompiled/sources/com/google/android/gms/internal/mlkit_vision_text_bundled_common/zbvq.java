package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zbvq implements zbvx {
    private final zbvm zba;
    private final zbwl zbb;
    private final boolean zbc;
    private final zbtq zbd;

    private zbvq(zbwl zbwlVar, zbtq zbtqVar, zbvm zbvmVar) {
        this.zbb = zbwlVar;
        this.zbc = zbvmVar instanceof zbub;
        this.zbd = zbtqVar;
        this.zba = zbvmVar;
    }

    static zbvq zbc(zbwl zbwlVar, zbtq zbtqVar, zbvm zbvmVar) {
        return new zbvq(zbwlVar, zbtqVar, zbvmVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final int zba(Object obj) {
        int iZbb = ((zbuf) obj).zbc.zbb();
        return this.zbc ? iZbb + ((zbub) obj).zbb.zbc() : iZbb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final int zbb(Object obj) {
        int iHashCode = ((zbuf) obj).zbc.hashCode();
        return this.zbc ? (iHashCode * 53) + ((zbub) obj).zbb.zba.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final Object zbe() {
        zbvm zbvmVar = this.zba;
        return zbvmVar instanceof zbuf ? ((zbuf) zbvmVar).zbt() : zbvmVar.zbJ().zbl();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final void zbf(Object obj) {
        this.zbb.zbb(obj);
        this.zbd.zba(obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final void zbg(Object obj, Object obj2) {
        zbvz.zbp(this.zbb, obj, obj2);
        if (this.zbc) {
            zbvz.zbo(this.zbd, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb A[EDGE_INSN: B:57:0x00bb->B:33:0x00bb BREAK  A[LOOP:1: B:18:0x0065->B:60:0x0065], SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final void zbh(Object obj, byte[] bArr, int i, int i2, zbsq zbsqVar) throws IOException {
        zbuf zbufVar = (zbuf) obj;
        zbwm zbwmVarZbf = zbufVar.zbc;
        if (zbwmVarZbf == zbwm.zbc()) {
            zbwmVarZbf = zbwm.zbf();
            zbufVar.zbc = zbwmVarZbf;
        }
        zbtu zbtuVarZbg = ((zbub) obj).zbg();
        zbud zbudVarZbc = null;
        while (i < i2) {
            int iZbk = zbsr.zbk(bArr, i, zbsqVar);
            int i3 = zbsqVar.zba;
            if (i3 == 11) {
                int i4 = 0;
                zbtc zbtcVar = null;
                while (iZbk < i2) {
                    iZbk = zbsr.zbk(bArr, iZbk, zbsqVar);
                    int i5 = zbsqVar.zba;
                    int i6 = i5 >>> 3;
                    int i7 = i5 & 7;
                    if (i6 == 2) {
                        if (i7 != 0) {
                            if (i5 != 12) {
                                break;
                                break;
                            }
                            iZbk = zbsr.zbq(i5, bArr, iZbk, i2, zbsqVar);
                        } else {
                            iZbk = zbsr.zbk(bArr, iZbk, zbsqVar);
                            i4 = zbsqVar.zba;
                            zbudVarZbc = zbsqVar.zbd.zbc(this.zba, i4);
                        }
                    } else {
                        if (i6 == 3) {
                            if (zbudVarZbc != null) {
                                iZbk = zbsr.zbe(zbvu.zba().zbb(zbudVarZbc.zba.getClass()), bArr, iZbk, i2, zbsqVar);
                                zbtuVarZbg.zbj(zbudVarZbc.zbb, zbsqVar.zbc);
                            } else if (i7 == 2) {
                                iZbk = zbsr.zba(bArr, iZbk, zbsqVar);
                                zbtcVar = (zbtc) zbsqVar.zbc;
                            }
                        }
                        if (i5 != 12) {
                            break;
                        } else {
                            iZbk = zbsr.zbq(i5, bArr, iZbk, i2, zbsqVar);
                        }
                    }
                }
                if (zbtcVar != null) {
                    zbwmVarZbf.zbj((i4 << 3) | 2, zbtcVar);
                }
                i = iZbk;
            } else if ((i3 & 7) == 2) {
                zbud zbudVarZbc2 = zbsqVar.zbd.zbc(this.zba, i3 >>> 3);
                if (zbudVarZbc2 != null) {
                    i = zbsr.zbe(zbvu.zba().zbb(zbudVarZbc2.zba.getClass()), bArr, iZbk, i2, zbsqVar);
                    zbtuVarZbg.zbj(zbudVarZbc2.zbb, zbsqVar.zbc);
                } else {
                    i = zbsr.zbj(i3, bArr, iZbk, i2, zbwmVarZbf, zbsqVar);
                }
                zbudVarZbc = zbudVarZbc2;
            } else {
                i = zbsr.zbq(i3, bArr, iZbk, i2, zbsqVar);
            }
        }
        if (i != i2) {
            throw new zbuq("Failed to parse the message.");
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final void zbi(Object obj, zbwy zbwyVar) throws IOException {
        Iterator itZbg = ((zbub) obj).zbb.zbg();
        while (itZbg.hasNext()) {
            Map.Entry entry = (Map.Entry) itZbg.next();
            zbtt zbttVar = (zbtt) entry.getKey();
            if (zbttVar.zbe() != zbwx.MESSAGE) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zbttVar.zbg();
            zbttVar.zbf();
            if (entry instanceof zbut) {
                zbttVar.zba();
                zbwyVar.zbx(32149011, ((zbut) entry).zba().zbb());
            } else {
                zbttVar.zba();
                zbwyVar.zbx(32149011, entry.getValue());
            }
        }
        ((zbuf) obj).zbc.zbk(zbwyVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final boolean zbj(Object obj, Object obj2) {
        if (!((zbuf) obj).zbc.equals(((zbuf) obj2).zbc)) {
            return false;
        }
        if (this.zbc) {
            return ((zbub) obj).zbb.equals(((zbub) obj2).zbb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvx
    public final boolean zbk(Object obj) {
        return ((zbub) obj).zbb.zbm();
    }
}
