package com.wangzan101.mika.files.ui;

import android.content.Context;
import androidx.compose.runtime.ProduceStateScope;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$available$2$1", f = "FileLibraryScreen.kt", i = {}, l = {485}, m = "invokeSuspend", n = {}, s = {})
final class FileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$available$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Boolean>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ LibraryRow $item;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$available$2$1(Context context, LibraryRow libraryRow, Continuation<? super FileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$available$2$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$item = libraryRow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$available$2$1 fileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$available$2$1 = new FileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$available$2$1(this.$context, this.$item, continuation);
        fileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$available$2$1.L$0 = obj;
        return fileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$available$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Boolean> produceStateScope, Continuation<? super Unit> continuation) {
        return ((FileLibraryScreenKt$FileLibraryScreen$8$1$9$1$1$3$available$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        ProduceStateScope produceStateScope2;
        Boolean boolBoxBoolean;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProduceStateScope produceStateScope3 = (ProduceStateScope) this.L$0;
                produceStateScope3.setValue(null);
                try {
                    this.L$0 = produceStateScope3;
                    this.L$1 = produceStateScope3;
                    this.label = 1;
                    Object objIsAvailable = LibraryFileActions.INSTANCE.isAvailable(this.$context, this.$item.getHandle(), this);
                    if (objIsAvailable == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    produceStateScope2 = produceStateScope3;
                    obj = objIsAvailable;
                    produceStateScope = produceStateScope2;
                } catch (Exception unused) {
                    produceStateScope = produceStateScope3;
                    boolBoxBoolean = Boxing.boxBoolean(false);
                    produceStateScope2 = produceStateScope;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                produceStateScope2 = (ProduceStateScope) this.L$1;
                produceStateScope = (ProduceStateScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception unused2) {
                    boolBoxBoolean = Boxing.boxBoolean(false);
                    produceStateScope2 = produceStateScope;
                }
            }
            boolBoxBoolean = (Boolean) obj;
            produceStateScope2.setValue(boolBoxBoolean);
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        }
    }
}
