package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ConversationSummary;
import com.wangzan101.mika.i18n.UiTextKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\bH\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/chat/ConversationSummary;", "saved", "", "", "Lcom/wangzan101/mika/chat/ui/ComposerDraft;", "current", "Lcom/wangzan101/mika/chat/ui/ChatUi;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$draftConversations$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatViewModel$draftConversations$1 extends SuspendLambda implements Function3<Map<String, ? extends ComposerDraft>, ChatUi, Continuation<? super List<? extends ConversationSummary>>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$draftConversations$1(ChatViewModel chatViewModel, Continuation<? super ChatViewModel$draftConversations$1> continuation) {
        super(3, continuation);
        this.this$0 = chatViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Map<String, ? extends ComposerDraft> map, ChatUi chatUi, Continuation<? super List<? extends ConversationSummary>> continuation) {
        return invoke2((Map<String, ComposerDraft>) map, chatUi, (Continuation<? super List<ConversationSummary>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Map<String, ComposerDraft> map, ChatUi chatUi, Continuation<? super List<ConversationSummary>> continuation) {
        ChatViewModel$draftConversations$1 chatViewModel$draftConversations$1 = new ChatViewModel$draftConversations$1(this.this$0, continuation);
        chatViewModel$draftConversations$1.L$0 = map;
        chatViewModel$draftConversations$1.L$1 = chatUi;
        return chatViewModel$draftConversations$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Map map = (Map) this.L$0;
        ChatUi chatUi = (ChatUi) this.L$1;
        String conversationId = chatUi.getConversationId();
        Map mapPlus = MapsKt.plus(map, MapsKt.toMap(CollectionsKt.listOfNotNull(conversationId != null ? TuplesKt.to(conversationId, ChatUiStateKt.draft(chatUi)) : null)));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapPlus.entrySet()) {
            if (((ComposerDraft) entry.getValue()).getHasContent()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        ChatViewModel chatViewModel = this.this$0;
        ArrayList arrayList = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            String str = (String) entry2.getKey();
            ComposerDraft composerDraft = (ComposerDraft) entry2.getValue();
            String strPlainTitle = ChatCopy.INSTANCE.plainTitle(composerDraft.getInput());
            if (StringsKt.isBlank(strPlainTitle)) {
                strPlainTitle = null;
            }
            if (strPlainTitle == null) {
                PendingAttachment pendingAttachment = (PendingAttachment) CollectionsKt.firstOrNull((List) composerDraft.getAttachments());
                strPlainTitle = pendingAttachment != null ? pendingAttachment.getName() : null;
                if (strPlainTitle == null) {
                    strPlainTitle = UiTextKt.tr(R.string.chat_new, new Object[0]);
                }
            }
            String str2 = strPlainTitle;
            String strProjectFor = chatViewModel.getSession().projectFor(str);
            arrayList.add(new ConversationSummary(str, str2, 0L, null, null, null, null, null, strProjectFor == null ? composerDraft.getProjectId() : strProjectFor, 0, 760, null));
        }
        return arrayList;
    }
}
