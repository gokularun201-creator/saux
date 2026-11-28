package com.wangzan101.mika.core.cap.sandbox;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.learn.knowledge.ScriptEntry;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.SandboxTree;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SandboxPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH\u0016JJ\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00190\u0018H¦@¢\u0006\u0002\u0010\u001aJF\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u001eH\u0096@¢\u0006\u0002\u0010\u001fJ*\u0010 \u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020#H\u0096@¢\u0006\u0002\u0010%JT\u0010&\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00190\u00182\b\u0010'\u001a\u0004\u0018\u00010(H\u0096@¢\u0006\u0002\u0010)J\"\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\rH&J.\u00102\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u0011\u0018\u0001032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\rH&J\u001e\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020+2\u0006\u00107\u001a\u00020\u0011H¦@¢\u0006\u0002\u00108J\b\u00109\u001a\u00020\u0016H&J\u0010\u0010:\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0018\u0010;\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\u0011H&J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u00132\u0006\u0010?\u001a\u00020\u0011H&J\u0016\u0010@\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010AJ\u000e\u0010B\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010CJ\u001e\u0010D\u001a\u00020\r2\u0006\u0010?\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010ER\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010.\u001a\u00020/X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u0006F"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/SandboxPort;", "", "folderFiles", "Lcom/wangzan101/mika/core/cap/sandbox/FolderFiles;", "getFolderFiles", "()Lcom/wangzan101/mika/core/cap/sandbox/FolderFiles;", "tree", "Lcom/wangzan101/mika/core/workspace/SandboxTree;", "getTree", "()Lcom/wangzan101/mika/core/workspace/SandboxTree;", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus;", "networkAllowed", "", "run", "Lcom/wangzan101/mika/core/cap/sandbox/CommandResult;", VoiceVendors.F_WORKSPACE, "", "argv", "", "cwd", "timeoutMs", "", "onProgress", "Lkotlin/Function1;", "", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openProcess", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxProcess;", "environment", "", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openShell", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxShell;", "cols", "", "rows", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runWithPhone", "phone", "Lcom/wangzan101/mika/core/cap/sandbox/PhoneCommandHandler;", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/cap/sandbox/PhoneCommandHandler;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hostPath", "Ljava/io/File;", "sandboxPath", "forWrite", "files", "Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;", "getFiles", "()Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;", "hostRoot", "Lkotlin/Pair;", "normalized", "share", "file", "name", "(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "freeBytes", "workspaceBytes", "saveOutput", "text", "scriptManifest", "Lcom/wangzan101/mika/core/learn/knowledge/ScriptEntry;", "skillPath", "awaitReady", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepare", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyScript", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SandboxPort {
    Object awaitReady(long j, Continuation<? super SandboxStatus> continuation);

    long freeBytes();

    WorkspaceFileGate getFiles();

    FolderFiles getFolderFiles();

    SandboxTree getTree();

    File hostPath(String workspace, String sandboxPath, boolean forWrite);

    Pair<File, String> hostRoot(String workspace, String normalized, boolean forWrite);

    boolean networkAllowed();

    Object openProcess(String str, List<String> list, String str2, Map<String, String> map, Continuation<? super SandboxProcess> continuation);

    Object openShell(String str, int i, int i2, Continuation<? super SandboxShell> continuation);

    Object prepare(Continuation<? super Unit> continuation);

    Object run(String str, List<String> list, String str2, long j, Function1<? super String, Unit> function1, Continuation<? super CommandResult> continuation);

    Object runWithPhone(String str, List<String> list, String str2, long j, Function1<? super String, Unit> function1, PhoneCommandHandler phoneCommandHandler, Continuation<? super CommandResult> continuation);

    String saveOutput(String workspace, String text);

    List<ScriptEntry> scriptManifest(String skillPath);

    Object share(File file, String str, Continuation<? super String> continuation);

    SandboxStatus status();

    Object verifyScript(String str, String str2, Continuation<? super Boolean> continuation);

    long workspaceBytes(String workspace);

    /* JADX INFO: compiled from: SandboxPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static FolderFiles getFolderFiles(SandboxPort sandboxPort) {
            return null;
        }

        public static boolean networkAllowed(SandboxPort sandboxPort) {
            SandboxStatus sandboxStatusStatus = sandboxPort.status();
            SandboxStatus.Ready ready = sandboxStatusStatus instanceof SandboxStatus.Ready ? (SandboxStatus.Ready) sandboxStatusStatus : null;
            return ready != null && ready.getNetwork();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object openProcess$default(SandboxPort sandboxPort, String str, List list, String str2, Map map, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openProcess");
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            String str3 = str2;
            if ((i & 8) != 0) {
                map = MapsKt.emptyMap();
            }
            return sandboxPort.openProcess(str, list, str3, map, continuation);
        }

        public static Object openProcess(SandboxPort sandboxPort, String str, List<String> list, String str2, Map<String, String> map, Continuation<? super SandboxProcess> continuation) throws SandboxError {
            throw new SandboxError("sandbox_stdio_unsupported", "This device cannot run stdio MCP servers.", true);
        }

        public static /* synthetic */ Object openShell$default(SandboxPort sandboxPort, String str, int i, int i2, Continuation continuation, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openShell");
            }
            if ((i3 & 2) != 0) {
                i = 80;
            }
            if ((i3 & 4) != 0) {
                i2 = 24;
            }
            return sandboxPort.openShell(str, i, i2, continuation);
        }

        public static Object openShell(SandboxPort sandboxPort, String str, int i, int i2, Continuation<? super SandboxShell> continuation) throws SandboxError {
            throw new SandboxError("sandbox_shell_unsupported", "This device cannot open a terminal.", true);
        }

        public static Object runWithPhone(SandboxPort sandboxPort, String str, List<String> list, String str2, long j, Function1<? super String, Unit> function1, PhoneCommandHandler phoneCommandHandler, Continuation<? super CommandResult> continuation) {
            return sandboxPort.run(str, list, str2, j, function1, continuation);
        }

        public static Object awaitReady(SandboxPort sandboxPort, long j, Continuation<? super SandboxStatus> continuation) {
            return sandboxPort.status();
        }

        public static Object prepare(SandboxPort sandboxPort, Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }

        public static Object verifyScript(SandboxPort sandboxPort, String str, String str2, Continuation<? super Boolean> continuation) {
            return Boxing.boxBoolean(true);
        }
    }
}
