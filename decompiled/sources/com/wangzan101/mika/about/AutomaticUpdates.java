package com.wangzan101.mika.about;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.wangzan101.mika.cap.web.cdp.DesktopProfile;
import com.wangzan101.mika.pocket.PocketGuardManager;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: AutomaticUpdates.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0015J\u001c\u0010\u001e\u001a\u00020\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0011H\u0086@¢\u0006\u0002\u0010!J\u0010\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0#H\u0002J\f\u0010%\u001a\u00020\u000f*\u00020&H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/about/AutomaticUpdates;", "", "context", "Landroid/content/Context;", "updater", "Lcom/wangzan101/mika/about/ApkUpdater;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/about/ApkUpdater;)V", "connectivity", "Landroid/net/ConnectivityManager;", "kotlin.jvm.PlatformType", "prefs", "Landroid/content/SharedPreferences;", "_enabled", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", PocketGuardManager.ENABLED, "Lkotlinx/coroutines/flow/StateFlow;", "getEnabled", "()Lkotlinx/coroutines/flow/StateFlow;", "_ready", "Lcom/wangzan101/mika/about/ReleaseInfo;", "ready", "getReady", "dismissedUrl", "", "setEnabled", "", "dismiss", "release", "watch", "updates", "Lcom/wangzan101/mika/about/UpdateState;", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wifiNetworks", "Lkotlinx/coroutines/flow/Flow;", "Landroid/net/Network;", "isPhysicalWifi", "Landroid/net/NetworkCapabilities;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AutomaticUpdates {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> _enabled;
    private final MutableStateFlow<ReleaseInfo> _ready;
    private final ConnectivityManager connectivity;
    private String dismissedUrl;
    private final StateFlow<Boolean> enabled;
    private final SharedPreferences prefs;
    private final StateFlow<ReleaseInfo> ready;
    private final ApkUpdater updater;

    public AutomaticUpdates(Context context, ApkUpdater updater) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(updater, "updater");
        this.updater = updater;
        this.connectivity = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        SharedPreferences sharedPreferences = context.getSharedPreferences("automatic-updates", 0);
        this.prefs = sharedPreferences;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(sharedPreferences.getBoolean(PocketGuardManager.ENABLED, false)));
        this._enabled = MutableStateFlow;
        this.enabled = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<ReleaseInfo> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._ready = MutableStateFlow2;
        this.ready = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public final StateFlow<Boolean> getEnabled() {
        return this.enabled;
    }

    public final StateFlow<ReleaseInfo> getReady() {
        return this.ready;
    }

    public final void setEnabled(boolean enabled) {
        this.prefs.edit().putBoolean(PocketGuardManager.ENABLED, enabled).apply();
        this._enabled.setValue(Boolean.valueOf(enabled));
        if (enabled) {
            return;
        }
        this._ready.setValue(null);
    }

    public final void dismiss(ReleaseInfo release) {
        Intrinsics.checkNotNullParameter(release, "release");
        this.dismissedUrl = release.getApkUrl();
        ReleaseInfo value = this._ready.getValue();
        if (Intrinsics.areEqual(value != null ? value.getApkUrl() : null, this.dismissedUrl)) {
            this._ready.setValue(null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.AutomaticUpdates$watch$2, reason: invalid class name */
    /* JADX INFO: compiled from: AutomaticUpdates.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/wangzan101/mika/about/ReleaseInfo;", "Landroid/net/Network;", "on", "", "state", "Lcom/wangzan101/mika/about/UpdateState;", "wifi"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.about.AutomaticUpdates$watch$2", f = "AutomaticUpdates.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function4<Boolean, UpdateState, Network, Continuation<? super Pair<? extends ReleaseInfo, ? extends Network>>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ boolean Z$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, UpdateState updateState, Network network, Continuation<? super Pair<? extends ReleaseInfo, ? extends Network>> continuation) {
            return invoke(bool.booleanValue(), updateState, network, (Continuation<? super Pair<ReleaseInfo, ? extends Network>>) continuation);
        }

        public final Object invoke(boolean z, UpdateState updateState, Network network, Continuation<? super Pair<ReleaseInfo, ? extends Network>> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.Z$0 = z;
            anonymousClass2.L$0 = updateState;
            anonymousClass2.L$1 = network;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z = this.Z$0;
            UpdateState updateState = (UpdateState) this.L$0;
            Network network = (Network) this.L$1;
            ReleaseInfo update = updateState.getUpdate();
            if (update == null || !z || update.getApkUrl() == null) {
                update = null;
            }
            return TuplesKt.to(update, network);
        }
    }

    public final Object watch(StateFlow<UpdateState> stateFlow, Continuation<? super Unit> continuation) {
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.distinctUntilChanged(FlowKt.combine(this.enabled, stateFlow, wifiNetworks(), new AnonymousClass2(null))), new AnonymousClass3(null), continuation);
        return objCollectLatest == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.AutomaticUpdates$watch$3, reason: invalid class name */
    /* JADX INFO: compiled from: AutomaticUpdates.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "Lcom/wangzan101/mika/about/ReleaseInfo;", "Landroid/net/Network;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.about.AutomaticUpdates$watch$3", f = "AutomaticUpdates.kt", i = {0, 1, 2}, l = {50, 53, 58}, m = "invokeSuspend", n = {"release", "release", "release"}, s = {"L$0", "L$0", "L$0"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<Pair<? extends ReleaseInfo, ? extends Network>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.wangzan101.mika.about.AutomaticUpdates$watch$3$WhenMappings */
        /* JADX INFO: compiled from: AutomaticUpdates.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DownloadPhase.values().length];
                try {
                    iArr[DownloadPhase.Ready.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DownloadPhase.Downloading.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DownloadPhase.Paused.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DownloadPhase.Idle.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[DownloadPhase.Failed.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = AutomaticUpdates.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends ReleaseInfo, ? extends Network> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<ReleaseInfo, ? extends Network>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<ReleaseInfo, ? extends Network> pair, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00c4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:44:0x00d3 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:54:0x00f1 A[RETURN] */
        /* JADX WARN: Type inference failed for: r1v0, types: [com.wangzan101.mika.about.ReleaseInfo, int] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00ef -> B:38:0x00a8). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 323
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.about.AutomaticUpdates.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.about.AutomaticUpdates$watch$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: AutomaticUpdates.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.about.AutomaticUpdates$watch$3$1", f = "AutomaticUpdates.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ReleaseInfo $release;
            final /* synthetic */ Network $wifi;
            int label;
            final /* synthetic */ AutomaticUpdates this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AutomaticUpdates automaticUpdates, ReleaseInfo releaseInfo, Network network, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = automaticUpdates;
                this.$release = releaseInfo;
                this.$wifi = network;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$release, this.$wifi, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.updater.download(this.$release, this.$wifi);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.about.AutomaticUpdates$watch$3$2, reason: invalid class name */
        /* JADX INFO: compiled from: AutomaticUpdates.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/about/DownloadPhase;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.about.AutomaticUpdates$watch$3$2", f = "AutomaticUpdates.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DownloadPhase>, Object> {
            final /* synthetic */ ReleaseInfo $release;
            int label;
            final /* synthetic */ AutomaticUpdates this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(AutomaticUpdates automaticUpdates, ReleaseInfo releaseInfo, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = automaticUpdates;
                this.$release = releaseInfo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$release, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DownloadPhase> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.this$0.updater.state(this.$release).getPhase();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.AutomaticUpdates$wifiNetworks$1, reason: invalid class name */
    /* JADX INFO: compiled from: AutomaticUpdates.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Landroid/net/Network;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.about.AutomaticUpdates$wifiNetworks$1", f = "AutomaticUpdates.kt", i = {}, l = {DesktopProfile.WINDOW_CHROME_PX}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super Network>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = AutomaticUpdates.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Network> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.wangzan101.mika.about.AutomaticUpdates$wifiNetworks$1$callback$1] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = (ProducerScope) this.L$0;
                final AutomaticUpdates automaticUpdates = AutomaticUpdates.this;
                final ?? r1 = new ConnectivityManager.NetworkCallback() { // from class: com.wangzan101.mika.about.AutomaticUpdates$wifiNetworks$1$callback$1
                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
                        Intrinsics.checkNotNullParameter(network, "network");
                        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
                        ProducerScope<Network> producerScope2 = producerScope;
                        if (!automaticUpdates.isPhysicalWifi(capabilities)) {
                            network = null;
                        }
                        producerScope2.mo11252trySendJP2dKIU(network);
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onLost(Network network) {
                        Intrinsics.checkNotNullParameter(network, "network");
                        producerScope.mo11252trySendJP2dKIU(AutomaticUpdates.AnonymousClass1.invokeSuspend$activeWifi(automaticUpdates));
                    }
                };
                AutomaticUpdates.this.connectivity.registerDefaultNetworkCallback((ConnectivityManager.NetworkCallback) r1);
                producerScope.mo11252trySendJP2dKIU(invokeSuspend$activeWifi(AutomaticUpdates.this));
                final AutomaticUpdates automaticUpdates2 = AutomaticUpdates.this;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.wangzan101.mika.about.AutomaticUpdates$wifiNetworks$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AutomaticUpdates.AnonymousClass1.invokeSuspend$lambda$1(automaticUpdates2, r1);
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
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Network invokeSuspend$activeWifi(AutomaticUpdates automaticUpdates) {
            NetworkCapabilities networkCapabilities;
            Network activeNetwork = automaticUpdates.connectivity.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = automaticUpdates.connectivity.getNetworkCapabilities(activeNetwork)) == null || !automaticUpdates.isPhysicalWifi(networkCapabilities)) {
                return null;
            }
            return activeNetwork;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(AutomaticUpdates automaticUpdates, AutomaticUpdates$wifiNetworks$1$callback$1 automaticUpdates$wifiNetworks$1$callback$1) {
            automaticUpdates.connectivity.unregisterNetworkCallback(automaticUpdates$wifiNetworks$1$callback$1);
            return Unit.INSTANCE;
        }
    }

    private final Flow<Network> wifiNetworks() {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new AnonymousClass1(null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPhysicalWifi(NetworkCapabilities networkCapabilities) {
        return networkCapabilities.hasTransport(1) && networkCapabilities.hasCapability(15);
    }
}
