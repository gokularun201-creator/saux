package com.wangzan101.mika.settings.ui.models;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.ValueTone;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelsProviderDetail.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ModelsProviderDetailKt$ProviderDetailContent$1$4$1$1 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ ProviderDetailActions $actions;
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ int $i;
    final /* synthetic */ String $k;
    final /* synthetic */ List<String> $keys;

    ModelsProviderDetailKt$ProviderDetailContent$1$4$1$1(List<String> list, MikaColors mikaColors, ProviderDetailActions providerDetailActions, String str, int i) {
        this.$keys = list;
        this.$c = mikaColors;
        this.$actions = providerDetailActions;
        this.$k = str;
        this.$i = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope ListRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2142139408, i, -1, "com.wangzan101.mika.settings.ui.models.ProviderDetailContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModelsProviderDetail.kt:170)");
        }
        RowsKt.RowValue("Active", ValueTone.Ok, composer, 54, 0);
        if (this.$keys.size() > 1) {
            long bad = this.$c.getBad();
            TextStyle caption = MikaType.INSTANCE.getCaption();
            Modifier.Companion companion = Modifier.INSTANCE;
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$actions) | composer.changed(this.$k);
            final ProviderDetailActions providerDetailActions = this.$actions;
            final String str = this.$k;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelsProviderDetailKt$ProviderDetailContent$1$4$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ModelsProviderDetailKt$ProviderDetailContent$1$4$1$1.invoke$lambda$1$lambda$0(providerDetailActions, str);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            float f = 2;
            TextKt.m2375Text4IGK_g("Remove", TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(ClickableKt.m271clickableXHw0xAI$default(companion, false, null, null, (Function0) objRememberedValue, 7, null), Dp.m6302constructorimpl(12), Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), 4, null), "remove-key-" + this.$i), bad, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption, composer, 6, 1572864, 65528);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ProviderDetailActions providerDetailActions, String str) {
        providerDetailActions.getRemoveKey().invoke(str);
        return Unit.INSTANCE;
    }
}
