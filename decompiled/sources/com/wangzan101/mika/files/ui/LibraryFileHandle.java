package com.wangzan101.mika.files.ui;

import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LibraryFileActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryFileHandle;", "", "Workspace", "Exported", "Lcom/wangzan101/mika/files/ui/LibraryFileHandle$Exported;", "Lcom/wangzan101/mika/files/ui/LibraryFileHandle$Workspace;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LibraryFileHandle {

    /* JADX INFO: compiled from: LibraryFileActions.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryFileHandle$Workspace;", "Lcom/wangzan101/mika/files/ui/LibraryFileHandle;", TerminalActivity.EXTRA_CONVERSATION, "", "path", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getConversationId", "()Ljava/lang/String;", "getPath", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Workspace implements LibraryFileHandle {
        public static final int $stable = 0;
        private final String conversationId;
        private final String path;

        public static /* synthetic */ Workspace copy$default(Workspace workspace, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = workspace.conversationId;
            }
            if ((i & 2) != 0) {
                str2 = workspace.path;
            }
            return workspace.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getConversationId() {
            return this.conversationId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        public final Workspace copy(String conversationId, String path) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(path, "path");
            return new Workspace(conversationId, path);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Workspace)) {
                return false;
            }
            Workspace workspace = (Workspace) other;
            return Intrinsics.areEqual(this.conversationId, workspace.conversationId) && Intrinsics.areEqual(this.path, workspace.path);
        }

        public int hashCode() {
            return (this.conversationId.hashCode() * 31) + this.path.hashCode();
        }

        public String toString() {
            return "Workspace(conversationId=" + this.conversationId + ", path=" + this.path + ")";
        }

        public Workspace(String conversationId, String path) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(path, "path");
            this.conversationId = conversationId;
            this.path = path;
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final String getPath() {
            return this.path;
        }
    }

    /* JADX INFO: compiled from: LibraryFileActions.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryFileHandle$Exported;", "Lcom/wangzan101/mika/files/ui/LibraryFileHandle;", "file", "Lcom/wangzan101/mika/chat/SharedFile;", "<init>", "(Lcom/wangzan101/mika/chat/SharedFile;)V", "getFile", "()Lcom/wangzan101/mika/chat/SharedFile;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Exported implements LibraryFileHandle {
        public static final int $stable = 0;
        private final SharedFile file;

        public static /* synthetic */ Exported copy$default(Exported exported, SharedFile sharedFile, int i, Object obj) {
            if ((i & 1) != 0) {
                sharedFile = exported.file;
            }
            return exported.copy(sharedFile);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SharedFile getFile() {
            return this.file;
        }

        public final Exported copy(SharedFile file) {
            Intrinsics.checkNotNullParameter(file, "file");
            return new Exported(file);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Exported) && Intrinsics.areEqual(this.file, ((Exported) other).file);
        }

        public int hashCode() {
            return this.file.hashCode();
        }

        public String toString() {
            return "Exported(file=" + this.file + ")";
        }

        public Exported(SharedFile file) {
            Intrinsics.checkNotNullParameter(file, "file");
            this.file = file;
        }

        public final SharedFile getFile() {
            return this.file;
        }
    }
}
