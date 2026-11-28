package com.wangzan101.mika.cap.phone.shell.adb;

import android.content.Context;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.wangzan101.mika.core.device.adb.AdbServiceFinder;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: NsdAdbServiceFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u0014J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/adb/NsdAdbServiceFinder;", "Lcom/wangzan101/mika/core/device/adb/AdbServiceFinder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "nsd", "Landroid/net/nsd/NsdManager;", "kotlin.jvm.PlatformType", "findPorts", "", "", "serviceType", "", "timeoutMs", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolve", "info", "Landroid/net/nsd/NsdServiceInfo;", "(Landroid/net/nsd/NsdServiceInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLocal", "", "host", "Ljava/net/InetAddress;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NsdAdbServiceFinder implements AdbServiceFinder {

    @Deprecated
    public static final long RESOLVE_MS = 1500;

    @Deprecated
    public static final long SETTLE_MS = 400;
    private final NsdManager nsd;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.shell.adb.NsdAdbServiceFinder$findPorts$1, reason: invalid class name */
    /* JADX INFO: compiled from: NsdAdbServiceFinder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.shell.adb.NsdAdbServiceFinder", f = "NsdAdbServiceFinder.kt", i = {0, 0}, l = {33}, m = "findPorts", n = {ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "ports"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NsdAdbServiceFinder.this.findPorts(null, 0L, this);
        }
    }

    public NsdAdbServiceFinder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.nsd = (NsdManager) context.getApplicationContext().getSystemService(NsdManager.class);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.wangzan101.mika.core.device.adb.AdbServiceFinder
    public Object findPorts(String str, long j, Continuation<? super List<Integer>> continuation) {
        AnonymousClass1 anonymousClass1;
        Throwable th;
        NsdManager.DiscoveryListener discoveryListener;
        LinkedHashSet linkedHashSet;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objWithTimeoutOrNull = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            final Channel channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
            NsdManager.DiscoveryListener discoveryListener2 = new NsdManager.DiscoveryListener() { // from class: com.wangzan101.mika.cap.phone.shell.adb.NsdAdbServiceFinder$findPorts$listener$1
                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public void onDiscoveryStarted(String serviceType) {
                    Intrinsics.checkNotNullParameter(serviceType, "serviceType");
                }

                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public void onDiscoveryStopped(String serviceType) {
                    Intrinsics.checkNotNullParameter(serviceType, "serviceType");
                }

                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public void onServiceLost(NsdServiceInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                }

                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public void onStopDiscoveryFailed(String serviceType, int errorCode) {
                    Intrinsics.checkNotNullParameter(serviceType, "serviceType");
                }

                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public void onServiceFound(NsdServiceInfo info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    channelChannel$default.mo11252trySendJP2dKIU(info);
                }

                @Override // android.net.nsd.NsdManager.DiscoveryListener
                public void onStartDiscoveryFailed(String serviceType, int errorCode) {
                    Intrinsics.checkNotNullParameter(serviceType, "serviceType");
                    SendChannel.DefaultImpls.close$default(channelChannel$default, null, 1, null);
                }
            };
            this.nsd.discoverServices(str, 1, discoveryListener2);
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                AnonymousClass2 anonymousClass3 = new AnonymousClass2(j, this, channelChannel$default, linkedHashSet2, null);
                anonymousClass2.L$0 = discoveryListener2;
                anonymousClass2.L$1 = linkedHashSet2;
                anonymousClass2.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, anonymousClass3, anonymousClass2);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                discoveryListener = discoveryListener2;
                linkedHashSet = linkedHashSet2;
            } catch (Throwable th2) {
                th = th2;
                discoveryListener = discoveryListener2;
                Result.Companion companion = Result.INSTANCE;
                this.nsd.stopServiceDiscovery(discoveryListener);
                Result.m9749constructorimpl(Unit.INSTANCE);
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            linkedHashSet = (LinkedHashSet) anonymousClass2.L$1;
            discoveryListener = (NsdAdbServiceFinder$findPorts$listener$1) anonymousClass2.L$0;
            try {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            } catch (Throwable th3) {
                th = th3;
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    this.nsd.stopServiceDiscovery(discoveryListener);
                    Result.m9749constructorimpl(Unit.INSTANCE);
                    throw th;
                } catch (Throwable th4) {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th4));
                    throw th;
                }
            }
        }
        try {
            Result.Companion companion4 = Result.INSTANCE;
            NsdAdbServiceFinder nsdAdbServiceFinder = this;
            this.nsd.stopServiceDiscovery(discoveryListener);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th5) {
            Result.Companion companion5 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th5));
        }
        return CollectionsKt.toList(linkedHashSet);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.shell.adb.NsdAdbServiceFinder$findPorts$2, reason: invalid class name */
    /* JADX INFO: compiled from: NsdAdbServiceFinder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.shell.adb.NsdAdbServiceFinder$findPorts$2", f = "NsdAdbServiceFinder.kt", i = {0, 1}, l = {36, 39}, m = "invokeSuspend", n = {"settleUntil", "settleUntil"}, s = {"L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LinkedHashSet<Integer> $ports;
        final /* synthetic */ Channel<NsdServiceInfo> $services;
        final /* synthetic */ long $timeoutMs;
        Object L$0;
        int label;
        final /* synthetic */ NsdAdbServiceFinder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, NsdAdbServiceFinder nsdAdbServiceFinder, Channel<NsdServiceInfo> channel, LinkedHashSet<Integer> linkedHashSet, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$timeoutMs = j;
            this.this$0 = nsdAdbServiceFinder;
            this.$services = channel;
            this.$ports = linkedHashSet;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$timeoutMs, this.this$0, this.$services, this.$ports, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x003f  */
        /* JADX WARN: Code duplicated, block: B:15:0x0063 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x0064  */
        /* JADX WARN: Code duplicated, block: B:20:0x006c  */
        /* JADX WARN: Code duplicated, block: B:22:0x007b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x0080  */
        /* JADX WARN: Code duplicated, block: B:27:0x0097  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0079 -> B:23:0x007c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2b
                if (r1 == r5) goto L23
                if (r1 != r4) goto L1b
                java.lang.Object r1 = r11.L$0
                kotlin.jvm.internal.Ref$LongRef r1 = (kotlin.jvm.internal.Ref.LongRef) r1
                kotlin.ResultKt.throwOnFailure(r12)
                goto L7c
            L1b:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L23:
                java.lang.Object r1 = r11.L$0
                kotlin.jvm.internal.Ref$LongRef r1 = (kotlin.jvm.internal.Ref.LongRef) r1
                kotlin.ResultKt.throwOnFailure(r12)
                goto L67
            L2b:
                kotlin.ResultKt.throwOnFailure(r12)
                kotlin.jvm.internal.Ref$LongRef r12 = new kotlin.jvm.internal.Ref$LongRef
                r12.<init>()
                r12.element = r2
            L35:
                long r6 = java.lang.System.currentTimeMillis()
                long r8 = r12.element
                int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r1 >= 0) goto La2
                long r6 = r12.element
                long r8 = java.lang.System.currentTimeMillis()
                long r6 = r6 - r8
                long r8 = r11.$timeoutMs
                long r6 = kotlin.ranges.RangesKt.coerceAtMost(r6, r8)
                com.wangzan101.mika.cap.phone.shell.adb.NsdAdbServiceFinder$findPorts$2$info$1 r1 = new com.wangzan101.mika.cap.phone.shell.adb.NsdAdbServiceFinder$findPorts$2$info$1
                kotlinx.coroutines.channels.Channel<android.net.nsd.NsdServiceInfo> r8 = r11.$services
                r9 = 0
                r1.<init>(r8, r9)
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                r8 = r11
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r11.L$0 = r12
                r11.label = r5
                java.lang.Object r1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r6, r1, r8)
                if (r1 != r0) goto L64
                return r0
            L64:
                r10 = r1
                r1 = r12
                r12 = r10
            L67:
                android.net.nsd.NsdServiceInfo r12 = (android.net.nsd.NsdServiceInfo) r12
                if (r12 != 0) goto L6c
                goto La2
            L6c:
                com.wangzan101.mika.cap.phone.shell.adb.NsdAdbServiceFinder r6 = r11.this$0
                r7 = r11
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r11.L$0 = r1
                r11.label = r4
                java.lang.Object r12 = com.wangzan101.mika.cap.phone.shell.adb.NsdAdbServiceFinder.access$resolve(r6, r12, r7)
                if (r12 != r0) goto L7c
                return r0
            L7c:
                java.lang.Integer r12 = (java.lang.Integer) r12
                if (r12 == 0) goto La0
                java.util.LinkedHashSet<java.lang.Integer> r6 = r11.$ports
                java.lang.Number r12 = (java.lang.Number) r12
                int r12 = r12.intValue()
                java.lang.Integer r12 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r12)
                java.util.Collection r6 = (java.util.Collection) r6
                r6.add(r12)
                long r6 = r1.element
                int r12 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                if (r12 != 0) goto La0
                long r6 = java.lang.System.currentTimeMillis()
                r8 = 400(0x190, double:1.976E-321)
                long r6 = r6 + r8
                r1.element = r6
            La0:
                r12 = r1
                goto L35
            La2:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.shell.adb.NsdAdbServiceFinder.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object resolve(NsdServiceInfo nsdServiceInfo, Continuation<? super Integer> continuation) {
        final Channel channelChannel$default = ChannelKt.Channel$default(1, null, null, 6, null);
        this.nsd.resolveService(nsdServiceInfo, new NsdManager.ResolveListener() { // from class: com.wangzan101.mika.cap.phone.shell.adb.NsdAdbServiceFinder.resolve.2
            @Override // android.net.nsd.NsdManager.ResolveListener
            public void onResolveFailed(NsdServiceInfo info, int errorCode) {
                Intrinsics.checkNotNullParameter(info, "info");
                channelChannel$default.mo11252trySendJP2dKIU(null);
            }

            @Override // android.net.nsd.NsdManager.ResolveListener
            public void onServiceResolved(NsdServiceInfo info) {
                Intrinsics.checkNotNullParameter(info, "info");
                Channel<Integer> channel = channelChannel$default;
                Integer numValueOf = Integer.valueOf(info.getPort());
                NsdAdbServiceFinder nsdAdbServiceFinder = this;
                numValueOf.intValue();
                if (!nsdAdbServiceFinder.isLocal(info.getHost())) {
                    numValueOf = null;
                }
                channel.mo11252trySendJP2dKIU(numValueOf);
            }
        });
        return TimeoutKt.withTimeoutOrNull(1500L, new AnonymousClass3(channelChannel$default, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.shell.adb.NsdAdbServiceFinder$resolve$3, reason: invalid class name */
    /* JADX INFO: compiled from: NsdAdbServiceFinder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.shell.adb.NsdAdbServiceFinder$resolve$3", f = "NsdAdbServiceFinder.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        final /* synthetic */ Channel<Integer> $done;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Channel<Integer> channel, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$done = channel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$done, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$done.receive(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isLocal(InetAddress host) {
        Object objM9749constructorimpl;
        if (host == null) {
            return false;
        }
        boolean z = true;
        if (host.isLoopbackAddress()) {
            return true;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            NsdAdbServiceFinder nsdAdbServiceFinder = this;
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            Intrinsics.checkNotNullExpressionValue(networkInterfaces, "getNetworkInterfaces(...)");
            Iterator it = SequencesKt.asSequence(CollectionsKt.iterator(networkInterfaces)).iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Enumeration<InetAddress> inetAddresses = ((NetworkInterface) it.next()).getInetAddresses();
                Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
                Iterator it2 = SequencesKt.asSequence(CollectionsKt.iterator(inetAddresses)).iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual((InetAddress) it2.next(), host)) {
                        break loop0;
                    }
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    /* JADX INFO: compiled from: NsdAdbServiceFinder.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/adb/NsdAdbServiceFinder$Companion;", "", "<init>", "()V", "SETTLE_MS", "", "RESOLVE_MS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
