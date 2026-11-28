package com.wangzan101.mika.voice.ui;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.voice.AsrLanguage;
import com.wangzan101.mika.voice.BailianRegion;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LiveSpeechSetup.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\b\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u0015\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003Jq\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/voice/ui/FunAsrSaved;", "", ImagesContract.URL, "", "keys", "", "Lcom/wangzan101/mika/voice/BailianRegion;", "models", "", "workspaces", "localLanguage", "Lcom/wangzan101/mika/voice/AsrLanguage;", "languages", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/util/Map;Ljava/util/Map;Lcom/wangzan101/mika/voice/AsrLanguage;Ljava/util/Map;)V", "getUrl", "()Ljava/lang/String;", "getKeys", "()Ljava/util/Set;", "getModels", "()Ljava/util/Map;", "getWorkspaces", "getLocalLanguage", "()Lcom/wangzan101/mika/voice/AsrLanguage;", "getLanguages", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FunAsrSaved {
    public static final int $stable = 8;
    private final Set<BailianRegion> keys;
    private final Map<BailianRegion, AsrLanguage> languages;
    private final AsrLanguage localLanguage;
    private final Map<BailianRegion, String> models;
    private final String url;
    private final Map<BailianRegion, String> workspaces;

    public FunAsrSaved() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FunAsrSaved copy$default(FunAsrSaved funAsrSaved, String str, Set set, Map map, Map map2, AsrLanguage asrLanguage, Map map3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = funAsrSaved.url;
        }
        if ((i & 2) != 0) {
            set = funAsrSaved.keys;
        }
        Set set2 = set;
        if ((i & 4) != 0) {
            map = funAsrSaved.models;
        }
        Map map4 = map;
        if ((i & 8) != 0) {
            map2 = funAsrSaved.workspaces;
        }
        Map map5 = map2;
        if ((i & 16) != 0) {
            asrLanguage = funAsrSaved.localLanguage;
        }
        AsrLanguage asrLanguage2 = asrLanguage;
        if ((i & 32) != 0) {
            map3 = funAsrSaved.languages;
        }
        return funAsrSaved.copy(str, set2, map4, map5, asrLanguage2, map3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final Set<BailianRegion> component2() {
        return this.keys;
    }

    public final Map<BailianRegion, String> component3() {
        return this.models;
    }

    public final Map<BailianRegion, String> component4() {
        return this.workspaces;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AsrLanguage getLocalLanguage() {
        return this.localLanguage;
    }

    public final Map<BailianRegion, AsrLanguage> component6() {
        return this.languages;
    }

    public final FunAsrSaved copy(String url, Set<? extends BailianRegion> keys, Map<BailianRegion, String> models, Map<BailianRegion, String> workspaces, AsrLanguage localLanguage, Map<BailianRegion, ? extends AsrLanguage> languages) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(workspaces, "workspaces");
        Intrinsics.checkNotNullParameter(localLanguage, "localLanguage");
        Intrinsics.checkNotNullParameter(languages, "languages");
        return new FunAsrSaved(url, keys, models, workspaces, localLanguage, languages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FunAsrSaved)) {
            return false;
        }
        FunAsrSaved funAsrSaved = (FunAsrSaved) other;
        return Intrinsics.areEqual(this.url, funAsrSaved.url) && Intrinsics.areEqual(this.keys, funAsrSaved.keys) && Intrinsics.areEqual(this.models, funAsrSaved.models) && Intrinsics.areEqual(this.workspaces, funAsrSaved.workspaces) && this.localLanguage == funAsrSaved.localLanguage && Intrinsics.areEqual(this.languages, funAsrSaved.languages);
    }

    public int hashCode() {
        String str = this.url;
        return ((((((((((str == null ? 0 : str.hashCode()) * 31) + this.keys.hashCode()) * 31) + this.models.hashCode()) * 31) + this.workspaces.hashCode()) * 31) + this.localLanguage.hashCode()) * 31) + this.languages.hashCode();
    }

    public String toString() {
        return "FunAsrSaved(url=" + this.url + ", keys=" + this.keys + ", models=" + this.models + ", workspaces=" + this.workspaces + ", localLanguage=" + this.localLanguage + ", languages=" + this.languages + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FunAsrSaved(String str, Set<? extends BailianRegion> keys, Map<BailianRegion, String> models, Map<BailianRegion, String> workspaces, AsrLanguage localLanguage, Map<BailianRegion, ? extends AsrLanguage> languages) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(workspaces, "workspaces");
        Intrinsics.checkNotNullParameter(localLanguage, "localLanguage");
        Intrinsics.checkNotNullParameter(languages, "languages");
        this.url = str;
        this.keys = keys;
        this.models = models;
        this.workspaces = workspaces;
        this.localLanguage = localLanguage;
        this.languages = languages;
    }

    public final String getUrl() {
        return this.url;
    }

    public /* synthetic */ FunAsrSaved(String str, Set set, Map map, Map map2, AsrLanguage asrLanguage, Map map3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? SetsKt.emptySet() : set, (i & 4) != 0 ? MapsKt.emptyMap() : map, (i & 8) != 0 ? MapsKt.emptyMap() : map2, (i & 16) != 0 ? AsrLanguage.Auto : asrLanguage, (i & 32) != 0 ? MapsKt.emptyMap() : map3);
    }

    public final Set<BailianRegion> getKeys() {
        return this.keys;
    }

    public final Map<BailianRegion, String> getModels() {
        return this.models;
    }

    public final Map<BailianRegion, String> getWorkspaces() {
        return this.workspaces;
    }

    public final AsrLanguage getLocalLanguage() {
        return this.localLanguage;
    }

    public final Map<BailianRegion, AsrLanguage> getLanguages() {
        return this.languages;
    }
}
