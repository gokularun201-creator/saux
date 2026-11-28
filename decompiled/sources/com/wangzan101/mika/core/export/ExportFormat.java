package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportContracts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportFormat;", "", "id", "", "nameKey", "mime", "extension", "defaultKind", "Lcom/wangzan101/mika/core/export/ExportKind;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/export/ExportKind;)V", "getId", "()Ljava/lang/String;", "getNameKey", "getMime", "getExtension", "getDefaultKind", "()Lcom/wangzan101/mika/core/export/ExportKind;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExportFormat {
    private final ExportKind defaultKind;
    private final String extension;
    private final String id;
    private final String mime;
    private final String nameKey;

    public static /* synthetic */ ExportFormat copy$default(ExportFormat exportFormat, String str, String str2, String str3, String str4, ExportKind exportKind, int i, Object obj) {
        if ((i & 1) != 0) {
            str = exportFormat.id;
        }
        if ((i & 2) != 0) {
            str2 = exportFormat.nameKey;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = exportFormat.mime;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = exportFormat.extension;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            exportKind = exportFormat.defaultKind;
        }
        return exportFormat.copy(str, str5, str6, str7, exportKind);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNameKey() {
        return this.nameKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMime() {
        return this.mime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExtension() {
        return this.extension;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ExportKind getDefaultKind() {
        return this.defaultKind;
    }

    public final ExportFormat copy(String id, String nameKey, String mime, String extension, ExportKind defaultKind) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(nameKey, "nameKey");
        Intrinsics.checkNotNullParameter(mime, "mime");
        Intrinsics.checkNotNullParameter(extension, "extension");
        Intrinsics.checkNotNullParameter(defaultKind, "defaultKind");
        return new ExportFormat(id, nameKey, mime, extension, defaultKind);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportFormat)) {
            return false;
        }
        ExportFormat exportFormat = (ExportFormat) other;
        return Intrinsics.areEqual(this.id, exportFormat.id) && Intrinsics.areEqual(this.nameKey, exportFormat.nameKey) && Intrinsics.areEqual(this.mime, exportFormat.mime) && Intrinsics.areEqual(this.extension, exportFormat.extension) && this.defaultKind == exportFormat.defaultKind;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.nameKey.hashCode()) * 31) + this.mime.hashCode()) * 31) + this.extension.hashCode()) * 31) + this.defaultKind.hashCode();
    }

    public String toString() {
        return "ExportFormat(id=" + this.id + ", nameKey=" + this.nameKey + ", mime=" + this.mime + ", extension=" + this.extension + ", defaultKind=" + this.defaultKind + ")";
    }

    public ExportFormat(String id, String nameKey, String mime, String extension, ExportKind defaultKind) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(nameKey, "nameKey");
        Intrinsics.checkNotNullParameter(mime, "mime");
        Intrinsics.checkNotNullParameter(extension, "extension");
        Intrinsics.checkNotNullParameter(defaultKind, "defaultKind");
        this.id = id;
        this.nameKey = nameKey;
        this.mime = mime;
        this.extension = extension;
        this.defaultKind = defaultKind;
    }

    public final String getId() {
        return this.id;
    }

    public final String getNameKey() {
        return this.nameKey;
    }

    public final String getMime() {
        return this.mime;
    }

    public final String getExtension() {
        return this.extension;
    }

    public /* synthetic */ ExportFormat(String str, String str2, String str3, String str4, ExportKind exportKind, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? ExportKind.SingleFile : exportKind);
    }

    public final ExportKind getDefaultKind() {
        return this.defaultKind;
    }
}
