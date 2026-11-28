package com.wangzan101.mika.voice.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.voice.SpeechEngineSpec;
import com.wangzan101.mika.voice.SpeechFailure;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: VoiceHold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\rJ\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001dR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/voice/ui/VoiceCopy;", "", "<init>", "()V", "sentenceEnd", "", "", "fitHeard", "Lkotlin/Pair;", "", "stable", "tail", "fits", "Lkotlin/Function2;", "", "ELLIPSIS", "engine", "spec", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", "failure", "why", "Lcom/wangzan101/mika/voice/SpeechFailure;", "NO_MATCH", "getNO_MATCH", "()Ljava/lang/String;", "unavailable", "Lcom/wangzan101/mika/voice/SpeechEngineSpec$Why;", "countdown", "elapsedMs", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCopy {
    private static final String ELLIPSIS = "…";
    public static final VoiceCopy INSTANCE = new VoiceCopy();
    private static final Set<Character> sentenceEnd = SetsKt.setOf((Object[]) new Character[]{(char) 12290, (char) 65281, (char) 65311, (char) 65307, '!', '?', ';', '.', Character.valueOf(Typography.ellipsis), '\n'});
    public static final int $stable = 8;

    /* JADX INFO: compiled from: VoiceHold.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SpeechEngineSpec.Why.values().length];
            try {
                iArr[SpeechEngineSpec.Why.DoubaoNotConfigured.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SpeechEngineSpec.Why.BailianNotConfigured.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SpeechEngineSpec.Why.NoSystemNoModel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SpeechEngineSpec.Why.SystemGone.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SpeechEngineSpec.Why.SystemNoResponse.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SpeechEngineSpec.Why.SystemFailed.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SpeechEngineSpec.Why.ProviderGone.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SpeechEngineSpec.Why.Off.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private VoiceCopy() {
    }

    public final Pair<String, String> fitHeard(String stable, String tail, Function2<? super String, ? super String, Boolean> fits) {
        Intrinsics.checkNotNullParameter(stable, "stable");
        Intrinsics.checkNotNullParameter(tail, "tail");
        Intrinsics.checkNotNullParameter(fits, "fits");
        if (fits.invoke(stable, tail).booleanValue()) {
            return TuplesKt.to(stable, tail);
        }
        IntRange indices = StringsKt.getIndices(stable);
        ArrayList arrayList = new ArrayList();
        for (Integer num : indices) {
            int iIntValue = num.intValue();
            if (sentenceEnd.contains(Character.valueOf(stable.charAt(iIntValue))) && iIntValue + 1 < stable.length()) {
                arrayList.add(num);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((Number) it.next()).intValue() + 1));
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            String strSubstring = stable.substring(((Number) it2.next()).intValue());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String str = ELLIPSIS + StringsKt.trimStart((CharSequence) strSubstring).toString();
            if (fits.invoke(str, tail).booleanValue()) {
                return TuplesKt.to(str, tail);
            }
        }
        if (fits.invoke(ELLIPSIS, tail).booleanValue()) {
            return TuplesKt.to(ELLIPSIS, tail);
        }
        int length = tail.length();
        int i = 0;
        while (i < length) {
            int i2 = ((i + length) + 1) / 2;
            if (fits.invoke(ELLIPSIS, StringsKt.takeLast(tail, i2)).booleanValue()) {
                i = i2;
            } else {
                length = i2 - 1;
            }
        }
        return TuplesKt.to(ELLIPSIS, StringsKt.takeLast(tail, i));
    }

    public final String engine(SpeechEngineSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        if (spec instanceof SpeechEngineSpec.Doubao) {
            return UiTextKt.tr(R.string.speech_doubao_model, new Object[0]);
        }
        if (spec instanceof SpeechEngineSpec.FunAsr) {
            return UiTextKt.tr(R.string.speech_funasr_model, new Object[0]);
        }
        if (spec instanceof SpeechEngineSpec.Bailian) {
            return ((SpeechEngineSpec.Bailian) spec).getModel();
        }
        if (spec instanceof SpeechEngineSpec.System) {
            return UiTextKt.tr(((SpeechEngineSpec.System) spec).getOnDevice() ? R.string.voice_engine_phone_offline : R.string.voice_engine_phone, new Object[0]);
        }
        if (spec instanceof SpeechEngineSpec.Provider) {
            return ((SpeechEngineSpec.Provider) spec).getModel();
        }
        if (spec instanceof SpeechEngineSpec.Vendor) {
            return ((SpeechEngineSpec.Vendor) spec).getModel();
        }
        if (spec instanceof SpeechEngineSpec.Unavailable) {
            return "";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String failure(SpeechFailure why) {
        Intrinsics.checkNotNullParameter(why, "why");
        if (Intrinsics.areEqual(why, SpeechFailure.Busy.INSTANCE)) {
            return UiTextKt.tr(R.string.voice_busy, new Object[0]);
        }
        if (Intrinsics.areEqual(why, SpeechFailure.Network.INSTANCE)) {
            return UiTextKt.tr(R.string.voice_network, new Object[0]);
        }
        if (Intrinsics.areEqual(why, SpeechFailure.MicUnavailable.INSTANCE) || Intrinsics.areEqual(why, SpeechFailure.AudioError.INSTANCE)) {
            return UiTextKt.tr(R.string.voice_mic_unavailable, new Object[0]);
        }
        if (why instanceof SpeechFailure.Provider) {
            int i = R.string.voice_provider_failed;
            String message = ((SpeechFailure.Provider) why).getError().getMessage();
            if (message == null) {
                message = "";
            }
            return UiTextKt.tr(i, message);
        }
        if (Intrinsics.areEqual(why, SpeechFailure.NoPermission.INSTANCE)) {
            return UiTextKt.tr(R.string.voice_permission_title, new Object[0]);
        }
        if (why instanceof SpeechFailure.ServiceNoPermission) {
            return UiTextKt.tr(R.string.voice_service_permission_title, new Object[0]);
        }
        if (why instanceof SpeechFailure.Unavailable) {
            return UiTextKt.tr(R.string.voice_unavailable_title, new Object[0]);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String getNO_MATCH() {
        return UiTextKt.tr(R.string.voice_no_match, new Object[0]);
    }

    public final String unavailable(SpeechEngineSpec.Why why) {
        Intrinsics.checkNotNullParameter(why, "why");
        switch (WhenMappings.$EnumSwitchMapping$0[why.ordinal()]) {
            case 1:
                return UiTextKt.tr(R.string.speech_doubao_missing, new Object[0]);
            case 2:
                return UiTextKt.tr(R.string.speech_bailian_missing, new Object[0]);
            case 3:
                return UiTextKt.tr(R.string.voice_unavailable_no_engine, new Object[0]);
            case 4:
                return UiTextKt.tr(R.string.voice_unavailable_system_gone, new Object[0]);
            case 5:
                return UiTextKt.tr(R.string.voice_unavailable_system_silent, new Object[0]);
            case 6:
                return UiTextKt.tr(R.string.voice_unavailable_system_failed, new Object[0]);
            case 7:
                return UiTextKt.tr(R.string.voice_unavailable_provider_gone, new Object[0]);
            case 8:
                return UiTextKt.tr(R.string.voice_unavailable_off, new Object[0]);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String countdown(long elapsedMs) {
        long j = 60000 - elapsedMs;
        if (j > 10000) {
            return null;
        }
        return UiTextKt.tr(R.string.voice_left, Integer.valueOf(RangesKt.coerceAtLeast((int) ((j + ((long) 999)) / ((long) 1000)), 0)));
    }
}
