package com.wangzan101.mika.chat.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatBranchOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ChatBranchOps$branchBefore$targetId$1 extends FunctionReferenceImpl implements Function3<List<? extends Exchange>, Integer, Boolean, Boolean> {
    public static final ChatBranchOps$branchBefore$targetId$1 INSTANCE = new ChatBranchOps$branchBefore$targetId$1();

    ChatBranchOps$branchBefore$targetId$1() {
        super(3, ChatBranchKt.class, "canRetryAt", "canRetryAt(Ljava/util/List;IZ)Z", 1);
    }

    public final Boolean invoke(List<Exchange> p0, int i, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(ChatBranchKt.canRetryAt(p0, i, z));
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Boolean invoke(List<? extends Exchange> list, Integer num, Boolean bool) {
        return invoke((List<Exchange>) list, num.intValue(), bool.booleanValue());
    }
}
