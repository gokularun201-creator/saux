package com.wangzan101.mika.voice.model.adapters;

import com.wangzan101.mika.voice.SpeechServiceTarget;
import com.wangzan101.mika.voice.StreamingRecorder;
import com.wangzan101.mika.voice.SystemCapability;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SttAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00040\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u001e\b\u0002\u0010\u000f\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0017\u0010'\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0013\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\fHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\u001f\u0010,\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u0093\u0001\u0010.\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00040\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u001e\b\u0002\u0010\u000f\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0013\u0010/\u001a\u00020\u000e2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R'\u0010\u000f\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00064"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/SttHooks;", "", "onNoResponse", "Lkotlin/Function0;", "", "onAnswered", "Lkotlin/Function1;", "", "systemCapability", "Lcom/wangzan101/mika/voice/SystemCapability;", "rememberedService", "attempts", "", "compatibility", "", "serviceWithoutMic", "Lkotlin/Function2;", "Lcom/wangzan101/mika/voice/SpeechServiceTarget;", "recorder", "Lcom/wangzan101/mika/voice/StreamingRecorder;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/voice/SystemCapability;Ljava/lang/String;Ljava/util/List;ZLkotlin/jvm/functions/Function2;Lcom/wangzan101/mika/voice/StreamingRecorder;)V", "getOnNoResponse", "()Lkotlin/jvm/functions/Function0;", "getOnAnswered", "()Lkotlin/jvm/functions/Function1;", "getSystemCapability", "()Lcom/wangzan101/mika/voice/SystemCapability;", "getRememberedService", "()Ljava/lang/String;", "getAttempts", "()Ljava/util/List;", "getCompatibility", "()Z", "getServiceWithoutMic", "()Lkotlin/jvm/functions/Function2;", "getRecorder", "()Lcom/wangzan101/mika/voice/StreamingRecorder;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SttHooks {
    public static final int $stable = 8;
    private final List<String> attempts;
    private final boolean compatibility;
    private final Function1<String, Unit> onAnswered;
    private final Function0<Unit> onNoResponse;
    private final StreamingRecorder recorder;
    private final String rememberedService;
    private final Function2<String, Boolean, SpeechServiceTarget> serviceWithoutMic;
    private final SystemCapability systemCapability;

    public SttHooks() {
        this(null, null, null, null, null, false, null, null, 255, null);
    }

    public final Function0<Unit> component1() {
        return this.onNoResponse;
    }

    public final Function1<String, Unit> component2() {
        return this.onAnswered;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SystemCapability getSystemCapability() {
        return this.systemCapability;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRememberedService() {
        return this.rememberedService;
    }

    public final List<String> component5() {
        return this.attempts;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getCompatibility() {
        return this.compatibility;
    }

    public final Function2<String, Boolean, SpeechServiceTarget> component7() {
        return this.serviceWithoutMic;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final StreamingRecorder getRecorder() {
        return this.recorder;
    }

    public final SttHooks copy(Function0<Unit> onNoResponse, Function1<? super String, Unit> onAnswered, SystemCapability systemCapability, String rememberedService, List<String> attempts, boolean compatibility, Function2<? super String, ? super Boolean, SpeechServiceTarget> serviceWithoutMic, StreamingRecorder recorder) {
        Intrinsics.checkNotNullParameter(onNoResponse, "onNoResponse");
        Intrinsics.checkNotNullParameter(onAnswered, "onAnswered");
        Intrinsics.checkNotNullParameter(serviceWithoutMic, "serviceWithoutMic");
        return new SttHooks(onNoResponse, onAnswered, systemCapability, rememberedService, attempts, compatibility, serviceWithoutMic, recorder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SttHooks)) {
            return false;
        }
        SttHooks sttHooks = (SttHooks) other;
        return Intrinsics.areEqual(this.onNoResponse, sttHooks.onNoResponse) && Intrinsics.areEqual(this.onAnswered, sttHooks.onAnswered) && Intrinsics.areEqual(this.systemCapability, sttHooks.systemCapability) && Intrinsics.areEqual(this.rememberedService, sttHooks.rememberedService) && Intrinsics.areEqual(this.attempts, sttHooks.attempts) && this.compatibility == sttHooks.compatibility && Intrinsics.areEqual(this.serviceWithoutMic, sttHooks.serviceWithoutMic) && Intrinsics.areEqual(this.recorder, sttHooks.recorder);
    }

    public int hashCode() {
        int iHashCode = ((this.onNoResponse.hashCode() * 31) + this.onAnswered.hashCode()) * 31;
        SystemCapability systemCapability = this.systemCapability;
        int iHashCode2 = (iHashCode + (systemCapability == null ? 0 : systemCapability.hashCode())) * 31;
        String str = this.rememberedService;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.attempts;
        int iHashCode4 = (((((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.compatibility)) * 31) + this.serviceWithoutMic.hashCode()) * 31;
        StreamingRecorder streamingRecorder = this.recorder;
        return iHashCode4 + (streamingRecorder != null ? streamingRecorder.hashCode() : 0);
    }

    public String toString() {
        return "SttHooks(onNoResponse=" + this.onNoResponse + ", onAnswered=" + this.onAnswered + ", systemCapability=" + this.systemCapability + ", rememberedService=" + this.rememberedService + ", attempts=" + this.attempts + ", compatibility=" + this.compatibility + ", serviceWithoutMic=" + this.serviceWithoutMic + ", recorder=" + this.recorder + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SttHooks(Function0<Unit> onNoResponse, Function1<? super String, Unit> onAnswered, SystemCapability systemCapability, String str, List<String> list, boolean z, Function2<? super String, ? super Boolean, SpeechServiceTarget> serviceWithoutMic, StreamingRecorder streamingRecorder) {
        Intrinsics.checkNotNullParameter(onNoResponse, "onNoResponse");
        Intrinsics.checkNotNullParameter(onAnswered, "onAnswered");
        Intrinsics.checkNotNullParameter(serviceWithoutMic, "serviceWithoutMic");
        this.onNoResponse = onNoResponse;
        this.onAnswered = onAnswered;
        this.systemCapability = systemCapability;
        this.rememberedService = str;
        this.attempts = list;
        this.compatibility = z;
        this.serviceWithoutMic = serviceWithoutMic;
        this.recorder = streamingRecorder;
    }

    public /* synthetic */ SttHooks(Function0 function0, Function1 function1, SystemCapability systemCapability, String str, List list, boolean z, Function2 function2, StreamingRecorder streamingRecorder, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function0() { // from class: com.wangzan101.mika.voice.model.adapters.SttHooks$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i & 2) != 0 ? new Function1() { // from class: com.wangzan101.mika.voice.model.adapters.SttHooks$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SttHooks._init_$lambda$1((String) obj);
            }
        } : function1, (i & 4) != 0 ? null : systemCapability, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : list, (i & 32) != 0 ? false : z, (i & 64) != 0 ? new Function2() { // from class: com.wangzan101.mika.voice.model.adapters.SttHooks.3
            public final Void invoke(String str2, boolean z2) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke((String) obj, ((Boolean) obj2).booleanValue());
            }
        } : function2, (i & 128) == 0 ? streamingRecorder : null);
    }

    public final Function0<Unit> getOnNoResponse() {
        return this.onNoResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(String str) {
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getOnAnswered() {
        return this.onAnswered;
    }

    public final SystemCapability getSystemCapability() {
        return this.systemCapability;
    }

    public final String getRememberedService() {
        return this.rememberedService;
    }

    public final List<String> getAttempts() {
        return this.attempts;
    }

    public final boolean getCompatibility() {
        return this.compatibility;
    }

    public final Function2<String, Boolean, SpeechServiceTarget> getServiceWithoutMic() {
        return this.serviceWithoutMic;
    }

    public final StreamingRecorder getRecorder() {
        return this.recorder;
    }
}
