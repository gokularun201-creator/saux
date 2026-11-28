package com.wangzan101.mika.capsule;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleThread.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/capsule/ThreadItem;", "", "key", "", "getKey", "()Ljava/lang/String;", "User", "Note", "Answer", "Lcom/wangzan101/mika/capsule/ThreadItem$Answer;", "Lcom/wangzan101/mika/capsule/ThreadItem$Note;", "Lcom/wangzan101/mika/capsule/ThreadItem$User;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ThreadItem {
    String getKey();

    /* JADX INFO: compiled from: CapsuleThread.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/capsule/ThreadItem$User;", "Lcom/wangzan101/mika/capsule/ThreadItem;", "key", "", "text", AppsAfterTask.KEY_NOTE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getText", "getNote", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class User implements ThreadItem {
        public static final int $stable = 0;
        private final String key;
        private final String note;
        private final String text;

        public static /* synthetic */ User copy$default(User user, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = user.key;
            }
            if ((i & 2) != 0) {
                str2 = user.text;
            }
            if ((i & 4) != 0) {
                str3 = user.note;
            }
            return user.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        public final User copy(String key, String text, String note) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(text, "text");
            return new User(key, text, note);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof User)) {
                return false;
            }
            User user = (User) other;
            return Intrinsics.areEqual(this.key, user.key) && Intrinsics.areEqual(this.text, user.text) && Intrinsics.areEqual(this.note, user.note);
        }

        public int hashCode() {
            int iHashCode = ((this.key.hashCode() * 31) + this.text.hashCode()) * 31;
            String str = this.note;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "User(key=" + this.key + ", text=" + this.text + ", note=" + this.note + ")";
        }

        public User(String key, String text, String str) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(text, "text");
            this.key = key;
            this.text = text;
            this.note = str;
        }

        public /* synthetic */ User(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : str3);
        }

        @Override // com.wangzan101.mika.capsule.ThreadItem
        public String getKey() {
            return this.key;
        }

        public final String getNote() {
            return this.note;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: CapsuleThread.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/capsule/ThreadItem$Note;", "Lcom/wangzan101/mika/capsule/ThreadItem;", "key", "", "text", "kind", "Lcom/wangzan101/mika/capsule/CapsuleKind;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/capsule/CapsuleKind;)V", "getKey", "()Ljava/lang/String;", "getText", "getKind", "()Lcom/wangzan101/mika/capsule/CapsuleKind;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Note implements ThreadItem {
        public static final int $stable = 0;
        private final String key;
        private final CapsuleKind kind;
        private final String text;

        public static /* synthetic */ Note copy$default(Note note, String str, String str2, CapsuleKind capsuleKind, int i, Object obj) {
            if ((i & 1) != 0) {
                str = note.key;
            }
            if ((i & 2) != 0) {
                str2 = note.text;
            }
            if ((i & 4) != 0) {
                capsuleKind = note.kind;
            }
            return note.copy(str, str2, capsuleKind);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final CapsuleKind getKind() {
            return this.kind;
        }

        public final Note copy(String key, String text, CapsuleKind kind) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new Note(key, text, kind);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Note)) {
                return false;
            }
            Note note = (Note) other;
            return Intrinsics.areEqual(this.key, note.key) && Intrinsics.areEqual(this.text, note.text) && this.kind == note.kind;
        }

        public int hashCode() {
            return (((this.key.hashCode() * 31) + this.text.hashCode()) * 31) + this.kind.hashCode();
        }

        public String toString() {
            return "Note(key=" + this.key + ", text=" + this.text + ", kind=" + this.kind + ")";
        }

        public Note(String key, String text, CapsuleKind kind) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.key = key;
            this.text = text;
            this.kind = kind;
        }

        @Override // com.wangzan101.mika.capsule.ThreadItem
        public String getKey() {
            return this.key;
        }

        public final CapsuleKind getKind() {
            return this.kind;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: CapsuleThread.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/capsule/ThreadItem$Answer;", "Lcom/wangzan101/mika/capsule/ThreadItem;", "key", "", "text", "streaming", "", "cut", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getKey", "()Ljava/lang/String;", "getText", "getStreaming", "()Z", "getCut", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Answer implements ThreadItem {
        public static final int $stable = 0;
        private final boolean cut;
        private final String key;
        private final boolean streaming;
        private final String text;

        public static /* synthetic */ Answer copy$default(Answer answer, String str, String str2, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = answer.key;
            }
            if ((i & 2) != 0) {
                str2 = answer.text;
            }
            if ((i & 4) != 0) {
                z = answer.streaming;
            }
            if ((i & 8) != 0) {
                z2 = answer.cut;
            }
            return answer.copy(str, str2, z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getStreaming() {
            return this.streaming;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getCut() {
            return this.cut;
        }

        public final Answer copy(String key, String text, boolean streaming, boolean cut) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Answer(key, text, streaming, cut);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Answer)) {
                return false;
            }
            Answer answer = (Answer) other;
            return Intrinsics.areEqual(this.key, answer.key) && Intrinsics.areEqual(this.text, answer.text) && this.streaming == answer.streaming && this.cut == answer.cut;
        }

        public int hashCode() {
            return (((((this.key.hashCode() * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.streaming)) * 31) + Boolean.hashCode(this.cut);
        }

        public String toString() {
            return "Answer(key=" + this.key + ", text=" + this.text + ", streaming=" + this.streaming + ", cut=" + this.cut + ")";
        }

        public Answer(String key, String text, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(text, "text");
            this.key = key;
            this.text = text;
            this.streaming = z;
            this.cut = z2;
        }

        public /* synthetic */ Answer(String str, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2);
        }

        public final boolean getCut() {
            return this.cut;
        }

        @Override // com.wangzan101.mika.capsule.ThreadItem
        public String getKey() {
            return this.key;
        }

        public final boolean getStreaming() {
            return this.streaming;
        }

        public final String getText() {
            return this.text;
        }
    }
}
