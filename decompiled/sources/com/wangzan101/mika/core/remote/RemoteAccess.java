package com.wangzan101.mika.core.remote;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.mcp.McpRpc;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: RemoteAccess.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 %2\u00020\u0001:\u0003#$%BW\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\"\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00170\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u001a\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u0002J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0006H\u0002R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0010`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteAccess;", "", HelperHandoff.KEY_TOKEN, "Lkotlin/Function0;", "", "clock", "", "maxFailures", "", "windowMs", "lockMs", "loopbackToken", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;IJJLkotlin/jvm/functions/Function0;)V", "failures", "Ljava/util/HashMap;", "Lcom/wangzan101/mika/core/remote/RemoteAccess$Failures;", "Lkotlin/collections/HashMap;", "check", "Lcom/wangzan101/mika/core/remote/RemoteAccess$Verdict;", "req", "Lcom/wangzan101/mika/core/remote/HttpRequest;", "handle", "Lcom/wangzan101/mika/core/remote/HttpResponse;", HelperHandoff.KEY_NEXT, "Lkotlin/Function1;", "presented", "matches", "", "given", "expected", "fail", "", "who", MainScreenWatch.KEY_NOW, "Verdict", "Failures", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteAccess {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Function0<Long> clock;
    private final HashMap<String, Failures> failures;
    private final long lockMs;
    private final Function0<String> loopbackToken;
    private final int maxFailures;
    private final Function0<String> token;
    private final long windowMs;

    public RemoteAccess(Function0<String> token, Function0<Long> clock, int i, long j, long j2, Function0<String> loopbackToken) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(loopbackToken, "loopbackToken");
        this.token = token;
        this.clock = clock;
        this.maxFailures = i;
        this.windowMs = j;
        this.lockMs = j2;
        this.loopbackToken = loopbackToken;
        this.failures = new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.remote.RemoteAccess$1, reason: invalid class name */
    /* JADX INFO: compiled from: RemoteAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ RemoteAccess(Function0 function0, Function0 function1, int i, long j, long j2, Function0 function2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i2 & 2) != 0 ? AnonymousClass1.INSTANCE : function1, (i2 & 4) != 0 ? 5 : i, (i2 & 8) != 0 ? 60000L : j, (i2 & 16) == 0 ? j2 : 60000L, (i2 & 32) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.remote.RemoteAccess.2
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function2);
    }

    /* JADX INFO: compiled from: RemoteAccess.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteAccess$Verdict;", "", "Pass", "Reject", "Lcom/wangzan101/mika/core/remote/RemoteAccess$Verdict$Pass;", "Lcom/wangzan101/mika/core/remote/RemoteAccess$Verdict$Reject;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Verdict {

        /* JADX INFO: compiled from: RemoteAccess.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteAccess$Verdict$Pass;", "Lcom/wangzan101/mika/core/remote/RemoteAccess$Verdict;", "owner", "", "<init>", "(Ljava/lang/String;)V", "getOwner", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Pass implements Verdict {
            private final String owner;

            public static /* synthetic */ Pass copy$default(Pass pass, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = pass.owner;
                }
                return pass.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getOwner() {
                return this.owner;
            }

            public final Pass copy(String owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                return new Pass(owner);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Pass) && Intrinsics.areEqual(this.owner, ((Pass) other).owner);
            }

            public int hashCode() {
                return this.owner.hashCode();
            }

            public String toString() {
                return "Pass(owner=" + this.owner + ")";
            }

            public Pass(String owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.owner = owner;
            }

            public final String getOwner() {
                return this.owner;
            }
        }

        /* JADX INFO: compiled from: RemoteAccess.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteAccess$Verdict$Reject;", "Lcom/wangzan101/mika/core/remote/RemoteAccess$Verdict;", NotificationCompat.CATEGORY_STATUS, "", "message", "", "headers", "", "<init>", "(ILjava/lang/String;Ljava/util/Map;)V", "getStatus", "()I", "getMessage", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Reject implements Verdict {
            private final Map<String, String> headers;
            private final String message;
            private final int status;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Reject copy$default(Reject reject, int i, String str, Map map, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = reject.status;
                }
                if ((i2 & 2) != 0) {
                    str = reject.message;
                }
                if ((i2 & 4) != 0) {
                    map = reject.headers;
                }
                return reject.copy(i, str, map);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getStatus() {
                return this.status;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Map<String, String> component3() {
                return this.headers;
            }

            public final Reject copy(int status, String message, Map<String, String> headers) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(headers, "headers");
                return new Reject(status, message, headers);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Reject)) {
                    return false;
                }
                Reject reject = (Reject) other;
                return this.status == reject.status && Intrinsics.areEqual(this.message, reject.message) && Intrinsics.areEqual(this.headers, reject.headers);
            }

            public int hashCode() {
                return (((Integer.hashCode(this.status) * 31) + this.message.hashCode()) * 31) + this.headers.hashCode();
            }

            public String toString() {
                return "Reject(status=" + this.status + ", message=" + this.message + ", headers=" + this.headers + ")";
            }

            public Reject(int i, String message, Map<String, String> headers) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(headers, "headers");
                this.status = i;
                this.message = message;
                this.headers = headers;
            }

            public /* synthetic */ Reject(int i, String str, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i, str, (i2 & 4) != 0 ? MapsKt.emptyMap() : map);
            }

            public final Map<String, String> getHeaders() {
                return this.headers;
            }

            public final String getMessage() {
                return this.message;
            }

            public final int getStatus() {
                return this.status;
            }
        }
    }

    /* JADX INFO: compiled from: RemoteAccess.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteAccess$Failures;", "", "count", "", "since", "", "lockedUntil", "<init>", "(IJJ)V", "getCount", "()I", "setCount", "(I)V", "getSince", "()J", "setSince", "(J)V", "getLockedUntil", "setLockedUntil", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Failures {
        private int count;
        private long lockedUntil;
        private long since;

        public Failures(int i, long j, long j2) {
            this.count = i;
            this.since = j;
            this.lockedUntil = j2;
        }

        public final int getCount() {
            return this.count;
        }

        public final long getLockedUntil() {
            return this.lockedUntil;
        }

        public final long getSince() {
            return this.since;
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public final void setLockedUntil(long j) {
            this.lockedUntil = j;
        }

        public final void setSince(long j) {
            this.since = j;
        }
    }

    public final Verdict check(HttpRequest req) {
        Intrinsics.checkNotNullParameter(req, "req");
        if (req.header("origin") != null) {
            return new Verdict.Reject(403, "Browser requests are not allowed", null, 4, null);
        }
        String source = req.getSource();
        long jLongValue = this.clock.invoke().longValue();
        synchronized (this.failures) {
            Failures failures = this.failures.get(source);
            if (failures != null && failures.getLockedUntil() > jLongValue) {
                return new Verdict.Reject(429, "Too many failed attempts", MapsKt.mapOf(TuplesKt.to("Retry-After", String.valueOf(RangesKt.coerceAtLeast(((failures.getLockedUntil() - jLongValue) + ((long) 999)) / ((long) 1000), 1L)))));
            }
            Unit unit = Unit.INSTANCE;
            String strPresented = presented(req);
            String strInvoke = req.getRemote().isLoopbackAddress() ? this.loopbackToken.invoke() : null;
            boolean z = strPresented != null && matches(strPresented, this.token.invoke());
            boolean z2 = strPresented != null && matches(strPresented, strInvoke);
            if (strPresented == null || (!z && !z2)) {
                fail(source, jLongValue);
                return new Verdict.Reject(401, "Missing or wrong access token", MapsKt.mapOf(TuplesKt.to("WWW-Authenticate", "Bearer")));
            }
            synchronized (this.failures) {
                this.failures.remove(source);
            }
            return new Verdict.Pass(z ? RemoteOwnership.INSTANCE.of(strPresented) : RemoteOwnership.USB);
        }
    }

    public final HttpResponse handle(HttpRequest req, Function1<? super HttpRequest, HttpResponse> next) {
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(next, "next");
        Verdict verdictCheck = check(req);
        if (!(verdictCheck instanceof Verdict.Reject)) {
            if (verdictCheck instanceof Verdict.Pass) {
                return next.invoke(req.ownedBy(((Verdict.Pass) verdictCheck).getOwner()));
            }
            throw new NoWhenBranchMatchedException();
        }
        if (Intrinsics.areEqual(req.getPath(), McpRpc.PATH)) {
            Verdict.Reject reject = (Verdict.Reject) verdictCheck;
            return McpRpc.INSTANCE.transportError(reject.getStatus(), reject.getMessage(), reject.getHeaders());
        }
        Verdict.Reject reject2 = (Verdict.Reject) verdictCheck;
        return RemoteTaskApi.INSTANCE.error(reject2.getStatus(), "access_denied", reject2.getMessage(), reject2.getHeaders());
    }

    private final String presented(HttpRequest req) {
        String strHeader = req.header("authorization");
        if (strHeader == null || strHeader.length() <= 7) {
            return null;
        }
        String strSubstring = strHeader.substring(0, 7);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (!StringsKt.equals(strSubstring, "Bearer ", true)) {
            return null;
        }
        String strSubstring2 = strHeader.substring(7);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return StringsKt.trim((CharSequence) strSubstring2).toString();
    }

    private final boolean matches(String given, String expected) {
        String str = expected;
        return (str == null || str.length() == 0 || !INSTANCE.same(given, expected)) ? false : true;
    }

    private final void fail(String who, long now) {
        Object obj;
        synchronized (this.failures) {
            HashMap<String, Failures> map = this.failures;
            Failures failures = map.get(who);
            if (failures == null) {
                failures = new Failures(0, now, 0L);
                map.put(who, failures);
            }
            Failures failures2 = failures;
            if (now - failures2.getSince() > this.windowMs) {
                failures2.setCount(0);
                failures2.setSince(now);
            }
            failures2.setCount(failures2.getCount() + 1);
            if (failures2.getCount() >= this.maxFailures) {
                failures2.setLockedUntil(this.lockMs + now);
                failures2.setCount(0);
                failures2.setSince(now);
            }
            if (this.failures.size() > 256) {
                Set<Map.Entry<String, Failures>> setEntrySet = this.failures.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                Iterator<T> it = setEntrySet.iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    if (it.hasNext()) {
                        long since = ((Failures) ((Map.Entry) next).getValue()).getSince();
                        do {
                            Object next2 = it.next();
                            long since2 = ((Failures) ((Map.Entry) next2).getValue()).getSince();
                            if (since > since2) {
                                next = next2;
                                since = since2;
                            }
                        } while (it.hasNext());
                    }
                    obj = next;
                } else {
                    obj = null;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (entry != null) {
                    this.failures.remove(entry.getKey());
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: RemoteAccess.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteAccess$Companion;", "", "<init>", "()V", "same", "", "a", "", "b", "privateAddress", "Ljava/net/InetAddress;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean same(String a, String b) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            byte[] bytes = a.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            byte[] bytes2 = b.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            return MessageDigest.isEqual(bArrDigest, messageDigest.digest(bytes2));
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0061  */
        public final boolean privateAddress(InetAddress a) {
            byte[] bArrCopyOfRange;
            Intrinsics.checkNotNullParameter(a, "a");
            if (a instanceof Inet4Address) {
                bArrCopyOfRange = ((Inet4Address) a).getAddress();
            } else if (a instanceof Inet6Address) {
                byte[] address = ((Inet6Address) a).getAddress();
                Iterable iterableUntil = RangesKt.until(0, 10);
                if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
                    Iterator it = iterableUntil.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (address[((IntIterator) it).nextInt()] == 0) {
                            }
                        } else if (address[10] != -1 && address[11] == -1) {
                            Intrinsics.checkNotNull(address);
                            bArrCopyOfRange = ArraysKt.copyOfRange(address, 12, 16);
                        }
                        bArrCopyOfRange = null;
                    }
                } else if (address[10] != -1) {
                    bArrCopyOfRange = null;
                } else {
                    bArrCopyOfRange = null;
                }
            } else {
                bArrCopyOfRange = null;
            }
            if (bArrCopyOfRange != null) {
                int i = bArrCopyOfRange[0] & UByte.MAX_VALUE;
                int i2 = bArrCopyOfRange[1] & UByte.MAX_VALUE;
                return i == 127 || i == 10 || (i == 172 && 16 <= i2 && i2 < 32) || ((i == 192 && i2 == 168) || ((i == 100 && 64 <= i2 && i2 < 128) || (i == 169 && i2 == 254)));
            }
            if (a.isLoopbackAddress()) {
                return true;
            }
            byte b = a.getAddress()[0];
            return (b & 254) == 252 || ((b & UByte.MAX_VALUE) == 254 && (a.getAddress()[1] & 192) == 128);
        }
    }
}
