package com.wangzan101.mika.files.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.cap.sandbox.GrantedFolderFiles;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: GrantedFoldersSection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2", f = "GrantedFoldersSection.kt", i = {0, 1}, l = {95, 53}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
final class GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $action;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<Boolean> $error$delegate;
    final /* synthetic */ GrantedFolderFiles $folders;
    final /* synthetic */ MutableState<List<GrantedFolderFiles.Grant>> $grants$delegate;
    final /* synthetic */ Mutex $refreshLock;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2(Mutex mutex, MutableState<Boolean> mutableState, Function0<Unit> function0, GrantedFolderFiles grantedFolderFiles, MutableState<List<GrantedFolderFiles.Grant>> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2> continuation) {
        super(2, continuation);
        this.$refreshLock = mutex;
        this.$busy$delegate = mutableState;
        this.$action = function0;
        this.$folders = grantedFolderFiles;
        this.$grants$delegate = mutableState2;
        this.$error$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2(this.$refreshLock, this.$busy$delegate, this.$action, this.$folders, this.$grants$delegate, this.$error$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.wangzan101.mika.files.ui.GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r13v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.runtime.MutableState] */
    /* JADX WARN: Type inference failed for: r2v2 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        Function0<Unit> function0;
        GrantedFolderFiles grantedFolderFiles;
        MutableState<List<GrantedFolderFiles.Grant>> mutableState;
        MutableState<Boolean> mutableState2;
        MutableState<Boolean> mutableState3;
        Mutex mutex2;
        MutableState<Boolean> mutableState4;
        MutableState<List<GrantedFolderFiles.Grant>> mutableState5;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ?? r2 = 2;
        try {
            try {
                try {
                    try {
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            mutex = this.$refreshLock;
                            MutableState<Boolean> mutableState6 = this.$busy$delegate;
                            function0 = this.$action;
                            grantedFolderFiles = this.$folders;
                            mutableState = this.$grants$delegate;
                            MutableState<Boolean> mutableState7 = this.$error$delegate;
                            this.L$0 = mutex;
                            this.L$1 = mutableState6;
                            this.L$2 = function0;
                            this.L$3 = grantedFolderFiles;
                            this.L$4 = mutableState;
                            this.L$5 = mutableState7;
                            this.label = 1;
                            if (mutex.lock(null, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mutableState2 = mutableState6;
                            mutableState3 = mutableState7;
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                mutableState5 = (MutableState) this.L$3;
                                mutableState3 = (MutableState) this.L$2;
                                mutableState4 = (MutableState) this.L$1;
                                mutex2 = (Mutex) this.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    mutableState5.setValue((List) obj);
                                    GrantedFoldersSectionKt.GrantedFoldersSection$lambda$10(mutableState3, false);
                                } catch (CancellationException e) {
                                    throw e;
                                } catch (Exception unused) {
                                    GrantedFoldersSectionKt.GrantedFoldersSection$lambda$10(mutableState3, true);
                                }
                                GrantedFoldersSectionKt.GrantedFoldersSection$lambda$7(mutableState4, false);
                                mutex = mutex2;
                                Unit unit = Unit.INSTANCE;
                                mutex.unlock(null);
                                return Unit.INSTANCE;
                            }
                            mutableState3 = (MutableState) this.L$5;
                            mutableState = (MutableState) this.L$4;
                            grantedFolderFiles = (GrantedFolderFiles) this.L$3;
                            function0 = (Function0) this.L$2;
                            mutableState2 = (MutableState) this.L$1;
                            Mutex mutex3 = (Mutex) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            mutex = mutex3;
                        }
                        CoroutineDispatcher io2 = Dispatchers.getIO();
                        GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2$1$1 grantedFoldersSectionKt$GrantedFoldersSection$refresh$2$1$1 = new GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2$1$1(function0, grantedFolderFiles, null);
                        this.L$0 = mutex;
                        this.L$1 = mutableState2;
                        this.L$2 = mutableState3;
                        this.L$3 = mutableState;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 2;
                        Object objWithContext = BuildersKt.withContext(io2, grantedFoldersSectionKt$GrantedFoldersSection$refresh$2$1$1, this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutableState5 = mutableState;
                        mutableState4 = mutableState2;
                        Mutex mutex4 = mutex;
                        obj = objWithContext;
                        mutex2 = mutex4;
                        mutableState5.setValue((List) obj);
                        GrantedFoldersSectionKt.GrantedFoldersSection$lambda$10(mutableState3, false);
                        GrantedFoldersSectionKt.GrantedFoldersSection$lambda$7(mutableState4, false);
                        mutex = mutex2;
                        Unit unit2 = Unit.INSTANCE;
                        mutex.unlock(null);
                        return Unit.INSTANCE;
                    } catch (CancellationException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                        mutex2 = mutex;
                        mutableState4 = mutableState2;
                        GrantedFoldersSectionKt.GrantedFoldersSection$lambda$10(mutableState3, true);
                    } catch (Throwable th) {
                        r2 = mutableState2;
                        th = th;
                        GrantedFoldersSectionKt.GrantedFoldersSection$lambda$7(r2, false);
                        throw th;
                    }
                    GrantedFoldersSectionKt.GrantedFoldersSection$lambda$7(mutableState2, true);
                } catch (Throwable th2) {
                    Mutex mutex5 = mutex;
                    th = th2;
                    this = mutex5;
                    this.unlock(null);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
