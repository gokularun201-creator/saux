package com.wangzan101.mika.core.assembly;

import com.wangzan101.mika.core.cap.sandbox.WorkspaceScreenshots;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: TaskTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "path", "png", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$config$1$1", f = "TaskTools.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
final class TaskToolsKt$toolDispatcher$config$1$1 extends SuspendLambda implements Function3<String, byte[], Continuation<? super String>, Object> {
    final /* synthetic */ WorkspaceScreenshots $store;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskToolsKt$toolDispatcher$config$1$1(WorkspaceScreenshots workspaceScreenshots, Continuation<? super TaskToolsKt$toolDispatcher$config$1$1> continuation) {
        super(3, continuation);
        this.$store = workspaceScreenshots;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(String str, byte[] bArr, Continuation<? super String> continuation) {
        TaskToolsKt$toolDispatcher$config$1$1 taskToolsKt$toolDispatcher$config$1$1 = new TaskToolsKt$toolDispatcher$config$1$1(this.$store, continuation);
        taskToolsKt$toolDispatcher$config$1$1.L$0 = str;
        taskToolsKt$toolDispatcher$config$1$1.L$1 = bArr;
        return taskToolsKt$toolDispatcher$config$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            byte[] bArr = (byte[]) this.L$1;
            this.L$0 = null;
            this.label = 1;
            obj = this.$store.save(str, bArr, this);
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
