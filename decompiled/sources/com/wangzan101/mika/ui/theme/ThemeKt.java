package com.wangzan101.mika.ui.theme;

import android.content.Context;
import android.graphics.Color;
import android.provider.Settings;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.ThemeAccent;
import com.wangzan101.mika.settings.ThemeMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\r\u0010\b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\t\u001a\r\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\u0012\u0010\r\u001a\u00020\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001\u001a>\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u00012\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u000e0\u0015¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0002\u0010\u0017\u001a\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002\"\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001c²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002²\u0006\n\u0010\u0012\u001a\u00020\u000bX\u008a\u0084\u0002"}, d2 = {"animationsOff", "", "context", "Landroid/content/Context;", "LocalReduceMotion", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalReduceMotion", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "appearanceDark", "(Landroidx/compose/runtime/Composer;I)Z", "appearanceAccent", "Lcom/wangzan101/mika/settings/ThemeAccent;", "(Landroidx/compose/runtime/Composer;I)Lcom/wangzan101/mika/settings/ThemeAccent;", "systemBarsFor", "", "Landroidx/activity/ComponentActivity;", "dark", "MikaTheme", "accent", "reduceMotion", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZLcom/wangzan101/mika/settings/ThemeAccent;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "scheme", "Landroidx/compose/material3/ColorScheme;", "c", "Lcom/wangzan101/mika/ui/theme/MikaColors;", "app_release", "mode", "Lcom/wangzan101/mika/settings/ThemeMode;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ThemeKt {
    private static final ProvidableCompositionLocal<Boolean> LocalReduceMotion = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.wangzan101.mika.ui.theme.ThemeKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(ThemeKt.LocalReduceMotion$lambda$0());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalReduceMotion$lambda$0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaTheme$lambda$10(boolean z, ThemeAccent themeAccent, boolean z2, Function2 function2, int i, int i2, Composer composer, int i3) {
        MikaTheme(z, themeAccent, z2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final boolean animationsOff(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalReduceMotion() {
        return LocalReduceMotion;
    }

    public static final boolean appearanceDark(Composer composer, int i) {
        composer.startReplaceGroup(1455310201);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1455310201, i, -1, "com.wangzan101.mika.ui.theme.appearanceDark (Theme.kt:64)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Context context = (Context) objConsume;
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(context);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = FeatureFlags.INSTANCE.get(context);
            composer.updateRememberedValue(objRememberedValue);
        }
        FeatureFlags featureFlags = (FeatureFlags) objRememberedValue;
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        boolean zChanged2 = composer.changed(featureFlags);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = featureFlags.themeModeChanges();
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        ThemeMode themeModeAppearanceDark$lambda$3 = appearanceDark$lambda$3(SnapshotStateKt.collectAsState((Flow) objRememberedValue2, featureFlags.themeMode(), null, composer, 0, 2));
        boolean zIsSystemInDarkTheme = false;
        if (themeModeAppearanceDark$lambda$3 == ThemeMode.System) {
            zIsSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme(composer, 0);
        } else if (themeModeAppearanceDark$lambda$3 != ThemeMode.Light) {
            if (themeModeAppearanceDark$lambda$3 != ThemeMode.Dark) {
                throw new NoWhenBranchMatchedException();
            }
            zIsSystemInDarkTheme = true;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return zIsSystemInDarkTheme;
    }

    public static final ThemeAccent appearanceAccent(Composer composer, int i) {
        composer.startReplaceGroup(-648296286);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-648296286, i, -1, "com.wangzan101.mika.ui.theme.appearanceAccent (Theme.kt:77)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Context context = (Context) objConsume;
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(context);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = FeatureFlags.INSTANCE.get(context);
            composer.updateRememberedValue(objRememberedValue);
        }
        FeatureFlags featureFlags = (FeatureFlags) objRememberedValue;
        composer.endReplaceGroup();
        composer.startReplaceGroup(5004770);
        boolean zChanged2 = composer.changed(featureFlags);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = featureFlags.themeAccentChanges();
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        ThemeAccent themeAccentAppearanceAccent$lambda$6 = appearanceAccent$lambda$6(SnapshotStateKt.collectAsState((Flow) objRememberedValue2, featureFlags.themeAccent(), null, composer, 0, 2));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return themeAccentAppearanceAccent$lambda$6;
    }

    public static final void systemBarsFor(ComponentActivity componentActivity, boolean z) {
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        int iArgb = Color.argb(230, 255, 255, 255);
        int iArgb2 = Color.argb(128, 27, 27, 27);
        SystemBarStyle.Companion companion = SystemBarStyle.INSTANCE;
        EdgeToEdge.enable(componentActivity, z ? companion.dark(0) : companion.light(0, 0), z ? SystemBarStyle.INSTANCE.dark(iArgb2) : SystemBarStyle.INSTANCE.light(iArgb, iArgb2));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0139  */
    /* JADX WARN: Code duplicated, block: B:104:0x0174  */
    /* JADX WARN: Code duplicated, block: B:106:0x017c  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:110:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:113:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:87:0x0109  */
    /* JADX WARN: Code duplicated, block: B:89:0x0116  */
    /* JADX WARN: Code duplicated, block: B:95:0x0129  */
    /* JADX WARN: Code duplicated, block: B:97:0x0131  */
    /* JADX WARN: Code duplicated, block: B:99:0x0137  */
    public static final void MikaTheme(boolean z, ThemeAccent themeAccent, boolean z2, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        boolean zAppearanceDark;
        int i3;
        boolean z3;
        int i4;
        ThemeAccent themeAccentAppearanceAccent;
        Float accentHue;
        boolean zChanged;
        Object objRememberedValue;
        MikaColors mikaColorsPalette;
        final MikaColors mikaColors;
        boolean zChanged2;
        Object objRememberedValue2;
        Object objConsume;
        LayoutDirection layoutDirection;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(549806006);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                zAppearanceDark = z;
                if (composerStartRestartGroup.changed(zAppearanceDark)) {
                    i6 = 4;
                }
                i3 = i6 | i;
            } else {
                zAppearanceDark = z;
            }
            i6 = 2;
            i3 = i6 | i;
        } else {
            zAppearanceDark = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) != 0) {
                i5 = 16;
            } else {
                if (composerStartRestartGroup.changed(themeAccent == null ? -1 : themeAccent.ordinal())) {
                    i5 = 32;
                } else {
                    i5 = 16;
                }
            }
            i3 |= i5;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                z3 = z2;
                i3 |= composerStartRestartGroup.changed(z3) ? 256 : 128;
            }
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if ((i2 & 1) != 0) {
                        zAppearanceDark = appearanceDark(composerStartRestartGroup, 0);
                        i3 &= -15;
                    }
                    if ((i2 & 2) != 0) {
                        themeAccentAppearanceAccent = appearanceAccent(composerStartRestartGroup, 0);
                        i3 &= -113;
                    } else {
                        themeAccentAppearanceAccent = themeAccent;
                    }
                    if (i7 != 0) {
                        z3 = false;
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 1) != 0) {
                        i3 &= -15;
                    }
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                    }
                    themeAccentAppearanceAccent = themeAccent;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(549806006, i3, -1, "com.wangzan101.mika.ui.theme.MikaTheme (Theme.kt:106)");
                }
                accentHue = SkinImageKt.appearanceSkin(composerStartRestartGroup, 0).getAccentHue();
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                zChanged = ((((i3 & 14) ^ 6) <= 4 && composerStartRestartGroup.changed(zAppearanceDark)) || (i3 & 6) == 4) | ((((i3 & 112) ^ 48) <= 32 && composerStartRestartGroup.changed(themeAccentAppearanceAccent.ordinal())) || (i3 & 48) == 32) | composerStartRestartGroup.changed(accentHue);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    mikaColorsPalette = ColorsKt.palette(zAppearanceDark, themeAccentAppearanceAccent);
                    if (accentHue == null) {
                        objRememberedValue = mikaColorsPalette;
                    } else {
                        Pair<androidx.compose.ui.graphics.Color, androidx.compose.ui.graphics.Color> neVar = SkinAccent.INSTANCE.tone(accentHue.floatValue(), zAppearanceDark);
                        objRememberedValue = mikaColorsPalette.m9226withAccentOWjLjI(neVar.component1().m3852unboximpl(), neVar.component2().m3852unboximpl());
                    }
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mikaColors = (MikaColors) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged2 = composerStartRestartGroup.changed(mikaColors);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = scheme(mikaColors);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final ColorScheme colorScheme = (ColorScheme) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                objConsume = composerStartRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (((Context) objConsume).getResources().getConfiguration().getLayoutDirection() == 1) {
                    layoutDirection = LayoutDirection.Rtl;
                } else {
                    layoutDirection = LayoutDirection.Ltr;
                }
                CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{CompositionLocalsKt.getLocalLayoutDirection().provides(layoutDirection), ColorsKt.getLocalMikaColors().provides(mikaColors), LocalReduceMotion.provides(Boolean.valueOf(z3))}, ComposableLambdaKt.rememberComposableLambda(1301746806, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.theme.ThemeKt.MikaTheme.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i8) {
                        if ((i8 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1301746806, i8, -1, "com.wangzan101.mika.ui.theme.MikaTheme.<anonymous> (Theme.kt:124)");
                        }
                        ColorScheme colorScheme2 = colorScheme;
                        final MikaColors mikaColors2 = mikaColors;
                        final Function2<Composer, Integer, Unit> function2 = content;
                        MaterialThemeKt.MaterialTheme(colorScheme2, null, null, ComposableLambdaKt.rememberComposableLambda(732548170, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.theme.ThemeKt.MikaTheme.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i9) {
                                if ((i9 & 3) == 2 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(732548170, i9, -1, "com.wangzan101.mika.ui.theme.MikaTheme.<anonymous>.<anonymous> (Theme.kt:125)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3832boximpl(mikaColors2.getInk())), function2, composer3, ProvidedValue.$stable);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 3072, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                themeAccentAppearanceAccent = themeAccent;
            }
            z4 = z3;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final boolean z5 = zAppearanceDark;
                final ThemeAccent themeAccent2 = themeAccentAppearanceAccent;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.theme.ThemeKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ThemeKt.MikaTheme$lambda$10(z5, themeAccent2, z4, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z3 = z2;
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changedInstance(content)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i3 & 1171) == 1170) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if ((i2 & 1) != 0) {
                    zAppearanceDark = appearanceDark(composerStartRestartGroup, 0);
                    i3 &= -15;
                }
                if ((i2 & 2) != 0) {
                    themeAccentAppearanceAccent = appearanceAccent(composerStartRestartGroup, 0);
                    i3 &= -113;
                } else {
                    themeAccentAppearanceAccent = themeAccent;
                }
                if (i7 != 0) {
                    z3 = false;
                }
            } else {
                if ((i2 & 1) != 0) {
                    zAppearanceDark = appearanceDark(composerStartRestartGroup, 0);
                    i3 &= -15;
                }
                if ((i2 & 2) != 0) {
                    themeAccentAppearanceAccent = appearanceAccent(composerStartRestartGroup, 0);
                    i3 &= -113;
                } else {
                    themeAccentAppearanceAccent = themeAccent;
                }
                if (i7 != 0) {
                    z3 = false;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(549806006, i3, -1, "com.wangzan101.mika.ui.theme.MikaTheme (Theme.kt:106)");
            }
            accentHue = SkinImageKt.appearanceSkin(composerStartRestartGroup, 0).getAccentHue();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChanged = ((((i3 & 14) ^ 6) <= 4 && composerStartRestartGroup.changed(zAppearanceDark)) || (i3 & 6) == 4) | ((((i3 & 112) ^ 48) <= 32 && composerStartRestartGroup.changed(themeAccentAppearanceAccent.ordinal())) || (i3 & 48) == 32) | composerStartRestartGroup.changed(accentHue);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                mikaColorsPalette = ColorsKt.palette(zAppearanceDark, themeAccentAppearanceAccent);
                if (accentHue == null) {
                    objRememberedValue = mikaColorsPalette;
                } else {
                    Pair<androidx.compose.ui.graphics.Color, androidx.compose.ui.graphics.Color> neVar2 = SkinAccent.INSTANCE.tone(accentHue.floatValue(), zAppearanceDark);
                    objRememberedValue = mikaColorsPalette.m9226withAccentOWjLjI(neVar2.component1().m3852unboximpl(), neVar2.component2().m3852unboximpl());
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                mikaColorsPalette = ColorsKt.palette(zAppearanceDark, themeAccentAppearanceAccent);
                if (accentHue == null) {
                    objRememberedValue = mikaColorsPalette;
                } else {
                    Pair<androidx.compose.ui.graphics.Color, androidx.compose.ui.graphics.Color> neVar3 = SkinAccent.INSTANCE.tone(accentHue.floatValue(), zAppearanceDark);
                    objRememberedValue = mikaColorsPalette.m9226withAccentOWjLjI(neVar3.component1().m3852unboximpl(), neVar3.component2().m3852unboximpl());
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mikaColors = (MikaColors) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged2 = composerStartRestartGroup.changed(mikaColors);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                objRememberedValue2 = scheme(mikaColors);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = scheme(mikaColors);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final ColorScheme colorScheme2 = (ColorScheme) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            objConsume = composerStartRestartGroup.consume(localContext2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (((Context) objConsume).getResources().getConfiguration().getLayoutDirection() == 1) {
                layoutDirection = LayoutDirection.Rtl;
            } else {
                layoutDirection = LayoutDirection.Ltr;
            }
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{CompositionLocalsKt.getLocalLayoutDirection().provides(layoutDirection), ColorsKt.getLocalMikaColors().provides(mikaColors), LocalReduceMotion.provides(Boolean.valueOf(z3))}, ComposableLambdaKt.rememberComposableLambda(1301746806, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.theme.ThemeKt.MikaTheme.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i8) {
                    if ((i8 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1301746806, i8, -1, "com.wangzan101.mika.ui.theme.MikaTheme.<anonymous> (Theme.kt:124)");
                    }
                    ColorScheme colorScheme3 = colorScheme2;
                    final MikaColors mikaColors2 = mikaColors;
                    final Function2<? super Composer, ? super Integer, Unit> function2 = content;
                    MaterialThemeKt.MaterialTheme(colorScheme3, null, null, ComposableLambdaKt.rememberComposableLambda(732548170, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.theme.ThemeKt.MikaTheme.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i9) {
                            if ((i9 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(732548170, i9, -1, "com.wangzan101.mika.ui.theme.MikaTheme.<anonymous>.<anonymous> (Theme.kt:125)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3832boximpl(mikaColors2.getInk())), function2, composer3, ProvidedValue.$stable);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if ((i2 & 1) != 0) {
                    zAppearanceDark = appearanceDark(composerStartRestartGroup, 0);
                    i3 &= -15;
                }
                if ((i2 & 2) != 0) {
                    themeAccentAppearanceAccent = appearanceAccent(composerStartRestartGroup, 0);
                    i3 &= -113;
                } else {
                    themeAccentAppearanceAccent = themeAccent;
                }
                if (i7 != 0) {
                    z3 = false;
                }
            } else {
                if ((i2 & 1) != 0) {
                    zAppearanceDark = appearanceDark(composerStartRestartGroup, 0);
                    i3 &= -15;
                }
                if ((i2 & 2) != 0) {
                    themeAccentAppearanceAccent = appearanceAccent(composerStartRestartGroup, 0);
                    i3 &= -113;
                } else {
                    themeAccentAppearanceAccent = themeAccent;
                }
                if (i7 != 0) {
                    z3 = false;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(549806006, i3, -1, "com.wangzan101.mika.ui.theme.MikaTheme (Theme.kt:106)");
            }
            accentHue = SkinImageKt.appearanceSkin(composerStartRestartGroup, 0).getAccentHue();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            zChanged = ((((i3 & 14) ^ 6) <= 4 && composerStartRestartGroup.changed(zAppearanceDark)) || (i3 & 6) == 4) | ((((i3 & 112) ^ 48) <= 32 && composerStartRestartGroup.changed(themeAccentAppearanceAccent.ordinal())) || (i3 & 48) == 32) | composerStartRestartGroup.changed(accentHue);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                mikaColorsPalette = ColorsKt.palette(zAppearanceDark, themeAccentAppearanceAccent);
                if (accentHue == null) {
                    objRememberedValue = mikaColorsPalette;
                } else {
                    Pair<androidx.compose.ui.graphics.Color, androidx.compose.ui.graphics.Color> neVar4 = SkinAccent.INSTANCE.tone(accentHue.floatValue(), zAppearanceDark);
                    objRememberedValue = mikaColorsPalette.m9226withAccentOWjLjI(neVar4.component1().m3852unboximpl(), neVar4.component2().m3852unboximpl());
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                mikaColorsPalette = ColorsKt.palette(zAppearanceDark, themeAccentAppearanceAccent);
                if (accentHue == null) {
                    objRememberedValue = mikaColorsPalette;
                } else {
                    Pair<androidx.compose.ui.graphics.Color, androidx.compose.ui.graphics.Color> neVar5 = SkinAccent.INSTANCE.tone(accentHue.floatValue(), zAppearanceDark);
                    objRememberedValue = mikaColorsPalette.m9226withAccentOWjLjI(neVar5.component1().m3852unboximpl(), neVar5.component2().m3852unboximpl());
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mikaColors = (MikaColors) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged2 = composerStartRestartGroup.changed(mikaColors);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                objRememberedValue2 = scheme(mikaColors);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = scheme(mikaColors);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final ColorScheme colorScheme3 = (ColorScheme) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            objConsume = composerStartRestartGroup.consume(localContext3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (((Context) objConsume).getResources().getConfiguration().getLayoutDirection() == 1) {
                layoutDirection = LayoutDirection.Rtl;
            } else {
                layoutDirection = LayoutDirection.Ltr;
            }
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{CompositionLocalsKt.getLocalLayoutDirection().provides(layoutDirection), ColorsKt.getLocalMikaColors().provides(mikaColors), LocalReduceMotion.provides(Boolean.valueOf(z3))}, ComposableLambdaKt.rememberComposableLambda(1301746806, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.theme.ThemeKt.MikaTheme.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i8) {
                    if ((i8 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1301746806, i8, -1, "com.wangzan101.mika.ui.theme.MikaTheme.<anonymous> (Theme.kt:124)");
                    }
                    ColorScheme colorScheme4 = colorScheme3;
                    final MikaColors mikaColors2 = mikaColors;
                    final Function2<? super Composer, ? super Integer, Unit> function2 = content;
                    MaterialThemeKt.MaterialTheme(colorScheme4, null, null, ComposableLambdaKt.rememberComposableLambda(732548170, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.theme.ThemeKt.MikaTheme.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i9) {
                            if ((i9 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(732548170, i9, -1, "com.wangzan101.mika.ui.theme.MikaTheme.<anonymous>.<anonymous> (Theme.kt:125)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3832boximpl(mikaColors2.getInk())), function2, composer3, ProvidedValue.$stable);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        z4 = z3;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z6 = zAppearanceDark;
            final ThemeAccent themeAccent3 = themeAccentAppearanceAccent;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.theme.ThemeKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.MikaTheme$lambda$10(z6, themeAccent3, z4, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ColorScheme scheme(MikaColors mikaColors) {
        ColorScheme colorSchemeM1613darkColorSchemeCXl9yA$default = mikaColors.getIsDark() ? ColorSchemeKt.m1613darkColorSchemeCXl9yA$default(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 15, null) : ColorSchemeKt.m1617lightColorSchemeCXl9yA$default(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 15, null);
        long accent = mikaColors.getAccent();
        long onAccent = mikaColors.getOnAccent();
        long accentSoft = mikaColors.getAccentSoft();
        long accent2 = mikaColors.getAccent();
        long accent3 = mikaColors.getAccent();
        long onAccent2 = mikaColors.getOnAccent();
        long bg = mikaColors.getBg();
        long ink = mikaColors.getInk();
        long surface = mikaColors.getSurface();
        long ink2 = mikaColors.getInk();
        long fill = mikaColors.getFill();
        long ink3 = mikaColors.getInk2();
        long surface2 = mikaColors.getSurface();
        long surface3 = mikaColors.getSurface();
        return ColorScheme.m1569copyCXl9yA$default(colorSchemeM1613darkColorSchemeCXl9yA$default, accent, onAccent, accentSoft, accent2, 0L, accent3, onAccent2, 0L, 0L, 0L, 0L, 0L, 0L, bg, ink, surface, ink2, fill, ink3, mikaColors.getSurface(), 0L, 0L, mikaColors.getBad(), androidx.compose.ui.graphics.Color.INSTANCE.m3879getWhite0d7_KjU(), 0L, 0L, mikaColors.getInk3(), mikaColors.getHair(), 0L, 0L, 0L, mikaColors.getSurface(), mikaColors.getSurface(), mikaColors.getSurface(), surface3, surface2, 1932533648, 0, null);
    }

    private static final ThemeMode appearanceDark$lambda$3(State<? extends ThemeMode> state) {
        return state.getValue();
    }

    private static final ThemeAccent appearanceAccent$lambda$6(State<? extends ThemeAccent> state) {
        return state.getValue();
    }
}
