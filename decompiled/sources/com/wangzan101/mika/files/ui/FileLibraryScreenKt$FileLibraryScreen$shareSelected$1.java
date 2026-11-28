package com.wangzan101.mika.files.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$shareSelected$1", f = "FileLibraryScreen.kt", i = {}, l = {334}, m = "invokeSuspend", n = {}, s = {})
final class FileLibraryScreenKt$FileLibraryScreen$shareSelected$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<LibraryRow> $items;
    final /* synthetic */ MutableState<Pair<Integer, Integer>> $progress$delegate;
    final /* synthetic */ Function4<Context, List<? extends LibraryFileHandle>, Function2<? super Integer, ? super Integer, Unit>, Continuation<? super LibraryShareOutcome>, Object> $shareBatch;
    final /* synthetic */ MutableState<LibraryShareOutcome> $shareResult$delegate;
    final /* synthetic */ MutableState<Boolean> $shareWorking$delegate;
    final /* synthetic */ MutableState<Boolean> $working$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FileLibraryScreenKt$FileLibraryScreen$shareSelected$1(List<LibraryRow> list, Function4<? super Context, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryShareOutcome>, ? extends Object> function4, Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Pair<Integer, Integer>> mutableState3, MutableState<LibraryShareOutcome> mutableState4, Continuation<? super FileLibraryScreenKt$FileLibraryScreen$shareSelected$1> continuation) {
        super(2, continuation);
        this.$items = list;
        this.$shareBatch = function4;
        this.$context = context;
        this.$working$delegate = mutableState;
        this.$shareWorking$delegate = mutableState2;
        this.$progress$delegate = mutableState3;
        this.$shareResult$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileLibraryScreenKt$FileLibraryScreen$shareSelected$1(this.$items, this.$shareBatch, this.$context, this.$working$delegate, this.$shareWorking$delegate, this.$progress$delegate, this.$shareResult$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FileLibraryScreenKt$FileLibraryScreen$shareSelected$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FileLibraryScreenKt.FileLibraryScreen$lambda$65(this.$working$delegate, true);
            FileLibraryScreenKt.FileLibraryScreen$lambda$68(this.$shareWorking$delegate, true);
            this.$progress$delegate.setValue(TuplesKt.to(Boxing.boxInt(0), Boxing.boxInt(this.$items.size())));
            Function4<Context, List<? extends LibraryFileHandle>, Function2<? super Integer, ? super Integer, Unit>, Continuation<? super LibraryShareOutcome>, Object> function4 = this.$shareBatch;
            Context context = this.$context;
            List<LibraryRow> list = this.$items;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((LibraryRow) it.next()).getHandle());
            }
            final MutableState<Pair<Integer, Integer>> mutableState = this.$progress$delegate;
            Function2<? super Integer, ? super Integer, Unit> function2 = new Function2() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$shareSelected$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FileLibraryScreenKt$FileLibraryScreen$shareSelected$1.invokeSuspend$lambda$1(mutableState, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                }
            };
            this.label = 1;
            obj = function4.invoke(context, arrayList, function2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        LibraryShareOutcome libraryShareOutcome = (LibraryShareOutcome) obj;
        FileLibraryScreenKt.FileLibraryScreen$lambda$65(this.$working$delegate, false);
        FileLibraryScreenKt.FileLibraryScreen$lambda$68(this.$shareWorking$delegate, false);
        if (!libraryShareOutcome.getFailed().isEmpty()) {
            this.$shareResult$delegate.setValue(libraryShareOutcome);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(MutableState mutableState, int i, int i2) {
        mutableState.setValue(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)));
        return Unit.INSTANCE;
    }
}
