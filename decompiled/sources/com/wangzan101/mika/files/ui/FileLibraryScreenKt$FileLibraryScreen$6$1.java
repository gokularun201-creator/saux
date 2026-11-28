package com.wangzan101.mika.files.ui;

import androidx.compose.runtime.MutableState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$6$1", f = "FileLibraryScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class FileLibraryScreenKt$FileLibraryScreen$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<String> $rowKeys;
    final /* synthetic */ MutableState<List<String>> $selectedList$delegate;
    final /* synthetic */ MutableState<Boolean> $selecting$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileLibraryScreenKt$FileLibraryScreen$6$1(List<String> list, MutableState<List<String>> mutableState, MutableState<Boolean> mutableState2, Continuation<? super FileLibraryScreenKt$FileLibraryScreen$6$1> continuation) {
        super(2, continuation);
        this.$rowKeys = list;
        this.$selectedList$delegate = mutableState;
        this.$selecting$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileLibraryScreenKt$FileLibraryScreen$6$1(this.$rowKeys, this.$selectedList$delegate, this.$selecting$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FileLibraryScreenKt$FileLibraryScreen$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List listFileLibraryScreen$lambda$84 = FileLibraryScreenKt.FileLibraryScreen$lambda$84(this.$selectedList$delegate);
        List<String> list = this.$rowKeys;
        if (!(listFileLibraryScreen$lambda$84 instanceof Collection) || !listFileLibraryScreen$lambda$84.isEmpty()) {
            Iterator it = listFileLibraryScreen$lambda$84.iterator();
            while (it.hasNext()) {
                if (!list.contains((String) it.next())) {
                    MutableState<List<String>> mutableState = this.$selectedList$delegate;
                    List listFileLibraryScreen$lambda$85 = FileLibraryScreenKt.FileLibraryScreen$lambda$84(mutableState);
                    List<String> list2 = this.$rowKeys;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listFileLibraryScreen$lambda$85) {
                        if (list2.contains((String) obj2)) {
                            arrayList.add(obj2);
                        }
                    }
                    FileLibraryScreenKt.FileLibraryScreen$lambda$85(mutableState, arrayList);
                    break;
                }
            }
        }
        if (FileLibraryScreenKt.FileLibraryScreen$lambda$80(this.$selecting$delegate) && this.$rowKeys.isEmpty()) {
            FileLibraryScreenKt.FileLibraryScreen$lambda$81(this.$selecting$delegate, false);
            FileLibraryScreenKt.FileLibraryScreen$lambda$85(this.$selectedList$delegate, CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }
}
