package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.cap.phone.PhoneServices;
import com.wangzan101.mika.core.device.shell.PermissionResult;
import com.wangzan101.mika.core.device.shell.RecoveryCapability;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: RecoverySection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.RecoverySectionKt$RecoverySwitches$1$1$1", f = "RecoverySection.kt", i = {}, l = {TarConstants.LF_OFFSET}, m = "invokeSuspend", n = {}, s = {})
final class RecoverySectionKt$RecoverySwitches$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<RecoveryCapability> $busy$delegate;
    final /* synthetic */ RecoveryCapability $cap;
    final /* synthetic */ MutableState<Pair<RecoveryCapability, String>> $message$delegate;
    final /* synthetic */ boolean $on;
    final /* synthetic */ PhoneServices $phone;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecoverySectionKt$RecoverySwitches$1$1$1(PhoneServices phoneServices, RecoveryCapability recoveryCapability, boolean z, MutableState<Pair<RecoveryCapability, String>> mutableState, MutableState<RecoveryCapability> mutableState2, Continuation<? super RecoverySectionKt$RecoverySwitches$1$1$1> continuation) {
        super(2, continuation);
        this.$phone = phoneServices;
        this.$cap = recoveryCapability;
        this.$on = z;
        this.$message$delegate = mutableState;
        this.$busy$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecoverySectionKt$RecoverySwitches$1$1$1(this.$phone, this.$cap, this.$on, this.$message$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecoverySectionKt$RecoverySwitches$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$phone.getRecovery().getPermissions().set(this.$cap, this.$on, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MutableState<Pair<RecoveryCapability, String>> mutableState = this.$message$delegate;
        String strResult = RecoveryCopy.INSTANCE.result((PermissionResult) obj);
        mutableState.setValue(strResult != null ? TuplesKt.to(this.$cap, strResult) : null);
        this.$busy$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
