package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/ui/GroundingCopy;", "", "<init>", "()V", "GROUP", "", "getGROUP", "()Ljava/lang/String;", "TITLE", "getTITLE", "subtitle", ProviderStore.USE_MODEL, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GroundingCopy {
    public static final int $stable = 0;
    public static final GroundingCopy INSTANCE = new GroundingCopy();

    private GroundingCopy() {
    }

    public final String getGROUP() {
        return UiTextKt.tr(R.string.cap_vision, new Object[0]);
    }

    public final String getTITLE() {
        return UiTextKt.tr(R.string.dev_grounding, new Object[0]);
    }

    public final String subtitle(String model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return UiTextKt.tr(R.string.dev_grounding_sub, model);
    }
}
