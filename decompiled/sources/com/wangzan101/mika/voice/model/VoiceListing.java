package com.wangzan101.mika.voice.model;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceModelLists.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bHÆ\u0003J?\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceListing;", "", "models", "", "Lcom/wangzan101/mika/voice/model/ListedModel;", "voices", "", "voiceNames", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/Map;)V", "getModels", "()Ljava/util/List;", "getVoices", "getVoiceNames", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VoiceListing {
    public static final int $stable = 8;
    private final List<ListedModel> models;
    private final Map<String, String> voiceNames;
    private final List<String> voices;

    public VoiceListing() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoiceListing copy$default(VoiceListing voiceListing, List list, List list2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            list = voiceListing.models;
        }
        if ((i & 2) != 0) {
            list2 = voiceListing.voices;
        }
        if ((i & 4) != 0) {
            map = voiceListing.voiceNames;
        }
        return voiceListing.copy(list, list2, map);
    }

    public final List<ListedModel> component1() {
        return this.models;
    }

    public final List<String> component2() {
        return this.voices;
    }

    public final Map<String, String> component3() {
        return this.voiceNames;
    }

    public final VoiceListing copy(List<ListedModel> models, List<String> voices, Map<String, String> voiceNames) {
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(voices, "voices");
        Intrinsics.checkNotNullParameter(voiceNames, "voiceNames");
        return new VoiceListing(models, voices, voiceNames);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceListing)) {
            return false;
        }
        VoiceListing voiceListing = (VoiceListing) other;
        return Intrinsics.areEqual(this.models, voiceListing.models) && Intrinsics.areEqual(this.voices, voiceListing.voices) && Intrinsics.areEqual(this.voiceNames, voiceListing.voiceNames);
    }

    public int hashCode() {
        return (((this.models.hashCode() * 31) + this.voices.hashCode()) * 31) + this.voiceNames.hashCode();
    }

    public String toString() {
        return "VoiceListing(models=" + this.models + ", voices=" + this.voices + ", voiceNames=" + this.voiceNames + ")";
    }

    public VoiceListing(List<ListedModel> models, List<String> voices, Map<String, String> voiceNames) {
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(voices, "voices");
        Intrinsics.checkNotNullParameter(voiceNames, "voiceNames");
        this.models = models;
        this.voices = voices;
        this.voiceNames = voiceNames;
    }

    public /* synthetic */ VoiceListing(List list, List list2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? MapsKt.emptyMap() : map);
    }

    public final List<ListedModel> getModels() {
        return this.models;
    }

    public final List<String> getVoices() {
        return this.voices;
    }

    public final Map<String, String> getVoiceNames() {
        return this.voiceNames;
    }
}
