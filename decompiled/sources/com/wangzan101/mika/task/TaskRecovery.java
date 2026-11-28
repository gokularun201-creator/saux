package com.wangzan101.mika.task;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.wangzan101.mika.cap.phone.shell.SharedShell;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.settings.KeyCipher;
import com.wangzan101.mika.settings.KeyCipherKt;
import com.wangzan101.mika.shell.IMikaShell;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: TaskRecovery.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 62\u00020\u0001:\u000256B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u0016H\u0002J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160 H\u0002J\u0018\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u00160\"j\b\u0012\u0004\u0012\u00020\u0016`#H\u0002J\u0006\u0010$\u001a\u00020\u0017J\u001e\u0010%\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010'J\u000e\u0010(\u001a\u00020&2\u0006\u0010\u001c\u001a\u00020\u0016J\u000e\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020\u0017J\b\u0010+\u001a\u00020,H\u0002J\u0016\u0010-\u001a\u00020&2\u0006\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u0016J\u000e\u00100\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u00101\u001a\u00020&H\u0086@¢\u0006\u0002\u00102J\u0010\u00103\u001a\n \t*\u0004\u0018\u00010404H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013RN\u0010\u0014\u001aB\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00160\u0016\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00170\u0017 \t* \u0012\f\u0012\n \t*\u0004\u0018\u00010\u00160\u0016\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00170\u0017\u0018\u00010\u00150\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/wangzan101/mika/task/TaskRecovery;", "", "context", "Landroid/content/Context;", "sharedShell", "Lcom/wangzan101/mika/cap/phone/shell/SharedShell;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/cap/phone/shell/SharedShell;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "clipCipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "getClipCipher", "()Lcom/wangzan101/mika/settings/KeyCipher;", "clipCipher$delegate", "Lkotlin/Lazy;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "getLock", "()Lkotlinx/coroutines/sync/Mutex;", "live", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "", "", "audioMute", "Lcom/wangzan101/mika/task/AudioMute;", "shell", "Lcom/wangzan101/mika/shell/IMikaShell;", "runKey", "marker", "Lcom/wangzan101/mika/task/PrefsMarker;", "markerNames", "", "liveNames", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "pending", "beginRun", "", "(Lcom/wangzan101/mika/shell/IMikaShell;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endRun", "markClipHeld", "held", "clipBackup", "Lcom/wangzan101/mika/task/ClipBackup;", "saveClip", "original", "ours", "recoverWith", "recover", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prefs", "Landroid/content/SharedPreferences;", "Owner", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskRecovery {
    private static final String CLIP_BACKUP = "clip_backup";
    private static final String CLIP_HELD = "clip_held";
    private static final String CLIP_KEY_ALIAS = "mika-clip-backup";
    private static final String MUTED = "muted";
    private static final String PREFS = "task_recovery";
    private static final long SHELL_WAIT_MS = 60000;
    private static final String TAG = "MikaTask";
    private final Context app;

    /* JADX INFO: renamed from: clipCipher$delegate, reason: from kotlin metadata */
    private final Lazy clipCipher;
    private final ConcurrentHashMap.KeySetView<String, Boolean> live;
    private final Mutex lock;
    private final SharedShell sharedShell;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: TaskRecovery.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/task/TaskRecovery$Owner;", "", "taskRecovery", "Lcom/wangzan101/mika/task/TaskRecovery;", "getTaskRecovery", "()Lcom/wangzan101/mika/task/TaskRecovery;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Owner {
        TaskRecovery getTaskRecovery();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRecovery$beginRun$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskRecovery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRecovery", f = "TaskRecovery.kt", i = {0, 0, 0, 1, 1}, l = {271, 171}, m = "beginRun", n = {"shell", "runKey", "$this$withLock_u24default$iv", "runKey", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TaskRecovery.this.beginRun(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRecovery$recover$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRecovery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRecovery", f = "TaskRecovery.kt", i = {1, 1}, l = {216, 271}, m = "recover", n = {"shell", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class C17311 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C17311(Continuation<? super C17311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TaskRecovery.this.recover(this);
        }
    }

    public TaskRecovery(Context context, SharedShell sharedShell) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedShell, "sharedShell");
        this.sharedShell = sharedShell;
        this.app = context.getApplicationContext();
        this.clipCipher = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskRecovery$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskRecovery.clipCipher_delegate$lambda$0();
            }
        });
        this.lock = MutexKt.Mutex$default(false, 1, null);
        this.live = ConcurrentHashMap.newKeySet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KeyCipher clipCipher_delegate$lambda$0() {
        return KeyCipherKt.KeystoreKeyCipher(CLIP_KEY_ALIAS);
    }

    private final KeyCipher getClipCipher() {
        return (KeyCipher) this.clipCipher.getValue();
    }

    public final Mutex getLock() {
        return this.lock;
    }

    public final AudioMute audioMute(IMikaShell shell, String runKey) {
        Intrinsics.checkNotNullParameter(shell, "shell");
        Intrinsics.checkNotNullParameter(runKey, "runKey");
        return new AudioMute(new ShellAudio(shell), marker(runKey));
    }

    private final PrefsMarker marker(String runKey) {
        SharedPreferences sharedPreferencesPrefs = prefs();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesPrefs, "prefs(...)");
        return new PrefsMarker(sharedPreferencesPrefs, "muted_" + runKey);
    }

    private final List<String> markerNames() {
        Set<String> setKeySet = prefs().getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str = (String) obj;
            Intrinsics.checkNotNull(str);
            if (StringsKt.startsWith$default(str, MUTED, false, 2, (Object) null) && StringsKt.endsWith$default(str, ".keys", false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        ArrayList<String> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (String str2 : arrayList2) {
            Intrinsics.checkNotNull(str2);
            arrayList3.add(StringsKt.removeSuffix(str2, (CharSequence) ".keys"));
        }
        return arrayList3;
    }

    private final HashSet<String> liveNames() {
        ConcurrentHashMap.KeySetView<String, Boolean> live = this.live;
        Intrinsics.checkNotNullExpressionValue(live, "live");
        HashSet<String> hashSet = new HashSet<>();
        Iterator<T> it = live.iterator();
        while (it.hasNext()) {
            hashSet.add("muted_" + ((String) it.next()));
        }
        return hashSet;
    }

    public final boolean pending() {
        List<String> listMarkerNames = markerNames();
        if ((listMarkerNames instanceof Collection) && listMarkerNames.isEmpty()) {
            return this.live.isEmpty() ? false : false;
        }
        Iterator<T> it = listMarkerNames.iterator();
        while (it.hasNext()) {
            if (!liveNames().contains((String) it.next())) {
            }
        }
        if (this.live.isEmpty() || !prefs().getBoolean(CLIP_HELD, false)) {
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object beginRun(IMikaShell iMikaShell, String str, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        Mutex mutex2;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.lock;
                anonymousClass1.L$0 = iMikaShell;
                anonymousClass1.L$1 = str;
                anonymousClass1.L$2 = mutex;
                anonymousClass1.label = 1;
                if (mutex.lock(null, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) anonymousClass1.L$1;
                    str = (String) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        ConcurrentHashMap.KeySetView<String, Boolean> live = this.live;
                        Intrinsics.checkNotNullExpressionValue(live, "live");
                        live.add(str);
                        Unit unit = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return unit;
                    } catch (Throwable th) {
                        th = th;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                Mutex mutex3 = (Mutex) anonymousClass1.L$2;
                str = (String) anonymousClass1.L$1;
                IMikaShell iMikaShell2 = (IMikaShell) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
                iMikaShell = iMikaShell2;
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            TaskRecovery$beginRun$2$1 taskRecovery$beginRun$2$1 = new TaskRecovery$beginRun$2$1(this, iMikaShell, null);
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = mutex;
            anonymousClass1.L$2 = null;
            anonymousClass1.label = 2;
            if (BuildersKt.withContext(io2, taskRecovery$beginRun$2$1, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex2 = mutex;
            ConcurrentHashMap.KeySetView<String, Boolean> live2 = this.live;
            Intrinsics.checkNotNullExpressionValue(live2, "live");
            live2.add(str);
            Unit unit2 = Unit.INSTANCE;
            mutex2.unlock(null);
            return unit2;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    public final void endRun(String runKey) {
        Intrinsics.checkNotNullParameter(runKey, "runKey");
        ConcurrentHashMap.KeySetView<String, Boolean> live = this.live;
        Intrinsics.checkNotNullExpressionValue(live, "live");
        live.remove(runKey);
    }

    public final void markClipHeld(boolean held) {
        SharedPreferences.Editor editorPutBoolean = prefs().edit().putBoolean(CLIP_HELD, held);
        if (!held) {
            editorPutBoolean.remove(CLIP_BACKUP);
        }
        editorPutBoolean.commit();
    }

    private final ClipBackup clipBackup() {
        return new ClipBackup(new Function0() { // from class: com.wangzan101.mika.task.TaskRecovery$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskRecovery.clipBackup$lambda$7(this.f$0);
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.TaskRecovery$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskRecovery.clipBackup$lambda$9(this.f$0, (String) obj);
            }
        }, getClipCipher());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String clipBackup$lambda$7(TaskRecovery taskRecovery) {
        return taskRecovery.prefs().getString(CLIP_BACKUP, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clipBackup$lambda$9(TaskRecovery taskRecovery, String str) {
        SharedPreferences.Editor editorEdit = taskRecovery.prefs().edit();
        if (str == null) {
            editorEdit.remove(CLIP_BACKUP);
        } else {
            editorEdit.putString(CLIP_BACKUP, str);
        }
        editorEdit.commit();
        return Unit.INSTANCE;
    }

    public final void saveClip(String original, String ours) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(ours, "ours");
        try {
            Result.Companion companion = Result.INSTANCE;
            TaskRecovery taskRecovery = this;
            clipBackup().save(original, ours);
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w("MikaTask", "clipboard backup not saved", thM9752exceptionOrNullimpl);
        }
    }

    public final void recoverWith(final IMikaShell shell) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(shell, "shell");
        List<String> listMarkerNames = markerNames();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listMarkerNames, 10)), 16));
        for (Object obj : listMarkerNames) {
            SharedPreferences sharedPreferencesPrefs = prefs();
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesPrefs, "prefs(...)");
            linkedHashMap.put(obj, new PrefsMarker(sharedPreferencesPrefs, (String) obj));
        }
        if (!INSTANCE.restoreRuns(linkedHashMap, new ShellAudio(shell), liveNames())) {
            Log.w("MikaTask", "muted apps not restored yet");
        }
        ConcurrentHashMap.KeySetView<String, Boolean> live = this.live;
        Intrinsics.checkNotNullExpressionValue(live, "live");
        if (live.isEmpty()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                TaskRecovery taskRecovery = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(shell.restoreClip()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            boolean zBooleanValue = ((Boolean) objM9749constructorimpl).booleanValue();
            boolean zRestoreClip = INSTANCE.restoreClip(clipBackup(), new Function2() { // from class: com.wangzan101.mika.task.TaskRecovery$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Boolean.valueOf(TaskRecovery.recoverWith$lambda$14(shell, (String) obj2, (String) obj3));
                }
            });
            if (zBooleanValue && zRestoreClip) {
                markClipHeld(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean recoverWith$lambda$14(IMikaShell iMikaShell, String o, String u) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(u, "u");
        return iMikaShell.restoreClipText(o, u);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008c A[Catch: all -> 0x009c, TryCatch #1 {all -> 0x009c, blocks: (B:38:0x0086, B:40:0x008c, B:41:0x008f), top: B:51:0x0086, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object recover(Continuation<? super Unit> continuation) {
        C17311 c17311;
        IMikaShell iMikaShell;
        Mutex mutex;
        if (continuation instanceof C17311) {
            c17311 = (C17311) continuation;
            if ((c17311.label & Integer.MIN_VALUE) != 0) {
                c17311.label -= Integer.MIN_VALUE;
            } else {
                c17311 = new C17311(continuation);
            }
        } else {
            c17311 = new C17311(continuation);
        }
        Object objWithTimeoutOrNull = c17311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17311.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                if (!pending()) {
                    return Unit.INSTANCE;
                }
                TaskRecovery$recover$shell$1 taskRecovery$recover$shell$1 = new TaskRecovery$recover$shell$1(this.sharedShell.acquire(), null);
                c17311.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(60000L, taskRecovery$recover$shell$1, c17311);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex = (Mutex) c17311.L$1;
                    iMikaShell = (IMikaShell) c17311.L$0;
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                }
                try {
                    if (pending()) {
                        recoverWith(iMikaShell);
                    }
                    Unit unit = Unit.INSTANCE;
                    mutex.unlock(null);
                    this.sharedShell.release();
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    mutex.unlock(null);
                    throw th;
                }
            }
            IMikaShell iMikaShell2 = (IMikaShell) objWithTimeoutOrNull;
            if (iMikaShell2 != null) {
                Mutex mutex2 = this.lock;
                c17311.L$0 = iMikaShell2;
                c17311.L$1 = mutex2;
                c17311.label = 2;
                if (mutex2.lock(null, c17311) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iMikaShell = iMikaShell2;
                mutex = mutex2;
                if (pending()) {
                    recoverWith(iMikaShell);
                }
                Unit unit2 = Unit.INSTANCE;
                mutex.unlock(null);
                this.sharedShell.release();
                return Unit.INSTANCE;
            }
            Unit unit3 = Unit.INSTANCE;
            this.sharedShell.release();
            return unit3;
        } catch (Throwable th2) {
            this.sharedShell.release();
            throw th2;
        }
    }

    private final SharedPreferences prefs() {
        return this.app.getSharedPreferences(PREFS, 0);
    }

    /* JADX INFO: compiled from: TaskRecovery.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J0\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019JF\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001c26\u0010\u001d\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00120\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/task/TaskRecovery$Companion;", "", "<init>", "()V", "TAG", "", "PREFS", "SHELL_WAIT_MS", "", "CLIP_HELD", "CLIP_BACKUP", "CLIP_KEY_ALIAS", "MUTED", "of", "Lcom/wangzan101/mika/task/TaskRecovery;", "context", "Landroid/content/Context;", "restoreRuns", "", "records", "", "Lcom/wangzan101/mika/task/MarkerStore;", "port", "Lcom/wangzan101/mika/task/AudioPort;", "live", "", "restoreClip", "backup", "Lcom/wangzan101/mika/task/ClipBackup;", "restore", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "original", "ours", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TaskRecovery of(Context context) {
            TaskRecovery taskRecovery;
            Intrinsics.checkNotNullParameter(context, "context");
            Object applicationContext = context.getApplicationContext();
            Owner owner = applicationContext instanceof Owner ? (Owner) applicationContext : null;
            if (owner == null || (taskRecovery = owner.getTaskRecovery()) == null) {
                throw new IllegalStateException(("the Application (" + context.getApplicationContext().getClass().getName() + ") must implement TaskRecovery.Owner to give the task recovery").toString());
            }
            return taskRecovery;
        }

        public final boolean restoreRuns(Map<String, ? extends MarkerStore> records, final AudioPort port, Set<String> live) {
            Intrinsics.checkNotNullParameter(records, "records");
            Intrinsics.checkNotNullParameter(port, "port");
            Intrinsics.checkNotNullParameter(live, "live");
            final HashMap map = new HashMap();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ? extends MarkerStore> entry : records.entrySet()) {
                if (!live.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Collection collectionValues = linkedHashMap.values();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                arrayList.add(Boolean.valueOf(new AudioMute(port, (MarkerStore) it.next()).restoreAll(new Function2() { // from class: com.wangzan101.mika.task.TaskRecovery$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Boolean.valueOf(TaskRecovery.Companion.restoreRuns$lambda$3$lambda$2(map, port, (String) obj, (String) obj2));
                    }
                })));
            }
            ArrayList arrayList2 = arrayList;
            if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
                return true;
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (!((Boolean) it2.next()).booleanValue()) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean restoreRuns$lambda$3$lambda$2(HashMap map, AudioPort audioPort, String pkg, String mode) {
            Intrinsics.checkNotNullParameter(pkg, "pkg");
            Intrinsics.checkNotNullParameter(mode, "mode");
            Pair pair = (Pair) map.get(pkg);
            if (Intrinsics.areEqual(pair != null ? (String) pair.getFirst() : null, mode)) {
                return ((Boolean) pair.getSecond()).booleanValue();
            }
            boolean mode2 = audioPort.setMode(pkg, mode);
            map.put(pkg, TuplesKt.to(mode, Boolean.valueOf(mode2)));
            return mode2;
        }

        public final boolean restoreClip(ClipBackup backup, Function2<? super String, ? super String, Boolean> restore) {
            Object objM9749constructorimpl;
            Intrinsics.checkNotNullParameter(backup, "backup");
            Intrinsics.checkNotNullParameter(restore, "restore");
            Pair<String, String> pairLoad = backup.load();
            if (pairLoad == null) {
                backup.clear();
                return true;
            }
            String strComponent1 = pairLoad.component1();
            String strComponent2 = pairLoad.component2();
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(restore.invoke(strComponent1, strComponent2).booleanValue()));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9756isSuccessimpl(objM9749constructorimpl) && ((Boolean) objM9749constructorimpl).booleanValue()) {
                backup.clear();
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            return ((Boolean) objM9749constructorimpl).booleanValue();
        }
    }
}
