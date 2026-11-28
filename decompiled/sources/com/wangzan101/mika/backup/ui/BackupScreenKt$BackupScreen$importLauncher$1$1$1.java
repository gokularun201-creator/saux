package com.wangzan101.mika.backup.ui;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import com.wangzan101.mika.backup.BackupEngine;
import com.wangzan101.mika.backup.BackupException;
import com.wangzan101.mika.backup.BackupManifest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: BackupScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.backup.ui.BackupScreenKt$BackupScreen$importLauncher$1$1$1", f = "BackupScreen.kt", i = {}, l = {124, 133}, m = "invokeSuspend", n = {}, s = {})
final class BackupScreenKt$BackupScreen$importLauncher$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ BackupEngine $engine;
    final /* synthetic */ MutableState<BackupManifest> $importedManifest$delegate;
    final /* synthetic */ MutableState<Uri> $pendingImportUri$delegate;
    final /* synthetic */ MutableState<BackupManifest> $pendingManifest$delegate;
    final /* synthetic */ MutableState<String> $status$delegate;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackupScreenKt$BackupScreen$importLauncher$1$1$1(BackupEngine backupEngine, Uri uri, Context context, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Uri> mutableState3, MutableState<BackupManifest> mutableState4, MutableState<BackupManifest> mutableState5, Continuation<? super BackupScreenKt$BackupScreen$importLauncher$1$1$1> continuation) {
        super(2, continuation);
        this.$engine = backupEngine;
        this.$uri = uri;
        this.$context = context;
        this.$busy$delegate = mutableState;
        this.$status$delegate = mutableState2;
        this.$pendingImportUri$delegate = mutableState3;
        this.$pendingManifest$delegate = mutableState4;
        this.$importedManifest$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackupScreenKt$BackupScreen$importLauncher$1$1$1(this.$engine, this.$uri, this.$context, this.$busy$delegate, this.$status$delegate, this.$pendingImportUri$delegate, this.$pendingManifest$delegate, this.$importedManifest$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BackupScreenKt$BackupScreen$importLauncher$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BackupScreenKt.BackupScreen$lambda$3(this.$busy$delegate, true);
                this.$status$delegate.setValue(null);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new BackupScreenKt$BackupScreen$importLauncher$1$1$1$manifest$1(this.$context, this.$uri, this.$engine, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            BackupManifest backupManifest = (BackupManifest) obj;
            if (this.$engine.hasExistingData()) {
                BackupScreenKt.BackupScreen$lambda$9(this.$pendingImportUri$delegate, this.$uri);
                BackupScreenKt.BackupScreen$lambda$12(this.$pendingManifest$delegate, backupManifest);
            } else {
                this.label = 2;
                if (BackupScreenKt.BackupScreen$doImport(this.$context, this.$engine, this.$importedManifest$delegate, this.$status$delegate, this.$uri, false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (BackupException e) {
            MutableState<String> mutableState = this.$status$delegate;
            String message = e.getMessage();
            if (message == null) {
                message = this.$context.getString(R.string.backup_import_failed);
                Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
            }
            mutableState.setValue(message);
        } catch (Exception unused) {
            this.$status$delegate.setValue(this.$context.getString(R.string.backup_import_failed));
        } finally {
            BackupScreenKt.BackupScreen$lambda$3(this.$busy$delegate, false);
        }
        return Unit.INSTANCE;
    }
}
