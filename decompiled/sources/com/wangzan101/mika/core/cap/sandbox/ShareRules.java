package com.wangzan101.mika.core.cap.sandbox;

import com.wangzan101.mika.cap.web.UploadStaging;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.SandboxPaths;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: compiled from: ShareRules.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\tJ\"\u0010\u0017\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0016J\u000e\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/ShareRules;", "", "<init>", "()V", "MAX_BYTES", "", "check", "Lkotlin/Pair;", "Ljava/io/File;", "", SandboxGroupKt.SANDBOX, "Lcom/wangzan101/mika/core/cap/sandbox/SandboxPort;", VoiceVendors.F_WORKSPACE, "path", "name", "plainName", "", "n", "REFUSED_TYPES", "", "refusedType", "NAME_MAX_BYTES", "", "fitName", "maxBytes", "maxChars", "hiddenChar", "cp", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareRules {
    public static final long MAX_BYTES = 104857600;
    public static final int NAME_MAX_BYTES = 240;
    public static final ShareRules INSTANCE = new ShareRules();
    private static final Set<String> REFUSED_TYPES = SetsKt.setOf((Object[]) new String[]{"apk", ArchiveStreamFactory.APKS, ArchiveStreamFactory.XAPK, "aab"});

    private ShareRules() {
    }

    public final Pair<File, String> check(SandboxPort sandbox, String workspace, String path, String name) throws IOException, SandboxError {
        String name2;
        Intrinsics.checkNotNullParameter(sandbox, "sandbox");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(path, "path");
        String strNormalize$default = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, path, null, 2, null);
        if (strNormalize$default != null) {
            String str = SandboxPaths.INSTANCE.isWritable(strNormalize$default) ? strNormalize$default : null;
            if (str != null) {
                File fileHostPath = sandbox.hostPath(workspace, str, true);
                if (fileHostPath == null) {
                    throw new SandboxError(WorkspaceFileGate.OUTSIDE, "Only files inside /workspace can be shared; links that lead outside are refused.", true);
                }
                if (name == null || (name2 = StringsKt.trim((CharSequence) name).toString()) == null) {
                    name2 = fileHostPath.getName();
                }
                String str2 = name2;
                Intrinsics.checkNotNull(str2);
                if (!plainName(str2)) {
                    throw new SandboxError("invalid_arguments", "name: must be a plain file name without control characters", true);
                }
                String strFitName$default = fitName$default(this, str2, 0, 0, 6, null);
                if (!refusedType(strFitName$default)) {
                    String name3 = fileHostPath.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                    if (!refusedType(name3)) {
                        Path path2 = fileHostPath.toPath();
                        if (!Files.exists(path2, LinkOption.NOFOLLOW_LINKS)) {
                            throw new SandboxError(WorkspaceFileGate.FILE_NOT_FOUND, str + " does not exist.", true);
                        }
                        if (!Files.isRegularFile(path2, LinkOption.NOFOLLOW_LINKS)) {
                            throw new SandboxError(WorkspaceFileGate.NOT_A_FILE, str + " is not a regular file.", true);
                        }
                        long size = Files.size(path2);
                        if (size > MAX_BYTES) {
                            throw new SandboxError(UploadStaging.FILE_TOO_LARGE, str + " is " + (size >> 20) + " MB; at most 100 MB can be shared.", true);
                        }
                        return TuplesKt.to(fileHostPath, strFitName$default);
                    }
                }
                throw new SandboxError("share_refused_type", "App installation packages (.apk, .apks, .xapk, .aab) cannot be shared.", false);
            }
        }
        throw new SandboxError(WorkspaceFileGate.OUTSIDE, "Only files inside /workspace can be shared.", true);
    }

    public final boolean plainName(String n) {
        Intrinsics.checkNotNullParameter(n, "n");
        return SandboxPaths.INSTANCE.plainName(n);
    }

    public final boolean refusedType(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Set<String> set = REFUSED_TYPES;
        String lowerCase = StringsKt.trim((CharSequence) StringsKt.substringAfterLast(name, '.', "")).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return set.contains(lowerCase);
    }

    public static /* synthetic */ String fitName$default(ShareRules shareRules, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 240;
        }
        if ((i3 & 4) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return shareRules.fitName(str, i, i2);
    }

    private static final int fitName$bytes(String str) {
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes.length;
    }

    private static final int fitName$chars(String str) {
        return str.codePointCount(0, str.length());
    }

    public final String fitName(String name, int maxBytes, int maxChars) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(name, "name");
        if (fitName$bytes(name) <= maxBytes && fitName$chars(name) <= maxChars) {
            return name;
        }
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) name, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default > 0) {
            strSubstring = name.substring(iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        int iCharCount = 0;
        boolean z = strSubstring.length() > 0 && fitName$bytes(strSubstring) <= 32 && fitName$chars(strSubstring) < maxChars;
        if (z) {
            name = name.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(name, "substring(...)");
        }
        int iFitName$bytes = maxBytes - (z ? fitName$bytes(strSubstring) : 0);
        int iFitName$chars = Integer.MAX_VALUE;
        if (maxChars != Integer.MAX_VALUE) {
            iFitName$chars = maxChars - (z ? fitName$chars(strSubstring) : 0);
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int iFitName$bytes2 = 0;
        while (iCharCount < name.length() && i < iFitName$chars) {
            int iCodePointAt = name.codePointAt(iCharCount);
            char[] chars = Character.toChars(iCodePointAt);
            Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
            iFitName$bytes2 += fitName$bytes(new String(chars));
            if (iFitName$bytes2 > iFitName$bytes) {
                break;
            }
            sb.appendCodePoint(iCodePointAt);
            i++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return ((Object) sb) + (z ? strSubstring : "");
    }

    public final boolean hiddenChar(int cp) {
        return SandboxPaths.INSTANCE.hiddenChar(cp);
    }
}
