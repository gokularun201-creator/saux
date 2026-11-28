package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.settings.ProviderAccountsKt;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelSetupSignInOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ModelSetupSignInOpsKt$signInWithChatGpt$2$1$session$3 extends FunctionReferenceImpl implements Function1<String, Unit> {
    ModelSetupSignInOpsKt$signInWithChatGpt$2$1$session$3(Object obj) {
        super(1, obj, ProviderAccountsKt.class, "rememberChatGptClient", "rememberChatGptClient(Lcom/wangzan101/mika/settings/ProviderStore;Ljava/lang/String;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ProviderAccountsKt.rememberChatGptClient((ProviderStore) this.receiver, p0);
    }
}
