package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.core.model.oauth.DeviceChallenge;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelSetupSignInOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ModelSetupSignInOpsKt$connectXai$session$2 extends FunctionReferenceImpl implements Function1<DeviceChallenge, Unit> {
    ModelSetupSignInOpsKt$connectXai$session$2(Object obj) {
        super(1, obj, ModelSetupSignInOpsKt.class, "publishDevice", "publishDevice(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Lcom/wangzan101/mika/core/model/oauth/DeviceChallenge;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DeviceChallenge deviceChallenge) {
        invoke2(deviceChallenge);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(DeviceChallenge p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ModelSetupSignInOpsKt.publishDevice((ModelSetupViewModel) this.receiver, p0);
    }
}
