package com.wangzan101.mika.personal.ui;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonalAgentScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\fJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/personal/ui/PersonalTaskTone;", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ink", "Landroidx/compose/ui/graphics/Color;", "fill", "<init>", "(Landroidx/compose/ui/graphics/vector/ImageVector;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getInk-0d7_KjU", "()J", "J", "getFill-0d7_KjU", "component1", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-WkMS-hQ", "(Landroidx/compose/ui/graphics/vector/ImageVector;JJ)Lcom/wangzan101/mika/personal/ui/PersonalTaskTone;", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class PersonalTaskTone {
    private final long fill;
    private final ImageVector icon;
    private final long ink;

    public /* synthetic */ PersonalTaskTone(ImageVector imageVector, long j, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageVector, j, j2);
    }

    /* JADX INFO: renamed from: copy-WkMS-hQ$default, reason: not valid java name */
    public static /* synthetic */ PersonalTaskTone m8163copyWkMShQ$default(PersonalTaskTone personalTaskTone, ImageVector imageVector, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            imageVector = personalTaskTone.icon;
        }
        if ((i & 2) != 0) {
            j = personalTaskTone.ink;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = personalTaskTone.fill;
        }
        return personalTaskTone.m8166copyWkMShQ(imageVector, j3, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getInk() {
        return this.ink;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getFill() {
        return this.fill;
    }

    /* JADX INFO: renamed from: copy-WkMS-hQ, reason: not valid java name */
    public final PersonalTaskTone m8166copyWkMShQ(ImageVector icon, long ink, long fill) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new PersonalTaskTone(icon, ink, fill, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalTaskTone)) {
            return false;
        }
        PersonalTaskTone personalTaskTone = (PersonalTaskTone) other;
        return Intrinsics.areEqual(this.icon, personalTaskTone.icon) && Color.m3843equalsimpl0(this.ink, personalTaskTone.ink) && Color.m3843equalsimpl0(this.fill, personalTaskTone.fill);
    }

    public int hashCode() {
        return (((this.icon.hashCode() * 31) + Color.m3849hashCodeimpl(this.ink)) * 31) + Color.m3849hashCodeimpl(this.fill);
    }

    public String toString() {
        return "PersonalTaskTone(icon=" + this.icon + ", ink=" + Color.m3850toStringimpl(this.ink) + ", fill=" + Color.m3850toStringimpl(this.fill) + ")";
    }

    private PersonalTaskTone(ImageVector icon, long j, long j2) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.icon = icon;
        this.ink = j;
        this.fill = j2;
    }

    /* JADX INFO: renamed from: getFill-0d7_KjU, reason: not valid java name */
    public final long m8167getFill0d7_KjU() {
        return this.fill;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: getInk-0d7_KjU, reason: not valid java name */
    public final long m8168getInk0d7_KjU() {
        return this.ink;
    }
}
