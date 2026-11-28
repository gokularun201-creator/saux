package com.wangzan101.mika.files.ui;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$3$1", f = "FileLibraryScreen.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
final class FileLibraryScreenKt$FileLibraryScreen$3$1 extends SuspendLambda implements Function4<Context, List<? extends LibraryFileHandle>, Function2<? super Integer, ? super Integer, ? extends Unit>, Continuation<? super LibraryShareOutcome>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    FileLibraryScreenKt$FileLibraryScreen$3$1(Continuation<? super FileLibraryScreenKt$FileLibraryScreen$3$1> continuation) {
        super(4, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Context context, List<? extends LibraryFileHandle> list, Function2<? super Integer, ? super Integer, Unit> function2, Continuation<? super LibraryShareOutcome> continuation) {
        FileLibraryScreenKt$FileLibraryScreen$3$1 fileLibraryScreenKt$FileLibraryScreen$3$1 = new FileLibraryScreenKt$FileLibraryScreen$3$1(continuation);
        fileLibraryScreenKt$FileLibraryScreen$3$1.L$0 = context;
        fileLibraryScreenKt$FileLibraryScreen$3$1.L$1 = list;
        fileLibraryScreenKt$FileLibraryScreen$3$1.L$2 = function2;
        return fileLibraryScreenKt$FileLibraryScreen$3$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Context context, List<? extends LibraryFileHandle> list, Function2<? super Integer, ? super Integer, ? extends Unit> function2, Continuation<? super LibraryShareOutcome> continuation) {
        return invoke2(context, list, (Function2<? super Integer, ? super Integer, Unit>) function2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = (Context) this.L$0;
            List<? extends LibraryFileHandle> list = (List) this.L$1;
            Function2<? super Integer, ? super Integer, Unit> function2 = (Function2) this.L$2;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            obj = LibraryFileActions.INSTANCE.shareAll(context, list, function2, this);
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
