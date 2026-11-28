package com.wangzan101.mika.device;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyguardReveal.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0005J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J\u0018\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0002¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/device/KeyguardReveal;", "", "<init>", "()V", "fallbackTarget", "Lcom/wangzan101/mika/device/KeyguardReveal$Bounds;", "candidates", "", "Lcom/wangzan101/mika/device/KeyguardReveal$Candidate;", "window", "minAreaFraction", "", "center", "Lkotlin/Pair;", "", "bounds", "valid", "", "b", "inside", "w", "Bounds", "Candidate", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KeyguardReveal {
    public static final int $stable = 0;
    public static final KeyguardReveal INSTANCE = new KeyguardReveal();

    /* JADX INFO: compiled from: KeyguardReveal.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\nR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/device/KeyguardReveal$Bounds;", "", "left", "", "top", "right", "bottom", "<init>", "(IIII)V", "getLeft", "()I", "getTop", "getRight", "getBottom", "width", "getWidth", "height", "getHeight", "area", "", "getArea", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Bounds {
        public static final int $stable = 0;
        private final int bottom;
        private final int left;
        private final int right;
        private final int top;

        public static /* synthetic */ Bounds copy$default(Bounds bounds, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = bounds.left;
            }
            if ((i5 & 2) != 0) {
                i2 = bounds.top;
            }
            if ((i5 & 4) != 0) {
                i3 = bounds.right;
            }
            if ((i5 & 8) != 0) {
                i4 = bounds.bottom;
            }
            return bounds.copy(i, i2, i3, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLeft() {
            return this.left;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTop() {
            return this.top;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getRight() {
            return this.right;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getBottom() {
            return this.bottom;
        }

        public final Bounds copy(int left, int top, int right, int bottom) {
            return new Bounds(left, top, right, bottom);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bounds)) {
                return false;
            }
            Bounds bounds = (Bounds) other;
            return this.left == bounds.left && this.top == bounds.top && this.right == bounds.right && this.bottom == bounds.bottom;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.left) * 31) + Integer.hashCode(this.top)) * 31) + Integer.hashCode(this.right)) * 31) + Integer.hashCode(this.bottom);
        }

        public String toString() {
            return "Bounds(left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ")";
        }

        public Bounds(int i, int i2, int i3, int i4) {
            this.left = i;
            this.top = i2;
            this.right = i3;
            this.bottom = i4;
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getRight() {
            return this.right;
        }

        public final int getTop() {
            return this.top;
        }

        public final int getWidth() {
            return this.right - this.left;
        }

        public final int getHeight() {
            return this.bottom - this.top;
        }

        public final long getArea() {
            return ((long) getWidth()) * ((long) getHeight());
        }
    }

    private KeyguardReveal() {
    }

    /* JADX INFO: compiled from: KeyguardReveal.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/device/KeyguardReveal$Candidate;", "", "bounds", "Lcom/wangzan101/mika/device/KeyguardReveal$Bounds;", "clickable", "", "digit", "<init>", "(Lcom/wangzan101/mika/device/KeyguardReveal$Bounds;ZZ)V", "getBounds", "()Lcom/wangzan101/mika/device/KeyguardReveal$Bounds;", "getClickable", "()Z", "getDigit", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Candidate {
        public static final int $stable = 0;
        private final Bounds bounds;
        private final boolean clickable;
        private final boolean digit;

        public static /* synthetic */ Candidate copy$default(Candidate candidate, Bounds bounds, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                bounds = candidate.bounds;
            }
            if ((i & 2) != 0) {
                z = candidate.clickable;
            }
            if ((i & 4) != 0) {
                z2 = candidate.digit;
            }
            return candidate.copy(bounds, z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bounds getBounds() {
            return this.bounds;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getClickable() {
            return this.clickable;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getDigit() {
            return this.digit;
        }

        public final Candidate copy(Bounds bounds, boolean clickable, boolean digit) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            return new Candidate(bounds, clickable, digit);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Candidate)) {
                return false;
            }
            Candidate candidate = (Candidate) other;
            return Intrinsics.areEqual(this.bounds, candidate.bounds) && this.clickable == candidate.clickable && this.digit == candidate.digit;
        }

        public int hashCode() {
            return (((this.bounds.hashCode() * 31) + Boolean.hashCode(this.clickable)) * 31) + Boolean.hashCode(this.digit);
        }

        public String toString() {
            return "Candidate(bounds=" + this.bounds + ", clickable=" + this.clickable + ", digit=" + this.digit + ")";
        }

        public Candidate(Bounds bounds, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.bounds = bounds;
            this.clickable = z;
            this.digit = z2;
        }

        public final Bounds getBounds() {
            return this.bounds;
        }

        public final boolean getClickable() {
            return this.clickable;
        }

        public final boolean getDigit() {
            return this.digit;
        }
    }

    public final Bounds fallbackTarget(List<Candidate> candidates, Bounds window, float minAreaFraction) {
        Object next;
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        Intrinsics.checkNotNullParameter(window, "window");
        if (!valid(window)) {
            return null;
        }
        float area = window.getArea() * minAreaFraction;
        ArrayList arrayList = new ArrayList();
        for (Object obj : candidates) {
            Candidate candidate = (Candidate) obj;
            if (candidate.getClickable() && !candidate.getDigit()) {
                KeyguardReveal keyguardReveal = INSTANCE;
                if (keyguardReveal.valid(candidate.getBounds()) && keyguardReveal.inside(candidate.getBounds(), window)) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((Candidate) obj2).getBounds().getArea() >= area) {
                arrayList2.add(obj2);
            }
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long area2 = ((Candidate) next).getBounds().getArea();
                do {
                    Object next2 = it.next();
                    long area3 = ((Candidate) next2).getBounds().getArea();
                    if (area2 < area3) {
                        next = next2;
                        area2 = area3;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Candidate candidate2 = (Candidate) next;
        if (candidate2 != null) {
            return candidate2.getBounds();
        }
        return null;
    }

    public final Pair<Integer, Integer> center(Bounds bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        return TuplesKt.to(Integer.valueOf((bounds.getLeft() + bounds.getRight()) / 2), Integer.valueOf((bounds.getTop() + bounds.getBottom()) / 2));
    }

    private final boolean valid(Bounds b) {
        return b.getRight() > b.getLeft() && b.getBottom() > b.getTop();
    }

    private final boolean inside(Bounds b, Bounds w) {
        return b.getLeft() >= w.getLeft() && b.getTop() >= w.getTop() && b.getRight() <= w.getRight() && b.getBottom() <= w.getBottom();
    }
}
