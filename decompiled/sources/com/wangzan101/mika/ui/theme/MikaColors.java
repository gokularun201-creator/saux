package com.wangzan101.mika.ui.theme;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Colors.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b,\b\u0007\u0018\u00002\u00020\u0001B\u0085\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020#¢\u0006\u0004\b$\u0010%J\u001d\u0010H\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\bI\u0010JJ\u0006\u0010K\u001a\u00020\u0000J\u0006\u0010L\u001a\u00020\u0000R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b)\u0010'R\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b*\u0010'R\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b+\u0010'R\u0013\u0010\u0007\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b,\u0010'R\u0013\u0010\b\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b-\u0010'R\u0013\u0010\t\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b.\u0010'R\u0013\u0010\n\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b/\u0010'R\u0013\u0010\u000b\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b0\u0010'R\u0013\u0010\f\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b1\u0010'R\u0013\u0010\r\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b2\u0010'R\u0013\u0010\u000e\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b3\u0010'R\u0013\u0010\u000f\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b4\u0010'R\u0013\u0010\u0010\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b5\u0010'R\u0013\u0010\u0011\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b6\u0010'R\u0013\u0010\u0012\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b7\u0010'R\u0013\u0010\u0013\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b8\u0010'R\u0013\u0010\u0014\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b9\u0010'R\u0013\u0010\u0015\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b:\u0010'R\u0013\u0010\u0016\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b;\u0010'R\u0013\u0010\u0017\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b<\u0010'R\u0013\u0010\u0018\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b=\u0010'R\u0013\u0010\u0019\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b>\u0010'R\u0013\u0010\u001a\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b?\u0010'R\u0013\u0010\u001b\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b@\u0010'R\u0013\u0010\u001c\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\bA\u0010'R\u0013\u0010\u001d\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\bB\u0010'R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0013\u0010 \u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\bE\u0010'R\u0013\u0010!\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\bF\u0010'R\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010GR\u0011\u0010M\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bN\u0010'¨\u0006O"}, d2 = {"Lcom/wangzan101/mika/ui/theme/MikaColors;", "", "bg", "Landroidx/compose/ui/graphics/Color;", "surface", "fill", "ink", "ink2", "ink3", "inkSoft", "hair", "edge", "accent", "accentSoft", "onAccent", "ok", "okSoft", "warn", "warnSolid", "warnSoft", "bad", "badSoft", "neutralSoft", TaskService.EXTRA_ANSWER, "greySoft", "glass", "glassEdge", "cardShadow", "floatShadow", "thumb", "series", "", "seriesOther", "grid", "isDark", "", "<init>", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJLjava/util/List;JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBg-0d7_KjU", "()J", "J", "getSurface-0d7_KjU", "getFill-0d7_KjU", "getInk-0d7_KjU", "getInk2-0d7_KjU", "getInk3-0d7_KjU", "getInkSoft-0d7_KjU", "getHair-0d7_KjU", "getEdge-0d7_KjU", "getAccent-0d7_KjU", "getAccentSoft-0d7_KjU", "getOnAccent-0d7_KjU", "getOk-0d7_KjU", "getOkSoft-0d7_KjU", "getWarn-0d7_KjU", "getWarnSolid-0d7_KjU", "getWarnSoft-0d7_KjU", "getBad-0d7_KjU", "getBadSoft-0d7_KjU", "getNeutralSoft-0d7_KjU", "getAnswer-0d7_KjU", "getGreySoft-0d7_KjU", "getGlass-0d7_KjU", "getGlassEdge-0d7_KjU", "getCardShadow-0d7_KjU", "getFloatShadow-0d7_KjU", "getThumb-0d7_KjU", "getSeries", "()Ljava/util/List;", "getSeriesOther-0d7_KjU", "getGrid-0d7_KjU", "()Z", "withAccent", "withAccent--OWjLjI", "(JJ)Lcom/wangzan101/mika/ui/theme/MikaColors;", "forChat", "forPlainList", "userBubble", "getUserBubble-0d7_KjU", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MikaColors {
    public static final int $stable = 0;
    private final long accent;
    private final long accentSoft;
    private final long answer;
    private final long bad;
    private final long badSoft;
    private final long bg;
    private final long cardShadow;
    private final long edge;
    private final long fill;
    private final long floatShadow;
    private final long glass;
    private final long glassEdge;
    private final long greySoft;
    private final long grid;
    private final long hair;
    private final long ink;
    private final long ink2;
    private final long ink3;
    private final long inkSoft;
    private final boolean isDark;
    private final long neutralSoft;
    private final long ok;
    private final long okSoft;
    private final long onAccent;
    private final List<Color> series;
    private final long seriesOther;
    private final long surface;
    private final long thumb;
    private final long warn;
    private final long warnSoft;
    private final long warnSolid;

    public /* synthetic */ MikaColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, List list, long j28, long j29, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, list, j28, j29, z);
    }

    private MikaColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, List<Color> series, long j28, long j29, boolean z) {
        Intrinsics.checkNotNullParameter(series, "series");
        this.bg = j;
        this.surface = j2;
        this.fill = j3;
        this.ink = j4;
        this.ink2 = j5;
        this.ink3 = j6;
        this.inkSoft = j7;
        this.hair = j8;
        this.edge = j9;
        this.accent = j10;
        this.accentSoft = j11;
        this.onAccent = j12;
        this.ok = j13;
        this.okSoft = j14;
        this.warn = j15;
        this.warnSolid = j16;
        this.warnSoft = j17;
        this.bad = j18;
        this.badSoft = j19;
        this.neutralSoft = j20;
        this.answer = j21;
        this.greySoft = j22;
        this.glass = j23;
        this.glassEdge = j24;
        this.cardShadow = j25;
        this.floatShadow = j26;
        this.thumb = j27;
        this.series = series;
        this.seriesOther = j28;
        this.grid = j29;
        this.isDark = z;
    }

    /* JADX INFO: renamed from: getBg-0d7_KjU, reason: not valid java name and from getter */
    public final long getBg() {
        return this.bg;
    }

    /* JADX INFO: renamed from: getSurface-0d7_KjU, reason: not valid java name and from getter */
    public final long getSurface() {
        return this.surface;
    }

    /* JADX INFO: renamed from: getFill-0d7_KjU, reason: not valid java name and from getter */
    public final long getFill() {
        return this.fill;
    }

    /* JADX INFO: renamed from: getInk-0d7_KjU, reason: not valid java name and from getter */
    public final long getInk() {
        return this.ink;
    }

    /* JADX INFO: renamed from: getInk2-0d7_KjU, reason: not valid java name and from getter */
    public final long getInk2() {
        return this.ink2;
    }

    /* JADX INFO: renamed from: getInk3-0d7_KjU, reason: not valid java name and from getter */
    public final long getInk3() {
        return this.ink3;
    }

    /* JADX INFO: renamed from: getInkSoft-0d7_KjU, reason: not valid java name and from getter */
    public final long getInkSoft() {
        return this.inkSoft;
    }

    /* JADX INFO: renamed from: getHair-0d7_KjU, reason: not valid java name and from getter */
    public final long getHair() {
        return this.hair;
    }

    /* JADX INFO: renamed from: getEdge-0d7_KjU, reason: not valid java name and from getter */
    public final long getEdge() {
        return this.edge;
    }

    /* JADX INFO: renamed from: getAccent-0d7_KjU, reason: not valid java name and from getter */
    public final long getAccent() {
        return this.accent;
    }

    /* JADX INFO: renamed from: getAccentSoft-0d7_KjU, reason: not valid java name and from getter */
    public final long getAccentSoft() {
        return this.accentSoft;
    }

    /* JADX INFO: renamed from: getOnAccent-0d7_KjU, reason: not valid java name and from getter */
    public final long getOnAccent() {
        return this.onAccent;
    }

    /* JADX INFO: renamed from: getOk-0d7_KjU, reason: not valid java name and from getter */
    public final long getOk() {
        return this.ok;
    }

    /* JADX INFO: renamed from: getOkSoft-0d7_KjU, reason: not valid java name and from getter */
    public final long getOkSoft() {
        return this.okSoft;
    }

    /* JADX INFO: renamed from: getWarn-0d7_KjU, reason: not valid java name and from getter */
    public final long getWarn() {
        return this.warn;
    }

    /* JADX INFO: renamed from: getWarnSolid-0d7_KjU, reason: not valid java name and from getter */
    public final long getWarnSolid() {
        return this.warnSolid;
    }

    /* JADX INFO: renamed from: getWarnSoft-0d7_KjU, reason: not valid java name and from getter */
    public final long getWarnSoft() {
        return this.warnSoft;
    }

    /* JADX INFO: renamed from: getBad-0d7_KjU, reason: not valid java name and from getter */
    public final long getBad() {
        return this.bad;
    }

    /* JADX INFO: renamed from: getBadSoft-0d7_KjU, reason: not valid java name and from getter */
    public final long getBadSoft() {
        return this.badSoft;
    }

    /* JADX INFO: renamed from: getNeutralSoft-0d7_KjU, reason: not valid java name and from getter */
    public final long getNeutralSoft() {
        return this.neutralSoft;
    }

    /* JADX INFO: renamed from: getAnswer-0d7_KjU, reason: not valid java name and from getter */
    public final long getAnswer() {
        return this.answer;
    }

    /* JADX INFO: renamed from: getGreySoft-0d7_KjU, reason: not valid java name and from getter */
    public final long getGreySoft() {
        return this.greySoft;
    }

    /* JADX INFO: renamed from: getGlass-0d7_KjU, reason: not valid java name and from getter */
    public final long getGlass() {
        return this.glass;
    }

    /* JADX INFO: renamed from: getGlassEdge-0d7_KjU, reason: not valid java name and from getter */
    public final long getGlassEdge() {
        return this.glassEdge;
    }

    /* JADX INFO: renamed from: getCardShadow-0d7_KjU, reason: not valid java name and from getter */
    public final long getCardShadow() {
        return this.cardShadow;
    }

    /* JADX INFO: renamed from: getFloatShadow-0d7_KjU, reason: not valid java name and from getter */
    public final long getFloatShadow() {
        return this.floatShadow;
    }

    /* JADX INFO: renamed from: getThumb-0d7_KjU, reason: not valid java name and from getter */
    public final long getThumb() {
        return this.thumb;
    }

    public final List<Color> getSeries() {
        return this.series;
    }

    /* JADX INFO: renamed from: getSeriesOther-0d7_KjU, reason: not valid java name and from getter */
    public final long getSeriesOther() {
        return this.seriesOther;
    }

    /* JADX INFO: renamed from: getGrid-0d7_KjU, reason: not valid java name and from getter */
    public final long getGrid() {
        return this.grid;
    }

    /* JADX INFO: renamed from: isDark, reason: from getter */
    public final boolean getIsDark() {
        return this.isDark;
    }

    /* JADX INFO: renamed from: withAccent--OWjLjI, reason: not valid java name */
    public final MikaColors m9226withAccentOWjLjI(long accent, long onAccent) {
        return new MikaColors(this.bg, this.surface, this.fill, this.ink, this.ink2, this.ink3, this.inkSoft, this.hair, this.edge, accent, Color.m3841copywmQWz5c$default(accent, this.isDark ? 0.16078432f : 0.101960786f, 0.0f, 0.0f, 0.0f, 14, null), onAccent, this.ok, this.okSoft, this.warn, this.warnSolid, this.warnSoft, this.bad, this.badSoft, this.neutralSoft, this.answer, this.greySoft, this.glass, this.glassEdge, this.cardShadow, this.floatShadow, this.thumb, this.series, this.seriesOther, this.grid, this.isDark, null);
    }

    public final MikaColors forChat() {
        boolean z = this.isDark;
        return new MikaColors(z ? this.bg : this.surface, this.surface, this.fill, this.ink, this.ink2, this.ink3, this.inkSoft, this.hair, this.edge, this.accent, this.accentSoft, this.onAccent, this.ok, this.okSoft, this.warn, this.warnSolid, this.warnSoft, this.bad, this.badSoft, this.neutralSoft, ColorKt.Color(z ? 4280032287L : 4294243831L), this.greySoft, this.isDark ? this.glass : ColorKt.Color(4127195135L), this.glassEdge, this.cardShadow, this.floatShadow, this.thumb, this.series, this.seriesOther, this.grid, this.isDark, null);
    }

    public final MikaColors forPlainList() {
        return new MikaColors(ColorKt.Color(this.isDark ? 4278190080L : 4294111988L), ColorKt.Color(this.isDark ? 4280032286L : 4294967295L), this.fill, this.ink, this.ink2, this.ink3, this.inkSoft, this.hair, Color.INSTANCE.m3877getTransparent0d7_KjU(), this.accent, this.accentSoft, this.onAccent, this.ok, this.okSoft, this.warn, this.warnSolid, this.warnSoft, this.bad, this.badSoft, this.neutralSoft, this.answer, this.greySoft, this.glass, this.glassEdge, Color.INSTANCE.m3877getTransparent0d7_KjU(), this.floatShadow, this.thumb, this.series, this.seriesOther, this.grid, this.isDark, null);
    }

    /* JADX INFO: renamed from: getUserBubble-0d7_KjU, reason: not valid java name */
    public final long m9222getUserBubble0d7_KjU() {
        return ColorKt.m3887compositeOverOWjLjI(Color.m3841copywmQWz5c$default(this.accent, this.isDark ? 0.24f : 0.09f, 0.0f, 0.0f, 0.0f, 14, null), this.isDark ? this.bg : this.surface);
    }
}
