package com.wangzan101.mika.core.personal;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: PersonalAgent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 E2\u00020\u0001:\u0002DEBy\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012B\u008f\u0001\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00104\u001a\u00020\u000eHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0087\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00108\u001a\u00020\u000e2\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0014HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001J%\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0001¢\u0006\u0002\bCR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010'\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b(\u0010$R\u0011\u0010)\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b*\u0010$¨\u0006F"}, d2 = {"Lcom/wangzan101/mika/core/personal/PersonalTask;", "", "id", "", TerminalActivity.EXTRA_CONVERSATION, TerminalActivity.EXTRA_TITLE, TaskService.EXTRA_GOAL, "sourceId", MainScreenWatch.KEY_AT, "", NotificationCompat.CATEGORY_STATUS, "detail", "result", "delivered", "", "detailSystemType", "resultSystemType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getConversationId", "getTitle", "getGoal", "getSourceId", "getAt", "()J", "getStatus", "getDetail", "getResult", "getDelivered", "()Z", "getDetailSystemType", "getResultSystemType", "terminal", "getTerminal", "needsRefresh", "getNeedsRefresh", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class PersonalTask {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long at;
    private final String conversationId;
    private final boolean delivered;
    private final String detail;
    private final String detailSystemType;
    private final String goal;
    private final String id;
    private final String result;
    private final String resultSystemType;
    private final String sourceId;
    private final String status;
    private final String title;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getDelivered() {
        return this.delivered;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDetailSystemType() {
        return this.detailSystemType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getResultSystemType() {
        return this.resultSystemType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSourceId() {
        return this.sourceId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    public final PersonalTask copy(String id, String conversationId, String title, String goal, String sourceId, long at, String status, String detail, String result, boolean delivered, String detailSystemType, String resultSystemType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new PersonalTask(id, conversationId, title, goal, sourceId, at, status, detail, result, delivered, detailSystemType, resultSystemType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalTask)) {
            return false;
        }
        PersonalTask personalTask = (PersonalTask) other;
        return Intrinsics.areEqual(this.id, personalTask.id) && Intrinsics.areEqual(this.conversationId, personalTask.conversationId) && Intrinsics.areEqual(this.title, personalTask.title) && Intrinsics.areEqual(this.goal, personalTask.goal) && Intrinsics.areEqual(this.sourceId, personalTask.sourceId) && this.at == personalTask.at && Intrinsics.areEqual(this.status, personalTask.status) && Intrinsics.areEqual(this.detail, personalTask.detail) && Intrinsics.areEqual(this.result, personalTask.result) && this.delivered == personalTask.delivered && Intrinsics.areEqual(this.detailSystemType, personalTask.detailSystemType) && Intrinsics.areEqual(this.resultSystemType, personalTask.resultSystemType);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.id.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.title.hashCode()) * 31) + this.goal.hashCode()) * 31) + this.sourceId.hashCode()) * 31) + Long.hashCode(this.at)) * 31) + this.status.hashCode()) * 31) + this.detail.hashCode()) * 31;
        String str = this.result;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.delivered)) * 31;
        String str2 = this.detailSystemType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.resultSystemType;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "PersonalTask(id=" + this.id + ", conversationId=" + this.conversationId + ", title=" + this.title + ", goal=" + this.goal + ", sourceId=" + this.sourceId + ", at=" + this.at + ", status=" + this.status + ", detail=" + this.detail + ", result=" + this.result + ", delivered=" + this.delivered + ", detailSystemType=" + this.detailSystemType + ", resultSystemType=" + this.resultSystemType + ")";
    }

    /* JADX INFO: compiled from: PersonalAgent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/personal/PersonalTask$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/personal/PersonalTask;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PersonalTask> serializer() {
            return PersonalTask$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PersonalTask(int i, String str, String str2, String str3, String str4, String str5, long j, String str6, String str7, String str8, boolean z, String str9, String str10, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, PersonalTask$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.conversationId = str2;
        this.title = str3;
        this.goal = str4;
        this.sourceId = str5;
        this.at = j;
        this.status = (i & 64) == 0 ? "queued" : str6;
        this.detail = (i & 128) == 0 ? "" : str7;
        if ((i & 256) == 0) {
            this.result = null;
        } else {
            this.result = str8;
        }
        this.delivered = (i & 512) == 0 ? false : z;
        if ((i & 1024) == 0) {
            this.detailSystemType = null;
        } else {
            this.detailSystemType = str9;
        }
        if ((i & 2048) == 0) {
            this.resultSystemType = null;
        } else {
            this.resultSystemType = str10;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(PersonalTask self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.conversationId);
        output.encodeStringElement(serialDesc, 2, self.title);
        output.encodeStringElement(serialDesc, 3, self.goal);
        output.encodeStringElement(serialDesc, 4, self.sourceId);
        output.encodeLongElement(serialDesc, 5, self.at);
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.status, "queued")) {
            output.encodeStringElement(serialDesc, 6, self.status);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.detail, "")) {
            output.encodeStringElement(serialDesc, 7, self.detail);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.result != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.result);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.delivered) {
            output.encodeBooleanElement(serialDesc, 9, self.delivered);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.detailSystemType != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.detailSystemType);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 11) && self.resultSystemType == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.resultSystemType);
    }

    public PersonalTask(String id, String conversationId, String title, String goal, String sourceId, long j, String status, String detail, String str, boolean z, String str2, String str3) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.id = id;
        this.conversationId = conversationId;
        this.title = title;
        this.goal = goal;
        this.sourceId = sourceId;
        this.at = j;
        this.status = status;
        this.detail = detail;
        this.result = str;
        this.delivered = z;
        this.detailSystemType = str2;
        this.resultSystemType = str3;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public /* synthetic */ PersonalTask(String str, String str2, String str3, String str4, String str5, long j, String str6, String str7, String str8, boolean z, String str9, String str10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, j, (i & 64) != 0 ? "queued" : str6, (i & 128) != 0 ? "" : str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? false : z, (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : str10);
    }

    public final long getAt() {
        return this.at;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final String getSourceId() {
        return this.sourceId;
    }

    public final String getStatus() {
        return this.status;
    }

    public final boolean getDelivered() {
        return this.delivered;
    }

    public final String getResult() {
        return this.result;
    }

    public final String getDetailSystemType() {
        return this.detailSystemType;
    }

    public final String getResultSystemType() {
        return this.resultSystemType;
    }

    public final boolean getTerminal() {
        return SetsKt.setOf((Object[]) new String[]{"completed", "failed", RemoteStatus.CANCELLED, "partial"}).contains(this.status);
    }

    public final boolean getNeedsRefresh() {
        return (getTerminal() && this.delivered && (!Intrinsics.areEqual(this.status, RemoteStatus.CANCELLED) || !Intrinsics.areEqual(this.resultSystemType, "task_cancelled"))) ? false : true;
    }
}
