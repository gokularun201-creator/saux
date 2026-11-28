package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportContracts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportPresentation;", "", "theme", "Lcom/wangzan101/mika/core/export/ExportTheme;", "pageSize", "Lcom/wangzan101/mika/core/export/PageSize;", "imageQuality", "", "<init>", "(Lcom/wangzan101/mika/core/export/ExportTheme;Lcom/wangzan101/mika/core/export/PageSize;I)V", "getTheme", "()Lcom/wangzan101/mika/core/export/ExportTheme;", "getPageSize", "()Lcom/wangzan101/mika/core/export/PageSize;", "getImageQuality", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExportPresentation {
    private final int imageQuality;
    private final PageSize pageSize;
    private final ExportTheme theme;

    public ExportPresentation() {
        this(null, null, 0, 7, null);
    }

    public static /* synthetic */ ExportPresentation copy$default(ExportPresentation exportPresentation, ExportTheme exportTheme, PageSize pageSize, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            exportTheme = exportPresentation.theme;
        }
        if ((i2 & 2) != 0) {
            pageSize = exportPresentation.pageSize;
        }
        if ((i2 & 4) != 0) {
            i = exportPresentation.imageQuality;
        }
        return exportPresentation.copy(exportTheme, pageSize, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExportTheme getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PageSize getPageSize() {
        return this.pageSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getImageQuality() {
        return this.imageQuality;
    }

    public final ExportPresentation copy(ExportTheme theme, PageSize pageSize, int imageQuality) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(pageSize, "pageSize");
        return new ExportPresentation(theme, pageSize, imageQuality);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportPresentation)) {
            return false;
        }
        ExportPresentation exportPresentation = (ExportPresentation) other;
        return this.theme == exportPresentation.theme && this.pageSize == exportPresentation.pageSize && this.imageQuality == exportPresentation.imageQuality;
    }

    public int hashCode() {
        return (((this.theme.hashCode() * 31) + this.pageSize.hashCode()) * 31) + Integer.hashCode(this.imageQuality);
    }

    public String toString() {
        return "ExportPresentation(theme=" + this.theme + ", pageSize=" + this.pageSize + ", imageQuality=" + this.imageQuality + ")";
    }

    public ExportPresentation(ExportTheme theme, PageSize pageSize, int i) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(pageSize, "pageSize");
        this.theme = theme;
        this.pageSize = pageSize;
        this.imageQuality = i;
    }

    public /* synthetic */ ExportPresentation(ExportTheme exportTheme, PageSize pageSize, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ExportTheme.Auto : exportTheme, (i2 & 2) != 0 ? PageSize.A4 : pageSize, (i2 & 4) != 0 ? 85 : i);
    }

    public final ExportTheme getTheme() {
        return this.theme;
    }

    public final PageSize getPageSize() {
        return this.pageSize;
    }

    public final int getImageQuality() {
        return this.imageQuality;
    }
}
