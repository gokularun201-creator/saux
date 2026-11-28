package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelEndpoint;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ProviderStore$modelFactory$1 extends FunctionReferenceImpl implements Function4<ProviderConfig, String, ModelEndpoint, ClientSetup, ChatModel> {
    ProviderStore$modelFactory$1(Object obj) {
        super(4, obj, ProviderModelFactoryKt.class, "buildModel", "buildModel(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/settings/ProviderConfig;Ljava/lang/String;Lcom/wangzan101/mika/core/model/ModelEndpoint;Lcom/wangzan101/mika/settings/ClientSetup;)Lcom/wangzan101/mika/core/model/ChatModel;", 1);
    }

    @Override // kotlin.jvm.functions.Function4
    public final ChatModel invoke(ProviderConfig p0, String str, ModelEndpoint modelEndpoint, ClientSetup p3) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p3, "p3");
        return ProviderModelFactoryKt.buildModel((ProviderStore) this.receiver, p0, str, modelEndpoint, p3);
    }
}
