package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/model/ImageResponse;", "", "images", "", "Lcom/wangzan101/mika/core/model/GeneratedImage;", "usage", "Lcom/wangzan101/mika/core/model/Usage;", "<init>", "(Ljava/util/List;Lcom/wangzan101/mika/core/model/Usage;)V", "getImages", "()Ljava/util/List;", "getUsage", "()Lcom/wangzan101/mika/core/model/Usage;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageResponse {
    private final List<GeneratedImage> images;
    private final Usage usage;

    public ImageResponse(List<GeneratedImage> images, Usage usage) {
        Intrinsics.checkNotNullParameter(images, "images");
        this.images = images;
        this.usage = usage;
    }

    public /* synthetic */ ImageResponse(List list, Usage usage, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : usage);
    }

    public final List<GeneratedImage> getImages() {
        return this.images;
    }

    public final Usage getUsage() {
        return this.usage;
    }
}
