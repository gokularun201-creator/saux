package com.wangzan101.mika.cap.phone.shell;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.device.shell.HandoffDiagnostics;
import com.wangzan101.mika.core.device.shell.HandoffNonces;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.device.shell.HelperRestoreReport;
import com.wangzan101.mika.core.device.shell.NonceSlots;
import com.wangzan101.mika.core.device.shell.NonceStore;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.remote.RemoteOwnership;
import com.wangzan101.mika.settings.AuthorizedDeviceDirectory;
import com.wangzan101.mika.settings.DeviceDirectoryAuthorizationSnapshot;
import com.wangzan101.mika.settings.DeviceDirectoryStore;
import com.wangzan101.mika.shell.IMikaShell;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: HelperHub.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 U2\u00020\u0001:\u0002UVB'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u0019J\u0006\u0010#\u001a\u00020$J\u0018\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020(H\u0002J\u001d\u0010)\u001a\u00020*2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020*0,H\u0082\bJ \u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020\u00192\b\u0010/\u001a\u0004\u0018\u00010\u00192\u0006\u00100\u001a\u000201JJ\u00102\u001a\u00020*2\u0006\u0010.\u001a\u00020\u00192\b\u00103\u001a\u0004\u0018\u00010\u00192\b\u00104\u001a\u0004\u0018\u00010\u00192\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u0002012\u0006\u00109\u001a\u0002012\u0006\u0010:\u001a\u000201J\u000e\u0010;\u001a\u00020*2\u0006\u0010.\u001a\u00020\u0019J\u0006\u0010D\u001a\u00020\u0019J\u0006\u0010E\u001a\u00020\u0019J\u0006\u0010H\u001a\u00020IJ \u0010J\u001a\u00020*2\b\u0010K\u001a\u0004\u0018\u00010*2\u0006\u0010L\u001a\u0002012\u0006\u0010M\u001a\u000201J\u0010\u0010N\u001a\u0004\u0018\u00010\u00072\u0006\u0010O\u001a\u00020PJ\u0012\u0010Q\u001a\u00020I2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007J\u0018\u0010R\u001a\u00020*2\u0006\u0010L\u001a\u0002012\u0006\u0010S\u001a\u00020TH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u000b*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010>\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b@\u0010AR\u0017\u0010F\u001a\b\u0012\u0004\u0012\u0002010\u000f8F¢\u0006\u0006\u001a\u0004\bG\u0010\u0011¨\u0006W"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/HelperHub;", "", "context", "Landroid/content/Context;", "directoryStore", "Lcom/wangzan101/mika/settings/DeviceDirectoryStore;", "initialShell", "Lcom/wangzan101/mika/shell/IMikaShell;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/settings/DeviceDirectoryStore;Lcom/wangzan101/mika/shell/IMikaShell;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "_shell", "Lkotlinx/coroutines/flow/MutableStateFlow;", "shell", "Lkotlinx/coroutines/flow/StateFlow;", "getShell", "()Lkotlinx/coroutines/flow/StateFlow;", "_restores", "Lcom/wangzan101/mika/core/device/shell/HelperRestoreReport;", HelperHandoff.KEY_RESTORES, "getRestores", "handoffDiagnostics", "Lcom/wangzan101/mika/core/device/shell/HandoffDiagnostics;", "lastHandoffRejection", "", "getLastHandoffRejection", "()Ljava/lang/String;", "openDevtoolsSocket", "Landroid/os/ParcelFileDescriptor;", "endpoint", "deviceFilesLock", "deviceFilesSession", "detachScope", "Lkotlinx/coroutines/CoroutineScope;", "syncDeviceFiles", "", "syncDeviceFilesLocked", "sh", "snapshot", "Lcom/wangzan101/mika/settings/DeviceDirectoryAuthorizationSnapshot;", "deviceFileCall", "Landroid/os/Bundle;", "block", "Lkotlin/Function1;", "listFiles", "path", "afterName", "limit", "", "searchFiles", "name", "extension", "after", "", "before", "depth", "entries", "timeout", "openFile", HelperHandoff.KEY_TOKEN, "Landroid/os/Binder;", "nonces", "Lcom/wangzan101/mika/core/device/shell/HandoffNonces;", "getNonces", "()Lcom/wangzan101/mika/core/device/shell/HandoffNonces;", "nonces$delegate", "Lkotlin/Lazy;", "issueLaunchNonce", "usbNonce", "nonceResets", "getNonceResets", "forget", "", "offer", "extras", "callingUid", "callingPid", "attachShizuku", HelperHandoff.KEY_BINDER, "Landroid/os/IBinder;", "detachShizuku", "reject", "why", "Lcom/wangzan101/mika/core/device/shell/HelperHandoff$Reject;", "Companion", "PrefsNonceStore", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HelperHub {

    @Deprecated
    public static final String PREFS = "builtin_helper";

    @Deprecated
    public static final String TAG = "MikaHelperHub";
    private final MutableStateFlow<HelperRestoreReport> _restores;
    private final MutableStateFlow<IMikaShell> _shell;
    private final Context app;
    private final CoroutineScope detachScope;
    private final Object deviceFilesLock;
    private final String deviceFilesSession;
    private final DeviceDirectoryStore directoryStore;
    private final HandoffDiagnostics handoffDiagnostics;

    /* JADX INFO: renamed from: nonces$delegate, reason: from kotlin metadata */
    private final Lazy nonces;
    private final StateFlow<HelperRestoreReport> restores;
    private final StateFlow<IMikaShell> shell;
    private final Binder token;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public HelperHub(Context context, DeviceDirectoryStore directoryStore, IMikaShell iMikaShell) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(directoryStore, "directoryStore");
        this.directoryStore = directoryStore;
        this.app = context.getApplicationContext();
        MutableStateFlow<IMikaShell> MutableStateFlow = StateFlowKt.MutableStateFlow(iMikaShell);
        this._shell = MutableStateFlow;
        this.shell = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<HelperRestoreReport> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._restores = MutableStateFlow2;
        this.restores = FlowKt.asStateFlow(MutableStateFlow2);
        this.handoffDiagnostics = new HandoffDiagnostics();
        this.deviceFilesLock = new Object();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.deviceFilesSession = string;
        this.detachScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(CoroutineDispatcher.limitedParallelism$default(Dispatchers.getIO(), 1, null, 2, null)));
        this.token = new Binder();
        this.nonces = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.HelperHub$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HelperHub.nonces_delegate$lambda$12(this.f$0);
            }
        });
    }

    public /* synthetic */ HelperHub(Context context, DeviceDirectoryStore deviceDirectoryStore, IMikaShell iMikaShell, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? DeviceDirectoryStore.INSTANCE.get(context) : deviceDirectoryStore, (i & 4) != 0 ? null : iMikaShell);
    }

    public final StateFlow<IMikaShell> getShell() {
        return this.shell;
    }

    public final StateFlow<HelperRestoreReport> getRestores() {
        return this.restores;
    }

    public final String getLastHandoffRejection() {
        return this.handoffDiagnostics.getLastRejection();
    }

    public final ParcelFileDescriptor openDevtoolsSocket(String endpoint) throws IOException {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        IMikaShell value = this.shell.getValue();
        if (value == null) {
            throw new IOException("phone helper is not running");
        }
        return value.openDevtoolsSocket(endpoint);
    }

    public final boolean syncDeviceFiles() {
        boolean zSyncDeviceFilesLocked;
        synchronized (this.deviceFilesLock) {
            IMikaShell value = this.shell.getValue();
            zSyncDeviceFilesLocked = false;
            if (value == null) {
                HelperHub helperHub = this;
                this.directoryStore.clearSync();
            } else {
                try {
                    zSyncDeviceFilesLocked = syncDeviceFilesLocked(value, this.directoryStore.authorizationSnapshot());
                } catch (Exception unused) {
                    this.directoryStore.clearSync();
                }
            }
        }
        return zSyncDeviceFilesLocked;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ca  */
    private final boolean syncDeviceFilesLocked(IMikaShell sh, DeviceDirectoryAuthorizationSnapshot snapshot) {
        boolean z;
        try {
            String str = this.deviceFilesSession;
            long revision = snapshot.getRevision();
            List<AuthorizedDeviceDirectory> directories = snapshot.getDirectories();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(directories, 10));
            Iterator<T> it = directories.iterator();
            while (it.hasNext()) {
                arrayList.add(((AuthorizedDeviceDirectory) it.next()).getPath());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            List<AuthorizedDeviceDirectory> directories2 = snapshot.getDirectories();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(directories2, 10));
            Iterator<T> it2 = directories2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Boolean.valueOf(((AuthorizedDeviceDirectory) it2.next()).getIncludeSubdirectories()));
            }
            Bundle deviceFilePolicy = sh.setDeviceFilePolicy(1, str, revision, strArr, CollectionsKt.toBooleanArray(arrayList2));
            if (Intrinsics.areEqual(deviceFilePolicy != null ? deviceFilePolicy.getString(NotificationCompat.CATEGORY_STATUS) : null, "ok")) {
                z = true;
                if (deviceFilePolicy.getInt("protocol") != 1 || !Intrinsics.areEqual(deviceFilePolicy.getString("session"), this.deviceFilesSession) || deviceFilePolicy.getLong("revision", -1L) != snapshot.getRevision() || this.shell.getValue() != sh || !this.directoryStore.acknowledgeSynced(snapshot.getRevision())) {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!z) {
                this.directoryStore.clearSync();
            }
            return z;
        } catch (Exception unused) {
            this.directoryStore.clearSync();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006f A[Catch: all -> 0x009d, TryCatch #2 {all -> 0x009d, blocks: (B:5:0x0004, B:7:0x000e, B:9:0x001c, B:10:0x0022, B:12:0x0028, B:13:0x0035, B:14:0x003b, B:17:0x004b, B:19:0x0053, B:22:0x005a, B:26:0x0065, B:28:0x006f, B:29:0x0072, B:30:0x0084), top: B:44:0x0004, inners: #1 }] */
    private final Bundle deviceFileCall(Function1<? super IMikaShell, Bundle> block) {
        Bundle bundle;
        Long lValueOf;
        ParcelFileDescriptor parcelFileDescriptor;
        synchronized (this.deviceFilesLock) {
            try {
                IMikaShell value = this.shell.getValue();
                if (value == null) {
                    bundle = new Bundle();
                    bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
                } else {
                    try {
                        DeviceDirectoryAuthorizationSnapshot deviceDirectoryAuthorizationSnapshotAuthorizationSnapshot = this.directoryStore.authorizationSnapshot();
                        if (syncDeviceFilesLocked(value, deviceDirectoryAuthorizationSnapshotAuthorizationSnapshot)) {
                            Bundle bundleInvoke = block.invoke(value);
                            try {
                                lValueOf = Long.valueOf(this.directoryStore.authorizationSnapshot().getRevision());
                            } catch (Exception unused) {
                                lValueOf = null;
                            }
                            if (this.shell.getValue() == value) {
                                long revision = deviceDirectoryAuthorizationSnapshotAuthorizationSnapshot.getRevision();
                                if (lValueOf != null && lValueOf.longValue() == revision) {
                                    bundle = bundleInvoke;
                                } else {
                                    parcelFileDescriptor = (ParcelFileDescriptor) bundleInvoke.getParcelable("fd");
                                    if (parcelFileDescriptor != null) {
                                        parcelFileDescriptor.close();
                                    }
                                    this.directoryStore.clearSync();
                                    bundle = new Bundle();
                                    bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_changed");
                                }
                            } else {
                                parcelFileDescriptor = (ParcelFileDescriptor) bundleInvoke.getParcelable("fd");
                                if (parcelFileDescriptor != null) {
                                    parcelFileDescriptor.close();
                                }
                                this.directoryStore.clearSync();
                                bundle = new Bundle();
                                bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_changed");
                            }
                        } else {
                            bundle = new Bundle();
                            bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
                        }
                    } catch (Exception unused2) {
                        this.directoryStore.clearSync();
                        bundle = new Bundle();
                        bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
                    }
                }
                InlineMarker.finallyStart(1);
            } catch (Throwable th) {
                InlineMarker.finallyStart(1);
                InlineMarker.finallyEnd(1);
                throw th;
            }
        }
        InlineMarker.finallyEnd(1);
        return bundle;
    }

    private final HandoffNonces getNonces() {
        return (HandoffNonces) this.nonces.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HandoffNonces nonces_delegate$lambda$12(HelperHub helperHub) {
        Context app = helperHub.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return new HandoffNonces(new PrefsNonceStore(app), HelperHub$nonces$2$1.INSTANCE, HelperHub$nonces$2$2.INSTANCE, null, 8, null);
    }

    public final String issueLaunchNonce() {
        this.handoffDiagnostics.launchStarted();
        return getNonces().issueLaunch();
    }

    public final String usbNonce() {
        return getNonces().usbNonce();
    }

    public final StateFlow<Integer> getNonceResets() {
        return getNonces().getResets();
    }

    public final void forget() {
        getNonces().clear();
        this.handoffDiagnostics.clear();
        synchronized (this.deviceFilesLock) {
            this._shell.setValue(null);
            this.directoryStore.clearSync();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final synchronized Bundle offer(Bundle extras, int callingUid, int callingPid) {
        IBinder binder;
        Object objM9749constructorimpl;
        if (extras != null) {
            try {
                binder = extras.getBinder(HelperHandoff.KEY_BINDER);
            } catch (Throwable th) {
                throw th;
            }
        } else {
            binder = null;
        }
        HelperHandoff helperHandoff = HelperHandoff.INSTANCE;
        int i = extras != null ? extras.getInt(HelperHandoff.KEY_UID, -1) : -1;
        int i2 = extras != null ? extras.getInt(HelperHandoff.KEY_PID, -1) : -1;
        String string = extras != null ? extras.getString("apk") : null;
        String sourceDir = this.app.getApplicationInfo().sourceDir;
        Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
        HelperHandoff.Reject rejectCheck = helperHandoff.check(callingUid, callingPid, i, i2, string, sourceDir, binder != null);
        if (rejectCheck != null) {
            return reject(callingUid, rejectCheck);
        }
        HandoffNonces nonces = getNonces();
        String string2 = extras != null ? extras.getString(HelperHandoff.KEY_NONCE) : null;
        if (!nonces.matches(string2)) {
            return reject(callingUid, HelperHandoff.Reject.BadNonce);
        }
        Intrinsics.checkNotNull(binder);
        final IMikaShell iMikaShellAsInterface = IMikaShell.Stub.asInterface(binder);
        try {
            Result.Companion companion = Result.INSTANCE;
            HelperHub helperHub = this;
            objM9749constructorimpl = Result.m9749constructorimpl(iMikaShellAsInterface.identity());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        int[] iArr = (int[]) objM9749constructorimpl;
        if (iArr != null && iArr.length >= 2 && iArr[0] == callingUid && iArr[1] == callingPid) {
            String strAccept = nonces.accept(string2);
            if (strAccept == null) {
                return reject(callingUid, HelperHandoff.Reject.BadNonce);
            }
            try {
                binder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.wangzan101.mika.cap.phone.shell.HelperHub$$ExternalSyntheticLambda0
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        HelperHub.offer$lambda$17(this.f$0, iMikaShellAsInterface);
                    }
                }, 0);
                this.handoffDiagnostics.clear();
                synchronized (this.deviceFilesLock) {
                    this.directoryStore.clearSync();
                    this._shell.setValue(iMikaShellAsInterface);
                    Unit unit = Unit.INSTANCE;
                }
                if (extras != null && extras.containsKey(HelperHandoff.KEY_RESTORED_AT)) {
                    this._restores.setValue(new HelperRestoreReport(extras.getLong(HelperHandoff.KEY_RESTORED_AT), extras.getInt(HelperHandoff.KEY_RESTORES), extras.getLong(HelperHandoff.KEY_GAVE_UP_AT)));
                }
                Log.i(TAG, "helper pid " + callingPid + " handed off");
                Bundle bundle = new Bundle();
                bundle.putBoolean(HelperHandoff.KEY_ACCEPTED, true);
                bundle.putString(HelperHandoff.KEY_NEXT, strAccept);
                bundle.putBinder(HelperHandoff.KEY_TOKEN, this.token);
                return bundle;
            } catch (Exception unused) {
                return reject(callingUid, HelperHandoff.Reject.NoBinder);
            }
        }
        return reject(callingUid, HelperHandoff.Reject.BinderElsewhere);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void offer$lambda$17(HelperHub helperHub, IMikaShell iMikaShell) {
        synchronized (helperHub.deviceFilesLock) {
            if (helperHub._shell.compareAndSet(iMikaShell, null)) {
                helperHub.directoryStore.clearSync();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final synchronized IMikaShell attachShizuku(IBinder binder) {
        Object objM9749constructorimpl;
        String string;
        Intrinsics.checkNotNullParameter(binder, "binder");
        final IMikaShell iMikaShellAsInterface = IMikaShell.Stub.asInterface(binder);
        if (iMikaShellAsInterface == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            HelperHub helperHub = this;
            objM9749constructorimpl = Result.m9749constructorimpl(iMikaShellAsInterface.identity());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        int[] iArr = (int[]) objM9749constructorimpl;
        if (iArr != null && iArr.length >= 2) {
            int i = iArr[0];
            if (i == 2000 || i == 0) {
                try {
                    binder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.wangzan101.mika.cap.phone.shell.HelperHub$$ExternalSyntheticLambda1
                        @Override // android.os.IBinder.DeathRecipient
                        public final void binderDied() {
                            HelperHub.attachShizuku$lambda$22(this.f$0, iMikaShellAsInterface);
                        }
                    }, 0);
                    this.handoffDiagnostics.clear();
                    synchronized (this.deviceFilesLock) {
                        this.directoryStore.clearSync();
                        this._shell.setValue(iMikaShellAsInterface);
                        Unit unit = Unit.INSTANCE;
                    }
                    Log.i(TAG, "shizuku helper pid " + iArr[1] + " uid " + iArr[0] + " attached");
                    return iMikaShellAsInterface;
                } catch (Exception unused) {
                    return null;
                }
            }
        }
        if (iArr != null) {
            string = Arrays.toString(iArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        Log.w(TAG, "shizuku helper identity rejected: " + string);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachShizuku$lambda$22(HelperHub helperHub, IMikaShell iMikaShell) {
        synchronized (helperHub.deviceFilesLock) {
            if (helperHub._shell.compareAndSet(iMikaShell, null)) {
                helperHub.directoryStore.clearSync();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void detachShizuku$default(HelperHub helperHub, IMikaShell iMikaShell, int i, Object obj) {
        if ((i & 1) != 0) {
            iMikaShell = null;
        }
        helperHub.detachShizuku(iMikaShell);
    }

    public final void detachShizuku(IMikaShell shell) {
        IMikaShell value;
        synchronized (this.deviceFilesLock) {
            value = this._shell.getValue();
            if (shell == null || value == shell) {
                this._shell.setValue(null);
                this.directoryStore.clearSync();
            } else {
                value = null;
            }
        }
        if (value != null) {
            BuildersKt__Builders_commonKt.launch$default(this.detachScope, null, null, new AnonymousClass1(value, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.shell.HelperHub$detachShizuku$1, reason: invalid class name */
    /* JADX INFO: compiled from: HelperHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.shell.HelperHub$detachShizuku$1", f = "HelperHub.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ IMikaShell $target;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(IMikaShell iMikaShell, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$target = iMikaShell;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$target, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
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
            IMikaShell iMikaShell = this.$target;
            try {
                Result.Companion companion = Result.INSTANCE;
                iMikaShell.releaseAll();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    private final Bundle reject(int callingUid, HelperHandoff.Reject why) {
        this.handoffDiagnostics.reject(why, callingUid);
        Log.w(TAG, "helper handoff rejected: " + this.handoffDiagnostics.getLastRejection());
        Bundle bundle = new Bundle();
        bundle.putBoolean(HelperHandoff.KEY_ACCEPTED, false);
        bundle.putString(HelperHandoff.KEY_REASON, why.name());
        return bundle;
    }

    /* JADX INFO: compiled from: HelperHub.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/HelperHub$Companion;", "", "<init>", "()V", "TAG", "", "PREFS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: HelperHub.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/HelperHub$PrefsNonceStore;", "Lcom/wangzan101/mika/core/device/shell/NonceStore;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "load", "Lcom/wangzan101/mika/core/device/shell/NonceSlots;", "save", "", "slots", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class PrefsNonceStore implements NonceStore {
        private final SharedPreferences prefs;

        public PrefsNonceStore(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.prefs = context.getSharedPreferences(HelperHub.PREFS, 0);
        }

        @Override // com.wangzan101.mika.core.device.shell.NonceStore
        public NonceSlots load() {
            return new NonceSlots(this.prefs.getString("resume", null), this.prefs.getString("launch", null), this.prefs.getLong("launchAt", 0L), this.prefs.getString(RemoteOwnership.USB, null), this.prefs.getLong("usbAt", 0L));
        }

        @Override // com.wangzan101.mika.core.device.shell.NonceStore
        public void save(NonceSlots slots) {
            Intrinsics.checkNotNullParameter(slots, "slots");
            this.prefs.edit().putString("resume", slots.getResume()).putString("launch", slots.getLaunch()).putLong("launchAt", slots.getLaunchAt()).putString(RemoteOwnership.USB, slots.getUsb()).putLong("usbAt", slots.getUsbAt()).commit();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0076 A[Catch: all -> 0x009e, TryCatch #1 {all -> 0x009e, blocks: (B:4:0x0008, B:6:0x0012, B:8:0x0020, B:9:0x0026, B:11:0x002c, B:12:0x0039, B:13:0x0042, B:16:0x0052, B:18:0x005a, B:21:0x0061, B:25:0x006c, B:27:0x0076, B:28:0x0079, B:29:0x008b), top: B:37:0x0008, inners: #0 }] */
    public final Bundle listFiles(String path, String afterName, int limit) {
        Bundle bundle;
        Long lValueOf;
        ParcelFileDescriptor parcelFileDescriptor;
        Intrinsics.checkNotNullParameter(path, "path");
        synchronized (this.deviceFilesLock) {
            try {
                IMikaShell value = this.shell.getValue();
                if (value == null) {
                    bundle = new Bundle();
                    bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
                } else {
                    try {
                        DeviceDirectoryAuthorizationSnapshot deviceDirectoryAuthorizationSnapshotAuthorizationSnapshot = this.directoryStore.authorizationSnapshot();
                        if (syncDeviceFilesLocked(value, deviceDirectoryAuthorizationSnapshotAuthorizationSnapshot)) {
                            Bundle bundleListFiles = value.listFiles(path, afterName, limit);
                            Intrinsics.checkNotNullExpressionValue(bundleListFiles, "listFiles(...)");
                            try {
                                lValueOf = Long.valueOf(this.directoryStore.authorizationSnapshot().getRevision());
                            } catch (Exception unused) {
                                lValueOf = null;
                            }
                            if (this.shell.getValue() == value) {
                                long revision = deviceDirectoryAuthorizationSnapshotAuthorizationSnapshot.getRevision();
                                if (lValueOf != null && lValueOf.longValue() == revision) {
                                    bundle = bundleListFiles;
                                } else {
                                    parcelFileDescriptor = (ParcelFileDescriptor) bundleListFiles.getParcelable("fd");
                                    if (parcelFileDescriptor != null) {
                                        parcelFileDescriptor.close();
                                    }
                                    this.directoryStore.clearSync();
                                    bundle = new Bundle();
                                    bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_changed");
                                }
                            } else {
                                parcelFileDescriptor = (ParcelFileDescriptor) bundleListFiles.getParcelable("fd");
                                if (parcelFileDescriptor != null) {
                                    parcelFileDescriptor.close();
                                }
                                this.directoryStore.clearSync();
                                bundle = new Bundle();
                                bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_changed");
                            }
                        } else {
                            bundle = new Bundle();
                            bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
                        }
                    } catch (Exception unused2) {
                        this.directoryStore.clearSync();
                        bundle = new Bundle();
                        bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bundle;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008c A[Catch: all -> 0x00b4, TryCatch #0 {all -> 0x00b4, blocks: (B:4:0x000b, B:6:0x0016, B:8:0x0024, B:9:0x002a, B:11:0x0030, B:12:0x003e, B:13:0x0058, B:16:0x0068, B:18:0x0070, B:21:0x0077, B:25:0x0082, B:27:0x008c, B:28:0x008f, B:29:0x00a1), top: B:35:0x000b, inners: #2 }] */
    public final Bundle searchFiles(String path, String name, String extension, long after, long before, int depth, int entries, int timeout) {
        Bundle bundle;
        Long lValueOf;
        ParcelFileDescriptor parcelFileDescriptor;
        Intrinsics.checkNotNullParameter(path, "path");
        synchronized (this.deviceFilesLock) {
            try {
                IMikaShell value = this.shell.getValue();
                if (value == null) {
                    bundle = new Bundle();
                    bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
                } else {
                    try {
                        DeviceDirectoryAuthorizationSnapshot deviceDirectoryAuthorizationSnapshotAuthorizationSnapshot = this.directoryStore.authorizationSnapshot();
                        if (syncDeviceFilesLocked(value, deviceDirectoryAuthorizationSnapshotAuthorizationSnapshot)) {
                            Bundle bundleSearchFiles = value.searchFiles(path, name, extension, after, before, depth, entries, timeout);
                            Intrinsics.checkNotNullExpressionValue(bundleSearchFiles, "searchFiles(...)");
                            try {
                                lValueOf = Long.valueOf(this.directoryStore.authorizationSnapshot().getRevision());
                            } catch (Exception unused) {
                                lValueOf = null;
                            }
                            if (this.shell.getValue() == value) {
                                long revision = deviceDirectoryAuthorizationSnapshotAuthorizationSnapshot.getRevision();
                                if (lValueOf != null && lValueOf.longValue() == revision) {
                                    bundle = bundleSearchFiles;
                                } else {
                                    parcelFileDescriptor = (ParcelFileDescriptor) bundleSearchFiles.getParcelable("fd");
                                    if (parcelFileDescriptor != null) {
                                        parcelFileDescriptor.close();
                                    }
                                    this.directoryStore.clearSync();
                                    bundle = new Bundle();
                                    bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_changed");
                                }
                            } else {
                                parcelFileDescriptor = (ParcelFileDescriptor) bundleSearchFiles.getParcelable("fd");
                                if (parcelFileDescriptor != null) {
                                    parcelFileDescriptor.close();
                                }
                                this.directoryStore.clearSync();
                                bundle = new Bundle();
                                bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_changed");
                            }
                        } else {
                            bundle = new Bundle();
                            bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
                        }
                    } catch (Exception unused2) {
                        this.directoryStore.clearSync();
                        bundle = new Bundle();
                        bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bundle;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0076 A[Catch: all -> 0x009e, TryCatch #1 {all -> 0x009e, blocks: (B:4:0x0008, B:6:0x0012, B:8:0x0020, B:9:0x0026, B:11:0x002c, B:12:0x0039, B:13:0x0042, B:16:0x0052, B:18:0x005a, B:21:0x0061, B:25:0x006c, B:27:0x0076, B:28:0x0079, B:29:0x008b), top: B:37:0x0008, inners: #0 }] */
    public final Bundle openFile(String path) {
        Bundle bundle;
        Long lValueOf;
        ParcelFileDescriptor parcelFileDescriptor;
        Intrinsics.checkNotNullParameter(path, "path");
        synchronized (this.deviceFilesLock) {
            try {
                IMikaShell value = this.shell.getValue();
                if (value == null) {
                    bundle = new Bundle();
                    bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
                } else {
                    try {
                        DeviceDirectoryAuthorizationSnapshot deviceDirectoryAuthorizationSnapshotAuthorizationSnapshot = this.directoryStore.authorizationSnapshot();
                        if (syncDeviceFilesLocked(value, deviceDirectoryAuthorizationSnapshotAuthorizationSnapshot)) {
                            Bundle bundleOpenFile = value.openFile(path);
                            Intrinsics.checkNotNullExpressionValue(bundleOpenFile, "openFile(...)");
                            try {
                                lValueOf = Long.valueOf(this.directoryStore.authorizationSnapshot().getRevision());
                            } catch (Exception unused) {
                                lValueOf = null;
                            }
                            if (this.shell.getValue() == value) {
                                long revision = deviceDirectoryAuthorizationSnapshotAuthorizationSnapshot.getRevision();
                                if (lValueOf != null && lValueOf.longValue() == revision) {
                                    bundle = bundleOpenFile;
                                } else {
                                    parcelFileDescriptor = (ParcelFileDescriptor) bundleOpenFile.getParcelable("fd");
                                    if (parcelFileDescriptor != null) {
                                        parcelFileDescriptor.close();
                                    }
                                    this.directoryStore.clearSync();
                                    bundle = new Bundle();
                                    bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_changed");
                                }
                            } else {
                                parcelFileDescriptor = (ParcelFileDescriptor) bundleOpenFile.getParcelable("fd");
                                if (parcelFileDescriptor != null) {
                                    parcelFileDescriptor.close();
                                }
                                this.directoryStore.clearSync();
                                bundle = new Bundle();
                                bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_changed");
                            }
                        } else {
                            bundle = new Bundle();
                            bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
                        }
                    } catch (Exception unused2) {
                        this.directoryStore.clearSync();
                        bundle = new Bundle();
                        bundle.putString(NotificationCompat.CATEGORY_STATUS, "policy_unsynced");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bundle;
    }
}
