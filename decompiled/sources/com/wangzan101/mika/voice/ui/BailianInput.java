package com.wangzan101.mika.voice.ui;

import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.AsrLanguage;
import com.wangzan101.mika.voice.BailianRegion;
import com.wangzan101.mika.voice.model.VoiceVendors;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LiveSpeechSetup.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/voice/ui/BailianInput;", "", "key", "", ProviderStore.USE_MODEL, VoiceVendors.F_REGION, "Lcom/wangzan101/mika/voice/BailianRegion;", VoiceVendors.F_WORKSPACE, "language", "Lcom/wangzan101/mika/voice/AsrLanguage;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/voice/BailianRegion;Ljava/lang/String;Lcom/wangzan101/mika/voice/AsrLanguage;)V", "getKey", "()Ljava/lang/String;", "getModel", "getRegion", "()Lcom/wangzan101/mika/voice/BailianRegion;", "getWorkspace", "getLanguage", "()Lcom/wangzan101/mika/voice/AsrLanguage;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BailianInput {
    public static final int $stable = 0;
    private final String key;
    private final AsrLanguage language;
    private final String model;
    private final BailianRegion region;
    private final String workspace;

    public static /* synthetic */ BailianInput copy$default(BailianInput bailianInput, String str, String str2, BailianRegion bailianRegion, String str3, AsrLanguage asrLanguage, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bailianInput.key;
        }
        if ((i & 2) != 0) {
            str2 = bailianInput.model;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            bailianRegion = bailianInput.region;
        }
        BailianRegion bailianRegion2 = bailianRegion;
        if ((i & 8) != 0) {
            str3 = bailianInput.workspace;
        }
        String str5 = str3;
        if ((i & 16) != 0) {
            asrLanguage = bailianInput.language;
        }
        return bailianInput.copy(str, str4, bailianRegion2, str5, asrLanguage);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BailianRegion getRegion() {
        return this.region;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWorkspace() {
        return this.workspace;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AsrLanguage getLanguage() {
        return this.language;
    }

    public final BailianInput copy(String key, String model, BailianRegion region, String workspace, AsrLanguage language) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(language, "language");
        return new BailianInput(key, model, region, workspace, language);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BailianInput)) {
            return false;
        }
        BailianInput bailianInput = (BailianInput) other;
        return Intrinsics.areEqual(this.key, bailianInput.key) && Intrinsics.areEqual(this.model, bailianInput.model) && this.region == bailianInput.region && Intrinsics.areEqual(this.workspace, bailianInput.workspace) && this.language == bailianInput.language;
    }

    public int hashCode() {
        return (((((((this.key.hashCode() * 31) + this.model.hashCode()) * 31) + this.region.hashCode()) * 31) + this.workspace.hashCode()) * 31) + this.language.hashCode();
    }

    public String toString() {
        return "BailianInput(key=" + this.key + ", model=" + this.model + ", region=" + this.region + ", workspace=" + this.workspace + ", language=" + this.language + ")";
    }

    public BailianInput(String key, String model, BailianRegion region, String workspace, AsrLanguage language) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(language, "language");
        this.key = key;
        this.model = model;
        this.region = region;
        this.workspace = workspace;
        this.language = language;
    }

    public /* synthetic */ BailianInput(String str, String str2, BailianRegion bailianRegion, String str3, AsrLanguage asrLanguage, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, bailianRegion, str3, (i & 16) != 0 ? AsrLanguage.Auto : asrLanguage);
    }

    public final String getKey() {
        return this.key;
    }

    public final AsrLanguage getLanguage() {
        return this.language;
    }

    public final String getModel() {
        return this.model;
    }

    public final BailianRegion getRegion() {
        return this.region;
    }

    public final String getWorkspace() {
        return this.workspace;
    }
}
