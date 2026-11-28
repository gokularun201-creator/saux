package com.wangzan101.mika.files.ui;

import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: DeviceFileBrowser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1", f = "DeviceFileBrowser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1 extends SuspendLambda implements Function2<Set<? extends String>, Continuation<? super Map<String, ? extends String>>, Object> {
    int label;

    DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1(Continuation<? super DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Set<? extends String> set, Continuation<? super Map<String, ? extends String>> continuation) {
        return invoke2((Set<String>) set, (Continuation<? super Map<String, String>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Set<String> set, Continuation<? super Map<String, String>> continuation) {
        return ((DeviceFileBrowserKt$DeviceFileBrowserScreen$1$1) create(set, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return MapsKt.emptyMap();
    }
}
