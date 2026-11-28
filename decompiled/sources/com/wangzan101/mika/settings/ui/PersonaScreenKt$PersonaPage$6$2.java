package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.theme.MikaColors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: PersonaScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class PersonaScreenKt$PersonaPage$6$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ Function0<Unit> $go;
    final /* synthetic */ MutableState<Function0<Unit>> $leaving$delegate;

    PersonaScreenKt$PersonaPage$6$2(Function0<Unit> function0, MutableState<Function0<Unit>> mutableState, MikaColors mikaColors) {
        this.$go = function0;
        this.$leaving$delegate = mutableState;
        this.$c = mikaColors;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function0 function0, MutableState mutableState) {
        mutableState.setValue(null);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1155368991, i, -1, "com.wangzan101.mika.settings.ui.PersonaPage.<anonymous>.<anonymous> (PersonaScreen.kt:211)");
        }
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$go);
        final Function0<Unit> function0 = this.$go;
        final MutableState<Function0<Unit>> mutableState = this.$leaving$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$6$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PersonaScreenKt$PersonaPage$6$2.invoke$lambda$1$lambda$0(function0, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "persona-discard");
        final MikaColors mikaColors = this.$c;
        ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1278118626, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.PersonaScreenKt$PersonaPage$6$2.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                invoke(rowScope, composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(RowScope TextButton, Composer composer2, int i2) {
                Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                    composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1278118626, i2, -1, "com.wangzan101.mika.settings.ui.PersonaPage.<anonymous>.<anonymous>.<anonymous> (PersonaScreen.kt:212)");
                }
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.teach_discard, composer2, 0), (Modifier) null, mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }, composer, 54), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
