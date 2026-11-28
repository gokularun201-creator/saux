package com.wangzan101.mika.backup.ui;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.backup.BackupEngine;
import com.wangzan101.mika.backup.BackupManifest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BackupScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.backup.ui.BackupScreenKt$BackupScreen$runImport$1", f = "BackupScreen.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
final class BackupScreenKt$BackupScreen$runImport$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ BackupEngine $engine;
    final /* synthetic */ MutableState<BackupManifest> $importedManifest$delegate;
    final /* synthetic */ boolean $replace;
    final /* synthetic */ MutableState<String> $status$delegate;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackupScreenKt$BackupScreen$runImport$1(Uri uri, boolean z, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Context context, BackupEngine backupEngine, MutableState<BackupManifest> mutableState3, Continuation<? super BackupScreenKt$BackupScreen$runImport$1> continuation) {
        super(2, continuation);
        this.$uri = uri;
        this.$replace = z;
        this.$busy$delegate = mutableState;
        this.$status$delegate = mutableState2;
        this.$context = context;
        this.$engine = backupEngine;
        this.$importedManifest$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackupScreenKt$BackupScreen$runImport$1(this.$uri, this.$replace, this.$busy$delegate, this.$status$delegate, this.$context, this.$engine, this.$importedManifest$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BackupScreenKt$BackupScreen$runImport$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object, kotlin.Unit] */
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
                if (BackupScreenKt.BackupScreen$doImport(this.$context, this.$engine, this.$importedManifest$delegate, this.$status$delegate, this.$uri, this.$replace, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BackupScreenKt.BackupScreen$lambda$3(this.$busy$delegate, false);
            this = Unit.INSTANCE;
            return this;
        } catch (Throwable th) {
            BackupScreenKt.BackupScreen$lambda$3(this.$busy$delegate, false);
            throw th;
        }
    }
}
