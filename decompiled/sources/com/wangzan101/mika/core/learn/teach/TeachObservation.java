package com.wangzan101.mika.core.learn.teach;

import androidx.autofill.HintConstants;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Teach.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\t\u0010+\u001a\u00020\u0010HÆ\u0003Jy\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010-\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0010HÖ\u0001J\t\u00100\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00061"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachObservation;", "", "atMs", "", "kind", "Lcom/wangzan101/mika/core/learn/teach/TeachEventKind;", "packageName", "", "className", TerminalActivity.EXTRA_TITLE, "text", "description", "viewId", HintConstants.AUTOFILL_HINT_PASSWORD, "", "displayId", "", "<init>", "(JLcom/wangzan101/mika/core/learn/teach/TeachEventKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V", "getAtMs", "()J", "getKind", "()Lcom/wangzan101/mika/core/learn/teach/TeachEventKind;", "getPackageName", "()Ljava/lang/String;", "getClassName", "getTitle", "getText", "getDescription", "getViewId", "getPassword", "()Z", "getDisplayId", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TeachObservation {
    private final long atMs;
    private final String className;
    private final String description;
    private final int displayId;
    private final TeachEventKind kind;
    private final String packageName;
    private final boolean password;
    private final String text;
    private final String title;
    private final String viewId;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getDisplayId() {
        return this.displayId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TeachEventKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClassName() {
        return this.className;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getPassword() {
        return this.password;
    }

    public final TeachObservation copy(long atMs, TeachEventKind kind, String packageName, String className, String title, String text, String description, String viewId, boolean password, int displayId) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new TeachObservation(atMs, kind, packageName, className, title, text, description, viewId, password, displayId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TeachObservation)) {
            return false;
        }
        TeachObservation teachObservation = (TeachObservation) other;
        return this.atMs == teachObservation.atMs && this.kind == teachObservation.kind && Intrinsics.areEqual(this.packageName, teachObservation.packageName) && Intrinsics.areEqual(this.className, teachObservation.className) && Intrinsics.areEqual(this.title, teachObservation.title) && Intrinsics.areEqual(this.text, teachObservation.text) && Intrinsics.areEqual(this.description, teachObservation.description) && Intrinsics.areEqual(this.viewId, teachObservation.viewId) && this.password == teachObservation.password && this.displayId == teachObservation.displayId;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.atMs) * 31) + this.kind.hashCode()) * 31;
        String str = this.packageName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.className;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.text;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.description;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.viewId;
        return ((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + Boolean.hashCode(this.password)) * 31) + Integer.hashCode(this.displayId);
    }

    public String toString() {
        return "TeachObservation(atMs=" + this.atMs + ", kind=" + this.kind + ", packageName=" + this.packageName + ", className=" + this.className + ", title=" + this.title + ", text=" + this.text + ", description=" + this.description + ", viewId=" + this.viewId + ", password=" + this.password + ", displayId=" + this.displayId + ")";
    }

    public TeachObservation(long j, TeachEventKind kind, String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.atMs = j;
        this.kind = kind;
        this.packageName = str;
        this.className = str2;
        this.title = str3;
        this.text = str4;
        this.description = str5;
        this.viewId = str6;
        this.password = z;
        this.displayId = i;
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final TeachEventKind getKind() {
        return this.kind;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getClassName() {
        return this.className;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getText() {
        return this.text;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getViewId() {
        return this.viewId;
    }

    public final boolean getPassword() {
        return this.password;
    }

    public final int getDisplayId() {
        return this.displayId;
    }
}
