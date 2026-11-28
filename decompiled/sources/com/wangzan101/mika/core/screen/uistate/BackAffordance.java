package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: BackAffordance.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u000b\u001a\u0004\u0018\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u0012\u0010\u0015\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u0002J \u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/BackAffordance;", "", "<init>", "()V", "EXACT", "", "", "CONTAINS", "", "ICON_ROLES", "RESOURCE_SEGMENTS", "find", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "elements", "screenWidth", "", "screenHeight", "isExact", "", "name", "isBackLike", "isBackResource", "id", "isTopLeftIcon", "e", "TOP_LEFT_X", "", "TOP_LEFT_Y", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackAffordance {
    private static final double TOP_LEFT_X = 0.2d;
    private static final double TOP_LEFT_Y = 0.15d;
    public static final BackAffordance INSTANCE = new BackAffordance();
    private static final Set<String> EXACT = SetsKt.setOf((Object[]) new String[]{"返回", "后退", "回退", "返回键", "向上导航", "back", "navigate up", "previous", "←", "↩", "‹", "＜"});
    private static final List<String> CONTAINS = CollectionsKt.listOf((Object[]) new String[]{"返回", "后退", "回退", "向上导航", "previous", "navigate up"});
    private static final Set<String> ICON_ROLES = SetsKt.setOf((Object[]) new String[]{"ImageButton", "AppCompatImageButton", "ImageView", "Image"});
    private static final Set<String> RESOURCE_SEGMENTS = SetsKt.setOf((Object[]) new String[]{"back", "navigate_up", "arrow_back", "btn_back", "toolbar_back", "action_bar_up"});

    private BackAffordance() {
    }

    public final UiElement find(List<UiElement> elements, int screenWidth, int screenHeight) {
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object obj = null;
        if (screenWidth <= 0 || screenHeight <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : elements) {
            if (((UiElement) obj2).getClickable()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = arrayList;
        Iterator it = arrayList2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!INSTANCE.isExact(((UiElement) next).getName()));
        UiElement uiElement = (UiElement) next;
        if (uiElement != null) {
            return uiElement;
        }
        Iterator it2 = arrayList2.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!INSTANCE.isBackResource(((UiElement) next2).getResourceId()));
        UiElement uiElement2 = (UiElement) next2;
        if (uiElement2 != null) {
            return uiElement2;
        }
        Iterator it3 = arrayList2.iterator();
        do {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
        } while (!INSTANCE.isBackLike(((UiElement) next3).getName()));
        UiElement uiElement3 = (UiElement) next3;
        if (uiElement3 != null) {
            return uiElement3;
        }
        for (Object obj3 : arrayList2) {
            UiElement uiElement4 = (UiElement) obj3;
            if (StringsKt.isBlank(uiElement4.getName()) && INSTANCE.isTopLeftIcon(uiElement4, screenWidth, screenHeight)) {
                obj = obj3;
                break;
            }
        }
        return (UiElement) obj;
    }

    private final boolean isExact(String name) {
        String lowerCase = StringsKt.trim((CharSequence) name).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase.length() > 0 && EXACT.contains(lowerCase);
    }

    private final boolean isBackLike(String name) {
        String lowerCase = StringsKt.trim((CharSequence) name).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = lowerCase;
        if (str.length() <= 0) {
            return false;
        }
        List<String> list = CONTAINS;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isBackResource(String id) {
        if (id == null) {
            return false;
        }
        Set<String> set = RESOURCE_SEGMENTS;
        String lowerCase = StringsKt.substringAfterLast$default(id, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return set.contains(lowerCase);
    }

    private final boolean isTopLeftIcon(UiElement e, int screenWidth, int screenHeight) {
        return ICON_ROLES.contains(e.getRole()) && ((double) e.getCenterX()) <= ((double) screenWidth) * TOP_LEFT_X && ((double) e.getCenterY()) <= ((double) screenHeight) * 0.15d;
    }
}
