package com.wangzan101.mika.core.model.chatgpt;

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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: ChatGptSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/model/chatgpt/ChatGptTokens;", "Lcom/wangzan101/mika/core/model/BearerToken;", "auth", "Lcom/wangzan101/mika/core/model/chatgpt/ChatGptAuth;", "load", "Lkotlin/Function0;", "Lcom/wangzan101/mika/core/model/chatgpt/ChatGptSession;", "save", "Lkotlin/Function1;", "", MainScreenWatch.KEY_NOW, "", "refreshAheadMs", "<init>", "(Lcom/wangzan101/mika/core/model/chatgpt/ChatGptAuth;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;J)V", "lock", "Lkotlinx/coroutines/sync/Mutex;", "refreshable", "", "getRefreshable", "()Z", "get", "", "fresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatGptTokens implements BearerToken {
    private final ChatGptAuth auth;
    private final Function0<ChatGptSession> load;
    private final Mutex lock;
    private final Function0<Long> now;
    private final long refreshAheadMs;
    private final Function1<ChatGptSession, Unit> save;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.chatgpt.ChatGptTokens$get$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.chatgpt.ChatGptTokens", f = "ChatGptSession.kt", i = {0, 0, 1, 1}, l = {170, 68}, m = "get", n = {"$this$withLock_u24default$iv", "fresh", "$this$withLock_u24default$iv", "s"}, s = {"L$0", "Z$0", "L$0", "L$1"})
    static final class C14011 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C14011(Continuation<? super C14011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatGptTokens.this.get(false, this);
        }
    }

    @Override // com.wangzan101.mika.core.model.BearerToken
    public boolean getRefreshable() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChatGptTokens(ChatGptAuth auth, Function0<ChatGptSession> load, Function1<? super ChatGptSession, Unit> save, Function0<Long> now, long j) {
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(load, "load");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(now, "now");
        this.auth = auth;
        this.load = load;
        this.save = save;
        this.now = now;
        this.refreshAheadMs = j;
        this.lock = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.chatgpt.ChatGptTokens$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatGptSession.kt */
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

    public /* synthetic */ ChatGptTokens(ChatGptAuth chatGptAuth, Function0 function0, Function1 function1, AnonymousClass1 anonymousClass1, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatGptAuth, function0, function1, (i & 8) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i & 16) != 0 ? 300000L : j);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d8 A[Catch: all -> 0x0182, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:45:0x00d2, B:47:0x00d8, B:51:0x00ed, B:55:0x00f8, B:57:0x011a, B:58:0x011e, B:67:0x0147, B:68:0x014d, B:69:0x014e, B:71:0x0152, B:73:0x015a, B:74:0x016a, B:75:0x016b, B:76:0x0170, B:77:0x0171, B:79:0x0175, B:80:0x017b, B:81:0x017c, B:82:0x0181), top: B:96:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e8 A[Catch: all -> 0x003c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x003c, blocks: (B:13:0x0036, B:49:0x00e8, B:53:0x00f3), top: B:99:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3 A[Catch: all -> 0x003c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x003c, blocks: (B:13:0x0036, B:49:0x00e8, B:53:0x00f3), top: B:99:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x011a A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:45:0x00d2, B:47:0x00d8, B:51:0x00ed, B:55:0x00f8, B:57:0x011a, B:58:0x011e, B:67:0x0147, B:68:0x014d, B:69:0x014e, B:71:0x0152, B:73:0x015a, B:74:0x016a, B:75:0x016b, B:76:0x0170, B:77:0x0171, B:79:0x0175, B:80:0x017b, B:81:0x017c, B:82:0x0181), top: B:96:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0146  */
    /* JADX WARN: Code duplicated, block: B:69:0x014e A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:45:0x00d2, B:47:0x00d8, B:51:0x00ed, B:55:0x00f8, B:57:0x011a, B:58:0x011e, B:67:0x0147, B:68:0x014d, B:69:0x014e, B:71:0x0152, B:73:0x015a, B:74:0x016a, B:75:0x016b, B:76:0x0170, B:77:0x0171, B:79:0x0175, B:80:0x017b, B:81:0x017c, B:82:0x0181), top: B:96:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0152 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:45:0x00d2, B:47:0x00d8, B:51:0x00ed, B:55:0x00f8, B:57:0x011a, B:58:0x011e, B:67:0x0147, B:68:0x014d, B:69:0x014e, B:71:0x0152, B:73:0x015a, B:74:0x016a, B:75:0x016b, B:76:0x0170, B:77:0x0171, B:79:0x0175, B:80:0x017b, B:81:0x017c, B:82:0x0181), top: B:96:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x015a A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:45:0x00d2, B:47:0x00d8, B:51:0x00ed, B:55:0x00f8, B:57:0x011a, B:58:0x011e, B:67:0x0147, B:68:0x014d, B:69:0x014e, B:71:0x0152, B:73:0x015a, B:74:0x016a, B:75:0x016b, B:76:0x0170, B:77:0x0171, B:79:0x0175, B:80:0x017b, B:81:0x017c, B:82:0x0181), top: B:96:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x016b A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:45:0x00d2, B:47:0x00d8, B:51:0x00ed, B:55:0x00f8, B:57:0x011a, B:58:0x011e, B:67:0x0147, B:68:0x014d, B:69:0x014e, B:71:0x0152, B:73:0x015a, B:74:0x016a, B:75:0x016b, B:76:0x0170, B:77:0x0171, B:79:0x0175, B:80:0x017b, B:81:0x017c, B:82:0x0181), top: B:96:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0171 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:45:0x00d2, B:47:0x00d8, B:51:0x00ed, B:55:0x00f8, B:57:0x011a, B:58:0x011e, B:67:0x0147, B:68:0x014d, B:69:0x014e, B:71:0x0152, B:73:0x015a, B:74:0x016a, B:75:0x016b, B:76:0x0170, B:77:0x0171, B:79:0x0175, B:80:0x017b, B:81:0x017c, B:82:0x0181), top: B:96:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0175 A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:45:0x00d2, B:47:0x00d8, B:51:0x00ed, B:55:0x00f8, B:57:0x011a, B:58:0x011e, B:67:0x0147, B:68:0x014d, B:69:0x014e, B:71:0x0152, B:73:0x015a, B:74:0x016a, B:75:0x016b, B:76:0x0170, B:77:0x0171, B:79:0x0175, B:80:0x017b, B:81:0x017c, B:82:0x0181), top: B:96:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x017c A[Catch: all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:45:0x00d2, B:47:0x00d8, B:51:0x00ed, B:55:0x00f8, B:57:0x011a, B:58:0x011e, B:67:0x0147, B:68:0x014d, B:69:0x014e, B:71:0x0152, B:73:0x015a, B:74:0x016a, B:75:0x016b, B:76:0x0170, B:77:0x0171, B:79:0x0175, B:80:0x017b, B:81:0x017c, B:82:0x0181), top: B:96:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.wangzan101.mika.core.model.BearerToken
    public Object get(boolean z, Continuation<? super String> continuation) {
        C14011 c14011;
        Mutex mutex;
        boolean z2;
        Mutex mutex2;
        ChatGptSession chatGptSessionInvoke;
        String accessToken;
        Object obj;
        Object obj2;
        TokenResult tokenResult;
        String refreshToken;
        String idToken;
        List<String> scopes;
        ChatGptSession chatGptSessionCopy$default;
        if (continuation instanceof C14011) {
            c14011 = (C14011) continuation;
            if ((c14011.label & Integer.MIN_VALUE) != 0) {
                c14011.label -= Integer.MIN_VALUE;
            } else {
                c14011 = new C14011(continuation);
            }
        } else {
            c14011 = new C14011(continuation);
        }
        Object obj3 = c14011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14011.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj3);
                mutex = this.lock;
                c14011.L$0 = mutex;
                z2 = z;
                c14011.Z$0 = z2;
                c14011.label = 1;
                if (mutex.lock(null, c14011) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ChatGptSession chatGptSession = (ChatGptSession) c14011.L$1;
                    mutex2 = (Mutex) c14011.L$0;
                    try {
                        ResultKt.throwOnFailure(obj3);
                        chatGptSessionInvoke = chatGptSession;
                        try {
                            tokenResult = (TokenResult) obj3;
                            if (tokenResult instanceof TokenResult.Ok) {
                                TokenSet tokens = ((TokenResult.Ok) tokenResult).getTokens();
                                String accessToken2 = tokens.getAccessToken();
                                refreshToken = tokens.getRefreshToken();
                                if (refreshToken == null) {
                                    refreshToken = chatGptSessionInvoke.getRefreshToken();
                                }
                                String str = refreshToken;
                                idToken = tokens.getIdToken();
                                if (idToken == null) {
                                    idToken = chatGptSessionInvoke.getIdToken();
                                }
                                String str2 = idToken;
                                long jLongValue = this.now.invoke().longValue() + (tokens.getExpiresInSec() * ((long) 1000));
                                scopes = tokens.getScopes();
                                if (scopes.isEmpty()) {
                                    scopes = chatGptSessionInvoke.getScopes();
                                }
                                chatGptSessionCopy$default = ChatGptSession.copy$default(chatGptSessionInvoke, null, null, null, accessToken2, str, str2, jLongValue, scopes, 7, null);
                                this.save.invoke(chatGptSessionCopy$default);
                                if (chatGptSessionCopy$default.getPlanUsage()) {
                                    throw new ModelError.ChatGptNotEligible(null, 1, null);
                                }
                                try {
                                    accessToken = chatGptSessionCopy$default.getAccessToken();
                                    mutex = mutex2;
                                    obj = null;
                                    mutex.unlock(obj);
                                    return accessToken;
                                } catch (Throwable th) {
                                    th = th;
                                    obj2 = null;
                                    mutex2.unlock(obj2);
                                    throw th;
                                }
                            }
                            if (tokenResult instanceof TokenResult.Rejected) {
                                if (((TokenResult.Rejected) tokenResult).getTerminal()) {
                                    this.save.invoke(chatGptSessionInvoke.signedOut());
                                    throw new ModelError.SignInExpired(null, 1, null);
                                }
                                throw new ModelError.Auth();
                            }
                            if (tokenResult instanceof TokenResult.Failed) {
                                throw ((TokenResult.Failed) tokenResult).getError();
                            }
                            throw new NoWhenBranchMatchedException();
                        } catch (Throwable th2) {
                            th = th2;
                            obj2 = null;
                            mutex2.unlock(obj2);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj2 = null;
                        mutex2.unlock(obj2);
                        throw th;
                    }
                }
                z2 = c14011.Z$0;
                Mutex mutex3 = (Mutex) c14011.L$0;
                ResultKt.throwOnFailure(obj3);
                mutex = mutex3;
            }
            chatGptSessionInvoke = this.load.invoke();
            if (chatGptSessionInvoke != null) {
                if (!chatGptSessionInvoke.getSignedIn()) {
                    chatGptSessionInvoke = null;
                }
                if (chatGptSessionInvoke != null) {
                    if (!z2) {
                        try {
                            if (chatGptSessionInvoke.getAccessToken().length() > 0 && this.now.invoke().longValue() < chatGptSessionInvoke.getExpiresAtMs() - this.refreshAheadMs) {
                                accessToken = chatGptSessionInvoke.getAccessToken();
                                obj = null;
                            }
                            mutex.unlock(obj);
                            return accessToken;
                        } catch (Throwable th4) {
                            th = th4;
                            mutex2 = mutex;
                            obj2 = null;
                            mutex2.unlock(obj2);
                            throw th;
                        }
                    }
                    if (chatGptSessionInvoke.getRefreshToken().length() == 0) {
                        this.save.invoke(chatGptSessionInvoke.signedOut());
                        throw new ModelError.SignInExpired(null, 1, null);
                    }
                    ChatGptAuth chatGptAuth = this.auth;
                    String clientId = chatGptSessionInvoke.getClientId();
                    String refreshToken2 = chatGptSessionInvoke.getRefreshToken();
                    c14011.L$0 = mutex;
                    c14011.L$1 = chatGptSessionInvoke;
                    c14011.label = 2;
                    Object objRefresh = chatGptAuth.refresh(clientId, refreshToken2, c14011);
                    if (objRefresh == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex2 = mutex;
                    obj3 = objRefresh;
                    tokenResult = (TokenResult) obj3;
                    if (tokenResult instanceof TokenResult.Ok) {
                        TokenSet tokens2 = ((TokenResult.Ok) tokenResult).getTokens();
                        String accessToken3 = tokens2.getAccessToken();
                        refreshToken = tokens2.getRefreshToken();
                        if (refreshToken == null) {
                            refreshToken = chatGptSessionInvoke.getRefreshToken();
                        }
                        String str3 = refreshToken;
                        idToken = tokens2.getIdToken();
                        if (idToken == null) {
                            idToken = chatGptSessionInvoke.getIdToken();
                        }
                        String str4 = idToken;
                        long jLongValue2 = this.now.invoke().longValue() + (tokens2.getExpiresInSec() * ((long) 1000));
                        scopes = tokens2.getScopes();
                        if (scopes.isEmpty()) {
                            scopes = chatGptSessionInvoke.getScopes();
                        }
                        chatGptSessionCopy$default = ChatGptSession.copy$default(chatGptSessionInvoke, null, null, null, accessToken3, str3, str4, jLongValue2, scopes, 7, null);
                        this.save.invoke(chatGptSessionCopy$default);
                        if (chatGptSessionCopy$default.getPlanUsage()) {
                            throw new ModelError.ChatGptNotEligible(null, 1, null);
                        }
                        accessToken = chatGptSessionCopy$default.getAccessToken();
                        mutex = mutex2;
                        obj = null;
                        mutex.unlock(obj);
                        return accessToken;
                    }
                    if (tokenResult instanceof TokenResult.Rejected) {
                        if (((TokenResult.Rejected) tokenResult).getTerminal()) {
                            this.save.invoke(chatGptSessionInvoke.signedOut());
                            throw new ModelError.SignInExpired(null, 1, null);
                        }
                        throw new ModelError.Auth();
                    }
                    if (tokenResult instanceof TokenResult.Failed) {
                        throw ((TokenResult.Failed) tokenResult).getError();
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
            throw new ModelError.SignInExpired(null, 1, null);
        } catch (Throwable th5) {
            th = th5;
            mutex2 = mutex;
            obj2 = null;
            mutex2.unlock(obj2);
            throw th;
        }
    }
}
