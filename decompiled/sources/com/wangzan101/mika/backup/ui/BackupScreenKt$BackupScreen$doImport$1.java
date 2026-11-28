package com.wangzan101.mika.backup.ui;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: BackupScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.backup.ui.BackupScreenKt", f = "BackupScreen.kt", i = {0, 0, 0}, l = {68}, m = "BackupScreen$doImport", n = {"context", "importedManifest$delegate", "status$delegate"}, s = {"L$0", "L$1", "L$2"})
final class BackupScreenKt$BackupScreen$doImport$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    BackupScreenKt$BackupScreen$doImport$1(Continuation<? super BackupScreenKt$BackupScreen$doImport$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return BackupScreenKt.BackupScreen$doImport(null, null, null, null, null, false, this);
    }
}
