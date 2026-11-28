package com.wangzan101.mika.core.tool;

import com.wangzan101.mika.core.learn.knowledge.GuideCatalogKt;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.proactive.LearnBuffer;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: LegacyNames.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0001 Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u000f\u001a\u00020\u0006J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0006*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u0006J&\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001c0\u001bJ\u000e\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006J\u0010\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/tool/LegacyNames;", "", "index", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "formerPrefix", "", "", "renamed", "retired", "moved", "", "<init>", "(Lcom/wangzan101/mika/core/tool/ToolIndex;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "table", "replacements", "old", "args", "Lkotlinx/serialization/json/JsonObject;", "text", "key", "retiredAs", "names", "", "getNames", "()Ljava/util/Set;", "resolve", "accept", "Lkotlin/Function1;", "", "rewrite", "retiredIn", "renamedIn", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LegacyNames {
    private static final Companion Companion = new Companion(null);
    private static final Regex TICKED = new Regex("`([a-z][a-z0-9_]*)`");
    private static final Regex WORD = new Regex("(?<![A-Za-z0-9_`])[a-z][a-z0-9]*(?:_[a-z0-9]+)+(?![A-Za-z0-9_`])");
    private final ToolIndex index;
    private final Map<String, String> retired;
    private final Map<String, List<String>> table;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolve$lambda$10(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    public LegacyNames(ToolIndex index, Map<String, String> formerPrefix, Map<String, String> renamed, Map<String, String> retired, Map<String, ? extends List<String>> moved) {
        String capability;
        String str;
        Intrinsics.checkNotNullParameter(index, "index");
        Intrinsics.checkNotNullParameter(formerPrefix, "formerPrefix");
        Intrinsics.checkNotNullParameter(renamed, "renamed");
        Intrinsics.checkNotNullParameter(retired, "retired");
        Intrinsics.checkNotNullParameter(moved, "moved");
        this.index = index;
        this.retired = retired;
        Set<String> names = index.getNames();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = names.iterator();
        while (it.hasNext()) {
            ToolInfo toolInfo = this.index.get((String) it.next());
            if (toolInfo != null) {
                arrayList.add(toolInfo);
            }
        }
        ArrayList<ToolInfo> arrayList2 = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ToolInfo toolInfo2 : arrayList2) {
            boolean z = false;
            if (!SetsKt.setOf((Object[]) new Verb[]{Verb.Query, Verb.Collect, Verb.PhoneRun, Verb.PhoneFind, Verb.PhoneExtract, Verb.PhoneDialog, Verb.PhoneEvent, Verb.PhoneGesture, Verb.PhoneCommand}).contains(toolInfo2.getVerb()) && (capability = toolInfo2.getCapability()) != null && (str = formerPrefix.get(capability)) != null && StringsKt.startsWith$default(toolInfo2.getName(), capability + "_", false, 2, (Object) null)) {
                String strRemovePrefix = StringsKt.removePrefix(toolInfo2.getName(), (CharSequence) (capability + "_"));
                ArrayList arrayList3 = arrayList2;
                if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                    Iterator it2 = arrayList3.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        ToolInfo toolInfo3 = (ToolInfo) it2.next();
                        if (toolInfo3 != toolInfo2 && !Intrinsics.areEqual(toolInfo3.getCapability(), capability) && formerPrefix.containsKey(toolInfo3.getCapability()) && toolInfo3.getVerb() == toolInfo2.getVerb() && Intrinsics.areEqual(toolInfo3.getName(), toolInfo3.getCapability() + "_" + strRemovePrefix)) {
                            z = true;
                            break;
                        }
                    }
                }
                String str2 = renamed.get(toolInfo2.getName());
                if (str2 != null) {
                    strRemovePrefix = str2;
                } else if (!z) {
                    strRemovePrefix = str + strRemovePrefix;
                }
                if (!Intrinsics.areEqual(strRemovePrefix, toolInfo2.getName()) && !this.index.getNames().contains(strRemovePrefix)) {
                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                    Object obj = linkedHashMap2.get(strRemovePrefix);
                    if (obj == null) {
                        obj = (List) new ArrayList();
                        linkedHashMap2.put(strRemovePrefix, obj);
                    }
                    ((Collection) obj).add(toolInfo2.getName());
                }
            }
        }
        for (Map.Entry<String, ? extends List<String>> entry : moved.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : value) {
                if (this.index.getNames().contains((String) obj2)) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = arrayList4;
            arrayList5 = arrayList5.isEmpty() ? null : arrayList5;
            if (arrayList5 != null) {
                LinkedHashMap linkedHashMap3 = linkedHashMap;
                Object obj3 = linkedHashMap3.get(key);
                if (obj3 == null) {
                    obj3 = (List) new ArrayList();
                    linkedHashMap3.put(key, obj3);
                }
                CollectionsKt.addAll((Collection) obj3, arrayList5);
            }
        }
        this.table = linkedHashMap;
    }

    public /* synthetic */ LegacyNames(ToolIndex toolIndex, Map map, Map map2, Map map3, Map map4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(toolIndex, map, (i & 4) != 0 ? MapsKt.emptyMap() : map2, (i & 8) != 0 ? MapsKt.emptyMap() : map3, (i & 16) != 0 ? MapsKt.emptyMap() : map4);
    }

    public final List<String> replacements(String old) {
        Intrinsics.checkNotNullParameter(old, "old");
        List<String> list = this.table.get(old);
        return list == null ? CollectionsKt.emptyList() : list;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x008d A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final List<String> replacements(String old, JsonObject args) {
        Set of;
        ArrayList arrayList;
        ArrayList arrayList2;
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(args, "args");
        List<String> listReplacements = replacements(old);
        if (listReplacements.size() < 2) {
            return listReplacements;
        }
        String strText = text(args, "kind");
        if (strText == null) {
            String strText2 = text(args, "name");
            strText = strText2 != null ? StringsKt.substringBefore(strText2, AbstractJsonLexerKt.COLON, "") : null;
        }
        if (strText == null) {
            return listReplacements;
        }
        switch (strText.hashCode()) {
            case 96801:
                if (!strText.equals(KnowledgeIndex.APP)) {
                }
                of = SetsKt.setOf((Object[]) new Verb[]{Verb.KnowledgeSearch, Verb.KnowledgeRead});
                arrayList = new ArrayList();
                for (Object obj : listReplacements) {
                    if (CollectionsKt.contains(of, this.index.verb((String) obj))) {
                        arrayList.add(obj);
                    }
                }
                arrayList2 = arrayList;
                if (!arrayList2.isEmpty()) {
                    listReplacements = arrayList2;
                }
                break;
            case 3530567:
                if (!strText.equals(KnowledgeIndex.SITE)) {
                }
                of = SetsKt.setOf((Object[]) new Verb[]{Verb.KnowledgeSearch, Verb.KnowledgeRead});
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (CollectionsKt.contains(of, this.index.verb((String) obj))) {
                        arrayList.add(obj);
                    }
                }
                arrayList2 = arrayList;
                if (!arrayList2.isEmpty()) {
                    listReplacements = arrayList2;
                }
                break;
            case 109496913:
                if (!strText.equals(KnowledgeIndex.SKILL)) {
                }
                of = SetsKt.setOf((Object[]) new Verb[]{Verb.SkillSearch, Verb.SkillRead});
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (CollectionsKt.contains(of, this.index.verb((String) obj))) {
                        arrayList.add(obj);
                    }
                }
                arrayList2 = arrayList;
                if (!arrayList2.isEmpty()) {
                    listReplacements = arrayList2;
                }
                break;
            case 443164224:
                if (!strText.equals(GuideCatalogKt.PERSONAL_KIND)) {
                }
                of = SetsKt.setOf((Object[]) new Verb[]{Verb.SkillSearch, Verb.SkillRead});
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (CollectionsKt.contains(of, this.index.verb((String) obj))) {
                        arrayList.add(obj);
                    }
                }
                arrayList2 = arrayList;
                if (!arrayList2.isEmpty()) {
                    listReplacements = arrayList2;
                }
                break;
        }
        return listReplacements;
    }

    private final String text(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (!jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return jsonPrimitive.getContent();
        }
        return null;
    }

    public final String retiredAs(String old) {
        Intrinsics.checkNotNullParameter(old, "old");
        return this.retired.get(old);
    }

    public final Set<String> getNames() {
        return this.table.keySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String resolve$default(LegacyNames legacyNames, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.core.tool.LegacyNames$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(LegacyNames.resolve$lambda$10((String) obj2));
                }
            };
        }
        return legacyNames.resolve(str, function1);
    }

    public final String resolve(String old, Function1<? super String, Boolean> accept) {
        Object next;
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(accept, "accept");
        Iterator<T> it = replacements(old).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (accept.invoke(next).booleanValue()) {
                return (String) next;
            }
        }
        next = null;
        return (String) next;
    }

    public final String rewrite(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return renamedIn(retiredIn(text));
    }

    private final String retiredIn(String text) {
        for (Map.Entry<String, String> entry : this.retired.entrySet()) {
            String key = entry.getKey();
            final String value = entry.getValue();
            String strEscape = Regex.INSTANCE.escape(key);
            text = new Regex("(?<=[\\u4e00-\\u9fff])\\s*" + strEscape + "(?![A-Za-z0-9_])|(?<![A-Za-z0-9_])" + strEscape + "\\s*(?=[\\u4e00-\\u9fff])").replace(new Regex("(?:(?i:call)\\s+|调用\\s*)(?<![A-Za-z0-9_])" + strEscape + "(?![A-Za-z0-9_])").replace(new Regex("(?:(?i:call)\\s+|调用\\s*)?`" + strEscape + "`").replace(text, value), value), new Function1() { // from class: com.wangzan101.mika.core.tool.LegacyNames$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LegacyNames.retiredIn$lambda$11(value, (MatchResult) obj);
                }
            });
        }
        return text;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence retiredIn$lambda$11(String str, MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringUtils.SPACE + str + StringUtils.SPACE;
    }

    private final String renamedIn(String text) {
        if (this.table.isEmpty()) {
            return text;
        }
        return WORD.replace(TICKED.replace(text, new Function1() { // from class: com.wangzan101.mika.core.tool.LegacyNames$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyNames.renamedIn$lambda$15(this.f$0, (MatchResult) obj);
            }
        }), new Function1() { // from class: com.wangzan101.mika.core.tool.LegacyNames$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyNames.renamedIn$lambda$18(this.f$0, (MatchResult) obj);
            }
        });
    }

    private static final String renamedIn$joined$t(boolean z, String str) {
        return z ? "`" + str + "`" : str;
    }

    private static final String renamedIn$joined(List<String> list, final boolean z) {
        return CollectionsKt.joinToString$default(list, LearnBuffer.LINE_BREAK, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.tool.LegacyNames$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyNames.renamedIn$joined$lambda$12(z, (String) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renamedIn$joined$lambda$12(boolean z, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return renamedIn$joined$t(z, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renamedIn$lambda$15(LegacyNames legacyNames, MatchResult m) {
        String value;
        Intrinsics.checkNotNullParameter(m, "m");
        List<String> listReplacements = legacyNames.replacements(m.getGroupValues().get(1));
        if (listReplacements.isEmpty()) {
            listReplacements = null;
        }
        if (listReplacements == null || (value = renamedIn$joined(listReplacements, true)) == null) {
            value = m.getValue();
        }
        return value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence renamedIn$lambda$18(LegacyNames legacyNames, MatchResult m) {
        String strRenamedIn$joined;
        Intrinsics.checkNotNullParameter(m, "m");
        String value = m.getValue();
        String str = value;
        if (!StringsKt.contains$default((CharSequence) str, '_', false, 2, (Object) null)) {
            return str;
        }
        List<String> listReplacements = legacyNames.replacements(value);
        List<String> list = listReplacements.isEmpty() ? null : listReplacements;
        if (list != null && (strRenamedIn$joined = renamedIn$joined(list, false)) != null) {
            value = strRenamedIn$joined;
        }
        return value;
    }

    /* JADX INFO: compiled from: LegacyNames.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/tool/LegacyNames$Companion;", "", "<init>", "()V", "TICKED", "Lkotlin/text/Regex;", "getTICKED", "()Lkotlin/text/Regex;", "WORD", "getWORD", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getTICKED() {
            return LegacyNames.TICKED;
        }

        public final Regex getWORD() {
            return LegacyNames.WORD;
        }
    }
}
