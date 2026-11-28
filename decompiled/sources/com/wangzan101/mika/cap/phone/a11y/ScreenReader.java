package com.wangzan101.mika.cap.phone.a11y;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.wangzan101.mika.core.cap.phone.WheelMath;
import com.wangzan101.mika.core.screen.uistate.AccuracyKt;
import com.wangzan101.mika.core.screen.uistate.ElementLocator;
import com.wangzan101.mika.core.screen.uistate.ScreenPortKt;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.core.screen.uistate.UiTreeNode;
import com.wangzan101.mika.core.screen.uistate.UiWindowTree;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScreenReader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u0011\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ$\u0010\u0010\u001a\u00020\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J \u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J \u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0010\u0010 \u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u001a\u0010!\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000fJ\u0014\u0010#\u001a\u00020$2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010'\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010(\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010)\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010*\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017J(\u0010+\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010.\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0014\u0010/\u001a\u0004\u0018\u00010\u000f2\b\u00100\u001a\u0004\u0018\u00010\u000fH\u0002J-\u00103\u001a\u00020$2\u0006\u00104\u001a\u00020$2\u0016\u00105\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000106\"\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u00107R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ScreenReader;", "", "<init>", "()V", "MIN_SIZE", "", "MAX_DEPTH", "AGGREGATE_MAX", "SKIPPED_TYPES", "", "contentWindows", "", "Landroid/view/accessibility/AccessibilityWindowInfo;", "windows", "topPackage", "", "read", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenRead;", "width", "height", "locatorOf", "Lcom/wangzan101/mika/core/screen/uistate/ElementLocator;", "n", "Landroid/view/accessibility/AccessibilityNodeInfo;", "isWheel", "", "isList", "inList", "clip", "", "rect", "Landroid/graphics/Rect;", "roleOf", "labelOf", "own", "hash", "", "uiStates", "states", "ownLabel", "showingHint", "placeholderOf", "canSetText", "fieldText", "placeholder", "typing", "descendantLabel", "readableResourceId", "id", "FNV_OFFSET", "FNV_PRIME", "mix", "h0", "parts", "", "(J[Ljava/lang/Object;)J", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenReader {
    private static final int AGGREGATE_MAX = 60;
    private static final long FNV_OFFSET = -3750763034362895579L;
    private static final long FNV_PRIME = 1099511628211L;
    private static final int MAX_DEPTH = 80;
    private static final int MIN_SIZE = 5;
    public static final ScreenReader INSTANCE = new ScreenReader();
    private static final Set<Integer> SKIPPED_TYPES = SetsKt.setOf((Object[]) new Integer[]{2, 4, 6, 5});
    public static final int $stable = 8;

    private ScreenReader() {
    }

    public final List<AccessibilityWindowInfo> contentWindows(List<AccessibilityWindowInfo> windows) {
        Intrinsics.checkNotNullParameter(windows, "windows");
        ArrayList arrayList = new ArrayList();
        for (Object obj : windows) {
            if (!SKIPPED_TYPES.contains(Integer.valueOf(((AccessibilityWindowInfo) obj).getType()))) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenReader$contentWindows$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((AccessibilityWindowInfo) t2).getLayer()), Integer.valueOf(((AccessibilityWindowInfo) t).getLayer()));
            }
        });
    }

    public final String topPackage(List<AccessibilityWindowInfo> windows) {
        String string;
        CharSequence packageName;
        Intrinsics.checkNotNullParameter(windows, "windows");
        List<AccessibilityWindowInfo> listContentWindows = contentWindows(windows);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listContentWindows) {
            if (((AccessibilityWindowInfo) obj).getType() == 1) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            string = null;
            if (!it.hasNext()) {
                break;
            }
            AccessibilityNodeInfo root = ((AccessibilityWindowInfo) it.next()).getRoot();
            if (root != null && (packageName = root.getPackageName()) != null) {
                string = packageName.toString();
            }
        } while (string == null);
        return string;
    }

    public final ScreenRead read(List<AccessibilityWindowInfo> windows, int width, int height) {
        boolean z;
        boolean z2;
        String str;
        CharSequence packageName;
        Intrinsics.checkNotNullParameter(windows, "windows");
        List<AccessibilityWindowInfo> listContentWindows = contentWindows(windows);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = FNV_OFFSET;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Rect rect = new Rect();
        List<AccessibilityWindowInfo> list = listContentWindows;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (AccessibilityWindowInfo accessibilityWindowInfo : list) {
            AccessibilityNodeInfo root = accessibilityWindowInfo.getRoot();
            int id = accessibilityWindowInfo.getId();
            int type = accessibilityWindowInfo.getType();
            if (type == 1) {
                str = "application";
            } else if (type == 3) {
                str = "system";
            } else {
                str = "other";
            }
            String str2 = str;
            int layer = accessibilityWindowInfo.getLayer();
            CharSequence title = accessibilityWindowInfo.getTitle();
            List<UiTreeNode> list2 = null;
            String string = title != null ? title.toString() : null;
            String string2 = (root == null || (packageName = root.getPackageName()) == null) ? null : packageName.toString();
            boolean zIsActive = accessibilityWindowInfo.isActive();
            boolean zIsFocused = accessibilityWindowInfo.isFocused();
            if (root != null) {
                list2 = read$visit(rect, longRef, booleanRef, arrayList2, width, height, hashSet, arrayList, objectRef, root, 0, false);
            }
            List<UiTreeNode> listEmptyList = list2 == null ? CollectionsKt.emptyList() : list2;
            ArrayList arrayList4 = arrayList3;
            arrayList4.add(new UiWindowTree(id, str2, layer, string, string2, zIsActive, zIsFocused, listEmptyList));
            booleanRef = booleanRef;
            arrayList3 = arrayList4;
            longRef = longRef;
            arrayList2 = arrayList2;
        }
        ArrayList arrayList5 = arrayList2;
        ArrayList arrayList6 = arrayList3;
        long j = longRef.element;
        boolean z3 = booleanRef.element;
        boolean z4 = list instanceof Collection;
        if (!z4 || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                AccessibilityWindowInfo accessibilityWindowInfo2 = (AccessibilityWindowInfo) it.next();
                if (accessibilityWindowInfo2.getType() == 1 && accessibilityWindowInfo2.getRoot() != null) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (z4 && list.isEmpty()) {
            z2 = false;
        } else {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if (((AccessibilityWindowInfo) it2.next()).getType() == 1) {
                    z2 = true;
                }
            }
            z2 = false;
        }
        return new ScreenRead(arrayList, j, arrayList5, z3, z, topPackage(windows), arrayList6, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [T, java.lang.String] */
    private static final List<UiTreeNode> read$visit(Rect rect, Ref.LongRef longRef, Ref.BooleanRef booleanRef, List<String> list, int i, int i2, HashSet<String> hashSet, List<NodeEntry> list2, Ref.ObjectRef<String> objectRef, AccessibilityNodeInfo accessibilityNodeInfo, int i3, boolean z) {
        int i4;
        List list3;
        String str;
        String string;
        String string2;
        String string3;
        List list4;
        String strOwnLabel;
        List list5;
        String str2;
        CharSequence className;
        String string4;
        CharSequence hintText;
        String string5;
        String string6;
        String string7;
        String string8;
        AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfo;
        int i5 = i3;
        if (i5 > 80) {
            return CollectionsKt.emptyList();
        }
        boolean zIsVisibleToUser = accessibilityNodeInfo.isVisibleToUser();
        boolean z2 = zIsVisibleToUser && INSTANCE.canSetText(accessibilityNodeInfo2);
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{0, 0, 0, 0});
        if (zIsVisibleToUser) {
            accessibilityNodeInfo2.getBoundsInScreen(rect);
            ScreenReader screenReader = INSTANCE;
            longRef.element = screenReader.mix(longRef.element, accessibilityNodeInfo.getClassName(), accessibilityNodeInfo.getText(), accessibilityNodeInfo.getContentDescription(), rect.flattenToString(), screenReader.states(accessibilityNodeInfo2));
            if (accessibilityNodeInfo.isPassword()) {
                booleanRef.element = true;
            }
            if (accessibilityNodeInfo.isPassword()) {
                CharSequence hintText2 = accessibilityNodeInfo.getHintText();
                if (hintText2 == null || (string7 = hintText2.toString()) == null || (string8 = StringsKt.trim((CharSequence) string7).toString()) == null) {
                    strOwnLabel = null;
                } else {
                    String str3 = string8;
                    if (str3.length() == 0) {
                        str3 = null;
                    }
                    strOwnLabel = str3;
                }
            } else {
                strOwnLabel = screenReader.ownLabel(accessibilityNodeInfo2);
            }
            if (strOwnLabel != null) {
                Boolean.valueOf(list.add(strOwnLabel));
            }
            screenReader.clip(rect, i, i2);
            List listListOf2 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ScreenPortKt.normalize(rect.left, i)), Integer.valueOf(ScreenPortKt.normalize(rect.top, i2)), Integer.valueOf(ScreenPortKt.normalize(rect.right, i)), Integer.valueOf(ScreenPortKt.normalize(rect.bottom, i2))});
            boolean z3 = rect.width() >= 5 && rect.height() >= 5;
            boolean z4 = accessibilityNodeInfo.isClickable() || z2 || accessibilityNodeInfo.isScrollable();
            if (!z3 || (strOwnLabel == null && !z4)) {
                list5 = listListOf2;
            } else {
                ?? LabelOf = screenReader.labelOf(accessibilityNodeInfo2, strOwnLabel);
                String strRoleOf = screenReader.roleOf(accessibilityNodeInfo2);
                list5 = listListOf2;
                if (hashSet.add(strRoleOf + "|" + ((String) LabelOf) + "|" + rect.flattenToString())) {
                    String str4 = "@e" + (list2.size() + 1);
                    String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
                    int iCenterX = rect.centerX();
                    int iCenterY = rect.centerY();
                    i4 = 0;
                    List listListOf3 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ScreenPortKt.normalize(rect.left, i)), Integer.valueOf(ScreenPortKt.normalize(rect.top, i2)), Integer.valueOf(ScreenPortKt.normalize(rect.right, i)), Integer.valueOf(ScreenPortKt.normalize(rect.bottom, i2))});
                    CharSequence charSequence = (CharSequence) LabelOf;
                    String str5 = (charSequence.length() == 0 || z2) ? screenReader.readableResourceId(viewIdResourceName) : null;
                    boolean zIsClickable = accessibilityNodeInfo.isClickable();
                    boolean zIsScrollable = accessibilityNodeInfo.isScrollable();
                    boolean z5 = strOwnLabel != null && screenReader.showingHint(accessibilityNodeInfo2);
                    boolean zIsFocused = accessibilityNodeInfo.isFocused();
                    boolean zIsPassword = accessibilityNodeInfo.isPassword();
                    if (!z2 || (hintText = accessibilityNodeInfo.getHintText()) == null || (string5 = hintText.toString()) == null || (string6 = StringsKt.trim((CharSequence) string5).toString()) == null) {
                        str2 = null;
                    } else {
                        String str6 = string6;
                        if (str6.length() == 0) {
                            str6 = null;
                        }
                        str2 = str6;
                    }
                    UiElement uiElement = new UiElement(str4, strRoleOf, LabelOf, iCenterX, iCenterY, listListOf3, str5, zIsClickable, z2, zIsScrollable, z5, zIsFocused, null, zIsPassword, str2, z2 && (className = accessibilityNodeInfo.getClassName()) != null && (string4 = className.toString()) != null && StringsKt.contains((CharSequence) string4, (CharSequence) "Search", true), screenReader.uiStates(accessibilityNodeInfo2), 4096, null);
                    list2.add(new NodeEntry(uiElement, new ElementLocator(strRoleOf, LabelOf, viewIdResourceName, rect.centerX(), rect.centerY(), objectRef.element, uiElement.getHint(), z), accessibilityNodeInfo2));
                    if (charSequence.length() > 0) {
                        objectRef.element = LabelOf;
                    }
                    str = str4;
                }
                list3 = list5;
            }
            i4 = 0;
            str = null;
            list3 = list5;
        } else {
            i4 = 0;
            list3 = listListOf;
            str = null;
        }
        int i6 = (z || INSTANCE.isList(accessibilityNodeInfo2)) ? 1 : i4;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        int i7 = i4;
        for (int childCount = accessibilityNodeInfo.getChildCount(); i7 < childCount; childCount = childCount) {
            AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i7);
            if (child != null) {
                list4 = listCreateListBuilder;
                Boolean.valueOf(list4.addAll(read$visit(rect, longRef, booleanRef, list, i, i2, hashSet, list2, objectRef, child, i5 + 1, i6)));
            } else {
                list4 = listCreateListBuilder;
            }
            i7++;
            i5 = i3;
            listCreateListBuilder = list4;
            accessibilityNodeInfo2 = accessibilityNodeInfo2;
        }
        AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfo2;
        List<UiTreeNode> listBuild = CollectionsKt.build(listCreateListBuilder);
        if (!zIsVisibleToUser) {
            return listBuild;
        }
        ScreenReader screenReader2 = INSTANCE;
        String strRoleOf2 = screenReader2.roleOf(accessibilityNodeInfo3);
        CharSequence text = accessibilityNodeInfo.getText();
        String str7 = (text == null || (string3 = text.toString()) == null || accessibilityNodeInfo.isPassword() || StringsKt.isBlank(string3)) ? null : string3;
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        String str8 = (contentDescription == null || (string2 = contentDescription.toString()) == null || accessibilityNodeInfo.isPassword() || StringsKt.isBlank(string2)) ? null : string2;
        CharSequence hintText3 = accessibilityNodeInfo.getHintText();
        return CollectionsKt.listOf(new UiTreeNode(strRoleOf2, list3, str, str7, str8, (hintText3 == null || (string = hintText3.toString()) == null || StringsKt.isBlank(string)) ? null : string, accessibilityNodeInfo.getViewIdResourceName(), accessibilityNodeInfo.isClickable(), z2, accessibilityNodeInfo.isScrollable(), accessibilityNodeInfo.isCheckable(), accessibilityNodeInfo.isChecked(), accessibilityNodeInfo.isSelected(), accessibilityNodeInfo.isEnabled(), accessibilityNodeInfo.isFocused(), accessibilityNodeInfo.isPassword(), screenReader2.isWheel(accessibilityNodeInfo3), listBuild));
    }

    public final ElementLocator locatorOf(AccessibilityNodeInfo n, int width, int height) {
        Intrinsics.checkNotNullParameter(n, "n");
        if (!n.isVisibleToUser()) {
            return null;
        }
        Rect rect = new Rect();
        n.getBoundsInScreen(rect);
        clip(rect, width, height);
        if (rect.width() < 5 || rect.height() < 5) {
            return null;
        }
        String strOwnLabel = ownLabel(n);
        return new ElementLocator(roleOf(n), labelOf(n, strOwnLabel), n.getViewIdResourceName(), rect.centerX(), rect.centerY(), null, strOwnLabel != null && showingHint(n), inList(n));
    }

    public final boolean isWheel(AccessibilityNodeInfo n) {
        int childCount;
        AccessibilityNodeInfo child;
        String string;
        Intrinsics.checkNotNullParameter(n, "n");
        CharSequence className = n.getClassName();
        if (className != null && (string = className.toString()) != null && StringsKt.endsWith$default(string, "NumberPicker", false, 2, (Object) null)) {
            return true;
        }
        if (!n.isScrollable() || 3 > (childCount = n.getChildCount()) || childCount >= 13) {
            return false;
        }
        Rect rect = new Rect();
        n.getBoundsInScreen(rect);
        Rect rect2 = new Rect();
        ArrayList arrayList = new ArrayList();
        int childCount2 = n.getChildCount();
        for (int i = 0; i < childCount2; i++) {
            AccessibilityNodeInfo child2 = n.getChild(i);
            if (child2 != null && child2.isVisibleToUser()) {
                String strOwnLabel = ownLabel(child2);
                if (strOwnLabel == null) {
                    AccessibilityNodeInfo accessibilityNodeInfo = child2.getChildCount() == 1 ? child2 : null;
                    strOwnLabel = (accessibilityNodeInfo == null || (child = accessibilityNodeInfo.getChild(0)) == null) ? null : ownLabel(child);
                    if (strOwnLabel == null) {
                        return false;
                    }
                }
                child2.getBoundsInScreen(rect2);
                arrayList.add(new WheelMath.Item(strOwnLabel, rect2.centerX(), rect2.centerY(), false, 0, 24, null));
            }
        }
        return WheelMath.INSTANCE.looksLikeWheel(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenReader$isWheel$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((WheelMath.Item) t).getCenterY()), Integer.valueOf(((WheelMath.Item) t2).getCenterY()));
            }
        }), rect.left, rect.right);
    }

    private final boolean isList(AccessibilityNodeInfo n) {
        String string;
        if (n.getCollectionInfo() != null) {
            return true;
        }
        CharSequence className = n.getClassName();
        if (className == null || (string = className.toString()) == null) {
            return false;
        }
        return StringsKt.endsWith$default(string, "RecyclerView", false, 2, (Object) null) || StringsKt.endsWith$default(string, "ListView", false, 2, (Object) null) || StringsKt.endsWith$default(string, "GridView", false, 2, (Object) null);
    }

    private final boolean inList(AccessibilityNodeInfo n) {
        AccessibilityNodeInfo parent = n.getParent();
        int i = 0;
        while (parent != null) {
            int i2 = i + 1;
            if (i >= 80) {
                break;
            }
            if (isList(parent)) {
                return true;
            }
            parent = parent.getParent();
            i = i2;
        }
        return false;
    }

    private final void clip(Rect rect, int width, int height) {
        if (rect.intersect(0, 0, width, height)) {
            return;
        }
        rect.setEmpty();
    }

    private final String roleOf(AccessibilityNodeInfo n) {
        String string;
        CharSequence className = n.getClassName();
        if (className != null && (string = className.toString()) != null) {
            String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(string, '.', (String) null, 2, (Object) null);
            if (strSubstringAfterLast$default != null) {
                String str = strSubstringAfterLast$default;
                String str2 = str.length() != 0 ? str : null;
                if (str2 != null) {
                    return str2;
                }
            }
        }
        return "View";
    }

    public static /* synthetic */ String labelOf$default(ScreenReader screenReader, AccessibilityNodeInfo accessibilityNodeInfo, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = screenReader.ownLabel(accessibilityNodeInfo);
        }
        return screenReader.labelOf(accessibilityNodeInfo, str);
    }

    public final String labelOf(AccessibilityNodeInfo n, String own) {
        Intrinsics.checkNotNullParameter(n, "n");
        if (own == null) {
            return n.isClickable() ? descendantLabel(n) : "";
        }
        return own;
    }

    public final long hash(List<AccessibilityWindowInfo> windows) {
        Intrinsics.checkNotNullParameter(windows, "windows");
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = FNV_OFFSET;
        Rect rect = new Rect();
        Iterator<AccessibilityWindowInfo> it = contentWindows(windows).iterator();
        while (it.hasNext()) {
            AccessibilityNodeInfo root = it.next().getRoot();
            if (root != null) {
                hash$visit$22(rect, longRef, root, 0);
            }
        }
        return longRef.element;
    }

    private static final void hash$visit$22(Rect rect, Ref.LongRef longRef, AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        if (i > 80) {
            return;
        }
        if (accessibilityNodeInfo.isVisibleToUser()) {
            accessibilityNodeInfo.getBoundsInScreen(rect);
            ScreenReader screenReader = INSTANCE;
            longRef.element = screenReader.mix(longRef.element, accessibilityNodeInfo.getClassName(), accessibilityNodeInfo.getText(), accessibilityNodeInfo.getContentDescription(), rect.flattenToString(), screenReader.states(accessibilityNodeInfo));
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i2);
            if (child != null) {
                hash$visit$22(rect, longRef, child, i + 1);
            }
        }
    }

    private final Set<String> uiStates(AccessibilityNodeInfo n) {
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        if (n.isChecked()) {
            setCreateSetBuilder.add(UiStates.CHECKED);
        }
        if (n.isSelected()) {
            setCreateSetBuilder.add(UiStates.SELECTED);
        }
        if (!n.isEnabled()) {
            setCreateSetBuilder.add(UiStates.DISABLED);
        }
        return SetsKt.build(setCreateSetBuilder);
    }

    private final String states(AccessibilityNodeInfo n) {
        return n.isChecked() + n.isSelected() + n.isEnabled() + n.isFocused() + n.getTextSelectionStart() + ":" + n.getTextSelectionEnd();
    }

    public final String ownLabel(AccessibilityNodeInfo n) {
        String string;
        String string2;
        String string3;
        String string4;
        Intrinsics.checkNotNullParameter(n, "n");
        CharSequence text = n.getText();
        String string5 = (text == null || (string4 = text.toString()) == null) ? null : StringsKt.trim((CharSequence) string4).toString();
        String str = string5;
        if (str != null && str.length() != 0) {
            return string5;
        }
        CharSequence contentDescription = n.getContentDescription();
        String string6 = (contentDescription == null || (string3 = contentDescription.toString()) == null) ? null : StringsKt.trim((CharSequence) string3).toString();
        String str2 = string6;
        if (str2 != null && str2.length() != 0) {
            return string6;
        }
        CharSequence hintText = n.getHintText();
        if (hintText == null || (string = hintText.toString()) == null || (string2 = StringsKt.trim((CharSequence) string).toString()) == null) {
            return null;
        }
        String str3 = string2;
        return str3.length() != 0 ? str3 : null;
    }

    private final boolean showingHint(AccessibilityNodeInfo n) {
        String string;
        String string2;
        if (n.isShowingHintText()) {
            return true;
        }
        CharSequence hintText = n.getHintText();
        String string3 = null;
        String string4 = (hintText == null || (string2 = hintText.toString()) == null) ? null : StringsKt.trim((CharSequence) string2).toString();
        String str = string4;
        if (str == null || str.length() == 0) {
            return false;
        }
        CharSequence text = n.getText();
        if (text != null && (string = text.toString()) != null) {
            string3 = StringsKt.trim((CharSequence) string).toString();
        }
        String str2 = string3;
        if (str2 != null && str2.length() != 0) {
            return Intrinsics.areEqual(string3, string4);
        }
        CharSequence contentDescription = n.getContentDescription();
        return contentDescription == null || StringsKt.isBlank(contentDescription);
    }

    public final String placeholderOf(AccessibilityNodeInfo n) {
        String string;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(n, "n");
        if (!showingHint(n)) {
            return null;
        }
        CharSequence text = n.getText();
        if (text != null && (string2 = text.toString()) != null && (string3 = StringsKt.trim((CharSequence) string2).toString()) != null) {
            String str = string3;
            if (str.length() == 0) {
                str = null;
            }
            String str2 = str;
            if (str2 != null) {
                return str2;
            }
        }
        CharSequence hintText = n.getHintText();
        if (hintText == null || (string = hintText.toString()) == null) {
            return null;
        }
        return StringsKt.trim((CharSequence) string).toString();
    }

    public final boolean canSetText(AccessibilityNodeInfo n) {
        Intrinsics.checkNotNullParameter(n, "n");
        if (!n.isEditable()) {
            List<AccessibilityNodeInfo.AccessibilityAction> actionList = n.getActionList();
            Intrinsics.checkNotNullExpressionValue(actionList, "getActionList(...)");
            List<AccessibilityNodeInfo.AccessibilityAction> list = actionList;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((AccessibilityNodeInfo.AccessibilityAction) it.next()).getId() == 2097152) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static /* synthetic */ String fieldText$default(ScreenReader screenReader, AccessibilityNodeInfo accessibilityNodeInfo, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return screenReader.fieldText(accessibilityNodeInfo, str, str2);
    }

    public final String fieldText(AccessibilityNodeInfo n, String placeholder, String typing) {
        CharSequence text;
        String string;
        Intrinsics.checkNotNullParameter(n, "n");
        if (n.isPassword()) {
            return null;
        }
        if (!n.isShowingHintText() && (text = n.getText()) != null && (string = text.toString()) != null) {
            String string2 = StringsKt.trim((CharSequence) string).toString();
            if (typing != null && Intrinsics.areEqual(string2, StringsKt.trim((CharSequence) typing).toString())) {
                return string;
            }
            if (!showingHint(n) && (placeholder == null || !Intrinsics.areEqual(string2, placeholder))) {
                if (AccuracyKt.ambiguousFieldReadback(string2, placeholder, typing)) {
                    return null;
                }
                return string;
            }
        }
        return "";
    }

    private final String descendantLabel(AccessibilityNodeInfo n) {
        ArrayList arrayList = new ArrayList();
        descendantLabel$walk(arrayList, n, 0);
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.SPACE, null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() <= 60) {
            return strJoinToString$default;
        }
        return StringsKt.take(strJoinToString$default, 60) + "…";
    }

    private static final void descendantLabel$walk(List<String> list, AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        if (i > 6 || CollectionsKt.joinToString$default(list, StringUtils.SPACE, null, null, 0, null, null, 62, null).length() > 60) {
            return;
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i2);
            if (child != null && child.isVisibleToUser()) {
                String strOwnLabel = INSTANCE.ownLabel(child);
                if (strOwnLabel != null && !list.contains(strOwnLabel)) {
                    list.add(strOwnLabel);
                }
                descendantLabel$walk(list, child, i + 1);
            }
        }
    }

    private final String readableResourceId(String id) {
        String strSubstringAfterLast$default;
        if (id == null || (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(id, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null)) == null) {
            return null;
        }
        String str = strSubstringAfterLast$default;
        if (new Regex("^[A-Za-z0-9_]{4,}$").matches(str) && new Regex("[A-Za-z]{3}").containsMatchIn(str)) {
            return strSubstringAfterLast$default;
        }
        return null;
    }

    private final long mix(long h0, Object... parts) {
        String string;
        for (Object obj : parts) {
            if (obj == null || (string = obj.toString()) == null) {
                string = "\u0000";
            }
            int length = string.length();
            for (int i = 0; i < length; i++) {
                h0 = (h0 ^ ((long) string.charAt(i))) * FNV_PRIME;
            }
            h0 = (h0 ^ 31) * FNV_PRIME;
        }
        return h0;
    }
}
