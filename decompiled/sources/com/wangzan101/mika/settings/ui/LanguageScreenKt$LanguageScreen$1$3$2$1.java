package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.SkinSpec;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LanguageScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class LanguageScreenKt$LanguageScreen$1$3$2$1 extends FunctionReferenceImpl implements Function1<SkinSpec, Unit> {
    LanguageScreenKt$LanguageScreen$1$3$2$1(Object obj) {
        super(1, obj, FeatureFlags.class, "setSkin", "setSkin(Lcom/wangzan101/mika/settings/SkinSpec;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SkinSpec skinSpec) {
        invoke2(skinSpec);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SkinSpec p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((FeatureFlags) this.receiver).setSkin(p0);
    }
}
