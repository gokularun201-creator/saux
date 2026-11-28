package com.wangzan101.mika.core.tool;

import androidx.core.os.EnvironmentCompat;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Args.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J$\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0012J\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0016J%\u0010\u0017\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0002\u0010\u0018J\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u001aJ0\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001c2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u0012J&\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001c2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 J\u001e\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/core/tool/Args;", "", "tool", "Lcom/wangzan101/mika/core/tool/ToolDef;", "o", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Lcom/wangzan101/mika/core/tool/ToolDef;Lkotlinx/serialization/json/JsonObject;)V", "getTool", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "getO", "()Lkotlinx/serialization/json/JsonObject;", "prim", "Lkotlinx/serialization/json/JsonPrimitive;", "k", "", "str", "min", "", "max", "number", "", "(Ljava/lang/String;)Ljava/lang/Double;", "int", "(Ljava/lang/String;II)Ljava/lang/Integer;", "coord", "(Ljava/lang/String;)Ljava/lang/Integer;", "strList", "", "itemMax", "intList", "bool", "", "default", "ref", "Lkotlin/Pair;", "located", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Args {
    private final JsonObject o;
    private final ToolDef tool;

    public Args(ToolDef tool, JsonObject o) throws ArgError {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(o, "o");
        this.tool = tool;
        this.o = o;
        Iterator<T> it = o.keySet().iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (this.tool.getAllowed().contains((String) next));
        String str = (String) next;
        if (str != null) {
            Feedback feedback = Feedback.INSTANCE;
            Pair<String, ? extends Object>[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("tool", this.tool.getName());
            Set<String> allowed = this.tool.getAllowed();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : allowed) {
                if (!Intrinsics.areEqual((String) obj2, HelperHandoff.KEY_REASON)) {
                    arrayList.add(obj2);
                }
            }
            pairArr[1] = TuplesKt.to("allowed", CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
            String str2 = feedback.format("args.unknown", pairArr);
            throw new ArgError(str, this.tool.getAllowed().contains("ref") ? Feedback.INSTANCE.format("args.unknown_ref", TuplesKt.to(EnvironmentCompat.MEDIA_UNKNOWN, str2)) : str2);
        }
        for (Object obj3 : this.tool.getRequired()) {
            String str3 = (String) obj3;
            if (this.o.get((Object) str3) == null || (this.o.get((Object) str3) instanceof JsonNull)) {
                obj = obj3;
                break;
            }
        }
        String str4 = (String) obj;
        if (str4 != null) {
            throw new ArgError(str4, "required");
        }
    }

    public final JsonObject getO() {
        return this.o;
    }

    public final ToolDef getTool() {
        return this.tool;
    }

    private final JsonPrimitive prim(String k) throws ArgError {
        JsonElement jsonElement = (JsonElement) this.o.get((Object) k);
        if (jsonElement == null || (jsonElement instanceof JsonNull)) {
            return null;
        }
        if (jsonElement instanceof JsonPrimitive) {
            return (JsonPrimitive) jsonElement;
        }
        throw new ArgError(k, "must be a scalar");
    }

    public static /* synthetic */ String str$default(Args args, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 1;
        }
        if ((i3 & 4) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return args.str(str, i, i2);
    }

    public final String str(String k, int min, int max) throws ArgError {
        Intrinsics.checkNotNullParameter(k, "k");
        JsonPrimitive jsonPrimitivePrim = prim(k);
        if (jsonPrimitivePrim == null) {
            return null;
        }
        if (!jsonPrimitivePrim.getIsString()) {
            throw new ArgError(k, "must be a string");
        }
        String content = jsonPrimitivePrim.getContent();
        if (StringsKt.trim((CharSequence) content).toString().length() < min) {
            throw new ArgError(k, "must not be blank");
        }
        if (content.length() <= max) {
            return content;
        }
        throw new ArgError(k, "must be at most " + max + " characters");
    }

    public final Double number(String k) throws ArgError {
        Intrinsics.checkNotNullParameter(k, "k");
        JsonPrimitive jsonPrimitivePrim = prim(k);
        if (jsonPrimitivePrim == null) {
            return null;
        }
        Double doubleOrNull = StringsKt.toDoubleOrNull(StringsKt.trim((CharSequence) jsonPrimitivePrim.getContent()).toString());
        if (doubleOrNull != null) {
            Double d = Math.abs(doubleOrNull.doubleValue()) <= Double.MAX_VALUE ? doubleOrNull : null;
            if (d != null) {
                return Double.valueOf(d.doubleValue());
            }
        }
        throw new ArgError(k, "must be a number");
    }

    /* JADX INFO: renamed from: int, reason: not valid java name */
    public final Integer m7932int(String k, int min, int max) throws ArgError {
        Intrinsics.checkNotNullParameter(k, "k");
        Double dNumber = number(k);
        if (dNumber == null) {
            return null;
        }
        double dDoubleValue = dNumber.doubleValue();
        if (dDoubleValue != Math.floor(dDoubleValue)) {
            throw new ArgError(k, "must be an integer");
        }
        if (dDoubleValue < min || dDoubleValue > max) {
            throw new ArgError(k, "must be between " + min + " and " + max);
        }
        return Integer.valueOf((int) dDoubleValue);
    }

    public final Integer coord(String k) throws ArgError {
        String content;
        String content2;
        Intrinsics.checkNotNullParameter(k, "k");
        JsonElement jsonElement = (JsonElement) this.o.get((Object) k);
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray) jsonElement;
            if (jsonArray.size() == 2) {
                JsonElement jsonElement2 = jsonArray.get(0);
                Double doubleOrNull = null;
                JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                Double doubleOrNull2 = (jsonPrimitive == null || (content2 = jsonPrimitive.getContent()) == null) ? null : StringsKt.toDoubleOrNull(content2);
                JsonElement jsonElement3 = jsonArray.get(1);
                JsonPrimitive jsonPrimitive2 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                if (jsonPrimitive2 != null && (content = jsonPrimitive2.getContent()) != null) {
                    doubleOrNull = StringsKt.toDoubleOrNull(content);
                }
                if (doubleOrNull2 != null && doubleOrNull != null) {
                    double dDoubleValue = (doubleOrNull2.doubleValue() + doubleOrNull.doubleValue()) / ((double) 2);
                    if (Math.abs(dDoubleValue) > Double.MAX_VALUE) {
                        throw new ArgError(k, "must be a finite number");
                    }
                    int iRoundToInt = MathKt.roundToInt(dDoubleValue);
                    if (iRoundToInt < 0 || iRoundToInt >= 1000) {
                        throw new ArgError(k, "must be between 0 and 999");
                    }
                    return Integer.valueOf(iRoundToInt);
                }
            }
        }
        return m7932int(k, 0, 999);
    }

    public static /* synthetic */ List strList$default(Args args, String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            i3 = 200;
        }
        return args.strList(str, i, i2, i3);
    }

    public final List<String> strList(String k, int min, int max, int itemMax) throws ArgError {
        Intrinsics.checkNotNullParameter(k, "k");
        Object obj = (JsonElement) this.o.get((Object) k);
        if (obj == null || (obj instanceof JsonNull)) {
            return null;
        }
        if (!(obj instanceof JsonArray)) {
            throw new ArgError(k, "must be an array of strings");
        }
        JsonArray jsonArray = (JsonArray) obj;
        if (jsonArray.size() < min || jsonArray.size() > max) {
            throw new ArgError(k, "must have " + min + "-" + max + " items");
        }
        Iterable<JsonElement> iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (JsonElement jsonElement : iterable) {
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive == null || !jsonPrimitive.getIsString() || StringsKt.isBlank(jsonPrimitive.getContent()) || jsonPrimitive.getContent().length() > itemMax) {
                throw new ArgError(k, "items must be non-blank strings up to " + itemMax + " characters");
            }
            arrayList.add(jsonPrimitive.getContent());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    public final List<Integer> intList(String k, int min, int max) throws ArgError {
        Double doubleOrNull;
        String content;
        Intrinsics.checkNotNullParameter(k, "k");
        Object obj = (JsonElement) this.o.get((Object) k);
        if (obj == null || (obj instanceof JsonNull)) {
            return null;
        }
        if (!(obj instanceof JsonArray)) {
            throw new ArgError(k, "must be an array of integers");
        }
        JsonArray jsonArray = (JsonArray) obj;
        if (jsonArray.size() < min || jsonArray.size() > max) {
            throw new ArgError(k, "must have " + min + "-" + max + " items");
        }
        Iterable<JsonElement> iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (JsonElement jsonElement : iterable) {
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive == null) {
                doubleOrNull = null;
            } else {
                if (jsonPrimitive.getIsString()) {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null) {
                    doubleOrNull = null;
                } else {
                    doubleOrNull = StringsKt.toDoubleOrNull(content);
                }
            }
            if (doubleOrNull == null || !Intrinsics.areEqual(doubleOrNull, Math.floor(doubleOrNull.doubleValue())) || doubleOrNull.doubleValue() < 1.0d || doubleOrNull.doubleValue() > 2.147483647E9d) {
                throw new ArgError(k, "items must be positive integers");
            }
            arrayList.add(Integer.valueOf((int) doubleOrNull.doubleValue()));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003b, code lost:
    
        if (r1.equals("false") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        if (r1.equals("") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean bool(java.lang.String r2, boolean r3) throws com.wangzan101.mika.core.tool.ArgError {
        /*
            r1 = this;
            java.lang.String r0 = "k"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlinx.serialization.json.JsonPrimitive r1 = r1.prim(r2)
            if (r1 != 0) goto Lc
            return r3
        Lc:
            java.lang.String r1 = r1.getContent()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.CharSequence r1 = kotlin.text.StringsKt.trim(r1)
            java.lang.String r1 = r1.toString()
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toLowerCase(r3)
            java.lang.String r3 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            int r3 = r1.hashCode()
            if (r3 == 0) goto L48
            r0 = 3569038(0x36758e, float:5.001287E-39)
            if (r3 == r0) goto L3e
            r0 = 97196323(0x5cb1923, float:1.9099262E-35)
            if (r3 != r0) goto L52
            java.lang.String r3 = "false"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L52
            goto L50
        L3e:
            java.lang.String r3 = "true"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L52
            r1 = 1
            goto L51
        L48:
            java.lang.String r3 = ""
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L52
        L50:
            r1 = 0
        L51:
            return r1
        L52:
            com.wangzan101.mika.core.tool.ArgError r1 = new com.wangzan101.mika.core.tool.ArgError
            java.lang.String r3 = "must be a boolean"
            r1.<init>(r2, r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.tool.Args.bool(java.lang.String, boolean):boolean");
    }

    public static /* synthetic */ Pair ref$default(Args args, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return args.ref(z);
    }

    public final Pair<String, String> ref(boolean located) throws ArgError {
        String strStr$default = str$default(this, "ref", 0, 0, 6, null);
        String strStr$default2 = str$default(this, "snapshotId", 0, 0, 6, null);
        if (strStr$default == null && strStr$default2 == null) {
            return null;
        }
        if (strStr$default == null) {
            throw new ArgError("ref", "required when snapshotId is given");
        }
        if (strStr$default2 != null) {
            String str = strStr$default;
            if (!ArgsKt.REF_RE.matches(str)) {
                throw new ArgError("ref", "must look like @e3");
            }
            if (!located && ArgsKt.getLOCATED_REF().matches(str)) {
                throw new ArgError("ref", "@vN from locating on screen can only be tapped or typed into; use an @eN ref from a screen read here");
            }
            return TuplesKt.to(strStr$default, strStr$default2);
        }
        throw new ArgError("snapshotId", "required when ref is given");
    }
}
