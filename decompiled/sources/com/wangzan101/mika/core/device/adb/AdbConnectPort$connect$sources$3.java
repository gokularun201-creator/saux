package com.wangzan101.mika.core.device.adb;

import com.wangzan101.mika.voicecall.VoiceCallTone;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AdbConnectPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/device/adb/AdbEndpoint;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.device.adb.AdbConnectPort$connect$sources$3", f = "AdbConnectPort.kt", i = {}, l = {VoiceCallTone.TONE_MS}, m = "invokeSuspend", n = {}, s = {})
final class AdbConnectPort$connect$sources$3 extends SuspendLambda implements Function1<Continuation<? super List<? extends AdbEndpoint>>, Object> {
    int label;
    final /* synthetic */ AdbConnectPort this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdbConnectPort$connect$sources$3(AdbConnectPort adbConnectPort, Continuation<? super AdbConnectPort$connect$sources$3> continuation) {
        super(1, continuation);
        this.this$0 = adbConnectPort;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AdbConnectPort$connect$sources$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends AdbEndpoint>> continuation) {
        return invoke2((Continuation<? super List<AdbEndpoint>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<AdbEndpoint>> continuation) {
        return ((AdbConnectPort$connect$sources$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.finder.findPorts(AdbServiceTypes.CONNECT, this.this$0.mdnsTimeoutMs, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Iterable iterable = (Iterable) obj;
        AdbConnectPort adbConnectPort = this.this$0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(new AdbEndpoint(adbConnectPort.localHost, ((Number) it.next()).intValue()));
        }
        return arrayList;
    }
}
