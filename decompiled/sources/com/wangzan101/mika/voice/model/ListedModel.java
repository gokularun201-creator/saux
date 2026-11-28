package com.wangzan101.mika.voice.model;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceModelLists.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003JS\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/voice/model/ListedModel;", "", "id", "", "name", "caps", "", "Lcom/wangzan101/mika/voice/model/VoiceCapability;", "voices", "", "voiceNames", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/List;Ljava/util/Map;)V", "getId", "()Ljava/lang/String;", "getName", "getCaps", "()Ljava/util/Set;", "getVoices", "()Ljava/util/List;", "getVoiceNames", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ListedModel {
    public static final int $stable = 8;
    private final Set<VoiceCapability> caps;
    private final String id;
    private final String name;
    private final Map<String, String> voiceNames;
    private final List<String> voices;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ListedModel copy$default(ListedModel listedModel, String str, String str2, Set set, List list, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = listedModel.id;
        }
        if ((i & 2) != 0) {
            str2 = listedModel.name;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            set = listedModel.caps;
        }
        Set set2 = set;
        if ((i & 8) != 0) {
            list = listedModel.voices;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            map = listedModel.voiceNames;
        }
        return listedModel.copy(str, str3, set2, list2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final Set<VoiceCapability> component3() {
        return this.caps;
    }

    public final List<String> component4() {
        return this.voices;
    }

    public final Map<String, String> component5() {
        return this.voiceNames;
    }

    public final ListedModel copy(String id, String name, Set<? extends VoiceCapability> caps, List<String> voices, Map<String, String> voiceNames) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(caps, "caps");
        Intrinsics.checkNotNullParameter(voices, "voices");
        Intrinsics.checkNotNullParameter(voiceNames, "voiceNames");
        return new ListedModel(id, name, caps, voices, voiceNames);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListedModel)) {
            return false;
        }
        ListedModel listedModel = (ListedModel) other;
        return Intrinsics.areEqual(this.id, listedModel.id) && Intrinsics.areEqual(this.name, listedModel.name) && Intrinsics.areEqual(this.caps, listedModel.caps) && Intrinsics.areEqual(this.voices, listedModel.voices) && Intrinsics.areEqual(this.voiceNames, listedModel.voiceNames);
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.caps.hashCode()) * 31) + this.voices.hashCode()) * 31) + this.voiceNames.hashCode();
    }

    public String toString() {
        return "ListedModel(id=" + this.id + ", name=" + this.name + ", caps=" + this.caps + ", voices=" + this.voices + ", voiceNames=" + this.voiceNames + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ListedModel(String id, String name, Set<? extends VoiceCapability> caps, List<String> voices, Map<String, String> voiceNames) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(caps, "caps");
        Intrinsics.checkNotNullParameter(voices, "voices");
        Intrinsics.checkNotNullParameter(voiceNames, "voiceNames");
        this.id = id;
        this.name = name;
        this.caps = caps;
        this.voices = voices;
        this.voiceNames = voiceNames;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public /* synthetic */ ListedModel(String str, String str2, Set set, List list, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? str : str2, (i & 4) != 0 ? SetsKt.emptySet() : set, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? MapsKt.emptyMap() : map);
    }

    public final Set<VoiceCapability> getCaps() {
        return this.caps;
    }

    public final List<String> getVoices() {
        return this.voices;
    }

    public final Map<String, String> getVoiceNames() {
        return this.voiceNames;
    }
}
