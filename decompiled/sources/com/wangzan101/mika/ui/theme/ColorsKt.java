package com.wangzan101.mika.ui.theme;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.wangzan101.mika.settings.ThemeAccent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Colors.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0016\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n\u001a\"\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LightColors", "Lcom/wangzan101/mika/ui/theme/MikaColors;", "getLightColors", "()Lcom/wangzan101/mika/ui/theme/MikaColors;", "DarkColors", "getDarkColors", "palette", "dark", "", "accent", "Lcom/wangzan101/mika/settings/ThemeAccent;", "accentTone", "Lkotlin/Pair;", "Landroidx/compose/ui/graphics/Color;", "LocalMikaColors", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalMikaColors", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ColorsKt {
    private static final MikaColors LightColors = new MikaColors(ColorKt.Color(4294440952L), ColorKt.Color(4294967295L), ColorKt.Color(167772160), ColorKt.Color(4280032286L), ColorKt.Color(4284440680L), ColorKt.Color(4288322467L), ColorKt.Color(4283058768L), ColorKt.Color(301989888), ColorKt.Color(218103808), ColorKt.Color(4278877439L), ColorKt.Color(436894975), ColorKt.Color(4294967295L), ColorKt.Color(4280261973L), ColorKt.Color(522165589), ColorKt.Color(4290276864L), ColorKt.Color(4294942474L), ColorKt.Color(536846090), ColorKt.Color(4293216317L), ColorKt.Color(451233853), ColorKt.Color(184549376), ColorKt.Color(150994944), ColorKt.Color(527857280), ColorKt.Color(3103784959L), ColorKt.Color(251658240), ColorKt.Color(4278190080L), ColorKt.Color(4278190080L), ColorKt.Color(4294967295L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3832boximpl(ColorKt.Color(4280973526L)), Color.m3832boximpl(ColorKt.Color(4293617716L)), Color.m3832boximpl(ColorKt.Color(4280004474L))}), ColorKt.Color(4290033084L), ColorKt.Color(251658240), false, null);
    private static final MikaColors DarkColors = new MikaColors(ColorKt.Color(4279111184L), ColorKt.Color(4279900701L), ColorKt.Color(268435455), ColorKt.Color(4294111988L), ColorKt.Color(4288980397L), ColorKt.Color(4285295989L), ColorKt.Color(4291217101L), ColorKt.Color(352321535), ColorKt.Color(268435455), ColorKt.Color(4282226687L), ColorKt.Color(691902463), ColorKt.Color(4294967295L), ColorKt.Color(4282175354L), ColorKt.Color(607965050), ColorKt.Color(4294947648L), ColorKt.Color(4294942474L), ColorKt.Color(704618250), ColorKt.Color(4294928737L), ColorKt.Color(620718433), ColorKt.Color(318767103), ColorKt.Color(234881023), ColorKt.Color(947287680), ColorKt.Color(3088718365L), ColorKt.Color(352321535), Color.INSTANCE.m3877getTransparent0d7_KjU(), ColorKt.Color(4278190080L), ColorKt.Color(4294967295L), CollectionsKt.listOf((Object[]) new Color[]{Color.m3832boximpl(ColorKt.Color(4281960421L)), Color.m3832boximpl(ColorKt.Color(4292434214L)), Color.m3832boximpl(ColorKt.Color(4279869040L))}), ColorKt.Color(4284111714L), ColorKt.Color(318767103), true, null);
    private static final ProvidableCompositionLocal<MikaColors> LocalMikaColors = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.wangzan101.mika.ui.theme.ColorsKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ColorsKt.LightColors;
        }
    });

    /* JADX INFO: compiled from: Colors.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ThemeAccent.values().length];
            try {
                iArr[ThemeAccent.Blue.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ThemeAccent.Indigo.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ThemeAccent.Purple.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ThemeAccent.Pink.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ThemeAccent.Teal.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ThemeAccent.Graphite.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final MikaColors getLightColors() {
        return LightColors;
    }

    public static final MikaColors getDarkColors() {
        return DarkColors;
    }

    public static final MikaColors palette(boolean z, ThemeAccent accent) {
        Intrinsics.checkNotNullParameter(accent, "accent");
        MikaColors mikaColors = z ? DarkColors : LightColors;
        if (accent == ThemeAccent.Blue) {
            return mikaColors;
        }
        Pair<Color, Color> pairAccentTone = accentTone(accent, z);
        return mikaColors.m9226withAccentOWjLjI(pairAccentTone.component1().m3852unboximpl(), pairAccentTone.component2().m3852unboximpl());
    }

    public static final Pair<Color, Color> accentTone(ThemeAccent accent, boolean z) {
        Color colorM3832boximpl;
        long jM3879getWhite0d7_KjU;
        Intrinsics.checkNotNullParameter(accent, "accent");
        switch (WhenMappings.$EnumSwitchMapping$0[accent.ordinal()]) {
            case 1:
                MikaColors mikaColors = z ? DarkColors : LightColors;
                return TuplesKt.to(Color.m3832boximpl(mikaColors.getAccent()), Color.m3832boximpl(mikaColors.getOnAccent()));
            case 2:
                return TuplesKt.to(Color.m3832boximpl(ColorKt.Color(z ? 4286413567L : 4283979478L)), Color.m3832boximpl(Color.INSTANCE.m3879getWhite0d7_KjU()));
            case 3:
                return TuplesKt.to(Color.m3832boximpl(ColorKt.Color(z ? 4290730738L : 4288364505L)), Color.m3832boximpl(Color.INSTANCE.m3879getWhite0d7_KjU()));
            case 4:
                return TuplesKt.to(Color.m3832boximpl(ColorKt.Color(z ? 4294922112L : 4292882538L)), Color.m3832boximpl(Color.INSTANCE.m3879getWhite0d7_KjU()));
            case 5:
                return TuplesKt.to(Color.m3832boximpl(ColorKt.Color(z ? 4280196759L : 4278882186L)), Color.m3832boximpl(Color.INSTANCE.m3879getWhite0d7_KjU()));
            case 6:
                if (z) {
                    colorM3832boximpl = Color.m3832boximpl(ColorKt.Color(4293256682L));
                    jM3879getWhite0d7_KjU = ColorKt.Color(4280032286L);
                } else {
                    colorM3832boximpl = Color.m3832boximpl(ColorKt.Color(4282006076L));
                    jM3879getWhite0d7_KjU = Color.INSTANCE.m3879getWhite0d7_KjU();
                }
                return TuplesKt.to(colorM3832boximpl, Color.m3832boximpl(jM3879getWhite0d7_KjU));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final ProvidableCompositionLocal<MikaColors> getLocalMikaColors() {
        return LocalMikaColors;
    }
}
