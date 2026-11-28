package com.wangzan101.mika.core.screen.uistate;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: VisibleText.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\rH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0014\u0010\u0017\u001a\u00020\u00182\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0018\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001aH\u0002J$\u0010\u001f\u001a\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/VisibleText;", "", "<init>", "()V", "MIN_CONFIDENCE", "", "FRAGMENT", "", "legible", "", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "lines", "noise", "", "line", "cjkScreen", "cjk", "c", "", "missing", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "recognized", "json", "Lkotlinx/serialization/json/JsonArray;", "key", "", "text", "same", "a", "b", "overlap", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VisibleText {
    private static final int FRAGMENT = 4;
    public static final VisibleText INSTANCE = new VisibleText();
    private static final float MIN_CONFIDENCE = 0.4f;

    /* JADX INFO: compiled from: VisibleText.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Character.UnicodeScript.values().length];
            try {
                iArr[Character.UnicodeScript.HAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Character.UnicodeScript.HIRAGANA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Character.UnicodeScript.KATAKANA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Character.UnicodeScript.HANGUL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private VisibleText() {
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final List<VisibleTextLine> legible(List<VisibleTextLine> lines) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(lines, "lines");
        List<VisibleTextLine> list = lines;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            z = false;
            z = false;
            if (!it.hasNext()) {
                break;
            }
            String text = ((VisibleTextLine) it.next()).getText();
            StringBuilder sb = new StringBuilder();
            int length = text.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = text.charAt(i2);
                if (Character.isLetter(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            CollectionsKt.addAll(arrayList, StringsKt.toList(sb.toString()));
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList3 = arrayList2;
            if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
                i = 0;
            } else {
                Iterator it2 = arrayList3.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if (cjk(((Character) it2.next()).charValue()) && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (i * 2 >= arrayList2.size()) {
                z = true;
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : list) {
            if (!INSTANCE.noise((VisibleTextLine) obj, z)) {
                arrayList4.add(obj);
            }
        }
        return arrayList4;
    }

    private final boolean noise(VisibleTextLine line, boolean cjkScreen) throws IOException {
        if (line.getConfidence() != null && line.getConfidence().floatValue() < 0.4f) {
            return true;
        }
        String text = line.getText();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char cCharAt = text.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        String str = string;
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt2 = str.charAt(i2);
            if (Character.isLetterOrDigit(cCharAt2)) {
                sb2.append(cCharAt2);
            }
        }
        String string2 = sb2.toString();
        String str2 = string2;
        if (str2.length() == 0 || string.length() - string2.length() > string2.length()) {
            return true;
        }
        if (cjkScreen) {
            for (int i3 = 0; i3 < str2.length(); i3++) {
                if (!cjk(str2.charAt(i3))) {
                }
            }
            for (int i4 = 0; i4 < str2.length(); i4++) {
                if (!Character.isDigit(str2.charAt(i4))) {
                    if (string2.length() == 1) {
                        return true;
                    }
                    if (string2.length() <= 4) {
                        for (int i5 = 0; i5 < str2.length(); i5++) {
                            if (Character.isDigit(str2.charAt(i5))) {
                                return true;
                            }
                        }
                        if (string.length() > string2.length()) {
                            return true;
                        }
                    }
                    return false;
                }
            }
        }
        return false;
    }

    private final boolean cjk(char c) {
        Character.UnicodeScript unicodeScriptOf = Character.UnicodeScript.of(c);
        int i = unicodeScriptOf == null ? -1 : WhenMappings.$EnumSwitchMapping$0[unicodeScriptOf.ordinal()];
        return i == 1 || i == 2 || i == 3 || i == 4;
    }

    public final List<VisibleTextLine> missing(ScreenSnapshot screen, List<VisibleTextLine> recognized) throws IOException {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(recognized, "recognized");
        List<UiElement> elements = screen.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (((UiElement) obj).getSecret()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((UiElement) it.next()).getBounds());
        }
        ArrayList arrayList4 = arrayList3;
        List<UiWindowTree> windows = screen.getWindows();
        ArrayList arrayList5 = new ArrayList();
        for (UiWindowTree uiWindowTree : windows) {
            ArrayList arrayList6 = new ArrayList();
            Iterator<T> it2 = uiWindowTree.getNodes().iterator();
            while (it2.hasNext()) {
                missing$lambda$12$visit(arrayList6, (UiTreeNode) it2.next());
            }
            CollectionsKt.addAll(arrayList5, arrayList6);
        }
        List listPlus = CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList5);
        List<UiElement> elements2 = screen.getElements();
        ArrayList arrayList7 = new ArrayList();
        for (Object obj2 : elements2) {
            UiElement uiElement = (UiElement) obj2;
            if (!uiElement.getSecret() && !StringsKt.isBlank(uiElement.getName())) {
                arrayList7.add(obj2);
            }
        }
        ArrayList arrayList8 = arrayList7;
        ArrayList arrayList9 = new ArrayList();
        for (VisibleTextLine visibleTextLine : CollectionsKt.sortedWith(recognized, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.VisibleText$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return VisibleText.missing$lambda$15((VisibleTextLine) obj3);
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.VisibleText$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return VisibleText.missing$lambda$17((VisibleTextLine) obj3);
            }
        }))) {
            String strKey = key(visibleTextLine.getText());
            if (strKey.length() != 0 && visibleTextLine.getBounds().size() == 4 && visibleTextLine.getBounds().get(2).intValue() > visibleTextLine.getBounds().get(0).intValue() && visibleTextLine.getBounds().get(3).intValue() > visibleTextLine.getBounds().get(1).intValue()) {
                List list = listPlus;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (INSTANCE.overlap(visibleTextLine.getBounds(), (List) it3.next()) >= 0.3d) {
                            }
                        }
                    }
                }
                ArrayList arrayList10 = arrayList8;
                if (!(arrayList10 instanceof Collection) || !arrayList10.isEmpty()) {
                    Iterator it4 = arrayList10.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            UiElement uiElement2 = (UiElement) it4.next();
                            VisibleText visibleText = INSTANCE;
                            if (visibleText.overlap(visibleTextLine.getBounds(), uiElement2.getBounds()) < 0.5d || !visibleText.same(strKey, visibleText.key(uiElement2.getName()))) {
                            }
                        }
                    }
                }
                Iterator it5 = arrayList9.iterator();
                int i = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        i = -1;
                        break;
                    }
                    VisibleTextLine visibleTextLine2 = (VisibleTextLine) it5.next();
                    VisibleText visibleText2 = INSTANCE;
                    if (visibleText2.overlap(visibleTextLine.getBounds(), visibleTextLine2.getBounds()) >= 0.65d && visibleText2.same(strKey, visibleText2.key(visibleTextLine2.getText()))) {
                        break;
                    }
                    i++;
                }
                if (i < 0) {
                    arrayList9.add(visibleTextLine);
                } else if (strKey.length() > key(((VisibleTextLine) arrayList9.get(i)).getText()).length()) {
                    arrayList9.set(i, visibleTextLine);
                }
            }
        }
        return arrayList9;
    }

    private static final void missing$lambda$12$visit(List<List<Integer>> list, UiTreeNode uiTreeNode) {
        if (uiTreeNode.getSecret()) {
            list.add(uiTreeNode.getBounds());
        }
        Iterator<T> it = uiTreeNode.getChildren().iterator();
        while (it.hasNext()) {
            missing$lambda$12$visit(list, (UiTreeNode) it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable missing$lambda$15(VisibleTextLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<Integer> bounds = it.getBounds();
        return 1 < bounds.size() ? bounds.get(1) : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable missing$lambda$17(VisibleTextLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<Integer> bounds = it.getBounds();
        return bounds.size() > 0 ? bounds.get(0) : 0;
    }

    private final String key(String text) throws IOException {
        String lowerCase = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = lowerCase;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    private final boolean same(String a, String b) {
        return Intrinsics.areEqual(a, b) || (a.length() >= 3 && StringsKt.contains$default((CharSequence) b, (CharSequence) a, false, 2, (Object) null)) || (b.length() >= 3 && StringsKt.contains$default((CharSequence) a, (CharSequence) b, false, 2, (Object) null));
    }

    private final double overlap(List<Integer> a, List<Integer> b) {
        if (b.size() != 4) {
            return 0.0d;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(a.get(2).intValue(), b.get(2).intValue()) - Math.max(a.get(0).intValue(), b.get(0).intValue()), 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(Math.min(a.get(3).intValue(), b.get(3).intValue()) - Math.max(a.get(1).intValue(), b.get(1).intValue()), 0);
        long jIntValue = ((long) (a.get(2).intValue() - a.get(0).intValue())) * ((long) (a.get(3).intValue() - a.get(1).intValue()));
        if (jIntValue > 0) {
            return (((long) iCoerceAtLeast) * ((long) iCoerceAtLeast2)) / jIntValue;
        }
        return 0.0d;
    }

    public final JsonArray json(List<VisibleTextLine> lines) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        for (VisibleTextLine visibleTextLine : lines) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "text", visibleTextLine.getText());
            List<Integer> bounds = visibleTextLine.getBounds();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(bounds, 10));
            Iterator<T> it = bounds.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.JsonPrimitive((Number) it.next()));
            }
            jsonObjectBuilder.put("bounds", new JsonArray(arrayList));
            jsonObjectBuilder.put("center", new JsonArray(CollectionsKt.listOf((Object[]) new JsonPrimitive[]{JsonElementKt.JsonPrimitive(Integer.valueOf((visibleTextLine.getBounds().get(0).intValue() + visibleTextLine.getBounds().get(2).intValue()) / 2)), JsonElementKt.JsonPrimitive(Integer.valueOf((visibleTextLine.getBounds().get(1).intValue() + visibleTextLine.getBounds().get(3).intValue()) / 2))})));
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_SOURCE, OptionalModuleUtils.OCR);
            jsonArrayBuilder.add(jsonObjectBuilder.build());
        }
        return jsonArrayBuilder.build();
    }
}
