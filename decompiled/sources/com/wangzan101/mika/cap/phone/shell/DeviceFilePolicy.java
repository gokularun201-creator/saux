package com.wangzan101.mika.cap.phone.shell;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: DeviceFilePolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0001\u0018\u0000 \u000e2\u00020\u0001:\u0002\r\u000eB\u0017\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/DeviceFilePolicy;", "", "roots", "", "Lcom/wangzan101/mika/cap/phone/shell/DeviceFilePolicy$Root;", "<init>", "(Ljava/util/List;)V", "allowsDirectory", "", "actual", "", "allowsFile", "allowsDescendants", "Root", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceFilePolicy {
    private final List<Root> roots;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final DeviceFilePolicy EMPTY = new DeviceFilePolicy(CollectionsKt.emptyList());

    /* JADX INFO: compiled from: DeviceFilePolicy.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/DeviceFilePolicy$Root;", "", "path", "", "recursive", "", "<init>", "(Ljava/lang/String;Z)V", "getPath", "()Ljava/lang/String;", "getRecursive", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Root {
        public static final int $stable = 0;
        private final String path;
        private final boolean recursive;

        public static /* synthetic */ Root copy$default(Root root, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = root.path;
            }
            if ((i & 2) != 0) {
                z = root.recursive;
            }
            return root.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getRecursive() {
            return this.recursive;
        }

        public final Root copy(String path, boolean recursive) {
            Intrinsics.checkNotNullParameter(path, "path");
            return new Root(path, recursive);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Root)) {
                return false;
            }
            Root root = (Root) other;
            return Intrinsics.areEqual(this.path, root.path) && this.recursive == root.recursive;
        }

        public int hashCode() {
            return (this.path.hashCode() * 31) + Boolean.hashCode(this.recursive);
        }

        public String toString() {
            return "Root(path=" + this.path + ", recursive=" + this.recursive + ")";
        }

        public Root(String path, boolean z) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
            this.recursive = z;
        }

        public final String getPath() {
            return this.path;
        }

        public final boolean getRecursive() {
            return this.recursive;
        }
    }

    public DeviceFilePolicy(List<Root> roots) {
        Intrinsics.checkNotNullParameter(roots, "roots");
        this.roots = roots;
    }

    public final boolean allowsDirectory(String actual) {
        Intrinsics.checkNotNullParameter(actual, "actual");
        List<Root> list = this.roots;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (Root root : list) {
            if (!Intrinsics.areEqual(actual, root.getPath())) {
                if (root.getRecursive()) {
                    if (StringsKt.startsWith$default(actual, root.getPath() + "/", false, 2, (Object) null)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean allowsFile(String actual) {
        Intrinsics.checkNotNullParameter(actual, "actual");
        List<Root> list = this.roots;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (Root root : list) {
            if (!Intrinsics.areEqual(StringsKt.substringBeforeLast(actual, IOUtils.DIR_SEPARATOR_UNIX, ""), root.getPath())) {
                if (root.getRecursive()) {
                    if (StringsKt.startsWith$default(actual, root.getPath() + "/", false, 2, (Object) null)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean allowsDescendants(String actual) {
        Intrinsics.checkNotNullParameter(actual, "actual");
        List<Root> list = this.roots;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (Root root : list) {
            if (root.getRecursive()) {
                if (!Intrinsics.areEqual(actual, root.getPath())) {
                    if (StringsKt.startsWith$default(actual, root.getPath() + "/", false, 2, (Object) null)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: DeviceFilePolicy.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\b\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/DeviceFilePolicy$Companion;", "", "<init>", "()V", "EMPTY", "Lcom/wangzan101/mika/cap/phone/shell/DeviceFilePolicy;", "getEMPTY", "()Lcom/wangzan101/mika/cap/phone/shell/DeviceFilePolicy;", "create", "paths", "", "", "recursive", "", "user", "", "([Ljava/lang/String;[ZI)Lcom/wangzan101/mika/cap/phone/shell/DeviceFilePolicy;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DeviceFilePolicy getEMPTY() {
            return DeviceFilePolicy.EMPTY;
        }

        /* JADX WARN: Code duplicated, block: B:41:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:50:0x0134 A[LOOP:0: B:10:0x0039->B:50:0x0134, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:67:0x0147 A[SYNTHETIC] */
        public final DeviceFilePolicy create(String[] paths, boolean[] recursive, int user) throws IOException {
            String str;
            int i;
            Object obj;
            String str2;
            String canonicalPath;
            String[] strArr = paths;
            if (strArr == null || recursive == null || strArr.length != recursive.length || strArr.length > 32) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            String canonicalPath2 = new File("/storage/emulated/" + user).getCanonicalPath();
            ArrayList arrayList = new ArrayList(strArr.length);
            int i2 = 0;
            int i3 = 0;
            for (int length = strArr.length; i2 < length; length = length) {
                String str3 = strArr[i2];
                int i4 = i3 + 1;
                int length2 = str3.length();
                if (1 <= length2 && length2 < 1025) {
                    String str4 = str3;
                    if (!StringsKt.contains$default((CharSequence) str4, (char) 0, false, 2, (Object) null)) {
                        List<String> listDrop = CollectionsKt.drop(StringsKt.split$default((CharSequence) str4, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null), 1);
                        if ((listDrop instanceof Collection) && listDrop.isEmpty()) {
                            str = "/sdcard";
                            if (Intrinsics.areEqual(str3, "/sdcard")) {
                                i = 2;
                                obj = null;
                            } else {
                                i = 2;
                                obj = null;
                            }
                            if (!Intrinsics.areEqual(str3, "/sdcard")) {
                                str = "/storage/emulated/" + user;
                            }
                            str2 = canonicalPath2 + StringsKt.removePrefix(str3, (CharSequence) str);
                            canonicalPath = new File(str3).getCanonicalPath();
                            if (Intrinsics.areEqual(canonicalPath, str2)) {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            arrayList.add(new Root(canonicalPath, recursive[i3]));
                            i2++;
                            strArr = paths;
                            i3 = i4;
                        } else {
                            for (String str5 : listDrop) {
                                if (str5.length() == 0 || Intrinsics.areEqual(str5, ".") || Intrinsics.areEqual(str5, "..")) {
                                }
                            }
                            str = "/sdcard";
                            if (Intrinsics.areEqual(str3, "/sdcard") || StringsKt.startsWith$default(str3, "/sdcard/", false, 2, (Object) null) || Intrinsics.areEqual(str3, "/storage/emulated/" + user)) {
                                i = 2;
                                obj = null;
                            } else {
                                i = 2;
                                obj = null;
                                if (!StringsKt.startsWith$default(str3, "/storage/emulated/" + user + "/", false, 2, (Object) null)) {
                                }
                            }
                            if (!Intrinsics.areEqual(str3, "/sdcard") && !StringsKt.startsWith$default(str3, "/sdcard/", false, i, obj)) {
                                str = "/storage/emulated/" + user;
                            }
                            str2 = canonicalPath2 + StringsKt.removePrefix(str3, (CharSequence) str);
                            canonicalPath = new File(str3).getCanonicalPath();
                            if (Intrinsics.areEqual(canonicalPath, str2)) {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            arrayList.add(new Root(canonicalPath, recursive[i3]));
                            i2++;
                            strArr = paths;
                            i3 = i4;
                        }
                    }
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            return new DeviceFilePolicy(arrayList);
        }
    }
}
