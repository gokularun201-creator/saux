package com.wangzan101.mika.core.cap.web.cdp;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: CdpTransport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ8\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000bJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0014\u001a\u00020\u000bJ\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bJ:\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/cdp/CdpDiscovery;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "version", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpBrowserVersion;", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/wangzan101/mika/core/cap/web/cdp/CdpTransport;", "endpoint", "", "host", "timeoutMs", "", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpTransport;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "list", "", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpTargetInfo;", "parseVersion", "body", "parseList", "webSocketPath", "webSocketUrl", "get", "path", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpTransport;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "DEFAULT_HOST", "DEFAULT_TIMEOUT_MS", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CdpDiscovery {
    public static final String DEFAULT_HOST = "localhost";
    public static final long DEFAULT_TIMEOUT_MS = 5000;
    public static final CdpDiscovery INSTANCE = new CdpDiscovery();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.cap.web.cdp.CdpDiscovery$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return CdpDiscovery.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpDiscovery$list$1, reason: invalid class name */
    /* JADX INFO: compiled from: CdpTransport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpDiscovery", f = "CdpTransport.kt", i = {}, l = {60}, m = "list", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpDiscovery.this.list(null, null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpDiscovery$version$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CdpTransport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpDiscovery", f = "CdpTransport.kt", i = {}, l = {57}, m = "version", n = {}, s = {})
    static final class C13221 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13221(Continuation<? super C13221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CdpDiscovery.this.version(null, null, null, 0L, this);
        }
    }

    private CdpDiscovery() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object version$default(CdpDiscovery cdpDiscovery, CdpTransport cdpTransport, String str, String str2, long j, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "localhost";
        }
        String str3 = str2;
        if ((i & 8) != 0) {
            j = 5000;
        }
        return cdpDiscovery.version(cdpTransport, str, str3, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object version(CdpTransport cdpTransport, String str, String str2, long j, Continuation<? super CdpBrowserVersion> continuation) {
        C13221 c13221;
        if (continuation instanceof C13221) {
            c13221 = (C13221) continuation;
            if ((c13221.label & Integer.MIN_VALUE) != 0) {
                c13221.label -= Integer.MIN_VALUE;
            } else {
                c13221 = new C13221(continuation);
            }
        } else {
            c13221 = new C13221(continuation);
        }
        C13221 c13222 = c13221;
        Object obj = c13222.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13222.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c13222.L$0 = this;
            c13222.label = 1;
            obj = get(cdpTransport, str, "/json/version", str2, j, c13222);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (CdpDiscovery) c13222.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return this.parseVersion((String) obj);
    }

    public static /* synthetic */ Object list$default(CdpDiscovery cdpDiscovery, CdpTransport cdpTransport, String str, String str2, long j, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "localhost";
        }
        String str3 = str2;
        if ((i & 8) != 0) {
            j = 5000;
        }
        return cdpDiscovery.list(cdpTransport, str, str3, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object list(CdpTransport cdpTransport, String str, String str2, long j, Continuation<? super List<CdpTargetInfo>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass2.L$0 = this;
            anonymousClass2.label = 1;
            obj = get(cdpTransport, str, "/json/list", str2, j, anonymousClass2);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (CdpDiscovery) anonymousClass2.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return this.parseList((String) obj);
    }

    public final CdpBrowserVersion parseVersion(String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        Json json2 = json;
        json2.getSerializersModule();
        return (CdpBrowserVersion) json2.decodeFromString(CdpBrowserVersion.INSTANCE.serializer(), body);
    }

    public final List<CdpTargetInfo> parseList(String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        Json json2 = json;
        json2.getSerializersModule();
        return (List) json2.decodeFromString(new ArrayListSerializer(CdpTargetInfo.INSTANCE.serializer()), body);
    }

    public final String webSocketPath(String webSocketUrl) {
        Intrinsics.checkNotNullParameter(webSocketUrl, "webSocketUrl");
        String strSubstringAfter = StringsKt.substringAfter(webSocketUrl, "://", webSocketUrl);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strSubstringAfter, IOUtils.DIR_SEPARATOR_UNIX, 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            return "/";
        }
        String strSubstring = strSubstringAfter.substring(iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final Object get(final CdpTransport cdpTransport, final String str, final String str2, final String str3, long j, Continuation<? super String> continuation) {
        return CdpTransportKt.withStreamDeadline$default(j, "GET " + str2, new Function0() { // from class: com.wangzan101.mika.core.cap.web.cdp.CdpDiscovery$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return cdpTransport.open(str);
            }
        }, false, new Function1() { // from class: com.wangzan101.mika.core.cap.web.cdp.CdpDiscovery$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CdpDiscovery.get$lambda$4(str2, str3, (CdpStream) obj);
            }
        }, continuation, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String get$lambda$4(String str, String str2, CdpStream s) throws IOException {
        byte[] bytes;
        Intrinsics.checkNotNullParameter(s, "s");
        CdpStream cdpStream = s;
        try {
            OutputStream output = s.getOutput();
            byte[] bytes2 = ("GET " + str + " HTTP/1.1\r\nHost: " + str2 + "\r\nConnection: close\r\n\r\n").getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            output.write(bytes2);
            s.getOutput().flush();
            InputStream input = s.getInput();
            BufferedInputStream bufferedInputStream = input instanceof BufferedInputStream ? (BufferedInputStream) input : new BufferedInputStream(input, 8192);
            String line = Http.INSTANCE.readLine(bufferedInputStream);
            if (line == null) {
                throw new IOException("no HTTP response for " + str);
            }
            String str3 = (String) CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) line, new char[]{' '}, false, 0, 6, (Object) null), 1);
            Integer intOrNull = str3 != null ? StringsKt.toIntOrNull(str3) : null;
            Map<String, String> headers = Http.INSTANCE.readHeaders(bufferedInputStream);
            String str4 = headers.get("transfer-encoding");
            if (str4 != null && StringsKt.contains((CharSequence) str4, (CharSequence) "chunked", true)) {
                bytes = Http.INSTANCE.readChunked(bufferedInputStream);
            } else if (headers.get("content-length") != null) {
                int i = Integer.parseInt(StringsKt.trim((CharSequence) MapsKt.getValue(headers, "content-length")).toString());
                bytes = Http.INSTANCE.readUpTo(bufferedInputStream, i);
                if (bytes.length < i) {
                    throw new IOException("HTTP body truncated");
                }
            } else {
                bytes = ByteStreamsKt.readBytes(bufferedInputStream);
            }
            if (intOrNull == null || intOrNull.intValue() != 200) {
                throw new IOException("GET " + str + ": " + line);
            }
            String str5 = new String(bytes, Charsets.UTF_8);
            CloseableKt.closeFinally(cdpStream, null);
            return str5;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cdpStream, th);
                throw th2;
            }
        }
    }
}
