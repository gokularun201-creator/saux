package com.wangzan101.mika.files.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$preview$1", f = "FileLibraryScreen.kt", i = {}, l = {279}, m = "invokeSuspend", n = {}, s = {})
final class FileLibraryScreenKt$FileLibraryScreen$preview$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Integer> $error$delegate;
    final /* synthetic */ LibraryRow $item;
    final /* synthetic */ MutableState<Boolean> $working$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileLibraryScreenKt$FileLibraryScreen$preview$1(Context context, LibraryRow libraryRow, MutableState<Boolean> mutableState, MutableState<Integer> mutableState2, Continuation<? super FileLibraryScreenKt$FileLibraryScreen$preview$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$item = libraryRow;
        this.$working$delegate = mutableState;
        this.$error$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileLibraryScreenKt$FileLibraryScreen$preview$1(this.$context, this.$item, this.$working$delegate, this.$error$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FileLibraryScreenKt$FileLibraryScreen$preview$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<Integer> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FileLibraryScreenKt.FileLibraryScreen$lambda$65(this.$working$delegate, true);
            MutableState<Integer> mutableState2 = this.$error$delegate;
            this.L$0 = mutableState2;
            this.label = 1;
            Object objPreview = LibraryFileActions.INSTANCE.preview(this.$context, this.$item.getHandle(), this);
            if (objPreview == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableState = mutableState2;
            obj = objPreview;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableState.setValue(!((Boolean) obj).booleanValue() ? Boxing.boxInt(R.string.file_library_error) : null);
        FileLibraryScreenKt.FileLibraryScreen$lambda$65(this.$working$delegate, false);
        return Unit.INSTANCE;
    }
}
