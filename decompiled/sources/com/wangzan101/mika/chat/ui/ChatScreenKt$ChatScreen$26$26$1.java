package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ChatScreenKt$ChatScreen$26$26$1 extends FunctionReferenceImpl implements Function1<PendingAttachment, Boolean> {
    ChatScreenKt$ChatScreen$26$26$1(Object obj) {
        super(1, obj, ChatViewModel.class, "toggleAttachment", "toggleAttachment(Lcom/wangzan101/mika/chat/ui/PendingAttachment;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(PendingAttachment p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((ChatViewModel) this.receiver).toggleAttachment(p0));
    }
}
