package com.wangzan101.mika.calls;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: CallHistory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002./B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fBi\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u000eHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013¨\u00060"}, d2 = {"Lcom/wangzan101/mika/calls/CallSummary;", "", "purpose", "", "highlights", "", "conclusion", "uncertainties", "actions", "Lcom/wangzan101/mika/calls/CallFollowUp;", "followUpDraft", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPurpose", "()Ljava/lang/String;", "getHighlights", "()Ljava/util/List;", "getConclusion", "getUncertainties", "getActions", "getFollowUpDraft", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class CallSummary {
    private final List<CallFollowUp> actions;
    private final String conclusion;
    private final String followUpDraft;
    private final List<String> highlights;
    private final String purpose;
    private final List<String> uncertainties;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.calls.CallSummary$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CallSummary._childSerializers$_anonymous_();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.calls.CallSummary$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CallSummary._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.calls.CallSummary$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CallSummary._childSerializers$_anonymous_$1();
        }
    }), null};

    public CallSummary() {
        this((String) null, (List) null, (String) null, (List) null, (List) null, (String) null, 63, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(CallFollowUp$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CallSummary copy$default(CallSummary callSummary, String str, List list, String str2, List list2, List list3, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = callSummary.purpose;
        }
        if ((i & 2) != 0) {
            list = callSummary.highlights;
        }
        List list4 = list;
        if ((i & 4) != 0) {
            str2 = callSummary.conclusion;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            list2 = callSummary.uncertainties;
        }
        List list5 = list2;
        if ((i & 16) != 0) {
            list3 = callSummary.actions;
        }
        List list6 = list3;
        if ((i & 32) != 0) {
            str3 = callSummary.followUpDraft;
        }
        return callSummary.copy(str, list4, str4, list5, list6, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPurpose() {
        return this.purpose;
    }

    public final List<String> component2() {
        return this.highlights;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConclusion() {
        return this.conclusion;
    }

    public final List<String> component4() {
        return this.uncertainties;
    }

    public final List<CallFollowUp> component5() {
        return this.actions;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFollowUpDraft() {
        return this.followUpDraft;
    }

    public final CallSummary copy(String purpose, List<String> highlights, String conclusion, List<String> uncertainties, List<CallFollowUp> actions, String followUpDraft) {
        Intrinsics.checkNotNullParameter(highlights, "highlights");
        Intrinsics.checkNotNullParameter(uncertainties, "uncertainties");
        Intrinsics.checkNotNullParameter(actions, "actions");
        return new CallSummary(purpose, highlights, conclusion, uncertainties, actions, followUpDraft);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallSummary)) {
            return false;
        }
        CallSummary callSummary = (CallSummary) other;
        return Intrinsics.areEqual(this.purpose, callSummary.purpose) && Intrinsics.areEqual(this.highlights, callSummary.highlights) && Intrinsics.areEqual(this.conclusion, callSummary.conclusion) && Intrinsics.areEqual(this.uncertainties, callSummary.uncertainties) && Intrinsics.areEqual(this.actions, callSummary.actions) && Intrinsics.areEqual(this.followUpDraft, callSummary.followUpDraft);
    }

    public int hashCode() {
        String str = this.purpose;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.highlights.hashCode()) * 31;
        String str2 = this.conclusion;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.uncertainties.hashCode()) * 31) + this.actions.hashCode()) * 31;
        String str3 = this.followUpDraft;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "CallSummary(purpose=" + this.purpose + ", highlights=" + this.highlights + ", conclusion=" + this.conclusion + ", uncertainties=" + this.uncertainties + ", actions=" + this.actions + ", followUpDraft=" + this.followUpDraft + ")";
    }

    /* JADX INFO: compiled from: CallHistory.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/calls/CallSummary$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/calls/CallSummary;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CallSummary> serializer() {
            return CallSummary$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CallSummary(int i, String str, List list, String str2, List list2, List list3, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.purpose = null;
        } else {
            this.purpose = str;
        }
        if ((i & 2) == 0) {
            this.highlights = CollectionsKt.emptyList();
        } else {
            this.highlights = list;
        }
        if ((i & 4) == 0) {
            this.conclusion = null;
        } else {
            this.conclusion = str2;
        }
        if ((i & 8) == 0) {
            this.uncertainties = CollectionsKt.emptyList();
        } else {
            this.uncertainties = list2;
        }
        if ((i & 16) == 0) {
            this.actions = CollectionsKt.emptyList();
        } else {
            this.actions = list3;
        }
        if ((i & 32) == 0) {
            this.followUpDraft = null;
        } else {
            this.followUpDraft = str3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(CallSummary self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.purpose != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.purpose);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.highlights, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.highlights);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.conclusion != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.conclusion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.uncertainties, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.uncertainties);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.actions, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.actions);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.followUpDraft == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.followUpDraft);
    }

    public CallSummary(String str, List<String> highlights, String str2, List<String> uncertainties, List<CallFollowUp> actions, String str3) {
        Intrinsics.checkNotNullParameter(highlights, "highlights");
        Intrinsics.checkNotNullParameter(uncertainties, "uncertainties");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.purpose = str;
        this.highlights = highlights;
        this.conclusion = str2;
        this.uncertainties = uncertainties;
        this.actions = actions;
        this.followUpDraft = str3;
    }

    public final String getPurpose() {
        return this.purpose;
    }

    public /* synthetic */ CallSummary(String str, List list, String str2, List list2, List list3, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? CollectionsKt.emptyList() : list2, (i & 16) != 0 ? CollectionsKt.emptyList() : list3, (i & 32) != 0 ? null : str3);
    }

    public final List<String> getHighlights() {
        return this.highlights;
    }

    public final String getConclusion() {
        return this.conclusion;
    }

    public final List<String> getUncertainties() {
        return this.uncertainties;
    }

    public final List<CallFollowUp> getActions() {
        return this.actions;
    }

    public final String getFollowUpDraft() {
        return this.followUpDraft;
    }
}
