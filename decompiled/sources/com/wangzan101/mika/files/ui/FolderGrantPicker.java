package com.wangzan101.mika.files.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.contract.ActivityResultContract;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GrantedFoldersSection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u0010J(\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/files/ui/FolderGrantPicker;", "Landroidx/activity/result/contract/ActivityResultContract;", "", "Lkotlin/Pair;", "Landroid/net/Uri;", "", "write", "", "<init>", "(Z)V", "modes", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "input", "(Landroid/content/Context;Lkotlin/Unit;)Landroid/content/Intent;", "parseResult", "resultCode", "intent", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FolderGrantPicker extends ActivityResultContract<Unit, Pair<? extends Uri, ? extends Integer>> {
    public static final int $stable = 8;
    private final int modes;

    public FolderGrantPicker(boolean z) {
        this.modes = (z ? 2 : 0) | 1;
    }

    @Override // androidx.activity.result.contract.ActivityResultContract
    public Intent createIntent(Context context, Unit input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intent intentAddFlags = new Intent("android.intent.action.OPEN_DOCUMENT_TREE").addFlags(this.modes | 192);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        return intentAddFlags;
    }

    @Override // androidx.activity.result.contract.ActivityResultContract
    public Pair<? extends Uri, ? extends Integer> parseResult(int resultCode, Intent intent) {
        Uri data;
        if (resultCode != -1 || intent == null || (data = intent.getData()) == null) {
            return null;
        }
        return TuplesKt.to(data, Integer.valueOf(this.modes & intent.getFlags()));
    }
}
