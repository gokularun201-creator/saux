package com.wangzan101.mika.voice;

import android.content.Context;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import androidx.core.app.NotificationCompat;
import java.io.File;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemTtsEngine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\t\u001a\u00020\n2!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\n0\fH\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J0\u0010\u0017\u001a\u00020\n2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0\f2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0\fH\u0016J \u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0019H\u0016J\b\u0010 \u001a\u00020\nH\u0016J\b\u0010!\u001a\u00020\nH\u0016R\u0016\u0010\u0002\u001a\n \u0006*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/voice/AndroidSystemTtsEngine;", "Lcom/wangzan101/mika/voice/SystemTtsEngine;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "kotlin.jvm.PlatformType", "tts", "Landroid/speech/tts/TextToSpeech;", "init", "", "onInit", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", NotificationCompat.CATEGORY_STATUS, "setLanguage", "locale", "Ljava/util/Locale;", "setSpeechRate", "rate", "", "setOnUtteranceProgressListener", "onDone", "", "onError", "synthesizeToFile", "text", "file", "Ljava/io/File;", "utteranceId", "stop", "shutdown", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidSystemTtsEngine implements SystemTtsEngine {
    public static final int $stable = 8;
    private final Context context;
    private TextToSpeech tts;

    public AndroidSystemTtsEngine(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
    }

    @Override // com.wangzan101.mika.voice.SystemTtsEngine
    public void init(final Function1<? super Integer, Unit> onInit) {
        Intrinsics.checkNotNullParameter(onInit, "onInit");
        this.tts = new TextToSpeech(this.context, new TextToSpeech.OnInitListener() { // from class: com.wangzan101.mika.voice.AndroidSystemTtsEngine$$ExternalSyntheticLambda0
            @Override // android.speech.tts.TextToSpeech.OnInitListener
            public final void onInit(int i) {
                AndroidSystemTtsEngine.init$lambda$0(onInit, i);
            }
        });
    }

    @Override // com.wangzan101.mika.voice.SystemTtsEngine
    public int setLanguage(Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        TextToSpeech textToSpeech = this.tts;
        if (textToSpeech != null) {
            return textToSpeech.setLanguage(locale);
        }
        return -1;
    }

    @Override // com.wangzan101.mika.voice.SystemTtsEngine
    public int setSpeechRate(float rate) {
        TextToSpeech textToSpeech = this.tts;
        if (textToSpeech != null) {
            return textToSpeech.setSpeechRate(rate);
        }
        return -1;
    }

    @Override // com.wangzan101.mika.voice.SystemTtsEngine
    public void setOnUtteranceProgressListener(final Function1<? super String, Unit> onDone, final Function1<? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        Intrinsics.checkNotNullParameter(onError, "onError");
        TextToSpeech textToSpeech = this.tts;
        if (textToSpeech != null) {
            textToSpeech.setOnUtteranceProgressListener(new UtteranceProgressListener() { // from class: com.wangzan101.mika.voice.AndroidSystemTtsEngine.setOnUtteranceProgressListener.1
                @Override // android.speech.tts.UtteranceProgressListener
                public void onStart(String utteranceId) {
                    Intrinsics.checkNotNullParameter(utteranceId, "utteranceId");
                }

                @Override // android.speech.tts.UtteranceProgressListener
                public void onDone(String utteranceId) {
                    Intrinsics.checkNotNullParameter(utteranceId, "utteranceId");
                    onDone.invoke(utteranceId);
                }

                @Override // android.speech.tts.UtteranceProgressListener
                public void onError(String utteranceId) {
                    Intrinsics.checkNotNullParameter(utteranceId, "utteranceId");
                    onError.invoke(utteranceId);
                }

                @Override // android.speech.tts.UtteranceProgressListener
                public void onError(String utteranceId, int errorCode) {
                    Intrinsics.checkNotNullParameter(utteranceId, "utteranceId");
                    onError.invoke(utteranceId);
                }
            });
        }
    }

    @Override // com.wangzan101.mika.voice.SystemTtsEngine
    public int synthesizeToFile(String text, File file, String utteranceId) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(utteranceId, "utteranceId");
        TextToSpeech textToSpeech = this.tts;
        if (textToSpeech != null) {
            return textToSpeech.synthesizeToFile(text, (Bundle) null, file, utteranceId);
        }
        return -1;
    }

    @Override // com.wangzan101.mika.voice.SystemTtsEngine
    public void stop() {
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidSystemTtsEngine androidSystemTtsEngine = this;
            TextToSpeech textToSpeech = this.tts;
            Result.m9749constructorimpl(textToSpeech != null ? Integer.valueOf(textToSpeech.stop()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.wangzan101.mika.voice.SystemTtsEngine
    public void shutdown() {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidSystemTtsEngine androidSystemTtsEngine = this;
            TextToSpeech textToSpeech = this.tts;
            if (textToSpeech != null) {
                textToSpeech.shutdown();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m9749constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        this.tts = null;
    }
}
