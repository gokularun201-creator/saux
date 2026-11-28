package com.wangzan101.mika.voice.model;

import java.lang.annotation.Annotation;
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
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: VoiceCatalog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 Q2\u00020\u0001:\u0002QRB¡\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018B¡\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0017\u0010\u001cJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010:\u001a\u00020\tHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010<\u001a\u00020\rHÆ\u0003J\t\u0010=\u001a\u00020\u000fHÆ\u0003J\t\u0010>\u001a\u00020\u0011HÆ\u0003J\t\u0010?\u001a\u00020\u000fHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010C\u001a\u00020\tHÆ\u0003J£\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0016\u001a\u00020\tHÆ\u0001J\u0013\u0010E\u001a\u00020\u00112\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020\u000fHÖ\u0001J\t\u0010H\u001a\u00020\tHÖ\u0001J%\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00002\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0001¢\u0006\u0002\bPR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010*R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 R\u0011\u0010\u0016\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b1\u0010$R\u0011\u00102\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b3\u0010&R\u0011\u00104\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b5\u0010&¨\u0006S"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceSelections;", "", "stt", "Lcom/wangzan101/mika/voice/model/SttSelection;", "tts", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "realtime", "callRealtime", "callSpeaker", "", "engine", "Lcom/wangzan101/mika/voice/model/CallEngine;", "think", "Lcom/wangzan101/mika/voice/model/ThinkModel;", "silenceMs", "", "bargeIn", "", "idleMinutes", "callEngine", "callStt", "callTts", "callTtsVoice", "<init>", "(Lcom/wangzan101/mika/voice/model/SttSelection;Lcom/wangzan101/mika/voice/model/VoiceModelRef;Lcom/wangzan101/mika/voice/model/VoiceModelRef;Lcom/wangzan101/mika/voice/model/VoiceModelRef;Ljava/lang/String;Lcom/wangzan101/mika/voice/model/CallEngine;Lcom/wangzan101/mika/voice/model/ThinkModel;IZILcom/wangzan101/mika/voice/model/CallEngine;Lcom/wangzan101/mika/voice/model/VoiceModelRef;Lcom/wangzan101/mika/voice/model/VoiceModelRef;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/wangzan101/mika/voice/model/SttSelection;Lcom/wangzan101/mika/voice/model/VoiceModelRef;Lcom/wangzan101/mika/voice/model/VoiceModelRef;Lcom/wangzan101/mika/voice/model/VoiceModelRef;Ljava/lang/String;Lcom/wangzan101/mika/voice/model/CallEngine;Lcom/wangzan101/mika/voice/model/ThinkModel;IZILcom/wangzan101/mika/voice/model/CallEngine;Lcom/wangzan101/mika/voice/model/VoiceModelRef;Lcom/wangzan101/mika/voice/model/VoiceModelRef;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStt", "()Lcom/wangzan101/mika/voice/model/SttSelection;", "getTts", "()Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "getRealtime", "getCallRealtime", "getCallSpeaker", "()Ljava/lang/String;", "getEngine", "()Lcom/wangzan101/mika/voice/model/CallEngine;", "getThink", "()Lcom/wangzan101/mika/voice/model/ThinkModel;", "getSilenceMs", "()I", "getBargeIn", "()Z", "getIdleMinutes", "getCallEngine", "getCallStt", "getCallTts", "getCallTtsVoice", "resolvedEngine", "getResolvedEngine", "resolvedCallEngine", "getResolvedCallEngine", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "Companion", "$serializer", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class VoiceSelections {
    public static final int DEFAULT_IDLE_MINUTES = 5;
    public static final int DEFAULT_SILENCE_MS = 1500;
    public static final int MAX_IDLE_MINUTES = 120;
    public static final int MAX_SILENCE_MS = 4000;
    public static final int MIN_IDLE_MINUTES = 1;
    public static final int MIN_SILENCE_MS = 500;
    public static final int NEVER_IDLE = 0;
    private final boolean bargeIn;
    private final CallEngine callEngine;
    private final VoiceModelRef callRealtime;
    private final String callSpeaker;
    private final VoiceModelRef callStt;
    private final VoiceModelRef callTts;
    private final String callTtsVoice;
    private final CallEngine engine;
    private final int idleMinutes;
    private final VoiceModelRef realtime;
    private final int silenceMs;
    private final SttSelection stt;
    private final ThinkModel think;
    private final VoiceModelRef tts;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.voice.model.VoiceSelections$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VoiceSelections._childSerializers$_anonymous_();
        }
    }), null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.voice.model.VoiceSelections$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VoiceSelections._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.voice.model.VoiceSelections$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VoiceSelections._childSerializers$_anonymous_$1();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.voice.model.VoiceSelections$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VoiceSelections._childSerializers$_anonymous_$2();
        }
    }), null, null, null};
    private static final List<Integer> IDLE_PRESETS = CollectionsKt.listOf((Object[]) new Integer[]{2, 5, 10});

    public VoiceSelections() {
        this((SttSelection) null, (VoiceModelRef) null, (VoiceModelRef) null, (VoiceModelRef) null, (String) null, (CallEngine) null, (ThinkModel) null, 0, false, 0, (CallEngine) null, (VoiceModelRef) null, (VoiceModelRef) null, (String) null, 16383, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new SealedClassSerializer("com.wangzan101.mika.voice.model.SttSelection", Reflection.getOrCreateKotlinClass(SttSelection.class), new KClass[]{Reflection.getOrCreateKotlinClass(SttSelection.Auto.class), Reflection.getOrCreateKotlinClass(SttSelection.Model.class), Reflection.getOrCreateKotlinClass(SttSelection.Off.class)}, new KSerializer[]{new ObjectSerializer("Auto", SttSelection.Auto.INSTANCE, new Annotation[0]), SttSelection$Model$$serializer.INSTANCE, new ObjectSerializer("Off", SttSelection.Off.INSTANCE, new Annotation[0])}, new Annotation[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return CallEngine.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return ThinkModel.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return CallEngine.INSTANCE.serializer();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SttSelection getStt() {
        return this.stt;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getIdleMinutes() {
        return this.idleMinutes;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CallEngine getCallEngine() {
        return this.callEngine;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final VoiceModelRef getCallStt() {
        return this.callStt;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final VoiceModelRef getCallTts() {
        return this.callTts;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCallTtsVoice() {
        return this.callTtsVoice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VoiceModelRef getTts() {
        return this.tts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VoiceModelRef getRealtime() {
        return this.realtime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final VoiceModelRef getCallRealtime() {
        return this.callRealtime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCallSpeaker() {
        return this.callSpeaker;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CallEngine getEngine() {
        return this.engine;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ThinkModel getThink() {
        return this.think;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSilenceMs() {
        return this.silenceMs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getBargeIn() {
        return this.bargeIn;
    }

    public final VoiceSelections copy(SttSelection stt, VoiceModelRef tts, VoiceModelRef realtime, VoiceModelRef callRealtime, String callSpeaker, CallEngine engine, ThinkModel think, int silenceMs, boolean bargeIn, int idleMinutes, CallEngine callEngine, VoiceModelRef callStt, VoiceModelRef callTts, String callTtsVoice) {
        Intrinsics.checkNotNullParameter(stt, "stt");
        Intrinsics.checkNotNullParameter(callSpeaker, "callSpeaker");
        Intrinsics.checkNotNullParameter(think, "think");
        Intrinsics.checkNotNullParameter(callTtsVoice, "callTtsVoice");
        return new VoiceSelections(stt, tts, realtime, callRealtime, callSpeaker, engine, think, silenceMs, bargeIn, idleMinutes, callEngine, callStt, callTts, callTtsVoice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceSelections)) {
            return false;
        }
        VoiceSelections voiceSelections = (VoiceSelections) other;
        return Intrinsics.areEqual(this.stt, voiceSelections.stt) && Intrinsics.areEqual(this.tts, voiceSelections.tts) && Intrinsics.areEqual(this.realtime, voiceSelections.realtime) && Intrinsics.areEqual(this.callRealtime, voiceSelections.callRealtime) && Intrinsics.areEqual(this.callSpeaker, voiceSelections.callSpeaker) && this.engine == voiceSelections.engine && this.think == voiceSelections.think && this.silenceMs == voiceSelections.silenceMs && this.bargeIn == voiceSelections.bargeIn && this.idleMinutes == voiceSelections.idleMinutes && this.callEngine == voiceSelections.callEngine && Intrinsics.areEqual(this.callStt, voiceSelections.callStt) && Intrinsics.areEqual(this.callTts, voiceSelections.callTts) && Intrinsics.areEqual(this.callTtsVoice, voiceSelections.callTtsVoice);
    }

    public int hashCode() {
        int iHashCode = this.stt.hashCode() * 31;
        VoiceModelRef voiceModelRef = this.tts;
        int iHashCode2 = (iHashCode + (voiceModelRef == null ? 0 : voiceModelRef.hashCode())) * 31;
        VoiceModelRef voiceModelRef2 = this.realtime;
        int iHashCode3 = (iHashCode2 + (voiceModelRef2 == null ? 0 : voiceModelRef2.hashCode())) * 31;
        VoiceModelRef voiceModelRef3 = this.callRealtime;
        int iHashCode4 = (((iHashCode3 + (voiceModelRef3 == null ? 0 : voiceModelRef3.hashCode())) * 31) + this.callSpeaker.hashCode()) * 31;
        CallEngine callEngine = this.engine;
        int iHashCode5 = (((((((((iHashCode4 + (callEngine == null ? 0 : callEngine.hashCode())) * 31) + this.think.hashCode()) * 31) + Integer.hashCode(this.silenceMs)) * 31) + Boolean.hashCode(this.bargeIn)) * 31) + Integer.hashCode(this.idleMinutes)) * 31;
        CallEngine callEngine2 = this.callEngine;
        int iHashCode6 = (iHashCode5 + (callEngine2 == null ? 0 : callEngine2.hashCode())) * 31;
        VoiceModelRef voiceModelRef4 = this.callStt;
        int iHashCode7 = (iHashCode6 + (voiceModelRef4 == null ? 0 : voiceModelRef4.hashCode())) * 31;
        VoiceModelRef voiceModelRef5 = this.callTts;
        return ((iHashCode7 + (voiceModelRef5 != null ? voiceModelRef5.hashCode() : 0)) * 31) + this.callTtsVoice.hashCode();
    }

    public String toString() {
        return "VoiceSelections(stt=" + this.stt + ", tts=" + this.tts + ", realtime=" + this.realtime + ", callRealtime=" + this.callRealtime + ", callSpeaker=" + this.callSpeaker + ", engine=" + this.engine + ", think=" + this.think + ", silenceMs=" + this.silenceMs + ", bargeIn=" + this.bargeIn + ", idleMinutes=" + this.idleMinutes + ", callEngine=" + this.callEngine + ", callStt=" + this.callStt + ", callTts=" + this.callTts + ", callTtsVoice=" + this.callTtsVoice + ")";
    }

    public /* synthetic */ VoiceSelections(int i, SttSelection sttSelection, VoiceModelRef voiceModelRef, VoiceModelRef voiceModelRef2, VoiceModelRef voiceModelRef3, String str, CallEngine callEngine, ThinkModel thinkModel, int i2, boolean z, int i3, CallEngine callEngine2, VoiceModelRef voiceModelRef4, VoiceModelRef voiceModelRef5, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        this.stt = (i & 1) == 0 ? SttSelection.Auto.INSTANCE : sttSelection;
        if ((i & 2) == 0) {
            this.tts = null;
        } else {
            this.tts = voiceModelRef;
        }
        if ((i & 4) == 0) {
            this.realtime = null;
        } else {
            this.realtime = voiceModelRef2;
        }
        if ((i & 8) == 0) {
            this.callRealtime = null;
        } else {
            this.callRealtime = voiceModelRef3;
        }
        if ((i & 16) == 0) {
            this.callSpeaker = "";
        } else {
            this.callSpeaker = str;
        }
        if ((i & 32) == 0) {
            this.engine = null;
        } else {
            this.engine = callEngine;
        }
        this.think = (i & 64) == 0 ? ThinkModel.Light : thinkModel;
        this.silenceMs = (i & 128) == 0 ? 1500 : i2;
        this.bargeIn = (i & 256) == 0 ? true : z;
        this.idleMinutes = (i & 512) == 0 ? 5 : i3;
        if ((i & 1024) == 0) {
            this.callEngine = null;
        } else {
            this.callEngine = callEngine2;
        }
        if ((i & 2048) == 0) {
            this.callStt = null;
        } else {
            this.callStt = voiceModelRef4;
        }
        if ((i & 4096) == 0) {
            this.callTts = null;
        } else {
            this.callTts = voiceModelRef5;
        }
        if ((i & 8192) == 0) {
            this.callTtsVoice = "";
        } else {
            this.callTtsVoice = str2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(VoiceSelections self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.stt, SttSelection.Auto.INSTANCE)) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.stt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.tts != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, VoiceModelRef$$serializer.INSTANCE, self.tts);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.realtime != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, VoiceModelRef$$serializer.INSTANCE, self.realtime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.callRealtime != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, VoiceModelRef$$serializer.INSTANCE, self.callRealtime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.callSpeaker, "")) {
            output.encodeStringElement(serialDesc, 4, self.callSpeaker);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.engine != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.engine);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.think != ThinkModel.Light) {
            output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.think);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.silenceMs != 1500) {
            output.encodeIntElement(serialDesc, 7, self.silenceMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !self.bargeIn) {
            output.encodeBooleanElement(serialDesc, 8, self.bargeIn);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.idleMinutes != 5) {
            output.encodeIntElement(serialDesc, 9, self.idleMinutes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.callEngine != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.callEngine);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.callStt != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, VoiceModelRef$$serializer.INSTANCE, self.callStt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.callTts != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, VoiceModelRef$$serializer.INSTANCE, self.callTts);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 13) && Intrinsics.areEqual(self.callTtsVoice, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 13, self.callTtsVoice);
    }

    public VoiceSelections(SttSelection stt, VoiceModelRef voiceModelRef, VoiceModelRef voiceModelRef2, VoiceModelRef voiceModelRef3, String callSpeaker, CallEngine callEngine, ThinkModel think, int i, boolean z, int i2, CallEngine callEngine2, VoiceModelRef voiceModelRef4, VoiceModelRef voiceModelRef5, String callTtsVoice) {
        Intrinsics.checkNotNullParameter(stt, "stt");
        Intrinsics.checkNotNullParameter(callSpeaker, "callSpeaker");
        Intrinsics.checkNotNullParameter(think, "think");
        Intrinsics.checkNotNullParameter(callTtsVoice, "callTtsVoice");
        this.stt = stt;
        this.tts = voiceModelRef;
        this.realtime = voiceModelRef2;
        this.callRealtime = voiceModelRef3;
        this.callSpeaker = callSpeaker;
        this.engine = callEngine;
        this.think = think;
        this.silenceMs = i;
        this.bargeIn = z;
        this.idleMinutes = i2;
        this.callEngine = callEngine2;
        this.callStt = voiceModelRef4;
        this.callTts = voiceModelRef5;
        this.callTtsVoice = callTtsVoice;
    }

    public /* synthetic */ VoiceSelections(SttSelection sttSelection, VoiceModelRef voiceModelRef, VoiceModelRef voiceModelRef2, VoiceModelRef voiceModelRef3, String str, CallEngine callEngine, ThinkModel thinkModel, int i, boolean z, int i2, CallEngine callEngine2, VoiceModelRef voiceModelRef4, VoiceModelRef voiceModelRef5, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? SttSelection.Auto.INSTANCE : sttSelection, (i3 & 2) != 0 ? null : voiceModelRef, (i3 & 4) != 0 ? null : voiceModelRef2, (i3 & 8) != 0 ? null : voiceModelRef3, (i3 & 16) != 0 ? "" : str, (i3 & 32) != 0 ? null : callEngine, (i3 & 64) != 0 ? ThinkModel.Light : thinkModel, (i3 & 128) != 0 ? 1500 : i, (i3 & 256) != 0 ? true : z, (i3 & 512) != 0 ? 5 : i2, (i3 & 1024) != 0 ? null : callEngine2, (i3 & 2048) != 0 ? null : voiceModelRef4, (i3 & 4096) == 0 ? voiceModelRef5 : null, (i3 & 8192) == 0 ? str2 : "");
    }

    public final SttSelection getStt() {
        return this.stt;
    }

    public final VoiceModelRef getTts() {
        return this.tts;
    }

    public final VoiceModelRef getRealtime() {
        return this.realtime;
    }

    public final VoiceModelRef getCallRealtime() {
        return this.callRealtime;
    }

    public final String getCallSpeaker() {
        return this.callSpeaker;
    }

    public final CallEngine getEngine() {
        return this.engine;
    }

    public final ThinkModel getThink() {
        return this.think;
    }

    public final int getSilenceMs() {
        return this.silenceMs;
    }

    public final boolean getBargeIn() {
        return this.bargeIn;
    }

    public final int getIdleMinutes() {
        return this.idleMinutes;
    }

    public final CallEngine getCallEngine() {
        return this.callEngine;
    }

    public final VoiceModelRef getCallStt() {
        return this.callStt;
    }

    public final VoiceModelRef getCallTts() {
        return this.callTts;
    }

    public final String getCallTtsVoice() {
        return this.callTtsVoice;
    }

    public final CallEngine getResolvedEngine() {
        CallEngine callEngine = this.engine;
        if (callEngine == null) {
            return this.realtime != null ? CallEngine.Realtime : CallEngine.Standard;
        }
        return callEngine;
    }

    public final CallEngine getResolvedCallEngine() {
        CallEngine callEngine = this.callEngine;
        if (callEngine == null) {
            return this.callRealtime != null ? CallEngine.Realtime : getResolvedEngine();
        }
        return callEngine;
    }

    /* JADX INFO: compiled from: VoiceCatalog.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceSelections$Companion;", "", "<init>", "()V", "DEFAULT_SILENCE_MS", "", "MIN_SILENCE_MS", "MAX_SILENCE_MS", "DEFAULT_IDLE_MINUTES", "NEVER_IDLE", "MIN_IDLE_MINUTES", "MAX_IDLE_MINUTES", "IDLE_PRESETS", "", "getIDLE_PRESETS", "()Ljava/util/List;", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/voice/model/VoiceSelections;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<VoiceSelections> serializer() {
            return VoiceSelections$$serializer.INSTANCE;
        }

        public final List<Integer> getIDLE_PRESETS() {
            return VoiceSelections.IDLE_PRESETS;
        }
    }
}
