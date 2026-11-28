package com.wangzan101.mika.cap.phone.setup;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.cap.phone.a11y.SystemPickers;
import com.wangzan101.mika.core.device.shell.BuiltinShellControl;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import com.wangzan101.mika.core.device.shell.PairingAttempt;
import com.wangzan101.mika.core.device.shell.PairingDiscovery;
import com.wangzan101.mika.core.device.shell.PairingScreen;
import com.wangzan101.mika.core.device.shell.PairingScreenReading;
import com.wangzan101.mika.core.device.shell.PhoneSetupFlow;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: PairingCodeReader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\tH\u0002J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/PairingCodeReader;", "", "<init>", "()V", "SETTLE_MS", "", "MAX_NODES", "", "TAG", "", "run", "", "context", "Landroid/content/Context;", "control", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellControl;", "coordinator", "Lcom/wangzan101/mika/cap/phone/setup/PairingCoordinator;", "(Landroid/content/Context;Lcom/wangzan101/mika/core/device/shell/BuiltinShellControl;Lcom/wangzan101/mika/cap/phone/setup/PairingCoordinator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readings", "", "Lcom/wangzan101/mika/core/device/shell/PairingScreenReading;", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "settings", "texts", "root", "Landroid/view/accessibility/AccessibilityNodeInfo;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PairingCodeReader {
    public static final int $stable = 0;
    public static final PairingCodeReader INSTANCE = new PairingCodeReader();
    private static final int MAX_NODES = 400;
    private static final long SETTLE_MS = 300;
    private static final String TAG = "MikaPairing";

    private PairingCodeReader() {
    }

    public final Object run(Context context, BuiltinShellControl builtinShellControl, PairingCoordinator pairingCoordinator, Continuation<? super Unit> continuation) {
        SystemPickers systemPickers = SystemPickers.INSTANCE;
        PackageManager packageManager = context.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        String str = systemPickers.settingsPackage(packageManager);
        if (str == null) {
            Log.w("MikaPairing", "no system settings app found; not reading the code");
            return Unit.INSTANCE;
        }
        Object objCollectLatest = FlowKt.collectLatest(ScreenAccessibility.INSTANCE.getInstance(), new AnonymousClass2(str, builtinShellControl, pairingCoordinator, new Ref.ObjectRef(), new LinkedHashSet(), null), continuation);
        return objCollectLatest == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.PairingCodeReader$run$2, reason: invalid class name */
    /* JADX INFO: compiled from: PairingCodeReader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.PairingCodeReader$run$2", f = "PairingCodeReader.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<ScreenAccessibility, Continuation<? super Unit>, Object> {
        final /* synthetic */ BuiltinShellControl $control;
        final /* synthetic */ PairingCoordinator $coordinator;
        final /* synthetic */ Ref.ObjectRef<String> $last;
        final /* synthetic */ String $settings;
        final /* synthetic */ Set<String> $tried;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, BuiltinShellControl builtinShellControl, PairingCoordinator pairingCoordinator, Ref.ObjectRef<String> objectRef, Set<String> set, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$settings = str;
            this.$control = builtinShellControl;
            this.$coordinator = pairingCoordinator;
            this.$last = objectRef;
            this.$tried = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$settings, this.$control, this.$coordinator, this.$last, this.$tried, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ScreenAccessibility screenAccessibility, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(screenAccessibility, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScreenAccessibility screenAccessibility = (ScreenAccessibility) this.L$0;
                if (screenAccessibility == null) {
                    Log.i("MikaPairing", "accessibility not running; the code goes through the notification");
                    return Unit.INSTANCE;
                }
                Log.i("MikaPairing", "reading the pairing window of " + this.$settings);
                final Flow<AccessibilityEvent> flowEventsFor = screenAccessibility.eventsFor(0);
                final String str = this.$settings;
                final Flow<AccessibilityEvent> flow = new Flow<AccessibilityEvent>() { // from class: com.wangzan101.mika.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ String $settings$inlined;
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$filter$1$2", f = "PairingCodeReader.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.$this_unsafeFlow = flowCollector;
                            this.$settings$inlined = str;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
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
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = anonymousClass1.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                CharSequence packageName = ((AccessibilityEvent) obj).getPackageName();
                                if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, this.$settings$inlined)) {
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super AccessibilityEvent> flowCollector, Continuation continuation) {
                        Object objCollect = flowEventsFor.collect(new AnonymousClass2(flowCollector, str), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (FlowKt.conflate(FlowKt.onStart(new Flow<Unit>() { // from class: com.wangzan101.mika.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$map$1

                    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.PairingCodeReader$run$2$invokeSuspend$$inlined$map$1$2", f = "PairingCodeReader.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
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
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = anonymousClass1.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                Unit unit = Unit.INSTANCE;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                        Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                }, new AnonymousClass3(null))).collect(new AnonymousClass4(this.$control, this.$coordinator, screenAccessibility, this.$settings, this.$last, this.$tried), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.PairingCodeReader$run$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: PairingCodeReader.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.PairingCodeReader$run$2$3", f = "PairingCodeReader.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;

            AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (((FlowCollector) this.L$0).emit(Unit.INSTANCE, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.PairingCodeReader$run$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: PairingCodeReader.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4<T> implements FlowCollector {
            final /* synthetic */ BuiltinShellControl $control;
            final /* synthetic */ PairingCoordinator $coordinator;
            final /* synthetic */ Ref.ObjectRef<String> $last;
            final /* synthetic */ ScreenAccessibility $service;
            final /* synthetic */ String $settings;
            final /* synthetic */ Set<String> $tried;

            AnonymousClass4(BuiltinShellControl builtinShellControl, PairingCoordinator pairingCoordinator, ScreenAccessibility screenAccessibility, String str, Ref.ObjectRef<String> objectRef, Set<String> set) {
                this.$control = builtinShellControl;
                this.$coordinator = pairingCoordinator;
                this.$service = screenAccessibility;
                this.$settings = str;
                this.$last = objectRef;
                this.$tried = set;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((Unit) obj, (Continuation<? super Unit>) continuation);
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v9, types: [T, java.lang.Object, java.lang.String] */
            public final Object emit(Unit unit, Continuation<? super Unit> continuation) throws IOException {
                PairingCodeReader$run$2$4$emit$1 pairingCodeReader$run$2$4$emit$1;
                PairingAttempt pairingAttempt;
                Integer port;
                if (continuation instanceof PairingCodeReader$run$2$4$emit$1) {
                    pairingCodeReader$run$2$4$emit$1 = (PairingCodeReader$run$2$4$emit$1) continuation;
                    if ((pairingCodeReader$run$2$4$emit$1.label & Integer.MIN_VALUE) != 0) {
                        pairingCodeReader$run$2$4$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        pairingCodeReader$run$2$4$emit$1 = new PairingCodeReader$run$2$4$emit$1(this, continuation);
                    }
                } else {
                    pairingCodeReader$run$2$4$emit$1 = new PairingCodeReader$run$2$4$emit$1(this, continuation);
                }
                Object obj = pairingCodeReader$run$2$4$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = pairingCodeReader$run$2$4$emit$1.label;
                boolean z = true;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    pairingCodeReader$run$2$4$emit$1.label = 1;
                    if (DelayKt.delay(300L, pairingCodeReader$run$2$4$emit$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                boolean z2 = this.$control.getPairingDiscovery().getValue() instanceof PairingDiscovery.Found;
                BuiltinShellStatus builtinShellStatusEffectiveStatus = PhoneSetupFlow.INSTANCE.effectiveStatus(this.$control.getStatus().getValue(), this.$coordinator.getRepairing().getValue().booleanValue());
                List list = PairingCodeReader.INSTANCE.readings(this.$service, this.$settings);
                int size = list.size();
                List list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it = list2.iterator();
                    do {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                    } while (((PairingScreenReading) it.next()).getCode() == null);
                } else {
                    z = false;
                    break;
                }
                Iterator<T> it2 = list2.iterator();
                do {
                    pairingAttempt = null;
                    if (!it2.hasNext()) {
                        port = null;
                        break;
                    }
                    port = ((PairingScreenReading) it2.next()).getPort();
                } while (port == null);
                ?? r3 = (T) (size + " window(s), code " + z + ", port " + port + ", port found " + z2 + ", status " + builtinShellStatusEffectiveStatus);
                if (!Intrinsics.areEqual((Object) r3, this.$last.element)) {
                    Log.i("MikaPairing", "saw " + ((String) r3));
                    this.$last.element = r3;
                }
                Set<String> set = this.$tried;
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext()) {
                    PairingAttempt pairingAttemptAttempt = PairingScreen.INSTANCE.attempt((PairingScreenReading) it3.next(), z2, builtinShellStatusEffectiveStatus, set);
                    if (pairingAttemptAttempt != null) {
                        pairingAttempt = pairingAttemptAttempt;
                        break;
                    }
                }
                if (pairingAttempt == null) {
                    return Unit.INSTANCE;
                }
                Log.i("MikaPairing", "read a code from the screen; pairing");
                this.$tried.add(pairingAttempt.getCode());
                PairingCoordinator pairingCoordinator = this.$coordinator;
                String code = pairingAttempt.getCode();
                Integer port2 = pairingAttempt.getPort();
                pairingCodeReader$run$2$4$emit$1.label = 2;
                if (pairingCoordinator.pair(code, port2, pairingCodeReader$run$2$4$emit$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<PairingScreenReading> readings(ScreenAccessibility service, String settings) throws IOException {
        Object objM9749constructorimpl;
        List<AccessibilityWindowInfo> listWindowsOn = service.windowsOn(0);
        ArrayList arrayList = new ArrayList();
        for (AccessibilityWindowInfo accessibilityWindowInfo : listWindowsOn) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(accessibilityWindowInfo.getRoot());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            PairingScreenReading pairingScreenReading = null;
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) objM9749constructorimpl;
            if (accessibilityNodeInfo != null) {
                CharSequence packageName = accessibilityNodeInfo.getPackageName();
                if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, settings)) {
                    pairingScreenReading = PairingScreen.INSTANCE.read(INSTANCE.texts(accessibilityNodeInfo));
                }
            }
            if (pairingScreenReading != null) {
                arrayList.add(pairingScreenReading);
            }
        }
        return arrayList;
    }

    private final List<String> texts(AccessibilityNodeInfo root) {
        String string;
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque(CollectionsKt.listOf(root));
        int i = 0;
        while (!arrayDeque.isEmpty()) {
            int i2 = i + 1;
            if (i >= 400) {
                break;
            }
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) arrayDeque.removeFirst();
            CharSequence text = accessibilityNodeInfo.getText();
            if (text != null && (string = text.toString()) != null) {
                if (StringsKt.isBlank(string)) {
                    string = null;
                }
                if (string != null) {
                    arrayList.add(string);
                }
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i3);
                if (child != null) {
                    arrayDeque.add(child);
                }
            }
            i = i2;
        }
        return arrayList;
    }
}
