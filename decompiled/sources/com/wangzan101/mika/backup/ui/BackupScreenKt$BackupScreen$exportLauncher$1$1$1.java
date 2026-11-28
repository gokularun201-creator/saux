package com.wangzan101.mika.backup.ui;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import com.wangzan101.mika.backup.BackupEngine;
import com.wangzan101.mika.backup.BackupManifest;
import com.wangzan101.mika.task.TaskService;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: BackupScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.backup.ui.BackupScreenKt$BackupScreen$exportLauncher$1$1$1", f = "BackupScreen.kt", i = {0}, l = {TaskService.REQUEST_CLOSE_KEPT}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class BackupScreenKt$BackupScreen$exportLauncher$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ BackupEngine $engine;
    final /* synthetic */ MutableState<String> $status$delegate;
    final /* synthetic */ Uri $uri;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackupScreenKt$BackupScreen$exportLauncher$1$1$1(Context context, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Uri uri, BackupEngine backupEngine, Continuation<? super BackupScreenKt$BackupScreen$exportLauncher$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$busy$delegate = mutableState;
        this.$status$delegate = mutableState2;
        this.$uri = uri;
        this.$engine = backupEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BackupScreenKt$BackupScreen$exportLauncher$1$1$1 backupScreenKt$BackupScreen$exportLauncher$1$1$1 = new BackupScreenKt$BackupScreen$exportLauncher$1$1$1(this.$context, this.$busy$delegate, this.$status$delegate, this.$uri, this.$engine, continuation);
        backupScreenKt$BackupScreen$exportLauncher$1$1$1.L$0 = obj;
        return backupScreenKt$BackupScreen$exportLauncher$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BackupScreenKt$BackupScreen$exportLauncher$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                BackupScreenKt.BackupScreen$lambda$3(this.$busy$delegate, true);
                this.$status$delegate.setValue(null);
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new BackupScreenKt$BackupScreen$exportLauncher$1$1$1$manifest$1(this.$context, this.$uri, this.$engine, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BackupManifest backupManifest = (BackupManifest) obj;
            int size = backupManifest.getSkippedProviderKeys().size();
            Iterator<T> it = backupManifest.getSkippedPrefs().values().iterator();
            int size2 = 0;
            while (it.hasNext()) {
                size2 += ((List) it.next()).size();
            }
            int i2 = size + size2;
            MutableState<String> mutableState = this.$status$delegate;
            if (i2 > 0) {
                string = this.$context.getString(R.string.backup_exported_skipped, Boxing.boxInt(backupManifest.getEntries().size()), Boxing.boxInt(i2));
            } else {
                string = this.$context.getString(R.string.backup_exported, Boxing.boxInt(backupManifest.getEntries().size()));
            }
            mutableState.setValue(string);
        } catch (Exception unused) {
            Context context = this.$context;
            Uri uri = this.$uri;
            Result.Companion companion = Result.INSTANCE;
            Result.m9749constructorimpl(Boxing.boxInt(context.getContentResolver().delete(uri, null, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        } finally {
            BackupScreenKt.BackupScreen$lambda$3(this.$busy$delegate, false);
        }
        return Unit.INSTANCE;
        this.$status$delegate.setValue(this.$context.getString(R.string.backup_export_failed));
        return Unit.INSTANCE;
    }
}
