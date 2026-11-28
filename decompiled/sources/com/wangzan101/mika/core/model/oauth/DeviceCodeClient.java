package com.wangzan101.mika.core.model.oauth;

import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.model.HttpSupport;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.RawResponse;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.voicecall.VoiceCallTone;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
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
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: DeviceCode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 (2\u00020\u0001:\u0001(BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0082@¢\u0006\u0002\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0018\u0010%\u001a\u00020&2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/core/model/oauth/DeviceCodeClient;", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "deviceUrl", "", "tokenUrl", "clientId", "scope", "allowedHosts", "", "extraDeviceForm", "", "<init>", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Map;)V", "json", "Lkotlinx/serialization/json/Json;", RootControl.KEY_START, "Lcom/wangzan101/mika/core/model/oauth/DeviceGrant;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "poll", "Lcom/wangzan101/mika/core/model/oauth/DevicePoll;", "deviceCode", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "interpret", NotificationCompat.CATEGORY_STATUS, "", "body", "postForm", "Lcom/wangzan101/mika/core/model/RawResponse;", ImagesContract.URL, "Lokhttp3/HttpUrl;", "form", "Lokhttp3/FormBody;", "(Lokhttp3/HttpUrl;Lokhttp3/FormBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "jsonObject", "Lkotlinx/serialization/json/JsonObject;", "failureOf", "Lcom/wangzan101/mika/core/model/oauth/AccountSignInFailure;", "code", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceCodeClient {
    private static final long DEFAULT_EXPIRES_SEC = 900;
    private static final long DEFAULT_INTERVAL_SEC = 5;
    public static final String DEVICE_GRANT = "urn:ietf:params:oauth:grant-type:device_code";
    private final Set<String> allowedHosts;
    private final String clientId;
    private final String deviceUrl;
    private final Map<String, String> extraDeviceForm;
    private final OkHttpClient http;
    private final Json json;
    private final String scope;
    private final String tokenUrl;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.oauth.DeviceCodeClient$poll$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceCode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.oauth.DeviceCodeClient", f = "DeviceCode.kt", i = {}, l = {TarConstants.SPARSELEN_GNU}, m = "poll", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceCodeClient.this.poll(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.oauth.DeviceCodeClient$postForm$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceCode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.oauth.DeviceCodeClient", f = "DeviceCode.kt", i = {}, l = {TarConstants.PREFIXLEN_XSTAR}, m = "postForm", n = {}, s = {})
    static final class C14041 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14041(Continuation<? super C14041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceCodeClient.this.postForm(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.oauth.DeviceCodeClient$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceCode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.oauth.DeviceCodeClient", f = "DeviceCode.kt", i = {}, l = {VoiceCallTone.TONE_MS}, m = RootControl.KEY_START, n = {}, s = {})
    static final class C14051 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14051(Continuation<? super C14051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceCodeClient.this.start(this);
        }
    }

    public DeviceCodeClient(OkHttpClient http, String deviceUrl, String tokenUrl, String clientId, String scope, Set<String> allowedHosts, Map<String, String> extraDeviceForm) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(deviceUrl, "deviceUrl");
        Intrinsics.checkNotNullParameter(tokenUrl, "tokenUrl");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(allowedHosts, "allowedHosts");
        Intrinsics.checkNotNullParameter(extraDeviceForm, "extraDeviceForm");
        this.http = http;
        this.deviceUrl = deviceUrl;
        this.tokenUrl = tokenUrl;
        this.clientId = clientId;
        this.scope = scope;
        this.allowedHosts = allowedHosts;
        this.extraDeviceForm = extraDeviceForm;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.oauth.DeviceCodeClient$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceCodeClient.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    public /* synthetic */ DeviceCodeClient(OkHttpClient okHttpClient, String str, String str2, String str3, String str4, Set set, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(okHttpClient, str, str2, str3, str4, set, (i & 64) != 0 ? MapsKt.emptyMap() : map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:84:0x017a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object start(Continuation<? super DeviceGrant> continuation) throws AccountSignInException {
        C14051 c14051;
        long jLongValue;
        long jLongValue2;
        Long longOrNull;
        Long longOrNull2;
        if (continuation instanceof C14051) {
            c14051 = (C14051) continuation;
            if ((c14051.label & Integer.MIN_VALUE) != 0) {
                c14051.label -= Integer.MIN_VALUE;
            } else {
                c14051 = new C14051(continuation);
            }
        } else {
            c14051 = new C14051(continuation);
        }
        Object objPostForm = c14051.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14051.label;
        int i2 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i == 0) {
            ResultKt.throwOnFailure(objPostForm);
            HttpUrl httpUrlCheck = OauthUrls.INSTANCE.check(this.deviceUrl, this.allowedHosts);
            FormBody.Builder builderAdd = new FormBody.Builder(objArr2 == true ? 1 : 0, i2, objArr == true ? 1 : 0).add("client_id", this.clientId).add("scope", this.scope);
            for (Map.Entry<String, String> entry : this.extraDeviceForm.entrySet()) {
                builderAdd.add(entry.getKey(), entry.getValue());
            }
            FormBody formBodyBuild = builderAdd.build();
            c14051.label = 1;
            objPostForm = postForm(httpUrlCheck, formBodyBuild, c14051);
            if (objPostForm == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objPostForm);
        }
        RawResponse rawResponse = (RawResponse) objPostForm;
        JsonObject jsonObject = jsonObject(rawResponse.getBody());
        if (jsonObject == null) {
            throw new AccountSignInException(AccountSignInFailure.Rejected, "http_" + rawResponse.getStatus(), null, 4, null);
        }
        if (rawResponse.getStatus() != 200) {
            String str = DeviceCodeKt.str(jsonObject, "error");
            if (str == null) {
                str = "http_" + rawResponse.getStatus();
            }
            String str2 = str;
            throw new AccountSignInException(failureOf(rawResponse.getStatus(), str2), str2, null, 4, null);
        }
        String str3 = DeviceCodeKt.str(jsonObject, "device_code");
        if (str3 != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                String str4 = DeviceCodeKt.str(jsonObject, "user_code");
                if (str4 != null) {
                    String str5 = str4.length() > 0 ? str4 : null;
                    if (str5 != null) {
                        String str6 = DeviceCodeKt.str(jsonObject, "verification_uri");
                        if (str6 != null) {
                            String str7 = str6.length() > 0 ? str6 : null;
                            if (str7 != null) {
                                String str8 = DeviceCodeKt.str(jsonObject, "verification_uri_complete");
                                String str9 = (str8 == null || str8.length() <= 0) ? null : str8;
                                Object obj = jsonObject.get("expires_in");
                                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                                if (jsonPrimitive == null || (longOrNull2 = JsonElementKt.getLongOrNull(jsonPrimitive)) == null) {
                                    jLongValue = 900;
                                } else {
                                    if (longOrNull2.longValue() <= 0) {
                                        longOrNull2 = null;
                                    }
                                    if (longOrNull2 != null) {
                                        jLongValue = longOrNull2.longValue();
                                    } else {
                                        jLongValue = 900;
                                    }
                                }
                                Object obj2 = jsonObject.get("interval");
                                JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                                if (jsonPrimitive2 == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive2)) == null) {
                                    jLongValue2 = 5;
                                } else {
                                    Long l = longOrNull.longValue() > 0 ? longOrNull : null;
                                    if (l != null) {
                                        jLongValue2 = l.longValue();
                                    } else {
                                        jLongValue2 = 5;
                                    }
                                }
                                return new DeviceGrant(new DeviceChallenge(str5, str7, str9, jLongValue, jLongValue2), str3);
                            }
                        }
                        throw new AccountSignInException(AccountSignInFailure.Rejected, "no_verification_uri", null, 4, null);
                    }
                }
                throw new AccountSignInException(AccountSignInFailure.Rejected, "no_user_code", null, 4, null);
            }
        }
        throw new AccountSignInException(AccountSignInFailure.Rejected, "no_device_code", null, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object poll(String str, Continuation<? super DevicePoll> continuation) throws AccountSignInException {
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
        Object objPostForm = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        int i2 = 1;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objPostForm);
                HttpUrl httpUrlCheck = OauthUrls.INSTANCE.check(this.tokenUrl, this.allowedHosts);
                FormBody formBodyBuild = new FormBody.Builder(objArr2 == true ? 1 : 0, i2, objArr == true ? 1 : 0).add("client_id", this.clientId).add("device_code", str).add("grant_type", DEVICE_GRANT).build();
                anonymousClass1.label = 1;
                objPostForm = postForm(httpUrlCheck, formBodyBuild, anonymousClass1);
                if (objPostForm == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objPostForm);
            }
            RawResponse rawResponse = (RawResponse) objPostForm;
            return interpret(rawResponse.getStatus(), rawResponse.getBody());
        } catch (AccountSignInException e) {
            Throwable cause = e.getCause();
            ModelError.Network network = cause instanceof ModelError ? (ModelError) cause : null;
            if (network == null) {
                network = new ModelError.Network(e);
            }
            return new DevicePoll.Failed(network);
        } catch (CancellationException e2) {
            throw e2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0086  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e7  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r3.equals("access_denied") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0077, code lost:
    
        if (r3.equals("authorization_denied") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:?, code lost:
    
        return new com.wangzan101.mika.core.model.oauth.DevicePoll.Rejected(r3, true);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.wangzan101.mika.core.model.oauth.DevicePoll interpret(int r20, java.lang.String r21) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.model.oauth.DeviceCodeClient.interpret(int, java.lang.String):com.wangzan101.mika.core.model.oauth.DevicePoll");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object postForm(HttpUrl httpUrl, FormBody formBody, Continuation<? super RawResponse> continuation) throws AccountSignInException {
        C14041 c14041;
        if (continuation instanceof C14041) {
            c14041 = (C14041) continuation;
            if ((c14041.label & Integer.MIN_VALUE) != 0) {
                c14041.label -= Integer.MIN_VALUE;
            } else {
                c14041 = new C14041(continuation);
            }
        } else {
            c14041 = new C14041(continuation);
        }
        Object objExecute = c14041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14041.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objExecute);
                HttpSupport httpSupport = HttpSupport.INSTANCE;
                OkHttpClient okHttpClient = this.http;
                Request requestBuild = new Request.Builder().url(httpUrl).header("Accept", "application/json").post(formBody).build();
                c14041.label = 1;
                objExecute = httpSupport.execute(okHttpClient, requestBuild, c14041);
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
            AccountSignInFailure accountSignInFailure = AccountSignInFailure.Network;
            String message = e.getMessage();
            throw new AccountSignInException(accountSignInFailure, message != null ? StringsKt.take(message, 40) : null, e);
        } catch (CancellationException e2) {
            throw e2;
        }
    }

    private final JsonObject jsonObject(String body) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            DeviceCodeClient deviceCodeClient = this;
            JsonElement toJsonElement = this.json.parseToJsonElement(body);
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (JsonObject) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    private final AccountSignInFailure failureOf(int status, String code) {
        if ((500 > status || status >= 600) && status != 429) {
            return Intrinsics.areEqual(code, "access_denied") ? AccountSignInFailure.Denied : AccountSignInFailure.Rejected;
        }
        return AccountSignInFailure.Network;
    }
}
