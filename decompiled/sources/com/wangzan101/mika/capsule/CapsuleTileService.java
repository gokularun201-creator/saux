package com.wangzan101.mika.capsule;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.task.TaskService;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: CapsuleTileService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\rH\u0002J \u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleTileService;", "Landroid/service/quicksettings/TileService;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", MainScreenWatch.KEY_LISTENING, "Lkotlinx/coroutines/Job;", "flags", "Lcom/wangzan101/mika/settings/FeatureFlags;", "getFlags", "()Lcom/wangzan101/mika/settings/FeatureFlags;", "onStartListening", "", "onStopListening", "onDestroy", "onClick", "toggle", "refresh", "mode", "Lcom/wangzan101/mika/capsule/CapsuleMode;", "quit", "", "ready", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleTileService extends TileService {
    private Job listening;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: CapsuleTileService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CapsuleTileAction.values().length];
            try {
                iArr[CapsuleTileAction.TurnOff.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CapsuleTileAction.TurnOn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CapsuleTileAction.OpenApp.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FeatureFlags getFlags() {
        return FeatureFlags.INSTANCE.get(this);
    }

    @Override // android.service.quicksettings.TileService
    public void onStartListening() {
        super.onStartListening();
        Job job = this.listening;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.listening = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleTileService$onStartListening$1, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleTileService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleTileService$onStartListening$1", f = "CapsuleTileService.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CapsuleTileService.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleTileService$onStartListening$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: CapsuleTileService.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\n"}, d2 = {"<anonymous>", "Lkotlin/Triple;", "Lcom/wangzan101/mika/capsule/CapsuleMode;", "", "mode", "quit", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleTileService$onStartListening$1$1", f = "CapsuleTileService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01881 extends SuspendLambda implements Function4<CapsuleMode, Boolean, ScreenAccessibility, Continuation<? super Triple<? extends CapsuleMode, ? extends Boolean, ? extends Boolean>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            /* synthetic */ boolean Z$0;
            int label;

            C01881(Continuation<? super C01881> continuation) {
                super(4, continuation);
            }

            public final Object invoke(CapsuleMode capsuleMode, boolean z, ScreenAccessibility screenAccessibility, Continuation<? super Triple<? extends CapsuleMode, Boolean, Boolean>> continuation) {
                C01881 c01881 = new C01881(continuation);
                c01881.L$0 = capsuleMode;
                c01881.Z$0 = z;
                c01881.L$1 = screenAccessibility;
                return c01881.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Object invoke(CapsuleMode capsuleMode, Boolean bool, ScreenAccessibility screenAccessibility, Continuation<? super Triple<? extends CapsuleMode, ? extends Boolean, ? extends Boolean>> continuation) {
                return invoke(capsuleMode, bool.booleanValue(), screenAccessibility, (Continuation<? super Triple<? extends CapsuleMode, Boolean, Boolean>>) continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new Triple((CapsuleMode) this.L$0, Boxing.boxBoolean(this.Z$0), Boxing.boxBoolean(((ScreenAccessibility) this.L$1) != null));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowCombine = FlowKt.combine(CapsuleTileService.this.getFlags().capsuleModeChanges(), CapsuleTileService.this.getFlags().quitChanges(), ScreenAccessibility.INSTANCE.getInstance(), new C01881(null));
                final CapsuleTileService capsuleTileService = CapsuleTileService.this;
                this.label = 1;
                if (flowCombine.collect(new FlowCollector() { // from class: com.wangzan101.mika.capsule.CapsuleTileService.onStartListening.1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Triple<? extends CapsuleMode, Boolean, Boolean>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Triple<? extends CapsuleMode, Boolean, Boolean> triple, Continuation<? super Unit> continuation) {
                        capsuleTileService.refresh(triple.component1(), triple.component2().booleanValue(), triple.component3().booleanValue());
                        return Unit.INSTANCE;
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
    }

    @Override // android.service.quicksettings.TileService
    public void onStopListening() {
        Job job = this.listening;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.listening = null;
        super.onStopListening();
    }

    @Override // android.service.quicksettings.TileService, android.app.Service
    public void onDestroy() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        super.onDestroy();
    }

    @Override // android.service.quicksettings.TileService
    public void onClick() {
        super.onClick();
        if (isLocked()) {
            unlockAndRun(new Runnable() { // from class: com.wangzan101.mika.capsule.CapsuleTileService$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.toggle();
                }
            });
        } else {
            toggle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggle() {
        int i = WhenMappings.$EnumSwitchMapping$0[CapsuleTilePolicy.INSTANCE.action(getFlags().capsuleMode(), ScreenAccessibility.INSTANCE.getInstance().getValue() != null, getFlags().quitRequested()).ordinal()];
        if (i == 1 || i == 2) {
            getFlags().toggleCapsule();
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            CapsuleTileService capsuleTileService = this;
            Toast.makeText(capsuleTileService, UiTextKt.tr(R.string.capsule_tile_setup, new Object[0]), 1).show();
            Intent intentOpenAppIntent$app_release$default = TaskService.Companion.openAppIntent$app_release$default(TaskService.INSTANCE, capsuleTileService, null, 2, null);
            if (Build.VERSION.SDK_INT >= 34) {
                startActivityAndCollapse(PendingIntent.getActivity(capsuleTileService, 7410, intentOpenAppIntent$app_release$default, 201326592));
            } else {
                startActivityAndCollapse(intentOpenAppIntent$app_release$default);
            }
        }
        refresh(getFlags().capsuleMode(), getFlags().quitRequested(), ScreenAccessibility.INSTANCE.getInstance().getValue() != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refresh(CapsuleMode mode, boolean quit, boolean ready) {
        int i;
        Tile qsTile = getQsTile();
        if (qsTile == null) {
            return;
        }
        qsTile.setLabel(UiTextKt.tr(R.string.capsule_tile_label, new Object[0]));
        qsTile.setIcon(Icon.createWithResource(this, R.drawable.ic_notification));
        qsTile.setState((mode == CapsuleMode.Off || quit || !ready) ? 1 : 2);
        if (mode == CapsuleMode.Off) {
            i = R.string.capsule_mode_off;
        } else if (quit || !ready) {
            i = R.string.capsule_tile_setup;
        } else {
            i = mode == CapsuleMode.DuringTasks ? R.string.capsule_mode_tasks : R.string.capsule_mode_always;
        }
        qsTile.setSubtitle(UiTextKt.tr(i, new Object[0]));
        qsTile.updateTile();
    }

    /* JADX INFO: compiled from: CapsuleTileService.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\t¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleTileService$Companion;", "", "<init>", "()V", "component", "Landroid/content/ComponentName;", "context", "Landroid/content/Context;", "isAvailable", "", "setAvailable", "", "available", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final ComponentName component(Context context) {
            return new ComponentName(context, (Class<?>) CapsuleTileService.class);
        }

        public final boolean isAvailable(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return context.getPackageManager().getComponentEnabledSetting(component(context)) == 1;
        }

        public final void setAvailable(Context context, boolean available) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.getPackageManager().setComponentEnabledSetting(component(context), available ? 1 : 2, 1);
            if (available) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Companion companion2 = this;
                    TileService.requestListeningState(context, component(context));
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }
}
