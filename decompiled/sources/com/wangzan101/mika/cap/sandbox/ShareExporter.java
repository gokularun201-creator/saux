package com.wangzan101.mika.cap.sandbox;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.core.cap.sandbox.ShareRules;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.SandboxError;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: ShareExporter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/ShareExporter;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "export", "Lcom/wangzan101/mika/chat/SharedFile;", "file", "Lcom/wangzan101/mika/core/workspace/GatedFile;", "requestedName", "", "(Lcom/wangzan101/mika/core/workspace/GatedFile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyOut", "input", "Ljava/io/InputStream;", "name", "(Ljava/io/InputStream;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanPending", "", "displayName", "uri", "Landroid/net/Uri;", "mimeOf", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareExporter {
    public static final int $stable = 8;
    private final Context context;

    public ShareExporter(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.ShareExporter$export$2, reason: invalid class name */
    /* JADX INFO: compiled from: ShareExporter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/chat/SharedFile;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.ShareExporter$export$2", f = "ShareExporter.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SharedFile>, Object> {
        final /* synthetic */ GatedFile $file;
        final /* synthetic */ String $requestedName;
        int label;
        final /* synthetic */ ShareExporter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, GatedFile gatedFile, ShareExporter shareExporter, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$requestedName = str;
            this.$file = gatedFile;
            this.this$0 = shareExporter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$requestedName, this.$file, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SharedFile> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws FileTooLarge, NoSuchAlgorithmException, IOException, SandboxError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!ShareRules.INSTANCE.plainName(this.$requestedName)) {
                    throw new SandboxError("invalid_arguments", "name: must be a plain file name", true);
                }
                String strFitName$default = ShareRules.fitName$default(ShareRules.INSTANCE, this.$requestedName, 0, 0, 6, null);
                if (ShareRules.INSTANCE.refusedType(strFitName$default) || ShareRules.INSTANCE.refusedType(this.$file.getName())) {
                    throw new SandboxError("share_refused_type", "App installation packages cannot be shared.", false);
                }
                if (this.$file.getSize() <= ShareRules.MAX_BYTES) {
                    this.label = 1;
                    obj = this.this$0.copyOut(this.$file.input(), strFitName$default, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    throw new FileTooLarge(this.$file.getSize());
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

    public final Object export(GatedFile gatedFile, String str, Continuation<? super SharedFile> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, gatedFile, this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object copyOut(InputStream inputStream, String str, Continuation<? super SharedFile> continuation) throws NoSuchAlgorithmException, IOException {
        Throwable th;
        ContentResolver contentResolver = this.context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/Saux/");
        String strMimeOf = mimeOf(str);
        if (strMimeOf != null) {
            contentValues.put("mime_type", strMimeOf);
        }
        contentValues.put("is_pending", Boxing.boxInt(1));
        Uri uriInsert = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            throw new IllegalStateException("MediaStore insert failed");
        }
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        try {
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
            Intrinsics.checkNotNull(outputStreamOpenOutputStream);
            OutputStream outputStream = outputStreamOpenOutputStream;
            try {
                OutputStream outputStream2 = outputStream;
                byte[] bArr = new byte[65536];
                long j = 0;
                while (true) {
                    JobKt.ensureActive(continuation.get$context());
                    int i = inputStream.read(bArr);
                    if (i >= 0) {
                        OutputStream outputStream3 = outputStream;
                        j += (long) i;
                        if (j > ShareRules.MAX_BYTES) {
                            throw new FileTooLarge(j);
                        }
                        try {
                            outputStream2.write(bArr, 0, i);
                            messageDigest.update(bArr, 0, i);
                            outputStream = outputStream3;
                        } catch (Throwable th2) {
                            th = th2;
                            outputStream = outputStream3;
                        }
                        th = th2;
                        outputStream = outputStream3;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(outputStream, th);
                            throw th3;
                        }
                    }
                    OutputStream outputStream4 = outputStream;
                    try {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(outputStream, null);
                        JobKt.ensureActive(continuation.get$context());
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("is_pending", Boxing.boxInt(0));
                        Unit unit2 = Unit.INSTANCE;
                        contentResolver.update(uriInsert, contentValues2, null, null);
                        String strDisplayName = displayName(uriInsert);
                        String str2 = strDisplayName == null ? str : strDisplayName;
                        String str3 = "Download/Mika/" + str2;
                        String string = uriInsert.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        byte[] bArrDigest = messageDigest.digest();
                        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                        return new SharedFile(str2, j, str3, string, ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.cap.sandbox.ShareExporter$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ShareExporter.copyOut$lambda$5(((Byte) obj).byteValue());
                            }
                        }, 30, (Object) null));
                    } catch (Throwable th4) {
                        th = th4;
                        outputStream = outputStream4;
                        th = th;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m9749constructorimpl(Boxing.boxInt(contentResolver.delete(uriInsert, null, null)));
                throw th6;
            } catch (Throwable th7) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th7));
                throw th6;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence copyOut$lambda$5(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void cleanPending() throws IOException {
        List listEmptyList;
        ContentResolver contentResolver = this.context.getContentResolver();
        Bundle bundle = new Bundle();
        bundle.putString("android:query-arg-sql-selection", "is_pending = 1 AND relative_path LIKE ? AND owner_package_name = ?");
        bundle.putStringArray("android:query-arg-sql-selection-args", new String[]{Environment.DIRECTORY_DOWNLOADS + "/Mika/%", this.context.getPackageName()});
        bundle.putInt("android:query-arg-match-pending", 1);
        Cursor cursorQuery = contentResolver.query(MediaStore.Downloads.EXTERNAL_CONTENT_URI, new String[]{"_id"}, bundle, null);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                List listCreateListBuilder = CollectionsKt.createListBuilder();
                while (cursor2.moveToNext()) {
                    listCreateListBuilder.add(Long.valueOf(cursor2.getLong(0)));
                }
                listEmptyList = CollectionsKt.build(listCreateListBuilder);
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Iterator it = listEmptyList.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            try {
                Result.Companion companion = Result.INSTANCE;
                ShareExporter shareExporter = this;
                Result.m9749constructorimpl(Integer.valueOf(contentResolver.delete(ContentUris.withAppendedId(MediaStore.Downloads.EXTERNAL_CONTENT_URI, jLongValue), null, null)));
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
        }
    }

    private final String displayName(Uri uri) throws IOException {
        Cursor cursorQuery = this.context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            String string = cursor2.moveToFirst() ? cursor2.getString(0) : null;
            CloseableKt.closeFinally(cursor, null);
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursor, th);
                throw th2;
            }
        }
    }

    private final String mimeOf(String name) {
        String lowerCase = StringsKt.substringAfterLast(name, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() <= 0) {
            lowerCase = null;
        }
        if (lowerCase != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
        }
        return null;
    }
}
