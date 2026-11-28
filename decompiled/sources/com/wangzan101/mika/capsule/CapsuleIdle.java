package com.wangzan101.mika.capsule;

import com.wangzan101.mika.chat.CurrentChat;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleIdle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleIdle;", "", "<init>", "()V", "chat", "Lcom/wangzan101/mika/capsule/CardView$Chat;", "current", "Lcom/wangzan101/mika/chat/CurrentChat;", "recent", TerminalActivity.EXTRA_TITLE, "Lkotlin/Function1;", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleIdle {
    public static final int $stable = 0;
    public static final CapsuleIdle INSTANCE = new CapsuleIdle();

    private CapsuleIdle() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardView.Chat chat$default(CapsuleIdle capsuleIdle, CurrentChat currentChat, CardView.Chat chat, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleIdle.chat.1
                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return null;
                }
            };
        }
        return capsuleIdle.chat(currentChat, chat, function1);
    }

    public final CardView.Chat chat(CurrentChat current, CardView.Chat recent, Function1<? super String, String> title) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (current == null) {
            return recent == null ? new CardView.Chat(null, null, null, null, false, false, 62, null) : recent;
        }
        if (Intrinsics.areEqual(current, CurrentChat.Fresh.INSTANCE)) {
            return new CardView.Chat(null, null, null, null, true, false, 46, null);
        }
        if (!(current instanceof CurrentChat.Open)) {
            throw new NoWhenBranchMatchedException();
        }
        CurrentChat.Open open = (CurrentChat.Open) current;
        return new CardView.Chat(open.getId(), null, null, title.invoke(open.getId()), false, true, 22, null);
    }
}
