package com.wangzan101.mika.settings;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SkinSpec.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0001-BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001aJL\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0005HÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001c\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001a¨\u0006."}, d2 = {"Lcom/wangzan101/mika/settings/SkinSpec;", "", "version", "", "scrim", "", "blur", "Lcom/wangzan101/mika/settings/SkinBlur;", "focus", "", "accentFromImage", "", "hue", "<init>", "(JILcom/wangzan101/mika/settings/SkinBlur;FZLjava/lang/Float;)V", "getVersion", "()J", "getScrim", "()I", "getBlur", "()Lcom/wangzan101/mika/settings/SkinBlur;", "getFocus", "()F", "getAccentFromImage", "()Z", "getHue", "()Ljava/lang/Float;", "Ljava/lang/Float;", "active", "getActive", "accentHue", "getAccentHue", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(JILcom/wangzan101/mika/settings/SkinBlur;FZLjava/lang/Float;)Lcom/wangzan101/mika/settings/SkinSpec;", "equals", "other", "hashCode", "toString", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SkinSpec {
    public static final int $stable = 0;
    public static final int DEFAULT_SCRIM = 82;
    public static final int MAX_SCRIM = 92;
    public static final int MIN_SCRIM = 75;
    private final boolean accentFromImage;
    private final SkinBlur blur;
    private final float focus;
    private final Float hue;
    private final int scrim;
    private final long version;

    public SkinSpec() {
        this(0L, 0, null, 0.0f, false, null, 63, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getScrim() {
        return this.scrim;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SkinBlur getBlur() {
        return this.blur;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getFocus() {
        return this.focus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAccentFromImage() {
        return this.accentFromImage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getHue() {
        return this.hue;
    }

    public final SkinSpec copy(long version, int scrim, SkinBlur blur, float focus, boolean accentFromImage, Float hue) {
        Intrinsics.checkNotNullParameter(blur, "blur");
        return new SkinSpec(version, scrim, blur, focus, accentFromImage, hue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkinSpec)) {
            return false;
        }
        SkinSpec skinSpec = (SkinSpec) other;
        return this.version == skinSpec.version && this.scrim == skinSpec.scrim && this.blur == skinSpec.blur && Float.compare(this.focus, skinSpec.focus) == 0 && this.accentFromImage == skinSpec.accentFromImage && Intrinsics.areEqual((Object) this.hue, (Object) skinSpec.hue);
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.version) * 31) + Integer.hashCode(this.scrim)) * 31) + this.blur.hashCode()) * 31) + Float.hashCode(this.focus)) * 31) + Boolean.hashCode(this.accentFromImage)) * 31;
        Float f = this.hue;
        return iHashCode + (f == null ? 0 : f.hashCode());
    }

    public String toString() {
        return "SkinSpec(version=" + this.version + ", scrim=" + this.scrim + ", blur=" + this.blur + ", focus=" + this.focus + ", accentFromImage=" + this.accentFromImage + ", hue=" + this.hue + ")";
    }

    public SkinSpec(long j, int i, SkinBlur blur, float f, boolean z, Float f2) {
        Intrinsics.checkNotNullParameter(blur, "blur");
        this.version = j;
        this.scrim = i;
        this.blur = blur;
        this.focus = f;
        this.accentFromImage = z;
        this.hue = f2;
    }

    public final long getVersion() {
        return this.version;
    }

    public final int getScrim() {
        return this.scrim;
    }

    public /* synthetic */ SkinSpec(long j, int i, SkinBlur skinBlur, float f, boolean z, Float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? 82 : i, (i2 & 4) != 0 ? SkinBlur.Light : skinBlur, (i2 & 8) != 0 ? 0.0f : f, (i2 & 16) != 0 ? true : z, (i2 & 32) != 0 ? null : f2);
    }

    public final SkinBlur getBlur() {
        return this.blur;
    }

    public final float getFocus() {
        return this.focus;
    }

    public final boolean getAccentFromImage() {
        return this.accentFromImage;
    }

    public final Float getHue() {
        return this.hue;
    }

    public final boolean getActive() {
        return this.version != 0;
    }

    public final Float getAccentHue() {
        Float f = this.hue;
        if (getActive() && this.accentFromImage) {
            return f;
        }
        return null;
    }
}
