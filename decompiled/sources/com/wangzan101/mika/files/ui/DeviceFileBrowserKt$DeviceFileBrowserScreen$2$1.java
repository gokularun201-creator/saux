package com.wangzan101.mika.files.ui;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.workspace.DeviceFileEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DeviceFileBrowser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1", f = "DeviceFileBrowser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $activeQuery$delegate;
    final /* synthetic */ MutableState<Boolean> $append$delegate;
    final /* synthetic */ int $backSignal;
    final /* synthetic */ MutableState<List<DeviceBreadcrumb>> $crumbs$delegate;
    final /* synthetic */ MutableState<String> $cursor$delegate;
    final /* synthetic */ MutableState<List<DeviceFileEntry>> $entries$delegate;
    final /* synthetic */ MutableState<Boolean> $loading$delegate;
    final /* synthetic */ Function0<Unit> $onClose;
    final /* synthetic */ MutableState<String> $query$delegate;
    final /* synthetic */ MutableIntState $request$delegate;
    final /* synthetic */ MutableState<Boolean> $showHistory$delegate;
    final /* synthetic */ MutableState<Boolean> $truncated$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(int i, Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<List<DeviceFileEntry>> mutableState5, MutableState<String> mutableState6, MutableState<Boolean> mutableState7, MutableState<Boolean> mutableState8, MutableIntState mutableIntState, MutableState<List<DeviceBreadcrumb>> mutableState9, Continuation<? super DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1> continuation) {
        super(2, continuation);
        this.$backSignal = i;
        this.$onClose = function0;
        this.$showHistory$delegate = mutableState;
        this.$activeQuery$delegate = mutableState2;
        this.$query$delegate = mutableState3;
        this.$loading$delegate = mutableState4;
        this.$entries$delegate = mutableState5;
        this.$cursor$delegate = mutableState6;
        this.$append$delegate = mutableState7;
        this.$truncated$delegate = mutableState8;
        this.$request$delegate = mutableIntState;
        this.$crumbs$delegate = mutableState9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1(this.$backSignal, this.$onClose, this.$showHistory$delegate, this.$activeQuery$delegate, this.$query$delegate, this.$loading$delegate, this.$entries$delegate, this.$cursor$delegate, this.$append$delegate, this.$truncated$delegate, this.$request$delegate, this.$crumbs$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DeviceFileBrowserKt$DeviceFileBrowserScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$backSignal > 0) {
            DeviceFileBrowserKt.DeviceFileBrowserScreen$handleBack(this.$onClose, this.$showHistory$delegate, this.$activeQuery$delegate, this.$query$delegate, this.$loading$delegate, this.$entries$delegate, this.$cursor$delegate, this.$append$delegate, this.$truncated$delegate, this.$request$delegate, this.$crumbs$delegate);
        }
        return Unit.INSTANCE;
    }
}
