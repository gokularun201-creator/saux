package com.wangzan101.mika.settings;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageModelSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/settings/ImageChoice;", "", "providerId", "", ProviderStore.USE_MODEL, "protocol", "Lcom/wangzan101/mika/settings/ImageProtocol;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/settings/ImageProtocol;)V", "getProviderId", "()Ljava/lang/String;", "getModel", "getProtocol", "()Lcom/wangzan101/mika/settings/ImageProtocol;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ImageChoice {
    public static final int $stable = 0;
    private final String model;
    private final ImageProtocol protocol;
    private final String providerId;

    public static /* synthetic */ ImageChoice copy$default(ImageChoice imageChoice, String str, String str2, ImageProtocol imageProtocol, int i, Object obj) {
        if ((i & 1) != 0) {
            str = imageChoice.providerId;
        }
        if ((i & 2) != 0) {
            str2 = imageChoice.model;
        }
        if ((i & 4) != 0) {
            imageProtocol = imageChoice.protocol;
        }
        return imageChoice.copy(str, str2, imageProtocol);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProviderId() {
        return this.providerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ImageProtocol getProtocol() {
        return this.protocol;
    }

    public final ImageChoice copy(String providerId, String model, ImageProtocol protocol) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        return new ImageChoice(providerId, model, protocol);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageChoice)) {
            return false;
        }
        ImageChoice imageChoice = (ImageChoice) other;
        return Intrinsics.areEqual(this.providerId, imageChoice.providerId) && Intrinsics.areEqual(this.model, imageChoice.model) && this.protocol == imageChoice.protocol;
    }

    public int hashCode() {
        return (((this.providerId.hashCode() * 31) + this.model.hashCode()) * 31) + this.protocol.hashCode();
    }

    public String toString() {
        return "ImageChoice(providerId=" + this.providerId + ", model=" + this.model + ", protocol=" + this.protocol + ")";
    }

    public ImageChoice(String providerId, String model, ImageProtocol protocol) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        this.providerId = providerId;
        this.model = model;
        this.protocol = protocol;
    }

    public final String getModel() {
        return this.model;
    }

    public final ImageProtocol getProtocol() {
        return this.protocol;
    }

    public final String getProviderId() {
        return this.providerId;
    }
}
