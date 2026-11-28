package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/model/ImageRequest;", "", PageDialog.PROMPT, "", "aspect", "Lcom/wangzan101/mika/core/model/ImageAspect;", "count", "", "references", "", "Lcom/wangzan101/mika/core/model/ImageReference;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/model/ImageAspect;ILjava/util/List;)V", "getPrompt", "()Ljava/lang/String;", "getAspect", "()Lcom/wangzan101/mika/core/model/ImageAspect;", "getCount", "()I", "getReferences", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ImageRequest {
    private final ImageAspect aspect;
    private final int count;
    private final String prompt;
    private final List<ImageReference> references;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImageRequest copy$default(ImageRequest imageRequest, String str, ImageAspect imageAspect, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = imageRequest.prompt;
        }
        if ((i2 & 2) != 0) {
            imageAspect = imageRequest.aspect;
        }
        if ((i2 & 4) != 0) {
            i = imageRequest.count;
        }
        if ((i2 & 8) != 0) {
            list = imageRequest.references;
        }
        return imageRequest.copy(str, imageAspect, i, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrompt() {
        return this.prompt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageAspect getAspect() {
        return this.aspect;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    public final List<ImageReference> component4() {
        return this.references;
    }

    public final ImageRequest copy(String prompt, ImageAspect aspect, int count, List<ImageReference> references) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(aspect, "aspect");
        Intrinsics.checkNotNullParameter(references, "references");
        return new ImageRequest(prompt, aspect, count, references);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageRequest)) {
            return false;
        }
        ImageRequest imageRequest = (ImageRequest) other;
        return Intrinsics.areEqual(this.prompt, imageRequest.prompt) && this.aspect == imageRequest.aspect && this.count == imageRequest.count && Intrinsics.areEqual(this.references, imageRequest.references);
    }

    public int hashCode() {
        return (((((this.prompt.hashCode() * 31) + this.aspect.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + this.references.hashCode();
    }

    public String toString() {
        return "ImageRequest(prompt=" + this.prompt + ", aspect=" + this.aspect + ", count=" + this.count + ", references=" + this.references + ")";
    }

    public ImageRequest(String prompt, ImageAspect aspect, int i, List<ImageReference> references) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(aspect, "aspect");
        Intrinsics.checkNotNullParameter(references, "references");
        this.prompt = prompt;
        this.aspect = aspect;
        this.count = i;
        this.references = references;
    }

    public final String getPrompt() {
        return this.prompt;
    }

    public /* synthetic */ ImageRequest(String str, ImageAspect imageAspect, int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? ImageAspect.Square : imageAspect, (i2 & 4) != 0 ? 1 : i, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final ImageAspect getAspect() {
        return this.aspect;
    }

    public final int getCount() {
        return this.count;
    }

    public final List<ImageReference> getReferences() {
        return this.references;
    }
}
