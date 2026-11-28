package com.wangzan101.mika.plugin;

import com.wangzan101.mika.core.tool.ScriptResult;
import com.wangzan101.mika.core.tool.ScriptRunner;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: PluginScriptRunner.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ:\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J:\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00032\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/plugin/PluginScriptRunner;", "Lcom/wangzan101/mika/core/tool/ScriptRunner;", "shell", "", "envProvider", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "run", "Lcom/wangzan101/mika/core/tool/ScriptResult;", "script", "Ljava/io/File;", "argsFile", "env", "timeoutMs", "", "(Ljava/io/File;Ljava/io/File;Ljava/util/Map;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runStdin", "stdin", "(Ljava/io/File;Ljava/lang/String;Ljava/util/Map;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginScriptRunner implements ScriptRunner {
    public static final int $stable = 0;
    private final Function0<Map<String, String>> envProvider;
    private final String shell;

    /* JADX WARN: Multi-variable type inference failed */
    public PluginScriptRunner() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PluginScriptRunner(String shell, Function0<? extends Map<String, String>> envProvider) {
        Intrinsics.checkNotNullParameter(shell, "shell");
        Intrinsics.checkNotNullParameter(envProvider, "envProvider");
        this.shell = shell;
        this.envProvider = envProvider;
    }

    public /* synthetic */ PluginScriptRunner(String str, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "/system/bin/sh" : str, (i & 2) != 0 ? new Function0() { // from class: com.wangzan101.mika.plugin.PluginScriptRunner$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapsKt.emptyMap();
            }
        } : function0);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.plugin.PluginScriptRunner$run$2, reason: invalid class name */
    /* JADX INFO: compiled from: PluginScriptRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ScriptResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.plugin.PluginScriptRunner$run$2", f = "PluginScriptRunner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScriptResult>, Object> {
        final /* synthetic */ File $argsFile;
        final /* synthetic */ Map<String, String> $env;
        final /* synthetic */ File $script;
        final /* synthetic */ long $timeoutMs;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(File file, File file2, long j, Map<String, String> map, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$script = file;
            this.$argsFile = file2;
            this.$timeoutMs = j;
            this.$env = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = PluginScriptRunner.this.new AnonymousClass2(this.$script, this.$argsFile, this.$timeoutMs, this.$env, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScriptResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InterruptedException, IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ProcessBuilder processBuilder = new ProcessBuilder(PluginScriptRunner.this.shell, this.$script.getAbsolutePath(), this.$argsFile.getAbsolutePath());
            Map<String, String> mapEnvironment = processBuilder.environment();
            File file = this.$argsFile;
            PluginScriptRunner pluginScriptRunner = PluginScriptRunner.this;
            Map<String, String> map = this.$env;
            mapEnvironment.put("MIKA_ARGS_FILE", file.getAbsolutePath());
            mapEnvironment.putAll((Map) pluginScriptRunner.envProvider.invoke());
            mapEnvironment.putAll(map);
            final Process processStart = processBuilder.start();
            CompletableFuture completableFutureSupplyAsync = CompletableFuture.supplyAsync(new Supplier() { // from class: com.wangzan101.mika.plugin.PluginScriptRunner$run$2$$ExternalSyntheticLambda0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return PluginScriptRunner.AnonymousClass2.invokeSuspend$lambda$1(processStart);
                }
            });
            CompletableFuture completableFutureSupplyAsync2 = CompletableFuture.supplyAsync(new Supplier() { // from class: com.wangzan101.mika.plugin.PluginScriptRunner$run$2$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    return PluginScriptRunner.AnonymousClass2.invokeSuspend$lambda$2(processStart);
                }
            });
            boolean zWaitFor = processStart.waitFor(this.$timeoutMs, TimeUnit.MILLISECONDS);
            if (!zWaitFor) {
                processStart.destroyForcibly();
                processStart.waitFor(2L, TimeUnit.SECONDS);
            }
            int iExitValue = zWaitFor ? processStart.exitValue() : -1;
            Intrinsics.checkNotNull(completableFutureSupplyAsync);
            String strInvokeSuspend$read = invokeSuspend$read(coroutineScope, completableFutureSupplyAsync);
            Intrinsics.checkNotNull(completableFutureSupplyAsync2);
            return new ScriptResult(iExitValue, strInvokeSuspend$read, invokeSuspend$read(coroutineScope, completableFutureSupplyAsync2), !zWaitFor);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invokeSuspend$lambda$1(Process process) {
            InputStream inputStream = process.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            return PluginScriptRunnerKt.readCapped(inputStream, 1000000);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invokeSuspend$lambda$2(Process process) {
            InputStream errorStream = process.getErrorStream();
            Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
            return PluginScriptRunnerKt.readCapped(errorStream, 1000000);
        }

        private static final String invokeSuspend$read(CoroutineScope coroutineScope, CompletableFuture<String> completableFuture) {
            Object objM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(completableFuture.get(2L, TimeUnit.SECONDS));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = "";
            }
            return (String) objM9749constructorimpl;
        }
    }

    @Override // com.wangzan101.mika.core.tool.ScriptRunner
    public Object run(File file, File file2, Map<String, String> map, long j, Continuation<? super ScriptResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(file, file2, j, map, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.plugin.PluginScriptRunner$runStdin$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PluginScriptRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ScriptResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.plugin.PluginScriptRunner$runStdin$2", f = "PluginScriptRunner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15642 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScriptResult>, Object> {
        final /* synthetic */ Map<String, String> $env;
        final /* synthetic */ File $script;
        final /* synthetic */ String $stdin;
        final /* synthetic */ long $timeoutMs;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15642(File file, long j, Map<String, String> map, String str, Continuation<? super C15642> continuation) {
            super(2, continuation);
            this.$script = file;
            this.$timeoutMs = j;
            this.$env = map;
            this.$stdin = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15642 c15642 = PluginScriptRunner.this.new C15642(this.$script, this.$timeoutMs, this.$env, this.$stdin, continuation);
            c15642.L$0 = obj;
            return c15642;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScriptResult> continuation) {
            return ((C15642) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InterruptedException, IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ProcessBuilder processBuilder = new ProcessBuilder(PluginScriptRunner.this.shell, this.$script.getAbsolutePath());
            Map<String, String> mapEnvironment = processBuilder.environment();
            PluginScriptRunner pluginScriptRunner = PluginScriptRunner.this;
            Map<String, String> map = this.$env;
            mapEnvironment.putAll((Map) pluginScriptRunner.envProvider.invoke());
            mapEnvironment.putAll(map);
            final Process processStart = processBuilder.start();
            CompletableFuture completableFutureSupplyAsync = CompletableFuture.supplyAsync(new Supplier() { // from class: com.wangzan101.mika.plugin.PluginScriptRunner$runStdin$2$$ExternalSyntheticLambda0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return PluginScriptRunner.C15642.invokeSuspend$lambda$1(processStart);
                }
            });
            CompletableFuture completableFutureSupplyAsync2 = CompletableFuture.supplyAsync(new Supplier() { // from class: com.wangzan101.mika.plugin.PluginScriptRunner$runStdin$2$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    return PluginScriptRunner.C15642.invokeSuspend$lambda$2(processStart);
                }
            });
            final String str = this.$stdin;
            CompletableFuture.runAsync(new Runnable() { // from class: com.wangzan101.mika.plugin.PluginScriptRunner$runStdin$2$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    PluginScriptRunner.C15642.invokeSuspend$lambda$5(coroutineScope, processStart, str);
                }
            });
            boolean zWaitFor = processStart.waitFor(this.$timeoutMs, TimeUnit.MILLISECONDS);
            if (!zWaitFor) {
                processStart.destroyForcibly();
                processStart.waitFor(2L, TimeUnit.SECONDS);
            }
            int iExitValue = zWaitFor ? processStart.exitValue() : -1;
            Intrinsics.checkNotNull(completableFutureSupplyAsync);
            String strInvokeSuspend$read = invokeSuspend$read(coroutineScope, completableFutureSupplyAsync);
            Intrinsics.checkNotNull(completableFutureSupplyAsync2);
            return new ScriptResult(iExitValue, strInvokeSuspend$read, invokeSuspend$read(coroutineScope, completableFutureSupplyAsync2), !zWaitFor);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invokeSuspend$lambda$1(Process process) {
            InputStream inputStream = process.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            return PluginScriptRunnerKt.readCapped(inputStream, 1000000);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invokeSuspend$lambda$2(Process process) {
            InputStream errorStream = process.getErrorStream();
            Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
            return PluginScriptRunnerKt.readCapped(errorStream, 1000000);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$5(CoroutineScope coroutineScope, Process process, String str) {
            try {
                Result.Companion companion = Result.INSTANCE;
                OutputStream outputStream = process.getOutputStream();
                try {
                    byte[] bytes = str.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    outputStream.write(bytes);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(outputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
        }

        private static final String invokeSuspend$read(CoroutineScope coroutineScope, CompletableFuture<String> completableFuture) {
            Object objM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(completableFuture.get(2L, TimeUnit.SECONDS));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = "";
            }
            return (String) objM9749constructorimpl;
        }
    }

    @Override // com.wangzan101.mika.core.tool.ScriptRunner
    public Object runStdin(File file, String str, Map<String, String> map, long j, Continuation<? super ScriptResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C15642(file, j, map, str, null), continuation);
    }
}
