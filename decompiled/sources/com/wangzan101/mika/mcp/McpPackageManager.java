package com.wangzan101.mika.mcp;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.core.cap.mcp.McpPackageSpec;
import com.wangzan101.mika.core.cap.sandbox.CommandResult;
import com.wangzan101.mika.core.cap.sandbox.SandboxPort;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.proactive.LearnRunner;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: McpPackageManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0010J$\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0082@¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/mcp/McpPackageManager;", "Lcom/wangzan101/mika/mcp/McpPackageProvisioner;", "port", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxPort;", "networkAllowed", "Lkotlin/Function0;", "", "<init>", "(Lcom/wangzan101/mika/core/cap/sandbox/SandboxPort;Lkotlin/jvm/functions/Function0;)V", "prepare", "", "", VoiceVendors.F_WORKSPACE, "spec", "Lcom/wangzan101/mika/core/cap/mcp/McpPackageSpec;", "confirmed", "(Ljava/lang/String;Lcom/wangzan101/mika/core/cap/mcp/McpPackageSpec;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ProviderStore.PROBE_ID, "argv", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prefix", "cache", "installArgv", "requireSupported", "", "consentError", "Lcom/wangzan101/mika/core/workspace/SandboxError;", "cacheDir", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpPackageManager implements McpPackageProvisioner {

    @Deprecated
    public static final long CLEANUP_TIMEOUT_MS = 30000;

    @Deprecated
    public static final long INSTALL_TIMEOUT_MS = 300000;

    @Deprecated
    public static final long PROBE_TIMEOUT_MS = 15000;
    private final Function0<Boolean> networkAllowed;
    private final SandboxPort port;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.McpPackageManager$prepare$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpPackageManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.mcp.McpPackageManager", f = "McpPackageManager.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 3, 3, 3, 3, 4, 4}, l = {32, MotionEventCompat.AXIS_GENERIC_7, 40, MotionEventCompat.AXIS_GENERIC_16, 48}, m = "prepare", n = {VoiceVendors.F_WORKSPACE, "spec", "cache", "marker", "confirmed", VoiceVendors.F_WORKSPACE, "spec", "cache", "marker", "spec", "result", VoiceVendors.F_WORKSPACE, "spec", "cache", "marker", "spec", "cache"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpPackageManager.this.prepare(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.McpPackageManager$probe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpPackageManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.mcp.McpPackageManager", f = "McpPackageManager.kt", i = {}, l = {53}, m = ProviderStore.PROBE_ID, n = {}, s = {})
    static final class C15341 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15341(Continuation<? super C15341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpPackageManager.this.probe(null, null, this);
        }
    }

    public McpPackageManager(SandboxPort port, Function0<Boolean> networkAllowed) {
        Intrinsics.checkNotNullParameter(port, "port");
        Intrinsics.checkNotNullParameter(networkAllowed, "networkAllowed");
        this.port = port;
        this.networkAllowed = networkAllowed;
    }

    public /* synthetic */ McpPackageManager(final SandboxPort sandboxPort, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sandboxPort, (i & 2) != 0 ? new Function0() { // from class: com.wangzan101.mika.mcp.McpPackageManager$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(sandboxPort.networkAllowed());
            }
        } : function0);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x018e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x018f  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:63:0x0222 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0223  */
    /* JADX WARN: Code duplicated, block: B:67:0x024e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x024f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.wangzan101.mika.mcp.McpPackageProvisioner
    public Object prepare(String str, McpPackageSpec mcpPackageSpec, boolean z, Continuation<? super List<String>> continuation) throws SandboxError {
        AnonymousClass1 anonymousClass1;
        String strCacheDir;
        boolean z2;
        Object objProbe;
        String str2;
        Object objRun;
        String str3;
        String str4;
        McpPackageSpec mcpPackageSpec2;
        String str5;
        CommandResult commandResult;
        CommandResult commandResult2;
        McpPackageSpec mcpPackageSpec3;
        Object objRun2;
        SandboxPort sandboxPort;
        List<String> listListOf;
        Function1<? super String, Unit> function1;
        Object obj;
        String str6;
        String str7;
        char c;
        boolean z3;
        SandboxPort sandboxPort2;
        List<String> listListOf2;
        Function1<? super String, Unit> function2;
        String str8;
        McpPackageSpec mcpPackageSpec4;
        String str9 = str;
        McpPackageSpec mcpPackageSpec5 = mcpPackageSpec;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj2);
            strCacheDir = cacheDir(mcpPackageSpec5);
            String str10 = strCacheDir + "/.ok";
            List listListOf3 = CollectionsKt.listOf((Object[]) new String[]{"test", "-f", str10});
            anonymousClass1.L$0 = str9;
            anonymousClass1.L$1 = mcpPackageSpec5;
            anonymousClass1.L$2 = strCacheDir;
            anonymousClass1.L$3 = str10;
            z2 = z;
            anonymousClass1.Z$0 = z2;
            anonymousClass1.label = 1;
            objProbe = probe(str9, listListOf3, anonymousClass1);
            if (objProbe == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str10;
        } else if (i == 1) {
            boolean z4 = anonymousClass1.Z$0;
            String str11 = (String) anonymousClass1.L$3;
            String str12 = (String) anonymousClass1.L$2;
            McpPackageSpec mcpPackageSpec6 = (McpPackageSpec) anonymousClass1.L$1;
            String str13 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj2);
            str2 = str11;
            mcpPackageSpec5 = mcpPackageSpec6;
            objProbe = obj2;
            strCacheDir = str12;
            z2 = z4;
            str9 = str13;
        } else {
            if (i != 2) {
                if (i == 3) {
                    commandResult2 = (CommandResult) anonymousClass1.L$1;
                    mcpPackageSpec3 = (McpPackageSpec) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        c = 1;
                        try {
                            Result.m9749constructorimpl((CommandResult) obj2);
                            z3 = c;
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th));
                            z3 = c;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        c = 1;
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                        z3 = c;
                        throw new SandboxError("mcp_package_install_failed", "Installing " + mcpPackageSpec3.getName() + StringUtils.SPACE + mcpPackageSpec3.getVersion() + " failed: " + StringsKt.takeLast(StringsKt.trim((CharSequence) commandResult2.getOutput()).toString(), 400), z3);
                    }
                    throw new SandboxError("mcp_package_install_failed", "Installing " + mcpPackageSpec3.getName() + StringUtils.SPACE + mcpPackageSpec3.getVersion() + " failed: " + StringsKt.takeLast(StringsKt.trim((CharSequence) commandResult2.getOutput()).toString(), 400), z3);
                }
                if (i == 4) {
                    str4 = (String) anonymousClass1.L$3;
                    str5 = (String) anonymousClass1.L$2;
                    McpPackageSpec mcpPackageSpec7 = (McpPackageSpec) anonymousClass1.L$1;
                    str7 = (String) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    mcpPackageSpec2 = mcpPackageSpec7;
                    c = 1;
                    obj = null;
                    sandboxPort2 = this.port;
                    String[] strArr = new String[2];
                    strArr[0] = "touch";
                    strArr[c] = str4;
                    listListOf2 = CollectionsKt.listOf((Object[]) strArr);
                    function2 = new Function1() { // from class: com.wangzan101.mika.mcp.McpPackageManager$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return McpPackageManager.prepare$lambda$5((String) obj3);
                        }
                    };
                    anonymousClass1.L$0 = mcpPackageSpec2;
                    anonymousClass1.L$1 = str5;
                    anonymousClass1.L$2 = obj;
                    anonymousClass1.L$3 = obj;
                    anonymousClass1.label = 5;
                    if (sandboxPort2.run(str7, listListOf2, null, 30000L, function2, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str8 = str5;
                    mcpPackageSpec4 = mcpPackageSpec2;
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str8 = (String) anonymousClass1.L$1;
                    mcpPackageSpec4 = (McpPackageSpec) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj2);
                }
                return prefix(mcpPackageSpec4, str8);
            }
            str4 = (String) anonymousClass1.L$3;
            str5 = (String) anonymousClass1.L$2;
            McpPackageSpec mcpPackageSpec8 = (McpPackageSpec) anonymousClass1.L$1;
            String str14 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj2);
            str3 = str14;
            objRun = obj2;
            mcpPackageSpec2 = mcpPackageSpec8;
            commandResult = (CommandResult) objRun;
            if (commandResult.getExitCode() != 0) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    McpPackageManager mcpPackageManager = this;
                    SandboxPort sandboxPort3 = this.port;
                    List<String> listListOf4 = CollectionsKt.listOf((Object[]) new String[]{"rm", "-rf", str5});
                    Function1<? super String, Unit> function3 = new Function1() { // from class: com.wangzan101.mika.mcp.McpPackageManager$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return McpPackageManager.prepare$lambda$3$lambda$2((String) obj3);
                        }
                    };
                    anonymousClass1.L$0 = mcpPackageSpec2;
                    anonymousClass1.L$1 = commandResult;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = r11;
                    commandResult2 = commandResult;
                    try {
                        objRun2 = sandboxPort3.run(str3, listListOf4, null, 30000L, function3, anonymousClass1);
                        if (objRun2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mcpPackageSpec3 = mcpPackageSpec2;
                        obj2 = objRun2;
                        Result.m9749constructorimpl((CommandResult) obj2);
                        z3 = c;
                        throw new SandboxError("mcp_package_install_failed", "Installing " + mcpPackageSpec3.getName() + StringUtils.SPACE + mcpPackageSpec3.getVersion() + " failed: " + StringsKt.takeLast(StringsKt.trim((CharSequence) commandResult2.getOutput()).toString(), 400), z3);
                    } catch (Throwable th3) {
                        th = th3;
                        mcpPackageSpec3 = mcpPackageSpec2;
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                        z3 = c;
                        throw new SandboxError("mcp_package_install_failed", "Installing " + mcpPackageSpec3.getName() + StringUtils.SPACE + mcpPackageSpec3.getVersion() + " failed: " + StringsKt.takeLast(StringsKt.trim((CharSequence) commandResult2.getOutput()).toString(), 400), z3);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    commandResult2 = commandResult;
                }
            } else {
                sandboxPort = this.port;
                listListOf = CollectionsKt.listOf((Object[]) new String[]{"mkdir", "-p", str5});
                function1 = new Function1() { // from class: com.wangzan101.mika.mcp.McpPackageManager$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return McpPackageManager.prepare$lambda$4((String) obj3);
                    }
                };
                anonymousClass1.L$0 = str3;
                anonymousClass1.L$1 = mcpPackageSpec2;
                anonymousClass1.L$2 = str5;
                anonymousClass1.L$3 = str4;
                anonymousClass1.label = 4;
                obj = null;
                str6 = str3;
                if (sandboxPort.run(str3, listListOf, null, 30000L, function1, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str7 = str6;
                sandboxPort2 = this.port;
                String[] strArr2 = new String[2];
                strArr2[0] = "touch";
                strArr2[c] = str4;
                listListOf2 = CollectionsKt.listOf((Object[]) strArr2);
                function2 = new Function1() { // from class: com.wangzan101.mika.mcp.McpPackageManager$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return McpPackageManager.prepare$lambda$5((String) obj3);
                    }
                };
                anonymousClass1.L$0 = mcpPackageSpec2;
                anonymousClass1.L$1 = str5;
                anonymousClass1.L$2 = obj;
                anonymousClass1.L$3 = obj;
                anonymousClass1.label = 5;
                if (sandboxPort2.run(str7, listListOf2, null, 30000L, function2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str8 = str5;
                mcpPackageSpec4 = mcpPackageSpec2;
                return prefix(mcpPackageSpec4, str8);
            }
        }
        if (((Boolean) objProbe).booleanValue()) {
            return prefix(mcpPackageSpec5, strCacheDir);
        }
        if (!z2) {
            throw consentError(mcpPackageSpec5);
        }
        requireSupported(mcpPackageSpec5);
        if (!this.networkAllowed.invoke().booleanValue()) {
            throw new SandboxError("mcp_package_network", "The sandbox has no network access, so this package cannot be installed. Turn on network access and try again.", true);
        }
        SandboxPort sandboxPort4 = this.port;
        List<String> listInstallArgv = installArgv(mcpPackageSpec5, strCacheDir);
        Function1<? super String, Unit> function4 = new Function1() { // from class: com.wangzan101.mika.mcp.McpPackageManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return McpPackageManager.prepare$lambda$1((String) obj3);
            }
        };
        anonymousClass1.L$0 = str9;
        anonymousClass1.L$1 = mcpPackageSpec5;
        anonymousClass1.L$2 = strCacheDir;
        anonymousClass1.L$3 = str2;
        anonymousClass1.label = 2;
        String str15 = str2;
        objRun = sandboxPort4.run(str9, listInstallArgv, null, 300000L, function4, anonymousClass1);
        if (objRun == coroutine_suspended) {
            return coroutine_suspended;
        }
        str3 = str9;
        str4 = str15;
        String str16 = strCacheDir;
        mcpPackageSpec2 = mcpPackageSpec5;
        str5 = str16;
        commandResult = (CommandResult) objRun;
        if (commandResult.getExitCode() != 0) {
            Result.Companion companion5 = Result.INSTANCE;
            McpPackageManager mcpPackageManager2 = this;
            SandboxPort sandboxPort5 = this.port;
            List<String> listListOf5 = CollectionsKt.listOf((Object[]) new String[]{"rm", "-rf", str5});
            Function1<? super String, Unit> function5 = new Function1() { // from class: com.wangzan101.mika.mcp.McpPackageManager$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return McpPackageManager.prepare$lambda$3$lambda$2((String) obj3);
                }
            };
            anonymousClass1.L$0 = mcpPackageSpec2;
            anonymousClass1.L$1 = commandResult;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.label = r11;
            commandResult2 = commandResult;
            objRun2 = sandboxPort5.run(str3, listListOf5, null, 30000L, function5, anonymousClass1);
            if (objRun2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            mcpPackageSpec3 = mcpPackageSpec2;
            obj2 = objRun2;
            Result.m9749constructorimpl((CommandResult) obj2);
            z3 = c;
            throw new SandboxError("mcp_package_install_failed", "Installing " + mcpPackageSpec3.getName() + StringUtils.SPACE + mcpPackageSpec3.getVersion() + " failed: " + StringsKt.takeLast(StringsKt.trim((CharSequence) commandResult2.getOutput()).toString(), 400), z3);
        }
        sandboxPort = this.port;
        listListOf = CollectionsKt.listOf((Object[]) new String[]{"mkdir", "-p", str5});
        function1 = new Function1() { // from class: com.wangzan101.mika.mcp.McpPackageManager$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return McpPackageManager.prepare$lambda$4((String) obj3);
            }
        };
        anonymousClass1.L$0 = str3;
        anonymousClass1.L$1 = mcpPackageSpec2;
        anonymousClass1.L$2 = str5;
        anonymousClass1.L$3 = str4;
        anonymousClass1.label = 4;
        obj = null;
        str6 = str3;
        if (sandboxPort.run(str3, listListOf, null, 30000L, function1, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        str7 = str6;
        sandboxPort2 = this.port;
        String[] strArr3 = new String[2];
        strArr3[0] = "touch";
        strArr3[c] = str4;
        listListOf2 = CollectionsKt.listOf((Object[]) strArr3);
        function2 = new Function1() { // from class: com.wangzan101.mika.mcp.McpPackageManager$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return McpPackageManager.prepare$lambda$5((String) obj3);
            }
        };
        anonymousClass1.L$0 = mcpPackageSpec2;
        anonymousClass1.L$1 = str5;
        anonymousClass1.L$2 = obj;
        anonymousClass1.L$3 = obj;
        anonymousClass1.label = 5;
        if (sandboxPort2.run(str7, listListOf2, null, 30000L, function2, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        str8 = str5;
        mcpPackageSpec4 = mcpPackageSpec2;
        return prefix(mcpPackageSpec4, str8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepare$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepare$lambda$3$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepare$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prepare$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object probe(String str, List<String> list, Continuation<? super Boolean> continuation) {
        C15341 c15341;
        if (continuation instanceof C15341) {
            c15341 = (C15341) continuation;
            if ((c15341.label & Integer.MIN_VALUE) != 0) {
                c15341.label -= Integer.MIN_VALUE;
            } else {
                c15341 = new C15341(continuation);
            }
        } else {
            c15341 = new C15341(continuation);
        }
        C15341 c15342 = c15341;
        Object objRun = c15342.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15342.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRun);
            SandboxPort sandboxPort = this.port;
            Function1<? super String, Unit> function1 = new Function1() { // from class: com.wangzan101.mika.mcp.McpPackageManager$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpPackageManager.probe$lambda$6((String) obj);
                }
            };
            c15342.label = 1;
            objRun = sandboxPort.run(str, list, null, 15000L, function1, c15342);
            if (objRun == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRun);
        }
        return Boxing.boxBoolean(((CommandResult) objRun).getExitCode() == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit probe$lambda$6(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private final List<String> prefix(McpPackageSpec spec, String cache) {
        String ecosystem = spec.getEcosystem();
        if (Intrinsics.areEqual(ecosystem, "npm")) {
            return CollectionsKt.listOf(cache + "/node_modules/.bin");
        }
        return Intrinsics.areEqual(ecosystem, "pypi") ? CollectionsKt.listOf(cache + "/bin") : CollectionsKt.emptyList();
    }

    private final List<String> installArgv(McpPackageSpec spec, String cache) {
        String ecosystem = spec.getEcosystem();
        if (Intrinsics.areEqual(ecosystem, "npm")) {
            return CollectionsKt.listOf((Object[]) new String[]{"npm", "install", spec.getName() + LearnRunner.KEY_SINCE + spec.getVersion(), "--ignore-scripts", "--no-audit", "--no-fund", "--no-save", "--prefix", cache});
        }
        if (!Intrinsics.areEqual(ecosystem, "pypi")) {
            return CollectionsKt.emptyList();
        }
        return CollectionsKt.listOf((Object[]) new String[]{"python3", "-m", "pip", "install", spec.getName() + "==" + spec.getVersion(), "--only-binary=:all:", "--prefix", cache});
    }

    private final void requireSupported(McpPackageSpec spec) throws SandboxError {
        if (!SetsKt.setOf((Object[]) new String[]{"npm", "pypi"}).contains(spec.getEcosystem())) {
            throw new SandboxError("mcp_package_unsupported", "Packages from " + spec.getEcosystem() + " are not supported for stdio servers.", false);
        }
    }

    private final SandboxError consentError(McpPackageSpec spec) {
        return new SandboxError("mcp_package_consent", "This stdio server needs to install " + spec.getName() + StringUtils.SPACE + spec.getVersion() + " from " + spec.getSource() + ". Confirm to download and install it.", true);
    }

    private final String cacheDir(McpPackageSpec spec) {
        String name = spec.getName();
        ArrayList arrayList = new ArrayList(name.length());
        for (int i = 0; i < name.length(); i++) {
            char cCharAt = name.charAt(i);
            if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '.' && cCharAt != '-' && cCharAt != '_') {
                cCharAt = '_';
            }
            arrayList.add(Character.valueOf(cCharAt));
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
        return "/opt/mika/mcp-cache/" + spec.getEcosystem() + "-" + strJoinToString$default + "-" + spec.getVersion();
    }

    /* JADX INFO: compiled from: McpPackageManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/mcp/McpPackageManager$Companion;", "", "<init>", "()V", "PROBE_TIMEOUT_MS", "", "CLEANUP_TIMEOUT_MS", "INSTALL_TIMEOUT_MS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
