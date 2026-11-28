package com.wangzan101.mika.core.model.chatgpt;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.model.oauth.LoopbackCallback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.Closeable;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ChatGptSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0094\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012H\u0086@¢\u0006\u0002\u0010\u0013\u001a:\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u001c\u0010\u0016\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\tH\u0082@¢\u0006\u0002\u0010\u0019\u001a^\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012H\u0082@¢\u0006\u0002\u0010\u001f¨\u0006 "}, d2 = {"signInWithChatGpt", "Lcom/wangzan101/mika/core/model/chatgpt/ChatGptSession;", "auth", "Lcom/wangzan101/mika/core/model/chatgpt/ChatGptAuth;", "hostId", "", "clientId", "previous", "openBrowser", "Lkotlin/Function1;", "", "onRegistered", "page", "Lcom/wangzan101/mika/core/model/chatgpt/SignInException;", "timeoutMs", "", "finishTimeoutMs", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "(Lcom/wangzan101/mika/core/model/chatgpt/ChatGptAuth;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/chatgpt/ChatGptSession;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;JJLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishSignIn", "Lkotlin/Result;", "block", "Lkotlin/coroutines/Continuation;", "", "(JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeSignIn", "params", "", "attempt", "Lcom/wangzan101/mika/core/model/chatgpt/SignInAttempt;", "(Lcom/wangzan101/mika/core/model/chatgpt/ChatGptAuth;Ljava/util/Map;Lcom/wangzan101/mika/core/model/chatgpt/SignInAttempt;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatGptSessionKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.chatgpt.ChatGptSessionKt$completeSignIn$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatGptSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.chatgpt.ChatGptSessionKt", f = "ChatGptSession.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {150, TarConstants.LF_OFFSET}, m = "completeSignIn", n = {"auth", "attempt", MainScreenWatch.KEY_NOW, "issued", MainScreenWatch.KEY_NOW, "issued", "tokens", "idToken"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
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
            return ChatGptSessionKt.completeSignIn(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.chatgpt.ChatGptSessionKt$finishSignIn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.chatgpt.ChatGptSessionKt", f = "ChatGptSession.kt", i = {0}, l = {129}, m = "finishSignIn", n = {"timeoutMs"}, s = {"J$0"})
    static final class C13981 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        C13981(Continuation<? super C13981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objFinishSignIn = ChatGptSessionKt.finishSignIn(0L, null, this);
            return objFinishSignIn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFinishSignIn : Result.m9748boximpl(objFinishSignIn);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.chatgpt.ChatGptSessionKt$signInWithChatGpt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.chatgpt.ChatGptSessionKt", f = "ChatGptSession.kt", i = {0}, l = {118}, m = "signInWithChatGpt", n = {"outcome"}, s = {"L$0"})
    static final class C13991 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13991(Continuation<? super C13991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatGptSessionKt.signInWithChatGpt(null, null, null, null, null, null, null, 0L, 0L, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083 A[Catch: all -> 0x007b, TryCatch #3 {all -> 0x007b, blocks: (B:21:0x0068, B:23:0x006e, B:30:0x0083, B:33:0x008c), top: B:66:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object signInWithChatGpt(ChatGptAuth chatGptAuth, String str, String str2, ChatGptSession chatGptSession, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Function1<? super SignInException, String> function3, long j, long j2, Function0<Long> function0, Continuation<? super ChatGptSession> continuation) throws IOException {
        C13991 c13991;
        LoopbackCallback loopbackCallback;
        Throwable th;
        Closeable closeable;
        ChatGptSession chatGptSession2;
        String idToken;
        String str3;
        Ref.ObjectRef objectRef;
        String email;
        if (continuation instanceof C13991) {
            c13991 = (C13991) continuation;
            if ((c13991.label & Integer.MIN_VALUE) != 0) {
                c13991.label -= Integer.MIN_VALUE;
            } else {
                c13991 = new C13991(continuation);
            }
        } else {
            c13991 = new C13991(continuation);
        }
        C13991 c13992 = c13991;
        Object objAwait = c13992.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13992.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwait);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            LoopbackCallback loopbackCallbackOpen$default = LoopbackCallback.Companion.open$default(LoopbackCallback.INSTANCE, 0, 1, null);
            try {
                LoopbackCallback loopbackCallback2 = loopbackCallbackOpen$default;
                final SignInAttempt signInAttemptNewAttempt = chatGptAuth.newAttempt(loopbackCallback2.getRedirectUri());
                if (chatGptSession != null) {
                    try {
                        if (chatGptSession.getSignedIn() && Intrinsics.areEqual(chatGptSession.getClientId(), str2)) {
                            chatGptSession2 = chatGptSession;
                        } else {
                            chatGptSession2 = null;
                        }
                        if (chatGptSession2 != null) {
                            idToken = chatGptSession2.getIdToken();
                        } else {
                            idToken = null;
                        }
                        if (chatGptSession != null || (email = chatGptSession.getEmail()) == null || str2 == null) {
                            str3 = null;
                        } else {
                            str3 = email;
                        }
                        function1.invoke(chatGptAuth.authorizeUrl(signInAttemptNewAttempt, str2, str, idToken, str3));
                        Function1<? super Map<String, String>, Boolean> function4 = new Function1() { // from class: com.wangzan101.mika.core.model.chatgpt.ChatGptSessionKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(ChatGptSessionKt.signInWithChatGpt$lambda$3$lambda$2(signInAttemptNewAttempt, (Map) obj));
                            }
                        };
                        loopbackCallback = loopbackCallbackOpen$default;
                        try {
                            ChatGptSessionKt$signInWithChatGpt$3$3 chatGptSessionKt$signInWithChatGpt$3$3 = new ChatGptSessionKt$signInWithChatGpt$3$3(j2, objectRef2, function3, chatGptAuth, signInAttemptNewAttempt, str2, function2, function0, null);
                            c13992.L$0 = objectRef2;
                            c13992.L$1 = loopbackCallback;
                            c13992.label = 1;
                            objAwait = loopbackCallback2.await(j, function4, chatGptSessionKt$signInWithChatGpt$3$3, c13992);
                            if (objAwait == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objectRef = objectRef2;
                            closeable = loopbackCallback;
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            closeable = loopbackCallback;
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        closeable = loopbackCallbackOpen$default;
                    }
                } else {
                    chatGptSession2 = null;
                    if (chatGptSession2 != null) {
                        idToken = chatGptSession2.getIdToken();
                    } else {
                        idToken = null;
                    }
                    if (chatGptSession != null) {
                        str3 = null;
                    } else {
                        str3 = null;
                    }
                    function1.invoke(chatGptAuth.authorizeUrl(signInAttemptNewAttempt, str2, str, idToken, str3));
                    Function1<? super Map<String, String>, Boolean> function5 = new Function1() { // from class: com.wangzan101.mika.core.model.chatgpt.ChatGptSessionKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(ChatGptSessionKt.signInWithChatGpt$lambda$3$lambda$2(signInAttemptNewAttempt, (Map) obj));
                        }
                    };
                    loopbackCallback = loopbackCallbackOpen$default;
                    ChatGptSessionKt$signInWithChatGpt$3$3 chatGptSessionKt$signInWithChatGpt$3$4 = new ChatGptSessionKt$signInWithChatGpt$3$3(j2, objectRef2, function3, chatGptAuth, signInAttemptNewAttempt, str2, function2, function0, null);
                    c13992.L$0 = objectRef2;
                    c13992.L$1 = loopbackCallback;
                    c13992.label = 1;
                    objAwait = loopbackCallback2.await(j, function5, chatGptSessionKt$signInWithChatGpt$3$4, c13992);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef = objectRef2;
                    closeable = loopbackCallback;
                }
            } catch (Throwable th4) {
                th = th4;
                loopbackCallback = loopbackCallbackOpen$default;
            }
            try {
                throw th;
            } catch (Throwable th5) {
                CloseableKt.closeFinally(closeable, th);
                throw th5;
            }
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        closeable = (Closeable) c13992.L$1;
        objectRef = (Ref.ObjectRef) c13992.L$0;
        try {
            ResultKt.throwOnFailure(objAwait);
        } catch (Throwable th6) {
            th = th6;
        }
        if (((Map) objAwait) != null) {
            CloseableKt.closeFinally(closeable, null);
            T t = objectRef.element;
            Intrinsics.checkNotNull(t);
            Object value = ((Result) t).getValue();
            ResultKt.throwOnFailure(value);
            return value;
        }
        throw new SignInException(SignInFailure.TimedOut, null, null, null, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.chatgpt.ChatGptSessionKt$signInWithChatGpt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C14002 extends FunctionReferenceImpl implements Function0<Long> {
        public static final C14002 INSTANCE = new C14002();

        C14002() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean signInWithChatGpt$lambda$3$lambda$2(SignInAttempt signInAttempt, Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.get("state"), signInAttempt.getState());
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.chatgpt.ChatGptSessionKt$finishSignIn$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatGptSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/chatgpt/ChatGptSession;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.chatgpt.ChatGptSessionKt$finishSignIn$2", f = "ChatGptSession.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ChatGptSession>, Object> {
        final /* synthetic */ Function1<Continuation<? super ChatGptSession>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super Continuation<? super ChatGptSession>, ? extends Object> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ChatGptSession> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super ChatGptSession>, Object> function1 = this.$block;
                this.label = 1;
                obj = function1.invoke(this);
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
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object finishSignIn(long j, Function1<? super Continuation<? super ChatGptSession>, ? extends Object> function1, Continuation<? super Result<ChatGptSession>> continuation) {
        C13981 c13981;
        if (continuation instanceof C13981) {
            c13981 = (C13981) continuation;
            if ((c13981.label & Integer.MIN_VALUE) != 0) {
                c13981.label -= Integer.MIN_VALUE;
            } else {
                c13981 = new C13981(continuation);
            }
        } else {
            c13981 = new C13981(continuation);
        }
        Object objWithTimeout = c13981.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13981.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithTimeout);
                Result.Companion companion = Result.INSTANCE;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(function1, null);
                c13981.J$0 = j;
                c13981.label = 1;
                objWithTimeout = TimeoutKt.withTimeout(j, anonymousClass2, c13981);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j2 = c13981.J$0;
                ResultKt.throwOnFailure(objWithTimeout);
            }
            return Result.m9749constructorimpl(objWithTimeout);
        } catch (SignInException e) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m9749constructorimpl(ResultKt.createFailure(e));
        } catch (TimeoutCancellationException e2) {
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m9749constructorimpl(ResultKt.createFailure(new SignInException(SignInFailure.Network, "no answer in " + (j / ((long) 1000)) + "s", e2, null, 8, null)));
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
            Result.Companion companion4 = Result.INSTANCE;
            SignInFailure signInFailure = SignInFailure.Network;
            String message = e4.getMessage();
            if (message == null) {
                message = "";
            }
            return Result.m9749constructorimpl(ResultKt.createFailure(new SignInException(signInFailure, message, e4, null, 8, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:39:0x0110  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public static final Object completeSignIn(ChatGptAuth chatGptAuth, Map<String, String> map, SignInAttempt signInAttempt, String str, Function1<? super String, Unit> function1, Function0<Long> function0, Continuation<? super ChatGptSession> continuation) throws SignInException {
        AnonymousClass1 anonymousClass1;
        Function0<Long> function2;
        String str2;
        TokenSet tokenSet;
        String str3;
        String str4;
        Function0<Long> function3;
        IdClaims idClaims;
        String refreshToken;
        String str5;
        ChatGptAuth chatGptAuth2 = chatGptAuth;
        SignInAttempt signInAttempt2 = signInAttempt;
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
        if (i != 0) {
            if (i == 1) {
                String str6 = (String) anonymousClass1.L$3;
                Function0<Long> function4 = (Function0) anonymousClass1.L$2;
                SignInAttempt signInAttempt3 = (SignInAttempt) anonymousClass1.L$1;
                ChatGptAuth chatGptAuth3 = (ChatGptAuth) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                function2 = function4;
                signInAttempt2 = signInAttempt3;
                str2 = str6;
                chatGptAuth2 = chatGptAuth3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str7 = (String) anonymousClass1.L$3;
                tokenSet = (TokenSet) anonymousClass1.L$2;
                String str8 = (String) anonymousClass1.L$1;
                function3 = (Function0) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                str4 = str7;
                str3 = str8;
            }
            idClaims = (IdClaims) obj;
            if (tokenSet.getScopes().contains(ChatGptAuth.PLAN_SCOPE)) {
                throw new SignInException(SignInFailure.NoPlanScope, "scope", null, "no_plan_scope", 4, null);
            }
            String sub = idClaims.getSub();
            String email = idClaims.getEmail();
            String accessToken = tokenSet.getAccessToken();
            refreshToken = tokenSet.getRefreshToken();
            if (refreshToken == null) {
                str5 = "";
            } else {
                str5 = refreshToken;
            }
            return new ChatGptSession(str3, sub, email, accessToken, str5, str4, function3.invoke().longValue() + (tokenSet.getExpiresInSec() * ((long) 1000)), tokenSet.getScopes());
        }
        ResultKt.throwOnFailure(obj);
        Pair<String, String> callback = chatGptAuth.readCallback(map, signInAttempt, str);
        String strComponent1 = callback.component1();
        String strComponent2 = callback.component2();
        if (!Intrinsics.areEqual(strComponent2, str)) {
            function1.invoke(strComponent2);
        }
        anonymousClass1.L$0 = chatGptAuth2;
        anonymousClass1.L$1 = signInAttempt2;
        function2 = function0;
        anonymousClass1.L$2 = function2;
        anonymousClass1.L$3 = strComponent2;
        anonymousClass1.label = 1;
        Object objExchange = chatGptAuth2.exchange(strComponent2, strComponent1, signInAttempt2, anonymousClass1);
        if (objExchange == coroutine_suspended) {
            return coroutine_suspended;
        }
        str2 = strComponent2;
        obj = objExchange;
        TokenResult tokenResult = (TokenResult) obj;
        if (!(tokenResult instanceof TokenResult.Ok)) {
            if (tokenResult instanceof TokenResult.Rejected) {
                throw ChatGptAuth.INSTANCE.rejected((TokenResult.Rejected) tokenResult);
            }
            if (!(tokenResult instanceof TokenResult.Failed)) {
                throw new NoWhenBranchMatchedException();
            }
            SignInFailure signInFailure = SignInFailure.Network;
            TokenResult.Failed failed = (TokenResult.Failed) tokenResult;
            String message = failed.getError().getMessage();
            if (message == null) {
                message = "";
            }
            throw new SignInException(signInFailure, message, failed.getError(), null, 8, null);
        }
        TokenSet tokens = ((TokenResult.Ok) tokenResult).getTokens();
        String idToken = tokens.getIdToken();
        if (idToken == null) {
            throw new SignInException(SignInFailure.IdToken, "no id_token", null, null, 12, null);
        }
        String nonce = signInAttempt2.getNonce();
        anonymousClass1.L$0 = function2;
        anonymousClass1.L$1 = str2;
        anonymousClass1.L$2 = tokens;
        anonymousClass1.L$3 = idToken;
        anonymousClass1.label = 2;
        Object objVerifyIdToken = chatGptAuth2.verifyIdToken(idToken, str2, nonce, anonymousClass1);
        if (objVerifyIdToken == coroutine_suspended) {
            return coroutine_suspended;
        }
        tokenSet = tokens;
        str3 = str2;
        str4 = idToken;
        function3 = function2;
        obj = objVerifyIdToken;
        idClaims = (IdClaims) obj;
        if (tokenSet.getScopes().contains(ChatGptAuth.PLAN_SCOPE)) {
            throw new SignInException(SignInFailure.NoPlanScope, "scope", null, "no_plan_scope", 4, null);
        }
        String sub2 = idClaims.getSub();
        String email2 = idClaims.getEmail();
        String accessToken2 = tokenSet.getAccessToken();
        refreshToken = tokenSet.getRefreshToken();
        if (refreshToken == null) {
            str5 = "";
        } else {
            str5 = refreshToken;
        }
        return new ChatGptSession(str3, sub2, email2, accessToken2, str5, str4, function3.invoke().longValue() + (tokenSet.getExpiresInSec() * ((long) 1000)), tokenSet.getScopes());
    }
}
