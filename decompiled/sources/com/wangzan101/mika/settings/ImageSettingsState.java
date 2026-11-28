package com.wangzan101.mika.settings;

import com.wangzan101.mika.pocket.PocketGuardManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageModelSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0001%BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0007HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/settings/ImageSettingsState;", "", PocketGuardManager.ENABLED, "", "choice", "Lcom/wangzan101/mika/settings/ImageChoice;", "maxPerTask", "", "saveEnabled", "askBeforeSave", "askBeforeGenerate", "supportsEdit", "<init>", "(ZLcom/wangzan101/mika/settings/ImageChoice;IZZZZ)V", "getEnabled", "()Z", "getChoice", "()Lcom/wangzan101/mika/settings/ImageChoice;", "getMaxPerTask", "()I", "getSaveEnabled", "getAskBeforeSave", "getAskBeforeGenerate", "getSupportsEdit", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ImageSettingsState {
    public static final int $stable = 0;
    public static final int DEFAULT_MAX_PER_TASK = 8;
    public static final int MAX_PER_TASK_LIMIT = 50;
    private final boolean askBeforeGenerate;
    private final boolean askBeforeSave;
    private final ImageChoice choice;
    private final boolean enabled;
    private final int maxPerTask;
    private final boolean saveEnabled;
    private final boolean supportsEdit;

    public ImageSettingsState() {
        this(false, null, 0, false, false, false, false, 127, null);
    }

    public static /* synthetic */ ImageSettingsState copy$default(ImageSettingsState imageSettingsState, boolean z, ImageChoice imageChoice, int i, boolean z2, boolean z3, boolean z4, boolean z5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = imageSettingsState.enabled;
        }
        if ((i2 & 2) != 0) {
            imageChoice = imageSettingsState.choice;
        }
        ImageChoice imageChoice2 = imageChoice;
        if ((i2 & 4) != 0) {
            i = imageSettingsState.maxPerTask;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            z2 = imageSettingsState.saveEnabled;
        }
        boolean z6 = z2;
        if ((i2 & 16) != 0) {
            z3 = imageSettingsState.askBeforeSave;
        }
        boolean z7 = z3;
        if ((i2 & 32) != 0) {
            z4 = imageSettingsState.askBeforeGenerate;
        }
        boolean z8 = z4;
        if ((i2 & 64) != 0) {
            z5 = imageSettingsState.supportsEdit;
        }
        return imageSettingsState.copy(z, imageChoice2, i3, z6, z7, z8, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageChoice getChoice() {
        return this.choice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMaxPerTask() {
        return this.maxPerTask;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getSaveEnabled() {
        return this.saveEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAskBeforeSave() {
        return this.askBeforeSave;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getAskBeforeGenerate() {
        return this.askBeforeGenerate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getSupportsEdit() {
        return this.supportsEdit;
    }

    public final ImageSettingsState copy(boolean enabled, ImageChoice choice, int maxPerTask, boolean saveEnabled, boolean askBeforeSave, boolean askBeforeGenerate, boolean supportsEdit) {
        return new ImageSettingsState(enabled, choice, maxPerTask, saveEnabled, askBeforeSave, askBeforeGenerate, supportsEdit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageSettingsState)) {
            return false;
        }
        ImageSettingsState imageSettingsState = (ImageSettingsState) other;
        return this.enabled == imageSettingsState.enabled && Intrinsics.areEqual(this.choice, imageSettingsState.choice) && this.maxPerTask == imageSettingsState.maxPerTask && this.saveEnabled == imageSettingsState.saveEnabled && this.askBeforeSave == imageSettingsState.askBeforeSave && this.askBeforeGenerate == imageSettingsState.askBeforeGenerate && this.supportsEdit == imageSettingsState.supportsEdit;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        ImageChoice imageChoice = this.choice;
        return ((((((((((iHashCode + (imageChoice == null ? 0 : imageChoice.hashCode())) * 31) + Integer.hashCode(this.maxPerTask)) * 31) + Boolean.hashCode(this.saveEnabled)) * 31) + Boolean.hashCode(this.askBeforeSave)) * 31) + Boolean.hashCode(this.askBeforeGenerate)) * 31) + Boolean.hashCode(this.supportsEdit);
    }

    public String toString() {
        return "ImageSettingsState(enabled=" + this.enabled + ", choice=" + this.choice + ", maxPerTask=" + this.maxPerTask + ", saveEnabled=" + this.saveEnabled + ", askBeforeSave=" + this.askBeforeSave + ", askBeforeGenerate=" + this.askBeforeGenerate + ", supportsEdit=" + this.supportsEdit + ")";
    }

    public ImageSettingsState(boolean z, ImageChoice imageChoice, int i, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.enabled = z;
        this.choice = imageChoice;
        this.maxPerTask = i;
        this.saveEnabled = z2;
        this.askBeforeSave = z3;
        this.askBeforeGenerate = z4;
        this.supportsEdit = z5;
    }

    public /* synthetic */ ImageSettingsState(boolean z, ImageChoice imageChoice, int i, boolean z2, boolean z3, boolean z4, boolean z5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? null : imageChoice, (i2 & 4) != 0 ? 8 : i, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? true : z3, (i2 & 32) != 0 ? false : z4, (i2 & 64) != 0 ? true : z5);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final ImageChoice getChoice() {
        return this.choice;
    }

    public final int getMaxPerTask() {
        return this.maxPerTask;
    }

    public final boolean getSaveEnabled() {
        return this.saveEnabled;
    }

    public final boolean getAskBeforeSave() {
        return this.askBeforeSave;
    }

    public final boolean getAskBeforeGenerate() {
        return this.askBeforeGenerate;
    }

    public final boolean getSupportsEdit() {
        return this.supportsEdit;
    }
}
