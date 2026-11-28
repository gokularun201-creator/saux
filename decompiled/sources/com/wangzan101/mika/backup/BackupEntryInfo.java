package com.wangzan101.mika.backup;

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

/* JADX INFO: compiled from: BackupEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\nHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/backup/BackupEntryInfo;", "", "path", "", "encrypted", "", "alias", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPath", "()Ljava/lang/String;", "getEncrypted", "()Z", "getAlias", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class BackupEntryInfo {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String alias;
    private final boolean encrypted;
    private final String path;

    public static /* synthetic */ BackupEntryInfo copy$default(BackupEntryInfo backupEntryInfo, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = backupEntryInfo.path;
        }
        if ((i & 2) != 0) {
            z = backupEntryInfo.encrypted;
        }
        if ((i & 4) != 0) {
            str2 = backupEntryInfo.alias;
        }
        return backupEntryInfo.copy(str, z, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEncrypted() {
        return this.encrypted;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAlias() {
        return this.alias;
    }

    public final BackupEntryInfo copy(String path, boolean encrypted, String alias) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new BackupEntryInfo(path, encrypted, alias);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupEntryInfo)) {
            return false;
        }
        BackupEntryInfo backupEntryInfo = (BackupEntryInfo) other;
        return Intrinsics.areEqual(this.path, backupEntryInfo.path) && this.encrypted == backupEntryInfo.encrypted && Intrinsics.areEqual(this.alias, backupEntryInfo.alias);
    }

    public int hashCode() {
        int iHashCode = ((this.path.hashCode() * 31) + Boolean.hashCode(this.encrypted)) * 31;
        String str = this.alias;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BackupEntryInfo(path=" + this.path + ", encrypted=" + this.encrypted + ", alias=" + this.alias + ")";
    }

    /* JADX INFO: compiled from: BackupEngine.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/backup/BackupEntryInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/backup/BackupEntryInfo;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<BackupEntryInfo> serializer() {
            return BackupEntryInfo$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ BackupEntryInfo(int i, String str, boolean z, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, BackupEntryInfo$$serializer.INSTANCE.getDescriptor());
        }
        this.path = str;
        this.encrypted = z;
        if ((i & 4) == 0) {
            this.alias = null;
        } else {
            this.alias = str2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(BackupEntryInfo self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.path);
        output.encodeBooleanElement(serialDesc, 1, self.encrypted);
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.alias == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.alias);
    }

    public BackupEntryInfo(String path, boolean z, String str) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.encrypted = z;
        this.alias = str;
    }

    public /* synthetic */ BackupEntryInfo(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i & 4) != 0 ? null : str2);
    }

    public final String getPath() {
        return this.path;
    }

    public final boolean getEncrypted() {
        return this.encrypted;
    }

    public final String getAlias() {
        return this.alias;
    }
}
