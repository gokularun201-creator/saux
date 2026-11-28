package com.wangzan101.mika.ui.viewer;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: FileViewerActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J \u0010\u0011\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/ui/viewer/FileViewer;", "", "<init>", "()V", "kindOf", "Lcom/wangzan101/mika/ui/viewer/ViewerKind;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "name", "", AbstractCircuitBreaker.PROPERTY_NAME, "", "openElsewhere", "share", "mimeOf", RootControl.KEY_START, "chooser", "Landroid/content/Intent;", "failure", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileViewer {
    public static final int $stable = 0;
    public static final FileViewer INSTANCE = new FileViewer();

    private FileViewer() {
    }

    public final ViewerKind kindOf(Context context, Uri uri, String name) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(name, "name");
        ViewerKinds viewerKinds = ViewerKinds.INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            FileViewer fileViewer = this;
            objM9749constructorimpl = Result.m9749constructorimpl(context.getContentResolver().getType(uri));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        return viewerKinds.of((String) objM9749constructorimpl, name);
    }

    public final void open(Context context, Uri uri, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(name, "name");
        if (kindOf(context, uri, name) == null) {
            openElsewhere(context, uri, name);
            return;
        }
        Intent intentAddFlags = new Intent(context, (Class<?>) FileViewerActivity.class).setData(uri).putExtra("name", name).addFlags(1);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        if (!(context instanceof Activity)) {
            intentAddFlags.addFlags(268435456);
        }
        context.startActivity(intentAddFlags);
    }

    public final void openElsewhere(Context context, Uri uri, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(name, "name");
        Intent intentAddFlags = new Intent("android.intent.action.VIEW").setDataAndType(uri, mimeOf(context, uri)).addFlags(268435457);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        Intent intentCreateChooser = Intent.createChooser(intentAddFlags, name);
        Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
        start(context, intentCreateChooser, UiTextKt.tr(R.string.viewer_no_open_app, new Object[0]));
    }

    public final void share(Context context, Uri uri, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(name, "name");
        Intent intentAddFlags = new Intent("android.intent.action.SEND").setType(mimeOf(context, uri)).putExtra("android.intent.extra.STREAM", uri).addFlags(1);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        Intent intentCreateChooser = Intent.createChooser(intentAddFlags, name);
        Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
        start(context, intentCreateChooser, UiTextKt.tr(R.string.viewer_no_share_app, new Object[0]));
    }

    private final String mimeOf(Context context, Uri uri) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            FileViewer fileViewer = this;
            objM9749constructorimpl = Result.m9749constructorimpl(context.getContentResolver().getType(uri));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str = (String) objM9749constructorimpl;
        return str == null ? "*/*" : str;
    }

    private final void start(Context context, Intent chooser, String failure) {
        try {
            context.startActivity(chooser.addFlags(268435456));
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(context, failure, 0).show();
        }
    }
}
