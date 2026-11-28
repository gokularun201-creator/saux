package com.wangzan101.mika.core.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.Dns;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: DownloadAddressPolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/DownloadAddressPolicy;", "", "<init>", "()V", "refusal", "", ImagesContract.URL, "blockedHost", "", "host", "blockedAddress", "a", "Ljava/net/InetAddress;", "blockedV4", "b", "", "guardedDns", "Lokhttp3/Dns;", "delegate", "IPV4", "Lkotlin/text/Regex;", "LOCAL_SUFFIXES", "", "NAT64", "BlockedAddress", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadAddressPolicy {
    public static final DownloadAddressPolicy INSTANCE = new DownloadAddressPolicy();
    private static final Regex IPV4 = new Regex("^[0-9]+(?:\\.[0-9]+)*$");
    private static final List<String> LOCAL_SUFFIXES = CollectionsKt.listOf((Object[]) new String[]{".localhost", ".local", ".lan", ".home.arpa", ".internal", ".intranet"});
    private static final byte[] NAT64 = {0, 100, -1, -101, 0, 0, 0, 0, 0, 0, 0, 0};

    private DownloadAddressPolicy() {
    }

    public final String refusal(String url) {
        String strHost;
        Intrinsics.checkNotNullParameter(url, "url");
        String strCheckNavigable = WebUrlPolicy.INSTANCE.checkNavigable(url);
        if (strCheckNavigable != null) {
            return strCheckNavigable;
        }
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(url);
        if (httpUrl == null || (strHost = httpUrl.host()) == null) {
            return "not a web address";
        }
        if (blockedHost(strHost)) {
            return "local or private network address";
        }
        return null;
    }

    public final boolean blockedHost(String host) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(host, "host");
        String lowerCase = StringsKt.trimEnd(StringsKt.trim((CharSequence) host).toString(), '.').toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strRemoveSuffix = StringsKt.removeSuffix(StringsKt.removePrefix(lowerCase, (CharSequence) "["), (CharSequence) "]");
        String str = strRemoveSuffix;
        if (str.length() != 0 && !Intrinsics.areEqual(strRemoveSuffix, "localhost")) {
            List<String> list = LOCAL_SUFFIXES;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (StringsKt.endsWith$default(strRemoveSuffix, (String) it.next(), false, 2, (Object) null)) {
                    }
                }
            }
            if (!IPV4.matches(str) && !StringsKt.contains$default((CharSequence) str, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
                return false;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                DownloadAddressPolicy downloadAddressPolicy = this;
                objM9749constructorimpl = Result.m9749constructorimpl(InetAddress.getByName(strRemoveSuffix));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            InetAddress inetAddress = (InetAddress) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
            if (inetAddress == null) {
                return true;
            }
            return blockedAddress(inetAddress);
        }
        return true;
    }

    public final boolean blockedAddress(InetAddress a) {
        Intrinsics.checkNotNullParameter(a, "a");
        if (a.isAnyLocalAddress() || a.isLoopbackAddress() || a.isLinkLocalAddress() || a.isSiteLocalAddress() || a.isMulticastAddress()) {
            return true;
        }
        byte[] address = a.getAddress();
        if (a instanceof Inet4Address) {
            Intrinsics.checkNotNull(address);
            return blockedV4(address);
        }
        if (!(a instanceof Inet6Address) || (address[0] & 254) == 252) {
            return true;
        }
        Intrinsics.checkNotNull(address);
        byte[] bArrCopyOfRange = ArraysKt.copyOfRange(address, 0, 10);
        int length = bArrCopyOfRange.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                if (address[10] != -1 || address[11] != -1 || !blockedV4(ArraysKt.copyOfRange(address, 12, 16))) {
                    break;
                    break;
                    break;
                }
                return true;
            }
            if (bArrCopyOfRange[i] != 0) {
                break;
            }
            i++;
        }
        return Arrays.equals(ArraysKt.copyOfRange(address, 0, 12), NAT64) && blockedV4(ArraysKt.copyOfRange(address, 12, 16));
    }

    private final boolean blockedV4(byte[] b) {
        int i = b[0] & UByte.MAX_VALUE;
        int i2 = b[1] & UByte.MAX_VALUE;
        return i == 0 || i == 10 || i == 127 || i >= 224 || (i == 100 && 64 <= i2 && i2 < 128) || ((i == 169 && i2 == 254) || ((i == 172 && 16 <= i2 && i2 < 32) || ((i == 192 && i2 == 168) || ((i == 192 && i2 == 0 && (b[2] & UByte.MAX_VALUE) == 0) || (i == 198 && 18 <= i2 && i2 < 20)))));
    }

    public static /* synthetic */ Dns guardedDns$default(DownloadAddressPolicy downloadAddressPolicy, Dns dns, int i, Object obj) {
        if ((i & 1) != 0) {
            dns = Dns.SYSTEM;
        }
        return downloadAddressPolicy.guardedDns(dns);
    }

    public final Dns guardedDns(final Dns delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new Dns() { // from class: com.wangzan101.mika.core.cap.web.DownloadAddressPolicy.guardedDns.1
            @Override // okhttp3.Dns
            public List<InetAddress> lookup(String hostname) throws UnknownHostException {
                Intrinsics.checkNotNullParameter(hostname, "hostname");
                if (DownloadAddressPolicy.INSTANCE.blockedHost(hostname)) {
                    throw new BlockedAddress(hostname);
                }
                List<InetAddress> listLookup = delegate.lookup(hostname);
                List<InetAddress> list = listLookup;
                DownloadAddressPolicy downloadAddressPolicy = DownloadAddressPolicy.INSTANCE;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (downloadAddressPolicy.blockedAddress((InetAddress) it.next())) {
                            throw new BlockedAddress(hostname);
                        }
                    }
                }
                return listLookup;
            }
        };
    }

    /* JADX INFO: compiled from: DownloadAddressPolicy.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/DownloadAddressPolicy$BlockedAddress;", "Ljava/net/UnknownHostException;", "host", "", "<init>", "(Ljava/lang/String;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BlockedAddress extends UnknownHostException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BlockedAddress(String host) {
            super(host + " resolves to a local or private network address");
            Intrinsics.checkNotNullParameter(host, "host");
        }
    }
}
