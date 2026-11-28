package com.wangzan101.mika.core.device.adb;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AdbConnectPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/device/adb/AdbEndpoint;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.device.adb.AdbConnectPort$connect$sources$2", f = "AdbConnectPort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AdbConnectPort$connect$sources$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends AdbEndpoint>>, Object> {
    int label;
    final /* synthetic */ AdbConnectPort this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdbConnectPort$connect$sources$2(AdbConnectPort adbConnectPort, Continuation<? super AdbConnectPort$connect$sources$2> continuation) {
        super(1, continuation);
        this.this$0 = adbConnectPort;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AdbConnectPort$connect$sources$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends AdbEndpoint>> continuation) {
        return invoke2((Continuation<? super List<AdbEndpoint>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<AdbEndpoint>> continuation) {
        return ((AdbConnectPort$connect$sources$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AdbConnectPort adbConnectPort = this.this$0;
        return AdbConnectPort.connect$local(adbConnectPort, adbConnectPort.property.invoke());
    }
}
