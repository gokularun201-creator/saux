package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.browser.ui.WebSitesSectionKt;
import com.wangzan101.mika.browser.ui.WebSitesState;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.SkinBlur;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.settings.ThemeAccent;
import com.wangzan101.mika.settings.ThemeMode;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: SettingsSubPages.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001b\u0010\u0007\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\b\u001a3\u0010\t\u001a\u00020\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\r\u001a+\u0010\u000e\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0010\u001a\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014\u001a7\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u00192\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u001a\u001a\u000e\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001d¨\u0006\u001e²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u008e\u0002"}, d2 = {"WebSitesScreen", "", "state", "Lcom/wangzan101/mika/browser/ui/WebSitesState;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/browser/ui/WebSitesState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SandboxScreen", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "RoutesScreen", "count", "", "onClear", "(Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "RecoveryScreen", "onOpenSelfCheck", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "appearanceLabel", "", "mode", "Lcom/wangzan101/mika/settings/ThemeMode;", "SkinControls", "skin", "Lcom/wangzan101/mika/settings/SkinSpec;", "onChange", "Lkotlin/Function1;", "(Lcom/wangzan101/mika/settings/SkinSpec;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "accentLabel", "accent", "Lcom/wangzan101/mika/settings/ThemeAccent;", "app_release", "confirmClear", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SettingsSubPagesKt {

    /* JADX INFO: compiled from: SettingsSubPages.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ThemeMode.values().length];
            try {
                iArr[ThemeMode.System.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ThemeMode.Light.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ThemeMode.Dark.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ThemeAccent.values().length];
            try {
                iArr2[ThemeAccent.Blue.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ThemeAccent.Indigo.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ThemeAccent.Purple.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ThemeAccent.Pink.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ThemeAccent.Teal.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ThemeAccent.Graphite.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecoveryScreen$lambda$10(Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) {
        RecoveryScreen(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoutesScreen$lambda$7(Integer num, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        RoutesScreen(num, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SandboxScreen$lambda$1(Function0 function0, int i, Composer composer, int i2) {
        SandboxScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkinControls$lambda$25(SkinSpec skinSpec, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        SkinControls(skinSpec, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebSitesScreen$lambda$0(WebSitesState webSitesState, Function0 function0, int i, Composer composer, int i2) {
        WebSitesScreen(webSitesState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void WebSitesScreen(final WebSitesState state, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(306142154);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(306142154, i2, -1, "com.wangzan101.mika.settings.ui.WebSitesScreen (SettingsSubPages.kt:45)");
            }
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.settings_web_logins, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1056749987, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt.WebSitesScreen.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1056749987, i3, -1, "com.wangzan101.mika.settings.ui.WebSitesScreen.<anonymous> (SettingsSubPages.kt:46)");
                    }
                    WebSitesSectionKt.WebSitesSection(state, false, composer2, 48, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsSubPagesKt.WebSitesScreen$lambda$0(state, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void SandboxScreen(final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1912187920);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onBack) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1912187920, i2, -1, "com.wangzan101.mika.settings.ui.SandboxScreen (SettingsSubPages.kt:53)");
            }
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.settings_sandbox, composerStartRestartGroup, 0), onBack, null, null, null, ComposableSingletons$SettingsSubPagesKt.INSTANCE.getLambda$952203095$app_release(), composerStartRestartGroup, ((i2 << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsSubPagesKt.SandboxScreen$lambda$1(onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void RoutesScreen(final Integer num, final Function0<Unit> onClear, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(onClear, "onClear");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1667454498);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(num) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onClear) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1667454498, i2, -1, "com.wangzan101.mika.settings.ui.RoutesScreen (SettingsSubPages.kt:59)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.settings_routes, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-728126985, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt.RoutesScreen.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num2) {
                    invoke(columnScope, composer3, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer3, int i3) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i3 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-728126985, i3, -1, "com.wangzan101.mika.settings.ui.RoutesScreen.<anonymous> (SettingsSubPages.kt:62)");
                    }
                    final Integer num2 = num;
                    final MutableState<Boolean> mutableState2 = mutableState;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1638413188, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt.RoutesScreen.1.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num3) {
                            invoke(columnScope, composer4, num3.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i4) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i4 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1638413188, i4, -1, "com.wangzan101.mika.settings.ui.RoutesScreen.<anonymous>.<anonymous> (SettingsSubPages.kt:63)");
                            }
                            ImageVector route = MikaIcons.INSTANCE.getRoute();
                            String strStringResource = StringResources_androidKt.stringResource(R.string.routes_saved, composer4, 0);
                            composer4.startReplaceGroup(-1737920316);
                            String strStringResource2 = num2 == null ? StringResources_androidKt.stringResource(R.string.loading, composer4, 0) : UiTextKt.trPlural(R.plurals.routes_count, num2.intValue(), new Object[0]);
                            composer4.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(route, strStringResource, strStringResource2, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(2119147459, true, new C02481(num2, mutableState2), composer4, 54), composer4, 3078, 3072, 8176);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$RoutesScreen$1$1$1, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: SettingsSubPages.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class C02481 implements Function3<RowScope, Composer, Integer, Unit> {
                            final /* synthetic */ MutableState<Boolean> $confirmClear$delegate;
                            final /* synthetic */ Integer $count;

                            C02481(Integer num, MutableState<Boolean> mutableState) {
                                this.$count = num;
                                this.$confirmClear$delegate = mutableState;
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
                                    ComposerKt.traceEventStart(2119147459, i, -1, "com.wangzan101.mika.settings.ui.RoutesScreen.<anonymous>.<anonymous>.<anonymous> (SettingsSubPages.kt:67)");
                                }
                                Integer num = this.$count;
                                if (num != null && num.intValue() > 0) {
                                    String strStringResource = StringResources_androidKt.stringResource(R.string.routes_clear_all, composer, 0);
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    composer.startReplaceGroup(5004770);
                                    final MutableState<Boolean> mutableState = this.$confirmClear$delegate;
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$RoutesScreen$1$1$1$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return SettingsSubPagesKt.AnonymousClass1.C02471.C02481.invoke$lambda$1$lambda$0(mutableState);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    composer.endReplaceGroup();
                                    TextKt.m2375Text4IGK_g(strStringResource, PaddingKt.m683padding3ABfNKs(ClickableKt.m271clickableXHw0xAI$default(companion, false, null, null, (Function0) objRememberedValue, 7, null), Dp.m6302constructorimpl(4)), MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getValue(), composer, 0, 1572864, 65528);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                                SettingsSubPagesKt.RoutesScreen$lambda$4(mutableState, true);
                                return Unit.INSTANCE;
                            }
                        }
                    }, composer3, 54), composer3, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (RoutesScreen$lambda$3(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsSubPagesKt.RoutesScreen$lambda$6$lambda$5(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                DialogKt.MikaDialog((Function0) objRememberedValue2, null, ComposableSingletons$SettingsSubPagesKt.INSTANCE.getLambda$115334042$app_release(), ComposableSingletons$SettingsSubPagesKt.INSTANCE.getLambda$1454097465$app_release(), ComposableLambdaKt.rememberComposableLambda(-1502106408, true, new AnonymousClass3(onClear, mutableState), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-163342985, true, new AnonymousClass4(mutableState), composerStartRestartGroup, 54), null, composer2, 224646, 66);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsSubPagesKt.RoutesScreen$lambda$7(num, onClear, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean RoutesScreen$lambda$3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RoutesScreen$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RoutesScreen$lambda$6$lambda$5(MutableState mutableState) {
        RoutesScreen$lambda$4(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$RoutesScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: SettingsSubPages.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmClear$delegate;
        final /* synthetic */ Function0<Unit> $onClear;

        AnonymousClass3(Function0<Unit> function0, MutableState<Boolean> mutableState) {
            this.$onClear = function0;
            this.$confirmClear$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function0 function0, MutableState mutableState) {
            SettingsSubPagesKt.RoutesScreen$lambda$4(mutableState, false);
            function0.invoke();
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
                ComposerKt.traceEventStart(-1502106408, i, -1, "com.wangzan101.mika.settings.ui.RoutesScreen.<anonymous> (SettingsSubPages.kt:79)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onClear);
            final Function0<Unit> function0 = this.$onClear;
            final MutableState<Boolean> mutableState = this.$confirmClear$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$RoutesScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsSubPagesKt.AnonymousClass3.invoke$lambda$1$lambda$0(function0, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$SettingsSubPagesKt.INSTANCE.getLambda$1240698747$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$RoutesScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: SettingsSubPages.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmClear$delegate;

        AnonymousClass4(MutableState<Boolean> mutableState) {
            this.$confirmClear$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            SettingsSubPagesKt.RoutesScreen$lambda$4(mutableState, false);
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
                ComposerKt.traceEventStart(-163342985, i, -1, "com.wangzan101.mika.settings.ui.RoutesScreen.<anonymous> (SettingsSubPages.kt:80)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmClear$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$RoutesScreen$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsSubPagesKt.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$SettingsSubPagesKt.INSTANCE.m8510getLambda$1715505126$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final void RecoveryScreen(final Function0<Unit> onBack, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1265065914);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(onBack) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function0 = (Function0) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1265065914, i3, -1, "com.wangzan101.mika.settings.ui.RecoveryScreen (SettingsSubPages.kt:87)");
            }
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.settings_recovery, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1143418209, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt.RecoveryScreen.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer2, int i5) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i5 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1143418209, i5, -1, "com.wangzan101.mika.settings.ui.RecoveryScreen.<anonymous> (SettingsSubPages.kt:89)");
                    }
                    RecoverySectionKt.RecoverySwitches(composer2, 0);
                    final Function0<Unit> function1 = function0;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1507435668, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt.RecoveryScreen.2.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer3, int i6) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i6 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1507435668, i6, -1, "com.wangzan101.mika.settings.ui.RecoveryScreen.<anonymous>.<anonymous> (SettingsSubPages.kt:91)");
                            }
                            RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getBug(), StringResources_androidKt.stringResource(R.string.selfcheck_title, composer3, 0), null, true, 0L, null, null, null, 0L, function1, null, 0, null, ComposableSingletons$SettingsSubPagesKt.INSTANCE.m8509getLambda$1511404693$app_release(), composer3, 3078, 3072, 7668);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsSubPagesKt.RecoveryScreen$lambda$10(onBack, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String appearanceLabel(ThemeMode mode) {
        int i;
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i2 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i2 == 1) {
            i = R.string.appearance_system;
        } else if (i2 == 2) {
            i = R.string.appearance_light;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.string.appearance_dark;
        }
        return UiTextKt.tr(i, new Object[0]);
    }

    public static final void SkinControls(final SkinSpec skin, final Function1<? super SkinSpec, Unit> onChange, final Function0<Unit> onClear, Composer composer, final int i) {
        int i2;
        boolean z;
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(skin, "skin");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        Intrinsics.checkNotNullParameter(onClear, "onClear");
        Composer composerStartRestartGroup = composer.startRestartGroup(1774486003);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(skin) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onChange) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onClear) ? 256 : 128;
        }
        int i4 = i2;
        if ((i4 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1774486003, i4, -1, "com.wangzan101.mika.settings.ui.SkinControls (SettingsSubPages.kt:113)");
            }
            final String strStringResource = StringResources_androidKt.stringResource(R.string.skin_scrim, composerStartRestartGroup, 0);
            RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(890063026, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt.SkinControls.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                    invoke(rowScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer3, int i5) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i5 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(890063026, i5, -1, "com.wangzan101.mika.settings.ui.SkinControls.<anonymous> (SettingsSubPages.kt:115)");
                    }
                    RowsKt.RowValue(skin.getScrim() + "%", null, composer3, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 8188);
            float scrim = skin.getScrim();
            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(75.0f, 92.0f);
            float f = 16;
            Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, 2, null);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(strStringResource);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsSubPagesKt.SkinControls$lambda$12$lambda$11(strStringResource, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(SemanticsModifierKt.semantics$default(modifierM685paddingVpY3zN4$default, false, (Function1) objRememberedValue, 1, null), "skin-scrim");
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            int i5 = i4 & 14;
            int i6 = i4 & 112;
            boolean z2 = (i6 == 32) | (i5 == 4);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsSubPagesKt.SkinControls$lambda$15$lambda$14(skin, onChange, ((Float) obj).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            SliderKt.Slider(scrim, (Function1) objRememberedValue2, modifierTestTag, false, closedFloatingPointRangeRangeTo, 0, null, null, null, composerStartRestartGroup, 0, TarConstants.XSTAR_CTIME_OFFSET);
            final String strStringResource2 = StringResources_androidKt.stringResource(R.string.skin_position, composerStartRestartGroup, 0);
            RowsKt.m9161ListRowkE2Emc(null, strStringResource2, null, false, 0L, null, null, null, 0L, null, null, 0, null, null, composerStartRestartGroup, 6, 0, 16380);
            float focus = skin.getFocus();
            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo2 = RangesKt.rangeTo(-1.0f, 1.0f);
            Modifier modifierM685paddingVpY3zN4$default2 = PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, 2, null);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(strStringResource2);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsSubPagesKt.SkinControls$lambda$17$lambda$16(strStringResource2, (SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierTestTag2 = TestTagKt.testTag(SemanticsModifierKt.semantics$default(modifierM685paddingVpY3zN4$default2, false, (Function1) objRememberedValue3, 1, null), "skin-position");
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z3 = (i5 == 4) | (i6 == 32);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsSubPagesKt.SkinControls$lambda$20$lambda$19(skin, onChange, ((Float) obj).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            SliderKt.Slider(focus, (Function1) objRememberedValue4, modifierTestTag2, false, closedFloatingPointRangeRangeTo2, 0, null, null, null, composerStartRestartGroup, 0, TarConstants.XSTAR_CTIME_OFFSET);
            RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.skin_blur, composerStartRestartGroup, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, null, composerStartRestartGroup, 6, 0, 16380);
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{StringResources_androidKt.stringResource(R.string.skin_blur_off, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R.string.skin_blur_light, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R.string.skin_blur_strong, composerStartRestartGroup, 0)});
            int iOrdinal = skin.getBlur().ordinal();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z4 = (i6 == 32) | (i5 == 4);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsSubPagesKt.SkinControls$lambda$22$lambda$21(onChange, skin, ((Integer) obj).intValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            ControlsKt.SegmentedControl(listListOf, iOrdinal, (Function1) objRememberedValue5, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), 2, null), null, composerStartRestartGroup, 3072, 16);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.skin_accent_follow, composerStartRestartGroup, 0);
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.skin_accent_follow_sub, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            if (i6 == 32) {
                i3 = 4;
                z = true;
            } else {
                z = false;
                i3 = 4;
            }
            boolean z5 = (i5 == i3) | z;
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (z5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsSubPagesKt.SkinControls$lambda$24$lambda$23(onChange, skin);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(null, strStringResource3, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue6, null, 0, strStringResource4, ComposableLambdaKt.rememberComposableLambda(-342501781, true, new AnonymousClass8(skin, onChange), composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 3580);
            composer2 = composerStartRestartGroup;
            RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.skin_clear, composerStartRestartGroup, 0), null, false, 0L, null, null, null, 0L, onClear, null, 0, null, null, composer2, ((i4 << 21) & 1879048192) | 6, 0, 15868);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsSubPagesKt.SkinControls$lambda$25(skin, onChange, onClear, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkinControls$lambda$15$lambda$14(SkinSpec skinSpec, Function1 function1, float f) {
        int iRoundToInt = MathKt.roundToInt(f);
        if (iRoundToInt != skinSpec.getScrim()) {
            function1.invoke(skinSpec.copy((22 & 1) != 0 ? skinSpec.version : 0L, (22 & 2) != 0 ? skinSpec.scrim : iRoundToInt, (22 & 4) != 0 ? skinSpec.blur : null, (22 & 8) != 0 ? skinSpec.focus : 0.0f, (22 & 16) != 0 ? skinSpec.accentFromImage : false, (22 & 32) != 0 ? skinSpec.hue : null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkinControls$lambda$12$lambda$11(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkinControls$lambda$20$lambda$19(SkinSpec skinSpec, Function1 function1, float f) {
        float fRoundToInt = MathKt.roundToInt(f * 20) / 20.0f;
        if (fRoundToInt != skinSpec.getFocus()) {
            function1.invoke(skinSpec.copy((22 & 1) != 0 ? skinSpec.version : 0L, (22 & 2) != 0 ? skinSpec.scrim : 0, (22 & 4) != 0 ? skinSpec.blur : null, (22 & 8) != 0 ? skinSpec.focus : fRoundToInt, (22 & 16) != 0 ? skinSpec.accentFromImage : false, (22 & 32) != 0 ? skinSpec.hue : null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkinControls$lambda$17$lambda$16(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkinControls$lambda$22$lambda$21(Function1 function1, SkinSpec skinSpec, int i) {
        function1.invoke(skinSpec.copy((22 & 1) != 0 ? skinSpec.version : 0L, (22 & 2) != 0 ? skinSpec.scrim : 0, (22 & 4) != 0 ? skinSpec.blur : SkinBlur.getEntries().get(i), (22 & 8) != 0 ? skinSpec.focus : 0.0f, (22 & 16) != 0 ? skinSpec.accentFromImage : false, (22 & 32) != 0 ? skinSpec.hue : null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$SkinControls$8, reason: invalid class name */
    /* JADX INFO: compiled from: SettingsSubPages.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function3<RowScope, Composer, Integer, Unit> {
        final /* synthetic */ Function1<SkinSpec, Unit> $onChange;
        final /* synthetic */ SkinSpec $skin;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass8(SkinSpec skinSpec, Function1<? super SkinSpec, Unit> function1) {
            this.$skin = skinSpec;
            this.$onChange = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, SkinSpec skinSpec, boolean z) {
            function1.invoke(skinSpec.copy((22 & 1) != 0 ? skinSpec.version : 0L, (22 & 2) != 0 ? skinSpec.scrim : 0, (22 & 4) != 0 ? skinSpec.blur : null, (22 & 8) != 0 ? skinSpec.focus : 0.0f, (22 & 16) != 0 ? skinSpec.accentFromImage : z, (22 & 32) != 0 ? skinSpec.hue : null));
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-342501781, i, -1, "com.wangzan101.mika.settings.ui.SkinControls.<anonymous> (SettingsSubPages.kt:141)");
            }
            boolean accentFromImage = this.$skin.getAccentFromImage();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onChange) | composer.changed(this.$skin);
            final Function1<SkinSpec, Unit> function1 = this.$onChange;
            final SkinSpec skinSpec = this.$skin;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.SettingsSubPagesKt$SkinControls$8$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsSubPagesKt.AnonymousClass8.invoke$lambda$1$lambda$0(function1, skinSpec, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.MikaSwitch(accentFromImage, (Function1) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "skin-accent-follow"), false, composer, 384, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SkinControls$lambda$24$lambda$23(Function1 function1, SkinSpec skinSpec) {
        function1.invoke(skinSpec.copy((22 & 1) != 0 ? skinSpec.version : 0L, (22 & 2) != 0 ? skinSpec.scrim : 0, (22 & 4) != 0 ? skinSpec.blur : null, (22 & 8) != 0 ? skinSpec.focus : 0.0f, (22 & 16) != 0 ? skinSpec.accentFromImage : !skinSpec.getAccentFromImage(), (22 & 32) != 0 ? skinSpec.hue : null));
        return Unit.INSTANCE;
    }

    public static final String accentLabel(ThemeAccent accent) {
        int i;
        Intrinsics.checkNotNullParameter(accent, "accent");
        switch (WhenMappings.$EnumSwitchMapping$1[accent.ordinal()]) {
            case 1:
                i = R.string.accent_blue;
                break;
            case 2:
                i = R.string.accent_indigo;
                break;
            case 3:
                i = R.string.accent_purple;
                break;
            case 4:
                i = R.string.accent_pink;
                break;
            case 5:
                i = R.string.accent_teal;
                break;
            case 6:
                i = R.string.accent_graphite;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(i, new Object[0]);
    }
}
