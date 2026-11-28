package com.wangzan101.mika;

import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.task.DeviceImportStore;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\n"}, d2 = {"<anonymous>", "", HelperHandoff.KEY_PID, "", "ids", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.MikaApp$projectDeleter$2$5", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MikaApp$projectDeleter$2$5 extends SuspendLambda implements Function3<String, List<? extends String>, Continuation<? super Unit>, Object> {
    final /* synthetic */ MikaApp $app;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MikaApp$projectDeleter$2$5(MikaApp mikaApp, Continuation<? super MikaApp$projectDeleter$2$5> continuation) {
        super(3, continuation);
        this.$app = mikaApp;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(String str, List<? extends String> list, Continuation<? super Unit> continuation) {
        return invoke2(str, (List<String>) list, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(String str, List<String> list, Continuation<? super Unit> continuation) {
        MikaApp$projectDeleter$2$5 mikaApp$projectDeleter$2$5 = new MikaApp$projectDeleter$2$5(this.$app, continuation);
        mikaApp$projectDeleter$2$5.L$0 = str;
        mikaApp$projectDeleter$2$5.L$1 = list;
        return mikaApp$projectDeleter$2$5.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = (String) this.L$0;
        List list = (List) this.L$1;
        DeviceImportStore deviceImportStore = DeviceImportStore.INSTANCE.get(this.$app);
        deviceImportStore.removeWorkspace(new WorkspaceKey.Project(str).getWire());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            deviceImportStore.removeConversation((String) it.next());
        }
        return Unit.INSTANCE;
    }
}
