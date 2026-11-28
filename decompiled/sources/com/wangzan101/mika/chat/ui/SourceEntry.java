package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SourceViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003JG\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/chat/ui/SourceEntry;", "", "step", "", "place", "", TerminalActivity.EXTRA_TITLE, "text", "screenshots", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getStep", "()I", "getPlace", "()Ljava/lang/String;", "getTitle", "getText", "getScreenshots", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SourceEntry {
    public static final int $stable = 8;
    private final String place;
    private final List<Integer> screenshots;
    private final int step;
    private final String text;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SourceEntry copy$default(SourceEntry sourceEntry, int i, String str, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sourceEntry.step;
        }
        if ((i2 & 2) != 0) {
            str = sourceEntry.place;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = sourceEntry.title;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            str3 = sourceEntry.text;
        }
        String str6 = str3;
        if ((i2 & 16) != 0) {
            list = sourceEntry.screenshots;
        }
        return sourceEntry.copy(i, str4, str5, str6, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlace() {
        return this.place;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<Integer> component5() {
        return this.screenshots;
    }

    public final SourceEntry copy(int step, String place, String title, String text, List<Integer> screenshots) {
        Intrinsics.checkNotNullParameter(screenshots, "screenshots");
        return new SourceEntry(step, place, title, text, screenshots);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SourceEntry)) {
            return false;
        }
        SourceEntry sourceEntry = (SourceEntry) other;
        return this.step == sourceEntry.step && Intrinsics.areEqual(this.place, sourceEntry.place) && Intrinsics.areEqual(this.title, sourceEntry.title) && Intrinsics.areEqual(this.text, sourceEntry.text) && Intrinsics.areEqual(this.screenshots, sourceEntry.screenshots);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.step) * 31;
        String str = this.place;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.screenshots.hashCode();
    }

    public String toString() {
        return "SourceEntry(step=" + this.step + ", place=" + this.place + ", title=" + this.title + ", text=" + this.text + ", screenshots=" + this.screenshots + ")";
    }

    public SourceEntry(int i, String str, String str2, String str3, List<Integer> screenshots) {
        Intrinsics.checkNotNullParameter(screenshots, "screenshots");
        this.step = i;
        this.place = str;
        this.title = str2;
        this.text = str3;
        this.screenshots = screenshots;
    }

    public final int getStep() {
        return this.step;
    }

    public final String getPlace() {
        return this.place;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getText() {
        return this.text;
    }

    public final List<Integer> getScreenshots() {
        return this.screenshots;
    }
}
