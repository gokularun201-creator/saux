package com.wangzan101.mika.voice.ui;

import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceOptions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003JY\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010'\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/voice/ui/VoiceOption;", "", "ref", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/VoiceModel;", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/voice/ui/VoiceSource;", "traits", "", "Lcom/wangzan101/mika/voice/ui/VoiceTrait;", "verified", "", "provider", "Lcom/wangzan101/mika/settings/Provider;", "offer", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceModelRef;Lcom/wangzan101/mika/voice/model/VoiceModel;Lcom/wangzan101/mika/voice/ui/VoiceSource;Ljava/util/List;ZLcom/wangzan101/mika/settings/Provider;Lcom/wangzan101/mika/voice/model/VoiceModel;)V", "getRef", "()Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "getModel", "()Lcom/wangzan101/mika/voice/model/VoiceModel;", "getSource", "()Lcom/wangzan101/mika/voice/ui/VoiceSource;", "getTraits", "()Ljava/util/List;", "getVerified", "()Z", "getProvider", "()Lcom/wangzan101/mika/settings/Provider;", "getOffer", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VoiceOption {
    public static final int $stable = 8;
    private final VoiceModel model;
    private final VoiceModel offer;
    private final Provider provider;
    private final VoiceModelRef ref;
    private final VoiceSource source;
    private final List<VoiceTrait> traits;
    private final boolean verified;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoiceOption copy$default(VoiceOption voiceOption, VoiceModelRef voiceModelRef, VoiceModel voiceModel, VoiceSource voiceSource, List list, boolean z, Provider provider, VoiceModel voiceModel2, int i, Object obj) {
        if ((i & 1) != 0) {
            voiceModelRef = voiceOption.ref;
        }
        if ((i & 2) != 0) {
            voiceModel = voiceOption.model;
        }
        VoiceModel voiceModel3 = voiceModel;
        if ((i & 4) != 0) {
            voiceSource = voiceOption.source;
        }
        VoiceSource voiceSource2 = voiceSource;
        if ((i & 8) != 0) {
            list = voiceOption.traits;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            z = voiceOption.verified;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            provider = voiceOption.provider;
        }
        Provider provider2 = provider;
        if ((i & 64) != 0) {
            voiceModel2 = voiceOption.offer;
        }
        return voiceOption.copy(voiceModelRef, voiceModel3, voiceSource2, list2, z2, provider2, voiceModel2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VoiceModelRef getRef() {
        return this.ref;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VoiceModel getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VoiceSource getSource() {
        return this.source;
    }

    public final List<VoiceTrait> component4() {
        return this.traits;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getVerified() {
        return this.verified;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Provider getProvider() {
        return this.provider;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final VoiceModel getOffer() {
        return this.offer;
    }

    public final VoiceOption copy(VoiceModelRef ref, VoiceModel model, VoiceSource source, List<? extends VoiceTrait> traits, boolean verified, Provider provider, VoiceModel offer) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(traits, "traits");
        return new VoiceOption(ref, model, source, traits, verified, provider, offer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceOption)) {
            return false;
        }
        VoiceOption voiceOption = (VoiceOption) other;
        return Intrinsics.areEqual(this.ref, voiceOption.ref) && Intrinsics.areEqual(this.model, voiceOption.model) && Intrinsics.areEqual(this.source, voiceOption.source) && Intrinsics.areEqual(this.traits, voiceOption.traits) && this.verified == voiceOption.verified && Intrinsics.areEqual(this.provider, voiceOption.provider) && Intrinsics.areEqual(this.offer, voiceOption.offer);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.ref.hashCode() * 31) + this.model.hashCode()) * 31) + this.source.hashCode()) * 31) + this.traits.hashCode()) * 31) + Boolean.hashCode(this.verified)) * 31;
        Provider provider = this.provider;
        int iHashCode2 = (iHashCode + (provider == null ? 0 : provider.hashCode())) * 31;
        VoiceModel voiceModel = this.offer;
        return iHashCode2 + (voiceModel != null ? voiceModel.hashCode() : 0);
    }

    public String toString() {
        return "VoiceOption(ref=" + this.ref + ", model=" + this.model + ", source=" + this.source + ", traits=" + this.traits + ", verified=" + this.verified + ", provider=" + this.provider + ", offer=" + this.offer + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceOption(VoiceModelRef ref, VoiceModel model, VoiceSource source, List<? extends VoiceTrait> traits, boolean z, Provider provider, VoiceModel voiceModel) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(traits, "traits");
        this.ref = ref;
        this.model = model;
        this.source = source;
        this.traits = traits;
        this.verified = z;
        this.provider = provider;
        this.offer = voiceModel;
    }

    public /* synthetic */ VoiceOption(VoiceModelRef voiceModelRef, VoiceModel voiceModel, VoiceSource voiceSource, List list, boolean z, Provider provider, VoiceModel voiceModel2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(voiceModelRef, voiceModel, voiceSource, list, z, (i & 32) != 0 ? null : provider, (i & 64) != 0 ? null : voiceModel2);
    }

    public final VoiceModelRef getRef() {
        return this.ref;
    }

    public final VoiceModel getModel() {
        return this.model;
    }

    public final VoiceSource getSource() {
        return this.source;
    }

    public final List<VoiceTrait> getTraits() {
        return this.traits;
    }

    public final boolean getVerified() {
        return this.verified;
    }

    public final Provider getProvider() {
        return this.provider;
    }

    public final VoiceModel getOffer() {
        return this.offer;
    }
}
