package com.wangzan101.mika.cap.web;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.mlkit.common.MlKitException;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.cap.web.DownloadAddressPolicy;
import com.wangzan101.mika.core.cap.web.DownloadInfo;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.SandboxTree;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.URI;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.Call;
import okhttp3.Dns;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: WebDownloads.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0003\\]^B\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0010\u0012\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010#\u001a\u00020$2\u001e\u0010%\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0&\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b2\u0014\u0010'\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020$0\u000b¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010+J}\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\f2\b\u00100\u001a\u0004\u0018\u00010\f2\b\u00101\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\f26\b\u0002\u00103\u001a0\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u0001050&\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u000104¢\u0006\u0002\u00107J\\\u00108\u001a\u00020$2\u0006\u00109\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\f2\u0006\u0010:\u001a\u00020\f24\u00103\u001a0\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u0001050&\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u000104H\u0082@¢\u0006\u0002\u0010;J6\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\f2\b\u00100\u001a\u0004\u0018\u00010\f2\u0006\u0010>\u001a\u0002062\n\b\u0002\u00102\u001a\u0004\u0018\u00010\fJg\u0010?\u001a\u00020\f2\u0006\u0010=\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\f2\b\u00100\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\f22\u0010@\u001a.\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u0001050&\u0012\u0006\u0012\u0004\u0018\u00010\u000104¢\u0006\u0002\u0010AJ.\u0010B\u001a\u00020\f2\u0006\u0010=\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\f2\b\u00100\u001a\u0004\u0018\u00010\f2\b\u00102\u001a\u0004\u0018\u00010\fH\u0002J\u0018\u0010C\u001a\u00020$2\u0006\u00109\u001a\u00020\u001d2\u0006\u0010>\u001a\u000206H\u0002J$\u0010D\u001a\u00020\f2\u0006\u0010-\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\fJ\f\u0010E\u001a\b\u0012\u0004\u0012\u00020G0FJ\u0006\u0010H\u001a\u00020\u0013J\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010H\u001a\u00020\u0013J,\u0010J\u001a\u0004\u0018\u00010\f2\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\f2\b\u00101\u001a\u0004\u0018\u00010\f2\u0006\u00109\u001a\u00020\u001dH\u0002J \u0010K\u001a\u00020\f2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u00132\u0006\u0010O\u001a\u00020\u0010H\u0002J\u0010\u0010P\u001a\u00020\f2\u0006\u0010L\u001a\u00020QH\u0002J\u001a\u0010R\u001a\u00020\u001d2\u0006\u0010S\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010\fH\u0002J\u0018\u0010T\u001a\u00020U2\u0006\u00109\u001a\u00020\u001d2\u0006\u0010V\u001a\u00020\u0010H\u0002J\u0010\u0010W\u001a\u00020$2\u0006\u00109\u001a\u00020\u001dH\u0002J\"\u0010X\u001a\u00020\f2\u0006\u0010S\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010\f2\u0006\u0010Y\u001a\u00020\fH\u0002J\"\u0010Z\u001a\u00020\u001d2\u0006\u0010S\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010\f2\u0006\u0010Y\u001a\u00020\fH\u0002J\u0018\u0010[\u001a\u00020$2\u0006\u00109\u001a\u00020\u001d2\u0006\u0010Y\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebDownloads;", "", "workspaceDir", "Ljava/io/File;", "gate", "Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;", "tree", "Lcom/wangzan101/mika/core/workspace/SandboxTree;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "cookies", "Lkotlin/Function1;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "maxBytes", "", "maxBlobBytes", "maxFiles", "", "maxTotalBytes", "timeoutMs", "addressRefusal", "dns", "Lokhttp3/Dns;", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;Lcom/wangzan101/mika/core/workspace/SandboxTree;Lokhttp3/OkHttpClient;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/CoroutineScope;JJIJJLkotlin/jvm/functions/Function1;Lokhttp3/Dns;)V", "entries", "", "Lcom/wangzan101/mika/cap/web/WebDownloads$Entry;", "files", "totalBytes", "client", "naming", "Ljava/util/concurrent/atomic/AtomicInteger;", "withPageName", "", "pageName", "Lkotlin/coroutines/Continuation;", "then", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "awaitNamed", "capMs", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", RootControl.KEY_START, ImagesContract.URL, "ua", "contentDisposition", "mime", "referer", "suggested", "viaPage", "Lkotlin/Function2;", "Lkotlin/Pair;", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Ljava/lang/String;", "fallBack", "entry", HelperHandoff.KEY_REASON, "(Lcom/wangzan101/mika/cap/web/WebDownloads$Entry;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "sourceUrl", "bytes", "startFrom", "read", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Ljava/lang/String;", "localName", "write", "dataUrl", "list", "", "Lcom/wangzan101/mika/core/cap/web/DownloadInfo;", "count", "since", "fetch", "failureOf", "e", "Ljava/io/IOException;", "hops", "deadline", "networkError", "", "reserve", "name", "charge", "", "n", "done", "failed", "error", "failedEntry", "fail", "Entry", "BlobRefused", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebDownloads {
    public static final String BLOCKED_ADDRESS = "blocked_address";
    public static final String BLOCKED_REDIRECT = "blocked_redirect";
    private static final int BUFFER = 65536;
    private static final String DIR = "downloads";
    public static final String DONE = "done";
    public static final String DOWNLOAD_LIMIT = "download_limit";
    public static final String FAILED = "failed";
    private static final String FALLBACK = "download";
    private static final int MAX_ERROR_DETAIL = 120;
    private static final int MAX_EXT_BYTES = 20;
    private static final int MAX_NAME_BYTES = 200;
    public static final int MAX_NAME_CHARS = 80;
    private static final int MAX_REDIRECTS = 10;
    private static final int MAX_SAME_NAME = 999;
    private static final long NAMING_POLL_MS = 20;
    public static final String NETWORK_ERROR = "network_error";
    public static final String RUNNING = "running";
    private static final String SANDBOX_DIR = "/workspace/downloads";
    private static final String TAG = "MikaDownloads";
    public static final String TIMED_OUT = "timed_out";
    public static final String TLS_ERROR = "tls_error";
    public static final String TOO_LARGE = "too_large";
    public static final String UNSAFE_PATH = "unsafe_path";
    private final Function1<String, String> addressRefusal;
    private final OkHttpClient client;
    private final Function1<String, String> cookies;
    private final List<Entry> entries;
    private int files;
    private final WorkspaceFileGate gate;
    private final long maxBlobBytes;
    private final long maxBytes;
    private final int maxFiles;
    private final long maxTotalBytes;
    private final AtomicInteger naming;
    private final CoroutineScope scope;
    private final long timeoutMs;
    private long totalBytes;
    private final SandboxTree tree;
    private final File workspaceDir;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex FILENAME_STAR = new Regex("filename\\*\\s*=\\s*([^']*)'[^']*'([^;]+)", RegexOption.IGNORE_CASE);
    private static final Regex FILENAME_QUOTED = new Regex("filename\\s*=\\s*\"((?:[^\"\\\\]|\\\\.)*)\"", RegexOption.IGNORE_CASE);
    private static final Regex FILENAME_TOKEN = new Regex("filename\\s*=\\s*([^;\\s]+)", RegexOption.IGNORE_CASE);
    private static final Regex UNSAFE_CHARS = new Regex("[\\u0000-\\u001f\\u007f-\\u009f\\u061c\\u200b-\\u200f\\u202a-\\u202e\\u2066-\\u2069\\ufeff]");
    private static final Map<String, String> MIME_EXT = MapsKt.mapOf(TuplesKt.to("application/pdf", "pdf"), TuplesKt.to("text/csv", "csv"), TuplesKt.to("text/plain", "txt"), TuplesKt.to("application/json", "json"), TuplesKt.to("application/zip", ArchiveStreamFactory.ZIP), TuplesKt.to("image/png", "png"), TuplesKt.to("image/jpeg", "jpg"), TuplesKt.to("image/gif", "gif"), TuplesKt.to("image/webp", "webp"), TuplesKt.to("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "xlsx"), TuplesKt.to("application/vnd.openxmlformats-officedocument.wordprocessingml.document", "docx"), TuplesKt.to("application/vnd.ms-excel", "xls"), TuplesKt.to("application/msword", "doc"), TuplesKt.to("text/html", "html"));

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDownloads$fallBack$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDownloads", f = "WebDownloads.kt", i = {0, 0}, l = {153, 157}, m = "fallBack", n = {"entry", HelperHandoff.KEY_REASON}, s = {"L$0", "L$1"})
    static final class C10811 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C10811(Continuation<? super C10811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDownloads.this.fallBack(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebDownloads(File workspaceDir, WorkspaceFileGate gate, SandboxTree tree, OkHttpClient http, Function1<? super String, String> cookies, CoroutineScope scope, long j, long j2, int i, long j3, long j4, Function1<? super String, String> addressRefusal, Dns dns) {
        Intrinsics.checkNotNullParameter(workspaceDir, "workspaceDir");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(addressRefusal, "addressRefusal");
        Intrinsics.checkNotNullParameter(dns, "dns");
        this.workspaceDir = workspaceDir;
        this.gate = gate;
        this.tree = tree;
        this.cookies = cookies;
        this.scope = scope;
        this.maxBytes = j;
        this.maxBlobBytes = j2;
        this.maxFiles = i;
        this.maxTotalBytes = j3;
        this.timeoutMs = j4;
        this.addressRefusal = addressRefusal;
        this.entries = new ArrayList();
        this.client = http.newBuilder().followRedirects(false).followSslRedirects(false).dns(dns).addNetworkInterceptor(new Interceptor() { // from class: com.wangzan101.mika.cap.web.WebDownloads$special$$inlined$-addNetworkInterceptor$1
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                Request request = chain.request();
                String str = (String) this.this$0.cookies.invoke(request.url().getUrl());
                String str2 = str;
                if (str2 != null && str2.length() != 0) {
                    request = request.newBuilder().header("Cookie", str).build();
                }
                return chain.proceed(request);
            }
        }).build();
        this.naming = new AtomicInteger();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDownloads$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, String> {
        AnonymousClass1(Object obj) {
            super(1, obj, DownloadAddressPolicy.class, "refusal", "refusal(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((DownloadAddressPolicy) this.receiver).refusal(p0);
        }
    }

    public /* synthetic */ WebDownloads(File file, WorkspaceFileGate workspaceFileGate, SandboxTree sandboxTree, OkHttpClient okHttpClient, Function1 function1, CoroutineScope coroutineScope, long j, long j2, int i, long j3, long j4, Function1 function2, Dns dns, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, workspaceFileGate, sandboxTree, okHttpClient, function1, coroutineScope, (i2 & 64) != 0 ? 209715200L : j, (i2 & 128) != 0 ? 20971520L : j2, (i2 & 256) != 0 ? 50 : i, (i2 & 512) != 0 ? 1073741824L : j3, (i2 & 1024) != 0 ? 600000L : j4, (i2 & 2048) != 0 ? new AnonymousClass1(DownloadAddressPolicy.INSTANCE) : function2, (i2 & 4096) != 0 ? DownloadAddressPolicy.guardedDns$default(DownloadAddressPolicy.INSTANCE, null, 1, null) : dns);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\u0013R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\u000f¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebDownloads$Entry;", "", "file", "", "mime", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFile", "()Ljava/lang/String;", "getMime", "bytes", "", "getBytes", "()J", "setBytes", "(J)V", NotificationCompat.CATEGORY_STATUS, "getStatus", "setStatus", "(Ljava/lang/String;)V", "error", "getError", "setError", "gated", "Lcom/wangzan101/mika/core/workspace/GatedFile;", "getGated", "()Lcom/wangzan101/mika/core/workspace/GatedFile;", "setGated", "(Lcom/wangzan101/mika/core/workspace/GatedFile;)V", "counted", "", "getCounted", "()Z", "setCounted", "(Z)V", "charged", "getCharged", "setCharged", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Entry {
        private volatile long bytes;
        private long charged;
        private boolean counted;
        private volatile String error;
        private final String file;
        private GatedFile gated;
        private final String mime;
        private volatile String status;

        public Entry(String file, String str) {
            Intrinsics.checkNotNullParameter(file, "file");
            this.file = file;
            this.mime = str;
            this.status = "running";
        }

        public final String getFile() {
            return this.file;
        }

        public final String getMime() {
            return this.mime;
        }

        public final long getBytes() {
            return this.bytes;
        }

        public final void setBytes(long j) {
            this.bytes = j;
        }

        public final String getStatus() {
            return this.status;
        }

        public final void setStatus(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.status = str;
        }

        public final String getError() {
            return this.error;
        }

        public final void setError(String str) {
            this.error = str;
        }

        public final GatedFile getGated() {
            return this.gated;
        }

        public final void setGated(GatedFile gatedFile) {
            this.gated = gatedFile;
        }

        public final boolean getCounted() {
            return this.counted;
        }

        public final void setCounted(boolean z) {
            this.counted = z;
        }

        public final long getCharged() {
            return this.charged;
        }

        public final void setCharged(long j) {
            this.charged = j;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDownloads$withPageName$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDownloads$withPageName$1", f = "WebDownloads.kt", i = {}, l = {MlKitException.NOT_ENOUGH_SPACE, 102}, m = "invokeSuspend", n = {}, s = {})
    static final class C10851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super String>, Object> $pageName;
        final /* synthetic */ Function1<String, Unit> $then;
        int label;
        final /* synthetic */ WebDownloads this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C10851(Function1<? super Continuation<? super String>, ? extends Object> function1, WebDownloads webDownloads, Function1<? super String, Unit> function2, Continuation<? super C10851> continuation) {
            super(2, continuation);
            this.$pageName = function1;
            this.this$0 = webDownloads;
            this.$then = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10851(this.$pageName, this.this$0, this.$then, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10851) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        this.this$0.naming.decrementAndGet();
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    Function1<Continuation<? super String>, Object> function1 = this.$pageName;
                    this.label = 1;
                    obj = function1.invoke(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = (String) obj;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    str = null;
                }
                this.label = 2;
                if (this.this$0.tree.shared(new C01731(this.$then, str, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.this$0.naming.decrementAndGet();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                this.this$0.naming.decrementAndGet();
                throw th;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDownloads$withPageName$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WebDownloads.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDownloads$withPageName$1$1", f = "WebDownloads.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01731 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            final /* synthetic */ String $name;
            final /* synthetic */ Function1<String, Unit> $then;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C01731(Function1<? super String, Unit> function1, String str, Continuation<? super C01731> continuation) {
                super(1, continuation);
                this.$then = function1;
                this.$name = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C01731(this.$then, this.$name, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((C01731) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$then.invoke(this.$name);
                return Unit.INSTANCE;
            }
        }
    }

    public final void withPageName(Function1<? super Continuation<? super String>, ? extends Object> pageName, Function1<? super String, Unit> then) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(then, "then");
        this.naming.incrementAndGet();
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C10851(pageName, this, then, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDownloads$awaitNamed$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDownloads$awaitNamed$2", f = "WebDownloads.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebDownloads.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            while (WebDownloads.this.naming.get() > 0) {
                this.label = 1;
                if (DelayKt.delay(20L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final Object awaitNamed(long j, Continuation<? super Unit> continuation) {
        return TimeoutKt.withTimeoutOrNull(j, new AnonymousClass2(null), continuation);
    }

    public final String start(String url, String ua, String contentDisposition, String mime, String referer, String suggested, Function2<? super Long, ? super Continuation<? super Pair<byte[], String>>, ? extends Object> viaPage) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(ua, "ua");
        String strFileName = INSTANCE.fileName(contentDisposition, url, mime, suggested);
        if (WebUrlPolicy.INSTANCE.checkNavigable(url) != null || (!StringsKt.startsWith(url, "http://", true) && !StringsKt.startsWith(url, "https://", true))) {
            return failed(strFileName, mime, "not_a_web_address");
        }
        if (this.addressRefusal.invoke(url) != null) {
            return failed(strFileName, mime, BLOCKED_ADDRESS);
        }
        Entry entryReserve = reserve(strFileName, mime);
        if (Intrinsics.areEqual(entryReserve.getStatus(), "failed")) {
            return entryReserve.getFile();
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C10831(entryReserve, url, viaPage, ua, referer, null), 3, null);
        return entryReserve.getFile();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDownloads$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDownloads$start$1", f = "WebDownloads.kt", i = {}, l = {133, 141}, m = "invokeSuspend", n = {}, s = {})
    static final class C10831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Entry $entry;
        final /* synthetic */ String $referer;
        final /* synthetic */ String $ua;
        final /* synthetic */ String $url;
        final /* synthetic */ Function2<Long, Continuation<? super Pair<byte[], String>>, Object> $viaPage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C10831(Entry entry, String str, Function2<? super Long, ? super Continuation<? super Pair<byte[], String>>, ? extends Object> function2, String str2, String str3, Continuation<? super C10831> continuation) {
            super(2, continuation);
            this.$entry = entry;
            this.$url = str;
            this.$viaPage = function2;
            this.$ua = str2;
            this.$referer = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebDownloads.this.new C10831(this.$entry, this.$url, this.$viaPage, this.$ua, this.$referer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strNetworkError;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = WebDownloads.this.tree.shared(new WebDownloads$start$1$unreached$1(WebDownloads.this, this.$url, this.$ua, this.$referer, this.$entry, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                strNetworkError = (String) obj;
            } catch (CancellationException e) {
                WebDownloads.this.fail(this.$entry, RemoteStatus.CANCELLED);
                throw e;
            } catch (Exception e2) {
                Exception exc = e2;
                Log.w(WebDownloads.TAG, "download failed", exc);
                strNetworkError = WebDownloads.this.networkError(exc);
            }
            String str = strNetworkError;
            if (str != null) {
                this.label = 2;
                if (WebDownloads.this.fallBack(this.$entry, this.$url, str, this.$viaPage, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object fallBack(Entry entry, String str, String str2, Function2<? super Long, ? super Continuation<? super Pair<byte[], String>>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        C10811 c10811;
        Pair pair;
        SandboxTree sandboxTree;
        C10822 c10822;
        if (continuation instanceof C10811) {
            c10811 = (C10811) continuation;
            if ((c10811.label & Integer.MIN_VALUE) != 0) {
                c10811.label -= Integer.MIN_VALUE;
            } else {
                c10811 = new C10811(continuation);
            }
        } else {
            c10811 = new C10811(continuation);
        }
        Object objInvoke = c10811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10811.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                if (function2 == null || !StringsKt.startsWith$default(str2, TLS_ERROR, false, 2, (Object) null) || this.addressRefusal.invoke(str) != null) {
                    function2 = null;
                }
                if (function2 != null) {
                    Long lBoxLong = Boxing.boxLong(this.maxBlobBytes);
                    c10811.L$0 = entry;
                    c10811.L$1 = str2;
                    c10811.label = 1;
                    objInvoke = function2.invoke(lBoxLong, c10811);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    pair = null;
                }
                if (pair == null) {
                    fail(entry, str2);
                    return Unit.INSTANCE;
                }
                if (((byte[]) pair.getFirst()).length > this.maxBlobBytes) {
                    fail(entry, "too_large");
                    return Unit.INSTANCE;
                }
                sandboxTree = this.tree;
                c10822 = new C10822(entry, pair, null);
                c10811.L$0 = null;
                c10811.L$1 = null;
                c10811.label = 2;
                if (sandboxTree.shared(c10822, c10811) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i == 1) {
                str2 = (String) c10811.L$1;
                entry = (Entry) c10811.L$0;
                ResultKt.throwOnFailure(objInvoke);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
            }
            return Unit.INSTANCE;
            pair = (Pair) objInvoke;
        } catch (CancellationException e) {
            fail(entry, RemoteStatus.CANCELLED);
            throw e;
        } catch (Exception unused) {
        }
        if (pair == null) {
            fail(entry, str2);
            return Unit.INSTANCE;
        }
        if (((byte[]) pair.getFirst()).length > this.maxBlobBytes) {
            fail(entry, "too_large");
            return Unit.INSTANCE;
        }
        sandboxTree = this.tree;
        c10822 = new C10822(entry, pair, null);
        c10811.L$0 = null;
        c10811.L$1 = null;
        c10811.label = 2;
        if (sandboxTree.shared(c10822, c10811) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDownloads$fallBack$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDownloads$fallBack$2", f = "WebDownloads.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C10822 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Entry $entry;
        final /* synthetic */ Pair<byte[], String> $got;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10822(Entry entry, Pair<byte[], String> pair, Continuation<? super C10822> continuation) {
            super(1, continuation);
            this.$entry = entry;
            this.$got = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WebDownloads.this.new C10822(this.$entry, this.$got, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C10822) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WebDownloads.this.write(this.$entry, this.$got.getFirst());
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ String save$default(WebDownloads webDownloads, String str, String str2, String str3, byte[] bArr, String str4, int i, Object obj) {
        if ((i & 16) != 0) {
            str4 = null;
        }
        return webDownloads.save(str, str2, str3, bArr, str4);
    }

    public final String save(String sourceUrl, String contentDisposition, String mime, byte[] bytes, String suggested) {
        Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        String strLocalName = localName(sourceUrl, contentDisposition, mime, suggested);
        if (bytes.length > this.maxBlobBytes) {
            return failed(strLocalName, mime, "too_large");
        }
        Entry entryReserve = reserve(strLocalName, mime);
        if (Intrinsics.areEqual(entryReserve.getStatus(), "failed")) {
            return entryReserve.getFile();
        }
        write(entryReserve, bytes);
        return entryReserve.getFile();
    }

    public static /* synthetic */ String startFrom$default(WebDownloads webDownloads, String str, String str2, String str3, String str4, Function2 function2, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = null;
        }
        return webDownloads.startFrom(str, str2, str3, str4, function2);
    }

    public final String startFrom(String sourceUrl, String contentDisposition, String mime, String suggested, Function2<? super Long, ? super Continuation<? super Pair<byte[], String>>, ? extends Object> read) {
        Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
        Intrinsics.checkNotNullParameter(read, "read");
        Entry entryReserve = reserve(localName(sourceUrl, contentDisposition, mime, suggested), mime);
        if (Intrinsics.areEqual(entryReserve.getStatus(), "failed")) {
            return entryReserve.getFile();
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C10841(read, this, entryReserve, null), 3, null);
        return entryReserve.getFile();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDownloads$startFrom$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDownloads$startFrom$1", f = "WebDownloads.kt", i = {}, l = {183, 185}, m = "invokeSuspend", n = {}, s = {})
    static final class C10841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Entry $entry;
        final /* synthetic */ Function2<Long, Continuation<? super Pair<byte[], String>>, Object> $read;
        int label;
        final /* synthetic */ WebDownloads this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C10841(Function2<? super Long, ? super Continuation<? super Pair<byte[], String>>, ? extends Object> function2, WebDownloads webDownloads, Entry entry, Continuation<? super C10841> continuation) {
            super(2, continuation);
            this.$read = function2;
            this.this$0 = webDownloads;
            this.$entry = entry;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10841(this.$read, this.this$0, this.$entry, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10841) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2<Long, Continuation<? super Pair<byte[], String>>, Object> function2 = this.$read;
                    Long lBoxLong = Boxing.boxLong(this.this$0.maxBlobBytes);
                    this.label = 1;
                    obj = function2.invoke(lBoxLong, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                Pair pair = (Pair) obj;
                if (pair == null) {
                    this.this$0.fail(this.$entry, BlobChunks.UNREADABLE);
                    return Unit.INSTANCE;
                }
                if (((byte[]) pair.getFirst()).length > this.this$0.maxBlobBytes) {
                    this.this$0.fail(this.$entry, "too_large");
                    return Unit.INSTANCE;
                }
                this.label = 2;
                if (this.this$0.tree.shared(new C01721(this.this$0, this.$entry, pair, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            } catch (BlobRefused e) {
                this.this$0.fail(this.$entry, e.getReason());
            } catch (CancellationException e2) {
                this.this$0.fail(this.$entry, RemoteStatus.CANCELLED);
                throw e2;
            } catch (Exception e3) {
                Log.w(WebDownloads.TAG, "blob download failed", e3);
                this.this$0.fail(this.$entry, BlobChunks.UNREADABLE);
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDownloads$startFrom$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WebDownloads.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDownloads$startFrom$1$1", f = "WebDownloads.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01721 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            final /* synthetic */ Entry $entry;
            final /* synthetic */ Pair<byte[], String> $got;
            int label;
            final /* synthetic */ WebDownloads this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01721(WebDownloads webDownloads, Entry entry, Pair<byte[], String> pair, Continuation<? super C01721> continuation) {
                super(1, continuation);
                this.this$0 = webDownloads;
                this.$entry = entry;
                this.$got = pair;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C01721(this.this$0, this.$entry, this.$got, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((C01721) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.write(this.$entry, this.$got.getFirst());
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebDownloads$BlobRefused;", "Ljava/lang/Exception;", "Lkotlin/Exception;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BlobRefused extends Exception {
        public static final int $stable = 8;
        private final String reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BlobRefused(String reason) {
            super(reason);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final String getReason() {
            return this.reason;
        }
    }

    private final String localName(String sourceUrl, String contentDisposition, String mime, String suggested) {
        Companion companion = INSTANCE;
        if (StringsKt.startsWith(sourceUrl, "blob:", true) || StringsKt.startsWith(sourceUrl, "data:", true)) {
            sourceUrl = null;
        }
        if (sourceUrl == null) {
            sourceUrl = "";
        }
        return companion.fileName(contentDisposition, sourceUrl, mime, suggested);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void write(Entry entry, byte[] bytes) {
        try {
            if (!charge(entry, bytes.length)) {
                fail(entry, DOWNLOAD_LIMIT);
                return;
            }
            GatedFile gated = entry.getGated();
            Intrinsics.checkNotNull(gated);
            gated.write(bytes);
            entry.setBytes(bytes.length);
            done(entry);
        } catch (IOException unused) {
            fail(entry, "write_failed");
        }
    }

    public static /* synthetic */ String dataUrl$default(WebDownloads webDownloads, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return webDownloads.dataUrl(str, str2, str3);
    }

    public final String dataUrl(String url, String contentDisposition, String suggested) {
        String strSubstring;
        long j;
        String strSubstring2;
        Object objM9749constructorimpl;
        byte[] bArrDecodeDataPayload;
        Intrinsics.checkNotNullParameter(url, "url");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) url, AbstractJsonLexerKt.COMMA, 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            strSubstring = "";
        } else {
            strSubstring = url.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        String strSubstringBefore$default = StringsKt.substringBefore$default(StringsKt.removePrefix(strSubstring, (CharSequence) "data:"), ';', (String) null, 2, (Object) null);
        if (StringsKt.isBlank(strSubstringBefore$default)) {
            strSubstringBefore$default = null;
        }
        String str = strSubstringBefore$default;
        boolean zEndsWith = StringsKt.endsWith(strSubstring, ";base64", true);
        long length = iIndexOf$default < 0 ? 0L : (url.length() - iIndexOf$default) - 1;
        if (zEndsWith) {
            j = ((this.maxBlobBytes * ((long) 4)) / ((long) 3)) + ((long) 8);
        } else {
            j = ((long) 3) * this.maxBlobBytes;
        }
        if (length > j) {
            return failed(INSTANCE.fileName(contentDisposition, "", str, suggested), str, "too_large");
        }
        if (iIndexOf$default < 0) {
            strSubstring2 = "";
        } else {
            strSubstring2 = url.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WebDownloads webDownloads = this;
            if (zEndsWith) {
                bArrDecodeDataPayload = Base64.getDecoder().decode(strSubstring2);
            } else {
                bArrDecodeDataPayload = INSTANCE.decodeDataPayload(strSubstring2);
            }
            objM9749constructorimpl = Result.m9749constructorimpl(bArrDecodeDataPayload);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        byte[] bArr = (byte[]) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        return bArr == null ? failed(INSTANCE.fileName(contentDisposition, "", str, suggested), str, "bad_data_url") : save(url, contentDisposition, str, bArr, suggested);
    }

    public final List<DownloadInfo> list() {
        ArrayList arrayList;
        synchronized (this.entries) {
            List<Entry> list = this.entries;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Entry entry : list) {
                arrayList2.add(new DownloadInfo(entry.getFile(), entry.getBytes(), entry.getMime(), entry.getStatus(), entry.getError()));
            }
            arrayList = arrayList2;
        }
        return arrayList;
    }

    public final int count() {
        int size;
        synchronized (this.entries) {
            size = this.entries.size();
        }
        return size;
    }

    public final List<DownloadInfo> since(int count) {
        return CollectionsKt.drop(list(), count);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String fetch(String url, String ua, String referer, Entry entry) {
        byte[] bArrCopyOf;
        HttpUrl httpUrlResolve;
        long j = 1000000;
        long jNanoTime = System.nanoTime() + (this.timeoutMs * j);
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(url);
        if (httpUrl == null) {
            fail(entry, "not_a_web_address");
            Unit unit = Unit.INSTANCE;
            return null;
        }
        int i = 0;
        while (true) {
            long jNanoTime2 = (jNanoTime - System.nanoTime()) / j;
            if (jNanoTime2 <= 0) {
                fail(entry, TIMED_OUT);
                Unit unit2 = Unit.INSTANCE;
                return null;
            }
            Request.Builder builderHeader = new Request.Builder().url(httpUrl).header("User-Agent", ua);
            if (referer != null) {
                builderHeader.header("Referer", referer);
            }
            Call callNewCall = this.client.newCall(builderHeader.build());
            callNewCall.timeout().timeout(jNanoTime2, TimeUnit.MILLISECONDS);
            try {
                Response responseExecute = callNewCall.execute();
                try {
                    if (responseExecute.isRedirect()) {
                        String strHeader$default = Response.header$default(responseExecute, "Location", null, 2, null);
                        if (strHeader$default != null && (httpUrlResolve = responseExecute.request().url().resolve(strHeader$default)) != null) {
                            i++;
                            if (i > 10) {
                                fail(entry, "too_many_redirects");
                                Unit unit3 = Unit.INSTANCE;
                                responseExecute.close();
                                return null;
                            }
                            if (this.addressRefusal.invoke(httpUrlResolve.getUrl()) != null) {
                                fail(entry, BLOCKED_REDIRECT);
                                Unit unit4 = Unit.INSTANCE;
                                responseExecute.close();
                                return null;
                            }
                            responseExecute.close();
                            httpUrl = httpUrlResolve;
                        }
                        fail(entry, "http_" + responseExecute.code());
                        Unit unit5 = Unit.INSTANCE;
                        responseExecute.close();
                        return null;
                    }
                    if (!responseExecute.isSuccessful()) {
                        fail(entry, "http_" + responseExecute.code());
                        Unit unit6 = Unit.INSTANCE;
                        responseExecute.close();
                        return null;
                    }
                    ResponseBody responseBodyBody = responseExecute.body();
                    if (responseBodyBody == null) {
                        fail(entry, "empty_response");
                        Unit unit7 = Unit.INSTANCE;
                        responseExecute.close();
                        return null;
                    }
                    if (responseBodyBody.getContentLength() > this.maxBytes) {
                        fail(entry, "too_large");
                        Unit unit8 = Unit.INSTANCE;
                        responseExecute.close();
                        return null;
                    }
                    GatedFile gated = entry.getGated();
                    if (gated == null) {
                        responseExecute.close();
                        return null;
                    }
                    InputStream inputStreamByteStream = responseBodyBody.byteStream();
                    byte[] bArr = new byte[65536];
                    long j2 = 0;
                    while (true) {
                        try {
                            int i2 = inputStreamByteStream.read(bArr);
                            if (i2 < 0) {
                                done(entry);
                                Unit unit9 = Unit.INSTANCE;
                                break;
                            }
                            long j3 = i2;
                            int i3 = i;
                            long j4 = j2 + j3;
                            GatedFile gatedFile = gated;
                            if (j4 > this.maxBytes) {
                                fail(entry, "too_large");
                                Unit unit10 = Unit.INSTANCE;
                                break;
                            }
                            if (!charge(entry, j3)) {
                                fail(entry, DOWNLOAD_LIMIT);
                                Unit unit11 = Unit.INSTANCE;
                                break;
                            }
                            if (i2 == 65536) {
                                bArrCopyOf = bArr;
                            } else {
                                bArrCopyOf = Arrays.copyOf(bArr, i2);
                                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                            }
                            gatedFile.write(bArrCopyOf);
                            entry.setBytes(j4);
                            if (System.nanoTime() > jNanoTime) {
                                fail(entry, TIMED_OUT);
                                Unit unit12 = Unit.INSTANCE;
                                break;
                            }
                            j2 = j4;
                            gated = gatedFile;
                            i = i3;
                        } catch (IOException e) {
                            fail(entry, failureOf(e, i, jNanoTime));
                            Unit unit13 = Unit.INSTANCE;
                        }
                    }
                    responseExecute.close();
                    return null;
                } catch (Throwable th) {
                    responseExecute.close();
                    throw th;
                }
            } catch (IOException e2) {
                String strFailureOf = failureOf(e2, i, jNanoTime);
                if (StringsKt.startsWith$default(strFailureOf, TLS_ERROR, false, 2, (Object) null) && i == 0) {
                    return strFailureOf;
                }
                fail(entry, strFailureOf);
                Unit unit14 = Unit.INSTANCE;
                return null;
            }
        }
    }

    private final String failureOf(IOException e, int hops, long deadline) {
        Iterator it = SequencesKt.generateSequence(e, (Function1<? super IOException, ? extends IOException>) new Function1() { // from class: com.wangzan101.mika.cap.web.WebDownloads$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebDownloads.failureOf$lambda$26((Throwable) obj);
            }
        }).iterator();
        while (it.hasNext()) {
            if (((Throwable) it.next()) instanceof DownloadAddressPolicy.BlockedAddress) {
                return hops == 0 ? BLOCKED_ADDRESS : BLOCKED_REDIRECT;
            }
        }
        if (System.nanoTime() >= deadline || (e instanceof InterruptedIOException)) {
            return TIMED_OUT;
        }
        return networkError(e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable failureOf$lambda$26(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String networkError(Throwable e) {
        String str;
        Sequence<String> sequenceLineSequence;
        String str2;
        String strTake;
        List list = SequencesKt.toList(SequencesKt.generateSequence(e, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.wangzan101.mika.cap.web.WebDownloads$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebDownloads.networkError$lambda$28((Throwable) obj);
            }
        }));
        Throwable th = (Throwable) CollectionsKt.last(list);
        String message = th.getMessage();
        String str3 = (message == null || (sequenceLineSequence = StringsKt.lineSequence(message)) == null || (str2 = (String) SequencesKt.firstOrNull(sequenceLineSequence)) == null || (strTake = StringsKt.take(str2, 120)) == null) ? null : ": " + strTake;
        if (str3 == null) {
            str3 = "";
        }
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            str = NETWORK_ERROR;
        } else {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((Throwable) it.next()) instanceof SSLException) {
                    str = TLS_ERROR;
                }
            }
            str = NETWORK_ERROR;
        }
        return str + " (" + th.getClass().getSimpleName() + str3 + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable networkError$lambda$28(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCause();
    }

    private final Entry reserve(String name, String mime) {
        synchronized (this.entries) {
            if (this.files >= this.maxFiles) {
                return failedEntry(name, mime, DOWNLOAD_LIMIT);
            }
            Pair<String, GatedFile> pairCreateNumbered = null;
            try {
                this.workspaceDir.mkdirs();
                pairCreateNumbered = this.gate.createNumbered(this.workspaceDir, DIR, name, 999);
            } catch (SandboxError | IOException unused) {
            }
            if (pairCreateNumbered == null) {
                return failedEntry(name, mime, "unsafe_path");
            }
            this.files++;
            Entry entry = new Entry("/workspace/downloads/" + ((Object) pairCreateNumbered.getFirst()), mime);
            entry.setGated(pairCreateNumbered.getSecond());
            entry.setCounted(true);
            this.entries.add(entry);
            return entry;
        }
    }

    private final boolean charge(Entry entry, long n) {
        synchronized (this.entries) {
            long j = this.totalBytes;
            if (j + n > this.maxTotalBytes) {
                return false;
            }
            this.totalBytes = j + n;
            entry.setCharged(entry.getCharged() + n);
            return true;
        }
    }

    private final void done(Entry entry) {
        synchronized (entry) {
            if (Intrinsics.areEqual(entry.getStatus(), "running")) {
                entry.setStatus("done");
                GatedFile gated = entry.getGated();
                if (gated != null) {
                    gated.close();
                }
                entry.setGated(null);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final String failed(String name, String mime, String error) {
        return failedEntry(name, mime, error).getFile();
    }

    private final Entry failedEntry(String name, String mime, String error) {
        Entry entry = new Entry("/workspace/downloads/" + name, mime);
        entry.setStatus("failed");
        entry.setError(error);
        synchronized (this.entries) {
            this.entries.add(entry);
            Unit unit = Unit.INSTANCE;
        }
        return entry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fail(Entry entry, String error) {
        synchronized (entry) {
            if (Intrinsics.areEqual(entry.getStatus(), "running")) {
                entry.setStatus("failed");
                entry.setError(error);
                GatedFile gated = entry.getGated();
                if (gated != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        WebDownloads webDownloads = this;
                        gated.delete();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    gated.close();
                }
                entry.setGated(null);
                Unit unit = Unit.INSTANCE;
                synchronized (this.entries) {
                    if (entry.getCounted()) {
                        entry.setCounted(false);
                        this.files--;
                        this.totalBytes -= entry.getCharged();
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0005H\u0002J.\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u00052\u0006\u0010*\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0005J\u0010\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u0005H\u0002J\u0010\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050$X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebDownloads$Companion;", "", "<init>", "()V", DebugCoroutineInfoImplKt.RUNNING, "", "DONE", "FAILED", "TOO_LARGE", "UNSAFE_PATH", "BLOCKED_ADDRESS", "BLOCKED_REDIRECT", "DOWNLOAD_LIMIT", "TIMED_OUT", "NETWORK_ERROR", "TLS_ERROR", "MAX_ERROR_DETAIL", "", "MAX_REDIRECTS", "MAX_NAME_CHARS", "TAG", "DIR", "SANDBOX_DIR", "BUFFER", "MAX_SAME_NAME", "MAX_NAME_BYTES", "MAX_EXT_BYTES", "FALLBACK", "NAMING_POLL_MS", "", "FILENAME_STAR", "Lkotlin/text/Regex;", "FILENAME_QUOTED", "FILENAME_TOKEN", "UNSAFE_CHARS", "MIME_EXT", "", "decodeDataPayload", "", "payload", "fileName", "contentDisposition", ImagesContract.URL, "mime", "suggested", "clean", "raw", "fitBytes", "name", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static final int decodeDataPayload$hex(char c) {
            if ('0' <= c && c < ':') {
                return c - '0';
            }
            if ('a' <= c && c < 'g') {
                return c - 'W';
            }
            if ('A' > c || c >= 'G') {
                return -1;
            }
            return c - '7';
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final byte[] decodeDataPayload(String payload) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(payload.length());
            int i = 0;
            while (i < payload.length()) {
                if (payload.charAt(i) != '%') {
                    int iIndexOf$default = StringsKt.indexOf$default((CharSequence) payload, '%', i, false, 4, (Object) null);
                    if (iIndexOf$default < 0) {
                        iIndexOf$default = payload.length();
                    }
                    String strSubstring = payload.substring(i, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    byte[] bytes = strSubstring.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    byteArrayOutputStream.write(bytes);
                    i = iIndexOf$default;
                } else {
                    int i2 = i + 2;
                    if (i2 >= payload.length()) {
                        throw new IllegalArgumentException("incomplete percent escape".toString());
                    }
                    int iDecodeDataPayload$hex = decodeDataPayload$hex(payload.charAt(i + 1));
                    int iDecodeDataPayload$hex2 = decodeDataPayload$hex(payload.charAt(i2));
                    if (iDecodeDataPayload$hex < 0 || iDecodeDataPayload$hex2 < 0) {
                        throw new IllegalArgumentException("invalid percent escape".toString());
                    }
                    byteArrayOutputStream.write(iDecodeDataPayload$hex2 | (iDecodeDataPayload$hex << 4));
                    i += 3;
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return byteArray;
        }

        public static /* synthetic */ String fileName$default(Companion companion, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 8) != 0) {
                str4 = null;
            }
            return companion.fileName(str, str2, str3, str4);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0077  */
        /* JADX WARN: Code duplicated, block: B:26:0x009f  */
        /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
        public final String fileName(String contentDisposition, String url, String mime, String suggested) {
            String str;
            Object objM9749constructorimpl;
            String str2;
            String strSubstringBefore$default;
            String string;
            String strSubstringAfterLast$default;
            Object objM9749constructorimpl2;
            MatchResult matchResultFind$default;
            MatchResult matchResultFind$default2;
            String strReplace;
            List<String> groupValues;
            List<String> groupValues2;
            String str3;
            Object objM9749constructorimpl3;
            Intrinsics.checkNotNullParameter(url, "url");
            String lowerCase = null;
            if (contentDisposition != null) {
                String str4 = contentDisposition;
                MatchResult matchResultFind$default3 = Regex.find$default(WebDownloads.FILENAME_STAR, str4, 0, 2, null);
                if (matchResultFind$default3 == null) {
                    matchResultFind$default = Regex.find$default(WebDownloads.FILENAME_QUOTED, str4, 0, 2, null);
                    if (matchResultFind$default != null) {
                        matchResultFind$default2 = Regex.find$default(WebDownloads.FILENAME_TOKEN, str4, 0, 2, null);
                        if (matchResultFind$default2 != null) {
                            strReplace = null;
                        } else {
                            strReplace = null;
                        }
                    } else {
                        matchResultFind$default2 = Regex.find$default(WebDownloads.FILENAME_TOKEN, str4, 0, 2, null);
                        if (matchResultFind$default2 != null) {
                            strReplace = null;
                        } else {
                            strReplace = null;
                        }
                    }
                } else {
                    String str5 = matchResultFind$default3.getGroupValues().get(1);
                    if (StringsKt.isBlank(str5)) {
                        str5 = "UTF-8";
                    }
                    String str6 = str5;
                    Companion companion = WebDownloads.INSTANCE;
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl3 = Result.m9749constructorimpl(URLDecoder.decode(StringsKt.replace$default(StringsKt.trim((CharSequence) matchResultFind$default3.getGroupValues().get(2)).toString(), "+", "%2B", false, 4, (Object) null), str6));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
                        objM9749constructorimpl3 = null;
                    }
                    strReplace = (String) objM9749constructorimpl3;
                    if (strReplace == null) {
                        matchResultFind$default = Regex.find$default(WebDownloads.FILENAME_QUOTED, str4, 0, 2, null);
                        if (matchResultFind$default != null || (groupValues2 = matchResultFind$default.getGroupValues()) == null || (str3 = groupValues2.get(1)) == null) {
                            matchResultFind$default2 = Regex.find$default(WebDownloads.FILENAME_TOKEN, str4, 0, 2, null);
                            if (matchResultFind$default2 != null || (groupValues = matchResultFind$default2.getGroupValues()) == null) {
                                strReplace = null;
                            } else {
                                strReplace = groupValues.get(1);
                            }
                        } else {
                            strReplace = new Regex("\\\\(.)").replace(str3, "$1");
                        }
                    }
                }
                str = strReplace;
            } else {
                str = null;
            }
            try {
                Result.Companion companion4 = Result.INSTANCE;
                Companion companion5 = this;
                objM9749constructorimpl = Result.m9749constructorimpl(new URI(url).getRawPath());
            } catch (Throwable th2) {
                Result.Companion companion6 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            String str7 = (String) objM9749constructorimpl;
            if (str7 == null || (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(str7, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null)) == null) {
                str2 = null;
            } else {
                Companion companion7 = WebDownloads.INSTANCE;
                try {
                    Result.Companion companion8 = Result.INSTANCE;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(URLDecoder.decode(StringsKt.replace$default(strSubstringAfterLast$default, "+", "%2B", false, 4, (Object) null), "UTF-8"));
                } catch (Throwable th3) {
                    Result.Companion companion9 = Result.INSTANCE;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                    objM9749constructorimpl2 = null;
                }
                str2 = (String) objM9749constructorimpl2;
            }
            if (str == null) {
                str = "";
            }
            String strClean = clean(str);
            if (strClean.length() == 0) {
                strClean = WebDownloads.INSTANCE.clean(suggested == null ? "" : suggested);
            }
            String strClean2 = strClean;
            if (strClean2.length() == 0) {
                Companion companion10 = WebDownloads.INSTANCE;
                if (str2 == null) {
                    str2 = "";
                }
                strClean2 = companion10.clean(str2);
            }
            String str8 = strClean2;
            if (str8.length() == 0) {
                str8 = WebDownloads.FALLBACK;
            }
            if (!StringsKt.contains$default((CharSequence) str8, '.', false, 2, (Object) null)) {
                Map map = WebDownloads.MIME_EXT;
                if (mime != null && (strSubstringBefore$default = StringsKt.substringBefore$default(mime, ';', (String) null, 2, (Object) null)) != null && (string = StringsKt.trim((CharSequence) strSubstringBefore$default).toString()) != null) {
                    lowerCase = string.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                String str9 = (String) map.get(lowerCase);
                if (str9 != null) {
                    str8 = ((Object) str8) + "." + str9;
                }
            }
            return fitBytes(str8);
        }

        private final String clean(String raw) {
            String str = null;
            String string = StringsKt.trim((CharSequence) StringsKt.trimStart(StringsKt.trim((CharSequence) WebDownloads.UNSAFE_CHARS.replace(StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default(raw, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), '\\', (String) null, 2, (Object) null), "")).toString(), '.')).toString();
            if (!Intrinsics.areEqual(string, ".") && !Intrinsics.areEqual(string, "..")) {
                str = string;
            }
            return str == null ? "" : str;
        }

        private static final int fitBytes$chars(String str) {
            return str.codePointCount(0, str.length());
        }

        /* JADX WARN: Code duplicated, block: B:12:0x003a  */
        private final String fitBytes(String name) {
            byte[] bytes = name.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (bytes.length <= 200 && fitBytes$chars(name) <= 80) {
                return name;
            }
            String strSubstringAfterLast = StringsKt.substringAfterLast(name, '.', "");
            if (strSubstringAfterLast.length() > 0) {
                byte[] bytes2 = strSubstringAfterLast.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                if (bytes2.length > 20) {
                    strSubstringAfterLast = null;
                }
            } else {
                strSubstringAfterLast = null;
            }
            String str = strSubstringAfterLast != null ? "." + strSubstringAfterLast : null;
            String str2 = str != null ? str : "";
            String strRemoveSuffix = StringsKt.removeSuffix(name, (CharSequence) str2);
            while (true) {
                byte[] bytes3 = (strRemoveSuffix + str2).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                if ((bytes3.length <= 200 && fitBytes$chars(strRemoveSuffix + str2) <= 80) || strRemoveSuffix.length() <= 0) {
                    break;
                }
                strRemoveSuffix = strRemoveSuffix.substring(0, strRemoveSuffix.offsetByCodePoints(strRemoveSuffix.length(), -1));
                Intrinsics.checkNotNullExpressionValue(strRemoveSuffix, "substring(...)");
            }
            String str3 = strRemoveSuffix + str2;
            if (str3.length() == 0) {
                str3 = WebDownloads.FALLBACK;
            }
            return str3;
        }
    }
}
