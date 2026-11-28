package com.wangzan101.mika.core.device.adb;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: AdbHosts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ \u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0002J \u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH\u0002J \u0010\u0018\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\tH\u0002J \u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/AdbHosts;", "", "<init>", "()V", "LOOPBACK4", "", "ownAddress", "Ljava/net/InetAddress;", "host", "", "ownSocketAddress", "Ljava/net/InetSocketAddress;", "port", "", "interfaces", "", "Lcom/wangzan101/mika/core/device/adb/AdbHosts$LocalInterface;", "sameAddress", "", "target", "local", "parseLiteral", "raw", "parseIpv4", "parseIpv6", "isIpv4Mapped", "bytes", "ipv6Bytes", "address", "ipv6Groups", "text", "allowIpv4", "LocalInterface", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdbHosts {
    public static final AdbHosts INSTANCE = new AdbHosts();
    private static final byte[] LOOPBACK4 = {127, 0, 0, 1};

    private AdbHosts() {
    }

    /* JADX INFO: compiled from: AdbHosts.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/AdbHosts$LocalInterface;", "", "name", "", "index", "", "addresses", "", "Ljava/net/InetAddress;", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "getName", "()Ljava/lang/String;", "getIndex", "()I", "getAddresses", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class LocalInterface {
        private final List<InetAddress> addresses;
        private final int index;
        private final String name;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LocalInterface copy$default(LocalInterface localInterface, String str, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = localInterface.name;
            }
            if ((i2 & 2) != 0) {
                i = localInterface.index;
            }
            if ((i2 & 4) != 0) {
                list = localInterface.addresses;
            }
            return localInterface.copy(str, i, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final List<InetAddress> component3() {
            return this.addresses;
        }

        public final LocalInterface copy(String name, int index, List<? extends InetAddress> addresses) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(addresses, "addresses");
            return new LocalInterface(name, index, addresses);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocalInterface)) {
                return false;
            }
            LocalInterface localInterface = (LocalInterface) other;
            return Intrinsics.areEqual(this.name, localInterface.name) && this.index == localInterface.index && Intrinsics.areEqual(this.addresses, localInterface.addresses);
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + Integer.hashCode(this.index)) * 31) + this.addresses.hashCode();
        }

        public String toString() {
            return "LocalInterface(name=" + this.name + ", index=" + this.index + ", addresses=" + this.addresses + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public LocalInterface(String name, int i, List<? extends InetAddress> addresses) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(addresses, "addresses");
            this.name = name;
            this.index = i;
            this.addresses = addresses;
        }

        public final String getName() {
            return this.name;
        }

        public final int getIndex() {
            return this.index;
        }

        public final List<InetAddress> getAddresses() {
            return this.addresses;
        }
    }

    public final InetAddress ownAddress(String host) {
        Object objM9749constructorimpl;
        ArrayList arrayListEmptyList;
        Intrinsics.checkNotNullParameter(host, "host");
        try {
            Result.Companion companion = Result.INSTANCE;
            AdbHosts adbHosts = this;
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                ArrayList list = Collections.list(networkInterfaces);
                Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                arrayListEmptyList = list;
            } else {
                arrayListEmptyList = null;
            }
            if (arrayListEmptyList == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            List<NetworkInterface> list2 = arrayListEmptyList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (NetworkInterface networkInterface : list2) {
                String name = networkInterface.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                int index = networkInterface.getIndex();
                Enumeration<InetAddress> inetAddresses = networkInterface.getInetAddresses();
                Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
                ArrayList list3 = Collections.list(inetAddresses);
                Intrinsics.checkNotNullExpressionValue(list3, "list(...)");
                arrayList.add(new LocalInterface(name, index, list3));
            }
            objM9749constructorimpl = Result.m9749constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = listEmptyList;
        }
        return ownAddress(host, (List) objM9749constructorimpl);
    }

    public final InetSocketAddress ownSocketAddress(String host, int port) {
        Intrinsics.checkNotNullParameter(host, "host");
        InetAddress inetAddressOwnAddress = ownAddress(host);
        if (inetAddressOwnAddress != null) {
            return new InetSocketAddress(inetAddressOwnAddress, port);
        }
        return null;
    }

    private final InetAddress ownAddress(String host, List<LocalInterface> interfaces) {
        InetAddress literal = parseLiteral(host, interfaces);
        if (literal == null) {
            return null;
        }
        if (literal.isLoopbackAddress()) {
            return literal;
        }
        if (literal.getAddress().length == 4 && literal.getAddress()[0] == 127) {
            return literal;
        }
        List<LocalInterface> list = interfaces;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<InetAddress> addresses = ((LocalInterface) it.next()).getAddresses();
                if (!(addresses instanceof Collection) || !addresses.isEmpty()) {
                    Iterator<T> it2 = addresses.iterator();
                    while (it2.hasNext()) {
                        if (INSTANCE.sameAddress(literal, (InetAddress) it2.next())) {
                            return literal;
                        }
                    }
                }
            }
        }
        return null;
    }

    private final boolean sameAddress(InetAddress target, InetAddress local) {
        if (!Arrays.equals(target.getAddress(), local.getAddress())) {
            return false;
        }
        if ((target instanceof Inet6Address) && (local instanceof Inet6Address)) {
            Inet6Address inet6Address = (Inet6Address) target;
            if (inet6Address.getScopeId() != 0 && inet6Address.getScopeId() != ((Inet6Address) local).getScopeId()) {
                return false;
            }
        }
        return true;
    }

    private final InetAddress parseLiteral(String raw, List<LocalInterface> interfaces) {
        String string = StringsKt.trim((CharSequence) raw).toString();
        if (StringsKt.equals(string, "localhost", true) || StringsKt.equals(string, "localhost.", true)) {
            return InetAddress.getByAddress(null, LOOPBACK4);
        }
        String str = string;
        if (str.length() != 0) {
            for (int i = 0; i < str.length(); i++) {
                if (!CharsKt.isWhitespace(str.charAt(i))) {
                }
            }
            if (StringsKt.startsWith$default((CharSequence) str, AbstractJsonLexerKt.BEGIN_LIST, false, 2, (Object) null) || StringsKt.endsWith$default((CharSequence) str, AbstractJsonLexerKt.END_LIST, false, 2, (Object) null)) {
                if (!StringsKt.startsWith$default((CharSequence) str, AbstractJsonLexerKt.BEGIN_LIST, false, 2, (Object) null) || !StringsKt.endsWith$default((CharSequence) str, AbstractJsonLexerKt.END_LIST, false, 2, (Object) null) || string.length() < 3) {
                    return null;
                }
                string = string.substring(1, string.length() - 1);
                Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                String str2 = string;
                if (!StringsKt.contains$default((CharSequence) str2, AbstractJsonLexerKt.COLON, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, AbstractJsonLexerKt.BEGIN_LIST, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, AbstractJsonLexerKt.END_LIST, false, 2, (Object) null)) {
                    return null;
                }
            }
            if (StringsKt.contains$default((CharSequence) string, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
                return parseIpv6(string, interfaces);
            }
            byte[] ipv4 = parseIpv4(string);
            if (ipv4 != null) {
                return InetAddress.getByAddress(null, ipv4);
            }
            return null;
        }
        return null;
    }

    private final byte[] parseIpv4(String host) {
        List<String> listSplit$default = StringsKt.split$default((CharSequence) host, new char[]{'.'}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 4) {
            return null;
        }
        byte[] bArr = new byte[4];
        int i = 0;
        for (String str : listSplit$default) {
            int i2 = i + 1;
            String str2 = str;
            if (str2.length() != 0 && str.length() <= 3) {
                for (int i3 = 0; i3 < str2.length(); i3++) {
                    char cCharAt = str2.charAt(i3);
                    if ('0' <= cCharAt && cCharAt < ':') {
                    }
                }
                int iCharAt = 0;
                for (int i4 = 0; i4 < str2.length(); i4++) {
                    iCharAt = (iCharAt * 10) + (str2.charAt(i4) - '0');
                }
                if (iCharAt > 255) {
                    return null;
                }
                bArr[i] = (byte) iCharAt;
                i = i2;
            }
            return null;
        }
        return bArr;
    }

    private final InetAddress parseIpv6(String host, List<LocalInterface> interfaces) {
        String strSubstring;
        String strSubstring2;
        Object next;
        String str = host;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '%', 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0 && StringsKt.indexOf$default((CharSequence) str, '%', iIndexOf$default + 1, false, 4, (Object) null) >= 0) {
            return null;
        }
        int iLongValue = 0;
        if (iIndexOf$default >= 0) {
            strSubstring = host.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = host;
        }
        if (iIndexOf$default >= 0) {
            strSubstring2 = host.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        } else {
            strSubstring2 = "";
        }
        if (iIndexOf$default >= 0 && strSubstring2.length() == 0) {
            return null;
        }
        if (iIndexOf$default >= 0) {
            String str2 = strSubstring2;
            while (true) {
                if (iLongValue >= str2.length()) {
                    Long longOrNull = StringsKt.toLongOrNull(strSubstring2);
                    if (longOrNull != null) {
                        if (longOrNull.longValue() > 2147483647L) {
                            longOrNull = null;
                        }
                        if (longOrNull != null) {
                            iLongValue = (int) longOrNull.longValue();
                            break;
                        }
                    }
                    return null;
                }
                char cCharAt = str2.charAt(iLongValue);
                if ('0' > cCharAt || cCharAt >= ':') {
                    Iterator<T> it = interfaces.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((LocalInterface) next).getName(), strSubstring2));
                    LocalInterface localInterface = (LocalInterface) next;
                    if (localInterface == null) {
                        return null;
                    }
                    iLongValue = localInterface.getIndex();
                    break;
                }
                iLongValue++;
            }
        }
        byte[] bArrIpv6Bytes = ipv6Bytes(strSubstring);
        if (bArrIpv6Bytes == null) {
            return null;
        }
        if (!isIpv4Mapped(bArrIpv6Bytes)) {
            return Inet6Address.getByAddress((String) null, bArrIpv6Bytes, iLongValue);
        }
        if (iLongValue != 0) {
            return null;
        }
        return InetAddress.getByAddress(null, ArraysKt.copyOfRange(bArrIpv6Bytes, 12, 16));
    }

    private final boolean isIpv4Mapped(byte[] bytes) {
        Iterable iterableUntil = RangesKt.until(0, 10);
        if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
            Iterator it = iterableUntil.iterator();
            while (it.hasNext()) {
                if (bytes[((IntIterator) it).nextInt()] != 0) {
                    return false;
                }
            }
        }
        return bytes[10] == -1 && bytes[11] == -1;
    }

    private final byte[] ipv6Bytes(String address) {
        List<Integer> listIpv6Groups;
        List<Integer> listEmptyList;
        List<Integer> listPlus;
        String str = address;
        if (str.length() == 0) {
            return null;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"::"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() > 2) {
            return null;
        }
        boolean z = listSplit$default.size() == 2;
        if (z) {
            listIpv6Groups = ipv6Groups((String) listSplit$default.get(0), false);
            if (listIpv6Groups == null || (listEmptyList = ipv6Groups((String) listSplit$default.get(1), true)) == null) {
                return null;
            }
            listPlus = CollectionsKt.plus((Collection) listIpv6Groups, (Iterable) listEmptyList);
            if (listPlus.size() >= 8) {
                return null;
            }
        } else {
            listIpv6Groups = ipv6Groups(address, true);
            if (listIpv6Groups == null || listIpv6Groups.size() != 8) {
                return null;
            }
            listEmptyList = CollectionsKt.emptyList();
            listPlus = listIpv6Groups;
        }
        byte[] bArr = new byte[16];
        if (z) {
            ipv6Bytes$write(bArr, listIpv6Groups, 0);
            ipv6Bytes$write(bArr, listEmptyList, 8 - listEmptyList.size());
        } else {
            ipv6Bytes$write(bArr, listPlus, 0);
        }
        return bArr;
    }

    private static final void ipv6Bytes$write(byte[] bArr, List<Integer> list, int i) {
        Iterator<T> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            int iIntValue = ((Number) it.next()).intValue();
            int i4 = (i2 + i) * 2;
            bArr[i4] = (byte) (iIntValue >>> 8);
            bArr[i4 + 1] = (byte) iIntValue;
            i2 = i3;
        }
    }

    private final List<Integer> ipv6Groups(String text, boolean allowIpv4) {
        byte[] ipv4;
        String str = text;
        if (str.length() == 0) {
            return CollectionsKt.emptyList();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
        List<String> list = listSplit$default;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).length() == 0) {
                    return null;
                }
            }
        }
        ArrayList arrayList = new ArrayList(8);
        int i = 0;
        for (String str2 : list) {
            int i2 = i + 1;
            String str3 = str2;
            if (StringsKt.contains$default((CharSequence) str3, '.', false, 2, (Object) null)) {
                if (!allowIpv4 || i != CollectionsKt.getLastIndex(listSplit$default) || (ipv4 = parseIpv4(str2)) == null) {
                    return null;
                }
                ArrayList arrayList2 = arrayList;
                arrayList2.add(Integer.valueOf(((ipv4[0] & UByte.MAX_VALUE) << 8) | (ipv4[1] & UByte.MAX_VALUE)));
                arrayList2.add(Integer.valueOf((ipv4[3] & UByte.MAX_VALUE) | ((ipv4[2] & UByte.MAX_VALUE) << 8)));
            } else {
                if (str2.length() <= 4) {
                    for (int i3 = 0; i3 < str3.length(); i3++) {
                        char cCharAt = str3.charAt(i3);
                        if (('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < 'g') || ('A' <= cCharAt && cCharAt < 'G'))) {
                        }
                    }
                    arrayList.add(Integer.valueOf(Integer.parseInt(str2, CharsKt.checkRadix(16))));
                }
                return null;
            }
            i = i2;
        }
        return arrayList.size() <= 8 ? arrayList : null;
    }
}
