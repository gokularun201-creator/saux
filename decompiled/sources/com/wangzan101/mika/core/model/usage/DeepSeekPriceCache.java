package com.wangzan101.mika.core.model.usage;

import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.model.HttpSupport;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.RawResponse;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.TemporalAmount;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: compiled from: DeepSeekPricing.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/DeepSeekPriceCache;", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "Ljava/time/Instant;", "<init>", "(Lokhttp3/OkHttpClient;Lkotlin/jvm/functions/Function0;)V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "attemptedAt", "snapshot", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/model/usage/DeepSeekPriceTable;", "prices", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeepSeekPriceCache {
    private static final String PRICE_URL = "https://api-docs.deepseek.com/zh-cn/quick_start/pricing.md";
    private Instant attemptedAt;
    private final OkHttpClient http;
    private final Mutex mutex;
    private final Function0<Instant> now;
    private Pair<Instant, DeepSeekPriceTable> snapshot;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.usage.DeepSeekPriceCache$prices$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeepSeekPricing.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.usage.DeepSeekPriceCache", f = "DeepSeekPricing.kt", i = {0, 1, 1}, l = {181, TaskService.REQUEST_CLOSE_KEPT}, m = "prices", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "time"}, s = {"L$0", "L$0", "L$1"})
    static final class C14111 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14111(Continuation<? super C14111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeepSeekPriceCache.this.prices(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.usage.DeepSeekPriceCache$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeepSeekPricing.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Instant> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, Instant.class, MainScreenWatch.KEY_NOW, "now()Ljava/time/Instant;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Instant invoke() {
            return Instant.now();
        }
    }

    public DeepSeekPriceCache(OkHttpClient http, Function0<Instant> now) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(now, "now");
        this.now = now;
        this.http = http.newBuilder().followRedirects(false).callTimeout(1500L, TimeUnit.MILLISECONDS).build();
        this.mutex = MutexKt.Mutex$default(false, 1, null);
    }

    public /* synthetic */ DeepSeekPriceCache(OkHttpClient okHttpClient, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(okHttpClient, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00ed A[Catch: all -> 0x0039, TryCatch #3 {all -> 0x0039, blocks: (B:13:0x0034, B:41:0x00c5, B:46:0x00cf, B:48:0x00d7, B:50:0x00e3, B:51:0x00e9, B:53:0x00ed, B:58:0x0106), top: B:68:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0102  */
    /* JADX WARN: Code duplicated, block: B:56:0x0103  */
    /* JADX WARN: Code duplicated, block: B:58:0x0106 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #3 {all -> 0x0039, blocks: (B:13:0x0034, B:41:0x00c5, B:46:0x00cf, B:48:0x00d7, B:50:0x00e3, B:51:0x00e9, B:53:0x00ed, B:58:0x0106), top: B:68:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x010e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object prices(Continuation<? super DeepSeekPriceTable> continuation) throws Throwable {
        C14111 c14111;
        Mutex mutex;
        Mutex mutex2;
        Instant instantInvoke;
        Pair<Instant, DeepSeekPriceTable> pair;
        Instant instant;
        Instant instant2;
        DeepSeekPriceTable second;
        RawResponse rawResponse;
        Pair<Instant, DeepSeekPriceTable> pair2;
        Instant first;
        Duration durationOfHours;
        DeepSeekPriceTable deepSeekPriceTable;
        if (continuation instanceof C14111) {
            c14111 = (C14111) continuation;
            if ((c14111.label & Integer.MIN_VALUE) != 0) {
                c14111.label -= Integer.MIN_VALUE;
            } else {
                c14111 = new C14111(continuation);
            }
        } else {
            c14111 = new C14111(continuation);
        }
        Object obj = c14111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14111.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutex = this.mutex;
                    c14111.L$0 = mutex;
                    c14111.label = 1;
                    if (mutex.lock(null, c14111) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        instant2 = (Instant) c14111.L$1;
                        mutex2 = (Mutex) c14111.L$0;
                        try {
                            try {
                                ResultKt.throwOnFailure(obj);
                                rawResponse = (RawResponse) obj;
                                instantInvoke = instant2;
                            } catch (ModelError unused) {
                                instantInvoke = instant2;
                                rawResponse = null;
                            }
                            if (rawResponse != null && rawResponse.getStatus() == 200 && (deepSeekPriceTable = DeepSeekPriceTable.INSTANCE.parse$core(rawResponse.getBody())) != null) {
                                this.snapshot = TuplesKt.to(instantInvoke, deepSeekPriceTable);
                            }
                            pair2 = this.snapshot;
                            if (pair2 != null) {
                                first = pair2.getFirst();
                                durationOfHours = Duration.ofHours(24L);
                                Intrinsics.checkNotNullExpressionValue(durationOfHours, "ofHours(...)");
                                if (!prices$lambda$5$recent(instantInvoke, first, durationOfHours)) {
                                    pair2 = null;
                                }
                                if (pair2 != null) {
                                    second = pair2.getSecond();
                                    mutex = mutex2;
                                } else {
                                    mutex = mutex2;
                                    second = null;
                                }
                            } else {
                                mutex = mutex2;
                                second = null;
                            }
                            mutex.unlock(null);
                            return second;
                        } catch (Throwable th) {
                            th = th;
                            mutex2.unlock(null);
                            throw th;
                        }
                    }
                    Mutex mutex3 = (Mutex) c14111.L$0;
                    ResultKt.throwOnFailure(obj);
                    mutex = mutex3;
                }
                if (pair != null) {
                    Instant first2 = pair.getFirst();
                    Duration durationOfHours2 = Duration.ofHours(1L);
                    Intrinsics.checkNotNullExpressionValue(durationOfHours2, "ofHours(...)");
                    if (!prices$lambda$5$recent(instantInvoke, first2, durationOfHours2)) {
                        pair = null;
                    }
                    if (pair != null) {
                        second = pair.getSecond();
                    }
                    mutex.unlock(null);
                    return second;
                }
                if (instant != null) {
                    Duration durationOfMinutes = Duration.ofMinutes(1L);
                    Intrinsics.checkNotNullExpressionValue(durationOfMinutes, "ofMinutes(...)");
                    if (prices$lambda$5$recent(instantInvoke, instant, durationOfMinutes)) {
                        mutex2 = mutex;
                    }
                    pair2 = this.snapshot;
                    if (pair2 != null) {
                        first = pair2.getFirst();
                        durationOfHours = Duration.ofHours(24L);
                        Intrinsics.checkNotNullExpressionValue(durationOfHours, "ofHours(...)");
                        if (!prices$lambda$5$recent(instantInvoke, first, durationOfHours)) {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            second = pair2.getSecond();
                            mutex = mutex2;
                        } else {
                            mutex = mutex2;
                            second = null;
                        }
                    } else {
                        mutex = mutex2;
                        second = null;
                    }
                    mutex.unlock(null);
                    return second;
                }
                HttpSupport httpSupport = HttpSupport.INSTANCE;
                OkHttpClient okHttpClient = this.http;
                Request requestBuild = new Request.Builder().url(PRICE_URL).build();
                c14111.L$0 = mutex;
                c14111.L$1 = instantInvoke;
                c14111.label = 2;
                Object objExecute = httpSupport.execute(okHttpClient, requestBuild, c14111);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                instant2 = instantInvoke;
                mutex2 = mutex;
                obj = objExecute;
                rawResponse = (RawResponse) obj;
                instantInvoke = instant2;
                if (rawResponse != null) {
                    this.snapshot = TuplesKt.to(instantInvoke, deepSeekPriceTable);
                }
                pair2 = this.snapshot;
                if (pair2 != null) {
                    first = pair2.getFirst();
                    durationOfHours = Duration.ofHours(24L);
                    Intrinsics.checkNotNullExpressionValue(durationOfHours, "ofHours(...)");
                    if (!prices$lambda$5$recent(instantInvoke, first, durationOfHours)) {
                        pair2 = null;
                    }
                    if (pair2 != null) {
                        second = pair2.getSecond();
                        mutex = mutex2;
                    } else {
                        mutex = mutex2;
                        second = null;
                    }
                } else {
                    mutex = mutex2;
                    second = null;
                }
                mutex.unlock(null);
                return second;
            } catch (ModelError unused2) {
                mutex2 = mutex;
                instant2 = instantInvoke;
                instantInvoke = instant2;
                rawResponse = null;
            }
            instantInvoke = this.now.invoke();
            pair = this.snapshot;
            instant = this.attemptedAt;
            this.attemptedAt = instantInvoke;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    private static final boolean prices$lambda$5$recent(Instant instant, Instant instant2, Duration duration) {
        return !instant.isBefore(instant2) && instant.isBefore(instant2.plus((TemporalAmount) duration));
    }
}
