package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportContracts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportContent;", "", "includeToolSteps", "", "includeAttachments", "includeScreens", "includeTimestamps", "includeModel", "includeSystemPrompt", "redaction", "Lcom/wangzan101/mika/core/export/RedactionLevel;", "<init>", "(ZZZZZZLcom/wangzan101/mika/core/export/RedactionLevel;)V", "getIncludeToolSteps", "()Z", "getIncludeAttachments", "getIncludeScreens", "getIncludeTimestamps", "getIncludeModel", "getIncludeSystemPrompt", "getRedaction", "()Lcom/wangzan101/mika/core/export/RedactionLevel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExportContent {
    private final boolean includeAttachments;
    private final boolean includeModel;
    private final boolean includeScreens;
    private final boolean includeSystemPrompt;
    private final boolean includeTimestamps;
    private final boolean includeToolSteps;
    private final RedactionLevel redaction;

    public ExportContent() {
        this(false, false, false, false, false, false, null, 127, null);
    }

    public static /* synthetic */ ExportContent copy$default(ExportContent exportContent, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, RedactionLevel redactionLevel, int i, Object obj) {
        if ((i & 1) != 0) {
            z = exportContent.includeToolSteps;
        }
        if ((i & 2) != 0) {
            z2 = exportContent.includeAttachments;
        }
        boolean z7 = z2;
        if ((i & 4) != 0) {
            z3 = exportContent.includeScreens;
        }
        boolean z8 = z3;
        if ((i & 8) != 0) {
            z4 = exportContent.includeTimestamps;
        }
        boolean z9 = z4;
        if ((i & 16) != 0) {
            z5 = exportContent.includeModel;
        }
        boolean z10 = z5;
        if ((i & 32) != 0) {
            z6 = exportContent.includeSystemPrompt;
        }
        boolean z11 = z6;
        if ((i & 64) != 0) {
            redactionLevel = exportContent.redaction;
        }
        return exportContent.copy(z, z7, z8, z9, z10, z11, redactionLevel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIncludeToolSteps() {
        return this.includeToolSteps;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIncludeAttachments() {
        return this.includeAttachments;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIncludeScreens() {
        return this.includeScreens;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIncludeTimestamps() {
        return this.includeTimestamps;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIncludeModel() {
        return this.includeModel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIncludeSystemPrompt() {
        return this.includeSystemPrompt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final RedactionLevel getRedaction() {
        return this.redaction;
    }

    public final ExportContent copy(boolean includeToolSteps, boolean includeAttachments, boolean includeScreens, boolean includeTimestamps, boolean includeModel, boolean includeSystemPrompt, RedactionLevel redaction) {
        Intrinsics.checkNotNullParameter(redaction, "redaction");
        return new ExportContent(includeToolSteps, includeAttachments, includeScreens, includeTimestamps, includeModel, includeSystemPrompt, redaction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportContent)) {
            return false;
        }
        ExportContent exportContent = (ExportContent) other;
        return this.includeToolSteps == exportContent.includeToolSteps && this.includeAttachments == exportContent.includeAttachments && this.includeScreens == exportContent.includeScreens && this.includeTimestamps == exportContent.includeTimestamps && this.includeModel == exportContent.includeModel && this.includeSystemPrompt == exportContent.includeSystemPrompt && this.redaction == exportContent.redaction;
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.includeToolSteps) * 31) + Boolean.hashCode(this.includeAttachments)) * 31) + Boolean.hashCode(this.includeScreens)) * 31) + Boolean.hashCode(this.includeTimestamps)) * 31) + Boolean.hashCode(this.includeModel)) * 31) + Boolean.hashCode(this.includeSystemPrompt)) * 31) + this.redaction.hashCode();
    }

    public String toString() {
        return "ExportContent(includeToolSteps=" + this.includeToolSteps + ", includeAttachments=" + this.includeAttachments + ", includeScreens=" + this.includeScreens + ", includeTimestamps=" + this.includeTimestamps + ", includeModel=" + this.includeModel + ", includeSystemPrompt=" + this.includeSystemPrompt + ", redaction=" + this.redaction + ")";
    }

    public ExportContent(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, RedactionLevel redaction) {
        Intrinsics.checkNotNullParameter(redaction, "redaction");
        this.includeToolSteps = z;
        this.includeAttachments = z2;
        this.includeScreens = z3;
        this.includeTimestamps = z4;
        this.includeModel = z5;
        this.includeSystemPrompt = z6;
        this.redaction = redaction;
    }

    public final boolean getIncludeToolSteps() {
        return this.includeToolSteps;
    }

    public final boolean getIncludeAttachments() {
        return this.includeAttachments;
    }

    public final boolean getIncludeScreens() {
        return this.includeScreens;
    }

    public final boolean getIncludeTimestamps() {
        return this.includeTimestamps;
    }

    public final boolean getIncludeModel() {
        return this.includeModel;
    }

    public final boolean getIncludeSystemPrompt() {
        return this.includeSystemPrompt;
    }

    public /* synthetic */ ExportContent(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, RedactionLevel redactionLevel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? false : z5, (i & 32) != 0 ? false : z6, (i & 64) != 0 ? RedactionLevel.Secrets : redactionLevel);
    }

    public final RedactionLevel getRedaction() {
        return this.redaction;
    }
}
