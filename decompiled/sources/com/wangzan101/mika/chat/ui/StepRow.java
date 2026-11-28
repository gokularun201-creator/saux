package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatUiState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000f¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/chat/ui/StepRow;", "", "step", "", TerminalActivity.EXTRA_TITLE, "", "subtitle", "state", "Lcom/wangzan101/mika/chat/ui/StepState;", HelperHandoff.KEY_REASON, "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/chat/ui/StepState;Ljava/lang/String;)V", "getStep", "()I", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getState", "()Lcom/wangzan101/mika/chat/ui/StepState;", "getReason", "text", "getText", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StepRow {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String reason;
    private final StepState state;
    private final int step;
    private final String subtitle;
    private final String title;

    public static /* synthetic */ StepRow copy$default(StepRow stepRow, int i, String str, String str2, StepState stepState, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = stepRow.step;
        }
        if ((i2 & 2) != 0) {
            str = stepRow.title;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = stepRow.subtitle;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            stepState = stepRow.state;
        }
        StepState stepState2 = stepState;
        if ((i2 & 16) != 0) {
            str3 = stepRow.reason;
        }
        return stepRow.copy(i, str4, str5, stepState2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final StepState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final StepRow copy(int step, String title, String subtitle, StepState state, String reason) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new StepRow(step, title, subtitle, state, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepRow)) {
            return false;
        }
        StepRow stepRow = (StepRow) other;
        return this.step == stepRow.step && Intrinsics.areEqual(this.title, stepRow.title) && Intrinsics.areEqual(this.subtitle, stepRow.subtitle) && this.state == stepRow.state && Intrinsics.areEqual(this.reason, stepRow.reason);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.step) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.state.hashCode()) * 31) + this.reason.hashCode();
    }

    public String toString() {
        return "StepRow(step=" + this.step + ", title=" + this.title + ", subtitle=" + this.subtitle + ", state=" + this.state + ", reason=" + this.reason + ")";
    }

    public StepRow(int i, String title, String subtitle, StepState state, String reason) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.step = i;
        this.title = title;
        this.subtitle = subtitle;
        this.state = state;
        this.reason = reason;
    }

    public /* synthetic */ StepRow(int i, String str, String str2, StepState stepState, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, stepState, (i2 & 16) != 0 ? "" : str3);
    }

    public final String getReason() {
        return this.reason;
    }

    public final StepState getState() {
        return this.state;
    }

    public final int getStep() {
        return this.step;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getText() {
        if (Companion.shouldHideRawReason$app_release$default(INSTANCE, this.reason, false, 2, null)) {
            return this.title;
        }
        String str = this.reason;
        if (str.length() == 0) {
            str = this.title;
        }
        return str;
    }

    /* JADX INFO: compiled from: ChatUiState.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/chat/ui/StepRow$Companion;", "", "<init>", "()V", "shouldHideRawReason", "", HelperHandoff.KEY_REASON, "", "isChineseLocale", "shouldHideRawReason$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ boolean shouldHideRawReason$app_release$default(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = Intrinsics.areEqual(UiTextKt.uiLocale().getLanguage(), "zh");
            }
            return companion.shouldHideRawReason$app_release(str, z);
        }

        public final boolean shouldHideRawReason$app_release(String reason, boolean isChineseLocale) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            String str = reason;
            if (str.length() == 0 || isChineseLocale) {
                return false;
            }
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (19968 <= cCharAt && cCharAt < 40870) {
                    for (int i2 = 0; i2 < str.length(); i2++) {
                        char cCharAt2 = str.charAt(i2);
                        if (12352 <= cCharAt2 && cCharAt2 < 12544) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }
    }
}
