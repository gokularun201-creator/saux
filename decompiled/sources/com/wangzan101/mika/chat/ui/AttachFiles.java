package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import com.wangzan101.mika.cap.sandbox.Attachments;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.chat.AttachFilesProvider;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.core.cap.web.WebLimitsKt;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.viewer.FileViewer;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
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
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: AttachSources.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u0086@¢\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\rJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\nJ4\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\n2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f0\u0016H\u0082@¢\u0006\u0002\u0010\u0018J&\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u001cJ&\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/chat/ui/AttachFiles;", "", "<init>", "()V", "describe", "", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "context", "Landroid/content/Context;", "uris", "", "(Landroid/content/Context;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newCameraUri", "Landroid/net/Uri;", "discardCamera", "", "uri", "relative", "path", "copyToViewing", "name", "copyTo", "Lkotlin/Function1;", "Ljava/io/File;", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openSent", "", TerminalActivity.EXTRA_CONVERSATION, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openPending", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AttachFiles {
    public static final int $stable = 0;
    public static final AttachFiles INSTANCE = new AttachFiles();

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.AttachFiles$copyToViewing$1, reason: invalid class name */
    /* JADX INFO: compiled from: AttachSources.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.AttachFiles", f = "AttachSources.kt", i = {0}, l = {90}, m = "copyToViewing", n = {"context"}, s = {"L$0"})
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
            return AttachFiles.this.copyToViewing(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.AttachFiles$openPending$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AttachSources.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.AttachFiles", f = "AttachSources.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {TarConstants.PREFIXLEN_XSTAR, DrawerStylesKt.MENU_OUT_MS}, m = "openPending", n = {"context", "uri", "name", "parsed", "context", "uri", "name"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    static final class C11911 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C11911(Continuation<? super C11911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AttachFiles.this.openPending(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.AttachFiles$openSent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AttachSources.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.AttachFiles", f = "AttachSources.kt", i = {0, 0}, l = {112}, m = "openSent", n = {"context", "name"}, s = {"L$0", "L$1"})
    static final class C11921 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11921(Continuation<? super C11921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AttachFiles.this.openSent(null, null, null, this);
        }
    }

    private AttachFiles() {
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.AttachFiles$describe$2, reason: invalid class name */
    /* JADX INFO: compiled from: AttachSources.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.AttachFiles$describe$2", f = "AttachSources.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends PendingAttachment>>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ List<String> $uris;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<String> list, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$uris = list;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$uris, this.$context, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends PendingAttachment>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<PendingAttachment>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<PendingAttachment>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:45:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:47:0x00af  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String string;
            String lastPathSegment;
            String str;
            Unit unit;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<String> list = this.$uris;
            Context context = this.$context;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (String str2 : list) {
                Uri uri = Uri.parse(str2);
                long j = 0;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name", "_size"}, null, null, null);
                    if (cursorQuery != null) {
                        Cursor cursor = cursorQuery;
                        try {
                            Cursor cursor2 = cursor;
                            if (cursor2.moveToFirst()) {
                                string = cursor2.getString(0);
                                try {
                                    if (!cursor2.isNull(1)) {
                                        j = cursor2.getLong(1);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(cursor, th);
                                        throw th2;
                                    }
                                }
                            } else {
                                string = null;
                            }
                            Unit unit2 = Unit.INSTANCE;
                            try {
                                CloseableKt.closeFinally(cursor, null);
                                unit = Unit.INSTANCE;
                            } catch (Throwable th3) {
                                th = th3;
                                Result.Companion companion2 = Result.INSTANCE;
                                Result.m9749constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            string = null;
                        }
                    } else {
                        unit = null;
                        string = null;
                    }
                    Result.m9749constructorimpl(unit);
                } catch (Throwable th5) {
                    th = th5;
                    string = null;
                }
                String str3 = string;
                long j2 = j;
                if (str3 == null) {
                    lastPathSegment = uri.getLastPathSegment();
                    if (lastPathSegment == null) {
                        lastPathSegment = "attachment";
                    }
                    str = lastPathSegment;
                } else {
                    String str4 = StringsKt.isBlank(str3) ? null : str3;
                    if (str4 == null) {
                        lastPathSegment = uri.getLastPathSegment();
                        if (lastPathSegment == null) {
                            lastPathSegment = "attachment";
                        }
                        str = lastPathSegment;
                    } else {
                        str = str4;
                    }
                }
                arrayList.add(new PendingAttachment(str2, str, j2, false, null, null, 56, null));
            }
            return arrayList;
        }
    }

    public final Object describe(Context context, List<String> list, Continuation<? super List<PendingAttachment>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(list, context, null), continuation);
    }

    public final Uri newCameraUri(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(context.getCacheDir(), "attach/camera");
        file.mkdirs();
        long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.lastModified() < jCurrentTimeMillis) {
                    arrayList.add(file2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
        String str = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.ROOT).format(new Date());
        File file3 = new File(file, "IMG_" + str + ".jpg");
        int i = 2;
        while (file3.exists()) {
            file3 = new File(file, "IMG_" + str + "_" + i + ".jpg");
            i++;
        }
        AttachFilesProvider.Companion companion = AttachFilesProvider.INSTANCE;
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        Uri uriForFile = FileProvider.getUriForFile(context, companion.authority(packageName), file3);
        Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
        return uriForFile;
    }

    public final void discardCamera(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return;
        }
        File file = new File(context.getCacheDir(), "attach/camera/" + lastPathSegment);
        if (!Intrinsics.areEqual(file.getName(), lastPathSegment)) {
            file = null;
        }
        if (file != null) {
            file.delete();
        }
    }

    public final String relative(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String strRemovePrefix = StringsKt.removePrefix(path, (CharSequence) WebLimitsKt.WORKSPACE_PREFIX);
        if (Intrinsics.areEqual(strRemovePrefix, path) || strRemovePrefix.length() <= 0) {
            return null;
        }
        return strRemovePrefix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object copyToViewing(Context context, String str, Function1<? super File, Unit> function1, Continuation<? super Uri> continuation) {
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
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            String strSafeName = Attachments.INSTANCE.safeName(str);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AttachFiles$copyToViewing$file$1 attachFiles$copyToViewing$file$1 = new AttachFiles$copyToViewing$file$1(context, strSafeName, function1, null);
            anonymousClass1.L$0 = context;
            anonymousClass1.label = 1;
            objWithContext = BuildersKt.withContext(io2, attachFiles$copyToViewing$file$1, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = (Context) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        File file = (File) objWithContext;
        if (file == null) {
            return null;
        }
        AttachFilesProvider.Companion companion = AttachFilesProvider.INSTANCE;
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return FileProvider.getUriForFile(context, companion.authority(packageName), file);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object openSent(final Context context, final String str, String str2, Continuation<? super Boolean> continuation) {
        C11921 c11921;
        String str3;
        if (continuation instanceof C11921) {
            c11921 = (C11921) continuation;
            if ((c11921.label & Integer.MIN_VALUE) != 0) {
                c11921.label -= Integer.MIN_VALUE;
            } else {
                c11921 = new C11921(continuation);
            }
        } else {
            c11921 = new C11921(continuation);
        }
        Object objCopyToViewing = c11921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11921.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCopyToViewing);
            final String strRelative = relative(str2);
            if (strRelative == null) {
                return Boxing.boxBoolean(false);
            }
            String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(str2, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
            Function1<? super File, Unit> function1 = new Function1() { // from class: com.wangzan101.mika.chat.ui.AttachFiles$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AttachFiles.openSent$lambda$7(context, str, strRelative, (File) obj);
                }
            };
            c11921.L$0 = context;
            c11921.L$1 = strSubstringAfterLast$default;
            c11921.label = 1;
            objCopyToViewing = copyToViewing(context, strSubstringAfterLast$default, function1, c11921);
            if (objCopyToViewing == coroutine_suspended) {
                return coroutine_suspended;
            }
            str3 = strSubstringAfterLast$default;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c11921.L$1;
            context = (Context) c11921.L$0;
            ResultKt.throwOnFailure(objCopyToViewing);
        }
        Uri uri = (Uri) objCopyToViewing;
        if (uri == null) {
            return Boxing.boxBoolean(false);
        }
        FileViewer.INSTANCE.open(context, uri, str3);
        return Boxing.boxBoolean(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openSent$lambda$7(Context context, String str, String str2, File out) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        SandboxDirs sandboxDirs = new SandboxDirs(context);
        GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(sandboxDirs.getGate(), sandboxDirs.workspace(WorkspaceResolver.INSTANCE.resolveFor(context, str)), str2, null, 4, null);
        try {
            GatedFile gatedFile = gatedFileOpenRead$default;
            FileOutputStream fileOutputStream = new FileOutputStream(out);
            try {
                ByteStreamsKt.copyTo$default(gatedFile.input(), fileOutputStream, 0, 2, null);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(gatedFileOpenRead$default, th3);
                throw th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:75:0x016b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0170  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object openPending(final Context context, String str, String str2, Continuation<? super Boolean> continuation) {
        C11911 c11911;
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        String str3;
        Context context2;
        Uri uri;
        Object objM9749constructorimpl3;
        Uri uri2;
        if (continuation instanceof C11911) {
            c11911 = (C11911) continuation;
            if ((c11911.label & Integer.MIN_VALUE) != 0) {
                c11911.label -= Integer.MIN_VALUE;
            } else {
                c11911 = new C11911(continuation);
            }
        } else {
            c11911 = new C11911(continuation);
        }
        Object objCopyToViewing = c11911.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11911.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCopyToViewing);
            try {
                Result.Companion companion = Result.INSTANCE;
                AttachFiles attachFiles = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Uri.parse(str));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            final Uri uri3 = (Uri) objM9749constructorimpl;
            if (uri3 != null) {
                String scheme = uri3.getScheme();
                if (scheme == null || StringsKt.isBlank(scheme)) {
                    uri3 = null;
                }
                if (uri3 != null) {
                    if (Intrinsics.areEqual(uri3.getScheme(), "content")) {
                        String authority = uri3.getAuthority();
                        AttachFilesProvider.Companion companion3 = AttachFilesProvider.INSTANCE;
                        String packageName = context.getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                        if (Intrinsics.areEqual(authority, companion3.authority(packageName))) {
                            CoroutineDispatcher io2 = Dispatchers.getIO();
                            AttachFiles$openPending$viewUri$readable$1 attachFiles$openPending$viewUri$readable$1 = new AttachFiles$openPending$viewUri$readable$1(context, uri3, null);
                            c11911.L$0 = context;
                            c11911.L$1 = str;
                            c11911.L$2 = str2;
                            c11911.L$3 = uri3;
                            c11911.label = 1;
                            Object objWithContext = BuildersKt.withContext(io2, attachFiles$openPending$viewUri$readable$1, c11911);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            context2 = context;
                            uri = uri3;
                            objCopyToViewing = objWithContext;
                            if (!((Boolean) objCopyToViewing).booleanValue()) {
                                return Boxing.boxBoolean(false);
                            }
                        }
                    }
                    try {
                        Result.Companion companion4 = Result.INSTANCE;
                        AttachFiles attachFiles2 = this;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(context.getContentResolver().getType(uri3));
                    } catch (Throwable th2) {
                        Result.Companion companion5 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                        objM9749constructorimpl2 = null;
                    }
                    String str4 = (String) objM9749constructorimpl2;
                    String extensionFromMimeType = str4 != null ? MimeTypeMap.getSingleton().getExtensionFromMimeType(str4) : null;
                    String str5 = (StringsKt.contains$default((CharSequence) str2, '.', false, 2, (Object) null) || (str3 = extensionFromMimeType) == null || StringsKt.isBlank(str3)) ? str2 : str2 + "." + extensionFromMimeType;
                    Function1<? super File, Unit> function1 = new Function1() { // from class: com.wangzan101.mika.chat.ui.AttachFiles$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AttachFiles.openPending$lambda$14(context, uri3, (File) obj);
                        }
                    };
                    c11911.L$0 = context;
                    c11911.L$1 = str;
                    c11911.L$2 = str2;
                    c11911.label = 2;
                    objCopyToViewing = copyToViewing(context, str5, function1, c11911);
                    if (objCopyToViewing == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    uri2 = (Uri) objCopyToViewing;
                    if (uri2 == null) {
                        return Boxing.boxBoolean(false);
                    }
                    context2 = context;
                    uri = uri2;
                }
            }
            return Boxing.boxBoolean(false);
        }
        if (i == 1) {
            uri = (Uri) c11911.L$3;
            str2 = (String) c11911.L$2;
            str = (String) c11911.L$1;
            context2 = (Context) c11911.L$0;
            ResultKt.throwOnFailure(objCopyToViewing);
            if (!((Boolean) objCopyToViewing).booleanValue()) {
                return Boxing.boxBoolean(false);
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c11911.L$2;
            str = (String) c11911.L$1;
            context = (Context) c11911.L$0;
            ResultKt.throwOnFailure(objCopyToViewing);
            uri2 = (Uri) objCopyToViewing;
            if (uri2 == null) {
                return Boxing.boxBoolean(false);
            }
            context2 = context;
            uri = uri2;
        }
        try {
            Result.Companion companion6 = Result.INSTANCE;
            AttachFiles attachFiles3 = this;
            FileViewer.INSTANCE.open(context2, uri, str2);
            objM9749constructorimpl3 = Result.m9749constructorimpl(Boxing.boxBoolean(true));
        } catch (Throwable th3) {
            Result.Companion companion7 = Result.INSTANCE;
            objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl3);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w("AttachFiles", "openPending failed uri=" + str, thM9752exceptionOrNullimpl);
        }
        return Result.m9755isFailureimpl(objM9749constructorimpl3) ? Boxing.boxBoolean(false) : objM9749constructorimpl3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openPending$lambda$14(Context context, Uri uri, File out) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            throw new IllegalStateException(("Cannot open " + uri).toString());
        }
        InputStream inputStream = inputStreamOpenInputStream;
        try {
            InputStream inputStream2 = inputStream;
            FileOutputStream fileOutputStream = new FileOutputStream(out);
            try {
                ByteStreamsKt.copyTo$default(inputStream2, fileOutputStream, 0, 2, null);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(inputStream, null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(inputStream, th3);
                throw th4;
            }
        }
    }
}
