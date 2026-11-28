package com.wangzan101.mika.cap.phone.shell;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ShareIntent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J(\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005J.\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J@\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShareIntent;", "", "<init>", "()V", "TYPE", "", "of", "Landroid/content/Intent;", "packageName", "text", "ofFile", "uri", "Landroid/net/Uri;", "mime", "amArgs", "", "displayId", "", "component", "amArgsFile", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareIntent {
    public static final int $stable = 0;
    public static final ShareIntent INSTANCE = new ShareIntent();
    public static final String TYPE = "text/plain";

    private ShareIntent() {
    }

    public final Intent of(String packageName, String text) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(text, "text");
        Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", text).setPackage(packageName).addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        return intentAddFlags;
    }

    public final Intent ofFile(String packageName, Uri uri, String mime, String text) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(mime, "mime");
        Intent intent = new Intent("android.intent.action.SEND").setType(mime).putExtra("android.intent.extra.STREAM", uri).setPackage(packageName);
        Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
        String str = text;
        if (str != null && !StringsKt.isBlank(str)) {
            intent.putExtra("android.intent.extra.TEXT", text);
        }
        intent.setClipData(ClipData.newRawUri(null, uri));
        intent.addFlags(268435457);
        return intent;
    }

    public final List<String> amArgs(int displayId, String packageName, String text, String component) {
        List listListOf;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(text, "text");
        List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"am", RootControl.KEY_START, "--display", String.valueOf(displayId), "-a", "android.intent.action.SEND", "-t", "text/plain", "--es", "android.intent.extra.TEXT", text});
        if (component == null || (listListOf = CollectionsKt.listOf((Object[]) new String[]{"-n", component})) == null) {
            listListOf = CollectionsKt.listOf((Object[]) new String[]{"-p", packageName});
        }
        return CollectionsKt.plus((Collection) listListOf2, (Iterable) listListOf);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x007d  */
    public final List<String> amArgsFile(int displayId, String packageName, Uri uri, String mime, String text, String component) {
        List listEmptyList;
        List listListOf;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(mime, "mime");
        List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"am", RootControl.KEY_START, "--display", String.valueOf(displayId), "-a", "android.intent.action.SEND", "-t", mime, "--eu", "android.intent.extra.STREAM", uri.toString(), "--grant-read-uri-permission"});
        if (text == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            if (StringsKt.isBlank(text)) {
                text = null;
            }
            if (text == null || (listEmptyList = CollectionsKt.listOf((Object[]) new String[]{"--es", "android.intent.extra.TEXT", text})) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        }
        List listPlus = CollectionsKt.plus((Collection) listListOf2, (Iterable) listEmptyList);
        if (component == null || (listListOf = CollectionsKt.listOf((Object[]) new String[]{"-n", component})) == null) {
            listListOf = CollectionsKt.listOf((Object[]) new String[]{"-p", packageName});
        }
        return CollectionsKt.plus((Collection) listPlus, (Iterable) listListOf);
    }
}
