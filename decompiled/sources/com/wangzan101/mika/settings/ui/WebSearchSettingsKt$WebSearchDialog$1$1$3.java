package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.core.search.WebSearchProvider;
import com.wangzan101.mika.settings.GroundingStatus;
import com.wangzan101.mika.ui.components.ControlsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebSearchSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class WebSearchSettingsKt$WebSearchDialog$1$1$3 implements Function3<FlowRowScope, Composer, Integer, Unit> {
    final /* synthetic */ GroundingStatus $grounding;
    final /* synthetic */ MutableState<WebSearchProvider> $provider$delegate;
    final /* synthetic */ MutableState<Boolean> $tried$delegate;

    WebSearchSettingsKt$WebSearchDialog$1$1$3(GroundingStatus groundingStatus, MutableState<WebSearchProvider> mutableState, MutableState<Boolean> mutableState2) {
        this.$grounding = groundingStatus;
        this.$provider$delegate = mutableState;
        this.$tried$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
        invoke(flowRowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(boolean z, WebSearchProvider webSearchProvider, MutableState mutableState, MutableState mutableState2) {
        if (z) {
            WebSearchSettingsKt.WebSearchDialog$lambda$5(mutableState, webSearchProvider);
            WebSearchSettingsKt.WebSearchDialog$lambda$10(mutableState2, false);
        }
        return Unit.INSTANCE;
    }

    public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1122395715, i, -1, "com.wangzan101.mika.settings.ui.WebSearchDialog.<anonymous>.<anonymous>.<anonymous> (WebSearchSettings.kt:199)");
        }
        EnumEntries<WebSearchProvider> entries = WebSearchProvider.getEntries();
        GroundingStatus groundingStatus = this.$grounding;
        final MutableState<WebSearchProvider> mutableState = this.$provider$delegate;
        final MutableState<Boolean> mutableState2 = this.$tried$delegate;
        Iterator<WebSearchProvider> it = entries.iterator();
        while (it.hasNext()) {
            final WebSearchProvider next = it.next();
            final boolean z = next != WebSearchProvider.Google || groundingStatus.getAvailable();
            String strName = WebSearchCopy.INSTANCE.name(next);
            boolean z2 = next == WebSearchSettingsKt.WebSearchDialog$lambda$4(mutableState);
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(z) | composer.changed(mutableState) | composer.changed(next.ordinal()) | composer.changed(mutableState2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.WebSearchSettingsKt$WebSearchDialog$1$1$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WebSearchSettingsKt$WebSearchDialog$1$1$3.invoke$lambda$2$lambda$1$lambda$0(z, next, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.SelectChip(strName, z2, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "web-search-provider-" + next.getWire()), false, z, composer, 0, 16);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
