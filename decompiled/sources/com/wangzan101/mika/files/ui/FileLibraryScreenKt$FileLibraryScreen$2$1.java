package com.wangzan101.mika.files.ui;

import android.content.Context;
import com.wangzan101.mika.chat.ui.ChatViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$2$1", f = "FileLibraryScreen.kt", i = {}, l = {TarConstants.CHKSUM_OFFSET}, m = "invokeSuspend", n = {}, s = {})
final class FileLibraryScreenKt$FileLibraryScreen$2$1 extends SuspendLambda implements Function6<Context, ChatViewModel, String, List<? extends LibraryFileHandle>, Function2<? super Integer, ? super Integer, ? extends Unit>, Continuation<? super LibraryBatchOutcome>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    /* synthetic */ Object L$4;
    int label;

    FileLibraryScreenKt$FileLibraryScreen$2$1(Continuation<? super FileLibraryScreenKt$FileLibraryScreen$2$1> continuation) {
        super(6, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Context context, ChatViewModel chatViewModel, String str, List<? extends LibraryFileHandle> list, Function2<? super Integer, ? super Integer, Unit> function2, Continuation<? super LibraryBatchOutcome> continuation) {
        FileLibraryScreenKt$FileLibraryScreen$2$1 fileLibraryScreenKt$FileLibraryScreen$2$1 = new FileLibraryScreenKt$FileLibraryScreen$2$1(continuation);
        fileLibraryScreenKt$FileLibraryScreen$2$1.L$0 = context;
        fileLibraryScreenKt$FileLibraryScreen$2$1.L$1 = chatViewModel;
        fileLibraryScreenKt$FileLibraryScreen$2$1.L$2 = str;
        fileLibraryScreenKt$FileLibraryScreen$2$1.L$3 = list;
        fileLibraryScreenKt$FileLibraryScreen$2$1.L$4 = function2;
        return fileLibraryScreenKt$FileLibraryScreen$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ Object invoke(Context context, ChatViewModel chatViewModel, String str, List<? extends LibraryFileHandle> list, Function2<? super Integer, ? super Integer, ? extends Unit> function2, Continuation<? super LibraryBatchOutcome> continuation) {
        return invoke2(context, chatViewModel, str, list, (Function2<? super Integer, ? super Integer, Unit>) function2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = (Context) this.L$0;
            ChatViewModel chatViewModel = (ChatViewModel) this.L$1;
            String str = (String) this.L$2;
            List<? extends LibraryFileHandle> list = (List) this.L$3;
            Function2<? super Integer, ? super Integer, Unit> function2 = (Function2) this.L$4;
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.label = 1;
            obj = LibraryFileActions.INSTANCE.addAllToDraft(context, chatViewModel, str, list, function2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
