package com.wangzan101.mika.chat;

import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.cap.sandbox.AttachmentFailure;
import com.wangzan101.mika.cap.sandbox.AttachmentFailureReason;
import com.wangzan101.mika.cap.sandbox.Attachments;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: SharedDraftImporter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0002\u0010\u000fJ0\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0002\u0010\u0014J.\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0082@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/chat/SharedDraftImporter;", "", "context", "Landroid/content/Context;", "store", "Lcom/wangzan101/mika/chat/SharedDraftStore;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/chat/SharedDraftStore;)V", "attachment", "Lcom/wangzan101/mika/chat/SharedDraft;", "text", "", "uri", "Landroid/net/Uri;", "declaredType", "(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attachments", "Lcom/wangzan101/mika/chat/SharedDraftImportResult;", "uris", "", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyOne", "Lcom/wangzan101/mika/chat/SharedDraftImporter$SingleOutcome;", "copiedFiles", "", "Ljava/io/File;", "(Landroid/net/Uri;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SingleOutcome", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharedDraftImporter {
    private final Context context;
    private final SharedDraftStore store;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Regex EXTENSION = new Regex("[a-z0-9]{1,16}");

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.SharedDraftImporter$attachment$1, reason: invalid class name */
    /* JADX INFO: compiled from: SharedDraftImporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.SharedDraftImporter", f = "SharedDraftImporter.kt", i = {}, l = {30}, m = "attachment", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedDraftImporter.this.attachment(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.SharedDraftImporter$attachments$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedDraftImporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.SharedDraftImporter", f = "SharedDraftImporter.kt", i = {0}, l = {41}, m = "attachments", n = {"copiedFiles"}, s = {"L$0"})
    static final class C11861 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11861(Continuation<? super C11861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedDraftImporter.this.attachments(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.SharedDraftImporter$copyOne$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SharedDraftImporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.SharedDraftImporter", f = "SharedDraftImporter.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {132}, m = "copyOne", n = {"copiedFiles", "finalFile", "fallbackLabel", "name", "fileName", "final", "photo"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"})
    static final class C11871 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C11871(Continuation<? super C11871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedDraftImporter.this.copyOne(null, null, null, this);
        }
    }

    public SharedDraftImporter(Context context, SharedDraftStore store) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(store, "store");
        this.context = context;
        this.store = store;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object attachment(String str, Uri uri, String str2, Continuation<? super SharedDraft> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objAttachments = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAttachments);
            List<? extends Uri> listListOf = CollectionsKt.listOf(uri);
            anonymousClass1.label = 1;
            objAttachments = attachments(str, listListOf, str2, anonymousClass1);
            if (objAttachments == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAttachments);
        }
        SharedDraftImportResult sharedDraftImportResult = (SharedDraftImportResult) objAttachments;
        if (sharedDraftImportResult != null) {
            return sharedDraftImportResult.getDraft();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008c A[LOOP:1: B:32:0x0086->B:34:0x008c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5 A[LOOP:0: B:39:0x009f->B:41:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object attachments(String str, List<? extends Uri> list, String str2, Continuation<? super SharedDraftImportResult> continuation) {
        C11861 c11861;
        List list2;
        Iterator it;
        Iterator it2;
        if (continuation instanceof C11861) {
            c11861 = (C11861) continuation;
            if ((c11861.label & Integer.MIN_VALUE) != 0) {
                c11861.label -= Integer.MIN_VALUE;
            } else {
                c11861 = new C11861(continuation);
            }
        } else {
            c11861 = new C11861(continuation);
        }
        Object objWithContext = c11861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11861.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (str.length() > 100000 || list.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            try {
                CoroutineDispatcher io2 = Dispatchers.getIO();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(list, this, str2, arrayList, str, null);
                c11861.L$0 = arrayList;
                c11861.label = 1;
                objWithContext = BuildersKt.withContext(io2, anonymousClass2, c11861);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list2 = arrayList;
            } catch (CancellationException e) {
                e = e;
                list2 = arrayList;
                it2 = list2.iterator();
                while (it2.hasNext()) {
                    ((File) it2.next()).delete();
                }
                throw e;
            } catch (Exception unused) {
                list2 = arrayList;
                it = list2.iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
                return null;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) c11861.L$0;
            try {
                ResultKt.throwOnFailure(objWithContext);
            } catch (CancellationException e2) {
                e = e2;
                it2 = list2.iterator();
                while (it2.hasNext()) {
                    ((File) it2.next()).delete();
                }
                throw e;
            } catch (Exception unused2) {
                it = list2.iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
                return null;
            }
        }
        return (SharedDraftImportResult) objWithContext;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.SharedDraftImporter$attachments$2, reason: invalid class name */
    /* JADX INFO: compiled from: SharedDraftImporter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/chat/SharedDraftImportResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.SharedDraftImporter$attachments$2", f = "SharedDraftImporter.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {"succeeded", "failures"}, s = {"L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SharedDraftImportResult>, Object> {
        final /* synthetic */ List<File> $copiedFiles;
        final /* synthetic */ String $declaredType;
        final /* synthetic */ String $text;
        final /* synthetic */ List<Uri> $uris;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ SharedDraftImporter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<? extends Uri> list, SharedDraftImporter sharedDraftImporter, String str, List<File> list2, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$uris = list;
            this.this$0 = sharedDraftImporter;
            this.$declaredType = str;
            this.$copiedFiles = list2;
            this.$text = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$uris, this.this$0, this.$declaredType, this.$copiedFiles, this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SharedDraftImportResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x004c  */
        /* JADX WARN: Code duplicated, block: B:13:0x0070 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x0077  */
        /* JADX WARN: Code duplicated, block: B:17:0x0084  */
        /* JADX WARN: Code duplicated, block: B:19:0x0088  */
        /* JADX WARN: Code duplicated, block: B:20:0x0095  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x006e -> B:14:0x0071). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x0084
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 202
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.chat.SharedDraftImporter.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: SharedDraftImporter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/chat/SharedDraftImporter$SingleOutcome;", "", "Copied", "Failed", "Lcom/wangzan101/mika/chat/SharedDraftImporter$SingleOutcome$Copied;", "Lcom/wangzan101/mika/chat/SharedDraftImporter$SingleOutcome$Failed;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private interface SingleOutcome {

        /* JADX INFO: compiled from: SharedDraftImporter.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/chat/SharedDraftImporter$SingleOutcome$Copied;", "Lcom/wangzan101/mika/chat/SharedDraftImporter$SingleOutcome;", "attachment", "Lcom/wangzan101/mika/chat/SharedDraftAttachment;", "<init>", "(Lcom/wangzan101/mika/chat/SharedDraftAttachment;)V", "getAttachment", "()Lcom/wangzan101/mika/chat/SharedDraftAttachment;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Copied implements SingleOutcome {
            public static final int $stable = 0;
            private final SharedDraftAttachment attachment;

            public static /* synthetic */ Copied copy$default(Copied copied, SharedDraftAttachment sharedDraftAttachment, int i, Object obj) {
                if ((i & 1) != 0) {
                    sharedDraftAttachment = copied.attachment;
                }
                return copied.copy(sharedDraftAttachment);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final SharedDraftAttachment getAttachment() {
                return this.attachment;
            }

            public final Copied copy(SharedDraftAttachment attachment) {
                Intrinsics.checkNotNullParameter(attachment, "attachment");
                return new Copied(attachment);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Copied) && Intrinsics.areEqual(this.attachment, ((Copied) other).attachment);
            }

            public int hashCode() {
                return this.attachment.hashCode();
            }

            public String toString() {
                return "Copied(attachment=" + this.attachment + ")";
            }

            public Copied(SharedDraftAttachment attachment) {
                Intrinsics.checkNotNullParameter(attachment, "attachment");
                this.attachment = attachment;
            }

            public final SharedDraftAttachment getAttachment() {
                return this.attachment;
            }
        }

        /* JADX INFO: compiled from: SharedDraftImporter.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/chat/SharedDraftImporter$SingleOutcome$Failed;", "Lcom/wangzan101/mika/chat/SharedDraftImporter$SingleOutcome;", "failure", "Lcom/wangzan101/mika/cap/sandbox/AttachmentFailure;", "<init>", "(Lcom/wangzan101/mika/cap/sandbox/AttachmentFailure;)V", "getFailure", "()Lcom/wangzan101/mika/cap/sandbox/AttachmentFailure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements SingleOutcome {
            public static final int $stable = 0;
            private final AttachmentFailure failure;

            public static /* synthetic */ Failed copy$default(Failed failed, AttachmentFailure attachmentFailure, int i, Object obj) {
                if ((i & 1) != 0) {
                    attachmentFailure = failed.failure;
                }
                return failed.copy(attachmentFailure);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final AttachmentFailure getFailure() {
                return this.failure;
            }

            public final Failed copy(AttachmentFailure failure) {
                Intrinsics.checkNotNullParameter(failure, "failure");
                return new Failed(failure);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && Intrinsics.areEqual(this.failure, ((Failed) other).failure);
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            public String toString() {
                return "Failed(failure=" + this.failure + ")";
            }

            public Failed(AttachmentFailure failure) {
                Intrinsics.checkNotNullParameter(failure, "failure");
                this.failure = failure;
            }

            public final AttachmentFailure getFailure() {
                return this.failure;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:108:0x0226  */
    /* JADX WARN: Code duplicated, block: B:112:0x0230 A[Catch: all -> 0x023b, TRY_LEAVE, TryCatch #7 {all -> 0x023b, blocks: (B:110:0x022a, B:112:0x0230), top: B:374:0x022a }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0245  */
    /* JADX WARN: Code duplicated, block: B:141:0x0262  */
    /* JADX WARN: Code duplicated, block: B:158:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:159:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:162:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:168:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:171:0x02d5 A[Catch: Exception -> 0x02bf, SharedDraftCopyException -> 0x02c2, CancellationException -> 0x060a, TRY_LEAVE, TryCatch #46 {CancellationException -> 0x060a, blocks: (B:282:0x04e2, B:284:0x04e7, B:286:0x04fe, B:288:0x0505, B:290:0x0509, B:297:0x0521, B:298:0x0524, B:299:0x0525, B:303:0x0530, B:315:0x054c, B:316:0x054f, B:29:0x0093, B:31:0x009f, B:35:0x00b5, B:40:0x00c0, B:42:0x00cd, B:44:0x00d9, B:47:0x00f9, B:49:0x00ff, B:51:0x011a, B:53:0x0120, B:56:0x012a, B:57:0x012e, B:59:0x0134, B:61:0x0142, B:64:0x0158, B:69:0x0177, B:72:0x017e, B:76:0x0189, B:78:0x018f, B:80:0x019b, B:87:0x01b2, B:153:0x02a2, B:156:0x02aa, B:180:0x02eb, B:183:0x02f4, B:190:0x0310, B:193:0x0318, B:195:0x031e, B:197:0x032b, B:201:0x0338, B:202:0x034a, B:204:0x0350, B:206:0x0369, B:208:0x0374, B:213:0x0387, B:216:0x038f, B:222:0x039a, B:236:0x03be, B:238:0x03c5, B:241:0x03da, B:243:0x03e0, B:255:0x03fd, B:258:0x0424, B:261:0x0429, B:262:0x042d, B:264:0x044e, B:269:0x0462, B:271:0x0483, B:273:0x0493, B:275:0x049b, B:320:0x0557, B:257:0x0411, B:226:0x03a4, B:230:0x03af, B:166:0x02c6, B:169:0x02cf, B:171:0x02d5, B:152:0x0299, B:68:0x016d, B:343:0x059e, B:345:0x05a6), top: B:401:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:178:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:179:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:183:0x02f4 A[Catch: Exception -> 0x0307, SharedDraftCopyException -> 0x030b, CancellationException -> 0x060a, TRY_ENTER, TRY_LEAVE, TryCatch #46 {CancellationException -> 0x060a, blocks: (B:282:0x04e2, B:284:0x04e7, B:286:0x04fe, B:288:0x0505, B:290:0x0509, B:297:0x0521, B:298:0x0524, B:299:0x0525, B:303:0x0530, B:315:0x054c, B:316:0x054f, B:29:0x0093, B:31:0x009f, B:35:0x00b5, B:40:0x00c0, B:42:0x00cd, B:44:0x00d9, B:47:0x00f9, B:49:0x00ff, B:51:0x011a, B:53:0x0120, B:56:0x012a, B:57:0x012e, B:59:0x0134, B:61:0x0142, B:64:0x0158, B:69:0x0177, B:72:0x017e, B:76:0x0189, B:78:0x018f, B:80:0x019b, B:87:0x01b2, B:153:0x02a2, B:156:0x02aa, B:180:0x02eb, B:183:0x02f4, B:190:0x0310, B:193:0x0318, B:195:0x031e, B:197:0x032b, B:201:0x0338, B:202:0x034a, B:204:0x0350, B:206:0x0369, B:208:0x0374, B:213:0x0387, B:216:0x038f, B:222:0x039a, B:236:0x03be, B:238:0x03c5, B:241:0x03da, B:243:0x03e0, B:255:0x03fd, B:258:0x0424, B:261:0x0429, B:262:0x042d, B:264:0x044e, B:269:0x0462, B:271:0x0483, B:273:0x0493, B:275:0x049b, B:320:0x0557, B:257:0x0411, B:226:0x03a4, B:230:0x03af, B:166:0x02c6, B:169:0x02cf, B:171:0x02d5, B:152:0x0299, B:68:0x016d, B:343:0x059e, B:345:0x05a6), top: B:401:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x0310 A[Catch: Exception -> 0x0579, SharedDraftCopyException -> 0x057c, CancellationException -> 0x060a, TRY_ENTER, TRY_LEAVE, TryCatch #46 {CancellationException -> 0x060a, blocks: (B:282:0x04e2, B:284:0x04e7, B:286:0x04fe, B:288:0x0505, B:290:0x0509, B:297:0x0521, B:298:0x0524, B:299:0x0525, B:303:0x0530, B:315:0x054c, B:316:0x054f, B:29:0x0093, B:31:0x009f, B:35:0x00b5, B:40:0x00c0, B:42:0x00cd, B:44:0x00d9, B:47:0x00f9, B:49:0x00ff, B:51:0x011a, B:53:0x0120, B:56:0x012a, B:57:0x012e, B:59:0x0134, B:61:0x0142, B:64:0x0158, B:69:0x0177, B:72:0x017e, B:76:0x0189, B:78:0x018f, B:80:0x019b, B:87:0x01b2, B:153:0x02a2, B:156:0x02aa, B:180:0x02eb, B:183:0x02f4, B:190:0x0310, B:193:0x0318, B:195:0x031e, B:197:0x032b, B:201:0x0338, B:202:0x034a, B:204:0x0350, B:206:0x0369, B:208:0x0374, B:213:0x0387, B:216:0x038f, B:222:0x039a, B:236:0x03be, B:238:0x03c5, B:241:0x03da, B:243:0x03e0, B:255:0x03fd, B:258:0x0424, B:261:0x0429, B:262:0x042d, B:264:0x044e, B:269:0x0462, B:271:0x0483, B:273:0x0493, B:275:0x049b, B:320:0x0557, B:257:0x0411, B:226:0x03a4, B:230:0x03af, B:166:0x02c6, B:169:0x02cf, B:171:0x02d5, B:152:0x0299, B:68:0x016d, B:343:0x059e, B:345:0x05a6), top: B:401:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0316  */
    /* JADX WARN: Code duplicated, block: B:200:0x0337  */
    /* JADX WARN: Code duplicated, block: B:204:0x0350 A[Catch: Exception -> 0x0307, SharedDraftCopyException -> 0x030b, CancellationException -> 0x060a, TRY_ENTER, TryCatch #46 {CancellationException -> 0x060a, blocks: (B:282:0x04e2, B:284:0x04e7, B:286:0x04fe, B:288:0x0505, B:290:0x0509, B:297:0x0521, B:298:0x0524, B:299:0x0525, B:303:0x0530, B:315:0x054c, B:316:0x054f, B:29:0x0093, B:31:0x009f, B:35:0x00b5, B:40:0x00c0, B:42:0x00cd, B:44:0x00d9, B:47:0x00f9, B:49:0x00ff, B:51:0x011a, B:53:0x0120, B:56:0x012a, B:57:0x012e, B:59:0x0134, B:61:0x0142, B:64:0x0158, B:69:0x0177, B:72:0x017e, B:76:0x0189, B:78:0x018f, B:80:0x019b, B:87:0x01b2, B:153:0x02a2, B:156:0x02aa, B:180:0x02eb, B:183:0x02f4, B:190:0x0310, B:193:0x0318, B:195:0x031e, B:197:0x032b, B:201:0x0338, B:202:0x034a, B:204:0x0350, B:206:0x0369, B:208:0x0374, B:213:0x0387, B:216:0x038f, B:222:0x039a, B:236:0x03be, B:238:0x03c5, B:241:0x03da, B:243:0x03e0, B:255:0x03fd, B:258:0x0424, B:261:0x0429, B:262:0x042d, B:264:0x044e, B:269:0x0462, B:271:0x0483, B:273:0x0493, B:275:0x049b, B:320:0x0557, B:257:0x0411, B:226:0x03a4, B:230:0x03af, B:166:0x02c6, B:169:0x02cf, B:171:0x02d5, B:152:0x0299, B:68:0x016d, B:343:0x059e, B:345:0x05a6), top: B:401:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x0369 A[Catch: Exception -> 0x0307, SharedDraftCopyException -> 0x030b, CancellationException -> 0x060a, TryCatch #46 {CancellationException -> 0x060a, blocks: (B:282:0x04e2, B:284:0x04e7, B:286:0x04fe, B:288:0x0505, B:290:0x0509, B:297:0x0521, B:298:0x0524, B:299:0x0525, B:303:0x0530, B:315:0x054c, B:316:0x054f, B:29:0x0093, B:31:0x009f, B:35:0x00b5, B:40:0x00c0, B:42:0x00cd, B:44:0x00d9, B:47:0x00f9, B:49:0x00ff, B:51:0x011a, B:53:0x0120, B:56:0x012a, B:57:0x012e, B:59:0x0134, B:61:0x0142, B:64:0x0158, B:69:0x0177, B:72:0x017e, B:76:0x0189, B:78:0x018f, B:80:0x019b, B:87:0x01b2, B:153:0x02a2, B:156:0x02aa, B:180:0x02eb, B:183:0x02f4, B:190:0x0310, B:193:0x0318, B:195:0x031e, B:197:0x032b, B:201:0x0338, B:202:0x034a, B:204:0x0350, B:206:0x0369, B:208:0x0374, B:213:0x0387, B:216:0x038f, B:222:0x039a, B:236:0x03be, B:238:0x03c5, B:241:0x03da, B:243:0x03e0, B:255:0x03fd, B:258:0x0424, B:261:0x0429, B:262:0x042d, B:264:0x044e, B:269:0x0462, B:271:0x0483, B:273:0x0493, B:275:0x049b, B:320:0x0557, B:257:0x0411, B:226:0x03a4, B:230:0x03af, B:166:0x02c6, B:169:0x02cf, B:171:0x02d5, B:152:0x0299, B:68:0x016d, B:343:0x059e, B:345:0x05a6), top: B:401:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x038d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x038f A[Catch: Exception -> 0x0307, SharedDraftCopyException -> 0x030b, CancellationException -> 0x060a, TRY_ENTER, TRY_LEAVE, TryCatch #46 {CancellationException -> 0x060a, blocks: (B:282:0x04e2, B:284:0x04e7, B:286:0x04fe, B:288:0x0505, B:290:0x0509, B:297:0x0521, B:298:0x0524, B:299:0x0525, B:303:0x0530, B:315:0x054c, B:316:0x054f, B:29:0x0093, B:31:0x009f, B:35:0x00b5, B:40:0x00c0, B:42:0x00cd, B:44:0x00d9, B:47:0x00f9, B:49:0x00ff, B:51:0x011a, B:53:0x0120, B:56:0x012a, B:57:0x012e, B:59:0x0134, B:61:0x0142, B:64:0x0158, B:69:0x0177, B:72:0x017e, B:76:0x0189, B:78:0x018f, B:80:0x019b, B:87:0x01b2, B:153:0x02a2, B:156:0x02aa, B:180:0x02eb, B:183:0x02f4, B:190:0x0310, B:193:0x0318, B:195:0x031e, B:197:0x032b, B:201:0x0338, B:202:0x034a, B:204:0x0350, B:206:0x0369, B:208:0x0374, B:213:0x0387, B:216:0x038f, B:222:0x039a, B:236:0x03be, B:238:0x03c5, B:241:0x03da, B:243:0x03e0, B:255:0x03fd, B:258:0x0424, B:261:0x0429, B:262:0x042d, B:264:0x044e, B:269:0x0462, B:271:0x0483, B:273:0x0493, B:275:0x049b, B:320:0x0557, B:257:0x0411, B:226:0x03a4, B:230:0x03af, B:166:0x02c6, B:169:0x02cf, B:171:0x02d5, B:152:0x0299, B:68:0x016d, B:343:0x059e, B:345:0x05a6), top: B:401:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x0394  */
    /* JADX WARN: Code duplicated, block: B:221:0x0399  */
    /* JADX WARN: Code duplicated, block: B:225:0x03a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:235:0x03bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:241:0x03da A[Catch: Exception -> 0x0307, SharedDraftCopyException -> 0x030b, CancellationException -> 0x060a, TryCatch #46 {CancellationException -> 0x060a, blocks: (B:282:0x04e2, B:284:0x04e7, B:286:0x04fe, B:288:0x0505, B:290:0x0509, B:297:0x0521, B:298:0x0524, B:299:0x0525, B:303:0x0530, B:315:0x054c, B:316:0x054f, B:29:0x0093, B:31:0x009f, B:35:0x00b5, B:40:0x00c0, B:42:0x00cd, B:44:0x00d9, B:47:0x00f9, B:49:0x00ff, B:51:0x011a, B:53:0x0120, B:56:0x012a, B:57:0x012e, B:59:0x0134, B:61:0x0142, B:64:0x0158, B:69:0x0177, B:72:0x017e, B:76:0x0189, B:78:0x018f, B:80:0x019b, B:87:0x01b2, B:153:0x02a2, B:156:0x02aa, B:180:0x02eb, B:183:0x02f4, B:190:0x0310, B:193:0x0318, B:195:0x031e, B:197:0x032b, B:201:0x0338, B:202:0x034a, B:204:0x0350, B:206:0x0369, B:208:0x0374, B:213:0x0387, B:216:0x038f, B:222:0x039a, B:236:0x03be, B:238:0x03c5, B:241:0x03da, B:243:0x03e0, B:255:0x03fd, B:258:0x0424, B:261:0x0429, B:262:0x042d, B:264:0x044e, B:269:0x0462, B:271:0x0483, B:273:0x0493, B:275:0x049b, B:320:0x0557, B:257:0x0411, B:226:0x03a4, B:230:0x03af, B:166:0x02c6, B:169:0x02cf, B:171:0x02d5, B:152:0x0299, B:68:0x016d, B:343:0x059e, B:345:0x05a6), top: B:401:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:251:0x03f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:253:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:255:0x03fd A[Catch: Exception -> 0x0307, SharedDraftCopyException -> 0x030b, CancellationException -> 0x060a, TRY_LEAVE, TryCatch #46 {CancellationException -> 0x060a, blocks: (B:282:0x04e2, B:284:0x04e7, B:286:0x04fe, B:288:0x0505, B:290:0x0509, B:297:0x0521, B:298:0x0524, B:299:0x0525, B:303:0x0530, B:315:0x054c, B:316:0x054f, B:29:0x0093, B:31:0x009f, B:35:0x00b5, B:40:0x00c0, B:42:0x00cd, B:44:0x00d9, B:47:0x00f9, B:49:0x00ff, B:51:0x011a, B:53:0x0120, B:56:0x012a, B:57:0x012e, B:59:0x0134, B:61:0x0142, B:64:0x0158, B:69:0x0177, B:72:0x017e, B:76:0x0189, B:78:0x018f, B:80:0x019b, B:87:0x01b2, B:153:0x02a2, B:156:0x02aa, B:180:0x02eb, B:183:0x02f4, B:190:0x0310, B:193:0x0318, B:195:0x031e, B:197:0x032b, B:201:0x0338, B:202:0x034a, B:204:0x0350, B:206:0x0369, B:208:0x0374, B:213:0x0387, B:216:0x038f, B:222:0x039a, B:236:0x03be, B:238:0x03c5, B:241:0x03da, B:243:0x03e0, B:255:0x03fd, B:258:0x0424, B:261:0x0429, B:262:0x042d, B:264:0x044e, B:269:0x0462, B:271:0x0483, B:273:0x0493, B:275:0x049b, B:320:0x0557, B:257:0x0411, B:226:0x03a4, B:230:0x03af, B:166:0x02c6, B:169:0x02cf, B:171:0x02d5, B:152:0x0299, B:68:0x016d, B:343:0x059e, B:345:0x05a6), top: B:401:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:257:0x0411 A[Catch: Exception -> 0x0579, SharedDraftCopyException -> 0x057c, CancellationException -> 0x060a, TRY_ENTER, TryCatch #46 {CancellationException -> 0x060a, blocks: (B:282:0x04e2, B:284:0x04e7, B:286:0x04fe, B:288:0x0505, B:290:0x0509, B:297:0x0521, B:298:0x0524, B:299:0x0525, B:303:0x0530, B:315:0x054c, B:316:0x054f, B:29:0x0093, B:31:0x009f, B:35:0x00b5, B:40:0x00c0, B:42:0x00cd, B:44:0x00d9, B:47:0x00f9, B:49:0x00ff, B:51:0x011a, B:53:0x0120, B:56:0x012a, B:57:0x012e, B:59:0x0134, B:61:0x0142, B:64:0x0158, B:69:0x0177, B:72:0x017e, B:76:0x0189, B:78:0x018f, B:80:0x019b, B:87:0x01b2, B:153:0x02a2, B:156:0x02aa, B:180:0x02eb, B:183:0x02f4, B:190:0x0310, B:193:0x0318, B:195:0x031e, B:197:0x032b, B:201:0x0338, B:202:0x034a, B:204:0x0350, B:206:0x0369, B:208:0x0374, B:213:0x0387, B:216:0x038f, B:222:0x039a, B:236:0x03be, B:238:0x03c5, B:241:0x03da, B:243:0x03e0, B:255:0x03fd, B:258:0x0424, B:261:0x0429, B:262:0x042d, B:264:0x044e, B:269:0x0462, B:271:0x0483, B:273:0x0493, B:275:0x049b, B:320:0x0557, B:257:0x0411, B:226:0x03a4, B:230:0x03af, B:166:0x02c6, B:169:0x02cf, B:171:0x02d5, B:152:0x0299, B:68:0x016d, B:343:0x059e, B:345:0x05a6), top: B:401:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:260:0x0428  */
    /* JADX WARN: Code duplicated, block: B:271:0x0483 A[Catch: Exception -> 0x056d, SharedDraftCopyException -> 0x0570, CancellationException -> 0x060a, TryCatch #46 {CancellationException -> 0x060a, blocks: (B:282:0x04e2, B:284:0x04e7, B:286:0x04fe, B:288:0x0505, B:290:0x0509, B:297:0x0521, B:298:0x0524, B:299:0x0525, B:303:0x0530, B:315:0x054c, B:316:0x054f, B:29:0x0093, B:31:0x009f, B:35:0x00b5, B:40:0x00c0, B:42:0x00cd, B:44:0x00d9, B:47:0x00f9, B:49:0x00ff, B:51:0x011a, B:53:0x0120, B:56:0x012a, B:57:0x012e, B:59:0x0134, B:61:0x0142, B:64:0x0158, B:69:0x0177, B:72:0x017e, B:76:0x0189, B:78:0x018f, B:80:0x019b, B:87:0x01b2, B:153:0x02a2, B:156:0x02aa, B:180:0x02eb, B:183:0x02f4, B:190:0x0310, B:193:0x0318, B:195:0x031e, B:197:0x032b, B:201:0x0338, B:202:0x034a, B:204:0x0350, B:206:0x0369, B:208:0x0374, B:213:0x0387, B:216:0x038f, B:222:0x039a, B:236:0x03be, B:238:0x03c5, B:241:0x03da, B:243:0x03e0, B:255:0x03fd, B:258:0x0424, B:261:0x0429, B:262:0x042d, B:264:0x044e, B:269:0x0462, B:271:0x0483, B:273:0x0493, B:275:0x049b, B:320:0x0557, B:257:0x0411, B:226:0x03a4, B:230:0x03af, B:166:0x02c6, B:169:0x02cf, B:171:0x02d5, B:152:0x0299, B:68:0x016d, B:343:0x059e, B:345:0x05a6), top: B:401:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:273:0x0493 A[Catch: Exception -> 0x056d, SharedDraftCopyException -> 0x0570, CancellationException -> 0x060a, TryCatch #46 {CancellationException -> 0x060a, blocks: (B:282:0x04e2, B:284:0x04e7, B:286:0x04fe, B:288:0x0505, B:290:0x0509, B:297:0x0521, B:298:0x0524, B:299:0x0525, B:303:0x0530, B:315:0x054c, B:316:0x054f, B:29:0x0093, B:31:0x009f, B:35:0x00b5, B:40:0x00c0, B:42:0x00cd, B:44:0x00d9, B:47:0x00f9, B:49:0x00ff, B:51:0x011a, B:53:0x0120, B:56:0x012a, B:57:0x012e, B:59:0x0134, B:61:0x0142, B:64:0x0158, B:69:0x0177, B:72:0x017e, B:76:0x0189, B:78:0x018f, B:80:0x019b, B:87:0x01b2, B:153:0x02a2, B:156:0x02aa, B:180:0x02eb, B:183:0x02f4, B:190:0x0310, B:193:0x0318, B:195:0x031e, B:197:0x032b, B:201:0x0338, B:202:0x034a, B:204:0x0350, B:206:0x0369, B:208:0x0374, B:213:0x0387, B:216:0x038f, B:222:0x039a, B:236:0x03be, B:238:0x03c5, B:241:0x03da, B:243:0x03e0, B:255:0x03fd, B:258:0x0424, B:261:0x0429, B:262:0x042d, B:264:0x044e, B:269:0x0462, B:271:0x0483, B:273:0x0493, B:275:0x049b, B:320:0x0557, B:257:0x0411, B:226:0x03a4, B:230:0x03af, B:166:0x02c6, B:169:0x02cf, B:171:0x02d5, B:152:0x0299, B:68:0x016d, B:343:0x059e, B:345:0x05a6), top: B:401:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:275:0x049b A[Catch: Exception -> 0x056d, SharedDraftCopyException -> 0x0570, CancellationException -> 0x060a, TRY_LEAVE, TryCatch #46 {CancellationException -> 0x060a, blocks: (B:282:0x04e2, B:284:0x04e7, B:286:0x04fe, B:288:0x0505, B:290:0x0509, B:297:0x0521, B:298:0x0524, B:299:0x0525, B:303:0x0530, B:315:0x054c, B:316:0x054f, B:29:0x0093, B:31:0x009f, B:35:0x00b5, B:40:0x00c0, B:42:0x00cd, B:44:0x00d9, B:47:0x00f9, B:49:0x00ff, B:51:0x011a, B:53:0x0120, B:56:0x012a, B:57:0x012e, B:59:0x0134, B:61:0x0142, B:64:0x0158, B:69:0x0177, B:72:0x017e, B:76:0x0189, B:78:0x018f, B:80:0x019b, B:87:0x01b2, B:153:0x02a2, B:156:0x02aa, B:180:0x02eb, B:183:0x02f4, B:190:0x0310, B:193:0x0318, B:195:0x031e, B:197:0x032b, B:201:0x0338, B:202:0x034a, B:204:0x0350, B:206:0x0369, B:208:0x0374, B:213:0x0387, B:216:0x038f, B:222:0x039a, B:236:0x03be, B:238:0x03c5, B:241:0x03da, B:243:0x03e0, B:255:0x03fd, B:258:0x0424, B:261:0x0429, B:262:0x042d, B:264:0x044e, B:269:0x0462, B:271:0x0483, B:273:0x0493, B:275:0x049b, B:320:0x0557, B:257:0x0411, B:226:0x03a4, B:230:0x03af, B:166:0x02c6, B:169:0x02cf, B:171:0x02d5, B:152:0x0299, B:68:0x016d, B:343:0x059e, B:345:0x05a6), top: B:401:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:278:0x04d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:279:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:27:0x0090  */
    /* JADX WARN: Code duplicated, block: B:284:0x04e7 A[Catch: Exception -> 0x053b, SharedDraftCopyException -> 0x053e, CancellationException -> 0x060a, TRY_LEAVE, TryCatch #46 {CancellationException -> 0x060a, blocks: (B:282:0x04e2, B:284:0x04e7, B:286:0x04fe, B:288:0x0505, B:290:0x0509, B:297:0x0521, B:298:0x0524, B:299:0x0525, B:303:0x0530, B:315:0x054c, B:316:0x054f, B:29:0x0093, B:31:0x009f, B:35:0x00b5, B:40:0x00c0, B:42:0x00cd, B:44:0x00d9, B:47:0x00f9, B:49:0x00ff, B:51:0x011a, B:53:0x0120, B:56:0x012a, B:57:0x012e, B:59:0x0134, B:61:0x0142, B:64:0x0158, B:69:0x0177, B:72:0x017e, B:76:0x0189, B:78:0x018f, B:80:0x019b, B:87:0x01b2, B:153:0x02a2, B:156:0x02aa, B:180:0x02eb, B:183:0x02f4, B:190:0x0310, B:193:0x0318, B:195:0x031e, B:197:0x032b, B:201:0x0338, B:202:0x034a, B:204:0x0350, B:206:0x0369, B:208:0x0374, B:213:0x0387, B:216:0x038f, B:222:0x039a, B:236:0x03be, B:238:0x03c5, B:241:0x03da, B:243:0x03e0, B:255:0x03fd, B:258:0x0424, B:261:0x0429, B:262:0x042d, B:264:0x044e, B:269:0x0462, B:271:0x0483, B:273:0x0493, B:275:0x049b, B:320:0x0557, B:257:0x0411, B:226:0x03a4, B:230:0x03af, B:166:0x02c6, B:169:0x02cf, B:171:0x02d5, B:152:0x0299, B:68:0x016d, B:343:0x059e, B:345:0x05a6), top: B:401:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:288:0x0505 A[Catch: Exception -> 0x053b, SharedDraftCopyException -> 0x053e, CancellationException -> 0x060a, TryCatch #46 {CancellationException -> 0x060a, blocks: (B:282:0x04e2, B:284:0x04e7, B:286:0x04fe, B:288:0x0505, B:290:0x0509, B:297:0x0521, B:298:0x0524, B:299:0x0525, B:303:0x0530, B:315:0x054c, B:316:0x054f, B:29:0x0093, B:31:0x009f, B:35:0x00b5, B:40:0x00c0, B:42:0x00cd, B:44:0x00d9, B:47:0x00f9, B:49:0x00ff, B:51:0x011a, B:53:0x0120, B:56:0x012a, B:57:0x012e, B:59:0x0134, B:61:0x0142, B:64:0x0158, B:69:0x0177, B:72:0x017e, B:76:0x0189, B:78:0x018f, B:80:0x019b, B:87:0x01b2, B:153:0x02a2, B:156:0x02aa, B:180:0x02eb, B:183:0x02f4, B:190:0x0310, B:193:0x0318, B:195:0x031e, B:197:0x032b, B:201:0x0338, B:202:0x034a, B:204:0x0350, B:206:0x0369, B:208:0x0374, B:213:0x0387, B:216:0x038f, B:222:0x039a, B:236:0x03be, B:238:0x03c5, B:241:0x03da, B:243:0x03e0, B:255:0x03fd, B:258:0x0424, B:261:0x0429, B:262:0x042d, B:264:0x044e, B:269:0x0462, B:271:0x0483, B:273:0x0493, B:275:0x049b, B:320:0x0557, B:257:0x0411, B:226:0x03a4, B:230:0x03af, B:166:0x02c6, B:169:0x02cf, B:171:0x02d5, B:152:0x0299, B:68:0x016d, B:343:0x059e, B:345:0x05a6), top: B:401:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x052b  */
    /* JADX WARN: Code duplicated, block: B:302:0x052e  */
    /* JADX WARN: Code duplicated, block: B:320:0x0557 A[Catch: Exception -> 0x056d, SharedDraftCopyException -> 0x0570, CancellationException -> 0x060a, TRY_ENTER, TRY_LEAVE, TryCatch #46 {CancellationException -> 0x060a, blocks: (B:282:0x04e2, B:284:0x04e7, B:286:0x04fe, B:288:0x0505, B:290:0x0509, B:297:0x0521, B:298:0x0524, B:299:0x0525, B:303:0x0530, B:315:0x054c, B:316:0x054f, B:29:0x0093, B:31:0x009f, B:35:0x00b5, B:40:0x00c0, B:42:0x00cd, B:44:0x00d9, B:47:0x00f9, B:49:0x00ff, B:51:0x011a, B:53:0x0120, B:56:0x012a, B:57:0x012e, B:59:0x0134, B:61:0x0142, B:64:0x0158, B:69:0x0177, B:72:0x017e, B:76:0x0189, B:78:0x018f, B:80:0x019b, B:87:0x01b2, B:153:0x02a2, B:156:0x02aa, B:180:0x02eb, B:183:0x02f4, B:190:0x0310, B:193:0x0318, B:195:0x031e, B:197:0x032b, B:201:0x0338, B:202:0x034a, B:204:0x0350, B:206:0x0369, B:208:0x0374, B:213:0x0387, B:216:0x038f, B:222:0x039a, B:236:0x03be, B:238:0x03c5, B:241:0x03da, B:243:0x03e0, B:255:0x03fd, B:258:0x0424, B:261:0x0429, B:262:0x042d, B:264:0x044e, B:269:0x0462, B:271:0x0483, B:273:0x0493, B:275:0x049b, B:320:0x0557, B:257:0x0411, B:226:0x03a4, B:230:0x03af, B:166:0x02c6, B:169:0x02cf, B:171:0x02d5, B:152:0x0299, B:68:0x016d, B:343:0x059e, B:345:0x05a6), top: B:401:0x0093 }] */
    /* JADX WARN: Code duplicated, block: B:359:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:365:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:374:0x022a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x020a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x0214 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:410:0x0462 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:415:0x044e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:0x02aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:0x0383 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:441:0x037d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fe A[Catch: all -> 0x026e, TRY_LEAVE, TryCatch #34 {all -> 0x026e, blocks: (B:92:0x01f8, B:94:0x01fe), top: B:395:0x01f8 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v141 */
    /* JADX WARN: Type inference failed for: r0v142 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v38, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r14v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r26v10 */
    /* JADX WARN: Type inference failed for: r26v11 */
    /* JADX WARN: Type inference failed for: r26v12 */
    /* JADX WARN: Type inference failed for: r26v13 */
    /* JADX WARN: Type inference failed for: r26v14 */
    /* JADX WARN: Type inference failed for: r26v15 */
    /* JADX WARN: Type inference failed for: r26v16 */
    /* JADX WARN: Type inference failed for: r26v17 */
    /* JADX WARN: Type inference failed for: r26v18 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r26v9 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v31, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r2v37, types: [com.wangzan101.mika.cap.sandbox.Attachments] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v41, types: [com.wangzan101.mika.cap.sandbox.Attachments] */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54, types: [com.wangzan101.mika.cap.sandbox.Attachments] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v64, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1 */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r32v3 */
    /* JADX WARN: Type inference failed for: r32v4 */
    /* JADX WARN: Type inference failed for: r32v5 */
    /* JADX WARN: Type inference failed for: r32v6 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v46, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v56, types: [com.wangzan101.mika.cap.sandbox.Attachments] */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v65, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v66, types: [com.wangzan101.mika.cap.sandbox.Attachments] */
    /* JADX WARN: Type inference failed for: r3v69, types: [com.wangzan101.mika.cap.sandbox.Attachments] */
    /* JADX WARN: Type inference failed for: r3v72, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v78 */
    /* JADX WARN: Type inference failed for: r3v79 */
    /* JADX WARN: Type inference failed for: r3v80 */
    /* JADX WARN: Type inference failed for: r4v16, types: [com.wangzan101.mika.cap.sandbox.Attachments] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v51, types: [com.wangzan101.mika.cap.sandbox.Attachments] */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v50, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v51, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r5v64 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v11, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object copyOne(Uri uri, String str, List<File> list, Continuation<? super SingleOutcome> continuation) {
        C11871 c11871;
        String strSubstringAfterLast$default;
        ?? r2;
        Object objM9749constructorimpl;
        ?? r19;
        String str2;
        ?? r110;
        ?? r26;
        ?? r27;
        Ref.ObjectRef objectRef;
        String str3;
        Ref.LongRef longRef;
        String str4;
        ?? r3;
        ?? r32;
        Object obj;
        ?? r28;
        String str5;
        String str6;
        Ref.ObjectRef objectRef2;
        char c;
        ?? r33;
        String str7;
        ?? r5;
        ?? r0;
        int i;
        boolean z;
        ?? r7;
        Object obj2;
        MimeTypeMap singleton;
        String lowerCase;
        Iterator it;
        C11871 c11872;
        Object obj3;
        String mimeTypeFromExtension;
        int i2;
        String str8;
        ?? r1;
        ?? SafeName;
        String str9;
        final File fileAttachmentFile;
        InputStream inputStreamOpenInputStream;
        InputStream inputStream;
        Throwable th;
        ?? r9;
        boolean z2;
        Object obj4;
        String str10;
        int i3;
        ?? r4;
        ?? r6;
        String extensionFromMimeType;
        String str11;
        String strSubstringAfterLast;
        String lastPathSegment;
        String strSubstringAfterLast$default2;
        boolean zContains$default;
        Cursor cursorQuery;
        boolean z3;
        Unit unit;
        Cursor cursor;
        Throwable th2;
        Cursor cursor2;
        int columnIndex;
        int columnIndex2;
        List listSplit$default;
        ?? r14;
        boolean z4;
        BitmapFactory.Options options;
        FileInputStream fileInputStream;
        List<File> list2 = list;
        if (continuation instanceof C11871) {
            c11871 = (C11871) continuation;
            if ((c11871.label & Integer.MIN_VALUE) != 0) {
                c11871.label -= Integer.MIN_VALUE;
            } else {
                c11871 = new C11871(continuation);
            }
        } else {
            c11871 = new C11871(continuation);
        }
        C11871 c11873 = c11871;
        Object objCopy = c11873.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c11873.label;
        ?? AttachmentFile = 0;
        AttachmentFile = 0;
        AttachmentFile = 0;
        AttachmentFile = 0;
        AttachmentFile = 0;
        AttachmentFile = 0;
        AttachmentFile = 0;
        AttachmentFile = 0;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objCopy);
            String lastPathSegment2 = uri.getLastPathSegment();
            if (lastPathSegment2 == null || (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(lastPathSegment2, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null)) == null) {
                strSubstringAfterLast$default = "file";
            } else {
                if (StringsKt.isBlank(strSubstringAfterLast$default)) {
                    strSubstringAfterLast$default = null;
                }
                if (strSubstringAfterLast$default == null) {
                    strSubstringAfterLast$default = "file";
                }
            }
            r2 = strSubstringAfterLast$default;
            try {
                try {
                    try {
                        if (!Intrinsics.areEqual(uri.getScheme(), "content")) {
                            return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), AttachmentFailureReason.IO_ERROR));
                        }
                        String authority = uri.getAuthority();
                        if (authority == null) {
                            authority = "";
                        }
                        String strSubstringAfterLast$default3 = StringsKt.substringAfterLast$default(authority, '@', (String) null, 2, (Object) null);
                        if (!StringsKt.isBlank(strSubstringAfterLast$default3)) {
                            try {
                                if (!Intrinsics.areEqual(strSubstringAfterLast$default3, this.context.getPackageName()) && !StringsKt.startsWith$default(strSubstringAfterLast$default3, this.context.getPackageName() + ".", false, 2, (Object) null)) {
                                    String path = uri.getPath();
                                    if (path != null && (listSplit$default = StringsKt.split$default((CharSequence) path, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null)) != null) {
                                        List list3 = listSplit$default;
                                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                            Iterator it2 = list3.iterator();
                                            while (it2.hasNext()) {
                                                if (Intrinsics.areEqual((String) it2.next(), "..")) {
                                                    return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), AttachmentFailureReason.IO_ERROR));
                                                }
                                            }
                                        }
                                    }
                                    ?? contentResolver = this.context.getContentResolver();
                                    try {
                                        Result.Companion companion = Result.INSTANCE;
                                        SharedDraftImporter sharedDraftImporter = this;
                                        objM9749constructorimpl = Result.m9749constructorimpl(contentResolver.getType(uri));
                                    } catch (Throwable th3) {
                                        Result.Companion companion2 = Result.INSTANCE;
                                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                                    }
                                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                                        objM9749constructorimpl = null;
                                    }
                                    String str12 = (String) objM9749constructorimpl;
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (str12 != null) {
                                                                    ?? r111 = r2;
                                                                    try {
                                                                        String strSubstringBefore$default = StringsKt.substringBefore$default(str12, ';', (String) null, 2, (Object) null);
                                                                        r19 = r111;
                                                                        if (strSubstringBefore$default != null) {
                                                                            String string = StringsKt.trim((CharSequence) strSubstringBefore$default).toString();
                                                                            r19 = r111;
                                                                            if (string != null) {
                                                                                String lowerCase2 = string.toLowerCase(Locale.ROOT);
                                                                                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                                                                str2 = lowerCase2;
                                                                                r110 = r111;
                                                                            }
                                                                        }
                                                                        objectRef = new Ref.ObjectRef();
                                                                        str3 = str2;
                                                                        longRef = new Ref.LongRef();
                                                                        longRef.element = -1L;
                                                                        Result.Companion companion3 = Result.INSTANCE;
                                                                        SharedDraftImporter sharedDraftImporter2 = this;
                                                                        String[] strArr = new String[2];
                                                                        strArr[0] = "_display_name";
                                                                        strArr[1] = "_size";
                                                                        r28 = r110;
                                                                        str6 = "toLowerCase(...)";
                                                                        r3 = uri;
                                                                        str4 = "";
                                                                        objectRef2 = null;
                                                                        str5 = str3;
                                                                        longRef = null;
                                                                        r32 = contentResolver;
                                                                        obj = coroutine_suspended;
                                                                        c = 1;
                                                                        cursorQuery = contentResolver.query(r3, strArr, null, null, null);
                                                                        if (cursorQuery != null) {
                                                                            cursor = cursorQuery;
                                                                            try {
                                                                                cursor2 = cursor;
                                                                                try {
                                                                                    if (cursor2.moveToFirst()) {
                                                                                        try {
                                                                                            columnIndex = cursor2.getColumnIndex("_display_name");
                                                                                            columnIndex2 = cursor2.getColumnIndex("_size");
                                                                                            if (columnIndex >= 0) {
                                                                                                try {
                                                                                                    objectRef2 = objectRef;
                                                                                                    try {
                                                                                                        objectRef2.element = cursor2.getString(columnIndex);
                                                                                                    } catch (Throwable th4) {
                                                                                                        th = th4;
                                                                                                        th2 = th;
                                                                                                        longRef = longRef;
                                                                                                        r3 = 0;
                                                                                                        try {
                                                                                                            throw th2;
                                                                                                        } catch (Throwable th5) {
                                                                                                            CloseableKt.closeFinally(cursor, th2);
                                                                                                            throw th5;
                                                                                                        }
                                                                                                    }
                                                                                                } catch (Throwable th6) {
                                                                                                    th = th6;
                                                                                                    objectRef2 = objectRef;
                                                                                                }
                                                                                            } else {
                                                                                                objectRef2 = objectRef;
                                                                                            }
                                                                                            if (columnIndex2 >= 0) {
                                                                                                try {
                                                                                                    if (!cursor2.isNull(columnIndex2)) {
                                                                                                        longRef = longRef;
                                                                                                        try {
                                                                                                            longRef.element = cursor2.getLong(columnIndex2);
                                                                                                        } catch (Throwable th7) {
                                                                                                            th = th7;
                                                                                                            th2 = th;
                                                                                                            r3 = 0;
                                                                                                            throw th2;
                                                                                                        }
                                                                                                    }
                                                                                                } catch (Throwable th8) {
                                                                                                    th = th8;
                                                                                                    longRef = longRef;
                                                                                                    th2 = th;
                                                                                                    r3 = 0;
                                                                                                    throw th2;
                                                                                                }
                                                                                            }
                                                                                            Unit unit2 = Unit.INSTANCE;
                                                                                            z3 = false;
                                                                                            CloseableKt.closeFinally(cursor, null);
                                                                                            unit = Unit.INSTANCE;
                                                                                        } catch (Throwable th9) {
                                                                                            th = th9;
                                                                                            objectRef2 = objectRef;
                                                                                        }
                                                                                    } else {
                                                                                        objectRef2 = objectRef;
                                                                                    }
                                                                                    Unit unit3 = Unit.INSTANCE;
                                                                                    z3 = false;
                                                                                    CloseableKt.closeFinally(cursor, null);
                                                                                    unit = Unit.INSTANCE;
                                                                                } catch (Throwable th10) {
                                                                                    th = th10;
                                                                                    r3 = 0;
                                                                                    th2 = th;
                                                                                    throw th2;
                                                                                }
                                                                                longRef = longRef;
                                                                            } catch (Throwable th11) {
                                                                                th = th11;
                                                                                objectRef2 = objectRef;
                                                                                longRef = longRef;
                                                                            }
                                                                        } else {
                                                                            objectRef2 = objectRef;
                                                                            longRef = longRef;
                                                                            z3 = false;
                                                                            unit = null;
                                                                        }
                                                                        Result.m9749constructorimpl(unit);
                                                                        r3 = z3;
                                                                        r28 = r28;
                                                                        r33 = r32;
                                                                        str7 = (String) objectRef2.element;
                                                                        if (str7 != null) {
                                                                            try {
                                                                                if (StringsKt.isBlank(str7)) {
                                                                                    r5 = r3;
                                                                                } else {
                                                                                    r5 = str7;
                                                                                }
                                                                                if (r5 != 0) {
                                                                                    r0 = r5;
                                                                                    i = 2;
                                                                                    z = false;
                                                                                }
                                                                                if (r0 != 0) {
                                                                                    r7 = r0;
                                                                                } else {
                                                                                    r7 = r28;
                                                                                }
                                                                                if (longRef.element > 209715200) {
                                                                                    return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r7), AttachmentFailureReason.TOO_LARGE));
                                                                                }
                                                                                singleton = MimeTypeMap.getSingleton();
                                                                                if (r0 != 0 || (strSubstringAfterLast = StringsKt.substringAfterLast((String) r0, '.', str4)) == null) {
                                                                                    lowerCase = null;
                                                                                } else {
                                                                                    lowerCase = strSubstringAfterLast.toLowerCase(Locale.ROOT);
                                                                                    Intrinsics.checkNotNullExpressionValue(lowerCase, str6);
                                                                                    if (lowerCase == null || !EXTENSION.matches(lowerCase)) {
                                                                                        lowerCase = null;
                                                                                    }
                                                                                }
                                                                                String[] strArr2 = new String[i];
                                                                                String str13 = str5;
                                                                                strArr2[z ? 1 : 0] = str13;
                                                                                strArr2[c] = str;
                                                                                it = CollectionsKt.listOfNotNull((Object[]) strArr2).iterator();
                                                                                while (true) {
                                                                                    if (it.hasNext()) {
                                                                                        c11872 = c11873;
                                                                                        obj3 = null;
                                                                                        break;
                                                                                    }
                                                                                    Object next = it.next();
                                                                                    str11 = (String) next;
                                                                                    Iterator it3 = it;
                                                                                    obj3 = next;
                                                                                    c11872 = c11873;
                                                                                    if (!StringsKt.contains$default(str11, IOUtils.DIR_SEPARATOR_UNIX, z, i, (Object) null) && !StringsKt.contains$default((CharSequence) str11, '*', z, i, (Object) null) && !Intrinsics.areEqual(str11, "application/octet-stream")) {
                                                                                        break;
                                                                                    }
                                                                                    it = it3;
                                                                                    c11873 = c11872;
                                                                                }
                                                                                mimeTypeFromExtension = (String) obj3;
                                                                                if (mimeTypeFromExtension == null) {
                                                                                    if (lowerCase != null) {
                                                                                        mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                                                                                    } else {
                                                                                        mimeTypeFromExtension = null;
                                                                                    }
                                                                                }
                                                                                i2 = (!(mimeTypeFromExtension == null && StringsKt.startsWith$default(mimeTypeFromExtension, "image/", z, i, (Object) null)) && (str == null || !StringsKt.startsWith$default(str, "image/", z, i, (Object) null)) && (str13 == null || !StringsKt.startsWith$default(str13, "image/", z, i, (Object) null))) ? z ? 1 : 0 : 1;
                                                                                if (i2 == 0 && mimeTypeFromExtension != null && !StringsKt.startsWith$default(mimeTypeFromExtension, "image/", z, i, (Object) null)) {
                                                                                    return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r7), AttachmentFailureReason.IO_ERROR));
                                                                                }
                                                                                if (mimeTypeFromExtension == null && (extensionFromMimeType = singleton.getExtensionFromMimeType(mimeTypeFromExtension)) != null) {
                                                                                    if (!EXTENSION.matches(extensionFromMimeType)) {
                                                                                        extensionFromMimeType = null;
                                                                                    }
                                                                                    if (extensionFromMimeType != null) {
                                                                                        lowerCase = extensionFromMimeType;
                                                                                    } else if (lowerCase == null) {
                                                                                        if (i2 != 0) {
                                                                                            lowerCase = "img";
                                                                                        } else {
                                                                                            lowerCase = "bin";
                                                                                        }
                                                                                    }
                                                                                } else if (lowerCase == null) {
                                                                                    if (i2 != 0) {
                                                                                        lowerCase = "img";
                                                                                    } else {
                                                                                        lowerCase = "bin";
                                                                                    }
                                                                                }
                                                                                if (i2 != 0) {
                                                                                    str8 = "image." + lowerCase;
                                                                                } else {
                                                                                    str8 = "attachment." + lowerCase;
                                                                                }
                                                                                ?? r8 = Attachments.INSTANCE;
                                                                                r1 = r0;
                                                                                if (r0 == 0) {
                                                                                    r1 = str8;
                                                                                }
                                                                                SafeName = r8.safeName(r1);
                                                                                try {
                                                                                    str9 = UUID.randomUUID() + "." + lowerCase;
                                                                                    AttachmentFile = this.store.attachmentFile(str9);
                                                                                    if (AttachmentFile == 0) {
                                                                                        try {
                                                                                            return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                                        } catch (SharedDraftCopyException e) {
                                                                                            e = e;
                                                                                            r2 = SafeName;
                                                                                            AttachmentFile = 0;
                                                                                            if (AttachmentFile != 0) {
                                                                                                list2.remove((Object) AttachmentFile);
                                                                                                Boxing.boxBoolean(AttachmentFile.delete());
                                                                                            }
                                                                                            return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), e.getReason()));
                                                                                        } catch (Exception unused) {
                                                                                            r2 = SafeName;
                                                                                            AttachmentFile = 0;
                                                                                            if (AttachmentFile != 0) {
                                                                                                list2.remove((Object) AttachmentFile);
                                                                                                Boxing.boxBoolean(AttachmentFile.delete());
                                                                                            }
                                                                                            return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), AttachmentFailureReason.IO_ERROR));
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        list2.add(AttachmentFile);
                                                                                        fileAttachmentFile = this.store.attachmentFile(str9 + ".tmp");
                                                                                        if (fileAttachmentFile == null) {
                                                                                            SingleOutcome.Failed failed = new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                                            list2.remove((Object) AttachmentFile);
                                                                                            return failed;
                                                                                        }
                                                                                        inputStreamOpenInputStream = r33.openInputStream(uri);
                                                                                        if (inputStreamOpenInputStream != null) {
                                                                                            inputStream = inputStreamOpenInputStream;
                                                                                            try {
                                                                                                SharedDraftCopy sharedDraftCopy = SharedDraftCopy.INSTANCE;
                                                                                                Function0 function0 = new Function0() { // from class: com.wangzan101.mika.chat.SharedDraftImporter$$ExternalSyntheticLambda0
                                                                                                    @Override // kotlin.jvm.functions.Function0
                                                                                                    public final Object invoke() {
                                                                                                        return Long.valueOf(SharedDraftImporter.copyOne$lambda$16$lambda$15(fileAttachmentFile));
                                                                                                    }
                                                                                                };
                                                                                                C11871 c11874 = c11872;
                                                                                                c11874.L$0 = list2;
                                                                                                c11874.L$1 = AttachmentFile;
                                                                                                c11874.L$2 = SafeName;
                                                                                                c11874.L$3 = SafeName;
                                                                                                c11874.L$4 = str9;
                                                                                                c11874.L$5 = AttachmentFile;
                                                                                                c11874.L$6 = inputStream;
                                                                                                c11874.I$0 = i2;
                                                                                                c11874.label = 1;
                                                                                                z2 = true;
                                                                                                obj4 = obj;
                                                                                                objCopy = sharedDraftCopy.copy(inputStream, fileAttachmentFile, AttachmentFile, (24 & 8) != 0 ? 209715200L : 0L, (24 & 16) != 0 ? 524288000L : 0L, function0, c11874);
                                                                                                if (objCopy == obj4) {
                                                                                                    return obj4;
                                                                                                }
                                                                                                ?? r15 = SafeName;
                                                                                                str10 = str9;
                                                                                                i3 = i2;
                                                                                                r4 = r15;
                                                                                                r6 = AttachmentFile;
                                                                                                AttachmentFile = AttachmentFile;
                                                                                                r14 = r15;
                                                                                                long jLongValue = ((Number) objCopy).longValue();
                                                                                                CloseableKt.closeFinally(inputStream, null);
                                                                                                if (i3 != 0) {
                                                                                                    options = new BitmapFactory.Options();
                                                                                                    options.inJustDecodeBounds = z2;
                                                                                                    fileInputStream = new FileInputStream((File) r6);
                                                                                                    BitmapFactory.decodeStream(fileInputStream, null, options);
                                                                                                    CloseableKt.closeFinally(fileInputStream, null);
                                                                                                    if (options.outWidth > 0) {
                                                                                                    }
                                                                                                    list2.remove((Object) r6);
                                                                                                    r6.delete();
                                                                                                    return new SingleOutcome.Failed(new AttachmentFailure(r14, AttachmentFailureReason.IO_ERROR));
                                                                                                }
                                                                                                if (i3 != 0) {
                                                                                                    z4 = z2;
                                                                                                } else {
                                                                                                    z4 = z;
                                                                                                }
                                                                                                return new SingleOutcome.Copied(new SharedDraftAttachment(str10, r14, jLongValue, z4));
                                                                                            } catch (Throwable th12) {
                                                                                                th = th12;
                                                                                                r9 = SafeName;
                                                                                                AttachmentFile = AttachmentFile;
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                        SharedDraftImporter sharedDraftImporter3 = this;
                                                                                        list2.remove((Object) AttachmentFile);
                                                                                        AttachmentFile.delete();
                                                                                        return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                                    } catch (SharedDraftCopyException e2) {
                                                                                        e = e2;
                                                                                        r2 = SafeName;
                                                                                    } catch (Exception unused2) {
                                                                                        r2 = SafeName;
                                                                                        if (AttachmentFile != 0) {
                                                                                            list2.remove((Object) AttachmentFile);
                                                                                            Boxing.boxBoolean(AttachmentFile.delete());
                                                                                        }
                                                                                        return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), AttachmentFailureReason.IO_ERROR));
                                                                                    }
                                                                                } catch (SharedDraftCopyException e3) {
                                                                                    e = e3;
                                                                                    obj2 = null;
                                                                                    r2 = SafeName;
                                                                                    AttachmentFile = obj2;
                                                                                } catch (Exception unused3) {
                                                                                    obj2 = null;
                                                                                    r2 = SafeName;
                                                                                    AttachmentFile = obj2;
                                                                                    if (AttachmentFile != 0) {
                                                                                        list2.remove((Object) AttachmentFile);
                                                                                        Boxing.boxBoolean(AttachmentFile.delete());
                                                                                    }
                                                                                    return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), AttachmentFailureReason.IO_ERROR));
                                                                                }
                                                                            } catch (SharedDraftCopyException e4) {
                                                                                e = e4;
                                                                                AttachmentFile = r3;
                                                                                r27 = r28;
                                                                                r2 = r27;
                                                                            } catch (Exception unused4) {
                                                                                AttachmentFile = r3;
                                                                                r26 = r28;
                                                                                r2 = r26;
                                                                                if (AttachmentFile != 0) {
                                                                                    list2.remove((Object) AttachmentFile);
                                                                                    Boxing.boxBoolean(AttachmentFile.delete());
                                                                                }
                                                                                return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), AttachmentFailureReason.IO_ERROR));
                                                                            }
                                                                        }
                                                                        lastPathSegment = uri.getLastPathSegment();
                                                                        if (lastPathSegment != null) {
                                                                            i = 2;
                                                                            strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(lastPathSegment, IOUtils.DIR_SEPARATOR_UNIX, (String) r3, 2, (Object) r3);
                                                                            if (strSubstringAfterLast$default2 != null) {
                                                                                z = false;
                                                                                z = false;
                                                                                zContains$default = StringsKt.contains$default((CharSequence) strSubstringAfterLast$default2, '.', false, 2, (Object) r3);
                                                                                r0 = strSubstringAfterLast$default2;
                                                                                if (!zContains$default) {
                                                                                }
                                                                                if (r0 != 0) {
                                                                                    r7 = r0;
                                                                                } else {
                                                                                    r7 = r28;
                                                                                }
                                                                                if (longRef.element > 209715200) {
                                                                                    return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r7), AttachmentFailureReason.TOO_LARGE));
                                                                                }
                                                                                singleton = MimeTypeMap.getSingleton();
                                                                                if (r0 != 0) {
                                                                                    lowerCase = null;
                                                                                } else {
                                                                                    lowerCase = null;
                                                                                }
                                                                                String[] strArr3 = new String[i];
                                                                                String str14 = str5;
                                                                                strArr3[z ? 1 : 0] = str14;
                                                                                strArr3[c] = str;
                                                                                it = CollectionsKt.listOfNotNull((Object[]) strArr3).iterator();
                                                                                while (true) {
                                                                                    if (it.hasNext()) {
                                                                                        c11872 = c11873;
                                                                                        obj3 = null;
                                                                                        break;
                                                                                    }
                                                                                    Object next2 = it.next();
                                                                                    str11 = (String) next2;
                                                                                    Iterator it4 = it;
                                                                                    obj3 = next2;
                                                                                    c11872 = c11873;
                                                                                    if (!StringsKt.contains$default(str11, IOUtils.DIR_SEPARATOR_UNIX, z, i, (Object) null)) {
                                                                                    }
                                                                                    it = it4;
                                                                                    c11873 = c11872;
                                                                                }
                                                                                mimeTypeFromExtension = (String) obj3;
                                                                                if (mimeTypeFromExtension == null) {
                                                                                    if (lowerCase != null) {
                                                                                        mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                                                                                    } else {
                                                                                        mimeTypeFromExtension = null;
                                                                                    }
                                                                                }
                                                                                if (mimeTypeFromExtension == null) {
                                                                                }
                                                                                if (i2 == 0) {
                                                                                }
                                                                                if (mimeTypeFromExtension == null) {
                                                                                    if (lowerCase == null) {
                                                                                        if (i2 != 0) {
                                                                                            lowerCase = "img";
                                                                                        } else {
                                                                                            lowerCase = "bin";
                                                                                        }
                                                                                    }
                                                                                } else if (lowerCase == null) {
                                                                                    if (i2 != 0) {
                                                                                        lowerCase = "img";
                                                                                    } else {
                                                                                        lowerCase = "bin";
                                                                                    }
                                                                                }
                                                                                if (i2 != 0) {
                                                                                    str8 = "image." + lowerCase;
                                                                                } else {
                                                                                    str8 = "attachment." + lowerCase;
                                                                                }
                                                                                ?? r10 = Attachments.INSTANCE;
                                                                                r1 = r0;
                                                                                if (r0 == 0) {
                                                                                    r1 = str8;
                                                                                }
                                                                                SafeName = r10.safeName(r1);
                                                                                str9 = UUID.randomUUID() + "." + lowerCase;
                                                                                AttachmentFile = this.store.attachmentFile(str9);
                                                                                if (AttachmentFile == 0) {
                                                                                    return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                                }
                                                                                list2.add(AttachmentFile);
                                                                                fileAttachmentFile = this.store.attachmentFile(str9 + ".tmp");
                                                                                if (fileAttachmentFile == null) {
                                                                                    SingleOutcome.Failed failed2 = new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                                    list2.remove((Object) AttachmentFile);
                                                                                    return failed2;
                                                                                }
                                                                                inputStreamOpenInputStream = r33.openInputStream(uri);
                                                                                if (inputStreamOpenInputStream != null) {
                                                                                    inputStream = inputStreamOpenInputStream;
                                                                                    SharedDraftCopy sharedDraftCopy2 = SharedDraftCopy.INSTANCE;
                                                                                    Function0 function1 = new Function0() { // from class: com.wangzan101.mika.chat.SharedDraftImporter$$ExternalSyntheticLambda0
                                                                                        @Override // kotlin.jvm.functions.Function0
                                                                                        public final Object invoke() {
                                                                                            return Long.valueOf(SharedDraftImporter.copyOne$lambda$16$lambda$15(fileAttachmentFile));
                                                                                        }
                                                                                    };
                                                                                    C11871 c11875 = c11872;
                                                                                    c11875.L$0 = list2;
                                                                                    c11875.L$1 = AttachmentFile;
                                                                                    c11875.L$2 = SafeName;
                                                                                    c11875.L$3 = SafeName;
                                                                                    c11875.L$4 = str9;
                                                                                    c11875.L$5 = AttachmentFile;
                                                                                    c11875.L$6 = inputStream;
                                                                                    c11875.I$0 = i2;
                                                                                    c11875.label = 1;
                                                                                    z2 = true;
                                                                                    obj4 = obj;
                                                                                    objCopy = sharedDraftCopy2.copy(inputStream, fileAttachmentFile, AttachmentFile, (24 & 8) != 0 ? 209715200L : 0L, (24 & 16) != 0 ? 524288000L : 0L, function1, c11875);
                                                                                    if (objCopy == obj4) {
                                                                                        return obj4;
                                                                                    }
                                                                                    ?? r16 = SafeName;
                                                                                    str10 = str9;
                                                                                    i3 = i2;
                                                                                    r4 = r16;
                                                                                    r6 = AttachmentFile;
                                                                                    AttachmentFile = AttachmentFile;
                                                                                    r14 = r16;
                                                                                    long jLongValue2 = ((Number) objCopy).longValue();
                                                                                    CloseableKt.closeFinally(inputStream, null);
                                                                                    if (i3 != 0) {
                                                                                        options = new BitmapFactory.Options();
                                                                                        options.inJustDecodeBounds = z2;
                                                                                        fileInputStream = new FileInputStream((File) r6);
                                                                                        BitmapFactory.decodeStream(fileInputStream, null, options);
                                                                                        CloseableKt.closeFinally(fileInputStream, null);
                                                                                        if (options.outWidth > 0) {
                                                                                        }
                                                                                        list2.remove((Object) r6);
                                                                                        r6.delete();
                                                                                        return new SingleOutcome.Failed(new AttachmentFailure(r14, AttachmentFailureReason.IO_ERROR));
                                                                                    }
                                                                                    if (i3 != 0) {
                                                                                        z4 = z2;
                                                                                    } else {
                                                                                        z4 = z;
                                                                                    }
                                                                                    return new SingleOutcome.Copied(new SharedDraftAttachment(str10, r14, jLongValue2, z4));
                                                                                }
                                                                                SharedDraftImporter sharedDraftImporter4 = this;
                                                                                list2.remove((Object) AttachmentFile);
                                                                                AttachmentFile.delete();
                                                                                return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                            }
                                                                            r0 = r3;
                                                                            if (r0 != 0) {
                                                                                r7 = r0;
                                                                            } else {
                                                                                r7 = r28;
                                                                            }
                                                                            if (longRef.element > 209715200) {
                                                                                return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r7), AttachmentFailureReason.TOO_LARGE));
                                                                            }
                                                                            singleton = MimeTypeMap.getSingleton();
                                                                            if (r0 != 0) {
                                                                                lowerCase = null;
                                                                            } else {
                                                                                lowerCase = null;
                                                                            }
                                                                            String[] strArr4 = new String[i];
                                                                            String str15 = str5;
                                                                            strArr4[z ? 1 : 0] = str15;
                                                                            strArr4[c] = str;
                                                                            it = CollectionsKt.listOfNotNull((Object[]) strArr4).iterator();
                                                                            while (true) {
                                                                                if (it.hasNext()) {
                                                                                    c11872 = c11873;
                                                                                    obj3 = null;
                                                                                    break;
                                                                                }
                                                                                Object next3 = it.next();
                                                                                str11 = (String) next3;
                                                                                Iterator it5 = it;
                                                                                obj3 = next3;
                                                                                c11872 = c11873;
                                                                                if (!StringsKt.contains$default(str11, IOUtils.DIR_SEPARATOR_UNIX, z, i, (Object) null)) {
                                                                                }
                                                                                it = it5;
                                                                                c11873 = c11872;
                                                                            }
                                                                            mimeTypeFromExtension = (String) obj3;
                                                                            if (mimeTypeFromExtension == null) {
                                                                                if (lowerCase != null) {
                                                                                    mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                                                                                } else {
                                                                                    mimeTypeFromExtension = null;
                                                                                }
                                                                            }
                                                                            if (mimeTypeFromExtension == null) {
                                                                            }
                                                                            if (i2 == 0) {
                                                                            }
                                                                            if (mimeTypeFromExtension == null) {
                                                                                if (lowerCase == null) {
                                                                                    if (i2 != 0) {
                                                                                        lowerCase = "img";
                                                                                    } else {
                                                                                        lowerCase = "bin";
                                                                                    }
                                                                                }
                                                                            } else if (lowerCase == null) {
                                                                                if (i2 != 0) {
                                                                                    lowerCase = "img";
                                                                                } else {
                                                                                    lowerCase = "bin";
                                                                                }
                                                                            }
                                                                            if (i2 != 0) {
                                                                                str8 = "image." + lowerCase;
                                                                            } else {
                                                                                str8 = "attachment." + lowerCase;
                                                                            }
                                                                            ?? r11 = Attachments.INSTANCE;
                                                                            r1 = r0;
                                                                            if (r0 == 0) {
                                                                                r1 = str8;
                                                                            }
                                                                            SafeName = r11.safeName(r1);
                                                                            str9 = UUID.randomUUID() + "." + lowerCase;
                                                                            AttachmentFile = this.store.attachmentFile(str9);
                                                                            if (AttachmentFile == 0) {
                                                                                return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                            }
                                                                            list2.add(AttachmentFile);
                                                                            fileAttachmentFile = this.store.attachmentFile(str9 + ".tmp");
                                                                            if (fileAttachmentFile == null) {
                                                                                SingleOutcome.Failed failed3 = new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                                list2.remove((Object) AttachmentFile);
                                                                                return failed3;
                                                                            }
                                                                            inputStreamOpenInputStream = r33.openInputStream(uri);
                                                                            if (inputStreamOpenInputStream != null) {
                                                                                inputStream = inputStreamOpenInputStream;
                                                                                SharedDraftCopy sharedDraftCopy3 = SharedDraftCopy.INSTANCE;
                                                                                Function0 function2 = new Function0() { // from class: com.wangzan101.mika.chat.SharedDraftImporter$$ExternalSyntheticLambda0
                                                                                    @Override // kotlin.jvm.functions.Function0
                                                                                    public final Object invoke() {
                                                                                        return Long.valueOf(SharedDraftImporter.copyOne$lambda$16$lambda$15(fileAttachmentFile));
                                                                                    }
                                                                                };
                                                                                C11871 c11876 = c11872;
                                                                                c11876.L$0 = list2;
                                                                                c11876.L$1 = AttachmentFile;
                                                                                c11876.L$2 = SafeName;
                                                                                c11876.L$3 = SafeName;
                                                                                c11876.L$4 = str9;
                                                                                c11876.L$5 = AttachmentFile;
                                                                                c11876.L$6 = inputStream;
                                                                                c11876.I$0 = i2;
                                                                                c11876.label = 1;
                                                                                z2 = true;
                                                                                obj4 = obj;
                                                                                objCopy = sharedDraftCopy3.copy(inputStream, fileAttachmentFile, AttachmentFile, (24 & 8) != 0 ? 209715200L : 0L, (24 & 16) != 0 ? 524288000L : 0L, function2, c11876);
                                                                                if (objCopy == obj4) {
                                                                                    return obj4;
                                                                                }
                                                                                ?? r17 = SafeName;
                                                                                str10 = str9;
                                                                                i3 = i2;
                                                                                r4 = r17;
                                                                                r6 = AttachmentFile;
                                                                                AttachmentFile = AttachmentFile;
                                                                                r14 = r17;
                                                                                long jLongValue3 = ((Number) objCopy).longValue();
                                                                                CloseableKt.closeFinally(inputStream, null);
                                                                                if (i3 != 0) {
                                                                                    options = new BitmapFactory.Options();
                                                                                    options.inJustDecodeBounds = z2;
                                                                                    fileInputStream = new FileInputStream((File) r6);
                                                                                    BitmapFactory.decodeStream(fileInputStream, null, options);
                                                                                    CloseableKt.closeFinally(fileInputStream, null);
                                                                                    if (options.outWidth > 0) {
                                                                                    }
                                                                                    list2.remove((Object) r6);
                                                                                    r6.delete();
                                                                                    return new SingleOutcome.Failed(new AttachmentFailure(r14, AttachmentFailureReason.IO_ERROR));
                                                                                }
                                                                                if (i3 != 0) {
                                                                                    z4 = z2;
                                                                                } else {
                                                                                    z4 = z;
                                                                                }
                                                                                return new SingleOutcome.Copied(new SharedDraftAttachment(str10, r14, jLongValue3, z4));
                                                                            }
                                                                            SharedDraftImporter sharedDraftImporter5 = this;
                                                                            list2.remove((Object) AttachmentFile);
                                                                            AttachmentFile.delete();
                                                                            return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                        }
                                                                        i = 2;
                                                                        z = false;
                                                                        r0 = r3;
                                                                        if (r0 != 0) {
                                                                            r7 = r0;
                                                                        } else {
                                                                            r7 = r28;
                                                                        }
                                                                        if (longRef.element > 209715200) {
                                                                            return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r7), AttachmentFailureReason.TOO_LARGE));
                                                                        }
                                                                        singleton = MimeTypeMap.getSingleton();
                                                                        if (r0 != 0) {
                                                                            lowerCase = null;
                                                                        } else {
                                                                            lowerCase = null;
                                                                        }
                                                                        String[] strArr5 = new String[i];
                                                                        String str16 = str5;
                                                                        strArr5[z ? 1 : 0] = str16;
                                                                        strArr5[c] = str;
                                                                        it = CollectionsKt.listOfNotNull((Object[]) strArr5).iterator();
                                                                        while (true) {
                                                                            if (it.hasNext()) {
                                                                                c11872 = c11873;
                                                                                obj3 = null;
                                                                                break;
                                                                            }
                                                                            Object next4 = it.next();
                                                                            str11 = (String) next4;
                                                                            Iterator it6 = it;
                                                                            obj3 = next4;
                                                                            c11872 = c11873;
                                                                            if (!StringsKt.contains$default(str11, IOUtils.DIR_SEPARATOR_UNIX, z, i, (Object) null)) {
                                                                            }
                                                                            it = it6;
                                                                            c11873 = c11872;
                                                                        }
                                                                        mimeTypeFromExtension = (String) obj3;
                                                                        if (mimeTypeFromExtension == null) {
                                                                            if (lowerCase != null) {
                                                                                mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                                                                            } else {
                                                                                mimeTypeFromExtension = null;
                                                                            }
                                                                        }
                                                                        if (mimeTypeFromExtension == null) {
                                                                        }
                                                                        if (i2 == 0) {
                                                                        }
                                                                        if (mimeTypeFromExtension == null) {
                                                                            if (lowerCase == null) {
                                                                                if (i2 != 0) {
                                                                                    lowerCase = "img";
                                                                                } else {
                                                                                    lowerCase = "bin";
                                                                                }
                                                                            }
                                                                        } else if (lowerCase == null) {
                                                                            if (i2 != 0) {
                                                                                lowerCase = "img";
                                                                            } else {
                                                                                lowerCase = "bin";
                                                                            }
                                                                        }
                                                                        if (i2 != 0) {
                                                                            str8 = "image." + lowerCase;
                                                                        } else {
                                                                            str8 = "attachment." + lowerCase;
                                                                        }
                                                                        ?? r12 = Attachments.INSTANCE;
                                                                        r1 = r0;
                                                                        if (r0 == 0) {
                                                                            r1 = str8;
                                                                        }
                                                                        SafeName = r12.safeName(r1);
                                                                        str9 = UUID.randomUUID() + "." + lowerCase;
                                                                        AttachmentFile = this.store.attachmentFile(str9);
                                                                        if (AttachmentFile == 0) {
                                                                            return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                        }
                                                                        list2.add(AttachmentFile);
                                                                        fileAttachmentFile = this.store.attachmentFile(str9 + ".tmp");
                                                                        if (fileAttachmentFile == null) {
                                                                            SingleOutcome.Failed failed4 = new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                            list2.remove((Object) AttachmentFile);
                                                                            return failed4;
                                                                        }
                                                                        inputStreamOpenInputStream = r33.openInputStream(uri);
                                                                        if (inputStreamOpenInputStream != null) {
                                                                            inputStream = inputStreamOpenInputStream;
                                                                            SharedDraftCopy sharedDraftCopy4 = SharedDraftCopy.INSTANCE;
                                                                            Function0 function3 = new Function0() { // from class: com.wangzan101.mika.chat.SharedDraftImporter$$ExternalSyntheticLambda0
                                                                                @Override // kotlin.jvm.functions.Function0
                                                                                public final Object invoke() {
                                                                                    return Long.valueOf(SharedDraftImporter.copyOne$lambda$16$lambda$15(fileAttachmentFile));
                                                                                }
                                                                            };
                                                                            C11871 c11877 = c11872;
                                                                            c11877.L$0 = list2;
                                                                            c11877.L$1 = AttachmentFile;
                                                                            c11877.L$2 = SafeName;
                                                                            c11877.L$3 = SafeName;
                                                                            c11877.L$4 = str9;
                                                                            c11877.L$5 = AttachmentFile;
                                                                            c11877.L$6 = inputStream;
                                                                            c11877.I$0 = i2;
                                                                            c11877.label = 1;
                                                                            z2 = true;
                                                                            obj4 = obj;
                                                                            objCopy = sharedDraftCopy4.copy(inputStream, fileAttachmentFile, AttachmentFile, (24 & 8) != 0 ? 209715200L : 0L, (24 & 16) != 0 ? 524288000L : 0L, function3, c11877);
                                                                            if (objCopy == obj4) {
                                                                                return obj4;
                                                                            }
                                                                            ?? r18 = SafeName;
                                                                            str10 = str9;
                                                                            i3 = i2;
                                                                            r4 = r18;
                                                                            r6 = AttachmentFile;
                                                                            AttachmentFile = AttachmentFile;
                                                                            r14 = r18;
                                                                            long jLongValue4 = ((Number) objCopy).longValue();
                                                                            CloseableKt.closeFinally(inputStream, null);
                                                                            if (i3 != 0) {
                                                                                options = new BitmapFactory.Options();
                                                                                options.inJustDecodeBounds = z2;
                                                                                fileInputStream = new FileInputStream((File) r6);
                                                                                BitmapFactory.decodeStream(fileInputStream, null, options);
                                                                                CloseableKt.closeFinally(fileInputStream, null);
                                                                                if (options.outWidth > 0) {
                                                                                }
                                                                                list2.remove((Object) r6);
                                                                                r6.delete();
                                                                                return new SingleOutcome.Failed(new AttachmentFailure(r14, AttachmentFailureReason.IO_ERROR));
                                                                            }
                                                                            if (i3 != 0) {
                                                                                z4 = z2;
                                                                            } else {
                                                                                z4 = z;
                                                                            }
                                                                            return new SingleOutcome.Copied(new SharedDraftAttachment(str10, r14, jLongValue4, z4));
                                                                        }
                                                                        SharedDraftImporter sharedDraftImporter6 = this;
                                                                        list2.remove((Object) AttachmentFile);
                                                                        AttachmentFile.delete();
                                                                        return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                    } catch (SharedDraftCopyException e5) {
                                                                        e = e5;
                                                                        r2 = r111;
                                                                    } catch (Exception unused5) {
                                                                        r2 = r111;
                                                                        if (AttachmentFile != 0) {
                                                                            list2.remove((Object) AttachmentFile);
                                                                            Boxing.boxBoolean(AttachmentFile.delete());
                                                                        }
                                                                        return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), AttachmentFailureReason.IO_ERROR));
                                                                    }
                                                                } else {
                                                                    r19 = r2;
                                                                }
                                                                if (str7 != null) {
                                                                    if (StringsKt.isBlank(str7)) {
                                                                        r5 = str7;
                                                                    } else {
                                                                        r5 = r3;
                                                                    }
                                                                    if (r5 != 0) {
                                                                        r0 = r5;
                                                                        i = 2;
                                                                        z = false;
                                                                    }
                                                                    if (r0 != 0) {
                                                                        r7 = r0;
                                                                    } else {
                                                                        r7 = r28;
                                                                    }
                                                                    if (longRef.element > 209715200) {
                                                                        return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r7), AttachmentFailureReason.TOO_LARGE));
                                                                    }
                                                                    singleton = MimeTypeMap.getSingleton();
                                                                    if (r0 != 0) {
                                                                        lowerCase = null;
                                                                    } else {
                                                                        lowerCase = null;
                                                                    }
                                                                    String[] strArr6 = new String[i];
                                                                    String str17 = str5;
                                                                    strArr6[z ? 1 : 0] = str17;
                                                                    strArr6[c] = str;
                                                                    it = CollectionsKt.listOfNotNull((Object[]) strArr6).iterator();
                                                                    while (true) {
                                                                        if (it.hasNext()) {
                                                                            c11872 = c11873;
                                                                            obj3 = null;
                                                                            break;
                                                                        }
                                                                        Object next5 = it.next();
                                                                        str11 = (String) next5;
                                                                        Iterator it7 = it;
                                                                        obj3 = next5;
                                                                        c11872 = c11873;
                                                                        if (!StringsKt.contains$default(str11, IOUtils.DIR_SEPARATOR_UNIX, z, i, (Object) null)) {
                                                                        }
                                                                        it = it7;
                                                                        c11873 = c11872;
                                                                    }
                                                                    mimeTypeFromExtension = (String) obj3;
                                                                    if (mimeTypeFromExtension == null) {
                                                                        if (lowerCase != null) {
                                                                            mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                                                                        } else {
                                                                            mimeTypeFromExtension = null;
                                                                        }
                                                                    }
                                                                    if (mimeTypeFromExtension == null) {
                                                                    }
                                                                    if (i2 == 0) {
                                                                    }
                                                                    if (mimeTypeFromExtension == null) {
                                                                        if (lowerCase == null) {
                                                                            if (i2 != 0) {
                                                                                lowerCase = "img";
                                                                            } else {
                                                                                lowerCase = "bin";
                                                                            }
                                                                        }
                                                                    } else if (lowerCase == null) {
                                                                        if (i2 != 0) {
                                                                            lowerCase = "img";
                                                                        } else {
                                                                            lowerCase = "bin";
                                                                        }
                                                                    }
                                                                    if (i2 != 0) {
                                                                        str8 = "image." + lowerCase;
                                                                    } else {
                                                                        str8 = "attachment." + lowerCase;
                                                                    }
                                                                    ?? r13 = Attachments.INSTANCE;
                                                                    r1 = r0;
                                                                    if (r0 == 0) {
                                                                        r1 = str8;
                                                                    }
                                                                    SafeName = r13.safeName(r1);
                                                                    str9 = UUID.randomUUID() + "." + lowerCase;
                                                                    AttachmentFile = this.store.attachmentFile(str9);
                                                                    if (AttachmentFile == 0) {
                                                                        return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                    }
                                                                    list2.add(AttachmentFile);
                                                                    fileAttachmentFile = this.store.attachmentFile(str9 + ".tmp");
                                                                    if (fileAttachmentFile == null) {
                                                                        SingleOutcome.Failed failed5 = new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                        list2.remove((Object) AttachmentFile);
                                                                        return failed5;
                                                                    }
                                                                    inputStreamOpenInputStream = r33.openInputStream(uri);
                                                                    if (inputStreamOpenInputStream != null) {
                                                                        inputStream = inputStreamOpenInputStream;
                                                                        SharedDraftCopy sharedDraftCopy5 = SharedDraftCopy.INSTANCE;
                                                                        Function0 function4 = new Function0() { // from class: com.wangzan101.mika.chat.SharedDraftImporter$$ExternalSyntheticLambda0
                                                                            @Override // kotlin.jvm.functions.Function0
                                                                            public final Object invoke() {
                                                                                return Long.valueOf(SharedDraftImporter.copyOne$lambda$16$lambda$15(fileAttachmentFile));
                                                                            }
                                                                        };
                                                                        C11871 c11878 = c11872;
                                                                        c11878.L$0 = list2;
                                                                        c11878.L$1 = AttachmentFile;
                                                                        c11878.L$2 = SafeName;
                                                                        c11878.L$3 = SafeName;
                                                                        c11878.L$4 = str9;
                                                                        c11878.L$5 = AttachmentFile;
                                                                        c11878.L$6 = inputStream;
                                                                        c11878.I$0 = i2;
                                                                        c11878.label = 1;
                                                                        z2 = true;
                                                                        obj4 = obj;
                                                                        objCopy = sharedDraftCopy5.copy(inputStream, fileAttachmentFile, AttachmentFile, (24 & 8) != 0 ? 209715200L : 0L, (24 & 16) != 0 ? 524288000L : 0L, function4, c11878);
                                                                        if (objCopy == obj4) {
                                                                            return obj4;
                                                                        }
                                                                        ?? r112 = SafeName;
                                                                        str10 = str9;
                                                                        i3 = i2;
                                                                        r4 = r112;
                                                                        r6 = AttachmentFile;
                                                                        AttachmentFile = AttachmentFile;
                                                                        r14 = r112;
                                                                        long jLongValue5 = ((Number) objCopy).longValue();
                                                                        CloseableKt.closeFinally(inputStream, null);
                                                                        if (i3 != 0) {
                                                                            options = new BitmapFactory.Options();
                                                                            options.inJustDecodeBounds = z2;
                                                                            fileInputStream = new FileInputStream((File) r6);
                                                                            BitmapFactory.decodeStream(fileInputStream, null, options);
                                                                            CloseableKt.closeFinally(fileInputStream, null);
                                                                            if (options.outWidth > 0) {
                                                                            }
                                                                            list2.remove((Object) r6);
                                                                            r6.delete();
                                                                            return new SingleOutcome.Failed(new AttachmentFailure(r14, AttachmentFailureReason.IO_ERROR));
                                                                        }
                                                                        if (i3 != 0) {
                                                                            z4 = z2;
                                                                        } else {
                                                                            z4 = z;
                                                                        }
                                                                        return new SingleOutcome.Copied(new SharedDraftAttachment(str10, r14, jLongValue5, z4));
                                                                    }
                                                                    SharedDraftImporter sharedDraftImporter7 = this;
                                                                    list2.remove((Object) AttachmentFile);
                                                                    AttachmentFile.delete();
                                                                    return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                }
                                                                if (lastPathSegment != null) {
                                                                    i = 2;
                                                                    strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(lastPathSegment, IOUtils.DIR_SEPARATOR_UNIX, (String) r3, 2, (Object) r3);
                                                                    if (strSubstringAfterLast$default2 != null) {
                                                                        z = false;
                                                                        z = false;
                                                                        zContains$default = StringsKt.contains$default((CharSequence) strSubstringAfterLast$default2, '.', false, 2, (Object) r3);
                                                                        r0 = strSubstringAfterLast$default2;
                                                                        if (!zContains$default) {
                                                                        }
                                                                        if (r0 != 0) {
                                                                            r7 = r0;
                                                                        } else {
                                                                            r7 = r28;
                                                                        }
                                                                        if (longRef.element > 209715200) {
                                                                            return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r7), AttachmentFailureReason.TOO_LARGE));
                                                                        }
                                                                        singleton = MimeTypeMap.getSingleton();
                                                                        if (r0 != 0) {
                                                                            lowerCase = null;
                                                                        } else {
                                                                            lowerCase = null;
                                                                        }
                                                                        String[] strArr7 = new String[i];
                                                                        String str18 = str5;
                                                                        strArr7[z ? 1 : 0] = str18;
                                                                        strArr7[c] = str;
                                                                        it = CollectionsKt.listOfNotNull((Object[]) strArr7).iterator();
                                                                        while (true) {
                                                                            if (it.hasNext()) {
                                                                                c11872 = c11873;
                                                                                obj3 = null;
                                                                                break;
                                                                            }
                                                                            Object next6 = it.next();
                                                                            str11 = (String) next6;
                                                                            Iterator it8 = it;
                                                                            obj3 = next6;
                                                                            c11872 = c11873;
                                                                            if (!StringsKt.contains$default(str11, IOUtils.DIR_SEPARATOR_UNIX, z, i, (Object) null)) {
                                                                            }
                                                                            it = it8;
                                                                            c11873 = c11872;
                                                                        }
                                                                        mimeTypeFromExtension = (String) obj3;
                                                                        if (mimeTypeFromExtension == null) {
                                                                            if (lowerCase != null) {
                                                                                mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                                                                            } else {
                                                                                mimeTypeFromExtension = null;
                                                                            }
                                                                        }
                                                                        if (mimeTypeFromExtension == null) {
                                                                        }
                                                                        if (i2 == 0) {
                                                                        }
                                                                        if (mimeTypeFromExtension == null) {
                                                                            if (lowerCase == null) {
                                                                                if (i2 != 0) {
                                                                                    lowerCase = "img";
                                                                                } else {
                                                                                    lowerCase = "bin";
                                                                                }
                                                                            }
                                                                        } else if (lowerCase == null) {
                                                                            if (i2 != 0) {
                                                                                lowerCase = "img";
                                                                            } else {
                                                                                lowerCase = "bin";
                                                                            }
                                                                        }
                                                                        if (i2 != 0) {
                                                                            str8 = "image." + lowerCase;
                                                                        } else {
                                                                            str8 = "attachment." + lowerCase;
                                                                        }
                                                                        ?? r113 = Attachments.INSTANCE;
                                                                        r1 = r0;
                                                                        if (r0 == 0) {
                                                                            r1 = str8;
                                                                        }
                                                                        SafeName = r113.safeName(r1);
                                                                        str9 = UUID.randomUUID() + "." + lowerCase;
                                                                        AttachmentFile = this.store.attachmentFile(str9);
                                                                        if (AttachmentFile == 0) {
                                                                            return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                        }
                                                                        list2.add(AttachmentFile);
                                                                        fileAttachmentFile = this.store.attachmentFile(str9 + ".tmp");
                                                                        if (fileAttachmentFile == null) {
                                                                            SingleOutcome.Failed failed6 = new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                            list2.remove((Object) AttachmentFile);
                                                                            return failed6;
                                                                        }
                                                                        inputStreamOpenInputStream = r33.openInputStream(uri);
                                                                        if (inputStreamOpenInputStream != null) {
                                                                            inputStream = inputStreamOpenInputStream;
                                                                            SharedDraftCopy sharedDraftCopy6 = SharedDraftCopy.INSTANCE;
                                                                            Function0 function5 = new Function0() { // from class: com.wangzan101.mika.chat.SharedDraftImporter$$ExternalSyntheticLambda0
                                                                                @Override // kotlin.jvm.functions.Function0
                                                                                public final Object invoke() {
                                                                                    return Long.valueOf(SharedDraftImporter.copyOne$lambda$16$lambda$15(fileAttachmentFile));
                                                                                }
                                                                            };
                                                                            C11871 c11879 = c11872;
                                                                            c11879.L$0 = list2;
                                                                            c11879.L$1 = AttachmentFile;
                                                                            c11879.L$2 = SafeName;
                                                                            c11879.L$3 = SafeName;
                                                                            c11879.L$4 = str9;
                                                                            c11879.L$5 = AttachmentFile;
                                                                            c11879.L$6 = inputStream;
                                                                            c11879.I$0 = i2;
                                                                            c11879.label = 1;
                                                                            z2 = true;
                                                                            obj4 = obj;
                                                                            objCopy = sharedDraftCopy6.copy(inputStream, fileAttachmentFile, AttachmentFile, (24 & 8) != 0 ? 209715200L : 0L, (24 & 16) != 0 ? 524288000L : 0L, function5, c11879);
                                                                            if (objCopy == obj4) {
                                                                                return obj4;
                                                                            }
                                                                            ?? r114 = SafeName;
                                                                            str10 = str9;
                                                                            i3 = i2;
                                                                            r4 = r114;
                                                                            r6 = AttachmentFile;
                                                                            AttachmentFile = AttachmentFile;
                                                                            r14 = r114;
                                                                            long jLongValue6 = ((Number) objCopy).longValue();
                                                                            CloseableKt.closeFinally(inputStream, null);
                                                                            if (i3 != 0) {
                                                                                options = new BitmapFactory.Options();
                                                                                options.inJustDecodeBounds = z2;
                                                                                fileInputStream = new FileInputStream((File) r6);
                                                                                BitmapFactory.decodeStream(fileInputStream, null, options);
                                                                                CloseableKt.closeFinally(fileInputStream, null);
                                                                                if (options.outWidth > 0) {
                                                                                }
                                                                                list2.remove((Object) r6);
                                                                                r6.delete();
                                                                                return new SingleOutcome.Failed(new AttachmentFailure(r14, AttachmentFailureReason.IO_ERROR));
                                                                            }
                                                                            if (i3 != 0) {
                                                                                z4 = z2;
                                                                            } else {
                                                                                z4 = z;
                                                                            }
                                                                            return new SingleOutcome.Copied(new SharedDraftAttachment(str10, r14, jLongValue6, z4));
                                                                        }
                                                                        SharedDraftImporter sharedDraftImporter8 = this;
                                                                        list2.remove((Object) AttachmentFile);
                                                                        AttachmentFile.delete();
                                                                        return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                    }
                                                                    r0 = r3;
                                                                    if (r0 != 0) {
                                                                        r7 = r0;
                                                                    } else {
                                                                        r7 = r28;
                                                                    }
                                                                    if (longRef.element > 209715200) {
                                                                        return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r7), AttachmentFailureReason.TOO_LARGE));
                                                                    }
                                                                    singleton = MimeTypeMap.getSingleton();
                                                                    if (r0 != 0) {
                                                                        lowerCase = null;
                                                                    } else {
                                                                        lowerCase = null;
                                                                    }
                                                                    String[] strArr8 = new String[i];
                                                                    String str19 = str5;
                                                                    strArr8[z ? 1 : 0] = str19;
                                                                    strArr8[c] = str;
                                                                    it = CollectionsKt.listOfNotNull((Object[]) strArr8).iterator();
                                                                    while (true) {
                                                                        if (it.hasNext()) {
                                                                            c11872 = c11873;
                                                                            obj3 = null;
                                                                            break;
                                                                        }
                                                                        Object next7 = it.next();
                                                                        str11 = (String) next7;
                                                                        Iterator it9 = it;
                                                                        obj3 = next7;
                                                                        c11872 = c11873;
                                                                        if (!StringsKt.contains$default(str11, IOUtils.DIR_SEPARATOR_UNIX, z, i, (Object) null)) {
                                                                        }
                                                                        it = it9;
                                                                        c11873 = c11872;
                                                                    }
                                                                    mimeTypeFromExtension = (String) obj3;
                                                                    if (mimeTypeFromExtension == null) {
                                                                        if (lowerCase != null) {
                                                                            mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                                                                        } else {
                                                                            mimeTypeFromExtension = null;
                                                                        }
                                                                    }
                                                                    if (mimeTypeFromExtension == null) {
                                                                    }
                                                                    if (i2 == 0) {
                                                                    }
                                                                    if (mimeTypeFromExtension == null) {
                                                                        if (lowerCase == null) {
                                                                            if (i2 != 0) {
                                                                                lowerCase = "img";
                                                                            } else {
                                                                                lowerCase = "bin";
                                                                            }
                                                                        }
                                                                    } else if (lowerCase == null) {
                                                                        if (i2 != 0) {
                                                                            lowerCase = "img";
                                                                        } else {
                                                                            lowerCase = "bin";
                                                                        }
                                                                    }
                                                                    if (i2 != 0) {
                                                                        str8 = "image." + lowerCase;
                                                                    } else {
                                                                        str8 = "attachment." + lowerCase;
                                                                    }
                                                                    ?? r115 = Attachments.INSTANCE;
                                                                    r1 = r0;
                                                                    if (r0 == 0) {
                                                                        r1 = str8;
                                                                    }
                                                                    SafeName = r115.safeName(r1);
                                                                    str9 = UUID.randomUUID() + "." + lowerCase;
                                                                    AttachmentFile = this.store.attachmentFile(str9);
                                                                    if (AttachmentFile == 0) {
                                                                        return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                    }
                                                                    list2.add(AttachmentFile);
                                                                    fileAttachmentFile = this.store.attachmentFile(str9 + ".tmp");
                                                                    if (fileAttachmentFile == null) {
                                                                        SingleOutcome.Failed failed7 = new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                        list2.remove((Object) AttachmentFile);
                                                                        return failed7;
                                                                    }
                                                                    inputStreamOpenInputStream = r33.openInputStream(uri);
                                                                    if (inputStreamOpenInputStream != null) {
                                                                        inputStream = inputStreamOpenInputStream;
                                                                        SharedDraftCopy sharedDraftCopy7 = SharedDraftCopy.INSTANCE;
                                                                        Function0 function6 = new Function0() { // from class: com.wangzan101.mika.chat.SharedDraftImporter$$ExternalSyntheticLambda0
                                                                            @Override // kotlin.jvm.functions.Function0
                                                                            public final Object invoke() {
                                                                                return Long.valueOf(SharedDraftImporter.copyOne$lambda$16$lambda$15(fileAttachmentFile));
                                                                            }
                                                                        };
                                                                        C11871 c118710 = c11872;
                                                                        c118710.L$0 = list2;
                                                                        c118710.L$1 = AttachmentFile;
                                                                        c118710.L$2 = SafeName;
                                                                        c118710.L$3 = SafeName;
                                                                        c118710.L$4 = str9;
                                                                        c118710.L$5 = AttachmentFile;
                                                                        c118710.L$6 = inputStream;
                                                                        c118710.I$0 = i2;
                                                                        c118710.label = 1;
                                                                        z2 = true;
                                                                        obj4 = obj;
                                                                        objCopy = sharedDraftCopy7.copy(inputStream, fileAttachmentFile, AttachmentFile, (24 & 8) != 0 ? 209715200L : 0L, (24 & 16) != 0 ? 524288000L : 0L, function6, c118710);
                                                                        if (objCopy == obj4) {
                                                                            return obj4;
                                                                        }
                                                                        ?? r116 = SafeName;
                                                                        str10 = str9;
                                                                        i3 = i2;
                                                                        r4 = r116;
                                                                        r6 = AttachmentFile;
                                                                        AttachmentFile = AttachmentFile;
                                                                        r14 = r116;
                                                                        long jLongValue7 = ((Number) objCopy).longValue();
                                                                        CloseableKt.closeFinally(inputStream, null);
                                                                        if (i3 != 0) {
                                                                            options = new BitmapFactory.Options();
                                                                            options.inJustDecodeBounds = z2;
                                                                            fileInputStream = new FileInputStream((File) r6);
                                                                            BitmapFactory.decodeStream(fileInputStream, null, options);
                                                                            CloseableKt.closeFinally(fileInputStream, null);
                                                                            if (options.outWidth > 0) {
                                                                            }
                                                                            list2.remove((Object) r6);
                                                                            r6.delete();
                                                                            return new SingleOutcome.Failed(new AttachmentFailure(r14, AttachmentFailureReason.IO_ERROR));
                                                                        }
                                                                        if (i3 != 0) {
                                                                            z4 = z2;
                                                                        } else {
                                                                            z4 = z;
                                                                        }
                                                                        return new SingleOutcome.Copied(new SharedDraftAttachment(str10, r14, jLongValue7, z4));
                                                                    }
                                                                    SharedDraftImporter sharedDraftImporter9 = this;
                                                                    list2.remove((Object) AttachmentFile);
                                                                    AttachmentFile.delete();
                                                                    return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                }
                                                                i = 2;
                                                                if (longRef.element > 209715200) {
                                                                    return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r7), AttachmentFailureReason.TOO_LARGE));
                                                                }
                                                                singleton = MimeTypeMap.getSingleton();
                                                                if (r0 != 0) {
                                                                    lowerCase = null;
                                                                } else {
                                                                    lowerCase = null;
                                                                }
                                                                String[] strArr9 = new String[i];
                                                                String str110 = str5;
                                                                strArr9[z ? 1 : 0] = str110;
                                                                strArr9[c] = str;
                                                                it = CollectionsKt.listOfNotNull((Object[]) strArr9).iterator();
                                                                while (true) {
                                                                    if (it.hasNext()) {
                                                                        c11872 = c11873;
                                                                        obj3 = null;
                                                                        break;
                                                                    }
                                                                    Object next8 = it.next();
                                                                    str11 = (String) next8;
                                                                    Iterator it10 = it;
                                                                    obj3 = next8;
                                                                    c11872 = c11873;
                                                                    if (!StringsKt.contains$default(str11, IOUtils.DIR_SEPARATOR_UNIX, z, i, (Object) null)) {
                                                                    }
                                                                    it = it10;
                                                                    c11873 = c11872;
                                                                }
                                                                mimeTypeFromExtension = (String) obj3;
                                                                if (mimeTypeFromExtension == null) {
                                                                    if (lowerCase != null) {
                                                                        mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                                                                    } else {
                                                                        mimeTypeFromExtension = null;
                                                                    }
                                                                }
                                                                if (mimeTypeFromExtension == null) {
                                                                }
                                                                if (i2 == 0) {
                                                                }
                                                                if (mimeTypeFromExtension == null) {
                                                                    if (lowerCase == null) {
                                                                        if (i2 != 0) {
                                                                            lowerCase = "img";
                                                                        } else {
                                                                            lowerCase = "bin";
                                                                        }
                                                                    }
                                                                } else if (lowerCase == null) {
                                                                    if (i2 != 0) {
                                                                        lowerCase = "img";
                                                                    } else {
                                                                        lowerCase = "bin";
                                                                    }
                                                                }
                                                                if (i2 != 0) {
                                                                    str8 = "image." + lowerCase;
                                                                } else {
                                                                    str8 = "attachment." + lowerCase;
                                                                }
                                                                ?? r117 = Attachments.INSTANCE;
                                                                r1 = r0;
                                                                if (r0 == 0) {
                                                                    r1 = str8;
                                                                }
                                                                SafeName = r117.safeName(r1);
                                                                str9 = UUID.randomUUID() + "." + lowerCase;
                                                                AttachmentFile = this.store.attachmentFile(str9);
                                                                if (AttachmentFile == 0) {
                                                                    return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                }
                                                                list2.add(AttachmentFile);
                                                                fileAttachmentFile = this.store.attachmentFile(str9 + ".tmp");
                                                                if (fileAttachmentFile == null) {
                                                                    SingleOutcome.Failed failed8 = new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                    list2.remove((Object) AttachmentFile);
                                                                    return failed8;
                                                                }
                                                                inputStreamOpenInputStream = r33.openInputStream(uri);
                                                                if (inputStreamOpenInputStream != null) {
                                                                    inputStream = inputStreamOpenInputStream;
                                                                    SharedDraftCopy sharedDraftCopy8 = SharedDraftCopy.INSTANCE;
                                                                    Function0 function7 = new Function0() { // from class: com.wangzan101.mika.chat.SharedDraftImporter$$ExternalSyntheticLambda0
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            return Long.valueOf(SharedDraftImporter.copyOne$lambda$16$lambda$15(fileAttachmentFile));
                                                                        }
                                                                    };
                                                                    C11871 c118711 = c11872;
                                                                    c118711.L$0 = list2;
                                                                    c118711.L$1 = AttachmentFile;
                                                                    c118711.L$2 = SafeName;
                                                                    c118711.L$3 = SafeName;
                                                                    c118711.L$4 = str9;
                                                                    c118711.L$5 = AttachmentFile;
                                                                    c118711.L$6 = inputStream;
                                                                    c118711.I$0 = i2;
                                                                    c118711.label = 1;
                                                                    z2 = true;
                                                                    obj4 = obj;
                                                                    objCopy = sharedDraftCopy8.copy(inputStream, fileAttachmentFile, AttachmentFile, (24 & 8) != 0 ? 209715200L : 0L, (24 & 16) != 0 ? 524288000L : 0L, function7, c118711);
                                                                    if (objCopy == obj4) {
                                                                        return obj4;
                                                                    }
                                                                    ?? r118 = SafeName;
                                                                    str10 = str9;
                                                                    i3 = i2;
                                                                    r4 = r118;
                                                                    r6 = AttachmentFile;
                                                                    AttachmentFile = AttachmentFile;
                                                                    r14 = r118;
                                                                    long jLongValue8 = ((Number) objCopy).longValue();
                                                                    CloseableKt.closeFinally(inputStream, null);
                                                                    if (i3 != 0) {
                                                                        options = new BitmapFactory.Options();
                                                                        options.inJustDecodeBounds = z2;
                                                                        fileInputStream = new FileInputStream((File) r6);
                                                                        BitmapFactory.decodeStream(fileInputStream, null, options);
                                                                        CloseableKt.closeFinally(fileInputStream, null);
                                                                        if (options.outWidth > 0) {
                                                                        }
                                                                        list2.remove((Object) r6);
                                                                        r6.delete();
                                                                        return new SingleOutcome.Failed(new AttachmentFailure(r14, AttachmentFailureReason.IO_ERROR));
                                                                    }
                                                                    if (i3 != 0) {
                                                                        z4 = z2;
                                                                    } else {
                                                                        z4 = z;
                                                                    }
                                                                    return new SingleOutcome.Copied(new SharedDraftAttachment(str10, r14, jLongValue8, z4));
                                                                }
                                                                SharedDraftImporter sharedDraftImporter10 = this;
                                                                list2.remove((Object) AttachmentFile);
                                                                AttachmentFile.delete();
                                                                return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                            } catch (SharedDraftCopyException e6) {
                                                                e = e6;
                                                                r2 = r7;
                                                            } catch (Exception unused6) {
                                                                r2 = r7;
                                                            }
                                                        } catch (SharedDraftCopyException e7) {
                                                            e = e7;
                                                            obj2 = null;
                                                            r2 = r7;
                                                            AttachmentFile = obj2;
                                                        } catch (Exception unused7) {
                                                            obj2 = null;
                                                            r2 = r7;
                                                            AttachmentFile = obj2;
                                                            if (AttachmentFile != 0) {
                                                                list2.remove((Object) AttachmentFile);
                                                                Boxing.boxBoolean(AttachmentFile.delete());
                                                            }
                                                            return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), AttachmentFailureReason.IO_ERROR));
                                                        }
                                                        if (cursorQuery != null) {
                                                            cursor = cursorQuery;
                                                            cursor2 = cursor;
                                                            if (cursor2.moveToFirst()) {
                                                                columnIndex = cursor2.getColumnIndex("_display_name");
                                                                columnIndex2 = cursor2.getColumnIndex("_size");
                                                                if (columnIndex >= 0) {
                                                                    objectRef2 = objectRef;
                                                                    objectRef2.element = cursor2.getString(columnIndex);
                                                                } else {
                                                                    objectRef2 = objectRef;
                                                                }
                                                                if (columnIndex2 >= 0) {
                                                                    if (!cursor2.isNull(columnIndex2)) {
                                                                        longRef = longRef;
                                                                        longRef.element = cursor2.getLong(columnIndex2);
                                                                    }
                                                                }
                                                                Unit unit4 = Unit.INSTANCE;
                                                                z3 = false;
                                                                CloseableKt.closeFinally(cursor, null);
                                                                unit = Unit.INSTANCE;
                                                            } else {
                                                                objectRef2 = objectRef;
                                                            }
                                                            longRef = longRef;
                                                            Unit unit5 = Unit.INSTANCE;
                                                            z3 = false;
                                                            CloseableKt.closeFinally(cursor, null);
                                                            unit = Unit.INSTANCE;
                                                        } else {
                                                            objectRef2 = objectRef;
                                                            longRef = longRef;
                                                            z3 = false;
                                                            unit = null;
                                                        }
                                                        Result.m9749constructorimpl(unit);
                                                        r3 = z3;
                                                        r28 = r28;
                                                        r33 = r32;
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                        try {
                                                            Result.Companion companion4 = Result.INSTANCE;
                                                            Result.m9749constructorimpl(ResultKt.createFailure(th));
                                                            r3 = r3;
                                                            r28 = r28;
                                                            r33 = r32;
                                                            str7 = (String) objectRef2.element;
                                                            if (str7 != null) {
                                                                if (StringsKt.isBlank(str7)) {
                                                                    r5 = str7;
                                                                } else {
                                                                    r5 = r3;
                                                                }
                                                                if (r5 != 0) {
                                                                    r0 = r5;
                                                                    i = 2;
                                                                    z = false;
                                                                }
                                                                if (r0 != 0) {
                                                                    r7 = r0;
                                                                } else {
                                                                    r7 = r28;
                                                                }
                                                                if (longRef.element > 209715200) {
                                                                    return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r7), AttachmentFailureReason.TOO_LARGE));
                                                                }
                                                                singleton = MimeTypeMap.getSingleton();
                                                                if (r0 != 0) {
                                                                    lowerCase = null;
                                                                } else {
                                                                    lowerCase = null;
                                                                }
                                                                String[] strArr10 = new String[i];
                                                                String str111 = str5;
                                                                strArr10[z ? 1 : 0] = str111;
                                                                strArr10[c] = str;
                                                                it = CollectionsKt.listOfNotNull((Object[]) strArr10).iterator();
                                                                while (true) {
                                                                    if (it.hasNext()) {
                                                                        c11872 = c11873;
                                                                        obj3 = null;
                                                                        break;
                                                                    }
                                                                    Object next9 = it.next();
                                                                    str11 = (String) next9;
                                                                    Iterator it11 = it;
                                                                    obj3 = next9;
                                                                    c11872 = c11873;
                                                                    if (!StringsKt.contains$default(str11, IOUtils.DIR_SEPARATOR_UNIX, z, i, (Object) null)) {
                                                                    }
                                                                    it = it11;
                                                                    c11873 = c11872;
                                                                }
                                                                mimeTypeFromExtension = (String) obj3;
                                                                if (mimeTypeFromExtension == null) {
                                                                    if (lowerCase != null) {
                                                                        mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                                                                    } else {
                                                                        mimeTypeFromExtension = null;
                                                                    }
                                                                }
                                                                if (mimeTypeFromExtension == null) {
                                                                }
                                                                if (i2 == 0) {
                                                                }
                                                                if (mimeTypeFromExtension == null) {
                                                                    if (lowerCase == null) {
                                                                        if (i2 != 0) {
                                                                            lowerCase = "img";
                                                                        } else {
                                                                            lowerCase = "bin";
                                                                        }
                                                                    }
                                                                } else if (lowerCase == null) {
                                                                    if (i2 != 0) {
                                                                        lowerCase = "img";
                                                                    } else {
                                                                        lowerCase = "bin";
                                                                    }
                                                                }
                                                                if (i2 != 0) {
                                                                    str8 = "image." + lowerCase;
                                                                } else {
                                                                    str8 = "attachment." + lowerCase;
                                                                }
                                                                ?? r119 = Attachments.INSTANCE;
                                                                r1 = r0;
                                                                if (r0 == 0) {
                                                                    r1 = str8;
                                                                }
                                                                SafeName = r119.safeName(r1);
                                                                str9 = UUID.randomUUID() + "." + lowerCase;
                                                                AttachmentFile = this.store.attachmentFile(str9);
                                                                if (AttachmentFile == 0) {
                                                                    return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                }
                                                                list2.add(AttachmentFile);
                                                                fileAttachmentFile = this.store.attachmentFile(str9 + ".tmp");
                                                                if (fileAttachmentFile == null) {
                                                                    SingleOutcome.Failed failed9 = new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                    list2.remove((Object) AttachmentFile);
                                                                    return failed9;
                                                                }
                                                                inputStreamOpenInputStream = r33.openInputStream(uri);
                                                                if (inputStreamOpenInputStream != null) {
                                                                    inputStream = inputStreamOpenInputStream;
                                                                    SharedDraftCopy sharedDraftCopy9 = SharedDraftCopy.INSTANCE;
                                                                    Function0 function8 = new Function0() { // from class: com.wangzan101.mika.chat.SharedDraftImporter$$ExternalSyntheticLambda0
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            return Long.valueOf(SharedDraftImporter.copyOne$lambda$16$lambda$15(fileAttachmentFile));
                                                                        }
                                                                    };
                                                                    C11871 c118712 = c11872;
                                                                    c118712.L$0 = list2;
                                                                    c118712.L$1 = AttachmentFile;
                                                                    c118712.L$2 = SafeName;
                                                                    c118712.L$3 = SafeName;
                                                                    c118712.L$4 = str9;
                                                                    c118712.L$5 = AttachmentFile;
                                                                    c118712.L$6 = inputStream;
                                                                    c118712.I$0 = i2;
                                                                    c118712.label = 1;
                                                                    z2 = true;
                                                                    obj4 = obj;
                                                                    objCopy = sharedDraftCopy9.copy(inputStream, fileAttachmentFile, AttachmentFile, (24 & 8) != 0 ? 209715200L : 0L, (24 & 16) != 0 ? 524288000L : 0L, function8, c118712);
                                                                    if (objCopy == obj4) {
                                                                        return obj4;
                                                                    }
                                                                    ?? r1110 = SafeName;
                                                                    str10 = str9;
                                                                    i3 = i2;
                                                                    r4 = r1110;
                                                                    r6 = AttachmentFile;
                                                                    AttachmentFile = AttachmentFile;
                                                                    r14 = r1110;
                                                                    long jLongValue9 = ((Number) objCopy).longValue();
                                                                    CloseableKt.closeFinally(inputStream, null);
                                                                    if (i3 != 0) {
                                                                        options = new BitmapFactory.Options();
                                                                        options.inJustDecodeBounds = z2;
                                                                        fileInputStream = new FileInputStream((File) r6);
                                                                        BitmapFactory.decodeStream(fileInputStream, null, options);
                                                                        CloseableKt.closeFinally(fileInputStream, null);
                                                                        if (options.outWidth > 0) {
                                                                        }
                                                                        list2.remove((Object) r6);
                                                                        r6.delete();
                                                                        return new SingleOutcome.Failed(new AttachmentFailure(r14, AttachmentFailureReason.IO_ERROR));
                                                                    }
                                                                    if (i3 != 0) {
                                                                        z4 = z2;
                                                                    } else {
                                                                        z4 = z;
                                                                    }
                                                                    return new SingleOutcome.Copied(new SharedDraftAttachment(str10, r14, jLongValue9, z4));
                                                                }
                                                                SharedDraftImporter sharedDraftImporter11 = this;
                                                                list2.remove((Object) AttachmentFile);
                                                                AttachmentFile.delete();
                                                                return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                if (AttachmentFile != 0) {
                                                                    list2.remove((Object) AttachmentFile);
                                                                    Boxing.boxBoolean(AttachmentFile.delete());
                                                                }
                                                                return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), e.getReason()));
                                                            }
                                                            lastPathSegment = uri.getLastPathSegment();
                                                            if (lastPathSegment != null) {
                                                                i = 2;
                                                                strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(lastPathSegment, IOUtils.DIR_SEPARATOR_UNIX, (String) r3, 2, (Object) r3);
                                                                if (strSubstringAfterLast$default2 != null) {
                                                                    z = false;
                                                                    z = false;
                                                                    zContains$default = StringsKt.contains$default((CharSequence) strSubstringAfterLast$default2, '.', false, 2, (Object) r3);
                                                                    r0 = strSubstringAfterLast$default2;
                                                                    if (!zContains$default) {
                                                                    }
                                                                    if (r0 != 0) {
                                                                        r7 = r0;
                                                                    } else {
                                                                        r7 = r28;
                                                                    }
                                                                    if (longRef.element > 209715200) {
                                                                        return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r7), AttachmentFailureReason.TOO_LARGE));
                                                                    }
                                                                    singleton = MimeTypeMap.getSingleton();
                                                                    if (r0 != 0) {
                                                                        lowerCase = null;
                                                                    } else {
                                                                        lowerCase = null;
                                                                    }
                                                                    String[] strArr11 = new String[i];
                                                                    String str112 = str5;
                                                                    strArr11[z ? 1 : 0] = str112;
                                                                    strArr11[c] = str;
                                                                    it = CollectionsKt.listOfNotNull((Object[]) strArr11).iterator();
                                                                    while (true) {
                                                                        if (it.hasNext()) {
                                                                            c11872 = c11873;
                                                                            obj3 = null;
                                                                            break;
                                                                        }
                                                                        Object next10 = it.next();
                                                                        str11 = (String) next10;
                                                                        Iterator it12 = it;
                                                                        obj3 = next10;
                                                                        c11872 = c11873;
                                                                        if (!StringsKt.contains$default(str11, IOUtils.DIR_SEPARATOR_UNIX, z, i, (Object) null)) {
                                                                        }
                                                                        it = it12;
                                                                        c11873 = c11872;
                                                                    }
                                                                    mimeTypeFromExtension = (String) obj3;
                                                                    if (mimeTypeFromExtension == null) {
                                                                        if (lowerCase != null) {
                                                                            mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                                                                        } else {
                                                                            mimeTypeFromExtension = null;
                                                                        }
                                                                    }
                                                                    if (mimeTypeFromExtension == null) {
                                                                    }
                                                                    if (i2 == 0) {
                                                                    }
                                                                    if (mimeTypeFromExtension == null) {
                                                                        if (lowerCase == null) {
                                                                            if (i2 != 0) {
                                                                                lowerCase = "img";
                                                                            } else {
                                                                                lowerCase = "bin";
                                                                            }
                                                                        }
                                                                    } else if (lowerCase == null) {
                                                                        if (i2 != 0) {
                                                                            lowerCase = "img";
                                                                        } else {
                                                                            lowerCase = "bin";
                                                                        }
                                                                    }
                                                                    if (i2 != 0) {
                                                                        str8 = "image." + lowerCase;
                                                                    } else {
                                                                        str8 = "attachment." + lowerCase;
                                                                    }
                                                                    ?? r1111 = Attachments.INSTANCE;
                                                                    r1 = r0;
                                                                    if (r0 == 0) {
                                                                        r1 = str8;
                                                                    }
                                                                    SafeName = r1111.safeName(r1);
                                                                    str9 = UUID.randomUUID() + "." + lowerCase;
                                                                    AttachmentFile = this.store.attachmentFile(str9);
                                                                    if (AttachmentFile == 0) {
                                                                        return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                    }
                                                                    list2.add(AttachmentFile);
                                                                    fileAttachmentFile = this.store.attachmentFile(str9 + ".tmp");
                                                                    if (fileAttachmentFile == null) {
                                                                        SingleOutcome.Failed failed10 = new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                        list2.remove((Object) AttachmentFile);
                                                                        return failed10;
                                                                    }
                                                                    inputStreamOpenInputStream = r33.openInputStream(uri);
                                                                    if (inputStreamOpenInputStream != null) {
                                                                        inputStream = inputStreamOpenInputStream;
                                                                        SharedDraftCopy sharedDraftCopy10 = SharedDraftCopy.INSTANCE;
                                                                        Function0 function9 = new Function0() { // from class: com.wangzan101.mika.chat.SharedDraftImporter$$ExternalSyntheticLambda0
                                                                            @Override // kotlin.jvm.functions.Function0
                                                                            public final Object invoke() {
                                                                                return Long.valueOf(SharedDraftImporter.copyOne$lambda$16$lambda$15(fileAttachmentFile));
                                                                            }
                                                                        };
                                                                        C11871 c118713 = c11872;
                                                                        c118713.L$0 = list2;
                                                                        c118713.L$1 = AttachmentFile;
                                                                        c118713.L$2 = SafeName;
                                                                        c118713.L$3 = SafeName;
                                                                        c118713.L$4 = str9;
                                                                        c118713.L$5 = AttachmentFile;
                                                                        c118713.L$6 = inputStream;
                                                                        c118713.I$0 = i2;
                                                                        c118713.label = 1;
                                                                        z2 = true;
                                                                        obj4 = obj;
                                                                        objCopy = sharedDraftCopy10.copy(inputStream, fileAttachmentFile, AttachmentFile, (24 & 8) != 0 ? 209715200L : 0L, (24 & 16) != 0 ? 524288000L : 0L, function9, c118713);
                                                                        if (objCopy == obj4) {
                                                                            return obj4;
                                                                        }
                                                                        ?? r1112 = SafeName;
                                                                        str10 = str9;
                                                                        i3 = i2;
                                                                        r4 = r1112;
                                                                        r6 = AttachmentFile;
                                                                        AttachmentFile = AttachmentFile;
                                                                        r14 = r1112;
                                                                        long jLongValue10 = ((Number) objCopy).longValue();
                                                                        CloseableKt.closeFinally(inputStream, null);
                                                                        if (i3 != 0) {
                                                                            options = new BitmapFactory.Options();
                                                                            options.inJustDecodeBounds = z2;
                                                                            fileInputStream = new FileInputStream((File) r6);
                                                                            BitmapFactory.decodeStream(fileInputStream, null, options);
                                                                            CloseableKt.closeFinally(fileInputStream, null);
                                                                            if (options.outWidth > 0) {
                                                                            }
                                                                            list2.remove((Object) r6);
                                                                            r6.delete();
                                                                            return new SingleOutcome.Failed(new AttachmentFailure(r14, AttachmentFailureReason.IO_ERROR));
                                                                        }
                                                                        if (i3 != 0) {
                                                                            z4 = z2;
                                                                        } else {
                                                                            z4 = z;
                                                                        }
                                                                        return new SingleOutcome.Copied(new SharedDraftAttachment(str10, r14, jLongValue10, z4));
                                                                    }
                                                                    SharedDraftImporter sharedDraftImporter12 = this;
                                                                    list2.remove((Object) AttachmentFile);
                                                                    AttachmentFile.delete();
                                                                    return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                    if (AttachmentFile != 0) {
                                                                        list2.remove((Object) AttachmentFile);
                                                                        Boxing.boxBoolean(AttachmentFile.delete());
                                                                    }
                                                                    return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), e.getReason()));
                                                                }
                                                                r0 = r3;
                                                                if (r0 != 0) {
                                                                    r7 = r0;
                                                                } else {
                                                                    r7 = r28;
                                                                }
                                                                if (longRef.element > 209715200) {
                                                                    return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r7), AttachmentFailureReason.TOO_LARGE));
                                                                }
                                                                singleton = MimeTypeMap.getSingleton();
                                                                if (r0 != 0) {
                                                                    lowerCase = null;
                                                                } else {
                                                                    lowerCase = null;
                                                                }
                                                                String[] strArr12 = new String[i];
                                                                String str113 = str5;
                                                                strArr12[z ? 1 : 0] = str113;
                                                                strArr12[c] = str;
                                                                it = CollectionsKt.listOfNotNull((Object[]) strArr12).iterator();
                                                                while (true) {
                                                                    if (it.hasNext()) {
                                                                        c11872 = c11873;
                                                                        obj3 = null;
                                                                        break;
                                                                    }
                                                                    Object next11 = it.next();
                                                                    str11 = (String) next11;
                                                                    Iterator it13 = it;
                                                                    obj3 = next11;
                                                                    c11872 = c11873;
                                                                    if (!StringsKt.contains$default(str11, IOUtils.DIR_SEPARATOR_UNIX, z, i, (Object) null)) {
                                                                    }
                                                                    it = it13;
                                                                    c11873 = c11872;
                                                                }
                                                                mimeTypeFromExtension = (String) obj3;
                                                                if (mimeTypeFromExtension == null) {
                                                                    if (lowerCase != null) {
                                                                        mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                                                                    } else {
                                                                        mimeTypeFromExtension = null;
                                                                    }
                                                                }
                                                                if (mimeTypeFromExtension == null) {
                                                                }
                                                                if (i2 == 0) {
                                                                }
                                                                if (mimeTypeFromExtension == null) {
                                                                    if (lowerCase == null) {
                                                                        if (i2 != 0) {
                                                                            lowerCase = "img";
                                                                        } else {
                                                                            lowerCase = "bin";
                                                                        }
                                                                    }
                                                                } else if (lowerCase == null) {
                                                                    if (i2 != 0) {
                                                                        lowerCase = "img";
                                                                    } else {
                                                                        lowerCase = "bin";
                                                                    }
                                                                }
                                                                if (i2 != 0) {
                                                                    str8 = "image." + lowerCase;
                                                                } else {
                                                                    str8 = "attachment." + lowerCase;
                                                                }
                                                                ?? r1113 = Attachments.INSTANCE;
                                                                r1 = r0;
                                                                if (r0 == 0) {
                                                                    r1 = str8;
                                                                }
                                                                SafeName = r1113.safeName(r1);
                                                                str9 = UUID.randomUUID() + "." + lowerCase;
                                                                AttachmentFile = this.store.attachmentFile(str9);
                                                                if (AttachmentFile == 0) {
                                                                    return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                }
                                                                list2.add(AttachmentFile);
                                                                fileAttachmentFile = this.store.attachmentFile(str9 + ".tmp");
                                                                if (fileAttachmentFile == null) {
                                                                    SingleOutcome.Failed failed11 = new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                    list2.remove((Object) AttachmentFile);
                                                                    return failed11;
                                                                }
                                                                inputStreamOpenInputStream = r33.openInputStream(uri);
                                                                if (inputStreamOpenInputStream != null) {
                                                                    inputStream = inputStreamOpenInputStream;
                                                                    SharedDraftCopy sharedDraftCopy11 = SharedDraftCopy.INSTANCE;
                                                                    Function0 function10 = new Function0() { // from class: com.wangzan101.mika.chat.SharedDraftImporter$$ExternalSyntheticLambda0
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            return Long.valueOf(SharedDraftImporter.copyOne$lambda$16$lambda$15(fileAttachmentFile));
                                                                        }
                                                                    };
                                                                    C11871 c118714 = c11872;
                                                                    c118714.L$0 = list2;
                                                                    c118714.L$1 = AttachmentFile;
                                                                    c118714.L$2 = SafeName;
                                                                    c118714.L$3 = SafeName;
                                                                    c118714.L$4 = str9;
                                                                    c118714.L$5 = AttachmentFile;
                                                                    c118714.L$6 = inputStream;
                                                                    c118714.I$0 = i2;
                                                                    c118714.label = 1;
                                                                    z2 = true;
                                                                    obj4 = obj;
                                                                    objCopy = sharedDraftCopy11.copy(inputStream, fileAttachmentFile, AttachmentFile, (24 & 8) != 0 ? 209715200L : 0L, (24 & 16) != 0 ? 524288000L : 0L, function10, c118714);
                                                                    if (objCopy == obj4) {
                                                                        return obj4;
                                                                    }
                                                                    ?? r1114 = SafeName;
                                                                    str10 = str9;
                                                                    i3 = i2;
                                                                    r4 = r1114;
                                                                    r6 = AttachmentFile;
                                                                    AttachmentFile = AttachmentFile;
                                                                    r14 = r1114;
                                                                    long jLongValue11 = ((Number) objCopy).longValue();
                                                                    CloseableKt.closeFinally(inputStream, null);
                                                                    if (i3 != 0) {
                                                                        options = new BitmapFactory.Options();
                                                                        options.inJustDecodeBounds = z2;
                                                                        fileInputStream = new FileInputStream((File) r6);
                                                                        BitmapFactory.decodeStream(fileInputStream, null, options);
                                                                        CloseableKt.closeFinally(fileInputStream, null);
                                                                        if (options.outWidth > 0) {
                                                                        }
                                                                        list2.remove((Object) r6);
                                                                        r6.delete();
                                                                        return new SingleOutcome.Failed(new AttachmentFailure(r14, AttachmentFailureReason.IO_ERROR));
                                                                    }
                                                                    if (i3 != 0) {
                                                                        z4 = z2;
                                                                    } else {
                                                                        z4 = z;
                                                                    }
                                                                    return new SingleOutcome.Copied(new SharedDraftAttachment(str10, r14, jLongValue11, z4));
                                                                }
                                                                SharedDraftImporter sharedDraftImporter13 = this;
                                                                list2.remove((Object) AttachmentFile);
                                                                AttachmentFile.delete();
                                                                return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                if (AttachmentFile != 0) {
                                                                    list2.remove((Object) AttachmentFile);
                                                                    Boxing.boxBoolean(AttachmentFile.delete());
                                                                }
                                                                return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), e.getReason()));
                                                            }
                                                            i = 2;
                                                            z = false;
                                                            r0 = r3;
                                                            if (r0 != 0) {
                                                                r7 = r0;
                                                            } else {
                                                                r7 = r28;
                                                            }
                                                            if (longRef.element > 209715200) {
                                                                return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r7), AttachmentFailureReason.TOO_LARGE));
                                                            }
                                                            singleton = MimeTypeMap.getSingleton();
                                                            if (r0 != 0) {
                                                                lowerCase = null;
                                                            } else {
                                                                lowerCase = null;
                                                            }
                                                            String[] strArr13 = new String[i];
                                                            String str114 = str5;
                                                            strArr13[z ? 1 : 0] = str114;
                                                            strArr13[c] = str;
                                                            it = CollectionsKt.listOfNotNull((Object[]) strArr13).iterator();
                                                            while (true) {
                                                                if (it.hasNext()) {
                                                                    c11872 = c11873;
                                                                    obj3 = null;
                                                                    break;
                                                                }
                                                                Object next12 = it.next();
                                                                str11 = (String) next12;
                                                                Iterator it14 = it;
                                                                obj3 = next12;
                                                                c11872 = c11873;
                                                                if (!StringsKt.contains$default(str11, IOUtils.DIR_SEPARATOR_UNIX, z, i, (Object) null)) {
                                                                }
                                                                it = it14;
                                                                c11873 = c11872;
                                                            }
                                                            mimeTypeFromExtension = (String) obj3;
                                                            if (mimeTypeFromExtension == null) {
                                                                if (lowerCase != null) {
                                                                    mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
                                                                } else {
                                                                    mimeTypeFromExtension = null;
                                                                }
                                                            }
                                                            if (mimeTypeFromExtension == null) {
                                                            }
                                                            if (i2 == 0) {
                                                            }
                                                            if (mimeTypeFromExtension == null) {
                                                                if (lowerCase == null) {
                                                                    if (i2 != 0) {
                                                                        lowerCase = "img";
                                                                    } else {
                                                                        lowerCase = "bin";
                                                                    }
                                                                }
                                                            } else if (lowerCase == null) {
                                                                if (i2 != 0) {
                                                                    lowerCase = "img";
                                                                } else {
                                                                    lowerCase = "bin";
                                                                }
                                                            }
                                                            if (i2 != 0) {
                                                                str8 = "image." + lowerCase;
                                                            } else {
                                                                str8 = "attachment." + lowerCase;
                                                            }
                                                            ?? r1115 = Attachments.INSTANCE;
                                                            r1 = r0;
                                                            if (r0 == 0) {
                                                                r1 = str8;
                                                            }
                                                            SafeName = r1115.safeName(r1);
                                                            str9 = UUID.randomUUID() + "." + lowerCase;
                                                            AttachmentFile = this.store.attachmentFile(str9);
                                                            if (AttachmentFile == 0) {
                                                                return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                            }
                                                            list2.add(AttachmentFile);
                                                            fileAttachmentFile = this.store.attachmentFile(str9 + ".tmp");
                                                            if (fileAttachmentFile == null) {
                                                                SingleOutcome.Failed failed12 = new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                                list2.remove((Object) AttachmentFile);
                                                                return failed12;
                                                            }
                                                            inputStreamOpenInputStream = r33.openInputStream(uri);
                                                            if (inputStreamOpenInputStream != null) {
                                                                inputStream = inputStreamOpenInputStream;
                                                                SharedDraftCopy sharedDraftCopy12 = SharedDraftCopy.INSTANCE;
                                                                Function0 function11 = new Function0() { // from class: com.wangzan101.mika.chat.SharedDraftImporter$$ExternalSyntheticLambda0
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        return Long.valueOf(SharedDraftImporter.copyOne$lambda$16$lambda$15(fileAttachmentFile));
                                                                    }
                                                                };
                                                                C11871 c118715 = c11872;
                                                                c118715.L$0 = list2;
                                                                c118715.L$1 = AttachmentFile;
                                                                c118715.L$2 = SafeName;
                                                                c118715.L$3 = SafeName;
                                                                c118715.L$4 = str9;
                                                                c118715.L$5 = AttachmentFile;
                                                                c118715.L$6 = inputStream;
                                                                c118715.I$0 = i2;
                                                                c118715.label = 1;
                                                                z2 = true;
                                                                obj4 = obj;
                                                                objCopy = sharedDraftCopy12.copy(inputStream, fileAttachmentFile, AttachmentFile, (24 & 8) != 0 ? 209715200L : 0L, (24 & 16) != 0 ? 524288000L : 0L, function11, c118715);
                                                                if (objCopy == obj4) {
                                                                    return obj4;
                                                                }
                                                                ?? r1116 = SafeName;
                                                                str10 = str9;
                                                                i3 = i2;
                                                                r4 = r1116;
                                                                r6 = AttachmentFile;
                                                                AttachmentFile = AttachmentFile;
                                                                r14 = r1116;
                                                                long jLongValue12 = ((Number) objCopy).longValue();
                                                                CloseableKt.closeFinally(inputStream, null);
                                                                if (i3 != 0) {
                                                                    options = new BitmapFactory.Options();
                                                                    options.inJustDecodeBounds = z2;
                                                                    fileInputStream = new FileInputStream((File) r6);
                                                                    BitmapFactory.decodeStream(fileInputStream, null, options);
                                                                    CloseableKt.closeFinally(fileInputStream, null);
                                                                    if (options.outWidth > 0) {
                                                                    }
                                                                    list2.remove((Object) r6);
                                                                    r6.delete();
                                                                    return new SingleOutcome.Failed(new AttachmentFailure(r14, AttachmentFailureReason.IO_ERROR));
                                                                }
                                                                if (i3 != 0) {
                                                                    z4 = z2;
                                                                } else {
                                                                    z4 = z;
                                                                }
                                                                return new SingleOutcome.Copied(new SharedDraftAttachment(str10, r14, jLongValue12, z4));
                                                            }
                                                            SharedDraftImporter sharedDraftImporter14 = this;
                                                            list2.remove((Object) AttachmentFile);
                                                            AttachmentFile.delete();
                                                            return new SingleOutcome.Failed(new AttachmentFailure(SafeName, AttachmentFailureReason.IO_ERROR));
                                                        } catch (SharedDraftCopyException e8) {
                                                            e = e8;
                                                            AttachmentFile = r3;
                                                            r27 = r28;
                                                            r2 = r27;
                                                            if (AttachmentFile != 0) {
                                                                list2.remove((Object) AttachmentFile);
                                                                Boxing.boxBoolean(AttachmentFile.delete());
                                                            }
                                                            return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), e.getReason()));
                                                        } catch (Exception unused8) {
                                                            AttachmentFile = r3;
                                                            r26 = r28;
                                                            r2 = r26;
                                                            if (AttachmentFile != 0) {
                                                                list2.remove((Object) AttachmentFile);
                                                                Boxing.boxBoolean(AttachmentFile.delete());
                                                            }
                                                            return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), AttachmentFailureReason.IO_ERROR));
                                                        }
                                                        if (AttachmentFile != 0) {
                                                            list2.remove((Object) AttachmentFile);
                                                            Boxing.boxBoolean(AttachmentFile.delete());
                                                        }
                                                        return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), e.getReason()));
                                                    }
                                                    cursorQuery = contentResolver.query(r3, strArr, null, null, null);
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    objectRef2 = objectRef;
                                                    longRef = longRef;
                                                    r3 = 0;
                                                }
                                                strArr[1] = "_size";
                                                r28 = r110;
                                                str6 = "toLowerCase(...)";
                                                r3 = uri;
                                                str4 = "";
                                                objectRef2 = null;
                                                str5 = str3;
                                                longRef = null;
                                                r32 = contentResolver;
                                                obj = coroutine_suspended;
                                                c = 1;
                                            } catch (Throwable th15) {
                                                th = th15;
                                                str4 = "";
                                                r3 = 0;
                                                r32 = contentResolver;
                                                obj = coroutine_suspended;
                                                c = 1;
                                                r28 = r110;
                                                str5 = str3;
                                                str6 = "toLowerCase(...)";
                                                objectRef2 = objectRef;
                                            }
                                            Result.Companion companion5 = Result.INSTANCE;
                                            SharedDraftImporter sharedDraftImporter15 = this;
                                            String[] strArr14 = new String[2];
                                            strArr14[0] = "_display_name";
                                        } catch (Throwable th16) {
                                            th = th16;
                                            str4 = "";
                                            r3 = 0;
                                            r32 = contentResolver;
                                            obj = coroutine_suspended;
                                            r28 = r110;
                                            str5 = str3;
                                            str6 = "toLowerCase(...)";
                                            objectRef2 = objectRef;
                                            c = 1;
                                        }
                                        objectRef = new Ref.ObjectRef();
                                        str3 = str2;
                                        longRef = new Ref.LongRef();
                                        longRef.element = -1L;
                                        str7 = (String) objectRef2.element;
                                        lastPathSegment = uri.getLastPathSegment();
                                        z = false;
                                        r0 = r3;
                                        if (r0 != 0) {
                                            r7 = r0;
                                        } else {
                                            r7 = r28;
                                        }
                                    } catch (SharedDraftCopyException e9) {
                                        e = e9;
                                        r27 = r110;
                                    } catch (Exception unused9) {
                                        r26 = r110;
                                    }
                                    str2 = null;
                                    r110 = r19;
                                }
                            } catch (SharedDraftCopyException e10) {
                                e = e10;
                            } catch (Exception unused10) {
                                if (AttachmentFile != 0) {
                                    list2.remove((Object) AttachmentFile);
                                    Boxing.boxBoolean(AttachmentFile.delete());
                                }
                                return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), AttachmentFailureReason.IO_ERROR));
                            }
                        }
                        obj2 = null;
                        try {
                            SafeName = r2;
                            try {
                                return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(SafeName), AttachmentFailureReason.IO_ERROR));
                            } catch (SharedDraftCopyException e11) {
                                e = e11;
                                r2 = SafeName;
                                AttachmentFile = obj2;
                                if (AttachmentFile != 0) {
                                    list2.remove((Object) AttachmentFile);
                                    Boxing.boxBoolean(AttachmentFile.delete());
                                }
                                return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), e.getReason()));
                            } catch (Exception unused11) {
                                r2 = SafeName;
                                AttachmentFile = obj2;
                                if (AttachmentFile != 0) {
                                    list2.remove((Object) AttachmentFile);
                                    Boxing.boxBoolean(AttachmentFile.delete());
                                }
                                return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), AttachmentFailureReason.IO_ERROR));
                            }
                        } catch (SharedDraftCopyException e12) {
                            e = e12;
                            SafeName = r2;
                        } catch (Exception unused12) {
                            SafeName = r2;
                        }
                    } catch (SharedDraftCopyException e13) {
                        e = e13;
                    } catch (Exception unused13) {
                    }
                } catch (CancellationException e14) {
                    throw e14;
                }
            } catch (SharedDraftCopyException e15) {
                e = e15;
            } catch (Exception unused14) {
            }
            if (AttachmentFile != 0) {
                list2.remove((Object) AttachmentFile);
                Boxing.boxBoolean(AttachmentFile.delete());
            }
            return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), e.getReason()));
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i3 = c11873.I$0;
        inputStream = (Closeable) c11873.L$6;
        File file = (File) c11873.L$5;
        String str20 = (String) c11873.L$4;
        String str21 = (String) c11873.L$3;
        String str22 = (String) c11873.L$2;
        File file2 = (File) c11873.L$1;
        List<File> list4 = (List) c11873.L$0;
        try {
            ResultKt.throwOnFailure(objCopy);
            str10 = str20;
            r14 = str21;
            r4 = str22;
            AttachmentFile = file2;
            list2 = list4;
            z = false;
            z2 = true;
            r6 = file;
            try {
                long jLongValue13 = ((Number) objCopy).longValue();
                try {
                    CloseableKt.closeFinally(inputStream, null);
                    if (i3 != 0) {
                        options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = z2;
                        fileInputStream = new FileInputStream((File) r6);
                        try {
                            BitmapFactory.decodeStream(fileInputStream, null, options);
                            CloseableKt.closeFinally(fileInputStream, null);
                            if (options.outWidth > 0 || options.outHeight <= 0) {
                                list2.remove((Object) r6);
                                r6.delete();
                                return new SingleOutcome.Failed(new AttachmentFailure(r14, AttachmentFailureReason.IO_ERROR));
                            }
                        } catch (Throwable th17) {
                            try {
                                throw th17;
                            } catch (Throwable th18) {
                                CloseableKt.closeFinally(fileInputStream, th17);
                                throw th18;
                            }
                        }
                    }
                    if (i3 != 0) {
                        z4 = z2;
                    } else {
                        z4 = z;
                    }
                    return new SingleOutcome.Copied(new SharedDraftAttachment(str10, r14, jLongValue13, z4));
                } catch (SharedDraftCopyException e16) {
                    e = e16;
                    r2 = r4;
                } catch (Exception unused15) {
                    r2 = r4;
                    if (AttachmentFile != 0) {
                        list2.remove((Object) AttachmentFile);
                        Boxing.boxBoolean(AttachmentFile.delete());
                    }
                    return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), AttachmentFailureReason.IO_ERROR));
                }
            } catch (Throwable th19) {
                th = th19;
                r9 = r4;
                AttachmentFile = AttachmentFile;
                try {
                    throw th;
                } catch (Throwable th20) {
                    try {
                        CloseableKt.closeFinally(inputStream, th);
                        throw th20;
                    } catch (SharedDraftCopyException e17) {
                        e = e17;
                        r2 = r9;
                    } catch (Exception unused16) {
                        r2 = r9;
                        if (AttachmentFile != 0) {
                            list2.remove((Object) AttachmentFile);
                            Boxing.boxBoolean(AttachmentFile.delete());
                        }
                        return new SingleOutcome.Failed(new AttachmentFailure(Attachments.INSTANCE.safeName(r2), AttachmentFailureReason.IO_ERROR));
                    }
                }
            }
        } catch (Throwable th21) {
            th = th21;
            AttachmentFile = file2;
            list2 = list4;
            r9 = str22;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long copyOne$lambda$16$lambda$15(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            return parentFile.getUsableSpace();
        }
        return 0L;
    }

    /* JADX INFO: compiled from: SharedDraftImporter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/chat/SharedDraftImporter$Companion;", "", "<init>", "()V", "EXTENSION", "Lkotlin/text/Regex;", "getEXTENSION", "()Lkotlin/text/Regex;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getEXTENSION() {
            return SharedDraftImporter.EXTENSION;
        }
    }
}
