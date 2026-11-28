package com.wangzan101.mika.core.model.oauth;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.model.HttpSupport;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.RawResponse;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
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
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: XaiAuth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 22\u00020\u0001:\u00012BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013Jl\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00180\u00172$\b\u0002\u0010\u001b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001c2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010#J\f\u0010$\u001a\u00020\u001a*\u00020\u001aH\u0002J,\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050&2\b\u0010'\u001a\u0004\u0018\u00010\u00052\u0006\u0010(\u001a\u00020)H\u0082@¢\u0006\u0002\u0010*J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010.J\u0012\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/wangzan101/mika/core/model/oauth/XaiAuth;", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "issuer", "", "clientId", "issuerHosts", "", "verifyHosts", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "<init>", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Lkotlin/jvm/functions/Function0;)V", "json", "Lkotlinx/serialization/json/Json;", "discover", "Lcom/wangzan101/mika/core/model/oauth/XaiEndpoints;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signIn", "Lcom/wangzan101/mika/core/model/oauth/AccountSession;", "openBrowser", "Lkotlin/Function1;", "", "onChallenge", "Lcom/wangzan101/mika/core/model/oauth/DeviceChallenge;", "sleep", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "clock", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "Lcom/wangzan101/mika/core/model/oauth/OauthTokenResult;", "session", "(Lcom/wangzan101/mika/core/model/oauth/AccountSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withVerifiedHosts", "identity", "Lkotlin/Pair;", "userinfoUrl", "tokens", "Lcom/wangzan101/mika/core/model/oauth/OauthTokens;", "(Ljava/lang/String;Lcom/wangzan101/mika/core/model/oauth/OauthTokens;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "Lcom/wangzan101/mika/core/model/RawResponse;", ImagesContract.URL, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "jsonObject", "Lkotlinx/serialization/json/JsonObject;", "body", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XaiAuth {
    public static final String API_BASE = "https://api.x.ai/v1";
    public static final String CLIENT_ID = "b1a00492-073a-47ea-816f-4c329264a828";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String FALLBACK_VERIFY = "https://accounts.x.ai/oauth2/device";
    public static final String HOST = "auth.x.ai";
    public static final String ISSUER = "https://auth.x.ai";
    public static final String PROVIDER = "xai";
    public static final String SCOPES = "openid profile email offline_access grok-cli:access api:access";
    public static final String SCOPE_API = "api:access";
    public static final String SCOPE_CLI = "grok-cli:access";
    private final String clientId;
    private final OkHttpClient http;
    private final String issuer;
    private final Set<String> issuerHosts;
    private final Json json;
    private final Function0<Long> now;
    private final Set<String> verifyHosts;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.oauth.XaiAuth$discover$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XaiAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.oauth.XaiAuth", f = "XaiAuth.kt", i = {}, l = {37}, m = "discover", n = {}, s = {})
    static final class C14061 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14061(Continuation<? super C14061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XaiAuth.this.discover(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.oauth.XaiAuth$get$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XaiAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.oauth.XaiAuth", f = "XaiAuth.kt", i = {}, l = {158}, m = "get", n = {}, s = {})
    static final class C14071 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14071(Continuation<? super C14071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XaiAuth.this.get(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.oauth.XaiAuth$identity$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XaiAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.oauth.XaiAuth", f = "XaiAuth.kt", i = {0}, l = {137}, m = "identity", n = {"tokens"}, s = {"L$0"})
    static final class C14081 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14081(Continuation<? super C14081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XaiAuth.this.identity(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.oauth.XaiAuth$refresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XaiAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.oauth.XaiAuth", f = "XaiAuth.kt", i = {}, l = {100}, m = "refresh", n = {}, s = {})
    static final class C14091 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14091(Continuation<? super C14091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XaiAuth.this.refresh(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.oauth.XaiAuth$signIn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: XaiAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.oauth.XaiAuth", f = "XaiAuth.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 3, 3, 3}, l = {57, 59, 64, 68}, m = "signIn", n = {"openBrowser", "onChallenge", "sleep", "clock", "openBrowser", "onChallenge", "sleep", "clock", "endpoints", "client", "clock", "endpoints", "clock", "endpoints", "tokens"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C14101 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C14101(Continuation<? super C14101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XaiAuth.this.signIn(null, null, null, null, this);
        }
    }

    public XaiAuth(OkHttpClient http, String issuer, String clientId, Set<String> issuerHosts, Set<String> verifyHosts, Function0<Long> now) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(issuerHosts, "issuerHosts");
        Intrinsics.checkNotNullParameter(verifyHosts, "verifyHosts");
        Intrinsics.checkNotNullParameter(now, "now");
        this.http = http;
        this.issuer = issuer;
        this.clientId = clientId;
        this.issuerHosts = issuerHosts;
        this.verifyHosts = verifyHosts;
        this.now = now;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.oauth.XaiAuth$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XaiAuth.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    public /* synthetic */ XaiAuth(OkHttpClient okHttpClient, String str, String str2, Set set, Set set2, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(okHttpClient, (i & 2) != 0 ? ISSUER : str, (i & 4) != 0 ? CLIENT_ID : str2, (i & 8) != 0 ? SetsKt.setOf(HOST) : set, (i & 16) != 0 ? SetsKt.setOf((Object[]) new String[]{HOST, "accounts.x.ai"}) : set2, (i & 32) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.oauth.XaiAuth$1, reason: invalid class name */
    /* JADX INFO: compiled from: XaiAuth.kt */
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object discover(Continuation<? super XaiEndpoints> continuation) throws AccountSignInException {
        C14061 c14061;
        if (continuation instanceof C14061) {
            c14061 = (C14061) continuation;
            if ((c14061.label & Integer.MIN_VALUE) != 0) {
                c14061.label -= Integer.MIN_VALUE;
            } else {
                c14061 = new C14061(continuation);
            }
        } else {
            c14061 = new C14061(continuation);
        }
        Object obj = c14061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14061.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String url = OauthUrls.INSTANCE.check(StringsKt.trimEnd(this.issuer, IOUtils.DIR_SEPARATOR_UNIX) + "/.well-known/openid-configuration", this.issuerHosts).getUrl();
            c14061.label = 1;
            obj = get(url, c14061);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        RawResponse rawResponse = (RawResponse) obj;
        if (rawResponse.getStatus() != 200) {
            throw new AccountSignInException(AccountSignInFailure.Network, "http_" + rawResponse.getStatus(), null, 4, null);
        }
        JsonObject jsonObject = jsonObject(rawResponse.getBody());
        if (jsonObject != null) {
            String str = XaiAuthKt.str(jsonObject, "issuer");
            String str2 = null;
            if (Intrinsics.areEqual(str != null ? StringsKt.trimEnd(str, IOUtils.DIR_SEPARATOR_UNIX) : null, StringsKt.trimEnd(this.issuer, IOUtils.DIR_SEPARATOR_UNIX))) {
                String str3 = XaiAuthKt.str(jsonObject, "device_authorization_endpoint");
                if (str3 != null) {
                    String str4 = XaiAuthKt.str(jsonObject, "token_endpoint");
                    if (str4 == null) {
                        throw new AccountSignInException(AccountSignInFailure.BadIssuer, "no_token", null, 4, null);
                    }
                    OauthUrls.INSTANCE.check(str3, this.issuerHosts);
                    OauthUrls.INSTANCE.check(str4, this.issuerHosts);
                    String str5 = XaiAuthKt.str(jsonObject, "userinfo_endpoint");
                    if (str5 != null && OauthUrls.INSTANCE.allowed(str5, this.issuerHosts)) {
                        str2 = str5;
                    }
                    return new XaiEndpoints(str3, str4, str2);
                }
                throw new AccountSignInException(AccountSignInFailure.BadIssuer, "no_device", null, 4, null);
            }
            throw new AccountSignInException(AccountSignInFailure.BadIssuer, "issuer", null, 4, null);
        }
        throw new AccountSignInException(AccountSignInFailure.BadIssuer, "discovery", null, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0109  */
    /* JADX WARN: Code duplicated, block: B:33:0x012c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x012d  */
    /* JADX WARN: Code duplicated, block: B:37:0x013d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0147  */
    /* JADX WARN: Code duplicated, block: B:41:0x0150  */
    /* JADX WARN: Code duplicated, block: B:44:0x015a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0168  */
    /* JADX WARN: Code duplicated, block: B:53:0x0192 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0193  */
    /* JADX WARN: Code duplicated, block: B:57:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:63:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x017f A[EDGE_INSN: B:64:0x017f->B:51:0x017f BREAK  A[LOOP:0: B:42:0x0154->B:66:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object signIn(Function1<? super String, Unit> function1, Function1<? super DeviceChallenge, Unit> function2, Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function3, Function0<Long> function0, Continuation<? super AccountSession> continuation) throws AccountSignInException {
        C14101 c14101;
        Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function4;
        Function1<? super String, Unit> function5;
        Function1<? super DeviceChallenge, Unit> function6;
        Function0<Long> function7;
        Function1<? super String, Unit> function8;
        Function1<? super DeviceChallenge, Unit> function9;
        Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function10;
        Function0<Long> function11;
        DeviceCodeClient deviceCodeClient;
        XaiEndpoints xaiEndpoints;
        DeviceChallenge deviceChallengeWithVerifiedHosts;
        String verificationUriComplete;
        XaiEndpoints xaiEndpoints2;
        Function0<Long> function12;
        OauthTokens oauthTokens;
        Object objIdentity;
        OauthTokens oauthTokens2;
        Function0<Long> function13;
        List<String> scopes;
        Iterator<T> it;
        String str;
        CharSequence charSequence;
        String refreshToken;
        if (continuation instanceof C14101) {
            c14101 = (C14101) continuation;
            if ((c14101.label & Integer.MIN_VALUE) != 0) {
                c14101.label -= Integer.MIN_VALUE;
            } else {
                c14101 = new C14101(continuation);
            }
        } else {
            c14101 = new C14101(continuation);
        }
        Object objAwaitDeviceGrant = c14101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14101.label;
        if (i != 0) {
            if (i == 1) {
                function7 = (Function0) c14101.L$3;
                function4 = (Function2) c14101.L$2;
                function6 = (Function1) c14101.L$1;
                function5 = (Function1) c14101.L$0;
                ResultKt.throwOnFailure(objAwaitDeviceGrant);
            } else if (i == 2) {
                deviceCodeClient = (DeviceCodeClient) c14101.L$5;
                xaiEndpoints = (XaiEndpoints) c14101.L$4;
                function11 = (Function0) c14101.L$3;
                function10 = (Function2) c14101.L$2;
                function9 = (Function1) c14101.L$1;
                function8 = (Function1) c14101.L$0;
                ResultKt.throwOnFailure(objAwaitDeviceGrant);
                DeviceGrant deviceGrant = (DeviceGrant) objAwaitDeviceGrant;
                deviceChallengeWithVerifiedHosts = withVerifiedHosts(deviceGrant.getChallenge());
                function9.invoke(deviceChallengeWithVerifiedHosts);
                verificationUriComplete = deviceChallengeWithVerifiedHosts.getVerificationUriComplete();
                if (verificationUriComplete == null) {
                    verificationUriComplete = deviceChallengeWithVerifiedHosts.getVerificationUri();
                }
                function8.invoke(verificationUriComplete);
                XaiAuth$signIn$tokens$1 xaiAuth$signIn$tokens$1 = new XaiAuth$signIn$tokens$1(deviceCodeClient, null);
                c14101.L$0 = function11;
                c14101.L$1 = xaiEndpoints;
                c14101.L$2 = null;
                c14101.L$3 = null;
                c14101.L$4 = null;
                c14101.L$5 = null;
                c14101.label = 3;
                objAwaitDeviceGrant = DeviceCodeKt.awaitDeviceGrant(deviceGrant, function11, function10, xaiAuth$signIn$tokens$1, c14101);
                if (objAwaitDeviceGrant == coroutine_suspended) {
                    return coroutine_suspended;
                }
                xaiEndpoints2 = xaiEndpoints;
                function12 = function11;
                oauthTokens = (OauthTokens) objAwaitDeviceGrant;
                if (!oauthTokens.getScopes().isEmpty()) {
                    scopes = oauthTokens.getScopes();
                    if (scopes instanceof Collection) {
                        it = scopes.iterator();
                        do {
                            if (it.hasNext()) {
                                throw new AccountSignInException(AccountSignInFailure.NoSubscription, "scope", null, 4, null);
                            }
                            str = (String) it.next();
                            if (Intrinsics.areEqual(str, SCOPE_CLI)) {
                                break;
                                break;
                            }
                        } while (!Intrinsics.areEqual(str, SCOPE_API));
                    } else {
                        it = scopes.iterator();
                        do {
                            if (it.hasNext()) {
                                throw new AccountSignInException(AccountSignInFailure.NoSubscription, "scope", null, 4, null);
                            }
                            str = (String) it.next();
                            if (Intrinsics.areEqual(str, SCOPE_CLI)) {
                                break;
                                break;
                            }
                        } while (!Intrinsics.areEqual(str, SCOPE_API));
                    }
                }
                String userinfoUrl = xaiEndpoints2.getUserinfoUrl();
                c14101.L$0 = function12;
                c14101.L$1 = xaiEndpoints2;
                c14101.L$2 = oauthTokens;
                c14101.label = 4;
                objIdentity = identity(userinfoUrl, oauthTokens, c14101);
                if (objIdentity == coroutine_suspended) {
                    return coroutine_suspended;
                }
                oauthTokens2 = oauthTokens;
                objAwaitDeviceGrant = objIdentity;
                function13 = function12;
            } else if (i == 3) {
                xaiEndpoints2 = (XaiEndpoints) c14101.L$1;
                function12 = (Function0) c14101.L$0;
                ResultKt.throwOnFailure(objAwaitDeviceGrant);
                oauthTokens = (OauthTokens) objAwaitDeviceGrant;
                if (!oauthTokens.getScopes().isEmpty()) {
                    scopes = oauthTokens.getScopes();
                    if ((scopes instanceof Collection) || !scopes.isEmpty()) {
                        it = scopes.iterator();
                        do {
                            if (it.hasNext()) {
                                str = (String) it.next();
                                if (Intrinsics.areEqual(str, SCOPE_CLI)) {
                                    break;
                                }
                            }
                        } while (!Intrinsics.areEqual(str, SCOPE_API));
                    }
                    throw new AccountSignInException(AccountSignInFailure.NoSubscription, "scope", null, 4, null);
                }
                String userinfoUrl2 = xaiEndpoints2.getUserinfoUrl();
                c14101.L$0 = function12;
                c14101.L$1 = xaiEndpoints2;
                c14101.L$2 = oauthTokens;
                c14101.label = 4;
                objIdentity = identity(userinfoUrl2, oauthTokens, c14101);
                if (objIdentity == coroutine_suspended) {
                    return coroutine_suspended;
                }
                oauthTokens2 = oauthTokens;
                objAwaitDeviceGrant = objIdentity;
                function13 = function12;
            } else {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oauthTokens2 = (OauthTokens) c14101.L$2;
                xaiEndpoints2 = (XaiEndpoints) c14101.L$1;
                function13 = (Function0) c14101.L$0;
                ResultKt.throwOnFailure(objAwaitDeviceGrant);
            }
            Pair pair = (Pair) objAwaitDeviceGrant;
            charSequence = (CharSequence) pair.getFirst();
            if (StringsKt.isBlank(charSequence)) {
                charSequence = PROVIDER;
            }
            String str2 = (String) charSequence;
            String str3 = (String) pair.getSecond();
            String accessToken = oauthTokens2.getAccessToken();
            refreshToken = oauthTokens2.getRefreshToken();
            if (refreshToken == null) {
                refreshToken = "";
            }
            return new AccountSession(PROVIDER, str2, str3, accessToken, refreshToken, function13.invoke().longValue() + (oauthTokens2.getExpiresInSec() * ((long) 1000)), oauthTokens2.getScopes(), API_BASE, this.clientId, StringsKt.trimEnd(this.issuer, IOUtils.DIR_SEPARATOR_UNIX), xaiEndpoints2.getTokenUrl());
        }
        ResultKt.throwOnFailure(objAwaitDeviceGrant);
        c14101.L$0 = function1;
        c14101.L$1 = function2;
        function4 = function3;
        c14101.L$2 = function4;
        c14101.L$3 = function0;
        c14101.label = 1;
        Object objDiscover = discover(c14101);
        if (objDiscover == coroutine_suspended) {
            return coroutine_suspended;
        }
        function5 = function1;
        objAwaitDeviceGrant = objDiscover;
        function6 = function2;
        function7 = function0;
        XaiEndpoints xaiEndpoints3 = (XaiEndpoints) objAwaitDeviceGrant;
        DeviceCodeClient deviceCodeClient2 = new DeviceCodeClient(this.http, xaiEndpoints3.getDeviceUrl(), xaiEndpoints3.getTokenUrl(), this.clientId, SCOPES, this.issuerHosts, null, 64, null);
        c14101.L$0 = function5;
        c14101.L$1 = function6;
        c14101.L$2 = function4;
        c14101.L$3 = function7;
        c14101.L$4 = xaiEndpoints3;
        c14101.L$5 = deviceCodeClient2;
        c14101.label = 2;
        Object objStart = deviceCodeClient2.start(c14101);
        if (objStart == coroutine_suspended) {
            return coroutine_suspended;
        }
        function8 = function5;
        function9 = function6;
        function10 = function4;
        function11 = function7;
        deviceCodeClient = deviceCodeClient2;
        xaiEndpoints = xaiEndpoints3;
        objAwaitDeviceGrant = objStart;
        DeviceGrant deviceGrant2 = (DeviceGrant) objAwaitDeviceGrant;
        deviceChallengeWithVerifiedHosts = withVerifiedHosts(deviceGrant2.getChallenge());
        function9.invoke(deviceChallengeWithVerifiedHosts);
        verificationUriComplete = deviceChallengeWithVerifiedHosts.getVerificationUriComplete();
        if (verificationUriComplete == null) {
            verificationUriComplete = deviceChallengeWithVerifiedHosts.getVerificationUri();
        }
        function8.invoke(verificationUriComplete);
        XaiAuth$signIn$tokens$1 xaiAuth$signIn$tokens$2 = new XaiAuth$signIn$tokens$1(deviceCodeClient, null);
        c14101.L$0 = function11;
        c14101.L$1 = xaiEndpoints;
        c14101.L$2 = null;
        c14101.L$3 = null;
        c14101.L$4 = null;
        c14101.L$5 = null;
        c14101.label = 3;
        objAwaitDeviceGrant = DeviceCodeKt.awaitDeviceGrant(deviceGrant2, function11, function10, xaiAuth$signIn$tokens$2, c14101);
        if (objAwaitDeviceGrant == coroutine_suspended) {
            return coroutine_suspended;
        }
        xaiEndpoints2 = xaiEndpoints;
        function12 = function11;
        oauthTokens = (OauthTokens) objAwaitDeviceGrant;
        if (!oauthTokens.getScopes().isEmpty()) {
            scopes = oauthTokens.getScopes();
            if (scopes instanceof Collection) {
                it = scopes.iterator();
                do {
                    if (it.hasNext()) {
                        throw new AccountSignInException(AccountSignInFailure.NoSubscription, "scope", null, 4, null);
                    }
                    str = (String) it.next();
                    if (Intrinsics.areEqual(str, SCOPE_CLI)) {
                        break;
                        break;
                    }
                } while (!Intrinsics.areEqual(str, SCOPE_API));
            } else {
                it = scopes.iterator();
                do {
                    if (it.hasNext()) {
                        throw new AccountSignInException(AccountSignInFailure.NoSubscription, "scope", null, 4, null);
                    }
                    str = (String) it.next();
                    if (Intrinsics.areEqual(str, SCOPE_CLI)) {
                        break;
                        break;
                    }
                } while (!Intrinsics.areEqual(str, SCOPE_API));
            }
            Pair pair2 = (Pair) objAwaitDeviceGrant;
            charSequence = (CharSequence) pair2.getFirst();
            if (StringsKt.isBlank(charSequence)) {
                charSequence = PROVIDER;
            }
            String str4 = (String) charSequence;
            String str5 = (String) pair2.getSecond();
            String accessToken2 = oauthTokens2.getAccessToken();
            refreshToken = oauthTokens2.getRefreshToken();
            if (refreshToken == null) {
                refreshToken = "";
            }
            return new AccountSession(PROVIDER, str4, str5, accessToken2, refreshToken, function13.invoke().longValue() + (oauthTokens2.getExpiresInSec() * ((long) 1000)), oauthTokens2.getScopes(), API_BASE, this.clientId, StringsKt.trimEnd(this.issuer, IOUtils.DIR_SEPARATOR_UNIX), xaiEndpoints2.getTokenUrl());
        }
        String userinfoUrl3 = xaiEndpoints2.getUserinfoUrl();
        c14101.L$0 = function12;
        c14101.L$1 = xaiEndpoints2;
        c14101.L$2 = oauthTokens;
        c14101.label = 4;
        objIdentity = identity(userinfoUrl3, oauthTokens, c14101);
        if (objIdentity == coroutine_suspended) {
            return coroutine_suspended;
        }
        oauthTokens2 = oauthTokens;
        objAwaitDeviceGrant = objIdentity;
        function13 = function12;
        Pair pair3 = (Pair) objAwaitDeviceGrant;
        charSequence = (CharSequence) pair3.getFirst();
        if (StringsKt.isBlank(charSequence)) {
            charSequence = PROVIDER;
        }
        String str6 = (String) charSequence;
        String str7 = (String) pair3.getSecond();
        String accessToken3 = oauthTokens2.getAccessToken();
        refreshToken = oauthTokens2.getRefreshToken();
        if (refreshToken == null) {
            refreshToken = "";
        }
        return new AccountSession(PROVIDER, str6, str7, accessToken3, refreshToken, function13.invoke().longValue() + (oauthTokens2.getExpiresInSec() * ((long) 1000)), oauthTokens2.getScopes(), API_BASE, this.clientId, StringsKt.trimEnd(this.issuer, IOUtils.DIR_SEPARATOR_UNIX), xaiEndpoints2.getTokenUrl());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.oauth.XaiAuth$signIn$2, reason: invalid class name */
    /* JADX INFO: compiled from: XaiAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<Long, Continuation<? super Unit>, Object>, SuspendFunction {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(2, DeviceCodeKt.class, "oauthSleep", "oauthSleep(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return DeviceCodeKt.oauthSleep(j, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
            return invoke(l.longValue(), continuation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object signIn$default(XaiAuth xaiAuth, Function1 function1, Function1 function2, Function2 function3, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function3 = AnonymousClass2.INSTANCE;
        }
        Function2 function4 = function3;
        if ((i & 8) != 0) {
            function0 = xaiAuth.now;
        }
        return xaiAuth.signIn(function1, function2, function4, function0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0176  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object refresh(AccountSession accountSession, Continuation<? super OauthTokenResult> continuation) {
        C14091 c14091;
        long jLongValue;
        List listSplit$default;
        Long longOrNull;
        if (continuation instanceof C14091) {
            c14091 = (C14091) continuation;
            if ((c14091.label & Integer.MIN_VALUE) != 0) {
                c14091.label -= Integer.MIN_VALUE;
            } else {
                c14091 = new C14091(continuation);
            }
        } else {
            c14091 = new C14091(continuation);
        }
        Object objExecute = c14091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14091.label;
        ArrayList arrayList = null;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objExecute);
                if (accountSession.getRefreshToken().length() == 0) {
                    return new OauthTokenResult.Rejected("no_refresh_token", true);
                }
                String issuer = accountSession.getIssuer();
                if (StringsKt.isBlank(issuer)) {
                    issuer = this.issuer;
                }
                String strTrimEnd = StringsKt.trimEnd(issuer, IOUtils.DIR_SEPARATOR_UNIX);
                String tokenUrl = accountSession.getTokenUrl();
                if (StringsKt.isBlank(tokenUrl)) {
                    tokenUrl = strTrimEnd + "/oauth2/token";
                }
                try {
                    HttpUrl httpUrlCheck = OauthUrls.INSTANCE.check(tokenUrl, this.issuerHosts);
                    FormBody.Builder builderAdd = new FormBody.Builder(null, 1, null).add("grant_type", "refresh_token").add("refresh_token", accountSession.getRefreshToken());
                    String clientId = accountSession.getClientId();
                    if (StringsKt.isBlank(clientId)) {
                        clientId = this.clientId;
                    }
                    FormBody formBodyBuild = builderAdd.add("client_id", clientId).build();
                    HttpSupport httpSupport = HttpSupport.INSTANCE;
                    OkHttpClient okHttpClient = this.http;
                    Request requestBuild = new Request.Builder().url(httpUrlCheck).header("Accept", "application/json").post(formBodyBuild).build();
                    c14091.label = 1;
                    objExecute = httpSupport.execute(okHttpClient, requestBuild, c14091);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (AccountSignInException e) {
                    String code = e.getCode();
                    if (code == null) {
                        code = "host";
                    }
                    return new OauthTokenResult.Rejected(code, true);
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objExecute);
            }
            RawResponse rawResponse = (RawResponse) objExecute;
            int status = rawResponse.getStatus();
            if (500 <= status && status < 600) {
                return new OauthTokenResult.Failed(new ModelError.Server(rawResponse.getStatus(), null, 2, null));
            }
            JsonObject jsonObject = jsonObject(rawResponse.getBody());
            String str = jsonObject != null ? XaiAuthKt.str(jsonObject, "error") : null;
            if (rawResponse.getStatus() == 200 && str == null && jsonObject != null) {
                String str2 = XaiAuthKt.str(jsonObject, "access_token");
                if (str2 == null) {
                    return new OauthTokenResult.Rejected("no_access_token", false);
                }
                String str3 = XaiAuthKt.str(jsonObject, "refresh_token");
                String str4 = XaiAuthKt.str(jsonObject, "id_token");
                Object obj = jsonObject.get("expires_in");
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive)) == null) {
                    jLongValue = 3600;
                } else {
                    if (longOrNull.longValue() <= 0) {
                        longOrNull = null;
                    }
                    if (longOrNull != null) {
                        jLongValue = longOrNull.longValue();
                    } else {
                        jLongValue = 3600;
                    }
                }
                long j = jLongValue;
                String str5 = XaiAuthKt.str(jsonObject, "scope");
                if (str5 != null && (listSplit$default = StringsKt.split$default((CharSequence) str5, new char[]{' '}, false, 0, 6, (Object) null)) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listSplit$default) {
                        if (((String) obj2).length() > 0) {
                            arrayList2.add(obj2);
                        }
                    }
                    arrayList = arrayList2;
                }
                return new OauthTokenResult.Ok(new OauthTokens(str2, str3, str4, j, arrayList == null ? CollectionsKt.emptyList() : arrayList, API_BASE));
            }
            if (str == null) {
                str = "http_" + rawResponse.getStatus();
            }
            return new OauthTokenResult.Rejected(str, DeviceCodeKt.getTERMINAL_REFRESH().contains(str) || rawResponse.getStatus() == 401);
        } catch (ModelError e2) {
            return new OauthTokenResult.Failed(e2);
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    private final DeviceChallenge withVerifiedHosts(DeviceChallenge deviceChallenge) throws AccountSignInException {
        String verificationUri = OauthUrls.INSTANCE.allowed(deviceChallenge.getVerificationUri(), this.verifyHosts) ? deviceChallenge.getVerificationUri() : FALLBACK_VERIFY;
        if (!OauthUrls.INSTANCE.allowed(verificationUri, this.verifyHosts)) {
            throw new AccountSignInException(AccountSignInFailure.BadIssuer, "verify", null, 4, null);
        }
        String verificationUriComplete = deviceChallenge.getVerificationUriComplete();
        return DeviceChallenge.copy$default(deviceChallenge, null, verificationUri, (verificationUriComplete == null || !OauthUrls.INSTANCE.allowed(verificationUriComplete, this.verifyHosts)) ? null : verificationUriComplete, 0L, 0L, 25, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object identity(String str, OauthTokens oauthTokens, Continuation<? super Pair<String, String>> continuation) {
        C14081 c14081;
        RawResponse rawResponse;
        if (continuation instanceof C14081) {
            c14081 = (C14081) continuation;
            if ((c14081.label & Integer.MIN_VALUE) != 0) {
                c14081.label -= Integer.MIN_VALUE;
            } else {
                c14081 = new C14081(continuation);
            }
        } else {
            c14081 = new C14081(continuation);
        }
        Object objExecute = c14081.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14081.label;
        JsonObject jsonObject = null;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objExecute);
                if (str != null) {
                    HttpSupport httpSupport = HttpSupport.INSTANCE;
                    OkHttpClient okHttpClient = this.http;
                    Request requestBuild = new Request.Builder().url(str).header("Accept", "application/json").header("Authorization", "Bearer " + oauthTokens.getAccessToken()).get().build();
                    c14081.L$0 = oauthTokens;
                    c14081.label = 1;
                    objExecute = httpSupport.execute(okHttpClient, requestBuild, c14081);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return INSTANCE.idClaims(oauthTokens.getIdToken());
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oauthTokens = (OauthTokens) c14081.L$0;
            ResultKt.throwOnFailure(objExecute);
            rawResponse = (RawResponse) objExecute;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            rawResponse = null;
        }
        if (rawResponse != null) {
            if (rawResponse.getStatus() != 200) {
                rawResponse = null;
            }
            if (rawResponse != null) {
                jsonObject = jsonObject(rawResponse.getBody());
            }
        }
        if (jsonObject != null) {
            String str2 = XaiAuthKt.str(jsonObject, "sub");
            if (str2 == null) {
                str2 = "";
            }
            String str3 = XaiAuthKt.str(jsonObject, "email");
            String str4 = (str3 == null && (str3 = XaiAuthKt.str(jsonObject, "preferred_username")) == null) ? "" : str3;
            if (str2.length() > 0 || str4.length() > 0) {
                return TuplesKt.to(str2, str4);
            }
        }
        return INSTANCE.idClaims(oauthTokens.getIdToken());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object get(String str, Continuation<? super RawResponse> continuation) throws AccountSignInException {
        C14071 c14071;
        if (continuation instanceof C14071) {
            c14071 = (C14071) continuation;
            if ((c14071.label & Integer.MIN_VALUE) != 0) {
                c14071.label -= Integer.MIN_VALUE;
            } else {
                c14071 = new C14071(continuation);
            }
        } else {
            c14071 = new C14071(continuation);
        }
        Object objExecute = c14071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14071.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objExecute);
                HttpSupport httpSupport = HttpSupport.INSTANCE;
                OkHttpClient okHttpClient = this.http;
                Request requestBuild = new Request.Builder().url(str).header("Accept", "application/json").get().build();
                c14071.label = 1;
                objExecute = httpSupport.execute(okHttpClient, requestBuild, c14071);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objExecute);
            }
            return (RawResponse) objExecute;
        } catch (ModelError e) {
            throw new AccountSignInException(AccountSignInFailure.Network, ProxyConfig.MATCH_HTTP, e);
        } catch (CancellationException e2) {
            throw e2;
        }
    }

    private final JsonObject jsonObject(String body) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            XaiAuth xaiAuth = this;
            JsonElement toJsonElement = this.json.parseToJsonElement(body);
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (JsonObject) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    /* JADX INFO: compiled from: XaiAuth.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/model/oauth/XaiAuth$Companion;", "", "<init>", "()V", "PROVIDER", "", "HOST", "ISSUER", "CLIENT_ID", "SCOPE_CLI", "SCOPE_API", "SCOPES", "API_BASE", "FALLBACK_VERIFY", "idClaims", "Lkotlin/Pair;", "idToken", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Pair<String, String> idClaims(String idToken) {
            List listSplit$default;
            String str;
            Object objM9749constructorimpl;
            Object objM9749constructorimpl2;
            if (idToken == null || (listSplit$default = StringsKt.split$default((CharSequence) idToken, new char[]{'.'}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt.getOrNull(listSplit$default, 1)) == null) {
                return TuplesKt.to("", "");
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Base64.getUrlDecoder().decode(StringsKt.trimEnd(str, '=')));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            byte[] bArr = (byte[]) objM9749constructorimpl;
            if (bArr == null) {
                return TuplesKt.to("", "");
            }
            try {
                Result.Companion companion4 = Result.INSTANCE;
                Companion companion5 = this;
                JsonElement toJsonElement = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.oauth.XaiAuth$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return XaiAuth.Companion.idClaims$lambda$2$lambda$1((JsonBuilder) obj);
                    }
                }, 1, null).parseToJsonElement(new String(bArr, Charsets.UTF_8));
                objM9749constructorimpl2 = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
            } catch (Throwable th2) {
                Result.Companion companion6 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = null;
            }
            JsonObject jsonObject = (JsonObject) objM9749constructorimpl2;
            if (jsonObject != null) {
                String str2 = XaiAuthKt.str(jsonObject, "email");
                if (str2 == null) {
                    Object obj = jsonObject.get((Object) "https://api.x.ai/profile");
                    JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
                    String str3 = jsonObject2 != null ? XaiAuthKt.str(jsonObject2, "email") : null;
                    str2 = str3 == null ? "" : str3;
                }
                String str4 = XaiAuthKt.str(jsonObject, "sub");
                return TuplesKt.to(str4 != null ? str4 : "", str2);
            }
            return TuplesKt.to("", "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit idClaims$lambda$2$lambda$1(JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setIgnoreUnknownKeys(true);
            return Unit.INSTANCE;
        }
    }
}
