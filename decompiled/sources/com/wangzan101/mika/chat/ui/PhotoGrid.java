package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;

/* JADX INFO: compiled from: AttachmentMessage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/chat/ui/PhotoGrid;", "", "<init>", "()V", "columns", "", "count", "rows", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhotoGrid {
    public static final int $stable = 0;
    public static final PhotoGrid INSTANCE = new PhotoGrid();

    public final int columns(int count) {
        if (count <= 1) {
            return 1;
        }
        return count == 2 ? 2 : 3;
    }

    private PhotoGrid() {
    }

    public final int rows(int count) {
        if (count <= 0) {
            return 0;
        }
        return ((columns(count) + count) - 1) / columns(count);
    }
}
