package com.wangzan101.mika.wechat;

import com.wangzan101.mika.core.cap.web.WebLimitsKt;
import com.wangzan101.mika.core.cap.wechat.WechatDownloadedImage;
import com.wangzan101.mika.core.cap.wechat.WechatImage;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.SandboxTree;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: WechatImageFiles.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00140\u000b\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000b¢\u0006\u0004\b\u0017\u0010\u0018J>\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0018\u0010 \u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u001e\u0012\u0004\u0012\u00020\u00140\u000bH\u0096@¢\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u00020$2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020!H\u0002J\u0016\u0010&\u001a\u00020'2\u0006\u0010%\u001a\u00020(H\u0096@¢\u0006\u0002\u0010)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00140\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/wechat/StoredWechatImages;", "Lcom/wangzan101/mika/wechat/WechatImageFiles;", "tempDir", "Ljava/io/File;", "download", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/cap/wechat/WechatImage;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/core/cap/wechat/WechatDownloadedImage;", "", "prepare", "Lkotlin/Function1;", "Lcom/wangzan101/mika/wechat/PreparedWechatImage;", VoiceVendors.F_WORKSPACE, "", "gate", "Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;", "tree", "Lcom/wangzan101/mika/core/workspace/SandboxTree;", "room", "", "openExport", "Ljava/io/InputStream;", "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;Lcom/wangzan101/mika/core/workspace/SandboxTree;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function2;", "receive", "peer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "images", "", "Lcom/wangzan101/mika/wechat/WechatImageSource;", "accept", "Lcom/wangzan101/mika/wechat/SavedWechatImage;", "(Lcom/wangzan101/mika/core/run/ChannelPeer;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verify", "", "image", "read", "", "Lcom/wangzan101/mika/core/run/Delivery$Image;", "(Lcom/wangzan101/mika/core/run/Delivery$Image;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StoredWechatImages implements WechatImageFiles {
    public static final int $stable = 8;
    private final Function2<WechatImage, Continuation<? super WechatDownloadedImage>, Object> download;
    private final WorkspaceFileGate gate;
    private final Function1<String, InputStream> openExport;
    private final Function1<WechatDownloadedImage, PreparedWechatImage> prepare;
    private final Function1<String, Boolean> room;
    private final File tempDir;
    private final SandboxTree tree;
    private final Function1<String, File> workspace;

    /* JADX WARN: Multi-variable type inference failed */
    public StoredWechatImages(File tempDir, Function2<? super WechatImage, ? super Continuation<? super WechatDownloadedImage>, ? extends Object> download, Function1<? super WechatDownloadedImage, PreparedWechatImage> prepare, Function1<? super String, ? extends File> workspace, WorkspaceFileGate gate, SandboxTree tree, Function1<? super String, Boolean> room, Function1<? super String, ? extends InputStream> openExport) {
        Intrinsics.checkNotNullParameter(tempDir, "tempDir");
        Intrinsics.checkNotNullParameter(download, "download");
        Intrinsics.checkNotNullParameter(prepare, "prepare");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(openExport, "openExport");
        this.tempDir = tempDir;
        this.download = download;
        this.prepare = prepare;
        this.workspace = workspace;
        this.gate = gate;
        this.tree = tree;
        this.room = room;
        this.openExport = openExport;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.StoredWechatImages$receive$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WechatImageFiles.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.wechat.StoredWechatImages$receive$2", f = "WechatImageFiles.kt", i = {1, 1, 1, 1, 1, 2}, l = {69, SkinSpec.DEFAULT_SCRIM, 89}, m = "invokeSuspend", n = {"batch", "hashes", "destination$iv$iv", "index$iv$iv", "index", "batch"}, s = {"L$0", "L$1", "L$4", "I$0", "I$1", "L$0"})
    static final class C18752 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Function1<List<SavedWechatImage>, Boolean> $accept;
        final /* synthetic */ List<WechatImageSource> $images;
        final /* synthetic */ ChannelPeer $peer;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        final /* synthetic */ StoredWechatImages this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C18752(List<? extends WechatImageSource> list, StoredWechatImages storedWechatImages, ChannelPeer channelPeer, Function1<? super List<SavedWechatImage>, Boolean> function1, Continuation<? super C18752> continuation) {
            super(2, continuation);
            this.$images = list;
            this.this$0 = storedWechatImages;
            this.$peer = channelPeer;
            this.$accept = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18752(this.$images, this.this$0, this.$peer, this.$accept, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C18752) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:44:0x012c A[Catch: all -> 0x0260, DiscardedImageBatch -> 0x0266, TryCatch #6 {DiscardedImageBatch -> 0x0266, all -> 0x0260, blocks: (B:42:0x0126, B:44:0x012c, B:46:0x0134, B:47:0x0137, B:49:0x0154, B:55:0x01df, B:56:0x01e4, B:57:0x01e5, B:41:0x0103), top: B:78:0x0103 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0134 A[Catch: all -> 0x0260, DiscardedImageBatch -> 0x0266, TryCatch #6 {DiscardedImageBatch -> 0x0266, all -> 0x0260, blocks: (B:42:0x0126, B:44:0x012c, B:46:0x0134, B:47:0x0137, B:49:0x0154, B:55:0x01df, B:56:0x01e4, B:57:0x01e5, B:41:0x0103), top: B:78:0x0103 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0154 A[Catch: all -> 0x0260, DiscardedImageBatch -> 0x0266, TRY_LEAVE, TryCatch #6 {DiscardedImageBatch -> 0x0266, all -> 0x0260, blocks: (B:42:0x0126, B:44:0x012c, B:46:0x0134, B:47:0x0137, B:49:0x0154, B:55:0x01df, B:56:0x01e4, B:57:0x01e5, B:41:0x0103), top: B:78:0x0103 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x017c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:52:0x017d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x017d -> B:53:0x0185). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instruction units count: 646
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.wechat.StoredWechatImages.C18752.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.wechat.StoredWechatImages$receive$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: WechatImageFiles.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.wechat.StoredWechatImages$receive$2$1", f = "WechatImageFiles.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ Function1<List<SavedWechatImage>, Boolean> $accept;
            final /* synthetic */ List<WechatImageSource> $images;
            final /* synthetic */ ChannelPeer $peer;
            int label;
            final /* synthetic */ StoredWechatImages this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(List<? extends WechatImageSource> list, Function1<? super List<SavedWechatImage>, Boolean> function1, StoredWechatImages storedWechatImages, ChannelPeer channelPeer, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.$images = list;
                this.$accept = function1;
                this.this$0 = storedWechatImages;
                this.$peer = channelPeer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.$images, this.$accept, this.this$0, this.$peer, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws IOException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                List<WechatImageSource> list = this.$images;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof SavedWechatImage) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = arrayList;
                StoredWechatImages storedWechatImages = this.this$0;
                ChannelPeer channelPeer = this.$peer;
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    storedWechatImages.verify(channelPeer, (SavedWechatImage) it.next());
                }
                return this.$accept.invoke(arrayList2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$2(StoredWechatImages storedWechatImages, ChannelPeer channelPeer) {
            return ((Boolean) storedWechatImages.room.invoke(channelPeer.getThreadId())).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$6(CoroutineContext coroutineContext, StoredWechatImages storedWechatImages, ChannelPeer channelPeer, List list, Function1 function1, List list2, List list3) throws IOException {
            SavedWechatImage savedWechatImage;
            JobKt.ensureActive(coroutineContext);
            if (!((Boolean) storedWechatImages.room.invoke(channelPeer.getThreadId())).booleanValue()) {
                throw new IOException("Not enough space for images");
            }
            List list4 = list3;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            int i = 0;
            for (Object obj : list4) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) obj;
                arrayList.add(new SavedWechatImage((String) pair.component1(), ((Number) pair.component2()).longValue(), (String) list2.get(i)));
                i = i2;
            }
            Iterator it = arrayList.iterator();
            List<WechatImageSource> list5 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            for (WechatImageSource wechatImageSource : list5) {
                if (wechatImageSource instanceof DownloadWechatImage) {
                    savedWechatImage = (SavedWechatImage) it.next();
                } else if (wechatImageSource instanceof SavedWechatImage) {
                    savedWechatImage = (SavedWechatImage) wechatImageSource;
                    storedWechatImages.verify(channelPeer, savedWechatImage);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                arrayList2.add(savedWechatImage);
            }
            if (((Boolean) function1.invoke(arrayList2)).booleanValue()) {
                return true;
            }
            throw new DiscardedImageBatch();
        }
    }

    @Override // com.wangzan101.mika.wechat.WechatImageFiles
    public Object receive(ChannelPeer channelPeer, List<? extends WechatImageSource> list, Function1<? super List<SavedWechatImage>, Boolean> function1, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C18752(list, this, channelPeer, function1, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void verify(ChannelPeer peer, SavedWechatImage image) throws IOException {
        long bytes = image.getBytes();
        if (1 > bytes || bytes >= 10485761) {
            throw new IOException("Invalid cached image size");
        }
        GatedFile gatedFileOpenRead = this.gate.openRead(this.workspace.invoke(peer.getThreadId()), StringsKt.removePrefix(image.getPath(), (CharSequence) WebLimitsKt.WORKSPACE_PREFIX), "inbox");
        try {
            GatedFile gatedFile = gatedFileOpenRead;
            if (gatedFile.getSize() != image.getBytes() || !Intrinsics.areEqual(WechatImageFilesKt.sha256(gatedFile.read(0L, (int) image.getBytes())), image.getSha256())) {
                throw new IOException("The quoted image has changed");
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(gatedFileOpenRead, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(gatedFileOpenRead, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.StoredWechatImages$read$2, reason: invalid class name */
    /* JADX INFO: compiled from: WechatImageFiles.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.wechat.StoredWechatImages$read$2", f = "WechatImageFiles.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ Delivery.Image $image;
        int label;
        final /* synthetic */ StoredWechatImages this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Delivery.Image image, StoredWechatImages storedWechatImages, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$image = image;
            this.this$0 = storedWechatImages;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$image, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = WechatImageFilesKt.readWechatExport(this.$image, this.this$0.openExport, this);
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

    @Override // com.wangzan101.mika.wechat.WechatImageFiles
    public Object read(Delivery.Image image, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(image, this, null), continuation);
    }
}
