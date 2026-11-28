package com.wangzan101.mika.ui.components;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.core.location.LocationRequestCompat;
import com.wangzan101.mika.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Logo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"MikaLogo", "", "size", "Landroidx/compose/ui/unit/Dp;", "modifier", "Landroidx/compose/ui/Modifier;", "corner", "MikaLogo-eFhSheU", "(FLandroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;II)V", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LogoKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaLogo_eFhSheU$lambda$0(float f, Modifier modifier, float f2, int i, int i2, Composer composer, int i3) {
        m9147MikaLogoeFhSheU(f, modifier, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: MikaLogo-eFhSheU, reason: not valid java name */
    public static final void m9147MikaLogoeFhSheU(final float f, Modifier modifier, float f2, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        float f3;
        Modifier.Companion companion;
        float fM6302constructorimpl;
        int i4;
        Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-267208604);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    f3 = f2;
                    int i6 = composerStartRestartGroup.changed(f3) ? 256 : 128;
                    i3 |= i6;
                } else {
                    f3 = f2;
                }
                i3 |= i6;
            } else {
                f3 = f2;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i5 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        fM6302constructorimpl = Dp.m6302constructorimpl(0.28f * f);
                    } else {
                        fM6302constructorimpl = f3;
                    }
                    Modifier modifier4 = companion;
                    i4 = i3;
                    modifier3 = modifier4;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    i4 = i3;
                    modifier3 = modifier2;
                    fM6302constructorimpl = f3;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-267208604, i4, -1, "com.wangzan101.mika.ui.components.MikaLogo (Logo.kt:15)");
                }
                ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.mika_launcher_art, composerStartRestartGroup, 0), (String) null, ClipKt.clip(SizeKt.m728size3ABfNKs(modifier3, f), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(fM6302constructorimpl)), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, LocationRequestCompat.QUALITY_LOW_POWER);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                fM6302constructorimpl = f3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier5 = modifier3;
                final float f4 = fM6302constructorimpl;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.LogoKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LogoKt.MikaLogo_eFhSheU$lambda$0(f, modifier5, f4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                f3 = f2;
                if (composerStartRestartGroup.changed(f3)) {
                }
                i3 |= i6;
            } else {
                f3 = f2;
            }
            i3 |= i6;
        } else {
            f3 = f2;
        }
        if ((i3 & 147) == 146) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    fM6302constructorimpl = Dp.m6302constructorimpl(0.28f * f);
                } else {
                    fM6302constructorimpl = f3;
                }
                Modifier modifier6 = companion;
                i4 = i3;
                modifier3 = modifier6;
            } else {
                if (i5 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    fM6302constructorimpl = Dp.m6302constructorimpl(0.28f * f);
                } else {
                    fM6302constructorimpl = f3;
                }
                Modifier modifier7 = companion;
                i4 = i3;
                modifier3 = modifier7;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-267208604, i4, -1, "com.wangzan101.mika.ui.components.MikaLogo (Logo.kt:15)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.mika_launcher_art, composerStartRestartGroup, 0), (String) null, ClipKt.clip(SizeKt.m728size3ABfNKs(modifier3, f), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(fM6302constructorimpl)), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, LocationRequestCompat.QUALITY_LOW_POWER);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    fM6302constructorimpl = Dp.m6302constructorimpl(0.28f * f);
                } else {
                    fM6302constructorimpl = f3;
                }
                Modifier modifier8 = companion;
                i4 = i3;
                modifier3 = modifier8;
            } else {
                if (i5 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    fM6302constructorimpl = Dp.m6302constructorimpl(0.28f * f);
                } else {
                    fM6302constructorimpl = f3;
                }
                Modifier modifier9 = companion;
                i4 = i3;
                modifier3 = modifier9;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-267208604, i4, -1, "com.wangzan101.mika.ui.components.MikaLogo (Logo.kt:15)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.mika_launcher_art, composerStartRestartGroup, 0), (String) null, ClipKt.clip(SizeKt.m728size3ABfNKs(modifier3, f), RoundedCornerShapeKt.m966RoundedCornerShape0680j_4(fM6302constructorimpl)), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, LocationRequestCompat.QUALITY_LOW_POWER);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier10 = modifier3;
            final float f5 = fM6302constructorimpl;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.LogoKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LogoKt.MikaLogo_eFhSheU$lambda$0(f, modifier10, f5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
