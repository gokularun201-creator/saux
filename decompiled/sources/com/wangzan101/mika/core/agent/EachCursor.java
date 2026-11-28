package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: EachCursor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/agent/EachCursor;", "", "<init>", "()V", "match", "", "Lcom/wangzan101/mika/core/agent/EachCursor$Item;", "elements", "Lkotlinx/serialization/json/JsonObject;", InterfacesKt.DESCRIBED_ROLE, "", "text", "Item", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EachCursor {

    /* JADX INFO: compiled from: EachCursor.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/agent/EachCursor$Item;", "", "contentKey", "", "ordinal", "", InterfacesKt.DESCRIBED_ROLE, "name", "ref", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContentKey", "()Ljava/lang/String;", "getOrdinal", "()I", "getRole", "getName", "getRef", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Item {
        private final String contentKey;
        private final String name;
        private final int ordinal;
        private final String ref;
        private final String role;

        public static /* synthetic */ Item copy$default(Item item, String str, int i, String str2, String str3, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = item.contentKey;
            }
            if ((i2 & 2) != 0) {
                i = item.ordinal;
            }
            int i3 = i;
            if ((i2 & 4) != 0) {
                str2 = item.role;
            }
            String str5 = str2;
            if ((i2 & 8) != 0) {
                str3 = item.name;
            }
            String str6 = str3;
            if ((i2 & 16) != 0) {
                str4 = item.ref;
            }
            return item.copy(str, i3, str5, str6, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContentKey() {
            return this.contentKey;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getOrdinal() {
            return this.ordinal;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRole() {
            return this.role;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getRef() {
            return this.ref;
        }

        public final Item copy(String contentKey, int ordinal, String role, String name, String ref) {
            Intrinsics.checkNotNullParameter(contentKey, "contentKey");
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(ref, "ref");
            return new Item(contentKey, ordinal, role, name, ref);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.contentKey, item.contentKey) && this.ordinal == item.ordinal && Intrinsics.areEqual(this.role, item.role) && Intrinsics.areEqual(this.name, item.name) && Intrinsics.areEqual(this.ref, item.ref);
        }

        public int hashCode() {
            return (((((((this.contentKey.hashCode() * 31) + Integer.hashCode(this.ordinal)) * 31) + this.role.hashCode()) * 31) + this.name.hashCode()) * 31) + this.ref.hashCode();
        }

        public String toString() {
            return "Item(contentKey=" + this.contentKey + ", ordinal=" + this.ordinal + ", role=" + this.role + ", name=" + this.name + ", ref=" + this.ref + ")";
        }

        public Item(String contentKey, int i, String role, String name, String ref) {
            Intrinsics.checkNotNullParameter(contentKey, "contentKey");
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(ref, "ref");
            this.contentKey = contentKey;
            this.ordinal = i;
            this.role = role;
            this.name = name;
            this.ref = ref;
        }

        public final String getContentKey() {
            return this.contentKey;
        }

        public final int getOrdinal() {
            return this.ordinal;
        }

        public final String getRole() {
            return this.role;
        }

        public final String getName() {
            return this.name;
        }

        public final String getRef() {
            return this.ref;
        }
    }

    public final List<Item> match(List<JsonObject> elements, String role, String text) {
        String str;
        String contentOrNull;
        String contentOrNull2;
        String contentOrNull3;
        Intrinsics.checkNotNullParameter(elements, "elements");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        for (JsonObject jsonObject : elements) {
            Object obj = jsonObject.get((Object) InterfacesKt.DESCRIBED_ROLE);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            String str2 = (jsonPrimitive == null || (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) ? "" : contentOrNull3;
            Object obj2 = jsonObject.get((Object) "name");
            JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            String str3 = (jsonPrimitive2 == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) ? "" : contentOrNull2;
            Object obj3 = jsonObject.get((Object) "actionRef");
            JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
            if (jsonPrimitive3 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null) {
                Object obj4 = jsonObject.get((Object) "ref");
                JsonPrimitive jsonPrimitive4 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                String contentOrNull4 = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null;
                str = contentOrNull4 == null ? "" : contentOrNull4;
            } else {
                str = contentOrNull;
            }
            boolean z = true;
            boolean z2 = role == null || Intrinsics.areEqual(str2, role);
            if (text != null && !StringsKt.contains$default((CharSequence) str3, (CharSequence) text, false, 2, (Object) null)) {
                z = false;
            }
            if (z2 && z) {
                String str4 = str2 + "|" + str3;
                int iIntValue = ((Number) linkedHashMap.getOrDefault(str4, 0)).intValue();
                linkedHashMap.put(str4, Integer.valueOf(iIntValue + 1));
                arrayList.add(new Item(str4, iIntValue, str2, str3, str));
            }
        }
        return arrayList;
    }
}
