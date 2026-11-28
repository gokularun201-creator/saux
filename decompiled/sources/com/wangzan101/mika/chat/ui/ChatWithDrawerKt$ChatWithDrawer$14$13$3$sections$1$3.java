package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatWithDrawer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ChatWithDrawerKt$ChatWithDrawer$14$13$3$sections$1$3 extends FunctionReferenceImpl implements Function1<String, String> {
    ChatWithDrawerKt$ChatWithDrawer$14$13$3$sections$1$3(Object obj) {
        super(1, obj, ChatViewModel.class, "runningGoal", "runningGoal(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((ChatViewModel) this.receiver).runningGoal(p0);
    }
}
