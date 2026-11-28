package com.wangzan101.mika.voice.model;

import com.wangzan101.mika.voice.BailianRegion;
import com.wangzan101.mika.voice.SpeechChoice;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyVoiceSnapshot.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/voice/model/LegacySpeechSnapshot;", "", "selection", "Lcom/wangzan101/mika/voice/SpeechChoice;", "savedChoices", "", "doubaoCredentials", "Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "bailianCredentials", "", "Lcom/wangzan101/mika/voice/BailianRegion;", "<init>", "(Lcom/wangzan101/mika/voice/SpeechChoice;Ljava/util/List;Lcom/wangzan101/mika/voice/model/VoiceCredentials;Ljava/util/Map;)V", "getSelection", "()Lcom/wangzan101/mika/voice/SpeechChoice;", "getSavedChoices", "()Ljava/util/List;", "getDoubaoCredentials", "()Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "getBailianCredentials", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LegacySpeechSnapshot {
    public static final int $stable = 8;
    private final Map<BailianRegion, VoiceCredentials> bailianCredentials;
    private final VoiceCredentials doubaoCredentials;
    private final List<SpeechChoice> savedChoices;
    private final SpeechChoice selection;

    public LegacySpeechSnapshot() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LegacySpeechSnapshot copy$default(LegacySpeechSnapshot legacySpeechSnapshot, SpeechChoice speechChoice, List list, VoiceCredentials voiceCredentials, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            speechChoice = legacySpeechSnapshot.selection;
        }
        if ((i & 2) != 0) {
            list = legacySpeechSnapshot.savedChoices;
        }
        if ((i & 4) != 0) {
            voiceCredentials = legacySpeechSnapshot.doubaoCredentials;
        }
        if ((i & 8) != 0) {
            map = legacySpeechSnapshot.bailianCredentials;
        }
        return legacySpeechSnapshot.copy(speechChoice, list, voiceCredentials, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SpeechChoice getSelection() {
        return this.selection;
    }

    public final List<SpeechChoice> component2() {
        return this.savedChoices;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VoiceCredentials getDoubaoCredentials() {
        return this.doubaoCredentials;
    }

    public final Map<BailianRegion, VoiceCredentials> component4() {
        return this.bailianCredentials;
    }

    public final LegacySpeechSnapshot copy(SpeechChoice selection, List<? extends SpeechChoice> savedChoices, VoiceCredentials doubaoCredentials, Map<BailianRegion, VoiceCredentials> bailianCredentials) {
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(savedChoices, "savedChoices");
        Intrinsics.checkNotNullParameter(bailianCredentials, "bailianCredentials");
        return new LegacySpeechSnapshot(selection, savedChoices, doubaoCredentials, bailianCredentials);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegacySpeechSnapshot)) {
            return false;
        }
        LegacySpeechSnapshot legacySpeechSnapshot = (LegacySpeechSnapshot) other;
        return Intrinsics.areEqual(this.selection, legacySpeechSnapshot.selection) && Intrinsics.areEqual(this.savedChoices, legacySpeechSnapshot.savedChoices) && Intrinsics.areEqual(this.doubaoCredentials, legacySpeechSnapshot.doubaoCredentials) && Intrinsics.areEqual(this.bailianCredentials, legacySpeechSnapshot.bailianCredentials);
    }

    public int hashCode() {
        int iHashCode = ((this.selection.hashCode() * 31) + this.savedChoices.hashCode()) * 31;
        VoiceCredentials voiceCredentials = this.doubaoCredentials;
        return ((iHashCode + (voiceCredentials == null ? 0 : voiceCredentials.hashCode())) * 31) + this.bailianCredentials.hashCode();
    }

    public String toString() {
        return "LegacySpeechSnapshot(selection=" + this.selection + ", savedChoices=" + this.savedChoices + ", doubaoCredentials=" + this.doubaoCredentials + ", bailianCredentials=" + this.bailianCredentials + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LegacySpeechSnapshot(SpeechChoice selection, List<? extends SpeechChoice> savedChoices, VoiceCredentials voiceCredentials, Map<BailianRegion, VoiceCredentials> bailianCredentials) {
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(savedChoices, "savedChoices");
        Intrinsics.checkNotNullParameter(bailianCredentials, "bailianCredentials");
        this.selection = selection;
        this.savedChoices = savedChoices;
        this.doubaoCredentials = voiceCredentials;
        this.bailianCredentials = bailianCredentials;
    }

    public /* synthetic */ LegacySpeechSnapshot(SpeechChoice.Auto auto, List list, VoiceCredentials voiceCredentials, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SpeechChoice.Auto.INSTANCE : auto, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? null : voiceCredentials, (i & 8) != 0 ? MapsKt.emptyMap() : map);
    }

    public final SpeechChoice getSelection() {
        return this.selection;
    }

    public final List<SpeechChoice> getSavedChoices() {
        return this.savedChoices;
    }

    public final VoiceCredentials getDoubaoCredentials() {
        return this.doubaoCredentials;
    }

    public final Map<BailianRegion, VoiceCredentials> getBailianCredentials() {
        return this.bailianCredentials;
    }
}
