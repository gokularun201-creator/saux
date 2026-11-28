package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.device.access.AppAccessState;
import com.wangzan101.mika.settings.AppAccessStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppAccessScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class AppAccessScreenKt$AppAccessScreen$3$9$1$1$2 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Failure> $failure$delegate;
    final /* synthetic */ String $pkg;
    final /* synthetic */ State<AppAccessState> $state$delegate;
    final /* synthetic */ AppAccessStore $store;

    AppAccessScreenKt$AppAccessScreen$3$9$1$1$2(String str, AppAccessStore appAccessStore, State<AppAccessState> state, MutableState<Failure> mutableState) {
        this.$pkg = str;
        this.$store = appAccessStore;
        this.$state$delegate = state;
        this.$failure$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(final AppAccessStore appAccessStore, final String str, MutableState mutableState, final boolean z) {
        AppAccessScreenKt.AppAccessScreen$save(mutableState, new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$3$9$1$1$2$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AppAccessScreenKt$AppAccessScreen$3$9$1$1$2.invoke$lambda$2$lambda$1$lambda$0(appAccessStore, str, z);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(AppAccessStore appAccessStore, String str, boolean z) {
        appAccessStore.setBlocked(str, !z);
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope ListRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-89864601, i, -1, "com.wangzan101.mika.settings.ui.AppAccessScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppAccessScreen.kt:173)");
        }
        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(AppAccessScreenKt.AppAccessScreen$lambda$0(this.$state$delegate).getBlocked().contains(this.$pkg) ? R.string.appaccess_blocked : R.string.appaccess_allowed, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
        boolean z = !AppAccessScreenKt.AppAccessScreen$lambda$0(this.$state$delegate).getBlocked().contains(this.$pkg);
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance = composer.changedInstance(this.$store) | composer.changed(this.$pkg);
        final AppAccessStore appAccessStore = this.$store;
        final String str = this.$pkg;
        final MutableState<Failure> mutableState = this.$failure$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$3$9$1$1$2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppAccessScreenKt$AppAccessScreen$3$9$1$1$2.invoke$lambda$2$lambda$1(appAccessStore, str, mutableState, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        SwitchKt.Switch(z, (Function1) objRememberedValue, null, null, false, null, null, composer, 0, 124);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
