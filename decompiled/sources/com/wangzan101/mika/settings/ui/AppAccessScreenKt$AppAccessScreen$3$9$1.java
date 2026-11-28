package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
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
import com.wangzan101.mika.core.device.access.AppClassification;
import com.wangzan101.mika.settings.AppAccessStore;
import com.wangzan101.mika.ui.components.RowsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: AppAccessScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class AppAccessScreenKt$AppAccessScreen$3$9$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $editing$delegate;
    final /* synthetic */ MutableState<Failure> $failure$delegate;
    final /* synthetic */ List<Pair<String, String>> $rows;
    final /* synthetic */ State<AppAccessState> $state$delegate;
    final /* synthetic */ AppAccessStore $store;

    AppAccessScreenKt$AppAccessScreen$3$9$1(List<Pair<String, String>> list, AppAccessStore appAccessStore, State<AppAccessState> state, MutableState<String> mutableState, MutableState<Failure> mutableState2) {
        this.$rows = list;
        this.$store = appAccessStore;
        this.$state$delegate = state;
        this.$editing$delegate = mutableState;
        this.$failure$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$2$lambda$1(String str, MutableState mutableState) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5$lambda$4(final AppAccessStore appAccessStore, final String str, MutableState mutableState) {
        AppAccessScreenKt.AppAccessScreen$save(mutableState, new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$3$9$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AppAccessScreenKt$AppAccessScreen$3$9$1.invoke$lambda$6$lambda$5$lambda$4$lambda$3(appAccessStore, str);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3(AppAccessStore appAccessStore, String str) {
        appAccessStore.setShareAllowed(str, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        String strStringResource;
        final MutableState<Failure> mutableState;
        final AppAccessStore appAccessStore;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-981142357, i, -1, "com.wangzan101.mika.settings.ui.AppAccessScreen.<anonymous>.<anonymous>.<anonymous> (AppAccessScreen.kt:165)");
        }
        List<Pair<String, String>> list = this.$rows;
        AppAccessStore appAccessStore2 = this.$store;
        State<AppAccessState> state = this.$state$delegate;
        final MutableState<String> mutableState2 = this.$editing$delegate;
        MutableState<Failure> mutableState3 = this.$failure$delegate;
        int i2 = 0;
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            final String str = (String) pair.component1();
            final String str2 = (String) pair.component2();
            AppClassification appClassification = AppAccessScreenKt.AppAccessScreen$lambda$0(state).getClassifications().get(str);
            composer2.startReplaceGroup(2015006345);
            String str3 = null;
            if (appClassification == null) {
                strStringResource = str3;
            } else if (appClassification.getManual()) {
                strStringResource = StringResources_androidKt.stringResource(R.string.appaccess_category_manual, composer2, i2);
            } else {
                String reason = appClassification.getReason();
                str3 = StringsKt.isBlank(reason) ? null : reason;
                strStringResource = str3;
            }
            composer.endReplaceGroup();
            int i5 = i3 == 0 ? 1 : i2;
            composer2.startReplaceGroup(-1633490746);
            boolean zChanged = composer2.changed(str);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$3$9$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AppAccessScreenKt$AppAccessScreen$3$9$1.invoke$lambda$6$lambda$2$lambda$1(str, mutableState2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            MutableState<Failure> mutableState4 = mutableState3;
            MutableState<String> mutableState5 = mutableState2;
            int i6 = i2;
            State<AppAccessState> state2 = state;
            AppAccessStore appAccessStore3 = appAccessStore2;
            RowsKt.m9161ListRowkE2Emc(null, str2, str, i5, 0L, null, null, strStringResource, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-89864601, true, new AppAccessScreenKt$AppAccessScreen$3$9$1$1$2(str, appAccessStore2, state, mutableState3), composer2, 54), composer, 6, 3072, 7536);
            composer.startReplaceGroup(2015029545);
            if (AppAccessScreenKt.AppAccessScreen$lambda$0(state2).getShareAllowed().contains(str)) {
                composer.startReplaceGroup(-1746271574);
                appAccessStore = appAccessStore3;
                boolean zChangedInstance = composer.changedInstance(appAccessStore) | composer.changed(str);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState4;
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$3$9$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppAccessScreenKt$AppAccessScreen$3$9$1.invoke$lambda$6$lambda$5$lambda$4(appAccessStore, str, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                } else {
                    mutableState = mutableState4;
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue2, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(2065588288, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$3$9$1$1$4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                        invoke(rowScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TextButton, Composer composer3, int i7) {
                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                        if ((i7 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2065588288, i7, -1, "com.wangzan101.mika.settings.ui.AppAccessScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppAccessScreen.kt:178)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_revoke_share, new Object[]{str2}, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            } else {
                mutableState = mutableState4;
                appAccessStore = appAccessStore3;
            }
            composer.endReplaceGroup();
            composer2 = composer;
            appAccessStore2 = appAccessStore;
            mutableState3 = mutableState;
            i3 = i4;
            mutableState2 = mutableState5;
            i2 = i6;
            state = state2;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
