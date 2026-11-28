package com.wangzan101.mika.media;

import android.content.Context;
import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.core.cap.transcribe.TranscribeCapabilityKt;
import com.wangzan101.mika.core.cap.transcribe.TranscribeError;
import com.wangzan101.mika.core.cap.transcribe.TranscribePort;
import com.wangzan101.mika.core.cap.transcribe.Transcript;
import com.wangzan101.mika.core.cap.web.WebLimitsKt;
import com.wangzan101.mika.core.model.ClientHeaders;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.ModelSession;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderKeysKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voice.SpeechChoice;
import com.wangzan101.mika.voice.SpeechEngineSpec;
import com.wangzan101.mika.voice.TranscribeMethod;
import com.wangzan101.mika.voice.Transcriber;
import com.wangzan101.mika.voice.model.ResolvedAccount;
import com.wangzan101.mika.voice.model.ResolvedVoiceModel;
import com.wangzan101.mika.voice.model.SttSelectionController;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: AndroidTranscribePort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 12\u00020\u0001:\u00011Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012&\b\u0002\u0010\n\u001a \b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u000b\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J \u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0096@¢\u0006\u0002\u0010$J0\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0082@¢\u0006\u0002\u0010)J0\u0010*\u001a\u00020!2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0082@¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u0010\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\n\u001a \b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001d\u0010\u001e¨\u00062"}, d2 = {"Lcom/wangzan101/mika/media/AndroidTranscribePort;", "Lcom/wangzan101/mika/core/cap/transcribe/TranscribePort;", "context", "Landroid/content/Context;", TerminalActivity.EXTRA_CONVERSATION, "", "choice", "Lcom/wangzan101/mika/voice/SpeechChoice$Provider;", "stt", "Lcom/wangzan101/mika/voice/model/SttSelectionController;", "readFile", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "resolveWorkspace", "Lkotlin/Function1;", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/wangzan101/mika/voice/SpeechChoice$Provider;Lcom/wangzan101/mika/voice/model/SttSelectionController;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function2;", "dirs", "Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "getDirs", "()Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "dirs$delegate", "Lkotlin/Lazy;", VoiceVendors.F_WORKSPACE, "Ljava/io/File;", "getWorkspace", "()Ljava/io/File;", "workspace$delegate", TranscribeCapabilityKt.TRANSCRIBE, "Lcom/wangzan101/mika/core/cap/transcribe/Transcript;", "path", "language", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transcribeMigrated", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "bytes", "(Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transcribeLegacy", "(Lcom/wangzan101/mika/voice/SpeechChoice$Provider;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readAudio", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "relative", "mimeOf", "ext", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidTranscribePort implements TranscribePort {

    @Deprecated
    public static final long MAX_AUDIO_BYTES = 26214400;
    private final SpeechChoice.Provider choice;
    private final Context context;
    private final String conversationId;

    /* JADX INFO: renamed from: dirs$delegate, reason: from kotlin metadata */
    private final Lazy dirs;
    private final Function2<String, Continuation<? super byte[]>, Object> readFile;
    private final Function1<String, WorkspaceKey> resolveWorkspace;
    private final SttSelectionController stt;

    /* JADX INFO: renamed from: workspace$delegate, reason: from kotlin metadata */
    private final Lazy workspace;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidTranscribePort$transcribe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidTranscribePort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.media.AndroidTranscribePort", f = "AndroidTranscribePort.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {MotionEventCompat.AXIS_GENERIC_16, MotionEventCompat.AXIS_GENERIC_16, 48, 49}, m = TranscribeCapabilityKt.TRANSCRIBE, n = {"path", "language", "batch", "migrated", "path", "language", "batch", "migrated"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0"})
    static final class C15481 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C15481(Continuation<? super C15481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidTranscribePort.this.transcribe(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidTranscribePort$transcribeLegacy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidTranscribePort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.media.AndroidTranscribePort", f = "AndroidTranscribePort.kt", i = {0}, l = {86}, m = "transcribeLegacy", n = {"language"}, s = {"L$0"})
    static final class C15491 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15491(Continuation<? super C15491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidTranscribePort.this.transcribeLegacy(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidTranscribePort$transcribeMigrated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidTranscribePort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.media.AndroidTranscribePort", f = "AndroidTranscribePort.kt", i = {0}, l = {63}, m = "transcribeMigrated", n = {"language"}, s = {"L$0"})
    static final class C15501 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15501(Continuation<? super C15501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidTranscribePort.this.transcribeMigrated(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidTranscribePort(Context context, String conversationId, SpeechChoice.Provider provider, SttSelectionController stt, Function2<? super String, ? super Continuation<? super byte[]>, ? extends Object> function2, Function1<? super String, ? extends WorkspaceKey> resolveWorkspace) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(stt, "stt");
        Intrinsics.checkNotNullParameter(resolveWorkspace, "resolveWorkspace");
        this.context = context;
        this.conversationId = conversationId;
        this.choice = provider;
        this.stt = stt;
        this.readFile = function2;
        this.resolveWorkspace = resolveWorkspace;
        this.dirs = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.media.AndroidTranscribePort$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidTranscribePort.dirs_delegate$lambda$0(this.f$0);
            }
        });
        this.workspace = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.media.AndroidTranscribePort$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidTranscribePort.workspace_delegate$lambda$1(this.f$0);
            }
        });
    }

    public /* synthetic */ AndroidTranscribePort(Context context, String str, SpeechChoice.Provider provider, SttSelectionController sttSelectionController, Function2 function2, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, provider, (i & 8) != 0 ? VoiceModelEnvironment.INSTANCE.get(context).getStt() : sttSelectionController, (i & 16) != 0 ? null : function2, (i & 32) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidTranscribePort$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidTranscribePort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, WorkspaceKey.Conversation> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, WorkspaceKey.Conversation.class, "<init>", "<init>(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final WorkspaceKey.Conversation invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return new WorkspaceKey.Conversation(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SandboxDirs dirs_delegate$lambda$0(AndroidTranscribePort androidTranscribePort) {
        return new SandboxDirs(androidTranscribePort.context);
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
    public static final File workspace_delegate$lambda$1(AndroidTranscribePort androidTranscribePort) {
        return androidTranscribePort.getDirs().workspace(androidTranscribePort.resolveWorkspace.invoke(androidTranscribePort.conversationId));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e4 A[PHI: r14
  0x00e4: PHI (r14v15 java.lang.Object) = (r14v12 java.lang.Object), (r14v1 java.lang.Object) binds: [B:49:0x00e1, B:17:0x003e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:58:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0105 A[PHI: r14
  0x0105: PHI (r14v16 java.lang.Object) = (r14v11 java.lang.Object), (r14v1 java.lang.Object) binds: [B:57:0x0102, B:14:0x0031] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x0106  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.transcribe.TranscribePort
    public Object transcribe(String str, String str2, Continuation<? super Transcript> continuation) throws ModelError, TranscribeError.Unsupported {
        C15481 c15481;
        boolean migrated;
        ResolvedVoiceModel resolvedVoiceModelBatchModel;
        String str3;
        boolean z;
        String str4;
        ResolvedVoiceModel resolvedVoiceModel;
        Object audio;
        String str5;
        byte[] bArr;
        String str6;
        SpeechChoice.Provider provider;
        if (continuation instanceof C15481) {
            c15481 = (C15481) continuation;
            if ((c15481.label & Integer.MIN_VALUE) != 0) {
                c15481.label -= Integer.MIN_VALUE;
            } else {
                c15481 = new C15481(continuation);
            }
        } else {
            c15481 = new C15481(continuation);
        }
        C15481 c15482 = c15481;
        Object objTranscribeLegacy = c15482.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15482.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objTranscribeLegacy);
            migrated = this.stt.getMigrated();
            resolvedVoiceModelBatchModel = migrated ? this.stt.batchModel() : null;
            if (migrated && resolvedVoiceModelBatchModel == null) {
                throw new TranscribeError.Unsupported("the selected STT model cannot transcribe files; choose a batch speech model");
            }
            Function2<String, Continuation<? super byte[]>, Object> function2 = this.readFile;
            if (function2 != null) {
                c15482.L$0 = str;
                c15482.L$1 = str2;
                c15482.L$2 = resolvedVoiceModelBatchModel;
                c15482.Z$0 = migrated;
                c15482.label = 1;
                Object objInvoke = function2.invoke(str, c15482);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str;
                z = migrated;
                objTranscribeLegacy = objInvoke;
                ResolvedVoiceModel resolvedVoiceModel2 = resolvedVoiceModelBatchModel;
                str4 = str2;
                resolvedVoiceModel = resolvedVoiceModel2;
            }
            c15482.L$0 = str;
            c15482.L$1 = str2;
            c15482.L$2 = resolvedVoiceModelBatchModel;
            c15482.Z$0 = migrated;
            c15482.label = 2;
            audio = readAudio(str, c15482);
            if (audio == coroutine_suspended) {
                return coroutine_suspended;
            }
            str5 = str;
            z = migrated;
            objTranscribeLegacy = audio;
            ResolvedVoiceModel resolvedVoiceModel3 = resolvedVoiceModelBatchModel;
            str4 = str2;
            resolvedVoiceModel = resolvedVoiceModel3;
            bArr = (byte[]) objTranscribeLegacy;
            str6 = str4;
            if (z) {
                if (resolvedVoiceModel == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                c15482.L$0 = null;
                c15482.L$1 = null;
                c15482.L$2 = null;
                c15482.label = 3;
                objTranscribeLegacy = transcribeMigrated(resolvedVoiceModel, bArr, str5, str6, c15482);
                if (objTranscribeLegacy == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objTranscribeLegacy;
            }
            provider = this.choice;
            if (provider == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            c15482.L$0 = null;
            c15482.L$1 = null;
            c15482.L$2 = null;
            c15482.label = 4;
            objTranscribeLegacy = transcribeLegacy(provider, bArr, str5, str6, c15482);
            if (objTranscribeLegacy == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objTranscribeLegacy;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ResultKt.throwOnFailure(objTranscribeLegacy);
                    return objTranscribeLegacy;
                }
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objTranscribeLegacy);
                return objTranscribeLegacy;
            }
            z = c15482.Z$0;
            resolvedVoiceModel = (ResolvedVoiceModel) c15482.L$2;
            str4 = (String) c15482.L$1;
            str5 = (String) c15482.L$0;
            ResultKt.throwOnFailure(objTranscribeLegacy);
            bArr = (byte[]) objTranscribeLegacy;
            str6 = str4;
            if (z) {
                if (resolvedVoiceModel == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                c15482.L$0 = null;
                c15482.L$1 = null;
                c15482.L$2 = null;
                c15482.label = 3;
                objTranscribeLegacy = transcribeMigrated(resolvedVoiceModel, bArr, str5, str6, c15482);
                if (objTranscribeLegacy == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objTranscribeLegacy;
            }
            provider = this.choice;
            if (provider == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            c15482.L$0 = null;
            c15482.L$1 = null;
            c15482.L$2 = null;
            c15482.label = 4;
            objTranscribeLegacy = transcribeLegacy(provider, bArr, str5, str6, c15482);
            if (objTranscribeLegacy == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objTranscribeLegacy;
        }
        z = c15482.Z$0;
        resolvedVoiceModel = (ResolvedVoiceModel) c15482.L$2;
        str4 = (String) c15482.L$1;
        str3 = (String) c15482.L$0;
        ResultKt.throwOnFailure(objTranscribeLegacy);
        bArr = (byte[]) objTranscribeLegacy;
        if (bArr == null) {
            migrated = z;
            str = str3;
            String str7 = str4;
            resolvedVoiceModelBatchModel = resolvedVoiceModel;
            str2 = str7;
            c15482.L$0 = str;
            c15482.L$1 = str2;
            c15482.L$2 = resolvedVoiceModelBatchModel;
            c15482.Z$0 = migrated;
            c15482.label = 2;
            audio = readAudio(str, c15482);
            if (audio == coroutine_suspended) {
                return coroutine_suspended;
            }
            str5 = str;
            z = migrated;
            objTranscribeLegacy = audio;
            ResolvedVoiceModel resolvedVoiceModel4 = resolvedVoiceModelBatchModel;
            str4 = str2;
            resolvedVoiceModel = resolvedVoiceModel4;
            bArr = (byte[]) objTranscribeLegacy;
        } else {
            str5 = str3;
        }
        str6 = str4;
        if (z) {
            if (resolvedVoiceModel == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            c15482.L$0 = null;
            c15482.L$1 = null;
            c15482.L$2 = null;
            c15482.label = 3;
            objTranscribeLegacy = transcribeMigrated(resolvedVoiceModel, bArr, str5, str6, c15482);
            if (objTranscribeLegacy == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objTranscribeLegacy;
        }
        provider = this.choice;
        if (provider == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        c15482.L$0 = null;
        c15482.L$1 = null;
        c15482.L$2 = null;
        c15482.label = 4;
        objTranscribeLegacy = transcribeLegacy(provider, bArr, str5, str6, c15482);
        if (objTranscribeLegacy == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objTranscribeLegacy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object transcribeMigrated(ResolvedVoiceModel resolvedVoiceModel, byte[] bArr, String str, String str2, Continuation<? super Transcript> continuation) throws ModelError, TranscribeError.Unsupported {
        C15501 c15501;
        Map<String, String> mapM7734ofp1OjvMs;
        String str3;
        if (continuation instanceof C15501) {
            c15501 = (C15501) continuation;
            if ((c15501.label & Integer.MIN_VALUE) != 0) {
                c15501.label -= Integer.MIN_VALUE;
            } else {
                c15501 = new C15501(continuation);
            }
        } else {
            c15501 = new C15501(continuation);
        }
        C15501 c15502 = c15501;
        Object objTranscribe = c15502.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15502.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objTranscribe);
            SpeechEngineSpec speechEngineSpecSpec$app_release = this.stt.spec$app_release(resolvedVoiceModel);
            SpeechEngineSpec.Provider provider = speechEngineSpecSpec$app_release instanceof SpeechEngineSpec.Provider ? (SpeechEngineSpec.Provider) speechEngineSpecSpec$app_release : null;
            if (provider == null) {
                throw new TranscribeError.Unsupported("the selected STT model cannot transcribe files");
            }
            ResolvedAccount account = resolvedVoiceModel.getAccount();
            ResolvedAccount.ExistingProvider existingProvider = account instanceof ResolvedAccount.ExistingProvider ? (ResolvedAccount.ExistingProvider) account : null;
            if (existingProvider == null || (mapM7734ofp1OjvMs = existingProvider.getHeaders()) == null) {
                mapM7734ofp1OjvMs = ClientHeaders.INSTANCE.m7734ofp1OjvMs("Mika", provider.getProvider().getSessionHeader(), ModelSession.INSTANCE.m7756freshONFMWcQ());
            }
            Transcriber transcriber = new Transcriber(ProviderStore.INSTANCE.getModelHttp(), mapM7734ofp1OjvMs);
            Provider provider2 = provider.getProvider();
            String apiKey = resolvedVoiceModel.getAccount().getCredentials().getApiKey();
            if (StringsKt.isBlank(apiKey)) {
                apiKey = null;
            }
            String id = resolvedVoiceModel.getModel().getId();
            TranscribeMethod method = provider.getMethod();
            String strMimeOf = mimeOf(StringsKt.substringAfterLast(str, '.', ""));
            String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(str, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
            str3 = str2;
            c15502.L$0 = str3;
            c15502.label = 1;
            objTranscribe = transcriber.transcribe(provider2, apiKey, id, method, bArr, str2, strMimeOf, strSubstringAfterLast$default, c15502);
            if (objTranscribe == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c15502.L$0;
            ResultKt.throwOnFailure(objTranscribe);
        }
        return new Transcript((String) objTranscribe, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object transcribeLegacy(SpeechChoice.Provider provider, byte[] bArr, String str, String str2, Continuation<? super Transcript> continuation) throws ModelError, TranscribeError.Unsupported {
        C15491 c15491;
        String str3;
        if (continuation instanceof C15491) {
            c15491 = (C15491) continuation;
            if ((c15491.label & Integer.MIN_VALUE) != 0) {
                c15491.label -= Integer.MIN_VALUE;
            } else {
                c15491 = new C15491(continuation);
            }
        } else {
            c15491 = new C15491(continuation);
        }
        C15491 c15492 = c15491;
        Object objTranscribe = c15492.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15492.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objTranscribe);
            ProviderStore providerStore = ProviderStore.INSTANCE.get(this.context);
            Provider provider2 = providerStore.provider(provider.getProviderId());
            if (provider2 == null) {
                throw new TranscribeError.Unsupported("the configured speech provider was removed");
            }
            if (!Transcriber.INSTANCE.supports(provider2)) {
                throw new TranscribeError.Unsupported("this provider cannot transcribe files; choose a provider speech model in Settings › Speech to text");
            }
            Transcriber transcriber = new Transcriber(ProviderStore.INSTANCE.getModelHttp(), ClientHeaders.INSTANCE.m7734ofp1OjvMs("Mika", provider2.getSessionHeader(), ModelSession.INSTANCE.m7756freshONFMWcQ()));
            String strProviderKey = ProviderKeysKt.providerKey(providerStore, provider2.getId());
            String model = provider.getModel();
            TranscribeMethod method = provider.getMethod();
            String strMimeOf = mimeOf(StringsKt.substringAfterLast(str, '.', ""));
            String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(str, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
            str3 = str2;
            c15492.L$0 = str3;
            c15492.label = 1;
            objTranscribe = transcriber.transcribe(provider2, strProviderKey, model, method, bArr, str2, strMimeOf, strSubstringAfterLast$default, c15492);
            if (objTranscribe == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c15492.L$0;
            ResultKt.throwOnFailure(objTranscribe);
        }
        return new Transcript((String) objTranscribe, str3);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidTranscribePort$readAudio$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidTranscribePort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.media.AndroidTranscribePort$readAudio$2", f = "AndroidTranscribePort.kt", i = {}, l = {TarConstants.SPARSELEN_GNU}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        final /* synthetic */ String $rel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$rel = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AndroidTranscribePort.this.new AnonymousClass2(this.$rel, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super byte[]> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidTranscribePort$readAudio$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidTranscribePort.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.media.AndroidTranscribePort$readAudio$2$1", f = "AndroidTranscribePort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
            final /* synthetic */ String $rel;
            int label;
            final /* synthetic */ AndroidTranscribePort this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidTranscribePort androidTranscribePort, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidTranscribePort;
                this.$rel = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$rel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws IOException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(this.this$0.getDirs().getGate(), this.this$0.getWorkspace(), this.$rel, null, 4, null);
                    try {
                        GatedFile gatedFile = gatedFileOpenRead$default;
                        if (gatedFile.getSize() > AndroidTranscribePort.MAX_AUDIO_BYTES) {
                            throw new TranscribeError.TooLarge(gatedFile.getSize());
                        }
                        byte[] bArr = gatedFile.read(0L, (int) gatedFile.getSize());
                        CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                        return bArr;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(gatedFileOpenRead$default, th);
                            throw th2;
                        }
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
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(AndroidTranscribePort.this, this.$rel, null), this);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final Object readAudio(String str, Continuation<? super byte[]> continuation) throws TranscribeError.Unsupported {
        String strRelative = relative(str);
        if (strRelative == null) {
            throw new TranscribeError.Unsupported("the path must be under /workspace");
        }
        return getDirs().getTree().shared(new AnonymousClass2(strRelative, null), continuation);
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:45:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r4.equals("mp4") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
    
        if (r4.equals("m4a") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
    
        return "audio/mp4";
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String mimeOf(java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.media.AndroidTranscribePort.mimeOf(java.lang.String):java.lang.String");
    }

    /* JADX INFO: compiled from: AndroidTranscribePort.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/media/AndroidTranscribePort$Companion;", "", "<init>", "()V", "MAX_AUDIO_BYTES", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
