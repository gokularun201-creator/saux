package com.wangzan101.mika.files.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ui.ChatViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$add$1", f = "FileLibraryScreen.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
final class FileLibraryScreenKt$FileLibraryScreen$add$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Integer> $error$delegate;
    final /* synthetic */ String $id;
    final /* synthetic */ LibraryRow $item;
    final /* synthetic */ Function1<String, Boolean> $onAdded;
    final /* synthetic */ MutableState<Boolean> $savedElsewhere$delegate;
    final /* synthetic */ ChatViewModel $vm;
    final /* synthetic */ MutableState<Boolean> $working$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FileLibraryScreenKt$FileLibraryScreen$add$1(Context context, ChatViewModel chatViewModel, String str, LibraryRow libraryRow, Function1<? super String, Boolean> function1, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Integer> mutableState3, Continuation<? super FileLibraryScreenKt$FileLibraryScreen$add$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$vm = chatViewModel;
        this.$id = str;
        this.$item = libraryRow;
        this.$onAdded = function1;
        this.$working$delegate = mutableState;
        this.$savedElsewhere$delegate = mutableState2;
        this.$error$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileLibraryScreenKt$FileLibraryScreen$add$1(this.$context, this.$vm, this.$id, this.$item, this.$onAdded, this.$working$delegate, this.$savedElsewhere$delegate, this.$error$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FileLibraryScreenKt$FileLibraryScreen$add$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FileLibraryScreenKt.FileLibraryScreen$lambda$65(this.$working$delegate, true);
            this.label = 1;
            obj = LibraryFileActions.INSTANCE.addToDraft(this.$context, this.$vm, this.$id, this.$item.getHandle(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        LibraryAttachmentResult libraryAttachmentResult = (LibraryAttachmentResult) obj;
        FileLibraryScreenKt.FileLibraryScreen$lambda$65(this.$working$delegate, false);
        if (libraryAttachmentResult == LibraryAttachmentResult.Added) {
            FileLibraryScreenKt.FileLibraryScreen$lambda$77(this.$savedElsewhere$delegate, !this.$onAdded.invoke(this.$id).booleanValue());
        } else {
            this.$error$delegate.setValue(Boxing.boxInt(R.string.file_library_error));
        }
        return Unit.INSTANCE;
    }
}
