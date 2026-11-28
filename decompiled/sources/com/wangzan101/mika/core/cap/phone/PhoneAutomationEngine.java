package com.wangzan101.mika.core.cap.phone;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.UiTreeNode;
import com.wangzan101.mika.core.screen.uistate.UiWindowTree;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PhoneAutomationEngine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0011J(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0011¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/PhoneAutomationEngine;", "", "<init>", "()V", "find", "Lkotlinx/serialization/json/JsonObject;", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", SearchIntents.EXTRA_QUERY, "Lcom/wangzan101/mika/core/cap/phone/PhoneAutomationEngine$Query;", "limit", "", "descendantLabel", "", "node", "Lcom/wangzan101/mika/core/screen/uistate/UiTreeNode;", "appendPage", "", "accumulated", "page", "prependPage", "Query", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneAutomationEngine {
    public static final PhoneAutomationEngine INSTANCE = new PhoneAutomationEngine();

    /* JADX INFO: compiled from: PhoneAutomationEngine.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/PhoneAutomationEngine$Query;", "", "text", "", "resourceId", InterfacesKt.DESCRIBED_ROLE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getResourceId", "getRole", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Query {
        private final String resourceId;
        private final String role;
        private final String text;

        public Query() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ Query copy$default(Query query, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = query.text;
            }
            if ((i & 2) != 0) {
                str2 = query.resourceId;
            }
            if ((i & 4) != 0) {
                str3 = query.role;
            }
            return query.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResourceId() {
            return this.resourceId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRole() {
            return this.role;
        }

        public final Query copy(String text, String resourceId, String role) {
            return new Query(text, resourceId, role);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Query)) {
                return false;
            }
            Query query = (Query) other;
            return Intrinsics.areEqual(this.text, query.text) && Intrinsics.areEqual(this.resourceId, query.resourceId) && Intrinsics.areEqual(this.role, query.role);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.resourceId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.role;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "Query(text=" + this.text + ", resourceId=" + this.resourceId + ", role=" + this.role + ")";
        }

        public Query(String str, String str2, String str3) {
            this.text = str;
            this.resourceId = str2;
            this.role = str3;
        }

        public /* synthetic */ Query(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }

        public final String getResourceId() {
            return this.resourceId;
        }

        public final String getRole() {
            return this.role;
        }

        public final String getText() {
            return this.text;
        }
    }

    private PhoneAutomationEngine() {
    }

    public final JsonObject find(ScreenSnapshot screen, Query query, int limit) {
        String resourceId;
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(query, "query");
        ArrayList arrayList = new ArrayList();
        Ref.IntRef intRef = new Ref.IntRef();
        Iterator<T> it = screen.getWindows().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            UiWindowTree uiWindowTree = (UiWindowTree) it.next();
            Iterator<T> it2 = uiWindowTree.getNodes().iterator();
            while (it2.hasNext()) {
                find$visit(query, intRef, arrayList, limit, (UiTreeNode) it2.next(), CollectionsKt.listOfNotNull((Object[]) new String[]{uiWindowTree.getTitle(), uiWindowTree.getPackageName()}), null, null);
            }
        }
        if (screen.getWindows().isEmpty()) {
            for (UiElement uiElement : screen.getElements()) {
                if ((query.getText() == null || (!uiElement.getSecret() && StringsKt.contains((CharSequence) uiElement.getName(), (CharSequence) query.getText(), true))) && ((query.getResourceId() == null || ((resourceId = uiElement.getResourceId()) != null && StringsKt.contains((CharSequence) resourceId, (CharSequence) query.getResourceId(), true))) && (query.getRole() == null || StringsKt.contains((CharSequence) uiElement.getRole(), (CharSequence) query.getRole(), true)))) {
                    intRef.element++;
                    if (arrayList.size() < limit) {
                        ArrayList arrayList2 = arrayList;
                        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder, "ref", uiElement.getRef());
                        JsonElementBuildersKt.put(jsonObjectBuilder, InterfacesKt.DESCRIBED_ROLE, uiElement.getRole());
                        if (uiElement.getClickable()) {
                            JsonElementBuildersKt.put(jsonObjectBuilder, "actionRef", uiElement.getRef());
                        }
                        if (uiElement.getEditable()) {
                            JsonElementBuildersKt.put(jsonObjectBuilder, "editRef", uiElement.getRef());
                        }
                        if (!uiElement.getSecret()) {
                            JsonElementBuildersKt.put(jsonObjectBuilder, "name", uiElement.getName());
                        }
                        String resourceId2 = uiElement.getResourceId();
                        if (resourceId2 != null) {
                            JsonElementBuildersKt.put(jsonObjectBuilder, "resourceId", resourceId2);
                        }
                        List<Integer> bounds = uiElement.getBounds();
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(bounds, 10));
                        Iterator<T> it3 = bounds.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add(JsonElementKt.JsonPrimitive((Number) it3.next()));
                        }
                        jsonObjectBuilder.put("bounds", new JsonArray(arrayList3));
                        jsonObjectBuilder.put("parents", new JsonArray(CollectionsKt.emptyList()));
                        if (uiElement.getClickable()) {
                            JsonElementBuildersKt.put(jsonObjectBuilder, "clickable", (Boolean) true);
                        }
                        if (uiElement.getEditable()) {
                            JsonElementBuildersKt.put(jsonObjectBuilder, "editable", (Boolean) true);
                        }
                        arrayList2.add(jsonObjectBuilder.build());
                    }
                }
            }
        }
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "snapshotId", screen.getSnapshotId());
        String packageName = screen.getPackageName();
        if (packageName == null) {
            packageName = screen.getUnreadableApp();
        }
        JsonElementBuildersKt.put(jsonObjectBuilder2, ScreenFamily.APP_PLACE, packageName);
        JsonElementBuildersKt.put(jsonObjectBuilder2, "total", Integer.valueOf(intRef.element));
        JsonElementBuildersKt.put(jsonObjectBuilder2, "truncated", Boolean.valueOf(intRef.element > arrayList.size()));
        jsonObjectBuilder2.put("matches", new JsonArray(arrayList));
        return jsonObjectBuilder2.build();
    }

    private static final void find$visit(Query query, Ref.IntRef intRef, List<JsonObject> list, int i, UiTreeNode uiTreeNode, List<String> list2, String str, String str2) {
        String resourceId;
        Object next;
        String ref;
        String ref2;
        String str3 = (!uiTreeNode.getClickable() || (ref2 = uiTreeNode.getRef()) == null) ? str : ref2;
        String str4 = (!uiTreeNode.getEditable() || (ref = uiTreeNode.getRef()) == null) ? str2 : ref;
        String[] strArr = new String[3];
        String text = uiTreeNode.getText();
        if (uiTreeNode.getSecret()) {
            text = null;
        }
        strArr[0] = text;
        strArr[1] = uiTreeNode.getDescription();
        strArr[2] = uiTreeNode.getHintText();
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOfNotNull) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.SPACE, null, null, 0, null, null, 62, null);
        if ((query.getText() == null || StringsKt.contains((CharSequence) strJoinToString$default, (CharSequence) query.getText(), true)) && ((query.getResourceId() == null || ((resourceId = uiTreeNode.getResourceId()) != null && StringsKt.contains((CharSequence) resourceId, (CharSequence) query.getResourceId(), true))) && (query.getRole() == null || StringsKt.contains((CharSequence) uiTreeNode.getRole(), (CharSequence) query.getRole(), true)))) {
            String strDescendantLabel = strJoinToString$default;
            if (StringsKt.isBlank(strDescendantLabel)) {
                strDescendantLabel = uiTreeNode.getClickable() ? INSTANCE.descendantLabel(uiTreeNode) : "";
            }
            String str5 = strDescendantLabel;
            intRef.element++;
            if (list.size() < i) {
                List<JsonObject> list3 = list;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                String ref3 = uiTreeNode.getRef();
                if (ref3 != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "ref", ref3);
                }
                if (str3 != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "actionRef", str3);
                }
                if (str4 != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "editRef", str4);
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, InterfacesKt.DESCRIBED_ROLE, uiTreeNode.getRole());
                if (!StringsKt.isBlank(str5) && !uiTreeNode.getSecret()) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "name", str5);
                }
                String resourceId2 = uiTreeNode.getResourceId();
                if (resourceId2 != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "resourceId", resourceId2);
                }
                List<Integer> bounds = uiTreeNode.getBounds();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(bounds, 10));
                Iterator<T> it = bounds.iterator();
                while (it.hasNext()) {
                    arrayList2.add(JsonElementKt.JsonPrimitive((Number) it.next()));
                }
                jsonObjectBuilder.put("bounds", new JsonArray(arrayList2));
                List<String> list4 = list2;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator<T> it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(JsonElementKt.JsonPrimitive((String) it2.next()));
                }
                jsonObjectBuilder.put("parents", new JsonArray(arrayList3));
                if (uiTreeNode.getClickable()) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "clickable", (Boolean) true);
                }
                if (uiTreeNode.getEditable()) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "editable", (Boolean) true);
                }
                if (uiTreeNode.getScrollable()) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "scrollable", (Boolean) true);
                }
                if (!uiTreeNode.getEnabled()) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, PocketGuardManager.ENABLED, (Boolean) false);
                }
                list3.add(jsonObjectBuilder.build());
            }
        }
        List<String> list5 = list2;
        String[] strArr2 = new String[3];
        String text2 = uiTreeNode.getText();
        if (uiTreeNode.getSecret()) {
            text2 = null;
        }
        strArr2[0] = text2;
        strArr2[1] = uiTreeNode.getDescription();
        strArr2[2] = uiTreeNode.getResourceId();
        Iterator it3 = CollectionsKt.listOfNotNull((Object[]) strArr2).iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (StringsKt.isBlank((String) next));
        String str6 = (String) next;
        String strTake = str6 != null ? StringsKt.take(str6, 100) : null;
        List listPlus = CollectionsKt.plus((Collection<? extends String>) list5, strTake != null ? strTake : "");
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : listPlus) {
            if (!StringsKt.isBlank((String) obj2)) {
                arrayList4.add(obj2);
            }
        }
        List listTakeLast = CollectionsKt.takeLast(arrayList4, 8);
        Iterator<T> it4 = uiTreeNode.getChildren().iterator();
        while (it4.hasNext()) {
            find$visit(query, intRef, list, i, (UiTreeNode) it4.next(), listTakeLast, str3, str4);
        }
    }

    private final String descendantLabel(UiTreeNode node) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = node.getChildren().iterator();
        while (it.hasNext()) {
            descendantLabel$collect(arrayList, (UiTreeNode) it.next());
        }
        return CollectionsKt.joinToString$default(arrayList, StringUtils.SPACE, null, null, 0, null, null, 62, null);
    }

    private static final void descendantLabel$collect(List<String> list, UiTreeNode uiTreeNode) {
        String[] strArr = new String[2];
        String text = uiTreeNode.getText();
        String str = null;
        if (text == null || uiTreeNode.getSecret()) {
            text = null;
        }
        strArr[0] = text;
        String description = uiTreeNode.getDescription();
        if (description != null && !uiTreeNode.getSecret()) {
            str = description;
        }
        strArr[1] = str;
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listListOfNotNull) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        for (String str2 : arrayList) {
            if (!list.contains(str2)) {
                list.add(str2);
            }
        }
        Iterator<T> it = uiTreeNode.getChildren().iterator();
        while (it.hasNext()) {
            descendantLabel$collect(list, (UiTreeNode) it.next());
        }
    }

    public final List<String> appendPage(List<String> accumulated, List<String> page) {
        Integer next;
        int iIntValue;
        Intrinsics.checkNotNullParameter(accumulated, "accumulated");
        Intrinsics.checkNotNullParameter(page, "page");
        if (page.isEmpty()) {
            return accumulated;
        }
        Iterator<Integer> it = RangesKt.downTo(Math.min(accumulated.size(), page.size()), 1).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            iIntValue = next.intValue();
        } while (!Intrinsics.areEqual(CollectionsKt.takeLast(accumulated, iIntValue), CollectionsKt.take(page, iIntValue)));
        Integer num = next;
        return CollectionsKt.plus((Collection) accumulated, (Iterable) CollectionsKt.drop(page, num != null ? num.intValue() : 0));
    }

    public final List<String> prependPage(List<String> accumulated, List<String> page) {
        Integer next;
        int iIntValue;
        Intrinsics.checkNotNullParameter(accumulated, "accumulated");
        Intrinsics.checkNotNullParameter(page, "page");
        if (page.isEmpty()) {
            return accumulated;
        }
        Iterator<Integer> it = RangesKt.downTo(Math.min(accumulated.size(), page.size()), 1).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            iIntValue = next.intValue();
        } while (!Intrinsics.areEqual(CollectionsKt.takeLast(page, iIntValue), CollectionsKt.take(accumulated, iIntValue)));
        Integer num = next;
        return CollectionsKt.plus((Collection) CollectionsKt.dropLast(page, num != null ? num.intValue() : 0), (Iterable) accumulated);
    }
}
