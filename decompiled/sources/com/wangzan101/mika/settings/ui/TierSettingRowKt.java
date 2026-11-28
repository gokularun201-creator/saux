package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaIcons;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: TierSettingRow.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\u001aU\u0010\u0000\u001a\u00020\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\nH\u0001¢\u0006\u0002\u0010\u000b¨\u0006\f²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002"}, d2 = {"TierSettingRow", "", TerminalActivity.EXTRA_TITLE, "", "description", "tiers", "", "label", "current", "onPick", "Lkotlin/Function1;", "(IILjava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_release", "editing", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TierSettingRowKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TierSettingRow$lambda$7(int i, int i2, List list, int i3, int i4, Function1 function1, int i5, Composer composer, int i6) {
        TierSettingRow(i, i2, list, i3, i4, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i5 | 1));
        return Unit.INSTANCE;
    }

    public static final void TierSettingRow(final int i, final int i2, final List<Integer> tiers, final int i3, final int i4, final Function1<? super Integer, Unit> onPick, Composer composer, final int i5) {
        int i6;
        Composer composer2;
        Intrinsics.checkNotNullParameter(tiers, "tiers");
        Intrinsics.checkNotNullParameter(onPick, "onPick");
        Composer composerStartRestartGroup = composer.startRestartGroup(262045455);
        if ((i5 & 6) == 0) {
            i6 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(tiers) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= composerStartRestartGroup.changed(i3) ? 2048 : 1024;
        }
        if ((i5 & CpioConstants.C_ISBLK) == 0) {
            i6 |= composerStartRestartGroup.changed(i4) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(onPick) ? 131072 : 65536;
        }
        if ((74899 & i6) != 74898 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(262045455, i6, -1, "com.wangzan101.mika.settings.ui.TierSettingRow (TierSettingRow.kt:34)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            ImageVector clock = MikaIcons.INSTANCE.getClock();
            String strStringResource = StringResources_androidKt.stringResource(i, composerStartRestartGroup, i6 & 14);
            composerStartRestartGroup.startReplaceGroup(5004770);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.TierSettingRowKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TierSettingRowKt.TierSettingRow$lambda$4$lambda$3(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(clock, strStringResource, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableLambdaKt.rememberComposableLambda(735089166, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.TierSettingRowKt.TierSettingRow.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                    invoke(rowScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer3, int i7) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i7 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(735089166, i7, -1, "com.wangzan101.mika.settings.ui.TierSettingRow.<anonymous> (TierSettingRow.kt:37)");
                    }
                    RowsKt.RowValue(UiTextKt.trPlural(i3, i4, new Object[0]), null, composer3, 0, 2);
                    RowsKt.RowChevron(composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306374, 3072, 7676);
            if (TierSettingRow$lambda$1(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.TierSettingRowKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TierSettingRowKt.TierSettingRow$lambda$6$lambda$5(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                DialogKt.MikaDialog((Function0) objRememberedValue3, null, ComposableLambdaKt.rememberComposableLambda(-2031148589, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.TierSettingRowKt.TierSettingRow.4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i7) {
                        if ((i7 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2031148589, i7, -1, "com.wangzan101.mika.settings.ui.TierSettingRow.<anonymous> (TierSettingRow.kt:42)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(i, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-2109138860, true, new AnonymousClass5(i2, tiers, i3, i4, onPick, mutableState), composer2, 54), ComposableSingletons$TierSettingRowKt.INSTANCE.getLambda$2107838165$app_release(), ComposableLambdaKt.rememberComposableLambda(2029847894, true, new AnonymousClass6(mutableState), composer2, 54), null, composer2, 224646, 66);
            } else {
                composer2 = composerStartRestartGroup;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.TierSettingRowKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TierSettingRowKt.TierSettingRow$lambda$7(i, i2, tiers, i3, i4, onPick, i5, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean TierSettingRow$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TierSettingRow$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TierSettingRow$lambda$4$lambda$3(MutableState mutableState) {
        TierSettingRow$lambda$2(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TierSettingRow$lambda$6$lambda$5(MutableState mutableState) {
        TierSettingRow$lambda$2(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.TierSettingRowKt$TierSettingRow$5, reason: invalid class name */
    /* JADX INFO: compiled from: TierSettingRow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ int $current;
        final /* synthetic */ int $description;
        final /* synthetic */ MutableState<Boolean> $editing$delegate;
        final /* synthetic */ int $label;
        final /* synthetic */ Function1<Integer, Unit> $onPick;
        final /* synthetic */ List<Integer> $tiers;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(int i, List<Integer> list, int i2, int i3, Function1<? super Integer, Unit> function1, MutableState<Boolean> mutableState) {
            this.$description = i;
            this.$tiers = list;
            this.$label = i2;
            this.$current = i3;
            this.$onPick = function1;
            this.$editing$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(Function1 function1, int i, MutableState mutableState) {
            function1.invoke(Integer.valueOf(i));
            TierSettingRowKt.TierSettingRow$lambda$2(mutableState, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            final MutableState<Boolean> mutableState;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2109138860, i, -1, "com.wangzan101.mika.settings.ui.TierSettingRow.<anonymous> (TierSettingRow.kt:44)");
            }
            int i2 = this.$description;
            List<Integer> list = this.$tiers;
            int i3 = this.$label;
            int i4 = this.$current;
            Function1<Integer, Unit> function1 = this.$onPick;
            MutableState<Boolean> mutableState2 = this.$editing$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            MutableState<Boolean> mutableState3 = mutableState2;
            Function1<Integer, Unit> function2 = function1;
            int i5 = i4;
            int i6 = i3;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(i2, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(8), 7, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
            composer.startReplaceGroup(1615171304);
            int i7 = 0;
            for (Object obj : list) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final int iIntValue = ((Number) obj).intValue();
                int i9 = i6;
                String strTrPlural = UiTextKt.trPlural(i9, iIntValue, new Object[0]);
                int i10 = i5;
                boolean z = i10 == iIntValue;
                composer.startReplaceGroup(-1746271574);
                final Function1<Integer, Unit> function3 = function2;
                boolean zChanged = composer.changed(function3) | composer.changed(iIntValue);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState3;
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.TierSettingRowKt$TierSettingRow$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TierSettingRowKt.AnonymousClass5.invoke$lambda$3$lambda$2$lambda$1$lambda$0(function3, iIntValue, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                } else {
                    mutableState = mutableState3;
                }
                Function0 function0 = (Function0) objRememberedValue;
                composer.endReplaceGroup();
                RowsKt.RadioRow(strTrPlural, z, function0, null, i7 == 0, false, null, null, null, null, null, composer, 0, 0, 2024);
                i7 = i8;
                mutableState3 = mutableState;
                function2 = function3;
                i5 = i10;
                i6 = i9;
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.TierSettingRowKt$TierSettingRow$6, reason: invalid class name */
    /* JADX INFO: compiled from: TierSettingRow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $editing$delegate;

        AnonymousClass6(MutableState<Boolean> mutableState) {
            this.$editing$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            TierSettingRowKt.TierSettingRow$lambda$2(mutableState, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2029847894, i, -1, "com.wangzan101.mika.settings.ui.TierSettingRow.<anonymous> (TierSettingRow.kt:52)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$editing$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.TierSettingRowKt$TierSettingRow$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TierSettingRowKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$TierSettingRowKt.INSTANCE.m8516getLambda$216107693$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }
}
