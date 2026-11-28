package com.wangzan101.mika.cap.sandbox;

import com.wangzan101.mika.core.cap.sandbox.PhoneCommandHandler;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlinx/serialization/json/JsonObject;", "tool", "", "args"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox$bridgeFor$3$1", f = "AndroidSandbox.kt", i = {}, l = {478}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSandbox$bridgeFor$3$1 extends SuspendLambda implements Function3<String, JsonObject, Continuation<? super JsonObject>, Object> {
    final /* synthetic */ PhoneCommandHandler $handler;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSandbox$bridgeFor$3$1(PhoneCommandHandler phoneCommandHandler, Continuation<? super AndroidSandbox$bridgeFor$3$1> continuation) {
        super(3, continuation);
        this.$handler = phoneCommandHandler;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
        AndroidSandbox$bridgeFor$3$1 androidSandbox$bridgeFor$3$1 = new AndroidSandbox$bridgeFor$3$1(this.$handler, continuation);
        androidSandbox$bridgeFor$3$1.L$0 = str;
        androidSandbox$bridgeFor$3$1.L$1 = jsonObject;
        return androidSandbox$bridgeFor$3$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            JsonObject jsonObject = (JsonObject) this.L$1;
            this.L$0 = null;
            this.label = 1;
            obj = this.$handler.call(str, jsonObject, this);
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
