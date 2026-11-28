package com.wangzan101.mika.core.personal;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: PersonalAgent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000256BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eBe\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\u0006\u0010\u001f\u001a\u00020\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010)\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0010HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001J%\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\b4R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015¨\u00067"}, d2 = {"Lcom/wangzan101/mika/core/personal/PersonalMessage;", "", "id", "", InterfacesKt.DESCRIBED_ROLE, "text", MainScreenWatch.KEY_AT, "", "taskId", "handled", "", "error", "systemType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ZZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ZZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getRole", "getText", "getAt", "()J", "getTaskId", "getHandled", "()Z", "getError", "getSystemType", "conversationText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class PersonalMessage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long at;
    private final boolean error;
    private final boolean handled;
    private final String id;
    private final String role;
    private final String systemType;
    private final String taskId;
    private final String text;

    public static /* synthetic */ PersonalMessage copy$default(PersonalMessage personalMessage, String str, String str2, String str3, long j, String str4, boolean z, boolean z2, String str5, int i, Object obj) {
        return personalMessage.copy((i & 1) != 0 ? personalMessage.id : str, (i & 2) != 0 ? personalMessage.role : str2, (i & 4) != 0 ? personalMessage.text : str3, (i & 8) != 0 ? personalMessage.at : j, (i & 16) != 0 ? personalMessage.taskId : str4, (i & 32) != 0 ? personalMessage.handled : z, (i & 64) != 0 ? personalMessage.error : z2, (i & 128) != 0 ? personalMessage.systemType : str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getHandled() {
        return this.handled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSystemType() {
        return this.systemType;
    }

    public final PersonalMessage copy(String id, String role, String text, long at, String taskId, boolean handled, boolean error, String systemType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        return new PersonalMessage(id, role, text, at, taskId, handled, error, systemType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalMessage)) {
            return false;
        }
        PersonalMessage personalMessage = (PersonalMessage) other;
        return Intrinsics.areEqual(this.id, personalMessage.id) && Intrinsics.areEqual(this.role, personalMessage.role) && Intrinsics.areEqual(this.text, personalMessage.text) && this.at == personalMessage.at && Intrinsics.areEqual(this.taskId, personalMessage.taskId) && this.handled == personalMessage.handled && this.error == personalMessage.error && Intrinsics.areEqual(this.systemType, personalMessage.systemType);
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.role.hashCode()) * 31) + this.text.hashCode()) * 31) + Long.hashCode(this.at)) * 31;
        String str = this.taskId;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.handled)) * 31) + Boolean.hashCode(this.error)) * 31;
        String str2 = this.systemType;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PersonalMessage(id=" + this.id + ", role=" + this.role + ", text=" + this.text + ", at=" + this.at + ", taskId=" + this.taskId + ", handled=" + this.handled + ", error=" + this.error + ", systemType=" + this.systemType + ")";
    }

    /* JADX INFO: compiled from: PersonalAgent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/personal/PersonalMessage$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/personal/PersonalMessage;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PersonalMessage> serializer() {
            return PersonalMessage$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PersonalMessage(int i, String str, String str2, String str3, long j, String str4, boolean z, boolean z2, String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, PersonalMessage$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.role = str2;
        this.text = str3;
        this.at = j;
        if ((i & 16) == 0) {
            this.taskId = null;
        } else {
            this.taskId = str4;
        }
        if ((i & 32) == 0) {
            this.handled = true;
        } else {
            this.handled = z;
        }
        if ((i & 64) == 0) {
            this.error = false;
        } else {
            this.error = z2;
        }
        if ((i & 128) == 0) {
            this.systemType = null;
        } else {
            this.systemType = str5;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(PersonalMessage self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.role);
        output.encodeStringElement(serialDesc, 2, self.text);
        output.encodeLongElement(serialDesc, 3, self.at);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.taskId != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.taskId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !self.handled) {
            output.encodeBooleanElement(serialDesc, 5, self.handled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.error) {
            output.encodeBooleanElement(serialDesc, 6, self.error);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 7) && self.systemType == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.systemType);
    }

    public PersonalMessage(String id, String role, String text, long j, String str, boolean z, boolean z2, String str2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(text, "text");
        this.id = id;
        this.role = role;
        this.text = text;
        this.at = j;
        this.taskId = str;
        this.handled = z;
        this.error = z2;
        this.systemType = str2;
    }

    public /* synthetic */ PersonalMessage(String str, String str2, String str3, long j, String str4, boolean z, boolean z2, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? true : z, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? null : str5);
    }

    public final long getAt() {
        return this.at;
    }

    public final String getId() {
        return this.id;
    }

    public final String getRole() {
        return this.role;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean getError() {
        return this.error;
    }

    public final boolean getHandled() {
        return this.handled;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getSystemType() {
        return this.systemType;
    }

    public final String conversationText() {
        boolean zAreEqual = Intrinsics.areEqual(this.role, "assistant");
        String str = this.text;
        return zAreEqual ? PersonalAgentKt.stripReplyMetadata(str) : str;
    }
}
