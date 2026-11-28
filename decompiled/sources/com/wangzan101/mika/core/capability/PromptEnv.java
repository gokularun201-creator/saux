package com.wangzan101.mika.core.capability;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: Capability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019BC\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0004J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/capability/PromptEnv;", "", "offered", "", "", "inlineScreen", "", "screens", "", AbstractCircuitBreaker.PROPERTY_NAME, "openScreens", "<init>", "(Ljava/util/Set;ZILjava/util/Set;I)V", "getOffered", "()Ljava/util/Set;", "getInlineScreen", "()Z", "getScreens", "()I", "getOpen", "getOpenScreens", "isOpen", "id", "gate", "text", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromptEnv {
    private static final Companion Companion = new Companion(null);
    private static final Regex NEEDS = new Regex("^(\\s*)<!-- needs: ([a-z0-9_, ]+) -->\\s?(.*)$");
    private final boolean inlineScreen;
    private final Set<String> offered;
    private final Set<String> open;
    private final int openScreens;
    private final int screens;

    public PromptEnv(Set<String> offered, boolean z, int i, Set<String> set, int i2) {
        Intrinsics.checkNotNullParameter(offered, "offered");
        this.offered = offered;
        this.inlineScreen = z;
        this.screens = i;
        this.open = set;
        this.openScreens = i2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PromptEnv(Set set, boolean z, int i, Set set2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        int i4 = (i3 & 4) != 0 ? 1 : i;
        this(set, z, i4, (i3 & 8) != 0 ? null : set2, (i3 & 16) != 0 ? i4 : i2);
    }

    public final boolean getInlineScreen() {
        return this.inlineScreen;
    }

    public final Set<String> getOffered() {
        return this.offered;
    }

    public final int getScreens() {
        return this.screens;
    }

    public final Set<String> getOpen() {
        return this.open;
    }

    public final int getOpenScreens() {
        return this.openScreens;
    }

    public final boolean isOpen(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Set<String> set = this.open;
        return set == null || set.contains(id);
    }

    public final String gate(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        List<String> listLines = StringsKt.lines(text);
        ArrayList arrayList = new ArrayList();
        for (String string : listLines) {
            MatchResult matchResultFind$default = Regex.find$default(NEEDS, string, 0, 2, null);
            if (matchResultFind$default != null) {
                List listSplit$default = StringsKt.split$default((CharSequence) matchResultFind$default.getGroupValues().get(2), new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList2.add(StringsKt.trim((CharSequence) it.next()).toString());
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    if (((String) obj).length() > 0) {
                        arrayList3.add(obj);
                    }
                }
                ArrayList arrayList4 = arrayList3;
                if (!(arrayList4 instanceof Collection) || !arrayList4.isEmpty()) {
                    Iterator it2 = arrayList4.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            string = new StringBuilder().append((Object) matchResultFind$default.getGroupValues().get(1)).append((Object) matchResultFind$default.getGroupValues().get(3)).toString();
                            break;
                        }
                        if (!this.offered.contains((String) it2.next())) {
                            string = null;
                            break;
                        }
                    }
                } else {
                    string = new StringBuilder().append((Object) matchResultFind$default.getGroupValues().get(1)).append((Object) matchResultFind$default.getGroupValues().get(3)).toString();
                    break;
                }
            }
            if (string != null) {
                arrayList.add(string);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: compiled from: Capability.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/capability/PromptEnv$Companion;", "", "<init>", "()V", "NEEDS", "Lkotlin/text/Regex;", "getNEEDS", "()Lkotlin/text/Regex;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getNEEDS() {
            return PromptEnv.NEEDS;
        }
    }
}
