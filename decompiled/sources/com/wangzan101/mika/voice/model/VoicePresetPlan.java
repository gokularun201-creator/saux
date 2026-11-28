package com.wangzan101.mika.voice.model;

import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoicePresets.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoicePresetPlan;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/voice/model/VoiceService;", "credentials", "Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "models", "", "Lcom/wangzan101/mika/voice/model/VoiceModel;", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceService;Lcom/wangzan101/mika/voice/model/VoiceCredentials;Ljava/util/List;)V", "getService", "()Lcom/wangzan101/mika/voice/model/VoiceService;", "getCredentials", "()Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "getModels", "()Ljava/util/List;", "refs", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "getRefs", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VoicePresetPlan {
    public static final int $stable = 8;
    private final VoiceCredentials credentials;
    private final List<VoiceModel> models;
    private final VoiceService service;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoicePresetPlan copy$default(VoicePresetPlan voicePresetPlan, VoiceService voiceService, VoiceCredentials voiceCredentials, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            voiceService = voicePresetPlan.service;
        }
        if ((i & 2) != 0) {
            voiceCredentials = voicePresetPlan.credentials;
        }
        if ((i & 4) != 0) {
            list = voicePresetPlan.models;
        }
        return voicePresetPlan.copy(voiceService, voiceCredentials, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VoiceService getService() {
        return this.service;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VoiceCredentials getCredentials() {
        return this.credentials;
    }

    public final List<VoiceModel> component3() {
        return this.models;
    }

    public final VoicePresetPlan copy(VoiceService service, VoiceCredentials credentials, List<VoiceModel> models) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(models, "models");
        return new VoicePresetPlan(service, credentials, models);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoicePresetPlan)) {
            return false;
        }
        VoicePresetPlan voicePresetPlan = (VoicePresetPlan) other;
        return Intrinsics.areEqual(this.service, voicePresetPlan.service) && Intrinsics.areEqual(this.credentials, voicePresetPlan.credentials) && Intrinsics.areEqual(this.models, voicePresetPlan.models);
    }

    public int hashCode() {
        int iHashCode = this.service.hashCode() * 31;
        VoiceCredentials voiceCredentials = this.credentials;
        return ((iHashCode + (voiceCredentials == null ? 0 : voiceCredentials.hashCode())) * 31) + this.models.hashCode();
    }

    public String toString() {
        return "VoicePresetPlan(service=" + this.service + ", credentials=" + this.credentials + ", models=" + this.models + ")";
    }

    public VoicePresetPlan(VoiceService service, VoiceCredentials voiceCredentials, List<VoiceModel> models) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(models, "models");
        this.service = service;
        this.credentials = voiceCredentials;
        this.models = models;
    }

    public final VoiceService getService() {
        return this.service;
    }

    public final VoiceCredentials getCredentials() {
        return this.credentials;
    }

    public final List<VoiceModel> getModels() {
        return this.models;
    }

    public final List<VoiceModelRef> getRefs() {
        List<VoiceModel> list = this.models;
        ArrayList arrayList = new ArrayList();
        for (VoiceModel voiceModel : list) {
            Set<VoiceCapability> capabilities = voiceModel.getCapabilities();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(capabilities, 10));
            Iterator<T> it = capabilities.iterator();
            while (it.hasNext()) {
                arrayList2.add(new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), (VoiceCapability) it.next()));
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        return arrayList;
    }
}
