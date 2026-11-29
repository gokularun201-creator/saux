package com.wangzan101.mika.settings;

import android.content.Context;
import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.core.agent.GroupWeights;
import com.wangzan101.mika.core.agent.ModelHealthRegistry;
import com.wangzan101.mika.core.agent.StickyTable;
import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.GroupMember;
import com.wangzan101.mika.core.model.ModelCatalog;
import com.wangzan101.mika.core.model.ModelEndpoint;
import com.wangzan101.mika.core.model.ModelGroup;
import com.wangzan101.mika.core.model.ModelListResult;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.model.Usage;
import com.wangzan101.mika.core.model.chatgpt.ChatGptAuth;
import com.wangzan101.mika.core.model.chatgpt.ChatGptTokens;
import com.wangzan101.mika.core.model.oauth.AccountTokens;
import com.wangzan101.mika.core.model.oauth.OpenRouterAuth;
import com.wangzan101.mika.core.model.oauth.XaiAuth;
import com.wangzan101.mika.core.model.usage.ProactiveBudget;
import com.wangzan101.mika.core.model.usage.UsageSink;
import com.wangzan101.mika.core.model.usage.UsageSource;
import com.wangzan101.mika.core.net.NetProxy;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: ProviderStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u0097\u00012\u00020\u0001:\u0006\u0095\u0001\u0096\u0001\u0097\u0001B\u0093\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012D\b\u0002\u0010\u000f\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u0012,\b\u0002\u0010\u001e\u001a&\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#\u0018\u00010\u001f¢\u0006\u0004\b$\u0010%J\f\u0010}\u001a\b\u0012\u0004\u0012\u00020 0SJ\u0010\u0010~\u001a\u0004\u0018\u00010T2\u0006\u0010\u007f\u001a\u00020\nJ\u0014\u0010\u0080\u0001\u001a\u00030\u0081\u0001*\u00020 H\u0000¢\u0006\u0003\b\u0082\u0001J\u001d\u0010\u0083\u0001\u001a\u00020\n*\u00030\u0084\u00012\u0007\u0010\u0085\u0001\u001a\u00020\nH\u0000¢\u0006\u0003\b\u0086\u0001J#\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u0001*\u00030\u0084\u00012\u0007\u0010\u0085\u0001\u001a\u00020\nH\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\"\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u000b*\u00030\u0084\u00012\u0007\u0010\u0085\u0001\u001a\u00020\nH\u0000¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J.\u0010\u008e\u0001\u001a\u00030\u0081\u00012\b\u0010\u008f\u0001\u001a\u00030\u0090\u00012\u0007\u0010\u0091\u0001\u001a\u00020\n2\u0007\u0010\u0092\u0001\u001a\u00020\n2\b\u0010\u0093\u0001\u001a\u00030\u0094\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010\u000e\u001a\u00020\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/RR\u0010\u000f\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010X\u0080\u0004¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010-R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010-R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010-R6\u0010\u001e\u001a$\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\u001fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020@0?X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR \u0010C\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020D0?X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010BR\u0014\u0010F\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010HR\u0014\u0010K\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010HR\u0014\u0010M\u001a\u00020NX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR \u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0S0RX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR\u001d\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0S0X¢\u0006\b\n\u0000\u001a\u0004\bY\u0010ZR&\u0010[\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00120RX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010VR&\u0010]\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00120XX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u0010ZR \u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0S0RX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b`\u0010VR\u001d\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0S0X¢\u0006\b\n\u0000\u001a\u0004\bb\u0010ZR\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020d0RX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\be\u0010VR\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020d0X¢\u0006\b\n\u0000\u001a\u0004\bg\u0010ZR \u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0S0RX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bj\u0010VR\u001d\u0010k\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0S0X¢\u0006\b\n\u0000\u001a\u0004\bl\u0010ZR\u0014\u0010m\u001a\u00020nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bo\u0010pR\u0014\u0010q\u001a\u00020rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bs\u0010tR\u0014\u0010u\u001a\u00020vX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bw\u0010xR&\u0010y\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010B\"\u0004\b{\u0010|¨\u0006\u0098\u0001"}, d2 = {"Lcom/wangzan101/mika/settings/ProviderStore;", "", "dir", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "usage", "Lcom/wangzan101/mika/core/model/usage/UsageSink;", "dailyUsage", "Lkotlin/Function1;", "", "", "newId", "Lkotlin/Function0;", "userAgent", "modelLister", "Lkotlin/Function5;", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/core/model/ModelListResult;", "chatGptAuth", "Lcom/wangzan101/mika/core/model/chatgpt/ChatGptAuth;", "xaiAuth", "Lcom/wangzan101/mika/core/model/oauth/XaiAuth;", "openRouterAuth", "Lcom/wangzan101/mika/core/model/oauth/OpenRouterAuth;", "proactiveUsage", "proactiveLimit", "proactiveCalls", "modelFactory", "Lkotlin/Function4;", "Lcom/wangzan101/mika/settings/ProviderConfig;", "Lcom/wangzan101/mika/core/model/ModelEndpoint;", "Lcom/wangzan101/mika/settings/ClientSetup;", "Lcom/wangzan101/mika/core/model/ChatModel;", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;Lcom/wangzan101/mika/core/model/usage/UsageSink;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function5;Lcom/wangzan101/mika/core/model/chatgpt/ChatGptAuth;Lcom/wangzan101/mika/core/model/oauth/XaiAuth;Lcom/wangzan101/mika/core/model/oauth/OpenRouterAuth;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;)V", "getCipher$app_release", "()Lcom/wangzan101/mika/settings/KeyCipher;", "getUsage$app_release", "()Lcom/wangzan101/mika/core/model/usage/UsageSink;", "getDailyUsage$app_release", "()Lkotlin/jvm/functions/Function1;", "getNewId$app_release", "()Lkotlin/jvm/functions/Function0;", "getUserAgent$app_release", "()Ljava/lang/String;", "getModelLister$app_release", "()Lkotlin/jvm/functions/Function5;", "Lkotlin/jvm/functions/Function5;", "getChatGptAuth", "()Lcom/wangzan101/mika/core/model/chatgpt/ChatGptAuth;", "getXaiAuth", "()Lcom/wangzan101/mika/core/model/oauth/XaiAuth;", "getOpenRouterAuth", "()Lcom/wangzan101/mika/core/model/oauth/OpenRouterAuth;", "getProactiveUsage$app_release", "getProactiveLimit$app_release", "getProactiveCalls$app_release", "getModelFactory$app_release", "()Lkotlin/jvm/functions/Function4;", "chatGptTokens", "", "Lcom/wangzan101/mika/core/model/chatgpt/ChatGptTokens;", "getChatGptTokens$app_release", "()Ljava/util/Map;", "accountTokens", "Lcom/wangzan101/mika/core/model/oauth/AccountTokens;", "getAccountTokens$app_release", "configFile", "getConfigFile$app_release", "()Ljava/io/File;", "keyFile", "getKeyFile$app_release", "chatGptHostFile", "getChatGptHostFile$app_release", "json", "Lkotlinx/serialization/json/Json;", "getJson$app_release", "()Lkotlinx/serialization/json/Json;", "_providers", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/settings/Provider;", "get_providers$app_release", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "providers", "Lkotlinx/coroutines/flow/StateFlow;", "getProviders", "()Lkotlinx/coroutines/flow/StateFlow;", "_providerKeyRevisions", "get_providerKeyRevisions$app_release", "providerKeyRevisions", "getProviderKeyRevisions$app_release", "_configs", "get_configs$app_release", "configs", "getConfigs", "_roles", "Lcom/wangzan101/mika/settings/RoleChoices;", "get_roles$app_release", "roles", "getRoles", "_groups", "Lcom/wangzan101/mika/core/model/ModelGroup;", "get_groups$app_release", "groups", "getGroups", "health", "Lcom/wangzan101/mika/core/agent/ModelHealthRegistry;", "getHealth$app_release", "()Lcom/wangzan101/mika/core/agent/ModelHealthRegistry;", "sticky", "Lcom/wangzan101/mika/core/agent/StickyTable;", "getSticky$app_release", "()Lcom/wangzan101/mika/core/agent/StickyTable;", "weights", "Lcom/wangzan101/mika/core/agent/GroupWeights;", "getWeights$app_release", "()Lcom/wangzan101/mika/core/agent/GroupWeights;", "keys", "getKeys$app_release", "setKeys$app_release", "(Ljava/util/Map;)V", "list", "provider", "id", "canUseForChat", "", "canUseForChat$app_release", "str", "Lkotlinx/serialization/json/JsonObject;", "k", "str$app_release", "positiveInt", "", "positiveInt$app_release", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "positiveLong", "positiveLong$app_release", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Long;", "use", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/model/ModelRole;", "providerId", ProviderStore.USE_MODEL, "caps", "Lcom/wangzan101/mika/core/model/Capabilities;", "GroundingTarget", "Owner", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderStore {
    public static final String CHATGPT_HOST_FILE = "chatgpt-host.json";
    public static final String CHATGPT_NAME = "ChatGPT";
    public static final String CONFIG_FILE = "providers.json";
    public static final String KEY_FILE = "provider-keys.json";
    public static final int LEGACY_DEFAULT_CONTEXT_TOKENS = 64000;
    public static final String OPENROUTER_NAME = "OpenRouter";
    public static final String OPENROUTER_SIGN_IN = "openrouter";
    public static final String PROBE_ID = "probe";
    public static final int PROBE_MAX_TOKENS = 1024;
    public static final String PROBE_SYSTEM = "This is a connection test. Call the get_time tool now. Do not answer with text.";
    public static final String PROBE_TEXT = "What time is it? Use the get_time tool.";
    public static final String USE_GROUP = "group";
    public static final String USE_MAIN = "main";
    public static final String USE_MODEL = "model";
    public static final String USE_NONE = "none";
    public static final String XAI_ACCOUNT = "xAI";
    public static final String XAI_NAME = "xAI / Grok";
    private final MutableStateFlow<List<ProviderConfig>> _configs;
    private final MutableStateFlow<List<ModelGroup>> _groups;
    private final MutableStateFlow<Map<String, Long>> _providerKeyRevisions;
    private final MutableStateFlow<List<Provider>> _providers;
    private final MutableStateFlow<RoleChoices> _roles;
    private final Map<String, AccountTokens> accountTokens;
    private final ChatGptAuth chatGptAuth;
    private final File chatGptHostFile;
    private final Map<String, ChatGptTokens> chatGptTokens;
    private final KeyCipher cipher;
    private final File configFile;
    private final StateFlow<List<ProviderConfig>> configs;
    private final Function1<String, Long> dailyUsage;
    private final StateFlow<List<ModelGroup>> groups;
    private final ModelHealthRegistry health;
    private final Json json;
    private final File keyFile;
    private Map<String, String> keys;
    private final Function4<ProviderConfig, String, ModelEndpoint, ClientSetup, ChatModel> modelFactory;
    private final Function5<ProviderConfig.Kind, String, String, Map<String, String>, Continuation<? super ModelListResult>, Object> modelLister;
    private final Function0<String> newId;
    private final OpenRouterAuth openRouterAuth;
    private final Function0<Long> proactiveCalls;
    private final Function0<Long> proactiveLimit;
    private final Function0<Long> proactiveUsage;
    private final StateFlow<Map<String, Long>> providerKeyRevisions;
    private final StateFlow<List<Provider>> providers;
    private final StateFlow<RoleChoices> roles;
    private final StickyTable sticky;
    private final UsageSink usage;
    private final String userAgent;
    private final GroupWeights weights;
    private final XaiAuth xaiAuth;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<OkHttpClient> http$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.settings.ProviderStore$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ProviderStore.http_delegate$lambda$15();
        }
    });
    private static final Lazy<OkHttpClient> shortHttp$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.settings.ProviderStore$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ProviderStore.shortHttp_delegate$lambda$16();
        }
    });
    private static final Lazy<ModelCatalog> catalog$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.settings.ProviderStore$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ProviderStore.catalog_delegate$lambda$17();
        }
    });
    private static final Lazy<ChatGptAuth> defaultChatGptAuth$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.settings.ProviderStore$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ProviderStore.defaultChatGptAuth_delegate$lambda$18();
        }
    });
    private static final Lazy<OpenRouterAuth> defaultOpenRouterAuth$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.settings.ProviderStore$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ProviderStore.defaultOpenRouterAuth_delegate$lambda$19();
        }
    });
    private static final Lazy<XaiAuth> defaultXaiAuth$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.settings.ProviderStore$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ProviderStore.defaultXaiAuth_delegate$lambda$20();
        }
    });
    private static final ToolSpec PROBE_TOOL = new ToolSpec("get_time", "Returns the current time.", "{\"type\":\"object\",\"properties\":{}}");

    /* JADX INFO: compiled from: ProviderStore.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/settings/ProviderStore$Owner;", "", "providers", "Lcom/wangzan101/mika/settings/ProviderStore;", "getProviders", "()Lcom/wangzan101/mika/settings/ProviderStore;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Owner {
        ProviderStore getProviders();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long _init_$lambda$2() {
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long _init_$lambda$4() {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.lang.Object, kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Long>, kotlin.jvm.functions.Function1<java.lang.String, java.lang.Long>] */
    /* JADX WARN: Type inference failed for: r22v0, types: [java.lang.Object, kotlin.jvm.functions.Function5<? super com.wangzan101.mika.settings.ProviderConfig$Kind, ? super java.lang.String, ? super java.lang.String, ? super java.util.Map<java.lang.String, java.lang.String>, ? super kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.model.ModelListResult>, ? extends java.lang.Object>, kotlin.jvm.functions.Function5<com.wangzan101.mika.settings.ProviderConfig$Kind, java.lang.String, java.lang.String, java.util.Map<java.lang.String, java.lang.String>, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.model.ModelListResult>, java.lang.Object>] */
    public ProviderStore(File dir, KeyCipher cipher, UsageSink usage, Function1<? super String, Long> dailyUsage, Function0<String> newId, String userAgent, Function5<? super ProviderConfig.Kind, ? super String, ? super String, ? super Map<String, String>, ? super Continuation<? super ModelListResult>, ? extends Object> modelLister, ChatGptAuth chatGptAuth, XaiAuth xaiAuth, OpenRouterAuth openRouterAuth, Function0<Long> proactiveUsage, Function0<Long> proactiveLimit, Function0<Long> proactiveCalls, Function4<? super ProviderConfig, ? super String, ? super ModelEndpoint, ? super ClientSetup, ? extends ChatModel> function4) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        Intrinsics.checkNotNullParameter(usage, "usage");
        Intrinsics.checkNotNullParameter(dailyUsage, "dailyUsage");
        Intrinsics.checkNotNullParameter(newId, "newId");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        Intrinsics.checkNotNullParameter(modelLister, "modelLister");
        Intrinsics.checkNotNullParameter(chatGptAuth, "chatGptAuth");
        Intrinsics.checkNotNullParameter(xaiAuth, "xaiAuth");
        Intrinsics.checkNotNullParameter(openRouterAuth, "openRouterAuth");
        Intrinsics.checkNotNullParameter(proactiveUsage, "proactiveUsage");
        Intrinsics.checkNotNullParameter(proactiveLimit, "proactiveLimit");
        Intrinsics.checkNotNullParameter(proactiveCalls, "proactiveCalls");
        this.cipher = cipher;
        this.usage = usage;
        this.dailyUsage = dailyUsage;
        this.newId = newId;
        this.userAgent = userAgent;
        this.modelLister = modelLister;
        this.chatGptAuth = chatGptAuth;
        this.xaiAuth = xaiAuth;
        this.openRouterAuth = openRouterAuth;
        this.proactiveUsage = proactiveUsage;
        this.proactiveLimit = proactiveLimit;
        this.proactiveCalls = proactiveCalls;
        this.modelFactory = function4 == null ? new ProviderStore$modelFactory$1(this) : function4;
        this.chatGptTokens = new LinkedHashMap();
        this.accountTokens = new LinkedHashMap();
        this.configFile = new File(dir, CONFIG_FILE);
        this.keyFile = new File(dir, KEY_FILE);
        this.chatGptHostFile = new File(dir, CHATGPT_HOST_FILE);
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.settings.ProviderStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderStore.json$lambda$5((JsonBuilder) obj);
            }
        }, 1, null);
        MutableStateFlow<List<Provider>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._providers = MutableStateFlow;
        this.providers = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Map<String, Long>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this._providerKeyRevisions = MutableStateFlow2;
        this.providerKeyRevisions = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<List<ProviderConfig>> MutableStateFlow3 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._configs = MutableStateFlow3;
        this.configs = FlowKt.asStateFlow(MutableStateFlow3);
        MutableStateFlow<RoleChoices> MutableStateFlow4 = StateFlowKt.MutableStateFlow(new RoleChoices(null, null, null, null, null, null, null, null, 255, null));
        this._roles = MutableStateFlow4;
        this.roles = FlowKt.asStateFlow(MutableStateFlow4);
        MutableStateFlow<List<ModelGroup>> MutableStateFlow5 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._groups = MutableStateFlow5;
        this.groups = FlowKt.asStateFlow(MutableStateFlow5);
        this.health = new ModelHealthRegistry(null, 1, false ? 1 : 0);
        this.sticky = new StickyTable(0, 1, null);
        this.weights = new GroupWeights();
        this.keys = MapsKt.emptyMap();
        dir.mkdirs();
        ProviderPersistenceKt.load(this);
    }

    /* JADX INFO: renamed from: getCipher$app_release, reason: from getter */
    public final KeyCipher getCipher() {
        return this.cipher;
    }

    public /* synthetic */ ProviderStore(File file, KeyCipher keyCipher, UsageSink usageSink, Function1 function1, Function0 function0, String str, Function5 function5, ChatGptAuth chatGptAuth, XaiAuth xaiAuth, OpenRouterAuth openRouterAuth, Function0 function2, Function0 function3, Function0 function4, Function4 function6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, keyCipher, (i & 4) != 0 ? new UsageSink() { // from class: com.wangzan101.mika.settings.ProviderStore.1
            @Override // com.wangzan101.mika.core.model.usage.UsageSink
            public final void record(UsageSource usageSource, Usage usage) {
                Intrinsics.checkNotNullParameter(usageSource, "<unused var>");
            }

            @Override // com.wangzan101.mika.core.model.usage.UsageSink
            public void record(UsageSource usageSource, Usage usage, int i2) {
                UsageSink.DefaultImpls.record(this, usageSource, usage, i2);
            }
        } : usageSink, (i & 8) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ProviderStore$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(ProviderStore._init_$lambda$0((String) obj));
            }
        } : function1, (i & 16) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ProviderStore$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProviderStore._init_$lambda$1();
            }
        } : function0, (i & 32) != 0 ? "Saux" : str, (i & 64) != 0 ? new AnonymousClass4(INSTANCE) : function5, (i & 128) != 0 ? INSTANCE.getDefaultChatGptAuth$app_release() : chatGptAuth, (i & 256) != 0 ? INSTANCE.getDefaultXaiAuth$app_release() : xaiAuth, (i & 512) != 0 ? INSTANCE.getDefaultOpenRouterAuth$app_release() : openRouterAuth, (i & 1024) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ProviderStore$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(ProviderStore._init_$lambda$2());
            }
        } : function2, (i & 2048) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ProviderStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(ProactiveBudget.DEFAULT_DAILY_LIMIT);
            }
        } : function3, (i & 4096) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ProviderStore$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(ProviderStore._init_$lambda$4());
            }
        } : function4, (i & 8192) != 0 ? null : function6);
    }

    /* JADX INFO: renamed from: getUsage$app_release, reason: from getter */
    public final UsageSink getUsage() {
        return this.usage;
    }

    public final Function1<String, Long> getDailyUsage$app_release() {
        return this.dailyUsage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$1() {
        return UUID.randomUUID().toString();
    }

    public final Function0<String> getNewId$app_release() {
        return this.newId;
    }

    /* JADX INFO: renamed from: getUserAgent$app_release, reason: from getter */
    public final String getUserAgent() {
        return this.userAgent;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ProviderStore$4, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function5<ProviderConfig.Kind, String, String, Map<String, ? extends String>, Continuation<? super ModelListResult>, Object>, SuspendFunction {
        AnonymousClass4(Object obj) {
            super(5, obj, Companion.class, "listAvailable", "listAvailable(Lcom/wangzan101/mika/settings/ProviderConfig$Kind;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProviderConfig.Kind kind, String str, String str2, Map<String, String> map, Continuation<? super ModelListResult> continuation) {
            return ((Companion) this.receiver).listAvailable(kind, str, str2, map, continuation);
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Object invoke(ProviderConfig.Kind kind, String str, String str2, Map<String, ? extends String> map, Continuation<? super ModelListResult> continuation) {
            return invoke2(kind, str, str2, (Map<String, String>) map, continuation);
        }
    }

    public final Function5<ProviderConfig.Kind, String, String, Map<String, String>, Continuation<? super ModelListResult>, Object> getModelLister$app_release() {
        return this.modelLister;
    }

    public final ChatGptAuth getChatGptAuth() {
        return this.chatGptAuth;
    }

    public final XaiAuth getXaiAuth() {
        return this.xaiAuth;
    }

    public final OpenRouterAuth getOpenRouterAuth() {
        return this.openRouterAuth;
    }

    public final Function0<Long> getProactiveUsage$app_release() {
        return this.proactiveUsage;
    }

    public final Function0<Long> getProactiveLimit$app_release() {
        return this.proactiveLimit;
    }

    public final Function0<Long> getProactiveCalls$app_release() {
        return this.proactiveCalls;
    }

    public final Function4<ProviderConfig, String, ModelEndpoint, ClientSetup, ChatModel> getModelFactory$app_release() {
        return this.modelFactory;
    }

    public final Map<String, ChatGptTokens> getChatGptTokens$app_release() {
        return this.chatGptTokens;
    }

    public final Map<String, AccountTokens> getAccountTokens$app_release() {
        return this.accountTokens;
    }

    /* JADX INFO: renamed from: getConfigFile$app_release, reason: from getter */
    public final File getConfigFile() {
        return this.configFile;
    }

    /* JADX INFO: renamed from: getKeyFile$app_release, reason: from getter */
    public final File getKeyFile() {
        return this.keyFile;
    }

    /* JADX INFO: renamed from: getChatGptHostFile$app_release, reason: from getter */
    public final File getChatGptHostFile() {
        return this.chatGptHostFile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$5(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getJson$app_release, reason: from getter */
    public final Json getJson() {
        return this.json;
    }

    public final MutableStateFlow<List<Provider>> get_providers$app_release() {
        return this._providers;
    }

    public final StateFlow<List<Provider>> getProviders() {
        return this.providers;
    }

    public final MutableStateFlow<Map<String, Long>> get_providerKeyRevisions$app_release() {
        return this._providerKeyRevisions;
    }

    public final StateFlow<Map<String, Long>> getProviderKeyRevisions$app_release() {
        return this.providerKeyRevisions;
    }

    public final MutableStateFlow<List<ProviderConfig>> get_configs$app_release() {
        return this._configs;
    }

    public final StateFlow<List<ProviderConfig>> getConfigs() {
        return this.configs;
    }

    public final MutableStateFlow<RoleChoices> get_roles$app_release() {
        return this._roles;
    }

    public final StateFlow<RoleChoices> getRoles() {
        return this.roles;
    }

    public final MutableStateFlow<List<ModelGroup>> get_groups$app_release() {
        return this._groups;
    }

    public final StateFlow<List<ModelGroup>> getGroups() {
        return this.groups;
    }

    /* JADX INFO: renamed from: getHealth$app_release, reason: from getter */
    public final ModelHealthRegistry getHealth() {
        return this.health;
    }

    /* JADX INFO: renamed from: getSticky$app_release, reason: from getter */
    public final StickyTable getSticky() {
        return this.sticky;
    }

    /* JADX INFO: renamed from: getWeights$app_release, reason: from getter */
    public final GroupWeights getWeights() {
        return this.weights;
    }

    public final Map<String, String> getKeys$app_release() {
        return this.keys;
    }

    public final void setKeys$app_release(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.keys = map;
    }

    public final List<ProviderConfig> list() {
        return this._configs.getValue();
    }

    public final Provider provider(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this._providers.getValue().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((Provider) next).getId(), id)) {
                return (Provider) next;
            }
        }
        next = null;
        return (Provider) next;
    }

    public final boolean canUseForChat$app_release(ProviderConfig providerConfig) {
        Intrinsics.checkNotNullParameter(providerConfig, "<this>");
        return !StringsKt.isBlank(providerConfig.getModel());
    }

    /* JADX INFO: compiled from: ProviderStore.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/settings/ProviderStore$GroundingTarget;", "", "providerName", "", "getProviderName", "()Ljava/lang/String;", "Gemini", "Unsupported", "Lcom/wangzan101/mika/settings/ProviderStore$GroundingTarget$Gemini;", "Lcom/wangzan101/mika/settings/ProviderStore$GroundingTarget$Unsupported;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface GroundingTarget {
        String getProviderName();

        /* JADX INFO: compiled from: ProviderStore.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/settings/ProviderStore$GroundingTarget$Gemini;", "Lcom/wangzan101/mika/settings/ProviderStore$GroundingTarget;", "providerName", "", "baseUrl", VoiceVendors.F_API_KEY, ProviderStore.USE_MODEL, "sessionHeader", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProviderName", "()Ljava/lang/String;", "getBaseUrl", "getApiKey", "getModel", "getSessionHeader", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Gemini implements GroundingTarget {
            public static final int $stable = 0;
            private final String apiKey;
            private final String baseUrl;
            private final String model;
            private final String providerName;
            private final String sessionHeader;

            public Gemini(String providerName, String baseUrl, String apiKey, String model, String str) {
                Intrinsics.checkNotNullParameter(providerName, "providerName");
                Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
                Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                Intrinsics.checkNotNullParameter(model, "model");
                this.providerName = providerName;
                this.baseUrl = baseUrl;
                this.apiKey = apiKey;
                this.model = model;
                this.sessionHeader = str;
            }

            @Override // com.wangzan101.mika.settings.ProviderStore.GroundingTarget
            public String getProviderName() {
                return this.providerName;
            }

            public final String getBaseUrl() {
                return this.baseUrl;
            }

            public final String getApiKey() {
                return this.apiKey;
            }

            public final String getModel() {
                return this.model;
            }

            public final String getSessionHeader() {
                return this.sessionHeader;
            }
        }

        /* JADX INFO: compiled from: ProviderStore.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/settings/ProviderStore$GroundingTarget$Unsupported;", "Lcom/wangzan101/mika/settings/ProviderStore$GroundingTarget;", "providerName", "", "<init>", "(Ljava/lang/String;)V", "getProviderName", "()Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Unsupported implements GroundingTarget {
            public static final int $stable = 0;
            private final String providerName;

            public Unsupported(String providerName) {
                Intrinsics.checkNotNullParameter(providerName, "providerName");
                this.providerName = providerName;
            }

            @Override // com.wangzan101.mika.settings.ProviderStore.GroundingTarget
            public String getProviderName() {
                return this.providerName;
            }
        }
    }

    public final String str$app_release(JsonObject jsonObject, String k) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(k, "k");
        Object obj = jsonObject.get((Object) k);
        Intrinsics.checkNotNull(obj);
        return JsonElementKt.getJsonPrimitive((JsonElement) obj).getContent();
    }

    public final Integer positiveInt$app_release(JsonObject jsonObject, String k) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(k, "k");
        Object obj = jsonObject.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null || intOrNull.intValue() <= 0) {
            return null;
        }
        return intOrNull;
    }

    public final Long positiveLong$app_release(JsonObject jsonObject, String k) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(k, "k");
        Object obj = jsonObject.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive)) == null || longOrNull.longValue() <= 0) {
            return null;
        }
        return longOrNull;
    }

    public final synchronized boolean use(ModelRole role, String providerId, String model, Capabilities caps) {
        Object next;
        ProviderConfig providerConfigCopy$default;
        ArrayList arrayListPlus;
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(caps, "caps");
        Provider provider = provider(providerId);
        if (provider == null) {
            return false;
        }
        String string = StringsKt.trim((CharSequence) model).toString();
        if (string.length() == 0) {
            return false;
        }
        Iterator<T> it = this._configs.getValue().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ProviderConfig providerConfig = (ProviderConfig) next;
            if (Intrinsics.areEqual(providerConfig.getProviderId(), provider.getId()) && Intrinsics.areEqual(providerConfig.getModel(), string)) {
                break;
            }
        }
        ProviderConfig providerConfig2 = (ProviderConfig) next;
        ProviderConfig providerConfig3 = providerConfig2 == null ? new ProviderConfig(this.newId.invoke(), provider.getKind(), provider.getBaseUrl(), string, caps, provider.getName(), provider.getId()) : providerConfig2;
        if (role == ModelRole.Main) {
            Capabilities capabilities = providerConfig3.getCapabilities();
            providerConfigCopy$default = ProviderConfig.copy$default(providerConfig3, null, null, null, null, capabilities.copy((255 & 1) != 0 ? capabilities.toolCalls : true, (255 & 2) != 0 ? capabilities.vision : false, (255 & 4) != 0 ? capabilities.contextTokens : 0, (255 & 8) != 0 ? capabilities.reasoning : false, (255 & 16) != 0 ? capabilities.groundingVerified : false, (255 & 32) != 0 ? capabilities.promptCaching : null, (255 & 64) != 0 ? capabilities.maxImages : 0, (255 & 128) != 0 ? capabilities.compactionTriggerTokens : null, (255 & 256) != 0 ? capabilities.compactionEveryRounds : null), null, null, 111, null);
        } else {
            providerConfigCopy$default = providerConfig3;
        }
        RoleChoices roleChoicesWith = this._roles.getValue().with(role, new RoleChoice.Model(providerConfig3.getId()));
        if (roleChoicesWith == null) {
            return false;
        }
        String main = roleChoicesWith.getMain();
        RoleChoices roleChoicesCopy$default = main != null ? RoleChoices.copy$default(roleChoicesWith, null, null, null, null, CollectionsKt.minus(roleChoicesWith.getMainFallbacks(), main), null, null, null, 239, null) : roleChoicesWith;
        if (providerConfig2 == null) {
            arrayListPlus = CollectionsKt.plus((Collection<? extends ProviderConfig>) this._configs.getValue(), providerConfigCopy$default);
        } else {
            List<ProviderConfig> value = this._configs.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
            for (ProviderConfig providerConfig4 : value) {
                if (Intrinsics.areEqual(providerConfig4.getId(), providerConfig2.getId())) {
                    providerConfig4 = providerConfigCopy$default;
                }
                arrayList.add(providerConfig4);
            }
            arrayListPlus = arrayList;
        }
        Set<String> referenced = roleChoicesCopy$default.getReferenced();
        List<ModelGroup> value2 = this._groups.getValue();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = value2.iterator();
        while (it2.hasNext()) {
            List<GroupMember> members = ((ModelGroup) it2.next()).getMembers();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(members, 10));
            Iterator<T> it3 = members.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((GroupMember) it3.next()).getConfigId());
            }
            CollectionsKt.addAll(arrayList2, arrayList3);
        }
        Set setPlus = SetsKt.plus((Set) referenced, (Iterable) arrayList2);
        List<Provider> value3 = this._providers.getValue();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayListPlus) {
            if (setPlus.contains(((ProviderConfig) obj).getId())) {
                arrayList4.add(obj);
            }
        }
        return ProviderRoleOpsKt.saveRoleSelection$default(this, value3, arrayList4, roleChoicesCopy$default, null, 8, null);
    }

    /* JADX INFO: compiled from: ProviderStore.kt */
    @Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00052\b\u0010?\u001a\u0004\u0018\u00010\u00052\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050AH\u0086@¢\u0006\u0002\u0010BJ+\u0010C\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u00050D2\u0006\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010HH\u0000¢\u0006\u0002\bIJd\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u00052\u0014\b\u0002\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020S0R2\u000e\b\u0002\u0010T\u001a\b\u0012\u0004\u0012\u00020S0U2\u000e\b\u0002\u0010V\u001a\b\u0012\u0004\u0012\u00020S0U2\u000e\b\u0002\u0010W\u001a\b\u0012\u0004\u0012\u00020S0UJ\u000e\u0010X\u001a\u00020K2\u0006\u0010L\u001a\u00020MR\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u001b\u0010\u0016\u001a\u00020\u000f8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0017\u0010\u0011R\u001b\u0010\u0019\u001a\u00020\u001a8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001e\u001a\u00020\u001f8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0013\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020$8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0013\u001a\u0004\b%\u0010&R\u001b\u0010(\u001a\u00020)8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0013\u001a\u0004\b*\u0010+R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\u000206X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u000e\u00109\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000¨\u0006Y"}, d2 = {"Lcom/wangzan101/mika/settings/ProviderStore$Companion;", "", "<init>", "()V", "CONFIG_FILE", "", "KEY_FILE", "CHATGPT_HOST_FILE", "LEGACY_DEFAULT_CONTEXT_TOKENS", "", "USE_MODEL", "USE_GROUP", "USE_MAIN", "USE_NONE", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "getHttp$app_release", "()Lokhttp3/OkHttpClient;", "http$delegate", "Lkotlin/Lazy;", "modelHttp", "getModelHttp", "shortHttp", "getShortHttp$app_release", "shortHttp$delegate", "catalog", "Lcom/wangzan101/mika/core/model/ModelCatalog;", "getCatalog$app_release", "()Lcom/wangzan101/mika/core/model/ModelCatalog;", "catalog$delegate", "defaultChatGptAuth", "Lcom/wangzan101/mika/core/model/chatgpt/ChatGptAuth;", "getDefaultChatGptAuth$app_release", "()Lcom/wangzan101/mika/core/model/chatgpt/ChatGptAuth;", "defaultChatGptAuth$delegate", "defaultOpenRouterAuth", "Lcom/wangzan101/mika/core/model/oauth/OpenRouterAuth;", "getDefaultOpenRouterAuth$app_release", "()Lcom/wangzan101/mika/core/model/oauth/OpenRouterAuth;", "defaultOpenRouterAuth$delegate", "defaultXaiAuth", "Lcom/wangzan101/mika/core/model/oauth/XaiAuth;", "getDefaultXaiAuth$app_release", "()Lcom/wangzan101/mika/core/model/oauth/XaiAuth;", "defaultXaiAuth$delegate", "CHATGPT_NAME", "XAI_NAME", "OPENROUTER_NAME", "OPENROUTER_SIGN_IN", "XAI_ACCOUNT", "PROBE_ID", "PROBE_SYSTEM", "PROBE_TEXT", "PROBE_TOOL", "Lcom/wangzan101/mika/core/model/ToolSpec;", "getPROBE_TOOL$app_release", "()Lcom/wangzan101/mika/core/model/ToolSpec;", "PROBE_MAX_TOKENS", "listAvailable", "Lcom/wangzan101/mika/core/model/ModelListResult;", "kind", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "baseUrl", VoiceVendors.F_API_KEY, "headers", "", "(Lcom/wangzan101/mika/settings/ProviderConfig$Kind;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adapterFor", "Lkotlin/Pair;", "cfg", "Lcom/wangzan101/mika/settings/ProviderConfig;", "endpoint", "Lcom/wangzan101/mika/core/model/ModelEndpoint;", "adapterFor$app_release", "create", "Lcom/wangzan101/mika/settings/ProviderStore;", "context", "Landroid/content/Context;", "usage", "Lcom/wangzan101/mika/core/model/usage/UsageSink;", "userAgent", "dailyUsage", "Lkotlin/Function1;", "", "proactiveUsage", "Lkotlin/Function0;", "proactiveLimit", "proactiveCalls", "get", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: ProviderStore.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ProviderConfig.Kind.values().length];
                try {
                    iArr[ProviderConfig.Kind.OpenAiCompat.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ProviderConfig.Kind.OpenAiResponses.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ProviderConfig.Kind.ChatGpt.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ProviderConfig.Kind.Xai.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ProviderConfig.Kind.Anthropic.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ProviderConfig.Kind.Gemini.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long create$lambda$0(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long create$lambda$1() {
            return 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long create$lambda$3() {
            return 0L;
        }

        private Companion() {
        }

        public final OkHttpClient getHttp$app_release() {
            return (OkHttpClient) ProviderStore.http$delegate.getValue();
        }

        public final OkHttpClient getModelHttp() {
            return getHttp$app_release();
        }

        public final OkHttpClient getShortHttp$app_release() {
            return (OkHttpClient) ProviderStore.shortHttp$delegate.getValue();
        }

        public final ModelCatalog getCatalog$app_release() {
            return (ModelCatalog) ProviderStore.catalog$delegate.getValue();
        }

        public final ChatGptAuth getDefaultChatGptAuth$app_release() {
            return (ChatGptAuth) ProviderStore.defaultChatGptAuth$delegate.getValue();
        }

        public final OpenRouterAuth getDefaultOpenRouterAuth$app_release() {
            return (OpenRouterAuth) ProviderStore.defaultOpenRouterAuth$delegate.getValue();
        }

        public final XaiAuth getDefaultXaiAuth$app_release() {
            return (XaiAuth) ProviderStore.defaultXaiAuth$delegate.getValue();
        }

        public final ToolSpec getPROBE_TOOL$app_release() {
            return ProviderStore.PROBE_TOOL;
        }

        public final Object listAvailable(ProviderConfig.Kind kind, String str, String str2, Map<String, String> map, Continuation<? super ModelListResult> continuation) {
            switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    return getCatalog$app_release().openAiCompat(str, str2, map, continuation);
                case 5:
                    ModelCatalog catalog$app_release = getCatalog$app_release();
                    if (str2 == null) {
                        str2 = "";
                    }
                    return catalog$app_release.anthropic(str, str2, map, continuation);
                case 6:
                    ModelCatalog catalog$app_release2 = getCatalog$app_release();
                    if (str2 == null) {
                        str2 = "";
                    }
                    return catalog$app_release2.gemini(str, str2, map, continuation);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final Pair<ProviderConfig.Kind, String> adapterFor$app_release(ProviderConfig cfg, ModelEndpoint endpoint) {
            Intrinsics.checkNotNullParameter(cfg, "cfg");
            if (endpoint == null || cfg.getKind() == ProviderConfig.Kind.Xai) {
                return TuplesKt.to(cfg.getKind(), cfg.getBaseUrl());
            }
            return TuplesKt.to(ProviderConfig.Kind.INSTANCE.of(endpoint.getProtocol()), endpoint.getAdapterBaseUrl());
        }

        public final ProviderStore create(Context context, UsageSink usage, String userAgent, Function1<? super String, Long> dailyUsage, Function0<Long> proactiveUsage, Function0<Long> proactiveLimit, Function0<Long> proactiveCalls) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(usage, "usage");
            Intrinsics.checkNotNullParameter(userAgent, "userAgent");
            Intrinsics.checkNotNullParameter(dailyUsage, "dailyUsage");
            Intrinsics.checkNotNullParameter(proactiveUsage, "proactiveUsage");
            Intrinsics.checkNotNullParameter(proactiveLimit, "proactiveLimit");
            Intrinsics.checkNotNullParameter(proactiveCalls, "proactiveCalls");
            return new ProviderStore(new File(context.getApplicationContext().getFilesDir(), "settings"), KeyCipherKt.KeystoreKeyCipher$default(null, 1, null), usage, dailyUsage, null, userAgent, null, null, null, null, proactiveUsage, proactiveLimit, proactiveCalls, null, 9168, null);
        }

        public final ProviderStore get(Context context) {
            ProviderStore providers;
            Intrinsics.checkNotNullParameter(context, "context");
            Object applicationContext = context.getApplicationContext();
            Owner owner = applicationContext instanceof Owner ? (Owner) applicationContext : null;
            if (owner == null || (providers = owner.getProviders()) == null) {
                throw new IllegalStateException(("the Application (" + context.getApplicationContext().getClass().getName() + ") must implement ProviderStore.Owner to give the model settings").toString());
            }
            return providers;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient http_delegate$lambda$15() {
        return NetProxy.INSTANCE.getShared().client(new OkHttpClient.Builder().readTimeout(120L, TimeUnit.SECONDS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient shortHttp_delegate$lambda$16() {
        return NetProxy.INSTANCE.getShared().client(new OkHttpClient.Builder().readTimeout(30L, TimeUnit.SECONDS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelCatalog catalog_delegate$lambda$17() {
        return new ModelCatalog(INSTANCE.getShortHttp$app_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatGptAuth defaultChatGptAuth_delegate$lambda$18() {
        return new ChatGptAuth(INSTANCE.getShortHttp$app_release(), null, null, null, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OpenRouterAuth defaultOpenRouterAuth_delegate$lambda$19() {
        return new OpenRouterAuth(INSTANCE.getShortHttp$app_release(), null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final XaiAuth defaultXaiAuth_delegate$lambda$20() {
        return new XaiAuth(INSTANCE.getShortHttp$app_release(), null, null, null, null, null, 62, null);
    }
}
