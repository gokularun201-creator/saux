package com.wangzan101.mika.cap.sandbox;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SandboxBridge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlinx/serialization/json/JsonObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.SandboxBridge$Session$phone$2", f = "SandboxBridge.kt", i = {0, 1}, l = {151, 118}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
final class SandboxBridge$Session$phone$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JsonObject>, Object> {
    final /* synthetic */ JsonObject $args;
    final /* synthetic */ Function3<String, JsonObject, Continuation<? super JsonObject>, Object> $handler;
    final /* synthetic */ String $tool;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SandboxBridge.Session this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SandboxBridge$Session$phone$2(SandboxBridge.Session session, Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function3, String str, JsonObject jsonObject, Continuation<? super SandboxBridge$Session$phone$2> continuation) {
        super(2, continuation);
        this.this$0 = session;
        this.$handler = function3;
        this.$tool = str;
        this.$args = jsonObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SandboxBridge$Session$phone$2(this.this$0, this.$handler, this.$tool, this.$args, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JsonObject> continuation) {
        return ((SandboxBridge$Session$phone$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        Function3<String, JsonObject, Continuation<? super JsonObject>, Object> function3;
        String str;
        JsonObject jsonObject;
        Throwable th;
        Mutex mutex2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.this$0.phoneLock;
                function3 = this.$handler;
                String str2 = this.$tool;
                JsonObject jsonObject2 = this.$args;
                this.L$0 = mutex;
                this.L$1 = function3;
                this.L$2 = str2;
                this.L$3 = jsonObject2;
                this.label = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = str2;
                jsonObject = jsonObject2;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        JsonObject jsonObject3 = (JsonObject) obj;
                        mutex2.unlock(null);
                        return jsonObject3;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                jsonObject = (JsonObject) this.L$3;
                str = (String) this.L$2;
                function3 = (Function3) this.L$1;
                Mutex mutex3 = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
            }
            this.L$0 = mutex;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.label = 2;
            Object objInvoke = function3.invoke(str, jsonObject, this);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            Mutex mutex4 = mutex;
            obj = objInvoke;
            mutex2 = mutex4;
            JsonObject jsonObject4 = (JsonObject) obj;
            mutex2.unlock(null);
            return jsonObject4;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.unlock(null);
            throw th;
        }
    }
}
