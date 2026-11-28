package com.wangzan101.mika.files.ui;

import com.wangzan101.mika.chat.ui.DrawerStylesKt;
import com.wangzan101.mika.task.DeviceImportRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: DeviceFileBrowser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/wangzan101/mika/task/DeviceImportRecord;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceFileBrowser$records$2$1", f = "DeviceFileBrowser.kt", i = {}, l = {DrawerStylesKt.MENU_OUT_MS}, m = "invokeSuspend", n = {}, s = {})
final class DeviceFileBrowserKt$DeviceFileBrowser$records$2$1 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends DeviceImportRecord>>, Throwable, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    DeviceFileBrowserKt$DeviceFileBrowser$records$2$1(Continuation<? super DeviceFileBrowserKt$DeviceFileBrowser$records$2$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends DeviceImportRecord>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super List<DeviceImportRecord>>) flowCollector, th, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super List<DeviceImportRecord>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        DeviceFileBrowserKt$DeviceFileBrowser$records$2$1 deviceFileBrowserKt$DeviceFileBrowser$records$2$1 = new DeviceFileBrowserKt$DeviceFileBrowser$records$2$1(continuation);
        deviceFileBrowserKt$DeviceFileBrowser$records$2$1.L$0 = flowCollector;
        return deviceFileBrowserKt$DeviceFileBrowser$records$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (((FlowCollector) this.L$0).emit(CollectionsKt.emptyList(), this) == coroutine_suspended) {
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
