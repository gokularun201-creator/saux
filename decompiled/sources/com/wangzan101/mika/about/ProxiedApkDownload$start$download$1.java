package com.wangzan101.mika.about;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import okhttp3.Call;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: ProxiedApkDownload.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.about.ProxiedApkDownload$start$download$1", f = "ProxiedApkDownload.kt", i = {0, 0}, l = {72}, m = "invokeSuspend", n = {"$this$launch", "current"}, s = {"L$0", "L$1"})
final class ProxiedApkDownload$start$download$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OkHttpClient $client;
    final /* synthetic */ File $file;
    final /* synthetic */ List<String> $sources;
    final /* synthetic */ Function1<File, Unit> $verify;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ProxiedApkDownload this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ProxiedApkDownload$start$download$1(List<String> list, ProxiedApkDownload proxiedApkDownload, OkHttpClient okHttpClient, File file, Function1<? super File, Unit> function1, Continuation<? super ProxiedApkDownload$start$download$1> continuation) {
        super(2, continuation);
        this.$sources = list;
        this.this$0 = proxiedApkDownload;
        this.$client = okHttpClient;
        this.$file = file;
        this.$verify = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ProxiedApkDownload$start$download$1 proxiedApkDownload$start$download$1 = new ProxiedApkDownload$start$download$1(this.$sources, this.this$0, this.$client, this.$file, this.$verify, continuation);
        proxiedApkDownload$start$download$1.L$0 = obj;
        return proxiedApkDownload$start$download$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProxiedApkDownload$start$download$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0096 -> B:25:0x0099). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        final Job job;
        ?? it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r1 = this.label;
        try {
            if (r1 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                CoroutineContext.Element element = coroutineScope2.getCoroutineContext().get(Job.INSTANCE);
                Intrinsics.checkNotNull(element);
                coroutineScope = coroutineScope2;
                job = (Job) element;
                it = this.$sources.iterator();
                if (it.hasNext()) {
                    String str = (String) it.next();
                    JobKt.ensureActive(coroutineScope.getCoroutineContext());
                    ProxiedApkDownload proxiedApkDownload = this.this$0;
                    synchronized (proxiedApkDownload) {
                        if (proxiedApkDownload.job == job) {
                            proxiedApkDownload.bytes = 0L;
                            proxiedApkDownload.total = -1L;
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                    ProxiedApkDownload.Companion companion = ProxiedApkDownload.INSTANCE;
                    OkHttpClient okHttpClient = this.$client;
                    File file = this.$file;
                    final ProxiedApkDownload proxiedApkDownload2 = this.this$0;
                    Function1<? super Call, Unit> function1 = new Function1() { // from class: com.wangzan101.mika.about.ProxiedApkDownload$start$download$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ProxiedApkDownload$start$download$1.invokeSuspend$lambda$2(proxiedApkDownload2, job, (Call) obj2);
                        }
                    };
                    final ProxiedApkDownload proxiedApkDownload3 = this.this$0;
                    this.L$0 = coroutineScope;
                    this.L$1 = job;
                    this.L$2 = it;
                    this.label = 1;
                    r1 = it;
                    if (companion.fetch(okHttpClient, str, file, function1, new Function2() { // from class: com.wangzan101.mika.about.ProxiedApkDownload$start$download$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ProxiedApkDownload$start$download$1.invokeSuspend$lambda$4(proxiedApkDownload3, job, ((Long) obj2).longValue(), ((Long) obj3).longValue());
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            } else {
                if (r1 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Iterator it2 = (Iterator) this.L$2;
                job = (Job) this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                r1 = it2;
            }
        } catch (CancellationException e) {
            this.$file.delete();
            throw e;
        } catch (Exception unused) {
            this.$file.delete();
            JobKt.ensureActive(coroutineScope.getCoroutineContext());
            it = r1;
        }
        JobKt.ensureActive(coroutineScope.getCoroutineContext());
        this.$verify.invoke(this.$file);
        JobKt.ensureActive(coroutineScope.getCoroutineContext());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(ProxiedApkDownload proxiedApkDownload, Job job, Call call) {
        synchronized (proxiedApkDownload) {
            if (proxiedApkDownload.job == job && job.isActive()) {
                proxiedApkDownload.call = call;
            } else {
                call.cancel();
            }
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4(ProxiedApkDownload proxiedApkDownload, Job job, long j, long j2) {
        synchronized (proxiedApkDownload) {
            if (proxiedApkDownload.job == job) {
                proxiedApkDownload.bytes = j;
                proxiedApkDownload.total = j2;
            }
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
