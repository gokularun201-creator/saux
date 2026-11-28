package com.wangzan101.mika.cap.web.cdp;

import android.content.Context;
import android.icu.util.ULocale;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.ProxyConfig;
import androidx.webkit.ScriptHandler;
import androidx.webkit.UserAgentMetadata;
import androidx.webkit.WebSettingsCompat;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.web.WebHost;
import com.wangzan101.mika.cap.web.WebOwner;
import com.wangzan101.mika.cap.web.WebTab;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.core.cap.web.cdp.CdpBrowserVersion;
import com.wangzan101.mika.core.cap.web.cdp.CdpCommandsKt;
import com.wangzan101.mika.core.cap.web.cdp.CdpDiscovery;
import com.wangzan101.mika.core.cap.web.cdp.CdpSession;
import com.wangzan101.mika.core.cap.web.cdp.CdpTargetInfo;
import com.wangzan101.mika.core.cap.web.cdp.CdpTransport;
import com.wangzan101.mika.core.device.shell.DevtoolsSocket;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.ui.TaskReportViewModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: WebDevtools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u0089\u00012\u00020\u0001:\b\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001B\u001f\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020\u0019J\"\u0010 \u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020\u00192\b\b\u0002\u0010!\u001a\u00020\"H\u0086@¢\u0006\u0002\u0010#J\u000e\u0010$\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0019J\u0010\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020\u0019J\u0016\u0010&\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)J\u001e\u0010*\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010,J>\u0010-\u001a\u0004\u0018\u0001H.\"\u0004\b\u0000\u0010.2\u0006\u0010!\u001a\u00020\"2\u001e\u0010/\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H.00\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003H\u0082@¢\u0006\u0002\u00101J\u0018\u00102\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u00192\b\u0010+\u001a\u0004\u0018\u00010\u0004J&\u00103\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u00192\u0016\u00104\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0003J\u000e\u00105\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u0019J\u0010\u00106\u001a\u00020\u00152\b\u00107\u001a\u0004\u0018\u00010\u0004J\u001f\u00108\u001a\u0004\u0018\u00010\u00152\u0006\u00109\u001a\u00020:2\u0006\u0010+\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010;J\u000e\u0010<\u001a\u00020\u00152\u0006\u0010=\u001a\u00020>J\u0018\u0010?\u001a\u00020'2\u0006\u00109\u001a\u00020:2\u0006\u0010@\u001a\u00020\u0015H\u0002J\u0010\u0010A\u001a\u00020'2\u0006\u00109\u001a\u00020:H\u0002J\u0010\u0010B\u001a\u00020'2\u0006\u00109\u001a\u00020:H\u0002J\u000e\u0010C\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u0019J\u0016\u0010D\u001a\u00020'2\u0006\u00107\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0015J\u0006\u0010E\u001a\u00020'J\u0006\u0010F\u001a\u00020'J\u0018\u0010`\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010a\u001a\u00020bH\u0002J\n\u0010c\u001a\u0004\u0018\u00010\u0004H\u0002J\u0018\u0010d\u001a\u00020'2\u0006\u0010a\u001a\u00020b2\u0006\u0010@\u001a\u00020\u0015H\u0002J\u0012\u0010e\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020\u0019H\u0002J\u0010\u0010f\u001a\u00020\u00152\u0006\u00109\u001a\u00020:H\u0002J\u0018\u0010g\u001a\u0004\u0018\u00010\u001a2\u0006\u00109\u001a\u00020:H\u0082@¢\u0006\u0002\u0010hJ\u001e\u0010i\u001a\u00020'2\u0006\u00109\u001a\u00020:2\u0006\u0010j\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010kJ&\u0010l\u001a\u00020m2\u0006\u00109\u001a\u00020:2\u0006\u0010j\u001a\u00020\u001a2\u0006\u0010n\u001a\u00020oH\u0082@¢\u0006\u0002\u0010pJ\u0018\u0010q\u001a\u0004\u0018\u00010m2\u0006\u0010j\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010rJ\u0018\u0010s\u001a\u00020'2\u0006\u00109\u001a\u00020:2\u0006\u0010j\u001a\u00020\u001aH\u0002J \u0010t\u001a\u0004\u0018\u00010\u001a2\u0006\u0010u\u001a\u00020N2\u0006\u0010%\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010vJ \u0010w\u001a\u0004\u0018\u00010\u001a2\u0006\u0010u\u001a\u00020N2\u0006\u00109\u001a\u00020:H\u0082@¢\u0006\u0002\u0010xJ \u0010y\u001a\u0004\u0018\u00010\u001a2\u0006\u0010u\u001a\u00020N2\u0006\u0010z\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010vJ\u001e\u0010{\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010|\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010,J\u0010\u0010M\u001a\u0004\u0018\u00010NH\u0082@¢\u0006\u0002\u0010}J\u001c\u0010~\u001a\u0004\u0018\u00010N2\b\u0010u\u001a\u0004\u0018\u00010N2\u0006\u0010\u007f\u001a\u00020\tH\u0002J\u0018\u0010\u0080\u0001\u001a\u00020'2\u0006\u0010u\u001a\u00020NH\u0082@¢\u0006\u0003\u0010\u0081\u0001J\u001a\u0010\u0082\u0001\u001a\u00020\u00152\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0082@¢\u0006\u0003\u0010\u0085\u0001R\u001e\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R(\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0007R\u000e\u0010G\u001a\u00020HX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020:0JX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020LX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010RX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010U\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010V\u001a\u0004\u0018\u00010WX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010WX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Z\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010[\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010]\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006\u008a\u0001"}, d2 = {"Lcom/wangzan101/mika/cap/web/cdp/WebDevtools;", "", "relay", "Lkotlin/Function1;", "", "Landroid/os/ParcelFileDescriptor;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "forceRoute", "Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Route;", "getForceRoute", "()Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Route;", "setForceRoute", "(Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Route;)V", "_route", "Lkotlinx/coroutines/flow/MutableStateFlow;", "route", "Lkotlinx/coroutines/flow/StateFlow;", "getRoute", "()Lkotlinx/coroutines/flow/StateFlow;", "_available", "", "available", "getAvailable", "provider", "Lcom/wangzan101/mika/cap/web/WebTab;", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "getProvider", "()Lkotlin/jvm/functions/Function1;", "setProvider", "session", "tab", "awaitSession", "timeoutMs", "", "(Lcom/wangzan101/mika/cap/web/WebTab;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isMobile", "targetId", "prepare", "", "context", "Landroid/content/Context;", "beforeLoad", ImagesContract.URL, "(Lcom/wangzan101/mika/cap/web/WebTab;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bounded", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/coroutines/Continuation;", "(JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPageStarted", "setModePolicy", "policy", "setHandOperated", "agentWantsMobile", "host", "wantsMobile", "link", "Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Link;", "(Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Link;Ljava/lang/String;)Ljava/lang/Boolean;", "wantsDesktopHost", "view", "Landroid/webkit/WebView;", "switchMode", "mobile", "applyIdentityScript", "onViewResized", "release", "setSiteMode", "resetProvider", "resetRoute", "scope", "Lkotlinx/coroutines/CoroutineScope;", "links", "Ljava/util/concurrent/ConcurrentHashMap;", "pathLock", "Lkotlinx/coroutines/sync/Mutex;", "path", "Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Path;", "directFailed", "relayFailedAt", "modes", "Lcom/wangzan101/mika/cap/web/cdp/SiteModes;", "desktop", "Lkotlinx/serialization/json/JsonObject;", "desktopUa", "desktopMetadata", "Landroidx/webkit/UserAgentMetadata;", "defaultMetadata", "defaultUa", "defaultMetadataJson", "appContext", "debuggingOn", "socketName", "getSocketName", "()Ljava/lang/String;", "init", "st", "Landroid/webkit/WebSettings;", "chosenAcceptLanguage", "applySettings", "cached", "retryAllowed", HelperHandoff.METHOD_ATTACH, "(Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Link;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "configure", "s", "(Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Link;Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "baseDpr", "", "display", "", "(Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Link;Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readDpr", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watch", "reopen", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "(Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Path;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "find", "(Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Path;Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Link;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connect", "webSocketUrl", "mark", "marker", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publish", "r", "invalidate", "(Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Path;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ProviderStore.PROBE_ID, "t", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpTransport;", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpTransport;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Route", "Link", "Path", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebDevtools {
    private static final long ATTACH_TIMEOUT_MS = 3000;
    private static final long BEFORE_LOAD_WAIT_MS = 2500;
    private static final long CALL_TIMEOUT_MS = 3000;
    private static final long CONNECT_TIMEOUT_MS = 2000;
    private static final long DEGRADED_RETRY_MS = 60000;
    private static final long DISCOVERY_TIMEOUT_MS = 3000;
    private static final long DPR_POLL_MS = 50;
    private static final long DPR_SETTLE_MS = 500;
    private static final long MARK_TIMEOUT_MS = 2000;
    private static final long PROBE_TIMEOUT_MS = 2000;
    private static final long RECONNECT_BACKOFF_MS = 500;
    private static final long RELAY_RETRY_MS = 15000;
    private static final String TAG = "MikaDevtools";
    private final MutableStateFlow<Boolean> _available;
    private final MutableStateFlow<Route> _route;
    private volatile Context appContext;
    private final StateFlow<Boolean> available;
    private volatile boolean debuggingOn;
    private volatile UserAgentMetadata defaultMetadata;
    private volatile JsonObject defaultMetadataJson;
    private volatile String defaultUa;
    private volatile JsonObject desktop;
    private volatile UserAgentMetadata desktopMetadata;
    private volatile String desktopUa;
    private volatile boolean directFailed;
    private volatile Route forceRoute;
    private final ConcurrentHashMap<WebTab, Link> links;
    private volatile SiteModes modes;
    private volatile Path path;
    private final Mutex pathLock;
    private volatile Function1<? super WebTab, CdpSession> provider;
    private final Function1<String, ParcelFileDescriptor> relay;
    private volatile long relayFailedAt;
    private final StateFlow<Route> route;
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Route;", "", "<init>", "(Ljava/lang/String;I)V", "Unknown", "Direct", "Relay", "None", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Route {
        Unknown,
        Direct,
        Relay,
        None;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Route> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 5, 5, 5, 5, 6, 6, 6}, l = {604, 371, 373, 373, 383, 392, 396}, m = HelperHandoff.METHOD_ATTACH, n = {"link", "$this$withLock_u24default$iv", "link", "$this$withLock_u24default$iv", "tab", "link", "$this$withLock_u24default$iv", "tab", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "link", "$this$withLock_u24default$iv", "tab", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "$this$withLock_u24default$iv", "link", "$this$withLock_u24default$iv", "tab", "s", "link", "$this$withLock_u24default$iv", "s"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.attach(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$baseDpr$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 4, 4}, l = {455, 460, 462, 465, 466}, m = "baseDpr", n = {"link", "s", "display", "link", "s", "display", "until", "link", "s", "cur", "display", "until", "link", "display", "link", "display"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "J$0", "L$0", "L$1", "L$2", "I$0", "J$0", "L$0", "I$0", "L$0", "I$0"})
    static final class C11511 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C11511(Continuation<? super C11511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.baseDpr(null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$configure$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10}, l = {407, 408, 412, 414, 419, 424, 427, 431, 436, 437, 439}, m = "configure", n = {"link", "s", "mobile", "link", "s", "mobile", "link", "s", "mobile", "link", "mobile", "link", "s", "mobile", "link", "s", "mobile", "display", "w", "h", "link", "s", "m", "mobile", "display", "w", "h", "link", "s", "mobile", "display", "w", "h", "link", "s", "mobile", "w", "h", "hand", "link", "s", "fit", "mobile", "w", "h", "hand", "link", "s", "fit", "mobile", "w", "h", "hand"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$3", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "Z$0", "I$0", "I$1", "Z$1", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "Z$1", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "Z$1"})
    static final class C11541 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C11541(Continuation<? super C11541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.configure(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$connect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0}, l = {521}, m = "connect", n = {PhoneGroupKt.PHONE_SNAPSHOT_PREFIX}, s = {"L$0"})
    static final class C11561 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11561(Continuation<? super C11561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.connect(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$find$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5}, l = {498, 500, 501, 503, 505, TarConstants.XSTAR_MAGIC_OFFSET}, m = "find", n = {PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "link", "tab", "marker", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "link", "tab", "marker", "claimed", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "link", "tab", "marker", "claimed", "tabUrl", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "link", "tab", "marker", "candidates", "t", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "link", "tab", "marker", "candidates", "t", "s", "link", "t", "s"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$0", "L$1", "L$2"})
    static final class C11571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C11571(Continuation<? super C11571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.find(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$invalidate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0, 0}, l = {604}, m = "invalidate", n = {PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class C11581 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11581(Continuation<? super C11581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.invalidate(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$mark$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0}, l = {532, 536}, m = "mark", n = {"done"}, s = {"L$0"})
    static final class C11591 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11591(Continuation<? super C11591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.mark(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$path$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0, 1, 1, 1, 2, 2}, l = {604, 545, 555}, m = "path", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "forced", "direct", "$this$withLock_u24default$iv", "t"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C11641 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C11641(Continuation<? super C11641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.path(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$probe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {}, l = {574}, m = ProviderStore.PROBE_ID, n = {}, s = {})
    static final class C11651 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11651(Continuation<? super C11651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.probe(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$readDpr$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {}, l = {473}, m = "readDpr", n = {}, s = {})
    static final class C11661 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11661(Continuation<? super C11661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.readDpr(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$reopen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools", f = "WebDevtools.kt", i = {0, 0}, l = {490, 492}, m = "reopen", n = {PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "targetId"}, s = {"L$0", "L$1"})
    static final class C11671 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11671(Continuation<? super C11671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtools.this.reopen(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebDevtools(Function1<? super String, ? extends ParcelFileDescriptor> function1) {
        this.relay = function1;
        MutableStateFlow<Route> MutableStateFlow = StateFlowKt.MutableStateFlow(Route.Unknown);
        this._route = MutableStateFlow;
        this.route = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this._available = MutableStateFlow2;
        this.available = FlowKt.asStateFlow(MutableStateFlow2);
        this.provider = new WebDevtools$provider$1(this);
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.links = new ConcurrentHashMap<>();
        this.pathLock = MutexKt.Mutex$default(false, 1, null);
        this.defaultUa = "";
    }

    public final Route getForceRoute() {
        return this.forceRoute;
    }

    public final void setForceRoute(Route route) {
        this.forceRoute = route;
    }

    public final StateFlow<Route> getRoute() {
        return this.route;
    }

    public final StateFlow<Boolean> getAvailable() {
        return this.available;
    }

    public final Function1<WebTab, CdpSession> getProvider() {
        return this.provider;
    }

    public final void setProvider(Function1<? super WebTab, CdpSession> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.provider = function1;
    }

    public final CdpSession session(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        CdpSession cdpSessionInvoke = this.provider.invoke(tab);
        if (cdpSessionInvoke == null) {
            return null;
        }
        Link link = this.links.get(tab);
        if (link == null) {
            return cdpSessionInvoke;
        }
        cdpSessionInvoke.setInputScale(link.getInputScale());
        return cdpSessionInvoke;
    }

    public static /* synthetic */ Object awaitSession$default(WebDevtools webDevtools, WebTab webTab, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 3000;
        }
        return webDevtools.awaitSession(webTab, j, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$awaitSession$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools$awaitSession$2", f = "WebDevtools.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super CdpSession>, Object> {
        final /* synthetic */ Link $link;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Link link, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$link = link;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WebDevtools.this.new AnonymousClass2(this.$link, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CdpSession> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = WebDevtools.this.attach(this.$link, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public final Object awaitSession(WebTab webTab, long j, Continuation<? super CdpSession> continuation) {
        Link link = this.links.get(webTab);
        if (link == null) {
            return null;
        }
        return bounded(j, new AnonymousClass2(link, null), continuation);
    }

    public final boolean isMobile(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Link link = this.links.get(tab);
        if (link != null) {
            return link.getMobile();
        }
        return false;
    }

    public final String targetId(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Link link = this.links.get(tab);
        if (link != null) {
            return link.getTargetId();
        }
        return null;
    }

    public final void prepare(WebTab tab, Context context) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(context, "context");
        WebSettings settings = tab.getView().getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        init(context, settings);
        final Link link = new Link(tab);
        this.links.put(tab, link);
        tab.getView().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.wangzan101.mika.cap.web.cdp.WebDevtools$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                WebDevtools.prepare$lambda$2(this.f$0, link, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        if (WebViewFeature.isFeatureSupported("REQUESTED_WITH_HEADER_ALLOW_LIST")) {
            try {
                Result.Companion companion = Result.INSTANCE;
                WebDevtools webDevtools = this;
                WebSettingsCompat.setRequestedWithHeaderOriginAllowList(settings, SetsKt.emptySet());
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        }
        applySettings(settings, false);
        applyIdentityScript(link);
        link.setAcceptLanguage(chosenAcceptLanguage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prepare$lambda$2(WebDevtools webDevtools, Link link, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
            return;
        }
        webDevtools.onViewResized(link);
    }

    public final Object beforeLoad(WebTab webTab, String str, Continuation<? super Unit> continuation) {
        Link link = this.links.get(webTab);
        if (link == null) {
            return Unit.INSTANCE;
        }
        Boolean boolWantsMobile = wantsMobile(link, str);
        boolean zBooleanValue = boolWantsMobile != null ? boolWantsMobile.booleanValue() : false;
        if (link.getMobile() != zBooleanValue) {
            switchMode(link, zBooleanValue);
        }
        String strChosenAcceptLanguage = chosenAcceptLanguage();
        if (!Intrinsics.areEqual(strChosenAcceptLanguage, link.getAcceptLanguage())) {
            link.setAcceptLanguage(strChosenAcceptLanguage);
            link.setConfigured(null);
        }
        Object objBounded = bounded(2500L, new AnonymousClass3(link, null), continuation);
        return objBounded == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBounded : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$beforeLoad$3, reason: invalid class name */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools$beforeLoad$3", f = "WebDevtools.kt", i = {1, 1, 2, 2}, l = {132, 604, 133}, m = "invokeSuspend", n = {"s", "$this$withLock_u24default$iv", "s", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super CdpSession>, Object> {
        final /* synthetic */ Link $link;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Link link, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$link = link;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WebDevtools.this.new AnonymousClass3(this.$link, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CdpSession> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00a1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:0x00a2  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CdpSession cdpSession;
            Mutex lock;
            Link link;
            WebDevtools webDevtools;
            Mutex mutex;
            CdpSession cdpSession2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = WebDevtools.this.attach(this.$link, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutex = (Mutex) this.L$1;
                        cdpSession2 = (CdpSession) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            Unit unit = Unit.INSTANCE;
                            mutex.unlock(null);
                            return cdpSession2;
                        } catch (Throwable th) {
                            th = th;
                            mutex.unlock(null);
                            throw th;
                        }
                    }
                    Link link2 = (Link) this.L$3;
                    webDevtools = (WebDevtools) this.L$2;
                    Mutex mutex2 = (Mutex) this.L$1;
                    CdpSession cdpSession3 = (CdpSession) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    cdpSession = cdpSession3;
                    link = link2;
                    lock = mutex2;
                    try {
                        this.L$0 = cdpSession;
                        this.L$1 = lock;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 3;
                        if (webDevtools.configure(link, cdpSession, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        cdpSession2 = cdpSession;
                        mutex = lock;
                        Unit unit2 = Unit.INSTANCE;
                        mutex.unlock(null);
                        return cdpSession2;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex = lock;
                        mutex.unlock(null);
                        throw th;
                    }
                }
                ResultKt.throwOnFailure(obj);
            }
            cdpSession = (CdpSession) obj;
            if (cdpSession == null || Intrinsics.areEqual(this.$link.getConfigured(), Boxing.boxBoolean(this.$link.getMobile()))) {
                return cdpSession;
            }
            lock = this.$link.getLock();
            WebDevtools webDevtools2 = WebDevtools.this;
            link = this.$link;
            this.L$0 = cdpSession;
            this.L$1 = lock;
            this.L$2 = webDevtools2;
            this.L$3 = link;
            this.label = 2;
            if (lock.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            webDevtools = webDevtools2;
            this.L$0 = cdpSession;
            this.L$1 = lock;
            this.L$2 = null;
            this.L$3 = null;
            this.label = 3;
            if (webDevtools.configure(link, cdpSession, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            cdpSession2 = cdpSession;
            mutex = lock;
            Unit unit3 = Unit.INSTANCE;
            mutex.unlock(null);
            return cdpSession2;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$bounded$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools$bounded$2", f = "WebDevtools.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
    static final class C11522<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Deferred<T> $job;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C11522(Deferred<? extends T> deferred, Continuation<? super C11522> continuation) {
            super(2, continuation);
            this.$job = deferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11522(this.$job, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((C11522) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$job.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object bounded(long j, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        return TimeoutKt.withTimeoutOrNull(j, new C11522(BuildersKt__Builders_commonKt.async$default(this.scope, null, null, new WebDevtools$bounded$job$1(function1, null), 3, null), null), continuation);
    }

    public final void onPageStarted(WebTab tab, String url) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Link link = this.links.get(tab);
        if (link == null || url == null || !StringsKt.startsWith$default(url, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
            return;
        }
        link.setLoadedBeforeAttach(true);
        Boolean boolWantsMobile = wantsMobile(link, url);
        if (boolWantsMobile == null || link.getMobile() == (zBooleanValue = boolWantsMobile.booleanValue())) {
            return;
        }
        switchMode(link, zBooleanValue);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C11621(link, this, tab, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$onPageStarted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools$onPageStarted$1", f = "WebDevtools.kt", i = {}, l = {TarConstants.LF_OFFSET, 157}, m = "invokeSuspend", n = {}, s = {})
    static final class C11621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Link $link;
        final /* synthetic */ WebTab $tab;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ WebDevtools this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11621(Link link, WebDevtools webDevtools, WebTab webTab, Continuation<? super C11621> continuation) {
            super(2, continuation);
            this.$link = link;
            this.this$0 = webDevtools;
            this.$tab = webTab;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11621 c11621 = new C11621(this.$link, this.this$0, this.$tab, continuation);
            c11621.L$0 = obj;
            return c11621;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0082 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CdpSession session = this.$link.getSession();
                    if (session != null) {
                        if (session.getClosed().getValue().booleanValue()) {
                            session = null;
                        }
                        if (session != null) {
                            WebDevtools webDevtools = this.this$0;
                            Link link = this.$link;
                            Result.Companion companion = Result.INSTANCE;
                            this.label = 1;
                            if (webDevtools.configure(link, session, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    this.label = 2;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(this.$tab, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Result.m9748boximpl(objM9749constructorimpl);
            this.label = 2;
            if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass3(this.$tab, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$onPageStarted$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: WebDevtools.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools$onPageStarted$1$3", f = "WebDevtools.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ WebTab $tab;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(WebTab webTab, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$tab = webTab;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$tab, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (!this.$tab.getDestroyed()) {
                    this.$tab.getView().reload();
                }
                return Unit.INSTANCE;
            }
        }
    }

    public final void setModePolicy(WebTab tab, Function1<? super String, Boolean> policy) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Link link = this.links.get(tab);
        if (link != null) {
            link.setPolicy(policy);
        }
    }

    public final void setHandOperated(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Link link = this.links.get(tab);
        if (link != null) {
            link.setHandOperated(true);
        }
    }

    public final boolean agentWantsMobile(String host) {
        SiteModes siteModes = this.modes;
        if (siteModes != null) {
            return siteModes.isMobile(host);
        }
        return false;
    }

    private final Boolean wantsMobile(Link link, String url) {
        String strHost = WebUrlPolicy.INSTANCE.host(url);
        Function1<String, Boolean> policy = link.getPolicy();
        if (policy != null) {
            return policy.invoke(strHost);
        }
        SiteModes siteModes = this.modes;
        if (siteModes != null) {
            return Boolean.valueOf(siteModes.isMobile(strHost));
        }
        return null;
    }

    public final boolean wantsDesktopHost(WebView view) {
        Object next;
        Intrinsics.checkNotNullParameter(view, "view");
        Collection<Link> collectionValues = this.links.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Link) next).getTab().getView() != view);
        Link link = (Link) next;
        if (link != null) {
            return !link.getMobile();
        }
        return false;
    }

    private final void switchMode(Link link, boolean mobile) {
        link.setMobile(mobile);
        WebSettings settings = link.getTab().getView().getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        applySettings(settings, mobile);
        applyIdentityScript(link);
        WebHost.INSTANCE.followMode(link.getTab());
    }

    private final void applyIdentityScript(Link link) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        if (WebViewFeature.isFeatureSupported(WebViewFeature.DOCUMENT_START_SCRIPT)) {
            if (link.getMobile()) {
                ScriptHandler identityScript = link.getIdentityScript();
                if (identityScript != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        WebDevtools webDevtools = this;
                        identityScript.remove();
                        objM9749constructorimpl2 = Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    Result.m9748boximpl(objM9749constructorimpl2);
                }
                link.setIdentityScript(null);
                return;
            }
            if (link.getIdentityScript() == null) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    WebDevtools webDevtools2 = this;
                    objM9749constructorimpl = Result.m9749constructorimpl(WebViewCompat.addDocumentStartJavaScript(link.getTab().getView(), DesktopProfile.INSTANCE.identityScript(), SetsKt.setOf(ProxyConfig.MATCH_ALL_SCHEMES)));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                if (thM9752exceptionOrNullimpl != null) {
                    Log.w(TAG, "identity script on tab " + link.getTab().getId() + ": " + thM9752exceptionOrNullimpl.getMessage());
                }
                link.setIdentityScript((ScriptHandler) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl));
            }
        }
    }

    private final void onViewResized(Link link) {
        CdpSession session;
        if (link.getMobile() || (session = link.getSession()) == null) {
            return;
        }
        if (session.getClosed().getValue().booleanValue()) {
            session = null;
        }
        if (session == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C11631(link, session, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$onViewResized$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools$onViewResized$1", f = "WebDevtools.kt", i = {0, 0, 1}, l = {604, 218}, m = "invokeSuspend", n = {"$this$launch", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class C11631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Link $link;
        final /* synthetic */ CdpSession $s;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ WebDevtools this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11631(Link link, CdpSession cdpSession, WebDevtools webDevtools, Continuation<? super C11631> continuation) {
            super(2, continuation);
            this.$link = link;
            this.$s = cdpSession;
            this.this$0 = webDevtools;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11631 c11631 = new C11631(this.$link, this.$s, this.this$0, continuation);
            c11631.L$0 = obj;
            return c11631;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11631) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00ab A[Catch: all -> 0x00e0, TryCatch #0 {all -> 0x00e0, blocks: (B:32:0x00a5, B:34:0x00ab, B:37:0x00d8, B:18:0x006d, B:20:0x0073), top: B:43:0x006d }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex lock;
            Link link;
            WebDevtools webDevtools;
            CdpSession cdpSession;
            Mutex mutex;
            Link link2;
            Throwable th;
            Object objM9749constructorimpl;
            Throwable thM9752exceptionOrNullimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    lock = this.$link.getLock();
                    link = this.$link;
                    CdpSession cdpSession2 = this.$s;
                    webDevtools = this.this$0;
                    this.L$0 = coroutineScope;
                    this.L$1 = lock;
                    this.L$2 = link;
                    this.L$3 = cdpSession2;
                    this.L$4 = webDevtools;
                    this.label = 1;
                    if (lock.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    cdpSession = cdpSession2;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        link2 = (Link) this.L$1;
                        mutex = (Mutex) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                            } catch (Throwable th3) {
                                lock = mutex;
                                th = th3;
                                lock.unlock(null);
                                throw th;
                            }
                        }
                        lock = mutex;
                        thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                        if (thM9752exceptionOrNullimpl != null) {
                            Log.w(WebDevtools.TAG, "re-fit tab " + link2.getTab().getId() + ": " + thM9752exceptionOrNullimpl.getMessage());
                        }
                        Unit unit = Unit.INSTANCE;
                        lock.unlock(null);
                        return Unit.INSTANCE;
                    }
                    WebDevtools webDevtools2 = (WebDevtools) this.L$4;
                    cdpSession = (CdpSession) this.L$3;
                    link = (Link) this.L$2;
                    Mutex mutex2 = (Mutex) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    webDevtools = webDevtools2;
                    lock = mutex2;
                }
                if (link.getSession() == cdpSession && !link.getMobile()) {
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        this.L$0 = lock;
                        this.L$1 = link;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 2;
                        if (webDevtools.configure(link, cdpSession, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex = lock;
                        link2 = link;
                        objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                        lock = mutex;
                        thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                        if (thM9752exceptionOrNullimpl != null) {
                            Log.w(WebDevtools.TAG, "re-fit tab " + link2.getTab().getId() + ": " + thM9752exceptionOrNullimpl.getMessage());
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        mutex = lock;
                        link2 = link;
                        Result.Companion companion3 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                lock.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th5) {
                th = th5;
                lock.unlock(null);
                throw th;
            }
        }
    }

    public final void release(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Link linkRemove = this.links.remove(tab);
        if (linkRemove == null) {
            return;
        }
        CdpSession session = linkRemove.getSession();
        if (session != null) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new WebDevtools$release$1$1(session, null), 3, null);
        }
        linkRemove.setSession(null);
    }

    public final void setSiteMode(String host, boolean mobile) {
        Intrinsics.checkNotNullParameter(host, "host");
        SiteModes siteModes = this.modes;
        if (siteModes != null) {
            siteModes.set(host, mobile);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$resetProvider$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C11681 extends FunctionReferenceImpl implements Function1<WebTab, CdpSession> {
        C11681(Object obj) {
            super(1, obj, WebDevtools.class, "cached", "cached(Lcom/wangzan101/mika/cap/web/WebTab;)Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CdpSession invoke(WebTab p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((WebDevtools) this.receiver).cached(p0);
        }
    }

    public final void resetProvider() {
        this.provider = new C11681(this);
    }

    public final void resetRoute() {
        this.path = null;
        this.directFailed = false;
        this._route.setValue(Route.Unknown);
        this._available.setValue(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\u001e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR\u001c\u0010'\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001e\u0010*\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u0010\n\u0002\u0010/\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u00100\u001a\u000201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u00106\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001b\"\u0004\b8\u0010\u001dR\u001a\u00109\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001b\"\u0004\b;\u0010\u001dR\u001a\u0010<\u001a\u00020=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001e\u0010B\u001a\u0004\u0018\u00010=X\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010H\u001a\u00020IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010N\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u001b\"\u0004\bP\u0010\u001dR\u001e\u0010Q\u001a\u0004\u0018\u00010=X\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bR\u0010D\"\u0004\bS\u0010FR\u001c\u0010T\u001a\u0004\u0018\u00010UX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001c\u0010Z\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u0015\"\u0004\b\\\u0010\u0017¨\u0006]"}, d2 = {"Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Link;", "", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "<init>", "(Lcom/wangzan101/mika/cap/web/WebTab;)V", "getTab", "()Lcom/wangzan101/mika/cap/web/WebTab;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "getLock", "()Lkotlinx/coroutines/sync/Mutex;", "session", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "getSession", "()Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "setSession", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;)V", "targetId", "", "getTargetId", "()Ljava/lang/String;", "setTargetId", "(Ljava/lang/String;)V", "mobile", "", "getMobile", "()Z", "setMobile", "(Z)V", "policy", "Lkotlin/Function1;", "getPolicy", "()Lkotlin/jvm/functions/Function1;", "setPolicy", "(Lkotlin/jvm/functions/Function1;)V", "handOperated", "getHandOperated", "setHandOperated", "acceptLanguage", "getAcceptLanguage", "setAcceptLanguage", "configured", "getConfigured", "()Ljava/lang/Boolean;", "setConfigured", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "degradedAt", "", "getDegradedAt", "()J", "setDegradedAt", "(J)V", "loadedBeforeAttach", "getLoadedBeforeAttach", "setLoadedBeforeAttach", "everAttached", "getEverAttached", "setEverAttached", "inputScale", "", "getInputScale", "()D", "setInputScale", "(D)V", "baseDpr", "getBaseDpr", "()Ljava/lang/Double;", "setBaseDpr", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "baseDprDisplay", "", "getBaseDprDisplay", "()I", "setBaseDprDisplay", "(I)V", "metricsSet", "getMetricsSet", "setMetricsSet", "emulatedDpr", "getEmulatedDpr", "setEmulatedDpr", "identityScript", "Landroidx/webkit/ScriptHandler;", "getIdentityScript", "()Landroidx/webkit/ScriptHandler;", "setIdentityScript", "(Landroidx/webkit/ScriptHandler;)V", "sessionScriptId", "getSessionScriptId", "setSessionScriptId", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Link {
        private volatile String acceptLanguage;
        private volatile Double baseDpr;
        private volatile int baseDprDisplay;
        private volatile Boolean configured;
        private volatile long degradedAt;
        private volatile Double emulatedDpr;
        private volatile boolean everAttached;
        private volatile boolean handOperated;
        private ScriptHandler identityScript;
        private volatile double inputScale;
        private volatile boolean loadedBeforeAttach;
        private final Mutex lock;
        private volatile boolean metricsSet;
        private volatile boolean mobile;
        private volatile Function1<? super String, Boolean> policy;
        private volatile CdpSession session;
        private volatile String sessionScriptId;
        private final WebTab tab;
        private volatile String targetId;

        public Link(WebTab tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            this.tab = tab;
            this.lock = MutexKt.Mutex$default(false, 1, null);
            this.inputScale = 1.0d;
            this.baseDprDisplay = -1;
        }

        public final WebTab getTab() {
            return this.tab;
        }

        public final Mutex getLock() {
            return this.lock;
        }

        public final CdpSession getSession() {
            return this.session;
        }

        public final void setSession(CdpSession cdpSession) {
            this.session = cdpSession;
        }

        public final String getTargetId() {
            return this.targetId;
        }

        public final void setTargetId(String str) {
            this.targetId = str;
        }

        public final boolean getMobile() {
            return this.mobile;
        }

        public final void setMobile(boolean z) {
            this.mobile = z;
        }

        public final Function1<String, Boolean> getPolicy() {
            return this.policy;
        }

        public final void setPolicy(Function1<? super String, Boolean> function1) {
            this.policy = function1;
        }

        public final boolean getHandOperated() {
            return this.handOperated;
        }

        public final void setHandOperated(boolean z) {
            this.handOperated = z;
        }

        public final String getAcceptLanguage() {
            return this.acceptLanguage;
        }

        public final void setAcceptLanguage(String str) {
            this.acceptLanguage = str;
        }

        public final Boolean getConfigured() {
            return this.configured;
        }

        public final void setConfigured(Boolean bool) {
            this.configured = bool;
        }

        public final long getDegradedAt() {
            return this.degradedAt;
        }

        public final void setDegradedAt(long j) {
            this.degradedAt = j;
        }

        public final boolean getLoadedBeforeAttach() {
            return this.loadedBeforeAttach;
        }

        public final void setLoadedBeforeAttach(boolean z) {
            this.loadedBeforeAttach = z;
        }

        public final boolean getEverAttached() {
            return this.everAttached;
        }

        public final void setEverAttached(boolean z) {
            this.everAttached = z;
        }

        public final double getInputScale() {
            return this.inputScale;
        }

        public final void setInputScale(double d) {
            this.inputScale = d;
        }

        public final Double getBaseDpr() {
            return this.baseDpr;
        }

        public final void setBaseDpr(Double d) {
            this.baseDpr = d;
        }

        public final int getBaseDprDisplay() {
            return this.baseDprDisplay;
        }

        public final void setBaseDprDisplay(int i) {
            this.baseDprDisplay = i;
        }

        public final boolean getMetricsSet() {
            return this.metricsSet;
        }

        public final void setMetricsSet(boolean z) {
            this.metricsSet = z;
        }

        public final Double getEmulatedDpr() {
            return this.emulatedDpr;
        }

        public final void setEmulatedDpr(Double d) {
            this.emulatedDpr = d;
        }

        public final ScriptHandler getIdentityScript() {
            return this.identityScript;
        }

        public final void setIdentityScript(ScriptHandler scriptHandler) {
            this.identityScript = scriptHandler;
        }

        public final String getSessionScriptId() {
            return this.sessionScriptId;
        }

        public final void setSessionScriptId(String str) {
            this.sessionScriptId = str;
        }
    }

    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Path;", "", "route", "Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Route;", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/wangzan101/mika/core/cap/web/cdp/CdpTransport;", "<init>", "(Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Route;Lcom/wangzan101/mika/core/cap/web/cdp/CdpTransport;)V", "getRoute", "()Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Route;", "getTransport", "()Lcom/wangzan101/mika/core/cap/web/cdp/CdpTransport;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Path {
        private final Route route;
        private final CdpTransport transport;

        public Path(Route route, CdpTransport transport) {
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(transport, "transport");
            this.route = route;
            this.transport = transport;
        }

        public final Route getRoute() {
            return this.route;
        }

        public final CdpTransport getTransport() {
            return this.transport;
        }
    }

    private final String getSocketName() {
        return DevtoolsSocket.INSTANCE.name(Process.myPid());
    }

    private final synchronized void init(Context context, WebSettings st) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        UserAgentMetadata userAgentMetadata;
        ArrayList arrayList;
        JsonObject jsonObjectMetadata;
        List<UserAgentMetadata.BrandVersion> brandVersionList;
        if (!this.debuggingOn) {
            WebView.setWebContentsDebuggingEnabled(true);
            this.debuggingOn = true;
        }
        if (this.modes == null) {
            this.modes = new SiteModes(new File(context.getApplicationContext().getFilesDir(), "web"));
        }
        if (this.appContext == null) {
            this.appContext = context.getApplicationContext();
        }
        if (this.desktopUa != null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WebDevtools webDevtools = this;
            objM9749constructorimpl = Result.m9749constructorimpl(WebSettings.getDefaultUserAgent(context));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = "";
        }
        String str = (String) objM9749constructorimpl;
        Intrinsics.checkNotNull(str);
        this.defaultUa = str;
        Pair<String, String> pairVersion = DesktopProfile.INSTANCE.version(str);
        if (pairVersion == null) {
            pairVersion = TuplesKt.to("120", "120.0.0.0");
        }
        String strComponent1 = pairVersion.component1();
        String strComponent2 = pairVersion.component2();
        boolean zIsFeatureSupported = WebViewFeature.isFeatureSupported("USER_AGENT_METADATA");
        UserAgentMetadata userAgentMetadataBuild = null;
        if (zIsFeatureSupported) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                WebDevtools webDevtools2 = this;
                objM9749constructorimpl2 = Result.m9749constructorimpl(WebSettingsCompat.getUserAgentMetadata(st));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = null;
            }
            userAgentMetadata = (UserAgentMetadata) objM9749constructorimpl2;
        } else {
            userAgentMetadata = null;
        }
        if (userAgentMetadata == null || (brandVersionList = userAgentMetadata.getBrandVersionList()) == null) {
            arrayList = null;
        } else {
            List<UserAgentMetadata.BrandVersion> list = brandVersionList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (UserAgentMetadata.BrandVersion brandVersion : list) {
                String brand = brandVersion.getBrand();
                Intrinsics.checkNotNullExpressionValue(brand, "getBrand(...)");
                String majorVersion = brandVersion.getMajorVersion();
                Intrinsics.checkNotNullExpressionValue(majorVersion, "getMajorVersion(...)");
                String fullVersion = brandVersion.getFullVersion();
                Intrinsics.checkNotNullExpressionValue(fullVersion, "getFullVersion(...)");
                arrayList2.add(new Brand(brand, majorVersion, fullVersion));
            }
            arrayList = arrayList2;
        }
        List<Brand> listBrands = DesktopProfile.INSTANCE.brands(arrayList, strComponent1, strComponent2);
        this.defaultMetadata = userAgentMetadata;
        if (userAgentMetadata != null) {
            DesktopProfile desktopProfile = DesktopProfile.INSTANCE;
            List<UserAgentMetadata.BrandVersion> brandVersionList2 = userAgentMetadata.getBrandVersionList();
            Intrinsics.checkNotNullExpressionValue(brandVersionList2, "getBrandVersionList(...)");
            List<UserAgentMetadata.BrandVersion> list2 = brandVersionList2;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (UserAgentMetadata.BrandVersion brandVersion2 : list2) {
                String brand2 = brandVersion2.getBrand();
                Intrinsics.checkNotNullExpressionValue(brand2, "getBrand(...)");
                String majorVersion2 = brandVersion2.getMajorVersion();
                Intrinsics.checkNotNullExpressionValue(majorVersion2, "getMajorVersion(...)");
                String fullVersion2 = brandVersion2.getFullVersion();
                Intrinsics.checkNotNullExpressionValue(fullVersion2, "getFullVersion(...)");
                arrayList3.add(new Brand(brand2, majorVersion2, fullVersion2));
            }
            ArrayList arrayList4 = arrayList3;
            String fullVersion3 = userAgentMetadata.getFullVersion();
            if (fullVersion3 == null) {
                fullVersion3 = "";
            }
            String platform = userAgentMetadata.getPlatform();
            if (platform == null) {
                platform = "";
            }
            String platformVersion = userAgentMetadata.getPlatformVersion();
            if (platformVersion == null) {
                platformVersion = "";
            }
            String architecture = userAgentMetadata.getArchitecture();
            if (architecture == null) {
                architecture = "";
            }
            String model = userAgentMetadata.getModel();
            if (model == null) {
                model = "";
            }
            jsonObjectMetadata = desktopProfile.metadata(arrayList4, fullVersion3, platform, platformVersion, architecture, model, userAgentMetadata.isMobile(), userAgentMetadata.getBitness() == 0 ? "" : String.valueOf(userAgentMetadata.getBitness()), userAgentMetadata.isWow64());
        } else {
            jsonObjectMetadata = null;
        }
        this.defaultMetadataJson = jsonObjectMetadata;
        if (zIsFeatureSupported) {
            UserAgentMetadata.Builder builder = new UserAgentMetadata.Builder();
            List<Brand> list3 = listBrands;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (Brand brand3 : list3) {
                arrayList5.add(new UserAgentMetadata.BrandVersion.Builder().setBrand(brand3.getBrand()).setMajorVersion(brand3.getMajor()).setFullVersion(brand3.getFull()).build());
            }
            userAgentMetadataBuild = builder.setBrandVersionList(arrayList5).setFullVersion(strComponent2).setPlatform(DesktopProfile.PLATFORM).setPlatformVersion("").setArchitecture("x86").setModel("").setMobile(false).setBitness(64).setWow64(false).build();
        }
        this.desktopMetadata = userAgentMetadataBuild;
        this.desktop = DesktopProfile.INSTANCE.userAgentOverride(strComponent1, strComponent2, listBrands);
        this.desktopUa = DesktopProfile.INSTANCE.userAgent(strComponent1);
    }

    private final String chosenAcceptLanguage() {
        Object objM9749constructorimpl;
        Context context = this.appContext;
        if (context != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                WebDevtools webDevtools = this;
                objM9749constructorimpl = Result.m9749constructorimpl(AppLanguage.INSTANCE.current(context).getTag());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            String str = (String) objM9749constructorimpl;
            if (str != null) {
                PageLanguage pageLanguage = PageLanguage.INSTANCE;
                String languageTag = ULocale.addLikelySubtags(ULocale.forLanguageTag(str)).toLanguageTag();
                Intrinsics.checkNotNullExpressionValue(languageTag, "toLanguageTag(...)");
                return pageLanguage.acceptLanguage(languageTag);
            }
        }
        return null;
    }

    private final void applySettings(WebSettings st, boolean mobile) {
        st.setUserAgentString(mobile ? null : this.desktopUa);
        st.setUseWideViewPort(!mobile);
        st.setLoadWithOverviewMode(!mobile);
        UserAgentMetadata userAgentMetadata = mobile ? this.defaultMetadata : this.desktopMetadata;
        if (userAgentMetadata == null || !WebViewFeature.isFeatureSupported("USER_AGENT_METADATA")) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WebDevtools webDevtools = this;
            WebSettingsCompat.setUserAgentMetadata(st, userAgentMetadata);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CdpSession cached(WebTab tab) {
        Link link = this.links.get(tab);
        if (link == null) {
            return null;
        }
        CdpSession session = link.getSession();
        if (session != null) {
            if (session.getClosed().getValue().booleanValue()) {
                session = null;
            }
            if (session != null) {
                return session;
            }
        }
        if (!tab.getDestroyed() && !link.getLock().isLocked() && retryAllowed(link)) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C11533(link, null), 3, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$cached$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools$cached$3", f = "WebDevtools.kt", i = {}, l = {TaskReportViewModel.TRANSITION_MS}, m = "invokeSuspend", n = {}, s = {})
    static final class C11533 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Link $link;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11533(Link link, Continuation<? super C11533> continuation) {
            super(2, continuation);
            this.$link = link;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebDevtools.this.new C11533(this.$link, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11533) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (WebDevtools.this.attach(this.$link, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final boolean retryAllowed(Link link) {
        return link.getDegradedAt() == 0 || SystemClock.elapsedRealtime() - link.getDegradedAt() >= 60000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x01de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:101:0x01df  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e5 A[Catch: all -> 0x00cc, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x00cc, blocks: (B:132:0x028f, B:116:0x022c, B:118:0x0232, B:119:0x0252, B:121:0x0258, B:123:0x025e, B:125:0x0264, B:127:0x026a, B:90:0x0191, B:96:0x01be, B:98:0x01cd, B:105:0x01e5, B:94:0x019b, B:79:0x016f, B:87:0x017f, B:38:0x00c6, B:69:0x0149, B:73:0x0152, B:75:0x0158, B:47:0x00f8, B:49:0x00fe, B:56:0x0116, B:58:0x0120, B:60:0x0126, B:62:0x012e, B:65:0x0136), top: B:142:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:108:0x020d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x020e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0232 A[Catch: all -> 0x00cc, TryCatch #7 {all -> 0x00cc, blocks: (B:132:0x028f, B:116:0x022c, B:118:0x0232, B:119:0x0252, B:121:0x0258, B:123:0x025e, B:125:0x0264, B:127:0x026a, B:90:0x0191, B:96:0x01be, B:98:0x01cd, B:105:0x01e5, B:94:0x019b, B:79:0x016f, B:87:0x017f, B:38:0x00c6, B:69:0x0149, B:73:0x0152, B:75:0x0158, B:47:0x00f8, B:49:0x00fe, B:56:0x0116, B:58:0x0120, B:60:0x0126, B:62:0x012e, B:65:0x0136), top: B:142:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0258 A[Catch: all -> 0x00cc, TryCatch #7 {all -> 0x00cc, blocks: (B:132:0x028f, B:116:0x022c, B:118:0x0232, B:119:0x0252, B:121:0x0258, B:123:0x025e, B:125:0x0264, B:127:0x026a, B:90:0x0191, B:96:0x01be, B:98:0x01cd, B:105:0x01e5, B:94:0x019b, B:79:0x016f, B:87:0x017f, B:38:0x00c6, B:69:0x0149, B:73:0x0152, B:75:0x0158, B:47:0x00f8, B:49:0x00fe, B:56:0x0116, B:58:0x0120, B:60:0x0126, B:62:0x012e, B:65:0x0136), top: B:142:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0288 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:130:0x0289  */
    /* JADX WARN: Code duplicated, block: B:145:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fe A[Catch: all -> 0x00cc, TRY_LEAVE, TryCatch #7 {all -> 0x00cc, blocks: (B:132:0x028f, B:116:0x022c, B:118:0x0232, B:119:0x0252, B:121:0x0258, B:123:0x025e, B:125:0x0264, B:127:0x026a, B:90:0x0191, B:96:0x01be, B:98:0x01cd, B:105:0x01e5, B:94:0x019b, B:79:0x016f, B:87:0x017f, B:38:0x00c6, B:69:0x0149, B:73:0x0152, B:75:0x0158, B:47:0x00f8, B:49:0x00fe, B:56:0x0116, B:58:0x0120, B:60:0x0126, B:62:0x012e, B:65:0x0136), top: B:142:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:52:0x010f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0112  */
    /* JADX WARN: Code duplicated, block: B:67:0x0145 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x0146  */
    /* JADX WARN: Code duplicated, block: B:71:0x014e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0158 A[Catch: all -> 0x00cc, CancellationException -> 0x0176, Exception -> 0x0195, TRY_LEAVE, TryCatch #5 {Exception -> 0x0195, blocks: (B:73:0x0152, B:75:0x0158), top: B:145:0x0152 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0169 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x016a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0173  */
    /* JADX WARN: Code duplicated, block: B:86:0x017a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0190 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x01be A[Catch: all -> 0x00cc, TryCatch #7 {all -> 0x00cc, blocks: (B:132:0x028f, B:116:0x022c, B:118:0x0232, B:119:0x0252, B:121:0x0258, B:123:0x025e, B:125:0x0264, B:127:0x026a, B:90:0x0191, B:96:0x01be, B:98:0x01cd, B:105:0x01e5, B:94:0x019b, B:79:0x016f, B:87:0x017f, B:38:0x00c6, B:69:0x0149, B:73:0x0152, B:75:0x0158, B:47:0x00f8, B:49:0x00fe, B:56:0x0116, B:58:0x0120, B:60:0x0126, B:62:0x012e, B:65:0x0136), top: B:142:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01cd A[Catch: all -> 0x00cc, TRY_LEAVE, TryCatch #7 {all -> 0x00cc, blocks: (B:132:0x028f, B:116:0x022c, B:118:0x0232, B:119:0x0252, B:121:0x0258, B:123:0x025e, B:125:0x0264, B:127:0x026a, B:90:0x0191, B:96:0x01be, B:98:0x01cd, B:105:0x01e5, B:94:0x019b, B:79:0x016f, B:87:0x017f, B:38:0x00c6, B:69:0x0149, B:73:0x0152, B:75:0x0158, B:47:0x00f8, B:49:0x00fe, B:56:0x0116, B:58:0x0120, B:60:0x0126, B:62:0x012e, B:65:0x0136), top: B:142:0x002f }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00b1: MOVE (r12 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:34:0x00af */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00cd: MOVE (r3 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:41:0x00cd */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00ab: MOVE (r3 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:32:0x00ab */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00af: MOVE (r16 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:34:0x00af */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x00b7: MOVE (r3 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:36:0x00b7 */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.wangzan101.mika.cap.web.cdp.WebDevtools] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.wangzan101.mika.cap.web.cdp.WebDevtools$Path] */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    public final Object attach(Link link, Continuation<? super CdpSession> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object obj;
        Mutex mutex;
        WebTab webTab;
        WebTab webTab2;
        Mutex mutex2;
        Object obj2;
        Link link2;
        ?? r6;
        CdpSession cdpSession;
        ?? r7;
        WebTab webTab3;
        Link link3;
        Mutex mutex3;
        Object objM9749constructorimpl;
        Throwable thM9752exceptionOrNullimpl;
        MainCoroutineDispatcher main;
        WebDevtools$attach$2$5 webDevtools$attach$2$5;
        CdpSession cdpSession2;
        Mutex mutex4;
        Link link4;
        Link link5;
        CdpSession session;
        WebTab tab;
        Object objPath;
        WebTab webTab4;
        Path path;
        String targetId;
        Path path2;
        Path path3;
        CdpSession cdpSession3;
        Path path4;
        ?? r3 = "attach tab ";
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
        Object objReopen = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            try {
                try {
                    switch (i) {
                        case 0:
                            ResultKt.throwOnFailure(objReopen);
                            Mutex lock = link.getLock();
                            link5 = link;
                            anonymousClass1.L$0 = link5;
                            anonymousClass1.L$1 = lock;
                            anonymousClass1.label = 1;
                            if (lock.lock(null, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mutex2 = lock;
                            session = link5.getSession();
                            if (session != null) {
                                if (session.getClosed().getValue().booleanValue()) {
                                    session = null;
                                }
                                if (session != null) {
                                    mutex2.unlock(null);
                                    return session;
                                }
                            }
                            tab = link5.getTab();
                            if (!tab.getDestroyed() && !tab.getCrashed() && this.links.get(tab) == link5 && retryAllowed(link5)) {
                                anonymousClass1.L$0 = link5;
                                anonymousClass1.L$1 = mutex2;
                                anonymousClass1.L$2 = tab;
                                anonymousClass1.label = 2;
                                objPath = path(anonymousClass1);
                                if (objPath == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                link2 = link5;
                                webTab4 = tab;
                                objReopen = objPath;
                                path = (Path) objReopen;
                                if (path == null) {
                                    mutex2.unlock(null);
                                    return null;
                                }
                                try {
                                    try {
                                        targetId = link2.getTargetId();
                                        if (targetId != null) {
                                            anonymousClass1.L$0 = link2;
                                            anonymousClass1.L$1 = mutex2;
                                            anonymousClass1.L$2 = webTab4;
                                            anonymousClass1.L$3 = path;
                                            anonymousClass1.label = 3;
                                            objReopen = reopen(path, targetId, anonymousClass1);
                                            if (objReopen == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            webTab2 = webTab4;
                                            path3 = path;
                                            try {
                                                cdpSession3 = (CdpSession) objReopen;
                                                path4 = path3;
                                                if (cdpSession3 == null) {
                                                    path2 = path3;
                                                }
                                                cdpSession = cdpSession3;
                                                r7 = path4;
                                            } catch (Exception e) {
                                                e = e;
                                                r6 = path3;
                                                Log.w(TAG, "attach tab " + webTab2.getId() + ": " + e.getMessage());
                                                cdpSession = null;
                                                r7 = r6;
                                            }
                                            if (cdpSession == null) {
                                                link2.setDegradedAt(SystemClock.elapsedRealtime());
                                                if (r7.getRoute() == Route.Relay) {
                                                    anonymousClass1.L$0 = mutex2;
                                                    anonymousClass1.L$1 = null;
                                                    anonymousClass1.L$2 = null;
                                                    anonymousClass1.L$3 = null;
                                                    anonymousClass1.label = 5;
                                                    if (invalidate(r7, anonymousClass1) == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    mutex3 = mutex2;
                                                    mutex2 = mutex3;
                                                }
                                                mutex2.unlock(null);
                                                return null;
                                            }
                                            link2.setSession(cdpSession);
                                            link2.setDegradedAt(0L);
                                            link2.setConfigured(null);
                                            link2.setMetricsSet(false);
                                            link2.setSessionScriptId(null);
                                            try {
                                                Result.Companion companion = Result.INSTANCE;
                                                anonymousClass1.L$0 = link2;
                                                anonymousClass1.L$1 = mutex2;
                                                anonymousClass1.L$2 = webTab2;
                                                anonymousClass1.L$3 = cdpSession;
                                                anonymousClass1.label = 6;
                                                if (configure(link2, cdpSession, anonymousClass1) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                webTab3 = webTab2;
                                                link3 = link2;
                                                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                                                thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                                                if (thM9752exceptionOrNullimpl != null) {
                                                    Log.w(TAG, "emulation on tab " + webTab3.getId() + ": " + thM9752exceptionOrNullimpl.getMessage());
                                                }
                                                if (!link3.getEverAttached() && link3.getLoadedBeforeAttach() && (!link3.getMobile() || link3.getAcceptLanguage() != null)) {
                                                    main = Dispatchers.getMain();
                                                    webDevtools$attach$2$5 = new WebDevtools$attach$2$5(webTab3, null);
                                                    anonymousClass1.L$0 = link3;
                                                    anonymousClass1.L$1 = mutex2;
                                                    anonymousClass1.L$2 = cdpSession;
                                                    anonymousClass1.L$3 = null;
                                                    anonymousClass1.label = 7;
                                                    if (BuildersKt.withContext(main, webDevtools$attach$2$5, anonymousClass1) == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    cdpSession2 = cdpSession;
                                                    mutex4 = mutex2;
                                                    link4 = link3;
                                                    mutex2 = mutex4;
                                                    link3 = link4;
                                                    cdpSession = cdpSession2;
                                                }
                                                link3.setEverAttached(true);
                                                watch(link3, cdpSession);
                                                mutex2.unlock(null);
                                                return cdpSession;
                                            } catch (Throwable th) {
                                                th = th;
                                                webTab3 = webTab2;
                                                link3 = link2;
                                                Mutex mutex5 = mutex2;
                                                Throwable th2 = th;
                                                CdpSession cdpSession4 = cdpSession;
                                                Result.Companion companion2 = Result.INSTANCE;
                                                cdpSession = cdpSession4;
                                                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                                                mutex2 = mutex5;
                                            }
                                        } else {
                                            webTab2 = webTab4;
                                            path2 = path;
                                        }
                                        anonymousClass1.L$0 = link2;
                                        anonymousClass1.L$1 = mutex2;
                                        anonymousClass1.L$2 = webTab2;
                                        anonymousClass1.L$3 = path2;
                                        anonymousClass1.label = 4;
                                        objReopen = find(path2, link2, anonymousClass1);
                                        path3 = path2;
                                        if (objReopen == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        cdpSession3 = (CdpSession) objReopen;
                                        path4 = path3;
                                        cdpSession = cdpSession3;
                                        r7 = path4;
                                    } catch (Exception e2) {
                                        e = e2;
                                        webTab2 = webTab4;
                                        r6 = path;
                                        Log.w(TAG, "attach tab " + webTab2.getId() + ": " + e.getMessage());
                                        cdpSession = null;
                                        r7 = r6;
                                    }
                                    if (cdpSession == null) {
                                        link2.setDegradedAt(SystemClock.elapsedRealtime());
                                        if (r7.getRoute() == Route.Relay) {
                                            anonymousClass1.L$0 = mutex2;
                                            anonymousClass1.L$1 = null;
                                            anonymousClass1.L$2 = null;
                                            anonymousClass1.L$3 = null;
                                            anonymousClass1.label = 5;
                                            if (invalidate(r7, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            mutex3 = mutex2;
                                            mutex2 = mutex3;
                                        }
                                        mutex2.unlock(null);
                                        return null;
                                    }
                                    link2.setSession(cdpSession);
                                    link2.setDegradedAt(0L);
                                    link2.setConfigured(null);
                                    link2.setMetricsSet(false);
                                    link2.setSessionScriptId(null);
                                    Result.Companion companion3 = Result.INSTANCE;
                                    anonymousClass1.L$0 = link2;
                                    anonymousClass1.L$1 = mutex2;
                                    anonymousClass1.L$2 = webTab2;
                                    anonymousClass1.L$3 = cdpSession;
                                    anonymousClass1.label = 6;
                                    if (configure(link2, cdpSession, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    webTab3 = webTab2;
                                    link3 = link2;
                                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                                    thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                                    if (thM9752exceptionOrNullimpl != null) {
                                        Log.w(TAG, "emulation on tab " + webTab3.getId() + ": " + thM9752exceptionOrNullimpl.getMessage());
                                    }
                                    if (!link3.getEverAttached()) {
                                        main = Dispatchers.getMain();
                                        webDevtools$attach$2$5 = new WebDevtools$attach$2$5(webTab3, null);
                                        anonymousClass1.L$0 = link3;
                                        anonymousClass1.L$1 = mutex2;
                                        anonymousClass1.L$2 = cdpSession;
                                        anonymousClass1.L$3 = null;
                                        anonymousClass1.label = 7;
                                        if (BuildersKt.withContext(main, webDevtools$attach$2$5, anonymousClass1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        cdpSession2 = cdpSession;
                                        mutex4 = mutex2;
                                        link4 = link3;
                                        mutex2 = mutex4;
                                        link3 = link4;
                                        cdpSession = cdpSession2;
                                    }
                                    link3.setEverAttached(true);
                                    watch(link3, cdpSession);
                                    mutex2.unlock(null);
                                    return cdpSession;
                                } catch (CancellationException e3) {
                                    throw e3;
                                }
                            }
                            mutex2.unlock(null);
                            return null;
                        case 1:
                            Mutex mutex6 = (Mutex) anonymousClass1.L$1;
                            Link link6 = (Link) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(objReopen);
                            mutex2 = mutex6;
                            link5 = link6;
                            session = link5.getSession();
                            if (session != null) {
                                if (session.getClosed().getValue().booleanValue()) {
                                    session = null;
                                }
                                if (session != null) {
                                    mutex2.unlock(null);
                                    return session;
                                }
                            }
                            tab = link5.getTab();
                            if (!tab.getDestroyed()) {
                                anonymousClass1.L$0 = link5;
                                anonymousClass1.L$1 = mutex2;
                                anonymousClass1.L$2 = tab;
                                anonymousClass1.label = 2;
                                objPath = path(anonymousClass1);
                                if (objPath == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                link2 = link5;
                                webTab4 = tab;
                                objReopen = objPath;
                                path = (Path) objReopen;
                                if (path == null) {
                                    mutex2.unlock(null);
                                    return null;
                                }
                                targetId = link2.getTargetId();
                                if (targetId != null) {
                                    anonymousClass1.L$0 = link2;
                                    anonymousClass1.L$1 = mutex2;
                                    anonymousClass1.L$2 = webTab4;
                                    anonymousClass1.L$3 = path;
                                    anonymousClass1.label = 3;
                                    objReopen = reopen(path, targetId, anonymousClass1);
                                    if (objReopen == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    webTab2 = webTab4;
                                    path3 = path;
                                    cdpSession3 = (CdpSession) objReopen;
                                    path4 = path3;
                                    if (cdpSession3 == null) {
                                        path2 = path3;
                                    }
                                    cdpSession = cdpSession3;
                                    r7 = path4;
                                    if (cdpSession == null) {
                                        link2.setDegradedAt(SystemClock.elapsedRealtime());
                                        if (r7.getRoute() == Route.Relay) {
                                            anonymousClass1.L$0 = mutex2;
                                            anonymousClass1.L$1 = null;
                                            anonymousClass1.L$2 = null;
                                            anonymousClass1.L$3 = null;
                                            anonymousClass1.label = 5;
                                            if (invalidate(r7, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            mutex3 = mutex2;
                                            mutex2 = mutex3;
                                        }
                                        mutex2.unlock(null);
                                        return null;
                                    }
                                    link2.setSession(cdpSession);
                                    link2.setDegradedAt(0L);
                                    link2.setConfigured(null);
                                    link2.setMetricsSet(false);
                                    link2.setSessionScriptId(null);
                                    Result.Companion companion4 = Result.INSTANCE;
                                    anonymousClass1.L$0 = link2;
                                    anonymousClass1.L$1 = mutex2;
                                    anonymousClass1.L$2 = webTab2;
                                    anonymousClass1.L$3 = cdpSession;
                                    anonymousClass1.label = 6;
                                    if (configure(link2, cdpSession, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    webTab3 = webTab2;
                                    link3 = link2;
                                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                                    thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                                    if (thM9752exceptionOrNullimpl != null) {
                                        Log.w(TAG, "emulation on tab " + webTab3.getId() + ": " + thM9752exceptionOrNullimpl.getMessage());
                                    }
                                    if (!link3.getEverAttached()) {
                                        main = Dispatchers.getMain();
                                        webDevtools$attach$2$5 = new WebDevtools$attach$2$5(webTab3, null);
                                        anonymousClass1.L$0 = link3;
                                        anonymousClass1.L$1 = mutex2;
                                        anonymousClass1.L$2 = cdpSession;
                                        anonymousClass1.L$3 = null;
                                        anonymousClass1.label = 7;
                                        if (BuildersKt.withContext(main, webDevtools$attach$2$5, anonymousClass1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        cdpSession2 = cdpSession;
                                        mutex4 = mutex2;
                                        link4 = link3;
                                        mutex2 = mutex4;
                                        link3 = link4;
                                        cdpSession = cdpSession2;
                                    }
                                    link3.setEverAttached(true);
                                    watch(link3, cdpSession);
                                    mutex2.unlock(null);
                                    return cdpSession;
                                }
                                webTab2 = webTab4;
                                path2 = path;
                                anonymousClass1.L$0 = link2;
                                anonymousClass1.L$1 = mutex2;
                                anonymousClass1.L$2 = webTab2;
                                anonymousClass1.L$3 = path2;
                                anonymousClass1.label = 4;
                                objReopen = find(path2, link2, anonymousClass1);
                                path3 = path2;
                                if (objReopen == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                cdpSession3 = (CdpSession) objReopen;
                                path4 = path3;
                                cdpSession = cdpSession3;
                                r7 = path4;
                                if (cdpSession == null) {
                                    link2.setDegradedAt(SystemClock.elapsedRealtime());
                                    if (r7.getRoute() == Route.Relay) {
                                        anonymousClass1.L$0 = mutex2;
                                        anonymousClass1.L$1 = null;
                                        anonymousClass1.L$2 = null;
                                        anonymousClass1.L$3 = null;
                                        anonymousClass1.label = 5;
                                        if (invalidate(r7, anonymousClass1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        mutex3 = mutex2;
                                        mutex2 = mutex3;
                                    }
                                    mutex2.unlock(null);
                                    return null;
                                }
                                link2.setSession(cdpSession);
                                link2.setDegradedAt(0L);
                                link2.setConfigured(null);
                                link2.setMetricsSet(false);
                                link2.setSessionScriptId(null);
                                Result.Companion companion5 = Result.INSTANCE;
                                anonymousClass1.L$0 = link2;
                                anonymousClass1.L$1 = mutex2;
                                anonymousClass1.L$2 = webTab2;
                                anonymousClass1.L$3 = cdpSession;
                                anonymousClass1.label = 6;
                                if (configure(link2, cdpSession, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                webTab3 = webTab2;
                                link3 = link2;
                                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                                thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                                if (thM9752exceptionOrNullimpl != null) {
                                    Log.w(TAG, "emulation on tab " + webTab3.getId() + ": " + thM9752exceptionOrNullimpl.getMessage());
                                }
                                if (!link3.getEverAttached()) {
                                    main = Dispatchers.getMain();
                                    webDevtools$attach$2$5 = new WebDevtools$attach$2$5(webTab3, null);
                                    anonymousClass1.L$0 = link3;
                                    anonymousClass1.L$1 = mutex2;
                                    anonymousClass1.L$2 = cdpSession;
                                    anonymousClass1.L$3 = null;
                                    anonymousClass1.label = 7;
                                    if (BuildersKt.withContext(main, webDevtools$attach$2$5, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    cdpSession2 = cdpSession;
                                    mutex4 = mutex2;
                                    link4 = link3;
                                    mutex2 = mutex4;
                                    link3 = link4;
                                    cdpSession = cdpSession2;
                                }
                                link3.setEverAttached(true);
                                watch(link3, cdpSession);
                                mutex2.unlock(null);
                                return cdpSession;
                            }
                            mutex2.unlock(null);
                            return null;
                        case 2:
                            webTab4 = (WebTab) anonymousClass1.L$2;
                            mutex2 = (Mutex) anonymousClass1.L$1;
                            Link link7 = (Link) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(objReopen);
                            link2 = link7;
                            path = (Path) objReopen;
                            if (path == null) {
                                mutex2.unlock(null);
                                return null;
                            }
                            targetId = link2.getTargetId();
                            if (targetId != null) {
                                anonymousClass1.L$0 = link2;
                                anonymousClass1.L$1 = mutex2;
                                anonymousClass1.L$2 = webTab4;
                                anonymousClass1.L$3 = path;
                                anonymousClass1.label = 3;
                                objReopen = reopen(path, targetId, anonymousClass1);
                                if (objReopen == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                webTab2 = webTab4;
                                path3 = path;
                                cdpSession3 = (CdpSession) objReopen;
                                path4 = path3;
                                if (cdpSession3 == null) {
                                    path2 = path3;
                                }
                                cdpSession = cdpSession3;
                                r7 = path4;
                                if (cdpSession == null) {
                                    link2.setDegradedAt(SystemClock.elapsedRealtime());
                                    if (r7.getRoute() == Route.Relay) {
                                        anonymousClass1.L$0 = mutex2;
                                        anonymousClass1.L$1 = null;
                                        anonymousClass1.L$2 = null;
                                        anonymousClass1.L$3 = null;
                                        anonymousClass1.label = 5;
                                        if (invalidate(r7, anonymousClass1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        mutex3 = mutex2;
                                        mutex2 = mutex3;
                                    }
                                    mutex2.unlock(null);
                                    return null;
                                }
                                link2.setSession(cdpSession);
                                link2.setDegradedAt(0L);
                                link2.setConfigured(null);
                                link2.setMetricsSet(false);
                                link2.setSessionScriptId(null);
                                Result.Companion companion6 = Result.INSTANCE;
                                anonymousClass1.L$0 = link2;
                                anonymousClass1.L$1 = mutex2;
                                anonymousClass1.L$2 = webTab2;
                                anonymousClass1.L$3 = cdpSession;
                                anonymousClass1.label = 6;
                                if (configure(link2, cdpSession, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                webTab3 = webTab2;
                                link3 = link2;
                                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                                thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                                if (thM9752exceptionOrNullimpl != null) {
                                    Log.w(TAG, "emulation on tab " + webTab3.getId() + ": " + thM9752exceptionOrNullimpl.getMessage());
                                }
                                if (!link3.getEverAttached()) {
                                    main = Dispatchers.getMain();
                                    webDevtools$attach$2$5 = new WebDevtools$attach$2$5(webTab3, null);
                                    anonymousClass1.L$0 = link3;
                                    anonymousClass1.L$1 = mutex2;
                                    anonymousClass1.L$2 = cdpSession;
                                    anonymousClass1.L$3 = null;
                                    anonymousClass1.label = 7;
                                    if (BuildersKt.withContext(main, webDevtools$attach$2$5, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    cdpSession2 = cdpSession;
                                    mutex4 = mutex2;
                                    link4 = link3;
                                    mutex2 = mutex4;
                                    link3 = link4;
                                    cdpSession = cdpSession2;
                                }
                                link3.setEverAttached(true);
                                watch(link3, cdpSession);
                                mutex2.unlock(null);
                                return cdpSession;
                            }
                            webTab2 = webTab4;
                            path2 = path;
                            anonymousClass1.L$0 = link2;
                            anonymousClass1.L$1 = mutex2;
                            anonymousClass1.L$2 = webTab2;
                            anonymousClass1.L$3 = path2;
                            anonymousClass1.label = 4;
                            objReopen = find(path2, link2, anonymousClass1);
                            path3 = path2;
                            if (objReopen == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            cdpSession3 = (CdpSession) objReopen;
                            path4 = path3;
                            cdpSession = cdpSession3;
                            r7 = path4;
                            if (cdpSession == null) {
                                link2.setDegradedAt(SystemClock.elapsedRealtime());
                                if (r7.getRoute() == Route.Relay) {
                                    anonymousClass1.L$0 = mutex2;
                                    anonymousClass1.L$1 = null;
                                    anonymousClass1.L$2 = null;
                                    anonymousClass1.L$3 = null;
                                    anonymousClass1.label = 5;
                                    if (invalidate(r7, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutex3 = mutex2;
                                    mutex2 = mutex3;
                                }
                                mutex2.unlock(null);
                                return null;
                            }
                            link2.setSession(cdpSession);
                            link2.setDegradedAt(0L);
                            link2.setConfigured(null);
                            link2.setMetricsSet(false);
                            link2.setSessionScriptId(null);
                            Result.Companion companion7 = Result.INSTANCE;
                            anonymousClass1.L$0 = link2;
                            anonymousClass1.L$1 = mutex2;
                            anonymousClass1.L$2 = webTab2;
                            anonymousClass1.L$3 = cdpSession;
                            anonymousClass1.label = 6;
                            if (configure(link2, cdpSession, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            webTab3 = webTab2;
                            link3 = link2;
                            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                            thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                            if (thM9752exceptionOrNullimpl != null) {
                                Log.w(TAG, "emulation on tab " + webTab3.getId() + ": " + thM9752exceptionOrNullimpl.getMessage());
                            }
                            if (!link3.getEverAttached()) {
                                main = Dispatchers.getMain();
                                webDevtools$attach$2$5 = new WebDevtools$attach$2$5(webTab3, null);
                                anonymousClass1.L$0 = link3;
                                anonymousClass1.L$1 = mutex2;
                                anonymousClass1.L$2 = cdpSession;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.label = 7;
                                if (BuildersKt.withContext(main, webDevtools$attach$2$5, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                cdpSession2 = cdpSession;
                                mutex4 = mutex2;
                                link4 = link3;
                                mutex2 = mutex4;
                                link3 = link4;
                                cdpSession = cdpSession2;
                            }
                            link3.setEverAttached(true);
                            watch(link3, cdpSession);
                            mutex2.unlock(null);
                            return cdpSession;
                        case 3:
                            Path path5 = (Path) anonymousClass1.L$3;
                            WebTab webTab5 = (WebTab) anonymousClass1.L$2;
                            Mutex mutex7 = (Mutex) anonymousClass1.L$1;
                            link2 = (Link) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(objReopen);
                            webTab2 = webTab5;
                            mutex2 = mutex7;
                            path3 = path5;
                            cdpSession3 = (CdpSession) objReopen;
                            path4 = path3;
                            if (cdpSession3 == null) {
                                path2 = path3;
                                anonymousClass1.L$0 = link2;
                                anonymousClass1.L$1 = mutex2;
                                anonymousClass1.L$2 = webTab2;
                                anonymousClass1.L$3 = path2;
                                anonymousClass1.label = 4;
                                objReopen = find(path2, link2, anonymousClass1);
                                path3 = path2;
                                if (objReopen == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                cdpSession3 = (CdpSession) objReopen;
                                path4 = path3;
                                break;
                            }
                            cdpSession = cdpSession3;
                            r7 = path4;
                            if (cdpSession == null) {
                                link2.setDegradedAt(SystemClock.elapsedRealtime());
                                if (r7.getRoute() == Route.Relay) {
                                    anonymousClass1.L$0 = mutex2;
                                    anonymousClass1.L$1 = null;
                                    anonymousClass1.L$2 = null;
                                    anonymousClass1.L$3 = null;
                                    anonymousClass1.label = 5;
                                    if (invalidate(r7, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutex3 = mutex2;
                                    mutex2 = mutex3;
                                }
                                mutex2.unlock(null);
                                return null;
                            }
                            link2.setSession(cdpSession);
                            link2.setDegradedAt(0L);
                            link2.setConfigured(null);
                            link2.setMetricsSet(false);
                            link2.setSessionScriptId(null);
                            Result.Companion companion8 = Result.INSTANCE;
                            anonymousClass1.L$0 = link2;
                            anonymousClass1.L$1 = mutex2;
                            anonymousClass1.L$2 = webTab2;
                            anonymousClass1.L$3 = cdpSession;
                            anonymousClass1.label = 6;
                            if (configure(link2, cdpSession, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            webTab3 = webTab2;
                            link3 = link2;
                            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                            thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                            if (thM9752exceptionOrNullimpl != null) {
                                Log.w(TAG, "emulation on tab " + webTab3.getId() + ": " + thM9752exceptionOrNullimpl.getMessage());
                            }
                            if (!link3.getEverAttached()) {
                                main = Dispatchers.getMain();
                                webDevtools$attach$2$5 = new WebDevtools$attach$2$5(webTab3, null);
                                anonymousClass1.L$0 = link3;
                                anonymousClass1.L$1 = mutex2;
                                anonymousClass1.L$2 = cdpSession;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.label = 7;
                                if (BuildersKt.withContext(main, webDevtools$attach$2$5, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                cdpSession2 = cdpSession;
                                mutex4 = mutex2;
                                link4 = link3;
                                mutex2 = mutex4;
                                link3 = link4;
                                cdpSession = cdpSession2;
                            }
                            link3.setEverAttached(true);
                            watch(link3, cdpSession);
                            mutex2.unlock(null);
                            return cdpSession;
                        case 4:
                            Path path6 = (Path) anonymousClass1.L$3;
                            WebTab webTab6 = (WebTab) anonymousClass1.L$2;
                            Mutex mutex8 = (Mutex) anonymousClass1.L$1;
                            link2 = (Link) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(objReopen);
                            webTab2 = webTab6;
                            mutex2 = mutex8;
                            path3 = path6;
                            cdpSession3 = (CdpSession) objReopen;
                            path4 = path3;
                            cdpSession = cdpSession3;
                            r7 = path4;
                            if (cdpSession == null) {
                                link2.setDegradedAt(SystemClock.elapsedRealtime());
                                if (r7.getRoute() == Route.Relay) {
                                    anonymousClass1.L$0 = mutex2;
                                    anonymousClass1.L$1 = null;
                                    anonymousClass1.L$2 = null;
                                    anonymousClass1.L$3 = null;
                                    anonymousClass1.label = 5;
                                    if (invalidate(r7, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutex3 = mutex2;
                                    mutex2 = mutex3;
                                }
                                mutex2.unlock(null);
                                return null;
                            }
                            link2.setSession(cdpSession);
                            link2.setDegradedAt(0L);
                            link2.setConfigured(null);
                            link2.setMetricsSet(false);
                            link2.setSessionScriptId(null);
                            Result.Companion companion9 = Result.INSTANCE;
                            anonymousClass1.L$0 = link2;
                            anonymousClass1.L$1 = mutex2;
                            anonymousClass1.L$2 = webTab2;
                            anonymousClass1.L$3 = cdpSession;
                            anonymousClass1.label = 6;
                            if (configure(link2, cdpSession, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            webTab3 = webTab2;
                            link3 = link2;
                            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                            thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                            if (thM9752exceptionOrNullimpl != null) {
                                Log.w(TAG, "emulation on tab " + webTab3.getId() + ": " + thM9752exceptionOrNullimpl.getMessage());
                            }
                            if (!link3.getEverAttached()) {
                                main = Dispatchers.getMain();
                                webDevtools$attach$2$5 = new WebDevtools$attach$2$5(webTab3, null);
                                anonymousClass1.L$0 = link3;
                                anonymousClass1.L$1 = mutex2;
                                anonymousClass1.L$2 = cdpSession;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.label = 7;
                                if (BuildersKt.withContext(main, webDevtools$attach$2$5, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                cdpSession2 = cdpSession;
                                mutex4 = mutex2;
                                link4 = link3;
                                mutex2 = mutex4;
                                link3 = link4;
                                cdpSession = cdpSession2;
                            }
                            link3.setEverAttached(true);
                            watch(link3, cdpSession);
                            mutex2.unlock(null);
                            return cdpSession;
                        case 5:
                            mutex3 = (Mutex) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(objReopen);
                            mutex2 = mutex3;
                            mutex2.unlock(null);
                            return null;
                        case 6:
                            cdpSession = (CdpSession) anonymousClass1.L$3;
                            webTab3 = (WebTab) anonymousClass1.L$2;
                            mutex2 = (Mutex) anonymousClass1.L$1;
                            link3 = (Link) anonymousClass1.L$0;
                            try {
                                ResultKt.throwOnFailure(objReopen);
                                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                                break;
                            } catch (Throwable th3) {
                                th = th3;
                                Mutex mutex9 = mutex2;
                                Throwable th4 = th;
                                CdpSession cdpSession5 = cdpSession;
                                Result.Companion companion10 = Result.INSTANCE;
                                cdpSession = cdpSession5;
                                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th4));
                                mutex2 = mutex9;
                            }
                            thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                            if (thM9752exceptionOrNullimpl != null) {
                                Log.w(TAG, "emulation on tab " + webTab3.getId() + ": " + thM9752exceptionOrNullimpl.getMessage());
                            }
                            if (!link3.getEverAttached()) {
                                main = Dispatchers.getMain();
                                webDevtools$attach$2$5 = new WebDevtools$attach$2$5(webTab3, null);
                                anonymousClass1.L$0 = link3;
                                anonymousClass1.L$1 = mutex2;
                                anonymousClass1.L$2 = cdpSession;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.label = 7;
                                if (BuildersKt.withContext(main, webDevtools$attach$2$5, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                cdpSession2 = cdpSession;
                                mutex4 = mutex2;
                                link4 = link3;
                                mutex2 = mutex4;
                                link3 = link4;
                                cdpSession = cdpSession2;
                            }
                            link3.setEverAttached(true);
                            watch(link3, cdpSession);
                            mutex2.unlock(null);
                            return cdpSession;
                        case 7:
                            cdpSession2 = (CdpSession) anonymousClass1.L$2;
                            mutex4 = (Mutex) anonymousClass1.L$1;
                            link4 = (Link) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(objReopen);
                            mutex2 = mutex4;
                            link3 = link4;
                            cdpSession = cdpSession2;
                            link3.setEverAttached(true);
                            watch(link3, cdpSession);
                            mutex2.unlock(null);
                            return cdpSession;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th5) {
                    th = th5;
                    r3.unlock(null);
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                r3 = obj2;
                r3.unlock(null);
                throw th;
            }
        } catch (CancellationException e4) {
            throw e4;
        } catch (Exception e5) {
            e = e5;
            webTab2 = webTab;
            mutex2 = mutex;
            r6 = i;
        } catch (Throwable th7) {
            th = th7;
            r3 = obj;
            r3.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:107:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0364  */
    /* JADX WARN: Code duplicated, block: B:96:0x03a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x03a5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x03b9 -> B:105:0x03c3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x03a5 -> B:170:0x03aa). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object configure(com.wangzan101.mika.cap.web.cdp.WebDevtools.Link r33, com.wangzan101.mika.core.cap.web.cdp.CdpSession r34, kotlin.coroutines.Continuation<? super kotlin.Unit> r35) {
        /*
            Method dump skipped, instruction units count: 1510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.cdp.WebDevtools.configure(com.wangzan101.mika.cap.web.cdp.WebDevtools$Link, com.wangzan101.mika.core.cap.web.cdp.CdpSession, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$configure$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools$configure$4", f = "WebDevtools.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11554 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Pair<? extends Integer, ? extends Integer>, ? extends Integer>>, Object> {
        final /* synthetic */ Link $link;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11554(Link link, Continuation<? super C11554> continuation) {
            super(2, continuation);
            this.$link = link;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11554(this.$link, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Pair<? extends Integer, ? extends Integer>, ? extends Integer>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<Pair<Integer, Integer>, Integer>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Pair<Integer, Integer>, Integer>> continuation) {
            return ((C11554) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
            int height;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WebView view = this.$link.getTab().getView();
            if (view.getWidth() <= 0 || view.getHeight() <= 0) {
                numBoxInt = Boxing.boxInt(1280);
                height = 800;
            } else {
                numBoxInt = Boxing.boxInt(view.getWidth());
                height = view.getHeight();
            }
            Pair pair = TuplesKt.to(numBoxInt, Boxing.boxInt(height));
            Display display = view.getDisplay();
            return TuplesKt.to(pair, Boxing.boxInt(display != null ? display.getDisplayId() : -1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x0102  */
    /* JADX WARN: Code duplicated, block: B:41:0x0115 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0116  */
    /* JADX WARN: Code duplicated, block: B:45:0x0122  */
    /* JADX WARN: Code duplicated, block: B:51:0x0145 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0146  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0146 -> B:53:0x0148). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object baseDpr(com.wangzan101.mika.cap.web.cdp.WebDevtools.Link r21, com.wangzan101.mika.core.cap.web.cdp.CdpSession r22, int r23, kotlin.coroutines.Continuation<? super java.lang.Double> r24) {
        /*
            Method dump skipped, instruction units count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.cdp.WebDevtools.baseDpr(com.wangzan101.mika.cap.web.cdp.WebDevtools$Link, com.wangzan101.mika.core.cap.web.cdp.CdpSession, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$baseDpr$4, reason: invalid class name */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools$baseDpr$4", f = "WebDevtools.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Double>, Object> {
        final /* synthetic */ Link $link;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Link link, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$link = link;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$link, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Double> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxDouble(this.$link.getTab().getView().getResources().getDisplayMetrics().density);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object readDpr(CdpSession cdpSession, Continuation<? super Double> continuation) {
        C11661 c11661;
        Object objM9749constructorimpl;
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        if (continuation instanceof C11661) {
            c11661 = (C11661) continuation;
            if ((c11661.label & Integer.MIN_VALUE) != 0) {
                c11661.label -= Integer.MIN_VALUE;
            } else {
                c11661 = new C11661(continuation);
            }
        } else {
            c11661 = new C11661(continuation);
        }
        C11661 c11662 = c11661;
        Object objEvaluate = c11662.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11662.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objEvaluate);
                Result.Companion companion = Result.INSTANCE;
                WebDevtools webDevtools = this;
                c11662.label = 1;
                objEvaluate = CdpCommandsKt.evaluate(cdpSession, "devicePixelRatio", (14 & 2) != 0 ? null : null, (14 & 4) != 0, (14 & 8) != 0, (14 & 16) != 0 ? 30000L : 3000L, c11662);
                if (objEvaluate == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objEvaluate);
            }
            JsonElement jsonElement = (JsonElement) ((JsonObject) objEvaluate).get((Object) "value");
            objM9749constructorimpl = Result.m9749constructorimpl((jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) ? null : Boxing.boxDouble(Double.parseDouble(contentOrNull)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            return null;
        }
        return objM9749constructorimpl;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$watch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools$watch$1", f = "WebDevtools.kt", i = {1, 2}, l = {478, 483, 484}, m = "invokeSuspend", n = {"tab", "tab"}, s = {"L$0", "L$0"})
    static final class C11691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Link $link;
        final /* synthetic */ CdpSession $s;
        Object L$0;
        int label;
        final /* synthetic */ WebDevtools this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11691(CdpSession cdpSession, Link link, WebDevtools webDevtools, Continuation<? super C11691> continuation) {
            super(2, continuation);
            this.$s = cdpSession;
            this.$link = link;
            this.this$0 = webDevtools;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11691(this.$s, this.$link, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$watch$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WebDevtools.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools$watch$1$1", f = "WebDevtools.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01771 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            /* synthetic */ boolean Z$0;
            int label;

            C01771(Continuation<? super C01771> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01771 c01771 = new C01771(continuation);
                c01771.Z$0 = ((Boolean) obj).booleanValue();
                return c01771;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
                return ((C01771) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.Z$0);
            }
        }

        /* JADX WARN: Code duplicated, block: B:29:0x009f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:32:0x00a5  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            WebTab tab;
            Object objAttach;
            WebTab webTab;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.first(this.$s.getClosed(), new C01771(null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    WebTab webTab2 = (WebTab) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    tab = webTab2;
                    this.L$0 = tab;
                    this.label = 3;
                    objAttach = this.this$0.attach(this.$link, this);
                    if (objAttach == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    WebTab webTab3 = tab;
                    obj = objAttach;
                    webTab = webTab3;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    webTab = (WebTab) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (obj == null) {
                    Log.w(WebDevtools.TAG, "tab " + webTab.getId() + " lost its devtools session and could not reconnect: degraded");
                }
                return Unit.INSTANCE;
            }
            tab = this.$link.getTab();
            if (this.this$0.links.get(tab) != this.$link || tab.getDestroyed() || tab.getCrashed() || this.$link.getSession() != this.$s) {
                return Unit.INSTANCE;
            }
            this.$link.setSession(null);
            this.L$0 = tab;
            this.label = 2;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.L$0 = tab;
            this.label = 3;
            objAttach = this.this$0.attach(this.$link, this);
            if (objAttach == coroutine_suspended) {
                return coroutine_suspended;
            }
            WebTab webTab4 = tab;
            obj = objAttach;
            webTab = webTab4;
            if (obj == null) {
                Log.w(WebDevtools.TAG, "tab " + webTab.getId() + " lost its devtools session and could not reconnect: degraded");
            }
            return Unit.INSTANCE;
        }
    }

    private final void watch(Link link, CdpSession s) {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C11691(s, link, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object reopen(Path path, String str, Continuation<? super CdpSession> continuation) {
        C11671 c11671;
        Object next;
        String webSocketDebuggerUrl;
        if (continuation instanceof C11671) {
            c11671 = (C11671) continuation;
            if ((c11671.label & Integer.MIN_VALUE) != 0) {
                c11671.label -= Integer.MIN_VALUE;
            } else {
                c11671 = new C11671(continuation);
            }
        } else {
            c11671 = new C11671(continuation);
        }
        Object objList$default = c11671.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11671.label;
        if (i != 0) {
            if (i == 1) {
                str = (String) c11671.L$1;
                path = (Path) c11671.L$0;
                ResultKt.throwOnFailure(objList$default);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objList$default);
            }
        }
        ResultKt.throwOnFailure(objList$default);
        CdpDiscovery cdpDiscovery = CdpDiscovery.INSTANCE;
        CdpTransport transport = path.getTransport();
        String socketName = getSocketName();
        c11671.L$0 = path;
        c11671.L$1 = str;
        c11671.label = 1;
        objList$default = CdpDiscovery.list$default(cdpDiscovery, transport, socketName, null, 3000L, c11671, 4, null);
        if (objList$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        Iterator it = ((Iterable) objList$default).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((CdpTargetInfo) next).getId(), str));
        CdpTargetInfo cdpTargetInfo = (CdpTargetInfo) next;
        if (cdpTargetInfo == null || (webSocketDebuggerUrl = cdpTargetInfo.getWebSocketDebuggerUrl()) == null) {
            return null;
        }
        c11671.L$0 = null;
        c11671.L$1 = null;
        c11671.label = 2;
        objList$default = connect(path, webSocketDebuggerUrl, c11671);
        return objList$default == coroutine_suspended ? coroutine_suspended : objList$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:52:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x01fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:58:0x0208  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0208 -> B:50:0x01d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x023a -> B:63:0x0244). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object find(com.wangzan101.mika.cap.web.cdp.WebDevtools.Path r26, com.wangzan101.mika.cap.web.cdp.WebDevtools.Link r27, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.cap.web.cdp.CdpSession> r28) {
        /*
            Method dump skipped, instruction units count: 800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.cdp.WebDevtools.find(com.wangzan101.mika.cap.web.cdp.WebDevtools$Path, com.wangzan101.mika.cap.web.cdp.WebDevtools$Link, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object connect(Path path, String str, Continuation<? super CdpSession> continuation) {
        C11561 c11561;
        Path path2;
        if (continuation instanceof C11561) {
            c11561 = (C11561) continuation;
            if ((c11561.label & Integer.MIN_VALUE) != 0) {
                c11561.label -= Integer.MIN_VALUE;
            } else {
                c11561 = new C11561(continuation);
            }
        } else {
            c11561 = new C11561(continuation);
        }
        C11561 c11562 = c11561;
        Object objConnect = c11562.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11562.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Path path3 = (Path) c11562.L$0;
                try {
                    ResultKt.throwOnFailure(objConnect);
                    path2 = path3;
                    return (CdpSession) objConnect;
                } catch (Exception e) {
                    e = e;
                    path2 = path3;
                    Log.w(TAG, "devtools connect via " + path2.getRoute() + ": " + e.getMessage());
                    return null;
                }
            }
            ResultKt.throwOnFailure(objConnect);
            try {
                CdpSession.Companion companion = CdpSession.INSTANCE;
                CdpTransport transport = path.getTransport();
                String socketName = getSocketName();
                String strWebSocketPath = CdpDiscovery.INSTANCE.webSocketPath(str);
                path2 = path;
                try {
                    c11562.L$0 = path2;
                    c11562.label = 1;
                    objConnect = companion.connect(transport, socketName, strWebSocketPath, (56 & 8) != 0 ? "localhost" : null, (56 & 16) != 0 ? 67108864 : 0, (56 & 32) != 0 ? 1024 : 0, (56 & 64) != 0 ? 5000L : 2000L, c11562);
                    if (objConnect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (CdpSession) objConnect;
                } catch (Exception e2) {
                    e = e2;
                    Log.w(TAG, "devtools connect via " + path2.getRoute() + ": " + e.getMessage());
                    return null;
                }
            } catch (Exception e3) {
                e = e3;
                path2 = path;
                Log.w(TAG, "devtools connect via " + path2.getRoute() + ": " + e.getMessage());
                return null;
            }
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object mark(WebTab webTab, String str, Continuation<? super Boolean> continuation) {
        C11591 c11591;
        CompletableDeferred completableDeferred;
        Boolean bool;
        boolean zBooleanValue;
        if (continuation instanceof C11591) {
            c11591 = (C11591) continuation;
            if ((c11591.label & Integer.MIN_VALUE) != 0) {
                c11591.label -= Integer.MIN_VALUE;
            } else {
                c11591 = new C11591(continuation);
            }
        } else {
            c11591 = new C11591(continuation);
        }
        Object objWithTimeoutOrNull = c11591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11591.label;
        if (i != 0) {
            if (i == 1) {
                completableDeferred = (CompletableDeferred) c11591.L$0;
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            }
            bool = (Boolean) objWithTimeoutOrNull;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        ResultKt.throwOnFailure(objWithTimeoutOrNull);
        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        MainCoroutineDispatcher main = Dispatchers.getMain();
        C11602 c11602 = new C11602(webTab, completableDeferredCompletableDeferred$default, str, null);
        c11591.L$0 = completableDeferredCompletableDeferred$default;
        c11591.label = 1;
        if (BuildersKt.withContext(main, c11602, c11591) == coroutine_suspended) {
            return coroutine_suspended;
        }
        completableDeferred = completableDeferredCompletableDeferred$default;
        C11613 c11613 = new C11613(completableDeferred, null);
        c11591.L$0 = null;
        c11591.label = 2;
        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(2000L, c11613, c11591);
        if (objWithTimeoutOrNull == coroutine_suspended) {
            return coroutine_suspended;
        }
        bool = (Boolean) objWithTimeoutOrNull;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$mark$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools$mark$2", f = "WebDevtools.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11602 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        final /* synthetic */ CompletableDeferred<Boolean> $done;
        final /* synthetic */ String $marker;
        final /* synthetic */ WebTab $tab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11602(WebTab webTab, CompletableDeferred<Boolean> completableDeferred, String str, Continuation<? super C11602> continuation) {
            super(2, continuation);
            this.$tab = webTab;
            this.$done = completableDeferred;
            this.$marker = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11602(this.$tab, this.$done, this.$marker, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((C11602) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$tab.getDestroyed()) {
                return Boxing.boxBoolean(this.$done.complete(Boxing.boxBoolean(false)));
            }
            WebView view = this.$tab.getView();
            String strMarkScript = TargetMatch.INSTANCE.markScript(this.$marker);
            final CompletableDeferred<Boolean> completableDeferred = this.$done;
            view.evaluateJavascript(strMarkScript, new ValueCallback() { // from class: com.wangzan101.mika.cap.web.cdp.WebDevtools$mark$2$$ExternalSyntheticLambda0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj2) {
                    WebDevtools.C11602.invokeSuspend$lambda$0(completableDeferred, (String) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(CompletableDeferred completableDeferred, String str) {
            completableDeferred.complete(true);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.WebDevtools$mark$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.WebDevtools$mark$3", f = "WebDevtools.kt", i = {}, l = {536}, m = "invokeSuspend", n = {}, s = {})
    static final class C11613 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ CompletableDeferred<Boolean> $done;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11613(CompletableDeferred<Boolean> completableDeferred, Continuation<? super C11613> continuation) {
            super(2, continuation);
            this.$done = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11613(this.$done, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C11613) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$done.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:52:0x00c1 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #1 {all -> 0x0056, blocks: (B:21:0x0051, B:50:0x00b9, B:52:0x00c1, B:56:0x00d6), top: B:90:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6 A[Catch: all -> 0x0056, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0056, blocks: (B:21:0x0051, B:50:0x00b9, B:52:0x00c1, B:56:0x00d6), top: B:90:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e9 A[Catch: all -> 0x0154, TryCatch #0 {all -> 0x0154, blocks: (B:58:0x00e1, B:62:0x00e9, B:64:0x00f6, B:66:0x00fe, B:69:0x0108, B:71:0x010c, B:29:0x0073, B:31:0x0079, B:34:0x0083, B:37:0x0089, B:41:0x0093, B:44:0x0099, B:46:0x009d), top: B:89:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x010c A[Catch: all -> 0x0154, TRY_LEAVE, TryCatch #0 {all -> 0x0154, blocks: (B:58:0x00e1, B:62:0x00e9, B:64:0x00f6, B:66:0x00fe, B:69:0x0108, B:71:0x010c, B:29:0x0073, B:31:0x0079, B:34:0x0083, B:37:0x0089, B:41:0x0093, B:44:0x0099, B:46:0x009d), top: B:89:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0122 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x0123  */
    /* JADX WARN: Code duplicated, block: B:77:0x012f A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #2 {all -> 0x003a, blocks: (B:14:0x0035, B:75:0x0127, B:77:0x012f, B:80:0x0142, B:82:0x014a), top: B:91:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:80:0x0142 A[Catch: all -> 0x003a, TRY_ENTER, TryCatch #2 {all -> 0x003a, blocks: (B:14:0x0035, B:75:0x0127, B:77:0x012f, B:80:0x0142, B:82:0x014a), top: B:91:0x0035 }] */
    public final Object path(Continuation<? super Path> continuation) throws Throwable {
        C11641 c11641;
        Mutex mutex;
        Mutex mutex2;
        Route route;
        Mutex mutex3;
        Route route2;
        CdpTransport cdpTransport;
        Function1<String, ParcelFileDescriptor> function1;
        CdpTransport relayTransport;
        Object objProbe;
        CdpTransport cdpTransport2;
        if (continuation instanceof C11641) {
            c11641 = (C11641) continuation;
            if ((c11641.label & Integer.MIN_VALUE) != 0) {
                c11641.label -= Integer.MIN_VALUE;
            } else {
                c11641 = new C11641(continuation);
            }
        } else {
            c11641 = new C11641(continuation);
        }
        Object obj = c11641.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11641.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.pathLock;
                c11641.L$0 = mutex;
                c11641.label = 1;
                if (mutex.lock(null, c11641) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        cdpTransport = (DirectTransport) c11641.L$2;
                        route2 = (Route) c11641.L$1;
                        mutex3 = (Mutex) c11641.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            if (((Boolean) obj).booleanValue()) {
                                Path pathPublish = publish(new Path(Route.Direct, cdpTransport), Route.Direct);
                                mutex3.unlock(null);
                                return pathPublish;
                            }
                            if (route2 == null) {
                                this.directFailed = true;
                                Log.i(TAG, "direct devtools connection refused; trying the phone helper");
                            }
                            route = route2;
                            mutex = mutex3;
                            if (route != Route.Relay || route == null) {
                                if (route != null && SystemClock.elapsedRealtime() - this.relayFailedAt < 15000 && this.relayFailedAt != 0) {
                                    Path pathPublish2 = publish(null, Route.None);
                                    mutex.unlock(null);
                                    return pathPublish2;
                                }
                                function1 = this.relay;
                                if (function1 != null) {
                                    relayTransport = new RelayTransport(function1);
                                    c11641.L$0 = mutex;
                                    c11641.L$1 = relayTransport;
                                    c11641.L$2 = null;
                                    c11641.label = 3;
                                    objProbe = probe(relayTransport, c11641);
                                    if (objProbe == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    cdpTransport2 = relayTransport;
                                    mutex2 = mutex;
                                    obj = objProbe;
                                    if (((Boolean) obj).booleanValue()) {
                                        Path pathPublish3 = publish(new Path(Route.Relay, cdpTransport2), Route.Relay);
                                        mutex2.unlock(null);
                                        return pathPublish3;
                                    }
                                    this.relayFailedAt = SystemClock.elapsedRealtime();
                                }
                                Path pathPublish4 = publish(null, Route.None);
                                mutex2.unlock(null);
                                return pathPublish4;
                            }
                            mutex2 = mutex;
                            Path pathPublish5 = publish(null, Route.None);
                            mutex2.unlock(null);
                            return pathPublish5;
                        } catch (Throwable th) {
                            th = th;
                            mutex2 = mutex3;
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        cdpTransport2 = (RelayTransport) c11641.L$1;
                        mutex2 = (Mutex) c11641.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            if (((Boolean) obj).booleanValue()) {
                                Path pathPublish6 = publish(new Path(Route.Relay, cdpTransport2), Route.Relay);
                                mutex2.unlock(null);
                                return pathPublish6;
                            }
                            this.relayFailedAt = SystemClock.elapsedRealtime();
                            Path pathPublish7 = publish(null, Route.None);
                            mutex2.unlock(null);
                            return pathPublish7;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    mutex2.unlock(null);
                    throw th;
                }
                Mutex mutex4 = (Mutex) c11641.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex4;
            }
            route = this.forceRoute;
            if (route == Route.None) {
                Path pathPublish8 = publish(null, Route.None);
                mutex.unlock(null);
                return pathPublish8;
            }
            Path path = this.path;
            if (path != null && (route == null || path.getRoute() == route)) {
                mutex.unlock(null);
                return path;
            }
            if (route == Route.Direct || (route == null && !this.directFailed)) {
                CdpTransport directTransport = new DirectTransport();
                c11641.L$0 = mutex;
                c11641.L$1 = route;
                c11641.L$2 = directTransport;
                c11641.label = 2;
                Object objProbe2 = probe(directTransport, c11641);
                if (objProbe2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex3 = mutex;
                obj = objProbe2;
                route2 = route;
                cdpTransport = directTransport;
                if (((Boolean) obj).booleanValue()) {
                    Path pathPublish9 = publish(new Path(Route.Direct, cdpTransport), Route.Direct);
                    mutex3.unlock(null);
                    return pathPublish9;
                }
                if (route2 == null) {
                    this.directFailed = true;
                    Log.i(TAG, "direct devtools connection refused; trying the phone helper");
                }
                route = route2;
                mutex = mutex3;
                if (route != Route.Relay) {
                    if (route != null) {
                    }
                    function1 = this.relay;
                    if (function1 != null) {
                        relayTransport = new RelayTransport(function1);
                        c11641.L$0 = mutex;
                        c11641.L$1 = relayTransport;
                        c11641.L$2 = null;
                        c11641.label = 3;
                        objProbe = probe(relayTransport, c11641);
                        if (objProbe == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        cdpTransport2 = relayTransport;
                        mutex2 = mutex;
                        obj = objProbe;
                        if (((Boolean) obj).booleanValue()) {
                            Path pathPublish10 = publish(new Path(Route.Relay, cdpTransport2), Route.Relay);
                            mutex2.unlock(null);
                            return pathPublish10;
                        }
                        this.relayFailedAt = SystemClock.elapsedRealtime();
                    }
                } else {
                    if (route != null) {
                    }
                    function1 = this.relay;
                    if (function1 != null) {
                        relayTransport = new RelayTransport(function1);
                        c11641.L$0 = mutex;
                        c11641.L$1 = relayTransport;
                        c11641.L$2 = null;
                        c11641.label = 3;
                        objProbe = probe(relayTransport, c11641);
                        if (objProbe == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        cdpTransport2 = relayTransport;
                        mutex2 = mutex;
                        obj = objProbe;
                        if (((Boolean) obj).booleanValue()) {
                            Path pathPublish11 = publish(new Path(Route.Relay, cdpTransport2), Route.Relay);
                            mutex2.unlock(null);
                            return pathPublish11;
                        }
                        this.relayFailedAt = SystemClock.elapsedRealtime();
                    }
                }
                mutex2 = mutex;
            } else {
                if (route != Route.Relay) {
                    if (route != null) {
                    }
                    function1 = this.relay;
                    if (function1 != null) {
                        relayTransport = new RelayTransport(function1);
                        c11641.L$0 = mutex;
                        c11641.L$1 = relayTransport;
                        c11641.L$2 = null;
                        c11641.label = 3;
                        objProbe = probe(relayTransport, c11641);
                        if (objProbe == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        cdpTransport2 = relayTransport;
                        mutex2 = mutex;
                        obj = objProbe;
                        if (((Boolean) obj).booleanValue()) {
                            Path pathPublish12 = publish(new Path(Route.Relay, cdpTransport2), Route.Relay);
                            mutex2.unlock(null);
                            return pathPublish12;
                        }
                        this.relayFailedAt = SystemClock.elapsedRealtime();
                    }
                } else {
                    if (route != null) {
                    }
                    function1 = this.relay;
                    if (function1 != null) {
                        relayTransport = new RelayTransport(function1);
                        c11641.L$0 = mutex;
                        c11641.L$1 = relayTransport;
                        c11641.L$2 = null;
                        c11641.label = 3;
                        objProbe = probe(relayTransport, c11641);
                        if (objProbe == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        cdpTransport2 = relayTransport;
                        mutex2 = mutex;
                        obj = objProbe;
                        if (((Boolean) obj).booleanValue()) {
                            Path pathPublish13 = publish(new Path(Route.Relay, cdpTransport2), Route.Relay);
                            mutex2.unlock(null);
                            return pathPublish13;
                        }
                        this.relayFailedAt = SystemClock.elapsedRealtime();
                    }
                }
                mutex2 = mutex;
            }
            Path pathPublish14 = publish(null, Route.None);
            mutex2.unlock(null);
            return pathPublish14;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
        }
    }

    private final Path publish(Path p, Route r) {
        this.path = p;
        this._route.setValue(r);
        this._available.setValue(Boolean.valueOf(p != null));
        return p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object invalidate(Path path, Continuation<? super Unit> continuation) {
        C11581 c11581;
        Mutex mutex;
        if (continuation instanceof C11581) {
            c11581 = (C11581) continuation;
            if ((c11581.label & Integer.MIN_VALUE) != 0) {
                c11581.label -= Integer.MIN_VALUE;
            } else {
                c11581 = new C11581(continuation);
            }
        } else {
            c11581 = new C11581(continuation);
        }
        Object obj = c11581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11581.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.pathLock;
            c11581.L$0 = path;
            c11581.L$1 = mutex;
            c11581.label = 1;
            if (mutex.lock(null, c11581) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) c11581.L$1;
            Path path2 = (Path) c11581.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            path = path2;
        }
        try {
            if (this.path == path) {
                publish(null, Route.Unknown);
            }
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object probe(CdpTransport cdpTransport, Continuation<? super Boolean> continuation) {
        C11651 c11651;
        Object objM9749constructorimpl;
        if (continuation instanceof C11651) {
            c11651 = (C11651) continuation;
            if ((c11651.label & Integer.MIN_VALUE) != 0) {
                c11651.label -= Integer.MIN_VALUE;
            } else {
                c11651 = new C11651(continuation);
            }
        } else {
            c11651 = new C11651(continuation);
        }
        C11651 c11652 = c11651;
        Object objVersion$default = c11652.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11652.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objVersion$default);
                Result.Companion companion = Result.INSTANCE;
                WebDevtools webDevtools = this;
                CdpDiscovery cdpDiscovery = CdpDiscovery.INSTANCE;
                String socketName = getSocketName();
                c11652.label = 1;
                objVersion$default = CdpDiscovery.version$default(cdpDiscovery, cdpTransport, socketName, null, 2000L, c11652, 4, null);
                if (objVersion$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objVersion$default);
            }
            objM9749constructorimpl = Result.m9749constructorimpl((CdpBrowserVersion) objVersion$default);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return Boxing.boxBoolean(Result.m9756isSuccessimpl(objM9749constructorimpl));
    }

    /* JADX INFO: compiled from: WebDevtools.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/cap/web/cdp/WebDevtools$Companion;", "", "<init>", "()V", "TAG", "", "ATTACH_TIMEOUT_MS", "", "BEFORE_LOAD_WAIT_MS", "PROBE_TIMEOUT_MS", "DISCOVERY_TIMEOUT_MS", "CONNECT_TIMEOUT_MS", "MARK_TIMEOUT_MS", "CALL_TIMEOUT_MS", "RECONNECT_BACKOFF_MS", "DPR_SETTLE_MS", "DPR_POLL_MS", "DEGRADED_RETRY_MS", "RELAY_RETRY_MS", "of", "Lcom/wangzan101/mika/cap/web/cdp/WebDevtools;", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WebDevtools of(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return WebOwner.INSTANCE.of(context).getWebDevtools();
        }
    }
}
