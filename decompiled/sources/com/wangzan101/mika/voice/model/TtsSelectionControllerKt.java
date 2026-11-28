package com.wangzan101.mika.voice.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TtsSelectionController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"settingsProtocol", "Lcom/wangzan101/mika/settings/TtsProtocol;", "Lcom/wangzan101/mika/voice/model/TtsProtocol;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TtsSelectionControllerKt {

    /* JADX INFO: compiled from: TtsSelectionController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TtsProtocol.values().length];
            try {
                iArr[TtsProtocol.OpenAiSpeech.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TtsProtocol.GeminiTts.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final com.wangzan101.mika.settings.TtsProtocol settingsProtocol(TtsProtocol ttsProtocol) {
        Intrinsics.checkNotNullParameter(ttsProtocol, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[ttsProtocol.ordinal()];
        if (i == 1) {
            return com.wangzan101.mika.settings.TtsProtocol.OpenAiSpeech;
        }
        if (i == 2) {
            return com.wangzan101.mika.settings.TtsProtocol.GeminiTts;
        }
        return com.wangzan101.mika.settings.TtsProtocol.AndroidSystem;
    }
}
