package com.wangzan101.mika.settings;

import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceDirectoryStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/settings/DeviceDirectory;", "", "path", "", "name", "description", TaskService.EXTRA_SOURCE, "allowed", "", "includeSubdirectories", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getPath", "()Ljava/lang/String;", "getName", "getDescription", "getSource", "getAllowed", "()Z", "getIncludeSubdirectories", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceDirectory {
    public static final int $stable = 0;
    private final boolean allowed;
    private final String description;
    private final boolean includeSubdirectories;
    private final String name;
    private final String path;
    private final String source;

    public static /* synthetic */ DeviceDirectory copy$default(DeviceDirectory deviceDirectory, String str, String str2, String str3, String str4, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceDirectory.path;
        }
        if ((i & 2) != 0) {
            str2 = deviceDirectory.name;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = deviceDirectory.description;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = deviceDirectory.source;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            z = deviceDirectory.allowed;
        }
        boolean z3 = z;
        if ((i & 32) != 0) {
            z2 = deviceDirectory.includeSubdirectories;
        }
        return deviceDirectory.copy(str, str5, str6, str7, z3, z2);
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
    public final boolean getAllowed() {
        return this.allowed;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIncludeSubdirectories() {
        return this.includeSubdirectories;
    }

    public final DeviceDirectory copy(String path, String name, String description, String source, boolean allowed, boolean includeSubdirectories) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(source, "source");
        return new DeviceDirectory(path, name, description, source, allowed, includeSubdirectories);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceDirectory)) {
            return false;
        }
        DeviceDirectory deviceDirectory = (DeviceDirectory) other;
        return Intrinsics.areEqual(this.path, deviceDirectory.path) && Intrinsics.areEqual(this.name, deviceDirectory.name) && Intrinsics.areEqual(this.description, deviceDirectory.description) && Intrinsics.areEqual(this.source, deviceDirectory.source) && this.allowed == deviceDirectory.allowed && this.includeSubdirectories == deviceDirectory.includeSubdirectories;
    }

    public int hashCode() {
        return (((((((((this.path.hashCode() * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.source.hashCode()) * 31) + Boolean.hashCode(this.allowed)) * 31) + Boolean.hashCode(this.includeSubdirectories);
    }

    public String toString() {
        return "DeviceDirectory(path=" + this.path + ", name=" + this.name + ", description=" + this.description + ", source=" + this.source + ", allowed=" + this.allowed + ", includeSubdirectories=" + this.includeSubdirectories + ")";
    }

    public DeviceDirectory(String path, String name, String description, String source, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(source, "source");
        this.path = path;
        this.name = name;
        this.description = description;
        this.source = source;
        this.allowed = z;
        this.includeSubdirectories = z2;
    }

    public /* synthetic */ DeviceDirectory(String str, String str2, String str3, String str4, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2);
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

    public final boolean getAllowed() {
        return this.allowed;
    }

    public final boolean getIncludeSubdirectories() {
        return this.includeSubdirectories;
    }
}
