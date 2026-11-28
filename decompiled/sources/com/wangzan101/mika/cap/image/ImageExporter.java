package com.wangzan101.mika.cap.image;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import com.wangzan101.mika.core.cap.image.SavedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ImageExporter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/cap/image/ImageExporter;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "save", "Lcom/wangzan101/mika/core/cap/image/SavedImage;", "bytes", "", "mime", "", "name", "([BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanPending", "", "displayName", "resolver", "Landroid/content/ContentResolver;", "uri", "Landroid/net/Uri;", "extensionOf", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageExporter {

    @Deprecated
    public static final String DIRECTORY = "Pictures/Mika";
    private final Context context;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public ImageExporter(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.image.ImageExporter$save$2, reason: invalid class name */
    /* JADX INFO: compiled from: ImageExporter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/image/SavedImage;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.image.ImageExporter$save$2", f = "ImageExporter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SavedImage>, Object> {
        final /* synthetic */ byte[] $bytes;
        final /* synthetic */ String $mime;
        final /* synthetic */ String $name;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, byte[] bArr, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$name = str;
            this.$mime = str2;
            this.$bytes = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = ImageExporter.this.new AnonymousClass2(this.$name, this.$mime, this.$bytes, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SavedImage> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ContentResolver contentResolver = ImageExporter.this.context.getContentResolver();
                if (StringsKt.substringAfterLast(this.$name, '.', "").length() == 0) {
                    str = this.$name + "." + ImageExporter.this.extensionOf(this.$mime);
                } else {
                    str = this.$name;
                }
                ContentValues contentValues = new ContentValues();
                String str2 = this.$mime;
                contentValues.put("_display_name", str);
                contentValues.put("relative_path", "Pictures/Mika/");
                contentValues.put("mime_type", str2);
                contentValues.put("is_pending", Boxing.boxInt(1));
                Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                if (uriInsert == null) {
                    throw new IllegalStateException("MediaStore insert failed");
                }
                try {
                    OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                    if (outputStreamOpenOutputStream != null) {
                        OutputStream outputStream = outputStreamOpenOutputStream;
                        try {
                            OutputStream outputStream2 = outputStream;
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.$bytes);
                            try {
                                ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
                                byte[] bArr = new byte[65536];
                                while (true) {
                                    JobKt.ensureActive(get$context());
                                    int i = byteArrayInputStream2.read(bArr);
                                    if (i < 0) {
                                        break;
                                    }
                                    outputStream2.write(bArr, 0, i);
                                    try {
                                        throw th;
                                    } catch (Throwable th) {
                                        CloseableKt.closeFinally(outputStream, th);
                                        throw th;
                                    }
                                }
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(byteArrayInputStream, null);
                                Unit unit2 = Unit.INSTANCE;
                                CloseableKt.closeFinally(outputStream, null);
                                ContentValues contentValues2 = new ContentValues();
                                contentValues2.put("is_pending", Boxing.boxInt(0));
                                Unit unit3 = Unit.INSTANCE;
                                contentResolver.update(uriInsert, contentValues2, null, null);
                                ImageExporter imageExporter = ImageExporter.this;
                                Intrinsics.checkNotNull(contentResolver);
                                String strDisplayName = imageExporter.displayName(contentResolver, uriInsert);
                                if (strDisplayName != null) {
                                    str = strDisplayName;
                                }
                                String str3 = "Pictures/Mika/" + str;
                                String string = uriInsert.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                return new SavedImage(str3, string, this.$bytes.length);
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    CloseableKt.closeFinally(byteArrayInputStream, th2);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    throw new IllegalStateException("MediaStore openOutputStream failed");
                } catch (Throwable th5) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Result.m9749constructorimpl(Boxing.boxInt(contentResolver.delete(uriInsert, null, null)));
                    } catch (Throwable th6) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th6));
                    }
                    throw th5;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object save(byte[] bArr, String str, String str2, Continuation<? super SavedImage> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str2, str, bArr, null), continuation);
    }

    public final void cleanPending() throws IOException {
        List listEmptyList;
        ContentResolver contentResolver = this.context.getContentResolver();
        Bundle bundle = new Bundle();
        bundle.putString("android:query-arg-sql-selection", "is_pending = 1 AND relative_path LIKE ? AND owner_package_name = ?");
        bundle.putStringArray("android:query-arg-sql-selection-args", new String[]{"Pictures/Mika/%", this.context.getPackageName()});
        bundle.putInt("android:query-arg-match-pending", 1);
        Cursor cursorQuery = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, bundle, null);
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
                ImageExporter imageExporter = this;
                Result.m9749constructorimpl(Integer.valueOf(contentResolver.delete(ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, jLongValue), null, null)));
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String displayName(ContentResolver resolver, Uri uri) throws IOException {
        Cursor cursorQuery = resolver.query(uri, new String[]{"_display_name"}, null, null, null);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x003e A[ORIG_RETURN, RETURN] */
    public final String extensionOf(String mime) {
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

    /* JADX INFO: compiled from: ImageExporter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/image/ImageExporter$Companion;", "", "<init>", "()V", "DIRECTORY", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
