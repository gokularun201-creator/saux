package com.wangzan101.mika.media;

import android.content.Context;
import android.graphics.BitmapFactory;
import com.wangzan101.mika.cap.image.ImageExporter;
import com.wangzan101.mika.cap.sandbox.Attachments;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.core.cap.image.ImagePort;
import com.wangzan101.mika.core.cap.image.SavedImage;
import com.wangzan101.mika.core.cap.image.StoredImage;
import com.wangzan101.mika.core.cap.web.WebLimitsKt;
import com.wangzan101.mika.core.chat.GeneratedPhoto;
import com.wangzan101.mika.core.model.GeneratedImage;
import com.wangzan101.mika.core.model.ImageCapabilities;
import com.wangzan101.mika.core.model.ImageError;
import com.wangzan101.mika.core.model.ImageModel;
import com.wangzan101.mika.core.model.ImageReference;
import com.wangzan101.mika.core.model.ImageRequest;
import com.wangzan101.mika.core.model.ImageResponse;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: AndroidImagePort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001=BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0096@¢\u0006\u0002\u0010&J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010*J(\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u00052\u0006\u00100\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u00101J \u00102\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u00052\b\u00103\u001a\u0004\u0018\u00010\u0005H\u0096@¢\u0006\u0002\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u00052\u0006\u0010)\u001a\u00020\u0005H\u0002J\"\u00106\u001a\u00020\u00052\b\u00107\u001a\u0004\u0018\u00010\u00052\u0006\u00100\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005H\u0002J\u0012\u00109\u001a\u0004\u0018\u00010\u00052\u0006\u0010:\u001a\u00020;H\u0002J\u0010\u0010<\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\u001f\u0010 ¨\u0006>"}, d2 = {"Lcom/wangzan101/mika/media/AndroidImagePort;", "Lcom/wangzan101/mika/core/cap/image/ImagePort;", "context", "Landroid/content/Context;", TerminalActivity.EXTRA_CONVERSATION, "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ImageModel;", "capabilities", "Lcom/wangzan101/mika/core/model/ImageCapabilities;", "onGenerated", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/chat/GeneratedPhoto;", "", "onSaved", "Lcom/wangzan101/mika/core/cap/image/SavedImage;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/wangzan101/mika/core/model/ImageModel;Lcom/wangzan101/mika/core/model/ImageCapabilities;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getCapabilities", "()Lcom/wangzan101/mika/core/model/ImageCapabilities;", "modelName", "getModelName", "()Ljava/lang/String;", "dirs", "Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "getDirs", "()Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "dirs$delegate", "Lkotlin/Lazy;", VoiceVendors.F_WORKSPACE, "Ljava/io/File;", "getWorkspace", "()Ljava/io/File;", "workspace$delegate", "generate", "Lcom/wangzan101/mika/core/model/ImageResponse;", "request", "Lcom/wangzan101/mika/core/model/ImageRequest;", "(Lcom/wangzan101/mika/core/model/ImageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readReference", "Lcom/wangzan101/mika/core/model/ImageReference;", "path", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "store", "Lcom/wangzan101/mika/core/cap/image/StoredImage;", "image", "Lcom/wangzan101/mika/core/model/GeneratedImage;", "nameHint", PageDialog.PROMPT, "(Lcom/wangzan101/mika/core/model/GeneratedImage;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveToGallery", "name", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "relative", "baseName", "hint", "mime", "imageMime", "bytes", "", "extensionOf", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidImagePort implements ImagePort {

    @Deprecated
    public static final String DIRECTORY = "out/images";

    @Deprecated
    public static final long MAX_GALLERY_BYTES = 20971520;

    @Deprecated
    public static final long MAX_REFERENCE_BYTES = 10485760;
    private final ImageCapabilities capabilities;
    private final Context context;
    private final String conversationId;

    /* JADX INFO: renamed from: dirs$delegate, reason: from kotlin metadata */
    private final Lazy dirs;
    private final ImageModel model;
    private final Function1<GeneratedPhoto, Unit> onGenerated;
    private final Function1<SavedImage, Unit> onSaved;

    /* JADX INFO: renamed from: workspace$delegate, reason: from kotlin metadata */
    private final Lazy workspace;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidImagePort(Context context, String conversationId, ImageModel model, ImageCapabilities capabilities, Function1<? super GeneratedPhoto, Unit> onGenerated, Function1<? super SavedImage, Unit> onSaved) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(onGenerated, "onGenerated");
        Intrinsics.checkNotNullParameter(onSaved, "onSaved");
        this.context = context;
        this.conversationId = conversationId;
        this.model = model;
        this.capabilities = capabilities;
        this.onGenerated = onGenerated;
        this.onSaved = onSaved;
        this.dirs = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.media.AndroidImagePort$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidImagePort.dirs_delegate$lambda$2(this.f$0);
            }
        });
        this.workspace = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.media.AndroidImagePort$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidImagePort.workspace_delegate$lambda$3(this.f$0);
            }
        });
    }

    @Override // com.wangzan101.mika.core.cap.image.ImagePort
    public ImageCapabilities getCapabilities() {
        return this.capabilities;
    }

    public /* synthetic */ AndroidImagePort(Context context, String str, ImageModel imageModel, ImageCapabilities imageCapabilities, Function1 function1, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, imageModel, imageCapabilities, (i & 16) != 0 ? new Function1() { // from class: com.wangzan101.mika.media.AndroidImagePort$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidImagePort._init_$lambda$0((GeneratedPhoto) obj);
            }
        } : function1, (i & 32) != 0 ? new Function1() { // from class: com.wangzan101.mika.media.AndroidImagePort$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidImagePort._init_$lambda$1((SavedImage) obj);
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(GeneratedPhoto it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(SavedImage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.cap.image.ImagePort
    public String getModelName() {
        return this.model.getModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SandboxDirs dirs_delegate$lambda$2(AndroidImagePort androidImagePort) {
        return new SandboxDirs(androidImagePort.context);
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
    public static final File workspace_delegate$lambda$3(AndroidImagePort androidImagePort) {
        return androidImagePort.getDirs().workspace(WorkspaceResolver.INSTANCE.resolveFor(androidImagePort.context, androidImagePort.conversationId));
    }

    @Override // com.wangzan101.mika.core.cap.image.ImagePort
    public Object generate(ImageRequest imageRequest, Continuation<? super ImageResponse> continuation) {
        return this.model.generate(imageRequest, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidImagePort$readReference$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidImagePort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/ImageReference;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.media.AndroidImagePort$readReference$2", f = "AndroidImagePort.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ImageReference>, Object> {
        final /* synthetic */ String $path;
        final /* synthetic */ String $rel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$rel = str;
            this.$path = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AndroidImagePort.this.new AnonymousClass2(this.$rel, this.$path, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ImageReference> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidImagePort$readReference$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidImagePort.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/ImageReference;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.media.AndroidImagePort$readReference$2$1", f = "AndroidImagePort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ImageReference>, Object> {
            final /* synthetic */ String $path;
            final /* synthetic */ String $rel;
            int label;
            final /* synthetic */ AndroidImagePort this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidImagePort androidImagePort, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidImagePort;
                this.$rel = str;
                this.$path = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$rel, this.$path, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ImageReference> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws IOException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(this.this$0.getDirs().getGate(), this.this$0.getWorkspace(), this.$rel, null, 4, null);
                    AndroidImagePort androidImagePort = this.this$0;
                    String str = this.$path;
                    try {
                        GatedFile gatedFile = gatedFileOpenRead$default;
                        if (gatedFile.getSize() > AndroidImagePort.MAX_REFERENCE_BYTES) {
                            throw new ImageError.TooLarge(gatedFile.getSize());
                        }
                        byte[] bArr = gatedFile.read(0L, (int) gatedFile.getSize());
                        String strImageMime = androidImagePort.imageMime(bArr);
                        if (strImageMime == null) {
                            throw new ImageError.BadImage(str + " is not a PNG, JPEG or WebP image");
                        }
                        ImageReference imageReference = new ImageReference(bArr, strImageMime);
                        CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                        return imageReference;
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
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(AndroidImagePort.this, this.$rel, this.$path, null), this);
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

    @Override // com.wangzan101.mika.core.cap.image.ImagePort
    public Object readReference(String str, Continuation<? super ImageReference> continuation) throws ImageError.Unsupported {
        String strRelative = relative(str);
        if (strRelative == null) {
            throw new ImageError.Unsupported("the path must be under /workspace");
        }
        return getDirs().getTree().shared(new AnonymousClass2(strRelative, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidImagePort$store$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidImagePort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/image/StoredImage;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.media.AndroidImagePort$store$2", f = "AndroidImagePort.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
    static final class C15472 extends SuspendLambda implements Function1<Continuation<? super StoredImage>, Object> {
        final /* synthetic */ GeneratedImage $image;
        final /* synthetic */ String $name;
        final /* synthetic */ String $prompt;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15472(String str, GeneratedImage generatedImage, String str2, Continuation<? super C15472> continuation) {
            super(1, continuation);
            this.$name = str;
            this.$image = generatedImage;
            this.$prompt = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AndroidImagePort.this.new C15472(this.$name, this.$image, this.$prompt, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super StoredImage> continuation) {
            return ((C15472) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidImagePort$store$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidImagePort.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/image/StoredImage;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.media.AndroidImagePort$store$2$1", f = "AndroidImagePort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super StoredImage>, Object> {
            final /* synthetic */ GeneratedImage $image;
            final /* synthetic */ String $name;
            final /* synthetic */ String $prompt;
            int label;
            final /* synthetic */ AndroidImagePort this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidImagePort androidImagePort, String str, GeneratedImage generatedImage, String str2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidImagePort;
                this.$name = str;
                this.$image = generatedImage;
                this.$prompt = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$name, this.$image, this.$prompt, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super StoredImage> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pairCreateNumbered$default = WorkspaceFileGate.createNumbered$default(this.this$0.getDirs().getGate(), this.this$0.getWorkspace(), AndroidImagePort.DIRECTORY, this.$name, 0, 8, null);
                    String str = (String) pairCreateNumbered$default.component1();
                    GatedFile gatedFile = (GatedFile) pairCreateNumbered$default.component2();
                    try {
                        gatedFile.write(this.$image.getBytes());
                        String str2 = "/workspace/out/images/" + str;
                        this.this$0.onGenerated.invoke(new GeneratedPhoto(str2, this.$image.getWidth(), this.$image.getHeight(), this.$prompt, Boxing.boxLong(System.currentTimeMillis())));
                        return new StoredImage(str2, this.$image.getBytes().length, this.$image.getWidth(), this.$image.getHeight());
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
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(AndroidImagePort.this, this.$name, this.$image, this.$prompt, null), this);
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

    @Override // com.wangzan101.mika.core.cap.image.ImagePort
    public Object store(GeneratedImage generatedImage, String str, String str2, Continuation<? super StoredImage> continuation) {
        return getDirs().getTree().shared(new C15472(baseName(str, str2, generatedImage.getMime()), generatedImage, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidImagePort$saveToGallery$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidImagePort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/image/SavedImage;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.media.AndroidImagePort$saveToGallery$2", f = "AndroidImagePort.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    static final class C15462 extends SuspendLambda implements Function1<Continuation<? super SavedImage>, Object> {
        final /* synthetic */ String $name;
        final /* synthetic */ String $path;
        final /* synthetic */ String $rel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15462(String str, String str2, String str3, Continuation<? super C15462> continuation) {
            super(1, continuation);
            this.$rel = str;
            this.$path = str2;
            this.$name = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AndroidImagePort.this.new C15462(this.$rel, this.$path, this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super SavedImage> continuation) {
            return ((C15462) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.media.AndroidImagePort$saveToGallery$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidImagePort.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/image/SavedImage;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.media.AndroidImagePort$saveToGallery$2$1", f = "AndroidImagePort.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SavedImage>, Object> {
            final /* synthetic */ String $name;
            final /* synthetic */ String $path;
            final /* synthetic */ String $rel;
            int label;
            final /* synthetic */ AndroidImagePort this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidImagePort androidImagePort, String str, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidImagePort;
                this.$rel = str;
                this.$path = str2;
                this.$name = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$rel, this.$path, this.$name, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SavedImage> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws ImageError.BadImage, IOException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(this.this$0.getDirs().getGate(), this.this$0.getWorkspace(), this.$rel, null, 4, null);
                    try {
                        GatedFile gatedFile = gatedFileOpenRead$default;
                        if (gatedFile.getSize() > 20971520) {
                            throw new ImageError.TooLarge(gatedFile.getSize());
                        }
                        byte[] bArr = gatedFile.read(0L, (int) gatedFile.getSize());
                        CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                        String strImageMime = this.this$0.imageMime(bArr);
                        if (strImageMime == null) {
                            throw new ImageError.BadImage(this.$path + " is not a PNG, JPEG or WebP image");
                        }
                        ImageExporter imageExporter = new ImageExporter(this.this$0.context);
                        String strSubstringAfterLast$default = this.$name;
                        if (strSubstringAfterLast$default == null) {
                            strSubstringAfterLast$default = StringsKt.substringAfterLast$default(this.$path, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
                        }
                        this.label = 1;
                        obj = imageExporter.save(bArr, strImageMime, strSubstringAfterLast$default, this);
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
                SavedImage savedImage = (SavedImage) obj;
                this.this$0.onSaved.invoke(savedImage);
                return savedImage;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(AndroidImagePort.this, this.$rel, this.$path, this.$name, null), this);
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

    @Override // com.wangzan101.mika.core.cap.image.ImagePort
    public Object saveToGallery(String str, String str2, Continuation<? super SavedImage> continuation) throws ImageError.Unsupported {
        String strRelative = relative(str);
        if (strRelative == null) {
            throw new ImageError.Unsupported("the path must be under /workspace");
        }
        return getDirs().getTree().shared(new C15462(strRelative, str, str2, null), continuation);
    }

    private final String relative(String path) {
        String string = StringsKt.trim((CharSequence) path).toString();
        if (!StringsKt.startsWith$default(string, WebLimitsKt.WORKSPACE_PREFIX, false, 2, (Object) null)) {
            return null;
        }
        String strRemovePrefix = StringsKt.removePrefix(string, (CharSequence) WebLimitsKt.WORKSPACE_PREFIX);
        String str = strRemovePrefix;
        if (str.length() == 0) {
            return null;
        }
        List<String> listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
        if (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty()) {
            for (String str2 : listSplit$default) {
                if (str2.length() == 0 || Intrinsics.areEqual(str2, ".") || Intrinsics.areEqual(str2, "..")) {
                    return null;
                }
            }
        }
        return strRemovePrefix;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    private final String baseName(String hint, String prompt, String mime) {
        String str;
        if (hint == null) {
            str = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(prompt));
            if (str == null) {
                str = "";
            }
            hint = StringsKt.take(str, 24);
        } else {
            if (StringsKt.isBlank(hint)) {
                hint = null;
            }
            if (hint == null) {
                str = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(prompt));
                if (str == null) {
                    str = "";
                }
                hint = StringsKt.take(str, 24);
            }
        }
        String strSafeName = Attachments.INSTANCE.safeName(hint);
        if (StringsKt.isBlank(strSafeName)) {
            strSafeName = "image";
        }
        String str2 = strSafeName;
        if (StringsKt.substringAfterLast(str2, '.', "").length() != 0) {
            return str2;
        }
        return str2 + "." + extensionOf(mime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String imageMime(byte[] bytes) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
        String str = options.outMimeType;
        if (str == null || !StringsKt.startsWith$default(str, "image/", false, 2, (Object) null) || (options.outWidth <= 0 && options.outHeight <= 0)) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x003e A[ORIG_RETURN, RETURN] */
    private final String extensionOf(String mime) {
        String lowerCase = StringsKt.substringAfter(mime, IOUtils.DIR_SEPARATOR_UNIX, "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "gif":
                return "gif";
            case "jpg":
                return "jpg";
            case "jpeg":
                return "jpg";
            case "webp":
                return "webp";
            default:
                return "png";
        }
    }

    /* JADX INFO: compiled from: AndroidImagePort.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/media/AndroidImagePort$Companion;", "", "<init>", "()V", "DIRECTORY", "", "MAX_REFERENCE_BYTES", "", "MAX_GALLERY_BYTES", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
