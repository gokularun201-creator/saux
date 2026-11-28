package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ModelGroup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelNeed;", "", "toolCalls", "", "vision", "images", "", "estimatedTokens", "<init>", "(ZZII)V", "getToolCalls", "()Z", "getVision", "getImages", "()I", "getEstimatedTokens", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ModelNeed {
    private final int estimatedTokens;
    private final int images;
    private final boolean toolCalls;
    private final boolean vision;

    public ModelNeed() {
        this(false, false, 0, 0, 15, null);
    }

    public static /* synthetic */ ModelNeed copy$default(ModelNeed modelNeed, boolean z, boolean z2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = modelNeed.toolCalls;
        }
        if ((i3 & 2) != 0) {
            z2 = modelNeed.vision;
        }
        if ((i3 & 4) != 0) {
            i = modelNeed.images;
        }
        if ((i3 & 8) != 0) {
            i2 = modelNeed.estimatedTokens;
        }
        return modelNeed.copy(z, z2, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getToolCalls() {
        return this.toolCalls;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getVision() {
        return this.vision;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getImages() {
        return this.images;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getEstimatedTokens() {
        return this.estimatedTokens;
    }

    public final ModelNeed copy(boolean toolCalls, boolean vision, int images, int estimatedTokens) {
        return new ModelNeed(toolCalls, vision, images, estimatedTokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelNeed)) {
            return false;
        }
        ModelNeed modelNeed = (ModelNeed) other;
        return this.toolCalls == modelNeed.toolCalls && this.vision == modelNeed.vision && this.images == modelNeed.images && this.estimatedTokens == modelNeed.estimatedTokens;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.toolCalls) * 31) + Boolean.hashCode(this.vision)) * 31) + Integer.hashCode(this.images)) * 31) + Integer.hashCode(this.estimatedTokens);
    }

    public String toString() {
        return "ModelNeed(toolCalls=" + this.toolCalls + ", vision=" + this.vision + ", images=" + this.images + ", estimatedTokens=" + this.estimatedTokens + ")";
    }

    public ModelNeed(boolean z, boolean z2, int i, int i2) {
        this.toolCalls = z;
        this.vision = z2;
        this.images = i;
        this.estimatedTokens = i2;
    }

    public /* synthetic */ ModelNeed(boolean z, boolean z2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? false : z2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public final boolean getToolCalls() {
        return this.toolCalls;
    }

    public final boolean getVision() {
        return this.vision;
    }

    public final int getImages() {
        return this.images;
    }

    public final int getEstimatedTokens() {
        return this.estimatedTokens;
    }
}
