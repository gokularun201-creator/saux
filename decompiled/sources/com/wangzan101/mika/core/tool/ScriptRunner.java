package com.wangzan101.mika.core.tool;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PluginTool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J:\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ:\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\t2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/tool/ScriptRunner;", "", "run", "Lcom/wangzan101/mika/core/tool/ScriptResult;", "script", "Ljava/io/File;", "argsFile", "env", "", "", "timeoutMs", "", "(Ljava/io/File;Ljava/io/File;Ljava/util/Map;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runStdin", "stdin", "(Ljava/io/File;Ljava/lang/String;Ljava/util/Map;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ScriptRunner {
    Object run(File file, File file2, Map<String, String> map, long j, Continuation<? super ScriptResult> continuation);

    Object runStdin(File file, String str, Map<String, String> map, long j, Continuation<? super ScriptResult> continuation);

    /* JADX INFO: compiled from: PluginTool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object runStdin(ScriptRunner scriptRunner, File file, String str, Map<String, String> map, long j, Continuation<? super ScriptResult> continuation) {
            return new ScriptResult(1, "", "stdin execution not supported", false);
        }
    }
}
