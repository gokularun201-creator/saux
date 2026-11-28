package com.wangzan101.mika.about;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.cap.web.BlobChunks;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: UpdateMirrors.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 22\u00020\u0001:\u000212B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u000eJ\u0018\u0010!\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006J \u0010$\u001a\u0004\u0018\u00010\u001f2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006J\u0010\u0010&\u001a\u0004\u0018\u00010\u001f2\u0006\u0010%\u001a\u00020\u0006J\u0016\u0010'\u001a\u0004\u0018\u00010\u001f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bJ\b\u0010(\u001a\u0004\u0018\u00010\u001fJ\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\n\u0010*\u001a\u0004\u0018\u00010\u001fH\u0002J\u001e\u0010+\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J \u0010,\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\b\u0010-\u001a\u00020.H\u0002J\u001e\u0010/\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u001a\u00100\u001a\u0004\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015¨\u00063"}, d2 = {"Lcom/wangzan101/mika/about/UpdateMirrorStore;", "", "file", "Ljava/io/File;", "ids", "Lkotlin/Function0;", "", "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;)V", "_mirrors", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/about/UpdateMirror;", "_enabled", "", "_unreadable", "loaded", "attempted", "mirrors", "Lkotlinx/coroutines/flow/StateFlow;", "getMirrors", "()Lkotlinx/coroutines/flow/StateFlow;", PocketGuardManager.ENABLED, "getEnabled", BlobChunks.UNREADABLE, "getUnreadable", "ensureLoaded", "", "snapshot", "Lcom/wangzan101/mika/about/MirrorSettings;", "setEnabled", "Lcom/wangzan101/mika/about/UpdateMirrorError;", "on", "add", "name", "prefix", "update", "id", "delete", "reorder", "resetDefaults", "presets", "guard", "publish", "commit", "read", "Lcom/wangzan101/mika/about/UpdateMirrorStore$Read;", "write", "displayName", "Read", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateMirrorStore {
    public static final String FILE = "update-mirrors.json";
    private final MutableStateFlow<Boolean> _enabled;
    private final MutableStateFlow<List<UpdateMirror>> _mirrors;
    private final MutableStateFlow<Boolean> _unreadable;
    private boolean attempted;
    private final StateFlow<Boolean> enabled;
    private final File file;
    private final Function0<String> ids;
    private boolean loaded;
    private final StateFlow<List<UpdateMirror>> mirrors;
    private final StateFlow<Boolean> unreadable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Json storageJson = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.about.UpdateMirrorStore$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return UpdateMirrorStore.storageJson$lambda$21((JsonBuilder) obj);
        }
    }, 1, null);

    public UpdateMirrorStore(File file, Function0<String> ids) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.file = file;
        this.ids = ids;
        MutableStateFlow<List<UpdateMirror>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._mirrors = MutableStateFlow;
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this._enabled = MutableStateFlow2;
        MutableStateFlow<Boolean> MutableStateFlow3 = StateFlowKt.MutableStateFlow(false);
        this._unreadable = MutableStateFlow3;
        this.mirrors = FlowKt.asStateFlow(MutableStateFlow);
        this.enabled = FlowKt.asStateFlow(MutableStateFlow2);
        this.unreadable = FlowKt.asStateFlow(MutableStateFlow3);
    }

    public /* synthetic */ UpdateMirrorStore(File file, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? new Function0() { // from class: com.wangzan101.mika.about.UpdateMirrorStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UpdateMirrorStore._init_$lambda$0();
            }
        } : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0() {
        return UUID.randomUUID().toString();
    }

    public final StateFlow<List<UpdateMirror>> getMirrors() {
        return this.mirrors;
    }

    public final StateFlow<Boolean> getEnabled() {
        return this.enabled;
    }

    public final StateFlow<Boolean> getUnreadable() {
        return this.unreadable;
    }

    public final synchronized void ensureLoaded() {
        if (!this.loaded && !this.attempted) {
            this.attempted = true;
            Read read = read();
            if (Intrinsics.areEqual(read, Read.Missing.INSTANCE)) {
                List<UpdateMirror> listPresets = presets();
                write(false, listPresets);
                publish(false, listPresets);
            } else if (read instanceof Read.Ok) {
                publish(((Read.Ok) read).getEnabled(), ((Read.Ok) read).getMirrors());
            } else {
                if (!Intrinsics.areEqual(read, Read.Failed.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                this._mirrors.setValue(CollectionsKt.emptyList());
                this._enabled.setValue(false);
                this._unreadable.setValue(true);
                this.loaded = true;
            }
        }
    }

    public final synchronized MirrorSettings snapshot() {
        ensureLoaded();
        return new MirrorSettings(this._enabled.getValue().booleanValue(), this._mirrors.getValue());
    }

    public final synchronized UpdateMirrorError setEnabled(boolean on) {
        UpdateMirrorError updateMirrorErrorGuard = guard();
        if (updateMirrorErrorGuard != null) {
            return updateMirrorErrorGuard;
        }
        if (this._enabled.getValue().booleanValue() == on) {
            return null;
        }
        return commit(on, this._mirrors.getValue());
    }

    public final synchronized UpdateMirrorError add(String name, String prefix) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        UpdateMirrorError updateMirrorErrorGuard = guard();
        if (updateMirrorErrorGuard != null) {
            return updateMirrorErrorGuard;
        }
        String strNormalizePrefix = UpdateMirrors.INSTANCE.normalizePrefix(prefix);
        if (strNormalizePrefix == null) {
            return UpdateMirrorError.InvalidPrefix;
        }
        String strDisplayName = displayName(name, strNormalizePrefix);
        if (strDisplayName == null) {
            return UpdateMirrorError.InvalidName;
        }
        if (this._mirrors.getValue().size() >= 8) {
            return UpdateMirrorError.TooMany;
        }
        List<UpdateMirror> value = this._mirrors.getValue();
        if (!(value instanceof Collection) || !value.isEmpty()) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                if (StringsKt.equals(((UpdateMirror) it.next()).getPrefix(), strNormalizePrefix, true)) {
                    return UpdateMirrorError.Duplicate;
                }
            }
        }
        return commit(this._enabled.getValue().booleanValue(), CollectionsKt.plus((Collection<? extends UpdateMirror>) this._mirrors.getValue(), new UpdateMirror(this.ids.invoke(), strDisplayName, strNormalizePrefix)));
    }

    public final synchronized UpdateMirrorError update(String id, String name, String prefix) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        UpdateMirrorError updateMirrorErrorGuard = guard();
        if (updateMirrorErrorGuard != null) {
            return updateMirrorErrorGuard;
        }
        String strNormalizePrefix = UpdateMirrors.INSTANCE.normalizePrefix(prefix);
        if (strNormalizePrefix == null) {
            return UpdateMirrorError.InvalidPrefix;
        }
        String strDisplayName = displayName(name, strNormalizePrefix);
        if (strDisplayName == null) {
            return UpdateMirrorError.InvalidName;
        }
        Iterator<UpdateMirror> it = this._mirrors.getValue().iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (Intrinsics.areEqual(it.next().getId(), id)) {
                break;
            }
            i2++;
        }
        int i3 = i2;
        if (i3 < 0) {
            return null;
        }
        List<UpdateMirror> value = this._mirrors.getValue();
        Iterable indices = CollectionsKt.getIndices(value);
        if (!(indices instanceof Collection) || !((Collection) indices).isEmpty()) {
            Iterator it2 = indices.iterator();
            while (it2.hasNext()) {
                int iNextInt = ((IntIterator) it2).nextInt();
                UpdateMirror updateMirror = value.get(iNextInt);
                if (iNextInt != i3 && StringsKt.equals(updateMirror.getPrefix(), strNormalizePrefix, true)) {
                    return UpdateMirrorError.Duplicate;
                }
            }
        }
        boolean zBooleanValue = this._enabled.getValue().booleanValue();
        List<UpdateMirror> value2 = this._mirrors.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value2, 10));
        for (Object obj : value2) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UpdateMirror updateMirrorCopy$default = (UpdateMirror) obj;
            if (i == i3) {
                updateMirrorCopy$default = UpdateMirror.copy$default(updateMirrorCopy$default, null, strDisplayName, strNormalizePrefix, 1, null);
            }
            arrayList.add(updateMirrorCopy$default);
            i = i4;
        }
        return commit(zBooleanValue, arrayList);
    }

    public final synchronized UpdateMirrorError delete(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        UpdateMirrorError updateMirrorErrorGuard = guard();
        if (updateMirrorErrorGuard != null) {
            return updateMirrorErrorGuard;
        }
        List<UpdateMirror> value = this._mirrors.getValue();
        if (!(value instanceof Collection) || !value.isEmpty()) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((UpdateMirror) it.next()).getId(), id)) {
                    boolean zBooleanValue = this._enabled.getValue().booleanValue();
                    List<UpdateMirror> value2 = this._mirrors.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : value2) {
                        if (!Intrinsics.areEqual(((UpdateMirror) obj).getId(), id)) {
                            arrayList.add(obj);
                        }
                    }
                    return commit(zBooleanValue, arrayList);
                }
            }
        }
        return null;
    }

    public final synchronized UpdateMirrorError reorder(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        UpdateMirrorError updateMirrorErrorGuard = guard();
        if (updateMirrorErrorGuard != null) {
            return updateMirrorErrorGuard;
        }
        List<UpdateMirror> value = this._mirrors.getValue();
        if (ids.size() == value.size()) {
            Set set = CollectionsKt.toSet(ids);
            List<UpdateMirror> list = value;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((UpdateMirror) it.next()).getId());
            }
            if (Intrinsics.areEqual(set, CollectionsKt.toSet(arrayList))) {
                List<UpdateMirror> list2 = value;
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
                for (Object obj : list2) {
                    linkedHashMap.put(((UpdateMirror) obj).getId(), obj);
                }
                List<String> list3 = ids;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((UpdateMirror) MapsKt.getValue(linkedHashMap, (String) it2.next()));
                }
                ArrayList arrayList3 = arrayList2;
                return Intrinsics.areEqual(arrayList3, value) ? null : commit(this._enabled.getValue().booleanValue(), arrayList3);
            }
        }
        return UpdateMirrorError.SaveFailed;
    }

    public final synchronized UpdateMirrorError resetDefaults() {
        return commit(this._enabled.getValue().booleanValue(), presets());
    }

    private final List<UpdateMirror> presets() {
        List<UpdateMirror> presets = UpdateMirrors.INSTANCE.getPRESETS();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(presets, 10));
        for (UpdateMirror updateMirror : presets) {
            arrayList.add(new UpdateMirror(this.ids.invoke(), updateMirror.getName(), updateMirror.getPrefix()));
        }
        return arrayList;
    }

    private final UpdateMirrorError guard() {
        ensureLoaded();
        if (this._unreadable.getValue().booleanValue()) {
            return UpdateMirrorError.Unreadable;
        }
        return null;
    }

    private final void publish(boolean enabled, List<UpdateMirror> mirrors) {
        this._enabled.setValue(Boolean.valueOf(enabled));
        this._mirrors.setValue(mirrors);
        this._unreadable.setValue(false);
        this.loaded = true;
    }

    private final UpdateMirrorError commit(boolean enabled, List<UpdateMirror> mirrors) {
        if (!write(enabled, mirrors)) {
            return UpdateMirrorError.SaveFailed;
        }
        publish(enabled, mirrors);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008f  */
    private final Read read() {
        Companion companion;
        String strText;
        String strText2;
        String strText3;
        String strNormalizePrefix;
        UpdateMirror updateMirror;
        Boolean booleanOrNull;
        if (!this.file.exists()) {
            return Read.Missing.INSTANCE;
        }
        if (!this.file.isFile()) {
            return Read.Failed.INSTANCE;
        }
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null));
            JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
            if (jsonObject == null) {
                return Read.Failed.INSTANCE;
            }
            Object obj = jsonObject.get((Object) PocketGuardManager.ENABLED);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            boolean zBooleanValue = (jsonPrimitive == null || (booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive)) == null) ? false : booleanOrNull.booleanValue();
            Object obj2 = jsonObject.get((Object) "mirrors");
            JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
            if (jsonArray == null) {
                jsonArray = new JsonArray(CollectionsKt.emptyList());
            }
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject2 == null || (strText = (companion = INSTANCE).text(jsonObject2, "id")) == null) {
                    updateMirror = null;
                } else {
                    if (StringsKt.isBlank(strText)) {
                        strText = null;
                    }
                    if (strText == null || (strText2 = companion.text(jsonObject2, "name")) == null) {
                        updateMirror = null;
                    } else {
                        if (StringsKt.isBlank(strText2)) {
                            strText2 = null;
                        }
                        if (strText2 == null || (strText3 = companion.text(jsonObject2, "prefix")) == null || (strNormalizePrefix = UpdateMirrors.INSTANCE.normalizePrefix(strText3)) == null) {
                            updateMirror = null;
                        } else {
                            updateMirror = new UpdateMirror(strText, strText2, strNormalizePrefix);
                        }
                    }
                }
                if (updateMirror != null) {
                    arrayList.add(updateMirror);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : arrayList) {
                if (hashSet.add(((UpdateMirror) obj3).getId())) {
                    arrayList2.add(obj3);
                }
            }
            return new Read.Ok(zBooleanValue, arrayList2);
        } catch (IOException unused) {
            return Read.Failed.INSTANCE;
        } catch (SerializationException unused2) {
            return Read.Failed.INSTANCE;
        }
    }

    private final boolean write(boolean enabled, List<UpdateMirror> mirrors) {
        File parentFile = this.file.getParentFile();
        if (parentFile == null) {
            return false;
        }
        if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
            return false;
        }
        try {
            Json json = storageJson;
            MirrorSettings mirrorSettings = new MirrorSettings(enabled, mirrors);
            json.getSerializersModule();
            String strEncodeToString = json.encodeToString(MirrorSettings.INSTANCE.serializer(), mirrorSettings);
            File file = new File(parentFile, this.file.getName() + ".tmp");
            FilesKt.writeText$default(file, strEncodeToString, null, 2, null);
            if (!file.renameTo(this.file)) {
                FilesKt.writeText$default(this.file, strEncodeToString, null, 2, null);
                file.delete();
            }
            return this.file.isFile();
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: compiled from: UpdateMirrors.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/about/UpdateMirrorStore$Read;", "", "Missing", "Ok", "Failed", "Lcom/wangzan101/mika/about/UpdateMirrorStore$Read$Failed;", "Lcom/wangzan101/mika/about/UpdateMirrorStore$Read$Missing;", "Lcom/wangzan101/mika/about/UpdateMirrorStore$Read$Ok;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private interface Read {

        /* JADX INFO: compiled from: UpdateMirrors.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/about/UpdateMirrorStore$Read$Missing;", "Lcom/wangzan101/mika/about/UpdateMirrorStore$Read;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Missing implements Read {
            public static final int $stable = 0;
            public static final Missing INSTANCE = new Missing();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Missing)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1592777389;
            }

            public String toString() {
                return "Missing";
            }

            private Missing() {
            }
        }

        /* JADX INFO: compiled from: UpdateMirrors.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/about/UpdateMirrorStore$Read$Ok;", "Lcom/wangzan101/mika/about/UpdateMirrorStore$Read;", PocketGuardManager.ENABLED, "", "mirrors", "", "Lcom/wangzan101/mika/about/UpdateMirror;", "<init>", "(ZLjava/util/List;)V", "getEnabled", "()Z", "getMirrors", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Ok implements Read {
            public static final int $stable = 8;
            private final boolean enabled;
            private final List<UpdateMirror> mirrors;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Ok copy$default(Ok ok, boolean z, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = ok.enabled;
                }
                if ((i & 2) != 0) {
                    list = ok.mirrors;
                }
                return ok.copy(z, list);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getEnabled() {
                return this.enabled;
            }

            public final List<UpdateMirror> component2() {
                return this.mirrors;
            }

            public final Ok copy(boolean enabled, List<UpdateMirror> mirrors) {
                Intrinsics.checkNotNullParameter(mirrors, "mirrors");
                return new Ok(enabled, mirrors);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Ok)) {
                    return false;
                }
                Ok ok = (Ok) other;
                return this.enabled == ok.enabled && Intrinsics.areEqual(this.mirrors, ok.mirrors);
            }

            public int hashCode() {
                return (Boolean.hashCode(this.enabled) * 31) + this.mirrors.hashCode();
            }

            public String toString() {
                return "Ok(enabled=" + this.enabled + ", mirrors=" + this.mirrors + ")";
            }

            public Ok(boolean z, List<UpdateMirror> mirrors) {
                Intrinsics.checkNotNullParameter(mirrors, "mirrors");
                this.enabled = z;
                this.mirrors = mirrors;
            }

            public final boolean getEnabled() {
                return this.enabled;
            }

            public final List<UpdateMirror> getMirrors() {
                return this.mirrors;
            }
        }

        /* JADX INFO: compiled from: UpdateMirrors.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/about/UpdateMirrorStore$Read$Failed;", "Lcom/wangzan101/mika/about/UpdateMirrorStore$Read;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements Read {
            public static final int $stable = 0;
            public static final Failed INSTANCE = new Failed();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failed)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1505850902;
            }

            public String toString() {
                return "Failed";
            }

            private Failed() {
            }
        }
    }

    private final String displayName(String name, String prefix) {
        String string = StringsKt.trim((CharSequence) name).toString();
        if (string.codePointCount(0, string.length()) > 40) {
            return null;
        }
        String strHost = string;
        if (strHost.length() == 0) {
            strHost = UpdateMirrors.INSTANCE.host(prefix);
        }
        return strHost;
    }

    /* JADX INFO: compiled from: UpdateMirrors.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J3\u0010\f\u001a\u00020\r\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\u000f2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u00020\r0\u0011H\u0082\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/about/UpdateMirrorStore$Companion;", "", "<init>", "()V", "FILE", "", "storageJson", "Lkotlinx/serialization/json/Json;", "text", "o", "Lkotlinx/serialization/json/JsonObject;", "key", "anyIndexed", "", ExifInterface.GPS_DIRECTION_TRUE, "", "predicate", "Lkotlin/Function2;", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String text(JsonObject o, String key) {
            Object obj = o.get((Object) key);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null) {
                return null;
            }
            if (!jsonPrimitive.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                return jsonPrimitive.getContent();
            }
            return null;
        }

        private final <T> boolean anyIndexed(List<? extends T> list, Function2<? super Integer, ? super T, Boolean> function2) {
            Iterable indices = CollectionsKt.getIndices(list);
            if ((indices instanceof Collection) && ((Collection) indices).isEmpty()) {
                return false;
            }
            Iterator<T> it = indices.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                if (function2.invoke(Integer.valueOf(iNextInt), list.get(iNextInt)).booleanValue()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit storageJson$lambda$21(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }
}
