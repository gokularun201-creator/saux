package com.wangzan101.mika.cap.sandbox;

import com.wangzan101.mika.core.cap.web.WebLimitsKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.workspace.SandboxPaths;
import com.wangzan101.mika.proactive.LearnRunner;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.time.TimeZones;

/* JADX INFO: compiled from: ProcRunner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u008a\u0001\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0013J`\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0 2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010\"\u001a\u0004\u0018\u00010\b2\u0006\u0010#\u001a\u00020\b2\b\b\u0002\u0010$\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\u00172\u0014\b\u0002\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0 J\u001d\u0010&\u001a\u00020\b2\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0000¢\u0006\u0002\b*J+\u0010+\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,2\u0006\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u00020\u0005H\u0000¢\u0006\u0002\b2R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/ProcRunner;", "", "<init>", "()V", "OUTPUT_LIMIT", "", "READ_CHUNK", "PATH", "", "NO_PROXY", "ENV_NAME", "Lkotlin/text/Regex;", "RESERVED_ENV", "", "argv", "", "dirs", "Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", VoiceVendors.F_WORKSPACE, "Ljava/io/File;", "cwd", "timeoutSec", "network", "", "standIns", "command", "devices", "pty", "ptyCols", "ptyRows", "ptySizePath", "env", "", "bridgeName", HelperHandoff.KEY_TOKEN, TerminalActivity.EXTRA_CONVERSATION, "proxy", "extra", "timezone", "zone", "Lkotlin/Function0;", "Ljava/time/ZoneId;", "timezone$app_release", "collect", "Lkotlin/Pair;", "", "", "input", "Ljava/io/InputStream;", "limit", "collect$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProcRunner {
    public static final String NO_PROXY = "localhost,127.0.0.1,::1,127.0.0.0/8,10.0.0.0/8,172.16.0.0/12,192.168.0.0/16,169.254.0.0/16,100.64.0.0/10,fc00::/7,fe80::/10,.localhost,.local,.lan,.home.arpa,.internal";
    public static final int OUTPUT_LIMIT = 1048576;
    public static final String PATH = "/usr/local/sbin:/usr/local/bin:/usr/sbin:/usr/bin:/sbin:/bin";
    public static final int READ_CHUNK = 65536;
    public static final ProcRunner INSTANCE = new ProcRunner();
    private static final Regex ENV_NAME = new Regex("[A-Za-z_][A-Za-z0-9_]*");
    private static final Set<String> RESERVED_ENV = SetsKt.setOf((Object[]) new String[]{"PROOT_LOADER", "PROOT_TMP_DIR", "HOME", "PATH", "LANG", "TMPDIR", "TZ", "MIKA_BRIDGE", "MIKA_TOKEN", "MIKA_CONVERSATION", "TERM", "HISTFILE", "http_proxy", "https_proxy", "all_proxy", "no_proxy", "HTTP_PROXY", "HTTPS_PROXY", "ALL_PROXY", "NO_PROXY"});
    public static final int $stable = 8;

    private ProcRunner() {
    }

    public final List<String> argv(SandboxDirs dirs, File workspace, String cwd, int timeoutSec, boolean network, List<String> standIns, List<String> command, List<String> devices, boolean pty, int ptyCols, int ptyRows, File ptySizePath) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(cwd, "cwd");
        Intrinsics.checkNotNullParameter(standIns, "standIns");
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(devices, "devices");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        String path = dirs.lib("libmikarun.so").getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        listCreateListBuilder.add(path);
        if (timeoutSec > 0) {
            listCreateListBuilder.addAll(CollectionsKt.listOf((Object[]) new String[]{"--timeout", String.valueOf(timeoutSec)}));
        }
        String[] strArr = new String[2];
        strArr[0] = "--net";
        strArr[1] = network ? "on" : "off";
        listCreateListBuilder.addAll(CollectionsKt.listOf((Object[]) strArr));
        if (pty) {
            listCreateListBuilder.addAll(CollectionsKt.listOf((Object[]) new String[]{"--pty", "--pty-cols", String.valueOf(ptyCols), "--pty-rows", String.valueOf(ptyRows)}));
        }
        if (pty && ptySizePath != null) {
            listCreateListBuilder.addAll(CollectionsKt.listOf((Object[]) new String[]{"--pty-size", ptySizePath.getPath()}));
        }
        listCreateListBuilder.add("--");
        String path2 = dirs.lib("libproot.so").getPath();
        Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
        listCreateListBuilder.add(path2);
        listCreateListBuilder.addAll(CollectionsKt.listOf((Object[]) new String[]{"--kill-on-exit", "--link2symlink", "-0", "-r", dirs.getRootfs().getPath()}));
        listCreateListBuilder.addAll(devices);
        listCreateListBuilder.addAll(CollectionsKt.listOf((Object[]) new String[]{"-b", "/proc", "-b", "/sys"}));
        for (String str : standIns) {
            listCreateListBuilder.addAll(CollectionsKt.listOf((Object[]) new String[]{"-b", new File(dirs.getProcStandIns(), str).getPath() + ":/proc/" + str}));
        }
        String[] strArr2 = new String[8];
        strArr2[0] = "-b";
        strArr2[1] = workspace.getPath() + ":/workspace";
        strArr2[2] = "-b";
        strArr2[3] = dirs.getSkills().getPath() + ":/opt/mika/skills";
        strArr2[4] = "-b";
        strArr2[5] = dirs.getMcpCache().getPath() + ":/opt/mika/mcp-cache";
        strArr2[6] = "-w";
        strArr2[7] = cwd.length() == 0 ? SandboxPaths.WORKSPACE : WebLimitsKt.WORKSPACE_PREFIX + cwd;
        listCreateListBuilder.addAll(CollectionsKt.listOf((Object[]) strArr2));
        listCreateListBuilder.addAll(command);
        return CollectionsKt.build(listCreateListBuilder);
    }

    public final Map<String, String> env(SandboxDirs dirs, String bridgeName, String token, String conversationId, String proxy, boolean pty, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        String path = dirs.lib("libproot_loader.so").getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        mapCreateMapBuilder.put("PROOT_LOADER", path);
        String path2 = dirs.getTmp().getPath();
        Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
        mapCreateMapBuilder.put("PROOT_TMP_DIR", path2);
        mapCreateMapBuilder.put("HOME", "/root");
        mapCreateMapBuilder.put("PATH", PATH);
        mapCreateMapBuilder.put("LANG", "C.UTF-8");
        mapCreateMapBuilder.put("TMPDIR", "/tmp");
        mapCreateMapBuilder.put("TZ", timezone$app_release$default(INSTANCE, null, 1, null));
        if (bridgeName != null) {
        }
        if (token != null) {
        }
        mapCreateMapBuilder.put("MIKA_CONVERSATION", conversationId);
        if (pty) {
            mapCreateMapBuilder.put("TERM", "xterm-256color");
            mapCreateMapBuilder.put("HISTFILE", "/dev/null");
        }
        if (!StringsKt.isBlank(proxy)) {
            for (String str : CollectionsKt.listOf((Object[]) new String[]{"http_proxy", "https_proxy", "all_proxy"})) {
                mapCreateMapBuilder.put(str, proxy);
                String upperCase = str.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                mapCreateMapBuilder.put(upperCase, proxy);
            }
            mapCreateMapBuilder.put("no_proxy", "localhost,127.0.0.1,::1,127.0.0.0/8,10.0.0.0/8,172.16.0.0/12,192.168.0.0/16,169.254.0.0/16,100.64.0.0/10,fc00::/7,fe80::/10,.localhost,.local,.lan,.home.arpa,.internal");
            mapCreateMapBuilder.put("NO_PROXY", "localhost,127.0.0.1,::1,127.0.0.0/8,10.0.0.0/8,172.16.0.0/12,192.168.0.0/16,169.254.0.0/16,100.64.0.0/10,fc00::/7,fe80::/10,.localhost,.local,.lan,.home.arpa,.internal");
        }
        for (Map.Entry<String, String> entry : extra.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!ENV_NAME.matches(key) || RESERVED_ENV.contains(key)) {
                throw new IllegalArgumentException("Invalid environment variable name".toString());
            }
            if (StringsKt.contains$default((CharSequence) value, (char) 0, false, 2, (Object) null)) {
                throw new IllegalArgumentException("Environment values cannot contain NUL".toString());
            }
            mapCreateMapBuilder.put(key, value);
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String timezone$app_release$default(ProcRunner procRunner, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = ProcRunner$timezone$1.INSTANCE;
        }
        return procRunner.timezone$app_release(function0);
    }

    public final String timezone$app_release(Function0<? extends ZoneId> zone) {
        Object objM9749constructorimpl;
        String str;
        StringBuilder sbAppend;
        String str2;
        int i;
        Intrinsics.checkNotNullParameter(zone, "zone");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(zone.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        ZoneOffset zoneOffset = null;
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        ZoneId zoneId = (ZoneId) objM9749constructorimpl;
        if (zoneId == null) {
            return "UTC";
        }
        ZoneOffset zoneOffset2 = zoneId instanceof ZoneOffset ? (ZoneOffset) zoneId : null;
        if (zoneOffset2 == null) {
            String id = zoneId.getId();
            Intrinsics.checkNotNull(id);
            if (!StringsKt.startsWith$default(id, TimeZones.GMT_ID, false, 2, (Object) null) && !StringsKt.startsWith$default(id, "UT", false, 2, (Object) null)) {
                id = null;
            }
            if (id != null) {
                ZoneId zoneIdNormalized = zoneId.normalized();
                if (zoneIdNormalized instanceof ZoneOffset) {
                    zoneOffset2 = (ZoneOffset) zoneIdNormalized;
                    zoneOffset = zoneOffset2;
                }
            }
        } else {
            zoneOffset = zoneOffset2;
        }
        if (zoneOffset != null) {
            int totalSeconds = zoneOffset.getTotalSeconds();
            if (totalSeconds == 0) {
                return "UTC";
            }
            if (totalSeconds % 3600 == 0 && -12 <= (i = totalSeconds / 3600) && i < 15) {
                return "Etc/GMT" + (totalSeconds > 0 ? "-" : "+") + Math.abs(i);
            }
            int iAbs = Math.abs(totalSeconds);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            int i2 = iAbs / 3600;
            int i3 = (iAbs / 60) % 60;
            String str3 = String.format(Locale.ROOT, "%02d%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3)}, 2));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str4 = String.format(Locale.ROOT, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3)}, 2));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            int i4 = iAbs % 60;
            if (i4 != 0) {
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                str = String.format(Locale.ROOT, ":%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i4)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else {
                str = "";
            }
            String str5 = str4 + str;
            if (totalSeconds > 0) {
                sbAppend = new StringBuilder("<+").append(str3);
                str2 = ">-";
            } else {
                sbAppend = new StringBuilder("<-").append(str3);
                str2 = LearnRunner.MERGE_INTO;
            }
            return sbAppend.append(str2).append(str5).toString();
        }
        String id2 = zoneId.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        return id2;
    }

    public static /* synthetic */ Pair collect$app_release$default(ProcRunner procRunner, InputStream inputStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1048576;
        }
        return procRunner.collect$app_release(inputStream, i);
    }

    public final Pair<byte[], Long> collect$app_release(InputStream input, int limit) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        OutputCollector outputCollector = new OutputCollector(limit);
        outputCollector.drain(input);
        return outputCollector.snapshot();
    }
}
