package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/model/ImageCapabilities;", "", "supportsEdit", "", "maxReferences", "", "maxCount", "aspects", "", "Lcom/wangzan101/mika/core/model/ImageAspect;", "<init>", "(ZIILjava/util/Set;)V", "getSupportsEdit", "()Z", "getMaxReferences", "()I", "getMaxCount", "getAspects", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ImageCapabilities {
    private final Set<ImageAspect> aspects;
    private final int maxCount;
    private final int maxReferences;
    private final boolean supportsEdit;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImageCapabilities copy$default(ImageCapabilities imageCapabilities, boolean z, int i, int i2, Set set, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = imageCapabilities.supportsEdit;
        }
        if ((i3 & 2) != 0) {
            i = imageCapabilities.maxReferences;
        }
        if ((i3 & 4) != 0) {
            i2 = imageCapabilities.maxCount;
        }
        if ((i3 & 8) != 0) {
            set = imageCapabilities.aspects;
        }
        return imageCapabilities.copy(z, i, i2, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSupportsEdit() {
        return this.supportsEdit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxReferences() {
        return this.maxReferences;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMaxCount() {
        return this.maxCount;
    }

    public final Set<ImageAspect> component4() {
        return this.aspects;
    }

    public final ImageCapabilities copy(boolean supportsEdit, int maxReferences, int maxCount, Set<? extends ImageAspect> aspects) {
        Intrinsics.checkNotNullParameter(aspects, "aspects");
        return new ImageCapabilities(supportsEdit, maxReferences, maxCount, aspects);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageCapabilities)) {
            return false;
        }
        ImageCapabilities imageCapabilities = (ImageCapabilities) other;
        return this.supportsEdit == imageCapabilities.supportsEdit && this.maxReferences == imageCapabilities.maxReferences && this.maxCount == imageCapabilities.maxCount && Intrinsics.areEqual(this.aspects, imageCapabilities.aspects);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.supportsEdit) * 31) + Integer.hashCode(this.maxReferences)) * 31) + Integer.hashCode(this.maxCount)) * 31) + this.aspects.hashCode();
    }

    public String toString() {
        return "ImageCapabilities(supportsEdit=" + this.supportsEdit + ", maxReferences=" + this.maxReferences + ", maxCount=" + this.maxCount + ", aspects=" + this.aspects + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ImageCapabilities(boolean z, int i, int i2, Set<? extends ImageAspect> aspects) {
        Intrinsics.checkNotNullParameter(aspects, "aspects");
        this.supportsEdit = z;
        this.maxReferences = i;
        this.maxCount = i2;
        this.aspects = aspects;
    }

    public final boolean getSupportsEdit() {
        return this.supportsEdit;
    }

    public final int getMaxReferences() {
        return this.maxReferences;
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    public /* synthetic */ ImageCapabilities(boolean z, int i, int i2, Set set, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 1 : i2, (i3 & 8) != 0 ? SetsKt.setOf(ImageAspect.Square) : set);
    }

    public final Set<ImageAspect> getAspects() {
        return this.aspects;
    }
}
