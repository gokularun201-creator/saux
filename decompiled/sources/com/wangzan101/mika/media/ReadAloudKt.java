package com.wangzan101.mika.media;

import android.content.Context;
import com.wangzan101.mika.core.model.StreamingTtsModel;
import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsModel;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.VoiceChoice;
import com.wangzan101.mika.settings.VoiceSettings;
import com.wangzan101.mika.settings.VoiceSettingsState;
import com.wangzan101.mika.voice.model.TtsBinding;
import com.wangzan101.mika.voice.model.TtsProtocol;
import com.wangzan101.mika.voice.model.TtsSelectionController;
import com.wangzan101.mika.voice.model.TtsSelectionControllerKt;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.CharUtils;

/* JADX INFO: compiled from: ReadAloud.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ap\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000724\u0010\u000b\u001a0\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\fH\u0080@¢\u0006\u0002\u0010\u0012\u001ad\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u001724\u0010\u000b\u001a0\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\fH\u0080@¢\u0006\u0002\u0010\u0018\u001a6\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\nH\u0002\u001a\u0018\u0010\"\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$H\u0002\u001a\u0010\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020\u0003H\u0002\u001a\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\"\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010%\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010&\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"readAloud", "", "text", "", "settings", "Lcom/wangzan101/mika/settings/VoiceSettings;", ProviderStore.USE_MODEL, "Lkotlin/Function2;", "Lcom/wangzan101/mika/settings/VoiceChoice;", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", "Lcom/wangzan101/mika/core/model/TtsModel;", "play", "Lkotlin/Function4;", "", "Lcom/wangzan101/mika/core/model/TtsRequest;", "", "Lkotlin/coroutines/Continuation;", "", "(Ljava/lang/String;Lcom/wangzan101/mika/settings/VoiceSettings;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readAloudMigrated", "context", "Landroid/content/Context;", "tts", "Lcom/wangzan101/mika/voice/model/TtsSelectionController;", "(Ljava/lang/String;Lcom/wangzan101/mika/settings/VoiceSettings;Landroid/content/Context;Lcom/wangzan101/mika/voice/model/TtsSelectionController;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "speechRequests", "limited", "voice", "speed", "", "streaming", "GRAPHEME", "Lkotlin/text/Regex;", "PARAGRAPH_BREAK", "clipAtGraphemeBoundary", "maxChars", "", "SPEECH_CHUNK_BUDGET", "MIN_PARAGRAPH_WEIGHT", "CJK_SCRIPTS", "", "Ljava/lang/Character$UnicodeScript;", "speechWeight", "grapheme", "splitForSpeech", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ReadAloudKt {
    private static final int MIN_PARAGRAPH_WEIGHT = 152;
    private static final int SPEECH_CHUNK_BUDGET = 228;
    private static final Regex GRAPHEME = new Regex("\\X");
    private static final Regex PARAGRAPH_BREAK = new Regex("(?:\\r?\\n[ \t]*){2,}");
    private static final Set<Character.UnicodeScript> CJK_SCRIPTS = SetsKt.setOf((Object[]) new Character.UnicodeScript[]{Character.UnicodeScript.HAN, Character.UnicodeScript.HIRAGANA, Character.UnicodeScript.KATAKANA, Character.UnicodeScript.HANGUL, Character.UnicodeScript.BOPOMOFO});

    public static final Object readAloud(String str, VoiceSettings voiceSettings, Function2<? super VoiceChoice, ? super TtsCapabilities, ? extends TtsModel> function2, Function4<? super TtsModel, ? super List<TtsRequest>, ? super Boolean, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super Unit> continuation) {
        VoiceChoice choice;
        TtsCapabilities ttsCapabilitiesCapabilities;
        TtsModel ttsModelInvoke;
        Object objInvoke;
        VoiceSettingsState value = voiceSettings.getState().getValue();
        if (value.getEnabled() && (choice = value.getChoice()) != null) {
            String strClipAtGraphemeBoundary = clipAtGraphemeBoundary(str, value.getMaxCharsPerSpeak());
            return (StringsKt.isBlank(strClipAtGraphemeBoundary) || (ttsCapabilitiesCapabilities = voiceSettings.capabilities()) == null || (ttsModelInvoke = function2.invoke(choice, ttsCapabilitiesCapabilities)) == null || (objInvoke = function4.invoke(ttsModelInvoke, speechRequests(strClipAtGraphemeBoundary, choice.getVoice(), choice.getSpeed(), choice.getStreaming(), ttsModelInvoke), Boxing.boxBoolean(choice.getStreaming()), continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objInvoke;
        }
        return Unit.INSTANCE;
    }

    public static final Object readAloudMigrated(String str, VoiceSettings voiceSettings, Context context, TtsSelectionController ttsSelectionController, Function4<? super TtsModel, ? super List<TtsRequest>, ? super Boolean, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super Unit> continuation) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        VoiceModelRef voiceModelRefCurrent;
        TtsProtocol protocol;
        com.wangzan101.mika.settings.TtsProtocol ttsProtocol;
        VoiceSettingsState value = voiceSettings.getState().getValue();
        if (value.getEnabled() && (voiceModelRefCurrent = ttsSelectionController.current()) != null) {
            TtsBinding tts = ttsSelectionController.requireModel(voiceModelRefCurrent).getModel().getTts();
            if (tts == null || (protocol = tts.getProtocol()) == null || (ttsProtocol = TtsSelectionControllerKt.settingsProtocol(protocol)) == null) {
                return Unit.INSTANCE;
            }
            TtsCapabilities ttsCapabilitiesCapabilities = voiceSettings.capabilities(ttsProtocol);
            String strClipAtGraphemeBoundary = clipAtGraphemeBoundary(str, value.getMaxCharsPerSpeak());
            if (StringsKt.isBlank(strClipAtGraphemeBoundary)) {
                return Unit.INSTANCE;
            }
            TtsModel ttsModelCreateTts = ttsSelectionController.createTts(context, voiceModelRefCurrent, ttsCapabilitiesCapabilities);
            Object objInvoke = function4.invoke(ttsModelCreateTts, speechRequests(strClipAtGraphemeBoundary, value.getVoice(), value.getSpeed(), value.getStreaming(), ttsModelCreateTts), Boxing.boxBoolean(value.getStreaming()), continuation);
            return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private static final List<TtsRequest> speechRequests(String str, String str2, float f, boolean z, TtsModel ttsModel) {
        List<String> listListOf;
        if (z && f == 1.0f && (ttsModel instanceof StreamingTtsModel)) {
            listListOf = splitForSpeech(str);
        } else {
            listListOf = CollectionsKt.listOf(str);
        }
        List<String> list = listListOf;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str3 : list) {
            String str4 = str2;
            if (StringsKt.isBlank(str4)) {
                str4 = null;
            }
            arrayList.add(new TtsRequest(str3, str4, Float.valueOf(f), "wav"));
        }
        return arrayList;
    }

    private static final String clipAtGraphemeBoundary(String str, final int i) {
        IntRange range;
        if (str.length() <= i) {
            return str;
        }
        MatchResult matchResult = (MatchResult) SequencesKt.lastOrNull(SequencesKt.takeWhile(Regex.findAll$default(GRAPHEME, str, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.media.ReadAloudKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ReadAloudKt.clipAtGraphemeBoundary$lambda$2(i, (MatchResult) obj));
            }
        }));
        String strSubstring = str.substring(0, ((matchResult == null || (range = matchResult.getRange()) == null) ? -1 : range.getLast()) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean clipAtGraphemeBoundary$lambda$2(int i, MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getRange().getLast() < i;
    }

    private static final int speechWeight(String str) {
        int iCodePointAt = str.codePointAt(0);
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(iCodePointAt);
        return (CJK_SCRIPTS.contains(Character.UnicodeScript.of(iCodePointAt)) || Intrinsics.areEqual(unicodeBlockOf, Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION) || Intrinsics.areEqual(unicodeBlockOf, Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS)) ? 3 : 1;
    }

    private static final List<String> splitForSpeech(String str) {
        Set set;
        char c;
        char c2;
        MatchResult matchResult;
        String value;
        String str2 = str;
        int i = 0;
        List list = SequencesKt.toList(Regex.findAll$default(GRAPHEME, str2, 0, 2, null));
        List list2 = list;
        char c3 = '\n';
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(speechWeight(((MatchResult) it.next()).getValue())));
        }
        ArrayList arrayList2 = arrayList;
        int iSumOfInt = CollectionsKt.sumOfInt(arrayList2);
        int i2 = SPEECH_CHUNK_BUDGET;
        if (iSumOfInt <= SPEECH_CHUNK_BUDGET) {
            return CollectionsKt.listOf(str);
        }
        Set set2 = SequencesKt.toSet(SequencesKt.map(Regex.findAll$default(PARAGRAPH_BREAK, str2, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.media.ReadAloudKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(ReadAloudKt.splitForSpeech$lambda$4((MatchResult) obj));
            }
        }));
        ArrayList arrayList3 = new ArrayList();
        int i3 = 0;
        while (i3 < list.size()) {
            int iIntValue = i;
            int i4 = iIntValue;
            int i5 = i4;
            int i6 = i5;
            int i7 = i6;
            int i8 = i7;
            int i9 = i3;
            while (i9 < list.size()) {
                String value2 = ((MatchResult) list.get(i9)).getValue();
                iIntValue += ((Number) arrayList2.get(i9)).intValue();
                if (iIntValue > i2) {
                    break;
                }
                i5 = (i5 == 0 && StringsKt.isBlank(value2)) ? 0 : 1;
                int i10 = i9 + 1;
                if (i5 != 0 && iIntValue >= MIN_PARAGRAPH_WEIGHT && set2.contains(Integer.valueOf(((MatchResult) list.get(i9)).getRange().getLast()))) {
                    i4 = i10;
                }
                if (iIntValue >= 114) {
                    String str3 = value2;
                    set = set2;
                    if (StringsKt.contains$default((CharSequence) str3, c3, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, CharUtils.CR, false, 2, (Object) null)) {
                        c2 = 2;
                    } else {
                        if (!StringsKt.contains$default((CharSequence) "。！？!?…", (CharSequence) str3, false, 2, (Object) null) && (!Intrinsics.areEqual(value2, ".") || (matchResult = (MatchResult) CollectionsKt.getOrNull(list, i10)) == null || (value = matchResult.getValue()) == null || !StringsKt.isBlank(value))) {
                            c = 2;
                            if (StringsKt.contains$default((CharSequence) "，、；：,;:", (CharSequence) str3, false, 2, (Object) null)) {
                                i9 = i10;
                                i7 = i9;
                            } else if (StringsKt.isBlank(str3)) {
                                i9 = i10;
                                i8 = i9;
                            }
                        } else {
                            c2 = 2;
                        }
                        set2 = set;
                        c3 = '\n';
                        i2 = SPEECH_CHUNK_BUDGET;
                    }
                    i9 = i10;
                    i6 = i9;
                    set2 = set;
                    c3 = '\n';
                    i2 = SPEECH_CHUNK_BUDGET;
                } else {
                    set = set2;
                    c = 2;
                }
                i9 = i10;
                set2 = set;
                c3 = '\n';
                i2 = SPEECH_CHUNK_BUDGET;
            }
            Set set3 = set2;
            i = 0;
            if (i9 != list.size()) {
                if (i4 != 0) {
                    i9 = i4;
                } else if (i6 > i3) {
                    i9 = i6;
                } else {
                    int i11 = i7;
                    if (i11 > i3 || (i11 = i8) > i3) {
                        i9 = i11;
                    }
                }
            }
            String strSubstring = str.substring(((MatchResult) list.get(i3)).getRange().getFirst(), ((MatchResult) list.get(i9 - 1)).getRange().getLast() + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (!StringsKt.isBlank(strSubstring)) {
                arrayList3.add(strSubstring);
            }
            i3 = i9;
            set2 = set3;
            c3 = '\n';
            i2 = SPEECH_CHUNK_BUDGET;
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int splitForSpeech$lambda$4(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getRange().getLast();
    }
}
