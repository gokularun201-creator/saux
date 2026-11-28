package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: NoticeJournal.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0002>?Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011Bw\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0015J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\rHÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010$Jv\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u00101J\u0013\u00102\u001a\u00020\r2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u000bHÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001J%\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00002\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0001¢\u0006\u0002\b=R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$¨\u0006@"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeEntry;", "", "packageName", "", "atMs", "", TerminalActivity.EXTRA_TITLE, "sender", "text", "keyId", "sig", "", "styled", "", "noted", ProviderStore.USE_GROUP, "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZLjava/lang/Boolean;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZLjava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPackageName", "()Ljava/lang/String;", "getAtMs", "()J", "getTitle", "getSender", "getText", "getKeyId", "getSig", "()I", "getStyled", "()Z", "getNoted", "getGroup", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZLjava/lang/Boolean;)Lcom/wangzan101/mika/core/proactive/NoticeEntry;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class NoticeEntry {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long atMs;
    private final Boolean group;
    private final String keyId;
    private final boolean noted;
    private final String packageName;
    private final String sender;
    private final int sig;
    private final boolean styled;
    private final String text;
    private final String title;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSender() {
        return this.sender;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getKeyId() {
        return this.keyId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSig() {
        return this.sig;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getStyled() {
        return this.styled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getNoted() {
        return this.noted;
    }

    public final NoticeEntry copy(String packageName, long atMs, String title, String sender, String text, String keyId, int sig, boolean styled, boolean noted, Boolean group) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        return new NoticeEntry(packageName, atMs, title, sender, text, keyId, sig, styled, noted, group);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoticeEntry)) {
            return false;
        }
        NoticeEntry noticeEntry = (NoticeEntry) other;
        return Intrinsics.areEqual(this.packageName, noticeEntry.packageName) && this.atMs == noticeEntry.atMs && Intrinsics.areEqual(this.title, noticeEntry.title) && Intrinsics.areEqual(this.sender, noticeEntry.sender) && Intrinsics.areEqual(this.text, noticeEntry.text) && Intrinsics.areEqual(this.keyId, noticeEntry.keyId) && this.sig == noticeEntry.sig && this.styled == noticeEntry.styled && this.noted == noticeEntry.noted && Intrinsics.areEqual(this.group, noticeEntry.group);
    }

    public int hashCode() {
        int iHashCode = ((((this.packageName.hashCode() * 31) + Long.hashCode(this.atMs)) * 31) + this.title.hashCode()) * 31;
        String str = this.sender;
        int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.text.hashCode()) * 31) + this.keyId.hashCode()) * 31) + Integer.hashCode(this.sig)) * 31) + Boolean.hashCode(this.styled)) * 31) + Boolean.hashCode(this.noted)) * 31;
        Boolean bool = this.group;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "NoticeEntry(packageName=" + this.packageName + ", atMs=" + this.atMs + ", title=" + this.title + ", sender=" + this.sender + ", text=" + this.text + ", keyId=" + this.keyId + ", sig=" + this.sig + ", styled=" + this.styled + ", noted=" + this.noted + ", group=" + this.group + ")";
    }

    /* JADX INFO: compiled from: NoticeJournal.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeEntry$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/proactive/NoticeEntry;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<NoticeEntry> serializer() {
            return NoticeEntry$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ NoticeEntry(int i, String str, long j, String str2, String str3, String str4, String str5, int i2, boolean z, boolean z2, Boolean bool, SerializationConstructorMarker serializationConstructorMarker) {
        if (23 != (i & 23)) {
            PluginExceptionsKt.throwMissingFieldException(i, 23, NoticeEntry$$serializer.INSTANCE.getDescriptor());
        }
        this.packageName = str;
        this.atMs = j;
        this.title = str2;
        if ((i & 8) == 0) {
            this.sender = null;
        } else {
            this.sender = str3;
        }
        this.text = str4;
        if ((i & 32) == 0) {
            this.keyId = "";
        } else {
            this.keyId = str5;
        }
        if ((i & 64) == 0) {
            this.sig = 0;
        } else {
            this.sig = i2;
        }
        if ((i & 128) == 0) {
            this.styled = false;
        } else {
            this.styled = z;
        }
        if ((i & 256) == 0) {
            this.noted = false;
        } else {
            this.noted = z2;
        }
        if ((i & 512) == 0) {
            this.group = null;
        } else {
            this.group = bool;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(NoticeEntry self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.packageName);
        output.encodeLongElement(serialDesc, 1, self.atMs);
        output.encodeStringElement(serialDesc, 2, self.title);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.sender != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.sender);
        }
        output.encodeStringElement(serialDesc, 4, self.text);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.keyId, "")) {
            output.encodeStringElement(serialDesc, 5, self.keyId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.sig != 0) {
            output.encodeIntElement(serialDesc, 6, self.sig);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.styled) {
            output.encodeBooleanElement(serialDesc, 7, self.styled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.noted) {
            output.encodeBooleanElement(serialDesc, 8, self.noted);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 9) && self.group == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 9, BooleanSerializer.INSTANCE, self.group);
    }

    public NoticeEntry(String packageName, long j, String title, String str, String text, String keyId, int i, boolean z, boolean z2, Boolean bool) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        this.packageName = packageName;
        this.atMs = j;
        this.title = title;
        this.sender = str;
        this.text = text;
        this.keyId = keyId;
        this.sig = i;
        this.styled = z;
        this.noted = z2;
        this.group = bool;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSender() {
        return this.sender;
    }

    public final String getText() {
        return this.text;
    }

    public /* synthetic */ NoticeEntry(String str, long j, String str2, String str3, String str4, String str5, int i, boolean z, boolean z2, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, str2, (i2 & 8) != 0 ? null : str3, str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? 0 : i, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? false : z2, (i2 & 512) != 0 ? null : bool);
    }

    public final String getKeyId() {
        return this.keyId;
    }

    public final int getSig() {
        return this.sig;
    }

    public final boolean getStyled() {
        return this.styled;
    }

    public final boolean getNoted() {
        return this.noted;
    }

    public final Boolean getGroup() {
        return this.group;
    }
}
