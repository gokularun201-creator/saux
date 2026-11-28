package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportContracts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportMeta;", "", TerminalActivity.EXTRA_CONVERSATION, "", TerminalActivity.EXTRA_TITLE, "exportedAtMs", "", "appVersion", "language", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "getConversationId", "()Ljava/lang/String;", "getTitle", "getExportedAtMs", "()J", "getAppVersion", "getLanguage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExportMeta {
    private final String appVersion;
    private final String conversationId;
    private final long exportedAtMs;
    private final String language;
    private final String title;

    public static /* synthetic */ ExportMeta copy$default(ExportMeta exportMeta, String str, String str2, long j, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = exportMeta.conversationId;
        }
        if ((i & 2) != 0) {
            str2 = exportMeta.title;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            j = exportMeta.exportedAtMs;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            str3 = exportMeta.appVersion;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            str4 = exportMeta.language;
        }
        return exportMeta.copy(str, str5, j2, str6, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getExportedAtMs() {
        return this.exportedAtMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    public final ExportMeta copy(String conversationId, String title, long exportedAtMs, String appVersion, String language) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(language, "language");
        return new ExportMeta(conversationId, title, exportedAtMs, appVersion, language);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportMeta)) {
            return false;
        }
        ExportMeta exportMeta = (ExportMeta) other;
        return Intrinsics.areEqual(this.conversationId, exportMeta.conversationId) && Intrinsics.areEqual(this.title, exportMeta.title) && this.exportedAtMs == exportMeta.exportedAtMs && Intrinsics.areEqual(this.appVersion, exportMeta.appVersion) && Intrinsics.areEqual(this.language, exportMeta.language);
    }

    public int hashCode() {
        return (((((((this.conversationId.hashCode() * 31) + this.title.hashCode()) * 31) + Long.hashCode(this.exportedAtMs)) * 31) + this.appVersion.hashCode()) * 31) + this.language.hashCode();
    }

    public String toString() {
        return "ExportMeta(conversationId=" + this.conversationId + ", title=" + this.title + ", exportedAtMs=" + this.exportedAtMs + ", appVersion=" + this.appVersion + ", language=" + this.language + ")";
    }

    public ExportMeta(String conversationId, String title, long j, String appVersion, String language) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(language, "language");
        this.conversationId = conversationId;
        this.title = title;
        this.exportedAtMs = j;
        this.appVersion = appVersion;
        this.language = language;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getExportedAtMs() {
        return this.exportedAtMs;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getLanguage() {
        return this.language;
    }
}
