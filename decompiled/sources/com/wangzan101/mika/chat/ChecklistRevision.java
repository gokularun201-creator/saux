package com.wangzan101.mika.chat;

import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: SavedChecklists.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002-.B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fBI\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001J%\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\b,R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/chat/ChecklistRevision;", "", "version", "", TerminalActivity.EXTRA_TITLE, "", "body", "savedAt", "", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/chat/ChecklistSource;", "<init>", "(ILjava/lang/String;Ljava/lang/String;JLcom/wangzan101/mika/chat/ChecklistSource;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;JLcom/wangzan101/mika/chat/ChecklistSource;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVersion", "()I", "getTitle", "()Ljava/lang/String;", "getBody", "getSavedAt", "()J", "getSource", "()Lcom/wangzan101/mika/chat/ChecklistSource;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ChecklistRevision {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String body;
    private final long savedAt;
    private final ChecklistSource source;
    private final String title;
    private final int version;

    public static /* synthetic */ ChecklistRevision copy$default(ChecklistRevision checklistRevision, int i, String str, String str2, long j, ChecklistSource checklistSource, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = checklistRevision.version;
        }
        if ((i2 & 2) != 0) {
            str = checklistRevision.title;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            str2 = checklistRevision.body;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            j = checklistRevision.savedAt;
        }
        long j2 = j;
        if ((i2 & 16) != 0) {
            checklistSource = checklistRevision.source;
        }
        return checklistRevision.copy(i, str3, str4, j2, checklistSource);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getSavedAt() {
        return this.savedAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ChecklistSource getSource() {
        return this.source;
    }

    public final ChecklistRevision copy(int version, String title, String body, long savedAt, ChecklistSource source) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        return new ChecklistRevision(version, title, body, savedAt, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChecklistRevision)) {
            return false;
        }
        ChecklistRevision checklistRevision = (ChecklistRevision) other;
        return this.version == checklistRevision.version && Intrinsics.areEqual(this.title, checklistRevision.title) && Intrinsics.areEqual(this.body, checklistRevision.body) && this.savedAt == checklistRevision.savedAt && Intrinsics.areEqual(this.source, checklistRevision.source);
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.version) * 31) + this.title.hashCode()) * 31) + this.body.hashCode()) * 31) + Long.hashCode(this.savedAt)) * 31;
        ChecklistSource checklistSource = this.source;
        return iHashCode + (checklistSource == null ? 0 : checklistSource.hashCode());
    }

    public String toString() {
        return "ChecklistRevision(version=" + this.version + ", title=" + this.title + ", body=" + this.body + ", savedAt=" + this.savedAt + ", source=" + this.source + ")";
    }

    /* JADX INFO: compiled from: SavedChecklists.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/chat/ChecklistRevision$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/chat/ChecklistRevision;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ChecklistRevision> serializer() {
            return ChecklistRevision$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ChecklistRevision(int i, int i2, String str, String str2, long j, ChecklistSource checklistSource, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, ChecklistRevision$$serializer.INSTANCE.getDescriptor());
        }
        this.version = i2;
        this.title = str;
        this.body = str2;
        this.savedAt = j;
        if ((i & 16) == 0) {
            this.source = null;
        } else {
            this.source = checklistSource;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(ChecklistRevision self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.version);
        output.encodeStringElement(serialDesc, 1, self.title);
        output.encodeStringElement(serialDesc, 2, self.body);
        output.encodeLongElement(serialDesc, 3, self.savedAt);
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.source == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 4, ChecklistSource$$serializer.INSTANCE, self.source);
    }

    public ChecklistRevision(int i, String title, String body, long j, ChecklistSource checklistSource) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        this.version = i;
        this.title = title;
        this.body = body;
        this.savedAt = j;
        this.source = checklistSource;
    }

    public /* synthetic */ ChecklistRevision(int i, String str, String str2, long j, ChecklistSource checklistSource, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, j, (i2 & 16) != 0 ? null : checklistSource);
    }

    public final String getBody() {
        return this.body;
    }

    public final long getSavedAt() {
        return this.savedAt;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVersion() {
        return this.version;
    }

    public final ChecklistSource getSource() {
        return this.source;
    }
}
