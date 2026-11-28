package com.wangzan101.mika.core.workspace;

import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.function.IntPredicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: SandboxPaths.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0005J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0005J\u0018\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0018\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/workspace/SandboxPaths;", "", "<init>", "()V", "WORKSPACE", "", "SKILLS", "MCP_CACHE", "plainName", "", "n", "hiddenChar", "cp", "", "normalize", "path", "cwd", "isWritable", "normalized", "resolveHost", "Ljava/io/File;", "root", "sandboxRel", "under", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "inside", "f", "base", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxPaths {
    public static final SandboxPaths INSTANCE = new SandboxPaths();
    public static final String MCP_CACHE = "/opt/mika/mcp-cache";
    public static final String SKILLS = "/opt/mika/skills";
    public static final String WORKSPACE = "/workspace";

    private SandboxPaths() {
    }

    public final boolean plainName(String n) {
        Intrinsics.checkNotNullParameter(n, "n");
        String str = n;
        return (str.length() <= 0 || StringsKt.contains$default((CharSequence) str, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, '\\', false, 2, (Object) null) || Intrinsics.areEqual(n, ".") || Intrinsics.areEqual(n, "..") || !n.codePoints().noneMatch(new IntPredicate() { // from class: com.wangzan101.mika.core.workspace.SandboxPaths$$ExternalSyntheticLambda0
            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                return this.f$0.hiddenChar(i);
            }
        })) ? false : true;
    }

    public final boolean hiddenChar(int cp) {
        return Character.isISOControl(cp) || Character.getType(cp) == 16 || cp == 8232 || cp == 8233;
    }

    public static /* synthetic */ String normalize$default(SandboxPaths sandboxPaths, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = WORKSPACE;
        }
        return sandboxPaths.normalize(str, str2);
    }

    public final String normalize(String path, String cwd) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(cwd, "cwd");
        String str = path;
        if (str.length() == 0 || StringsKt.contains$default((CharSequence) str, (char) 0, false, 2, (Object) null)) {
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        if (!StringsKt.startsWith$default(path, "/", false, 2, (Object) null)) {
            path = cwd + "/" + path;
        }
        for (String str2 : StringsKt.split$default((CharSequence) path, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null)) {
            int iHashCode = str2.hashCode();
            if (iHashCode != 0) {
                if (iHashCode != 46) {
                    if (iHashCode == 1472 && str2.equals("..")) {
                        if (((String) arrayDeque.removeLastOrNull()) == null) {
                            return null;
                        }
                    }
                } else if (str2.equals(".")) {
                    Unit unit = Unit.INSTANCE;
                }
                arrayDeque.addLast(str2);
                Unit unit2 = Unit.INSTANCE;
            } else if (str2.equals("")) {
                Unit unit3 = Unit.INSTANCE;
            } else {
                arrayDeque.addLast(str2);
                Unit unit4 = Unit.INSTANCE;
            }
        }
        String str3 = "/" + CollectionsKt.joinToString$default(arrayDeque, "/", null, null, 0, null, null, 62, null);
        SandboxPaths sandboxPaths = INSTANCE;
        if (sandboxPaths.under(str3, WORKSPACE) || sandboxPaths.under(str3, SKILLS)) {
            return str3;
        }
        return null;
    }

    public final boolean isWritable(String normalized) {
        Intrinsics.checkNotNullParameter(normalized, "normalized");
        return under(normalized, WORKSPACE);
    }

    public final File resolveHost(File root, String sandboxRel) throws IOException {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(sandboxRel, "sandboxRel");
        File canonicalFile = root.getCanonicalFile();
        File canonicalFile2 = canonicalFile;
        for (String str : StringsKt.split$default((CharSequence) sandboxRel, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null)) {
            if (str.length() != 0 && !Intrinsics.areEqual(str, ".")) {
                if (Intrinsics.areEqual(str, "..")) {
                    return null;
                }
                File file = new File(canonicalFile2, str);
                Path path = file.toPath();
                if (!Files.isSymbolicLink(path)) {
                    canonicalFile2 = file;
                } else {
                    if (!Files.exists(path, new LinkOption[0])) {
                        return null;
                    }
                    canonicalFile2 = file.getCanonicalFile();
                    Intrinsics.checkNotNull(canonicalFile2);
                    Intrinsics.checkNotNull(canonicalFile);
                    if (!inside(canonicalFile2, canonicalFile)) {
                        return null;
                    }
                }
            }
        }
        File canonicalFile3 = canonicalFile2.getCanonicalFile();
        SandboxPaths sandboxPaths = INSTANCE;
        Intrinsics.checkNotNull(canonicalFile3);
        Intrinsics.checkNotNull(canonicalFile);
        if (sandboxPaths.inside(canonicalFile3, canonicalFile)) {
            return canonicalFile3;
        }
        return null;
    }

    private final boolean under(String p, String root) {
        return Intrinsics.areEqual(p, root) || StringsKt.startsWith$default(p, new StringBuilder().append(root).append("/").toString(), false, 2, (Object) null);
    }

    private final boolean inside(File f, File base) {
        if (!Intrinsics.areEqual(f, base)) {
            String path = f.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (!StringsKt.startsWith$default(path, base.getPath() + File.separator, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }
}
