package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.bm.Rule;

/* JADX INFO: compiled from: ChatAttachments.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005J\u000e\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007R\u0011\u0010 \u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b!\u0010\u0007R\u0011\u0010\"\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b#\u0010\u0007R\u0011\u0010$\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b%\u0010\u0007¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/chat/ui/AttachCopy;", "", "<init>", "()V", "ADD", "", "getADD", "()Ljava/lang/String;", "CAMERA", "getCAMERA", "ALBUM", "getALBUM", "FILES", "getFILES", "RECENT", "getRECENT", "RECENT_PARTIAL", "getRECENT_PARTIAL", Rule.ALL, "getALL", "CHANGE", "getCHANGE", "NO_PHOTOS", "getNO_PHOTOS", "NEED_ACCESS", "getNEED_ACCESS", "GRANT", "getGRANT", "GRANT_HINT", "getGRANT_HINT", "FULL", "getFULL", "NO_CAMERA", "getNO_CAMERA", "GONE", "getGONE", "IMPORTING", "getIMPORTING", "remove", "name", "overLimit", "n", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AttachCopy {
    public static final int $stable = 0;
    public static final AttachCopy INSTANCE = new AttachCopy();

    private AttachCopy() {
    }

    public final String getADD() {
        return UiTextKt.tr(R.string.attach_add, new Object[0]);
    }

    public final String getCAMERA() {
        return UiTextKt.tr(R.string.attach_camera, new Object[0]);
    }

    public final String getALBUM() {
        return UiTextKt.tr(R.string.attach_album, new Object[0]);
    }

    public final String getFILES() {
        return UiTextKt.tr(R.string.attach_files, new Object[0]);
    }

    public final String getRECENT() {
        return UiTextKt.tr(R.string.attach_recent, new Object[0]);
    }

    public final String getRECENT_PARTIAL() {
        return UiTextKt.tr(R.string.attach_recent_partial, new Object[0]);
    }

    public final String getALL() {
        return UiTextKt.tr(R.string.attach_all, new Object[0]);
    }

    public final String getCHANGE() {
        return UiTextKt.tr(R.string.attach_change, new Object[0]);
    }

    public final String getNO_PHOTOS() {
        return UiTextKt.tr(R.string.attach_no_photos, new Object[0]);
    }

    public final String getNEED_ACCESS() {
        return UiTextKt.tr(R.string.attach_need_access, new Object[0]);
    }

    public final String getGRANT() {
        return UiTextKt.tr(R.string.attach_grant, new Object[0]);
    }

    public final String getGRANT_HINT() {
        return UiTextKt.tr(R.string.attach_grant_hint, new Object[0]);
    }

    public final String getFULL() {
        return UiTextKt.tr(R.string.attach_full, 9);
    }

    public final String getNO_CAMERA() {
        return UiTextKt.tr(R.string.attach_no_camera, new Object[0]);
    }

    public final String getGONE() {
        return UiTextKt.tr(R.string.attach_gone, new Object[0]);
    }

    public final String getIMPORTING() {
        return UiTextKt.tr(R.string.attach_importing, new Object[0]);
    }

    public final String remove(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return UiTextKt.tr(R.string.attach_remove, name);
    }

    public final String overLimit(int n) {
        return UiTextKt.tr(R.string.attach_over_limit, 9, Integer.valueOf(n));
    }
}
