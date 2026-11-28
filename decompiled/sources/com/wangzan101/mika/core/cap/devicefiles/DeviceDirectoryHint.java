package com.wangzan101.mika.core.cap.devicefiles;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceFilesPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/cap/devicefiles/DeviceDirectoryHint;", "", "path", "", "name", "description", TaskService.EXTRA_SOURCE, NotificationCompat.CATEGORY_STATUS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "getName", "getDescription", "getSource", "getStatus", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceDirectoryHint {
    private final String description;
    private final String name;
    private final String path;
    private final String source;
    private final String status;

    public static /* synthetic */ DeviceDirectoryHint copy$default(DeviceDirectoryHint deviceDirectoryHint, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceDirectoryHint.path;
        }
        if ((i & 2) != 0) {
            str2 = deviceDirectoryHint.name;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = deviceDirectoryHint.description;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = deviceDirectoryHint.source;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = deviceDirectoryHint.status;
        }
        return deviceDirectoryHint.copy(str, str6, str7, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final DeviceDirectoryHint copy(String path, String name, String description, String source, String status) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(status, "status");
        return new DeviceDirectoryHint(path, name, description, source, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceDirectoryHint)) {
            return false;
        }
        DeviceDirectoryHint deviceDirectoryHint = (DeviceDirectoryHint) other;
        return Intrinsics.areEqual(this.path, deviceDirectoryHint.path) && Intrinsics.areEqual(this.name, deviceDirectoryHint.name) && Intrinsics.areEqual(this.description, deviceDirectoryHint.description) && Intrinsics.areEqual(this.source, deviceDirectoryHint.source) && Intrinsics.areEqual(this.status, deviceDirectoryHint.status);
    }

    public int hashCode() {
        return (((((((this.path.hashCode() * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.source.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "DeviceDirectoryHint(path=" + this.path + ", name=" + this.name + ", description=" + this.description + ", source=" + this.source + ", status=" + this.status + ")";
    }

    public DeviceDirectoryHint(String path, String name, String description, String source, String status) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(status, "status");
        this.path = path;
        this.name = name;
        this.description = description;
        this.source = source;
        this.status = status;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getStatus() {
        return this.status;
    }
}
