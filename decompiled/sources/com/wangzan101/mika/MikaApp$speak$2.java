package com.wangzan101.mika;

import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsModel;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.media.ReadAloudKt;
import com.wangzan101.mika.settings.ProviderServicesKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.VoiceChoice;
import com.wangzan101.mika.settings.VoiceSettings;
import com.wangzan101.mika.voice.VoicePlayer;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "words", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.MikaApp$speak$2", f = "MikaApp.kt", i = {}, l = {467, 475}, m = "invokeSuspend", n = {}, s = {})
final class MikaApp$speak$2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MikaApp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MikaApp$speak$2(MikaApp mikaApp, Continuation<? super MikaApp$speak$2> continuation) {
        super(2, continuation);
        this.this$0 = mikaApp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MikaApp$speak$2 mikaApp$speak$2 = new MikaApp$speak$2(this.this$0, continuation);
        mikaApp$speak$2.L$0 = obj;
        return mikaApp$speak$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((MikaApp$speak$2) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            VoiceModelEnvironment voiceModelEnvironment = VoiceModelEnvironment.INSTANCE.get(this.this$0);
            if (voiceModelEnvironment.getTts().getMigrated()) {
                this.label = 1;
                if (ReadAloudKt.readAloudMigrated(str, this.this$0.getVoiceSettings(), this.this$0, voiceModelEnvironment.getTts(), new AnonymousClass1(this.this$0, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                VoiceSettings voiceSettings = this.this$0.getVoiceSettings();
                final MikaApp mikaApp = this.this$0;
                this.label = 2;
                if (ReadAloudKt.readAloud(str, voiceSettings, new Function2() { // from class: com.wangzan101.mika.MikaApp$speak$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return MikaApp$speak$2.invokeSuspend$lambda$0(mikaApp, (VoiceChoice) obj2, (TtsCapabilities) obj3);
                    }
                }, new AnonymousClass3(this.this$0, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$speak$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\n"}, d2 = {"<anonymous>", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/TtsModel;", "requests", "", "Lcom/wangzan101/mika/core/model/TtsRequest;", "streaming", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$speak$2$1", f = "MikaApp.kt", i = {}, l = {472}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function4<TtsModel, List<? extends TtsRequest>, Boolean, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ MikaApp this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MikaApp mikaApp, Continuation<? super AnonymousClass1> continuation) {
            super(4, continuation);
            this.this$0 = mikaApp;
        }

        public final Object invoke(TtsModel ttsModel, List<TtsRequest> list, boolean z, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = ttsModel;
            anonymousClass1.L$1 = list;
            anonymousClass1.Z$0 = z;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(TtsModel ttsModel, List<? extends TtsRequest> list, Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(ttsModel, (List<TtsRequest>) list, bool.booleanValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TtsModel ttsModel = (TtsModel) this.L$0;
                List list = (List) this.L$1;
                boolean z = this.Z$0;
                this.L$0 = null;
                this.label = 1;
                if (VoicePlayer.playRequests$app_release$default(this.this$0.getVoicePlayer(), ttsModel, list, z, null, this, 8, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$speak$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\n"}, d2 = {"<anonymous>", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/TtsModel;", "requests", "", "Lcom/wangzan101/mika/core/model/TtsRequest;", "streaming", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$speak$2$3", f = "MikaApp.kt", i = {}, l = {479}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function4<TtsModel, List<? extends TtsRequest>, Boolean, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ boolean Z$0;
        int label;
        final /* synthetic */ MikaApp this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(MikaApp mikaApp, Continuation<? super AnonymousClass3> continuation) {
            super(4, continuation);
            this.this$0 = mikaApp;
        }

        public final Object invoke(TtsModel ttsModel, List<TtsRequest> list, boolean z, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
            anonymousClass3.L$0 = ttsModel;
            anonymousClass3.L$1 = list;
            anonymousClass3.Z$0 = z;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(TtsModel ttsModel, List<? extends TtsRequest> list, Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(ttsModel, (List<TtsRequest>) list, bool.booleanValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TtsModel ttsModel = (TtsModel) this.L$0;
                List list = (List) this.L$1;
                boolean z = this.Z$0;
                this.L$0 = null;
                this.label = 1;
                if (VoicePlayer.playRequests$app_release$default(this.this$0.getVoicePlayer(), ttsModel, list, z, null, this, 8, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TtsModel invokeSuspend$lambda$0(MikaApp mikaApp, VoiceChoice voiceChoice, TtsCapabilities ttsCapabilities) {
        return ProviderServicesKt.ttsModel(ProviderStore.INSTANCE.get(mikaApp), voiceChoice, ttsCapabilities);
    }
}
