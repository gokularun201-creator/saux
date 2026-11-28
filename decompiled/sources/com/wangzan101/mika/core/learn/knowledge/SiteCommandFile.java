package com.wangzan101.mika.core.learn.knowledge;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.script.JsSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SiteCommands.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/SiteCommandFile;", "", "<init>", "()V", "MARK", "", "DESCRIPTION_LIMIT", "", "BODY_LIMIT", "NAME", "Lkotlin/text/Regex;", "getNAME", "()Lkotlin/text/Regex;", "TYPES", "", "getTYPES", "()Ljava/util/List;", "ARG", "isCommand", "", "text", "clean", "parse", "Lcom/wangzan101/mika/core/learn/knowledge/SiteCommandFile$Parsed;", "file", "checkArgs", "decl", "Lcom/wangzan101/mika/core/learn/knowledge/SiteCommandDecl;", "args", "Lkotlinx/serialization/json/JsonObject;", "line", "d", "Parsed", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SiteCommandFile {
    public static final int BODY_LIMIT = 8000;
    public static final int DESCRIPTION_LIMIT = 120;
    public static final String MARK = "/* mika-command";
    public static final SiteCommandFile INSTANCE = new SiteCommandFile();
    private static final Regex NAME = new Regex("[a-z][a-z0-9_]{0,39}");
    private static final List<String> TYPES = CollectionsKt.listOf((Object[]) new String[]{"string", "integer", "number", "boolean"});
    private static final Regex ARG = new Regex("^([a-z][A-Za-z0-9_]{0,39})\\s+(string|integer|number|boolean)(\\s+required)?(?:\\s+-\\s+(.+))?$");

    private SiteCommandFile() {
    }

    public final Regex getNAME() {
        return NAME;
    }

    public final List<String> getTYPES() {
        return TYPES;
    }

    public final boolean isCommand(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return StringsKt.startsWith$default(clean(text), MARK, false, 2, (Object) null);
    }

    /* JADX INFO: compiled from: SiteCommands.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/SiteCommandFile$Parsed;", "", "decl", "Lcom/wangzan101/mika/core/learn/knowledge/SiteCommandDecl;", "body", "", "errors", "", "<init>", "(Lcom/wangzan101/mika/core/learn/knowledge/SiteCommandDecl;Ljava/lang/String;Ljava/util/List;)V", "getDecl", "()Lcom/wangzan101/mika/core/learn/knowledge/SiteCommandDecl;", "getBody", "()Ljava/lang/String;", "getErrors", "()Ljava/util/List;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Parsed {
        private final String body;
        private final SiteCommandDecl decl;
        private final List<String> errors;

        public Parsed(SiteCommandDecl siteCommandDecl, String body, List<String> errors) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.decl = siteCommandDecl;
            this.body = body;
            this.errors = errors;
        }

        public final String getBody() {
            return this.body;
        }

        public final SiteCommandDecl getDecl() {
            return this.decl;
        }

        public final List<String> getErrors() {
            return this.errors;
        }
    }

    private final String clean(String text) {
        return StringsKt.trimStart((CharSequence) StringsKt.replace$default(StringsKt.removePrefix(text, (CharSequence) "\ufeff"), "\r\n", StringUtils.LF, false, 4, (Object) null)).toString();
    }

    public final Parsed parse(String file, String text) {
        SiteCommandDecl siteCommandDecl;
        Iterator<String> it;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(text, "text");
        String strClean = clean(text);
        int i = 0;
        int i2 = 2;
        if (!StringsKt.startsWith$default(strClean, MARK, false, 2, (Object) null)) {
            return new Parsed(null, "", CollectionsKt.listOf("头部要以 `/* mika-command` 开头"));
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strClean, "*/", 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            return new Parsed(null, "", CollectionsKt.listOf("头部没有用 */ 结束"));
        }
        String strSubstring = strClean.substring(iIndexOf$default + 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string = StringsKt.trim((CharSequence) strSubstring).toString();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strSubstring2 = strClean.substring(15, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        Iterator<String> it2 = StringsKt.lines(strSubstring2).iterator();
        String str = null;
        String str2 = null;
        String str3 = null;
        while (it2.hasNext()) {
            String string2 = StringsKt.trim((CharSequence) it2.next()).toString();
            String str4 = string2;
            if (str4.length() != 0) {
                int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str4, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
                if (iIndexOf$default2 > 0) {
                    String strSubstring3 = string2.substring(iIndexOf$default2 + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    String string3 = StringsKt.trim((CharSequence) strSubstring3).toString();
                    String strSubstring4 = string2.substring(i, iIndexOf$default2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                    String string4 = StringsKt.trim((CharSequence) strSubstring4).toString();
                    switch (string4.hashCode()) {
                        case -1724546052:
                            it = it2;
                            if (string4.equals("description")) {
                                str2 = string3;
                            } else {
                                arrayList.add("头部有不认得的键 " + string4);
                            }
                            it2 = it;
                            i = 0;
                            i2 = 2;
                            break;
                        case 96854:
                            if (string4.equals("arg")) {
                                MatchResult matchResultMatchEntire = ARG.matchEntire(string3);
                                if (matchResultMatchEntire != null) {
                                    it = it2;
                                    arrayList2.add(new CommandArg(matchResultMatchEntire.getGroupValues().get(1), matchResultMatchEntire.getGroupValues().get(i2), matchResultMatchEntire.getGroupValues().get(3).length() > 0, StringsKt.trim((CharSequence) matchResultMatchEntire.getGroupValues().get(4)).toString()));
                                } else {
                                    it = it2;
                                    arrayList.add("arg 写作「名字 类型 [required] [- 说明]」,类型是 " + CollectionsKt.joinToString$default(TYPES, "/", null, null, 0, null, null, 62, null) + ":" + string3);
                                }
                            } else {
                                it = it2;
                                arrayList.add("头部有不认得的键 " + string4);
                            }
                            it2 = it;
                            i = 0;
                            i2 = 2;
                            break;
                        case 3373707:
                            if (string4.equals("name")) {
                                str = string3;
                            } else {
                                it = it2;
                                arrayList.add("头部有不认得的键 " + string4);
                                it2 = it;
                                i = 0;
                                i2 = 2;
                            }
                            break;
                        case 1098475843:
                            if (string4.equals("returns")) {
                                str3 = string3;
                            } else {
                                it = it2;
                                arrayList.add("头部有不认得的键 " + string4);
                                it2 = it;
                                i = 0;
                                i2 = 2;
                            }
                            break;
                        default:
                            it = it2;
                            arrayList.add("头部有不认得的键 " + string4);
                            it2 = it;
                            i = 0;
                            i2 = 2;
                            break;
                    }
                } else {
                    arrayList.add("头部这一行看不懂:" + string2);
                    it = it2;
                    it2 = it;
                    i = 0;
                    i2 = 2;
                }
            } else {
                it = it2;
                it2 = it;
                i = 0;
                i2 = 2;
            }
        }
        String strRemoveSuffix = StringsKt.removeSuffix(StringsKt.substringAfterLast$default(file, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), (CharSequence) ".js");
        if (str == null) {
            arrayList.add("缺少 name");
        } else if (!NAME.matches(str)) {
            arrayList.add("name 只能用小写字母、数字和下划线,以字母开头,至多 40 个字符");
        } else if (!Intrinsics.areEqual(str, strRemoveSuffix)) {
            arrayList.add("name(" + str + ")必须与文件名(" + strRemoveSuffix + ".js)一致");
        }
        String str5 = str2;
        if (str5 == null || str5.length() == 0) {
            arrayList.add("缺少 description");
        } else if (str2.codePointCount(0, str2.length()) > 120) {
            arrayList.add("description 超过 120 字");
        }
        String str6 = str3;
        if (str6 == null || str6.length() == 0) {
            arrayList.add("缺少 returns");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList2) {
            String name = ((CommandArg) obj).getName();
            Object obj2 = linkedHashMap.get(name);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(name, obj2);
            }
            ((List) obj2).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((List) entry.getValue()).size() > 1) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it3 = linkedHashMap2.keySet().iterator();
        while (it3.hasNext()) {
            arrayList.add("arg " + ((String) it3.next()) + " 重复");
        }
        if (string.length() == 0) {
            arrayList.add("脚本正文为空");
        }
        if (string.length() > 8000) {
            arrayList.add("脚本正文 " + string.length() + " 字,超过 8000");
        }
        if (JsSource.INSTANCE.usesImport(string)) {
            arrayList.add("脚本正文不能用 import(字符串、注释之外不能出现这个词)");
        }
        if (arrayList.isEmpty()) {
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNull(str2);
            Intrinsics.checkNotNull(str3);
            siteCommandDecl = new SiteCommandDecl(str, str2, arrayList2, str3, file);
        } else {
            siteCommandDecl = null;
        }
        return new Parsed(siteCommandDecl, string, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x014c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0152  */
    /* JADX WARN: Code duplicated, block: B:66:0x0159  */
    public final String checkArgs(SiteCommandDecl decl, JsonObject args) {
        Object next;
        Intrinsics.checkNotNullParameter(decl, "decl");
        Intrinsics.checkNotNullParameter(args, "args");
        List<CommandArg> args2 = decl.getArgs();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(args2, 10)), 16));
        for (Object obj : args2) {
            linkedHashMap.put(((CommandArg) obj).getName(), obj);
        }
        Iterator<T> it = args.keySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (linkedHashMap.containsKey((String) next));
        String str = (String) next;
        if (str != null) {
            String name = decl.getName();
            String strJoinToString$default = CollectionsKt.joinToString$default(decl.getArgs(), null, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.SiteCommandFile$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SiteCommandFile.checkArgs$lambda$9$lambda$7((CommandArg) obj2);
                }
            }, 31, null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = "no arguments";
            }
            return "'" + str + "' is not an argument of " + name + "; it takes " + ((Object) strJoinToString$default);
        }
        for (CommandArg commandArg : decl.getArgs()) {
            JsonElement jsonElement = (JsonElement) args.get((Object) commandArg.getName());
            if (jsonElement == null || (jsonElement instanceof JsonNull)) {
                if (commandArg.getRequired()) {
                    return decl.getName() + " needs '" + commandArg.getName() + "' (" + commandArg.getType() + ")";
                }
            } else {
                JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                if (jsonPrimitive == null) {
                    return "'" + commandArg.getName() + "' must be a " + commandArg.getType();
                }
                String type = commandArg.getType();
                int iHashCode = type.hashCode();
                boolean isString = true;
                if (iHashCode != -891985903) {
                    if (iHashCode != 64711720) {
                        if (iHashCode == 1958052158 && type.equals("integer")) {
                            if (jsonPrimitive.getIsString() || JsonElementKt.getLongOrNull(jsonPrimitive) == null) {
                                isString = false;
                            }
                        } else if (jsonPrimitive.getIsString() || JsonElementKt.getDoubleOrNull(jsonPrimitive) == null) {
                            isString = false;
                        }
                    } else if (type.equals("boolean")) {
                        if (jsonPrimitive.getIsString() || JsonElementKt.getBooleanOrNull(jsonPrimitive) == null) {
                            isString = false;
                        }
                    } else if (jsonPrimitive.getIsString()) {
                        isString = false;
                    } else {
                        isString = false;
                    }
                } else if (type.equals("string")) {
                    isString = jsonPrimitive.getIsString();
                } else if (jsonPrimitive.getIsString()) {
                    isString = false;
                } else {
                    isString = false;
                }
                if (!isString) {
                    return "'" + commandArg.getName() + "' must be a " + commandArg.getType();
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence checkArgs$lambda$9$lambda$7(CommandArg a) {
        Intrinsics.checkNotNullParameter(a, "a");
        return a.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence line$lambda$10(CommandArg it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName() + (it.getRequired() ? "" : "?") + ": " + it.getType();
    }

    public final String line(SiteCommandDecl d) {
        Intrinsics.checkNotNullParameter(d, "d");
        String strJoinToString$default = CollectionsKt.joinToString$default(d.getArgs(), ", ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.SiteCommandFile$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SiteCommandFile.line$lambda$10((CommandArg) obj);
            }
        }, 30, null);
        List<CommandArg> args = d.getArgs();
        ArrayList arrayList = new ArrayList();
        for (Object obj : args) {
            if (((CommandArg) obj).getDescription().length() > 0) {
                arrayList.add(obj);
            }
        }
        String strJoinToString$default2 = CollectionsKt.joinToString$default(arrayList, "; ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.SiteCommandFile$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return SiteCommandFile.line$lambda$12((CommandArg) obj2);
            }
        }, 30, null);
        return "- " + d.getName() + "(" + strJoinToString$default + "): " + d.getDescription() + ". Returns " + d.getReturns() + (strJoinToString$default2.length() == 0 ? "" : ". Arguments: " + strJoinToString$default2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence line$lambda$12(CommandArg it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName() + StringUtils.SPACE + it.getDescription();
    }
}
