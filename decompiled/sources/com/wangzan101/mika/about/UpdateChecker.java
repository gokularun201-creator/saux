package com.wangzan101.mika.about;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.net.NetProxy;
import java.io.File;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.OkHttpClient;
import org.apache.commons.compress.java.util.jar.Pack200;

/* JADX INFO: compiled from: UpdateChecker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020&H\u0086@¢\u0006\u0002\u0010(J\u000e\u0010)\u001a\u00020!H\u0086@¢\u0006\u0002\u0010(J\u0016\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020!H\u0086@¢\u0006\u0002\u0010,J0\u0010-\u001a\u00020&2\u0006\u0010.\u001a\u00020\f2\u0018\u0010/\u001a\u0014\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020&00H\u0082@¢\u0006\u0002\u00102J(\u00103\u001a\u0002012\u0006\u00104\u001a\u0002012\u0006\u00105\u001a\u0002012\u0006\u00106\u001a\u00020!2\u0006\u00107\u001a\u00020!H\u0002J\u0016\u00108\u001a\u00020\u0017*\u00020\u00172\b\u00109\u001a\u0004\u0018\u000101H\u0002J\b\u0010:\u001a\u00020&H\u0002J\b\u0010;\u001a\u00020&H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/wangzan101/mika/about/UpdateChecker;", "", "file", "Ljava/io/File;", "currentVersion", "", "client", "Lokhttp3/OkHttpClient;", "releaseApi", "releasesUrl", "mirrorSettings", "Lkotlin/Function0;", "Lcom/wangzan101/mika/about/MirrorSettings;", MainScreenWatch.KEY_NOW, "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "deviceAbis", "", "<init>", "(Ljava/io/File;Ljava/lang/String;Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineScope;Ljava/util/List;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/about/UpdateState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "lastAttempt", "Ljava/lang/Long;", "loaded", "", "latestOfficial", "autoCheckInBackground", "Lkotlinx/coroutines/Job;", "checkInBackground", "", "load", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "autoCheck", "check", "manual", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchLatest", "settings", "onResult", "Lkotlin/Function2;", "Lcom/wangzan101/mika/about/ReleaseInfo;", "(Lcom/wangzan101/mika/about/MirrorSettings;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mergeRelease", "previous", "candidate", "previousOfficial", "candidateOfficial", "withLatest", "r", "loadLocked", "save", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateChecker {
    private static final long PROBE_TIMEOUT_MS = 12000;
    private final MutableStateFlow<UpdateState> _state;
    private final OkHttpClient client;
    private final String currentVersion;
    private final List<String> deviceAbis;
    private final File file;
    private Long lastAttempt;
    private boolean latestOfficial;
    private boolean loaded;
    private final Function0<MirrorSettings> mirrorSettings;
    private final Mutex mutex;
    private final Function0<Long> now;
    private final String releaseApi;
    private final String releasesUrl;
    private final CoroutineScope scope;
    private final StateFlow<UpdateState> state;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.about.UpdateChecker$autoCheck$1, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateChecker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.about.UpdateChecker", f = "UpdateChecker.kt", i = {0, 1}, l = {275, 103}, m = "autoCheck", n = {"$this$withLock_u24default$iv", "due"}, s = {"L$0", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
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
            return UpdateChecker.this.autoCheck(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.UpdateChecker$check$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UpdateChecker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.about.UpdateChecker", f = "UpdateChecker.kt", i = {0, 0, 1, 1, 1, 1}, l = {275, 121}, m = "check", n = {"$this$withLock_u24default$iv", "manual", "$this$withLock_u24default$iv", "foundAny", "manualCompleted", "manual"}, s = {"L$0", "Z$0", "L$0", "L$1", "L$2", "Z$0"})
    static final class C07931 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C07931(Continuation<? super C07931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpdateChecker.this.check(false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.UpdateChecker$load$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UpdateChecker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.about.UpdateChecker", f = "UpdateChecker.kt", i = {0}, l = {275}, m = "load", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class C07961 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C07961(Continuation<? super C07961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpdateChecker.this.load(this);
        }
    }

    public UpdateChecker(File file, String currentVersion, OkHttpClient client, String releaseApi, String releasesUrl, Function0<MirrorSettings> mirrorSettings, Function0<Long> now, CoroutineScope scope, List<String> deviceAbis) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(currentVersion, "currentVersion");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(releaseApi, "releaseApi");
        Intrinsics.checkNotNullParameter(releasesUrl, "releasesUrl");
        Intrinsics.checkNotNullParameter(mirrorSettings, "mirrorSettings");
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(deviceAbis, "deviceAbis");
        this.file = file;
        this.currentVersion = currentVersion;
        this.client = client;
        this.releaseApi = releaseApi;
        this.releasesUrl = releasesUrl;
        this.mirrorSettings = mirrorSettings;
        this.now = now;
        this.scope = scope;
        this.deviceAbis = deviceAbis;
        MutableStateFlow<UpdateState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UpdateState(null, null, null, 0, 15, null));
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        this.mutex = MutexKt.Mutex$default(false, 1, null);
    }

    public /* synthetic */ UpdateChecker(File file, String str, OkHttpClient okHttpClient, String str2, String str3, Function0 function0, Function0 function1, CoroutineScope coroutineScope, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, str, (i & 4) != 0 ? INSTANCE.defaultClient() : okHttpClient, (i & 8) != 0 ? MikaLinks.LATEST_RELEASE_API : str2, (i & 16) != 0 ? MikaLinks.RELEASES : str3, (i & 32) != 0 ? new Function0() { // from class: com.wangzan101.mika.about.UpdateChecker$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UpdateChecker._init_$lambda$0();
            }
        } : function0, (i & 64) != 0 ? AnonymousClass2.INSTANCE : function1, (i & 128) != 0 ? CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO())) : coroutineScope, (i & 256) != 0 ? CollectionsKt.emptyList() : list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.about.UpdateChecker$2, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateChecker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MirrorSettings _init_$lambda$0() {
        return MirrorSettings.INSTANCE.getOFF();
    }

    public final StateFlow<UpdateState> getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.UpdateChecker$autoCheckInBackground$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UpdateChecker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.about.UpdateChecker$autoCheckInBackground$1", f = "UpdateChecker.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    static final class C07921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C07921(Continuation<? super C07921> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UpdateChecker.this.new C07921(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07921) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (UpdateChecker.this.autoCheck(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final Job autoCheckInBackground() {
        return BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C07921(null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.UpdateChecker$checkInBackground$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UpdateChecker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.about.UpdateChecker$checkInBackground$1", f = "UpdateChecker.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    static final class C07941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C07941(Continuation<? super C07941> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UpdateChecker.this.new C07941(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07941) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (UpdateChecker.this.check(true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void checkInBackground() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C07941(null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object load(Continuation<? super Unit> continuation) {
        C07961 c07961;
        Mutex mutex;
        if (continuation instanceof C07961) {
            c07961 = (C07961) continuation;
            if ((c07961.label & Integer.MIN_VALUE) != 0) {
                c07961.label -= Integer.MIN_VALUE;
            } else {
                c07961 = new C07961(continuation);
            }
        } else {
            c07961 = new C07961(continuation);
        }
        Object obj = c07961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c07961.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.mutex;
            c07961.L$0 = mutex2;
            c07961.label = 1;
            if (mutex2.lock(null, c07961) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = (Mutex) c07961.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            loadLocked();
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object autoCheck(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        boolean zDue;
        boolean z;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.mutex;
                anonymousClass1.L$0 = mutex;
                anonymousClass1.label = 1;
                if (mutex.lock(null, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    mutex = (Mutex) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = anonymousClass1.Z$0;
                    ResultKt.throwOnFailure(obj);
                }
                zDue = z;
                return Boxing.boxBoolean(zDue);
            }
            loadLocked();
            zDue = UpdateSchedule.INSTANCE.due(this.lastAttempt, this.now.invoke().longValue());
            if (zDue) {
                this.lastAttempt = this.now.invoke();
            }
            mutex.unlock(null);
            if (zDue) {
                anonymousClass1.L$0 = null;
                anonymousClass1.Z$0 = zDue;
                anonymousClass1.label = 2;
                if (check(false, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = zDue;
                zDue = z;
            }
            return Boxing.boxBoolean(zDue);
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d4 A[Catch: all -> 0x0043, TryCatch #1 {all -> 0x0043, blocks: (B:13:0x003e, B:37:0x00d0, B:39:0x00d4, B:41:0x00d9, B:40:0x00d7), top: B:65:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7 A[Catch: all -> 0x0043, TryCatch #1 {all -> 0x0043, blocks: (B:13:0x003e, B:37:0x00d0, B:39:0x00d4, B:41:0x00d9, B:40:0x00d7), top: B:65:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0 A[Catch: all -> 0x0109, TryCatch #3 {all -> 0x0109, blocks: (B:42:0x00dc, B:44:0x00e0, B:46:0x00e5, B:45:0x00e3, B:51:0x00f9, B:53:0x00fd, B:55:0x0102, B:56:0x0108, B:54:0x0100), top: B:69:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3 A[Catch: all -> 0x0109, TryCatch #3 {all -> 0x0109, blocks: (B:42:0x00dc, B:44:0x00e0, B:46:0x00e5, B:45:0x00e3, B:51:0x00f9, B:53:0x00fd, B:55:0x0102, B:56:0x0108, B:54:0x0100), top: B:69:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fd A[Catch: all -> 0x0109, TryCatch #3 {all -> 0x0109, blocks: (B:42:0x00dc, B:44:0x00e0, B:46:0x00e5, B:45:0x00e3, B:51:0x00f9, B:53:0x00fd, B:55:0x0102, B:56:0x0108, B:54:0x0100), top: B:69:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0100 A[Catch: all -> 0x0109, TryCatch #3 {all -> 0x0109, blocks: (B:42:0x00dc, B:44:0x00e0, B:46:0x00e5, B:45:0x00e3, B:51:0x00f9, B:53:0x00fd, B:55:0x0102, B:56:0x0108, B:54:0x0100), top: B:69:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x010a: MOVE (r12 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:58:0x010a */
    public final Object check(boolean z, Continuation<? super Unit> continuation) throws Throwable {
        C07931 c07931;
        Mutex mutex;
        Mutex mutex2;
        Object obj;
        boolean z2;
        UpdateState value;
        final Ref.BooleanRef booleanRef;
        final Ref.BooleanRef booleanRef2;
        final Ref.BooleanRef booleanRef3;
        boolean z3;
        Ref.BooleanRef booleanRef4;
        Ref.BooleanRef booleanRef5;
        Mutex mutex3;
        CheckStatus checkStatus;
        CheckStatus checkStatus2;
        CheckStatus checkStatus3;
        if (continuation instanceof C07931) {
            c07931 = (C07931) continuation;
            if ((c07931.label & Integer.MIN_VALUE) != 0) {
                c07931.label -= Integer.MIN_VALUE;
            } else {
                c07931 = new C07931(continuation);
            }
        } else {
            c07931 = new C07931(continuation);
        }
        C07931 c07932 = c07931;
        Object obj2 = c07932.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c07932.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        Mutex mutex4 = this.mutex;
                        c07932.L$0 = mutex4;
                        c07932.Z$0 = z;
                        c07932.label = 1;
                        if (mutex4.lock(null, c07932) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex2 = mutex4;
                        z2 = z;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z3 = c07932.Z$0;
                            booleanRef5 = (Ref.BooleanRef) c07932.L$2;
                            booleanRef4 = (Ref.BooleanRef) c07932.L$1;
                            mutex3 = (Mutex) c07932.L$0;
                            try {
                                ResultKt.throwOnFailure(obj2);
                                if (booleanRef4.element) {
                                    checkStatus2 = CheckStatus.Done;
                                } else {
                                    checkStatus2 = CheckStatus.Failed;
                                }
                                check$lambda$11$completeManual(z3, booleanRef5, this, checkStatus2);
                                if (booleanRef4.element) {
                                    checkStatus3 = CheckStatus.Done;
                                } else {
                                    checkStatus3 = CheckStatus.Failed;
                                }
                                check$lambda$11$completeManual(z3, booleanRef5, this, checkStatus3);
                                save();
                                Unit unit = Unit.INSTANCE;
                                mutex3.unlock(null);
                                return Unit.INSTANCE;
                            } catch (Throwable th) {
                                th = th;
                                if (booleanRef4.element) {
                                    checkStatus = CheckStatus.Done;
                                } else {
                                    checkStatus = CheckStatus.Failed;
                                }
                                check$lambda$11$completeManual(z3, booleanRef5, this, checkStatus);
                                save();
                                throw th;
                            }
                        }
                        boolean z4 = c07932.Z$0;
                        Mutex mutex5 = (Mutex) c07932.L$0;
                        ResultKt.throwOnFailure(obj2);
                        z2 = z4;
                        mutex2 = mutex5;
                    }
                    MirrorSettings mirrorSettingsInvoke = this.mirrorSettings.invoke();
                    final boolean z5 = z2;
                    Function2<? super ReleaseInfo, ? super Boolean, Unit> function2 = new Function2() { // from class: com.wangzan101.mika.about.UpdateChecker$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            return UpdateChecker.check$lambda$11$lambda$10(booleanRef, booleanRef2, this, z5, booleanRef3, (ReleaseInfo) obj3, ((Boolean) obj4).booleanValue());
                        }
                    };
                    c07932.L$0 = mutex2;
                    c07932.L$1 = booleanRef;
                    c07932.L$2 = booleanRef3;
                    c07932.Z$0 = z2;
                    c07932.label = 2;
                    if (fetchLatest(mirrorSettingsInvoke, function2, c07932) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    z3 = z2;
                    mutex3 = mutex2;
                    booleanRef4 = booleanRef;
                    booleanRef5 = booleanRef3;
                    if (booleanRef4.element || ReleaseHttpPolicy.classifyResponse(404, false) == ReleaseHttpPolicy.Status.UP_TO_DATE) {
                        checkStatus2 = CheckStatus.Done;
                    } else {
                        checkStatus2 = CheckStatus.Failed;
                    }
                    check$lambda$11$completeManual(z3, booleanRef5, this, checkStatus2);
                    if (booleanRef4.element || ReleaseHttpPolicy.classifyResponse(404, false) == ReleaseHttpPolicy.Status.UP_TO_DATE) {
                        checkStatus3 = CheckStatus.Done;
                    } else {
                        checkStatus3 = CheckStatus.Failed;
                    }
                    check$lambda$11$completeManual(z3, booleanRef5, this, checkStatus3);
                    save();
                    Unit unit2 = Unit.INSTANCE;
                    mutex3.unlock(null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    z3 = z2;
                    booleanRef4 = booleanRef;
                    booleanRef5 = booleanRef3;
                    if (booleanRef4.element || ReleaseHttpPolicy.classifyResponse(404, false) == ReleaseHttpPolicy.Status.UP_TO_DATE) {
                        checkStatus = CheckStatus.Done;
                    } else {
                        checkStatus = CheckStatus.Failed;
                    }
                    check$lambda$11$completeManual(z3, booleanRef5, this, checkStatus);
                    save();
                    throw th;
                }
                loadLocked();
                if (z2) {
                    try {
                        MutableStateFlow<UpdateState> mutableStateFlow = this._state;
                        do {
                            value = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.compareAndSet(value, UpdateState.copy$default(value, null, null, CheckStatus.Checking, 0, 11, null)));
                    } catch (Throwable th3) {
                        th = th3;
                        obj = null;
                        mutex2.unlock(obj);
                        throw th;
                    }
                }
                booleanRef = new Ref.BooleanRef();
                booleanRef2 = new Ref.BooleanRef();
                booleanRef3 = new Ref.BooleanRef();
            } catch (Throwable th4) {
                th = th4;
                obj = null;
                mutex2.unlock(obj);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            mutex2 = mutex;
        }
    }

    private static final void check$lambda$11$completeManual(boolean z, Ref.BooleanRef booleanRef, UpdateChecker updateChecker, CheckStatus checkStatus) {
        UpdateState value;
        UpdateState updateState;
        if (!z || booleanRef.element) {
            return;
        }
        booleanRef.element = true;
        MutableStateFlow<UpdateState> mutableStateFlow = updateChecker._state;
        do {
            value = mutableStateFlow.getValue();
            updateState = value;
        } while (!mutableStateFlow.compareAndSet(value, UpdateState.copy$default(updateState, null, null, checkStatus, updateState.getManualRounds() + 1, 3, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit check$lambda$11$lambda$10(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, UpdateChecker updateChecker, boolean z, Ref.BooleanRef booleanRef3, ReleaseInfo found, boolean z2) {
        UpdateState value;
        UpdateState value2;
        UpdateState value3;
        Intrinsics.checkNotNullParameter(found, "found");
        booleanRef.element = true;
        if (z2) {
            booleanRef2.element = true;
            ReleaseInfo latest = updateChecker._state.getValue().getLatest();
            if (latest != null && AppVersion.INSTANCE.compare(found.getVersion(), latest.getVersion()) == 0) {
                found = updateChecker.mergeRelease(latest, found, updateChecker.latestOfficial, true);
            }
            ReleaseInfo releaseInfo = found;
            updateChecker.latestOfficial = true;
            MutableStateFlow<UpdateState> mutableStateFlow = updateChecker._state;
            do {
                value3 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value3, updateChecker.withLatest(value3, releaseInfo)));
        } else if (!booleanRef2.element) {
            ReleaseInfo latest2 = updateChecker._state.getValue().getLatest();
            int iCompare = latest2 != null ? AppVersion.INSTANCE.compare(found.getVersion(), latest2.getVersion()) : 1;
            if (iCompare > 0) {
                updateChecker.latestOfficial = false;
                MutableStateFlow<UpdateState> mutableStateFlow2 = updateChecker._state;
                do {
                    value2 = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value2, updateChecker.withLatest(value2, found)));
            } else if (iCompare == 0 && latest2 != null) {
                ReleaseInfo releaseInfoMergeRelease = updateChecker.mergeRelease(latest2, found, updateChecker.latestOfficial, false);
                MutableStateFlow<UpdateState> mutableStateFlow3 = updateChecker._state;
                do {
                    value = mutableStateFlow3.getValue();
                } while (!mutableStateFlow3.compareAndSet(value, updateChecker.withLatest(value, releaseInfoMergeRelease)));
            }
        }
        if (updateChecker._state.getValue().getHasUpdate()) {
            check$lambda$11$completeManual(z, booleanRef3, updateChecker, CheckStatus.Done);
        }
        updateChecker.save();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.UpdateChecker$fetchLatest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UpdateChecker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.about.UpdateChecker$fetchLatest$2", f = "UpdateChecker.kt", i = {0}, l = {176}, m = "invokeSuspend", n = {"results"}, s = {"L$0"})
    static final class C07952 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<ReleaseInfo, Boolean, Unit> $onResult;
        final /* synthetic */ MirrorSettings $settings;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ UpdateChecker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C07952(MirrorSettings mirrorSettings, UpdateChecker updateChecker, Function2<? super ReleaseInfo, ? super Boolean, Unit> function2, Continuation<? super C07952> continuation) {
            super(2, continuation);
            this.$settings = mirrorSettings;
            this.this$0 = updateChecker;
            this.$onResult = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07952 c07952 = new C07952(this.$settings, this.this$0, this.$onResult, continuation);
            c07952.L$0 = obj;
            return c07952;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07952) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:22:0x00b0 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x00c5  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00ae -> B:23:0x00b1). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 209
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.about.UpdateChecker.C07952.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchLatest(MirrorSettings mirrorSettings, Function2<? super ReleaseInfo, ? super Boolean, Unit> function2, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C07952(mirrorSettings, this, function2, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x01a4 A[PHI: r0
  0x01a4: PHI (r0v13 java.lang.String) = (r0v12 java.lang.String), (r0v15 java.lang.String), (r0v16 java.lang.String) binds: [B:126:0x0190, B:131:0x019a, B:134:0x01a2] A[DONT_GENERATE, DONT_INLINE]] */
    private final ReleaseInfo mergeRelease(ReleaseInfo previous, ReleaseInfo candidate, boolean previousOfficial, boolean candidateOfficial) {
        ReleaseInfo releaseInfo;
        ReleaseInfo releaseInfo2;
        String str;
        Long l;
        boolean z = true;
        boolean z2 = candidate.getApkListKnown() && candidate.getApkUrl() == null && !previous.getApkListKnown() && previous.getApkSize() == null && previous.getApkDigest() == null;
        if (previousOfficial && !candidateOfficial) {
            if (z2) {
                return previous.copy((319 & 1) != 0 ? previous.version : null, (319 & 2) != 0 ? previous.name : null, (319 & 4) != 0 ? previous.notes : null, (319 & 8) != 0 ? previous.date : null, (319 & 16) != 0 ? previous.pageUrl : null, (319 & 32) != 0 ? previous.apkUrl : null, (319 & 64) != 0 ? previous.apkSize : null, (319 & 128) != 0 ? previous.apkDigest : null, (319 & 256) != 0 ? previous.apkListKnown : true);
            }
            return previous;
        }
        int iApkPreference$app_release = Releases.INSTANCE.apkPreference$app_release(previous.getApkUrl(), this.deviceAbis);
        int iApkPreference$app_release2 = Releases.INSTANCE.apkPreference$app_release(candidate.getApkUrl(), this.deviceAbis);
        if ((!candidateOfficial || previousOfficial || candidate.getApkUrl() == null) && !z2 && ((previous.getApkListKnown() && previous.getApkUrl() == null && !candidate.getApkListKnown()) || candidate.getApkUrl() == null || (previous.getApkUrl() != null && ((iApkPreference$app_release2 == 0 && iApkPreference$app_release > 0) || ((iApkPreference$app_release != 0 || iApkPreference$app_release2 <= 0) && (mergeRelease$completeness(candidate) == mergeRelease$completeness(previous) ? !(iApkPreference$app_release2 == iApkPreference$app_release || iApkPreference$app_release2 > iApkPreference$app_release) : mergeRelease$completeness(candidate) <= mergeRelease$completeness(previous))))))) {
            releaseInfo = previous;
            releaseInfo2 = releaseInfo;
        } else {
            releaseInfo = previous;
            releaseInfo2 = candidate;
        }
        ReleaseInfo releaseInfo3 = releaseInfo2 == releaseInfo ? candidate : releaseInfo;
        boolean z3 = releaseInfo2.getApkUrl() != null && Intrinsics.areEqual(releaseInfo2.getApkUrl(), releaseInfo3.getApkUrl());
        boolean z4 = !candidateOfficial || previousOfficial || releaseInfo2 == candidate;
        if (candidateOfficial && !previousOfficial && releaseInfo3 != candidate) {
            z = false;
        }
        String name = candidate.getName();
        String str2 = null;
        if (StringsKt.isBlank(name) || Intrinsics.areEqual(name, candidate.getVersion())) {
            name = null;
        }
        if (name == null) {
            name = previous.getName();
        }
        if (candidateOfficial && !previousOfficial) {
            String notes = candidate.getNotes();
            if (StringsKt.isBlank(notes)) {
                notes = previous.getNotes();
            }
            str = notes;
        } else {
            String notes2 = previous.getNotes();
            if (StringsKt.isBlank(notes2)) {
                notes2 = candidate.getNotes();
            }
            str = notes2;
        }
        String date = candidate.getDate();
        if (date == null) {
            date = previous.getDate();
        }
        String apkUrl = releaseInfo2.getApkUrl();
        boolean apkListKnown = releaseInfo2.getApkListKnown();
        if (releaseInfo2.getApkUrl() != null) {
            Long apkSize = candidate.getApkSize();
            if (!candidateOfficial || !Intrinsics.areEqual(candidate.getApkUrl(), releaseInfo2.getApkUrl())) {
                apkSize = null;
            }
            if (apkSize == null) {
                apkSize = releaseInfo2.getApkSize();
                if (!z4) {
                    apkSize = null;
                }
                if (apkSize == null) {
                    apkSize = releaseInfo3.getApkSize();
                    if (!z3 || !z) {
                        apkSize = null;
                    }
                }
            }
            l = apkSize;
        } else {
            l = null;
        }
        if (releaseInfo2.getApkUrl() != null) {
            String apkDigest = candidate.getApkDigest();
            if (!candidateOfficial || !Intrinsics.areEqual(candidate.getApkUrl(), releaseInfo2.getApkUrl())) {
                apkDigest = null;
            }
            if (apkDigest == null) {
                apkDigest = releaseInfo2.getApkDigest();
                if (!z4) {
                    apkDigest = null;
                }
                if (apkDigest == null) {
                    apkDigest = releaseInfo3.getApkDigest();
                    if (z3 && z) {
                        str2 = apkDigest;
                    }
                } else {
                    str2 = apkDigest;
                }
            } else {
                str2 = apkDigest;
            }
        }
        return candidate.copy((319 & 1) != 0 ? candidate.version : null, (319 & 2) != 0 ? candidate.name : name, (319 & 4) != 0 ? candidate.notes : str, (319 & 8) != 0 ? candidate.date : date, (319 & 16) != 0 ? candidate.pageUrl : null, (319 & 32) != 0 ? candidate.apkUrl : apkUrl, (319 & 64) != 0 ? candidate.apkSize : l, (319 & 128) != 0 ? candidate.apkDigest : str2, (319 & 256) != 0 ? candidate.apkListKnown : apkListKnown);
    }

    private static final int mergeRelease$completeness(ReleaseInfo releaseInfo) {
        return (releaseInfo.getApkDigest() != null ? 2 : 0) + (releaseInfo.getApkSize() != null ? 1 : 0);
    }

    private final UpdateState withLatest(UpdateState updateState, ReleaseInfo releaseInfo) {
        return UpdateState.copy$default(updateState, releaseInfo, (releaseInfo == null || !AppVersion.INSTANCE.isNewer(releaseInfo.getVersion(), this.currentVersion)) ? null : releaseInfo, null, 0, 12, null);
    }

    private final void loadLocked() {
        Object objM9749constructorimpl;
        UpdateState value;
        ReleaseInfo releaseInfoFromJson;
        if (this.loaded) {
            return;
        }
        this.loaded = true;
        ReleaseInfo releaseInfoCopy = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            UpdateChecker updateChecker = this;
            objM9749constructorimpl = Result.m9749constructorimpl(JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
        if (jsonObject == null) {
            return;
        }
        Object obj = jsonObject.get((Object) "lastAttempt");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        this.lastAttempt = jsonPrimitive != null ? JsonElementKt.getLongOrNull(jsonPrimitive) : null;
        Object obj2 = jsonObject.get((Object) "latestOfficial");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        this.latestOfficial = Intrinsics.areEqual(jsonPrimitive2 != null ? jsonPrimitive2.getContent() : null, "true");
        Object obj3 = jsonObject.get((Object) Pack200.Packer.LATEST);
        JsonObject jsonObject2 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
        if (jsonObject2 != null && (releaseInfoFromJson = Releases.INSTANCE.fromJson(jsonObject2)) != null) {
            releaseInfoCopy = jsonObject.get((Object) "latestOfficial") == null ? releaseInfoFromJson.copy((319 & 1) != 0 ? releaseInfoFromJson.version : null, (319 & 2) != 0 ? releaseInfoFromJson.name : null, (319 & 4) != 0 ? releaseInfoFromJson.notes : null, (319 & 8) != 0 ? releaseInfoFromJson.date : null, (319 & 16) != 0 ? releaseInfoFromJson.pageUrl : null, (319 & 32) != 0 ? releaseInfoFromJson.apkUrl : null, (319 & 64) != 0 ? releaseInfoFromJson.apkSize : null, (319 & 128) != 0 ? releaseInfoFromJson.apkDigest : null, (319 & 256) != 0 ? releaseInfoFromJson.apkListKnown : false) : releaseInfoFromJson;
        }
        MutableStateFlow<UpdateState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, withLatest(value, releaseInfoCopy)));
    }

    /* JADX INFO: compiled from: UpdateChecker.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/about/UpdateChecker$Companion;", "", "<init>", "()V", "PROBE_TIMEOUT_MS", "", "defaultClient", "Lokhttp3/OkHttpClient;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OkHttpClient defaultClient() {
            return NetProxy.INSTANCE.getShared().client(new OkHttpClient.Builder().connectTimeout(5L, TimeUnit.SECONDS).readTimeout(8L, TimeUnit.SECONDS).callTimeout(10L, TimeUnit.SECONDS));
        }
    }

    private final void save() {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        Long l = this.lastAttempt;
        if (l != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "lastAttempt", Long.valueOf(l.longValue()));
        }
        ReleaseInfo latest = this._state.getValue().getLatest();
        if (latest != null) {
            jsonObjectBuilder.put(Pack200.Packer.LATEST, Releases.INSTANCE.toJson(latest));
            JsonElementBuildersKt.put(jsonObjectBuilder, "latestOfficial", Boolean.valueOf(this.latestOfficial));
        }
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        try {
            Result.Companion companion = Result.INSTANCE;
            UpdateChecker updateChecker = this;
            File parentFile = this.file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File file = new File(this.file.getPath() + ".tmp");
            FilesKt.writeText$default(file, jsonObjectBuild.toString(), null, 2, null);
            if (!file.renameTo(this.file)) {
                FilesKt.writeText$default(this.file, jsonObjectBuild.toString(), null, 2, null);
                file.delete();
            }
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }
}
