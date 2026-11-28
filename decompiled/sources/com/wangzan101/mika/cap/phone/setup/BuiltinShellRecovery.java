package com.wangzan101.mika.cap.phone.setup;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.os.UserManager;
import android.provider.Settings;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.chat.ui.DrawerStylesKt;
import com.wangzan101.mika.core.device.shell.A11yLoss;
import com.wangzan101.mika.core.device.shell.A11yLossRecord;
import com.wangzan101.mika.core.device.shell.A11yObservation;
import com.wangzan101.mika.core.device.shell.A11yStartCheck;
import com.wangzan101.mika.core.device.shell.AccessibilityList;
import com.wangzan101.mika.core.device.shell.AccessibilityRepair;
import com.wangzan101.mika.core.device.shell.BootRestore;
import com.wangzan101.mika.core.device.shell.BuiltinShellControl;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import com.wangzan101.mika.core.device.shell.PermissionCommands;
import com.wangzan101.mika.core.device.shell.PermissionResult;
import com.wangzan101.mika.core.device.shell.RecoveryCapability;
import com.wangzan101.mika.core.device.shell.RecoveryConsent;
import com.wangzan101.mika.core.device.shell.RecoveryOutcome;
import com.wangzan101.mika.core.device.shell.RecoveryPermissions;
import com.wangzan101.mika.core.device.shell.RestoreOutcome;
import com.wangzan101.mika.core.device.shell.ShellCommandRunner;
import com.wangzan101.mika.core.device.shell.ShellTransport;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.RecoverySettings;
import com.wangzan101.mika.task.TaskService;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: BuiltinShellRecovery.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001c\u001a\u00020\u0011H\u0002J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0082@¢\u0006\u0002\u0010!J\u0006\u0010\"\u001a\u00020#J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020*0%H\u0002J\u000e\u0010.\u001a\u00020#H\u0086@¢\u0006\u0002\u0010/J\u0010\u00100\u001a\u0004\u0018\u000101H\u0086@¢\u0006\u0002\u0010/R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \r*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR!\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0017\u001a\u0004\b&\u0010'R!\u0010)\u001a\b\u0012\u0004\u0012\u00020*0%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0017\u001a\u0004\b+\u0010'¨\u00063"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/BuiltinShellRecovery;", "", "context", "Landroid/content/Context;", "runner", "Lcom/wangzan101/mika/core/device/shell/ShellCommandRunner;", "settings", "Lcom/wangzan101/mika/settings/RecoverySettings;", "control", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellControl;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/core/device/shell/ShellCommandRunner;Lcom/wangzan101/mika/settings/RecoverySettings;Lcom/wangzan101/mika/core/device/shell/BuiltinShellControl;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "scope", "Lkotlinx/coroutines/CoroutineScope;", "started", "", "permissions", "Lcom/wangzan101/mika/core/device/shell/RecoveryPermissions;", "getPermissions", "()Lcom/wangzan101/mika/core/device/shell/RecoveryPermissions;", "permissions$delegate", "Lkotlin/Lazy;", "accessibilityRepair", "Lcom/wangzan101/mika/core/device/shell/AccessibilityRepair;", "getAccessibilityRepair", "()Lcom/wangzan101/mika/core/device/shell/AccessibilityRepair;", "canWriteSecure", "restartDirectly", "Lcom/wangzan101/mika/core/device/shell/PermissionResult;", "gapMs", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", RootControl.KEY_START, "", "userUnlocked", "Lkotlinx/coroutines/flow/StateFlow;", "getUserUnlocked", "()Lkotlinx/coroutines/flow/StateFlow;", "userUnlocked$delegate", "accessibility", "Lcom/wangzan101/mika/core/device/shell/A11yObservation;", "getAccessibility", "accessibility$delegate", "serviceObservations", "unpair", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreAfterBoot", "Lcom/wangzan101/mika/core/device/shell/RestoreOutcome;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BuiltinShellRecovery {

    @Deprecated
    public static final long BOOT_BUDGET_MS = 50000;

    /* JADX INFO: renamed from: accessibility$delegate, reason: from kotlin metadata */
    private final Lazy accessibility;
    private final AccessibilityRepair accessibilityRepair;
    private final Context app;
    private final BuiltinShellControl control;

    /* JADX INFO: renamed from: permissions$delegate, reason: from kotlin metadata */
    private final Lazy permissions;
    private final ShellCommandRunner runner;
    private final CoroutineScope scope;
    private final RecoverySettings settings;
    private boolean started;

    /* JADX INFO: renamed from: userUnlocked$delegate, reason: from kotlin metadata */
    private final Lazy userUnlocked;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BootRestore.Gate.values().length];
            try {
                iArr[BootRestore.Gate.Skip.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BootRestore.Gate.PermissionMissing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BootRestore.Gate.Act.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$restoreAfterBoot$1, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery", f = "BuiltinShellRecovery.kt", i = {}, l = {208}, m = "restoreAfterBoot", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellRecovery.this.restoreAfterBoot(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$unpair$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery", f = "BuiltinShellRecovery.kt", i = {0}, l = {184, 189}, m = "unpair", n = {"a11yApplied"}, s = {"Z$0"})
    static final class C09801 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C09801(Continuation<? super C09801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellRecovery.this.unpair(this);
        }
    }

    public BuiltinShellRecovery(Context context, ShellCommandRunner runner, RecoverySettings settings, BuiltinShellControl control) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(runner, "runner");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(control, "control");
        this.runner = runner;
        this.settings = settings;
        this.control = control;
        this.app = context.getApplicationContext();
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        this.permissions = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellRecovery.permissions_delegate$lambda$2(this.f$0);
            }
        });
        this.accessibilityRepair = new AccessibilityRepair(new BuiltinShellRecovery$accessibilityRepair$1(this, null), new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellRecovery.accessibilityRepair$lambda$3(this.f$0);
            }
        }, new BuiltinShellRecovery$accessibilityRepair$3(this), null, new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BuiltinShellRecovery.accessibilityRepair$lambda$4(this.f$0));
            }
        }, 8, null);
        this.userUnlocked = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellRecovery.userUnlocked_delegate$lambda$7(this.f$0);
            }
        });
        this.accessibility = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.serviceObservations();
            }
        });
    }

    public final RecoveryPermissions getPermissions() {
        return (RecoveryPermissions) this.permissions.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecoveryPermissions permissions_delegate$lambda$2(final BuiltinShellRecovery builtinShellRecovery) {
        Function0 function0 = new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellRecovery.permissions_delegate$lambda$2$lambda$1(this.f$0);
            }
        };
        RecoverySettings recoverySettings = builtinShellRecovery.settings;
        String packageName = builtinShellRecovery.app.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return new RecoveryPermissions(function0, recoverySettings, packageName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShellCommandRunner permissions_delegate$lambda$2$lambda$1(BuiltinShellRecovery builtinShellRecovery) {
        ShellCommandRunner shellCommandRunner = builtinShellRecovery.runner;
        if (Intrinsics.areEqual(builtinShellRecovery.control.getStatus().getValue(), BuiltinShellStatus.Running.INSTANCE) || builtinShellRecovery.control.getPaired()) {
            return shellCommandRunner;
        }
        return null;
    }

    public final AccessibilityRepair getAccessibilityRepair() {
        return this.accessibilityRepair;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecoveryConsent accessibilityRepair$lambda$3(BuiltinShellRecovery builtinShellRecovery) {
        return builtinShellRecovery.settings.getConsent().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean accessibilityRepair$lambda$4(BuiltinShellRecovery builtinShellRecovery) {
        FeatureFlags.Companion companion = FeatureFlags.INSTANCE;
        Context app = builtinShellRecovery.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return !companion.get(app).quitRequested();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canWriteSecure() {
        return this.app.checkSelfPermission(PermissionCommands.WRITE_SECURE_SETTINGS) == 0;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$restartDirectly$2, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/device/shell/PermissionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$restartDirectly$2", f = "BuiltinShellRecovery.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PermissionResult>, Object> {
        final /* synthetic */ long $gapMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$gapMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellRecovery.this.new AnonymousClass2(this.$gapMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PermissionResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ContentResolver contentResolver = BuiltinShellRecovery.this.app.getContentResolver();
                    PermissionCommands permissionCommands = PermissionCommands.INSTANCE;
                    String packageName = BuiltinShellRecovery.this.app.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    String strAccessibilityService = permissionCommands.accessibilityService(packageName);
                    String strInvokeSuspend$read = invokeSuspend$read(contentResolver);
                    if (AccessibilityList.INSTANCE.contains(strInvokeSuspend$read, strAccessibilityService)) {
                        invokeSuspend$write(contentResolver, AccessibilityList.INSTANCE.without(strInvokeSuspend$read, strAccessibilityService));
                        this.label = 1;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass1(this.$gapMs, strAccessibilityService, contentResolver, strInvokeSuspend$read, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        invokeSuspend$write(contentResolver, AccessibilityList.INSTANCE.with(strInvokeSuspend$read, strAccessibilityService));
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return PermissionResult.Done.INSTANCE;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                String message = e2.getMessage();
                if (message == null) {
                    message = e2.getClass().getSimpleName();
                }
                Intrinsics.checkNotNull(message);
                return new PermissionResult.Failed(message);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invokeSuspend$read(ContentResolver contentResolver) {
            return Settings.Secure.getString(contentResolver, "enabled_accessibility_services");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$write(ContentResolver contentResolver, String str) {
            String str2 = str;
            Settings.Secure.putString(contentResolver, "enabled_accessibility_services", str2.length() == 0 ? null : str2);
            Settings.Secure.putInt(contentResolver, "accessibility_enabled", (str2.length() == 0 ? 1 : 0) ^ 1);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$restartDirectly$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$restartDirectly$2$1", f = "BuiltinShellRecovery.kt", i = {0}, l = {TaskService.REQUEST_CLOSE_KEPT}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ContentResolver $cr;
            final /* synthetic */ String $current;
            final /* synthetic */ long $gapMs;
            final /* synthetic */ String $me;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(long j, String str, ContentResolver contentResolver, String str2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$gapMs = j;
                this.$me = str;
                this.$cr = contentResolver;
                this.$current = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$gapMs, this.$me, this.$cr, this.$current, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Exception {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = (CoroutineScope) this.L$0;
                    this.label = 1;
                    if (DelayKt.delay(this.$gapMs, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                try {
                    AnonymousClass2.invokeSuspend$write(this.$cr, AccessibilityList.INSTANCE.with(AnonymousClass2.invokeSuspend$read(this.$cr), this.$me));
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    String str = this.$current;
                    ContentResolver contentResolver = this.$cr;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        if (str == null) {
                            str = "";
                        }
                        AnonymousClass2.invokeSuspend$write(contentResolver, str);
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    throw e;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object restartDirectly(long j, Continuation<? super PermissionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(j, null), continuation);
    }

    public final synchronized void start() {
        if (this.started) {
            return;
        }
        this.started = true;
        FeatureFlags.Companion companion = FeatureFlags.INSTANCE;
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        final Flow<Boolean> flowQuitChanges = companion.get(app).quitChanges();
        Flow<Boolean> flow = new Flow<Boolean>() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$start$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = flowQuitChanges.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$start$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$start$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$start$$inlined$map$1$2", f = "BuiltinShellRecovery.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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
                        Boolean boolBoxBoolean = Boxing.boxBoolean(!((Boolean) obj).booleanValue());
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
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
        };
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C09781(flow, null), 3, null);
        StateFlow<A11yObservation> accessibility = getAccessibility();
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C09792(accessibility.getValue(), this.settings.getAccessibilitySeen(), accessibility, this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass3(accessibility, this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass4(accessibility, flow, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$start$1", f = "BuiltinShellRecovery.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
    static final class C09781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow<Boolean> $active;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09781(Flow<Boolean> flow, Continuation<? super C09781> continuation) {
            super(2, continuation);
            this.$active = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellRecovery.this.new C09781(this.$active, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuiltinShellRecovery.this.getPermissions().applyWhenRunning(BuiltinShellRecovery.this.control.getStatus(), this.$active, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$start$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$start$2", f = "BuiltinShellRecovery.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
    static final class C09792 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ A11yObservation $initial;
        final /* synthetic */ boolean $seen;
        final /* synthetic */ StateFlow<A11yObservation> $service;
        int label;
        final /* synthetic */ BuiltinShellRecovery this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09792(A11yObservation a11yObservation, boolean z, StateFlow<A11yObservation> stateFlow, BuiltinShellRecovery builtinShellRecovery, Continuation<? super C09792> continuation) {
            super(2, continuation);
            this.$initial = a11yObservation;
            this.$seen = z;
            this.$service = stateFlow;
            this.this$0 = builtinShellRecovery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09792(this.$initial, this.$seen, this.$service, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09792) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = TimeoutKt.withTimeoutOrNull(5000L, new BuiltinShellRecovery$start$2$connected$1(this.$service, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            A11yLoss a11yLossLoss = A11yStartCheck.INSTANCE.loss(this.$initial, obj != null, this.$seen);
            if (a11yLossLoss != null) {
                this.this$0.settings.recordA11yLoss(new A11yLossRecord(a11yLossLoss, System.currentTimeMillis()));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$start$3, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$start$3", f = "BuiltinShellRecovery.kt", i = {}, l = {DrawerStylesKt.MENU_OUT_MS}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StateFlow<A11yObservation> $service;
        int label;
        final /* synthetic */ BuiltinShellRecovery this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(StateFlow<A11yObservation> stateFlow, BuiltinShellRecovery builtinShellRecovery, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$service = stateFlow;
            this.this$0 = builtinShellRecovery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$service, this.this$0, continuation);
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
                StateFlow<A11yObservation> stateFlow = this.$service;
                final BuiltinShellRecovery builtinShellRecovery = this.this$0;
                this.label = 1;
                if (stateFlow.collect(new FlowCollector() { // from class: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery.start.3.1
                    public final Object emit(A11yObservation a11yObservation, Continuation<? super Unit> continuation) {
                        if (a11yObservation.getConnected()) {
                            builtinShellRecovery.settings.setAccessibilitySeen(true);
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((A11yObservation) obj2, (Continuation<? super Unit>) continuation);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$start$4, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$start$4", f = "BuiltinShellRecovery.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow<Boolean> $active;
        final /* synthetic */ StateFlow<A11yObservation> $service;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(StateFlow<A11yObservation> stateFlow, Flow<Boolean> flow, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$service = stateFlow;
            this.$active = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellRecovery.this.new AnonymousClass4(this.$service, this.$active, continuation);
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
                this.label = 1;
                if (BuiltinShellRecovery.this.getAccessibilityRepair().watch(this.$service, BuiltinShellRecovery.this.control.getStatus(), BuiltinShellRecovery.this.getUserUnlocked(), this.$active, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final StateFlow<Boolean> getUserUnlocked() {
        return (StateFlow) this.userUnlocked.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean userUnlocked_delegate$lambda$7$read(BuiltinShellRecovery builtinShellRecovery) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            UserManager userManager = (UserManager) builtinShellRecovery.app.getSystemService(UserManager.class);
            objM9749constructorimpl = Result.m9749constructorimpl(userManager != null ? Boolean.valueOf(userManager.isUserUnlocked()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return !Intrinsics.areEqual(Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl, (Object) false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StateFlow userUnlocked_delegate$lambda$7(BuiltinShellRecovery builtinShellRecovery) {
        return FlowKt.stateIn(FlowKt.callbackFlow(new BuiltinShellRecovery$userUnlocked$2$1(builtinShellRecovery, null)), builtinShellRecovery.scope, SharingStarted.INSTANCE.getEagerly(), Boolean.valueOf(userUnlocked_delegate$lambda$7$read(builtinShellRecovery)));
    }

    public final StateFlow<A11yObservation> getAccessibility() {
        return (StateFlow) this.accessibility.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StateFlow<A11yObservation> serviceObservations() {
        ContentResolver contentResolver = this.app.getContentResolver();
        PermissionCommands permissionCommands = PermissionCommands.INSTANCE;
        String packageName = this.app.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        String strAccessibilityService = permissionCommands.accessibilityService(packageName);
        return FlowKt.stateIn(FlowKt.combine(FlowKt.callbackFlow(new BuiltinShellRecovery$serviceObservations$listChanges$1(contentResolver, null)), ScreenAccessibility.INSTANCE.getInstance(), new C09771(contentResolver, strAccessibilityService, null)), this.scope, SharingStarted.INSTANCE.getEagerly(), new A11yObservation(serviceObservations$enabled(contentResolver, strAccessibilityService), ScreenAccessibility.INSTANCE.getInstance().getValue() != null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean serviceObservations$enabled(ContentResolver contentResolver, String str) {
        return AccessibilityList.INSTANCE.contains(Settings.Secure.getString(contentResolver, "enabled_accessibility_services"), str);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$serviceObservations$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/device/shell/A11yObservation;", "<unused var>", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$serviceObservations$1", f = "BuiltinShellRecovery.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09771 extends SuspendLambda implements Function3<Unit, ScreenAccessibility, Continuation<? super A11yObservation>, Object> {
        final /* synthetic */ ContentResolver $cr;
        final /* synthetic */ String $me;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09771(ContentResolver contentResolver, String str, Continuation<? super C09771> continuation) {
            super(3, continuation);
            this.$cr = contentResolver;
            this.$me = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Unit unit, ScreenAccessibility screenAccessibility, Continuation<? super A11yObservation> continuation) {
            C09771 c09771 = new C09771(this.$cr, this.$me, continuation);
            c09771.L$0 = screenAccessibility;
            return c09771.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new A11yObservation(BuiltinShellRecovery.serviceObservations$enabled(this.$cr, this.$me), ((ScreenAccessibility) this.L$0) != null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object unpair(Continuation<? super Unit> continuation) throws Throwable {
        C09801 c09801;
        boolean zIsApplied;
        Unit unit;
        if (continuation instanceof C09801) {
            c09801 = (C09801) continuation;
            if ((c09801.label & Integer.MIN_VALUE) != 0) {
                c09801.label -= Integer.MIN_VALUE;
            } else {
                c09801 = new C09801(continuation);
            }
        } else {
            c09801 = new C09801(continuation);
        }
        Object objRevokeAll = c09801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09801.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRevokeAll);
            zIsApplied = this.settings.getConsent().getValue().isApplied(RecoveryCapability.Accessibility);
            RecoveryPermissions permissions = getPermissions();
            c09801.Z$0 = zIsApplied;
            c09801.label = 1;
            objRevokeAll = permissions.revokeAll(c09801);
            if (objRevokeAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                zIsApplied = c09801.Z$0;
                ResultKt.throwOnFailure(objRevokeAll);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objRevokeAll);
            }
            return Unit.INSTANCE;
        }
        if (!Intrinsics.areEqual((PermissionResult) objRevokeAll, PermissionResult.Done.INSTANCE) && zIsApplied) {
            try {
                Result.Companion companion = Result.INSTANCE;
                BuiltinShellRecovery builtinShellRecovery = this;
                ScreenAccessibility value = ScreenAccessibility.INSTANCE.getInstance().getValue();
                if (value != null) {
                    value.disableSelf();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m9749constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        }
        BuiltinShellControl builtinShellControl = this.control;
        c09801.label = 2;
        if (builtinShellControl.unpair(c09801) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object restoreAfterBoot(Continuation<? super RestoreOutcome> continuation) {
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
        Object objWithTimeoutOrNull = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            if (this.control.getPaired() && !this.control.getRootStart() && !this.control.getShizukuStart() && this.control.getTransport() != ShellTransport.Shizuku) {
                int i2 = WhenMappings.$EnumSwitchMapping$0[BootRestore.INSTANCE.gate(Build.VERSION.SDK_INT, this.settings.getConsent().getValue(), this.app.checkSelfPermission(PermissionCommands.WRITE_SECURE_SETTINGS) == 0).ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        RestoreOutcome restoreOutcome = RestoreOutcome.PermissionMissing;
                        this.settings.recordRestore(restoreOutcome);
                        return restoreOutcome;
                    }
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ContentResolver contentResolver = this.app.getContentResolver();
                    DeveloperSettings developerSettings = DeveloperSettings.INSTANCE;
                    Intrinsics.checkNotNull(contentResolver);
                    if (!developerSettings.turnOnWirelessDebugging(contentResolver) || !DeveloperSettings.INSTANCE.wirelessDebugging(contentResolver)) {
                        RestoreOutcome restoreOutcome2 = RestoreOutcome.SettingUnavailable;
                        this.settings.recordRestore(restoreOutcome2);
                        return restoreOutcome2;
                    }
                    BuiltinShellRecovery$restoreAfterBoot$outcome$1 builtinShellRecovery$restoreAfterBoot$outcome$1 = new BuiltinShellRecovery$restoreAfterBoot$outcome$1(this, contentResolver, null);
                    anonymousClass1.label = 1;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(BOOT_BUDGET_MS, builtinShellRecovery$restoreAfterBoot$outcome$1, anonymousClass1);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return null;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objWithTimeoutOrNull);
        RecoveryOutcome recoveryOutcome = (RecoveryOutcome) objWithTimeoutOrNull;
        RestoreOutcome restoreOutcome3 = (recoveryOutcome == null || !recoveryOutcome.getRecovered()) ? RestoreOutcome.NotRecovered : RestoreOutcome.Restored;
        this.settings.recordRestore(restoreOutcome3);
        return restoreOutcome3;
    }

    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/BuiltinShellRecovery$Companion;", "", "<init>", "()V", "BOOT_BUDGET_MS", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
