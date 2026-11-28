package com.wangzan101.mika.cap.audio;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import com.wangzan101.mika.core.model.SavedAudio;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;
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

/* JADX INFO: compiled from: AudioExporter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/cap/audio/AudioExporter;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "save", "Lcom/wangzan101/mika/core/model/SavedAudio;", "bytes", "", "mime", "", "name", "([BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanPending", "", "displayName", "resolver", "Landroid/content/ContentResolver;", "uri", "Landroid/net/Uri;", "extensionOf", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioExporter {

    @Deprecated
    public static final String DIRECTORY = "Music/Mika";
    private final Context context;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.audio.AudioExporter$save$2, reason: invalid class name */
    /* JADX INFO: compiled from: AudioExporter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/SavedAudio;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.audio.AudioExporter$save$2", f = "AudioExporter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SavedAudio>, Object> {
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
            AnonymousClass2 anonymousClass2 = AudioExporter.this.new AnonymousClass2(this.$name, this.$mime, this.$bytes, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SavedAudio> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ContentResolver contentResolver = AudioExporter.this.context.getContentResolver();
                if (StringsKt.substringAfterLast(this.$name, '.', "").length() == 0) {
                    str = this.$name + "." + AudioExporter.this.extensionOf(this.$mime);
                } else {
                    str = this.$name;
                }
                ContentValues contentValues = new ContentValues();
                String str2 = this.$mime;
                contentValues.put("_display_name", str);
                contentValues.put("relative_path", "Music/Mika/");
                contentValues.put("mime_type", str2);
                contentValues.put("is_pending", Boxing.boxInt(1));
                Uri uriInsert = contentResolver.insert(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, contentValues);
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
                                AudioExporter audioExporter = AudioExporter.this;
                                Intrinsics.checkNotNull(contentResolver);
                                String strDisplayName = audioExporter.displayName(contentResolver, uriInsert);
                                if (strDisplayName != null) {
                                    str = strDisplayName;
                                }
                                String str3 = "Music/Mika/" + str;
                                String string = uriInsert.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                return new SavedAudio(str3, string, this.$bytes.length);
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

    public AudioExporter(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Object save(byte[] bArr, String str, String str2, Continuation<? super SavedAudio> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str2, str, bArr, null), continuation);
    }

    public final void cleanPending() throws IOException {
        List listEmptyList;
        ContentResolver contentResolver = this.context.getContentResolver();
        Bundle bundle = new Bundle();
        bundle.putString("android:query-arg-sql-selection", "is_pending = 1 AND relative_path LIKE ? AND owner_package_name = ?");
        bundle.putStringArray("android:query-arg-sql-selection-args", new String[]{"Music/Mika/%", this.context.getPackageName()});
        bundle.putInt("android:query-arg-match-pending", 1);
        Cursor cursorQuery = contentResolver.query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, bundle, null);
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
                AudioExporter audioExporter = this;
                Result.m9749constructorimpl(Integer.valueOf(contentResolver.delete(ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, jLongValue), null, null)));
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
    public final java.lang.String extensionOf(java.lang.String r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.audio.AudioExporter.extensionOf(java.lang.String):java.lang.String");
    }

    /* JADX INFO: compiled from: AudioExporter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/audio/AudioExporter$Companion;", "", "<init>", "()V", "DIRECTORY", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
