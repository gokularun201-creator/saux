package com.wangzan101.mika.core.cap.web;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: PageDigest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/DeclaredTime;", "", "<init>", "()V", "read", "", "raw", "zone", "sc", "Lcom/wangzan101/mika/core/cap/web/DeclaredTime$Scan;", "Scan", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeclaredTime {
    public static final DeclaredTime INSTANCE = new DeclaredTime();

    /* JADX INFO: compiled from: PageDigest.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0003J\r\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/DeclaredTime$Scan;", "", "s", "", "<init>", "(Ljava/lang/String;)V", "getS", "()Ljava/lang/String;", "i", "", "getI", "()I", "setI", "(I)V", "skipNonDigits", "", "digits", "peek", "", "()Ljava/lang/Character;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Scan {
        private int i;
        private final String s;

        public Scan(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            this.s = s;
        }

        public final String getS() {
            return this.s;
        }

        public final int getI() {
            return this.i;
        }

        public final void setI(int i) {
            this.i = i;
        }

        public final void skipNonDigits() {
            while (this.i < this.s.length() && !Character.isDigit(this.s.charAt(this.i))) {
                this.i++;
            }
        }

        public final String digits() {
            int i = this.i;
            while (this.i < this.s.length() && Character.isDigit(this.s.charAt(this.i))) {
                this.i++;
            }
            String strSubstring = this.s.substring(i, this.i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }

        public final Character peek() {
            return StringsKt.getOrNull(this.s, this.i);
        }
    }

    private DeclaredTime() {
    }

    public final String read(String raw) {
        Object objM9749constructorimpl;
        Character chPeek;
        Character chPeek2;
        Character chPeek3;
        Character chPeek4;
        Object objM9749constructorimpl2;
        Intrinsics.checkNotNullParameter(raw, "raw");
        String string = StringsKt.trim((CharSequence) raw).toString();
        if (string.length() == 0 || string.length() > 60) {
            return null;
        }
        Scan scan = new Scan(string);
        scan.skipNonDigits();
        String strDigits = scan.digits();
        if (strDigits.length() != 4) {
            strDigits = null;
        }
        if (strDigits == null) {
            return null;
        }
        int i = Integer.parseInt(strDigits);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (int i3 = 0; i3 < 2; i3++) {
            Character chPeek5 = scan.peek();
            if (chPeek5 != null) {
                char cCharValue = chPeek5.charValue();
                if (!Character.isDigit(cCharValue) && (!CharsKt.isWhitespace(cCharValue) || !arrayList.isEmpty())) {
                    scan.setI(scan.getI() + 1);
                    String strDigits2 = scan.digits();
                    int length = strDigits2.length();
                    if (1 > length || length >= 3) {
                        strDigits2 = null;
                    }
                    if (strDigits2 == null) {
                        return null;
                    }
                    arrayList.add(Integer.valueOf(Integer.parseInt(strDigits2)));
                }
            }
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            DeclaredTime declaredTime = this;
            Object obj = arrayList.get(0);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            int iIntValue = ((Number) obj).intValue();
            Object obj2 = arrayList.get(1);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            objM9749constructorimpl = Result.m9749constructorimpl(LocalDate.of(i, iIntValue, ((Number) obj2).intValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        LocalDate localDate = (LocalDate) objM9749constructorimpl;
        if (localDate == null) {
            return null;
        }
        Character chPeek6 = scan.peek();
        if (chPeek6 != null && chPeek6.charValue() == 26085) {
            scan.setI(scan.getI() + 1);
        }
        int i4 = scan.getI();
        Character chPeek7 = scan.peek();
        if ((chPeek7 == null || chPeek7.charValue() != 'T') && (((chPeek = scan.peek()) == null || chPeek.charValue() != 't') && ((chPeek2 = scan.peek()) == null || chPeek2.charValue() != ' '))) {
            return localDate.toString();
        }
        scan.setI(scan.getI() + 1);
        String strDigits3 = scan.digits();
        int length2 = strDigits3.length();
        if (1 > length2 || length2 >= 3) {
            strDigits3 = null;
        }
        Integer numValueOf = strDigits3 != null ? Integer.valueOf(Integer.parseInt(strDigits3)) : null;
        if (numValueOf == null || (chPeek3 = scan.peek()) == null || chPeek3.charValue() != ':') {
            scan.setI(i4);
            return localDate.toString();
        }
        scan.setI(scan.getI() + 1);
        String strDigits4 = scan.digits();
        if (strDigits4.length() != 2) {
            strDigits4 = null;
        }
        if (strDigits4 == null) {
            return localDate.toString();
        }
        int i5 = Integer.parseInt(strDigits4);
        Character chPeek8 = scan.peek();
        if (chPeek8 != null && chPeek8.charValue() == ':') {
            scan.setI(scan.getI() + 1);
            String strDigits5 = scan.digits();
            if (strDigits5.length() != 2) {
                strDigits5 = null;
            }
            if (strDigits5 == null) {
                return null;
            }
            i2 = Integer.parseInt(strDigits5);
        }
        Character chPeek9 = scan.peek();
        if ((chPeek9 != null && chPeek9.charValue() == '.') || ((chPeek4 = scan.peek()) != null && chPeek4.charValue() == ',')) {
            scan.setI(scan.getI() + 1);
            scan.digits();
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            DeclaredTime declaredTime2 = this;
            objM9749constructorimpl2 = Result.m9749constructorimpl(LocalTime.of(numValueOf.intValue(), i5, i2));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = null;
        }
        LocalTime localTime = (LocalTime) objM9749constructorimpl2;
        if (localTime == null) {
            return null;
        }
        String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(localTime.getHour()), Integer.valueOf(localTime.getMinute()), Integer.valueOf(localTime.getSecond())}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = localDate + ExifInterface.GPS_DIRECTION_TRUE + str;
        String strZone = zone(scan);
        if (strZone == null) {
            strZone = "";
        }
        return str2 + strZone;
    }

    private final String zone(Scan sc) {
        Pair pair;
        Character chPeek;
        while (true) {
            Character chPeek2 = sc.peek();
            if (chPeek2 == null || chPeek2.charValue() != ' ') {
                break;
            }
            sc.setI(sc.getI() + 1);
        }
        Character chPeek3 = sc.peek();
        if (chPeek3 == null) {
            return null;
        }
        char cCharValue = chPeek3.charValue();
        if (cCharValue == 'Z' || cCharValue == 'z') {
            return "Z";
        }
        if (cCharValue != '+' && cCharValue != '-') {
            return null;
        }
        sc.setI(sc.getI() + 1);
        String strDigits = sc.digits();
        if (strDigits.length() == 4) {
            String strSubstring = strDigits.substring(0, 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = strDigits.substring(2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            pair = TuplesKt.to(strSubstring, strSubstring2);
        } else {
            int length = strDigits.length();
            if (1 > length || length >= 3 || (chPeek = sc.peek()) == null || chPeek.charValue() != ':') {
                int length2 = strDigits.length();
                if (1 <= length2 && length2 < 3) {
                    pair = TuplesKt.to(strDigits, TarConstants.VERSION_POSIX);
                }
                return null;
            }
            sc.setI(sc.getI() + 1);
            pair = TuplesKt.to(strDigits, sc.digits());
        }
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        Integer intOrNull = StringsKt.toIntOrNull(str);
        if (intOrNull != null) {
            int iIntValue = intOrNull.intValue();
            Integer intOrNull2 = StringsKt.toIntOrNull(str2);
            if (intOrNull2 != null) {
                int iIntValue2 = intOrNull2.intValue();
                if (iIntValue <= 14 && iIntValue2 <= 59) {
                    if (iIntValue == 0 && iIntValue2 == 0) {
                        return "Z";
                    }
                    String str3 = String.format("%c%02d:%02d", Arrays.copyOf(new Object[]{Character.valueOf(cCharValue), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)}, 3));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    return str3;
                }
            }
        }
        return null;
    }
}
