package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AttachSources.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.AttachFiles$copyToViewing$file$1", f = "AttachSources.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AttachFiles$copyToViewing$file$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Function1<File, Unit> $copyTo;
    final /* synthetic */ String $safe;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AttachFiles$copyToViewing$file$1(Context context, String str, Function1<? super File, Unit> function1, Continuation<? super AttachFiles$copyToViewing$file$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$safe = str;
        this.$copyTo = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AttachFiles$copyToViewing$file$1 attachFiles$copyToViewing$file$1 = new AttachFiles$copyToViewing$file$1(this.$context, this.$safe, this.$copyTo, continuation);
        attachFiles$copyToViewing$file$1.L$0 = obj;
        return attachFiles$copyToViewing$file$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((AttachFiles$copyToViewing$file$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Context context = this.$context;
        String str = this.$safe;
        Function1<File, Unit> function1 = this.$copyTo;
        try {
            Result.Companion companion = Result.INSTANCE;
            File file = new File(context.getCacheDir(), "attach/viewing");
            FilesKt.deleteRecursively(file);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            File file2 = new File(file, StringsKt.take(string, 8) + "/" + str);
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                Boxing.boxBoolean(parentFile.mkdirs());
            }
            function1.invoke(file2);
            objM9749constructorimpl = Result.m9749constructorimpl(file2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        String str2 = this.$safe;
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w("AttachFiles", "copyToViewing failed name=" + str2, thM9752exceptionOrNullimpl);
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            return null;
        }
        return objM9749constructorimpl;
    }
}
