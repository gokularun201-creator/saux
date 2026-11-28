package com.wangzan101.mika.cap.sandbox;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SandboxBridge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/sandbox/BridgeReply;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.SandboxBridge$Session$serve$reply$1", f = "SandboxBridge.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
final class SandboxBridge$Session$serve$reply$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BridgeReply>, Object> {
    final /* synthetic */ BridgeProtocol.Line $line;
    int label;
    final /* synthetic */ SandboxBridge.Session this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SandboxBridge$Session$serve$reply$1(BridgeProtocol.Line line, SandboxBridge.Session session, Continuation<? super SandboxBridge$Session$serve$reply$1> continuation) {
        super(2, continuation);
        this.$line = line;
        this.this$0 = session;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SandboxBridge$Session$serve$reply$1(this.$line, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BridgeReply> continuation) {
        return ((SandboxBridge$Session$serve$reply$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.SandboxBridge$Session$serve$reply$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxBridge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        AnonymousClass1(Object obj) {
            super(1, obj, SandboxBridge.Session.class, NotificationCompat.CATEGORY_PROGRESS, "progress(Ljava/lang/String;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(((SandboxBridge.Session) this.receiver).progress(p0));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.SandboxBridge$Session$serve$reply$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxBridge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function3<String, String, Continuation<? super String>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(3, obj, SandboxBridge.Session.class, "share", "share(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(String str, String str2, Continuation<? super String> continuation) {
            return ((SandboxBridge.Session) this.receiver).share(str, str2, continuation);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.SandboxBridge$Session$serve$reply$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxBridge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function3<String, JsonObject, Continuation<? super JsonObject>, Object>, SuspendFunction {
        AnonymousClass3(Object obj) {
            super(3, obj, SandboxBridge.Session.class, "phone", "phone(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
            return ((SandboxBridge.Session) this.receiver).phone(str, jsonObject, continuation);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BridgeProtocol.INSTANCE.handle(((BridgeProtocol.Line.Text) this.$line).getText(), this.this$0.getToken(), new AnonymousClass1(this.this$0), new AnonymousClass2(this.this$0), this.this$0.info, new AnonymousClass3(this.this$0), new Function1() { // from class: com.wangzan101.mika.cap.sandbox.SandboxBridge$Session$serve$reply$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SandboxBridge$Session$serve$reply$1.invokeSuspend$lambda$0((Throwable) obj2);
                }
            }, this);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Throwable th) {
        Log.w("SandboxBridge", "bridge request failed", th);
        return Unit.INSTANCE;
    }
}
