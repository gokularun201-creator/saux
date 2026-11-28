package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.cap.phone.PhoneServices;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PhoneSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.PhoneSetupScreenKt$PhoneSetupScreen$22$1$1", f = "PhoneSetupScreen.kt", i = {}, l = {232}, m = "invokeSuspend", n = {}, s = {})
final class PhoneSetupScreenKt$PhoneSetupScreen$22$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PhoneServices $phone;
    final /* synthetic */ int $port;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhoneSetupScreenKt$PhoneSetupScreen$22$1$1(PhoneServices phoneServices, int i, Continuation<? super PhoneSetupScreenKt$PhoneSetupScreen$22$1$1> continuation) {
        super(2, continuation);
        this.$phone = phoneServices;
        this.$port = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhoneSetupScreenKt$PhoneSetupScreen$22$1$1(this.$phone, this.$port, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PhoneSetupScreenKt$PhoneSetupScreen$22$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$phone.getSharedShell().reconnect();
            this.label = 1;
            if (this.$phone.getShellManager().connectWithPort(this.$port, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
