package com.wangzan101.mika.plugin;

import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.core.tool.ScriptRunner;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginPromptHook.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\n0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/plugin/PluginPromptHook;", "", "registry", "Lcom/wangzan101/mika/plugin/PluginRegistry;", "runner", "Lcom/wangzan101/mika/core/tool/ScriptRunner;", "modelName", "Lkotlin/Function0;", "", "env", "", "timeoutMs", "", "<init>", "(Lcom/wangzan101/mika/plugin/PluginRegistry;Lcom/wangzan101/mika/core/tool/ScriptRunner;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;J)V", "cache", "", "transform", PageDialog.PROMPT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginPromptHook {
    public static final int $stable = 8;
    private final Map<String, String> cache;
    private final Function0<Map<String, String>> env;
    private final Function0<String> modelName;
    private final PluginRegistry registry;
    private final ScriptRunner runner;
    private final long timeoutMs;

    /* JADX INFO: renamed from: com.wangzan101.mika.plugin.PluginPromptHook$transform$1, reason: invalid class name */
    /* JADX INFO: compiled from: PluginPromptHook.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.plugin.PluginPromptHook", f = "PluginPromptHook.kt", i = {0, 0}, l = {27}, m = "transform", n = {"key", "out"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PluginPromptHook.this.transform(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PluginPromptHook(PluginRegistry registry, ScriptRunner runner, Function0<String> modelName, Function0<? extends Map<String, String>> env, long j) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(runner, "runner");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(env, "env");
        this.registry = registry;
        this.runner = runner;
        this.modelName = modelName;
        this.env = env;
        this.timeoutMs = j;
        this.cache = new LinkedHashMap();
    }

    public /* synthetic */ PluginPromptHook(PluginRegistry pluginRegistry, ScriptRunner scriptRunner, Function0 function0, Function0 function1, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(pluginRegistry, scriptRunner, function0, (i & 8) != 0 ? new Function0() { // from class: com.wangzan101.mika.plugin.PluginPromptHook$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapsKt.emptyMap();
            }
        } : function1, (i & 16) != 0 ? 3000L : j);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00db A[EDGE_INSN: B:32:0x00db->B:33:0x00df BREAK  A[LOOP:0: B:18:0x0078->B:46:0x0078]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0078 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00db -> B:33:0x00df). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object transform(java.lang.String r13, kotlin.coroutines.Continuation<? super java.lang.String> r14) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.plugin.PluginPromptHook.transform(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
