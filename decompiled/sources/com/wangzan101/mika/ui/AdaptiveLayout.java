package com.wangzan101.mika.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdaptiveLayout.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/ui/AdaptiveLayout;", "", "content", "Lcom/wangzan101/mika/ui/PaneBounds;", "navigationWidth", "", "hingeGap", "fixedNavigation", "", "<init>", "(Lcom/wangzan101/mika/ui/PaneBounds;FFZ)V", "getContent", "()Lcom/wangzan101/mika/ui/PaneBounds;", "getNavigationWidth", "()F", "getHingeGap", "getFixedNavigation", "()Z", "hasNavigation", "getHasNavigation", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AdaptiveLayout {
    public static final int $stable = 0;
    private final PaneBounds content;
    private final boolean fixedNavigation;
    private final float hingeGap;
    private final float navigationWidth;

    public static /* synthetic */ AdaptiveLayout copy$default(AdaptiveLayout adaptiveLayout, PaneBounds paneBounds, float f, float f2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            paneBounds = adaptiveLayout.content;
        }
        if ((i & 2) != 0) {
            f = adaptiveLayout.navigationWidth;
        }
        if ((i & 4) != 0) {
            f2 = adaptiveLayout.hingeGap;
        }
        if ((i & 8) != 0) {
            z = adaptiveLayout.fixedNavigation;
        }
        return adaptiveLayout.copy(paneBounds, f, f2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PaneBounds getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getNavigationWidth() {
        return this.navigationWidth;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getHingeGap() {
        return this.hingeGap;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getFixedNavigation() {
        return this.fixedNavigation;
    }

    public final AdaptiveLayout copy(PaneBounds content, float navigationWidth, float hingeGap, boolean fixedNavigation) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new AdaptiveLayout(content, navigationWidth, hingeGap, fixedNavigation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdaptiveLayout)) {
            return false;
        }
        AdaptiveLayout adaptiveLayout = (AdaptiveLayout) other;
        return Intrinsics.areEqual(this.content, adaptiveLayout.content) && Float.compare(this.navigationWidth, adaptiveLayout.navigationWidth) == 0 && Float.compare(this.hingeGap, adaptiveLayout.hingeGap) == 0 && this.fixedNavigation == adaptiveLayout.fixedNavigation;
    }

    public int hashCode() {
        return (((((this.content.hashCode() * 31) + Float.hashCode(this.navigationWidth)) * 31) + Float.hashCode(this.hingeGap)) * 31) + Boolean.hashCode(this.fixedNavigation);
    }

    public String toString() {
        return "AdaptiveLayout(content=" + this.content + ", navigationWidth=" + this.navigationWidth + ", hingeGap=" + this.hingeGap + ", fixedNavigation=" + this.fixedNavigation + ")";
    }

    public AdaptiveLayout(PaneBounds content, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
        this.navigationWidth = f;
        this.hingeGap = f2;
        this.fixedNavigation = z;
    }

    public /* synthetic */ AdaptiveLayout(PaneBounds paneBounds, float f, float f2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(paneBounds, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? 0.0f : f2, (i & 8) != 0 ? false : z);
    }

    public final PaneBounds getContent() {
        return this.content;
    }

    public final float getNavigationWidth() {
        return this.navigationWidth;
    }

    public final float getHingeGap() {
        return this.hingeGap;
    }

    public final boolean getFixedNavigation() {
        return this.fixedNavigation;
    }

    public final boolean getHasNavigation() {
        return this.navigationWidth > 0.0f;
    }
}
