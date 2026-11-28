package com.wangzan101.mika.voice;

import android.content.Context;
import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsModel;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.core.model.TtsResponse;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.voice.model.VoiceErrorCategory;
import com.wangzan101.mika.voice.model.VoiceModelError;
import java.io.File;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;

/* JADX INFO: compiled from: SystemTtsModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/voice/SystemTtsModel;", "Lcom/wangzan101/mika/core/model/TtsModel;", "context", "Landroid/content/Context;", "engineFactory", "Lkotlin/Function1;", "Lcom/wangzan101/mika/voice/SystemTtsEngine;", "resolvedLanguage", "Lkotlin/Function0;", "Lcom/wangzan101/mika/i18n/AppLanguage;", "outputDir", "Ljava/io/File;", "maxChars", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;I)V", "name", "", "getName", "()Ljava/lang/String;", "capabilities", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", "getCapabilities", "()Lcom/wangzan101/mika/core/model/TtsCapabilities;", "synthesize", "Lcom/wangzan101/mika/core/model/TtsResponse;", "request", "Lcom/wangzan101/mika/core/model/TtsRequest;", "(Lcom/wangzan101/mika/core/model/TtsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemTtsModel implements TtsModel {
    public static final int $stable = 8;
    private final TtsCapabilities capabilities;
    private final Context context;
    private final Function1<Context, SystemTtsEngine> engineFactory;
    private final int maxChars;
    private final String name;
    private final Function0<File> outputDir;
    private final Function0<AppLanguage> resolvedLanguage;

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.SystemTtsModel$synthesize$1, reason: invalid class name */
    /* JADX INFO: compiled from: SystemTtsModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.SystemTtsModel", f = "SystemTtsModel.kt", i = {0, 0, 1, 1}, l = {36, 75}, m = "synthesize", n = {"request", "engine", "engine", "file"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SystemTtsModel.this.synthesize(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SystemTtsModel(Context context, Function1<? super Context, ? extends SystemTtsEngine> engineFactory, Function0<? extends AppLanguage> resolvedLanguage, Function0<? extends File> outputDir, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engineFactory, "engineFactory");
        Intrinsics.checkNotNullParameter(resolvedLanguage, "resolvedLanguage");
        Intrinsics.checkNotNullParameter(outputDir, "outputDir");
        this.context = context;
        this.engineFactory = engineFactory;
        this.resolvedLanguage = resolvedLanguage;
        this.outputDir = outputDir;
        this.maxChars = i;
        this.name = "system-tts";
        this.capabilities = new TtsCapabilities(null, i, SetsKt.setOf("wav"));
    }

    public /* synthetic */ SystemTtsModel(Context context, Function1 function1, Function0 function0, Function0 function2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function1, function0, function2, (i2 & 16) != 0 ? new TtsCapabilities(null, 0, null, 7, null).getMaxChars() : i);
    }

    @Override // com.wangzan101.mika.core.model.TtsModel
    public String getName() {
        return this.name;
    }

    @Override // com.wangzan101.mika.core.model.TtsModel
    public TtsCapabilities getCapabilities() {
        return this.capabilities;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x013f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0146 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #9 {all -> 0x003d, blocks: (B:13:0x0038, B:51:0x0136, B:54:0x0140, B:56:0x0146, B:70:0x019f, B:71:0x01ac, B:50:0x012c, B:47:0x011d), top: B:114:0x0038, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x019f A[Catch: all -> 0x003d, TRY_ENTER, TryCatch #9 {all -> 0x003d, blocks: (B:13:0x0038, B:51:0x0136, B:54:0x0140, B:56:0x0146, B:70:0x019f, B:71:0x01ac, B:50:0x012c, B:47:0x011d), top: B:114:0x0038, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [com.wangzan101.mika.voice.SystemTtsEngine] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.wangzan101.mika.voice.SystemTtsModel$synthesize$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.wangzan101.mika.voice.SystemTtsEngine] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.wangzan101.mika.voice.SystemTtsEngine] */
    @Override // com.wangzan101.mika.core.model.TtsModel
    public Object synthesize(TtsRequest ttsRequest, Continuation<? super TtsResponse> continuation) throws Throwable {
        ?? anonymousClass1;
        Throwable th;
        ?? r5;
        SystemTtsEngine systemTtsEngineInvoke;
        TtsRequest ttsRequest2;
        Locale localeForLanguageTag;
        Throwable th2;
        File file;
        Object objM9749constructorimpl;
        byte[] bArr;
        byte[] bArr2;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) continuation;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label -= Integer.MIN_VALUE;
                anonymousClass1 = anonymousClass2;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objAwait);
                    systemTtsEngineInvoke = this.engineFactory.invoke(this.context);
                    final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                    systemTtsEngineInvoke.init(new Function1() { // from class: com.wangzan101.mika.voice.SystemTtsModel$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SystemTtsModel.synthesize$lambda$0(completableDeferredCompletableDeferred$default, ((Integer) obj).intValue());
                        }
                    });
                    ttsRequest2 = ttsRequest;
                    anonymousClass1.L$0 = ttsRequest2;
                    anonymousClass1.L$1 = systemTtsEngineInvoke;
                    anonymousClass1.label = 1;
                    objAwait = completableDeferredCompletableDeferred$default.await(anonymousClass1);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        file = (File) anonymousClass1.L$1;
                        anonymousClass1 = (SystemTtsEngine) anonymousClass1.L$0;
                        try {
                            ResultKt.throwOnFailure(objAwait);
                            anonymousClass1 = anonymousClass1;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                SystemTtsModel systemTtsModel = this;
                                objM9749constructorimpl = Result.m9749constructorimpl(FilesKt.readBytes(file));
                            } catch (Throwable th3) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                            }
                            bArr = new byte[0];
                            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                                objM9749constructorimpl = bArr;
                            }
                            bArr2 = (byte[]) objM9749constructorimpl;
                            if (bArr2.length != 0) {
                                throw new VoiceModelError.Protocol(VoiceErrorCategory.PROTOCOL_ERROR, "System text-to-speech produced no audio", null, 4, null);
                            }
                            TtsResponse ttsResponse = new TtsResponse(bArr2, "audio/wav", null, null, 12, null);
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                SystemTtsModel systemTtsModel2 = this;
                                Result.m9749constructorimpl(Boxing.boxBoolean(file.delete()));
                            } catch (Throwable th4) {
                                Result.Companion companion4 = Result.INSTANCE;
                                Result.m9749constructorimpl(ResultKt.createFailure(th4));
                            }
                            try {
                                Result.Companion companion5 = Result.INSTANCE;
                                SystemTtsModel systemTtsModel3 = this;
                                anonymousClass1.stop();
                                Result.m9749constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th5) {
                                Result.Companion companion6 = Result.INSTANCE;
                                Result.m9749constructorimpl(ResultKt.createFailure(th5));
                            }
                            try {
                                Result.Companion companion7 = Result.INSTANCE;
                                SystemTtsModel systemTtsModel4 = this;
                                anonymousClass1.shutdown();
                                Result.m9749constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th6) {
                                Result.Companion companion8 = Result.INSTANCE;
                                Result.m9749constructorimpl(ResultKt.createFailure(th6));
                            }
                            return ttsResponse;
                        } catch (Throwable th7) {
                            th2 = th7;
                            anonymousClass1 = anonymousClass1;
                            try {
                                Result.Companion companion9 = Result.INSTANCE;
                                Result.m9749constructorimpl(Boxing.boxBoolean(file.delete()));
                                throw th2;
                            } catch (Throwable th8) {
                                Result.Companion companion10 = Result.INSTANCE;
                                Result.m9749constructorimpl(ResultKt.createFailure(th8));
                                throw th2;
                            }
                        }
                    }
                    systemTtsEngineInvoke = (SystemTtsEngine) anonymousClass1.L$1;
                    ttsRequest2 = (TtsRequest) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objAwait);
                }
                if (((Number) objAwait).intValue() == -1) {
                    throw new VoiceModelError.Protocol(VoiceErrorCategory.SYSTEM_UNAVAILABLE, "System text-to-speech engine is unavailable", null, 4, null);
                }
                String speechTag = this.resolvedLanguage.invoke().getSpeechTag();
                if (speechTag == null || (localeForLanguageTag = Locale.forLanguageTag(speechTag)) == null) {
                    localeForLanguageTag = Locale.getDefault();
                }
                Intrinsics.checkNotNull(localeForLanguageTag);
                int language = systemTtsEngineInvoke.setLanguage(localeForLanguageTag);
                if (language == -2) {
                    throw new VoiceModelError.Protocol(VoiceErrorCategory.SYSTEM_UNAVAILABLE, "System text-to-speech does not support this language", null, 4, null);
                }
                if (language == -1) {
                    throw new VoiceModelError.Protocol(VoiceErrorCategory.SYSTEM_UNAVAILABLE, "System text-to-speech language data is missing", null, 4, null);
                }
                Float speed = ttsRequest2.getSpeed();
                systemTtsEngineInvoke.setSpeechRate(speed != null ? speed.floatValue() : 1.0f);
                File fileInvoke = this.outputDir.invoke();
                fileInvoke.mkdirs();
                File file2 = new File(fileInvoke, "mika-tts-" + System.nanoTime() + ".wav");
                String str = "mika-tts-" + System.nanoTime();
                try {
                    final CompletableDeferred completableDeferredCompletableDeferred$default2 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                    systemTtsEngineInvoke.setOnUtteranceProgressListener(new Function1() { // from class: com.wangzan101.mika.voice.SystemTtsModel$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SystemTtsModel.synthesize$lambda$1(completableDeferredCompletableDeferred$default2, (String) obj);
                        }
                    }, new Function1() { // from class: com.wangzan101.mika.voice.SystemTtsModel$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SystemTtsModel.synthesize$lambda$2(completableDeferredCompletableDeferred$default2, (String) obj);
                        }
                    });
                    if (systemTtsEngineInvoke.synthesizeToFile(ttsRequest2.getText(), file2, str) != 0) {
                        throw new VoiceModelError.Protocol(VoiceErrorCategory.SYSTEM_UNAVAILABLE, "System text-to-speech synthesis failed", null, 4, null);
                    }
                    anonymousClass1.L$0 = systemTtsEngineInvoke;
                    anonymousClass1.L$1 = file2;
                    anonymousClass1.label = 2;
                    if (completableDeferredCompletableDeferred$default2.await(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anonymousClass1 = systemTtsEngineInvoke;
                    file = file2;
                    Result.Companion companion11 = Result.INSTANCE;
                    SystemTtsModel systemTtsModel5 = this;
                    objM9749constructorimpl = Result.m9749constructorimpl(FilesKt.readBytes(file));
                    bArr = new byte[0];
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = bArr;
                    }
                    bArr2 = (byte[]) objM9749constructorimpl;
                    if (bArr2.length != 0) {
                        throw new VoiceModelError.Protocol(VoiceErrorCategory.PROTOCOL_ERROR, "System text-to-speech produced no audio", null, 4, null);
                    }
                    TtsResponse ttsResponse2 = new TtsResponse(bArr2, "audio/wav", null, null, 12, null);
                    Result.Companion companion12 = Result.INSTANCE;
                    SystemTtsModel systemTtsModel6 = this;
                    Result.m9749constructorimpl(Boxing.boxBoolean(file.delete()));
                    Result.Companion companion13 = Result.INSTANCE;
                    SystemTtsModel systemTtsModel7 = this;
                    anonymousClass1.stop();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                    Result.Companion companion14 = Result.INSTANCE;
                    SystemTtsModel systemTtsModel8 = this;
                    anonymousClass1.shutdown();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                    return ttsResponse2;
                } catch (Throwable th9) {
                    th2 = th9;
                    anonymousClass1 = systemTtsEngineInvoke;
                    file = file2;
                    Result.Companion companion15 = Result.INSTANCE;
                    Result.m9749constructorimpl(Boxing.boxBoolean(file.delete()));
                    throw th2;
                }
            } catch (Throwable th10) {
                th = th10;
                r5 = i;
                try {
                    Result.Companion companion16 = Result.INSTANCE;
                    r5.stop();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th11) {
                    Result.Companion companion17 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th11));
                }
                try {
                    Result.Companion companion18 = Result.INSTANCE;
                    r5.shutdown();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                    throw th;
                } catch (Throwable th12) {
                    Result.Companion companion19 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th12));
                    throw th;
                }
            }
        } catch (Throwable th13) {
            th = th13;
            r5 = anonymousClass1;
            Result.Companion companion110 = Result.INSTANCE;
            r5.stop();
            Result.m9749constructorimpl(Unit.INSTANCE);
            Result.Companion companion111 = Result.INSTANCE;
            r5.shutdown();
            Result.m9749constructorimpl(Unit.INSTANCE);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit synthesize$lambda$0(CompletableDeferred completableDeferred, int i) {
        completableDeferred.complete(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit synthesize$lambda$1(CompletableDeferred completableDeferred, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        completableDeferred.complete(Unit.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit synthesize$lambda$2(CompletableDeferred completableDeferred, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        completableDeferred.completeExceptionally(new VoiceModelError.Protocol(VoiceErrorCategory.SYSTEM_UNAVAILABLE, "System text-to-speech synthesis failed", null, 4, null));
        return Unit.INSTANCE;
    }
}
