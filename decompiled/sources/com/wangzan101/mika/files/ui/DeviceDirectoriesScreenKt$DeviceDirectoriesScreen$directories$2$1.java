package com.wangzan101.mika.files.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.settings.DeviceDirectory;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: DeviceDirectoriesScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/wangzan101/mika/settings/DeviceDirectory;", "error", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$directories$2$1", f = "DeviceDirectoriesScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$directories$2$1 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends DeviceDirectory>>, Throwable, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $writeError$delegate;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$directories$2$1(MutableState<Boolean> mutableState, Continuation<? super DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$directories$2$1> continuation) {
        super(3, continuation);
        this.$writeError$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends DeviceDirectory>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super List<DeviceDirectory>>) flowCollector, th, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super List<DeviceDirectory>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$directories$2$1 deviceDirectoriesScreenKt$DeviceDirectoriesScreen$directories$2$1 = new DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$directories$2$1(this.$writeError$delegate, continuation);
        deviceDirectoriesScreenKt$DeviceDirectoriesScreen$directories$2$1.L$0 = th;
        return deviceDirectoriesScreenKt$DeviceDirectoriesScreen$directories$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Throwable th = (Throwable) this.L$0;
        if (th instanceof IllegalStateException) {
            DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$lambda$3(this.$writeError$delegate, true);
            return Unit.INSTANCE;
        }
        throw th;
    }
}
