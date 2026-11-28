package com.wangzan101.mika.voice.model;

import com.wangzan101.mika.calls.OpenAiCallProtocol;
import com.wangzan101.mika.calls.VolcRealtimeConfig;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceVoices.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u000eJ\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0011\u001a\u00020\u0006J\u0018\u0010\u0012\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceVoices;", "", "<init>", "()V", "tts", "", "", "protocol", "Lcom/wangzan101/mika/voice/model/TtsProtocol;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/VoiceModel;", "binding", "Lcom/wangzan101/mika/voice/model/TtsBinding;", "realtime", "Lcom/wangzan101/mika/voice/model/RealtimeProtocol;", "withCurrent", "known", "current", "label", "voice", "VOLC_ID", "Lkotlin/text/Regex;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceVoices {
    public static final VoiceVoices INSTANCE = new VoiceVoices();
    private static final Regex VOLC_ID = new Regex("zh_(female|male)_([a-z]+)_(?:jupiter|uranus|moon|mars)_bigtts");
    public static final int $stable = 8;

    /* JADX INFO: compiled from: VoiceVoices.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TtsProtocol.values().length];
            try {
                iArr[TtsProtocol.AndroidSystem.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TtsProtocol.OpenAiSpeech.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TtsProtocol.GeminiTts.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TtsProtocol.BailianQwenTts.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TtsProtocol.VolcSpeech.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[RealtimeProtocol.values().length];
            try {
                iArr2[RealtimeProtocol.VolcDuplex.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[RealtimeProtocol.OpenAiRealtime.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private VoiceVoices() {
    }

    public final List<String> tts(TtsProtocol protocol) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        int i = WhenMappings.$EnumSwitchMapping$0[protocol.ordinal()];
        if (i == 1) {
            return CollectionsKt.emptyList();
        }
        if (i == 2) {
            return CollectionsKt.listOf((Object[]) new String[]{"alloy", "ash", "ballad", "coral", "echo", "fable", "nova", "onyx", "sage", "shimmer", "verse", OpenAiCallProtocol.VOICE, "cedar"});
        }
        if (i == 3) {
            return CollectionsKt.listOf((Object[]) new String[]{"Kore", "Puck", "Charon", "Zephyr", "Fenrir", "Leda", "Orus", "Aoede", "Callirrhoe", "Autonoe", "Enceladus", "Iapetus", "Umbriel", "Algieba", "Despina", "Erinome", "Algenib", "Rasalgethi", "Laomedeia", "Achernar", "Alnilam", "Schedar", "Gacrux", "Pulcherrima", "Achird", "Zubenelgenubi", "Vindemiatrix", "Sadachbia", "Sadaltager", "Sulafat"});
        }
        if (i == 4) {
            return CollectionsKt.listOf((Object[]) new String[]{"Cherry", "Serena", "Ethan", "Chelsie", "Momo", "Vivian", "Moon", "Maia", "Kai", "Nofish", "Bella", "Jennifer", "Ryan", "Katerina", "Aiden", "Eldric", "Mia", "Mochi", "Bellona", "Vincent", "Bunny", "Neil", "Elias", "Arthur", "Nini", "Seren", "Pip", "Stella", "Bodega", "Sonrisa", "Alek", "Dolce", "Sohee", "Ono", "Lenn", "Emilien", "Andre", "Radio", "Jada", "Dylan", "Li", "Marcus", "Roy", "Peter", "Sunny", "Eric", "Rocky", "Kiki"});
        }
        return CollectionsKt.emptyList();
    }

    public final List<String> tts(VoiceModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        TtsBinding tts = model.getTts();
        if (tts == null) {
            return CollectionsKt.emptyList();
        }
        List<String> voices = tts.getVoices();
        if (voices.isEmpty()) {
            voices = INSTANCE.tts(tts);
        }
        return voices;
    }

    private final List<String> tts(TtsBinding binding) {
        if (WhenMappings.$EnumSwitchMapping$0[binding.getProtocol().ordinal()] == 5) {
            return StringsKt.startsWith$default(binding.getRegion(), "seed-tts-1", false, 2, (Object) null) ? VolcVoices.INSTANCE.getSeedTts1() : VolcVoices.INSTANCE.getSeedTts2();
        }
        return tts(binding.getProtocol());
    }

    public final List<String> realtime(RealtimeProtocol protocol) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        int i = WhenMappings.$EnumSwitchMapping$1[protocol.ordinal()];
        if (i == 1) {
            return CollectionsKt.listOf((Object[]) new String[]{VolcRealtimeConfig.DEFAULT_SPEAKER, "zh_female_xiaohe_jupiter_bigtts", "zh_male_yunzhou_jupiter_bigtts", "zh_male_xiaotian_jupiter_bigtts"});
        }
        if (i == 2) {
            return CollectionsKt.listOf((Object[]) new String[]{OpenAiCallProtocol.VOICE, "cedar", "alloy", "ash", "ballad", "coral", "echo", "sage", "shimmer", "verse"});
        }
        throw new NoWhenBranchMatchedException();
    }

    public final List<String> withCurrent(List<String> known, String current) {
        Intrinsics.checkNotNullParameter(known, "known");
        Intrinsics.checkNotNullParameter(current, "current");
        String string = StringsKt.trim((CharSequence) current).toString();
        return (string.length() == 0 || known.contains(string)) ? known : CollectionsKt.plus((Collection) CollectionsKt.listOf(string), (Iterable) known);
    }

    public final String label(VoiceModel model, String voice) {
        TtsBinding tts;
        Map<String, String> voiceNames;
        String str;
        Intrinsics.checkNotNullParameter(voice, "voice");
        if (model != null && (tts = model.getTts()) != null && (voiceNames = tts.getVoiceNames()) != null && (str = voiceNames.get(voice)) != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return label(voice);
    }

    public final String label(String voice) {
        Intrinsics.checkNotNullParameter(voice, "voice");
        String str = VolcVoices.INSTANCE.getNames().get(voice);
        if (str != null) {
            return str;
        }
        MatchResult matchResultMatchEntire = VOLC_ID.matchEntire(voice);
        if (matchResultMatchEntire == null) {
            return voice;
        }
        String str2 = matchResultMatchEntire.getGroupValues().get(2);
        if (str2.length() <= 0) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        String strValueOf = String.valueOf(str2.charAt(0));
        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        StringBuilder sbAppend = sb.append((Object) upperCase);
        String strSubstring = str2.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return sbAppend.append(strSubstring).toString();
    }
}
