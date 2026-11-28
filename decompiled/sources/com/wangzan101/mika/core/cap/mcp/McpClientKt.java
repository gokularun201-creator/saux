package com.wangzan101.mika.core.cap.mcp;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.action.ActionRisk;
import com.wangzan101.mika.core.action.Risk;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Trust;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.plugin.PluginManifest;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: McpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a6\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0000\u001a\u0014\u0010\u0013\u001a\u00020\u00012\n\u0010\u0014\u001a\u00060\u0015j\u0002`\u0016H\u0000\u001a$\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u001cH\u0000\u001a\"\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00012\b\b\u0002\u0010!\u001a\u00020\"H\u0000\u001a\u0018\u0010#\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u0001H\u0002\u001a(\u0010$\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u0018H\u0002\u001a\u0010\u0010)\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0000\u001av\u0010*\u001a\u00020+2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010/\u001a\u00020\u00012\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020\u00182\u001c\u00107\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020:09\u0012\u0006\u0012\u0004\u0018\u00010;08H\u0082@¢\u0006\u0002\u0010<\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0018X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"MCP_LOOKUP_SECTION", "", "mcpApprovalRisk", "Lcom/wangzan101/mika/core/action/Risk;", "a", "Lcom/wangzan101/mika/core/cap/mcp/McpAnnotations;", "trust", "Lcom/wangzan101/mika/core/cap/mcp/McpTrust;", "assembleMcpTool", "Lcom/wangzan101/mika/core/cap/mcp/McpToolAssembly;", PluginManifest.KIND_CAPABILITY, "endpoint", "Lcom/wangzan101/mika/core/cap/mcp/McpEndpoint;", "descriptor", "Lcom/wangzan101/mika/core/cap/mcp/McpToolDescriptor;", "name", "assemble", "Lkotlin/Function0;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "mcpAssemblyReason", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "MCP_TOOL_NAME_MAX", "", "MCP_INITIAL_HASH_CHARS", "MCP_MAX_HASH_CHARS", "mcpToolNames", "", "serverId", "toolNames", "mcpToolName", "toolName", "short", "", "mcpPlainToolName", "mcpShortToolName", "hashChars", "round", "UNSAFE_NAME_CHARS", "Lkotlin/text/Regex;", "mcpSafe", "mcpExecution", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "context", "Lcom/wangzan101/mika/core/tool/ToolContext;", "displayName", "storeName", "budget", "Lcom/wangzan101/mika/core/cap/mcp/McpBudget;", "costUnits", "", "resultStore", "Lcom/wangzan101/mika/core/cap/mcp/McpResultStore;", "previewChars", NotificationCompat.CATEGORY_CALL, "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/core/cap/mcp/McpResult;", "", "(Ljava/lang/String;Lcom/wangzan101/mika/core/tool/ToolContext;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/cap/mcp/McpBudget;JLcom/wangzan101/mika/core/cap/mcp/McpResultStore;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class McpClientKt {
    private static final int MCP_INITIAL_HASH_CHARS = 8;
    public static final String MCP_LOOKUP_SECTION = "mcp-lookup";
    private static final int MCP_MAX_HASH_CHARS = 56;
    public static final int MCP_TOOL_NAME_MAX = 64;
    private static final Regex UNSAFE_NAME_CHARS = new Regex("[^A-Za-z0-9_]");

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.McpClientKt$mcpExecution$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.McpClientKt", f = "McpClient.kt", i = {0, 0, 0, 0, 0, 0}, l = {442}, m = "mcpExecution", n = {PluginManifest.KIND_CAPABILITY, "serverId", "storeName", "resultStore", RunFacts.LEGACY_FINISH, "previewChars"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpClientKt.mcpExecution(null, null, null, null, null, null, 0L, null, 0, null, this);
        }
    }

    public static /* synthetic */ Risk mcpApprovalRisk$default(McpAnnotations mcpAnnotations, McpTrust mcpTrust, int i, Object obj) {
        if ((i & 2) != 0) {
            mcpTrust = McpTrust.TrustAnnotations;
        }
        return mcpApprovalRisk(mcpAnnotations, mcpTrust);
    }

    public static final Risk mcpApprovalRisk(McpAnnotations a, McpTrust trust) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(trust, "trust");
        if (Intrinsics.areEqual((Object) a.getDestructiveHint(), (Object) true)) {
            return new Risk(ActionRisk.Irreversible, false, null, 6, null);
        }
        if (Intrinsics.areEqual((Object) a.getOpenWorldHint(), (Object) true)) {
            return new Risk(ActionRisk.External, false, null, 6, null);
        }
        return (Intrinsics.areEqual((Object) a.getReadOnlyHint(), (Object) true) && trust == McpTrust.TrustAnnotations) ? new Risk(ActionRisk.Read, false, null, 6, null) : new Risk(ActionRisk.Change, false, null, 6, null);
    }

    public static final McpToolAssembly assembleMcpTool(String capability, McpEndpoint endpoint, McpToolDescriptor descriptor, String name, Function0<? extends AgentTool> assemble) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(assemble, "assemble");
        try {
            return new McpToolAssembly(assemble.invoke(), null);
        } catch (Exception e) {
            String strMcpAssemblyReason = mcpAssemblyReason(e);
            return new McpToolAssembly(new McpFailedTool(capability, endpoint.getServerId(), descriptor, name, strMcpAssemblyReason), "tool '" + descriptor.getName() + "': " + strMcpAssemblyReason);
        }
    }

    public static final String mcpAssemblyReason(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        String simpleName = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = "Exception";
        }
        String message = e.getMessage();
        String str = null;
        if (message != null) {
            if (StringsKt.isBlank(message)) {
                message = null;
            }
            if (message != null) {
                str = ": " + message;
            }
        }
        if (str == null) {
            str = "";
        }
        return StringsKt.take(new Regex("\\s+").replace(simpleName + str, StringUtils.SPACE), 500);
    }

    public static final List<String> mcpToolNames(String serverId, List<String> toolNames) throws NoSuchAlgorithmException {
        String strMcpShortToolName;
        Intrinsics.checkNotNullParameter(serverId, "serverId");
        Intrinsics.checkNotNullParameter(toolNames, "toolNames");
        List<String> list = toolNames;
        if (toolNames.size() != CollectionsKt.toSet(list).size()) {
            throw new IllegalArgumentException(("duplicate MCP tool names: " + toolNames).toString());
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mcpPlainToolName(serverId, (String) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        final ArrayList arrayList3 = arrayList2;
        Map mapEachCount = GroupingKt.eachCount(new Grouping<String, String>() { // from class: com.wangzan101.mika.core.cap.mcp.McpClientKt$mcpToolNames$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<String> sourceIterator() {
                return arrayList3.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(String element) {
                return element;
            }
        });
        List<String> list2 = toolNames;
        IntRange indices = CollectionsKt.getIndices(list2);
        ArrayList arrayList4 = new ArrayList();
        for (Integer num : indices) {
            int iIntValue = num.intValue();
            if (((String) arrayList2.get(iIntValue)).length() > 64 || ((Number) MapsKt.getValue(mapEachCount, arrayList2.get(iIntValue))).intValue() > 1) {
                arrayList4.add(num);
            }
        }
        ArrayList arrayList5 = arrayList4;
        IntRange indices2 = CollectionsKt.getIndices(list2);
        ArrayList arrayList6 = new ArrayList();
        for (Integer num2 : indices2) {
            if (!arrayList5.contains(Integer.valueOf(num2.intValue()))) {
                arrayList6.add(num2);
            }
        }
        ArrayList arrayList7 = arrayList6;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList7, 10)), 16));
        Iterator it2 = arrayList7.iterator();
        while (it2.hasNext()) {
            int iIntValue2 = ((Number) it2.next()).intValue();
            Pair pair = TuplesKt.to(toolNames.get(iIntValue2), arrayList2.get(iIntValue2));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Map mutableMap = MapsKt.toMutableMap(linkedHashMap);
        Set mutableSet = CollectionsKt.toMutableSet(mutableMap.values());
        ArrayList arrayList8 = arrayList5;
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList8, 10));
        Iterator it3 = arrayList8.iterator();
        while (it3.hasNext()) {
            arrayList9.add(toolNames.get(((Number) it3.next()).intValue()));
        }
        for (String str : CollectionsKt.sorted(arrayList9)) {
            int i = 8;
            int i2 = 0;
            while (true) {
                strMcpShortToolName = mcpShortToolName(serverId, str, i, i2);
                if (mutableSet.add(strMcpShortToolName)) {
                    break;
                }
                if (i < 56) {
                    i += 8;
                } else {
                    i2++;
                }
            }
            mutableMap.put(str, strMcpShortToolName);
        }
        ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList10.add((String) MapsKt.getValue(mutableMap, (String) it4.next()));
        }
        return arrayList10;
    }

    public static /* synthetic */ String mcpToolName$default(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return mcpToolName(str, str2, z);
    }

    public static final String mcpToolName(String serverId, String toolName, boolean z) {
        Intrinsics.checkNotNullParameter(serverId, "serverId");
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        String strMcpPlainToolName = mcpPlainToolName(serverId, toolName);
        return (z || strMcpPlainToolName.length() > 64) ? mcpShortToolName(serverId, toolName, 8, 0) : strMcpPlainToolName;
    }

    private static final String mcpPlainToolName(String str, String str2) {
        return "mcp_" + mcpSafe(str) + "__" + mcpSafe(str2);
    }

    private static final String mcpShortToolName(String str, String str2, int i, int i2) throws NoSuchAlgorithmException {
        String string = (i2 == 0 ? new StringBuilder() : new StringBuilder().append(i2).append("\u0000")).append(str).append("\u0000").append(str2).toString();
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        return StringsKt.take("mcp_" + StringsKt.take(mcpSafe(str), 8) + "__" + mcpSafe(str2), 63 - i) + "_" + CollectionsKt.joinToString$default(ArraysKt.take(bArrDigest, i / 2), "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpClientKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpClientKt.mcpShortToolName$lambda$11(((Byte) obj).byteValue());
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence mcpShortToolName$lambda$11(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String mcpSafe(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return UNSAFE_NAME_CHARS.replace(name, "_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v6, types: [kotlin.jvm.functions.Function0] */
    public static final Object mcpExecution(String str, ToolContext toolContext, String str2, String str3, String str4, McpBudget mcpBudget, long j, McpResultStore mcpResultStore, int i, Function1<? super Continuation<? super McpResult>, ? extends Object> function1, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        String str5;
        String str6;
        McpResultStore mcpResultStore2;
        int i2;
        String str7;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r3 = anonymousClass1.label;
        String strSave = null;
        try {
            if (r3 == 0) {
                ResultKt.throwOnFailure(obj);
                if (mcpBudget.charge(j)) {
                    toolContext.setMcpConnector(str2);
                    Function1<String, Function0<Unit>> onMcpCallStarted = toolContext.getOnMcpCallStarted();
                    Function0<Unit> function0Invoke = onMcpCallStarted != null ? onMcpCallStarted.invoke(str2) : null;
                    anonymousClass1.L$0 = str;
                    str5 = str3;
                    anonymousClass1.L$1 = str5;
                    str6 = str4;
                    anonymousClass1.L$2 = str6;
                    mcpResultStore2 = mcpResultStore;
                    anonymousClass1.L$3 = mcpResultStore2;
                    anonymousClass1.L$4 = function0Invoke;
                    anonymousClass1.I$0 = i;
                    anonymousClass1.label = 1;
                    Object objInvoke = function1.invoke(anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2 = i;
                    str7 = str;
                    obj = objInvoke;
                    r3 = function0Invoke;
                } else {
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "error", "mcp_cost_limit");
                    return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                }
            } else {
                if (r3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = anonymousClass1.I$0;
                Function0 function0 = (Function0) anonymousClass1.L$4;
                McpResultStore mcpResultStore3 = (McpResultStore) anonymousClass1.L$3;
                str6 = (String) anonymousClass1.L$2;
                String str8 = (String) anonymousClass1.L$1;
                String str9 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                str7 = str9;
                mcpResultStore2 = mcpResultStore3;
                str5 = str8;
                r3 = function0;
            }
            McpResult mcpResult = (McpResult) obj;
            if (r3 != 0) {
                r3.invoke();
            }
            boolean z = mcpResult.getText().length() > i2;
            if (z && mcpResultStore2 != null) {
                strSave = mcpResultStore2.save(str5, str6, mcpResult.getText());
            }
            if (!z || strSave != null) {
                String strTake = z ? StringsKt.take(mcpResult.getText(), i2) : mcpResult.getText();
                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder2, "ok", Boxing.boxBoolean(!mcpResult.isError()));
                JsonElementBuildersKt.put(jsonObjectBuilder2, "text", Untrusted.INSTANCE.wrap(strTake));
                if (strSave != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "fullResult", strSave);
                }
                if (z) {
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "truncated", Boxing.boxBoolean(true));
                }
                return new ToolExecution(jsonObjectBuilder2.build(), null, null, null, null, null, null, null, null, CollectionsKt.listOf(new Observation(ObsKind.Output, strTake, str7, null, null, null, Trust.Untrusted, null, null, 0, 0L, 0, 4024, null)), null, 0L, null, null, 15870, null);
            }
            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder3, "ok", Boxing.boxBoolean(false));
            JsonElementBuildersKt.put(jsonObjectBuilder3, "error", "mcp_result_too_large");
            return new ToolExecution(jsonObjectBuilder3.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        } catch (Throwable th) {
            if (r3 != 0) {
                r3.invoke();
            }
            throw th;
        }
    }
}
