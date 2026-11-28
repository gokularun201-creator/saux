package com.wangzan101.mika.cap.phone.setup;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.cap.phone.shell.HelperHub;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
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

/* JADX INFO: compiled from: UsbStartScript.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/UsbStartScript;", "", "context", "Landroid/content/Context;", "hub", "Lcom/wangzan101/mika/cap/phone/shell/HelperHub;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/cap/phone/shell/HelperHub;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "scope", "Lkotlinx/coroutines/CoroutineScope;", "started", "", "file", "Ljava/io/File;", "command", "", RootControl.KEY_START, "", "refresh", "write", "connected", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsbStartScript {

    @Deprecated
    public static final String TAG = "MikaUsbStart";
    private final Context app;
    private final HelperHub hub;
    private final CoroutineScope scope;
    private boolean started;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public UsbStartScript(Context context, HelperHub hub) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.hub = hub;
        this.app = context.getApplicationContext();
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    }

    private final File file() {
        File externalFilesDir = this.app.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            return new File(externalFilesDir, HelperHandoff.USB_SCRIPT);
        }
        return null;
    }

    public final String command() {
        String absolutePath;
        HelperHandoff helperHandoff = HelperHandoff.INSTANCE;
        File file = file();
        if (file == null || (absolutePath = file.getAbsolutePath()) == null) {
            absolutePath = "/storage/emulated/0/Android/data/" + this.app.getPackageName() + "/files/usb-start.sh";
        }
        return helperHandoff.usbCommand(absolutePath);
    }

    public final synchronized void start() {
        if (this.started) {
            return;
        }
        this.started = true;
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C09841(null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.UsbStartScript$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UsbStartScript.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.UsbStartScript$start$1", f = "UsbStartScript.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
    static final class C09841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C09841(Continuation<? super C09841> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UsbStartScript.this.new C09841(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09841) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<Boolean> flowUsbScriptWrites = HelperHandoff.INSTANCE.usbScriptWrites(UsbStartScript.this.hub.getShell(), UsbStartScript.this.hub.getNonceResets());
                final UsbStartScript usbStartScript = UsbStartScript.this;
                this.label = 1;
                if (flowUsbScriptWrites.collect(new FlowCollector() { // from class: com.wangzan101.mika.cap.phone.setup.UsbStartScript.start.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        usbStartScript.write(z);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.UsbStartScript$refresh$1, reason: invalid class name */
    /* JADX INFO: compiled from: UsbStartScript.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.UsbStartScript$refresh$1", f = "UsbStartScript.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UsbStartScript.this.new AnonymousClass1(continuation);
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
            UsbStartScript usbStartScript = UsbStartScript.this;
            usbStartScript.write(usbStartScript.hub.getShell().getValue() != null);
            return Unit.INSTANCE;
        }
    }

    public final void refresh() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void write(boolean connected) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        File file = file();
        if (file == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            UsbStartScript usbStartScript = this;
            HelperHandoff helperHandoff = HelperHandoff.INSTANCE;
            String sourceDir = this.app.getApplicationInfo().sourceDir;
            Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
            String packageName = this.app.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            int iMyUid = Process.myUid();
            Function0<String> function0 = new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.UsbStartScript$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UsbStartScript.write$lambda$2$lambda$1(this.f$0);
                }
            };
            UsbStartScript$write$text$1$2 usbStartScript$write$text$1$2 = new UsbStartScript$write$text$1$2(this.hub);
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            objM9749constructorimpl = Result.m9749constructorimpl(helperHandoff.usbFile(connected, sourceDir, packageName, iMyUid, function0, usbStartScript$write$text$1$2, absolutePath));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w(TAG, "cannot build " + file.getName(), thM9752exceptionOrNullimpl);
            return;
        }
        String str = (String) objM9749constructorimpl;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            UsbStartScript usbStartScript2 = this;
            File file2 = new File(file.getParentFile(), file.getName() + ".tmp");
            FilesKt.writeText$default(file2, str, null, 2, null);
            if (!file2.renameTo(file)) {
                file.delete();
                if (!file2.renameTo(file)) {
                    throw new IllegalStateException("rename failed".toString());
                }
            }
            objM9749constructorimpl2 = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
        if (thM9752exceptionOrNullimpl2 != null) {
            Log.w(TAG, "cannot write " + file.getName(), thM9752exceptionOrNullimpl2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String write$lambda$2$lambda$1(UsbStartScript usbStartScript) {
        Context app = usbStartScript.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return UsbStartScriptKt.ownCertPin(app);
    }

    /* JADX INFO: compiled from: UsbStartScript.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/UsbStartScript$Companion;", "", "<init>", "()V", "TAG", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
