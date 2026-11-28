package com.wangzan101.mika.cap.phone.a11y;

import android.view.accessibility.AccessibilityNodeInfo;
import com.wangzan101.mika.core.screen.uistate.ElementLocator;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NodeIds.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/NodeEntry;", "", InterfacesKt.DESCRIBED_ELEMENT, "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "locator", "Lcom/wangzan101/mika/core/screen/uistate/ElementLocator;", "node", "Landroid/view/accessibility/AccessibilityNodeInfo;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/UiElement;Lcom/wangzan101/mika/core/screen/uistate/ElementLocator;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "getElement", "()Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "getLocator", "()Lcom/wangzan101/mika/core/screen/uistate/ElementLocator;", "getNode", "()Landroid/view/accessibility/AccessibilityNodeInfo;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NodeEntry {
    public static final int $stable = 8;
    private final UiElement element;
    private final ElementLocator locator;
    private final AccessibilityNodeInfo node;

    public NodeEntry(UiElement element, ElementLocator locator, AccessibilityNodeInfo node) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(locator, "locator");
        Intrinsics.checkNotNullParameter(node, "node");
        this.element = element;
        this.locator = locator;
        this.node = node;
    }

    public final UiElement getElement() {
        return this.element;
    }

    public final ElementLocator getLocator() {
        return this.locator;
    }

    public final AccessibilityNodeInfo getNode() {
        return this.node;
    }
}
