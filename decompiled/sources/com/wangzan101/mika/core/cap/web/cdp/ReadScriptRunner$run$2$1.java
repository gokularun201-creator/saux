package com.wangzan101.mika.core.cap.web.cdp;

import androidx.core.location.LocationRequestCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.cap.web.EvalJs;
import com.wangzan101.mika.core.cap.web.ReadScriptProtocol;
import com.wangzan101.mika.core.cap.web.WebPortKt;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ReadScriptRunner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/web/EvalJs;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$run$2$1", f = "ReadScriptRunner.kt", i = {0, 0, 0, 0, 0, 1, 2, 3, 3, 3, 3, 4, 5}, l = {74, 111, 111, 107, 111, 111}, m = "invokeSuspend", n = {"$this$coroutineScope", "outcome", "running", "answered", "world", "$this$coroutineScope", "$this$coroutineScope", "$this$coroutineScope", "running", "answered", "world", "$this$coroutineScope", "$this$coroutineScope"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$0"})
final class ReadScriptRunner$run$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EvalJs>, Object> {
    final /* synthetic */ JsonObject $args;
    final /* synthetic */ String $code;
    final /* synthetic */ long $timeoutMs;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ ReadScriptRunner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadScriptRunner$run$2$1(ReadScriptRunner readScriptRunner, long j, String str, JsonObject jsonObject, Continuation<? super ReadScriptRunner$run$2$1> continuation) {
        super(2, continuation);
        this.this$0 = readScriptRunner;
        this.$timeoutMs = j;
        this.$code = str;
        this.$args = jsonObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ReadScriptRunner$run$2$1 readScriptRunner$run$2$1 = new ReadScriptRunner$run$2$1(this.this$0, this.$timeoutMs, this.$code, this.$args, continuation);
        readScriptRunner$run$2$1.L$0 = obj;
        return readScriptRunner$run$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super EvalJs> continuation) {
        return ((ReadScriptRunner$run$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x014e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x014f  */
    /* JADX WARN: Code duplicated, block: B:40:0x017e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x017f  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:77:0x0237 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x0271 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0272  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v20, types: [T, com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$World] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineScope coroutineScope;
        CompletableDeferred completableDeferredCompletableDeferred$default;
        AtomicBoolean atomicBoolean;
        Ref.ObjectRef objectRef;
        AtomicBoolean atomicBoolean2;
        Ref.ObjectRef objectRef2;
        AtomicBoolean atomicBoolean3;
        AtomicBoolean atomicBoolean4;
        CoroutineScope coroutineScope2;
        Object objEnsureWorld;
        EvalJs.Failed failed;
        ReadScriptRunner.World world;
        CancellationException cancellationException;
        CoroutineScope coroutineScope3;
        EvalJs.Failed failed2;
        ReadScriptRunner.World world2;
        AtomicBoolean atomicBoolean5;
        CoroutineScope coroutineScope4;
        Object objAwait;
        ReadScriptRunner.World world3;
        CancellationException cancellationException2;
        CoroutineScope coroutineScope5;
        EvalJs evalJs;
        ReadScriptRunner.World world4;
        CancellationException cancellationException3;
        CoroutineScope coroutineScope6;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z = false;
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                atomicBoolean = new AtomicBoolean(false);
                AtomicBoolean atomicBoolean6 = new AtomicBoolean(false);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef = objectRef3;
                atomicBoolean2 = atomicBoolean6;
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(this.this$0, objectRef3, completableDeferredCompletableDeferred$default, atomicBoolean, null), 1, null);
                try {
                    this.L$0 = coroutineScope;
                    this.L$1 = completableDeferredCompletableDeferred$default;
                    this.L$2 = atomicBoolean;
                    this.L$3 = atomicBoolean2;
                    this.L$4 = objectRef;
                    this.label = 1;
                    objEnsureWorld = this.this$0.ensureWorld(this);
                    if (objEnsureWorld == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    try {
                        try {
                            ?? r8 = (ReadScriptRunner.World) objEnsureWorld;
                            objectRef.element = r8;
                            atomicBoolean.set(true);
                            coroutineScope4 = coroutineScope;
                            atomicBoolean5 = atomicBoolean;
                            try {
                                BuildersKt__Builders_commonKt.launch$default(coroutineScope4, null, null, new AnonymousClass2(this.this$0, this.$timeoutMs, completableDeferredCompletableDeferred$default, atomicBoolean2, r8, this.$code, this.$args, null), 3, null);
                                BuildersKt__Builders_commonKt.launch$default(coroutineScope4, null, null, new AnonymousClass3(this.$timeoutMs, completableDeferredCompletableDeferred$default, null), 3, null);
                                ReadScriptRunner$run$2$1 readScriptRunner$run$2$1 = this;
                                coroutineScope = coroutineScope4;
                                try {
                                    this.L$0 = coroutineScope;
                                    this.L$1 = atomicBoolean5;
                                    this.L$2 = atomicBoolean2;
                                    this.L$3 = objectRef;
                                    this.L$4 = null;
                                    this.label = 4;
                                    objAwait = completableDeferredCompletableDeferred$default.await(readScriptRunner$run$2$1);
                                    if (objAwait == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    objectRef2 = objectRef;
                                    atomicBoolean4 = atomicBoolean5;
                                    atomicBoolean3 = atomicBoolean2;
                                    try {
                                        evalJs = (EvalJs) objAwait;
                                        atomicBoolean4.set(false);
                                        world4 = (ReadScriptRunner.World) objectRef2.element;
                                        cancellationException3 = null;
                                        this.L$0 = coroutineScope;
                                        this.L$1 = evalJs;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.label = 5;
                                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world4, atomicBoolean3, this.this$0, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        coroutineScope6 = coroutineScope;
                                        JobKt__JobKt.cancelChildren$default(coroutineScope6.getCoroutineContext(), cancellationException3, 1, (Object) cancellationException3);
                                        return evalJs;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = false;
                                        atomicBoolean4.set(z);
                                        world3 = (ReadScriptRunner.World) objectRef2.element;
                                        cancellationException2 = null;
                                        this.L$0 = coroutineScope;
                                        this.L$1 = th;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.label = 6;
                                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world3, atomicBoolean3, this.this$0, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        coroutineScope5 = coroutineScope;
                                        JobKt__JobKt.cancelChildren$default(coroutineScope5.getCoroutineContext(), cancellationException2, 1, (Object) cancellationException2);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    objectRef2 = objectRef;
                                    atomicBoolean4 = atomicBoolean5;
                                    atomicBoolean3 = atomicBoolean2;
                                    z = false;
                                    atomicBoolean4.set(z);
                                    world3 = (ReadScriptRunner.World) objectRef2.element;
                                    cancellationException2 = null;
                                    this.L$0 = coroutineScope;
                                    this.L$1 = th;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.L$4 = null;
                                    this.label = 6;
                                    if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world3, atomicBoolean3, this.this$0, null), this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    coroutineScope5 = coroutineScope;
                                    JobKt__JobKt.cancelChildren$default(coroutineScope5.getCoroutineContext(), cancellationException2, 1, (Object) cancellationException2);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                coroutineScope = coroutineScope4;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            atomicBoolean5 = atomicBoolean;
                        }
                    } catch (CdpConnectionClosedException e) {
                        e = e;
                        objectRef2 = objectRef;
                        atomicBoolean4 = atomicBoolean;
                        atomicBoolean3 = atomicBoolean2;
                        coroutineScope2 = coroutineScope;
                        try {
                            throw e;
                        } catch (Throwable th5) {
                            th = th5;
                            coroutineScope = coroutineScope2;
                            z = false;
                            atomicBoolean4.set(z);
                            world3 = (ReadScriptRunner.World) objectRef2.element;
                            cancellationException2 = null;
                            this.L$0 = coroutineScope;
                            this.L$1 = th;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 6;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world3, atomicBoolean3, this.this$0, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            coroutineScope5 = coroutineScope;
                            JobKt__JobKt.cancelChildren$default(coroutineScope5.getCoroutineContext(), cancellationException2, 1, (Object) cancellationException2);
                            throw th;
                        }
                    } catch (CdpException e2) {
                        e = e2;
                        atomicBoolean4 = atomicBoolean;
                        try {
                            failed2 = new EvalJs.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, "could not prepare the page for read scripts: " + e.getErrorMessage());
                            atomicBoolean4.set(false);
                            world2 = (ReadScriptRunner.World) objectRef.element;
                            cancellationException = null;
                            this.L$0 = coroutineScope;
                            this.L$1 = failed2;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 3;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world2, atomicBoolean2, this.this$0, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            failed = failed2;
                            coroutineScope3 = coroutineScope;
                            JobKt__JobKt.cancelChildren$default(coroutineScope3.getCoroutineContext(), cancellationException, 1, (Object) cancellationException);
                            return failed;
                        } catch (Throwable th6) {
                            th = th6;
                            objectRef2 = objectRef;
                            atomicBoolean3 = atomicBoolean2;
                            z = false;
                            atomicBoolean4.set(z);
                            world3 = (ReadScriptRunner.World) objectRef2.element;
                            cancellationException2 = null;
                            this.L$0 = coroutineScope;
                            this.L$1 = th;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 6;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world3, atomicBoolean3, this.this$0, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            coroutineScope5 = coroutineScope;
                            JobKt__JobKt.cancelChildren$default(coroutineScope5.getCoroutineContext(), cancellationException2, 1, (Object) cancellationException2);
                            throw th;
                        }
                    } catch (CdpTimeoutException unused) {
                        objectRef2 = objectRef;
                        atomicBoolean4 = atomicBoolean;
                        try {
                            failed = new EvalJs.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, "the page did not answer in time");
                            atomicBoolean4.set(false);
                            world = (ReadScriptRunner.World) objectRef2.element;
                            cancellationException = null;
                            this.L$0 = coroutineScope;
                            this.L$1 = failed;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 2;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world, atomicBoolean2, this.this$0, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            coroutineScope3 = coroutineScope;
                            JobKt__JobKt.cancelChildren$default(coroutineScope3.getCoroutineContext(), cancellationException, 1, (Object) cancellationException);
                            return failed;
                        } catch (Throwable th7) {
                            th = th7;
                            atomicBoolean3 = atomicBoolean2;
                            z = false;
                            atomicBoolean4.set(z);
                            world3 = (ReadScriptRunner.World) objectRef2.element;
                            cancellationException2 = null;
                            this.L$0 = coroutineScope;
                            this.L$1 = th;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 6;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world3, atomicBoolean3, this.this$0, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            coroutineScope5 = coroutineScope;
                            JobKt__JobKt.cancelChildren$default(coroutineScope5.getCoroutineContext(), cancellationException2, 1, (Object) cancellationException2);
                            throw th;
                        }
                    }
                } catch (CdpConnectionClosedException e3) {
                    e = e3;
                    objectRef2 = objectRef;
                    atomicBoolean3 = atomicBoolean2;
                    coroutineScope2 = coroutineScope;
                    atomicBoolean4 = atomicBoolean;
                    throw e;
                } catch (CdpException e4) {
                    e = e4;
                    atomicBoolean4 = atomicBoolean;
                    failed2 = new EvalJs.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, "could not prepare the page for read scripts: " + e.getErrorMessage());
                    atomicBoolean4.set(false);
                    world2 = (ReadScriptRunner.World) objectRef.element;
                    cancellationException = null;
                    this.L$0 = coroutineScope;
                    this.L$1 = failed2;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 3;
                    if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world2, atomicBoolean2, this.this$0, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    failed = failed2;
                    coroutineScope3 = coroutineScope;
                    JobKt__JobKt.cancelChildren$default(coroutineScope3.getCoroutineContext(), cancellationException, 1, (Object) cancellationException);
                    return failed;
                } catch (CdpTimeoutException unused2) {
                    objectRef2 = objectRef;
                    atomicBoolean4 = atomicBoolean;
                    failed = new EvalJs.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, "the page did not answer in time");
                    atomicBoolean4.set(false);
                    world = (ReadScriptRunner.World) objectRef2.element;
                    cancellationException = null;
                    this.L$0 = coroutineScope;
                    this.L$1 = failed;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 2;
                    if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world, atomicBoolean2, this.this$0, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope3 = coroutineScope;
                    JobKt__JobKt.cancelChildren$default(coroutineScope3.getCoroutineContext(), cancellationException, 1, (Object) cancellationException);
                    return failed;
                } catch (Throwable th8) {
                    th = th8;
                    objectRef2 = objectRef;
                    atomicBoolean3 = atomicBoolean2;
                    atomicBoolean4 = atomicBoolean;
                    z = false;
                    atomicBoolean4.set(z);
                    world3 = (ReadScriptRunner.World) objectRef2.element;
                    cancellationException2 = null;
                    this.L$0 = coroutineScope;
                    this.L$1 = th;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 6;
                    if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world3, atomicBoolean3, this.this$0, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope5 = coroutineScope;
                    JobKt__JobKt.cancelChildren$default(coroutineScope5.getCoroutineContext(), cancellationException2, 1, (Object) cancellationException2);
                    throw th;
                }
                break;
            case 1:
                Ref.ObjectRef objectRef4 = (Ref.ObjectRef) this.L$4;
                AtomicBoolean atomicBoolean7 = (AtomicBoolean) this.L$3;
                AtomicBoolean atomicBoolean8 = (AtomicBoolean) this.L$2;
                completableDeferredCompletableDeferred$default = (CompletableDeferred) this.L$1;
                coroutineScope2 = (CoroutineScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    objectRef = objectRef4;
                    atomicBoolean2 = atomicBoolean7;
                    atomicBoolean = atomicBoolean8;
                    coroutineScope = coroutineScope2;
                    objEnsureWorld = obj;
                    ?? r9 = (ReadScriptRunner.World) objEnsureWorld;
                    objectRef.element = r9;
                    atomicBoolean.set(true);
                    coroutineScope4 = coroutineScope;
                    atomicBoolean5 = atomicBoolean;
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope4, null, null, new AnonymousClass2(this.this$0, this.$timeoutMs, completableDeferredCompletableDeferred$default, atomicBoolean2, r9, this.$code, this.$args, null), 3, null);
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope4, null, null, new AnonymousClass3(this.$timeoutMs, completableDeferredCompletableDeferred$default, null), 3, null);
                    ReadScriptRunner$run$2$1 readScriptRunner$run$2$2 = this;
                    coroutineScope = coroutineScope4;
                    this.L$0 = coroutineScope;
                    this.L$1 = atomicBoolean5;
                    this.L$2 = atomicBoolean2;
                    this.L$3 = objectRef;
                    this.L$4 = null;
                    this.label = 4;
                    objAwait = completableDeferredCompletableDeferred$default.await(readScriptRunner$run$2$2);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef;
                    atomicBoolean4 = atomicBoolean5;
                    atomicBoolean3 = atomicBoolean2;
                    evalJs = (EvalJs) objAwait;
                    atomicBoolean4.set(false);
                    world4 = (ReadScriptRunner.World) objectRef2.element;
                    cancellationException3 = null;
                    this.L$0 = coroutineScope;
                    this.L$1 = evalJs;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 5;
                    if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world4, atomicBoolean3, this.this$0, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope6 = coroutineScope;
                    JobKt__JobKt.cancelChildren$default(coroutineScope6.getCoroutineContext(), cancellationException3, 1, (Object) cancellationException3);
                    return evalJs;
                } catch (CdpConnectionClosedException e5) {
                    e = e5;
                    objectRef2 = objectRef4;
                    atomicBoolean3 = atomicBoolean7;
                    atomicBoolean4 = atomicBoolean8;
                    throw e;
                } catch (CdpException e6) {
                    e = e6;
                    objectRef = objectRef4;
                    atomicBoolean2 = atomicBoolean7;
                    atomicBoolean4 = atomicBoolean8;
                    coroutineScope = coroutineScope2;
                    failed2 = new EvalJs.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, "could not prepare the page for read scripts: " + e.getErrorMessage());
                    atomicBoolean4.set(false);
                    world2 = (ReadScriptRunner.World) objectRef.element;
                    cancellationException = null;
                    this.L$0 = coroutineScope;
                    this.L$1 = failed2;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 3;
                    if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world2, atomicBoolean2, this.this$0, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    failed = failed2;
                    coroutineScope3 = coroutineScope;
                    JobKt__JobKt.cancelChildren$default(coroutineScope3.getCoroutineContext(), cancellationException, 1, (Object) cancellationException);
                    return failed;
                } catch (CdpTimeoutException unused3) {
                    objectRef2 = objectRef4;
                    atomicBoolean2 = atomicBoolean7;
                    atomicBoolean4 = atomicBoolean8;
                    coroutineScope = coroutineScope2;
                    failed = new EvalJs.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, "the page did not answer in time");
                    atomicBoolean4.set(false);
                    world = (ReadScriptRunner.World) objectRef2.element;
                    cancellationException = null;
                    this.L$0 = coroutineScope;
                    this.L$1 = failed;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 2;
                    if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world, atomicBoolean2, this.this$0, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope3 = coroutineScope;
                    JobKt__JobKt.cancelChildren$default(coroutineScope3.getCoroutineContext(), cancellationException, 1, (Object) cancellationException);
                    return failed;
                } catch (Throwable th9) {
                    th = th9;
                    objectRef2 = objectRef4;
                    atomicBoolean3 = atomicBoolean7;
                    atomicBoolean4 = atomicBoolean8;
                    coroutineScope = coroutineScope2;
                    atomicBoolean4.set(z);
                    world3 = (ReadScriptRunner.World) objectRef2.element;
                    cancellationException2 = null;
                    this.L$0 = coroutineScope;
                    this.L$1 = th;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 6;
                    if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world3, atomicBoolean3, this.this$0, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope5 = coroutineScope;
                    JobKt__JobKt.cancelChildren$default(coroutineScope5.getCoroutineContext(), cancellationException2, 1, (Object) cancellationException2);
                    throw th;
                }
            case 2:
            case 3:
                failed = (EvalJs.Failed) this.L$1;
                coroutineScope3 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                cancellationException = null;
                JobKt__JobKt.cancelChildren$default(coroutineScope3.getCoroutineContext(), cancellationException, 1, (Object) cancellationException);
                return failed;
            case 4:
                objectRef2 = (Ref.ObjectRef) this.L$3;
                atomicBoolean3 = (AtomicBoolean) this.L$2;
                atomicBoolean4 = (AtomicBoolean) this.L$1;
                CoroutineScope coroutineScope7 = (CoroutineScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    coroutineScope = coroutineScope7;
                    evalJs = (EvalJs) objAwait;
                    atomicBoolean4.set(false);
                    world4 = (ReadScriptRunner.World) objectRef2.element;
                    cancellationException3 = null;
                    this.L$0 = coroutineScope;
                    this.L$1 = evalJs;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 5;
                    if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world4, atomicBoolean3, this.this$0, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope6 = coroutineScope;
                    JobKt__JobKt.cancelChildren$default(coroutineScope6.getCoroutineContext(), cancellationException3, 1, (Object) cancellationException3);
                    return evalJs;
                } catch (Throwable th10) {
                    th = th10;
                    coroutineScope = coroutineScope7;
                    atomicBoolean4.set(z);
                    world3 = (ReadScriptRunner.World) objectRef2.element;
                    cancellationException2 = null;
                    this.L$0 = coroutineScope;
                    this.L$1 = th;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 6;
                    if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass4(world3, atomicBoolean3, this.this$0, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope5 = coroutineScope;
                    JobKt__JobKt.cancelChildren$default(coroutineScope5.getCoroutineContext(), cancellationException2, 1, (Object) cancellationException2);
                    throw th;
                }
            case 5:
                evalJs = (EvalJs) this.L$1;
                coroutineScope6 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                cancellationException3 = null;
                JobKt__JobKt.cancelChildren$default(coroutineScope6.getCoroutineContext(), cancellationException3, 1, (Object) cancellationException3);
                return evalJs;
            case 6:
                th = (Throwable) this.L$1;
                coroutineScope5 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                cancellationException2 = null;
                JobKt__JobKt.cancelChildren$default(coroutineScope5.getCoroutineContext(), cancellationException2, 1, (Object) cancellationException2);
                throw th;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$run$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$run$2$1$1", f = "ReadScriptRunner.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<EvalJs> $outcome;
        final /* synthetic */ AtomicBoolean $running;
        final /* synthetic */ Ref.ObjectRef<ReadScriptRunner.World> $world;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ReadScriptRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ReadScriptRunner readScriptRunner, Ref.ObjectRef<ReadScriptRunner.World> objectRef, CompletableDeferred<EvalJs> completableDeferred, AtomicBoolean atomicBoolean, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = readScriptRunner;
            this.$world = objectRef;
            this.$outcome = completableDeferred;
            this.$running = atomicBoolean;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$world, this.$outcome, this.$running, continuation);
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
                SharedFlow<CdpEvent> events = this.this$0.getSession().getEvents();
                final ReadScriptRunner readScriptRunner = this.this$0;
                final Ref.ObjectRef<ReadScriptRunner.World> objectRef = this.$world;
                final CompletableDeferred<EvalJs> completableDeferred = this.$outcome;
                final AtomicBoolean atomicBoolean = this.$running;
                this.label = 1;
                if (events.collect(new FlowCollector() { // from class: com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner.run.2.1.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CdpEvent) obj2, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    public final Object emit(CdpEvent cdpEvent, Continuation<? super Unit> continuation) {
                        ReadScriptRunner.World world;
                        String strRequestViolation;
                        if (Intrinsics.areEqual(cdpEvent.getSessionId(), readScriptRunner.sessionId) && (world = objectRef.element) != null) {
                            JsonObject params = cdpEvent.getParams();
                            String method = cdpEvent.getMethod();
                            switch (method.hashCode()) {
                                case -1350344282:
                                    if (method.equals("Runtime.executionContextsCleared")) {
                                        readScriptRunner.gone(completableDeferred);
                                    }
                                    break;
                                case -494332091:
                                    if (method.equals("Page.frameNavigated") && CdpCommandsKt.mainFrameNavigated(params, world.getFrameId())) {
                                        readScriptRunner.gone(completableDeferred);
                                    }
                                    break;
                                case 47120636:
                                    if (method.equals("Network.requestWillBeSent") && atomicBoolean.get() && (strRequestViolation = ReadScriptProtocol.INSTANCE.requestViolation(params)) != null) {
                                        completableDeferred.complete(new EvalJs.Failed("blocked_network", strRequestViolation));
                                    }
                                    break;
                                case 355197908:
                                    if (method.equals("Page.frameRequestedNavigation") && atomicBoolean.get()) {
                                        Object obj2 = params.get("frameId");
                                        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                                        if (Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, world.getFrameId())) {
                                            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(readScriptRunner, null), 3, null);
                                            CompletableDeferred<EvalJs> completableDeferred2 = completableDeferred;
                                            Object obj3 = params.get(ImagesContract.URL);
                                            JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                                            String contentOrNull = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                                            if (contentOrNull == null) {
                                                contentOrNull = "";
                                            }
                                            completableDeferred2.complete(new EvalJs.Failed("blocked_navigation", "the page tried to navigate to " + StringsKt.take(contentOrNull, 200) + " while the read script ran; it was stopped. Read scripts cannot navigate: use web_navigate or web_tap"));
                                        }
                                    }
                                    break;
                                case 1628648876:
                                    if (method.equals("Runtime.executionContextDestroyed")) {
                                        Object obj4 = params.get("executionContextId");
                                        JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                                        if (jsonPrimitive3 != null) {
                                            Integer intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive3);
                                            int context = world.getContext();
                                            if (intOrNull != null && intOrNull.intValue() == context) {
                                                readScriptRunner.gone(completableDeferred);
                                            }
                                        }
                                    }
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$run$2$1$1$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: ReadScriptRunner.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$run$2$1$1$1$2", f = "ReadScriptRunner.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
                    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        private /* synthetic */ Object L$0;
                        int label;
                        final /* synthetic */ ReadScriptRunner this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass2(ReadScriptRunner readScriptRunner, Continuation<? super AnonymousClass2> continuation) {
                            super(2, continuation);
                            this.this$0 = readScriptRunner;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                            anonymousClass2.L$0 = obj;
                            return anonymousClass2;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            try {
                                if (i == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    ReadScriptRunner readScriptRunner = this.this$0;
                                    Result.Companion companion = Result.INSTANCE;
                                    CdpSession session = readScriptRunner.getSession();
                                    JsonObject jsonObject = new JsonObject(MapsKt.emptyMap());
                                    String str = readScriptRunner.sessionId;
                                    this.label = 1;
                                    obj = session.send("Page.stopLoading", jsonObject, str, 3000L, this);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$run$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$run$2$1$2", f = "ReadScriptRunner.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AtomicBoolean $answered;
        final /* synthetic */ JsonObject $args;
        final /* synthetic */ String $code;
        final /* synthetic */ CompletableDeferred<EvalJs> $outcome;
        final /* synthetic */ long $timeoutMs;
        final /* synthetic */ ReadScriptRunner.World $w;
        int label;
        final /* synthetic */ ReadScriptRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ReadScriptRunner readScriptRunner, long j, CompletableDeferred<EvalJs> completableDeferred, AtomicBoolean atomicBoolean, ReadScriptRunner.World world, String str, JsonObject jsonObject, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = readScriptRunner;
            this.$timeoutMs = j;
            this.$outcome = completableDeferred;
            this.$answered = atomicBoolean;
            this.$w = world;
            this.$code = str;
            this.$args = jsonObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$timeoutMs, this.$outcome, this.$answered, this.$w, this.$code, this.$args, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            EvalJs.Failed failedResult;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CdpSession session = this.this$0.getSession();
                    String str = this.$code;
                    JsonObject jsonObject = this.$args;
                    ReadScriptRunner.World world = this.$w;
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "expression", ReadScriptProtocol.INSTANCE.run(str, jsonObject, 20001));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "contextId", Boxing.boxInt(world.getContext()));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "awaitPromise", Boxing.boxBoolean(true));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "returnByValue", Boxing.boxBoolean(true));
                    Unit unit = Unit.INSTANCE;
                    this.label = 1;
                    obj = session.send("Runtime.evaluate", jsonObjectBuilder.build(), this.this$0.sessionId, this.$timeoutMs + 3000, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                JsonObject jsonObject2 = (JsonObject) obj;
                this.$answered.set(true);
                Object obj2 = jsonObject2.get((Object) "exceptionDetails");
                JsonObject jsonObject3 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                CompletableDeferred<EvalJs> completableDeferred = this.$outcome;
                if (jsonObject3 != null) {
                    failedResult = new EvalJs.Failed("script_error", this.this$0.exceptionText(jsonObject3));
                } else {
                    ReadScriptProtocol readScriptProtocol = ReadScriptProtocol.INSTANCE;
                    Object obj3 = jsonObject2.get((Object) "result");
                    JsonObject jsonObject4 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                    JsonElement jsonElement = jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "value") : null;
                    failedResult = readScriptProtocol.result(jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null, this.$w.getFresh());
                }
                completableDeferred.complete(failedResult);
                return Unit.INSTANCE;
            } catch (CdpConnectionClosedException e) {
                this.$outcome.completeExceptionally(e);
                return Unit.INSTANCE;
            } catch (CdpException e2) {
                if (ReadScriptRunner.Companion.getCONTEXT_GONE().containsMatchIn(e2.getErrorMessage())) {
                    this.this$0.gone(this.$outcome);
                } else {
                    Boxing.boxBoolean(this.$outcome.complete(new EvalJs.Failed("script_error", e2.getErrorMessage())));
                }
                return Unit.INSTANCE;
            } catch (CdpTimeoutException unused) {
                this.$outcome.complete(new EvalJs.Failed("timeout", "the script did not finish within " + this.$timeoutMs + " ms"));
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$run$2$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$run$2$1$3", f = "ReadScriptRunner.kt", i = {}, l = {LocationRequestCompat.QUALITY_LOW_POWER}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<EvalJs> $outcome;
        final /* synthetic */ long $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(long j, CompletableDeferred<EvalJs> completableDeferred, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$timeoutMs = j;
            this.$outcome = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$timeoutMs, this.$outcome, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(this.$timeoutMs, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$outcome.complete(new EvalJs.Failed("timeout", "the script did not finish within " + this.$timeoutMs + " ms"));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$run$2$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: ReadScriptRunner.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner$run$2$1$4", f = "ReadScriptRunner.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AtomicBoolean $answered;
        final /* synthetic */ ReadScriptRunner.World $w;
        int label;
        final /* synthetic */ ReadScriptRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(ReadScriptRunner.World world, AtomicBoolean atomicBoolean, ReadScriptRunner readScriptRunner, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$w = world;
            this.$answered = atomicBoolean;
            this.this$0 = readScriptRunner;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$w, this.$answered, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$w != null && !this.$answered.get()) {
                    Integer num = this.this$0.context;
                    int context = this.$w.getContext();
                    if (num != null && num.intValue() == context) {
                        this.label = 1;
                        if (this.this$0.stop(this.$w.getContext(), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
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
}
