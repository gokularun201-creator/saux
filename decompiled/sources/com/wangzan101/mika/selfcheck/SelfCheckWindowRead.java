package com.wangzan101.mika.selfcheck;

import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J/\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/selfcheck/SelfCheckWindowRead;", "", "content", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "missing", "", "", "wrongAppOnTop", "", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;Ljava/util/List;Z)V", "getContent", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "getMissing", "()Ljava/util/List;", "getWrongAppOnTop", "()Z", "ready", "getReady", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SelfCheckWindowRead {
    public static final int $stable = 8;
    private final ScreenSnapshot content;
    private final List<String> missing;
    private final boolean wrongAppOnTop;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelfCheckWindowRead copy$default(SelfCheckWindowRead selfCheckWindowRead, ScreenSnapshot screenSnapshot, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            screenSnapshot = selfCheckWindowRead.content;
        }
        if ((i & 2) != 0) {
            list = selfCheckWindowRead.missing;
        }
        if ((i & 4) != 0) {
            z = selfCheckWindowRead.wrongAppOnTop;
        }
        return selfCheckWindowRead.copy(screenSnapshot, list, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ScreenSnapshot getContent() {
        return this.content;
    }

    public final List<String> component2() {
        return this.missing;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getWrongAppOnTop() {
        return this.wrongAppOnTop;
    }

    public final SelfCheckWindowRead copy(ScreenSnapshot content, List<String> missing, boolean wrongAppOnTop) {
        Intrinsics.checkNotNullParameter(missing, "missing");
        return new SelfCheckWindowRead(content, missing, wrongAppOnTop);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfCheckWindowRead)) {
            return false;
        }
        SelfCheckWindowRead selfCheckWindowRead = (SelfCheckWindowRead) other;
        return Intrinsics.areEqual(this.content, selfCheckWindowRead.content) && Intrinsics.areEqual(this.missing, selfCheckWindowRead.missing) && this.wrongAppOnTop == selfCheckWindowRead.wrongAppOnTop;
    }

    public int hashCode() {
        ScreenSnapshot screenSnapshot = this.content;
        return ((((screenSnapshot == null ? 0 : screenSnapshot.hashCode()) * 31) + this.missing.hashCode()) * 31) + Boolean.hashCode(this.wrongAppOnTop);
    }

    public String toString() {
        return "SelfCheckWindowRead(content=" + this.content + ", missing=" + this.missing + ", wrongAppOnTop=" + this.wrongAppOnTop + ")";
    }

    public SelfCheckWindowRead(ScreenSnapshot screenSnapshot, List<String> missing, boolean z) {
        Intrinsics.checkNotNullParameter(missing, "missing");
        this.content = screenSnapshot;
        this.missing = missing;
        this.wrongAppOnTop = z;
    }

    public final ScreenSnapshot getContent() {
        return this.content;
    }

    public final List<String> getMissing() {
        return this.missing;
    }

    public final boolean getWrongAppOnTop() {
        return this.wrongAppOnTop;
    }

    public final boolean getReady() {
        return (this.content == null || !this.missing.isEmpty() || this.wrongAppOnTop) ? false : true;
    }
}
