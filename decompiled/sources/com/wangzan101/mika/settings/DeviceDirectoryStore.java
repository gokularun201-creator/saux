package com.wangzan101.mika.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: DeviceDirectoryStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nJ\u0006\u0010\u0016\u001a\u00020\u0017J\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0019J\u001a\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u000e2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u001e\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0014J\u0016\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001dJ\u000e\u0010$\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001dJ\u0010\u0010%\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001dH\u0002J\u001a\u0010&\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\n0'H\u0002J,\u0010(\u001a\u00020\u00172\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0015\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\n \u000b*\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/wangzan101/mika/settings/DeviceDirectoryStore;", "", "prefs", "Landroid/content/SharedPreferences;", "userId", "", "<init>", "(Landroid/content/SharedPreferences;I)V", "syncState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "kotlin.jvm.PlatformType", DeviceDirectoryStore.KEY, "", "Lcom/wangzan101/mika/settings/DeviceDirectory;", "authorizationSnapshot", "Lcom/wangzan101/mika/settings/DeviceDirectoryAuthorizationSnapshot;", "syncedRevision", "Lkotlinx/coroutines/flow/StateFlow;", "acknowledgeSynced", "", "revision", "clearSync", "", "changes", "Lkotlinx/coroutines/flow/Flow;", "save", "directory", "originalPath", "", "setAuthorization", "path", "allowed", "includeSubdirectories", "updateDescription", "description", "remove", "validPath", "read", "Lkotlin/Pair;", "writeIfChanged", "current", HelperHandoff.KEY_NEXT, "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceDirectoryStore {
    private static final String KEY = "directories";
    private final SharedPreferences prefs;
    private final MutableStateFlow<Long> syncState;
    private final int userId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Object lock = new Object();
    private static final WeakHashMap<SharedPreferences, MutableStateFlow<Long>> syncStates = new WeakHashMap<>();
    private static final Set<SharedPreferences> failedWrites = Collections.newSetFromMap(new WeakHashMap());
    private static final List<DeviceDirectory> defaults = CollectionsKt.listOf((Object[]) new DeviceDirectory[]{new DeviceDirectory("/sdcard/Download", "Download", "Files downloaded to the device may be here.", "preset", false, false, 48, null), new DeviceDirectory("/sdcard/Documents", "Documents", "Documents saved on the device may be here.", "preset", false, false, 48, null)});

    public DeviceDirectoryStore(SharedPreferences prefs, int i) {
        MutableStateFlow<Long> mutableStateFlow;
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.prefs = prefs;
        this.userId = i;
        synchronized (lock) {
            WeakHashMap<SharedPreferences, MutableStateFlow<Long>> weakHashMap = syncStates;
            MutableStateFlow<Long> MutableStateFlow = weakHashMap.get(prefs);
            if (MutableStateFlow == null) {
                MutableStateFlow = StateFlowKt.MutableStateFlow(null);
                weakHashMap.put(prefs, MutableStateFlow);
            }
            mutableStateFlow = MutableStateFlow;
        }
        this.syncState = mutableStateFlow;
    }

    public /* synthetic */ DeviceDirectoryStore(SharedPreferences sharedPreferences, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(sharedPreferences, (i2 & 2) != 0 ? 0 : i);
    }

    public final List<DeviceDirectory> directories() {
        List<DeviceDirectory> first;
        synchronized (lock) {
            first = read().getFirst();
        }
        return first;
    }

    public final DeviceDirectoryAuthorizationSnapshot authorizationSnapshot() {
        DeviceDirectoryAuthorizationSnapshot deviceDirectoryAuthorizationSnapshot;
        synchronized (lock) {
            Pair<List<DeviceDirectory>, Long> pair = read();
            List<DeviceDirectory> listComponent1 = pair.component1();
            long jLongValue = pair.component2().longValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listComponent1) {
                if (((DeviceDirectory) obj).getAllowed()) {
                    arrayList.add(obj);
                }
            }
            ArrayList<DeviceDirectory> arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (DeviceDirectory deviceDirectory : arrayList2) {
                arrayList3.add(new AuthorizedDeviceDirectory(deviceDirectory.getPath(), deviceDirectory.getIncludeSubdirectories()));
            }
            deviceDirectoryAuthorizationSnapshot = new DeviceDirectoryAuthorizationSnapshot(jLongValue, arrayList3);
        }
        return deviceDirectoryAuthorizationSnapshot;
    }

    public final StateFlow<Long> syncedRevision() {
        MutableStateFlow<Long> syncState = this.syncState;
        Intrinsics.checkNotNullExpressionValue(syncState, "syncState");
        return FlowKt.asStateFlow(syncState);
    }

    public final boolean acknowledgeSynced(long revision) {
        boolean z;
        synchronized (lock) {
            if (read().getSecond().longValue() != revision) {
                z = false;
            } else {
                this.syncState.setValue(Long.valueOf(revision));
                z = true;
            }
        }
        return z;
    }

    public final void clearSync() {
        synchronized (lock) {
            this.syncState.setValue(null);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.DeviceDirectoryStore$changes$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceDirectoryStore.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/wangzan101/mika/settings/DeviceDirectory;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.DeviceDirectoryStore$changes$1", f = "DeviceDirectoryStore.kt", i = {0, 0}, l = {53, 54}, m = "invokeSuspend", n = {"$this$callbackFlow", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends DeviceDirectory>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = DeviceDirectoryStore.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends DeviceDirectory>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<DeviceDirectory>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<DeviceDirectory>> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope2 = (ProducerScope) this.L$0;
                final DeviceDirectoryStore deviceDirectoryStore = DeviceDirectoryStore.this;
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener2 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.wangzan101.mika.settings.DeviceDirectoryStore$changes$1$$ExternalSyntheticLambda0
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                        DeviceDirectoryStore.AnonymousClass1.invokeSuspend$lambda$0(producerScope2, deviceDirectoryStore, sharedPreferences, str);
                    }
                };
                DeviceDirectoryStore.this.prefs.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener2);
                this.L$0 = producerScope2;
                this.L$1 = onSharedPreferenceChangeListener2;
                this.label = 1;
                if (producerScope2.send(DeviceDirectoryStore.this.directories(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                producerScope = producerScope2;
                onSharedPreferenceChangeListener = onSharedPreferenceChangeListener2;
            } else {
                if (i == 1) {
                    onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) this.L$1;
                    producerScope = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            final DeviceDirectoryStore deviceDirectoryStore2 = DeviceDirectoryStore.this;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.wangzan101.mika.settings.DeviceDirectoryStore$changes$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DeviceDirectoryStore.AnonymousClass1.invokeSuspend$lambda$1(deviceDirectoryStore2, onSharedPreferenceChangeListener);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ProducerScope producerScope, DeviceDirectoryStore deviceDirectoryStore, SharedPreferences sharedPreferences, String str) {
            if (str == null || (str.hashCode() == -1626208309 && str.equals(DeviceDirectoryStore.KEY))) {
                producerScope.mo11252trySendJP2dKIU(deviceDirectoryStore.directories());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(DeviceDirectoryStore deviceDirectoryStore, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            deviceDirectoryStore.prefs.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<List<DeviceDirectory>> changes() {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new AnonymousClass1(null)));
    }

    public static /* synthetic */ void save$default(DeviceDirectoryStore deviceDirectoryStore, DeviceDirectory deviceDirectory, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        deviceDirectoryStore.save(deviceDirectory, str);
    }

    public final void save(DeviceDirectory directory, String originalPath) {
        ArrayList arrayListPlus;
        Intrinsics.checkNotNullParameter(directory, "directory");
        synchronized (lock) {
            boolean z = true;
            String strTrimEnd = StringsKt.trimEnd(StringsKt.trim((CharSequence) directory.getPath()).toString(), IOUtils.DIR_SEPARATOR_UNIX);
            if (!validPath(strTrimEnd)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (StringsKt.isBlank(directory.getName()) || directory.getName().length() > 100 || directory.getDescription().length() > 1000) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            Pair<List<DeviceDirectory>, Long> pair = read();
            List<DeviceDirectory> listComponent1 = pair.component1();
            long jLongValue = pair.component2().longValue();
            if (originalPath == null && listComponent1.size() >= 32) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            List<DeviceDirectory> list = listComponent1;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (DeviceDirectory deviceDirectory : list) {
                    if (Intrinsics.areEqual(deviceDirectory.getPath(), strTrimEnd) && !Intrinsics.areEqual(deviceDirectory.getPath(), originalPath)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
            }
            DeviceDirectory deviceDirectory2 = null;
            Object obj = null;
            if (originalPath != null) {
                for (Object obj2 : listComponent1) {
                    if (Intrinsics.areEqual(((DeviceDirectory) obj2).getPath(), originalPath)) {
                        obj = obj2;
                        break;
                    }
                }
                deviceDirectory2 = (DeviceDirectory) obj;
                if (deviceDirectory2 == null) {
                    throw new IllegalArgumentException("Directory not found");
                }
            }
            String string = StringsKt.trim((CharSequence) directory.getName()).toString();
            String string2 = StringsKt.trim((CharSequence) directory.getDescription()).toString();
            boolean z2 = deviceDirectory2 != null && deviceDirectory2.getAllowed() && Intrinsics.areEqual(deviceDirectory2.getPath(), strTrimEnd);
            if (deviceDirectory2 == null || !deviceDirectory2.getIncludeSubdirectories() || !Intrinsics.areEqual(deviceDirectory2.getPath(), strTrimEnd)) {
                z = false;
            }
            DeviceDirectory deviceDirectory3 = new DeviceDirectory(strTrimEnd, string, string2, "user", z2, z);
            if (deviceDirectory2 == null) {
                arrayListPlus = CollectionsKt.plus((Collection<? extends DeviceDirectory>) listComponent1, deviceDirectory3);
            } else {
                List<DeviceDirectory> list2 = listComponent1;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (DeviceDirectory deviceDirectory4 : list2) {
                    if (Intrinsics.areEqual(deviceDirectory4.getPath(), originalPath)) {
                        deviceDirectory4 = deviceDirectory3;
                    }
                    arrayList.add(deviceDirectory4);
                }
                arrayListPlus = arrayList;
            }
            writeIfChanged(listComponent1, arrayListPlus, jLongValue);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void setAuthorization(String path, boolean allowed, boolean includeSubdirectories) {
        Intrinsics.checkNotNullParameter(path, "path");
        synchronized (lock) {
            Pair<List<DeviceDirectory>, Long> pair = read();
            List<DeviceDirectory> listComponent1 = pair.component1();
            long jLongValue = pair.component2().longValue();
            List<DeviceDirectory> list = listComponent1;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((DeviceDirectory) it.next()).getPath(), path)) {
                        if (allowed && !validPath(path)) {
                            throw new IllegalArgumentException("Invalid directory path".toString());
                        }
                        List<DeviceDirectory> list2 = listComponent1;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        for (DeviceDirectory deviceDirectoryCopy$default : list2) {
                            if (Intrinsics.areEqual(deviceDirectoryCopy$default.getPath(), path)) {
                                deviceDirectoryCopy$default = DeviceDirectory.copy$default(deviceDirectoryCopy$default, null, null, null, null, allowed, allowed && includeSubdirectories, 15, null);
                            }
                            arrayList.add(deviceDirectoryCopy$default);
                        }
                        writeIfChanged(listComponent1, arrayList, jLongValue);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
            throw new IllegalArgumentException("Directory not found".toString());
        }
    }

    public final DeviceDirectory updateDescription(String path, String description) {
        Object next;
        DeviceDirectory deviceDirectoryCopy$default;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(description, "description");
        synchronized (lock) {
            if (description.length() > 1000) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            Pair<List<DeviceDirectory>, Long> pair = read();
            List<DeviceDirectory> listComponent1 = pair.component1();
            long jLongValue = pair.component2().longValue();
            Iterator<T> it = listComponent1.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((DeviceDirectory) next).getPath(), path));
            DeviceDirectory deviceDirectory = (DeviceDirectory) next;
            if (deviceDirectory == null) {
                throw new NoSuchElementException("Directory hint not found");
            }
            deviceDirectoryCopy$default = DeviceDirectory.copy$default(deviceDirectory, null, null, StringsKt.trim((CharSequence) description).toString(), "mika", false, false, 51, null);
            List<DeviceDirectory> list = listComponent1;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (DeviceDirectory deviceDirectory2 : list) {
                if (Intrinsics.areEqual(deviceDirectory2.getPath(), path)) {
                    deviceDirectory2 = deviceDirectoryCopy$default;
                }
                arrayList.add(deviceDirectory2);
            }
            writeIfChanged(listComponent1, arrayList, jLongValue);
        }
        return deviceDirectoryCopy$default;
    }

    public final void remove(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        synchronized (lock) {
            Pair<List<DeviceDirectory>, Long> pair = read();
            List<DeviceDirectory> listComponent1 = pair.component1();
            long jLongValue = pair.component2().longValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listComponent1) {
                if (!Intrinsics.areEqual(((DeviceDirectory) obj).getPath(), path)) {
                    arrayList.add(obj);
                }
            }
            writeIfChanged(listComponent1, arrayList, jLongValue);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final boolean validPath(String path) {
        String str = "/storage/emulated/" + this.userId;
        int length = path.length();
        if (1 > length || length >= 1025) {
            return false;
        }
        String str2 = path;
        if (StringsKt.contains$default((CharSequence) str2, (char) 0, false, 2, (Object) null)) {
            return false;
        }
        List<String> listDrop = CollectionsKt.drop(StringsKt.split$default((CharSequence) str2, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null), 1);
        if (!(listDrop instanceof Collection) || !listDrop.isEmpty()) {
            for (String str3 : listDrop) {
                if (str3.length() == 0 || Intrinsics.areEqual(str3, ".") || Intrinsics.areEqual(str3, "..")) {
                    return false;
                }
            }
        }
        return Intrinsics.areEqual(path, "/sdcard") || StringsKt.startsWith$default(path, "/sdcard/", false, 2, (Object) null) || Intrinsics.areEqual(path, str) || StringsKt.startsWith$default(path, new StringBuilder().append(str).append("/").toString(), false, 2, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0119  */
    /* JADX WARN: Code duplicated, block: B:57:0x0136  */
    private final Pair<List<DeviceDirectory>, Long> read() {
        boolean z;
        boolean z2;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        JsonPrimitive jsonPrimitive3;
        if (failedWrites.contains(this.prefs)) {
            throw new IllegalStateException("Directory settings could not be saved; restart to reload them".toString());
        }
        String string = this.prefs.getString(KEY, null);
        if (string == null) {
            return TuplesKt.to(defaults, 0L);
        }
        JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(string);
        boolean z3 = toJsonElement instanceof JsonArray;
        if (!z3) {
            JsonElement jsonElement = (JsonElement) JsonElementKt.getJsonObject(toJsonElement).get((Object) "schemaVersion");
            if (!(((jsonElement == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? 1 : JsonElementKt.getInt(jsonPrimitive3)) == 1)) {
                throw new IllegalStateException("Unsupported directory settings schema".toString());
            }
        }
        JsonArray jsonArray = z3 ? (JsonArray) toJsonElement : JsonElementKt.getJsonArray((JsonElement) MapsKt.getValue(JsonElementKt.getJsonObject(toJsonElement), KEY));
        long j = z3 ? 0L : JsonElementKt.getLong(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(JsonElementKt.getJsonObject(toJsonElement), "revision")));
        if (!(j >= 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        JsonArray jsonArray2 = jsonArray;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
        Iterator<JsonElement> it = jsonArray2.iterator();
        while (it.hasNext()) {
            JsonObject jsonObject = JsonElementKt.getJsonObject(it.next());
            JsonObject jsonObject2 = jsonObject;
            String content = JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject2, "path")).getContent();
            String content2 = JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject2, "name")).getContent();
            String content3 = JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject2, "description")).getContent();
            String content4 = JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject2, TaskService.EXTRA_SOURCE)).getContent();
            if (z3) {
                z = false;
            } else {
                JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) "allowed");
                if ((jsonElement2 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null) ? false : JsonElementKt.getBoolean(jsonPrimitive2)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z3) {
                z2 = false;
            } else {
                JsonElement jsonElement3 = (JsonElement) jsonObject.get((Object) "includeSubdirectories");
                if ((jsonElement3 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) == null) ? false : JsonElementKt.getBoolean(jsonPrimitive)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            arrayList.add(new DeviceDirectory(content, content2, content3, content4, z, z2));
        }
        return TuplesKt.to(arrayList, Long.valueOf(j));
    }

    private final void writeIfChanged(List<DeviceDirectory> current, List<DeviceDirectory> next, long revision) {
        if (Intrinsics.areEqual(current, next)) {
            return;
        }
        if (revision >= Long.MAX_VALUE) {
            throw new IllegalStateException("Directory revision exhausted".toString());
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "schemaVersion", (Number) 1);
        JsonElementBuildersKt.put(jsonObjectBuilder, "revision", Long.valueOf(revision + 1));
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        for (DeviceDirectory deviceDirectory : next) {
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "path", deviceDirectory.getPath());
            JsonElementBuildersKt.put(jsonObjectBuilder2, "name", deviceDirectory.getName());
            JsonElementBuildersKt.put(jsonObjectBuilder2, "description", deviceDirectory.getDescription());
            JsonElementBuildersKt.put(jsonObjectBuilder2, TaskService.EXTRA_SOURCE, deviceDirectory.getSource());
            JsonElementBuildersKt.put(jsonObjectBuilder2, "allowed", Boolean.valueOf(deviceDirectory.getAllowed()));
            JsonElementBuildersKt.put(jsonObjectBuilder2, "includeSubdirectories", Boolean.valueOf(deviceDirectory.getIncludeSubdirectories()));
            jsonArrayBuilder.add(jsonObjectBuilder2.build());
        }
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder.put(KEY, jsonArrayBuilder.build());
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        this.syncState.setValue(null);
        try {
            if (this.prefs.edit().putString(KEY, jsonObjectBuild.toString()).commit()) {
                return;
            }
            failedWrites.add(this.prefs);
            throw new IllegalStateException("Could not save directory settings");
        } catch (Exception e) {
            failedWrites.add(this.prefs);
            throw new IllegalStateException("Could not save directory settings", e);
        }
    }

    /* JADX INFO: compiled from: DeviceDirectoryStore.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\f\u001a&\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\t0\t \u000e*\u0012\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\t0\t\u0018\u00010\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/settings/DeviceDirectoryStore$Companion;", "", "<init>", "()V", "KEY", "", "lock", "syncStates", "Ljava/util/WeakHashMap;", "Landroid/content/SharedPreferences;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "failedWrites", "", "kotlin.jvm.PlatformType", "", "defaults", "", "Lcom/wangzan101/mika/settings/DeviceDirectory;", "get", "Lcom/wangzan101/mika/settings/DeviceDirectoryStore;", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DeviceDirectoryStore get(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("device_directory_hints", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return new DeviceDirectoryStore(sharedPreferences, Process.myUid() / 100000);
        }
    }
}
