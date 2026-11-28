package com.wangzan101.mika.files.ui;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.chat.FileSource;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003Jr\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u00101J\u0013\u00102\u001a\u00020\u000b2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u00067"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryRow;", "", "key", "", "name", "size", MainScreenWatch.KEY_AT, "", "conversations", "", "input", "", "handle", "Lcom/wangzan101/mika/files/ui/LibraryFileHandle;", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/chat/FileSource;", "deviceImport", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;ZLcom/wangzan101/mika/files/ui/LibraryFileHandle;Lcom/wangzan101/mika/chat/FileSource;Z)V", "getKey", "()Ljava/lang/String;", "getName", "getSize", "getAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getConversations", "()Ljava/util/List;", "getInput", "()Z", "getHandle", "()Lcom/wangzan101/mika/files/ui/LibraryFileHandle;", "getSource", "()Lcom/wangzan101/mika/chat/FileSource;", "getDeviceImport", "type", "Lcom/wangzan101/mika/files/ui/LibraryFileType;", "getType", "()Lcom/wangzan101/mika/files/ui/LibraryFileType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;ZLcom/wangzan101/mika/files/ui/LibraryFileHandle;Lcom/wangzan101/mika/chat/FileSource;Z)Lcom/wangzan101/mika/files/ui/LibraryRow;", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LibraryRow {
    public static final int $stable = 8;
    private final Long at;
    private final List<String> conversations;
    private final boolean deviceImport;
    private final LibraryFileHandle handle;
    private final boolean input;
    private final String key;
    private final String name;
    private final String size;
    private final FileSource source;
    private final LibraryFileType type;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getAt() {
        return this.at;
    }

    public final List<String> component5() {
        return this.conversations;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LibraryFileHandle getHandle() {
        return this.handle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final FileSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getDeviceImport() {
        return this.deviceImport;
    }

    public final LibraryRow copy(String key, String name, String size, Long at, List<String> conversations, boolean input, LibraryFileHandle handle, FileSource source, boolean deviceImport) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Intrinsics.checkNotNullParameter(handle, "handle");
        return new LibraryRow(key, name, size, at, conversations, input, handle, source, deviceImport);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LibraryRow)) {
            return false;
        }
        LibraryRow libraryRow = (LibraryRow) other;
        return Intrinsics.areEqual(this.key, libraryRow.key) && Intrinsics.areEqual(this.name, libraryRow.name) && Intrinsics.areEqual(this.size, libraryRow.size) && Intrinsics.areEqual(this.at, libraryRow.at) && Intrinsics.areEqual(this.conversations, libraryRow.conversations) && this.input == libraryRow.input && Intrinsics.areEqual(this.handle, libraryRow.handle) && Intrinsics.areEqual(this.source, libraryRow.source) && this.deviceImport == libraryRow.deviceImport;
    }

    public int hashCode() {
        int iHashCode = ((((this.key.hashCode() * 31) + this.name.hashCode()) * 31) + this.size.hashCode()) * 31;
        Long l = this.at;
        int iHashCode2 = (((((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.conversations.hashCode()) * 31) + Boolean.hashCode(this.input)) * 31) + this.handle.hashCode()) * 31;
        FileSource fileSource = this.source;
        return ((iHashCode2 + (fileSource != null ? fileSource.hashCode() : 0)) * 31) + Boolean.hashCode(this.deviceImport);
    }

    public String toString() {
        return "LibraryRow(key=" + this.key + ", name=" + this.name + ", size=" + this.size + ", at=" + this.at + ", conversations=" + this.conversations + ", input=" + this.input + ", handle=" + this.handle + ", source=" + this.source + ", deviceImport=" + this.deviceImport + ")";
    }

    public LibraryRow(String key, String name, String size, Long l, List<String> conversations, boolean z, LibraryFileHandle handle, FileSource fileSource, boolean z2) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.key = key;
        this.name = name;
        this.size = size;
        this.at = l;
        this.conversations = conversations;
        this.input = z;
        this.handle = handle;
        this.source = fileSource;
        this.deviceImport = z2;
        this.type = LibraryFileType.INSTANCE.of(name);
    }

    public /* synthetic */ LibraryRow(String str, String str2, String str3, Long l, List list, boolean z, LibraryFileHandle libraryFileHandle, FileSource fileSource, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, l, list, z, libraryFileHandle, fileSource, (i & 256) != 0 ? false : z2);
    }

    public final String getKey() {
        return this.key;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSize() {
        return this.size;
    }

    public final Long getAt() {
        return this.at;
    }

    public final List<String> getConversations() {
        return this.conversations;
    }

    public final boolean getInput() {
        return this.input;
    }

    public final LibraryFileHandle getHandle() {
        return this.handle;
    }

    public final FileSource getSource() {
        return this.source;
    }

    public final boolean getDeviceImport() {
        return this.deviceImport;
    }

    public final LibraryFileType getType() {
        return this.type;
    }
}
