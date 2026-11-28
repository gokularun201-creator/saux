package com.wangzan101.mika.cap.sandbox;

import com.wangzan101.mika.core.cap.sandbox.RootfsExtractor;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.SandboxPaths;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SkillsSync.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.SkillsSync$sync$3$1$1", f = "SkillsSync.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SkillsSync$sync$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SandboxDirs $dirs;
    final /* synthetic */ Map<String, byte[]> $files;
    final /* synthetic */ Function0<Boolean> $proceed;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SkillsSync$sync$3$1$1(Function0<Boolean> function0, SandboxDirs sandboxDirs, Map<String, byte[]> map, Continuation<? super SkillsSync$sync$3$1$1> continuation) {
        super(2, continuation);
        this.$proceed = function0;
        this.$dirs = sandboxDirs;
        this.$files = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SkillsSync$sync$3$1$1(this.$proceed, this.$dirs, this.$files, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SkillsSync$sync$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException, SandboxError {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!this.$proceed.invoke().booleanValue()) {
            return Unit.INSTANCE;
        }
        Map<String, byte[]> mapOnDisk = SkillsSync.INSTANCE.onDisk(this.$dirs);
        if (Intrinsics.areEqual(mapOnDisk != null ? SkillsSync.INSTANCE.hashOf$app_release(mapOnDisk) : null, SkillsSync.INSTANCE.hashOf$app_release(this.$files))) {
            return Unit.INSTANCE;
        }
        File file = new File(this.$dirs.getRoot(), "skills.new");
        RootfsExtractor.INSTANCE.deleteTree(file);
        file.mkdirs();
        for (Map.Entry<String, byte[]> entry : this.$files.entrySet()) {
            String key = entry.getKey();
            byte[] value = entry.getValue();
            File fileResolveHost = SandboxPaths.INSTANCE.resolveHost(file, key);
            if (fileResolveHost != null) {
                File parentFile = fileResolveHost.getParentFile();
                if (parentFile != null) {
                    Boxing.boxBoolean(parentFile.mkdirs());
                }
                FilesKt.writeBytes(fileResolveHost, value);
            }
        }
        WorkspaceFileGate gate = this.$dirs.getGate();
        File root = this.$dirs.getRoot();
        String name = this.$dirs.getSkills().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        gate.deleteTree(root, name);
        if (!file.renameTo(this.$dirs.getSkills())) {
            throw new IllegalStateException("could not move synced skills into place".toString());
        }
        new File(this.$dirs.getRoot(), "skills.sha256").delete();
        return Unit.INSTANCE;
    }
}
