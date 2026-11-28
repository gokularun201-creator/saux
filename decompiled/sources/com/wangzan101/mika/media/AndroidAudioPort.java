package com.wangzan101.mika.media;

import android.content.Context;
import android.webkit.MimeTypeMap;
import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.cap.audio.AudioExporter;
import com.wangzan101.mika.cap.sandbox.Attachments;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.cap.audio.AudioPort;
import com.wangzan101.mika.core.cap.web.WebLimitsKt;
import com.wangzan101.mika.core.chat.GeneratedAudio;
import com.wangzan101.mika.core.model.SavedAudio;
import com.wangzan101.mika.core.model.StoredAudio;
import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsError;
import com.wangzan101.mika.core.model.TtsModel;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.core.model.TtsResponse;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: AndroidAudioPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001BB§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\u000b\u0012$\b\u0002\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0011\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00190\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u000200H\u0096@¢\u0006\u0002\u00101J\u0016\u00102\u001a\u00020\r2\u0006\u0010/\u001a\u000200H\u0096@¢\u0006\u0002\u00101J(\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00122\b\u00106\u001a\u0004\u0018\u00010\u00052\u0006\u00107\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u00108J \u00109\u001a\u00020\f2\u0006\u0010:\u001a\u00020\u00052\b\u0010;\u001a\u0004\u0018\u00010\u0005H\u0096@¢\u0006\u0002\u0010<J\u0012\u0010=\u001a\u0004\u0018\u00010\u00052\u0006\u0010:\u001a\u00020\u0005H\u0002J\"\u0010>\u001a\u00020\u00052\b\u0010?\u001a\u0004\u0018\u00010\u00052\u0006\u00107\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\u0005H\u0002J\u0010\u0010A\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00190\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010&R\u001b\u0010)\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b+\u0010,¨\u0006C"}, d2 = {"Lcom/wangzan101/mika/media/AndroidAudioPort;", "Lcom/wangzan101/mika/core/cap/audio/AudioPort;", "context", "Landroid/content/Context;", TerminalActivity.EXTRA_CONVERSATION, "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/TtsModel;", "capabilities", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", "onSaved", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/model/SavedAudio;", "", "onGenerated", "Lcom/wangzan101/mika/core/chat/GeneratedAudio;", "onSpeak", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/model/TtsResponse;", "Lkotlin/coroutines/Continuation;", "", "defaultVoice", "defaultSpeed", "", "resolveWorkspace", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/wangzan101/mika/core/model/TtsModel;Lcom/wangzan101/mika/core/model/TtsCapabilities;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/Float;Lkotlin/jvm/functions/Function1;)V", "getCapabilities", "()Lcom/wangzan101/mika/core/model/TtsCapabilities;", "Lkotlin/jvm/functions/Function2;", "Ljava/lang/Float;", "modelName", "getModelName", "()Ljava/lang/String;", "dirs", "Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "getDirs", "()Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "dirs$delegate", "Lkotlin/Lazy;", VoiceVendors.F_WORKSPACE, "Ljava/io/File;", "getWorkspace", "()Ljava/io/File;", "workspace$delegate", "synthesize", "request", "Lcom/wangzan101/mika/core/model/TtsRequest;", "(Lcom/wangzan101/mika/core/model/TtsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "speak", "store", "Lcom/wangzan101/mika/core/model/StoredAudio;", "response", "nameHint", "text", "(Lcom/wangzan101/mika/core/model/TtsResponse;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveToMusic", "path", "name", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "relative", "baseName", "hint", "mime", "extensionOf", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidAudioPort implements AudioPort {

    @Deprecated
    public static final String DIRECTORY = "out/audio";

    @Deprecated
    public static final long MAX_AUDIO_BYTES = 20971520;
    private final TtsCapabilities capabilities;
    private final Context context;
    private final String conversationId;
    private final Float defaultSpeed;
    private final String defaultVoice;

    /* JADX INFO: renamed from: dirs$delegate, reason: from kotlin metadata */
    private final Lazy dirs;
    private final TtsModel model;
    private final Function1<GeneratedAudio, Unit> onGenerated;
    private final Function1<SavedAudio, Unit> onSaved;
    private final Function2<TtsResponse, Continuation<? super Unit>, Object> onSpeak;
    private final Function1<String, WorkspaceKey> resolveWorkspace;

    /* JADX INFO: renamed from: workspace$delegate, reason: from kotlin metadata */
    private final Lazy workspace;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidAudioPort$speak$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidAudioPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.media.AndroidAudioPort", f = "AndroidAudioPort.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15, MotionEventCompat.AXIS_GENERIC_15}, m = "speak", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidAudioPort.this.speak(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidAudioPort(Context context, String conversationId, TtsModel model, TtsCapabilities capabilities, Function1<? super SavedAudio, Unit> onSaved, Function1<? super GeneratedAudio, Unit> onGenerated, Function2<? super TtsResponse, ? super Continuation<? super Unit>, ? extends Object> onSpeak, String str, Float f, Function1<? super String, ? extends WorkspaceKey> resolveWorkspace) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(onSaved, "onSaved");
        Intrinsics.checkNotNullParameter(onGenerated, "onGenerated");
        Intrinsics.checkNotNullParameter(onSpeak, "onSpeak");
        Intrinsics.checkNotNullParameter(resolveWorkspace, "resolveWorkspace");
        this.context = context;
        this.conversationId = conversationId;
        this.model = model;
        this.capabilities = capabilities;
        this.onSaved = onSaved;
        this.onGenerated = onGenerated;
        this.onSpeak = onSpeak;
        this.defaultVoice = str;
        this.defaultSpeed = f;
        this.resolveWorkspace = resolveWorkspace;
        this.dirs = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.media.AndroidAudioPort$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidAudioPort.dirs_delegate$lambda$2(this.f$0);
            }
        });
        this.workspace = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.media.AndroidAudioPort$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidAudioPort.workspace_delegate$lambda$3(this.f$0);
            }
        });
    }

    @Override // com.wangzan101.mika.core.cap.audio.AudioPort
    public TtsCapabilities getCapabilities() {
        return this.capabilities;
    }

    public /* synthetic */ AndroidAudioPort(Context context, String str, TtsModel ttsModel, TtsCapabilities ttsCapabilities, Function1 function1, Function1 function2, Function2 function3, String str2, Float f, Function1 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, ttsModel, ttsCapabilities, (i & 16) != 0 ? new Function1() { // from class: com.wangzan101.mika.media.AndroidAudioPort$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidAudioPort._init_$lambda$0((SavedAudio) obj);
            }
        } : function1, (i & 32) != 0 ? new Function1() { // from class: com.wangzan101.mika.media.AndroidAudioPort$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidAudioPort._init_$lambda$1((GeneratedAudio) obj);
            }
        } : function2, (i & 64) != 0 ? new AnonymousClass3(null) : function3, (i & 128) != 0 ? null : str2, (i & 256) != 0 ? null : f, (i & 512) != 0 ? AnonymousClass4.INSTANCE : function4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(SavedAudio it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidAudioPort$3, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidAudioPort.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/core/model/TtsResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.media.AndroidAudioPort$3", f = "AndroidAudioPort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<TtsResponse, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(TtsResponse ttsResponse, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(ttsResponse, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(GeneratedAudio it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidAudioPort$4, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidAudioPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<String, WorkspaceKey.Conversation> {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        AnonymousClass4() {
            super(1, WorkspaceKey.Conversation.class, "<init>", "<init>(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final WorkspaceKey.Conversation invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return new WorkspaceKey.Conversation(p0);
        }
    }

    @Override // com.wangzan101.mika.core.cap.audio.AudioPort
    public String getModelName() {
        return this.model.getModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SandboxDirs dirs_delegate$lambda$2(AndroidAudioPort androidAudioPort) {
        return new SandboxDirs(androidAudioPort.context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SandboxDirs getDirs() {
        return (SandboxDirs) this.dirs.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getWorkspace() {
        return (File) this.workspace.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File workspace_delegate$lambda$3(AndroidAudioPort androidAudioPort) {
        return androidAudioPort.getDirs().workspace(androidAudioPort.resolveWorkspace.invoke(androidAudioPort.conversationId));
    }

    @Override // com.wangzan101.mika.core.cap.audio.AudioPort
    public Object synthesize(TtsRequest ttsRequest, Continuation<? super TtsResponse> continuation) {
        TtsModel ttsModel = this.model;
        String voice = ttsRequest.getVoice();
        if (voice == null) {
            voice = this.defaultVoice;
        }
        String str = voice;
        Float speed = ttsRequest.getSpeed();
        return ttsModel.synthesize(TtsRequest.copy$default(ttsRequest, null, str, speed == null ? this.defaultSpeed : speed, null, 9, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.audio.AudioPort
    public Object speak(TtsRequest ttsRequest, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Function2 function2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                function2 = (Function2) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Function2<TtsResponse, Continuation<? super Unit>, Object> function3 = this.onSpeak;
        anonymousClass1.L$0 = function3;
        anonymousClass1.label = 1;
        Object objSynthesize = synthesize(ttsRequest, anonymousClass1);
        if (objSynthesize == coroutine_suspended) {
            return coroutine_suspended;
        }
        obj = objSynthesize;
        function2 = function3;
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        if (function2.invoke(obj, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidAudioPort$store$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidAudioPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/StoredAudio;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.media.AndroidAudioPort$store$2", f = "AndroidAudioPort.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
    static final class C15452 extends SuspendLambda implements Function1<Continuation<? super StoredAudio>, Object> {
        final /* synthetic */ String $name;
        final /* synthetic */ TtsResponse $response;
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15452(String str, TtsResponse ttsResponse, String str2, Continuation<? super C15452> continuation) {
            super(1, continuation);
            this.$name = str;
            this.$response = ttsResponse;
            this.$text = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AndroidAudioPort.this.new C15452(this.$name, this.$response, this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super StoredAudio> continuation) {
            return ((C15452) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidAudioPort$store$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidAudioPort.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/StoredAudio;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.media.AndroidAudioPort$store$2$1", f = "AndroidAudioPort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super StoredAudio>, Object> {
            final /* synthetic */ String $name;
            final /* synthetic */ TtsResponse $response;
            final /* synthetic */ String $text;
            int label;
            final /* synthetic */ AndroidAudioPort this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidAudioPort androidAudioPort, String str, TtsResponse ttsResponse, String str2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidAudioPort;
                this.$name = str;
                this.$response = ttsResponse;
                this.$text = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$name, this.$response, this.$text, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super StoredAudio> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pairCreateNumbered$default = WorkspaceFileGate.createNumbered$default(this.this$0.getDirs().getGate(), this.this$0.getWorkspace(), AndroidAudioPort.DIRECTORY, this.$name, 0, 8, null);
                    String str = (String) pairCreateNumbered$default.component1();
                    GatedFile gatedFile = (GatedFile) pairCreateNumbered$default.component2();
                    try {
                        gatedFile.write(this.$response.getBytes());
                        String str2 = "/workspace/out/audio/" + str;
                        this.this$0.onGenerated.invoke(new GeneratedAudio(str2, this.$response.getDurationMs(), this.$text, Boxing.boxLong(System.currentTimeMillis())));
                        return new StoredAudio(str2, this.$response.getBytes().length, this.$response.getMime(), this.$response.getDurationMs());
                    } finally {
                        gatedFile.close();
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(AndroidAudioPort.this, this.$name, this.$response, this.$text, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Override // com.wangzan101.mika.core.cap.audio.AudioPort
    public Object store(TtsResponse ttsResponse, String str, String str2, Continuation<? super StoredAudio> continuation) {
        return getDirs().getTree().shared(new C15452(baseName(str, str2, ttsResponse.getMime()), ttsResponse, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidAudioPort$saveToMusic$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidAudioPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/SavedAudio;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.media.AndroidAudioPort$saveToMusic$2", f = "AndroidAudioPort.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super SavedAudio>, Object> {
        final /* synthetic */ String $name;
        final /* synthetic */ String $path;
        final /* synthetic */ String $rel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$rel = str;
            this.$path = str2;
            this.$name = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AndroidAudioPort.this.new AnonymousClass2(this.$rel, this.$path, this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super SavedAudio> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidAudioPort$saveToMusic$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidAudioPort.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/SavedAudio;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.media.AndroidAudioPort$saveToMusic$2$1", f = "AndroidAudioPort.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SavedAudio>, Object> {
            final /* synthetic */ String $name;
            final /* synthetic */ String $path;
            final /* synthetic */ String $rel;
            int label;
            final /* synthetic */ AndroidAudioPort this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidAudioPort androidAudioPort, String str, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidAudioPort;
                this.$rel = str;
                this.$path = str2;
                this.$name = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$rel, this.$path, this.$name, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SavedAudio> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0081  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws IOException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(this.this$0.getDirs().getGate(), this.this$0.getWorkspace(), this.$rel, null, 4, null);
                    try {
                        GatedFile gatedFile = gatedFileOpenRead$default;
                        if (gatedFile.getSize() > 20971520) {
                            throw new TtsError.TooLarge(gatedFile.getSize());
                        }
                        byte[] bArr = gatedFile.read(0L, (int) gatedFile.getSize());
                        CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                        MimeTypeMap singleton = MimeTypeMap.getSingleton();
                        String lowerCase = StringsKt.substringAfterLast(this.$path, '.', "").toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                        if (mimeTypeFromExtension == null) {
                            mimeTypeFromExtension = "audio/wav";
                        } else {
                            if (!StringsKt.startsWith$default(mimeTypeFromExtension, "audio/", false, 2, (Object) null)) {
                                mimeTypeFromExtension = null;
                            }
                            if (mimeTypeFromExtension == null) {
                                mimeTypeFromExtension = "audio/wav";
                            }
                        }
                        AudioExporter audioExporter = new AudioExporter(this.this$0.context);
                        String strSubstringAfterLast$default = this.$name;
                        if (strSubstringAfterLast$default == null) {
                            strSubstringAfterLast$default = StringsKt.substringAfterLast$default(this.$path, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
                        }
                        this.label = 1;
                        obj = audioExporter.save(bArr, mimeTypeFromExtension, strSubstringAfterLast$default, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(gatedFileOpenRead$default, th);
                            throw th2;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                SavedAudio savedAudio = (SavedAudio) obj;
                this.this$0.onSaved.invoke(savedAudio);
                return savedAudio;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(AndroidAudioPort.this, this.$rel, this.$path, this.$name, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Override // com.wangzan101.mika.core.cap.audio.AudioPort
    public Object saveToMusic(String str, String str2, Continuation<? super SavedAudio> continuation) throws TtsError.Unsupported {
        String strRelative = relative(str);
        if (strRelative == null) {
            throw new TtsError.Unsupported("the path must be under /workspace");
        }
        return getDirs().getTree().shared(new AnonymousClass2(strRelative, str, str2, null), continuation);
    }

    private final String relative(String path) {
        String string = StringsKt.trim((CharSequence) path).toString();
        if (!StringsKt.startsWith$default(string, WebLimitsKt.WORKSPACE_PREFIX, false, 2, (Object) null)) {
            return null;
        }
        String strRemovePrefix = StringsKt.removePrefix(string, (CharSequence) WebLimitsKt.WORKSPACE_PREFIX);
        String str = strRemovePrefix;
        if (str.length() != 0) {
            List<String> listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
            if (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty()) {
                for (String str2 : listSplit$default) {
                    if (str2.length() != 0 && !Intrinsics.areEqual(str2, ".") && !Intrinsics.areEqual(str2, "..")) {
                    }
                }
            }
            return strRemovePrefix;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    private final String baseName(String hint, String text, String mime) {
        String str;
        if (hint == null) {
            str = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(text));
            if (str == null) {
                str = "";
            }
            hint = StringsKt.take(str, 24);
        } else {
            if (StringsKt.isBlank(hint)) {
                hint = null;
            }
            if (hint == null) {
                str = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(text));
                if (str == null) {
                    str = "";
                }
                hint = StringsKt.take(str, 24);
            }
        }
        String strSafeName = Attachments.INSTANCE.safeName(hint);
        if (StringsKt.isBlank(strSafeName)) {
            strSafeName = AudioCapabilityKt.AUDIO;
        }
        String str2 = strSafeName;
        if (StringsKt.substringAfterLast(str2, '.', "").length() != 0) {
            return str2;
        }
        return str2 + "." + extensionOf(mime);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0052 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (r2.equals("mp3") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return "mp3";
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002e, code lost:
    
        if (r2.equals("mpeg") == false) goto L23;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String extensionOf(java.lang.String r3) {
        /*
            r2 = this;
            r2 = 47
            java.lang.String r0 = ""
            java.lang.String r2 = kotlin.text.StringsKt.substringAfter(r3, r2, r0)
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r3)
            java.lang.String r3 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            int r3 = r2.hashCode()
            java.lang.String r0 = "ogg"
            java.lang.String r1 = "mp3"
            switch(r3) {
                case 96323: goto L4a;
                case 108272: goto L41;
                case 109967: goto L3a;
                case 3145576: goto L31;
                case 3358085: goto L28;
                case 3418175: goto L1f;
                default: goto L1e;
            }
        L1e:
            goto L52
        L1f:
            java.lang.String r3 = "opus"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L54
            goto L52
        L28:
            java.lang.String r3 = "mpeg"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L48
            goto L52
        L31:
            java.lang.String r0 = "flac"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L54
            goto L52
        L3a:
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L54
            goto L52
        L41:
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L48
            goto L52
        L48:
            r0 = r1
            goto L54
        L4a:
            java.lang.String r0 = "aac"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L54
        L52:
            java.lang.String r0 = "wav"
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.media.AndroidAudioPort.extensionOf(java.lang.String):java.lang.String");
    }

    /* JADX INFO: compiled from: AndroidAudioPort.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/media/AndroidAudioPort$Companion;", "", "<init>", "()V", "DIRECTORY", "", "MAX_AUDIO_BYTES", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
