package com.wangzan101.mika.files.ui;

import com.wangzan101.mika.cap.sandbox.GrantedFolderFiles;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GrantedFoldersSection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/cap/sandbox/GrantedFolderFiles$Grant;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2$1$1", f = "GrantedFoldersSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends GrantedFolderFiles.Grant>>, Object> {
    final /* synthetic */ Function0<Unit> $action;
    final /* synthetic */ GrantedFolderFiles $folders;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2$1$1(Function0<Unit> function0, GrantedFolderFiles grantedFolderFiles, Continuation<? super GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2$1$1> continuation) {
        super(2, continuation);
        this.$action = function0;
        this.$folders = grantedFolderFiles;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2$1$1(this.$action, this.$folders, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends GrantedFolderFiles.Grant>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<GrantedFolderFiles.Grant>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<GrantedFolderFiles.Grant>> continuation) {
        return ((GrantedFoldersSectionKt$GrantedFoldersSection$refresh$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$action.invoke();
        return this.$folders.grants();
    }
}
