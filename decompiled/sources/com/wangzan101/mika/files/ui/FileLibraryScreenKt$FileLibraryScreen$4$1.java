package com.wangzan101.mika.files.ui;

import androidx.compose.runtime.MutableIntState;
import com.wangzan101.mika.chat.ConversationStore;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$4$1", f = "FileLibraryScreen.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
final class FileLibraryScreenKt$FileLibraryScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableIntState $revision$delegate;
    final /* synthetic */ ConversationStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileLibraryScreenKt$FileLibraryScreen$4$1(ConversationStore conversationStore, MutableIntState mutableIntState, Continuation<? super FileLibraryScreenKt$FileLibraryScreen$4$1> continuation) {
        super(2, continuation);
        this.$store = conversationStore;
        this.$revision$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileLibraryScreenKt$FileLibraryScreen$4$1(this.$store, this.$revision$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FileLibraryScreenKt$FileLibraryScreen$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SharedFlow<String> changes = this.$store.getChanges();
            final MutableIntState mutableIntState = this.$revision$delegate;
            this.label = 1;
            if (changes.collect(new FlowCollector() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$4$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((String) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(String str, Continuation<? super Unit> continuation) {
                    FileLibraryScreenKt.FileLibraryScreen$lambda$20(mutableIntState, FileLibraryScreenKt.FileLibraryScreen$lambda$19(mutableIntState) + 1);
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
