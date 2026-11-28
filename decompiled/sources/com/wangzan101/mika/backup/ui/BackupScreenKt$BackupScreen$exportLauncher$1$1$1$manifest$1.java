package com.wangzan101.mika.backup.ui;

import android.content.Context;
import android.net.Uri;
import com.wangzan101.mika.backup.BackupEngine;
import com.wangzan101.mika.backup.BackupManifest;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BackupScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/backup/BackupManifest;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.backup.ui.BackupScreenKt$BackupScreen$exportLauncher$1$1$1$manifest$1", f = "BackupScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BackupScreenKt$BackupScreen$exportLauncher$1$1$1$manifest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BackupManifest>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ BackupEngine $engine;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackupScreenKt$BackupScreen$exportLauncher$1$1$1$manifest$1(Context context, Uri uri, BackupEngine backupEngine, Continuation<? super BackupScreenKt$BackupScreen$exportLauncher$1$1$1$manifest$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$engine = backupEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackupScreenKt$BackupScreen$exportLauncher$1$1$1$manifest$1(this.$context, this.$uri, this.$engine, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BackupManifest> continuation) {
        return ((BackupScreenKt$BackupScreen$exportLauncher$1$1$1$manifest$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        OutputStream outputStreamOpenOutputStream = this.$context.getContentResolver().openOutputStream(this.$uri);
        if (outputStreamOpenOutputStream != null) {
            OutputStream outputStream = outputStreamOpenOutputStream;
            try {
                BackupManifest backupManifestExport = this.$engine.export(outputStream);
                CloseableKt.closeFinally(outputStream, null);
                if (backupManifestExport != null) {
                    return backupManifestExport;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(outputStream, th);
                    throw th2;
                }
            }
        }
        throw new IOException("Could not open the file");
    }
}
