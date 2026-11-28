package com.wangzan101.mika.settings.ui.models;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: ModelSetupSignInOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ModelSetupSignInOpsKt$signInWithChatGpt$2$1$session$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    ModelSetupSignInOpsKt$signInWithChatGpt$2$1$session$2(Object obj) {
        super(1, obj, SignInBrowser.class, AbstractCircuitBreaker.PROPERTY_NAME, "open(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((SignInBrowser) this.receiver).open(p0);
    }
}
