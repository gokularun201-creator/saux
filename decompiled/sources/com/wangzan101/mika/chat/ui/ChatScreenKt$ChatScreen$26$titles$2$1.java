package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.ProduceStateScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatScreenKt$ChatScreen$26$titles$2$1", f = "ChatScreen.kt", i = {}, l = {671}, m = "invokeSuspend", n = {}, s = {})
final class ChatScreenKt$ChatScreen$26$titles$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Map<String, ? extends String>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<DeskTaskItem> $items;
    final /* synthetic */ ChatViewModel $vm;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatScreenKt$ChatScreen$26$titles$2$1(ChatViewModel chatViewModel, List<DeskTaskItem> list, Continuation<? super ChatScreenKt$ChatScreen$26$titles$2$1> continuation) {
        super(2, continuation);
        this.$vm = chatViewModel;
        this.$items = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatScreenKt$ChatScreen$26$titles$2$1 chatScreenKt$ChatScreen$26$titles$2$1 = new ChatScreenKt$ChatScreen$26$titles$2$1(this.$vm, this.$items, continuation);
        chatScreenKt$ChatScreen$26$titles$2$1.L$0 = obj;
        return chatScreenKt$ChatScreen$26$titles$2$1;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProduceStateScope<Map<String, String>> produceStateScope, Continuation<? super Unit> continuation) {
        return ((ChatScreenKt$ChatScreen$26$titles$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProduceStateScope<Map<String, ? extends String>> produceStateScope, Continuation<? super Unit> continuation) {
        return invoke2((ProduceStateScope<Map<String, String>>) produceStateScope, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProduceStateScope produceStateScope2 = (ProduceStateScope) this.L$0;
            ChatViewModel chatViewModel = this.$vm;
            List<DeskTaskItem> list = this.$items;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((DeskTaskItem) it.next()).getTaskId());
            }
            this.L$0 = produceStateScope2;
            this.label = 1;
            Object objDeskTaskTitles = chatViewModel.deskTaskTitles(arrayList, this);
            if (objDeskTaskTitles == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objDeskTaskTitles;
            produceStateScope = produceStateScope2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            produceStateScope = (ProduceStateScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        produceStateScope.setValue(obj);
        return Unit.INSTANCE;
    }
}
