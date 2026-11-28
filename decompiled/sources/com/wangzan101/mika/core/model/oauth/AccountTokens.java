package com.wangzan101.mika.core.model.oauth;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.model.BearerToken;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: AccountSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b\u00126\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u0005\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/model/oauth/AccountTokens;", "Lcom/wangzan101/mika/core/model/BearerToken;", "account", "", "refresh", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/model/oauth/AccountSession;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/core/model/oauth/OauthTokenResult;", "", "load", "Lkotlin/Function0;", "save", "Lkotlin/ParameterName;", "name", "before", "after", "", MainScreenWatch.KEY_NOW, "", "refreshAheadMs", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;J)V", "Lkotlin/jvm/functions/Function2;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "refreshable", "", "getRefreshable", "()Z", "get", "fresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountTokens implements BearerToken {
    private final String account;
    private final Function0<AccountSession> load;
    private final Mutex lock;
    private final Function0<Long> now;
    private final Function2<AccountSession, Continuation<? super OauthTokenResult>, Object> refresh;
    private final long refreshAheadMs;
    private final Function2<AccountSession, AccountSession, Unit> save;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.oauth.AccountTokens$get$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AccountSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.oauth.AccountTokens", f = "AccountSession.kt", i = {0, 0, 1, 1}, l = {127, 97}, m = "get", n = {"$this$withLock_u24default$iv", "fresh", "$this$withLock_u24default$iv", "s"}, s = {"L$0", "Z$0", "L$0", "L$1"})
    static final class C14031 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C14031(Continuation<? super C14031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AccountTokens.this.get(false, this);
        }
    }

    @Override // com.wangzan101.mika.core.model.BearerToken
    public boolean getRefreshable() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AccountTokens(String account, Function2<? super AccountSession, ? super Continuation<? super OauthTokenResult>, ? extends Object> refresh, Function0<AccountSession> load, Function2<? super AccountSession, ? super AccountSession, Unit> save, Function0<Long> now, long j) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(load, "load");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(now, "now");
        this.account = account;
        this.refresh = refresh;
        this.load = load;
        this.save = save;
        this.now = now;
        this.refreshAheadMs = j;
        this.lock = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.oauth.AccountTokens$1, reason: invalid class name */
    /* JADX INFO: compiled from: AccountSession.kt */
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

    public /* synthetic */ AccountTokens(String str, Function2 function2, Function0 function0, Function2 function3, Function0 function1, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function2, function0, function3, (i & 16) != 0 ? AnonymousClass1.INSTANCE : function1, (i & 32) != 0 ? 300000L : j);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bf A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:13:0x0036, B:40:0x00b9, B:42:0x00bf, B:44:0x00cf, B:45:0x00d3, B:47:0x00f6, B:48:0x00fa, B:50:0x0104, B:51:0x0108, B:55:0x012a, B:57:0x012e, B:59:0x0136, B:60:0x0146, B:61:0x0147, B:62:0x014c, B:63:0x014d, B:65:0x0151, B:66:0x0157, B:67:0x0158, B:68:0x015d), top: B:76:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00cf A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:13:0x0036, B:40:0x00b9, B:42:0x00bf, B:44:0x00cf, B:45:0x00d3, B:47:0x00f6, B:48:0x00fa, B:50:0x0104, B:51:0x0108, B:55:0x012a, B:57:0x012e, B:59:0x0136, B:60:0x0146, B:61:0x0147, B:62:0x014c, B:63:0x014d, B:65:0x0151, B:66:0x0157, B:67:0x0158, B:68:0x015d), top: B:76:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f6 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:13:0x0036, B:40:0x00b9, B:42:0x00bf, B:44:0x00cf, B:45:0x00d3, B:47:0x00f6, B:48:0x00fa, B:50:0x0104, B:51:0x0108, B:55:0x012a, B:57:0x012e, B:59:0x0136, B:60:0x0146, B:61:0x0147, B:62:0x014c, B:63:0x014d, B:65:0x0151, B:66:0x0157, B:67:0x0158, B:68:0x015d), top: B:76:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0104 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:13:0x0036, B:40:0x00b9, B:42:0x00bf, B:44:0x00cf, B:45:0x00d3, B:47:0x00f6, B:48:0x00fa, B:50:0x0104, B:51:0x0108, B:55:0x012a, B:57:0x012e, B:59:0x0136, B:60:0x0146, B:61:0x0147, B:62:0x014c, B:63:0x014d, B:65:0x0151, B:66:0x0157, B:67:0x0158, B:68:0x015d), top: B:76:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x012a A[Catch: all -> 0x003b, TRY_ENTER, TryCatch #1 {all -> 0x003b, blocks: (B:13:0x0036, B:40:0x00b9, B:42:0x00bf, B:44:0x00cf, B:45:0x00d3, B:47:0x00f6, B:48:0x00fa, B:50:0x0104, B:51:0x0108, B:55:0x012a, B:57:0x012e, B:59:0x0136, B:60:0x0146, B:61:0x0147, B:62:0x014c, B:63:0x014d, B:65:0x0151, B:66:0x0157, B:67:0x0158, B:68:0x015d), top: B:76:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x012e A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:13:0x0036, B:40:0x00b9, B:42:0x00bf, B:44:0x00cf, B:45:0x00d3, B:47:0x00f6, B:48:0x00fa, B:50:0x0104, B:51:0x0108, B:55:0x012a, B:57:0x012e, B:59:0x0136, B:60:0x0146, B:61:0x0147, B:62:0x014c, B:63:0x014d, B:65:0x0151, B:66:0x0157, B:67:0x0158, B:68:0x015d), top: B:76:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0136 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:13:0x0036, B:40:0x00b9, B:42:0x00bf, B:44:0x00cf, B:45:0x00d3, B:47:0x00f6, B:48:0x00fa, B:50:0x0104, B:51:0x0108, B:55:0x012a, B:57:0x012e, B:59:0x0136, B:60:0x0146, B:61:0x0147, B:62:0x014c, B:63:0x014d, B:65:0x0151, B:66:0x0157, B:67:0x0158, B:68:0x015d), top: B:76:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0147 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:13:0x0036, B:40:0x00b9, B:42:0x00bf, B:44:0x00cf, B:45:0x00d3, B:47:0x00f6, B:48:0x00fa, B:50:0x0104, B:51:0x0108, B:55:0x012a, B:57:0x012e, B:59:0x0136, B:60:0x0146, B:61:0x0147, B:62:0x014c, B:63:0x014d, B:65:0x0151, B:66:0x0157, B:67:0x0158, B:68:0x015d), top: B:76:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x014d A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:13:0x0036, B:40:0x00b9, B:42:0x00bf, B:44:0x00cf, B:45:0x00d3, B:47:0x00f6, B:48:0x00fa, B:50:0x0104, B:51:0x0108, B:55:0x012a, B:57:0x012e, B:59:0x0136, B:60:0x0146, B:61:0x0147, B:62:0x014c, B:63:0x014d, B:65:0x0151, B:66:0x0157, B:67:0x0158, B:68:0x015d), top: B:76:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0151 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:13:0x0036, B:40:0x00b9, B:42:0x00bf, B:44:0x00cf, B:45:0x00d3, B:47:0x00f6, B:48:0x00fa, B:50:0x0104, B:51:0x0108, B:55:0x012a, B:57:0x012e, B:59:0x0136, B:60:0x0146, B:61:0x0147, B:62:0x014c, B:63:0x014d, B:65:0x0151, B:66:0x0157, B:67:0x0158, B:68:0x015d), top: B:76:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0158 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:13:0x0036, B:40:0x00b9, B:42:0x00bf, B:44:0x00cf, B:45:0x00d3, B:47:0x00f6, B:48:0x00fa, B:50:0x0104, B:51:0x0108, B:55:0x012a, B:57:0x012e, B:59:0x0136, B:60:0x0146, B:61:0x0147, B:62:0x014c, B:63:0x014d, B:65:0x0151, B:66:0x0157, B:67:0x0158, B:68:0x015d), top: B:76:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.core.model.BearerToken
    public Object get(boolean z, Continuation<? super String> continuation) {
        C14031 c14031;
        Mutex mutex;
        boolean z2;
        Mutex mutex2;
        AccountSession accountSession;
        String accessToken;
        OauthTokenResult oauthTokenResult;
        String refreshToken;
        List<String> scopes;
        String apiBase;
        if (continuation instanceof C14031) {
            c14031 = (C14031) continuation;
            if ((c14031.label & Integer.MIN_VALUE) != 0) {
                c14031.label -= Integer.MIN_VALUE;
            } else {
                c14031 = new C14031(continuation);
            }
        } else {
            c14031 = new C14031(continuation);
        }
        Object obj = c14031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14031.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.lock;
                c14031.L$0 = mutex;
                z2 = z;
                c14031.Z$0 = z2;
                c14031.label = 1;
                if (mutex.lock(null, c14031) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    accountSession = (AccountSession) c14031.L$1;
                    mutex2 = (Mutex) c14031.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        oauthTokenResult = (OauthTokenResult) obj;
                        if (oauthTokenResult instanceof OauthTokenResult.Ok) {
                            OauthTokens tokens = ((OauthTokenResult.Ok) oauthTokenResult).getTokens();
                            String accessToken2 = tokens.getAccessToken();
                            refreshToken = tokens.getRefreshToken();
                            if (refreshToken == null) {
                                refreshToken = accountSession.getRefreshToken();
                            }
                            String str = refreshToken;
                            long jLongValue = this.now.invoke().longValue() + (tokens.getExpiresInSec() * ((long) 1000));
                            scopes = tokens.getScopes();
                            if (scopes.isEmpty()) {
                                scopes = accountSession.getScopes();
                            }
                            List<String> list = scopes;
                            apiBase = tokens.getApiBase();
                            if (apiBase == null) {
                                apiBase = accountSession.getApiBase();
                            }
                            AccountSession accountSessionCopy$default = AccountSession.copy$default(accountSession, null, null, null, accessToken2, str, jLongValue, list, apiBase, null, null, null, 1799, null);
                            this.save.invoke(accountSession, accountSessionCopy$default);
                            accessToken = accountSessionCopy$default.getAccessToken();
                            mutex = mutex2;
                            mutex.unlock(null);
                            return accessToken;
                        }
                        if (oauthTokenResult instanceof OauthTokenResult.Rejected) {
                            if (((OauthTokenResult.Rejected) oauthTokenResult).getTerminal()) {
                                this.save.invoke(accountSession, accountSession.signedOut());
                                throw new ModelError.SignInExpired(this.account);
                            }
                            throw new ModelError.Auth();
                        }
                        if (oauthTokenResult instanceof OauthTokenResult.Failed) {
                            throw ((OauthTokenResult.Failed) oauthTokenResult).getError();
                        }
                        throw new NoWhenBranchMatchedException();
                    } catch (Throwable th) {
                        th = th;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                z2 = c14031.Z$0;
                Mutex mutex3 = (Mutex) c14031.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
            }
            AccountSession accountSessionInvoke = this.load.invoke();
            if (accountSessionInvoke != null) {
                if (!accountSessionInvoke.getSignedIn()) {
                    accountSessionInvoke = null;
                }
                if (accountSessionInvoke != null) {
                    if (z2 || accountSessionInvoke.getAccessToken().length() <= 0 || this.now.invoke().longValue() >= accountSessionInvoke.getExpiresAtMs() - this.refreshAheadMs) {
                        Function2<AccountSession, Continuation<? super OauthTokenResult>, Object> function2 = this.refresh;
                        c14031.L$0 = mutex;
                        c14031.L$1 = accountSessionInvoke;
                        c14031.label = 2;
                        Object objInvoke = function2.invoke(accountSessionInvoke, c14031);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        accountSession = accountSessionInvoke;
                        mutex2 = mutex;
                        obj = objInvoke;
                        oauthTokenResult = (OauthTokenResult) obj;
                        if (oauthTokenResult instanceof OauthTokenResult.Ok) {
                            OauthTokens tokens2 = ((OauthTokenResult.Ok) oauthTokenResult).getTokens();
                            String accessToken3 = tokens2.getAccessToken();
                            refreshToken = tokens2.getRefreshToken();
                            if (refreshToken == null) {
                                refreshToken = accountSession.getRefreshToken();
                            }
                            String str2 = refreshToken;
                            long jLongValue2 = this.now.invoke().longValue() + (tokens2.getExpiresInSec() * ((long) 1000));
                            scopes = tokens2.getScopes();
                            if (scopes.isEmpty()) {
                                scopes = accountSession.getScopes();
                            }
                            List<String> list2 = scopes;
                            apiBase = tokens2.getApiBase();
                            if (apiBase == null) {
                                apiBase = accountSession.getApiBase();
                            }
                            AccountSession accountSessionCopy$default2 = AccountSession.copy$default(accountSession, null, null, null, accessToken3, str2, jLongValue2, list2, apiBase, null, null, null, 1799, null);
                            this.save.invoke(accountSession, accountSessionCopy$default2);
                            accessToken = accountSessionCopy$default2.getAccessToken();
                            mutex = mutex2;
                        } else {
                            if (oauthTokenResult instanceof OauthTokenResult.Rejected) {
                                if (((OauthTokenResult.Rejected) oauthTokenResult).getTerminal()) {
                                    this.save.invoke(accountSession, accountSession.signedOut());
                                    throw new ModelError.SignInExpired(this.account);
                                }
                                throw new ModelError.Auth();
                            }
                            if (oauthTokenResult instanceof OauthTokenResult.Failed) {
                                throw ((OauthTokenResult.Failed) oauthTokenResult).getError();
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        accessToken = accountSessionInvoke.getAccessToken();
                    }
                    mutex.unlock(null);
                    return accessToken;
                }
            }
            throw new ModelError.SignInExpired(this.account);
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }
}
