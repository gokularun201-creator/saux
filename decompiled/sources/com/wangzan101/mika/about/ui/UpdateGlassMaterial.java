package com.wangzan101.mika.about.ui;

import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: UpdateGlassSurface.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001Bs\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0013\u0010\u000f\u001a\u00020\u0010¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0011\u0010\u0011\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aj\u0002\b%j\u0002\b&¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/about/ui/UpdateGlassMaterial;", "", "width", "", "height", "radius", "blur", "tint", "", "rim", "refraction", "dispersion", "saturation", "brightness", "shadow", "darkBackdrop", "Landroidx/compose/ui/graphics/Color;", "scrim", "<init>", "(Ljava/lang/String;IIIIIFIFFFFFJF)V", "getWidth", "()I", "getHeight", "getRadius", "getBlur", "getTint", "()F", "getRim", "getRefraction", "getDispersion", "getSaturation", "getBrightness", "getShadow", "getDarkBackdrop-0d7_KjU", "()J", "J", "getScrim", "Capsule", "Confirmation", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum UpdateGlassMaterial {
    Capsule(207, 48, 40, 4, 0.42f, 20, 1.35f, 0.18f, 1.45f, 1.08f, 0.3f, ColorKt.Color(4279708713L), 0.0f, 4096, null),
    Confirmation(236, 178, 35, 12, 0.55f, 31, 1.4f, 0.17f, 1.4f, 1.06f, 0.35f, ColorKt.Color(4280298805L), 0.28f);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int blur;
    private final float brightness;
    private final long darkBackdrop;
    private final float dispersion;
    private final int height;
    private final int radius;
    private final float refraction;
    private final int rim;
    private final float saturation;
    private final float scrim;
    private final float shadow;
    private final float tint;
    private final int width;

    public static EnumEntries<UpdateGlassMaterial> getEntries() {
        return $ENTRIES;
    }

    UpdateGlassMaterial(int i, int i2, int i3, int i4, float f, int i5, float f2, float f3, float f4, float f5, float f6, long j, float f7) {
        this.width = i;
        this.height = i2;
        this.radius = i3;
        this.blur = i4;
        this.tint = f;
        this.rim = i5;
        this.refraction = f2;
        this.dispersion = f3;
        this.saturation = f4;
        this.brightness = f5;
        this.shadow = f6;
        this.darkBackdrop = j;
        this.scrim = f7;
    }

    /* synthetic */ UpdateGlassMaterial(int i, int i2, int i3, int i4, float f, int i5, float f2, float f3, float f4, float f5, float f6, long j, float f7, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, f, i5, f2, f3, f4, f5, f6, j, (i6 & 4096) != 0 ? 0.0f : f7);
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getRadius() {
        return this.radius;
    }

    public final int getBlur() {
        return this.blur;
    }

    public final float getTint() {
        return this.tint;
    }

    public final int getRim() {
        return this.rim;
    }

    public final float getRefraction() {
        return this.refraction;
    }

    public final float getDispersion() {
        return this.dispersion;
    }

    public final float getSaturation() {
        return this.saturation;
    }

    public final float getBrightness() {
        return this.brightness;
    }

    public final float getShadow() {
        return this.shadow;
    }

    /* JADX INFO: renamed from: getDarkBackdrop-0d7_KjU, reason: not valid java name and from getter */
    public final long getDarkBackdrop() {
        return this.darkBackdrop;
    }

    public final float getScrim() {
        return this.scrim;
    }
}
