package com.wangzan101.mika.cap.phone.shell;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructPollfd;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter;
import com.wangzan101.mika.plugin.PluginErrors;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.io.FileDescriptor;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: ShellCallAudio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 82\u00020\u0001:\b12345678B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000fJ\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0011H\u0002J\u0018\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000fH\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u000f2\b\b\u0002\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001cJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u000fJ\u000e\u0010\"\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000fJ\u001c\u0010#\u001a\u00020\u001c2\n\u0010$\u001a\u00060\rR\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020\u0014H\u0002J\b\u0010(\u001a\u00020!H\u0002J\u0010\u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020\u001eH\u0002J\b\u0010+\u001a\u00020,H\u0002J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\b\u0018\u00010\rR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "manager", "Landroid/media/AudioManager;", "getManager", "()Landroid/media/AudioManager;", "manager$delegate", "Lkotlin/Lazy;", "active", "Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio$Session;", "lastOwner", "Landroid/os/IBinder;", "lastStats", "Landroid/os/Bundle;", ProviderStore.PROBE_ID, "mode", "", AbstractCircuitBreaker.PROPERTY_NAME, "owner", "rejected", "result", RootControl.KEY_START, "backend", "stop", "", HelperHandoff.KEY_REASON, "", "stopAll", "flush", "", "stats", RunFacts.LEGACY_FINISH, "session", "telephonyDevice", "Landroid/media/AudioDeviceInfo;", "direction", "inPstnCall", "granted", "name", "recordBuilder", "Landroid/media/AudioRecord$Builder;", "trackBuilder", "Landroid/media/AudioTrack$Builder;", "attributes", "Landroid/media/AudioAttributes;", "RecordingDiagnostics", "CaptureSilenceDiagnostics", "PlaybackDiagnostics", "PlaybackRebuildPolicy", "UplinkFlushStage", "Session", "RedirectApi", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShellCallAudio {
    public static final int AUTO = 0;
    private static final int CAPTURE_RATE = 16000;
    private static final long DEVICE_CHECK_MS = 100;
    public static final int DIRECT = 1;
    private static final long HEAD_FLOW_MS = 500;
    private static final long HEAD_STALL_MS = 1000;
    private static final long MAX_CAPTURE_SILENCED_MS = 2000;
    private static final long MAX_CAPTURE_SILENCE_POLL_GAP_MS = 300;
    private static final long MAX_CAPTURE_STALL_MS = 500;
    private static final int MAX_FLUSH_BYTES = 262144;
    private static final long MAX_REBUILD_DROP_BYTES = 192000;
    private static final long MAX_TRACK_QUEUE_FRAMES = 48000;
    private static final long MAX_UPLINK_WRITE_STALL_MS = 1500;
    private static final int PLAY_RATE = 24000;
    public static final int REDIRECT = 2;
    private static final long ROUTE_TIMEOUT_MS = 700;
    private static final long ZERO_REBUILD_MS = 600;
    private Session active;
    private final Context context;
    private IBinder lastOwner;
    private Bundle lastStats;

    /* JADX INFO: renamed from: manager$delegate, reason: from kotlin metadata */
    private final Lazy manager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ShellCallAudio.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio$UplinkFlushStage;", "", "<init>", "(Ljava/lang/String;I)V", AppKnowledgeDrafter.NOTHING, "DRAIN", "PAUSE", "FLUSH", "PLAY", "PRIME", "DONE", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum UplinkFlushStage {
        NONE,
        DRAIN,
        PAUSE,
        FLUSH,
        PLAY,
        PRIME,
        DONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<UplinkFlushStage> getEntries() {
            return $ENTRIES;
        }
    }

    public static final /* synthetic */ void access$finish(ShellCallAudio shellCallAudio, Session session, String str) {
        shellCallAudio.finish(session, str);
    }

    public ShellCallAudio(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.manager = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellCallAudio$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellCallAudio.manager_delegate$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioManager getManager() {
        Object value = this.manager.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AudioManager) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioManager manager_delegate$lambda$0(ShellCallAudio shellCallAudio) {
        return (AudioManager) AudioManager.class.getConstructor(Context.class).newInstance(shellCallAudio.context);
    }

    public final Bundle probe(int mode) {
        Object objM9749constructorimpl;
        try {
            if (Process.myUid() != 2000) {
                throw new IllegalStateException("Call audio must run as Android shell.".toString());
            }
            if (mode < 0 || mode >= 3) {
                throw new IllegalArgumentException("Unknown cellular audio mode.".toString());
            }
            boolean z = telephonyDevice(1) != null;
            boolean z2 = telephonyDevice(2) != null;
            boolean zGranted = granted("MODIFY_AUDIO_SETTINGS");
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"RECORD_AUDIO", "CAPTURE_AUDIO_OUTPUT", "MODIFY_PHONE_STATE"});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listListOf) {
                if (!granted((String) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            boolean z3 = zGranted && arrayList2.isEmpty() && z && z2;
            try {
                Result.Companion companion = Result.INSTANCE;
                ShellCallAudio shellCallAudio = this;
                if (Build.VERSION.SDK_INT < 33) {
                    throw new IllegalStateException("PSTN redirection requires Android 13+.".toString());
                }
                if (!granted("CALL_AUDIO_INTERCEPTION")) {
                    throw new IllegalStateException("Missing CALL_AUDIO_INTERCEPTION.".toString());
                }
                new RedirectApi();
                if (Intrinsics.areEqual(AudioManager.class.getMethod("isPstnCallAudioInterceptable", new Class[0]).invoke(getManager(), new Object[0]), (Object) true)) {
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                    Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                    String strDescribe = thM9752exceptionOrNullimpl != null ? INSTANCE.describe(thM9752exceptionOrNullimpl) : null;
                    boolean z4 = zGranted && strDescribe == null;
                    boolean zIsEmpty = INSTANCE.candidates$app_release(mode, z3, z4).isEmpty();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("ready", !zIsEmpty);
                    bundle.putBoolean("verified", false);
                    bundle.putBoolean("direct", z3);
                    bundle.putBoolean("redirect", z4);
                    bundle.putBoolean("telephonyRx", z);
                    bundle.putBoolean("telephonyTx", z2);
                    bundle.putInt(HelperHandoff.KEY_UID, Process.myUid());
                    bundle.putInt("sdk", Build.VERSION.SDK_INT);
                    if (!zIsEmpty) {
                        strDescribe = "";
                    } else if (!zGranted) {
                        strDescribe = "Missing MODIFY_AUDIO_SETTINGS.";
                    } else if (mode != 2) {
                        if (mode == 1 && !arrayList2.isEmpty()) {
                            strDescribe = "Missing " + CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null) + ".";
                        } else if (mode == 1) {
                            strDescribe = "Telephony RX/TX devices unavailable.";
                        } else {
                            strDescribe = "Direct: " + (arrayList2.isEmpty() ? "telephony RX/TX unavailable" : "missing " + CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null)) + "; redirect: " + strDescribe;
                        }
                    }
                    bundle.putString(HelperHandoff.KEY_REASON, strDescribe);
                    return bundle;
                }
                throw new IllegalStateException("Android audio policy does not expose PSTN interception.".toString());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Exception e) {
            Companion companion3 = INSTANCE;
            return companion3.failure(companion3.describe(e));
        }
    }

    public final synchronized Bundle open(int mode, IBinder owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.active == null) {
            if (owner.isBinderAlive()) {
                Bundle bundleProbe = probe(mode);
                if (!bundleProbe.getBoolean("ready")) {
                    return rejected(owner, bundleProbe);
                }
                if (inPstnCall()) {
                    List<Integer> listCandidates$app_release = INSTANCE.candidates$app_release(mode, bundleProbe.getBoolean("direct"), bundleProbe.getBoolean("redirect"));
                    ArrayList arrayList = new ArrayList(listCandidates$app_release.size());
                    Iterator<Integer> it = listCandidates$app_release.iterator();
                    while (it.hasNext()) {
                        int iIntValue = it.next().intValue();
                        try {
                            return start(iIntValue, owner);
                        } catch (Exception e) {
                            arrayList.add((iIntValue == 1 ? "Direct" : "Redirect") + ": " + INSTANCE.describe(e));
                            if (!owner.isBinderAlive() || !inPstnCall()) {
                                return rejected(owner, INSTANCE.failure(CollectionsKt.joinToString$default(arrayList, "; ", null, null, 0, null, null, 62, null)));
                            }
                        }
                    }
                    return rejected(owner, INSTANCE.failure(CollectionsKt.joinToString$default(arrayList, "; ", null, null, 0, null, null, 62, null)));
                }
                Bundle bundleFailure = INSTANCE.failure("Cellular call audio is not active.");
                bundleFailure.putString("errorCode", "cellular_audio_not_ready");
                Unit unit = Unit.INSTANCE;
                return rejected(owner, bundleFailure);
            }
            return INSTANCE.failure("Call audio owner is gone.");
        }
        return INSTANCE.failure("A call audio session is already open.");
    }

    private final Bundle rejected(IBinder owner, Bundle result) {
        result.putBoolean("active", false);
        result.putBoolean("microphoneRestored", true);
        this.lastOwner = owner;
        this.lastStats = new Bundle(result);
        return result;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0209  */
    /* JADX WARN: Code duplicated, block: B:116:0x0182 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0169  */
    /* JADX WARN: Code duplicated, block: B:64:0x016d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0189 A[Catch: all -> 0x0194, TryCatch #7 {all -> 0x0194, blocks: (B:65:0x0182, B:67:0x0189, B:69:0x0190), top: B:116:0x0182 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x018f  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a4 A[Catch: all -> 0x01ae, TryCatch #5 {all -> 0x01ae, blocks: (B:73:0x019e, B:75:0x01a4, B:76:0x01a9), top: B:112:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ec  */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x01c2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x01e9, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.wangzan101.mika.cap.phone.shell.ShellCallAudio$Session] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    private final Bundle start(final int backend, IBinder owner) throws Exception {
        Exception exc;
        Object obj;
        AudioRecord element;
        Object objInvoke;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        ?? r8;
        Object objM9749constructorimpl;
        AudioTrack audioTrack;
        Unit unit;
        ParcelFileDescriptor[] parcelFileDescriptorArr;
        ParcelFileDescriptor[] parcelFileDescriptorArr2;
        int i;
        AudioRecord audioRecordRecord;
        Object obj6;
        ParcelFileDescriptor[] parcelFileDescriptorArr3;
        ParcelFileDescriptor[] parcelFileDescriptorArr4;
        ?? InPstnCall;
        Unit unit2 = null;
        try {
            Function0 function0 = new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellCallAudio$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ShellCallAudio.start$lambda$15(backend, this);
                }
            };
            if (backend == 1) {
                audioRecordRecord = recordBuilder().setAudioSource(3).build();
            } else {
                audioRecordRecord = new RedirectApi().record(recordBuilder());
            }
            element = audioRecordRecord;
            try {
                objInvoke = function0.invoke();
                try {
                    try {
                        if (element.getState() != 1) {
                            throw new IllegalStateException("Downlink audio could not be initialized.".toString());
                        }
                        if (element.getAudioSource() != 3) {
                            throw new IllegalStateException("The recorder is not using the cellular downlink source.".toString());
                        }
                        ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
                        try {
                            ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe2 = ParcelFileDescriptor.createPipe();
                            try {
                                Companion companion = INSTANCE;
                                FileDescriptor fileDescriptor = parcelFileDescriptorArrCreatePipe[1].getFileDescriptor();
                                Intrinsics.checkNotNullExpressionValue(fileDescriptor, "getFileDescriptor(...)");
                                companion.nonBlocking(fileDescriptor);
                                FileDescriptor fileDescriptor2 = parcelFileDescriptorArrCreatePipe2[0].getFileDescriptor();
                                Intrinsics.checkNotNullExpressionValue(fileDescriptor2, "getFileDescriptor(...)");
                                companion.nonBlocking(fileDescriptor2);
                                Intrinsics.checkNotNullExpressionValue(element, "element");
                                try {
                                    Session session = new Session(this, owner, backend, element, (AudioTrack) objInvoke, function0, parcelFileDescriptorArrCreatePipe[1], parcelFileDescriptorArrCreatePipe2[0]);
                                    try {
                                        owner.linkToDeath(session.getDeath(), 0);
                                        InPstnCall = inPstnCall();
                                        try {
                                            if (InPstnCall == 0 || !owner.isBinderAlive()) {
                                                throw new IllegalStateException("Cellular call or its owner ended.".toString());
                                            }
                                            session.requireCallMicrophoneMute();
                                            element.startRecording();
                                            if (element.getRecordingState() != 3) {
                                                throw new IllegalStateException("Downlink did not start.".toString());
                                            }
                                            session.establishRoute();
                                            this.active = session;
                                            this.lastOwner = null;
                                            this.lastStats = null;
                                            session.launch();
                                            Bundle bundle = new Bundle();
                                            bundle.putBoolean("ready", true);
                                            bundle.putBoolean("verified", false);
                                            bundle.putString(HelperHandoff.KEY_REASON, "");
                                            bundle.putInt("mode", backend);
                                            bundle.putInt("captureRate", 16000);
                                            bundle.putInt("playRate", 24000);
                                            bundle.putParcelable("downlink", parcelFileDescriptorArrCreatePipe[0]);
                                            bundle.putParcelable("uplink", parcelFileDescriptorArrCreatePipe2[1]);
                                            return bundle;
                                        } catch (Exception e) {
                                            e = e;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        InPstnCall = session;
                                    }
                                    r8 = InPstnCall;
                                    element = element;
                                    exc = e;
                                    obj5 = parcelFileDescriptorArrCreatePipe;
                                    obj4 = parcelFileDescriptorArrCreatePipe2;
                                } catch (Exception e3) {
                                    exc = e3;
                                    obj6 = null;
                                    parcelFileDescriptorArr3 = parcelFileDescriptorArrCreatePipe;
                                    parcelFileDescriptorArr4 = parcelFileDescriptorArrCreatePipe2;
                                    element = element;
                                    r8 = obj6;
                                    obj5 = parcelFileDescriptorArr3;
                                    obj4 = parcelFileDescriptorArr4;
                                }
                            } catch (Exception e4) {
                                exc = e4;
                                r8 = 0;
                                obj5 = parcelFileDescriptorArrCreatePipe;
                                obj4 = parcelFileDescriptorArrCreatePipe2;
                            }
                        } catch (Exception e5) {
                            exc = e5;
                            r8 = 0;
                            obj4 = null;
                            obj5 = parcelFileDescriptorArrCreatePipe;
                        }
                    } catch (Exception e6) {
                        exc = e6;
                        obj6 = null;
                        parcelFileDescriptorArr3 = null;
                        parcelFileDescriptorArr4 = null;
                    }
                } catch (Exception e7) {
                    exc = e7;
                    obj3 = null;
                    obj2 = null;
                    obj4 = obj2;
                    r8 = obj3;
                    obj5 = obj2;
                }
            } catch (Exception e8) {
                exc = e8;
                obj = null;
                objInvoke = null;
                obj2 = objInvoke;
                obj3 = obj;
                obj4 = obj2;
                r8 = obj3;
                obj5 = obj2;
                if (this.active == r8) {
                    this.active = null;
                }
                if (r8 != 0) {
                    r8.release();
                    this.lastOwner = owner;
                    this.lastStats = r8.snapshot(false, INSTANCE.describe(exc));
                } else {
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        AudioRecord audioRecord = element;
                        if (element != null) {
                            element.release();
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m9749constructorimpl(unit);
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    try {
                        Result.Companion companion4 = Result.INSTANCE;
                        audioTrack = (AudioTrack) objInvoke;
                        if (audioTrack != null) {
                            audioTrack.release();
                            unit2 = Unit.INSTANCE;
                        }
                        objM9749constructorimpl = Result.m9749constructorimpl(unit2);
                    } catch (Throwable th2) {
                        Result.Companion companion5 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                    }
                    Result.m9748boximpl(objM9749constructorimpl);
                }
                parcelFileDescriptorArr = (ParcelFileDescriptor[]) obj5;
                if (parcelFileDescriptorArr != null) {
                    for (ParcelFileDescriptor parcelFileDescriptor : parcelFileDescriptorArr) {
                        try {
                            Result.Companion companion6 = Result.INSTANCE;
                            parcelFileDescriptor.close();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            Result.Companion companion7 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th3));
                        }
                    }
                }
                parcelFileDescriptorArr2 = (ParcelFileDescriptor[]) obj4;
                if (parcelFileDescriptorArr2 != null) {
                    throw exc;
                }
                for (ParcelFileDescriptor parcelFileDescriptor2 : parcelFileDescriptorArr2) {
                    try {
                        Result.Companion companion8 = Result.INSTANCE;
                        parcelFileDescriptor2.close();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th4) {
                        Result.Companion companion9 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th4));
                    }
                }
                throw exc;
            }
        } catch (Exception e9) {
            exc = e9;
            obj = null;
            element = null;
            objInvoke = null;
        }
        if (this.active == r8) {
            this.active = null;
        }
        if (r8 != 0) {
            r8.release();
            this.lastOwner = owner;
            this.lastStats = r8.snapshot(false, INSTANCE.describe(exc));
        } else {
            Result.Companion companion10 = Result.INSTANCE;
            AudioRecord audioRecord2 = element;
            if (element != null) {
                element.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m9749constructorimpl(unit);
            Result.Companion companion11 = Result.INSTANCE;
            audioTrack = (AudioTrack) objInvoke;
            if (audioTrack != null) {
                audioTrack.release();
                unit2 = Unit.INSTANCE;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(unit2);
            Result.m9748boximpl(objM9749constructorimpl);
        }
        parcelFileDescriptorArr = (ParcelFileDescriptor[]) obj5;
        if (parcelFileDescriptorArr != null) {
            while (i < r3) {
                Result.Companion companion12 = Result.INSTANCE;
                parcelFileDescriptor.close();
                Result.m9749constructorimpl(Unit.INSTANCE);
            }
        }
        parcelFileDescriptorArr2 = (ParcelFileDescriptor[]) obj4;
        if (parcelFileDescriptorArr2 != null) {
            throw exc;
        }
        while (i < r3) {
            Result.Companion companion13 = Result.INSTANCE;
            parcelFileDescriptor2.close();
            Result.m9749constructorimpl(Unit.INSTANCE);
        }
        throw exc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioTrack start$lambda$15(int i, ShellCallAudio shellCallAudio) throws IllegalAccessException, InvocationTargetException {
        AudioTrack audioTrackTrack;
        if (i == 1) {
            AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(2).setContentType(1).build();
            Intrinsics.checkNotNullExpressionValue(audioAttributesBuild, "build(...)");
            audioTrackTrack = shellCallAudio.trackBuilder(audioAttributesBuild).build();
            AudioDeviceInfo audioDeviceInfoTelephonyDevice = shellCallAudio.telephonyDevice(2);
            if (audioDeviceInfoTelephonyDevice == null) {
                throw new IllegalStateException("Telephony uplink device is no longer available.".toString());
            }
            if (!audioTrackTrack.setPreferredDevice(audioDeviceInfoTelephonyDevice)) {
                throw new IllegalStateException("Telephony uplink routing was rejected.".toString());
            }
        } else {
            audioTrackTrack = new RedirectApi().track(new ShellCallAudio$start$trackFactory$1$built$2(shellCallAudio));
        }
        Intrinsics.checkNotNull(audioTrackTrack);
        if (audioTrackTrack.getState() != 1) {
            throw new IllegalStateException("Uplink audio could not be initialized.".toString());
        }
        audioTrackTrack.play();
        if (audioTrackTrack.getPlayState() == 3) {
            return audioTrackTrack;
        }
        throw new IllegalStateException("Uplink did not start.".toString());
    }

    public static /* synthetic */ void stop$default(ShellCallAudio shellCallAudio, IBinder iBinder, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "Stopped.";
        }
        shellCallAudio.stop(iBinder, str);
    }

    public final synchronized void stop(IBinder owner, String reason) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Session session = this.active;
        if (session != null) {
            if (!Intrinsics.areEqual(session.getOwner(), owner)) {
                session = null;
            }
            if (session != null) {
                finish(session, reason);
            }
        }
    }

    public final synchronized void stopAll() {
        Session session = this.active;
        if (session != null) {
            finish(session, "Helper released.");
        }
    }

    public final synchronized boolean flush(IBinder owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Session session = this.active;
        boolean z = false;
        if (session != null) {
            if (!Intrinsics.areEqual(session.getOwner(), owner)) {
                session = null;
            }
            if (session != null) {
                try {
                    session.flush();
                    z = true;
                } catch (Exception e) {
                    finish(session, "Uplink flush failed: " + INSTANCE.describe(e));
                }
                return z;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0021 A[Catch: all -> 0x003e, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x0018, B:12:0x0021, B:14:0x0029, B:15:0x0034), top: B:21:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0029 A[Catch: all -> 0x003e, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x0018, B:12:0x0021, B:14:0x0029, B:15:0x0034), top: B:21:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0034 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x0018, B:12:0x0021, B:14:0x0029, B:15:0x0034), top: B:21:0x0001 }] */
    public final synchronized Bundle stats(IBinder owner) {
        Bundle bundleFailure;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Session session = this.active;
        if (session != null) {
            if (!Intrinsics.areEqual(session.getOwner(), owner)) {
                session = null;
            }
            if (session == null || (bundleFailure = session.snapshot(true, "")) == null) {
                if (Intrinsics.areEqual(this.lastOwner, owner)) {
                    Bundle bundle = this.lastStats;
                    Intrinsics.checkNotNull(bundle);
                    bundleFailure = new Bundle(bundle);
                } else {
                    bundleFailure = INSTANCE.failure("No call audio session for this owner.");
                }
            }
        } else if (Intrinsics.areEqual(this.lastOwner, owner)) {
            Bundle bundle2 = this.lastStats;
            Intrinsics.checkNotNull(bundle2);
            bundleFailure = new Bundle(bundle2);
        } else {
            bundleFailure = INSTANCE.failure("No call audio session for this owner.");
        }
        return bundleFailure;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void finish(Session session, String reason) {
        if (this.active != session) {
            return;
        }
        session.release();
        this.lastOwner = session.getOwner();
        this.lastStats = session.snapshot(false, reason);
        this.active = null;
    }

    /* JADX INFO: compiled from: ShellCallAudio.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0005HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio$RecordingDiagnostics;", "", "silenced", "", TaskService.EXTRA_SOURCE, "", "clientRate", "clientChannels", "clientEncoding", "deviceRate", "deviceChannels", "deviceEncoding", "<init>", "(ZIIIIIII)V", "getSilenced", "()Z", "getSource", "()I", "getClientRate", "getClientChannels", "getClientEncoding", "getDeviceRate", "getDeviceChannels", "getDeviceEncoding", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class RecordingDiagnostics {
        private final int clientChannels;
        private final int clientEncoding;
        private final int clientRate;
        private final int deviceChannels;
        private final int deviceEncoding;
        private final int deviceRate;
        private final boolean silenced;
        private final int source;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSilenced() {
            return this.silenced;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getClientRate() {
            return this.clientRate;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getClientChannels() {
            return this.clientChannels;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getClientEncoding() {
            return this.clientEncoding;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getDeviceRate() {
            return this.deviceRate;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getDeviceChannels() {
            return this.deviceChannels;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getDeviceEncoding() {
            return this.deviceEncoding;
        }

        public final RecordingDiagnostics copy(boolean silenced, int source, int clientRate, int clientChannels, int clientEncoding, int deviceRate, int deviceChannels, int deviceEncoding) {
            return new RecordingDiagnostics(silenced, source, clientRate, clientChannels, clientEncoding, deviceRate, deviceChannels, deviceEncoding);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecordingDiagnostics)) {
                return false;
            }
            RecordingDiagnostics recordingDiagnostics = (RecordingDiagnostics) other;
            return this.silenced == recordingDiagnostics.silenced && this.source == recordingDiagnostics.source && this.clientRate == recordingDiagnostics.clientRate && this.clientChannels == recordingDiagnostics.clientChannels && this.clientEncoding == recordingDiagnostics.clientEncoding && this.deviceRate == recordingDiagnostics.deviceRate && this.deviceChannels == recordingDiagnostics.deviceChannels && this.deviceEncoding == recordingDiagnostics.deviceEncoding;
        }

        public int hashCode() {
            return (((((((((((((Boolean.hashCode(this.silenced) * 31) + Integer.hashCode(this.source)) * 31) + Integer.hashCode(this.clientRate)) * 31) + Integer.hashCode(this.clientChannels)) * 31) + Integer.hashCode(this.clientEncoding)) * 31) + Integer.hashCode(this.deviceRate)) * 31) + Integer.hashCode(this.deviceChannels)) * 31) + Integer.hashCode(this.deviceEncoding);
        }

        public String toString() {
            return "RecordingDiagnostics(silenced=" + this.silenced + ", source=" + this.source + ", clientRate=" + this.clientRate + ", clientChannels=" + this.clientChannels + ", clientEncoding=" + this.clientEncoding + ", deviceRate=" + this.deviceRate + ", deviceChannels=" + this.deviceChannels + ", deviceEncoding=" + this.deviceEncoding + ")";
        }

        public RecordingDiagnostics(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            this.silenced = z;
            this.source = i;
            this.clientRate = i2;
            this.clientChannels = i3;
            this.clientEncoding = i4;
            this.deviceRate = i5;
            this.deviceChannels = i6;
            this.deviceEncoding = i7;
        }

        public final boolean getSilenced() {
            return this.silenced;
        }

        public final int getSource() {
            return this.source;
        }

        public final int getClientRate() {
            return this.clientRate;
        }

        public final int getClientChannels() {
            return this.clientChannels;
        }

        public final int getClientEncoding() {
            return this.clientEncoding;
        }

        public final int getDeviceRate() {
            return this.deviceRate;
        }

        public final int getDeviceChannels() {
            return this.deviceChannels;
        }

        public final int getDeviceEncoding() {
            return this.deviceEncoding;
        }
    }

    /* JADX INFO: compiled from: ShellCallAudio.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0002\u0010\u000fR\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio$CaptureSilenceDiagnostics;", "", "<init>", "()V", "value", "", "maxMs", "getMaxMs", "()J", "firstSilencedAtMs", "lastSilencedAtMs", "observe", "", "silenced", "atMs", "(Ljava/lang/Boolean;J)Z", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CaptureSilenceDiagnostics {
        public static final int $stable = 8;
        private long firstSilencedAtMs = -1;
        private long lastSilencedAtMs = -1;
        private long maxMs;

        public final long getMaxMs() {
            return this.maxMs;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0028  */
        public final boolean observe(Boolean silenced, long atMs) {
            if (!Intrinsics.areEqual((Object) silenced, (Object) true)) {
                this.firstSilencedAtMs = -1L;
                this.lastSilencedAtMs = -1L;
                return false;
            }
            long j = this.lastSilencedAtMs;
            if (j >= 0) {
                long j2 = atMs - j;
                if (0 > j2 || j2 >= 301) {
                    this.firstSilencedAtMs = atMs;
                }
            } else {
                this.firstSilencedAtMs = atMs;
            }
            this.lastSilencedAtMs = atMs;
            long j3 = atMs - this.firstSilencedAtMs;
            this.maxMs = Math.max(this.maxMs, j3);
            return j3 >= 2000;
        }
    }

    /* JADX INFO: compiled from: ShellCallAudio.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0005J\u000e\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0005J\u000e\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005J\u000e\u0010%\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005J\u000e\u0010&\u001a\u00020'2\u0006\u0010$\u001a\u00020\u0005J\u000e\u0010(\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005J\u0016\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0005J\u000e\u0010+\u001a\u00020'2\u0006\u0010$\u001a\u00020\u0005J\u0006\u0010,\u001a\u00020\u0005J\u0006\u0010-\u001a\u00020\u001eJ\u0006\u0010.\u001a\u00020\u001eJ\u000e\u0010/\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J\u000e\u00100\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u0005J\u000e\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u0005J\u000e\u00104\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0005J\u0010\u00105\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002J\u0010\u00106\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u001e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u001e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR\u001e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio$PlaybackDiagnostics;", "", "<init>", "()V", "value", "", "writeZeroCount", "getWriteZeroCount", "()J", "playbackHeadFrames", "getPlaybackHeadFrames", "playbackEpoch", "getPlaybackEpoch", "playbackEpochDataBytes", "getPlaybackEpochDataBytes", "playbackPrimeFrames", "getPlaybackPrimeFrames", "flushMaxMs", "getFlushMaxMs", "rebuildCount", "getRebuildCount", "rebuildDroppedBytes", "getRebuildDroppedBytes", "zeroSinceMs", "completedZeroMaxMs", "lastWriteMs", "stoppedAtMs", "lastHeadFrames", "lastHeadAdvanceMs", "recordWrite", "", "bytes", "", "atMs", "endZeroStreak", "zeroMaxMs", "nowMs", "zeroStreakMs", "pendingWriteStalled", "", "lastWriteAgeMs", "recordPlaybackHead", "rawFrames", "headStalled", "trackQueuedFrames", "resetPlaybackHead", "recordTrackFlush", "recordPrime", "recordFlush", "durationMs", "recordRebuild", "droppedBytes", "stop", "observationTime", "currentZeroStreakMs", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PlaybackDiagnostics {
        public static final int $stable = 8;
        private long completedZeroMaxMs;
        private long flushMaxMs;
        private long playbackEpoch;
        private long playbackEpochDataBytes;
        private long playbackPrimeFrames;
        private long rebuildCount;
        private long rebuildDroppedBytes;
        private long writeZeroCount;
        private long playbackHeadFrames = -1;
        private long zeroSinceMs = -1;
        private long lastWriteMs = -1;
        private long stoppedAtMs = -1;
        private long lastHeadFrames = -1;
        private long lastHeadAdvanceMs = -1;

        public final long getWriteZeroCount() {
            return this.writeZeroCount;
        }

        public final long getPlaybackHeadFrames() {
            return this.playbackHeadFrames;
        }

        public final long getPlaybackEpoch() {
            return this.playbackEpoch;
        }

        public final long getPlaybackEpochDataBytes() {
            return this.playbackEpochDataBytes;
        }

        public final long getPlaybackPrimeFrames() {
            return this.playbackPrimeFrames;
        }

        public final long getFlushMaxMs() {
            return this.flushMaxMs;
        }

        public final long getRebuildCount() {
            return this.rebuildCount;
        }

        public final long getRebuildDroppedBytes() {
            return this.rebuildDroppedBytes;
        }

        public final void recordWrite(int bytes, long atMs) {
            if (bytes == 0) {
                this.writeZeroCount++;
                if (this.zeroSinceMs < 0) {
                    this.zeroSinceMs = atMs;
                    return;
                }
                return;
            }
            if (bytes > 0) {
                endZeroStreak(atMs);
                this.lastWriteMs = atMs;
                this.playbackEpochDataBytes += (long) bytes;
            }
        }

        public final void endZeroStreak(long atMs) {
            this.completedZeroMaxMs = zeroMaxMs(atMs);
            this.zeroSinceMs = -1L;
        }

        public final long zeroMaxMs(long nowMs) {
            return Math.max(this.completedZeroMaxMs, currentZeroStreakMs(nowMs));
        }

        public final long zeroStreakMs(long nowMs) {
            return currentZeroStreakMs(nowMs);
        }

        public final boolean pendingWriteStalled(long nowMs) {
            return this.stoppedAtMs < 0 && currentZeroStreakMs(nowMs) >= 1500;
        }

        public final long lastWriteAgeMs(long nowMs) {
            if (this.lastWriteMs < 0) {
                return -1L;
            }
            return observationTime(nowMs) - this.lastWriteMs;
        }

        public final void recordPlaybackHead(int rawFrames, long atMs) {
            long j = ((long) rawFrames) & 4294967295L;
            if (j != this.lastHeadFrames) {
                this.lastHeadAdvanceMs = atMs;
            }
            this.lastHeadFrames = j;
            this.playbackHeadFrames = j;
        }

        public final boolean headStalled(long nowMs) {
            if (this.playbackHeadFrames >= 0) {
                long j = this.lastHeadAdvanceMs;
                if (j >= 0 && nowMs - j >= 1000 && (nowMs - this.lastWriteMs <= 500 || trackQueuedFrames() > 0)) {
                    return true;
                }
            }
            return false;
        }

        public final long trackQueuedFrames() {
            long j = this.playbackHeadFrames;
            if (j < 0) {
                return -1L;
            }
            return RangesKt.coerceAtLeast(((this.playbackEpochDataBytes / 2) + this.playbackPrimeFrames) - j, 0L);
        }

        public final void resetPlaybackHead() {
            this.playbackHeadFrames = -1L;
            this.lastHeadFrames = -1L;
            this.lastHeadAdvanceMs = -1L;
        }

        public final void recordTrackFlush() {
            this.playbackEpoch++;
            this.playbackEpochDataBytes = 0L;
            this.playbackPrimeFrames = 0L;
            resetPlaybackHead();
        }

        public final void recordPrime(int bytes) {
            this.playbackPrimeFrames += ((long) bytes) / 2;
        }

        public final void recordFlush(long durationMs) {
            this.flushMaxMs = Math.max(this.flushMaxMs, durationMs);
        }

        public final void recordRebuild(long droppedBytes) {
            this.rebuildCount++;
            this.rebuildDroppedBytes += droppedBytes;
        }

        public final void stop(long atMs) {
            endZeroStreak(atMs);
            this.stoppedAtMs = atMs;
        }

        private final long observationTime(long nowMs) {
            Long lValueOf = Long.valueOf(this.stoppedAtMs);
            if (lValueOf.longValue() < 0) {
                lValueOf = null;
            }
            return lValueOf != null ? lValueOf.longValue() : nowMs;
        }

        private final long currentZeroStreakMs(long nowMs) {
            if (this.zeroSinceMs < 0) {
                return 0L;
            }
            return observationTime(nowMs) - this.zeroSinceMs;
        }
    }

    /* JADX INFO: compiled from: ShellCallAudio.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio$PlaybackRebuildPolicy;", "", "maxInWindow", "", "windowMs", "", "minIntervalMs", "<init>", "(IJJ)V", "lastRebuildAtMs", "recent", "Lkotlin/collections/ArrayDeque;", "throttled", "", "nowMs", "allow", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PlaybackRebuildPolicy {
        public static final int $stable = 8;
        private long lastRebuildAtMs;
        private final int maxInWindow;
        private final long minIntervalMs;
        private final ArrayDeque<Long> recent;
        private final long windowMs;

        public PlaybackRebuildPolicy() {
            this(0, 0L, 0L, 7, null);
        }

        public PlaybackRebuildPolicy(int i, long j, long j2) {
            this.maxInWindow = i;
            this.windowMs = j;
            this.minIntervalMs = j2;
            this.lastRebuildAtMs = -1L;
            this.recent = new ArrayDeque<>();
        }

        public /* synthetic */ PlaybackRebuildPolicy(int i, long j, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 3 : i, (i2 & 2) != 0 ? 15000L : j, (i2 & 4) != 0 ? 1000L : j2);
        }

        public final synchronized boolean throttled(long nowMs) {
            long j;
            j = this.lastRebuildAtMs;
            return j >= 0 && nowMs - j < this.minIntervalMs;
        }

        public final synchronized boolean allow(long nowMs) {
            while (!this.recent.isEmpty() && nowMs - this.recent.first().longValue() > this.windowMs) {
                this.recent.removeFirst();
            }
            if (this.recent.size() >= this.maxInWindow) {
                return false;
            }
            this.recent.addLast(Long.valueOf(nowMs));
            this.lastRebuildAtMs = nowMs;
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ShellCallAudio.kt */
    @Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010:\u001a\u00020;J\u0006\u0010<\u001a\u00020;J\u001a\u0010=\u001a\u00020;2\u0010\b\u0002\u0010>\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010\u000bH\u0002J\u0012\u0010?\u001a\u00020;2\b\b\u0002\u0010@\u001a\u00020\u001bH\u0002J\u0006\u0010A\u001a\u00020;J\u0010\u0010B\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u001dH\u0002J\u0006\u0010D\u001a\u00020;J\b\u0010E\u001a\u00020\u001bH\u0002J\u0012\u0010F\u001a\u00020\u001b2\b\b\u0002\u0010G\u001a\u00020\u001dH\u0002J\u0010\u0010H\u001a\u00020;2\u0006\u0010C\u001a\u00020\u001dH\u0002J\u0010\u0010I\u001a\u00020;2\u0006\u0010C\u001a\u00020\u001dH\u0002J\u0016\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\u001b2\u0006\u0010M\u001a\u00020NJ\u0006\u0010O\u001a\u00020\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020104X\u0082\u0004¢\u0006\u0004\n\u0002\u00105R\u0011\u00106\u001a\u000207¢\u0006\b\n\u0000\u001a\u0004\b8\u00109¨\u0006P"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio$Session;", "", "owner", "Landroid/os/IBinder;", "backend", "", "record", "Landroid/media/AudioRecord;", "track", "Landroid/media/AudioTrack;", "trackFactory", "Lkotlin/Function0;", "down", "Landroid/os/ParcelFileDescriptor;", "up", "<init>", "(Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio;Landroid/os/IBinder;ILandroid/media/AudioRecord;Landroid/media/AudioTrack;Lkotlin/jvm/functions/Function0;Landroid/os/ParcelFileDescriptor;Landroid/os/ParcelFileDescriptor;)V", "getOwner", "()Landroid/os/IBinder;", PluginErrors.IO, "playbackDiagnostics", "Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio$PlaybackDiagnostics;", "rebuildPolicy", "Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio$PlaybackRebuildPolicy;", "captureSilence", "Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio$CaptureSilenceDiagnostics;", AppsAfterTask.KEY_CLOSED, "", "downBytes", "", "upBytes", "downPeak", "rxDevice", "txDevice", "recordingDiagnostics", "Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio$RecordingDiagnostics;", "clientSilencedEver", "downSize", "downOffset", "upSize", "upOffset", "downStalledSince", "routeMissingSince", "flushStage", "Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio$UplinkFlushStage;", "downBuffer", "", "upBuffer", "checkUp", "Landroid/system/StructPollfd;", "checkDown", "descriptors", "", "[Landroid/system/StructPollfd;", "death", "Landroid/os/IBinder$DeathRecipient;", "getDeath", "()Landroid/os/IBinder$DeathRecipient;", "requireCallMicrophoneMute", "", "establishRoute", "primePlayback", "startupGuard", "updateRoutes", "checkDevices", "launch", "pump", MainScreenWatch.KEY_NOW, "flush", "playbackRouteReady", "samplePlaybackHead", "atMs", "checkPlaybackHealth", "rebuildPlayback", "snapshot", "Landroid/os/Bundle;", "alive", HelperHandoff.KEY_REASON, "", "release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    final class Session {
        private final int backend;
        private final CaptureSilenceDiagnostics captureSilence;
        private final StructPollfd checkDown;
        private final StructPollfd checkUp;
        private boolean clientSilencedEver;
        private boolean closed;
        private final IBinder.DeathRecipient death;
        private final StructPollfd[] descriptors;
        private final ParcelFileDescriptor down;
        private final byte[] downBuffer;
        private long downBytes;
        private int downOffset;
        private int downPeak;
        private int downSize;
        private long downStalledSince;
        private UplinkFlushStage flushStage;
        private final Object io;
        private final IBinder owner;
        private final PlaybackDiagnostics playbackDiagnostics;
        private final PlaybackRebuildPolicy rebuildPolicy;
        private final AudioRecord record;
        private RecordingDiagnostics recordingDiagnostics;
        private long routeMissingSince;
        private int rxDevice;
        final /* synthetic */ ShellCallAudio this$0;
        private AudioTrack track;
        private final Function0<AudioTrack> trackFactory;
        private int txDevice;
        private final ParcelFileDescriptor up;
        private final byte[] upBuffer;
        private long upBytes;
        private int upOffset;
        private int upSize;

        /* JADX WARN: Multi-variable type inference failed */
        public Session(final ShellCallAudio shellCallAudio, IBinder owner, int i, AudioRecord record, AudioTrack track, Function0<? extends AudioTrack> trackFactory, ParcelFileDescriptor down, ParcelFileDescriptor up) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(record, "record");
            Intrinsics.checkNotNullParameter(track, "track");
            Intrinsics.checkNotNullParameter(trackFactory, "trackFactory");
            Intrinsics.checkNotNullParameter(down, "down");
            Intrinsics.checkNotNullParameter(up, "up");
            this.this$0 = shellCallAudio;
            this.owner = owner;
            this.backend = i;
            this.record = record;
            this.track = track;
            this.trackFactory = trackFactory;
            this.down = down;
            this.up = up;
            this.io = new Object();
            this.playbackDiagnostics = new PlaybackDiagnostics();
            this.rebuildPolicy = new PlaybackRebuildPolicy(0, 0L, 0L, 7, null);
            this.captureSilence = new CaptureSilenceDiagnostics();
            this.rxDevice = -1;
            this.txDevice = -1;
            this.flushStage = UplinkFlushStage.NONE;
            this.downBuffer = new byte[640];
            this.upBuffer = new byte[960];
            StructPollfd structPollfd = new StructPollfd();
            structPollfd.fd = up.getFileDescriptor();
            this.checkUp = structPollfd;
            StructPollfd structPollfd2 = new StructPollfd();
            structPollfd2.fd = down.getFileDescriptor();
            this.checkDown = structPollfd2;
            this.descriptors = new StructPollfd[]{structPollfd, structPollfd2};
            this.death = new IBinder.DeathRecipient() { // from class: com.wangzan101.mika.cap.phone.shell.ShellCallAudio$Session$$ExternalSyntheticLambda7
                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() {
                    ShellCallAudio.access$finish(shellCallAudio, this, "Call audio owner died.");
                }
            };
        }

        public final IBinder getOwner() {
            return this.owner;
        }

        public final IBinder.DeathRecipient getDeath() {
            return this.death;
        }

        public final void requireCallMicrophoneMute() {
            if (!this.this$0.getManager().isMicrophoneMute()) {
                throw new IllegalStateException("Telecom has not muted the handset microphone.".toString());
            }
        }

        public final void establishRoute() {
            Companion companion = ShellCallAudio.INSTANCE;
            int i = this.backend;
            ShellCallAudio$Session$establishRoute$1 shellCallAudio$Session$establishRoute$1 = ShellCallAudio$Session$establishRoute$1.INSTANCE;
            ShellCallAudio$Session$establishRoute$2 shellCallAudio$Session$establishRoute$2 = ShellCallAudio$Session$establishRoute$2.INSTANCE;
            final ShellCallAudio shellCallAudio = this.this$0;
            companion.awaitStartupRoute$app_release(i, shellCallAudio$Session$establishRoute$1, shellCallAudio$Session$establishRoute$2, new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellCallAudio$Session$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ShellCallAudio.Session.establishRoute$lambda$5(this.f$0, shellCallAudio);
                }
            }, new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellCallAudio$Session$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ShellCallAudio.Session.establishRoute$lambda$6(this.f$0);
                }
            }, new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.ShellCallAudio$Session$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ShellCallAudio.Session.establishRoute$lambda$7(this.f$0, (Function0) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit establishRoute$lambda$5(Session session, ShellCallAudio shellCallAudio) {
            if (session.closed || !session.owner.isBinderAlive() || !shellCallAudio.inPstnCall()) {
                throw new IllegalStateException("Cellular call or its owner ended.".toString());
            }
            session.requireCallMicrophoneMute();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair establishRoute$lambda$6(Session session) {
            session.updateRoutes(false);
            return TuplesKt.to(Integer.valueOf(session.rxDevice), Integer.valueOf(session.txDevice));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit establishRoute$lambda$7(Session session, Function0 startupGuard) {
            Intrinsics.checkNotNullParameter(startupGuard, "startupGuard");
            session.primePlayback(startupGuard);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ void primePlayback$default(Session session, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                function0 = null;
            }
            session.primePlayback(function0);
        }

        private final void primePlayback(final Function0<Unit> startupGuard) {
            int bufferSizeInFrames;
            if (Build.VERSION.SDK_INT >= 31) {
                AudioTrack audioTrack = this.track;
                bufferSizeInFrames = audioTrack.setStartThresholdInFrames(RangesKt.coerceAtLeast(Math.min(480, audioTrack.getBufferSizeInFrames()), 1));
            } else {
                bufferSizeInFrames = this.track.getBufferSizeInFrames();
            }
            int iCoerceIn = RangesKt.coerceIn(bufferSizeInFrames, 1, 6000) * 2;
            final byte[] bArr = new byte[iCoerceIn];
            Companion companion = ShellCallAudio.INSTANCE;
            ShellCallAudio$Session$primePlayback$accepted$1 shellCallAudio$Session$primePlayback$accepted$1 = ShellCallAudio$Session$primePlayback$accepted$1.INSTANCE;
            Function1<? super Long, Unit> function1 = new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.ShellCallAudio$Session$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ShellCallAudio.Session.primePlayback$lambda$8(((Long) obj).longValue());
                }
            };
            final ShellCallAudio shellCallAudio = this.this$0;
            this.playbackDiagnostics.recordPrime(companion.writePlaybackPrime$app_release(iCoerceIn, shellCallAudio$Session$primePlayback$accepted$1, function1, new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellCallAudio$Session$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ShellCallAudio.Session.primePlayback$lambda$11(startupGuard, this, shellCallAudio);
                }
            }, new Function2() { // from class: com.wangzan101.mika.cap.phone.shell.ShellCallAudio$Session$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Integer.valueOf(ShellCallAudio.Session.primePlayback$lambda$12(this.f$0, bArr, ((Integer) obj).intValue(), ((Integer) obj2).intValue()));
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit primePlayback$lambda$8(long j) {
            SystemClock.sleep(j);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit primePlayback$lambda$11(Function0 function0, Session session, ShellCallAudio shellCallAudio) {
            if (function0 != null) {
                function0.invoke();
            } else if (!session.closed && session.owner.isBinderAlive() && shellCallAudio.inPstnCall()) {
                if (!shellCallAudio.getManager().isMicrophoneMute()) {
                    throw new IllegalStateException("Handset microphone was unmuted.".toString());
                }
                updateRoutes$default(session, false, 1, null);
            } else {
                throw new IllegalStateException("Cellular call or its owner ended.".toString());
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int primePlayback$lambda$12(Session session, byte[] bArr, int i, int i2) {
            return session.track.write(bArr, i, i2, 1);
        }

        static /* synthetic */ void updateRoutes$default(Session session, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            session.updateRoutes(z);
        }

        private final void updateRoutes(boolean checkDevices) {
            RecordingDiagnostics recordingDiagnostics;
            AudioDeviceInfo routedDevice = this.record.getRoutedDevice();
            this.rxDevice = routedDevice != null ? routedDevice.getType() : -1;
            AudioDeviceInfo routedDevice2 = this.track.getRoutedDevice();
            this.txDevice = routedDevice2 != null ? routedDevice2.getType() : -1;
            try {
                AudioRecordingConfiguration activeRecordingConfiguration = this.record.getActiveRecordingConfiguration();
                if (activeRecordingConfiguration != null) {
                    AudioFormat clientFormat = activeRecordingConfiguration.getClientFormat();
                    AudioFormat format = activeRecordingConfiguration.getFormat();
                    recordingDiagnostics = new RecordingDiagnostics(activeRecordingConfiguration.isClientSilenced(), activeRecordingConfiguration.getClientAudioSource(), clientFormat.getSampleRate(), clientFormat.getChannelCount(), clientFormat.getEncoding(), format.getSampleRate(), format.getChannelCount(), format.getEncoding());
                } else {
                    recordingDiagnostics = null;
                }
            } catch (Exception unused) {
            }
            if (recordingDiagnostics != null) {
                this.recordingDiagnostics = recordingDiagnostics;
                this.clientSilencedEver = this.clientSilencedEver || recordingDiagnostics.getSilenced();
            }
            boolean zObserve = this.captureSilence.observe(recordingDiagnostics != null ? Boolean.valueOf(recordingDiagnostics.getSilenced()) : null, SystemClock.elapsedRealtime());
            if (checkDevices) {
                ShellCallAudio.INSTANCE.requireTelephonyRoutes$app_release(this.rxDevice, this.txDevice);
            }
            if (zObserve) {
                throw new IllegalStateException("Android silenced the cellular audio capture.".toString());
            }
        }

        public final void launch() {
            final ShellCallAudio shellCallAudio = this.this$0;
            Thread thread = new Thread(new Runnable() { // from class: com.wangzan101.mika.cap.phone.shell.ShellCallAudio$Session$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    ShellCallAudio.Session.launch$lambda$19(this.f$0, shellCallAudio);
                }
            }, "mika-cellular-pcm");
            thread.setDaemon(true);
            thread.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void launch$lambda$19(Session session, ShellCallAudio shellCallAudio) {
            long j;
            boolean zPump;
            try {
                Result.Companion companion = Result.INSTANCE;
                Process.setThreadPriority(-16);
                Result.m9749constructorimpl(Unit.INSTANCE);
                while (true) {
                    try {
                        try {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            synchronized (session.io) {
                                if (session.closed) {
                                    shellCallAudio.finish(session, "Cellular audio ended.");
                                    return;
                                }
                                if (jElapsedRealtime - j >= 100) {
                                    if (shellCallAudio.inPstnCall()) {
                                        if (!shellCallAudio.getManager().isMicrophoneMute()) {
                                            throw new IllegalStateException("Handset microphone was unmuted.".toString());
                                        }
                                        updateRoutes$default(session, false, 1, null);
                                        session.checkPlaybackHealth(jElapsedRealtime);
                                        j = jElapsedRealtime;
                                    } else {
                                        throw new IllegalStateException("Cellular audio mode ended.".toString());
                                    }
                                }
                                zPump = session.pump(jElapsedRealtime);
                            }
                            if (!zPump) {
                                SystemClock.sleep(5L);
                            }
                        } catch (Exception e) {
                            shellCallAudio.finish(session, ShellCallAudio.INSTANCE.describe(e));
                            return;
                        }
                    } catch (Throwable th) {
                        shellCallAudio.finish(session, "Cellular audio ended.");
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            j = 0;
        }

        private final boolean pump(long now) throws ErrnoException, InterruptedIOException {
            boolean z;
            int i;
            int iWrite;
            Os.poll(this.descriptors, 0);
            for (StructPollfd structPollfd : this.descriptors) {
                if ((structPollfd.revents & ShellCallAudio.INSTANCE.getPIPE_CLOSED()) != 0) {
                    throw new IllegalStateException("Call PCM pipe closed.".toString());
                }
            }
            if (this.downOffset == this.downSize) {
                AudioRecord audioRecord = this.record;
                byte[] bArr = this.downBuffer;
                int i2 = audioRecord.read(bArr, 0, bArr.length, 1);
                if (i2 < 0) {
                    throw new IllegalStateException(("Downlink read failed (" + i2 + ").").toString());
                }
                if (i2 > 0) {
                    this.downPeak = Math.max(this.downPeak, ShellCallAudio.INSTANCE.pcmPeak$app_release(this.downBuffer, i2));
                    this.downOffset = 0;
                    this.downSize = i2;
                }
            }
            if (this.downOffset < this.downSize) {
                Companion companion = ShellCallAudio.INSTANCE;
                try {
                    FileDescriptor fileDescriptor = this.down.getFileDescriptor();
                    byte[] bArr2 = this.downBuffer;
                    int i3 = this.downOffset;
                    iWrite = Os.write(fileDescriptor, bArr2, i3, this.downSize - i3);
                } catch (ErrnoException e) {
                    if (e.errno != OsConstants.EAGAIN && e.errno != OsConstants.EINTR) {
                        throw e;
                    }
                    iWrite = 0;
                }
                this.downBytes += (long) iWrite;
                this.downOffset += iWrite;
                z = iWrite > 0;
                if (z) {
                    this.downStalledSince = 0L;
                } else {
                    long j = this.downStalledSince;
                    if (j == 0) {
                        this.downStalledSince = now;
                    } else if (now - j >= 500) {
                        throw new IllegalStateException("Downlink consumer stopped draining audio.".toString());
                    }
                }
            } else {
                z = false;
            }
            if (!playbackRouteReady()) {
                this.playbackDiagnostics.endZeroStreak(now);
                if (this.routeMissingSince == 0) {
                    this.routeMissingSince = now;
                }
                int i4 = this.txDevice;
                if (i4 >= 0 || now - this.routeMissingSince >= 700) {
                    throw new IllegalStateException(("Uplink did not route to the telephony device (actual type " + i4 + ").").toString());
                }
                return z;
            }
            this.routeMissingSince = 0L;
            int i5 = this.upSize;
            int i6 = this.upOffset;
            if (i5 - i6 < 2) {
                int i7 = i5 - i6;
                if (i7 == 1) {
                    byte[] bArr3 = this.upBuffer;
                    bArr3[0] = bArr3[i6];
                }
                this.upOffset = 0;
                Companion companion2 = ShellCallAudio.INSTANCE;
                try {
                    FileDescriptor fileDescriptor2 = this.up.getFileDescriptor();
                    byte[] bArr4 = this.upBuffer;
                    i = Os.read(fileDescriptor2, bArr4, i7, bArr4.length - i7);
                } catch (ErrnoException e2) {
                    if (e2.errno != OsConstants.EAGAIN && e2.errno != OsConstants.EINTR) {
                        throw e2;
                    }
                    i = 0;
                }
                this.upSize = i7 + i;
            }
            int i8 = this.upSize;
            int i9 = this.upOffset;
            int i10 = (i8 - i9) & (-2);
            if (i10 <= 0) {
                return z;
            }
            int iWrite2 = this.track.write(this.upBuffer, i9, i10, 1);
            if (iWrite2 < 0) {
                throw new IllegalStateException(("Uplink write failed (" + iWrite2 + ").").toString());
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.playbackDiagnostics.recordWrite(iWrite2, jElapsedRealtime);
            if (this.playbackDiagnostics.pendingWriteStalled(jElapsedRealtime)) {
                throw new IllegalStateException("Uplink playback stopped accepting audio.".toString());
            }
            this.upOffset += iWrite2;
            this.upBytes += (long) iWrite2;
            return z || iWrite2 > 0;
        }

        public final void flush() {
            int i;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            synchronized (this.io) {
                if (this.closed) {
                    throw new IllegalStateException("Check failed.");
                }
                this.playbackDiagnostics.endZeroStreak(SystemClock.elapsedRealtime());
                try {
                    this.flushStage = UplinkFlushStage.DRAIN;
                    this.upOffset = 0;
                    this.upSize = 0;
                    byte[] bArr = new byte[4096];
                    int i2 = 0;
                    do {
                        Companion companion = ShellCallAudio.INSTANCE;
                        try {
                            i = Os.read(this.up.getFileDescriptor(), bArr, 0, 4096);
                        } catch (ErrnoException e) {
                            if (e.errno != OsConstants.EAGAIN && e.errno != OsConstants.EINTR) {
                                throw e;
                            }
                            i = 0;
                        }
                        i2 += i;
                        if (i2 > 262144) {
                            throw new IllegalStateException("Uplink writer kept sending during the interruption.".toString());
                        }
                    } while (i > 0);
                    this.flushStage = UplinkFlushStage.PAUSE;
                    this.track.pause();
                    this.flushStage = UplinkFlushStage.FLUSH;
                    this.track.flush();
                    this.playbackDiagnostics.recordTrackFlush();
                    this.txDevice = -1;
                    this.flushStage = UplinkFlushStage.PLAY;
                    this.track.play();
                    this.flushStage = UplinkFlushStage.PRIME;
                    primePlayback$default(this, null, 1, null);
                    this.flushStage = UplinkFlushStage.DONE;
                    this.playbackDiagnostics.recordFlush(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    this.playbackDiagnostics.recordFlush(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    throw th;
                }
            }
        }

        private final boolean playbackRouteReady() {
            return this.backend == 2 || this.txDevice == 18;
        }

        static /* synthetic */ boolean samplePlaybackHead$default(Session session, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = SystemClock.elapsedRealtime();
            }
            return session.samplePlaybackHead(j);
        }

        private final boolean samplePlaybackHead(long atMs) {
            try {
                this.playbackDiagnostics.recordPlaybackHead(this.track.getPlaybackHeadPosition(), atMs);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        private final void checkPlaybackHealth(long now) throws ErrnoException, InterruptedIOException {
            samplePlaybackHead(now);
            if ((this.playbackDiagnostics.headStalled(now) || this.playbackDiagnostics.trackQueuedFrames() > ShellCallAudio.MAX_TRACK_QUEUE_FRAMES || (this.playbackDiagnostics.zeroStreakMs(now) >= ShellCallAudio.ZERO_REBUILD_MS && this.upSize > this.upOffset)) && !this.rebuildPolicy.throttled(now)) {
                if (!this.rebuildPolicy.allow(now)) {
                    throw new IllegalStateException("Uplink playback stopped accepting audio.".toString());
                }
                rebuildPlayback(now);
            }
        }

        private final void rebuildPlayback(long now) throws ErrnoException, InterruptedIOException {
            int i;
            this.playbackDiagnostics.endZeroStreak(now);
            try {
                Result.Companion companion = Result.INSTANCE;
                Session session = this;
                this.track.stop();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Session session2 = this;
                this.track.flush();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Session session3 = this;
                this.track.release();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
            this.upOffset = 0;
            this.upSize = 0;
            byte[] bArr = new byte[4096];
            long j = 0;
            while (j < ShellCallAudio.MAX_REBUILD_DROP_BYTES) {
                Companion companion7 = ShellCallAudio.INSTANCE;
                try {
                    i = Os.read(this.up.getFileDescriptor(), bArr, 0, 4096);
                } catch (ErrnoException e) {
                    if (e.errno != OsConstants.EAGAIN && e.errno != OsConstants.EINTR) {
                        throw e;
                    }
                    i = 0;
                }
                if (i <= 0) {
                    break;
                } else {
                    j += (long) i;
                }
            }
            this.track = this.trackFactory.invoke();
            this.playbackDiagnostics.recordTrackFlush();
            this.txDevice = -1;
            primePlayback$default(this, null, 1, null);
            this.playbackDiagnostics.recordRebuild(j);
            updateRoutes$default(this, false, 1, null);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0015  */
        /* JADX WARN: Code duplicated, block: B:45:0x014c  */
        /* JADX WARN: Code duplicated, block: B:54:0x016e  */
        /* JADX WARN: Code duplicated, block: B:63:0x0190  */
        /* JADX WARN: Code duplicated, block: B:72:0x01b2  */
        /* JADX WARN: Code duplicated, block: B:81:0x01d4  */
        public final Bundle snapshot(boolean alive, String reason) {
            boolean z;
            Bundle bundle;
            int iIntValue;
            int iIntValue2;
            int iIntValue3;
            int iIntValue4;
            int iIntValue5;
            Intrinsics.checkNotNullParameter(reason, "reason");
            synchronized (this.io) {
                boolean z2 = false;
                if (alive) {
                    try {
                        if (this.closed) {
                            z = false;
                        } else {
                            z = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    z = false;
                }
                boolean z3 = z && samplePlaybackHead$default(this, 0L, 1, null);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                bundle = new Bundle();
                bundle.putBoolean("active", alive);
                bundle.putBoolean("verified", false);
                bundle.putString(HelperHandoff.KEY_REASON, reason);
                bundle.putInt("mode", this.backend);
                bundle.putLong("downBytes", this.downBytes);
                bundle.putLong("upBytes", this.upBytes);
                bundle.putLong("upWriteZeroCount", this.playbackDiagnostics.getWriteZeroCount());
                bundle.putLong("upWriteZeroMaxMs", this.playbackDiagnostics.zeroMaxMs(jElapsedRealtime));
                bundle.putLong("upLastWriteAgeMs", this.playbackDiagnostics.lastWriteAgeMs(jElapsedRealtime));
                bundle.putLong("upPlaybackHeadFrames", this.playbackDiagnostics.getPlaybackHeadFrames());
                bundle.putLong("upPlaybackEpoch", this.playbackDiagnostics.getPlaybackEpoch());
                bundle.putLong("upPlaybackEpochDataBytes", this.playbackDiagnostics.getPlaybackEpochDataBytes());
                bundle.putLong("upPlaybackPrimeFrames", this.playbackDiagnostics.getPlaybackPrimeFrames());
                bundle.putBoolean("upPlaybackHeadFresh", z3);
                bundle.putBoolean("upPlaybackRouteReady", z && playbackRouteReady());
                bundle.putLong("upFlushMaxMs", this.playbackDiagnostics.getFlushMaxMs());
                bundle.putString("upFlushStage", this.flushStage.name());
                bundle.putLong("upPlaybackRebuilds", this.playbackDiagnostics.getRebuildCount());
                bundle.putLong("upRebuildDroppedBytes", this.playbackDiagnostics.getRebuildDroppedBytes());
                bundle.putInt("downPeak", this.downPeak);
                bundle.putInt("rxDevice", this.rxDevice);
                bundle.putInt("txDevice", this.txDevice);
                RecordingDiagnostics recordingDiagnostics = this.recordingDiagnostics;
                bundle.putBoolean("clientSilencedKnown", recordingDiagnostics != null);
                if (recordingDiagnostics != null && recordingDiagnostics.getSilenced()) {
                    z2 = true;
                }
                bundle.putBoolean("clientSilenced", z2);
                bundle.putBoolean("clientSilencedEver", this.clientSilencedEver);
                bundle.putLong("clientSilencedMaxMs", this.captureSilence.getMaxMs());
                int iIntValue6 = -1;
                bundle.putInt("clientSource", recordingDiagnostics != null ? recordingDiagnostics.getSource() : -1);
                if (recordingDiagnostics != null) {
                    Integer numValueOf = Integer.valueOf(recordingDiagnostics.getClientRate());
                    if (numValueOf.intValue() <= 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = -1;
                    }
                } else {
                    iIntValue = -1;
                }
                bundle.putInt("clientRate", iIntValue);
                if (recordingDiagnostics != null) {
                    Integer numValueOf2 = Integer.valueOf(recordingDiagnostics.getClientChannels());
                    if (numValueOf2.intValue() <= 0) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        iIntValue2 = numValueOf2.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                } else {
                    iIntValue2 = -1;
                }
                bundle.putInt("clientChannels", iIntValue2);
                if (recordingDiagnostics != null) {
                    Integer numValueOf3 = Integer.valueOf(recordingDiagnostics.getClientEncoding());
                    if (numValueOf3.intValue() <= 0) {
                        numValueOf3 = null;
                    }
                    if (numValueOf3 != null) {
                        iIntValue3 = numValueOf3.intValue();
                    } else {
                        iIntValue3 = -1;
                    }
                } else {
                    iIntValue3 = -1;
                }
                bundle.putInt("clientEncoding", iIntValue3);
                if (recordingDiagnostics != null) {
                    Integer numValueOf4 = Integer.valueOf(recordingDiagnostics.getDeviceRate());
                    if (numValueOf4.intValue() <= 0) {
                        numValueOf4 = null;
                    }
                    if (numValueOf4 != null) {
                        iIntValue4 = numValueOf4.intValue();
                    } else {
                        iIntValue4 = -1;
                    }
                } else {
                    iIntValue4 = -1;
                }
                bundle.putInt("deviceRate", iIntValue4);
                if (recordingDiagnostics != null) {
                    Integer numValueOf5 = Integer.valueOf(recordingDiagnostics.getDeviceChannels());
                    if (numValueOf5.intValue() <= 0) {
                        numValueOf5 = null;
                    }
                    if (numValueOf5 != null) {
                        iIntValue5 = numValueOf5.intValue();
                    } else {
                        iIntValue5 = -1;
                    }
                } else {
                    iIntValue5 = -1;
                }
                bundle.putInt("deviceChannels", iIntValue5);
                if (recordingDiagnostics != null) {
                    Integer numValueOf6 = Integer.valueOf(recordingDiagnostics.getDeviceEncoding());
                    Integer num = numValueOf6.intValue() > 0 ? numValueOf6 : null;
                    if (num != null) {
                        iIntValue6 = num.intValue();
                    }
                }
                bundle.putInt("deviceEncoding", iIntValue6);
                bundle.putBoolean("microphoneRestored", !alive);
            }
            return bundle;
        }

        public final Object release() {
            Unit unit;
            synchronized (this.io) {
                if (!this.closed) {
                    this.playbackDiagnostics.stop(SystemClock.elapsedRealtime());
                    samplePlaybackHead$default(this, 0L, 1, null);
                    this.closed = true;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Session session = this;
                        Result.m9749constructorimpl(Boolean.valueOf(this.owner.unlinkToDeath(this.death, 0)));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        Session session2 = this;
                        this.down.close();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th2));
                    }
                    try {
                        Result.Companion companion5 = Result.INSTANCE;
                        Session session3 = this;
                        this.up.close();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th3));
                    }
                    try {
                        Result.Companion companion7 = Result.INSTANCE;
                        Session session4 = this;
                        this.track.pause();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th4) {
                        Result.Companion companion8 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th4));
                    }
                    try {
                        Result.Companion companion9 = Result.INSTANCE;
                        Session session5 = this;
                        this.track.flush();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th5) {
                        Result.Companion companion10 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th5));
                    }
                    try {
                        Result.Companion companion11 = Result.INSTANCE;
                        Session session6 = this;
                        this.track.release();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th6) {
                        Result.Companion companion12 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th6));
                    }
                    try {
                        Result.Companion companion13 = Result.INSTANCE;
                        Session session7 = this;
                        this.record.stop();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th7) {
                        Result.Companion companion14 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th7));
                    }
                    try {
                        Result.Companion companion15 = Result.INSTANCE;
                        Session session8 = this;
                        this.record.release();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th8) {
                        Result.Companion companion16 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th8));
                    }
                }
                unit = Unit.INSTANCE;
            }
            return unit;
        }
    }

    private final AudioDeviceInfo telephonyDevice(int direction) {
        AudioDeviceInfo audioDeviceInfo;
        AudioDeviceInfo[] devices = getManager().getDevices(direction);
        Intrinsics.checkNotNullExpressionValue(devices, "getDevices(...)");
        AudioDeviceInfo[] audioDeviceInfoArr = devices;
        int length = audioDeviceInfoArr.length;
        for (int i = 0; i < length; i++) {
            audioDeviceInfo = audioDeviceInfoArr[i];
            if (audioDeviceInfo.getType() == 18) {
                return audioDeviceInfo;
            }
        }
        audioDeviceInfo = null;
        return audioDeviceInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean inPstnCall() {
        return getManager().getMode() == 2;
    }

    private final boolean granted(String name) {
        return this.context.checkSelfPermission(new StringBuilder("android.permission.").append(name).toString()) == 0;
    }

    private final AudioRecord.Builder recordBuilder() {
        AudioRecord.Builder builder = new AudioRecord.Builder();
        if (Build.VERSION.SDK_INT >= 31) {
            builder.setContext(this.context);
        }
        builder.setAudioFormat(INSTANCE.format(16000, 16));
        int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
        if (minBufferSize <= 0) {
            throw new IllegalStateException("16 kHz downlink PCM format is unavailable.".toString());
        }
        builder.setBufferSizeInBytes(Math.max(minBufferSize, 3200));
        return builder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioTrack.Builder trackBuilder(AudioAttributes attributes) {
        AudioTrack.Builder builder = new AudioTrack.Builder();
        if (Build.VERSION.SDK_INT >= 34) {
            builder.setContext(this.context);
        }
        builder.setAudioAttributes(attributes);
        builder.setAudioFormat(INSTANCE.format(24000, 4));
        builder.setTransferMode(1);
        int minBufferSize = AudioTrack.getMinBufferSize(24000, 4, 2);
        if (minBufferSize <= 0) {
            throw new IllegalStateException("24 kHz uplink PCM format is unavailable.".toString());
        }
        builder.setBufferSizeInBytes(Math.max(minBufferSize, 2400));
        return builder;
    }

    /* JADX INFO: compiled from: ShellCallAudio.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio$RedirectApi;", "", "<init>", "()V", "integer", "Ljava/lang/Class;", "", "pstn", "usage", "systemUsage", "Ljava/lang/reflect/Method;", "kotlin.jvm.PlatformType", "capturePreset", "recordAttributes", "recordMode", "trackMode", "record", "Landroid/media/AudioRecord;", "builder", "Landroid/media/AudioRecord$Builder;", "track", "Landroid/media/AudioTrack;", "Lkotlin/Function1;", "Landroid/media/AudioAttributes;", "Landroid/media/AudioTrack$Builder;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class RedirectApi {
        private final Method capturePreset;
        private final Class<Integer> integer;
        private final int pstn;
        private final Method recordAttributes;
        private final Method recordMode;
        private final Method systemUsage;
        private final Method trackMode;
        private final int usage;

        public RedirectApi() {
            Class<Integer> cls = Integer.TYPE;
            Intrinsics.checkNotNull(cls);
            this.integer = cls;
            this.pstn = AudioManager.class.getField("CALL_REDIRECT_PSTN").getInt(null);
            this.usage = AudioAttributes.class.getField("USAGE_CALL_ASSISTANT").getInt(null);
            this.systemUsage = AudioAttributes.Builder.class.getMethod("setSystemUsage", cls);
            this.capturePreset = AudioAttributes.Builder.class.getMethod("setInternalCapturePreset", cls);
            this.recordAttributes = AudioRecord.Builder.class.getMethod("setAudioAttributes", AudioAttributes.class);
            this.recordMode = AudioRecord.Builder.class.getMethod("setCallRedirectionMode", cls);
            this.trackMode = AudioTrack.Builder.class.getMethod("setCallRedirectionMode", cls);
        }

        public final AudioRecord record(AudioRecord.Builder builder) throws IllegalAccessException, InvocationTargetException {
            Intrinsics.checkNotNullParameter(builder, "builder");
            AudioAttributes.Builder builder2 = new AudioAttributes.Builder();
            this.capturePreset.invoke(builder2, 3);
            this.recordAttributes.invoke(builder, builder2.build());
            this.recordMode.invoke(builder, Integer.valueOf(this.pstn));
            AudioRecord audioRecordBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(audioRecordBuild, "build(...)");
            return audioRecordBuild;
        }

        public final AudioTrack track(Function1<? super AudioAttributes, ? extends AudioTrack.Builder> builder) throws IllegalAccessException, InvocationTargetException {
            Intrinsics.checkNotNullParameter(builder, "builder");
            AudioAttributes.Builder contentType = new AudioAttributes.Builder().setContentType(1);
            this.systemUsage.invoke(contentType, Integer.valueOf(this.usage));
            AudioAttributes audioAttributesBuild = contentType.build();
            Intrinsics.checkNotNullExpressionValue(audioAttributesBuild, "build(...)");
            AudioTrack.Builder builderInvoke = builder.invoke(audioAttributesBuild);
            this.trackMode.invoke(builderInvoke, Integer.valueOf(this.pstn));
            AudioTrack audioTrackBuild = builderInvoke.build();
            Intrinsics.checkNotNullExpressionValue(audioTrackBuild, "build(...)");
            return audioTrackBuild;
        }
    }

    /* JADX INFO: compiled from: ShellCallAudio.kt */
    @Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001d2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050#H\u0000¢\u0006\u0002\b$J\u001d\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0000¢\u0006\u0002\b(Jy\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001d2\u0018\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050,0\u001d2\u0018\u0010-\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001d\u0012\u0004\u0012\u00020 0\u001fH\u0000¢\u0006\u0002\b.J+\u0010/\u001a\b\u0012\u0004\u0012\u00020\u0005002\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000203H\u0000¢\u0006\u0002\b5J \u00106\u001a\n 8*\u0004\u0018\u000107072\u0006\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0005H\u0002J\u0010\u0010;\u001a\u00020 2\u0006\u0010<\u001a\u00020=H\u0002J\u0017\u0010>\u001a\u00020\u00052\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050\u001dH\u0082\bJ\u001d\u0010@\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020A2\u0006\u0010B\u001a\u00020\u0005H\u0000¢\u0006\u0002\bCJ\u0010\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020GH\u0002J\u0010\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020JH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006K"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellCallAudio$Companion;", "", "<init>", "()V", "AUTO", "", "DIRECT", "REDIRECT", "CAPTURE_RATE", "PLAY_RATE", "DEVICE_CHECK_MS", "", "ROUTE_TIMEOUT_MS", "MAX_CAPTURE_STALL_MS", "MAX_CAPTURE_SILENCED_MS", "MAX_CAPTURE_SILENCE_POLL_GAP_MS", "MAX_UPLINK_WRITE_STALL_MS", "MAX_FLUSH_BYTES", "HEAD_STALL_MS", "HEAD_FLOW_MS", "MAX_TRACK_QUEUE_FRAMES", "ZERO_REBUILD_MS", "MAX_REBUILD_DROP_BYTES", "PIPE_CLOSED", "getPIPE_CLOSED", "()I", "writePlaybackPrime", "bytes", "nowMs", "Lkotlin/Function0;", "awaitRetry", "Lkotlin/Function1;", "", "ensureActive", "write", "Lkotlin/Function2;", "writePlaybackPrime$app_release", "requireTelephonyRoutes", "rxDevice", "txDevice", "requireTelephonyRoutes$app_release", "awaitStartupRoute", "backend", "sampleRoutes", "Lkotlin/Pair;", "primeSilence", "awaitStartupRoute$app_release", "candidates", "", "mode", "direct", "", "redirect", "candidates$app_release", "format", "Landroid/media/AudioFormat;", "kotlin.jvm.PlatformType", "rate", "mask", "nonBlocking", "fd", "Ljava/io/FileDescriptor;", "noWouldBlock", "block", "pcmPeak", "", "length", "pcmPeak$app_release", "failure", "Landroid/os/Bundle;", HelperHandoff.KEY_REASON, "", "describe", "error", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getPIPE_CLOSED() {
            return OsConstants.POLLERR | OsConstants.POLLHUP | OsConstants.POLLNVAL;
        }

        public final int writePlaybackPrime$app_release(int bytes, Function0<Long> nowMs, Function1<? super Long, Unit> awaitRetry, Function0<Unit> ensureActive, Function2<? super Integer, ? super Integer, Integer> write) {
            Intrinsics.checkNotNullParameter(nowMs, "nowMs");
            Intrinsics.checkNotNullParameter(awaitRetry, "awaitRetry");
            Intrinsics.checkNotNullParameter(ensureActive, "ensureActive");
            Intrinsics.checkNotNullParameter(write, "write");
            if (bytes <= 0 || bytes % 2 != 0) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            long jLongValue = nowMs.invoke().longValue() + 100;
            int i = 0;
            while (i < bytes) {
                ensureActive.invoke();
                int i2 = bytes - i;
                int iIntValue = write.invoke(Integer.valueOf(i), Integer.valueOf(i2)).intValue();
                if (iIntValue < 0) {
                    throw new IllegalStateException(("Uplink prime write failed (" + iIntValue + ").").toString());
                }
                if (iIntValue > i2 || iIntValue % 2 != 0) {
                    throw new IllegalStateException(("Uplink prime returned an invalid byte count (" + iIntValue + ").").toString());
                }
                i += iIntValue;
                if (i == bytes) {
                    return i;
                }
                long jLongValue2 = jLongValue - nowMs.invoke().longValue();
                if (jLongValue2 <= 0) {
                    throw new IllegalStateException("Uplink track did not accept its initial silence within 100 ms.".toString());
                }
                if (iIntValue == 0) {
                    awaitRetry.invoke(Long.valueOf(Math.min(5L, jLongValue2)));
                }
            }
            return i;
        }

        public final void requireTelephonyRoutes$app_release(int rxDevice, int txDevice) {
            if (rxDevice >= 0 && rxDevice != 18) {
                throw new IllegalStateException(("Downlink unexpectedly routed to device type " + rxDevice + ".").toString());
            }
            if (txDevice >= 0 && txDevice != 18) {
                throw new IllegalStateException(("Uplink unexpectedly routed to device type " + txDevice + ".").toString());
            }
        }

        private static final Pair<Integer, Integer> awaitStartupRoute$guardedSample(Function0<Unit> function0, Function0<Pair<Integer, Integer>> function1) {
            function0.invoke();
            Pair<Integer, Integer> pairInvoke = function1.invoke();
            ShellCallAudio.INSTANCE.requireTelephonyRoutes$app_release(pairInvoke.component1().intValue(), -1);
            return pairInvoke;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit awaitStartupRoute$lambda$6(Function0 function0, Function0 function1) {
            awaitStartupRoute$guardedSample(function0, function1);
            return Unit.INSTANCE;
        }

        public final void awaitStartupRoute$app_release(int backend, Function0<Long> nowMs, Function1<? super Long, Unit> awaitRetry, final Function0<Unit> ensureActive, final Function0<Pair<Integer, Integer>> sampleRoutes, Function1<? super Function0<Unit>, Unit> primeSilence) {
            Intrinsics.checkNotNullParameter(nowMs, "nowMs");
            Intrinsics.checkNotNullParameter(awaitRetry, "awaitRetry");
            Intrinsics.checkNotNullParameter(ensureActive, "ensureActive");
            Intrinsics.checkNotNullParameter(sampleRoutes, "sampleRoutes");
            Intrinsics.checkNotNullParameter(primeSilence, "primeSilence");
            primeSilence.invoke(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellCallAudio$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ShellCallAudio.Companion.awaitStartupRoute$lambda$6(ensureActive, sampleRoutes);
                }
            });
            long jLongValue = nowMs.invoke().longValue() + 700;
            while (true) {
                int iIntValue = awaitStartupRoute$guardedSample(ensureActive, sampleRoutes).component2().intValue();
                if (iIntValue == 18) {
                    return;
                }
                if (backend == 2 && iIntValue < 0) {
                    return;
                }
                long jLongValue2 = jLongValue - nowMs.invoke().longValue();
                if (jLongValue2 <= 0) {
                    throw new IllegalStateException("Uplink telephony route was not confirmed.".toString());
                }
                awaitRetry.invoke(Long.valueOf(Math.min(20L, jLongValue2)));
            }
        }

        public final List<Integer> candidates$app_release(int mode, boolean direct, boolean redirect) {
            if (mode != 0) {
                if (mode == 1) {
                    return direct ? CollectionsKt.listOf(1) : CollectionsKt.emptyList();
                }
                if (mode != 2) {
                    return CollectionsKt.emptyList();
                }
                return redirect ? CollectionsKt.listOf(2) : CollectionsKt.emptyList();
            }
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            if (direct) {
                listCreateListBuilder.add(1);
            }
            if (redirect) {
                listCreateListBuilder.add(2);
            }
            return CollectionsKt.build(listCreateListBuilder);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final AudioFormat format(int rate, int mask) {
            return new AudioFormat.Builder().setEncoding(2).setSampleRate(rate).setChannelMask(mask).build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void nonBlocking(FileDescriptor fd) throws ErrnoException {
            Os.fcntlInt(fd, OsConstants.F_SETFL, Os.fcntlInt(fd, OsConstants.F_GETFL, 0) | OsConstants.O_NONBLOCK);
        }

        private final int noWouldBlock(Function0<Integer> block) throws ErrnoException {
            try {
                return block.invoke().intValue();
            } catch (ErrnoException e) {
                if (e.errno == OsConstants.EAGAIN || e.errno == OsConstants.EINTR) {
                    return 0;
                }
                throw e;
            }
        }

        public final int pcmPeak$app_release(byte[] bytes, int length) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            int iMax = 0;
            IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, length - 1), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    iMax = Math.max(iMax, Math.abs((bytes[first] & UByte.MAX_VALUE) | (bytes[first + 1] << 8)));
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
            return iMax;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bundle failure(String reason) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("ready", false);
            bundle.putBoolean("verified", false);
            bundle.putBoolean("active", false);
            bundle.putString(HelperHandoff.KEY_REASON, reason);
            return bundle;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String describe(Throwable error) {
            Throwable targetException;
            InvocationTargetException invocationTargetException = error instanceof InvocationTargetException ? (InvocationTargetException) error : null;
            if (invocationTargetException != null && (targetException = invocationTargetException.getTargetException()) != null) {
                error = targetException;
            }
            String message = error.getMessage();
            if (message != null) {
                return message;
            }
            String simpleName = error.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }
}
