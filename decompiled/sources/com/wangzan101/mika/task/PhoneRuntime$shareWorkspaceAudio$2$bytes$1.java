package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PhoneRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.PhoneRuntime$shareWorkspaceAudio$2$bytes$1", f = "PhoneRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class PhoneRuntime$shareWorkspaceAudio$2$bytes$1 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
    final /* synthetic */ SandboxDirs $dirs;
    final /* synthetic */ String $rel;
    int label;
    final /* synthetic */ PhoneRuntime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhoneRuntime$shareWorkspaceAudio$2$bytes$1(SandboxDirs sandboxDirs, PhoneRuntime phoneRuntime, String str, Continuation<? super PhoneRuntime$shareWorkspaceAudio$2$bytes$1> continuation) {
        super(1, continuation);
        this.$dirs = sandboxDirs;
        this.this$0 = phoneRuntime;
        this.$rel = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PhoneRuntime$shareWorkspaceAudio$2$bytes$1(this.$dirs, this.this$0, this.$rel, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super byte[]> continuation) {
        return ((PhoneRuntime$shareWorkspaceAudio$2$bytes$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(this.$dirs.getGate(), this.$dirs.workspace((WorkspaceKey) this.this$0.workspaceKey.invoke()), this.$rel, null, 4, null);
            try {
                GatedFile gatedFile = gatedFileOpenRead$default;
                byte[] bArr = gatedFile.getSize() > 20971520 ? null : gatedFile.read(0L, (int) gatedFile.getSize());
                CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                return bArr;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(gatedFileOpenRead$default, th);
                    throw th2;
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
