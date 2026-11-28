package com.wangzan101.mika.cap.phone.a11y;

import com.wangzan101.mika.core.screen.uistate.UiWindowTree;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenReader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001B_\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ScreenRead;", "", "entries", "", "Lcom/wangzan101/mika/cap/phone/a11y/NodeEntry;", "hash", "", "texts", "", "passwordField", "", "hasAppWindow", "topPackage", "windows", "Lcom/wangzan101/mika/core/screen/uistate/UiWindowTree;", "anyAppWindow", "<init>", "(Ljava/util/List;JLjava/util/List;ZZLjava/lang/String;Ljava/util/List;Z)V", "getEntries", "()Ljava/util/List;", "getHash", "()J", "getTexts", "getPasswordField", "()Z", "getHasAppWindow", "getTopPackage", "()Ljava/lang/String;", "getWindows", "getAnyAppWindow", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenRead {
    public static final int $stable = 8;
    private final boolean anyAppWindow;
    private final List<NodeEntry> entries;
    private final boolean hasAppWindow;
    private final long hash;
    private final boolean passwordField;
    private final List<String> texts;
    private final String topPackage;
    private final List<UiWindowTree> windows;

    public ScreenRead(List<NodeEntry> entries, long j, List<String> texts, boolean z, boolean z2, String str, List<UiWindowTree> windows, boolean z3) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(texts, "texts");
        Intrinsics.checkNotNullParameter(windows, "windows");
        this.entries = entries;
        this.hash = j;
        this.texts = texts;
        this.passwordField = z;
        this.hasAppWindow = z2;
        this.topPackage = str;
        this.windows = windows;
        this.anyAppWindow = z3;
    }

    public final List<NodeEntry> getEntries() {
        return this.entries;
    }

    public final long getHash() {
        return this.hash;
    }

    public final List<String> getTexts() {
        return this.texts;
    }

    public final boolean getPasswordField() {
        return this.passwordField;
    }

    public final boolean getHasAppWindow() {
        return this.hasAppWindow;
    }

    public final String getTopPackage() {
        return this.topPackage;
    }

    public /* synthetic */ ScreenRead(List list, long j, List list2, boolean z, boolean z2, String str, List list3, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, j, list2, z, z2, str, (i & 64) != 0 ? CollectionsKt.emptyList() : list3, (i & 128) != 0 ? z2 : z3);
    }

    public final List<UiWindowTree> getWindows() {
        return this.windows;
    }

    public final boolean getAnyAppWindow() {
        return this.anyAppWindow;
    }
}
