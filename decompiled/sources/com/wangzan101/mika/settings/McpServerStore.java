package com.wangzan101.mika.settings;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint;
import com.wangzan101.mika.core.cap.mcp.LegacySseMcpEndpoint;
import com.wangzan101.mika.core.cap.mcp.McpCatalog;
import com.wangzan101.mika.core.cap.mcp.McpClientException;
import com.wangzan101.mika.core.cap.mcp.McpConnection;
import com.wangzan101.mika.core.cap.mcp.McpEndpoint;
import com.wangzan101.mika.core.cap.mcp.McpOAuth;
import com.wangzan101.mika.core.cap.mcp.McpOAuthAttempt;
import com.wangzan101.mika.core.cap.mcp.McpOAuthException;
import com.wangzan101.mika.core.cap.mcp.McpOAuthRegistration;
import com.wangzan101.mika.core.cap.mcp.McpOAuthServer;
import com.wangzan101.mika.core.cap.mcp.McpOAuthTokens;
import com.wangzan101.mika.core.cap.mcp.McpPackageSpec;
import com.wangzan101.mika.core.cap.mcp.McpPreset;
import com.wangzan101.mika.core.cap.mcp.McpPresetField;
import com.wangzan101.mika.core.cap.mcp.McpPresetResolver;
import com.wangzan101.mika.core.cap.mcp.McpResultStore;
import com.wangzan101.mika.core.cap.mcp.McpStdioLauncher;
import com.wangzan101.mika.core.cap.mcp.McpToolDescriptor;
import com.wangzan101.mika.core.cap.mcp.McpTrust;
import com.wangzan101.mika.core.cap.mcp.ResolvedMcpPreset;
import com.wangzan101.mika.core.cap.mcp.StdioMcpClientKt;
import com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.oauth.LoopbackCallback;
import com.wangzan101.mika.core.net.LocalHosts;
import com.wangzan101.mika.core.net.NetProxy;
import com.wangzan101.mika.core.run.ResourceScope;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.mcp.McpPackageConsent;
import com.wangzan101.mika.mcp.McpPackageProvisioner;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: McpServerStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0007\u0018\u0000 \u009b\u00012\u00020\u0001:\u0002\u009b\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001d002\u0006\u00101\u001a\u00020+2\u0006\u00102\u001a\u00020+2\n\b\u0002\u00103\u001a\u0004\u0018\u00010+¢\u0006\u0004\b4\u00105J'\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001d002\u0006\u00106\u001a\u00020\u001d2\n\b\u0002\u00103\u001a\u0004\u0018\u00010+¢\u0006\u0004\b7\u00108J\u001b\u00109\u001a\b\u0012\u0004\u0012\u00020\u001d002\u0006\u00106\u001a\u00020\u001d¢\u0006\u0004\b:\u0010;J\u000e\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020+J\u0016\u0010?\u001a\u00020=2\u0006\u0010>\u001a\u00020+2\u0006\u0010@\u001a\u00020AJ\u0010\u00103\u001a\u0004\u0018\u00010+2\u0006\u0010>\u001a\u00020+J\u0018\u0010B\u001a\u00020=2\u0006\u0010>\u001a\u00020+2\b\u00103\u001a\u0004\u0018\u00010+J\u0018\u0010C\u001a\u0004\u0018\u00010+2\u0006\u0010D\u001a\u00020+2\u0006\u0010E\u001a\u00020+J \u0010F\u001a\u00020=2\u0006\u0010D\u001a\u00020+2\u0006\u0010E\u001a\u00020+2\b\u0010G\u001a\u0004\u0018\u00010+J\u001a\u0010H\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0*2\u0006\u0010D\u001a\u00020+J/\u0010I\u001a\b\u0012\u0004\u0012\u00020\u001d002\u0006\u0010J\u001a\u00020+2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0*¢\u0006\u0004\bL\u0010MJ\u001b\u0010N\u001a\b\u0012\u0004\u0012\u00020\u001d002\u0006\u00106\u001a\u00020\u001d¢\u0006\u0004\bO\u0010;J\u0018\u0010P\u001a\u00020=2\u0006\u0010Q\u001a\u00020\u001d2\u0006\u0010R\u001a\u00020\u001dH\u0002JF\u0010S\u001a\b\u0012\u0004\u0012\u00020T002\u0006\u0010J\u001a\u00020+2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0*2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0*H\u0086@¢\u0006\u0004\bU\u0010VJ\u0012\u0010W\u001a\u0004\u0018\u00010X2\u0006\u00106\u001a\u00020\u001dH\u0002J*\u0010Y\u001a\b\u0012\u0004\u0012\u00020+0\u001c2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020+0\u001c2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020+0\u001cH\u0002J\u000e\u0010\\\u001a\u00020=2\u0006\u0010]\u001a\u00020^J\u000e\u0010_\u001a\u00020A2\u0006\u0010]\u001a\u00020^J\u0010\u0010`\u001a\u0004\u0018\u00010+2\u0006\u00106\u001a\u00020\u001dJ(\u0010a\u001a\b\u0012\u0004\u0012\u00020T002\u0006\u00106\u001a\u00020\u001d2\b\b\u0002\u0010b\u001a\u00020+H\u0086@¢\u0006\u0004\bc\u0010dJ\u001a\u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020T000\u001cH\u0086@¢\u0006\u0002\u0010fJ6\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010l2\b\b\u0002\u0010b\u001a\u00020+2\b\b\u0002\u0010m\u001a\u00020nH\u0086@¢\u0006\u0002\u0010oJ.\u0010p\u001a\u00020h2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010l2\b\b\u0002\u0010b\u001a\u00020+2\b\b\u0002\u0010m\u001a\u00020nH\u0086@¢\u0006\u0002\u0010qJ0\u0010r\u001a\b\u0012\u0004\u0012\u00020s002\u0006\u00106\u001a\u00020\u001d2\b\u0010k\u001a\u0004\u0018\u00010l2\u0006\u0010b\u001a\u00020+H\u0082@¢\u0006\u0004\bt\u0010uJ:\u0010v\u001a\b\u0012\u0004\u0012\u00020w002\u0006\u00106\u001a\u00020\u001d2\u0012\u0010x\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0*2\u0006\u0010b\u001a\u00020+H\u0082@¢\u0006\u0004\by\u0010zJ\"\u0010{\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0*2\u0006\u00106\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010|J\u0010\u0010}\u001a\u0004\u0018\u00010~2\u0006\u0010>\u001a\u00020+J\u0017\u0010\u007f\u001a\u00020=2\u0006\u0010>\u001a\u00020+2\u0007\u0010\u0080\u0001\u001a\u00020~J\u000f\u0010\u0081\u0001\u001a\u00020=2\u0006\u0010>\u001a\u00020+J7\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020~002\u0006\u00106\u001a\u00020\u001d2\u0014\u0010\u0083\u0001\u001a\u000f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020=0\u0084\u0001H\u0086@¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0013\u0010\u0087\u0001\u001a\u00020,2\b\u0010\u0088\u0001\u001a\u00030\u0089\u0001H\u0002J\u0012\u0010\u008a\u0001\u001a\u00020+2\u0007\u0010\u008b\u0001\u001a\u00020AH\u0002J\u000f\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002J\u0018\u0010\u008d\u0001\u001a\u00020=2\r\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002J\u0015\u0010\u008f\u0001\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0*H\u0002J\u001d\u0010\u0090\u0001\u001a\u00020=2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0*H\u0002J\"\u0010\u0091\u0001\u001a\u00020=2\u0007\u0010\u0092\u0001\u001a\u00020\u00032\u000e\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020+0\u0094\u0001H\u0002J#\u0010\u0095\u0001\u001a\u00020=2\u0007\u0010\u0092\u0001\u001a\u00020\u00032\u000f\u0010\u0096\u0001\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010\u0094\u0001H\u0002J\u0012\u0010\u0098\u0001\u001a\u00020A2\u0007\u0010\u0099\u0001\u001a\u00020+H\u0002J\u0012\u0010\u009a\u0001\u001a\u00020A2\u0007\u0010\u0099\u0001\u001a\u00020+H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0*0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0*0\u001f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010!¨\u0006\u009c\u0001"}, d2 = {"Lcom/wangzan101/mika/settings/McpServerStore;", "", "dir", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "stdio", "Lcom/wangzan101/mika/core/cap/mcp/McpStdioLauncher;", "catalog", "Lcom/wangzan101/mika/core/cap/mcp/McpCatalog;", "packageProvisioner", "Lcom/wangzan101/mika/mcp/McpPackageProvisioner;", "packageConsent", "Lcom/wangzan101/mika/mcp/McpPackageConsent;", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;Lokhttp3/OkHttpClient;Lcom/wangzan101/mika/core/cap/mcp/McpStdioLauncher;Lcom/wangzan101/mika/core/cap/mcp/McpCatalog;Lcom/wangzan101/mika/mcp/McpPackageProvisioner;Lcom/wangzan101/mika/mcp/McpPackageConsent;)V", "getCatalog", "()Lcom/wangzan101/mika/core/cap/mcp/McpCatalog;", "getPackageConsent", "()Lcom/wangzan101/mika/mcp/McpPackageConsent;", "file", "secretsFile", "json", "Lkotlinx/serialization/json/Json;", "_servers", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/settings/McpServerConfig;", "servers", "Lkotlinx/coroutines/flow/StateFlow;", "getServers", "()Lkotlinx/coroutines/flow/StateFlow;", "oauth", "Lcom/wangzan101/mika/core/cap/mcp/McpOAuth;", "tokenJson", "fieldSecrets", "Lcom/wangzan101/mika/settings/McpFieldSecrets;", "resolver", "Lcom/wangzan101/mika/core/cap/mcp/McpPresetResolver;", "_health", "", "", "Lcom/wangzan101/mika/settings/McpHealth;", "health", "getHealth", "add", "Lkotlin/Result;", "name", ImagesContract.URL, HelperHandoff.KEY_TOKEN, "add-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "config", "add-gIAlu-s", "(Lcom/wangzan101/mika/settings/McpServerConfig;Ljava/lang/String;)Ljava/lang/Object;", "update", "update-IoAF18A", "(Lcom/wangzan101/mika/settings/McpServerConfig;)Ljava/lang/Object;", "remove", "", "id", "setEnabled", PocketGuardManager.ENABLED, "", "setToken", "secret", "configId", "fieldId", "setSecret", "value", "secrets", "presetConfig", "presetId", "values", "presetConfig-gIAlu-s", "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;", "savePreset", "savePreset-IoAF18A", "dropStaleSecrets", "old", "new", "connectPreset", "Lcom/wangzan101/mika/settings/McpTestResult;", "connectPreset-BWLJW6A", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolvedPreset", "Lcom/wangzan101/mika/core/cap/mcp/ResolvedMcpPreset;", "composeArgv", "prefix", "command", "acceptPackage", "spec", "Lcom/wangzan101/mika/core/cap/mcp/McpPackageSpec;", "packageAccepted", "validate", "test", VoiceVendors.F_WORKSPACE, "test-0E7RQCE", "(Lcom/wangzan101/mika/settings/McpServerConfig;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "testAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connectionsFor", "Lcom/wangzan101/mika/settings/McpConnections;", "owner", "Lcom/wangzan101/mika/core/run/ResourceScope;", "resultStore", "Lcom/wangzan101/mika/core/cap/mcp/McpResultStore;", "budgetMs", "", "(Lcom/wangzan101/mika/core/run/ResourceScope;Lcom/wangzan101/mika/core/cap/mcp/McpResultStore;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connections", "(Lcom/wangzan101/mika/core/cap/mcp/McpResultStore;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attempt", "Lcom/wangzan101/mika/core/cap/mcp/McpConnection;", "attempt-BWLJW6A", "(Lcom/wangzan101/mika/settings/McpServerConfig;Lcom/wangzan101/mika/core/cap/mcp/McpResultStore;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/wangzan101/mika/core/cap/mcp/McpEndpoint;", "headers", "open-BWLJW6A", "(Lcom/wangzan101/mika/settings/McpServerConfig;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authHeaders", "(Lcom/wangzan101/mika/settings/McpServerConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "oauthTokens", "Lcom/wangzan101/mika/core/cap/mcp/McpOAuthTokens;", "setOAuthTokens", "tokens", "clearOAuth", "authorize", "openBrowser", "Lkotlin/Function1;", "authorize-0E7RQCE", "(Lcom/wangzan101/mika/settings/McpServerConfig;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "healthFailure", "e", "", "oauthPage", "ok", "loadServers", "saveConfigs", "configs", "loadSecrets", "saveSecrets", "atomicWrite", "target", "text", "Lkotlin/Function0;", "atomicWriteBytes", "bytes", "", "isLocalHost", "host", "isBlockedHost", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpServerStore {
    public static final long CONNECT_BUDGET_MS = 15000;
    public static final String SETTINGS_WORKSPACE = "mcp-settings";
    private final MutableStateFlow<Map<String, McpHealth>> _health;
    private final MutableStateFlow<List<McpServerConfig>> _servers;
    private final McpCatalog catalog;
    private final KeyCipher cipher;
    private final File dir;
    private final McpFieldSecrets fieldSecrets;
    private final File file;
    private final StateFlow<Map<String, McpHealth>> health;
    private final OkHttpClient http;
    private final Json json;
    private final McpOAuth oauth;
    private final McpPackageConsent packageConsent;
    private final McpPackageProvisioner packageProvisioner;
    private final McpPresetResolver resolver;
    private final File secretsFile;
    private final StateFlow<List<McpServerConfig>> servers;
    private final McpStdioLauncher stdio;
    private final Json tokenJson;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.McpServerStore$authHeaders$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpServerStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.McpServerStore", f = "McpServerStore.kt", i = {0, 0}, l = {481}, m = "authHeaders", n = {"config", "$this$authHeaders_u24lambda_u2463"}, s = {"L$0", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpServerStore.this.authHeaders(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.McpServerStore$connections$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpServerStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.McpServerStore", f = "McpServerStore.kt", i = {0, 0, 0}, l = {364}, m = "connections", n = {PocketGuardManager.ENABLED, "done", "budgetMs"}, s = {"L$0", "L$1", "J$0"})
    static final class C16391 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C16391(Continuation<? super C16391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpServerStore.this.connections(null, null, 0L, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public McpServerStore(File dir, KeyCipher cipher, OkHttpClient http, McpStdioLauncher mcpStdioLauncher, McpCatalog catalog, McpPackageProvisioner mcpPackageProvisioner, McpPackageConsent packageConsent) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(packageConsent, "packageConsent");
        this.dir = dir;
        this.cipher = cipher;
        this.http = http;
        this.stdio = mcpStdioLauncher;
        this.catalog = catalog;
        this.packageProvisioner = mcpPackageProvisioner;
        this.packageConsent = packageConsent;
        this.file = new File(dir, "mcp-servers.json");
        this.secretsFile = new File(dir, "mcp-server-secrets.bin");
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.settings.McpServerStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpServerStore.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        MutableStateFlow<List<McpServerConfig>> MutableStateFlow = StateFlowKt.MutableStateFlow(loadServers());
        this._servers = MutableStateFlow;
        this.servers = FlowKt.asStateFlow(MutableStateFlow);
        this.oauth = new McpOAuth(http, null, 2, 0 == true ? 1 : 0);
        this.tokenJson = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.settings.McpServerStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpServerStore.tokenJson$lambda$1((JsonBuilder) obj);
            }
        }, 1, null);
        this.fieldSecrets = new McpFieldSecrets(new McpServerStore$fieldSecrets$1(this), new McpServerStore$fieldSecrets$2(this));
        this.resolver = new McpPresetResolver();
        MutableStateFlow<Map<String, McpHealth>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this._health = MutableStateFlow2;
        this.health = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public /* synthetic */ McpServerStore(File file, KeyCipher keyCipher, OkHttpClient okHttpClient, McpStdioLauncher mcpStdioLauncher, McpCatalog mcpCatalog, McpPackageProvisioner mcpPackageProvisioner, McpPackageConsent mcpPackageConsent, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, keyCipher, (i & 4) != 0 ? NetProxy.INSTANCE.getShared().client(new OkHttpClient.Builder().connectTimeout(10L, TimeUnit.SECONDS).readTimeout(70L, TimeUnit.SECONDS)) : okHttpClient, (i & 8) != 0 ? null : mcpStdioLauncher, (i & 16) != 0 ? McpCatalog.INSTANCE.getEmpty() : mcpCatalog, (i & 32) != 0 ? null : mcpPackageProvisioner, (i & 64) != 0 ? new McpPackageConsent(new File(file, "mcp-package-consent.json")) : mcpPackageConsent);
    }

    public final McpCatalog getCatalog() {
        return this.catalog;
    }

    public final McpPackageConsent getPackageConsent() {
        return this.packageConsent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setPrettyPrint(true);
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    public final StateFlow<List<McpServerConfig>> getServers() {
        return this.servers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tokenJson$lambda$1(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    public final StateFlow<Map<String, McpHealth>> getHealth() {
        return this.health;
    }

    /* JADX INFO: renamed from: add-0E7RQCE$default, reason: not valid java name */
    public static /* synthetic */ Object m8330add0E7RQCE$default(McpServerStore mcpServerStore, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return mcpServerStore.m8335add0E7RQCE(str, str2, str3);
    }

    /* JADX INFO: renamed from: add-0E7RQCE, reason: not valid java name */
    public final synchronized Object m8335add0E7RQCE(String name, String url, String token) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        return m8336addgIAlus(new McpServerConfig((String) null, StringsKt.trim((CharSequence) name).toString(), StringsKt.trim((CharSequence) url).toString(), false, (String) null, 0, 0, (Long) null, false, (String) null, (String) null, (String) null, (List) null, (Map) null, (String) null, (McpPreset) null, (Map) null, 131065, (DefaultConstructorMarker) null), token);
    }

    /* JADX INFO: renamed from: add-gIAlu-s$default, reason: not valid java name */
    public static /* synthetic */ Object m8331addgIAlus$default(McpServerStore mcpServerStore, McpServerConfig mcpServerConfig, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return mcpServerStore.m8336addgIAlus(mcpServerConfig, str);
    }

    /* JADX INFO: renamed from: add-gIAlu-s, reason: not valid java name */
    public final synchronized Object m8336addgIAlus(McpServerConfig config, String token) {
        Intrinsics.checkNotNullParameter(config, "config");
        String strValidate = validate(config);
        if (strValidate != null) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m9749constructorimpl(ResultKt.createFailure(new IllegalArgumentException(strValidate)));
        }
        List<McpServerConfig> listPlus = CollectionsKt.plus((Collection<? extends McpServerConfig>) this._servers.getValue(), config);
        saveConfigs(listPlus);
        this._servers.setValue(listPlus);
        String str = token;
        if (str != null && !StringsKt.isBlank(str)) {
            setToken(config.getId(), token);
        }
        Result.Companion companion2 = Result.INSTANCE;
        return Result.m9749constructorimpl(config);
    }

    /* JADX INFO: renamed from: update-IoAF18A, reason: not valid java name */
    public final synchronized Object m8342updateIoAF18A(McpServerConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        String strValidate = validate(config);
        if (strValidate != null) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m9749constructorimpl(ResultKt.createFailure(new IllegalArgumentException(strValidate)));
        }
        List<McpServerConfig> value = this._servers.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        for (McpServerConfig mcpServerConfig : value) {
            if (Intrinsics.areEqual(mcpServerConfig.getId(), config.getId())) {
                mcpServerConfig = config;
            }
            arrayList.add(mcpServerConfig);
        }
        ArrayList arrayList2 = arrayList;
        saveConfigs(arrayList2);
        this._servers.setValue(arrayList2);
        Result.Companion companion2 = Result.INSTANCE;
        return Result.m9749constructorimpl(config);
    }

    public final synchronized void remove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<McpServerConfig> value = this._servers.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (!Intrinsics.areEqual(((McpServerConfig) obj).getId(), id)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        saveConfigs(arrayList2);
        this._servers.setValue(arrayList2);
        Map<String, String> mutableMap = MapsKt.toMutableMap(loadSecrets());
        boolean z = true;
        boolean z2 = mutableMap.remove(id) != null;
        if (mutableMap.remove("oauth:" + id) == null) {
            z = false;
        }
        if (z2 || z) {
            saveSecrets(mutableMap);
        }
        this.fieldSecrets.clear(id);
    }

    public final synchronized void setEnabled(String id, boolean enabled) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<McpServerConfig> value = this._servers.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        for (McpServerConfig mcpServerConfigCopy : value) {
            if (Intrinsics.areEqual(mcpServerConfigCopy.getId(), id)) {
                mcpServerConfigCopy = mcpServerConfigCopy.copy((131070 & 1) != 0 ? mcpServerConfigCopy.id : null, (131070 & 2) != 0 ? mcpServerConfigCopy.name : null, (131070 & 4) != 0 ? mcpServerConfigCopy.url : null, (131070 & 8) != 0 ? mcpServerConfigCopy.enabled : enabled, (131070 & 16) != 0 ? mcpServerConfigCopy.trust : null, (131070 & 32) != 0 ? mcpServerConfigCopy.timeoutSec : 0, (131070 & 64) != 0 ? mcpServerConfigCopy.previewChars : 0, (131070 & 128) != 0 ? mcpServerConfigCopy.maxCostUnits : null, (131070 & 256) != 0 ? mcpServerConfigCopy.allowLocalHttp : false, (131070 & 512) != 0 ? mcpServerConfigCopy.transport : null, (131070 & 1024) != 0 ? mcpServerConfigCopy.command : null, (131070 & 2048) != 0 ? mcpServerConfigCopy.auth : null, (131070 & 4096) != 0 ? mcpServerConfigCopy.allowedTools : null, (131070 & 8192) != 0 ? mcpServerConfigCopy.headers : null, (131070 & 16384) != 0 ? mcpServerConfigCopy.presetId : null, (131070 & 32768) != 0 ? mcpServerConfigCopy.presetSnapshot : null, (131070 & 65536) != 0 ? mcpServerConfigCopy.fieldValues : null);
            }
            arrayList.add(mcpServerConfigCopy);
        }
        ArrayList arrayList2 = arrayList;
        saveConfigs(arrayList2);
        this._servers.setValue(arrayList2);
    }

    public final synchronized String token(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return loadSecrets().get(id);
    }

    public final synchronized void setToken(String id, String token) {
        Intrinsics.checkNotNullParameter(id, "id");
        Map<String, String> mutableMap = MapsKt.toMutableMap(loadSecrets());
        String str = token;
        if (str == null || StringsKt.isBlank(str)) {
            mutableMap.remove(id);
        } else {
            mutableMap.put(id, StringsKt.trim((CharSequence) token).toString());
        }
        saveSecrets(mutableMap);
    }

    public final synchronized String secret(String configId, String fieldId) {
        Intrinsics.checkNotNullParameter(configId, "configId");
        Intrinsics.checkNotNullParameter(fieldId, "fieldId");
        return this.fieldSecrets.get(configId, fieldId);
    }

    public final synchronized void setSecret(String configId, String fieldId, String value) {
        Intrinsics.checkNotNullParameter(configId, "configId");
        Intrinsics.checkNotNullParameter(fieldId, "fieldId");
        this.fieldSecrets.set(configId, fieldId, value);
    }

    public final synchronized Map<String, String> secrets(String configId) {
        Intrinsics.checkNotNullParameter(configId, "configId");
        return this.fieldSecrets.all(configId);
    }

    /* JADX INFO: renamed from: presetConfig-gIAlu-s, reason: not valid java name */
    public final Object m8339presetConfiggIAlus(String presetId, Map<String, String> values) {
        Object next;
        Intrinsics.checkNotNullParameter(presetId, "presetId");
        Intrinsics.checkNotNullParameter(values, "values");
        Iterator<T> it = this.catalog.getPresets().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((McpPreset) next).getId(), presetId));
        McpPreset mcpPreset = (McpPreset) next;
        if (mcpPreset == null) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m9749constructorimpl(ResultKt.createFailure(new IllegalArgumentException("unknown MCP preset " + presetId)));
        }
        List<McpPresetField> fields = mcpPreset.getFields();
        ArrayList arrayList = new ArrayList();
        for (Object obj : fields) {
            if (((McpPresetField) obj).getSecret()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((McpPresetField) it2.next()).getId());
        }
        Set setIntersect = CollectionsKt.intersect(CollectionsKt.toSet(arrayList3), values.keySet());
        if (!setIntersect.isEmpty()) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m9749constructorimpl(ResultKt.createFailure(new IllegalArgumentException("secret fields must be supplied separately: " + CollectionsKt.joinToString$default(CollectionsKt.sorted(setIntersect), null, null, null, 0, null, null, 63, null))));
        }
        ResolvedMcpPreset resolvedMcpPresetResolveStructure = this.resolver.resolveStructure(mcpPreset, values);
        List<McpPresetField> fields2 = mcpPreset.getFields();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : fields2) {
            if (!((McpPresetField) obj2).getSecret()) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = arrayList4;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        Iterator it3 = arrayList5.iterator();
        while (it3.hasNext()) {
            arrayList6.add(((McpPresetField) it3.next()).getId());
        }
        Set set = CollectionsKt.toSet(arrayList6);
        Result.Companion companion3 = Result.INSTANCE;
        String name = mcpPreset.getName();
        String url = resolvedMcpPresetResolveStructure.getUrl();
        String transport = mcpPreset.getTransport();
        String strJoinToString$default = CollectionsKt.joinToString$default(resolvedMcpPresetResolveStructure.getArgv(), StringUtils.SPACE, null, null, 0, null, null, 62, null);
        String auth = mcpPreset.getAuth();
        Map<String, String> headers = mcpPreset.getHeaders();
        String id = mcpPreset.getId();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : values.entrySet()) {
            if (set.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return Result.m9749constructorimpl(new McpServerConfig((String) null, name, url, false, (String) null, 0, 0, (Long) null, false, transport, strJoinToString$default, auth, (List) null, (Map) headers, id, mcpPreset, (Map) linkedHashMap, 4601, (DefaultConstructorMarker) null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: savePreset-IoAF18A, reason: not valid java name */
    public final synchronized Object m8340savePresetIoAF18A(McpServerConfig config) {
        List<McpServerConfig> listPlus;
        McpServerConfig config2 = config;
        Intrinsics.checkNotNullParameter(config2, "config");
        String strValidate = validate(config);
        if (strValidate != null) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m9749constructorimpl(ResultKt.createFailure(new IllegalArgumentException(strValidate)));
        }
        String presetId = config.getPresetId();
        Object obj = null;
        if (presetId != null) {
            for (Object obj2 : this._servers.getValue()) {
                if (Intrinsics.areEqual(((McpServerConfig) obj2).getPresetId(), presetId)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (McpServerConfig) obj;
        }
        McpServerConfig mcpServerConfig = obj;
        if (mcpServerConfig != 0) {
            config2 = config.copy((131070 & 1) != 0 ? config.id : mcpServerConfig.getId(), (131070 & 2) != 0 ? config.name : null, (131070 & 4) != 0 ? config.url : null, (131070 & 8) != 0 ? config.enabled : false, (131070 & 16) != 0 ? config.trust : null, (131070 & 32) != 0 ? config.timeoutSec : 0, (131070 & 64) != 0 ? config.previewChars : 0, (131070 & 128) != 0 ? config.maxCostUnits : null, (131070 & 256) != 0 ? config.allowLocalHttp : false, (131070 & 512) != 0 ? config.transport : null, (131070 & 1024) != 0 ? config.command : null, (131070 & 2048) != 0 ? config.auth : null, (131070 & 4096) != 0 ? config.allowedTools : null, (131070 & 8192) != 0 ? config.headers : null, (131070 & 16384) != 0 ? config.presetId : null, (131070 & 32768) != 0 ? config.presetSnapshot : null, (131070 & 65536) != 0 ? config.fieldValues : null);
        }
        if (mcpServerConfig != 0) {
            List<McpServerConfig> value = this._servers.getValue();
            List<McpServerConfig> arrayList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(value, 10));
            for (McpServerConfig mcpServerConfig2 : value) {
                if (Intrinsics.areEqual(mcpServerConfig2.getId(), mcpServerConfig.getId())) {
                    mcpServerConfig2 = config2;
                }
                arrayList.add(mcpServerConfig2);
            }
            listPlus = arrayList;
        } else {
            listPlus = CollectionsKt.plus((Collection<? extends McpServerConfig>) this._servers.getValue(), config2);
        }
        saveConfigs(listPlus);
        this._servers.setValue(listPlus);
        if (mcpServerConfig != 0) {
            dropStaleSecrets(mcpServerConfig, config2);
        }
        Result.Companion companion2 = Result.INSTANCE;
        return Result.m9749constructorimpl(config2);
    }

    private final void dropStaleSecrets(McpServerConfig old, McpServerConfig mcpServerConfig) {
        List<McpPresetField> fields;
        McpPreset presetSnapshot = mcpServerConfig.getPresetSnapshot();
        if (presetSnapshot == null || (fields = presetSnapshot.getFields()) == null) {
            return;
        }
        List<McpPresetField> list = fields;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((McpPresetField) it.next()).getId());
        }
        Set set = CollectionsKt.toSet(arrayList);
        if (set == null) {
            return;
        }
        Iterator it2 = SetsKt.minus((Set) this.fieldSecrets.all(mcpServerConfig.getId()).keySet(), (Iterable) set).iterator();
        while (it2.hasNext()) {
            this.fieldSecrets.set(mcpServerConfig.getId(), (String) it2.next(), null);
        }
        if (Intrinsics.areEqual(old.getUrl(), mcpServerConfig.getUrl()) && Intrinsics.areEqual(old.getCommand(), mcpServerConfig.getCommand()) && Intrinsics.areEqual(old.getTransport(), mcpServerConfig.getTransport()) && Intrinsics.areEqual(old.getAuth(), mcpServerConfig.getAuth())) {
            return;
        }
        setToken(mcpServerConfig.getId(), null);
        clearOAuth(mcpServerConfig.getId());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: connectPreset-BWLJW6A, reason: not valid java name */
    public final Object m8338connectPresetBWLJW6A(String str, Map<String, String> map, Map<String, String> map2, Continuation<? super Result<McpTestResult>> continuation) {
        McpServerStore$connectPreset$1 mcpServerStore$connectPreset$1;
        McpServerConfig mcpServerConfig;
        Set set;
        Object objM8334test0E7RQCE$default;
        List<McpPresetField> fields;
        if (continuation instanceof McpServerStore$connectPreset$1) {
            mcpServerStore$connectPreset$1 = (McpServerStore$connectPreset$1) continuation;
            if ((mcpServerStore$connectPreset$1.label & Integer.MIN_VALUE) != 0) {
                mcpServerStore$connectPreset$1.label -= Integer.MIN_VALUE;
            } else {
                mcpServerStore$connectPreset$1 = new McpServerStore$connectPreset$1(this, continuation);
            }
        } else {
            mcpServerStore$connectPreset$1 = new McpServerStore$connectPreset$1(this, continuation);
        }
        McpServerStore$connectPreset$1 mcpServerStore$connectPreset$2 = mcpServerStore$connectPreset$1;
        Object obj = mcpServerStore$connectPreset$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = mcpServerStore$connectPreset$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object objM8339presetConfiggIAlus = m8339presetConfiggIAlus(str, map);
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM8339presetConfiggIAlus);
            if (thM9752exceptionOrNullimpl != null) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(thM9752exceptionOrNullimpl));
            }
            Object objM8340savePresetIoAF18A = m8340savePresetIoAF18A((McpServerConfig) objM8339presetConfiggIAlus);
            Throwable thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM8340savePresetIoAF18A);
            if (thM9752exceptionOrNullimpl2 != null) {
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(thM9752exceptionOrNullimpl2));
            }
            mcpServerConfig = (McpServerConfig) objM8340savePresetIoAF18A;
            McpPreset presetSnapshot = mcpServerConfig.getPresetSnapshot();
            if (presetSnapshot == null || (fields = presetSnapshot.getFields()) == null) {
                set = null;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : fields) {
                    if (((McpPresetField) obj2).getSecret()) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((McpPresetField) it.next()).getId());
                }
                set = CollectionsKt.toSet(arrayList3);
            }
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!StringsKt.isBlank(value) && (set == null || set.contains(key))) {
                    setSecret(mcpServerConfig.getId(), key, value);
                }
            }
            mcpServerStore$connectPreset$2.L$0 = mcpServerConfig;
            mcpServerStore$connectPreset$2.label = 1;
            objM8334test0E7RQCE$default = m8334test0E7RQCE$default(this, mcpServerConfig, null, mcpServerStore$connectPreset$2, 2, null);
            if (objM8334test0E7RQCE$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mcpServerConfig = (McpServerConfig) mcpServerStore$connectPreset$2.L$0;
            ResultKt.throwOnFailure(obj);
            objM8334test0E7RQCE$default = ((Result) obj).getValue();
        }
        if (Result.m9755isFailureimpl(objM8334test0E7RQCE$default)) {
            setEnabled(mcpServerConfig.getId(), false);
        }
        return objM8334test0E7RQCE$default;
    }

    private final ResolvedMcpPreset resolvedPreset(McpServerConfig config) {
        McpPreset presetSnapshot = config.getPresetSnapshot();
        if (presetSnapshot == null) {
            return null;
        }
        return this.resolver.resolve(presetSnapshot, MapsKt.plus(config.getFieldValues(), this.fieldSecrets.all(config.getId())));
    }

    private final List<String> composeArgv(List<String> prefix, List<String> command) {
        if (prefix.isEmpty() || command.isEmpty()) {
            return command;
        }
        return CollectionsKt.plus((Collection) CollectionsKt.listOf(CollectionsKt.first((List<? extends Object>) prefix) + "/" + CollectionsKt.first((List) command)), (Iterable) CollectionsKt.drop(command, 1));
    }

    public final void acceptPackage(McpPackageSpec spec) throws IOException {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.packageConsent.accept(spec);
    }

    public final boolean packageAccepted(McpPackageSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        return this.packageConsent.accepted(spec);
    }

    public final String validate(McpServerConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (StringsKt.isBlank(config.getName())) {
            return "name is required";
        }
        McpPreset presetSnapshot = config.getPresetSnapshot();
        if (presetSnapshot != null) {
            List<McpPresetField> fields = presetSnapshot.getFields();
            ArrayList arrayList = new ArrayList();
            for (Object obj : fields) {
                if (((McpPresetField) obj).getSecret()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((McpPresetField) it.next()).getId());
            }
            Set setIntersect = CollectionsKt.intersect(CollectionsKt.toSet(arrayList3), config.getFieldValues().keySet());
            if (!setIntersect.isEmpty()) {
                return "secret fields must not be stored in plain field values: " + CollectionsKt.joinToString$default(CollectionsKt.sorted(setIntersect), null, null, null, 0, null, null, 63, null);
            }
            List<McpPresetField> fields2 = presetSnapshot.getFields();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(fields2, 10));
            Iterator<T> it2 = fields2.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((McpPresetField) it2.next()).getId());
            }
            Set setMinus = SetsKt.minus((Set) config.getFieldValues().keySet(), (Iterable) CollectionsKt.toSet(arrayList4));
            if (!setMinus.isEmpty()) {
                return "undeclared field values: " + CollectionsKt.joinToString$default(CollectionsKt.sorted(setMinus), null, null, null, 0, null, null, 63, null);
            }
        } else if (!config.getFieldValues().isEmpty()) {
            return "field values require a preset snapshot";
        }
        if (Intrinsics.areEqual(config.getTransport(), "stdio")) {
            if (StringsKt.isBlank(config.getCommand())) {
                return "command is required";
            }
            if (config.getCommand().length() > 4000) {
                return "command is too long";
            }
            String command = config.getCommand();
            for (int i = 0; i < command.length(); i++) {
                char cCharAt = command.charAt(i);
                if (cCharAt == '\n' || cCharAt == 0) {
                    return "command must be one line";
                }
            }
            return null;
        }
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(config.getUrl());
        if (httpUrl == null) {
            return "invalid URL";
        }
        if (httpUrl.username().length() > 0 || httpUrl.password().length() > 0) {
            return "URL must not contain user info";
        }
        if (isBlockedHost(httpUrl.host())) {
            return "this host is not allowed";
        }
        if (Intrinsics.areEqual(httpUrl.scheme(), ProxyConfig.MATCH_HTTP)) {
            if (!config.getAllowLocalHttp()) {
                return "HTTP is only allowed for local/private servers after enabling it";
            }
            if (!isLocalHost(httpUrl.host())) {
                return "HTTP is only allowed for local/private hosts";
            }
        } else if (!Intrinsics.areEqual(httpUrl.scheme(), ProxyConfig.MATCH_HTTPS)) {
            return "URL must be https (or http for a local server)";
        }
        return null;
    }

    /* JADX INFO: renamed from: test-0E7RQCE$default, reason: not valid java name */
    public static /* synthetic */ Object m8334test0E7RQCE$default(McpServerStore mcpServerStore, McpServerConfig mcpServerConfig, String str, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str = SETTINGS_WORKSPACE;
        }
        return mcpServerStore.m8341test0E7RQCE(mcpServerConfig, str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4 A[Catch: all -> 0x015a, TryCatch #2 {all -> 0x015a, blocks: (B:37:0x00a0, B:39:0x00a4, B:47:0x00c5, B:49:0x00c9, B:57:0x00ea, B:58:0x0101, B:60:0x0107, B:61:0x0115, B:62:0x011e, B:64:0x0147, B:50:0x00d1, B:52:0x00d5, B:53:0x00dd, B:55:0x00e1, B:40:0x00ac, B:42:0x00b0, B:43:0x00b8, B:45:0x00bc), top: B:94:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ac A[Catch: all -> 0x015a, TryCatch #2 {all -> 0x015a, blocks: (B:37:0x00a0, B:39:0x00a4, B:47:0x00c5, B:49:0x00c9, B:57:0x00ea, B:58:0x0101, B:60:0x0107, B:61:0x0115, B:62:0x011e, B:64:0x0147, B:50:0x00d1, B:52:0x00d5, B:53:0x00dd, B:55:0x00e1, B:40:0x00ac, B:42:0x00b0, B:43:0x00b8, B:45:0x00bc), top: B:94:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0 A[Catch: all -> 0x015a, TryCatch #2 {all -> 0x015a, blocks: (B:37:0x00a0, B:39:0x00a4, B:47:0x00c5, B:49:0x00c9, B:57:0x00ea, B:58:0x0101, B:60:0x0107, B:61:0x0115, B:62:0x011e, B:64:0x0147, B:50:0x00d1, B:52:0x00d5, B:53:0x00dd, B:55:0x00e1, B:40:0x00ac, B:42:0x00b0, B:43:0x00b8, B:45:0x00bc), top: B:94:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8 A[Catch: all -> 0x015a, TryCatch #2 {all -> 0x015a, blocks: (B:37:0x00a0, B:39:0x00a4, B:47:0x00c5, B:49:0x00c9, B:57:0x00ea, B:58:0x0101, B:60:0x0107, B:61:0x0115, B:62:0x011e, B:64:0x0147, B:50:0x00d1, B:52:0x00d5, B:53:0x00dd, B:55:0x00e1, B:40:0x00ac, B:42:0x00b0, B:43:0x00b8, B:45:0x00bc), top: B:94:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00bc A[Catch: all -> 0x015a, TryCatch #2 {all -> 0x015a, blocks: (B:37:0x00a0, B:39:0x00a4, B:47:0x00c5, B:49:0x00c9, B:57:0x00ea, B:58:0x0101, B:60:0x0107, B:61:0x0115, B:62:0x011e, B:64:0x0147, B:50:0x00d1, B:52:0x00d5, B:53:0x00dd, B:55:0x00e1, B:40:0x00ac, B:42:0x00b0, B:43:0x00b8, B:45:0x00bc), top: B:94:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9 A[Catch: all -> 0x015a, TryCatch #2 {all -> 0x015a, blocks: (B:37:0x00a0, B:39:0x00a4, B:47:0x00c5, B:49:0x00c9, B:57:0x00ea, B:58:0x0101, B:60:0x0107, B:61:0x0115, B:62:0x011e, B:64:0x0147, B:50:0x00d1, B:52:0x00d5, B:53:0x00dd, B:55:0x00e1, B:40:0x00ac, B:42:0x00b0, B:43:0x00b8, B:45:0x00bc), top: B:94:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d1 A[Catch: all -> 0x015a, TryCatch #2 {all -> 0x015a, blocks: (B:37:0x00a0, B:39:0x00a4, B:47:0x00c5, B:49:0x00c9, B:57:0x00ea, B:58:0x0101, B:60:0x0107, B:61:0x0115, B:62:0x011e, B:64:0x0147, B:50:0x00d1, B:52:0x00d5, B:53:0x00dd, B:55:0x00e1, B:40:0x00ac, B:42:0x00b0, B:43:0x00b8, B:45:0x00bc), top: B:94:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d5 A[Catch: all -> 0x015a, TryCatch #2 {all -> 0x015a, blocks: (B:37:0x00a0, B:39:0x00a4, B:47:0x00c5, B:49:0x00c9, B:57:0x00ea, B:58:0x0101, B:60:0x0107, B:61:0x0115, B:62:0x011e, B:64:0x0147, B:50:0x00d1, B:52:0x00d5, B:53:0x00dd, B:55:0x00e1, B:40:0x00ac, B:42:0x00b0, B:43:0x00b8, B:45:0x00bc), top: B:94:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00dd A[Catch: all -> 0x015a, TryCatch #2 {all -> 0x015a, blocks: (B:37:0x00a0, B:39:0x00a4, B:47:0x00c5, B:49:0x00c9, B:57:0x00ea, B:58:0x0101, B:60:0x0107, B:61:0x0115, B:62:0x011e, B:64:0x0147, B:50:0x00d1, B:52:0x00d5, B:53:0x00dd, B:55:0x00e1, B:40:0x00ac, B:42:0x00b0, B:43:0x00b8, B:45:0x00bc), top: B:94:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e1 A[Catch: all -> 0x015a, TryCatch #2 {all -> 0x015a, blocks: (B:37:0x00a0, B:39:0x00a4, B:47:0x00c5, B:49:0x00c9, B:57:0x00ea, B:58:0x0101, B:60:0x0107, B:61:0x0115, B:62:0x011e, B:64:0x0147, B:50:0x00d1, B:52:0x00d5, B:53:0x00dd, B:55:0x00e1, B:40:0x00ac, B:42:0x00b0, B:43:0x00b8, B:45:0x00bc), top: B:94:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:60:0x0107 A[Catch: all -> 0x015a, LOOP:0: B:58:0x0101->B:60:0x0107, LOOP_END, TryCatch #2 {all -> 0x015a, blocks: (B:37:0x00a0, B:39:0x00a4, B:47:0x00c5, B:49:0x00c9, B:57:0x00ea, B:58:0x0101, B:60:0x0107, B:61:0x0115, B:62:0x011e, B:64:0x0147, B:50:0x00d1, B:52:0x00d5, B:53:0x00dd, B:55:0x00e1, B:40:0x00ac, B:42:0x00b0, B:43:0x00b8, B:45:0x00bc), top: B:94:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0151 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:69:0x0156 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:78:0x0168  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX INFO: renamed from: test-0E7RQCE, reason: not valid java name */
    public final Object m8341test0E7RQCE(McpServerConfig mcpServerConfig, String str, Continuation<? super Result<McpTestResult>> continuation) {
        McpServerStore$test$1 mcpServerStore$test$1;
        String str2;
        Object objAuthHeaders;
        Throwable e;
        MutableStateFlow<Map<String, McpHealth>> mutableStateFlow;
        Map<String, McpHealth> value;
        Throwable th;
        Object objM8333openBWLJW6A;
        McpServerConfig mcpServerConfig2;
        Throwable thM9752exceptionOrNullimpl;
        MutableStateFlow<Map<String, McpHealth>> mutableStateFlow2;
        Map<String, McpHealth> value2;
        McpEndpoint mcpEndpoint;
        String serverName;
        String instructions;
        ArrayList arrayList;
        Iterator<T> it;
        McpTestResult mcpTestResult;
        MutableStateFlow<Map<String, McpHealth>> mutableStateFlow3;
        Map<String, McpHealth> value3;
        McpServerConfig mcpServerConfig3 = mcpServerConfig;
        if (continuation instanceof McpServerStore$test$1) {
            mcpServerStore$test$1 = (McpServerStore$test$1) continuation;
            if ((mcpServerStore$test$1.label & Integer.MIN_VALUE) != 0) {
                mcpServerStore$test$1.label -= Integer.MIN_VALUE;
            } else {
                mcpServerStore$test$1 = new McpServerStore$test$1(this, continuation);
            }
        } else {
            mcpServerStore$test$1 = new McpServerStore$test$1(this, continuation);
        }
        Object obj = mcpServerStore$test$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = mcpServerStore$test$1.label;
        Closeable closeable = null;
        try {
            if (i != 0) {
                if (i == 1) {
                    String str3 = (String) mcpServerStore$test$1.L$1;
                    McpServerConfig mcpServerConfig4 = (McpServerConfig) mcpServerStore$test$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objAuthHeaders = obj;
                        str2 = str3;
                        mcpServerConfig3 = mcpServerConfig4;
                    } catch (Exception e2) {
                        e = e2;
                        mcpServerConfig3 = mcpServerConfig4;
                        mutableStateFlow = this._health;
                        do {
                            value = mutableStateFlow.getValue();
                            th = e;
                        } while (!mutableStateFlow.compareAndSet(value, MapsKt.plus(value, TuplesKt.to(mcpServerConfig3.getId(), healthFailure(th)))));
                        Result.Companion companion = Result.INSTANCE;
                        return Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mcpServerConfig3 = (McpServerConfig) mcpServerStore$test$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM8333openBWLJW6A = ((Result) obj).getValue();
                }
                mcpServerConfig2 = mcpServerConfig3;
                thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM8333openBWLJW6A);
                if (thM9752exceptionOrNullimpl == null) {
                    mutableStateFlow2 = this._health;
                    do {
                        value2 = mutableStateFlow2.getValue();
                    } while (!mutableStateFlow2.compareAndSet(value2, MapsKt.plus(value2, TuplesKt.to(mcpServerConfig2.getId(), healthFailure(thM9752exceptionOrNullimpl)))));
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m9749constructorimpl(ResultKt.createFailure(thM9752exceptionOrNullimpl));
                }
                mcpEndpoint = (McpEndpoint) objM8333openBWLJW6A;
                try {
                    if (mcpEndpoint instanceof HttpMcpEndpoint) {
                        serverName = ((HttpMcpEndpoint) mcpEndpoint).getServerName();
                    } else if (mcpEndpoint instanceof LegacySseMcpEndpoint) {
                        serverName = ((LegacySseMcpEndpoint) mcpEndpoint).getServerName();
                    } else if (mcpEndpoint instanceof StdioMcpEndpoint) {
                        serverName = ((StdioMcpEndpoint) mcpEndpoint).getServerName();
                    } else {
                        serverName = null;
                    }
                    if (mcpEndpoint instanceof HttpMcpEndpoint) {
                        instructions = ((HttpMcpEndpoint) mcpEndpoint).getInstructions();
                    } else if (mcpEndpoint instanceof LegacySseMcpEndpoint) {
                        instructions = ((LegacySseMcpEndpoint) mcpEndpoint).getInstructions();
                    } else if (mcpEndpoint instanceof StdioMcpEndpoint) {
                        instructions = ((StdioMcpEndpoint) mcpEndpoint).getInstructions();
                    } else {
                        instructions = null;
                    }
                    List<McpToolDescriptor> list = mcpEndpoint.tools();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((McpToolDescriptor) it.next()).getName());
                    }
                    mcpTestResult = new McpTestResult(serverName, instructions, arrayList);
                    mutableStateFlow3 = this._health;
                    do {
                        value3 = mutableStateFlow3.getValue();
                    } while (!mutableStateFlow3.compareAndSet(value3, MapsKt.plus(value3, TuplesKt.to(mcpServerConfig2.getId(), new McpHealth(true, null, mcpTestResult.getTools(), System.currentTimeMillis())))));
                    Result.Companion companion3 = Result.INSTANCE;
                    return Result.m9749constructorimpl(mcpTestResult);
                } finally {
                    closeable = mcpEndpoint instanceof Closeable ? (Closeable) mcpEndpoint : null;
                    if (closeable != null) {
                        closeable.close();
                    }
                }
            }
            ResultKt.throwOnFailure(obj);
            String strValidate = validate(mcpServerConfig);
            if (strValidate != null) {
                Result.Companion companion4 = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(new IllegalArgumentException(strValidate)));
            }
            try {
                mcpServerStore$test$1.L$0 = mcpServerConfig3;
                str2 = str;
                mcpServerStore$test$1.L$1 = str2;
                mcpServerStore$test$1.label = 1;
                objAuthHeaders = authHeaders(mcpServerConfig3, mcpServerStore$test$1);
                if (objAuthHeaders == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e3) {
                e = e3;
                mutableStateFlow = this._health;
                do {
                    value = mutableStateFlow.getValue();
                    th = e;
                } while (!mutableStateFlow.compareAndSet(value, MapsKt.plus(value, TuplesKt.to(mcpServerConfig3.getId(), healthFailure(th)))));
                Result.Companion companion5 = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Map<String, String> map = (Map) objAuthHeaders;
            mcpServerStore$test$1.L$0 = mcpServerConfig3;
            mcpServerStore$test$1.L$1 = null;
            mcpServerStore$test$1.label = 2;
            objM8333openBWLJW6A = m8333openBWLJW6A(mcpServerConfig3, map, str2, mcpServerStore$test$1);
            if (objM8333openBWLJW6A == coroutine_suspended) {
                return coroutine_suspended;
            }
            mcpServerConfig2 = mcpServerConfig3;
            thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM8333openBWLJW6A);
            if (thM9752exceptionOrNullimpl == null) {
                mutableStateFlow2 = this._health;
                do {
                    value2 = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value2, MapsKt.plus(value2, TuplesKt.to(mcpServerConfig2.getId(), healthFailure(thM9752exceptionOrNullimpl)))));
                Result.Companion companion6 = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(thM9752exceptionOrNullimpl));
            }
            mcpEndpoint = (McpEndpoint) objM8333openBWLJW6A;
            if (mcpEndpoint instanceof HttpMcpEndpoint) {
                serverName = ((HttpMcpEndpoint) mcpEndpoint).getServerName();
            } else if (mcpEndpoint instanceof LegacySseMcpEndpoint) {
                serverName = ((LegacySseMcpEndpoint) mcpEndpoint).getServerName();
            } else if (mcpEndpoint instanceof StdioMcpEndpoint) {
                serverName = ((StdioMcpEndpoint) mcpEndpoint).getServerName();
            } else {
                serverName = null;
            }
            if (mcpEndpoint instanceof HttpMcpEndpoint) {
                instructions = ((HttpMcpEndpoint) mcpEndpoint).getInstructions();
            } else if (mcpEndpoint instanceof LegacySseMcpEndpoint) {
                instructions = ((LegacySseMcpEndpoint) mcpEndpoint).getInstructions();
            } else if (mcpEndpoint instanceof StdioMcpEndpoint) {
                instructions = ((StdioMcpEndpoint) mcpEndpoint).getInstructions();
            } else {
                instructions = null;
            }
            List<McpToolDescriptor> list2 = mcpEndpoint.tools();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((McpToolDescriptor) it.next()).getName());
            }
            mcpTestResult = new McpTestResult(serverName, instructions, arrayList);
            mutableStateFlow3 = this._health;
            do {
                value3 = mutableStateFlow3.getValue();
            } while (!mutableStateFlow3.compareAndSet(value3, MapsKt.plus(value3, TuplesKt.to(mcpServerConfig2.getId(), new McpHealth(true, null, mcpTestResult.getTools(), System.currentTimeMillis())))));
            Result.Companion companion7 = Result.INSTANCE;
            return Result.m9749constructorimpl(mcpTestResult);
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.McpServerStore$testAll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpServerStore.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlin/Result;", "Lcom/wangzan101/mika/settings/McpTestResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.McpServerStore$testAll$2", f = "McpServerStore.kt", i = {}, l = {338}, m = "invokeSuspend", n = {}, s = {})
    static final class C16402 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Result<? extends McpTestResult>>>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C16402(Continuation<? super C16402> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16402 c16402 = McpServerStore.this.new C16402(continuation);
            c16402.L$0 = obj;
            return c16402;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Result<? extends McpTestResult>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Result<McpTestResult>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Result<McpTestResult>>> continuation) {
            return ((C16402) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Iterable iterable = (Iterable) McpServerStore.this._servers.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : iterable) {
                    if (((McpServerConfig) obj2).getEnabled()) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = arrayList;
                McpServerStore mcpServerStore = McpServerStore.this;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new McpServerStore$testAll$2$2$1(mcpServerStore, (McpServerConfig) it.next(), null), 3, null));
                }
                this.label = 1;
                obj = AwaitKt.awaitAll(arrayList3, this);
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

    public final Object testAll(Continuation<? super List<Result<McpTestResult>>> continuation) {
        return CoroutineScopeKt.coroutineScope(new C16402(null), continuation);
    }

    public static /* synthetic */ Object connectionsFor$default(McpServerStore mcpServerStore, ResourceScope resourceScope, McpResultStore mcpResultStore, String str, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            mcpResultStore = null;
        }
        McpResultStore mcpResultStore2 = mcpResultStore;
        if ((i & 4) != 0) {
            str = SETTINGS_WORKSPACE;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            j = 15000;
        }
        return mcpServerStore.connectionsFor(resourceScope, mcpResultStore2, str2, j, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.McpServerStore$connectionsFor$3, reason: invalid class name */
    /* JADX INFO: compiled from: McpServerStore.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/settings/McpConnections;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.McpServerStore$connectionsFor$3", f = "McpServerStore.kt", i = {}, l = {350}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super McpConnections>, Object> {
        final /* synthetic */ long $budgetMs;
        final /* synthetic */ McpResultStore $resultStore;
        final /* synthetic */ String $workspace;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(McpResultStore mcpResultStore, String str, long j, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$resultStore = mcpResultStore;
            this.$workspace = str;
            this.$budgetMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return McpServerStore.this.new AnonymousClass3(this.$resultStore, this.$workspace, this.$budgetMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super McpConnections> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = McpServerStore.this.connections(this.$resultStore, this.$workspace, this.$budgetMs, this);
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
    public static final Unit connectionsFor$lambda$36(McpConnections c) {
        Intrinsics.checkNotNullParameter(c, "c");
        c.getClose().invoke();
        return Unit.INSTANCE;
    }

    public final Object connectionsFor(ResourceScope resourceScope, McpResultStore mcpResultStore, String str, long j, Continuation<? super McpConnections> continuation) {
        return resourceScope.acquire(Dispatchers.getIO(), new Function1() { // from class: com.wangzan101.mika.settings.McpServerStore$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpServerStore.connectionsFor$lambda$36((McpConnections) obj);
            }
        }, new AnonymousClass3(mcpResultStore, str, j, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x025d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0248  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0258  */
    /* JADX WARN: Code duplicated, block: B:86:0x0265  */
    /* JADX WARN: Code duplicated, block: B:87:0x0268  */
    /* JADX WARN: Code duplicated, block: B:96:0x026b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Throwable, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r13v4 */
    public final Object connections(McpResultStore mcpResultStore, String str, long j, Continuation<? super McpConnections> continuation) throws Throwable {
        C16391 c16391;
        Throwable th;
        ConcurrentHashMap concurrentHashMap;
        long j2;
        List list;
        Iterator it;
        Object value;
        McpConnection mcpConnection;
        McpEndpoint endpoint;
        Closeable closeable;
        Throwable th2;
        Pair pair;
        String str2;
        ConcurrentHashMap concurrentHashMap2;
        Object value2;
        if (continuation instanceof C16391) {
            c16391 = (C16391) continuation;
            if ((c16391.label & Integer.MIN_VALUE) != 0) {
                c16391.label -= Integer.MIN_VALUE;
            } else {
                c16391 = new C16391(continuation);
            }
        } else {
            c16391 = new C16391(continuation);
        }
        C16391 c16392 = c16391;
        Object objWithTimeoutOrNull = c16392.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16392.label;
        ?? r13 = 0;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            List<McpServerConfig> value3 = this._servers.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : value3) {
                if (((McpServerConfig) obj).getEnabled()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
            try {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(arrayList2, concurrentHashMap3, this, mcpResultStore, str, null);
                c16392.L$0 = arrayList2;
                c16392.L$1 = concurrentHashMap3;
                c16392.J$0 = j;
                c16392.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, anonymousClass2, c16392);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j2 = j;
                list = arrayList2;
                concurrentHashMap = concurrentHashMap3;
            } catch (Throwable th3) {
                th = th3;
                concurrentHashMap = concurrentHashMap3;
                Collection collectionValues = concurrentHashMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                it = collectionValues.iterator();
                while (it.hasNext()) {
                    value = ((Result) it.next()).getValue();
                    if (Result.m9755isFailureimpl(value)) {
                        value = null;
                    }
                    mcpConnection = (McpConnection) value;
                    if (mcpConnection != null) {
                        endpoint = mcpConnection.getEndpoint();
                        if (endpoint instanceof Closeable) {
                            closeable = (Closeable) endpoint;
                        } else {
                            closeable = null;
                        }
                        if (closeable != null) {
                            Result.Companion companion = Result.INSTANCE;
                            closeable.close();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                        }
                    }
                }
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = c16392.J$0;
            concurrentHashMap = (ConcurrentHashMap) c16392.L$1;
            list = (List) c16392.L$0;
            try {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            } catch (Throwable th4) {
                th2 = th4;
                th = th2;
                Collection collectionValues2 = concurrentHashMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                it = collectionValues2.iterator();
                while (it.hasNext()) {
                    value = ((Result) it.next()).getValue();
                    if (Result.m9755isFailureimpl(value)) {
                        value = null;
                    }
                    mcpConnection = (McpConnection) value;
                    if (mcpConnection != null) {
                        endpoint = mcpConnection.getEndpoint();
                        if (endpoint instanceof Closeable) {
                            closeable = (Closeable) endpoint;
                        } else {
                            closeable = null;
                        }
                        if (closeable != null) {
                            try {
                                Result.Companion companion2 = Result.INSTANCE;
                                closeable.close();
                                Result.m9749constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th5) {
                                Result.Companion companion3 = Result.INSTANCE;
                                Result.m9749constructorimpl(ResultKt.createFailure(th5));
                            }
                        }
                    }
                }
                throw th;
            }
        }
        try {
            String str3 = "did not connect within " + ((j2 + ((long) 999)) / ((long) 1000)) + " s; skipped for this task";
            List<McpServerConfig> list2 = list;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (McpServerConfig mcpServerConfig : list2) {
                Result result = (Result) concurrentHashMap.get(mcpServerConfig.getId());
                if (result != null) {
                    value2 = result.getValue();
                    str2 = str3;
                    concurrentHashMap2 = concurrentHashMap;
                } else {
                    Result.Companion companion4 = Result.INSTANCE;
                    Object objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(new McpClientException(str3, r13, 2, r13)));
                    MutableStateFlow<Map<String, McpHealth>> mutableStateFlow = this._health;
                    while (true) {
                        Map<String, McpHealth> value4 = mutableStateFlow.getValue();
                        str2 = str3;
                        concurrentHashMap2 = concurrentHashMap;
                        if (mutableStateFlow.compareAndSet(value4, MapsKt.plus(value4, TuplesKt.to(mcpServerConfig.getId(), new McpHealth(false, str3, CollectionsKt.emptyList(), System.currentTimeMillis()))))) {
                            break;
                        }
                        str3 = str2;
                        concurrentHashMap = concurrentHashMap2;
                    }
                    value2 = objM9749constructorimpl;
                }
                arrayList3.add(TuplesKt.to(mcpServerConfig, Result.m9748boximpl(value2)));
                str3 = str2;
                concurrentHashMap = concurrentHashMap2;
                r13 = 0;
            }
            ArrayList<Pair> arrayList4 = arrayList3;
            ArrayList arrayList5 = new ArrayList();
            for (Pair pair2 : arrayList4) {
                McpServerConfig mcpServerConfig2 = (McpServerConfig) pair2.component1();
                Object value5 = ((Result) pair2.component2()).getValue();
                if (Result.m9755isFailureimpl(value5)) {
                    value5 = null;
                }
                McpConnection mcpConnection2 = (McpConnection) value5;
                Pair pair3 = mcpConnection2 != null ? TuplesKt.to(mcpServerConfig2, mcpConnection2) : null;
                if (pair3 != null) {
                    arrayList5.add(pair3);
                }
            }
            final ArrayList arrayList6 = arrayList5;
            ArrayList arrayList7 = new ArrayList();
            for (Pair pair4 : arrayList4) {
                McpServerConfig mcpServerConfig3 = (McpServerConfig) pair4.component1();
                Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(((Result) pair4.component2()).getValue());
                if (thM9752exceptionOrNullimpl != null) {
                    String id = mcpServerConfig3.getId();
                    String message = thM9752exceptionOrNullimpl.getMessage();
                    if (message == null) {
                        message = thM9752exceptionOrNullimpl.getClass().getSimpleName();
                    }
                    pair = TuplesKt.to(id, message);
                } else {
                    pair = null;
                }
                if (pair != null) {
                    arrayList7.add(pair);
                }
            }
            ArrayList arrayList8 = arrayList7;
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ArrayList arrayList9 = arrayList6;
            ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
            Iterator it2 = arrayList9.iterator();
            while (it2.hasNext()) {
                arrayList10.add((McpConnection) ((Pair) it2.next()).getSecond());
            }
            return new McpConnections(arrayList10, new Function0() { // from class: com.wangzan101.mika.settings.McpServerStore$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return McpServerStore.connections$lambda$53(atomicBoolean, arrayList6, this);
                }
            }, arrayList8);
        } catch (Throwable th6) {
            th2 = th6;
            th = th2;
            Collection collectionValues3 = concurrentHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
            it = collectionValues3.iterator();
            while (it.hasNext()) {
                value = ((Result) it.next()).getValue();
                if (Result.m9755isFailureimpl(value)) {
                    value = null;
                }
                mcpConnection = (McpConnection) value;
                if (mcpConnection != null) {
                    endpoint = mcpConnection.getEndpoint();
                    if (endpoint instanceof Closeable) {
                        closeable = (Closeable) endpoint;
                    } else {
                        closeable = null;
                    }
                    if (closeable != null) {
                        Result.Companion companion5 = Result.INSTANCE;
                        closeable.close();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    }
                }
            }
            throw th;
        }
    }

    public static /* synthetic */ Object connections$default(McpServerStore mcpServerStore, McpResultStore mcpResultStore, String str, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            mcpResultStore = null;
        }
        McpResultStore mcpResultStore2 = mcpResultStore;
        if ((i & 2) != 0) {
            str = SETTINGS_WORKSPACE;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            j = 15000;
        }
        return mcpServerStore.connections(mcpResultStore2, str2, j, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.McpServerStore$connections$2, reason: invalid class name */
    /* JADX INFO: compiled from: McpServerStore.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.McpServerStore$connections$2", f = "McpServerStore.kt", i = {}, l = {365}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Unit>>, Object> {
        final /* synthetic */ ConcurrentHashMap<String, Result<McpConnection>> $done;
        final /* synthetic */ List<McpServerConfig> $enabled;
        final /* synthetic */ McpResultStore $resultStore;
        final /* synthetic */ String $workspace;
        int label;
        final /* synthetic */ McpServerStore this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<McpServerConfig> list, ConcurrentHashMap<String, Result<McpConnection>> concurrentHashMap, McpServerStore mcpServerStore, McpResultStore mcpResultStore, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$enabled = list;
            this.$done = concurrentHashMap;
            this.this$0 = mcpServerStore;
            this.$resultStore = mcpResultStore;
            this.$workspace = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$enabled, this.$done, this.this$0, this.$resultStore, this.$workspace, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Unit>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.McpServerStore$connections$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: McpServerStore.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.settings.McpServerStore$connections$2$1", f = "McpServerStore.kt", i = {}, l = {366}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Unit>>, Object> {
            final /* synthetic */ ConcurrentHashMap<String, Result<McpConnection>> $done;
            final /* synthetic */ List<McpServerConfig> $enabled;
            final /* synthetic */ McpResultStore $resultStore;
            final /* synthetic */ String $workspace;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ McpServerStore this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(List<McpServerConfig> list, ConcurrentHashMap<String, Result<McpConnection>> concurrentHashMap, McpServerStore mcpServerStore, McpResultStore mcpResultStore, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$enabled = list;
                this.$done = concurrentHashMap;
                this.this$0 = mcpServerStore;
                this.$resultStore = mcpResultStore;
                this.$workspace = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$enabled, this.$done, this.this$0, this.$resultStore, this.$workspace, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Unit>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super List<Unit>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Unit>> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                List<McpServerConfig> list = this.$enabled;
                ConcurrentHashMap<String, Result<McpConnection>> concurrentHashMap = this.$done;
                McpServerStore mcpServerStore = this.this$0;
                McpResultStore mcpResultStore = this.$resultStore;
                String str = this.$workspace;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ArrayList arrayList2 = arrayList;
                    arrayList2.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new McpServerStore$connections$2$1$1$1(concurrentHashMap, (McpServerConfig) it.next(), mcpServerStore, mcpResultStore, str, null), 3, null));
                    arrayList = arrayList2;
                }
                this.label = 1;
                Object objAwaitAll = AwaitKt.awaitAll(arrayList, this);
                return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = CoroutineScopeKt.coroutineScope(new AnonymousClass1(this.$enabled, this.$done, this.this$0, this.$resultStore, this.$workspace, null), this);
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
    public static final Unit connections$lambda$53(AtomicBoolean atomicBoolean, List list, McpServerStore mcpServerStore) {
        if (atomicBoolean.compareAndSet(false, true)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                McpEndpoint endpoint = ((McpConnection) ((Pair) it.next()).getSecond()).getEndpoint();
                Closeable closeable = endpoint instanceof Closeable ? (Closeable) endpoint : null;
                if (closeable != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        closeable.close();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:53:0x0103  */
    /* JADX WARN: Code duplicated, block: B:54:0x0106  */
    /* JADX WARN: Code duplicated, block: B:57:0x010f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:65:0x0159 A[LOOP:1: B:63:0x0153->B:65:0x0159, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0177  */
    /* JADX WARN: Code duplicated, block: B:69:0x017f  */
    /* JADX WARN: Code duplicated, block: B:70:0x018a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX INFO: renamed from: attempt-BWLJW6A, reason: not valid java name */
    public final Object m8332attemptBWLJW6A(McpServerConfig mcpServerConfig, McpResultStore mcpResultStore, String str, Continuation<? super Result<McpConnection>> continuation) {
        McpServerStore$attempt$1 mcpServerStore$attempt$1;
        McpResultStore mcpResultStore2;
        String str2;
        Object objAuthHeaders;
        McpServerStore mcpServerStore;
        McpServerConfig mcpServerConfig2;
        String str3;
        Map<String, String> mapEmptyMap;
        McpServerStore mcpServerStore2;
        McpServerConfig mcpServerConfig3;
        Object objM8333openBWLJW6A;
        McpServerConfig mcpServerConfig4;
        McpResultStore mcpResultStore3;
        McpResultStore mcpResultStore4;
        Object objM9749constructorimpl;
        MutableStateFlow<Map<String, McpHealth>> mutableStateFlow;
        Map<String, McpHealth> value;
        Map<String, McpHealth> map;
        String id;
        Throwable thM9752exceptionOrNullimpl;
        String message;
        String simpleName;
        McpHealth mcpHealth;
        ArrayList arrayList;
        Iterator<T> it;
        McpTrust mcpTrust;
        McpServerConfig mcpServerConfig5 = mcpServerConfig;
        if (continuation instanceof McpServerStore$attempt$1) {
            mcpServerStore$attempt$1 = (McpServerStore$attempt$1) continuation;
            if ((mcpServerStore$attempt$1.label & Integer.MIN_VALUE) != 0) {
                mcpServerStore$attempt$1.label -= Integer.MIN_VALUE;
            } else {
                mcpServerStore$attempt$1 = new McpServerStore$attempt$1(this, continuation);
            }
        } else {
            mcpServerStore$attempt$1 = new McpServerStore$attempt$1(this, continuation);
        }
        Object obj = mcpServerStore$attempt$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = mcpServerStore$attempt$1.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    mcpServerConfig5 = (McpServerConfig) mcpServerStore$attempt$1.L$4;
                    McpServerStore mcpServerStore3 = (McpServerStore) mcpServerStore$attempt$1.L$3;
                    String str4 = (String) mcpServerStore$attempt$1.L$2;
                    McpResultStore mcpResultStore5 = (McpResultStore) mcpServerStore$attempt$1.L$1;
                    mcpServerConfig2 = (McpServerConfig) mcpServerStore$attempt$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objAuthHeaders = obj;
                        str2 = str4;
                        mcpServerStore = mcpServerStore3;
                        mcpResultStore2 = mcpResultStore5;
                        try {
                            Map<String, String> map2 = (Map) objAuthHeaders;
                            str3 = str2;
                            mcpServerConfig3 = mcpServerConfig5;
                            mcpServerConfig5 = mcpServerConfig2;
                            mcpServerStore2 = mcpServerStore;
                            mapEmptyMap = map2;
                            mcpServerStore$attempt$1.L$0 = mcpServerConfig5;
                            mcpServerStore$attempt$1.L$1 = mcpResultStore2;
                            mcpServerStore$attempt$1.L$2 = null;
                            mcpServerStore$attempt$1.L$3 = null;
                            mcpServerStore$attempt$1.L$4 = null;
                            mcpServerStore$attempt$1.label = 2;
                            objM8333openBWLJW6A = mcpServerStore2.m8333openBWLJW6A(mcpServerConfig3, mapEmptyMap, str3, mcpServerStore$attempt$1);
                            if (objM8333openBWLJW6A == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mcpServerConfig4 = mcpServerConfig5;
                            mcpResultStore3 = mcpResultStore2;
                        } catch (Exception e) {
                            e = e;
                            mcpServerConfig5 = mcpServerConfig2;
                            Result.Companion companion = Result.INSTANCE;
                            objM8333openBWLJW6A = Result.m9749constructorimpl(ResultKt.createFailure(e));
                            mcpServerConfig4 = mcpServerConfig5;
                            mcpResultStore4 = mcpResultStore2;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        mcpResultStore2 = mcpResultStore5;
                        mcpServerConfig5 = mcpServerConfig2;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM8333openBWLJW6A = Result.m9749constructorimpl(ResultKt.createFailure(e));
                        mcpServerConfig4 = mcpServerConfig5;
                        mcpResultStore4 = mcpResultStore2;
                        if (Result.m9756isSuccessimpl(objM8333openBWLJW6A)) {
                            Result.Companion companion3 = Result.INSTANCE;
                            McpEndpoint mcpEndpoint = (McpEndpoint) objM8333openBWLJW6A;
                            Long maxCostUnits = mcpServerConfig4.getMaxCostUnits();
                            int previewChars = mcpServerConfig4.getPreviewChars();
                            if (Intrinsics.areEqual(mcpServerConfig4.getTrust(), "trust-annotations")) {
                                mcpTrust = McpTrust.TrustAnnotations;
                            } else {
                                mcpTrust = McpTrust.Restricted;
                            }
                            McpTrust mcpTrust2 = mcpTrust;
                            List<String> allowedTools = mcpServerConfig4.getAllowedTools();
                            objM8333openBWLJW6A = new McpConnection(mcpEndpoint, mcpResultStore4, maxCostUnits, previewChars, mcpTrust2, allowedTools != null ? CollectionsKt.toSet(allowedTools) : null, mcpServerConfig4.getName());
                        }
                        objM9749constructorimpl = Result.m9749constructorimpl(objM8333openBWLJW6A);
                        mutableStateFlow = this._health;
                        do {
                            value = mutableStateFlow.getValue();
                            map = value;
                            id = mcpServerConfig4.getId();
                            thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                            if (thM9752exceptionOrNullimpl == null) {
                                List<McpToolDescriptor> list = ((McpConnection) objM9749constructorimpl).getEndpoint().tools();
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                                it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((McpToolDescriptor) it.next()).getName());
                                }
                                mcpHealth = new McpHealth(true, null, arrayList, System.currentTimeMillis());
                            } else {
                                message = thM9752exceptionOrNullimpl.getMessage();
                                if (message == null) {
                                    simpleName = thM9752exceptionOrNullimpl.getClass().getSimpleName();
                                } else {
                                    simpleName = message;
                                }
                                mcpHealth = new McpHealth(false, simpleName, CollectionsKt.emptyList(), System.currentTimeMillis());
                            }
                        } while (!mutableStateFlow.compareAndSet(value, MapsKt.plus(map, TuplesKt.to(id, mcpHealth))));
                        return objM9749constructorimpl;
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mcpResultStore3 = (McpResultStore) mcpServerStore$attempt$1.L$1;
                    mcpServerConfig4 = (McpServerConfig) mcpServerStore$attempt$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objM8333openBWLJW6A = ((Result) obj).getValue();
                    } catch (Exception e3) {
                        e = e3;
                        mcpResultStore2 = mcpResultStore3;
                        mcpServerConfig5 = mcpServerConfig4;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM8333openBWLJW6A = Result.m9749constructorimpl(ResultKt.createFailure(e));
                        mcpServerConfig4 = mcpServerConfig5;
                        mcpResultStore4 = mcpResultStore2;
                    }
                }
                mcpResultStore4 = mcpResultStore3;
            } else {
                ResultKt.throwOnFailure(obj);
                try {
                    if (Intrinsics.areEqual(mcpServerConfig.getTransport(), "stdio")) {
                        mcpResultStore2 = mcpResultStore;
                        str3 = str;
                        mapEmptyMap = MapsKt.emptyMap();
                        mcpServerStore2 = this;
                        mcpServerConfig3 = mcpServerConfig5;
                        mcpServerStore$attempt$1.L$0 = mcpServerConfig5;
                        mcpServerStore$attempt$1.L$1 = mcpResultStore2;
                        mcpServerStore$attempt$1.L$2 = null;
                        mcpServerStore$attempt$1.L$3 = null;
                        mcpServerStore$attempt$1.L$4 = null;
                        mcpServerStore$attempt$1.label = 2;
                        objM8333openBWLJW6A = mcpServerStore2.m8333openBWLJW6A(mcpServerConfig3, mapEmptyMap, str3, mcpServerStore$attempt$1);
                        if (objM8333openBWLJW6A == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mcpServerConfig4 = mcpServerConfig5;
                        mcpResultStore3 = mcpResultStore2;
                        mcpResultStore4 = mcpResultStore3;
                    } else {
                        mcpServerStore$attempt$1.L$0 = mcpServerConfig5;
                        mcpResultStore2 = mcpResultStore;
                        try {
                            mcpServerStore$attempt$1.L$1 = mcpResultStore2;
                            str2 = str;
                            mcpServerStore$attempt$1.L$2 = str2;
                            mcpServerStore$attempt$1.L$3 = this;
                            mcpServerStore$attempt$1.L$4 = mcpServerConfig5;
                            mcpServerStore$attempt$1.label = 1;
                            objAuthHeaders = authHeaders(mcpServerConfig5, mcpServerStore$attempt$1);
                            if (objAuthHeaders == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mcpServerStore = this;
                            mcpServerConfig2 = mcpServerConfig5;
                            Map<String, String> map3 = (Map) objAuthHeaders;
                            str3 = str2;
                            mcpServerConfig3 = mcpServerConfig5;
                            mcpServerConfig5 = mcpServerConfig2;
                            mcpServerStore2 = mcpServerStore;
                            mapEmptyMap = map3;
                            mcpServerStore$attempt$1.L$0 = mcpServerConfig5;
                            mcpServerStore$attempt$1.L$1 = mcpResultStore2;
                            mcpServerStore$attempt$1.L$2 = null;
                            mcpServerStore$attempt$1.L$3 = null;
                            mcpServerStore$attempt$1.L$4 = null;
                            mcpServerStore$attempt$1.label = 2;
                            objM8333openBWLJW6A = mcpServerStore2.m8333openBWLJW6A(mcpServerConfig3, mapEmptyMap, str3, mcpServerStore$attempt$1);
                            if (objM8333openBWLJW6A == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mcpServerConfig4 = mcpServerConfig5;
                            mcpResultStore3 = mcpResultStore2;
                            mcpResultStore4 = mcpResultStore3;
                        } catch (Exception e4) {
                            e = e4;
                            Result.Companion companion5 = Result.INSTANCE;
                            objM8333openBWLJW6A = Result.m9749constructorimpl(ResultKt.createFailure(e));
                            mcpServerConfig4 = mcpServerConfig5;
                            mcpResultStore4 = mcpResultStore2;
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                    mcpResultStore2 = mcpResultStore;
                    Result.Companion companion6 = Result.INSTANCE;
                    objM8333openBWLJW6A = Result.m9749constructorimpl(ResultKt.createFailure(e));
                    mcpServerConfig4 = mcpServerConfig5;
                    mcpResultStore4 = mcpResultStore2;
                }
            }
            if (Result.m9756isSuccessimpl(objM8333openBWLJW6A)) {
                Result.Companion companion7 = Result.INSTANCE;
                McpEndpoint mcpEndpoint2 = (McpEndpoint) objM8333openBWLJW6A;
                Long maxCostUnits2 = mcpServerConfig4.getMaxCostUnits();
                int previewChars2 = mcpServerConfig4.getPreviewChars();
                if (Intrinsics.areEqual(mcpServerConfig4.getTrust(), "trust-annotations")) {
                    mcpTrust = McpTrust.TrustAnnotations;
                } else {
                    mcpTrust = McpTrust.Restricted;
                }
                McpTrust mcpTrust3 = mcpTrust;
                List<String> allowedTools2 = mcpServerConfig4.getAllowedTools();
                objM8333openBWLJW6A = new McpConnection(mcpEndpoint2, mcpResultStore4, maxCostUnits2, previewChars2, mcpTrust3, allowedTools2 != null ? CollectionsKt.toSet(allowedTools2) : null, mcpServerConfig4.getName());
            }
            objM9749constructorimpl = Result.m9749constructorimpl(objM8333openBWLJW6A);
            mutableStateFlow = this._health;
            do {
                value = mutableStateFlow.getValue();
                map = value;
                id = mcpServerConfig4.getId();
                thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                if (thM9752exceptionOrNullimpl == null) {
                    List<McpToolDescriptor> list2 = ((McpConnection) objM9749constructorimpl).getEndpoint().tools();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((McpToolDescriptor) it.next()).getName());
                    }
                    mcpHealth = new McpHealth(true, null, arrayList, System.currentTimeMillis());
                } else {
                    message = thM9752exceptionOrNullimpl.getMessage();
                    if (message == null) {
                        simpleName = thM9752exceptionOrNullimpl.getClass().getSimpleName();
                    } else {
                        simpleName = message;
                    }
                    mcpHealth = new McpHealth(false, simpleName, CollectionsKt.emptyList(), System.currentTimeMillis());
                }
            } while (!mutableStateFlow.compareAndSet(value, MapsKt.plus(map, TuplesKt.to(id, mcpHealth))));
            return objM9749constructorimpl;
        } catch (CancellationException e6) {
            throw e6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:51:0x00df A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, TryCatch #2 {CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:14:0x0038, B:87:0x01cc, B:89:0x01d2, B:90:0x01db, B:18:0x004c, B:80:0x0190, B:82:0x0196, B:83:0x019f, B:19:0x0058, B:69:0x0141, B:71:0x0147, B:72:0x0150, B:26:0x007e, B:47:0x00d5, B:49:0x00d9, B:52:0x00e3, B:62:0x010a, B:65:0x0114, B:64:0x0110, B:51:0x00df, B:29:0x008c, B:31:0x0098, B:33:0x009c, B:35:0x00a2, B:37:0x00a8, B:39:0x00ae, B:42:0x00b6, B:44:0x00ba, B:54:0x00eb, B:55:0x00f4, B:58:0x00f9, B:60:0x00ff, B:73:0x0156, B:74:0x015d, B:75:0x015e, B:77:0x0169, B:84:0x01a4), top: B:95:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0147 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, TryCatch #2 {CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:14:0x0038, B:87:0x01cc, B:89:0x01d2, B:90:0x01db, B:18:0x004c, B:80:0x0190, B:82:0x0196, B:83:0x019f, B:19:0x0058, B:69:0x0141, B:71:0x0147, B:72:0x0150, B:26:0x007e, B:47:0x00d5, B:49:0x00d9, B:52:0x00e3, B:62:0x010a, B:65:0x0114, B:64:0x0110, B:51:0x00df, B:29:0x008c, B:31:0x0098, B:33:0x009c, B:35:0x00a2, B:37:0x00a8, B:39:0x00ae, B:42:0x00b6, B:44:0x00ba, B:54:0x00eb, B:55:0x00f4, B:58:0x00f9, B:60:0x00ff, B:73:0x0156, B:74:0x015d, B:75:0x015e, B:77:0x0169, B:84:0x01a4), top: B:95:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0196 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, TryCatch #2 {CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:14:0x0038, B:87:0x01cc, B:89:0x01d2, B:90:0x01db, B:18:0x004c, B:80:0x0190, B:82:0x0196, B:83:0x019f, B:19:0x0058, B:69:0x0141, B:71:0x0147, B:72:0x0150, B:26:0x007e, B:47:0x00d5, B:49:0x00d9, B:52:0x00e3, B:62:0x010a, B:65:0x0114, B:64:0x0110, B:51:0x00df, B:29:0x008c, B:31:0x0098, B:33:0x009c, B:35:0x00a2, B:37:0x00a8, B:39:0x00ae, B:42:0x00b6, B:44:0x00ba, B:54:0x00eb, B:55:0x00f4, B:58:0x00f9, B:60:0x00ff, B:73:0x0156, B:74:0x015d, B:75:0x015e, B:77:0x0169, B:84:0x01a4), top: B:95:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01d2 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, TryCatch #2 {CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:14:0x0038, B:87:0x01cc, B:89:0x01d2, B:90:0x01db, B:18:0x004c, B:80:0x0190, B:82:0x0196, B:83:0x019f, B:19:0x0058, B:69:0x0141, B:71:0x0147, B:72:0x0150, B:26:0x007e, B:47:0x00d5, B:49:0x00d9, B:52:0x00e3, B:62:0x010a, B:65:0x0114, B:64:0x0110, B:51:0x00df, B:29:0x008c, B:31:0x0098, B:33:0x009c, B:35:0x00a2, B:37:0x00a8, B:39:0x00ae, B:42:0x00b6, B:44:0x00ba, B:54:0x00eb, B:55:0x00f4, B:58:0x00f9, B:60:0x00ff, B:73:0x0156, B:74:0x015d, B:75:0x015e, B:77:0x0169, B:84:0x01a4), top: B:95:0x002e }] */
    /* JADX INFO: renamed from: open-BWLJW6A, reason: not valid java name */
    public final Object m8333openBWLJW6A(McpServerConfig mcpServerConfig, Map<String, String> map, String str, Continuation<? super Result<? extends McpEndpoint>> continuation) {
        McpServerStore$open$1 mcpServerStore$open$1;
        String str2;
        HttpMcpEndpoint httpMcpEndpointM7547connecttZkwj4A;
        LegacySseMcpEndpoint legacySseMcpEndpointM7550connecttZkwj4A;
        McpStdioLauncher mcpStdioLauncher;
        ResolvedMcpPreset resolvedMcpPresetResolvedPreset;
        McpServerConfig mcpServerConfig2;
        List<String> stdioCommand;
        Object objPrepare;
        Map<String, String> mapEmptyMap;
        StdioMcpEndpoint value;
        List<String> listEmptyList;
        McpServerStore mcpServerStore = this;
        String str3 = str;
        if (continuation instanceof McpServerStore$open$1) {
            mcpServerStore$open$1 = (McpServerStore$open$1) continuation;
            if ((mcpServerStore$open$1.label & Integer.MIN_VALUE) != 0) {
                mcpServerStore$open$1.label -= Integer.MIN_VALUE;
            } else {
                mcpServerStore$open$1 = new McpServerStore$open$1(mcpServerStore, continuation);
            }
        } else {
            mcpServerStore$open$1 = new McpServerStore$open$1(mcpServerStore, continuation);
        }
        Object obj = mcpServerStore$open$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = mcpServerStore$open$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String transport = mcpServerConfig.getTransport();
                if (Intrinsics.areEqual(transport, "stdio")) {
                    mcpStdioLauncher = mcpServerStore.stdio;
                    if (mcpStdioLauncher == null) {
                        throw new IllegalStateException("stdio MCP servers are not available on this build");
                    }
                    resolvedMcpPresetResolvedPreset = mcpServerConfig.getPresetId() != null ? resolvedPreset(mcpServerConfig) : null;
                    McpPreset presetSnapshot = mcpServerConfig.getPresetSnapshot();
                    McpPackageSpec packageSpec = presetSnapshot != null ? presetSnapshot.getPackageSpec() : null;
                    if (packageSpec != null) {
                        McpPackageProvisioner mcpPackageProvisioner = mcpServerStore.packageProvisioner;
                        if (mcpPackageProvisioner == null) {
                            throw new SandboxError("mcp_package_unavailable", "Package installation is not available on this device.", true);
                        }
                        boolean zAccepted = mcpServerStore.packageConsent.accepted(packageSpec);
                        mcpServerConfig2 = mcpServerConfig;
                        mcpServerStore$open$1.L$0 = mcpServerConfig2;
                        mcpServerStore$open$1.L$1 = str3;
                        mcpServerStore$open$1.L$2 = mcpStdioLauncher;
                        mcpServerStore$open$1.L$3 = resolvedMcpPresetResolvedPreset;
                        mcpServerStore$open$1.L$4 = mcpServerStore;
                        mcpServerStore$open$1.label = 1;
                        objPrepare = mcpPackageProvisioner.prepare(str3, packageSpec, zAccepted, mcpServerStore$open$1);
                        if (objPrepare == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        List<String> list = (List) objPrepare;
                        if (resolvedMcpPresetResolvedPreset != null) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        stdioCommand = mcpServerStore.composeArgv(list, listEmptyList);
                    } else {
                        mcpServerConfig2 = mcpServerConfig;
                        if (resolvedMcpPresetResolvedPreset == null || (stdioCommand = resolvedMcpPresetResolvedPreset.getArgv()) == null) {
                            stdioCommand = StdioMcpClientKt.parseStdioCommand(mcpServerConfig.getCommand());
                        }
                    }
                } else {
                    str2 = "null cannot be cast to non-null type com.wangzan101.mika.core.cap.mcp.McpEndpoint";
                    if (Intrinsics.areEqual(transport, "http-sse")) {
                        LegacySseMcpEndpoint.Companion companion = LegacySseMcpEndpoint.INSTANCE;
                        String id = mcpServerConfig.getId();
                        String url = mcpServerConfig.getUrl();
                        OkHttpClient okHttpClient = mcpServerStore.http;
                        int timeoutSec = mcpServerConfig.getTimeoutSec();
                        mcpServerStore$open$1.label = 3;
                        legacySseMcpEndpointM7550connecttZkwj4A = companion.m7550connecttZkwj4A(id, url, (128 & 4) != 0 ? new OkHttpClient() : okHttpClient, (128 & 8) != 0 ? MapsKt.emptyMap() : map, (128 & 16) != 0 ? 60 : timeoutSec, (128 & 32) != 0 ? "Saux" : "Saux", (128 & 64) != 0 ? "1" : BuildConfig.VERSION_NAME, (128 & 128) != 0 ? LegacySseMcpEndpoint.PROTOCOL_VERSION : null, mcpServerStore$open$1);
                        if (legacySseMcpEndpointM7550connecttZkwj4A == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (Result.m9756isSuccessimpl(legacySseMcpEndpointM7550connecttZkwj4A)) {
                            Result.Companion companion2 = Result.INSTANCE;
                            LegacySseMcpEndpoint legacySseMcpEndpoint = (LegacySseMcpEndpoint) legacySseMcpEndpointM7550connecttZkwj4A;
                            Intrinsics.checkNotNull(legacySseMcpEndpoint, str2);
                            legacySseMcpEndpointM7550connecttZkwj4A = legacySseMcpEndpoint;
                        }
                        return Result.m9749constructorimpl(legacySseMcpEndpointM7550connecttZkwj4A);
                    }
                    HttpMcpEndpoint.Companion companion3 = HttpMcpEndpoint.INSTANCE;
                    String id2 = mcpServerConfig.getId();
                    String url2 = mcpServerConfig.getUrl();
                    OkHttpClient okHttpClient2 = mcpServerStore.http;
                    int timeoutSec2 = mcpServerConfig.getTimeoutSec();
                    mcpServerStore$open$1.label = 4;
                    httpMcpEndpointM7547connecttZkwj4A = companion3.m7547connecttZkwj4A(id2, url2, (128 & 4) != 0 ? new OkHttpClient() : okHttpClient2, (128 & 8) != 0 ? MapsKt.emptyMap() : map, (128 & 16) != 0 ? 60 : timeoutSec2, (128 & 32) != 0 ? "Saux" : "Saux", (128 & 64) != 0 ? "1" : BuildConfig.VERSION_NAME, (128 & 128) != 0 ? "2025-03-26" : null, mcpServerStore$open$1);
                    if (httpMcpEndpointM7547connecttZkwj4A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (Result.m9756isSuccessimpl(httpMcpEndpointM7547connecttZkwj4A)) {
                        Result.Companion companion4 = Result.INSTANCE;
                        HttpMcpEndpoint httpMcpEndpoint = (HttpMcpEndpoint) httpMcpEndpointM7547connecttZkwj4A;
                        Intrinsics.checkNotNull(httpMcpEndpoint, str2);
                        httpMcpEndpointM7547connecttZkwj4A = httpMcpEndpoint;
                    }
                    return Result.m9749constructorimpl(httpMcpEndpointM7547connecttZkwj4A);
                }
            } else {
                if (i == 1) {
                    mcpServerStore = (McpServerStore) mcpServerStore$open$1.L$4;
                    ResolvedMcpPreset resolvedMcpPreset = (ResolvedMcpPreset) mcpServerStore$open$1.L$3;
                    mcpStdioLauncher = (McpStdioLauncher) mcpServerStore$open$1.L$2;
                    String str4 = (String) mcpServerStore$open$1.L$1;
                    McpServerConfig mcpServerConfig3 = (McpServerConfig) mcpServerStore$open$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    mcpServerConfig2 = mcpServerConfig3;
                    resolvedMcpPresetResolvedPreset = resolvedMcpPreset;
                    str3 = str4;
                    objPrepare = obj;
                    List<String> list2 = (List) objPrepare;
                    if (resolvedMcpPresetResolvedPreset != null || (listEmptyList = resolvedMcpPresetResolvedPreset.getArgv()) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    stdioCommand = mcpServerStore.composeArgv(list2, listEmptyList);
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            ResultKt.throwOnFailure(obj);
                            legacySseMcpEndpointM7550connecttZkwj4A = ((Result) obj).getValue();
                            str2 = "null cannot be cast to non-null type com.wangzan101.mika.core.cap.mcp.McpEndpoint";
                            if (Result.m9756isSuccessimpl(legacySseMcpEndpointM7550connecttZkwj4A)) {
                                Result.Companion companion5 = Result.INSTANCE;
                                LegacySseMcpEndpoint legacySseMcpEndpoint2 = (LegacySseMcpEndpoint) legacySseMcpEndpointM7550connecttZkwj4A;
                                Intrinsics.checkNotNull(legacySseMcpEndpoint2, str2);
                                legacySseMcpEndpointM7550connecttZkwj4A = legacySseMcpEndpoint2;
                            }
                            return Result.m9749constructorimpl(legacySseMcpEndpointM7550connecttZkwj4A);
                        }
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        httpMcpEndpointM7547connecttZkwj4A = ((Result) obj).getValue();
                        str2 = "null cannot be cast to non-null type com.wangzan101.mika.core.cap.mcp.McpEndpoint";
                        if (Result.m9756isSuccessimpl(httpMcpEndpointM7547connecttZkwj4A)) {
                            Result.Companion companion6 = Result.INSTANCE;
                            HttpMcpEndpoint httpMcpEndpoint2 = (HttpMcpEndpoint) httpMcpEndpointM7547connecttZkwj4A;
                            Intrinsics.checkNotNull(httpMcpEndpoint2, str2);
                            httpMcpEndpointM7547connecttZkwj4A = httpMcpEndpoint2;
                        }
                        return Result.m9749constructorimpl(httpMcpEndpointM7547connecttZkwj4A);
                    }
                    ResultKt.throwOnFailure(obj);
                    value = ((Result) obj).getValue();
                }
                if (Result.m9756isSuccessimpl(value)) {
                    Result.Companion companion7 = Result.INSTANCE;
                    StdioMcpEndpoint stdioMcpEndpoint = (StdioMcpEndpoint) value;
                    Intrinsics.checkNotNull(stdioMcpEndpoint, "null cannot be cast to non-null type com.wangzan101.mika.core.cap.mcp.McpEndpoint");
                    value = stdioMcpEndpoint;
                }
                return Result.m9749constructorimpl(value);
            }
            List<String> list3 = stdioCommand;
            String str5 = str3;
            McpStdioLauncher mcpStdioLauncher2 = mcpStdioLauncher;
            if (resolvedMcpPresetResolvedPreset == null || (mapEmptyMap = resolvedMcpPresetResolvedPreset.getEnvironment()) == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            StdioMcpEndpoint.Companion companion8 = StdioMcpEndpoint.INSTANCE;
            String id3 = mcpServerConfig2.getId();
            int timeoutSec3 = mcpServerConfig2.getTimeoutSec();
            mcpServerStore$open$1.L$0 = null;
            mcpServerStore$open$1.L$1 = null;
            mcpServerStore$open$1.L$2 = null;
            mcpServerStore$open$1.L$3 = null;
            mcpServerStore$open$1.L$4 = null;
            mcpServerStore$open$1.label = 2;
            Object objM7556connectLiYkppA = companion8.m7556connectLiYkppA(id3, list3, mcpStdioLauncher2, str5, (256 & 16) != 0 ? MapsKt.emptyMap() : mapEmptyMap, (256 & 32) != 0 ? 60 : timeoutSec3, (256 & 64) != 0 ? "Saux" : "Saux", (256 & 128) != 0 ? "1" : BuildConfig.VERSION_NAME, (256 & 256) != 0 ? "2025-03-26" : null, mcpServerStore$open$1);
            if (objM7556connectLiYkppA == coroutine_suspended) {
                return coroutine_suspended;
            }
            value = objM7556connectLiYkppA;
            if (Result.m9756isSuccessimpl(value)) {
                Result.Companion companion9 = Result.INSTANCE;
                StdioMcpEndpoint stdioMcpEndpoint2 = (StdioMcpEndpoint) value;
                Intrinsics.checkNotNull(stdioMcpEndpoint2, "null cannot be cast to non-null type com.wangzan101.mika.core.cap.mcp.McpEndpoint");
                value = stdioMcpEndpoint2;
            }
            return Result.m9749constructorimpl(value);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Result.Companion companion10 = Result.INSTANCE;
            return Result.m9749constructorimpl(ResultKt.createFailure(e2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object authHeaders(McpServerConfig mcpServerConfig, Continuation<? super Map<String, String>> continuation) throws McpOAuthException {
        AnonymousClass1 anonymousClass1;
        Map mapCreateMapBuilder;
        String str;
        McpOAuthTokens mcpOAuthTokensOauthTokens;
        Map map;
        Object objRefresh;
        Map<String, String> headers;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(mcpServerConfig.getTransport(), "stdio")) {
                return MapsKt.emptyMap();
            }
            if (Intrinsics.areEqual(mcpServerConfig.getAuth(), "fields")) {
                ResolvedMcpPreset resolvedMcpPresetResolvedPreset = resolvedPreset(mcpServerConfig);
                return (resolvedMcpPresetResolvedPreset == null || (headers = resolvedMcpPresetResolvedPreset.getHeaders()) == null) ? mcpServerConfig.getHeaders() : headers;
            }
            mapCreateMapBuilder = MapsKt.createMapBuilder();
            mapCreateMapBuilder.putAll(mcpServerConfig.getHeaders());
            if (Intrinsics.areEqual(mcpServerConfig.getAuth(), "oauth")) {
                mcpOAuthTokensOauthTokens = oauthTokens(mcpServerConfig.getId());
                if (mcpOAuthTokensOauthTokens == null) {
                    throw new McpOAuthException("oauth_login_required", null, 2, null);
                }
                if (McpOAuthTokens.isFresh$default(mcpOAuthTokensOauthTokens, 0L, 1, null)) {
                    map = mapCreateMapBuilder;
                } else {
                    McpOAuth mcpOAuth = this.oauth;
                    anonymousClass1.L$0 = mcpServerConfig;
                    anonymousClass1.L$1 = mapCreateMapBuilder;
                    anonymousClass1.L$2 = mapCreateMapBuilder;
                    anonymousClass1.label = 1;
                    objRefresh = mcpOAuth.refresh(mcpOAuthTokensOauthTokens, anonymousClass1);
                    if (objRefresh == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    map = mapCreateMapBuilder;
                }
                mapCreateMapBuilder.put("Authorization", "Bearer " + mcpOAuthTokensOauthTokens.getAccessToken());
                mapCreateMapBuilder = map;
            } else if (Intrinsics.areEqual(mcpServerConfig.getAuth(), HelperHandoff.KEY_TOKEN) && (str = token(mcpServerConfig.getId())) != null) {
                mapCreateMapBuilder.put("Authorization", "Bearer " + str);
            }
            return MapsKt.build(mapCreateMapBuilder);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Map map2 = (Map) anonymousClass1.L$2;
        map = (Map) anonymousClass1.L$1;
        McpServerConfig mcpServerConfig2 = (McpServerConfig) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        mapCreateMapBuilder = map2;
        mcpServerConfig = mcpServerConfig2;
        objRefresh = obj;
        mcpOAuthTokensOauthTokens = (McpOAuthTokens) objRefresh;
        setOAuthTokens(mcpServerConfig.getId(), mcpOAuthTokensOauthTokens);
        mapCreateMapBuilder.put("Authorization", "Bearer " + mcpOAuthTokensOauthTokens.getAccessToken());
        mapCreateMapBuilder = map;
        return MapsKt.build(mapCreateMapBuilder);
    }

    public final synchronized McpOAuthTokens oauthTokens(String id) {
        McpOAuthTokens mcpOAuthTokens;
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(id, "id");
        String str = loadSecrets().get("oauth:" + id);
        mcpOAuthTokens = null;
        Object obj = null;
        if (str != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                McpServerStore mcpServerStore = this;
                Json json = this.tokenJson;
                json.getSerializersModule();
                objM9749constructorimpl = Result.m9749constructorimpl((McpOAuthTokens) json.decodeFromString(McpOAuthTokens.INSTANCE.serializer(), str));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
                obj = objM9749constructorimpl;
            }
            mcpOAuthTokens = (McpOAuthTokens) obj;
        }
        return mcpOAuthTokens;
    }

    public final synchronized void setOAuthTokens(String id, McpOAuthTokens tokens) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Map<String, String> mutableMap = MapsKt.toMutableMap(loadSecrets());
        Json json = this.tokenJson;
        json.getSerializersModule();
        mutableMap.put("oauth:" + id, json.encodeToString(McpOAuthTokens.INSTANCE.serializer(), tokens));
        saveSecrets(mutableMap);
    }

    public final synchronized void clearOAuth(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Map<String, String> mutableMap = MapsKt.toMutableMap(loadSecrets());
        if (mutableMap.remove("oauth:" + id) != null) {
            saveSecrets(mutableMap);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0124 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0125  */
    /* JADX WARN: Code duplicated, block: B:51:0x018b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x018c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0192 A[Catch: all -> 0x008a, TryCatch #5 {all -> 0x008a, blocks: (B:14:0x003e, B:53:0x018e, B:55:0x0192, B:57:0x0198, B:61:0x01a6, B:62:0x01ae, B:63:0x01af, B:64:0x01b0, B:65:0x01b8, B:24:0x0081), top: B:96:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0198 A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #5 {all -> 0x008a, blocks: (B:14:0x003e, B:53:0x018e, B:55:0x0192, B:57:0x0198, B:61:0x01a6, B:62:0x01ae, B:63:0x01af, B:64:0x01b0, B:65:0x01b8, B:24:0x0081), top: B:96:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:59:0x019e A[Catch: Exception -> 0x01d3, CancellationException -> 0x01e1, TRY_ENTER, TRY_LEAVE, TryCatch #10 {CancellationException -> 0x01e1, Exception -> 0x01d3, blocks: (B:59:0x019e, B:81:0x01cf, B:82:0x01d2, B:36:0x00c9), top: B:103:0x00c9 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01a6 A[Catch: all -> 0x008a, TRY_ENTER, TryCatch #5 {all -> 0x008a, blocks: (B:14:0x003e, B:53:0x018e, B:55:0x0192, B:57:0x0198, B:61:0x01a6, B:62:0x01ae, B:63:0x01af, B:64:0x01b0, B:65:0x01b8, B:24:0x0081), top: B:96:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01af A[Catch: all -> 0x008a, TryCatch #5 {all -> 0x008a, blocks: (B:14:0x003e, B:53:0x018e, B:55:0x0192, B:57:0x0198, B:61:0x01a6, B:62:0x01ae, B:63:0x01af, B:64:0x01b0, B:65:0x01b8, B:24:0x0081), top: B:96:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01b0 A[Catch: all -> 0x008a, TryCatch #5 {all -> 0x008a, blocks: (B:14:0x003e, B:53:0x018e, B:55:0x0192, B:57:0x0198, B:61:0x01a6, B:62:0x01ae, B:63:0x01af, B:64:0x01b0, B:65:0x01b8, B:24:0x0081), top: B:96:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX INFO: renamed from: authorize-0E7RQCE, reason: not valid java name */
    public final Object m8337authorize0E7RQCE(McpServerConfig mcpServerConfig, Function1<? super String, Unit> function1, Continuation<? super Result<McpOAuthTokens>> continuation) {
        McpServerStore$authorize$1 mcpServerStore$authorize$1;
        Throwable th;
        Object obj;
        Closeable closeable;
        LoopbackCallback loopbackCallback;
        McpServerConfig mcpServerConfig2;
        Function1<? super String, Unit> function2;
        Closeable closeable2;
        McpOAuthServer mcpOAuthServer;
        String strRedirectUri;
        Object objRegister$default;
        McpServerConfig mcpServerConfig3;
        Function1<? super String, Unit> function3;
        Closeable closeable3;
        String str;
        McpOAuthServer mcpOAuthServer2;
        Closeable closeable4;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Closeable closeable5;
        Ref.ObjectRef objectRef3;
        Exception exc;
        McpOAuthTokens mcpOAuthTokens;
        if (continuation instanceof McpServerStore$authorize$1) {
            mcpServerStore$authorize$1 = (McpServerStore$authorize$1) continuation;
            if ((mcpServerStore$authorize$1.label & Integer.MIN_VALUE) != 0) {
                mcpServerStore$authorize$1.label -= Integer.MIN_VALUE;
            } else {
                mcpServerStore$authorize$1 = new McpServerStore$authorize$1(this, continuation);
            }
        } else {
            mcpServerStore$authorize$1 = new McpServerStore$authorize$1(this, continuation);
        }
        McpServerStore$authorize$1 mcpServerStore$authorize$2 = mcpServerStore$authorize$1;
        Object objAwait = mcpServerStore$authorize$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = mcpServerStore$authorize$2.label;
        ?? r3 = 1;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objAwait);
                String strValidate = validate(mcpServerConfig);
                if (strValidate != null) {
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m9749constructorimpl(ResultKt.createFailure(new IllegalArgumentException(strValidate)));
                }
                HttpUrl httpUrl = HttpUrl.INSTANCE.parse(mcpServerConfig.getUrl());
                if (httpUrl == null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m9749constructorimpl(ResultKt.createFailure(new IllegalArgumentException("invalid URL")));
                }
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    LoopbackCallback loopbackCallbackOpen$default = LoopbackCallback.Companion.open$default(LoopbackCallback.INSTANCE, 0, 1, null);
                    try {
                        LoopbackCallback loopbackCallback2 = loopbackCallbackOpen$default;
                        McpOAuth mcpOAuth = this.oauth;
                        mcpServerStore$authorize$2.L$0 = mcpServerConfig;
                        mcpServerStore$authorize$2.L$1 = function1;
                        mcpServerStore$authorize$2.L$2 = loopbackCallbackOpen$default;
                        mcpServerStore$authorize$2.L$3 = loopbackCallback2;
                        mcpServerStore$authorize$2.label = 1;
                        Object objDiscover = mcpOAuth.discover(httpUrl, mcpServerStore$authorize$2);
                        if (objDiscover == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = objDiscover;
                        closeable = loopbackCallbackOpen$default;
                        loopbackCallback = loopbackCallback2;
                        mcpServerConfig2 = mcpServerConfig;
                        function2 = function1;
                        mcpOAuthServer = (McpOAuthServer) obj;
                        strRedirectUri = loopbackCallback.redirectUri("127.0.0.1");
                        McpOAuth mcpOAuth2 = this.oauth;
                        mcpServerStore$authorize$2.L$0 = mcpServerConfig2;
                        mcpServerStore$authorize$2.L$1 = function2;
                        mcpServerStore$authorize$2.L$2 = closeable;
                        mcpServerStore$authorize$2.L$3 = loopbackCallback;
                        mcpServerStore$authorize$2.L$4 = mcpOAuthServer;
                        mcpServerStore$authorize$2.L$5 = strRedirectUri;
                        mcpServerStore$authorize$2.label = 2;
                        closeable2 = closeable;
                        objRegister$default = McpOAuth.register$default(mcpOAuth2, mcpOAuthServer, strRedirectUri, null, mcpServerStore$authorize$2, 4, null);
                        if (objRegister$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mcpServerConfig3 = mcpServerConfig2;
                        function3 = function2;
                        objAwait = objRegister$default;
                        closeable3 = closeable2;
                        str = strRedirectUri;
                        mcpOAuthServer2 = mcpOAuthServer;
                        McpOAuthRegistration mcpOAuthRegistration = (McpOAuthRegistration) objAwait;
                        final McpOAuthAttempt mcpOAuthAttemptNewAttempt = this.oauth.newAttempt(str);
                        function3.invoke(this.oauth.authorizeUrl(mcpOAuthServer2, mcpOAuthRegistration, mcpOAuthAttemptNewAttempt, mcpOAuthServer2.getResource()));
                        objectRef = new Ref.ObjectRef();
                        Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                        Function1<? super Map<String, String>, Boolean> function4 = new Function1() { // from class: com.wangzan101.mika.settings.McpServerStore$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Boolean.valueOf(McpServerStore.authorize_0E7RQCE$lambda$69$lambda$67(mcpOAuthAttemptNewAttempt, (Map) obj2));
                            }
                        };
                        objectRef2 = objectRef4;
                        closeable4 = closeable3;
                        McpServerStore$authorize$3$2 mcpServerStore$authorize$3$2 = new McpServerStore$authorize$3$2(this, mcpOAuthAttemptNewAttempt, objectRef4, objectRef, mcpOAuthServer2, mcpOAuthRegistration, mcpServerConfig3, null);
                        mcpServerStore$authorize$2.L$0 = closeable4;
                        mcpServerStore$authorize$2.L$1 = objectRef;
                        mcpServerStore$authorize$2.L$2 = objectRef2;
                        mcpServerStore$authorize$2.L$3 = null;
                        mcpServerStore$authorize$2.L$4 = null;
                        mcpServerStore$authorize$2.L$5 = null;
                        mcpServerStore$authorize$2.label = 3;
                        objAwait = loopbackCallback.await(300000L, function4, mcpServerStore$authorize$3$2, mcpServerStore$authorize$2);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        closeable5 = closeable4;
                        objectRef3 = objectRef;
                        if (((Map) objAwait) == null) {
                            throw new McpOAuthException("oauth_timeout", null, 2, null);
                        }
                        exc = (Exception) objectRef2.element;
                        if (exc != null) {
                            throw exc;
                        }
                        mcpOAuthTokens = (McpOAuthTokens) objectRef3.element;
                        if (mcpOAuthTokens != null) {
                            CloseableKt.closeFinally(closeable5, null);
                            return Result.m9749constructorimpl(mcpOAuthTokens);
                        }
                        throw new McpOAuthException("oauth_no_token", null, 2, null);
                    } catch (Throwable th2) {
                        th = th2;
                        r3 = loopbackCallbackOpen$default;
                        throw th;
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    return Result.m9749constructorimpl(ResultKt.createFailure(e2));
                }
            }
            if (i != 1) {
                if (i == 2) {
                    str = (String) mcpServerStore$authorize$2.L$5;
                    McpOAuthServer mcpOAuthServer3 = (McpOAuthServer) mcpServerStore$authorize$2.L$4;
                    LoopbackCallback loopbackCallback3 = (LoopbackCallback) mcpServerStore$authorize$2.L$3;
                    Closeable closeable6 = (Closeable) mcpServerStore$authorize$2.L$2;
                    function3 = (Function1) mcpServerStore$authorize$2.L$1;
                    McpServerConfig mcpServerConfig4 = (McpServerConfig) mcpServerStore$authorize$2.L$0;
                    try {
                        ResultKt.throwOnFailure(objAwait);
                        loopbackCallback = loopbackCallback3;
                        closeable3 = closeable6;
                        mcpServerConfig3 = mcpServerConfig4;
                        mcpOAuthServer2 = mcpOAuthServer3;
                        try {
                            McpOAuthRegistration mcpOAuthRegistration2 = (McpOAuthRegistration) objAwait;
                            final McpOAuthAttempt mcpOAuthAttemptNewAttempt2 = this.oauth.newAttempt(str);
                            function3.invoke(this.oauth.authorizeUrl(mcpOAuthServer2, mcpOAuthRegistration2, mcpOAuthAttemptNewAttempt2, mcpOAuthServer2.getResource()));
                            objectRef = new Ref.ObjectRef();
                            Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
                            Function1<? super Map<String, String>, Boolean> function5 = new Function1() { // from class: com.wangzan101.mika.settings.McpServerStore$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(McpServerStore.authorize_0E7RQCE$lambda$69$lambda$67(mcpOAuthAttemptNewAttempt2, (Map) obj2));
                                }
                            };
                            objectRef2 = objectRef5;
                            closeable4 = closeable3;
                            try {
                                McpServerStore$authorize$3$2 mcpServerStore$authorize$3$3 = new McpServerStore$authorize$3$2(this, mcpOAuthAttemptNewAttempt2, objectRef5, objectRef, mcpOAuthServer2, mcpOAuthRegistration2, mcpServerConfig3, null);
                                mcpServerStore$authorize$2.L$0 = closeable4;
                                mcpServerStore$authorize$2.L$1 = objectRef;
                                mcpServerStore$authorize$2.L$2 = objectRef2;
                                mcpServerStore$authorize$2.L$3 = null;
                                mcpServerStore$authorize$2.L$4 = null;
                                mcpServerStore$authorize$2.L$5 = null;
                                mcpServerStore$authorize$2.label = 3;
                                objAwait = loopbackCallback.await(300000L, function5, mcpServerStore$authorize$3$3, mcpServerStore$authorize$2);
                                if (objAwait == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                closeable5 = closeable4;
                                objectRef3 = objectRef;
                            } catch (Throwable th3) {
                                th = th3;
                                th = th;
                                r3 = closeable4;
                                try {
                                    throw th;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(r3, th);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            closeable4 = closeable3;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r3 = closeable6;
                        throw th;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef2 = (Ref.ObjectRef) mcpServerStore$authorize$2.L$2;
                    objectRef3 = (Ref.ObjectRef) mcpServerStore$authorize$2.L$1;
                    closeable5 = (Closeable) mcpServerStore$authorize$2.L$0;
                    ResultKt.throwOnFailure(objAwait);
                }
                if (((Map) objAwait) == null) {
                    throw new McpOAuthException("oauth_timeout", null, 2, null);
                }
                exc = (Exception) objectRef2.element;
                if (exc != null) {
                    throw exc;
                }
                mcpOAuthTokens = (McpOAuthTokens) objectRef3.element;
                if (mcpOAuthTokens != null) {
                    CloseableKt.closeFinally(closeable5, null);
                    return Result.m9749constructorimpl(mcpOAuthTokens);
                }
                throw new McpOAuthException("oauth_no_token", null, 2, null);
            }
            LoopbackCallback loopbackCallback4 = (LoopbackCallback) mcpServerStore$authorize$2.L$3;
            Closeable closeable7 = (Closeable) mcpServerStore$authorize$2.L$2;
            Function1<? super String, Unit> function6 = (Function1) mcpServerStore$authorize$2.L$1;
            McpServerConfig mcpServerConfig5 = (McpServerConfig) mcpServerStore$authorize$2.L$0;
            ResultKt.throwOnFailure(objAwait);
            loopbackCallback = loopbackCallback4;
            closeable = closeable7;
            function2 = function6;
            obj = objAwait;
            mcpServerConfig2 = mcpServerConfig5;
            try {
                mcpOAuthServer = (McpOAuthServer) obj;
                strRedirectUri = loopbackCallback.redirectUri("127.0.0.1");
                McpOAuth mcpOAuth3 = this.oauth;
                mcpServerStore$authorize$2.L$0 = mcpServerConfig2;
                mcpServerStore$authorize$2.L$1 = function2;
                mcpServerStore$authorize$2.L$2 = closeable;
                mcpServerStore$authorize$2.L$3 = loopbackCallback;
                mcpServerStore$authorize$2.L$4 = mcpOAuthServer;
                mcpServerStore$authorize$2.L$5 = strRedirectUri;
                mcpServerStore$authorize$2.label = 2;
                closeable2 = closeable;
                try {
                    objRegister$default = McpOAuth.register$default(mcpOAuth3, mcpOAuthServer, strRedirectUri, null, mcpServerStore$authorize$2, 4, null);
                    if (objRegister$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mcpServerConfig3 = mcpServerConfig2;
                    function3 = function2;
                    objAwait = objRegister$default;
                    closeable3 = closeable2;
                    str = strRedirectUri;
                    mcpOAuthServer2 = mcpOAuthServer;
                    McpOAuthRegistration mcpOAuthRegistration3 = (McpOAuthRegistration) objAwait;
                    final McpOAuthAttempt mcpOAuthAttemptNewAttempt3 = this.oauth.newAttempt(str);
                    function3.invoke(this.oauth.authorizeUrl(mcpOAuthServer2, mcpOAuthRegistration3, mcpOAuthAttemptNewAttempt3, mcpOAuthServer2.getResource()));
                    objectRef = new Ref.ObjectRef();
                    Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                    Function1<? super Map<String, String>, Boolean> function7 = new Function1() { // from class: com.wangzan101.mika.settings.McpServerStore$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(McpServerStore.authorize_0E7RQCE$lambda$69$lambda$67(mcpOAuthAttemptNewAttempt3, (Map) obj2));
                        }
                    };
                    objectRef2 = objectRef6;
                    closeable4 = closeable3;
                    McpServerStore$authorize$3$2 mcpServerStore$authorize$3$4 = new McpServerStore$authorize$3$2(this, mcpOAuthAttemptNewAttempt3, objectRef6, objectRef, mcpOAuthServer2, mcpOAuthRegistration3, mcpServerConfig3, null);
                    mcpServerStore$authorize$2.L$0 = closeable4;
                    mcpServerStore$authorize$2.L$1 = objectRef;
                    mcpServerStore$authorize$2.L$2 = objectRef2;
                    mcpServerStore$authorize$2.L$3 = null;
                    mcpServerStore$authorize$2.L$4 = null;
                    mcpServerStore$authorize$2.L$5 = null;
                    mcpServerStore$authorize$2.label = 3;
                    objAwait = loopbackCallback.await(300000L, function7, mcpServerStore$authorize$3$4, mcpServerStore$authorize$2);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    closeable5 = closeable4;
                    objectRef3 = objectRef;
                    if (((Map) objAwait) == null) {
                        throw new McpOAuthException("oauth_timeout", null, 2, null);
                    }
                    exc = (Exception) objectRef2.element;
                    if (exc != null) {
                        throw exc;
                    }
                    mcpOAuthTokens = (McpOAuthTokens) objectRef3.element;
                    if (mcpOAuthTokens != null) {
                        CloseableKt.closeFinally(closeable5, null);
                        return Result.m9749constructorimpl(mcpOAuthTokens);
                    }
                    throw new McpOAuthException("oauth_no_token", null, 2, null);
                } catch (Throwable th7) {
                    th = th7;
                    th = th;
                    r3 = closeable2;
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
                closeable2 = closeable;
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean authorize_0E7RQCE$lambda$69$lambda$67(McpOAuthAttempt mcpOAuthAttempt, Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.get("state"), mcpOAuthAttempt.getState());
    }

    private final McpHealth healthFailure(Throwable e) {
        String message = e.getMessage();
        return new McpHealth(false, message == null ? e.getClass().getSimpleName() : message, CollectionsKt.emptyList(), System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String oauthPage(boolean ok) {
        if (ok) {
            return "<html><body><h3>Mika: 登录成功</h3><p>Sign-in complete. You can return to Mika.</p></body></html>";
        }
        return "<html><body><h3>Mika: 登录失败</h3><p>Sign-in failed. Return to Mika and try again.</p></body></html>";
    }

    private final List<McpServerConfig> loadServers() {
        Object objM9749constructorimpl;
        List listEmptyList;
        try {
            Result.Companion companion = Result.INSTANCE;
            McpServerStore mcpServerStore = this;
            if (this.file.isFile()) {
                Json json = this.json;
                String text$default = FilesKt.readText$default(this.file, null, 1, null);
                json.getSerializersModule();
                listEmptyList = (List) json.decodeFromString(new ArrayListSerializer(McpServerConfig.INSTANCE.serializer()), text$default);
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            objM9749constructorimpl = Result.m9749constructorimpl(listEmptyList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList2 = CollectionsKt.emptyList();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = listEmptyList2;
        }
        return (List) objM9749constructorimpl;
    }

    private final void saveConfigs(final List<McpServerConfig> configs) throws IOException {
        atomicWrite(this.file, new Function0() { // from class: com.wangzan101.mika.settings.McpServerStore$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return McpServerStore.saveConfigs$lambda$71(this.f$0, configs);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String saveConfigs$lambda$71(McpServerStore mcpServerStore, List list) {
        Json json = mcpServerStore.json;
        json.getSerializersModule();
        return json.encodeToString(new ArrayListSerializer(McpServerConfig.INSTANCE.serializer()), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> loadSecrets() {
        Object objM9749constructorimpl;
        Map mapEmptyMap;
        try {
            Result.Companion companion = Result.INSTANCE;
            McpServerStore mcpServerStore = this;
            if (this.secretsFile.isFile()) {
                Set<Map.Entry<String, JsonElement>> setEntrySet = JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(new String(this.cipher.decrypt(FilesKt.readBytes(this.secretsFile)), Charsets.UTF_8))).entrySet();
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Pair pair = TuplesKt.to((String) entry.getKey(), JsonElementKt.getJsonPrimitive((JsonElement) entry.getValue()).getContent());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                mapEmptyMap = linkedHashMap;
            } else {
                mapEmptyMap = MapsKt.emptyMap();
            }
            objM9749constructorimpl = Result.m9749constructorimpl(mapEmptyMap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Map mapEmptyMap2 = MapsKt.emptyMap();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = mapEmptyMap2;
        }
        return (Map) objM9749constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] saveSecrets$lambda$75(McpServerStore mcpServerStore, String str) {
        KeyCipher keyCipher = mcpServerStore.cipher;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return keyCipher.encrypt(bytes);
    }

    private final void atomicWrite(File target, final Function0<String> text) throws IOException {
        atomicWriteBytes(target, new Function0() { // from class: com.wangzan101.mika.settings.McpServerStore$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return McpServerStore.atomicWrite$lambda$76(text);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] atomicWrite$lambda$76(Function0 function0) {
        byte[] bytes = ((String) function0.invoke()).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    private final void atomicWriteBytes(File target, Function0<byte[]> bytes) throws IOException {
        this.dir.mkdirs();
        File file = new File(target.getPath() + ".tmp");
        FilesKt.writeBytes(file, bytes.invoke());
        Files.move(file.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }

    private final boolean isLocalHost(String host) {
        return LocalHosts.INSTANCE.isPrivateOrMesh(host);
    }

    private final boolean isBlockedHost(String host) {
        return Intrinsics.areEqual(host, "169.254.169.254") || Intrinsics.areEqual(host, "metadata.google.internal") || StringsKt.startsWith$default(host, "169.254.", false, 2, (Object) null) || Intrinsics.areEqual(host, "0.0.0.0") || Intrinsics.areEqual(host, "::") || Intrinsics.areEqual(host, "[::]") || StringsKt.startsWith$default(host, "fd00:ec2:", false, 2, (Object) null) || StringsKt.startsWith$default(host, "fe80:", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveSecrets(Map<String, String> secrets) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(secrets.size()));
        Iterator<T> it = secrets.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), JsonElementKt.JsonPrimitive((String) entry.getValue()));
        }
        final String string = new JsonObject(linkedHashMap).toString();
        atomicWriteBytes(this.secretsFile, new Function0() { // from class: com.wangzan101.mika.settings.McpServerStore$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return McpServerStore.saveSecrets$lambda$75(this.f$0, string);
            }
        });
    }
}
