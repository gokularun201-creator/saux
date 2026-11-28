package com.wangzan101.mika.about;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import com.wangzan101.mika.R;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QrImage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/about/QrImage;", "", "<init>", "()V", "RES", "", "getRES", "()I", "FILE_NAME", "", "saveToPictures", "", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QrImage {
    public static final int $stable = 0;
    private static final String FILE_NAME = "Mika-author-wechat.jpg";
    public static final QrImage INSTANCE = new QrImage();
    private static final int RES = R.drawable.wechat_qr;

    private QrImage() {
    }

    public final int getRES() {
        return RES;
    }

    public final boolean saveToPictures(Context context) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        Intrinsics.checkNotNullParameter(context, "context");
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", FILE_NAME);
        contentValues.put("mime_type", "image/jpeg");
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/Mika");
        contentValues.put("is_pending", (Integer) 1);
        try {
            Result.Companion companion = Result.INSTANCE;
            QrImage qrImage = this;
            objM9749constructorimpl = Result.m9749constructorimpl(contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Uri uri = (Uri) objM9749constructorimpl;
        if (uri == null) {
            return false;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            QrImage qrImage2 = this;
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
            Intrinsics.checkNotNull(outputStreamOpenOutputStream);
            OutputStream outputStream = outputStreamOpenOutputStream;
            try {
                OutputStream outputStream2 = outputStream;
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(RES);
                try {
                    InputStream inputStream = inputStreamOpenRawResource;
                    Intrinsics.checkNotNull(inputStream);
                    ByteStreamsKt.copyTo$default(inputStream, outputStream2, 0, 2, null);
                    CloseableKt.closeFinally(inputStreamOpenRawResource, null);
                    CloseableKt.closeFinally(outputStream, null);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("is_pending", (Integer) 0);
                    Unit unit = Unit.INSTANCE;
                    contentResolver.update(uri, contentValues2, null, null);
                    objM9749constructorimpl2 = Result.m9749constructorimpl(true);
                    if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl2) != null) {
                        try {
                            Result.Companion companion4 = Result.INSTANCE;
                            Result.m9749constructorimpl(Integer.valueOf(contentResolver.delete(uri, null, null)));
                        } catch (Throwable th2) {
                            Result.Companion companion5 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th2));
                        }
                        objM9749constructorimpl2 = false;
                    }
                    return ((Boolean) objM9749constructorimpl2).booleanValue();
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(inputStreamOpenRawResource, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    CloseableKt.closeFinally(outputStream, th5);
                    throw th6;
                }
            }
        } catch (Throwable th7) {
            Result.Companion companion6 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th7));
        }
    }
}
