package com.wangzan101.mika.task;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: WebPreview.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/task/WebPreview;", "", AbstractCircuitBreaker.PROPERTY_NAME, "", "<init>", "(Ljava/lang/String;IZ)V", "getOpen", "()Z", "Off", "NoPage", "Hidden", "Frames", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum WebPreview {
    Off(false),
    NoPage(false),
    Hidden(true),
    Frames(true);

    private final boolean open;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<WebPreview> getEntries() {
        return $ENTRIES;
    }

    WebPreview(boolean z) {
        this.open = z;
    }

    public final boolean getOpen() {
        return this.open;
    }

    /* JADX INFO: compiled from: WebPreview.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/task/WebPreview$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/task/WebPreview;", "onWeb", "", "hasTab", "handedOver", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WebPreview of(boolean onWeb, boolean hasTab, boolean handedOver) {
            if (!onWeb) {
                return WebPreview.Off;
            }
            if (!hasTab) {
                return WebPreview.NoPage;
            }
            if (handedOver) {
                return WebPreview.Hidden;
            }
            return WebPreview.Frames;
        }
    }
}
