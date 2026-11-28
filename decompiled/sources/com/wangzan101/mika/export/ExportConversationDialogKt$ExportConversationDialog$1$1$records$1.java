package com.wangzan101.mika.export;

import android.content.Context;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.core.agent.Turn;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ExportConversationDialog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00010\u00020\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/agent/Turn;", "Lcom/wangzan101/mika/chat/SharedFile;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$1$1$records$1", f = "ExportConversationDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ExportConversationDialogKt$ExportConversationDialog$1$1$records$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Pair<? extends Turn, ? extends List<? extends SharedFile>>>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $conversationId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ExportConversationDialogKt$ExportConversationDialog$1$1$records$1(Context context, String str, Continuation<? super ExportConversationDialogKt$ExportConversationDialog$1$1$records$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$conversationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExportConversationDialogKt$ExportConversationDialog$1$1$records$1(this.$context, this.$conversationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Pair<? extends Turn, ? extends List<? extends SharedFile>>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<? extends Pair<Turn, ? extends List<SharedFile>>>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<? extends Pair<Turn, ? extends List<SharedFile>>>> continuation) {
        return ((ExportConversationDialogKt$ExportConversationDialog$1$1$records$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return ConversationStore.INSTANCE.shared(this.$context).records(this.$conversationId);
    }
}
