package com.wangzan101.mika.core.cap.web;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.ScreenPortKt;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ElementFusion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001:\n89:;<=>?@AB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0002J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0017J(\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a0\u00192\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\"\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00142\u0006\u0010\u001d\u001a\u00020\u001cJ\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0015J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u0016\u001a\u00020\u0017J\"\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u00192\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0014H\u0002J\u000e\u0010#\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u0017J\"\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\b\u0010\u0010\u001a\u0004\u0018\u00010\u001c2\u0006\u0010(\u001a\u00020\u0012H\u0002J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J,\u0010+\u001a\u00020\u00122\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\u00192\u0006\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u001cH\u0002J$\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u00142\f\u00101\u001a\b\u0012\u0004\u0012\u0002000\u00142\u0006\u0010/\u001a\u00020\u0005H\u0002J\u0010\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000bH\u0002J \u00104\u001a\u0002052\u0006\u0010'\u001a\u00020&2\u0006\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementFusion;", "", "<init>", "()V", "DEFAULT_BUDGET", "", "MAX_CANDIDATES", "MAX_LISTENER_PROBES", "NAME_CHARS", "CLICK_ROLES", "", "", "EDIT_ROLES", "KEEP_PAGE_ROLES", "NON_INTERACTIVE_ROLES", InterfacesKt.DESCRIBED_ROLE, "ax", "interactive", "", "candidates", "", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Candidate;", "input", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Input;", "placeholders", "", "Lkotlin/Pair;", "subtreeIds", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$AxNode;", "node", "clip", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Box;", "c", "listenerProbes", "axByBackend", "fuse", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Result;", "merge", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "e", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "axOnly", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Extra;", "isAncestor", "nodes", "outer", "inner", "budget", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Item;", McpCategory.ALL, "cut", "s", "rectOf", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Rect;", "w", "h", "AxNode", "Box", "Frame", "Origin", "Input", "Result", "Candidate", "Item", "Extra", "Rect", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ElementFusion {
    public static final int DEFAULT_BUDGET = 400;
    public static final int MAX_CANDIDATES = 60;
    public static final int MAX_LISTENER_PROBES = 40;
    private static final int NAME_CHARS = 80;
    public static final ElementFusion INSTANCE = new ElementFusion();
    private static final Set<String> CLICK_ROLES = SetsKt.setOf((Object[]) new String[]{"link", "button", "checkbox", "radio", "combobox", "switch", "tab", "menuitem", "option", "slider", "menuitemcheckbox", "menuitemradio", "treeitem", "listbox"});
    private static final Set<String> EDIT_ROLES = SetsKt.setOf("textbox");
    private static final Set<String> KEEP_PAGE_ROLES = SetsKt.setOf((Object[]) new String[]{"file", "frame"});
    private static final Set<String> NON_INTERACTIVE_ROLES = SetsKt.setOf((Object[]) new String[]{"heading", "image"});

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementFusion$Origin;", "", "<init>", "(Ljava/lang/String;I)V", "PAGE", "BOTH", "AX", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Origin {
        PAGE,
        BOTH,
        AX;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Origin> getEntries() {
            return $ENTRIES;
        }
    }

    private ElementFusion() {
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003Jr\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0007HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementFusion$AxNode;", "", "id", "", "parent", "frameId", "order", "", "backendId", InterfacesKt.DESCRIBED_ROLE, "name", "ignored", "", "states", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Set;)V", "getId", "()Ljava/lang/String;", "getParent", "getFrameId", "getOrder", "()I", "getBackendId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRole", "getName", "getIgnored", "()Z", "getStates", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Set;)Lcom/wangzan101/mika/core/cap/web/ElementFusion$AxNode;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AxNode {
        private final Integer backendId;
        private final String frameId;
        private final String id;
        private final boolean ignored;
        private final String name;
        private final int order;
        private final String parent;
        private final String role;
        private final Set<String> states;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParent() {
            return this.parent;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFrameId() {
            return this.frameId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getOrder() {
            return this.order;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getBackendId() {
            return this.backendId;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getRole() {
            return this.role;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getIgnored() {
            return this.ignored;
        }

        public final Set<String> component9() {
            return this.states;
        }

        public final AxNode copy(String id, String parent, String frameId, int order, Integer backendId, String role, String name, boolean ignored, Set<String> states) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(frameId, "frameId");
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(states, "states");
            return new AxNode(id, parent, frameId, order, backendId, role, name, ignored, states);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AxNode)) {
                return false;
            }
            AxNode axNode = (AxNode) other;
            return Intrinsics.areEqual(this.id, axNode.id) && Intrinsics.areEqual(this.parent, axNode.parent) && Intrinsics.areEqual(this.frameId, axNode.frameId) && this.order == axNode.order && Intrinsics.areEqual(this.backendId, axNode.backendId) && Intrinsics.areEqual(this.role, axNode.role) && Intrinsics.areEqual(this.name, axNode.name) && this.ignored == axNode.ignored && Intrinsics.areEqual(this.states, axNode.states);
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.parent;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.frameId.hashCode()) * 31) + Integer.hashCode(this.order)) * 31;
            Integer num = this.backendId;
            return ((((((((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + this.role.hashCode()) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.ignored)) * 31) + this.states.hashCode();
        }

        public String toString() {
            return "AxNode(id=" + this.id + ", parent=" + this.parent + ", frameId=" + this.frameId + ", order=" + this.order + ", backendId=" + this.backendId + ", role=" + this.role + ", name=" + this.name + ", ignored=" + this.ignored + ", states=" + this.states + ")";
        }

        public AxNode(String id, String str, String frameId, int i, Integer num, String role, String name, boolean z, Set<String> states) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(frameId, "frameId");
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(states, "states");
            this.id = id;
            this.parent = str;
            this.frameId = frameId;
            this.order = i;
            this.backendId = num;
            this.role = role;
            this.name = name;
            this.ignored = z;
            this.states = states;
        }

        public final String getId() {
            return this.id;
        }

        public final String getParent() {
            return this.parent;
        }

        public final String getFrameId() {
            return this.frameId;
        }

        public final int getOrder() {
            return this.order;
        }

        public final Integer getBackendId() {
            return this.backendId;
        }

        public final String getRole() {
            return this.role;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getIgnored() {
            return this.ignored;
        }

        public /* synthetic */ AxNode(String str, String str2, String str3, int i, Integer num, String str4, String str5, boolean z, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, i, num, str4, str5, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? SetsKt.emptySet() : set);
        }

        public final Set<String> getStates() {
            return this.states;
        }
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementFusion$Box;", "", "l", "", "t", "r", "b", "<init>", "(DDDD)V", "getL", "()D", "getT", "getR", "getB", "cx", "getCx", "cy", "getCy", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Box {
        private final double b;
        private final double l;
        private final double r;
        private final double t;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getL() {
            return this.l;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getT() {
            return this.t;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getR() {
            return this.r;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getB() {
            return this.b;
        }

        public final Box copy(double l, double t, double r, double b) {
            return new Box(l, t, r, b);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Box)) {
                return false;
            }
            Box box = (Box) other;
            return Double.compare(this.l, box.l) == 0 && Double.compare(this.t, box.t) == 0 && Double.compare(this.r, box.r) == 0 && Double.compare(this.b, box.b) == 0;
        }

        public int hashCode() {
            return (((((Double.hashCode(this.l) * 31) + Double.hashCode(this.t)) * 31) + Double.hashCode(this.r)) * 31) + Double.hashCode(this.b);
        }

        public String toString() {
            return "Box(l=" + this.l + ", t=" + this.t + ", r=" + this.r + ", b=" + this.b + ")";
        }

        public Box(double d, double d2, double d3, double d4) {
            this.l = d;
            this.t = d2;
            this.r = d3;
            this.b = d4;
        }

        public final double getB() {
            return this.b;
        }

        public final double getL() {
            return this.l;
        }

        public final double getR() {
            return this.r;
        }

        public final double getT() {
            return this.t;
        }

        public final double getCx() {
            return (this.l + this.r) / ((double) 2);
        }

        public final double getCy() {
            return (this.t + this.b) / ((double) 2);
        }
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementFusion$Frame;", "", "id", "", "parent", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getParent", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Frame {
        private final String id;
        private final String parent;

        public static /* synthetic */ Frame copy$default(Frame frame, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = frame.id;
            }
            if ((i & 2) != 0) {
                str2 = frame.parent;
            }
            return frame.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParent() {
            return this.parent;
        }

        public final Frame copy(String id, String parent) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Frame(id, parent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Frame)) {
                return false;
            }
            Frame frame = (Frame) other;
            return Intrinsics.areEqual(this.id, frame.id) && Intrinsics.areEqual(this.parent, frame.parent);
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.parent;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Frame(id=" + this.id + ", parent=" + this.parent + ")";
        }

        public Frame(String id, String str) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.parent = str;
        }

        public final String getId() {
            return this.id;
        }

        public final String getParent() {
            return this.parent;
        }
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0017\u0018\u00002\u00020\u0001B»\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\b\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\b\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0016\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0017\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u0018\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)¨\u0006,"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementFusion$Input;", "", "page", "", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "pageIds", "", "owners", "", "", "frames", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Frame;", "ax", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$AxNode;", "boxes", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Box;", "onTop", "", "listeners", "", "scale", "", "width", "height", "budget", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;DIII)V", "getPage", "()Ljava/util/List;", "getPageIds", "getOwners", "()Ljava/util/Map;", "getFrames", "getAx", "getBoxes", "getOnTop", "getListeners", "()Ljava/util/Set;", "getScale", "()D", "getWidth", "()I", "getHeight", "getBudget", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Input {
        private final List<AxNode> ax;
        private final Map<Integer, Box> boxes;
        private final int budget;
        private final List<Frame> frames;
        private final int height;
        private final Set<Integer> listeners;
        private final Map<Integer, Boolean> onTop;
        private final Map<Integer, String> owners;
        private final List<UiElement> page;
        private final List<Integer> pageIds;
        private final double scale;
        private final int width;

        public Input(List<UiElement> page, List<Integer> pageIds, Map<Integer, String> owners, List<Frame> frames, List<AxNode> ax, Map<Integer, Box> boxes, Map<Integer, Boolean> onTop, Set<Integer> listeners, double d, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(page, "page");
            Intrinsics.checkNotNullParameter(pageIds, "pageIds");
            Intrinsics.checkNotNullParameter(owners, "owners");
            Intrinsics.checkNotNullParameter(frames, "frames");
            Intrinsics.checkNotNullParameter(ax, "ax");
            Intrinsics.checkNotNullParameter(boxes, "boxes");
            Intrinsics.checkNotNullParameter(onTop, "onTop");
            Intrinsics.checkNotNullParameter(listeners, "listeners");
            this.page = page;
            this.pageIds = pageIds;
            this.owners = owners;
            this.frames = frames;
            this.ax = ax;
            this.boxes = boxes;
            this.onTop = onTop;
            this.listeners = listeners;
            this.scale = d;
            this.width = i;
            this.height = i2;
            this.budget = i3;
        }

        public final List<UiElement> getPage() {
            return this.page;
        }

        public final List<Integer> getPageIds() {
            return this.pageIds;
        }

        public /* synthetic */ Input(List list, List list2, Map map, List list3, List list4, Map map2, Map map3, Set set, double d, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, list2, (i4 & 4) != 0 ? MapsKt.emptyMap() : map, (i4 & 8) != 0 ? CollectionsKt.emptyList() : list3, (i4 & 16) != 0 ? CollectionsKt.emptyList() : list4, (i4 & 32) != 0 ? MapsKt.emptyMap() : map2, (i4 & 64) != 0 ? MapsKt.emptyMap() : map3, (i4 & 128) != 0 ? SetsKt.emptySet() : set, (i4 & 256) != 0 ? 1.0d : d, i, i2, (i4 & 2048) != 0 ? 400 : i3);
        }

        public final Map<Integer, String> getOwners() {
            return this.owners;
        }

        public final List<Frame> getFrames() {
            return this.frames;
        }

        public final List<AxNode> getAx() {
            return this.ax;
        }

        public final Map<Integer, Box> getBoxes() {
            return this.boxes;
        }

        public final Map<Integer, Boolean> getOnTop() {
            return this.onTop;
        }

        public final Set<Integer> getListeners() {
            return this.listeners;
        }

        public final double getScale() {
            return this.scale;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getBudget() {
            return this.budget;
        }
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001Bm\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementFusion$Result;", "", "elements", "", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "pageRefs", "", "", "backendIds", "", "origins", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Origin;", "frameOwners", "omitted", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;I)V", "getElements", "()Ljava/util/List;", "getPageRefs", "()Ljava/util/Map;", "getBackendIds", "getOrigins", "getFrameOwners", "getOmitted", "()I", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result {
        private final Map<String, Integer> backendIds;
        private final List<UiElement> elements;
        private final Map<String, Integer> frameOwners;
        private final int omitted;
        private final Map<String, Origin> origins;
        private final Map<String, String> pageRefs;

        /* JADX WARN: Multi-variable type inference failed */
        public Result(List<UiElement> elements, Map<String, String> pageRefs, Map<String, Integer> backendIds, Map<String, ? extends Origin> origins, Map<String, Integer> frameOwners, int i) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            Intrinsics.checkNotNullParameter(pageRefs, "pageRefs");
            Intrinsics.checkNotNullParameter(backendIds, "backendIds");
            Intrinsics.checkNotNullParameter(origins, "origins");
            Intrinsics.checkNotNullParameter(frameOwners, "frameOwners");
            this.elements = elements;
            this.pageRefs = pageRefs;
            this.backendIds = backendIds;
            this.origins = origins;
            this.frameOwners = frameOwners;
            this.omitted = i;
        }

        public final List<UiElement> getElements() {
            return this.elements;
        }

        public final Map<String, String> getPageRefs() {
            return this.pageRefs;
        }

        public final Map<String, Integer> getBackendIds() {
            return this.backendIds;
        }

        public final Map<String, Origin> getOrigins() {
            return this.origins;
        }

        public final Map<String, Integer> getFrameOwners() {
            return this.frameOwners;
        }

        public final int getOmitted() {
            return this.omitted;
        }
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementFusion$Candidate;", "", "node", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$AxNode;", "placeholder", "", "ownerId", "<init>", "(Lcom/wangzan101/mika/core/cap/web/ElementFusion$AxNode;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getNode", "()Lcom/wangzan101/mika/core/cap/web/ElementFusion$AxNode;", "getPlaceholder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOwnerId", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Candidate {
        private final AxNode node;
        private final Integer ownerId;
        private final Integer placeholder;

        public Candidate(AxNode node, Integer num, Integer num2) {
            Intrinsics.checkNotNullParameter(node, "node");
            this.node = node;
            this.placeholder = num;
            this.ownerId = num2;
        }

        public final AxNode getNode() {
            return this.node;
        }

        public final Integer getOwnerId() {
            return this.ownerId;
        }

        public final Integer getPlaceholder() {
            return this.placeholder;
        }
    }

    public final String role(String ax) {
        Intrinsics.checkNotNullParameter(ax, "ax");
        if (Intrinsics.areEqual(ax, "searchbox") || Intrinsics.areEqual(ax, "spinbutton")) {
            return "textbox";
        }
        if (Intrinsics.areEqual(ax, "img")) {
            return "image";
        }
        if (Intrinsics.areEqual(ax, "PopUpButton")) {
            return "combobox";
        }
        if (Intrinsics.areEqual(ax, "DisclosureTriangle") || Intrinsics.areEqual(ax, "ToggleButton")) {
            return "button";
        }
        if (Intrinsics.areEqual(ax, "Iframe") || Intrinsics.areEqual(ax, "IframePresentational")) {
            return "frame";
        }
        if (CLICK_ROLES.contains(ax) || EDIT_ROLES.contains(ax) || NON_INTERACTIVE_ROLES.contains(ax)) {
            return ax;
        }
        return null;
    }

    private final boolean interactive(String role) {
        return role != null && (CLICK_ROLES.contains(role) || EDIT_ROLES.contains(role));
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0197, code lost:
    
        r10 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.wangzan101.mika.core.cap.web.ElementFusion.Candidate> candidates(com.wangzan101.mika.core.cap.web.ElementFusion.Input r14) {
        /*
            Method dump skipped, instruction units count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.web.ElementFusion.candidates(com.wangzan101.mika.core.cap.web.ElementFusion$Input):java.util.List");
    }

    private final Map<String, Pair<Integer, Integer>> placeholders(Input input) {
        String str;
        HashMap map = new HashMap();
        int i = 0;
        for (Object obj : input.getPageIds()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Integer num = (Integer) obj;
            if (num != null && Intrinsics.areEqual(input.getPage().get(i).getRole(), "frame") && (str = input.getOwners().get(num)) != null) {
                map.put(str, TuplesKt.to(Integer.valueOf(i), num));
            }
            i = i2;
        }
        if (map.isEmpty()) {
            return map;
        }
        List<Frame> frames = input.getFrames();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(frames, 10)), 16));
        for (Frame frame : frames) {
            Pair pair = TuplesKt.to(frame.getId(), frame.getParent());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        HashMap map2 = new HashMap();
        List<Frame> frames2 = input.getFrames();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(frames2, 10));
        Iterator<T> it = frames2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Frame) it.next()).getId());
        }
        Set setKeySet = map.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (String str2 : CollectionsKt.plus((Collection) arrayList, (Iterable) setKeySet)) {
            int i3 = 0;
            String str3 = str2;
            while (str3 != null) {
                int i4 = i3 + 1;
                if (i3 >= 32) {
                    break;
                }
                Pair pair2 = (Pair) map.get(str3);
                if (pair2 != null) {
                    map2.put(str2, pair2);
                }
                if (map2.containsKey(str2)) {
                    break;
                }
                str3 = (String) linkedHashMap.get(str3);
                i3 = i4;
            }
        }
        return map2;
    }

    public final Set<Integer> subtreeIds(List<AxNode> ax, AxNode node) {
        Intrinsics.checkNotNullParameter(ax, "ax");
        Intrinsics.checkNotNullParameter(node, "node");
        ArrayList arrayList = new ArrayList();
        for (Object obj : ax) {
            if (Intrinsics.areEqual(((AxNode) obj).getFrameId(), node.getFrameId())) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            String parent = ((AxNode) obj2).getParent();
            Object obj3 = linkedHashMap.get(parent);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap.put(parent, obj3);
            }
            ((List) obj3).add(obj2);
        }
        HashSet hashSet = new HashSet();
        ArrayDeque arrayDeque = new ArrayDeque(CollectionsKt.listOf(node));
        while (!arrayDeque.isEmpty() && hashSet.size() < 500) {
            AxNode axNode = (AxNode) arrayDeque.removeLast();
            Integer backendId = axNode.getBackendId();
            if (backendId != null) {
                hashSet.add(backendId);
            }
            List list = (List) linkedHashMap.get(axNode.getId());
            if (list != null) {
                arrayDeque.addAll(list);
            }
        }
        return hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0050  */
    public final Box clip(Input input, Candidate c) {
        Rect rect;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(c, "c");
        Double dValueOf = Double.valueOf(input.getScale());
        if (dValueOf.doubleValue() <= 0.0d) {
            dValueOf = null;
        }
        double dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : 1.0d;
        Integer placeholder = c.getPlaceholder();
        if (placeholder != null) {
            rect = INSTANCE.rectOf(input.getPage().get(placeholder.intValue()), input.getWidth(), input.getHeight());
            if (rect == null) {
                rect = new Rect(0.0d, 0.0d, input.getWidth(), input.getHeight());
            }
        } else {
            rect = new Rect(0.0d, 0.0d, input.getWidth(), input.getHeight());
        }
        return new Box(rect.getL() / dDoubleValue, rect.getT() / dDoubleValue, rect.getR() / dDoubleValue, rect.getB() / dDoubleValue);
    }

    public final List<Integer> listenerProbes(Input input) {
        Intrinsics.checkNotNullParameter(input, "input");
        Map<Integer, AxNode> mapAxByBackend = axByBackend(input.getAx());
        IntRange indices = CollectionsKt.getIndices(input.getPage());
        ArrayList arrayList = new ArrayList();
        for (Integer num : indices) {
            int iIntValue = num.intValue();
            UiElement uiElement = input.getPage().get(iIntValue);
            Integer num2 = (Integer) CollectionsKt.getOrNull(input.getPageIds(), iIntValue);
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                if (!uiElement.getClickable() && !uiElement.getEditable() && (Intrinsics.areEqual(uiElement.getRole(), "text") || Intrinsics.areEqual(uiElement.getRole(), "image"))) {
                    ElementFusion elementFusion = INSTANCE;
                    AxNode axNode = mapAxByBackend.get(Integer.valueOf(iIntValue2));
                    String strRole = null;
                    if (axNode != null) {
                        if (!Boolean.valueOf(!axNode.getIgnored()).booleanValue()) {
                            axNode = null;
                        }
                        if (axNode != null) {
                            strRole = elementFusion.role(axNode.getRole());
                        }
                    }
                    if (!elementFusion.interactive(strRole)) {
                        arrayList.add(num);
                    }
                }
            }
        }
        return CollectionsKt.take(arrayList, 40);
    }

    private final Map<Integer, AxNode> axByBackend(List<AxNode> ax) {
        HashMap map = new HashMap();
        for (AxNode axNode : ax) {
            Integer backendId = axNode.getBackendId();
            if (backendId != null) {
                int iIntValue = backendId.intValue();
                AxNode axNode2 = (AxNode) map.get(Integer.valueOf(iIntValue));
                if (axNode2 == null || (axNode2.getIgnored() && !axNode.getIgnored())) {
                    map.put(Integer.valueOf(iIntValue), axNode);
                }
            }
        }
        return map;
    }

    public final Result fuse(Input input) {
        List listSortedWith;
        Object next;
        int iIntValue;
        AxNode axNode;
        Intrinsics.checkNotNullParameter(input, "input");
        Map<Integer, AxNode> mapAxByBackend = axByBackend(input.getAx());
        List<UiElement> page = input.getPage();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(page, 10));
        Iterator<T> it = page.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UiElement uiElement = (UiElement) next2;
            Integer num = (Integer) CollectionsKt.getOrNull(input.getPageIds(), i);
            arrayList.add(new Item(INSTANCE.merge(uiElement, num != null ? mapAxByBackend.get(Integer.valueOf(num.intValue())) : null, num != null && input.getListeners().contains(num)), num, uiElement.getRef(), (num != null ? mapAxByBackend.get(Integer.valueOf(num.intValue())) : null) != null ? Origin.BOTH : Origin.PAGE, null));
            i = i2;
        }
        ArrayList arrayList2 = arrayList;
        List<Extra> listAxOnly = axOnly(input);
        HashMap map = new HashMap();
        int i3 = 0;
        for (Object obj : input.getPageIds()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Integer num2 = (Integer) obj;
            if (num2 != null && (axNode = mapAxByBackend.get(Integer.valueOf(num2.intValue()))) != null) {
                map.put(Integer.valueOf(i3), TuplesKt.to(axNode.getFrameId(), Integer.valueOf(axNode.getOrder())));
            }
            i3 = i4;
        }
        List<Extra> list = listAxOnly;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : list) {
            Extra extra = (Extra) obj2;
            Integer placeholder = extra.getPlaceholder();
            if (placeholder != null) {
                iIntValue = placeholder.intValue();
            } else {
                Set setEntrySet = map.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : setEntrySet) {
                    Map.Entry entry = (Map.Entry) obj3;
                    if (Intrinsics.areEqual(((Pair) entry.getValue()).getFirst(), extra.getNode().getFrameId()) && ((Number) ((Pair) entry.getValue()).getSecond()).intValue() < extra.getNode().getOrder()) {
                        arrayList3.add(obj3);
                    }
                }
                Iterator it2 = arrayList3.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        int iIntValue2 = ((Number) ((Pair) ((Map.Entry) next).getValue()).getSecond()).intValue();
                        do {
                            Object next3 = it2.next();
                            int iIntValue3 = ((Number) ((Pair) ((Map.Entry) next3).getValue()).getSecond()).intValue();
                            if (iIntValue2 < iIntValue3) {
                                next = next3;
                                iIntValue2 = iIntValue3;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next = null;
                }
                Map.Entry entry2 = (Map.Entry) next;
                Integer num3 = entry2 != null ? (Integer) entry2.getKey() : null;
                iIntValue = num3 != null ? num3.intValue() : input.getPage().size() - 1;
            }
            Integer numValueOf = Integer.valueOf(iIntValue);
            Object obj4 = linkedHashMap.get(numValueOf);
            if (obj4 == null) {
                obj4 = (List) new ArrayList();
                linkedHashMap.put(numValueOf, obj4);
            }
            ((List) obj4).add(obj2);
        }
        ArrayList arrayList4 = new ArrayList();
        if (input.getPage().isEmpty()) {
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList4.add(((Extra) it3.next()).getItem());
            }
        }
        int i5 = 0;
        for (Object obj5 : arrayList2) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ArrayList arrayList5 = arrayList4;
            arrayList5.add((Item) obj5);
            List list2 = (List) linkedHashMap.get(Integer.valueOf(i5));
            if (list2 != null && (listSortedWith = CollectionsKt.sortedWith(list2, new Comparator() { // from class: com.wangzan101.mika.core.cap.web.ElementFusion$fuse$lambda$35$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((ElementFusion.Extra) t).getNode().getOrder()), Integer.valueOf(((ElementFusion.Extra) t2).getNode().getOrder()));
                }
            })) != null) {
                Iterator it4 = listSortedWith.iterator();
                while (it4.hasNext()) {
                    arrayList5.add(((Extra) it4.next()).getItem());
                }
            }
            i5 = i6;
        }
        List<Item> listBudget = budget(arrayList4, input.getBudget());
        ArrayList arrayList6 = new ArrayList(listBudget.size());
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        int i7 = 0;
        for (Object obj6 : listBudget) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Item item = (Item) obj6;
            String str = "@e" + i8;
            UiElement element = item.getElement();
            arrayList6.add(element.copy((130941 & 1) != 0 ? element.ref : str, (130941 & 2) != 0 ? element.role : null, (130941 & 4) != 0 ? element.name : null, (130941 & 8) != 0 ? element.centerX : 0, (130941 & 16) != 0 ? element.centerY : 0, (130941 & 32) != 0 ? element.bounds : null, (130941 & 64) != 0 ? element.resourceId : null, (130941 & 128) != 0 ? element.clickable : false, (130941 & 256) != 0 ? element.editable : false, (130941 & 512) != 0 ? element.scrollable : false, (130941 & 1024) != 0 ? element.hint : false, (130941 & 2048) != 0 ? element.focused : false, (130941 & 4096) != 0 ? element.keyShortcuts : null, (130941 & 8192) != 0 ? element.secret : false, (130941 & 16384) != 0 ? element.placeholder : null, (130941 & 32768) != 0 ? element.searchField : false, (130941 & 65536) != 0 ? element.states : null));
            String pageRef = item.getPageRef();
            if (pageRef != null) {
                map2.put(str, pageRef);
            }
            Integer backendId = item.getBackendId();
            if (backendId != null) {
                map3.put(str, Integer.valueOf(backendId.intValue()));
            }
            Integer ownerId = item.getOwnerId();
            if (ownerId != null) {
                map5.put(str, Integer.valueOf(ownerId.intValue()));
            }
            map4.put(str, item.getOrigin());
            i7 = i8;
        }
        return new Result(arrayList6, map2, map3, map4, map5, arrayList4.size() - listBudget.size());
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementFusion$Item;", "", InterfacesKt.DESCRIBED_ELEMENT, "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "backendId", "", "pageRef", "", "origin", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Origin;", "ownerId", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/UiElement;Ljava/lang/Integer;Ljava/lang/String;Lcom/wangzan101/mika/core/cap/web/ElementFusion$Origin;Ljava/lang/Integer;)V", "getElement", "()Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "getBackendId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPageRef", "()Ljava/lang/String;", "getOrigin", "()Lcom/wangzan101/mika/core/cap/web/ElementFusion$Origin;", "getOwnerId", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Item {
        private final Integer backendId;
        private final UiElement element;
        private final Origin origin;
        private final Integer ownerId;
        private final String pageRef;

        public Item(UiElement element, Integer num, String str, Origin origin, Integer num2) {
            Intrinsics.checkNotNullParameter(element, "element");
            Intrinsics.checkNotNullParameter(origin, "origin");
            this.element = element;
            this.backendId = num;
            this.pageRef = str;
            this.origin = origin;
            this.ownerId = num2;
        }

        public final Integer getBackendId() {
            return this.backendId;
        }

        public final UiElement getElement() {
            return this.element;
        }

        public final Origin getOrigin() {
            return this.origin;
        }

        public final Integer getOwnerId() {
            return this.ownerId;
        }

        public final String getPageRef() {
            return this.pageRef;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementFusion$Extra;", "", "node", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$AxNode;", "placeholder", "", "item", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Item;", "<init>", "(Lcom/wangzan101/mika/core/cap/web/ElementFusion$AxNode;Ljava/lang/Integer;Lcom/wangzan101/mika/core/cap/web/ElementFusion$Item;)V", "getNode", "()Lcom/wangzan101/mika/core/cap/web/ElementFusion$AxNode;", "getPlaceholder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getItem", "()Lcom/wangzan101/mika/core/cap/web/ElementFusion$Item;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Extra {
        private final Item item;
        private final AxNode node;
        private final Integer placeholder;

        public Extra(AxNode node, Integer num, Item item) {
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(item, "item");
            this.node = node;
            this.placeholder = num;
            this.item = item;
        }

        public final Item getItem() {
            return this.item;
        }

        public final AxNode getNode() {
            return this.node;
        }

        public final Integer getPlaceholder() {
            return this.placeholder;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:60:0x0121  */
    /* JADX WARN: Code duplicated, block: B:70:0x0142  */
    /* JADX WARN: Code duplicated, block: B:77:0x0158  */
    /* JADX WARN: Code duplicated, block: B:81:0x0174  */
    /* JADX WARN: Code duplicated, block: B:88:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x016e A[SYNTHETIC] */
    private final UiElement merge(UiElement e, AxNode ax, boolean listener) {
        String role;
        String str;
        String strCut;
        String name;
        boolean zContains;
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        UiElement uiElementCopy = (!listener || e.getClickable() || e.getEditable() || !(Intrinsics.areEqual(e.getRole(), "text") || Intrinsics.areEqual(e.getRole(), "image"))) ? e : e.copy((130941 & 1) != 0 ? e.ref : null, (130941 & 2) != 0 ? e.role : Intrinsics.areEqual(e.getRole(), "text") ? "button" : e.getRole(), (130941 & 4) != 0 ? e.name : null, (130941 & 8) != 0 ? e.centerX : 0, (130941 & 16) != 0 ? e.centerY : 0, (130941 & 32) != 0 ? e.bounds : null, (130941 & 64) != 0 ? e.resourceId : null, (130941 & 128) != 0 ? e.clickable : true, (130941 & 256) != 0 ? e.editable : false, (130941 & 512) != 0 ? e.scrollable : false, (130941 & 1024) != 0 ? e.hint : false, (130941 & 2048) != 0 ? e.focused : false, (130941 & 4096) != 0 ? e.keyShortcuts : null, (130941 & 8192) != 0 ? e.secret : false, (130941 & 16384) != 0 ? e.placeholder : null, (130941 & 32768) != 0 ? e.searchField : false, (130941 & 65536) != 0 ? e.states : null);
        if (ax == null || ax.getIgnored()) {
            return uiElementCopy;
        }
        String strRole = role(ax.getRole());
        if (KEEP_PAGE_ROLES.contains(uiElementCopy.getRole()) || strRole == null || Intrinsics.areEqual(strRole, "frame")) {
            role = uiElementCopy.getRole();
        } else {
            if (interactive(strRole) || Intrinsics.areEqual(uiElementCopy.getRole(), "text")) {
                str = strRole;
            } else {
                role = uiElementCopy.getRole();
            }
            strCut = cut(ax.getName());
            if (!uiElementCopy.getEditable() || SetsKt.setOf((Object[]) new String[]{"textbox", "combobox", "slider"}).contains(uiElementCopy.getRole()) || EDIT_ROLES.contains(str)) {
                name = uiElementCopy.getName();
                if (!StringsKt.isBlank(name)) {
                    strCut = name;
                }
                strCut = strCut;
            } else if (StringsKt.isBlank(strCut)) {
                strCut = uiElementCopy.getName();
            }
            String str2 = strCut;
            zContains = ax.getStates().contains(UiStates.DISABLED);
            boolean zContains2 = ax.getStates().contains("readonly");
            if (zContains && (uiElementCopy.getClickable() || CLICK_ROLES.contains(str))) {
                z = true;
            } else {
                z = false;
            }
            if (zContains && !zContains2 && (uiElementCopy.getEditable() || (EDIT_ROLES.contains(str) && ax.getStates().contains("editable")))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!uiElementCopy.getFocused() || ax.getStates().contains("focused")) {
                z3 = true;
            } else {
                z3 = false;
            }
            Set<String> states = uiElementCopy.getStates();
            Set<String> states2 = ax.getStates();
            arrayList = new ArrayList();
            for (Object obj : states2) {
                if (UiStates.INSTANCE.getALL().contains((String) obj)) {
                    arrayList.add(obj);
                }
            }
            return uiElementCopy.copy((130941 & 1) != 0 ? uiElementCopy.ref : null, (130941 & 2) != 0 ? uiElementCopy.role : str, (130941 & 4) != 0 ? uiElementCopy.name : str2, (130941 & 8) != 0 ? uiElementCopy.centerX : 0, (130941 & 16) != 0 ? uiElementCopy.centerY : 0, (130941 & 32) != 0 ? uiElementCopy.bounds : null, (130941 & 64) != 0 ? uiElementCopy.resourceId : null, (130941 & 128) != 0 ? uiElementCopy.clickable : z, (130941 & 256) != 0 ? uiElementCopy.editable : z2, (130941 & 512) != 0 ? uiElementCopy.scrollable : false, (130941 & 1024) != 0 ? uiElementCopy.hint : false, (130941 & 2048) != 0 ? uiElementCopy.focused : z3, (130941 & 4096) != 0 ? uiElementCopy.keyShortcuts : null, (130941 & 8192) != 0 ? uiElementCopy.secret : false, (130941 & 16384) != 0 ? uiElementCopy.placeholder : null, (130941 & 32768) != 0 ? uiElementCopy.searchField : false, (130941 & 65536) != 0 ? uiElementCopy.states : SetsKt.plus((Set) states, (Iterable) arrayList));
        }
        str = role;
        strCut = cut(ax.getName());
        if (!uiElementCopy.getEditable()) {
            name = uiElementCopy.getName();
            if (!StringsKt.isBlank(name)) {
                strCut = name;
            }
            strCut = strCut;
        } else {
            name = uiElementCopy.getName();
            if (!StringsKt.isBlank(name)) {
                strCut = name;
            }
            strCut = strCut;
        }
        String str3 = strCut;
        zContains = ax.getStates().contains(UiStates.DISABLED);
        boolean zContains3 = ax.getStates().contains("readonly");
        if (zContains) {
            z = false;
        } else {
            z = false;
        }
        if (zContains) {
            z2 = false;
        } else {
            z2 = false;
        }
        if (uiElementCopy.getFocused()) {
            z3 = true;
        } else {
            z3 = true;
        }
        Set<String> states3 = uiElementCopy.getStates();
        Set<String> states4 = ax.getStates();
        arrayList = new ArrayList();
        while (r1.hasNext()) {
            if (UiStates.INSTANCE.getALL().contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return uiElementCopy.copy((130941 & 1) != 0 ? uiElementCopy.ref : null, (130941 & 2) != 0 ? uiElementCopy.role : str, (130941 & 4) != 0 ? uiElementCopy.name : str3, (130941 & 8) != 0 ? uiElementCopy.centerX : 0, (130941 & 16) != 0 ? uiElementCopy.centerY : 0, (130941 & 32) != 0 ? uiElementCopy.bounds : null, (130941 & 64) != 0 ? uiElementCopy.resourceId : null, (130941 & 128) != 0 ? uiElementCopy.clickable : z, (130941 & 256) != 0 ? uiElementCopy.editable : z2, (130941 & 512) != 0 ? uiElementCopy.scrollable : false, (130941 & 1024) != 0 ? uiElementCopy.hint : false, (130941 & 2048) != 0 ? uiElementCopy.focused : z3, (130941 & 4096) != 0 ? uiElementCopy.keyShortcuts : null, (130941 & 8192) != 0 ? uiElementCopy.secret : false, (130941 & 16384) != 0 ? uiElementCopy.placeholder : null, (130941 & 32768) != 0 ? uiElementCopy.searchField : false, (130941 & 65536) != 0 ? uiElementCopy.states : SetsKt.plus((Set) states3, (Iterable) arrayList));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0308 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x030a  */
    /* JADX WARN: Code duplicated, block: B:110:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:113:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:116:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:121:0x03da  */
    /* JADX WARN: Code duplicated, block: B:125:0x0405  */
    /* JADX WARN: Code duplicated, block: B:127:0x0418  */
    /* JADX WARN: Code duplicated, block: B:131:0x0427  */
    /* JADX WARN: Code duplicated, block: B:136:0x0440  */
    /* JADX WARN: Code duplicated, block: B:163:0x0274 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x032f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x041b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x032b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:90:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:92:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:98:0x02f4  */
    private final List<Extra> axOnly(Input input) {
        Rect rect;
        Iterator<Candidate> it;
        Rect rect2;
        Rect rectIntersect;
        String strRole;
        Iterator it2;
        ArrayList arrayList;
        Iterator it3;
        Extra extra;
        boolean zEquals;
        ElementFusion elementFusion;
        Map<String, AxNode> mapEmptyMap;
        boolean zContains;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        boolean z3;
        ElementFusion elementFusion2 = this;
        int width = input.getWidth();
        int height = input.getHeight();
        Rect rect3 = new Rect(0.0d, 0.0d, width, height);
        List<UiElement> page = input.getPage();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(page, 10));
        Iterator<T> it4 = page.iterator();
        while (it4.hasNext()) {
            arrayList3.add(INSTANCE.rectOf((UiElement) it4.next(), width, height));
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        List<AxNode> ax = input.getAx();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : ax) {
            String frameId = ((AxNode) obj).getFrameId();
            Object obj2 = linkedHashMap.get(frameId);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(frameId, obj2);
            }
            ((List) obj2).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj3 : list) {
                linkedHashMap3.put(((AxNode) obj3).getId(), obj3);
            }
            linkedHashMap2.put(key, linkedHashMap3);
        }
        Iterator<Candidate> it5 = candidates(input).iterator();
        while (it5.hasNext()) {
            Candidate next = it5.next();
            Integer backendId = next.getNode().getBackendId();
            if (backendId != null) {
                int iIntValue = backendId.intValue();
                Box box = input.getBoxes().get(Integer.valueOf(iIntValue));
                if (box != null) {
                    Boolean bool = input.getOnTop().get(Integer.valueOf(iIntValue));
                    if (next.getPlaceholder() != null || Intrinsics.areEqual((Object) bool, (Object) true)) {
                        if (next.getPlaceholder() == null || !Intrinsics.areEqual((Object) bool, (Object) false)) {
                            Integer placeholder = next.getPlaceholder();
                            if (placeholder == null || (rect = (Rect) arrayList4.get(placeholder.intValue())) == null) {
                                rect = rect3;
                            }
                            Rect rectIntersect2 = new Rect(box.getL() * input.getScale(), box.getT() * input.getScale(), box.getR() * input.getScale(), box.getB() * input.getScale()).intersect(rect);
                            if (rectIntersect2 == null || (rectIntersect = rectIntersect2.intersect(rect3)) == null) {
                                arrayList5 = arrayList5;
                                arrayList4 = arrayList4;
                                it = it5;
                                rect2 = rect3;
                                elementFusion2 = this;
                                it5 = it;
                                rect3 = rect2;
                                arrayList4 = arrayList4;
                                arrayList5 = arrayList5;
                                linkedHashMap2 = linkedHashMap2;
                            } else if (rectIntersect.getR() - rectIntersect.getL() >= 1.0d) {
                                if (rectIntersect.getB() - rectIntersect.getT() >= 1.0d && (strRole = elementFusion2.role(next.getNode().getRole())) != null) {
                                    String strCut = elementFusion2.cut(next.getNode().getName());
                                    Iterable indices = CollectionsKt.getIndices(input.getPage());
                                    if ((indices instanceof Collection) && ((Collection) indices).isEmpty()) {
                                        arrayList5 = arrayList5;
                                        arrayList4 = arrayList4;
                                        it = it5;
                                        rect2 = rect3;
                                        arrayList = arrayList6;
                                        if (arrayList instanceof Collection) {
                                            it3 = arrayList.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    Pair pair = (Pair) it3.next();
                                                    extra = (Extra) pair.component1();
                                                    Rect rect4 = (Rect) pair.component2();
                                                    zEquals = StringsKt.equals(extra.getItem().getElement().getName(), strCut, true);
                                                    if (zEquals) {
                                                        elementFusion = INSTANCE;
                                                        mapEmptyMap = (Map) linkedHashMap2.get(next.getNode().getFrameId());
                                                        if (mapEmptyMap == null) {
                                                            mapEmptyMap = MapsKt.emptyMap();
                                                        }
                                                        if (!elementFusion.isAncestor(mapEmptyMap, extra.getNode(), next.getNode())) {
                                                            if (zEquals) {
                                                            }
                                                            it3 = it3;
                                                        }
                                                    } else {
                                                        elementFusion = INSTANCE;
                                                        mapEmptyMap = (Map) linkedHashMap2.get(next.getNode().getFrameId());
                                                        if (mapEmptyMap == null) {
                                                            mapEmptyMap = MapsKt.emptyMap();
                                                        }
                                                        if (!elementFusion.isAncestor(mapEmptyMap, extra.getNode(), next.getNode())) {
                                                            if (zEquals) {
                                                            }
                                                            it3 = it3;
                                                        }
                                                    }
                                                } else {
                                                    zContains = next.getNode().getStates().contains(UiStates.DISABLED);
                                                    int iRoundToInt = MathKt.roundToInt(rectIntersect.getL());
                                                    int iRoundToInt2 = MathKt.roundToInt(rectIntersect.getT());
                                                    int iRoundToInt3 = MathKt.roundToInt(rectIntersect.getR());
                                                    int iRoundToInt4 = MathKt.roundToInt(rectIntersect.getB());
                                                    int iCoerceIn = RangesKt.coerceIn((iRoundToInt + iRoundToInt3) / 2, 0, Math.max(0, width - 1));
                                                    int iCoerceIn2 = RangesKt.coerceIn((iRoundToInt2 + iRoundToInt4) / 2, 0, Math.max(0, height - 1));
                                                    List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ScreenPortKt.normalize(iRoundToInt, width)), Integer.valueOf(ScreenPortKt.normalize(iRoundToInt2, height)), Integer.valueOf(ScreenPortKt.normalize(iRoundToInt3, width)), Integer.valueOf(ScreenPortKt.normalize(iRoundToInt4, height))});
                                                    if (zContains) {
                                                        z = false;
                                                    } else {
                                                        z = false;
                                                    }
                                                    if (zContains) {
                                                        z2 = false;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    boolean zContains2 = next.getNode().getStates().contains("focused");
                                                    Set<String> states = next.getNode().getStates();
                                                    arrayList2 = new ArrayList();
                                                    for (Object obj4 : states) {
                                                        if (UiStates.INSTANCE.getALL().contains((String) obj4)) {
                                                            arrayList2.add(obj4);
                                                        }
                                                    }
                                                    Set set = CollectionsKt.toSet(arrayList2);
                                                    if (zContains) {
                                                        z3 = false;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    Extra extra2 = new Extra(next.getNode(), next.getPlaceholder(), new Item(new UiElement("", strRole, strCut, iCoerceIn, iCoerceIn2, listListOf, null, z, z2, false, false, zContains2, null, z3, null, false, set, 54272, null), Integer.valueOf(iIntValue), null, Origin.AX, next.getOwnerId()));
                                                    arrayList5.add(extra2);
                                                    arrayList6.add(TuplesKt.to(extra2, rectIntersect));
                                                    elementFusion2 = this;
                                                    it5 = it;
                                                    rect3 = rect2;
                                                    arrayList4 = arrayList4;
                                                    arrayList5 = arrayList5;
                                                    linkedHashMap2 = linkedHashMap2;
                                                }
                                            }
                                        } else {
                                            it3 = arrayList.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    Pair pair2 = (Pair) it3.next();
                                                    extra = (Extra) pair2.component1();
                                                    Rect rect5 = (Rect) pair2.component2();
                                                    zEquals = StringsKt.equals(extra.getItem().getElement().getName(), strCut, true);
                                                    if (zEquals) {
                                                        elementFusion = INSTANCE;
                                                        mapEmptyMap = (Map) linkedHashMap2.get(next.getNode().getFrameId());
                                                        if (mapEmptyMap == null) {
                                                            mapEmptyMap = MapsKt.emptyMap();
                                                        }
                                                        if (!elementFusion.isAncestor(mapEmptyMap, extra.getNode(), next.getNode())) {
                                                            if (zEquals) {
                                                            }
                                                            it3 = it3;
                                                        }
                                                    } else {
                                                        elementFusion = INSTANCE;
                                                        mapEmptyMap = (Map) linkedHashMap2.get(next.getNode().getFrameId());
                                                        if (mapEmptyMap == null) {
                                                            mapEmptyMap = MapsKt.emptyMap();
                                                        }
                                                        if (!elementFusion.isAncestor(mapEmptyMap, extra.getNode(), next.getNode())) {
                                                            if (zEquals) {
                                                            }
                                                            it3 = it3;
                                                        }
                                                    }
                                                } else {
                                                    zContains = next.getNode().getStates().contains(UiStates.DISABLED);
                                                    int iRoundToInt5 = MathKt.roundToInt(rectIntersect.getL());
                                                    int iRoundToInt6 = MathKt.roundToInt(rectIntersect.getT());
                                                    int iRoundToInt7 = MathKt.roundToInt(rectIntersect.getR());
                                                    int iRoundToInt8 = MathKt.roundToInt(rectIntersect.getB());
                                                    int iCoerceIn3 = RangesKt.coerceIn((iRoundToInt5 + iRoundToInt7) / 2, 0, Math.max(0, width - 1));
                                                    int iCoerceIn4 = RangesKt.coerceIn((iRoundToInt6 + iRoundToInt8) / 2, 0, Math.max(0, height - 1));
                                                    List listListOf2 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ScreenPortKt.normalize(iRoundToInt5, width)), Integer.valueOf(ScreenPortKt.normalize(iRoundToInt6, height)), Integer.valueOf(ScreenPortKt.normalize(iRoundToInt7, width)), Integer.valueOf(ScreenPortKt.normalize(iRoundToInt8, height))});
                                                    if (zContains) {
                                                        z = false;
                                                    } else {
                                                        z = false;
                                                    }
                                                    if (zContains) {
                                                        z2 = false;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    boolean zContains3 = next.getNode().getStates().contains("focused");
                                                    Set<String> states2 = next.getNode().getStates();
                                                    arrayList2 = new ArrayList();
                                                    while (r5.hasNext()) {
                                                        if (UiStates.INSTANCE.getALL().contains((String) obj4)) {
                                                            arrayList2.add(obj4);
                                                        }
                                                    }
                                                    Set set2 = CollectionsKt.toSet(arrayList2);
                                                    if (zContains) {
                                                        z3 = false;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    Extra extra3 = new Extra(next.getNode(), next.getPlaceholder(), new Item(new UiElement("", strRole, strCut, iCoerceIn3, iCoerceIn4, listListOf2, null, z, z2, false, false, zContains3, null, z3, null, false, set2, 54272, null), Integer.valueOf(iIntValue), null, Origin.AX, next.getOwnerId()));
                                                    arrayList5.add(extra3);
                                                    arrayList6.add(TuplesKt.to(extra3, rectIntersect));
                                                    elementFusion2 = this;
                                                    it5 = it;
                                                    rect3 = rect2;
                                                    arrayList4 = arrayList4;
                                                    arrayList5 = arrayList5;
                                                    linkedHashMap2 = linkedHashMap2;
                                                }
                                            }
                                        }
                                    } else {
                                        Iterator it6 = indices.iterator();
                                        while (true) {
                                            if (it6.hasNext()) {
                                                int iNextInt = ((IntIterator) it6).nextInt();
                                                UiElement uiElement = input.getPage().get(iNextInt);
                                                it = it5;
                                                if (input.getPageIds().get(iNextInt) == null) {
                                                    rect2 = rect3;
                                                    if (!Intrinsics.areEqual(uiElement.getRole(), "frame")) {
                                                        Rect rect6 = (Rect) arrayList4.get(iNextInt);
                                                        it2 = it6;
                                                        arrayList5 = arrayList5;
                                                        arrayList4 = arrayList4;
                                                        if (!rect6.contains(rectIntersect.getCx(), rectIntersect.getCy()) || (!StringsKt.equals(uiElement.getName(), strCut, true) && ((!uiElement.getClickable() && !uiElement.getEditable()) || rect6.iou(rectIntersect) <= 0.5d))) {
                                                        }
                                                    }
                                                    it6 = it2;
                                                    it5 = it;
                                                    rect3 = rect2;
                                                    arrayList4 = arrayList4;
                                                    arrayList5 = arrayList5;
                                                } else {
                                                    rect2 = rect3;
                                                }
                                                it2 = it6;
                                                it6 = it2;
                                                it5 = it;
                                                rect3 = rect2;
                                                arrayList4 = arrayList4;
                                                arrayList5 = arrayList5;
                                            } else {
                                                arrayList5 = arrayList5;
                                                arrayList4 = arrayList4;
                                                it = it5;
                                                rect2 = rect3;
                                                arrayList = arrayList6;
                                                if ((arrayList instanceof Collection) || !arrayList.isEmpty()) {
                                                    it3 = arrayList.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            Pair pair3 = (Pair) it3.next();
                                                            extra = (Extra) pair3.component1();
                                                            Rect rect7 = (Rect) pair3.component2();
                                                            zEquals = StringsKt.equals(extra.getItem().getElement().getName(), strCut, true);
                                                            if (zEquals || StringsKt.isBlank(strCut)) {
                                                                elementFusion = INSTANCE;
                                                                mapEmptyMap = (Map) linkedHashMap2.get(next.getNode().getFrameId());
                                                                if (mapEmptyMap == null) {
                                                                    mapEmptyMap = MapsKt.emptyMap();
                                                                }
                                                                if (!elementFusion.isAncestor(mapEmptyMap, extra.getNode(), next.getNode())) {
                                                                }
                                                            }
                                                            if (zEquals || !Intrinsics.areEqual(extra.getItem().getElement().getRole(), strRole) || rect7.iou(rectIntersect) <= 0.8d) {
                                                                it3 = it3;
                                                            }
                                                        }
                                                    }
                                                }
                                                zContains = next.getNode().getStates().contains(UiStates.DISABLED);
                                                int iRoundToInt9 = MathKt.roundToInt(rectIntersect.getL());
                                                int iRoundToInt10 = MathKt.roundToInt(rectIntersect.getT());
                                                int iRoundToInt11 = MathKt.roundToInt(rectIntersect.getR());
                                                int iRoundToInt12 = MathKt.roundToInt(rectIntersect.getB());
                                                int iCoerceIn5 = RangesKt.coerceIn((iRoundToInt9 + iRoundToInt11) / 2, 0, Math.max(0, width - 1));
                                                int iCoerceIn6 = RangesKt.coerceIn((iRoundToInt10 + iRoundToInt12) / 2, 0, Math.max(0, height - 1));
                                                List listListOf3 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ScreenPortKt.normalize(iRoundToInt9, width)), Integer.valueOf(ScreenPortKt.normalize(iRoundToInt10, height)), Integer.valueOf(ScreenPortKt.normalize(iRoundToInt11, width)), Integer.valueOf(ScreenPortKt.normalize(iRoundToInt12, height))});
                                                if (zContains || !CLICK_ROLES.contains(strRole)) {
                                                    z = false;
                                                } else {
                                                    z = true;
                                                }
                                                if (zContains || next.getNode().getStates().contains("readonly") || !EDIT_ROLES.contains(strRole)) {
                                                    z2 = false;
                                                } else {
                                                    z2 = true;
                                                }
                                                boolean zContains4 = next.getNode().getStates().contains("focused");
                                                Set<String> states3 = next.getNode().getStates();
                                                arrayList2 = new ArrayList();
                                                while (r5.hasNext()) {
                                                    if (UiStates.INSTANCE.getALL().contains((String) obj4)) {
                                                        arrayList2.add(obj4);
                                                    }
                                                }
                                                Set set3 = CollectionsKt.toSet(arrayList2);
                                                if (zContains || next.getNode().getStates().contains("readonly") || !EDIT_ROLES.contains(strRole)) {
                                                    z3 = false;
                                                } else {
                                                    z3 = true;
                                                }
                                                Extra extra4 = new Extra(next.getNode(), next.getPlaceholder(), new Item(new UiElement("", strRole, strCut, iCoerceIn5, iCoerceIn6, listListOf3, null, z, z2, false, false, zContains4, null, z3, null, false, set3, 54272, null), Integer.valueOf(iIntValue), null, Origin.AX, next.getOwnerId()));
                                                arrayList5.add(extra4);
                                                arrayList6.add(TuplesKt.to(extra4, rectIntersect));
                                                elementFusion2 = this;
                                                it5 = it;
                                                rect3 = rect2;
                                                arrayList4 = arrayList4;
                                                arrayList5 = arrayList5;
                                                linkedHashMap2 = linkedHashMap2;
                                            }
                                        }
                                    }
                                    elementFusion2 = this;
                                    it5 = it;
                                    rect3 = rect2;
                                    arrayList4 = arrayList4;
                                    arrayList5 = arrayList5;
                                }
                            }
                        }
                    }
                }
            }
            elementFusion2 = this;
        }
        return arrayList5;
    }

    private final boolean isAncestor(Map<String, AxNode> nodes, AxNode outer, AxNode inner) {
        if (!Intrinsics.areEqual(outer.getFrameId(), inner.getFrameId())) {
            return false;
        }
        String parent = inner.getParent();
        AxNode axNode = parent != null ? nodes.get(parent) : null;
        int i = 0;
        while (axNode != null) {
            int i2 = i + 1;
            if (i >= 256) {
                break;
            }
            if (Intrinsics.areEqual(axNode.getId(), outer.getId())) {
                return true;
            }
            String parent2 = axNode.getParent();
            axNode = parent2 != null ? nodes.get(parent2) : null;
            i = i2;
        }
        return false;
    }

    private final List<Item> budget(List<Item> all, int budget) {
        if (all.size() <= budget) {
            return all;
        }
        HashSet hashSet = new HashSet();
        int i = 0;
        int size = all.size() - RangesKt.coerceAtLeast(budget, 0);
        for (int i2 = 0; i2 < 3; i2++) {
            int size2 = all.size() - 1;
            if (size2 >= 0) {
                while (true) {
                    int i3 = size2 - 1;
                    if (size == 0) {
                        break;
                    }
                    if (budget$tier(all.get(size2).getElement()) == i2) {
                        hashSet.add(Integer.valueOf(size2));
                        size--;
                    }
                    if (i3 < 0) {
                        break;
                    }
                    size2 = i3;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : all) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (!hashSet.contains(Integer.valueOf(i))) {
                arrayList.add(obj);
            }
            i = i4;
        }
        return arrayList;
    }

    private static final int budget$tier(UiElement uiElement) {
        if (uiElement.getMeaningful()) {
            return (uiElement.getClickable() || uiElement.getEditable() || uiElement.getScrollable()) ? 2 : 1;
        }
        return 0;
    }

    private final String cut(String s) {
        String string = StringsKt.trim((CharSequence) new Regex("\\s+").replace(s, StringUtils.SPACE)).toString();
        if (string.length() <= 80) {
            return string;
        }
        String strSubstring = string.substring(0, 80);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: compiled from: ElementFusion.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0013\u001a\u00020\u0000J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003J\b\u0010\u0018\u001a\u00020\u0003H\u0002J\u000e\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0000J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J1\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\n¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementFusion$Rect;", "", "l", "", "t", "r", "b", "<init>", "(DDDD)V", "getL", "()D", "getT", "getR", "getB", "cx", "getCx", "cy", "getCy", "intersect", "o", "contains", "", "x", "y", "area", "iou", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Rect {
        private final double b;
        private final double l;
        private final double r;
        private final double t;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getL() {
            return this.l;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getT() {
            return this.t;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getR() {
            return this.r;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getB() {
            return this.b;
        }

        public final Rect copy(double l, double t, double r, double b) {
            return new Rect(l, t, r, b);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rect)) {
                return false;
            }
            Rect rect = (Rect) other;
            return Double.compare(this.l, rect.l) == 0 && Double.compare(this.t, rect.t) == 0 && Double.compare(this.r, rect.r) == 0 && Double.compare(this.b, rect.b) == 0;
        }

        public int hashCode() {
            return (((((Double.hashCode(this.l) * 31) + Double.hashCode(this.t)) * 31) + Double.hashCode(this.r)) * 31) + Double.hashCode(this.b);
        }

        public String toString() {
            return "Rect(l=" + this.l + ", t=" + this.t + ", r=" + this.r + ", b=" + this.b + ")";
        }

        public Rect(double d, double d2, double d3, double d4) {
            this.l = d;
            this.t = d2;
            this.r = d3;
            this.b = d4;
        }

        public final double getB() {
            return this.b;
        }

        public final double getL() {
            return this.l;
        }

        public final double getR() {
            return this.r;
        }

        public final double getT() {
            return this.t;
        }

        public final double getCx() {
            return (this.l + this.r) / ((double) 2);
        }

        public final double getCy() {
            return (this.t + this.b) / ((double) 2);
        }

        public final Rect intersect(Rect o) {
            Intrinsics.checkNotNullParameter(o, "o");
            double dMax = Math.max(this.l, o.l);
            double dMax2 = Math.max(this.t, o.t);
            double dMin = Math.min(this.r, o.r);
            double dMin2 = Math.min(this.b, o.b);
            if (dMin <= dMax || dMin2 <= dMax2) {
                return null;
            }
            return new Rect(dMax, dMax2, dMin, dMin2);
        }

        public final boolean contains(double x, double y) {
            return x >= this.l && x <= this.r && y >= this.t && y <= this.b;
        }

        private final double area() {
            return Math.max(0.0d, this.r - this.l) * Math.max(0.0d, this.b - this.t);
        }

        public final double iou(Rect o) {
            Intrinsics.checkNotNullParameter(o, "o");
            Rect rectIntersect = intersect(o);
            if (rectIntersect == null) {
                return 0.0d;
            }
            double dArea = rectIntersect.area();
            double dArea2 = (area() + o.area()) - dArea;
            if (dArea2 <= 0.0d) {
                return 0.0d;
            }
            return dArea / dArea2;
        }
    }

    private static final double rectOf$dx(int i, int i2) {
        return ((double) (i2 * RangesKt.coerceAtLeast(i - 1, 1))) / 999.0d;
    }

    private static final double rectOf$dy(int i, int i2) {
        return ((double) (i2 * RangesKt.coerceAtLeast(i - 1, 1))) / 999.0d;
    }

    private final Rect rectOf(UiElement e, int w, int h) {
        return new Rect(rectOf$dx(w, e.getBounds().get(0).intValue()), rectOf$dy(h, e.getBounds().get(1).intValue()), rectOf$dx(w, e.getBounds().get(2).intValue()), rectOf$dy(h, e.getBounds().get(3).intValue()));
    }
}
