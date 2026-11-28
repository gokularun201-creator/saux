package com.wangzan101.mika.calls;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.core.os.EnvironmentCompat;
import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.settings.KeyCipher;
import com.wangzan101.mika.settings.KeyCipherKt;
import com.wangzan101.mika.voice.model.LegacyRealtimeProfileSnapshot;
import com.wangzan101.mika.voice.model.LegacyRealtimeSnapshot;
import com.wangzan101.mika.voice.model.VoiceCredentials;
import java.net.URI;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: CallVoiceProfiles.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001?B-\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u001d\u001a\u00020\u001cJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\bJ\u001a\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00122\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#J\u0016\u0010$\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010&\u001a\u00020\bJ\u0016\u0010'\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001cJ(\u0010)\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u001c2\b\b\u0002\u0010-\u001a\u00020\bJ \u0010.\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010*\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020\bJ\u0010\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u001f\u001a\u00020\bJ\u0017\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0002\b2J%\u00103\u001a\u00020\u001c2\u0006\u00104\u001a\u0002052\u000e\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u0007H\u0000¢\u0006\u0002\b7J$\u00108\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020\b2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120:H\u0002J\u0010\u0010;\u001a\u00020%2\u0006\u0010<\u001a\u00020\u000eH\u0002J\u0010\u0010=\u001a\u00020%2\u0006\u0010!\u001a\u00020\u0012H\u0002J\u0018\u0010>\u001a\u00020\b2\u0006\u0010*\u001a\u00020+2\u0006\u0010-\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/wangzan101/mika/calls/CallVoiceProfileStore;", "", "backend", "Lcom/wangzan101/mika/calls/CallVoiceProfileBackend;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "newId", "Lkotlin/Function0;", "", "<init>", "(Lcom/wangzan101/mika/calls/CallVoiceProfileBackend;Lcom/wangzan101/mika/settings/KeyCipher;Lkotlin/jvm/functions/Function0;)V", "json", "Lkotlinx/serialization/json/Json;", "stored", "Lcom/wangzan101/mika/calls/StoredVoiceProfiles;", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "revision", "", "getRevision", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "loaded", "", "load", "get", "id", "save", Scopes.PROFILE, "credentials", "Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", "delete", "", "activeId", "markConnectionTested", "tested", "markAudioVerified", "mode", "Lcom/wangzan101/mika/calls/CallAudioMode;", "verified", "fingerprint", "isAudioVerified", "legacySnapshot", "Lcom/wangzan101/mika/voice/model/LegacyRealtimeSnapshot;", "activeProfileId", "legacySnapshot$app_release", "migrateLegacy", "config", "Lcom/wangzan101/mika/calls/CallConfig;", "readCredentials", "migrateLegacy$app_release", "edit", "change", "Lkotlin/Function1;", "persist", HelperHandoff.KEY_NEXT, "validate", "verificationKey", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallVoiceProfileStore {
    private static final int MAX_STORAGE_CHARS = 500000;
    private final CallVoiceProfileBackend backend;
    private final KeyCipher cipher;
    private final Json json;
    private boolean loaded;
    private final MutableStateFlow<List<CallVoiceProfile>> mutable;
    private final Function0<String> newId;
    private final MutableStateFlow<Long> revision;
    private final StateFlow<List<CallVoiceProfile>> state;
    private StoredVoiceProfiles stored;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public CallVoiceProfileStore(CallVoiceProfileBackend backend, KeyCipher keyCipher, Function0<String> newId) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(newId, "newId");
        this.backend = backend;
        this.cipher = keyCipher;
        this.newId = newId;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.calls.CallVoiceProfileStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallVoiceProfileStore.json$lambda$1((JsonBuilder) obj);
            }
        }, 1, null);
        this.stored = new StoredVoiceProfiles((List) null, (Map) (null == true ? 1 : 0), 3, (DefaultConstructorMarker) (null == true ? 1 : 0));
        MutableStateFlow<List<CallVoiceProfile>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.mutable = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        this.revision = StateFlowKt.MutableStateFlow(0L);
    }

    public /* synthetic */ CallVoiceProfileStore(CallVoiceProfileBackend callVoiceProfileBackend, KeyCipher keyCipher, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(callVoiceProfileBackend, (i & 2) != 0 ? null : keyCipher, (i & 4) != 0 ? new Function0() { // from class: com.wangzan101.mika.calls.CallVoiceProfileStore$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CallVoiceProfileStore._init_$lambda$0();
            }
        } : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0() {
        return UUID.randomUUID().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$1(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final StateFlow<List<CallVoiceProfile>> getState() {
        return this.state;
    }

    public final MutableStateFlow<Long> getRevision() {
        return this.revision;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0071 A[Catch: Exception -> 0x010c, all -> 0x010f, TryCatch #0 {Exception -> 0x010c, blocks: (B:8:0x0008, B:10:0x0010, B:13:0x001a, B:14:0x0025, B:17:0x0029, B:29:0x005c, B:32:0x0077, B:34:0x0085, B:35:0x009e, B:37:0x00a4, B:38:0x00b2, B:40:0x00ca, B:41:0x00d6, B:43:0x00dc, B:44:0x00e6, B:45:0x00f4, B:46:0x00ff, B:47:0x0100, B:48:0x010b, B:31:0x0071, B:20:0x002e, B:23:0x004b, B:25:0x0050, B:26:0x0058), top: B:55:0x0008 }] */
    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized boolean load() {
        StoredVoiceProfiles storedVoiceProfiles;
        boolean z = true;
        if (this.loaded) {
            return true;
        }
        try {
            String str = this.backend.read();
            if (str != null && str.length() > MAX_STORAGE_CHARS) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            List list = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (str != null) {
                KeyCipher keyCipher = this.cipher;
                if (keyCipher != null) {
                    byte[] bArrDecode = Base64.getDecoder().decode(str);
                    Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                    byte[] bArrDecrypt = keyCipher.decrypt(bArrDecode);
                    try {
                        str = new String(bArrDecrypt, Charsets.UTF_8);
                        ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
                    } catch (Throwable th) {
                        ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
                        throw th;
                    }
                }
            } else {
                str = null;
            }
            if (str != null) {
                Json json = this.json;
                json.getSerializersModule();
                storedVoiceProfiles = (StoredVoiceProfiles) json.decodeFromString(StoredVoiceProfiles.INSTANCE.serializer(), str);
                if (storedVoiceProfiles == null) {
                    storedVoiceProfiles = new StoredVoiceProfiles(list, (Map) (objArr2 == true ? 1 : 0), 3, (DefaultConstructorMarker) (objArr == true ? 1 : 0));
                }
            } else {
                storedVoiceProfiles = new StoredVoiceProfiles(list, (Map) (objArr2 == true ? 1 : 0), 3, (DefaultConstructorMarker) (objArr == true ? 1 : 0));
            }
            this.stored = storedVoiceProfiles;
            if (storedVoiceProfiles.getProfiles().size() > 20) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            List<CallVoiceProfile> profiles = this.stored.getProfiles();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(profiles, 10));
            Iterator<T> it = profiles.iterator();
            while (it.hasNext()) {
                arrayList.add(((CallVoiceProfile) it.next()).getId());
            }
            if (CollectionsKt.distinct(arrayList).size() != this.stored.getProfiles().size()) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            Iterator<T> it2 = this.stored.getProfiles().iterator();
            while (it2.hasNext()) {
                validate((CallVoiceProfile) it2.next());
            }
            this.mutable.setValue(this.stored.getProfiles());
            this.loaded = true;
            return z;
        } catch (Exception unused) {
            z = false;
        }
    }

    public final synchronized CallVoiceProfile get(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Object obj = null;
        if (!load()) {
            return null;
        }
        for (Object obj2 : this.stored.getProfiles()) {
            if (Intrinsics.areEqual(((CallVoiceProfile) obj2).getId(), id)) {
                obj = obj2;
                break;
            }
        }
        return (CallVoiceProfile) obj;
    }

    public static /* synthetic */ CallVoiceProfile save$default(CallVoiceProfileStore callVoiceProfileStore, CallVoiceProfile callVoiceProfile, VolcRealtimeCredentials volcRealtimeCredentials, int i, Object obj) {
        if ((i & 2) != 0) {
            volcRealtimeCredentials = null;
        }
        return callVoiceProfileStore.save(callVoiceProfile, volcRealtimeCredentials);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    public final synchronized CallVoiceProfile save(CallVoiceProfile profile, VolcRealtimeCredentials credentials) {
        Object next;
        StoredVoiceCredentials storedVoiceCredentials;
        boolean z;
        Set<String> audioVerifications;
        CallVoiceProfile callVoiceProfileCopy;
        ArrayList arrayListPlus;
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (!load()) {
            throw new IllegalStateException("无法读取实时语音配置".toString());
        }
        if (credentials != null && !credentials.getValid()) {
            throw new IllegalArgumentException("实时语音凭据不完整".toString());
        }
        String id = profile.getId();
        Function0<String> function0 = this.newId;
        if (StringsKt.isBlank(id)) {
            id = function0.invoke();
        }
        String str = id;
        Iterator<T> it = this.stored.getProfiles().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((CallVoiceProfile) next).getId(), str));
        CallVoiceProfile callVoiceProfile = (CallVoiceProfile) next;
        if (callVoiceProfile != null && callVoiceProfile.getProtocol() != profile.getProtocol()) {
            throw new IllegalArgumentException("请为其他服务商新建配置".toString());
        }
        if (profile.getProtocol() == CallVoiceProtocol.OPENAI_REALTIME && credentials != null && StringsKt.isBlank(credentials.getApiKey())) {
            throw new IllegalArgumentException("请填写 OpenAI API Key".toString());
        }
        String string = StringsKt.trim((CharSequence) profile.getName()).toString();
        String string2 = StringsKt.trim((CharSequence) profile.getEndpoint()).toString();
        String string3 = StringsKt.trim((CharSequence) profile.getModel()).toString();
        String string4 = StringsKt.trim((CharSequence) profile.getSpeaker()).toString();
        if (StringsKt.isBlank(string4)) {
            string4 = profile.getProtocol() == CallVoiceProtocol.OPENAI_REALTIME ? OpenAiCallProtocol.VOICE : VolcRealtimeConfig.DEFAULT_SPEAKER;
        }
        CallVoiceProfile callVoiceProfileCopy2 = profile.copy((255 & 1) != 0 ? profile.id : str, (255 & 2) != 0 ? profile.name : string, (255 & 4) != 0 ? profile.protocol : null, (255 & 8) != 0 ? profile.endpoint : string2, (255 & 16) != 0 ? profile.model : string3, (255 & 32) != 0 ? profile.speaker : string4, (255 & 64) != 0 ? profile.credentialsConfigured : false, (255 & 128) != 0 ? profile.connectionTested : false, (255 & 256) != 0 ? profile.audioVerifications : null);
        validate(callVoiceProfileCopy2);
        if (this.stored.getProfiles().size() >= 20 && callVoiceProfile == null) {
            throw new IllegalArgumentException("最多保存 20 套实时语音配置".toString());
        }
        boolean z2 = (callVoiceProfile == null || (callVoiceProfile.getProtocol() == callVoiceProfileCopy2.getProtocol() && Intrinsics.areEqual(callVoiceProfile.getEndpoint(), callVoiceProfileCopy2.getEndpoint()) && Intrinsics.areEqual(callVoiceProfile.getModel(), callVoiceProfileCopy2.getModel()))) ? false : true;
        if (credentials != null) {
            storedVoiceCredentials = new StoredVoiceCredentials(credentials.getApiKey(), credentials.getAppId(), credentials.getAccessKey());
        } else {
            storedVoiceCredentials = this.stored.getCredentials().get(str);
        }
        boolean z3 = storedVoiceCredentials != null && new VolcRealtimeCredentials(storedVoiceCredentials.getApiKey(), storedVoiceCredentials.getAppId(), storedVoiceCredentials.getAccessKey()).getValid();
        if (z2 || credentials != null) {
            z = false;
        } else if (callVoiceProfile != null ? callVoiceProfile.getConnectionTested() : callVoiceProfileCopy2.getConnectionTested()) {
            z = true;
        } else {
            z = false;
        }
        if (callVoiceProfile == null || (audioVerifications = callVoiceProfile.getAudioVerifications()) == null) {
            audioVerifications = callVoiceProfileCopy2.getAudioVerifications();
        }
        callVoiceProfileCopy = callVoiceProfileCopy2.copy((255 & 1) != 0 ? callVoiceProfileCopy2.id : null, (255 & 2) != 0 ? callVoiceProfileCopy2.name : null, (255 & 4) != 0 ? callVoiceProfileCopy2.protocol : null, (255 & 8) != 0 ? callVoiceProfileCopy2.endpoint : null, (255 & 16) != 0 ? callVoiceProfileCopy2.model : null, (255 & 32) != 0 ? callVoiceProfileCopy2.speaker : null, (255 & 64) != 0 ? callVoiceProfileCopy2.credentialsConfigured : z3, (255 & 128) != 0 ? callVoiceProfileCopy2.connectionTested : z, (255 & 256) != 0 ? callVoiceProfileCopy2.audioVerifications : audioVerifications);
        if (callVoiceProfile == null) {
            arrayListPlus = CollectionsKt.plus((Collection<? extends CallVoiceProfile>) this.stored.getProfiles(), callVoiceProfileCopy);
        } else {
            List<CallVoiceProfile> profiles = this.stored.getProfiles();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(profiles, 10));
            for (CallVoiceProfile callVoiceProfile2 : profiles) {
                if (Intrinsics.areEqual(callVoiceProfile2.getId(), str)) {
                    callVoiceProfile2 = callVoiceProfileCopy;
                }
                arrayList.add(callVoiceProfile2);
            }
            arrayListPlus = arrayList;
        }
        Map mutableMap = MapsKt.toMutableMap(this.stored.getCredentials());
        if (z3) {
            Intrinsics.checkNotNull(storedVoiceCredentials);
            mutableMap.put(str, storedVoiceCredentials);
        } else {
            mutableMap.remove(str);
        }
        persist(new StoredVoiceProfiles(arrayListPlus, MapsKt.toMap(mutableMap)));
        return callVoiceProfileCopy;
    }

    public final synchronized void delete(String id, String activeId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(activeId, "activeId");
        if (!load()) {
            throw new IllegalStateException("无法读取实时语音配置".toString());
        }
        if (Intrinsics.areEqual(id, activeId)) {
            throw new IllegalArgumentException("请先选择另一套默认配置".toString());
        }
        List<CallVoiceProfile> profiles = this.stored.getProfiles();
        if (!(profiles instanceof Collection) || !profiles.isEmpty()) {
            Iterator<T> it = profiles.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((CallVoiceProfile) it.next()).getId(), id)) {
                    List<CallVoiceProfile> profiles2 = this.stored.getProfiles();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : profiles2) {
                        if (!Intrinsics.areEqual(((CallVoiceProfile) obj).getId(), id)) {
                            arrayList.add(obj);
                        }
                    }
                    persist(new StoredVoiceProfiles(arrayList, MapsKt.minus(this.stored.getCredentials(), id)));
                }
            }
        }
        throw new IllegalArgumentException("实时语音配置不存在".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallVoiceProfile markConnectionTested$lambda$21(boolean z, CallVoiceProfile it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((255 & 1) != 0 ? it.id : null, (255 & 2) != 0 ? it.name : null, (255 & 4) != 0 ? it.protocol : null, (255 & 8) != 0 ? it.endpoint : null, (255 & 16) != 0 ? it.model : null, (255 & 32) != 0 ? it.speaker : null, (255 & 64) != 0 ? it.credentialsConfigured : false, (255 & 128) != 0 ? it.connectionTested : z, (255 & 256) != 0 ? it.audioVerifications : null);
    }

    public final synchronized void markConnectionTested(String id, final boolean tested) {
        Intrinsics.checkNotNullParameter(id, "id");
        edit(id, new Function1() { // from class: com.wangzan101.mika.calls.CallVoiceProfileStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallVoiceProfileStore.markConnectionTested$lambda$21(tested, (CallVoiceProfile) obj);
            }
        });
    }

    public static /* synthetic */ void markAudioVerified$default(CallVoiceProfileStore callVoiceProfileStore, String str, CallAudioMode callAudioMode, boolean z, String str2, int i, Object obj) {
        if ((i & 8) != 0 && (str2 = Build.FINGERPRINT) == null) {
            str2 = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        callVoiceProfileStore.markAudioVerified(str, callAudioMode, z, str2);
    }

    public final synchronized void markAudioVerified(String id, CallAudioMode mode, final boolean verified, String fingerprint) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
        final String strVerificationKey = verificationKey(mode, fingerprint);
        edit(id, new Function1() { // from class: com.wangzan101.mika.calls.CallVoiceProfileStore$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CallVoiceProfileStore.markAudioVerified$lambda$22(verified, strVerificationKey, (CallVoiceProfile) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallVoiceProfile markAudioVerified$lambda$22(boolean z, String str, CallVoiceProfile profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        return profile.copy((255 & 1) != 0 ? profile.id : null, (255 & 2) != 0 ? profile.name : null, (255 & 4) != 0 ? profile.protocol : null, (255 & 8) != 0 ? profile.endpoint : null, (255 & 16) != 0 ? profile.model : null, (255 & 32) != 0 ? profile.speaker : null, (255 & 64) != 0 ? profile.credentialsConfigured : false, (255 & 128) != 0 ? profile.connectionTested : false, (255 & 256) != 0 ? profile.audioVerifications : z ? SetsKt.plus(profile.getAudioVerifications(), str) : SetsKt.minus(profile.getAudioVerifications(), str));
    }

    public static /* synthetic */ boolean isAudioVerified$default(CallVoiceProfileStore callVoiceProfileStore, String str, CallAudioMode callAudioMode, String str2, int i, Object obj) {
        if ((i & 4) != 0 && (str2 = Build.FINGERPRINT) == null) {
            str2 = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        return callVoiceProfileStore.isAudioVerified(str, callAudioMode, str2);
    }

    public final synchronized boolean isAudioVerified(String id, CallAudioMode mode, String fingerprint) {
        boolean z;
        Set<String> audioVerifications;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
        CallVoiceProfile callVoiceProfile = get(id);
        z = false;
        if (callVoiceProfile != null && (audioVerifications = callVoiceProfile.getAudioVerifications()) != null && audioVerifications.contains(verificationKey(mode, fingerprint))) {
            z = true;
        }
        return z;
    }

    public final synchronized VolcRealtimeCredentials credentials(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (!load()) {
            return null;
        }
        StoredVoiceCredentials storedVoiceCredentials = this.stored.getCredentials().get(id);
        if (storedVoiceCredentials == null) {
            return null;
        }
        VolcRealtimeCredentials volcRealtimeCredentials = new VolcRealtimeCredentials(storedVoiceCredentials.getApiKey(), storedVoiceCredentials.getAppId(), storedVoiceCredentials.getAccessKey());
        return volcRealtimeCredentials.getValid() ? volcRealtimeCredentials : null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0057  */
    public final synchronized LegacyRealtimeSnapshot legacySnapshot$app_release(String activeProfileId) {
        ArrayList arrayList;
        VolcRealtimeCredentials volcRealtimeCredentials;
        if (!load()) {
            throw new IllegalStateException("Legacy realtime voice configuration is unreadable".toString());
        }
        List<CallVoiceProfile> profiles = this.stored.getProfiles();
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(profiles, 10));
        for (CallVoiceProfile callVoiceProfile : profiles) {
            StoredVoiceCredentials storedVoiceCredentials = this.stored.getCredentials().get(callVoiceProfile.getId());
            VoiceCredentials voiceCredentials = null;
            if (storedVoiceCredentials != null) {
                volcRealtimeCredentials = new VolcRealtimeCredentials(storedVoiceCredentials.getApiKey(), storedVoiceCredentials.getAppId(), storedVoiceCredentials.getAccessKey());
                if (!volcRealtimeCredentials.getValid()) {
                    volcRealtimeCredentials = null;
                }
            } else {
                volcRealtimeCredentials = null;
            }
            if (storedVoiceCredentials != null && volcRealtimeCredentials == null) {
                throw new IllegalStateException("Legacy realtime credentials are incomplete".toString());
            }
            if (callVoiceProfile.getCredentialsConfigured() && volcRealtimeCredentials == null) {
                throw new IllegalStateException("Legacy realtime credentials are missing".toString());
            }
            if (volcRealtimeCredentials != null) {
                voiceCredentials = new VoiceCredentials(volcRealtimeCredentials.getApiKey(), volcRealtimeCredentials.getAppId(), volcRealtimeCredentials.getAccessKey());
            }
            arrayList.add(new LegacyRealtimeProfileSnapshot(callVoiceProfile, voiceCredentials));
        }
        return new LegacyRealtimeSnapshot(arrayList, activeProfileId);
    }

    public final synchronized boolean migrateLegacy$app_release(CallConfig config, Function0<VolcRealtimeCredentials> readCredentials) {
        Object next;
        Set setEmptySet;
        ArrayList arrayListListOf;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(readCredentials, "readCredentials");
        if (!load()) {
            return false;
        }
        CallVoiceProfile callVoiceProfile = new CallVoiceProfile("default", "默认实时语音", (CallVoiceProtocol) null, (String) null, config.getModel(), config.getSpeaker(), false, false, (Set) null, 460, (DefaultConstructorMarker) null);
        Iterator<T> it = this.stored.getProfiles().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((CallVoiceProfile) next).getId(), callVoiceProfile.getId()));
        CallVoiceProfile callVoiceProfile2 = (CallVoiceProfile) next;
        if (!this.stored.getProfiles().isEmpty() && (callVoiceProfile2 == null || callVoiceProfile2.getCredentialsConfigured() || !Intrinsics.areEqual(callVoiceProfile2.getName(), callVoiceProfile.getName()) || callVoiceProfile2.getProtocol() != callVoiceProfile.getProtocol() || !Intrinsics.areEqual(callVoiceProfile2.getEndpoint(), callVoiceProfile.getEndpoint()) || !Intrinsics.areEqual(callVoiceProfile2.getModel(), callVoiceProfile.getModel()))) {
            return true;
        }
        VolcRealtimeCredentials volcRealtimeCredentialsInvoke = readCredentials.invoke();
        if (volcRealtimeCredentialsInvoke == null || !volcRealtimeCredentialsInvoke.getValid()) {
            volcRealtimeCredentialsInvoke = null;
        }
        if (callVoiceProfile2 != null && volcRealtimeCredentialsInvoke == null) {
            return true;
        }
        CallVoiceProfile callVoiceProfile3 = callVoiceProfile2 == null ? callVoiceProfile : callVoiceProfile2;
        boolean z = volcRealtimeCredentialsInvoke != null;
        boolean z2 = volcRealtimeCredentialsInvoke != null;
        Set<String> audioVerifications = callVoiceProfile2 != null ? callVoiceProfile2.getAudioVerifications() : null;
        if (audioVerifications == null) {
            audioVerifications = SetsKt.emptySet();
        }
        if (config.getAudioVerified()) {
            CallAudioMode audioMode = config.getAudioMode();
            String str = Build.FINGERPRINT;
            if (str == null) {
                str = EnvironmentCompat.MEDIA_UNKNOWN;
            }
            setEmptySet = SetsKt.setOf(verificationKey(audioMode, str));
        } else {
            setEmptySet = SetsKt.emptySet();
        }
        CallVoiceProfile callVoiceProfileCopy = callVoiceProfile3.copy((255 & 1) != 0 ? callVoiceProfile3.id : null, (255 & 2) != 0 ? callVoiceProfile3.name : null, (255 & 4) != 0 ? callVoiceProfile3.protocol : null, (255 & 8) != 0 ? callVoiceProfile3.endpoint : null, (255 & 16) != 0 ? callVoiceProfile3.model : null, (255 & 32) != 0 ? callVoiceProfile3.speaker : null, (255 & 64) != 0 ? callVoiceProfile3.credentialsConfigured : z, (255 & 128) != 0 ? callVoiceProfile3.connectionTested : z2, (255 & 256) != 0 ? callVoiceProfile3.audioVerifications : SetsKt.plus((Set) audioVerifications, (Iterable) setEmptySet));
        validate(callVoiceProfileCopy);
        if (callVoiceProfile2 == null) {
            arrayListListOf = CollectionsKt.listOf(callVoiceProfileCopy);
        } else {
            List<CallVoiceProfile> profiles = this.stored.getProfiles();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(profiles, 10));
            for (CallVoiceProfile callVoiceProfile4 : profiles) {
                if (Intrinsics.areEqual(callVoiceProfile4.getId(), callVoiceProfileCopy.getId())) {
                    callVoiceProfile4 = callVoiceProfileCopy;
                }
                arrayList.add(callVoiceProfile4);
            }
            arrayListListOf = arrayList;
        }
        persist(new StoredVoiceProfiles(arrayListListOf, volcRealtimeCredentialsInvoke == null ? this.stored.getCredentials() : MapsKt.plus(this.stored.getCredentials(), TuplesKt.to(callVoiceProfileCopy.getId(), new StoredVoiceCredentials(volcRealtimeCredentialsInvoke.getApiKey(), volcRealtimeCredentialsInvoke.getAppId(), volcRealtimeCredentialsInvoke.getAccessKey())))));
        return true;
    }

    private final void edit(String id, Function1<? super CallVoiceProfile, CallVoiceProfile> change) {
        Object next;
        if (!load()) {
            throw new IllegalStateException("无法读取实时语音配置".toString());
        }
        Iterator<T> it = this.stored.getProfiles().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((CallVoiceProfile) next).getId(), id));
        CallVoiceProfile callVoiceProfile = (CallVoiceProfile) next;
        if (callVoiceProfile == null) {
            return;
        }
        StoredVoiceProfiles storedVoiceProfiles = this.stored;
        List<CallVoiceProfile> profiles = storedVoiceProfiles.getProfiles();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(profiles, 10));
        for (CallVoiceProfile callVoiceProfileInvoke : profiles) {
            if (Intrinsics.areEqual(callVoiceProfileInvoke.getId(), id)) {
                callVoiceProfileInvoke = change.invoke(callVoiceProfile);
            }
            arrayList.add(callVoiceProfileInvoke);
        }
        persist(StoredVoiceProfiles.copy$default(storedVoiceProfiles, arrayList, null, 2, null));
    }

    private final void persist(StoredVoiceProfiles next) {
        Json json = this.json;
        json.getSerializersModule();
        byte[] bytes = json.encodeToString(StoredVoiceProfiles.INSTANCE.serializer(), next).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        try {
            String str = this.cipher == null ? new String(bytes, Charsets.UTF_8) : Base64.getEncoder().encodeToString(this.cipher.encrypt(bytes));
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            CallVoiceProfileBackend callVoiceProfileBackend = this.backend;
            Intrinsics.checkNotNull(str);
            if (!callVoiceProfileBackend.write(str)) {
                throw new IllegalStateException("无法保存实时语音配置".toString());
            }
            this.stored = next;
            this.mutable.setValue(next.getProfiles());
            MutableStateFlow<Long> mutableStateFlow = this.revision;
            mutableStateFlow.setValue(Long.valueOf(mutableStateFlow.getValue().longValue() + 1));
        } catch (Throwable th) {
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            throw th;
        }
    }

    private final void validate(CallVoiceProfile profile) {
        Object objM9749constructorimpl;
        String host;
        if (!new Regex("[A-Za-z0-9_-]{1,100}").matches(profile.getId())) {
            throw new IllegalArgumentException("配置编号无效".toString());
        }
        if (StringsKt.isBlank(profile.getName()) || profile.getName().length() > 64) {
            throw new IllegalArgumentException("配置名称需为 1–64 字".toString());
        }
        if (profile.getEndpoint().length() > 2048) {
            throw new IllegalArgumentException("接口地址过长".toString());
        }
        if (profile.getProtocol() == CallVoiceProtocol.OPENAI_REALTIME && !Intrinsics.areEqual(profile.getEndpoint(), OpenAiCallProtocol.ENDPOINT)) {
            throw new IllegalArgumentException("OpenAI 接口地址无效".toString());
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            CallVoiceProfileStore callVoiceProfileStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl(new URI(profile.getEndpoint()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        URI uri = (URI) objM9749constructorimpl;
        if (uri == null || !Intrinsics.areEqual(uri.getScheme(), "wss") || (host = uri.getHost()) == null || StringsKt.isBlank(host) || uri.getUserInfo() != null) {
            throw new IllegalArgumentException("接口地址必须是有效的 wss 地址".toString());
        }
        if (!StringsKt.isBlank(profile.getModel()) && profile.getModel().length() <= 128) {
            String model = profile.getModel();
            for (int i = 0; i < model.length(); i++) {
                char cCharAt = model.charAt(i);
                if ('!' <= cCharAt && cCharAt < 127) {
                }
            }
            if (profile.getSpeaker().length() <= 100) {
                String speaker = profile.getSpeaker();
                for (int i2 = 0; i2 < speaker.length(); i2++) {
                    char cCharAt2 = speaker.charAt(i2);
                    if (('a' <= cCharAt2 && cCharAt2 < '{') || (('A' <= cCharAt2 && cCharAt2 < '[') || (('0' <= cCharAt2 && cCharAt2 < ':') || StringsKt.contains$default((CharSequence) "_-", cCharAt2, false, 2, (Object) null)))) {
                    }
                }
                return;
            }
            throw new IllegalArgumentException("声音编号无效".toString());
        }
        throw new IllegalArgumentException("实时模型名称无效".toString());
    }

    private final String verificationKey(CallAudioMode mode, String fingerprint) {
        return mode.name() + ":" + fingerprint;
    }

    /* JADX INFO: compiled from: CallVoiceProfiles.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/calls/CallVoiceProfileStore$Companion;", "", "<init>", "()V", "MAX_STORAGE_CHARS", "", "create", "Lcom/wangzan101/mika/calls/CallVoiceProfileStore;", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CallVoiceProfileStore create(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            final SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("mika_call_voice_profiles", 0);
            return new CallVoiceProfileStore(new CallVoiceProfileBackend() { // from class: com.wangzan101.mika.calls.CallVoiceProfileStore$Companion$create$1
                @Override // com.wangzan101.mika.calls.CallVoiceProfileBackend
                public String read() {
                    return sharedPreferences.getString("encrypted_profiles_v1", null);
                }

                @Override // com.wangzan101.mika.calls.CallVoiceProfileBackend
                public boolean write(String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    return sharedPreferences.edit().putString("encrypted_profiles_v1", value).commit();
                }
            }, KeyCipherKt.KeystoreKeyCipher("mika-call-voice-profiles"), null, 4, null);
        }
    }
}
