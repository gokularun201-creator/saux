package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ChatScreenKt$ChatScreen$26$1$3$1$4 extends FunctionReferenceImpl implements Function1<String, Unit> {
    ChatScreenKt$ChatScreen$26$1$3$1$4(Object obj) {
        super(1, obj, ChatViewModel.class, "cancelDeskTask", "cancelDeskTask(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ChatViewModel) this.receiver).cancelDeskTask(p0);
    }
}
