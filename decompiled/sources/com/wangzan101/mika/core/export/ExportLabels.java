package com.wangzan101.mika.core.export;

import androidx.core.os.EnvironmentCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportLabels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\bI\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 R2\u00020\u0001:\u0001RB¿\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003Jï\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u0003HÆ\u0001J\u0013\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010O\u001a\u00020PHÖ\u0001J\t\u0010Q\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001dR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001dR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001dR\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001dR\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001d¨\u0006S"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportLabels;", "", "user", "", "mika", "steer", TaskService.EXTRA_ANSWER, "toolSteps", "attachments", "screens", "files", "quote", "page", "exportedAt", ProviderStore.USE_MODEL, EnvironmentCompat.MEDIA_UNKNOWN, "warnings", "truncated", "missingAsset", "tooLarge", "runRecordMissing", "unverified", "notDone", RemoteStatus.CANCELLED, "toolError", "step", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUser", "()Ljava/lang/String;", "getMika", "getSteer", "getAnswer", "getToolSteps", "getAttachments", "getScreens", "getFiles", "getQuote", "getPage", "getExportedAt", "getModel", "getUnknown", "getWarnings", "getTruncated", "getMissingAsset", "getTooLarge", "getRunRecordMissing", "getUnverified", "getNotDone", "getCancelled", "getToolError", "getStep", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExportLabels {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ExportLabels English = new ExportLabels("User", "Saux", "Message during the task", "Answer", "Tool steps", "Attachments", "Screenshots", "Files", "Quoted", "From page", "Exported", ExifInterface.TAG_MODEL, "Unknown", "Warnings", "truncated, original length %d", "Missing: %s", "Too large: %s", "Run record no longer available", "Not verified: %s", "Not done: %s", "Cancelled", "Error", "Step %d");
    private final String answer;
    private final String attachments;
    private final String cancelled;
    private final String exportedAt;
    private final String files;
    private final String mika;
    private final String missingAsset;
    private final String model;
    private final String notDone;
    private final String page;
    private final String quote;
    private final String runRecordMissing;
    private final String screens;
    private final String steer;
    private final String step;
    private final String tooLarge;
    private final String toolError;
    private final String toolSteps;
    private final String truncated;
    private final String unknown;
    private final String unverified;
    private final String user;
    private final String warnings;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPage() {
        return this.page;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getExportedAt() {
        return this.exportedAt;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getUnknown() {
        return this.unknown;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getWarnings() {
        return this.warnings;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getTruncated() {
        return this.truncated;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getMissingAsset() {
        return this.missingAsset;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getTooLarge() {
        return this.tooLarge;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getRunRecordMissing() {
        return this.runRecordMissing;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getUnverified() {
        return this.unverified;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMika() {
        return this.mika;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getNotDone() {
        return this.notDone;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getCancelled() {
        return this.cancelled;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getToolError() {
        return this.toolError;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSteer() {
        return this.steer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAnswer() {
        return this.answer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getToolSteps() {
        return this.toolSteps;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAttachments() {
        return this.attachments;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getScreens() {
        return this.screens;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFiles() {
        return this.files;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getQuote() {
        return this.quote;
    }

    public final ExportLabels copy(String user, String mika, String steer, String answer, String toolSteps, String attachments, String screens, String files, String quote, String page, String exportedAt, String model, String unknown, String warnings, String truncated, String missingAsset, String tooLarge, String runRecordMissing, String unverified, String notDone, String cancelled, String toolError, String step) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(mika, "mika");
        Intrinsics.checkNotNullParameter(steer, "steer");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(toolSteps, "toolSteps");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(screens, "screens");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(quote, "quote");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(exportedAt, "exportedAt");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(unknown, "unknown");
        Intrinsics.checkNotNullParameter(warnings, "warnings");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        Intrinsics.checkNotNullParameter(missingAsset, "missingAsset");
        Intrinsics.checkNotNullParameter(tooLarge, "tooLarge");
        Intrinsics.checkNotNullParameter(runRecordMissing, "runRecordMissing");
        Intrinsics.checkNotNullParameter(unverified, "unverified");
        Intrinsics.checkNotNullParameter(notDone, "notDone");
        Intrinsics.checkNotNullParameter(cancelled, "cancelled");
        Intrinsics.checkNotNullParameter(toolError, "toolError");
        Intrinsics.checkNotNullParameter(step, "step");
        return new ExportLabels(user, mika, steer, answer, toolSteps, attachments, screens, files, quote, page, exportedAt, model, unknown, warnings, truncated, missingAsset, tooLarge, runRecordMissing, unverified, notDone, cancelled, toolError, step);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportLabels)) {
            return false;
        }
        ExportLabels exportLabels = (ExportLabels) other;
        return Intrinsics.areEqual(this.user, exportLabels.user) && Intrinsics.areEqual(this.mika, exportLabels.mika) && Intrinsics.areEqual(this.steer, exportLabels.steer) && Intrinsics.areEqual(this.answer, exportLabels.answer) && Intrinsics.areEqual(this.toolSteps, exportLabels.toolSteps) && Intrinsics.areEqual(this.attachments, exportLabels.attachments) && Intrinsics.areEqual(this.screens, exportLabels.screens) && Intrinsics.areEqual(this.files, exportLabels.files) && Intrinsics.areEqual(this.quote, exportLabels.quote) && Intrinsics.areEqual(this.page, exportLabels.page) && Intrinsics.areEqual(this.exportedAt, exportLabels.exportedAt) && Intrinsics.areEqual(this.model, exportLabels.model) && Intrinsics.areEqual(this.unknown, exportLabels.unknown) && Intrinsics.areEqual(this.warnings, exportLabels.warnings) && Intrinsics.areEqual(this.truncated, exportLabels.truncated) && Intrinsics.areEqual(this.missingAsset, exportLabels.missingAsset) && Intrinsics.areEqual(this.tooLarge, exportLabels.tooLarge) && Intrinsics.areEqual(this.runRecordMissing, exportLabels.runRecordMissing) && Intrinsics.areEqual(this.unverified, exportLabels.unverified) && Intrinsics.areEqual(this.notDone, exportLabels.notDone) && Intrinsics.areEqual(this.cancelled, exportLabels.cancelled) && Intrinsics.areEqual(this.toolError, exportLabels.toolError) && Intrinsics.areEqual(this.step, exportLabels.step);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((this.user.hashCode() * 31) + this.mika.hashCode()) * 31) + this.steer.hashCode()) * 31) + this.answer.hashCode()) * 31) + this.toolSteps.hashCode()) * 31) + this.attachments.hashCode()) * 31) + this.screens.hashCode()) * 31) + this.files.hashCode()) * 31) + this.quote.hashCode()) * 31) + this.page.hashCode()) * 31) + this.exportedAt.hashCode()) * 31) + this.model.hashCode()) * 31) + this.unknown.hashCode()) * 31) + this.warnings.hashCode()) * 31) + this.truncated.hashCode()) * 31) + this.missingAsset.hashCode()) * 31) + this.tooLarge.hashCode()) * 31) + this.runRecordMissing.hashCode()) * 31) + this.unverified.hashCode()) * 31) + this.notDone.hashCode()) * 31) + this.cancelled.hashCode()) * 31) + this.toolError.hashCode()) * 31) + this.step.hashCode();
    }

    public String toString() {
        return "ExportLabels(user=" + this.user + ", mika=" + this.mika + ", steer=" + this.steer + ", answer=" + this.answer + ", toolSteps=" + this.toolSteps + ", attachments=" + this.attachments + ", screens=" + this.screens + ", files=" + this.files + ", quote=" + this.quote + ", page=" + this.page + ", exportedAt=" + this.exportedAt + ", model=" + this.model + ", unknown=" + this.unknown + ", warnings=" + this.warnings + ", truncated=" + this.truncated + ", missingAsset=" + this.missingAsset + ", tooLarge=" + this.tooLarge + ", runRecordMissing=" + this.runRecordMissing + ", unverified=" + this.unverified + ", notDone=" + this.notDone + ", cancelled=" + this.cancelled + ", toolError=" + this.toolError + ", step=" + this.step + ")";
    }

    public ExportLabels(String user, String mika, String steer, String answer, String toolSteps, String attachments, String screens, String files, String quote, String page, String exportedAt, String model, String unknown, String warnings, String truncated, String missingAsset, String tooLarge, String runRecordMissing, String unverified, String notDone, String cancelled, String toolError, String step) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(mika, "mika");
        Intrinsics.checkNotNullParameter(steer, "steer");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(toolSteps, "toolSteps");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(screens, "screens");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(quote, "quote");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(exportedAt, "exportedAt");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(unknown, "unknown");
        Intrinsics.checkNotNullParameter(warnings, "warnings");
        Intrinsics.checkNotNullParameter(truncated, "truncated");
        Intrinsics.checkNotNullParameter(missingAsset, "missingAsset");
        Intrinsics.checkNotNullParameter(tooLarge, "tooLarge");
        Intrinsics.checkNotNullParameter(runRecordMissing, "runRecordMissing");
        Intrinsics.checkNotNullParameter(unverified, "unverified");
        Intrinsics.checkNotNullParameter(notDone, "notDone");
        Intrinsics.checkNotNullParameter(cancelled, "cancelled");
        Intrinsics.checkNotNullParameter(toolError, "toolError");
        Intrinsics.checkNotNullParameter(step, "step");
        this.user = user;
        this.mika = mika;
        this.steer = steer;
        this.answer = answer;
        this.toolSteps = toolSteps;
        this.attachments = attachments;
        this.screens = screens;
        this.files = files;
        this.quote = quote;
        this.page = page;
        this.exportedAt = exportedAt;
        this.model = model;
        this.unknown = unknown;
        this.warnings = warnings;
        this.truncated = truncated;
        this.missingAsset = missingAsset;
        this.tooLarge = tooLarge;
        this.runRecordMissing = runRecordMissing;
        this.unverified = unverified;
        this.notDone = notDone;
        this.cancelled = cancelled;
        this.toolError = toolError;
        this.step = step;
    }

    public final String getUser() {
        return this.user;
    }

    public final String getMika() {
        return this.mika;
    }

    public final String getSteer() {
        return this.steer;
    }

    public final String getAnswer() {
        return this.answer;
    }

    public final String getToolSteps() {
        return this.toolSteps;
    }

    public final String getAttachments() {
        return this.attachments;
    }

    public final String getScreens() {
        return this.screens;
    }

    public final String getFiles() {
        return this.files;
    }

    public final String getQuote() {
        return this.quote;
    }

    public final String getPage() {
        return this.page;
    }

    public final String getExportedAt() {
        return this.exportedAt;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getUnknown() {
        return this.unknown;
    }

    public final String getWarnings() {
        return this.warnings;
    }

    public final String getTruncated() {
        return this.truncated;
    }

    public final String getMissingAsset() {
        return this.missingAsset;
    }

    public final String getTooLarge() {
        return this.tooLarge;
    }

    public final String getRunRecordMissing() {
        return this.runRecordMissing;
    }

    public final String getUnverified() {
        return this.unverified;
    }

    public final String getNotDone() {
        return this.notDone;
    }

    public final String getCancelled() {
        return this.cancelled;
    }

    public final String getToolError() {
        return this.toolError;
    }

    public final String getStep() {
        return this.step;
    }

    /* JADX INFO: compiled from: ExportLabels.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportLabels$Companion;", "", "<init>", "()V", "English", "Lcom/wangzan101/mika/core/export/ExportLabels;", "getEnglish", "()Lcom/wangzan101/mika/core/export/ExportLabels;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ExportLabels getEnglish() {
            return ExportLabels.English;
        }
    }
}
