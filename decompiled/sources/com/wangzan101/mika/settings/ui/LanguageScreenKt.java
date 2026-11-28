package com.wangzan101.mika.settings.ui;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.settings.ThemeAccent;
import com.wangzan101.mika.settings.ThemeMode;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.ColorsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import com.wangzan101.mika.ui.theme.SkinImage;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: LanguageScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\u001a7\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\f¨\u0006\r²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u008e\u0002"}, d2 = {"LanguageScreen", "", "language", "Lcom/wangzan101/mika/i18n/AppLanguage;", "onLanguage", "Lkotlin/Function1;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/i18n/AppLanguage;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "languageLabel", "", "l", "(Lcom/wangzan101/mika/i18n/AppLanguage;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_release", "themeMode", "Lcom/wangzan101/mika/settings/ThemeMode;", "themeAccent", "Lcom/wangzan101/mika/settings/ThemeAccent;", "skin", "Lcom/wangzan101/mika/settings/SkinSpec;", "langQuery", "langSearchFocused", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LanguageScreenKt {

    /* JADX INFO: compiled from: LanguageScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppLanguage.values().length];
            try {
                iArr[AppLanguage.System.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppLanguage.SimplifiedChinese.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppLanguage.TraditionalChinese.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AppLanguage.Arabic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AppLanguage.Persian.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AppLanguage.English.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AppLanguage.Japanese.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AppLanguage.Korean.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AppLanguage.Spanish.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AppLanguage.Portuguese.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AppLanguage.Russian.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[AppLanguage.Indonesian.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[AppLanguage.Turkish.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageScreen$lambda$10(AppLanguage appLanguage, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        LanguageScreen(appLanguage, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void LanguageScreen(final AppLanguage language, final Function1<? super AppLanguage, Unit> onLanguage, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(onLanguage, "onLanguage");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(274113914);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(language.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onLanguage) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(274113914, i3, -1, "com.wangzan101.mika.settings.ui.LanguageScreen (LanguageScreen.kt:66)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = FeatureFlags.INSTANCE.get(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            FeatureFlags featureFlags = (FeatureFlags) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(featureFlags);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = featureFlags.themeModeChanges();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState = SnapshotStateKt.collectAsState((Flow) objRememberedValue2, featureFlags.themeMode(), null, composerStartRestartGroup, 0, 2);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(featureFlags);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = featureFlags.themeAccentChanges();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState2 = SnapshotStateKt.collectAsState((Flow) objRememberedValue3, featureFlags.themeAccent(), null, composerStartRestartGroup, 0, 2);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged3 = composerStartRestartGroup.changed(featureFlags);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = featureFlags.skinChanges();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState3 = SnapshotStateKt.collectAsState((Flow) objRememberedValue4, featureFlags.skin(), null, composerStartRestartGroup, 0, 2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue5 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue5).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ActivityResultContracts.PickVisualMedia pickVisualMedia = new ActivityResultContracts.PickVisualMedia();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.settings.ui.LanguageScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LanguageScreenKt.LanguageScreen$lambda$8$lambda$7(coroutineScope, context, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(pickVisualMedia, (Function1) objRememberedValue6, composerStartRestartGroup, 0);
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FocusManager focusManager = (FocusManager) objConsume2;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = BringIntoViewRequesterKt.BringIntoViewRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.endReplaceGroup();
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.appearance_title, composerStartRestartGroup, 0), onBack, WindowInsetsPadding_androidKt.imePadding(Modifier.INSTANCE), null, null, ComposableLambdaKt.rememberComposableLambda(1979874451, true, new AnonymousClass1((BringIntoViewRequester) objRememberedValue7, stateCollectAsState, featureFlags, stateCollectAsState3, stateCollectAsState2, managedActivityResultLauncherRememberLauncherForActivityResult, context, focusManager, language, onLanguage), composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.LanguageScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LanguageScreenKt.LanguageScreen$lambda$10(language, onLanguage, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageScreen$lambda$8$lambda$7(CoroutineScope coroutineScope, Context context, Uri uri) {
        if (uri != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LanguageScreenKt$LanguageScreen$pickSkin$1$1$1(context, uri, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.LanguageScreenKt$LanguageScreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: LanguageScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ BringIntoViewRequester $bringIntoViewRequester;
        final /* synthetic */ Context $context;
        final /* synthetic */ FeatureFlags $flags;
        final /* synthetic */ FocusManager $focusManager;
        final /* synthetic */ AppLanguage $language;
        final /* synthetic */ Function1<AppLanguage, Unit> $onLanguage;
        final /* synthetic */ ManagedActivityResultLauncher<PickVisualMediaRequest, Uri> $pickSkin;
        final /* synthetic */ State<SkinSpec> $skin$delegate;
        final /* synthetic */ State<ThemeAccent> $themeAccent$delegate;
        final /* synthetic */ State<ThemeMode> $themeMode$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(BringIntoViewRequester bringIntoViewRequester, State<? extends ThemeMode> state, FeatureFlags featureFlags, State<SkinSpec> state2, State<? extends ThemeAccent> state3, ManagedActivityResultLauncher<PickVisualMediaRequest, Uri> managedActivityResultLauncher, Context context, FocusManager focusManager, AppLanguage appLanguage, Function1<? super AppLanguage, Unit> function1) {
            this.$bringIntoViewRequester = bringIntoViewRequester;
            this.$themeMode$delegate = state;
            this.$flags = featureFlags;
            this.$skin$delegate = state2;
            this.$themeAccent$delegate = state3;
            this.$pickSkin = managedActivityResultLauncher;
            this.$context = context;
            this.$focusManager = focusManager;
            this.$language = appLanguage;
            this.$onLanguage = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.LanguageScreenKt$LanguageScreen$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: LanguageScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C02361 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ FeatureFlags $flags;
            final /* synthetic */ State<ThemeMode> $themeMode$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            C02361(State<? extends ThemeMode> state, FeatureFlags featureFlags) {
                this.$themeMode$delegate = state;
                this.$flags = featureFlags;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(ThemeMode themeMode, FeatureFlags featureFlags, State state) {
                if (themeMode != LanguageScreenKt.LanguageScreen$lambda$2(state)) {
                    featureFlags.setThemeMode(themeMode);
                }
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1579755808, i, -1, "com.wangzan101.mika.settings.ui.LanguageScreen.<anonymous>.<anonymous> (LanguageScreen.kt:85)");
                }
                EnumEntries<ThemeMode> entries = ThemeMode.getEntries();
                final State<ThemeMode> state = this.$themeMode$delegate;
                final FeatureFlags featureFlags = this.$flags;
                int i2 = 0;
                int i3 = 0;
                for (ThemeMode themeMode : entries) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final ThemeMode themeMode2 = themeMode;
                    String strAppearanceLabel = SettingsSubPagesKt.appearanceLabel(themeMode2);
                    int i5 = themeMode2 == LanguageScreenKt.LanguageScreen$lambda$2(state) ? 1 : i2;
                    boolean z = i3 != 0 ? i2 : 1;
                    composer.startReplaceGroup(2021882390);
                    String strStringResource = themeMode2 == ThemeMode.System ? StringResources_androidKt.stringResource(R.string.appearance_system_detail, composer, i2) : null;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1746271574);
                    boolean zChanged = composer.changed(themeMode2.ordinal()) | composer.changed(state) | composer.changedInstance(featureFlags);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.LanguageScreenKt$LanguageScreen$1$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LanguageScreenKt.AnonymousClass1.C02361.invoke$lambda$2$lambda$1$lambda$0(themeMode2, featureFlags, state);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.RadioRow(strAppearanceLabel, i5, (Function0) objRememberedValue, null, z, false, null, null, null, strStringResource, null, composer, 0, 0, 1512);
                    i3 = i4;
                    state = state;
                    i2 = i2;
                    featureFlags = featureFlags;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.LanguageScreenKt$LanguageScreen$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: LanguageScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ FeatureFlags $flags;
            final /* synthetic */ State<SkinSpec> $skin$delegate;
            final /* synthetic */ State<ThemeAccent> $themeAccent$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass2(State<SkinSpec> state, State<? extends ThemeAccent> state2, FeatureFlags featureFlags) {
                this.$skin$delegate = state;
                this.$themeAccent$delegate = state2;
                this.$flags = featureFlags;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(ThemeAccent themeAccent, FeatureFlags featureFlags, State state) {
                if (themeAccent != LanguageScreenKt.LanguageScreen$lambda$4(state)) {
                    featureFlags.setThemeAccent(themeAccent);
                }
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v12, types: [boolean] */
            /* JADX WARN: Type inference failed for: r27v0, types: [androidx.compose.runtime.Composer] */
            /* JADX WARN: Type inference failed for: r3v3 */
            /* JADX WARN: Type inference failed for: r3v4 */
            /* JADX WARN: Type inference failed for: r3v6 */
            /* JADX WARN: Type inference failed for: r4v0 */
            /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
            /* JADX WARN: Type inference failed for: r4v2 */
            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(458104777, i, -1, "com.wangzan101.mika.settings.ui.LanguageScreen.<anonymous>.<anonymous> (LanguageScreen.kt:98)");
                }
                final boolean isDark = MikaTheme.INSTANCE.getColors(composer, 6).getIsDark();
                int i2 = 0;
                boolean z = true;
                boolean z2 = LanguageScreenKt.LanguageScreen$lambda$6(this.$skin$delegate).getAccentHue() != null;
                EnumEntries<ThemeAccent> entries = ThemeAccent.getEntries();
                final State<ThemeAccent> state = this.$themeAccent$delegate;
                final FeatureFlags featureFlags = this.$flags;
                int i3 = 0;
                for (ThemeAccent themeAccent : entries) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final ThemeAccent themeAccent2 = themeAccent;
                    String strAccentLabel = SettingsSubPagesKt.accentLabel(themeAccent2);
                    ?? r3 = themeAccent2 == LanguageScreenKt.LanguageScreen$lambda$4(state) ? z : i2;
                    ?? r4 = i3 == 0 ? z : i2;
                    boolean z3 = !z2;
                    composer.startReplaceGroup(-2142928779);
                    String strStringResource = themeAccent2 == ThemeAccent.Blue ? StringResources_androidKt.stringResource(R.string.accent_default, composer, i2) : null;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1746271574);
                    boolean zChanged = composer.changed(themeAccent2.ordinal()) | composer.changed(state) | composer.changedInstance(featureFlags);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.LanguageScreenKt$LanguageScreen$1$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LanguageScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(themeAccent2, featureFlags, state);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.RadioRow(strAccentLabel, r3, (Function0) objRememberedValue, strStringResource, r4, z3, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(524402050, z, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.LanguageScreenKt$LanguageScreen$1$2$1$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                            invoke(rowScope, composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope RadioRow, Composer composer2, int i5) {
                            Intrinsics.checkNotNullParameter(RadioRow, "$this$RadioRow");
                            if ((i5 & 17) == 16 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(524402050, i5, -1, "com.wangzan101.mika.settings.ui.LanguageScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LanguageScreen.kt:108)");
                            }
                            BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(18)), ColorsKt.accentTone(themeAccent2, isDark).getFirst().m3852unboximpl(), RoundedCornerShapeKt.getCircleShape()), composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 0, 6, 960);
                    i3 = i4;
                    state = state;
                    isDark = isDark;
                    featureFlags = featureFlags;
                    z = z;
                    i2 = i2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.LanguageScreenKt$LanguageScreen$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: LanguageScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $context;
            final /* synthetic */ FeatureFlags $flags;
            final /* synthetic */ ManagedActivityResultLauncher<PickVisualMediaRequest, Uri> $pickSkin;
            final /* synthetic */ State<SkinSpec> $skin$delegate;

            AnonymousClass3(ManagedActivityResultLauncher<PickVisualMediaRequest, Uri> managedActivityResultLauncher, FeatureFlags featureFlags, Context context, State<SkinSpec> state) {
                this.$pickSkin = managedActivityResultLauncher;
                this.$flags = featureFlags;
                this.$context = context;
                this.$skin$delegate = state;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(ManagedActivityResultLauncher managedActivityResultLauncher) {
                managedActivityResultLauncher.launch(PickVisualMediaRequestKt.PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3(Context context) {
                SkinImage.INSTANCE.clear(context);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(42777960, i, -1, "com.wangzan101.mika.settings.ui.LanguageScreen.<anonymous>.<anonymous> (LanguageScreen.kt:114)");
                }
                String strStringResource = StringResources_androidKt.stringResource(LanguageScreenKt.LanguageScreen$lambda$6(this.$skin$delegate).getActive() ? R.string.skin_change : R.string.skin_pick, composer, 0);
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance = composer.changedInstance(this.$pickSkin);
                final ManagedActivityResultLauncher<PickVisualMediaRequest, Uri> managedActivityResultLauncher = this.$pickSkin;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.LanguageScreenKt$LanguageScreen$1$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LanguageScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$1$lambda$0(managedActivityResultLauncher);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 3078, 0, 15860);
                if (LanguageScreenKt.LanguageScreen$lambda$6(this.$skin$delegate).getActive()) {
                    SkinSpec skinSpecLanguageScreen$lambda$6 = LanguageScreenKt.LanguageScreen$lambda$6(this.$skin$delegate);
                    FeatureFlags featureFlags = this.$flags;
                    composer.startReplaceGroup(5004770);
                    boolean zChangedInstance2 = composer.changedInstance(featureFlags);
                    LanguageScreenKt$LanguageScreen$1$3$2$1 languageScreenKt$LanguageScreen$1$3$2$1RememberedValue = composer.rememberedValue();
                    if (zChangedInstance2 || languageScreenKt$LanguageScreen$1$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        languageScreenKt$LanguageScreen$1$3$2$1RememberedValue = new LanguageScreenKt$LanguageScreen$1$3$2$1(featureFlags);
                        composer.updateRememberedValue(languageScreenKt$LanguageScreen$1$3$2$1RememberedValue);
                    }
                    composer.endReplaceGroup();
                    Function1 function1 = (Function1) ((KFunction) languageScreenKt$LanguageScreen$1$3$2$1RememberedValue);
                    composer.startReplaceGroup(5004770);
                    boolean zChangedInstance3 = composer.changedInstance(this.$context);
                    final Context context = this.$context;
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.LanguageScreenKt$LanguageScreen$1$3$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LanguageScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$4$lambda$3(context);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    SettingsSubPagesKt.SkinControls(skinSpecLanguageScreen$lambda$6, function1, (Function0) objRememberedValue2, composer, 0);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invoke$lambda$1(MutableState<String> mutableState) {
            return mutableState.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$4(MutableState<Boolean> mutableState) {
            return mutableState.getValue().booleanValue();
        }

        private static final void invoke$lambda$5(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$14$lambda$13$lambda$12(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            mutableState.setValue(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$14$lambda$9$lambda$8(MutableState mutableState, FocusState it) {
            Intrinsics.checkNotNullParameter(it, "it");
            invoke$lambda$5(mutableState, it.isFocused());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$14$lambda$11$lambda$10(FocusManager focusManager, KeyboardActionScope KeyboardActions) {
            Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
            FocusManager.clearFocus$default(focusManager, false, 1, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$16$lambda$15(FocusManager focusManager, MutableState mutableState) {
            mutableState.setValue("");
            FocusManager.clearFocus$default(focusManager, false, 1, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.LanguageScreenKt$LanguageScreen$1$6, reason: invalid class name */
        /* JADX INFO: compiled from: LanguageScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MikaColors $c;
            final /* synthetic */ List<AppLanguage> $filteredLanguages;
            final /* synthetic */ FocusManager $focusManager;
            final /* synthetic */ AppLanguage $language;
            final /* synthetic */ Function1<AppLanguage, Unit> $onLanguage;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass6(List<? extends AppLanguage> list, MikaColors mikaColors, AppLanguage appLanguage, Function1<? super AppLanguage, Unit> function1, FocusManager focusManager) {
                this.$filteredLanguages = list;
                this.$c = mikaColors;
                this.$language = appLanguage;
                this.$onLanguage = function1;
                this.$focusManager = focusManager;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-372548857, i, -1, "com.wangzan101.mika.settings.ui.LanguageScreen.<anonymous>.<anonymous> (LanguageScreen.kt:174)");
                }
                int i2 = 1;
                int i3 = 0;
                if (this.$filteredLanguages.isEmpty()) {
                    composer.startReplaceGroup(-407446718);
                    Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(16), 1, null);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    MikaColors mikaColors = this.$c;
                    ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM685paddingVpY3zN4$default);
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
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.file_library_empty, composer, 0), (Modifier) null, mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-407035131);
                    List<AppLanguage> list = this.$filteredLanguages;
                    final AppLanguage appLanguage = this.$language;
                    final Function1<AppLanguage, Unit> function1 = this.$onLanguage;
                    final FocusManager focusManager = this.$focusManager;
                    int i4 = 0;
                    for (Object obj : list) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        final AppLanguage appLanguage2 = (AppLanguage) obj;
                        String strLanguageLabel = LanguageScreenKt.languageLabel(appLanguage2, composer, i3);
                        int i6 = appLanguage2 == appLanguage ? i2 : i3;
                        composer.startReplaceGroup(-1224400529);
                        boolean zChanged = composer.changed(appLanguage2.ordinal()) | composer.changed(appLanguage.ordinal()) | composer.changed(function1) | composer.changedInstance(focusManager);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.LanguageScreenKt$LanguageScreen$1$6$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return LanguageScreenKt.AnonymousClass1.AnonymousClass6.invoke$lambda$3$lambda$2$lambda$1(appLanguage2, appLanguage, function1, focusManager);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        Function0 function0 = (Function0) objRememberedValue;
                        composer.endReplaceGroup();
                        RowsKt.RadioRow(strLanguageLabel, i6, function0, null, i4 == 0 ? i2 : i3, false, null, null, null, null, null, composer, 0, 0, 2024);
                        i4 = i5;
                        i2 = i2;
                        focusManager = focusManager;
                        function1 = function1;
                        appLanguage = appLanguage;
                        i3 = i3;
                    }
                    composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2$lambda$1(AppLanguage appLanguage, AppLanguage appLanguage2, Function1 function1, FocusManager focusManager) {
                if (appLanguage != appLanguage2) {
                    function1.invoke(appLanguage);
                }
                FocusManager.clearFocus$default(focusManager, false, 1, null);
                return Unit.INSTANCE;
            }
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            final MutableState mutableState;
            int i2;
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1979874451, i, -1, "com.wangzan101.mika.settings.ui.LanguageScreen.<anonymous> (LanguageScreen.kt:83)");
            }
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.appearance_group, composer, 0), null, composer, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1579755808, true, new C02361(this.$themeMode$delegate, this.$flags), composer, 54), composer, 48, 1);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.accent_group, composer, 0), null, composer, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(458104777, true, new AnonymousClass2(this.$skin$delegate, this.$themeAccent$delegate, this.$flags), composer, 54), composer, 48, 1);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.skin_group, composer, 0), null, composer, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(42777960, true, new AnonymousClass3(this.$pickSkin, this.$flags, this.$context, this.$skin$delegate), composer, 54), composer, 48, 1);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.language_title, composer, 0), null, composer, 0, 2);
            composer.startReplaceGroup(1849434622);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composer.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue;
            composer.endReplaceGroup();
            composer.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue2;
            composer.endReplaceGroup();
            MikaColors colors = MikaTheme.INSTANCE.getColors(composer, 6);
            Object objInvoke$lambda$1 = invoke$lambda$1(mutableState2);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(objInvoke$lambda$1);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = LanguagePromptDialogKt.filterLanguages(invoke$lambda$1(mutableState2));
                composer.updateRememberedValue(objRememberedValue3);
            }
            List list = (List) objRememberedValue3;
            composer.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(invoke$lambda$4(mutableState3));
            String strInvoke$lambda$1 = invoke$lambda$1(mutableState2);
            composer.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composer.changedInstance(this.$bringIntoViewRequester);
            BringIntoViewRequester bringIntoViewRequester = this.$bringIntoViewRequester;
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = (Function2) new LanguageScreenKt$LanguageScreen$1$4$1(bringIntoViewRequester, mutableState3, mutableState2, null);
                composer.updateRememberedValue(objRememberedValue4);
            }
            composer.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, strInvoke$lambda$1, (Function2) objRememberedValue4, composer, 0);
            Modifier modifierBringIntoViewRequester = BringIntoViewRequesterKt.bringIntoViewRequester(PaddingKt.m685paddingVpY3zN4$default(BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(SizeKt.m714height3ABfNKs(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(8), 7, null), Dp.m6302constructorimpl(36)), MikaShapes.INSTANCE.getPill()), colors.getFill(), null, 2, null).then(invoke$lambda$4(mutableState3) ? BorderKt.m249borderxT4_qwU(Modifier.INSTANCE, Dp.m6302constructorimpl(1), colors.getAccent(), MikaShapes.INSTANCE.getPill()) : Modifier.INSTANCE), Dp.m6302constructorimpl(10), 0.0f, 2, null), this.$bringIntoViewRequester);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
            final FocusManager focusManager = this.$focusManager;
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierBringIntoViewRequester);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getSearch(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), colors.getInk3(), composer, 438, 0);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment centerStart = Alignment.INSTANCE.getCenterStart();
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(centerStart, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composer.startReplaceGroup(897065493);
            if (invoke$lambda$1(mutableState2).length() == 0) {
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.language_search_hint, composer, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1575936, 57338);
            }
            composer.endReplaceGroup();
            String strInvoke$lambda$2 = invoke$lambda$1(mutableState2);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composer.startReplaceGroup(5004770);
            Object objRememberedValue5 = composer.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.settings.ui.LanguageScreenKt$LanguageScreen$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LanguageScreenKt.AnonymousClass1.invoke$lambda$18$lambda$14$lambda$9$lambda$8(mutableState3, (FocusState) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            composer.endReplaceGroup();
            Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFillMaxWidth$default, (Function1) objRememberedValue5);
            TextStyle caption = MikaType.INSTANCE.getCaption();
            TextStyle textStyleM5813copyp1EtxEg = caption.m5813copyp1EtxEg((16777183 & 1) != 0 ? caption.spanStyle.m5737getColor0d7_KjU() : colors.getInk(), (16777183 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? caption.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? caption.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? caption.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? caption.platformStyle : null, (16777183 & 1048576) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null);
            SolidColor solidColor = new SolidColor(colors.getAccent(), null);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.INSTANCE.m5971getSearcheUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance2 = composer.changedInstance(focusManager);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.settings.ui.LanguageScreenKt$LanguageScreen$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LanguageScreenKt.AnonymousClass1.invoke$lambda$18$lambda$14$lambda$11$lambda$10(focusManager, (KeyboardActionScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue6);
            }
            composer.endReplaceGroup();
            KeyboardActions keyboardActions = new KeyboardActions(null, null, null, null, (Function1) objRememberedValue6, null, 47, null);
            composer.startReplaceGroup(5004770);
            Object objRememberedValue7 = composer.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState2;
                objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.settings.ui.LanguageScreenKt$LanguageScreen$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LanguageScreenKt.AnonymousClass1.invoke$lambda$18$lambda$14$lambda$13$lambda$12(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue7);
            } else {
                mutableState = mutableState2;
            }
            composer.endReplaceGroup();
            final MutableState mutableState4 = mutableState;
            BasicTextFieldKt.BasicTextField(strInvoke$lambda$2, (Function1<? super String, Unit>) objRememberedValue7, modifierOnFocusChanged, false, false, textStyleM5813copyp1EtxEg, keyboardOptions, keyboardActions, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, composer, 102236208, 0, 48664);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.startReplaceGroup(-1991303782);
            if (invoke$lambda$1(mutableState4).length() > 0) {
                Modifier modifierClip = ClipKt.clip(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(22)), RoundedCornerShapeKt.getCircleShape());
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance3 = composer.changedInstance(focusManager);
                Object objRememberedValue8 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.settings.ui.LanguageScreenKt$LanguageScreen$1$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LanguageScreenKt.AnonymousClass1.invoke$lambda$18$lambda$16$lambda$15(focusManager, mutableState4);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue8);
                }
                composer.endReplaceGroup();
                Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(modifierClip, false, null, null, (Function0) objRememberedValue8, 7, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                i2 = 0;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierM271clickableXHw0xAI$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor3);
                } else {
                    composer.useNode();
                }
                Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer);
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getClose(), (String) null, SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), colors.getInk3(), composer, 438, 0);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            } else {
                i2 = 0;
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SurfacesKt.GroupCard(AnimationModifierKt.animateContentSize$default(Modifier.INSTANCE, null, null, 3, null), ComposableLambdaKt.rememberComposableLambda(-372548857, true, new AnonymousClass6(list, colors, this.$language, this.$onLanguage, this.$focusManager), composer, 54), composer, 48, i2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final String languageLabel(AppLanguage l, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(l, "l");
        composer.startReplaceGroup(-1575475056);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1575475056, i, -1, "com.wangzan101.mika.settings.ui.languageLabel (LanguageScreen.kt:202)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[l.ordinal()]) {
            case 1:
                i2 = R.string.language_system;
                break;
            case 2:
                i2 = R.string.language_simplified_chinese;
                break;
            case 3:
                i2 = R.string.language_traditional_chinese;
                break;
            case 4:
                i2 = R.string.language_arabic;
                break;
            case 5:
                i2 = R.string.language_persian;
                break;
            case 6:
                i2 = R.string.language_english;
                break;
            case 7:
                i2 = R.string.language_japanese;
                break;
            case 8:
                i2 = R.string.language_korean;
                break;
            case 9:
                i2 = R.string.language_spanish;
                break;
            case 10:
                i2 = R.string.language_portuguese;
                break;
            case 11:
                i2 = R.string.language_russian;
                break;
            case 12:
                i2 = R.string.language_indonesian;
                break;
            case 13:
                i2 = R.string.language_turkish;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThemeMode LanguageScreen$lambda$2(State<? extends ThemeMode> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThemeAccent LanguageScreen$lambda$4(State<? extends ThemeAccent> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SkinSpec LanguageScreen$lambda$6(State<SkinSpec> state) {
        return state.getValue();
    }
}
