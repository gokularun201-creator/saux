package com.wangzan101.mika.ui;

import com.wangzan101.mika.chat.ui.ChatViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MainActivityKt$MikaRoot$12$2$1$page$1$2$vm$1$1$1 extends FunctionReferenceImpl implements Function1<List<? extends String>, List<? extends String>> {
    MainActivityKt$MikaRoot$12$2$1$page$1$2$vm$1$1$1(Object obj) {
        super(1, obj, ChatViewModel.class, "usedMemoryTexts", "usedMemoryTexts(Ljava/util/List;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends String> invoke(List<? extends String> list) {
        return invoke2((List<String>) list);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final List<String> invoke2(List<String> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((ChatViewModel) this.receiver).usedMemoryTexts(p0);
    }
}
