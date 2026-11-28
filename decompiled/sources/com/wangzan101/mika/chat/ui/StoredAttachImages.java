package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.LruCache;
import android.util.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.proactive.LearnRunner;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AttachSources.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\b\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/chat/ui/StoredAttachImages;", "Lcom/wangzan101/mika/chat/ui/AttachImages;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "cached", "Landroidx/compose/ui/graphics/ImageBitmap;", "image", "Lcom/wangzan101/mika/chat/ui/AttachImage;", "px", "", "load", "(Lcom/wangzan101/mika/chat/ui/AttachImage;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sentBytes", "", "Lcom/wangzan101/mika/chat/ui/AttachImage$Sent;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class StoredAttachImages implements AttachImages {
    public static final long MAX_BYTES = 41943040;
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final LruCache<String, ImageBitmap> cache = new LruCache<String, ImageBitmap>() { // from class: com.wangzan101.mika.chat.ui.StoredAttachImages$Companion$cache$1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        public int sizeOf(String key, ImageBitmap value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return value.getWidth() * value.getHeight() * 4;
        }
    };

    public StoredAttachImages(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.wangzan101.mika.chat.ui.AttachImages
    public ImageBitmap cached(AttachImage image, int px) {
        Intrinsics.checkNotNullParameter(image, "image");
        return cache.get(image + LearnRunner.KEY_SINCE + px);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.StoredAttachImages$load$2, reason: invalid class name */
    /* JADX INFO: compiled from: AttachSources.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroidx/compose/ui/graphics/ImageBitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.StoredAttachImages$load$2", f = "AttachSources.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ImageBitmap>, Object> {
        final /* synthetic */ AttachImage $image;
        final /* synthetic */ int $px;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StoredAttachImages this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(AttachImage attachImage, int i, StoredAttachImages storedAttachImages, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$image = attachImage;
            this.$px = i;
            this.this$0 = storedAttachImages;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$image, this.$px, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ImageBitmap> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            ImageBitmap imageBitmapDecodeSmall;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$image + LearnRunner.KEY_SINCE + this.$px;
            ImageBitmap imageBitmap = StoredAttachImages.INSTANCE.getCache().get(str);
            if (imageBitmap != null) {
                return imageBitmap;
            }
            AttachImage attachImage = this.$image;
            StoredAttachImages storedAttachImages = this.this$0;
            int i = this.$px;
            try {
                Result.Companion companion = Result.INSTANCE;
                if (attachImage instanceof AttachImage.Picked) {
                    Bitmap bitmapLoadThumbnail = storedAttachImages.context.getContentResolver().loadThumbnail(Uri.parse(((AttachImage.Picked) attachImage).getUri()), new Size(i, i), null);
                    Intrinsics.checkNotNullExpressionValue(bitmapLoadThumbnail, "loadThumbnail(...)");
                    imageBitmapDecodeSmall = AndroidImageBitmap_androidKt.asImageBitmap(bitmapLoadThumbnail);
                } else if (attachImage instanceof AttachImage.Sent) {
                    byte[] bArrSentBytes = storedAttachImages.sentBytes((AttachImage.Sent) attachImage);
                    imageBitmapDecodeSmall = bArrSentBytes != null ? AttachSourcesKt.decodeSmall(bArrSentBytes, i) : null;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                objM9749constructorimpl = Result.m9749constructorimpl(imageBitmapDecodeSmall);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            ImageBitmap imageBitmap2 = (ImageBitmap) objM9749constructorimpl;
            if (imageBitmap2 == null) {
                return null;
            }
            StoredAttachImages.INSTANCE.getCache().put(str, imageBitmap2);
            return imageBitmap2;
        }
    }

    @Override // com.wangzan101.mika.chat.ui.AttachImages
    public Object load(AttachImage attachImage, int i, Continuation<? super ImageBitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(attachImage, i, this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] sentBytes(AttachImage.Sent image) throws IOException {
        String strRelative = AttachFiles.INSTANCE.relative(image.getPath());
        if (strRelative == null) {
            return null;
        }
        SandboxDirs sandboxDirs = new SandboxDirs(this.context);
        GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(sandboxDirs.getGate(), sandboxDirs.workspace(WorkspaceResolver.INSTANCE.resolveFor(this.context, image.getConversationId())), strRelative, null, 4, null);
        try {
            GatedFile gatedFile = gatedFileOpenRead$default;
            byte[] bArr = gatedFile.getSize() > MAX_BYTES ? null : gatedFile.read(0L, (int) gatedFile.getSize());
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

    /* JADX INFO: compiled from: AttachSources.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/chat/ui/StoredAttachImages$Companion;", "", "<init>", "()V", "MAX_BYTES", "", "cache", "Landroid/util/LruCache;", "", "Landroidx/compose/ui/graphics/ImageBitmap;", "getCache", "()Landroid/util/LruCache;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LruCache<String, ImageBitmap> getCache() {
            return StoredAttachImages.cache;
        }
    }
}
