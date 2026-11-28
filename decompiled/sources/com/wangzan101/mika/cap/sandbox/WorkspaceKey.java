package com.wangzan101.mika.cap.sandbox;

import com.wangzan101.mika.chat.ProjectStore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WorkspaceKey.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \b2\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "", "wire", "", "getWire", "()Ljava/lang/String;", "Conversation", "Project", "Companion", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey$Conversation;", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey$Project;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WorkspaceKey {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    String getWire();

    /* JADX INFO: compiled from: WorkspaceKey.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey$Conversation;", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "wire", "getWire", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Conversation implements WorkspaceKey {
        public static final int $stable = 0;
        private final String id;

        public static /* synthetic */ Conversation copy$default(Conversation conversation, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = conversation.id;
            }
            return conversation.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final Conversation copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Conversation(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Conversation) && Intrinsics.areEqual(this.id, ((Conversation) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "Conversation(id=" + this.id + ")";
        }

        public Conversation(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public final String getId() {
            return this.id;
        }

        @Override // com.wangzan101.mika.cap.sandbox.WorkspaceKey
        public String getWire() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: WorkspaceKey.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey$Project;", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "wire", "getWire", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Project implements WorkspaceKey {
        public static final int $stable = 0;
        private final String id;

        public static /* synthetic */ Project copy$default(Project project, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = project.id;
            }
            return project.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final Project copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Project(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Project) && Intrinsics.areEqual(this.id, ((Project) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "Project(id=" + this.id + ")";
        }

        public Project(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            if (!ProjectStore.INSTANCE.isValidId(id)) {
                throw new IllegalArgumentException(("invalid project workspace id: " + id).toString());
            }
        }

        public final String getId() {
            return this.id;
        }

        @Override // com.wangzan101.mika.cap.sandbox.WorkspaceKey
        public String getWire() {
            return "p:" + this.id;
        }
    }

    /* JADX INFO: compiled from: WorkspaceKey.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey$Companion;", "", "<init>", "()V", "PROJECT_PREFIX", "", "parse", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "wire", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String PROJECT_PREFIX = "p:";

        private Companion() {
        }

        public final WorkspaceKey parse(String wire) {
            Intrinsics.checkNotNullParameter(wire, "wire");
            if (StringsKt.startsWith$default(wire, PROJECT_PREFIX, false, 2, (Object) null)) {
                String strRemovePrefix = StringsKt.removePrefix(wire, (CharSequence) PROJECT_PREFIX);
                return ProjectStore.INSTANCE.isValidId(strRemovePrefix) ? new Project(strRemovePrefix) : new Conversation(wire);
            }
            return new Conversation(wire);
        }
    }
}
