package com.wangzan101.mika.core.cap.web.cdp;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.core.cap.web.EvalJs;
import com.wangzan101.mika.core.cap.web.ReadScriptProtocol;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ReadScriptRunner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002%&B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u001bH\u0002J\u0016\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020 H\u0082@¢\u0006\u0002\u0010!J\u0018\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u001eJ\u0010\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0014H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/cdp/ReadScriptRunner;", "", "session", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "sessionId", "", "<init>", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;Ljava/lang/String;)V", "getSession", "()Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "worldName", "context", "", "Ljava/lang/Integer;", "run", "Lcom/wangzan101/mika/core/cap/web/EvalJs;", "code", "args", "Lkotlinx/serialization/json/JsonObject;", "timeoutMs", "", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gone", "", "outcome", "Lkotlinx/coroutines/CompletableDeferred;", "stop", "ctx", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureWorld", "Lcom/wangzan101/mika/core/cap/web/cdp/ReadScriptRunner$World;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ProviderStore.PROBE_ID, "exceptionText", "details", "World", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadScriptRunner {

    @Deprecated
    public static final String BLOCKED_NAVIGATION = "blocked_navigation";

    @Deprecated
    public static final String BLOCKED_NETWORK = "blocked_network";

    @Deprecated
    public static final String NAVIGATED = "navigated";

    @Deprecated
    public static final long STEP_TIMEOUT_MS = 3000;

    @Deprecated
    public static final String TIMEOUT = "timeout";
    private volatile Integer context;
    private final Mutex lock;
    private final CdpSession session;
    private final String sessionId;
    private final String worldName;
    private static final Companion Companion = new Companion(null);
    private static final Regex CONTEXT_GONE = new Regex("context|destroyed|Inspected target navigated", RegexOption.IGNORE_CASE);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$ensureWorld$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner", f = "ReadScriptRunner.kt", i = {3, 3, 4, 5, 5, 6, 6}, l = {141, 142, 143, 146, TarConstants.CHKSUM_OFFSET, 154, 158}, m = "ensureWorld", n = {"frameId", "c", "frameId", "frameId", "ctx", "frameId", "ctx"}, s = {"L$0", "I$0", "L$0", "L$0", "I$0", "L$0", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadScriptRunner.this.ensureWorld(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$probe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner", f = "ReadScriptRunner.kt", i = {}, l = {165}, m = ProviderStore.PROBE_ID, n = {}, s = {})
    static final class C13311 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13311(Continuation<? super C13311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadScriptRunner.this.probe(0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner", f = "ReadScriptRunner.kt", i = {0, 0, 0, 0, 1}, l = {195, MotionEventCompat.AXIS_GENERIC_12}, m = "run", n = {"code", "args", "$this$withLock_u24default$iv", "timeoutMs", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0"})
    static final class C13321 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13321(Continuation<? super C13321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadScriptRunner.this.run(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$stop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner", f = "ReadScriptRunner.kt", i = {}, l = {127, 134}, m = "stop", n = {}, s = {})
    static final class C13331 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13331(Continuation<? super C13331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadScriptRunner.this.stop(0, this);
        }
    }

    public ReadScriptRunner(CdpSession session, String str) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.session = session;
        this.sessionId = str;
        this.lock = MutexKt.Mutex$default(false, 1, null);
        this.worldName = ReadScriptProtocol.WORLD_PREFIX + UUID.randomUUID();
    }

    public /* synthetic */ ReadScriptRunner(CdpSession cdpSession, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cdpSession, (i & 2) != 0 ? null : str);
    }

    public final CdpSession getSession() {
        return this.session;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/cdp/ReadScriptRunner$World;", "", "frameId", "", "context", "", "origin", "fresh", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getFrameId", "()Ljava/lang/String;", "getContext", "()I", "getOrigin", "getFresh", "()Z", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class World {
        private final int context;
        private final String frameId;
        private final boolean fresh;
        private final String origin;

        public World(String frameId, int i, String str, boolean z) {
            Intrinsics.checkNotNullParameter(frameId, "frameId");
            this.frameId = frameId;
            this.context = i;
            this.origin = str;
            this.fresh = z;
        }

        public final int getContext() {
            return this.context;
        }

        public final String getFrameId() {
            return this.frameId;
        }

        public final boolean getFresh() {
            return this.fresh;
        }

        public final String getOrigin() {
            return this.origin;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object run(String str, JsonObject jsonObject, long j, Continuation<? super EvalJs> continuation) {
        C13321 c13321;
        Mutex mutex;
        String str2;
        JsonObject jsonObject2;
        long j2;
        Mutex mutex2;
        if (continuation instanceof C13321) {
            c13321 = (C13321) continuation;
            if ((c13321.label & Integer.MIN_VALUE) != 0) {
                c13321.label -= Integer.MIN_VALUE;
            } else {
                c13321 = new C13321(continuation);
            }
        } else {
            c13321 = new C13321(continuation);
        }
        C13321 c13322 = c13321;
        Object objCoroutineScope = c13322.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13322.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objCoroutineScope);
                Mutex mutex3 = this.lock;
                c13322.L$0 = str;
                c13322.L$1 = jsonObject;
                c13322.L$2 = mutex3;
                c13322.J$0 = j;
                c13322.label = 1;
                if (mutex3.lock(null, c13322) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex3;
                str2 = str;
                jsonObject2 = jsonObject;
                j2 = j;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) c13322.L$0;
                    try {
                        ResultKt.throwOnFailure(objCoroutineScope);
                        EvalJs evalJs = (EvalJs) objCoroutineScope;
                        mutex2.unlock(null);
                        return evalJs;
                    } catch (Throwable th) {
                        th = th;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                long j3 = c13322.J$0;
                Mutex mutex4 = (Mutex) c13322.L$2;
                JsonObject jsonObject3 = (JsonObject) c13322.L$1;
                String str3 = (String) c13322.L$0;
                ResultKt.throwOnFailure(objCoroutineScope);
                mutex = mutex4;
                j2 = j3;
                jsonObject2 = jsonObject3;
                str2 = str3;
            }
            ReadScriptRunner$run$2$1 readScriptRunner$run$2$1 = new ReadScriptRunner$run$2$1(this, j2, str2, jsonObject2, null);
            c13322.L$0 = mutex;
            c13322.L$1 = null;
            c13322.L$2 = null;
            c13322.label = 2;
            objCoroutineScope = CoroutineScopeKt.coroutineScope(readScriptRunner$run$2$1, c13322);
            if (objCoroutineScope == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex2 = mutex;
            EvalJs evalJs2 = (EvalJs) objCoroutineScope;
            mutex2.unlock(null);
            return evalJs2;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void gone(CompletableDeferred<EvalJs> outcome) {
        this.context = null;
        outcome.complete(new EvalJs.Failed(NAVIGATED, "the page loaded a new document while the script ran, so the script stopped and its state is gone; read the new page"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9 */
    public final Object stop(int i, Continuation<? super Unit> continuation) {
        C13331 c13331;
        if (continuation instanceof C13331) {
            c13331 = (C13331) continuation;
            if ((c13331.label & Integer.MIN_VALUE) != 0) {
                c13331.label -= Integer.MIN_VALUE;
            } else {
                c13331 = new C13331(continuation);
            }
        } else {
            c13331 = new C13331(continuation);
        }
        Object objSend = c13331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c13331.label;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objSend);
                    CdpSession cdpSession = this.session;
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "expression", ReadScriptProtocol.STOP);
                    JsonElementBuildersKt.put(jsonObjectBuilder, "contextId", Boxing.boxInt(i));
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                    String str = this.sessionId;
                    c13331.label = 1;
                    Object objSend2 = cdpSession.send("Runtime.evaluate", jsonObjectBuild, str, 3000L, c13331);
                    this = objSend2;
                    if (objSend2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(objSend);
                        Result.m9749constructorimpl((JsonObject) objSend);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(objSend);
                    this = this;
                }
            } catch (CdpTimeoutException unused) {
                Result.Companion companion = Result.INSTANCE;
                ReadScriptRunner readScriptRunner = this;
                CdpSession cdpSession2 = this.session;
                JsonObject jsonObject = new JsonObject(MapsKt.emptyMap());
                String str2 = this.sessionId;
                c13331.label = 2;
                objSend = cdpSession2.send("Runtime.terminateExecution", jsonObject, str2, 3000L, c13331);
                if (objSend == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:49:0x0114  */
    /* JADX WARN: Code duplicated, block: B:53:0x0151 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0152  */
    /* JADX WARN: Code duplicated, block: B:57:0x0160  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x01db  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object ensureWorld(Continuation<? super World> continuation) {
        AnonymousClass1 anonymousClass1;
        CdpSession cdpSession;
        JsonObject jsonObject;
        String str;
        JsonElement jsonElement;
        JsonObject jsonObject2;
        JsonElement jsonElement2;
        JsonObject jsonObject3;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitive;
        String content;
        int iIntValue;
        String str2;
        Object objSend;
        String str3;
        String str4;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitive2;
        Integer intOrNull;
        String str5;
        int i;
        JsonObject jsonObject4;
        String str6;
        String str7;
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
        Object objSend2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(objSend2);
                CdpSession cdpSession2 = this.session;
                JsonObject jsonObject5 = new JsonObject(MapsKt.emptyMap());
                String str8 = this.sessionId;
                anonymousClass1.label = 1;
                if (cdpSession2.send("Page.enable", jsonObject5, str8, 3000L, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                cdpSession = this.session;
                jsonObject = new JsonObject(MapsKt.emptyMap());
                str = this.sessionId;
                anonymousClass1.label = 2;
                if (cdpSession.send("Network.enable", jsonObject, str, 3000L, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                CdpSession cdpSession3 = this.session;
                JsonObject jsonObject6 = new JsonObject(MapsKt.emptyMap());
                String str9 = this.sessionId;
                anonymousClass1.label = 3;
                objSend2 = cdpSession3.send("Page.getFrameTree", jsonObject6, str9, 3000L, anonymousClass1);
                if (objSend2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                jsonElement = (JsonElement) ((JsonObject) objSend2).get((Object) "frameTree");
                if (jsonElement != null || (jsonObject2 = JsonElementKt.getJsonObject(jsonElement)) == null || (jsonElement2 = (JsonElement) jsonObject2.get((Object) "frame")) == null || (jsonObject3 = JsonElementKt.getJsonObject(jsonElement2)) == null || (jsonElement3 = (JsonElement) jsonObject3.get((Object) "id")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) == null || (content = jsonPrimitive.getContent()) == null) {
                    throw new CdpException(0, "no main frame", "Page.getFrameTree", null, 8, null);
                }
                Integer num = this.context;
                if (num != null) {
                    iIntValue = num.intValue();
                    anonymousClass1.L$0 = content;
                    anonymousClass1.I$0 = iIntValue;
                    anonymousClass1.label = 4;
                    objSend2 = probe(iIntValue, anonymousClass1);
                    if (objSend2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str4 = (String) objSend2;
                    if (str4 != null) {
                        return new World(content, iIntValue, str4, false);
                    }
                }
                str2 = content;
                this.context = null;
                CdpSession cdpSession4 = this.session;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "frameId", str2);
                JsonElementBuildersKt.put(jsonObjectBuilder, "worldName", this.worldName);
                JsonElementBuildersKt.put(jsonObjectBuilder, "grantUniveralAccess", Boxing.boxBoolean(false));
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                String str10 = this.sessionId;
                anonymousClass1.L$0 = str2;
                anonymousClass1.label = 5;
                objSend = cdpSession4.send("Page.createIsolatedWorld", jsonObjectBuild, str10, 3000L, anonymousClass1);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str2;
                objSend2 = objSend;
                jsonElement4 = (JsonElement) ((JsonObject) objSend2).get((Object) "executionContextId");
                if (jsonElement4 != null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive2)) == null) {
                    throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", null, 8, null);
                }
                int iIntValue2 = intOrNull.intValue();
                CdpSession cdpSession5 = this.session;
                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder2, "expression", ReadScriptProtocol.INSTANCE.getPRELUDE());
                JsonElementBuildersKt.put(jsonObjectBuilder2, "contextId", Boxing.boxInt(iIntValue2));
                JsonElementBuildersKt.put(jsonObjectBuilder2, "returnByValue", Boxing.boxBoolean(true));
                Unit unit2 = Unit.INSTANCE;
                JsonObject jsonObjectBuild2 = jsonObjectBuilder2.build();
                String str11 = this.sessionId;
                anonymousClass1.L$0 = str3;
                anonymousClass1.I$0 = iIntValue2;
                anonymousClass1.label = 6;
                Object objSend3 = cdpSession5.send("Runtime.evaluate", jsonObjectBuild2, str11, 3000L, anonymousClass1);
                if (objSend3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str5 = str3;
                i = iIntValue2;
                objSend2 = objSend3;
                Object obj = ((JsonObject) objSend2).get((Object) "exceptionDetails");
                jsonObject4 = obj instanceof JsonObject ? (JsonObject) obj : null;
                if (jsonObject4 == null) {
                    throw new CdpException(0, exceptionText(jsonObject4), "Runtime.evaluate", null, 8, null);
                }
                anonymousClass1.L$0 = str5;
                anonymousClass1.I$0 = i;
                anonymousClass1.label = 7;
                objSend2 = probe(i, anonymousClass1);
                if (objSend2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str6 = str5;
                str7 = (String) objSend2;
                if (str7 == null) {
                    throw new CdpException(0, "the read world did not start", "Runtime.evaluate", null, 8, null);
                }
                this.context = Boxing.boxInt(i);
                return new World(str6, i, str7, true);
            case 1:
                ResultKt.throwOnFailure(objSend2);
                cdpSession = this.session;
                jsonObject = new JsonObject(MapsKt.emptyMap());
                str = this.sessionId;
                anonymousClass1.label = 2;
                if (cdpSession.send("Network.enable", jsonObject, str, 3000L, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                CdpSession cdpSession6 = this.session;
                JsonObject jsonObject7 = new JsonObject(MapsKt.emptyMap());
                String str12 = this.sessionId;
                anonymousClass1.label = 3;
                objSend2 = cdpSession6.send("Page.getFrameTree", jsonObject7, str12, 3000L, anonymousClass1);
                if (objSend2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                jsonElement = (JsonElement) ((JsonObject) objSend2).get((Object) "frameTree");
                if (jsonElement != null) {
                    break;
                }
                throw new CdpException(0, "no main frame", "Page.getFrameTree", null, 8, null);
            case 2:
                ResultKt.throwOnFailure(objSend2);
                CdpSession cdpSession7 = this.session;
                JsonObject jsonObject8 = new JsonObject(MapsKt.emptyMap());
                String str13 = this.sessionId;
                anonymousClass1.label = 3;
                objSend2 = cdpSession7.send("Page.getFrameTree", jsonObject8, str13, 3000L, anonymousClass1);
                if (objSend2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                jsonElement = (JsonElement) ((JsonObject) objSend2).get((Object) "frameTree");
                if (jsonElement != null) {
                    break;
                }
                throw new CdpException(0, "no main frame", "Page.getFrameTree", null, 8, null);
            case 3:
                ResultKt.throwOnFailure(objSend2);
                jsonElement = (JsonElement) ((JsonObject) objSend2).get((Object) "frameTree");
                if (jsonElement != null) {
                    break;
                }
                throw new CdpException(0, "no main frame", "Page.getFrameTree", null, 8, null);
            case 4:
                iIntValue = anonymousClass1.I$0;
                content = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objSend2);
                str4 = (String) objSend2;
                if (str4 != null) {
                    return new World(content, iIntValue, str4, false);
                }
                str2 = content;
                this.context = null;
                CdpSession cdpSession8 = this.session;
                JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder3, "frameId", str2);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "worldName", this.worldName);
                JsonElementBuildersKt.put(jsonObjectBuilder3, "grantUniveralAccess", Boxing.boxBoolean(false));
                Unit unit3 = Unit.INSTANCE;
                JsonObject jsonObjectBuild3 = jsonObjectBuilder3.build();
                String str14 = this.sessionId;
                anonymousClass1.L$0 = str2;
                anonymousClass1.label = 5;
                objSend = cdpSession8.send("Page.createIsolatedWorld", jsonObjectBuild3, str14, 3000L, anonymousClass1);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str2;
                objSend2 = objSend;
                jsonElement4 = (JsonElement) ((JsonObject) objSend2).get((Object) "executionContextId");
                if (jsonElement4 != null) {
                    break;
                }
                throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", null, 8, null);
            case 5:
                String str15 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objSend2);
                str3 = str15;
                jsonElement4 = (JsonElement) ((JsonObject) objSend2).get((Object) "executionContextId");
                if (jsonElement4 != null) {
                    break;
                }
                throw new CdpException(0, "no execution context", "Page.createIsolatedWorld", null, 8, null);
            case 6:
                i = anonymousClass1.I$0;
                str5 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objSend2);
                Object obj2 = ((JsonObject) objSend2).get((Object) "exceptionDetails");
                if (obj2 instanceof JsonObject) {
                }
                if (jsonObject4 == null) {
                    throw new CdpException(0, exceptionText(jsonObject4), "Runtime.evaluate", null, 8, null);
                }
                anonymousClass1.L$0 = str5;
                anonymousClass1.I$0 = i;
                anonymousClass1.label = 7;
                objSend2 = probe(i, anonymousClass1);
                if (objSend2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str6 = str5;
                str7 = (String) objSend2;
                if (str7 == null) {
                    throw new CdpException(0, "the read world did not start", "Runtime.evaluate", null, 8, null);
                }
                this.context = Boxing.boxInt(i);
                return new World(str6, i, str7, true);
            case 7:
                i = anonymousClass1.I$0;
                str6 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objSend2);
                str7 = (String) objSend2;
                if (str7 == null) {
                    throw new CdpException(0, "the read world did not start", "Runtime.evaluate", null, 8, null);
                }
                this.context = Boxing.boxInt(i);
                return new World(str6, i, str7, true);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object probe(int i, Continuation<? super String> continuation) {
        C13311 c13311;
        if (continuation instanceof C13311) {
            c13311 = (C13311) continuation;
            if ((c13311.label & Integer.MIN_VALUE) != 0) {
                c13311.label -= Integer.MIN_VALUE;
            } else {
                c13311 = new C13311(continuation);
            }
        } else {
            c13311 = new C13311(continuation);
        }
        C13311 c13312 = c13311;
        Object objSend = c13312.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c13312.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objSend);
                CdpSession cdpSession = this.session;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "expression", ReadScriptProtocol.PROBE);
                JsonElementBuildersKt.put(jsonObjectBuilder, "contextId", Boxing.boxInt(i));
                JsonElementBuildersKt.put(jsonObjectBuilder, "returnByValue", Boxing.boxBoolean(true));
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                String str = this.sessionId;
                c13312.label = 1;
                objSend = cdpSession.send("Runtime.evaluate", jsonObjectBuild, str, 3000L, c13312);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSend);
            }
            Object obj = ((JsonObject) objSend).get((Object) "result");
            JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
            JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "value") : null;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive == null) {
                return null;
            }
            if (!jsonPrimitive.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                return jsonPrimitive.getContent();
            }
            return null;
        } catch (CdpException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String exceptionText(JsonObject details) {
        Sequence<String> sequenceLineSequence;
        String str;
        Object obj = details.get("exception");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "description") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        Object obj2 = details.get("text");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        if (contentOrNull != null && (sequenceLineSequence = StringsKt.lineSequence(contentOrNull)) != null && (str = (String) SequencesKt.firstOrNull(sequenceLineSequence)) != null) {
            String str2 = StringsKt.isBlank(str) ? null : str;
            if (str2 != null) {
                return str2;
            }
        }
        return contentOrNull2 == null ? "script failed" : contentOrNull2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/cdp/ReadScriptRunner$Companion;", "", "<init>", "()V", "STEP_TIMEOUT_MS", "", "TIMEOUT", "", "NAVIGATED", "BLOCKED_NETWORK", "BLOCKED_NAVIGATION", "CONTEXT_GONE", "Lkotlin/text/Regex;", "getCONTEXT_GONE", "()Lkotlin/text/Regex;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getCONTEXT_GONE() {
            return ReadScriptRunner.CONTEXT_GONE;
        }
    }
}
