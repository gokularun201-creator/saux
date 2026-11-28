package com.wangzan101.mika.cap.web.cdp;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.mlkit.common.MlKitException;
import com.wangzan101.mika.core.cap.web.PageScriptProtocol;
import com.wangzan101.mika.core.cap.web.ScriptBridge;
import com.wangzan101.mika.core.cap.web.ScriptCall;
import com.wangzan101.mika.core.cap.web.ScriptRun;
import com.wangzan101.mika.core.cap.web.cdp.CdpCommandsKt;
import com.wangzan101.mika.core.cap.web.cdp.CdpEvent;
import com.wangzan101.mika.core.cap.web.cdp.CdpException;
import com.wangzan101.mika.core.cap.web.cdp.CdpSession;
import com.wangzan101.mika.core.cap.web.cdp.CdpTimeoutException;
import com.wangzan101.mika.task.TaskService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: PageScriptRunner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 )2\u00020\u0001:\u0002()B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012 \b\u0002\u0010\u0006\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u0004\u0018\u00010\u0005*\u00020\u00162\u0006\u0010$\u001a\u00020\u0005H\u0002J\u001b\u0010%\u001a\u0004\u0018\u00010\u0018*\u00020\u00162\u0006\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010&J\f\u0010'\u001a\u00020\u0005*\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0006\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/cap/web/cdp/PageScriptRunner;", "", "session", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "sessionId", "", "preflight", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/core/cap/web/ScriptRun$Failed;", "<init>", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "run", "Lcom/wangzan101/mika/core/cap/web/ScriptRun;", "code", "timeoutMs", "", "bridge", "Lcom/wangzan101/mika/core/cap/web/ScriptBridge;", "(Ljava/lang/String;JLcom/wangzan101/mika/core/cap/web/ScriptBridge;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readPage", "Lkotlinx/serialization/json/JsonObject;", "ctx", "", "spec", "(ILkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setUp", "Lcom/wangzan101/mika/cap/web/cdp/PageScriptRunner$Worlds;", "world", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "install", "", TaskService.EXTRA_SOURCE, "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "str", "k", "int", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "requestUrl", "Worlds", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageScriptRunner {

    @Deprecated
    public static final String BLOCKED_NAVIGATION = "blocked_navigation";

    @Deprecated
    public static final String BLOCKED_NETWORK = "blocked_network";

    @Deprecated
    public static final int READ_RESULT_MAX_CHARS = 200000;

    @Deprecated
    public static final long STEP_TIMEOUT_MS = 3000;

    @Deprecated
    public static final long TICK_MS = 100;
    private final Function1<Continuation<? super ScriptRun.Failed>, Object> preflight;
    private final CdpSession session;
    private final String sessionId;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Regex CONTEXT_GONE = new Regex("context|destroyed|Inspected target navigated", RegexOption.IGNORE_CASE);

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.PageScriptRunner$install$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScriptRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.PageScriptRunner", f = "PageScriptRunner.kt", i = {}, l = {240}, m = "install", n = {}, s = {})
    static final class C11481 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11481(Continuation<? super C11481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScriptRunner.this.install(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.PageScriptRunner$readPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScriptRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.PageScriptRunner", f = "PageScriptRunner.kt", i = {}, l = {200}, m = "readPage", n = {}, s = {})
    static final class C11491 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11491(Continuation<? super C11491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScriptRunner.this.readPage(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.PageScriptRunner$setUp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScriptRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.PageScriptRunner", f = "PageScriptRunner.kt", i = {0, 1, 2, 3, 3, 4, 4, 4, 5, 5, 6, 6, 6}, l = {217, 218, 219, 222, 228, 229, 234}, m = "setUp", n = {"world", "world", "world", "world", "frameId", "world", "frameId", "ctx", "frameId", "ctx", "frameId", "ctx", "readerCtx"}, s = {"L$0", "L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "I$0", "L$0", "I$0", "L$0", "I$0", "I$1"})
    static final class C11501 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11501(Continuation<? super C11501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScriptRunner.this.setUp(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PageScriptRunner(CdpSession session, String str, Function1<? super Continuation<? super ScriptRun.Failed>, ? extends Object> preflight) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(preflight, "preflight");
        this.session = session;
        this.sessionId = str;
        this.preflight = preflight;
    }

    public static final /* synthetic */ Object access$setUp(PageScriptRunner pageScriptRunner, String str, Continuation continuation) {
        return pageScriptRunner.setUp(str, continuation);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.PageScriptRunner$1, reason: invalid class name */
    /* JADX INFO: compiled from: PageScriptRunner.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0001\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.PageScriptRunner$1", f = "PageScriptRunner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return null;
        }
    }

    public /* synthetic */ PageScriptRunner(CdpSession cdpSession, String str, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cdpSession, (i & 2) != 0 ? null : str, (i & 4) != 0 ? new AnonymousClass1(null) : anonymousClass1);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2, reason: invalid class name */
    /* JADX INFO: compiled from: PageScriptRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/web/ScriptRun;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2", f = "PageScriptRunner.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 6}, l = {90, 178, 178, 174, 266, 178, 178}, m = "invokeSuspend", n = {"$this$coroutineScope", "outcome", "calls", "busy", "context", "gone", "mainFrame", "reader", "$this$coroutineScope", "$this$coroutineScope", "$this$coroutineScope", "busy", "context", "gone", "$this$coroutineScope", "context", "gone", "result", "$this$withLock_u24default$iv", "$this$coroutineScope", "$this$coroutineScope"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScriptRun>, Object> {
        final /* synthetic */ ScriptBridge $bridge;
        final /* synthetic */ String $code;
        final /* synthetic */ long $timeoutMs;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ScriptBridge scriptBridge, String str, long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$bridge = scriptBridge;
            this.$code = str;
            this.$timeoutMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = PageScriptRunner.this.new AnonymousClass2(this.$bridge, this.$code, this.$timeoutMs, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScriptRun> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /*  JADX ERROR: Type inference failed
            jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9301. Try increasing type updates limit count.
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r33) {
            /*
                Method dump skipped, instruction units count: 930
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.cdp.PageScriptRunner.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: PageScriptRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2$1", f = "PageScriptRunner.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Mutex $busy;
            final /* synthetic */ AtomicInteger $context;
            final /* synthetic */ AtomicBoolean $gone;
            final /* synthetic */ AtomicReference<String> $mainFrame;
            final /* synthetic */ CompletableDeferred<ScriptRun> $outcome;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PageScriptRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PageScriptRunner pageScriptRunner, AtomicInteger atomicInteger, AtomicBoolean atomicBoolean, AtomicReference<String> atomicReference, CompletableDeferred<ScriptRun> completableDeferred, Mutex mutex, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = pageScriptRunner;
                this.$context = atomicInteger;
                this.$gone = atomicBoolean;
                this.$mainFrame = atomicReference;
                this.$outcome = completableDeferred;
                this.$busy = mutex;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$context, this.$gone, this.$mainFrame, this.$outcome, this.$busy, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    SharedFlow<CdpEvent> events = this.this$0.session.getEvents();
                    final PageScriptRunner pageScriptRunner = this.this$0;
                    final AtomicInteger atomicInteger = this.$context;
                    final AtomicBoolean atomicBoolean = this.$gone;
                    final AtomicReference<String> atomicReference = this.$mainFrame;
                    final CompletableDeferred<ScriptRun> completableDeferred = this.$outcome;
                    final Mutex mutex = this.$busy;
                    this.label = 1;
                    if (events.collect(new FlowCollector() { // from class: com.wangzan101.mika.cap.web.cdp.PageScriptRunner.run.2.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((CdpEvent) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                        public final Object emit(CdpEvent cdpEvent, Continuation<? super Unit> continuation) {
                            if (!Intrinsics.areEqual(cdpEvent.getSessionId(), pageScriptRunner.sessionId)) {
                                return Unit.INSTANCE;
                            }
                            JsonObject params = cdpEvent.getParams();
                            String method = cdpEvent.getMethod();
                            switch (method.hashCode()) {
                                case -1350344282:
                                    if (method.equals("Runtime.executionContextsCleared")) {
                                        atomicBoolean.set(true);
                                    }
                                    break;
                                case -494332091:
                                    if (method.equals("Page.frameNavigated") && CdpCommandsKt.mainFrameNavigated(params, atomicReference.get())) {
                                        atomicBoolean.set(true);
                                    }
                                    break;
                                case 47120636:
                                    if (method.equals("Network.requestWillBeSent") && atomicInteger.get() >= 0 && PageScriptProtocol.INSTANCE.requestFromScript(params)) {
                                        completableDeferred.complete(new ScriptRun.Failed("blocked_network", "the script sent a network request (" + pageScriptRunner.requestUrl(params) + "); scripts may only read the page", null, 4, null));
                                    }
                                    break;
                                case 355197908:
                                    if (method.equals("Page.frameRequestedNavigation")) {
                                        String str = atomicReference.get();
                                        if (str == null) {
                                            return Unit.INSTANCE;
                                        }
                                        if (atomicInteger.get() >= 0 && !completableDeferred.isCompleted() && PageScriptProtocol.INSTANCE.navigationOutsideAction(params, str, mutex.isLocked())) {
                                            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C01751(pageScriptRunner, null), 3, null);
                                            CompletableDeferred<ScriptRun> completableDeferred2 = completableDeferred;
                                            String str2 = pageScriptRunner.str(params, ImagesContract.URL);
                                            if (str2 == null) {
                                                str2 = "";
                                            }
                                            completableDeferred2.complete(new ScriptRun.Failed("blocked_navigation", "the page tried to navigate to " + str2 + " while no mika action was running; it was stopped. Use mika.navigate or mika.tap to move between pages", null, 4, null));
                                        }
                                    }
                                    break;
                                case 1628648876:
                                    if (method.equals("Runtime.executionContextDestroyed")) {
                                        Integer numM7114int = pageScriptRunner.m7114int(params, "executionContextId");
                                        int i2 = atomicInteger.get();
                                        if (numM7114int != null && numM7114int.intValue() == i2) {
                                            atomicBoolean.set(true);
                                        }
                                    }
                                    break;
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2$1$1$1, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: PageScriptRunner.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2$1$1$1", f = "PageScriptRunner.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
                        static final class C01751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            private /* synthetic */ Object L$0;
                            int label;
                            final /* synthetic */ PageScriptRunner this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            C01751(PageScriptRunner pageScriptRunner, Continuation<? super C01751> continuation) {
                                super(2, continuation);
                                this.this$0 = pageScriptRunner;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                C01751 c01751 = new C01751(this.this$0, continuation);
                                c01751.L$0 = obj;
                                return c01751;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((C01751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.label;
                                try {
                                    if (i == 0) {
                                        ResultKt.throwOnFailure(obj);
                                        PageScriptRunner pageScriptRunner = this.this$0;
                                        Result.Companion companion = Result.INSTANCE;
                                        CdpSession cdpSession = pageScriptRunner.session;
                                        JsonObject jsonObject = new JsonObject(MapsKt.emptyMap());
                                        String str = pageScriptRunner.sessionId;
                                        this.label = 1;
                                        obj = cdpSession.send("Page.stopLoading", jsonObject, str, 3000L, this);
                                        if (obj == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    } else {
                                        if (i != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.throwOnFailure(obj);
                                    }
                                    Result.m9749constructorimpl((JsonObject) obj);
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PageScriptRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2$2", f = "PageScriptRunner.kt", i = {}, l = {MlKitException.NOT_ENOUGH_SPACE}, m = "invokeSuspend", n = {}, s = {})
        static final class C01762 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ScriptBridge $bridge;
            final /* synthetic */ Channel<ScriptCall> $calls;
            final /* synthetic */ int $contextId;
            final /* synthetic */ CompletableDeferred<ScriptRun> $outcome;
            int label;
            final /* synthetic */ PageScriptRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01762(CompletableDeferred<ScriptRun> completableDeferred, PageScriptRunner pageScriptRunner, ScriptBridge scriptBridge, Channel<ScriptCall> channel, int i, Continuation<? super C01762> continuation) {
                super(2, continuation);
                this.$outcome = completableDeferred;
                this.this$0 = pageScriptRunner;
                this.$bridge = scriptBridge;
                this.$calls = channel;
                this.$contextId = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01762(this.$outcome, this.this$0, this.$bridge, this.$calls, this.$contextId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01762) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0025 A[Catch: CancellationException -> 0x000f, Exception -> 0x00e3, TRY_ENTER, TryCatch #2 {CancellationException -> 0x000f, Exception -> 0x00e3, blocks: (B:5:0x000b, B:17:0x0075, B:14:0x0025), top: B:50:0x000b }] */
            /* JADX WARN: Code duplicated, block: B:16:0x0074 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:20:0x0082  */
            /* JADX WARN: Code duplicated, block: B:21:0x0085  */
            /* JADX WARN: Code duplicated, block: B:23:0x0088  */
            /* JADX WARN: Code duplicated, block: B:24:0x0091  */
            /* JADX WARN: Code duplicated, block: B:27:0x0096  */
            /* JADX WARN: Code duplicated, block: B:28:0x0099  */
            /* JADX WARN: Code duplicated, block: B:30:0x009c  */
            /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
            /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
            /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
            /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
            /* JADX WARN: Code duplicated, block: B:44:0x00d0  */
            /* JADX WARN: Code duplicated, block: B:45:0x00d7  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0072 -> B:17:0x0075). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    Method dump skipped, instruction units count: 230
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.cdp.PageScriptRunner.AnonymousClass2.C01762.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: PageScriptRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2$3", f = "PageScriptRunner.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $code;
            final /* synthetic */ int $contextId;
            final /* synthetic */ AtomicBoolean $gone;
            final /* synthetic */ CompletableDeferred<ScriptRun> $outcome;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ PageScriptRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(CompletableDeferred<ScriptRun> completableDeferred, PageScriptRunner pageScriptRunner, AtomicBoolean atomicBoolean, String str, int i, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$outcome = completableDeferred;
                this.this$0 = pageScriptRunner;
                this.$gone = atomicBoolean;
                this.$code = str;
                this.$contextId = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$outcome, this.this$0, this.$gone, this.$code, this.$contextId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:19:0x0091 A[Catch: CdpException -> 0x0017, TryCatch #1 {CdpException -> 0x0017, blocks: (B:6:0x0013, B:17:0x0084, B:19:0x0091, B:21:0x0095, B:23:0x009d, B:25:0x00a5, B:26:0x00c3, B:28:0x00cd, B:31:0x00d3, B:33:0x00dd, B:35:0x00e1, B:38:0x00e7, B:43:0x00f1, B:44:0x00f5), top: B:60:0x0013 }] */
            /* JADX WARN: Code duplicated, block: B:20:0x0094  */
            /* JADX WARN: Code duplicated, block: B:23:0x009d A[Catch: CdpException -> 0x0017, TryCatch #1 {CdpException -> 0x0017, blocks: (B:6:0x0013, B:17:0x0084, B:19:0x0091, B:21:0x0095, B:23:0x009d, B:25:0x00a5, B:26:0x00c3, B:28:0x00cd, B:31:0x00d3, B:33:0x00dd, B:35:0x00e1, B:38:0x00e7, B:43:0x00f1, B:44:0x00f5), top: B:60:0x0013 }] */
            /* JADX WARN: Code duplicated, block: B:24:0x00a3 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:25:0x00a5 A[Catch: CdpException -> 0x0017, TryCatch #1 {CdpException -> 0x0017, blocks: (B:6:0x0013, B:17:0x0084, B:19:0x0091, B:21:0x0095, B:23:0x009d, B:25:0x00a5, B:26:0x00c3, B:28:0x00cd, B:31:0x00d3, B:33:0x00dd, B:35:0x00e1, B:38:0x00e7, B:43:0x00f1, B:44:0x00f5), top: B:60:0x0013 }] */
            /* JADX WARN: Code duplicated, block: B:26:0x00c3 A[Catch: CdpException -> 0x0017, TryCatch #1 {CdpException -> 0x0017, blocks: (B:6:0x0013, B:17:0x0084, B:19:0x0091, B:21:0x0095, B:23:0x009d, B:25:0x00a5, B:26:0x00c3, B:28:0x00cd, B:31:0x00d3, B:33:0x00dd, B:35:0x00e1, B:38:0x00e7, B:43:0x00f1, B:44:0x00f5), top: B:60:0x0013 }] */
            /* JADX WARN: Code duplicated, block: B:28:0x00cd A[Catch: CdpException -> 0x0017, TryCatch #1 {CdpException -> 0x0017, blocks: (B:6:0x0013, B:17:0x0084, B:19:0x0091, B:21:0x0095, B:23:0x009d, B:25:0x00a5, B:26:0x00c3, B:28:0x00cd, B:31:0x00d3, B:33:0x00dd, B:35:0x00e1, B:38:0x00e7, B:43:0x00f1, B:44:0x00f5), top: B:60:0x0013 }] */
            /* JADX WARN: Code duplicated, block: B:29:0x00d0  */
            /* JADX WARN: Code duplicated, block: B:35:0x00e1 A[Catch: CdpException -> 0x0017, TryCatch #1 {CdpException -> 0x0017, blocks: (B:6:0x0013, B:17:0x0084, B:19:0x0091, B:21:0x0095, B:23:0x009d, B:25:0x00a5, B:26:0x00c3, B:28:0x00cd, B:31:0x00d3, B:33:0x00dd, B:35:0x00e1, B:38:0x00e7, B:43:0x00f1, B:44:0x00f5), top: B:60:0x0013 }] */
            /* JADX WARN: Code duplicated, block: B:36:0x00e4  */
            /* JADX WARN: Code duplicated, block: B:38:0x00e7 A[Catch: CdpException -> 0x0017, TryCatch #1 {CdpException -> 0x0017, blocks: (B:6:0x0013, B:17:0x0084, B:19:0x0091, B:21:0x0095, B:23:0x009d, B:25:0x00a5, B:26:0x00c3, B:28:0x00cd, B:31:0x00d3, B:33:0x00dd, B:35:0x00e1, B:38:0x00e7, B:43:0x00f1, B:44:0x00f5), top: B:60:0x0013 }] */
            /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
            /* JADX WARN: Code duplicated, block: B:41:0x00ee  */
            /* JADX WARN: Code duplicated, block: B:43:0x00f1 A[Catch: CdpException -> 0x0017, TryCatch #1 {CdpException -> 0x0017, blocks: (B:6:0x0013, B:17:0x0084, B:19:0x0091, B:21:0x0095, B:23:0x009d, B:25:0x00a5, B:26:0x00c3, B:28:0x00cd, B:31:0x00d3, B:33:0x00dd, B:35:0x00e1, B:38:0x00e7, B:43:0x00f1, B:44:0x00f5), top: B:60:0x0013 }] */
            /* JADX WARN: Code duplicated, block: B:54:0x012d  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CompletableDeferred<ScriptRun> completableDeferred;
                CdpException e;
                CompletableDeferred<ScriptRun> completableDeferred2;
                ScriptRun failed;
                ScriptRun.Done done;
                JsonObject jsonObject;
                Object obj2;
                String content;
                JsonObject jsonObject2;
                Object obj3;
                JsonObject jsonObject3;
                JsonElement jsonElement;
                JsonPrimitive jsonPrimitive;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CompletableDeferred<ScriptRun> completableDeferred3 = this.$outcome;
                    try {
                        CdpSession cdpSession = this.this$0.session;
                        String str = this.$code;
                        int i2 = this.$contextId;
                        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder, "expression", PageScriptProtocol.INSTANCE.run(str));
                        JsonElementBuildersKt.put(jsonObjectBuilder, "contextId", Boxing.boxInt(i2));
                        JsonElementBuildersKt.put(jsonObjectBuilder, "awaitPromise", Boxing.boxBoolean(true));
                        JsonElementBuildersKt.put(jsonObjectBuilder, "returnByValue", Boxing.boxBoolean(true));
                        Unit unit = Unit.INSTANCE;
                        this.L$0 = completableDeferred3;
                        this.L$1 = completableDeferred3;
                        this.label = 1;
                        Object objSend = cdpSession.send("Runtime.evaluate", jsonObjectBuilder.build(), this.this$0.sessionId, Long.MAX_VALUE, this);
                        if (objSend == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        completableDeferred2 = completableDeferred3;
                        obj = objSend;
                        jsonObject = (JsonObject) obj;
                        obj2 = jsonObject.get((Object) "exceptionDetails");
                        content = null;
                        if (obj2 instanceof JsonObject) {
                            jsonObject2 = (JsonObject) obj2;
                        } else {
                            jsonObject2 = null;
                        }
                        if (this.$gone.get()) {
                            done = ScriptRun.Navigated.INSTANCE;
                        } else if (jsonObject2 != null) {
                            Pair<String, Integer> pairError = PageScriptProtocol.INSTANCE.error(jsonObject2);
                            done = new ScriptRun.Failed("script_error", pairError.component1(), pairError.component2());
                        } else {
                            obj3 = jsonObject.get((Object) "result");
                            if (obj3 instanceof JsonObject) {
                                jsonObject3 = (JsonObject) obj3;
                            } else {
                                jsonObject3 = null;
                            }
                            if (jsonObject3 != null) {
                                if (jsonElement instanceof JsonPrimitive) {
                                    jsonPrimitive = (JsonPrimitive) jsonElement;
                                } else {
                                    jsonPrimitive = null;
                                }
                                if (jsonPrimitive != null) {
                                    if (jsonPrimitive.getIsString()) {
                                        jsonPrimitive = null;
                                    }
                                    if (jsonPrimitive != null) {
                                        content = jsonPrimitive.getContent();
                                    }
                                }
                            }
                            done = new ScriptRun.Done(content);
                        }
                    } catch (CdpException e2) {
                        completableDeferred = completableDeferred3;
                        e = e2;
                        if (!this.$gone.get() || PageScriptRunner.Companion.getCONTEXT_GONE().containsMatchIn(e.getErrorMessage())) {
                            failed = ScriptRun.Navigated.INSTANCE;
                        } else {
                            failed = new ScriptRun.Failed("script_error", e.getErrorMessage(), null, 4, null);
                        }
                        done = failed;
                        completableDeferred2 = completableDeferred;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    completableDeferred2 = (CompletableDeferred) this.L$1;
                    completableDeferred = (CompletableDeferred) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        jsonObject = (JsonObject) obj;
                        obj2 = jsonObject.get((Object) "exceptionDetails");
                        content = null;
                        if (obj2 instanceof JsonObject) {
                            jsonObject2 = (JsonObject) obj2;
                        } else {
                            jsonObject2 = null;
                        }
                        if (this.$gone.get()) {
                            done = ScriptRun.Navigated.INSTANCE;
                        } else if (jsonObject2 != null) {
                            Pair<String, Integer> pairError2 = PageScriptProtocol.INSTANCE.error(jsonObject2);
                            done = new ScriptRun.Failed("script_error", pairError2.component1(), pairError2.component2());
                        } else {
                            obj3 = jsonObject.get((Object) "result");
                            if (obj3 instanceof JsonObject) {
                                jsonObject3 = (JsonObject) obj3;
                            } else {
                                jsonObject3 = null;
                            }
                            if (jsonObject3 != null && (jsonElement = (JsonElement) jsonObject3.get((Object) "value")) != null) {
                                if (jsonElement instanceof JsonPrimitive) {
                                    jsonPrimitive = (JsonPrimitive) jsonElement;
                                } else {
                                    jsonPrimitive = null;
                                }
                                if (jsonPrimitive != null) {
                                    if (jsonPrimitive.getIsString()) {
                                        jsonPrimitive = null;
                                    }
                                    if (jsonPrimitive != null) {
                                        content = jsonPrimitive.getContent();
                                    }
                                }
                            }
                            done = new ScriptRun.Done(content);
                        }
                    } catch (CdpException e3) {
                        e = e3;
                        if (this.$gone.get()) {
                            failed = ScriptRun.Navigated.INSTANCE;
                        } else {
                            failed = ScriptRun.Navigated.INSTANCE;
                        }
                        done = failed;
                        completableDeferred2 = completableDeferred;
                    }
                }
                completableDeferred2.complete(done);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: PageScriptRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2$4", f = "PageScriptRunner.kt", i = {1, 1, 2, 2, 3, 3, 4, 4, 4, 5}, l = {136, 265, 139, 141, 141, TarConstants.CHKSUM_OFFSET}, m = "invokeSuspend", n = {"c", "$this$withLock_u24default$iv", "c", "$this$withLock_u24default$iv", "c", "$this$withLock_u24default$iv", "c", "$this$withLock_u24default$iv", "r", "$this$withLock_u24default$iv"}, s = {"L$1", "L$2", "L$1", "L$2", "L$1", "L$2", "L$1", "L$2", "L$6", "L$1"})
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ScriptBridge $bridge;
            final /* synthetic */ Mutex $busy;
            final /* synthetic */ Channel<ScriptCall> $calls;
            final /* synthetic */ int $contextId;
            final /* synthetic */ AtomicBoolean $gone;
            final /* synthetic */ CompletableDeferred<ScriptRun> $outcome;
            final /* synthetic */ AtomicInteger $reader;
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            int label;
            final /* synthetic */ PageScriptRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(Channel<ScriptCall> channel, Mutex mutex, CompletableDeferred<ScriptRun> completableDeferred, PageScriptRunner pageScriptRunner, ScriptBridge scriptBridge, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, int i, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.$calls = channel;
                this.$busy = mutex;
                this.$outcome = completableDeferred;
                this.this$0 = pageScriptRunner;
                this.$bridge = scriptBridge;
                this.$gone = atomicBoolean;
                this.$reader = atomicInteger;
                this.$contextId = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.$calls, this.$busy, this.$outcome, this.this$0, this.$bridge, this.$gone, this.$reader, this.$contextId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:107:0x0192 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:116:0x020c A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:32:0x0116 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:35:0x011f  */
            /* JADX WARN: Code duplicated, block: B:37:0x0151 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:38:0x0152  */
            /* JADX WARN: Code duplicated, block: B:41:0x0162 A[PHI: r1 r12
  0x0162: PHI (r1v30 kotlinx.coroutines.sync.Mutex) = (r1v3 kotlinx.coroutines.sync.Mutex), (r1v28 kotlinx.coroutines.sync.Mutex), (r1v31 kotlinx.coroutines.sync.Mutex) binds: [B:93:0x02a2, B:48:0x018e, B:40:0x0160] A[DONT_GENERATE, DONT_INLINE]
  0x0162: PHI (r12v12 kotlinx.coroutines.channels.ChannelIterator<com.wangzan101.mika.core.cap.web.ScriptCall>) = 
  (r12v1 kotlinx.coroutines.channels.ChannelIterator<com.wangzan101.mika.core.cap.web.ScriptCall>)
  (r12v11 kotlinx.coroutines.channels.ChannelIterator<com.wangzan101.mika.core.cap.web.ScriptCall>)
  (r12v13 kotlinx.coroutines.channels.ChannelIterator<com.wangzan101.mika.core.cap.web.ScriptCall>)
 binds: [B:93:0x02a2, B:48:0x018e, B:40:0x0160] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:42:0x0165 A[Catch: all -> 0x0026, TryCatch #4 {all -> 0x0026, blocks: (B:7:0x0021, B:39:0x015c, B:42:0x0165, B:46:0x018a, B:48:0x018e, B:50:0x0192, B:89:0x0287, B:92:0x0295, B:77:0x0260, B:79:0x0275), top: B:104:0x000a }] */
            /* JADX WARN: Code duplicated, block: B:44:0x0184 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:45:0x0185  */
            /* JADX WARN: Code duplicated, block: B:48:0x018e A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #4 {all -> 0x0026, blocks: (B:7:0x0021, B:39:0x015c, B:42:0x0165, B:46:0x018a, B:48:0x018e, B:50:0x0192, B:89:0x0287, B:92:0x0295, B:77:0x0260, B:79:0x0275), top: B:104:0x000a }] */
            /* JADX WARN: Code duplicated, block: B:52:0x01b5 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:53:0x01b6  */
            /* JADX WARN: Code duplicated, block: B:56:0x01c9 A[Catch: all -> 0x007c, ScriptAbort -> 0x0280, TryCatch #1 {ScriptAbort -> 0x0280, blocks: (B:54:0x01bd, B:56:0x01c9, B:59:0x01cf, B:62:0x01ed), top: B:105:0x01bd }] */
            /* JADX WARN: Code duplicated, block: B:57:0x01cc  */
            /* JADX WARN: Code duplicated, block: B:59:0x01cf A[Catch: all -> 0x007c, ScriptAbort -> 0x0280, TryCatch #1 {ScriptAbort -> 0x0280, blocks: (B:54:0x01bd, B:56:0x01c9, B:59:0x01cf, B:62:0x01ed), top: B:105:0x01bd }] */
            /* JADX WARN: Code duplicated, block: B:61:0x01ec A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:65:0x01f2  */
            /* JADX WARN: Code duplicated, block: B:66:0x01f8 A[PHI: r0 r2 r3 r4 r5 r6 r7 r12
  0x01f8: PHI (r0v10 int) = (r0v23 int), (r0v25 int) binds: [B:63:0x01ef, B:58:0x01cd] A[DONT_GENERATE, DONT_INLINE]
  0x01f8: PHI (r2v1 java.util.concurrent.atomic.AtomicBoolean) = (r2v11 java.util.concurrent.atomic.AtomicBoolean), (r2v12 java.util.concurrent.atomic.AtomicBoolean) binds: [B:63:0x01ef, B:58:0x01cd] A[DONT_GENERATE, DONT_INLINE]
  0x01f8: PHI (r3v0 kotlinx.serialization.json.JsonObject) = (r3v7 kotlinx.serialization.json.JsonObject), (r3v10 kotlinx.serialization.json.JsonObject) binds: [B:63:0x01ef, B:58:0x01cd] A[DONT_GENERATE, DONT_INLINE]
  0x01f8: PHI (r4v2 com.wangzan101.mika.cap.web.cdp.PageScriptRunner) = (r4v5 com.wangzan101.mika.cap.web.cdp.PageScriptRunner), (r4v6 com.wangzan101.mika.cap.web.cdp.PageScriptRunner) binds: [B:63:0x01ef, B:58:0x01cd] A[DONT_GENERATE, DONT_INLINE]
  0x01f8: PHI (r5v2 kotlinx.coroutines.sync.Mutex) = (r5v5 kotlinx.coroutines.sync.Mutex), (r5v6 kotlinx.coroutines.sync.Mutex) binds: [B:63:0x01ef, B:58:0x01cd] A[DONT_GENERATE, DONT_INLINE]
  0x01f8: PHI (r6v0 kotlinx.coroutines.CompletableDeferred<com.wangzan101.mika.core.cap.web.ScriptRun>) = 
  (r6v3 kotlinx.coroutines.CompletableDeferred<com.wangzan101.mika.core.cap.web.ScriptRun>)
  (r6v4 kotlinx.coroutines.CompletableDeferred<com.wangzan101.mika.core.cap.web.ScriptRun>)
 binds: [B:63:0x01ef, B:58:0x01cd] A[DONT_GENERATE, DONT_INLINE]
  0x01f8: PHI (r7v2 com.wangzan101.mika.core.cap.web.ScriptCall) = (r7v6 com.wangzan101.mika.core.cap.web.ScriptCall), (r7v7 com.wangzan101.mika.core.cap.web.ScriptCall) binds: [B:63:0x01ef, B:58:0x01cd] A[DONT_GENERATE, DONT_INLINE]
  0x01f8: PHI (r12v3 kotlinx.coroutines.channels.ChannelIterator<com.wangzan101.mika.core.cap.web.ScriptCall>) = 
  (r12v8 kotlinx.coroutines.channels.ChannelIterator<com.wangzan101.mika.core.cap.web.ScriptCall>)
  (r12v10 kotlinx.coroutines.channels.ChannelIterator<com.wangzan101.mika.core.cap.web.ScriptCall>)
 binds: [B:63:0x01ef, B:58:0x01cd] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:69:0x0202 A[Catch: all -> 0x027d, TRY_LEAVE, TryCatch #10 {all -> 0x027d, blocks: (B:67:0x01fc, B:69:0x0202, B:71:0x020c), top: B:112:0x01fc }] */
            /* JADX WARN: Code duplicated, block: B:73:0x0259 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:74:0x025a  */
            /* JADX WARN: Code duplicated, block: B:97:0x02ab  */
            /* JADX WARN: Not initialized variable reg: 5, insn: 0x0081: MOVE (r1 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:20:0x0081 */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0162 -> B:94:0x02a5). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0207 -> B:94:0x02a5). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x025a -> B:75:0x025c). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r21) {
                /*
                    Method dump skipped, instruction units count: 712
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.cdp.PageScriptRunner.AnonymousClass2.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2$5, reason: invalid class name */
        /* JADX INFO: compiled from: PageScriptRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2$5", f = "PageScriptRunner.kt", i = {0}, l = {168}, m = "invokeSuspend", n = {"left"}, s = {"J$0"})
        static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Mutex $busy;
            final /* synthetic */ CompletableDeferred<ScriptRun> $outcome;
            final /* synthetic */ long $timeoutMs;
            long J$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(long j, Mutex mutex, CompletableDeferred<ScriptRun> completableDeferred, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.$timeoutMs = j;
                this.$busy = mutex;
                this.$outcome = completableDeferred;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.$timeoutMs, this.$busy, this.$outcome, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0026  */
            /* JADX WARN: Code duplicated, block: B:13:0x0033 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:16:0x003c  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0031 -> B:14:0x0034). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:13:0x0033
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r9.label
                    r2 = 100
                    r4 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r4) goto L13
                    long r5 = r9.J$0
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto L34
                L13:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L1b:
                    kotlin.ResultKt.throwOnFailure(r10)
                    long r5 = r9.$timeoutMs
                L20:
                    r7 = 0
                    int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                    if (r10 <= 0) goto L3e
                    r10 = r9
                    kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
                    r9.J$0 = r5
                    r9.label = r4
                    java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r2, r10)
                    if (r10 != r0) goto L34
                    return r0
                L34:
                    kotlinx.coroutines.sync.Mutex r10 = r9.$busy
                    boolean r10 = r10.isLocked()
                    if (r10 != 0) goto L20
                    long r5 = r5 - r2
                    goto L20
                L3e:
                    kotlinx.coroutines.CompletableDeferred<com.wangzan101.mika.core.cap.web.ScriptRun> r10 = r9.$outcome
                    com.wangzan101.mika.core.cap.web.ScriptRun$Failed r6 = new com.wangzan101.mika.core.cap.web.ScriptRun$Failed
                    long r0 = r9.$timeoutMs
                    java.lang.StringBuilder r9 = new java.lang.StringBuilder
                    java.lang.String r2 = "the script did not finish within "
                    r9.<init>(r2)
                    java.lang.StringBuilder r9 = r9.append(r0)
                    java.lang.String r0 = " ms"
                    java.lang.StringBuilder r9 = r9.append(r0)
                    java.lang.String r2 = r9.toString()
                    r4 = 4
                    r5 = 0
                    java.lang.String r1 = "timeout"
                    r3 = 0
                    r0 = r6
                    r0.<init>(r1, r2, r3, r4, r5)
                    r10.complete(r6)
                    kotlin.Unit r9 = kotlin.Unit.INSTANCE
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.cdp.PageScriptRunner.AnonymousClass2.AnonymousClass5.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2$7, reason: invalid class name */
        /* JADX INFO: compiled from: PageScriptRunner.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.PageScriptRunner$run$2$7", f = "PageScriptRunner.kt", i = {0}, l = {181, 189}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
        static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AtomicInteger $context;
            final /* synthetic */ AtomicBoolean $gone;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PageScriptRunner this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass7(AtomicInteger atomicInteger, AtomicBoolean atomicBoolean, PageScriptRunner pageScriptRunner, Continuation<? super AnonymousClass7> continuation) {
                super(2, continuation);
                this.$context = atomicInteger;
                this.$gone = atomicBoolean;
                this.this$0 = pageScriptRunner;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass7 anonymousClass7 = new AnonymousClass7(this.$context, this.$gone, this.this$0, continuation);
                anonymousClass7.L$0 = obj;
                return anonymousClass7;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v9 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    try {
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                            if (this.$context.get() >= 0 && !this.$gone.get()) {
                                CdpSession cdpSession = this.this$0.session;
                                AtomicInteger atomicInteger = this.$context;
                                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                                JsonElementBuildersKt.put(jsonObjectBuilder, "expression", PageScriptProtocol.END);
                                JsonElementBuildersKt.put(jsonObjectBuilder, "contextId", Boxing.boxInt(atomicInteger.get()));
                                Unit unit = Unit.INSTANCE;
                                this.L$0 = coroutineScope;
                                this.label = 1;
                                Object objSend = cdpSession.send("Runtime.evaluate", jsonObjectBuilder.build(), this.this$0.sessionId, 3000L, this);
                                this = objSend;
                                if (objSend == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            Result.m9749constructorimpl((JsonObject) obj);
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure(obj);
                        this = this;
                    } catch (CdpTimeoutException unused) {
                        PageScriptRunner pageScriptRunner = this.this$0;
                        Result.Companion companion = Result.INSTANCE;
                        CdpSession cdpSession2 = pageScriptRunner.session;
                        JsonObject jsonObject = new JsonObject(MapsKt.emptyMap());
                        String str = pageScriptRunner.sessionId;
                        this.L$0 = null;
                        this.label = 2;
                        obj = cdpSession2.send("Runtime.terminateExecution", jsonObject, str, 3000L, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception unused2) {
                    }
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
        }
    }

    public final Object run(String str, long j, ScriptBridge scriptBridge, Continuation<? super ScriptRun> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(scriptBridge, str, j, null), continuation);
    }

    /* JADX INFO: compiled from: PageScriptRunner.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/cap/web/cdp/PageScriptRunner$Worlds;", "", "frameId", "", "script", "", "reader", "<init>", "(Ljava/lang/String;II)V", "getFrameId", "()Ljava/lang/String;", "getScript", "()I", "getReader", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Worlds {
        private final String frameId;
        private final int reader;
        private final int script;

        public Worlds(String frameId, int i, int i2) {
            Intrinsics.checkNotNullParameter(frameId, "frameId");
            this.frameId = frameId;
            this.script = i;
            this.reader = i2;
        }

        public final String getFrameId() {
            return this.frameId;
        }

        public final int getReader() {
            return this.reader;
        }

        public final int getScript() {
            return this.script;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object readPage(int i, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
        C11491 c11491;
        if (continuation instanceof C11491) {
            c11491 = (C11491) continuation;
            if ((c11491.label & Integer.MIN_VALUE) != 0) {
                c11491.label -= Integer.MIN_VALUE;
            } else {
                c11491 = new C11491(continuation);
            }
        } else {
            c11491 = new C11491(continuation);
        }
        C11491 c11492 = c11491;
        Object objSend = c11492.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c11492.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSend);
            CdpSession cdpSession = this.session;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "expression", PageScriptProtocol.INSTANCE.read(jsonObject));
            JsonElementBuildersKt.put(jsonObjectBuilder, "contextId", Boxing.boxInt(i));
            JsonElementBuildersKt.put(jsonObjectBuilder, "returnByValue", Boxing.boxBoolean(true));
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            String str = this.sessionId;
            c11492.label = 1;
            objSend = cdpSession.send("Runtime.evaluate", jsonObjectBuild, str, 3000L, c11492);
            if (objSend == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSend);
        }
        JsonObject jsonObject2 = (JsonObject) objSend;
        Object obj = jsonObject2.get((Object) "result");
        JsonObject jsonObject3 = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = jsonObject3 != null ? (JsonElement) jsonObject3.get((Object) "value") : null;
        JsonObject jsonObject4 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        if (jsonObject2.get((Object) "exceptionDetails") == null && jsonObject4 != null) {
            if (jsonObject4.toString().length() <= 200000) {
                return jsonObject4;
            }
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "ok", Boxing.boxBoolean(false));
            JsonElementBuildersKt.put(jsonObjectBuilder2, "error", "too_large");
            JsonElementBuildersKt.put(jsonObjectBuilder2, "message", "the result is too large; ask for fewer items (limit), fewer fields or a smaller maxChars");
            return jsonObjectBuilder2.build();
        }
        JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder3, "ok", Boxing.boxBoolean(false));
        JsonElementBuildersKt.put(jsonObjectBuilder3, "error", "read_failed");
        JsonElementBuildersKt.put(jsonObjectBuilder3, "message", "the page could not be read");
        return jsonObjectBuilder3.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:32:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:59:0x01d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object setUp(String str, Continuation<? super Worlds> continuation) {
        C11501 c11501;
        String str2;
        CdpSession cdpSession;
        JsonObject jsonObject;
        String str3;
        Object objSend;
        String str4;
        JsonElement jsonElement;
        JsonObject jsonObject2;
        JsonElement jsonElement2;
        JsonObject jsonObject3;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitive;
        String content;
        String str5;
        String str6;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitive2;
        Integer intOrNull;
        int iIntValue;
        int i;
        String str7;
        Object objSend2;
        String str8;
        int i2;
        JsonElement jsonElement5;
        JsonPrimitive jsonPrimitive3;
        Integer intOrNull2;
        int i3;
        String str9;
        if (continuation instanceof C11501) {
            c11501 = (C11501) continuation;
            if ((c11501.label & Integer.MIN_VALUE) != 0) {
                c11501.label -= Integer.MIN_VALUE;
            } else {
                c11501 = new C11501(continuation);
            }
        } else {
            c11501 = new C11501(continuation);
        }
        Object obj = c11501.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11501.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                CdpSession cdpSession2 = this.session;
                JsonObject jsonObject4 = new JsonObject(MapsKt.emptyMap());
                String str10 = this.sessionId;
                str2 = str;
                c11501.L$0 = str2;
                c11501.label = 1;
                if (cdpSession2.send("Page.enable", jsonObject4, str10, 3000L, c11501) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                cdpSession = this.session;
                jsonObject = new JsonObject(MapsKt.emptyMap());
                str3 = this.sessionId;
                c11501.L$0 = str2;
                c11501.label = 2;
                if (cdpSession.send("Network.enable", jsonObject, str3, 3000L, c11501) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                CdpSession cdpSession3 = this.session;
                JsonObject jsonObject5 = new JsonObject(MapsKt.emptyMap());
                String str11 = this.sessionId;
                c11501.L$0 = str2;
                c11501.label = 3;
                objSend = cdpSession3.send("Page.getFrameTree", jsonObject5, str11, 3000L, c11501);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str4 = str2;
                obj = objSend;
                jsonElement = (JsonElement) ((JsonObject) obj).get((Object) "frameTree");
                if (jsonElement != null || (jsonObject2 = JsonElementKt.getJsonObject(jsonElement)) == null || (jsonElement2 = (JsonElement) jsonObject2.get((Object) "frame")) == null || (jsonObject3 = JsonElementKt.getJsonObject(jsonElement2)) == null || (jsonElement3 = (JsonElement) jsonObject3.get((Object) "id")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) == null || (content = jsonPrimitive.getContent()) == null) {
                    throw new CdpException(0, "no main frame", "Page.getFrameTree", null, 8, null);
                }
                CdpSession cdpSession4 = this.session;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "frameId", content);
                JsonElementBuildersKt.put(jsonObjectBuilder, "worldName", str4);
                JsonElementBuildersKt.put(jsonObjectBuilder, "grantUniveralAccess", Boxing.boxBoolean(false));
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                String str12 = this.sessionId;
                c11501.L$0 = str4;
                c11501.L$1 = content;
                c11501.label = 4;
                String str13 = str4;
                Object objSend3 = cdpSession4.send("Page.createIsolatedWorld", jsonObjectBuild, str12, 3000L, c11501);
                if (objSend3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str5 = content;
                obj = objSend3;
                str6 = str13;
                jsonElement4 = (JsonElement) ((JsonObject) obj).get((Object) "executionContextId");
                if (jsonElement4 != null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive2)) == null) {
                    throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", null, 8, null);
                }
                iIntValue = intOrNull.intValue();
                String prelude = PageScriptProtocol.INSTANCE.getPRELUDE();
                c11501.L$0 = str6;
                c11501.L$1 = str5;
                c11501.I$0 = iIntValue;
                c11501.label = 5;
                if (install(iIntValue, prelude, c11501) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = iIntValue;
                str7 = str5;
                CdpSession cdpSession5 = this.session;
                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder2, "frameId", str7);
                JsonElementBuildersKt.put(jsonObjectBuilder2, "worldName", PageScriptProtocol.READER_WORLD_PREFIX + StringsKt.removePrefix(str6, (CharSequence) PageScriptProtocol.WORLD_PREFIX));
                JsonElementBuildersKt.put(jsonObjectBuilder2, "grantUniveralAccess", Boxing.boxBoolean(false));
                Unit unit2 = Unit.INSTANCE;
                JsonObject jsonObjectBuild2 = jsonObjectBuilder2.build();
                String str14 = this.sessionId;
                c11501.L$0 = str7;
                c11501.L$1 = null;
                c11501.I$0 = i;
                c11501.label = 6;
                objSend2 = cdpSession5.send("Page.createIsolatedWorld", jsonObjectBuild2, str14, 3000L, c11501);
                if (objSend2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str8 = str7;
                i2 = i;
                obj = objSend2;
                jsonElement5 = (JsonElement) ((JsonObject) obj).get((Object) "executionContextId");
                if (jsonElement5 != null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement5)) == null || (intOrNull2 = JsonElementKt.getIntOrNull(jsonPrimitive3)) == null) {
                    throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", null, 8, null);
                }
                int iIntValue2 = intOrNull2.intValue();
                String reader = PageScriptProtocol.INSTANCE.getREADER();
                c11501.L$0 = str8;
                c11501.I$0 = i2;
                c11501.I$1 = iIntValue2;
                c11501.label = 7;
                if (install(iIntValue2, reader, c11501) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i3 = iIntValue2;
                str9 = str8;
                return new Worlds(str9, i2, i3);
            case 1:
                String str15 = (String) c11501.L$0;
                ResultKt.throwOnFailure(obj);
                str2 = str15;
                cdpSession = this.session;
                jsonObject = new JsonObject(MapsKt.emptyMap());
                str3 = this.sessionId;
                c11501.L$0 = str2;
                c11501.label = 2;
                if (cdpSession.send("Network.enable", jsonObject, str3, 3000L, c11501) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                CdpSession cdpSession6 = this.session;
                JsonObject jsonObject6 = new JsonObject(MapsKt.emptyMap());
                String str16 = this.sessionId;
                c11501.L$0 = str2;
                c11501.label = 3;
                objSend = cdpSession6.send("Page.getFrameTree", jsonObject6, str16, 3000L, c11501);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str4 = str2;
                obj = objSend;
                jsonElement = (JsonElement) ((JsonObject) obj).get((Object) "frameTree");
                if (jsonElement != null) {
                    break;
                }
                throw new CdpException(0, "no main frame", "Page.getFrameTree", null, 8, null);
            case 2:
                String str17 = (String) c11501.L$0;
                ResultKt.throwOnFailure(obj);
                str2 = str17;
                CdpSession cdpSession7 = this.session;
                JsonObject jsonObject7 = new JsonObject(MapsKt.emptyMap());
                String str18 = this.sessionId;
                c11501.L$0 = str2;
                c11501.label = 3;
                objSend = cdpSession7.send("Page.getFrameTree", jsonObject7, str18, 3000L, c11501);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str4 = str2;
                obj = objSend;
                jsonElement = (JsonElement) ((JsonObject) obj).get((Object) "frameTree");
                if (jsonElement != null) {
                    break;
                }
                throw new CdpException(0, "no main frame", "Page.getFrameTree", null, 8, null);
            case 3:
                String str19 = (String) c11501.L$0;
                ResultKt.throwOnFailure(obj);
                str4 = str19;
                jsonElement = (JsonElement) ((JsonObject) obj).get((Object) "frameTree");
                if (jsonElement != null) {
                    break;
                }
                throw new CdpException(0, "no main frame", "Page.getFrameTree", null, 8, null);
            case 4:
                String str20 = (String) c11501.L$1;
                String str21 = (String) c11501.L$0;
                ResultKt.throwOnFailure(obj);
                str6 = str21;
                str5 = str20;
                jsonElement4 = (JsonElement) ((JsonObject) obj).get((Object) "executionContextId");
                if (jsonElement4 != null) {
                    break;
                }
                throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", null, 8, null);
            case 5:
                iIntValue = c11501.I$0;
                str5 = (String) c11501.L$1;
                str6 = (String) c11501.L$0;
                ResultKt.throwOnFailure(obj);
                i = iIntValue;
                str7 = str5;
                CdpSession cdpSession8 = this.session;
                JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder3, "frameId", str7);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "worldName", PageScriptProtocol.READER_WORLD_PREFIX + StringsKt.removePrefix(str6, (CharSequence) PageScriptProtocol.WORLD_PREFIX));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "grantUniveralAccess", Boxing.boxBoolean(false));
                Unit unit3 = Unit.INSTANCE;
                JsonObject jsonObjectBuild3 = jsonObjectBuilder3.build();
                String str110 = this.sessionId;
                c11501.L$0 = str7;
                c11501.L$1 = null;
                c11501.I$0 = i;
                c11501.label = 6;
                objSend2 = cdpSession8.send("Page.createIsolatedWorld", jsonObjectBuild3, str110, 3000L, c11501);
                if (objSend2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str8 = str7;
                i2 = i;
                obj = objSend2;
                jsonElement5 = (JsonElement) ((JsonObject) obj).get((Object) "executionContextId");
                if (jsonElement5 != null) {
                    break;
                }
                throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", null, 8, null);
            case 6:
                i2 = c11501.I$0;
                str8 = (String) c11501.L$0;
                ResultKt.throwOnFailure(obj);
                jsonElement5 = (JsonElement) ((JsonObject) obj).get((Object) "executionContextId");
                if (jsonElement5 != null) {
                    break;
                }
                throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", null, 8, null);
            case 7:
                i3 = c11501.I$1;
                i2 = c11501.I$0;
                str9 = (String) c11501.L$0;
                ResultKt.throwOnFailure(obj);
                return new Worlds(str9, i2, i3);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object install(int i, String str, Continuation<? super Unit> continuation) {
        C11481 c11481;
        if (continuation instanceof C11481) {
            c11481 = (C11481) continuation;
            if ((c11481.label & Integer.MIN_VALUE) != 0) {
                c11481.label -= Integer.MIN_VALUE;
            } else {
                c11481 = new C11481(continuation);
            }
        } else {
            c11481 = new C11481(continuation);
        }
        C11481 c11482 = c11481;
        Object objSend = c11482.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c11482.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSend);
            CdpSession cdpSession = this.session;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "expression", str);
            JsonElementBuildersKt.put(jsonObjectBuilder, "contextId", Boxing.boxInt(i));
            JsonElementBuildersKt.put(jsonObjectBuilder, "returnByValue", Boxing.boxBoolean(true));
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            String str2 = this.sessionId;
            c11482.label = 1;
            objSend = cdpSession.send("Runtime.evaluate", jsonObjectBuild, str2, 3000L, c11482);
            if (objSend == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSend);
        }
        Object obj = ((JsonObject) objSend).get((Object) "exceptionDetails");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject != null) {
            throw new CdpException(0, PageScriptProtocol.INSTANCE.error(jsonObject).getFirst(), "Runtime.evaluate", null, 8, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String str(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: int, reason: not valid java name */
    public final Integer m7114int(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String requestUrl(JsonObject jsonObject) {
        String contentOrNull;
        Object obj = jsonObject.get("request");
        String strTake = null;
        JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = jsonObject2 != null ? (JsonElement) jsonObject2.get((Object) ImagesContract.URL) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
            strTake = StringsKt.take(contentOrNull, 200);
        }
        return strTake == null ? "" : strTake;
    }

    /* JADX INFO: compiled from: PageScriptRunner.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/cap/web/cdp/PageScriptRunner$Companion;", "", "<init>", "()V", "STEP_TIMEOUT_MS", "", "TICK_MS", "READ_RESULT_MAX_CHARS", "", "BLOCKED_NETWORK", "", "BLOCKED_NAVIGATION", "CONTEXT_GONE", "Lkotlin/text/Regex;", "getCONTEXT_GONE", "()Lkotlin/text/Regex;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getCONTEXT_GONE() {
            return PageScriptRunner.CONTEXT_GONE;
        }
    }
}
