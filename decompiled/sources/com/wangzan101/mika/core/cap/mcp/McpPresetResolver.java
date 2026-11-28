package com.wangzan101.mika.core.cap.mcp;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.net.URI;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.CharUtils;

/* JADX INFO: compiled from: McpPreset.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bJ\"\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bJ,\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/McpPresetResolver;", "", "<init>", "()V", "envPattern", "Lkotlin/text/Regex;", "resolve", "Lcom/wangzan101/mika/core/cap/mcp/ResolvedMcpPreset;", "preset", "Lcom/wangzan101/mika/core/cap/mcp/McpPreset;", "values", "", "", "resolveStructure", "resolveImpl", "includeSecrets", "", "headerValue", "value", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpPresetResolver {
    private final Regex envPattern = new Regex("[A-Za-z_][A-Za-z0-9_]*");

    public final ResolvedMcpPreset resolve(McpPreset preset, Map<String, String> values) {
        Intrinsics.checkNotNullParameter(preset, "preset");
        Intrinsics.checkNotNullParameter(values, "values");
        return resolveImpl(preset, values, true);
    }

    public final ResolvedMcpPreset resolveStructure(McpPreset preset, Map<String, String> values) {
        Intrinsics.checkNotNullParameter(preset, "preset");
        Intrinsics.checkNotNullParameter(values, "values");
        return resolveImpl(preset, values, false);
    }

    private final ResolvedMcpPreset resolveImpl(McpPreset preset, Map<String, String> values, boolean includeSecrets) {
        Object objM9749constructorimpl;
        String host;
        List<McpPresetField> fields = preset.getFields();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(fields, 10)), 16));
        for (Object obj : fields) {
            linkedHashMap.put(((McpPresetField) obj).getId(), obj);
        }
        Set setMinus = SetsKt.minus((Set) values.keySet(), (Iterable) linkedHashMap.keySet());
        if (!setMinus.isEmpty()) {
            throw new IllegalArgumentException(("Unknown preset fields: " + CollectionsKt.joinToString$default(CollectionsKt.sorted(setMinus), null, null, null, 0, null, null, 63, null)).toString());
        }
        Iterator it = linkedHashMap.values().iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(preset.getHeaders());
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (McpPresetField mcpPresetField : linkedHashMap.values()) {
                    if (!mcpPresetField.getSecret() || includeSecrets) {
                        String strResolveImpl$value = resolveImpl$value(values, mcpPresetField.getId());
                        String str = strResolveImpl$value;
                        if (str.length() != 0 || mcpPresetField.getRequired()) {
                            String target = mcpPresetField.getTarget();
                            switch (target.hashCode()) {
                                case -1393032351:
                                    if (target.equals("bearer")) {
                                        linkedHashMap2.put("Authorization", "Bearer " + headerValue(strResolveImpl$value));
                                    }
                                    break;
                                case -1221270899:
                                    if (target.equals("header")) {
                                        linkedHashMap2.put(mcpPresetField.getName(), headerValue(strResolveImpl$value));
                                    }
                                    break;
                                case 100589:
                                    if (!target.equals("env")) {
                                        continue;
                                    } else {
                                        if (!this.envPattern.matches(mcpPresetField.getName()) || StringsKt.contains$default((CharSequence) str, (char) 0, false, 2, (Object) null)) {
                                            throw new IllegalArgumentException("Invalid environment value".toString());
                                        }
                                        linkedHashMap3.put(mcpPresetField.getName(), strResolveImpl$value);
                                    }
                                    break;
                                case 116079:
                                    target.equals(ImagesContract.URL);
                                    break;
                                case 3002592:
                                    if (target.equals("argv") && StringsKt.contains$default((CharSequence) str, (char) 0, false, 2, (Object) null)) {
                                        throw new IllegalArgumentException("Invalid argv value".toString());
                                    }
                                    break;
                            }
                        }
                    }
                }
                String strResolveImpl$replace = resolveImpl$replace(values, preset.getEndpoint(), true);
                if (strResolveImpl$replace.length() > 0) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        McpPresetResolver mcpPresetResolver = this;
                        objM9749constructorimpl = Result.m9749constructorimpl(new URI(strResolveImpl$replace));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = null;
                    }
                    URI uri = (URI) objM9749constructorimpl;
                    if (!Intrinsics.areEqual(uri != null ? uri.getScheme() : null, ProxyConfig.MATCH_HTTPS) || (host = uri.getHost()) == null || StringsKt.isBlank(host)) {
                        throw new IllegalArgumentException("Resolved preset URL is invalid".toString());
                    }
                }
                List<String> command = preset.getCommand();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(command, 10));
                Iterator<T> it2 = command.iterator();
                while (it2.hasNext()) {
                    arrayList.add(resolveImpl$replace(values, (String) it2.next(), false));
                }
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = arrayList2;
                if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        if (StringsKt.contains$default((CharSequence) it3.next(), (char) 0, false, 2, (Object) null)) {
                            throw new IllegalArgumentException("Resolved argv contains NUL".toString());
                        }
                    }
                }
                return new ResolvedMcpPreset(strResolveImpl$replace, arrayList2, linkedHashMap2, linkedHashMap3, preset.getAuth());
            }
            McpPresetField mcpPresetField2 = (McpPresetField) it.next();
            if (mcpPresetField2.getRequired() && (includeSecrets || !mcpPresetField2.getSecret())) {
                String str2 = values.get(mcpPresetField2.getId());
                if (str2 != null && !StringsKt.isBlank(str2)) {
                    z = false;
                }
                if (z) {
                    throw new IllegalArgumentException(("Missing required preset field " + mcpPresetField2.getId()).toString());
                }
            }
        }
    }

    private static final String resolveImpl$value(Map<String, String> map, String str) {
        String str2 = map.get(str);
        return str2 == null ? "" : str2;
    }

    private static final String resolveImpl$urlValue(Map<String, String> map, String str) {
        String strEncode = URLEncoder.encode(resolveImpl$value(map, str), Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
    }

    private static final String resolveImpl$replace(final Map<String, String> map, String str, final boolean z) {
        return new Regex("\\{\\{([A-Za-z][A-Za-z0-9_-]*)\\}\\}").replace(str, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpPresetResolver$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpPresetResolver.resolveImpl$replace$lambda$4(z, map, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence resolveImpl$replace$lambda$4(boolean z, Map map, MatchResult match) {
        Intrinsics.checkNotNullParameter(match, "match");
        String str = match.getGroupValues().get(1);
        return z ? resolveImpl$urlValue(map, str) : resolveImpl$value(map, str);
    }

    private final String headerValue(String value) {
        String str = value;
        if (StringsKt.contains$default((CharSequence) str, CharUtils.CR, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, '\n', false, 2, (Object) null)) {
            throw new IllegalArgumentException("Header values cannot contain newlines".toString());
        }
        return value;
    }
}
