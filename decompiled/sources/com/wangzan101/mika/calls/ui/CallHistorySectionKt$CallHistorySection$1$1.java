package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.CallRecord;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallHistorySection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistorySection$1$1", f = "CallHistorySection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CallHistorySectionKt$CallHistorySection$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $expanded$delegate;
    final /* synthetic */ MutableState<HistoryFilter> $filter$delegate;
    final /* synthetic */ String $focusRecordId;
    final /* synthetic */ List<CallRecord> $history;
    final /* synthetic */ MutableState<String> $query$delegate;
    final /* synthetic */ MutableState<Boolean> $showAll$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallHistorySectionKt$CallHistorySection$1$1(String str, List<CallRecord> list, MutableState<HistoryFilter> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, Continuation<? super CallHistorySectionKt$CallHistorySection$1$1> continuation) {
        super(2, continuation);
        this.$focusRecordId = str;
        this.$history = list;
        this.$filter$delegate = mutableState;
        this.$query$delegate = mutableState2;
        this.$showAll$delegate = mutableState3;
        this.$expanded$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallHistorySectionKt$CallHistorySection$1$1(this.$focusRecordId, this.$history, this.$filter$delegate, this.$query$delegate, this.$showAll$delegate, this.$expanded$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallHistorySectionKt$CallHistorySection$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$focusRecordId;
        if (str != null) {
            List<CallRecord> list = this.$history;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((CallRecord) it.next()).getId(), str)) {
                        CallHistorySectionKt.CallHistorySection$lambda$3(this.$filter$delegate, HistoryFilter.ALL);
                        this.$query$delegate.setValue("");
                        CallHistorySectionKt.CallHistorySection$lambda$11(this.$showAll$delegate, true);
                        CallHistorySectionKt.CallHistorySection$lambda$15(this.$expanded$delegate, this.$focusRecordId);
                        break;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
