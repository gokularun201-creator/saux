package com.wangzan101.mika.capsule;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.web.KeptPage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\u0010HÆ\u0003Jk\u0010*\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0010HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00060"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleInputs;", "", "runs", "", "Lcom/wangzan101/mika/capsule/CapsuleRun;", "mode", "Lcom/wangzan101/mika/capsule/CapsuleMode;", "mikaInForeground", "", "screenInteractive", "serviceAvailable", "cardOpen", AppsAfterTask.KEY_KEPT, "Lcom/wangzan101/mika/cap/web/KeptPage;", "fullscreen", "notices", "", "<init>", "(Ljava/util/List;Lcom/wangzan101/mika/capsule/CapsuleMode;ZZZZLcom/wangzan101/mika/cap/web/KeptPage;ZI)V", "getRuns", "()Ljava/util/List;", "getMode", "()Lcom/wangzan101/mika/capsule/CapsuleMode;", "getMikaInForeground", "()Z", "getScreenInteractive", "getServiceAvailable", "getCardOpen", "getKept", "()Lcom/wangzan101/mika/cap/web/KeptPage;", "getFullscreen", "getNotices", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CapsuleInputs {
    public static final int $stable = 8;
    private final boolean cardOpen;
    private final boolean fullscreen;
    private final KeptPage kept;
    private final boolean mikaInForeground;
    private final CapsuleMode mode;
    private final int notices;
    private final List<CapsuleRun> runs;
    private final boolean screenInteractive;
    private final boolean serviceAvailable;

    public final List<CapsuleRun> component1() {
        return this.runs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CapsuleMode getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getMikaInForeground() {
        return this.mikaInForeground;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getScreenInteractive() {
        return this.screenInteractive;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getServiceAvailable() {
        return this.serviceAvailable;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getCardOpen() {
        return this.cardOpen;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final KeptPage getKept() {
        return this.kept;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getFullscreen() {
        return this.fullscreen;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getNotices() {
        return this.notices;
    }

    public final CapsuleInputs copy(List<CapsuleRun> runs, CapsuleMode mode, boolean mikaInForeground, boolean screenInteractive, boolean serviceAvailable, boolean cardOpen, KeptPage kept, boolean fullscreen, int notices) {
        Intrinsics.checkNotNullParameter(runs, "runs");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new CapsuleInputs(runs, mode, mikaInForeground, screenInteractive, serviceAvailable, cardOpen, kept, fullscreen, notices);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CapsuleInputs)) {
            return false;
        }
        CapsuleInputs capsuleInputs = (CapsuleInputs) other;
        return Intrinsics.areEqual(this.runs, capsuleInputs.runs) && this.mode == capsuleInputs.mode && this.mikaInForeground == capsuleInputs.mikaInForeground && this.screenInteractive == capsuleInputs.screenInteractive && this.serviceAvailable == capsuleInputs.serviceAvailable && this.cardOpen == capsuleInputs.cardOpen && Intrinsics.areEqual(this.kept, capsuleInputs.kept) && this.fullscreen == capsuleInputs.fullscreen && this.notices == capsuleInputs.notices;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.runs.hashCode() * 31) + this.mode.hashCode()) * 31) + Boolean.hashCode(this.mikaInForeground)) * 31) + Boolean.hashCode(this.screenInteractive)) * 31) + Boolean.hashCode(this.serviceAvailable)) * 31) + Boolean.hashCode(this.cardOpen)) * 31;
        KeptPage keptPage = this.kept;
        return ((((iHashCode + (keptPage == null ? 0 : keptPage.hashCode())) * 31) + Boolean.hashCode(this.fullscreen)) * 31) + Integer.hashCode(this.notices);
    }

    public String toString() {
        return "CapsuleInputs(runs=" + this.runs + ", mode=" + this.mode + ", mikaInForeground=" + this.mikaInForeground + ", screenInteractive=" + this.screenInteractive + ", serviceAvailable=" + this.serviceAvailable + ", cardOpen=" + this.cardOpen + ", kept=" + this.kept + ", fullscreen=" + this.fullscreen + ", notices=" + this.notices + ")";
    }

    public CapsuleInputs(List<CapsuleRun> runs, CapsuleMode mode, boolean z, boolean z2, boolean z3, boolean z4, KeptPage keptPage, boolean z5, int i) {
        Intrinsics.checkNotNullParameter(runs, "runs");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.runs = runs;
        this.mode = mode;
        this.mikaInForeground = z;
        this.screenInteractive = z2;
        this.serviceAvailable = z3;
        this.cardOpen = z4;
        this.kept = keptPage;
        this.fullscreen = z5;
        this.notices = i;
    }

    public /* synthetic */ CapsuleInputs(List list, CapsuleMode capsuleMode, boolean z, boolean z2, boolean z3, boolean z4, KeptPage keptPage, boolean z5, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, capsuleMode, z, z2, z3, (i2 & 32) != 0 ? false : z4, (i2 & 64) != 0 ? null : keptPage, (i2 & 128) != 0 ? false : z5, (i2 & 256) != 0 ? 0 : i);
    }

    public final List<CapsuleRun> getRuns() {
        return this.runs;
    }

    public final CapsuleMode getMode() {
        return this.mode;
    }

    public final boolean getMikaInForeground() {
        return this.mikaInForeground;
    }

    public final boolean getScreenInteractive() {
        return this.screenInteractive;
    }

    public final boolean getServiceAvailable() {
        return this.serviceAvailable;
    }

    public final boolean getCardOpen() {
        return this.cardOpen;
    }

    public final KeptPage getKept() {
        return this.kept;
    }

    public final boolean getFullscreen() {
        return this.fullscreen;
    }

    public final int getNotices() {
        return this.notices;
    }
}
