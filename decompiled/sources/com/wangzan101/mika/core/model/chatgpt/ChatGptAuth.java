package com.wangzan101.mika.core.model.chatgpt;

import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.HttpSupport;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.RawResponse;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.RSAPublicKeySpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ChatGptAuth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 ;2\u00020\u0001:\u0001;B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005J8\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005J8\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005J&\u0010!\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010$J\u001e\u0010%\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010'J\u001e\u0010(\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010'J\u0016\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020,H\u0082@¢\u0006\u0002\u0010-J&\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00102J\"\u00103\u001a\u0004\u0018\u00010\u00142\b\u00104\u001a\u0004\u0018\u00010\u00052\u0006\u0010%\u001a\u00020)H\u0082@¢\u0006\u0002\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u00142\u0006\u00107\u001a\u00020\u0005H\u0002J\u0012\u00108\u001a\u00020\u00052\b\b\u0002\u00109\u001a\u00020:H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/wangzan101/mika/core/model/chatgpt/ChatGptAuth;", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "issuer", "", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "random", "Ljava/security/SecureRandom;", "<init>", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/security/SecureRandom;)V", "json", "Lkotlinx/serialization/json/Json;", "tokenUrl", "revokeUrl", "jwksUrl", "jwks", "", "Lkotlinx/serialization/json/JsonObject;", "newAttempt", "Lcom/wangzan101/mika/core/model/chatgpt/SignInAttempt;", "redirectUri", "authorizeUrl", "attempt", "clientId", "hostId", "idTokenHint", "loginHint", "readCallback", "Lkotlin/Pair;", "params", "exchange", "Lcom/wangzan101/mika/core/model/chatgpt/TokenResult;", "code", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/chatgpt/SignInAttempt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "refreshToken", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revoke", "", HelperHandoff.KEY_TOKEN, "form", "Lokhttp3/FormBody;", "(Lokhttp3/FormBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyIdToken", "Lcom/wangzan101/mika/core/model/chatgpt/IdClaims;", "idToken", HelperHandoff.KEY_NONCE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "jwk", "kid", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decodeJson", "part", "randomString", "bytes", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatGptAuth {
    public static final String API_BASE = "https://api.openai.com/v1";
    public static final String APP_NAME = "Mika";
    private static final long CLOCK_SKEW_MS = 120000;
    private static final long DEFAULT_EXPIRES_SEC = 3600;
    public static final String ISSUER = "https://auth.openai.com";
    public static final String PLAN_SCOPE = "chatgpt.tokens.use.direct";
    private static final String PROFILE_CLAIM = "https://api.openai.com/profile";
    public static final String REGISTER_CLIENT_ID = "dynamic_agent_client";
    public static final String RESOURCE = "https://api.openai.com/v1";
    public static final String SCOPES = "openid profile email offline_access resource.invoke chatgpt.tokens.use.direct";
    public static final String USAGE_URL = "https://chatgpt.com/settings/usage";
    private final OkHttpClient http;
    private final String issuer;
    private final Json json;
    private volatile Map<String, JsonObject> jwks;
    private final String jwksUrl;
    private final Function0<Long> now;
    private final SecureRandom random;
    private final String revokeUrl;
    private final String tokenUrl;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> TERMINAL_REFRESH_ERRORS = SetsKt.setOf((Object[]) new String[]{"invalid_grant", "invalid_refresh_token", "token_expired", "refresh_token_expired", "refresh_token_invalidated", "refresh_token_reused"});
    private static final Set<String> DENIED_ERRORS = SetsKt.setOf((Object[]) new String[]{"access_denied", "consent_required", "login_required", "interaction_required"});
    private static final Set<String> PLAN_ERRORS = SetsKt.setOf((Object[]) new String[]{"invalid_scope", "insufficient_scope", "subscription_sharing_user_not_eligible"});
    private static final Regex REGION = new Regex("unsupported_country|region|territor", RegexOption.IGNORE_CASE);
    private static final Regex PLAN = new Regex("(?<![a-z])(plan|subscription|scope)s?(?![a-z])", RegexOption.IGNORE_CASE);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.chatgpt.ChatGptAuth$jwk$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.chatgpt.ChatGptAuth", f = "ChatGptAuth.kt", i = {0}, l = {218}, m = "jwk", n = {"kid"}, s = {"L$0"})
    static final class C13941 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13941(Continuation<? super C13941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatGptAuth.this.jwk(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.chatgpt.ChatGptAuth$revoke$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.chatgpt.ChatGptAuth", f = "ChatGptAuth.kt", i = {}, l = {145}, m = "revoke", n = {}, s = {})
    static final class C13951 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13951(Continuation<? super C13951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatGptAuth.this.revoke(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.chatgpt.ChatGptAuth$token$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.chatgpt.ChatGptAuth", f = "ChatGptAuth.kt", i = {}, l = {154}, m = HelperHandoff.KEY_TOKEN, n = {}, s = {})
    static final class C13961 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13961(Continuation<? super C13961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatGptAuth.this.token(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.chatgpt.ChatGptAuth$verifyIdToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.chatgpt.ChatGptAuth", f = "ChatGptAuth.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {188, 188}, m = "verifyIdToken", n = {"clientId", HelperHandoff.KEY_NONCE, "pieces", "claims", "kid", "clientId", HelperHandoff.KEY_NONCE, "pieces", "claims"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3"})
    static final class C13971 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C13971(Continuation<? super C13971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatGptAuth.this.verifyIdToken(null, null, null, this);
        }
    }

    public ChatGptAuth(OkHttpClient http, String issuer, Function0<Long> now, SecureRandom random) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(random, "random");
        this.http = http;
        this.issuer = issuer;
        this.now = now;
        this.random = random;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.chatgpt.ChatGptAuth$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatGptAuth.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        this.tokenUrl = issuer + "/api/accounts/oauth/token";
        this.revokeUrl = issuer + "/api/accounts/oauth/revoke";
        this.jwksUrl = issuer + "/.well-known/jwks.json";
        this.jwks = MapsKt.emptyMap();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.chatgpt.ChatGptAuth$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatGptAuth.kt */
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

    public /* synthetic */ ChatGptAuth(OkHttpClient okHttpClient, String str, AnonymousClass1 anonymousClass1, SecureRandom secureRandom, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(okHttpClient, (i & 2) != 0 ? ISSUER : str, (i & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i & 8) != 0 ? new SecureRandom() : secureRandom);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final SignInAttempt newAttempt(String redirectUri) {
        Intrinsics.checkNotNullParameter(redirectUri, "redirectUri");
        return new SignInAttempt(randomString$default(this, 0, 1, null), randomString$default(this, 0, 1, null), randomString(48), redirectUri);
    }

    public final String authorizeUrl(SignInAttempt attempt, String clientId, String hostId, String idTokenHint, String loginHint) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        Intrinsics.checkNotNullParameter(hostId, "hostId");
        HttpUrl.Builder builderAddQueryParameter = HttpUrl.INSTANCE.get(this.issuer + "/api/accounts/authorize").newBuilder().addQueryParameter("client_id", clientId == null ? REGISTER_CLIENT_ID : clientId);
        if (clientId == null) {
            builderAddQueryParameter.addQueryParameter("agent_name_hint", "Mika");
        }
        HttpUrl.Builder builderAddQueryParameter2 = builderAddQueryParameter.addQueryParameter("ext_agent_host_id", hostId);
        if (clientId != null && (str2 = idTokenHint) != null && str2.length() != 0) {
            builderAddQueryParameter2.addQueryParameter("id_token_hint", idTokenHint);
        }
        if (clientId != null && (str = loginHint) != null && str.length() != 0) {
            builderAddQueryParameter2.addQueryParameter("login_hint", loginHint);
        }
        return builderAddQueryParameter2.addQueryParameter("response_type", "code").addQueryParameter("redirect_uri", attempt.getRedirectUri()).addQueryParameter("scope", SCOPES).addQueryParameter("resource", "https://api.openai.com/v1").addQueryParameter("state", attempt.getState()).addQueryParameter(HelperHandoff.KEY_NONCE, attempt.getNonce()).addQueryParameter("code_challenge_method", "S256").addQueryParameter("code_challenge", attempt.getChallenge()).build().getUrl();
    }

    public final Pair<String, String> readCallback(Map<String, String> params, SignInAttempt attempt, String clientId) throws SignInException {
        String str = clientId;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        if (!Intrinsics.areEqual(params.get("state"), attempt.getState())) {
            throw new SignInException(SignInFailure.StateMismatch, null, null, null, 14, null);
        }
        String str2 = params.get("error");
        if (str2 != null) {
            SignInFailure signInFailureFailureOf$default = Companion.failureOf$default(INSTANCE, str2, params.get("error_description"), false, 4, null);
            if (signInFailureFailureOf$default != SignInFailure.Region && signInFailureFailureOf$default != SignInFailure.NoPlanScope) {
                signInFailureFailureOf$default = SignInFailure.Denied;
            }
            throw new SignInException(signInFailureFailureOf$default, str2, null, str2, 4, null);
        }
        String str3 = params.get("code");
        if (str3 != null) {
            String str4 = null;
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                String str5 = params.get("client_id");
                if (str5 != null && str5.length() > 0) {
                    str4 = str5;
                }
                if (str != null && str4 != null && !Intrinsics.areEqual(str4, str)) {
                    throw new SignInException(SignInFailure.ClientMismatch, null, null, null, 14, null);
                }
                if (str4 != null) {
                    str = str4;
                } else if (str == null) {
                    throw new SignInException(SignInFailure.NoClientId, null, null, null, 14, null);
                }
                return TuplesKt.to(str3, str);
            }
        }
        throw new SignInException(SignInFailure.Exchange, "no code", null, "no_code", 4, null);
    }

    public final Object exchange(String str, String str2, SignInAttempt signInAttempt, Continuation<? super TokenResult> continuation) {
        return token(new FormBody.Builder(null, 1, null).add("grant_type", "authorization_code").add("client_id", str).add("code", str2).add("code_verifier", signInAttempt.getVerifier()).add("redirect_uri", signInAttempt.getRedirectUri()).add("resource", "https://api.openai.com/v1").build(), continuation);
    }

    public final Object refresh(String str, String str2, Continuation<? super TokenResult> continuation) {
        return token(new FormBody.Builder(null, 1, null).add("grant_type", "refresh_token").add("client_id", str).add("refresh_token", str2).add("resource", "https://api.openai.com/v1").build(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object revoke(String str, String str2, Continuation<? super Boolean> continuation) {
        C13951 c13951;
        if (continuation instanceof C13951) {
            c13951 = (C13951) continuation;
            if ((c13951.label & Integer.MIN_VALUE) != 0) {
                c13951.label -= Integer.MIN_VALUE;
            } else {
                c13951 = new C13951(continuation);
            }
        } else {
            c13951 = new C13951(continuation);
        }
        Object objExecute = c13951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13951.label;
        boolean z = false;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objExecute);
                FormBody formBodyBuild = new FormBody.Builder(null, 1, null).add(HelperHandoff.KEY_TOKEN, str2).add("token_type_hint", "refresh_token").add("client_id", str).build();
                HttpSupport httpSupport = HttpSupport.INSTANCE;
                OkHttpClient okHttpClient = this.http;
                Request requestBuild = new Request.Builder().url(this.revokeUrl).post(formBodyBuild).build();
                c13951.label = 1;
                objExecute = httpSupport.execute(okHttpClient, requestBuild, c13951);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objExecute);
            }
            if (((RawResponse) objExecute).getStatus() == 200) {
                z = true;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:58:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object token(FormBody formBody, Continuation<? super TokenResult> continuation) {
        C13961 c13961;
        Object objM9749constructorimpl;
        String str;
        List listSplit$default;
        Long longOrNull;
        String str2;
        if (continuation instanceof C13961) {
            c13961 = (C13961) continuation;
            if ((c13961.label & Integer.MIN_VALUE) != 0) {
                c13961.label -= Integer.MIN_VALUE;
            } else {
                c13961 = new C13961(continuation);
            }
        } else {
            c13961 = new C13961(continuation);
        }
        Object objExecute = c13961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13961.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objExecute);
                HttpSupport httpSupport = HttpSupport.INSTANCE;
                OkHttpClient okHttpClient = this.http;
                Request requestBuild = new Request.Builder().url(this.tokenUrl).post(formBody).build();
                c13961.label = 1;
                objExecute = httpSupport.execute(okHttpClient, requestBuild, c13961);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objExecute);
            }
            RawResponse rawResponse = (RawResponse) objExecute;
            ArrayList arrayList = null;
            str = null;
            String str3 = null;
            arrayList = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                ChatGptAuth chatGptAuth = this;
                JsonElement toJsonElement = this.json.parseToJsonElement(rawResponse.getBody());
                objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
            int status = rawResponse.getStatus();
            if (500 <= status && status < 600) {
                return new TokenResult.Failed(new ModelError.Server(rawResponse.getStatus(), null, 2, null));
            }
            if (rawResponse.getStatus() == 200) {
                if (jsonObject != null && (str = ChatGptAuthKt.str(jsonObject, "access_token")) != null) {
                    String str4 = ChatGptAuthKt.str(jsonObject, "refresh_token");
                    String str5 = ChatGptAuthKt.str(jsonObject, "id_token");
                    Object obj = jsonObject.get((Object) "expires_in");
                    JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                    long jLongValue = (jsonPrimitive == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive)) == null) ? DEFAULT_EXPIRES_SEC : longOrNull.longValue();
                    String str6 = ChatGptAuthKt.str(jsonObject, "scope");
                    if (str6 != null && (listSplit$default = StringsKt.split$default((CharSequence) str6, new char[]{' '}, false, 0, 6, (Object) null)) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : listSplit$default) {
                            if (((String) obj2).length() > 0) {
                                arrayList2.add(obj2);
                            }
                        }
                        arrayList = arrayList2;
                    }
                    return new TokenResult.Ok(new TokenSet(str, str4, str5, jLongValue, arrayList == null ? CollectionsKt.emptyList() : arrayList));
                }
                return new TokenResult.Failed(new ModelError.BadResponse("换令牌的返回里没有 access_token", null, 2, null));
            }
            if (jsonObject != null) {
                Object obj3 = jsonObject.get((Object) "error");
                JsonObject jsonObject2 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                if ((jsonObject2 == null || (str2 = ChatGptAuthKt.str(jsonObject2, "code")) == null) && (str2 = ChatGptAuthKt.str(jsonObject, "error")) == null) {
                    str2 = ChatGptAuthKt.str(jsonObject, "code");
                }
                if (str2 == null) {
                    str2 = "http_" + rawResponse.getStatus();
                }
            } else {
                str2 = "http_" + rawResponse.getStatus();
            }
            if (jsonObject != null) {
                String str7 = ChatGptAuthKt.str(jsonObject, "error_description");
                if (str7 == null) {
                    Object obj4 = jsonObject.get((Object) "error");
                    JsonObject jsonObject3 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                    if (jsonObject3 != null) {
                        str7 = ChatGptAuthKt.str(jsonObject3, "message");
                        str3 = str7;
                    }
                } else {
                    str3 = str7;
                }
            }
            return new TokenResult.Rejected(str2, TERMINAL_REFRESH_ERRORS.contains(str2), str3, jsonObject == null);
        } catch (ModelError e) {
            return new TokenResult.Failed(e);
        } catch (CancellationException e2) {
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:118:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:120:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:132:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x01fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[LOOP:0: B:61:0x01da->B:134:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:45:0x0194  */
    /* JADX WARN: Code duplicated, block: B:48:0x019d  */
    /* JADX WARN: Code duplicated, block: B:50:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:52:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:53:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:55:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01fe A[EDGE_INSN: B:73:0x01fe->B:74:0x01ff BREAK  A[LOOP:0: B:61:0x01da->B:134:?]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0201  */
    /* JADX WARN: Code duplicated, block: B:77:0x020b  */
    /* JADX WARN: Code duplicated, block: B:78:0x020e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object verifyIdToken(String str, String str2, String str3, Continuation<? super IdClaims> continuation) throws SignInException {
        C13971 c13971;
        JsonObject jsonObjectDecodeJson;
        String str4;
        String str5;
        List list;
        String str6;
        JsonObject jsonObject;
        JsonObject jsonObject2;
        List list2;
        String str7;
        String str8;
        Object objM9749constructorimpl;
        Boolean boolBoxBoolean;
        Object obj;
        boolean zAreEqual;
        Iterable iterable;
        Iterator it;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        Object obj2;
        JsonPrimitive jsonPrimitive2;
        Long longOrNull;
        if (continuation instanceof C13971) {
            c13971 = (C13971) continuation;
            if ((c13971.label & Integer.MIN_VALUE) != 0) {
                c13971.label -= Integer.MIN_VALUE;
            } else {
                c13971 = new C13971(continuation);
            }
        } else {
            c13971 = new C13971(continuation);
        }
        Object objJwk = c13971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13971.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    str4 = (String) c13971.L$4;
                    jsonObjectDecodeJson = (JsonObject) c13971.L$3;
                    list = (List) c13971.L$2;
                    str5 = (String) c13971.L$1;
                    str6 = (String) c13971.L$0;
                    ResultKt.throwOnFailure(objJwk);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jsonObject2 = (JsonObject) c13971.L$3;
                    list2 = (List) c13971.L$2;
                    str7 = (String) c13971.L$1;
                    str8 = (String) c13971.L$0;
                    ResultKt.throwOnFailure(objJwk);
                }
                jsonObject = (JsonObject) objJwk;
                if (jsonObject != null) {
                    verifyIdToken$fail("unknown key");
                    throw new KotlinNothingValueException();
                }
                str6 = str8;
                list = list2;
                str5 = str7;
                jsonObjectDecodeJson = jsonObject2;
                Result.Companion companion = Result.INSTANCE;
                ChatGptAuth chatGptAuth = this;
                Companion companion2 = INSTANCE;
                String str9 = ChatGptAuthKt.str(jsonObject, "n");
                Intrinsics.checkNotNull(str9);
                BigInteger bigInteger = new BigInteger(1, companion2.b64urlDecode(str9));
                String str10 = ChatGptAuthKt.str(jsonObject, "e");
                Intrinsics.checkNotNull(str10);
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(bigInteger, new BigInteger(1, companion2.b64urlDecode(str10))));
                Signature signature = Signature.getInstance("SHA256withRSA");
                signature.initVerify(publicKeyGeneratePublic);
                byte[] bytes = (list.get(0) + "." + list.get(1)).getBytes(Charsets.US_ASCII);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                signature.update(bytes);
                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(signature.verify(companion2.b64urlDecode((String) list.get(2)))));
                boolBoxBoolean = Boxing.boxBoolean(false);
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = boolBoxBoolean;
                }
                if (((Boolean) objM9749constructorimpl).booleanValue()) {
                    if (Intrinsics.areEqual(ChatGptAuthKt.str(jsonObjectDecodeJson, "iss"), this.issuer)) {
                        verifyIdToken$fail("issuer");
                        throw new KotlinNothingValueException();
                    }
                    obj = (JsonElement) jsonObjectDecodeJson.get((Object) "aud");
                    if (obj instanceof JsonPrimitive) {
                        if (obj instanceof JsonArray) {
                            zAreEqual = false;
                            break;
                        }
                        iterable = (Iterable) obj;
                        if (!(iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                            zAreEqual = false;
                            break;
                        }
                        it = iterable.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                zAreEqual = false;
                                break;
                            }
                            jsonElement = (JsonElement) it.next();
                            if (jsonElement instanceof JsonPrimitive) {
                                jsonPrimitive = (JsonPrimitive) jsonElement;
                            } else {
                                jsonPrimitive = null;
                            }
                            if (jsonPrimitive != null) {
                                contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                            } else {
                                contentOrNull = null;
                            }
                            if (Intrinsics.areEqual(contentOrNull, str6)) {
                                zAreEqual = true;
                                break;
                            }
                        }
                    } else {
                        zAreEqual = Intrinsics.areEqual(JsonElementKt.getContentOrNull((JsonPrimitive) obj), str6);
                    }
                    if (zAreEqual) {
                        verifyIdToken$fail("audience");
                        throw new KotlinNothingValueException();
                    }
                    obj2 = jsonObjectDecodeJson.get((Object) "exp");
                    if (obj2 instanceof JsonPrimitive) {
                        jsonPrimitive2 = (JsonPrimitive) obj2;
                    } else {
                        jsonPrimitive2 = null;
                    }
                    if (jsonPrimitive2 != null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive2)) == null) {
                        verifyIdToken$fail("no exp");
                        throw new KotlinNothingValueException();
                    }
                    if ((longOrNull.longValue() * ((long) 1000)) + 120000 >= this.now.invoke().longValue()) {
                        if (Intrinsics.areEqual(ChatGptAuthKt.str(jsonObjectDecodeJson, HelperHandoff.KEY_NONCE), str5)) {
                            String str11 = ChatGptAuthKt.str(jsonObjectDecodeJson, "sub");
                            if (str11 != null) {
                                if (!(str11.length() > 0)) {
                                    str11 = null;
                                }
                                if (str11 != null) {
                                    String str12 = ChatGptAuthKt.str(jsonObjectDecodeJson, "email");
                                    if (str12 == null) {
                                        Object obj3 = jsonObjectDecodeJson.get((Object) PROFILE_CLAIM);
                                        JsonObject jsonObject3 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                                        String str13 = jsonObject3 != null ? ChatGptAuthKt.str(jsonObject3, "email") : null;
                                        str12 = str13 == null ? "" : str13;
                                    }
                                    return new IdClaims(str11, str12);
                                }
                            }
                            verifyIdToken$fail("no sub");
                            throw new KotlinNothingValueException();
                        }
                        verifyIdToken$fail(HelperHandoff.KEY_NONCE);
                        throw new KotlinNothingValueException();
                    }
                    verifyIdToken$fail("expired");
                    throw new KotlinNothingValueException();
                }
                verifyIdToken$fail("signature");
                throw new KotlinNothingValueException();
            }
            ResultKt.throwOnFailure(objJwk);
            List listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null);
            if (listSplit$default.size() != 3) {
                verifyIdToken$fail("not a JWT");
                throw new KotlinNothingValueException();
            }
            JsonObject jsonObjectDecodeJson2 = decodeJson((String) listSplit$default.get(0));
            if (jsonObjectDecodeJson2 == null) {
                verifyIdToken$fail("bad header");
                throw new KotlinNothingValueException();
            }
            jsonObjectDecodeJson = decodeJson((String) listSplit$default.get(1));
            if (jsonObjectDecodeJson != null) {
                if (!Intrinsics.areEqual(ChatGptAuthKt.str(jsonObjectDecodeJson2, "alg"), "RS256")) {
                    verifyIdToken$fail("alg " + ChatGptAuthKt.str(jsonObjectDecodeJson2, "alg"));
                    throw new KotlinNothingValueException();
                }
                str4 = ChatGptAuthKt.str(jsonObjectDecodeJson2, "kid");
                c13971.L$0 = str2;
                str5 = str3;
                c13971.L$1 = str5;
                c13971.L$2 = listSplit$default;
                c13971.L$3 = jsonObjectDecodeJson;
                c13971.L$4 = str4;
                c13971.label = 1;
                Object objJwk2 = jwk(str4, false, c13971);
                if (objJwk2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = listSplit$default;
                objJwk = objJwk2;
                str6 = str2;
            } else {
                verifyIdToken$fail("bad payload");
                throw new KotlinNothingValueException();
            }
            Result.Companion companion3 = Result.INSTANCE;
            ChatGptAuth chatGptAuth2 = this;
            Companion companion4 = INSTANCE;
            String str14 = ChatGptAuthKt.str(jsonObject, "n");
            Intrinsics.checkNotNull(str14);
            BigInteger bigInteger2 = new BigInteger(1, companion4.b64urlDecode(str14));
            String str15 = ChatGptAuthKt.str(jsonObject, "e");
            Intrinsics.checkNotNull(str15);
            PublicKey publicKeyGeneratePublic2 = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(bigInteger2, new BigInteger(1, companion4.b64urlDecode(str15))));
            Signature signature2 = Signature.getInstance("SHA256withRSA");
            signature2.initVerify(publicKeyGeneratePublic2);
            byte[] bytes2 = (list.get(0) + "." + list.get(1)).getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            signature2.update(bytes2);
            objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(signature2.verify(companion4.b64urlDecode((String) list.get(2)))));
        } catch (Throwable th) {
            Result.Companion companion5 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        jsonObject = (JsonObject) objJwk;
        if (jsonObject == null) {
            c13971.L$0 = str6;
            c13971.L$1 = str5;
            c13971.L$2 = list;
            c13971.L$3 = jsonObjectDecodeJson;
            c13971.L$4 = null;
            c13971.label = 2;
            objJwk = jwk(str4, true, c13971);
            if (objJwk == coroutine_suspended) {
                return coroutine_suspended;
            }
            jsonObject2 = jsonObjectDecodeJson;
            list2 = list;
            str7 = str5;
            str8 = str6;
            jsonObject = (JsonObject) objJwk;
            if (jsonObject != null) {
                verifyIdToken$fail("unknown key");
                throw new KotlinNothingValueException();
            }
            str6 = str8;
            list = list2;
            str5 = str7;
            jsonObjectDecodeJson = jsonObject2;
        }
        boolBoxBoolean = Boxing.boxBoolean(false);
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = boolBoxBoolean;
        }
        if (((Boolean) objM9749constructorimpl).booleanValue()) {
            if (Intrinsics.areEqual(ChatGptAuthKt.str(jsonObjectDecodeJson, "iss"), this.issuer)) {
                verifyIdToken$fail("issuer");
                throw new KotlinNothingValueException();
            }
            obj = (JsonElement) jsonObjectDecodeJson.get((Object) "aud");
            if (obj instanceof JsonPrimitive) {
                if (obj instanceof JsonArray) {
                    zAreEqual = false;
                    break;
                }
                iterable = (Iterable) obj;
                if (!(iterable instanceof Collection)) {
                    it = iterable.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            zAreEqual = false;
                            break;
                        }
                        jsonElement = (JsonElement) it.next();
                        if (jsonElement instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) jsonElement;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null) {
                            contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                        } else {
                            contentOrNull = null;
                        }
                        if (Intrinsics.areEqual(contentOrNull, str6)) {
                            zAreEqual = true;
                            break;
                        }
                    }
                } else {
                    it = iterable.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            zAreEqual = false;
                            break;
                        }
                        jsonElement = (JsonElement) it.next();
                        if (jsonElement instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) jsonElement;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null) {
                            contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                        } else {
                            contentOrNull = null;
                        }
                        if (Intrinsics.areEqual(contentOrNull, str6)) {
                            zAreEqual = true;
                            break;
                        }
                    }
                }
            } else {
                zAreEqual = Intrinsics.areEqual(JsonElementKt.getContentOrNull((JsonPrimitive) obj), str6);
            }
            if (zAreEqual) {
                verifyIdToken$fail("audience");
                throw new KotlinNothingValueException();
            }
            obj2 = jsonObjectDecodeJson.get((Object) "exp");
            if (obj2 instanceof JsonPrimitive) {
                jsonPrimitive2 = (JsonPrimitive) obj2;
            } else {
                jsonPrimitive2 = null;
            }
            if (jsonPrimitive2 != null) {
            }
            verifyIdToken$fail("no exp");
            throw new KotlinNothingValueException();
        }
        verifyIdToken$fail("signature");
        throw new KotlinNothingValueException();
    }

    private static final Void verifyIdToken$fail(String str) throws SignInException {
        throw new SignInException(SignInFailure.IdToken, str, null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:56:0x0136  */
    /* JADX WARN: Code duplicated, block: B:57:0x0141  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object jwk(String str, boolean z, Continuation<? super JsonObject> continuation) throws SignInException {
        C13941 c13941;
        Map<String, JsonObject> map;
        Object objSingleOrNull;
        RawResponse rawResponse;
        Object objM9749constructorimpl;
        if (continuation instanceof C13941) {
            c13941 = (C13941) continuation;
            if ((c13941.label & Integer.MIN_VALUE) != 0) {
                c13941.label -= Integer.MIN_VALUE;
            } else {
                c13941 = new C13941(continuation);
            }
        } else {
            c13941 = new C13941(continuation);
        }
        Object objExecute = c13941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13941.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objExecute);
                    if (z || this.jwks.isEmpty()) {
                        HttpSupport httpSupport = HttpSupport.INSTANCE;
                        OkHttpClient okHttpClient = this.http;
                        Request requestBuild = new Request.Builder().url(this.jwksUrl).get().build();
                        c13941.L$0 = str;
                        c13941.label = 1;
                        objExecute = httpSupport.execute(okHttpClient, requestBuild, c13941);
                        if (objExecute == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    map = this.jwks;
                    if (str == null) {
                        objSingleOrNull = CollectionsKt.singleOrNull(map.values());
                    } else {
                        objSingleOrNull = map.get(str);
                    }
                    return (JsonObject) objSingleOrNull;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c13941.L$0;
                ResultKt.throwOnFailure(objExecute);
                Result.Companion companion = Result.INSTANCE;
                ChatGptAuth chatGptAuth = this;
                JsonElement toJsonElement = this.json.parseToJsonElement(rawResponse.getBody());
                Intrinsics.checkNotNull(toJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
                Object obj = ((JsonObject) toJsonElement).get((Object) "keys");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.serialization.json.JsonArray");
                objM9749constructorimpl = Result.m9749constructorimpl((JsonArray) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            rawResponse = (RawResponse) objExecute;
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            List listEmptyList = (List) objM9749constructorimpl;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listEmptyList) {
                if (obj2 instanceof JsonObject) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : arrayList) {
                if (Intrinsics.areEqual(ChatGptAuthKt.str((JsonObject) obj3, "kty"), "RSA")) {
                    arrayList2.add(obj3);
                }
            }
            ArrayList arrayList3 = arrayList2;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList3, 10)), 16));
            for (Object obj4 : arrayList3) {
                String str2 = ChatGptAuthKt.str((JsonObject) obj4, "kid");
                if (str2 == null) {
                    str2 = "";
                }
                linkedHashMap.put(str2, obj4);
            }
            this.jwks = linkedHashMap;
            map = this.jwks;
            if (str == null) {
                objSingleOrNull = CollectionsKt.singleOrNull(map.values());
            } else {
                objSingleOrNull = map.get(str);
            }
            return (JsonObject) objSingleOrNull;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            throw new SignInException(SignInFailure.Network, "jwks", e2, null, 8, null);
        }
    }

    private final JsonObject decodeJson(String part) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ChatGptAuth chatGptAuth = this;
            JsonElement toJsonElement = this.json.parseToJsonElement(new String(INSTANCE.b64urlDecode(part), Charsets.UTF_8));
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (JsonObject) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    private final String randomString(int bytes) {
        byte[] bArr = new byte[bytes];
        this.random.nextBytes(bArr);
        return INSTANCE.b64url(bArr);
    }

    static /* synthetic */ String randomString$default(ChatGptAuth chatGptAuth, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 32;
        }
        return chatGptAuth.randomString(i);
    }

    /* JADX INFO: compiled from: ChatGptAuth.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0005J\u0006\u0010)\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/core/model/chatgpt/ChatGptAuth$Companion;", "", "<init>", "()V", "ISSUER", "", "REGISTER_CLIENT_ID", "APP_NAME", "PLAN_SCOPE", "SCOPES", "RESOURCE", "API_BASE", "USAGE_URL", "PROFILE_CLAIM", "DEFAULT_EXPIRES_SEC", "", "CLOCK_SKEW_MS", "TERMINAL_REFRESH_ERRORS", "", "getTERMINAL_REFRESH_ERRORS", "()Ljava/util/Set;", "DENIED_ERRORS", "PLAN_ERRORS", "REGION", "Lkotlin/text/Regex;", "PLAN", "failureOf", "Lcom/wangzan101/mika/core/model/chatgpt/SignInFailure;", "code", "detail", "nonJson", "", "rejected", "Lcom/wangzan101/mika/core/model/chatgpt/SignInException;", "r", "Lcom/wangzan101/mika/core/model/chatgpt/TokenResult$Rejected;", "b64url", "b", "", "b64urlDecode", "s", "newHostId", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getTERMINAL_REFRESH_ERRORS() {
            return ChatGptAuth.TERMINAL_REFRESH_ERRORS;
        }

        public static /* synthetic */ SignInFailure failureOf$default(Companion companion, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            return companion.failureOf(str, str2, z);
        }

        public final SignInFailure failureOf(String code, String detail, boolean nonJson) {
            Intrinsics.checkNotNullParameter(code, "code");
            if (detail == null) {
                detail = "";
            }
            String str = code + StringUtils.SPACE + detail;
            if (nonJson && (Intrinsics.areEqual(code, "http_403") || Intrinsics.areEqual(code, "http_429"))) {
                return SignInFailure.Blocked;
            }
            String str2 = str;
            if (ChatGptAuth.REGION.containsMatchIn(str2)) {
                return SignInFailure.Region;
            }
            if (Intrinsics.areEqual(code, "invalid_grant")) {
                return SignInFailure.CodeExpired;
            }
            if (ChatGptAuth.DENIED_ERRORS.contains(code)) {
                return SignInFailure.Denied;
            }
            if (ChatGptAuth.PLAN_ERRORS.contains(code) || ChatGptAuth.PLAN.containsMatchIn(str2)) {
                return SignInFailure.NoPlanScope;
            }
            return SignInFailure.Exchange;
        }

        public final SignInException rejected(TokenResult.Rejected r) {
            Intrinsics.checkNotNullParameter(r, "r");
            return new SignInException(failureOf(r.getCode(), r.getDetail(), r.getNonJson()), CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{r.getCode(), r.getDetail()}), " — ", null, null, 0, null, null, 62, null), null, r.getCode(), 4, null);
        }

        public final String b64url(byte[] b) {
            Intrinsics.checkNotNullParameter(b, "b");
            String strEncodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(b);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        }

        public final byte[] b64urlDecode(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            byte[] bArrDecode = Base64.getUrlDecoder().decode(StringsKt.trimEnd(s, '='));
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            return bArrDecode;
        }

        public final String newHostId() {
            return "urn:uuid:" + UUID.randomUUID();
        }
    }
}
