package com.wangzan101.mika.files.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ui.ChatViewModel;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$addSelected$1", f = "FileLibraryScreen.kt", i = {}, l = {312}, m = "invokeSuspend", n = {}, s = {})
final class FileLibraryScreenKt$FileLibraryScreen$addSelected$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function6<Context, ChatViewModel, String, List<? extends LibraryFileHandle>, Function2<? super Integer, ? super Integer, Unit>, Continuation<? super LibraryBatchOutcome>, Object> $addBatch;
    final /* synthetic */ MutableState<LibraryBatchResult> $batchResult$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Integer> $error$delegate;
    final /* synthetic */ List<LibraryRow> $items;
    final /* synthetic */ Function1<String, Boolean> $onAdded;
    final /* synthetic */ MutableState<Pair<Integer, Integer>> $progress$delegate;
    final /* synthetic */ MutableState<Boolean> $savedElsewhere$delegate;
    final /* synthetic */ MutableState<List<String>> $selectedList$delegate;
    final /* synthetic */ MutableState<Boolean> $selecting$delegate;
    final /* synthetic */ MutableState<Boolean> $shareWorking$delegate;
    final /* synthetic */ String $targetId;
    final /* synthetic */ ChatViewModel $vm;
    final /* synthetic */ MutableState<Boolean> $working$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FileLibraryScreenKt$FileLibraryScreen$addSelected$1(List<LibraryRow> list, Function6<? super Context, ? super ChatViewModel, ? super String, ? super List<? extends LibraryFileHandle>, ? super Function2<? super Integer, ? super Integer, Unit>, ? super Continuation<? super LibraryBatchOutcome>, ? extends Object> function6, Context context, ChatViewModel chatViewModel, String str, Function1<? super String, Boolean> function1, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Pair<Integer, Integer>> mutableState3, MutableState<Integer> mutableState4, MutableState<Boolean> mutableState5, MutableState<List<String>> mutableState6, MutableState<Boolean> mutableState7, MutableState<LibraryBatchResult> mutableState8, Continuation<? super FileLibraryScreenKt$FileLibraryScreen$addSelected$1> continuation) {
        super(2, continuation);
        this.$items = list;
        this.$addBatch = function6;
        this.$context = context;
        this.$vm = chatViewModel;
        this.$targetId = str;
        this.$onAdded = function1;
        this.$working$delegate = mutableState;
        this.$shareWorking$delegate = mutableState2;
        this.$progress$delegate = mutableState3;
        this.$error$delegate = mutableState4;
        this.$selecting$delegate = mutableState5;
        this.$selectedList$delegate = mutableState6;
        this.$savedElsewhere$delegate = mutableState7;
        this.$batchResult$delegate = mutableState8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileLibraryScreenKt$FileLibraryScreen$addSelected$1(this.$items, this.$addBatch, this.$context, this.$vm, this.$targetId, this.$onAdded, this.$working$delegate, this.$shareWorking$delegate, this.$progress$delegate, this.$error$delegate, this.$selecting$delegate, this.$selectedList$delegate, this.$savedElsewhere$delegate, this.$batchResult$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FileLibraryScreenKt$FileLibraryScreen$addSelected$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FileLibraryScreenKt.FileLibraryScreen$lambda$65(this.$working$delegate, true);
            FileLibraryScreenKt.FileLibraryScreen$lambda$68(this.$shareWorking$delegate, false);
            this.$progress$delegate.setValue(TuplesKt.to(Boxing.boxInt(0), Boxing.boxInt(this.$items.size())));
            Function6<Context, ChatViewModel, String, List<? extends LibraryFileHandle>, Function2<? super Integer, ? super Integer, Unit>, Continuation<? super LibraryBatchOutcome>, Object> function6 = this.$addBatch;
            Context context = this.$context;
            ChatViewModel chatViewModel = this.$vm;
            String str = this.$targetId;
            List<LibraryRow> list = this.$items;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((LibraryRow) it.next()).getHandle());
            }
            final MutableState<Pair<Integer, Integer>> mutableState = this.$progress$delegate;
            Function2<? super Integer, ? super Integer, Unit> function2 = new Function2() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$addSelected$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FileLibraryScreenKt$FileLibraryScreen$addSelected$1.invokeSuspend$lambda$1(mutableState, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                }
            };
            this.label = 1;
            obj = function6.invoke(context, chatViewModel, str, arrayList, function2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        LibraryBatchOutcome libraryBatchOutcome = (LibraryBatchOutcome) obj;
        FileLibraryScreenKt.FileLibraryScreen$lambda$65(this.$working$delegate, false);
        if (!libraryBatchOutcome.getUnavailable()) {
            if (libraryBatchOutcome.getFailed().isEmpty() && libraryBatchOutcome.getOverLimit() == 0 && libraryBatchOutcome.getAccepted() > 0) {
                FileLibraryScreenKt.FileLibraryScreen$exitSelection(this.$selecting$delegate, this.$selectedList$delegate);
                if (!this.$onAdded.invoke(this.$targetId).booleanValue()) {
                    FileLibraryScreenKt.FileLibraryScreen$lambda$77(this.$savedElsewhere$delegate, true);
                }
            } else {
                this.$batchResult$delegate.setValue(new LibraryBatchResult(libraryBatchOutcome, this.$targetId));
            }
            return Unit.INSTANCE;
        }
        this.$error$delegate.setValue(Boxing.boxInt(R.string.file_library_target_unavailable));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(MutableState mutableState, int i, int i2) {
        mutableState.setValue(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)));
        return Unit.INSTANCE;
    }
}
