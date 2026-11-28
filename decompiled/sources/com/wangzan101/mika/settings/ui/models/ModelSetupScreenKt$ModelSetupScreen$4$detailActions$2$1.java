package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.voice.model.VoiceModelRef;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ModelSetupScreenKt$ModelSetupScreen$4$detailActions$2$1 extends FunctionReferenceImpl implements Function1<String, List<? extends VoiceModelRef>> {
    ModelSetupScreenKt$ModelSetupScreen$4$detailActions$2$1(Object obj) {
        super(1, obj, ModelSetupProviderOpsKt.class, "providerVoiceUsage", "providerVoiceUsage(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Ljava/lang/String;)Ljava/util/List;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final List<VoiceModelRef> invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ModelSetupProviderOpsKt.providerVoiceUsage((ModelSetupViewModel) this.receiver, p0);
    }
}
