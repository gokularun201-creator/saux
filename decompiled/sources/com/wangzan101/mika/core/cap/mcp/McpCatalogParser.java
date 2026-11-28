package com.wangzan101.mika.core.cap.mcp;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: McpPreset.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J4\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u000f2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002J\u0018\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/McpCatalogParser;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json$Default;", "idPattern", "Lkotlin/text/Regex;", "fieldIdPattern", "envPattern", "headerPattern", "pinnedVersion", "template", "reservedHeaders", "", "", "parse", "Lcom/wangzan101/mika/core/cap/mcp/McpCatalog;", "text", "parseLenient", "validatePreset", "", "preset", "Lcom/wangzan101/mika/core/cap/mcp/McpPreset;", "validateTemplates", "value", "fields", "", "Lcom/wangzan101/mika/core/cap/mcp/McpPresetField;", "label", "requiredTarget", "requireOfficialUrl", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpCatalogParser {
    public static final McpCatalogParser INSTANCE = new McpCatalogParser();
    private static final Json.Companion json = Json.INSTANCE;
    private static final Regex idPattern = new Regex("[a-z0-9][a-z0-9.-]*");
    private static final Regex fieldIdPattern = new Regex("[A-Za-z][A-Za-z0-9_-]*");
    private static final Regex envPattern = new Regex("[A-Za-z_][A-Za-z0-9_]*");
    private static final Regex headerPattern = new Regex("[!#$%&'*+.^_`|~0-9A-Za-z-]+");
    private static final Regex pinnedVersion = new Regex("[0-9][A-Za-z0-9.+-]*");
    private static final Regex template = new Regex("\\{\\{([A-Za-z][A-Za-z0-9_-]*)\\}\\}");
    private static final Set<String> reservedHeaders = SetsKt.setOf((Object[]) new String[]{"authorization", "accept", "content-type", "content-length", "host", "mcp-session-id", "mcp-protocol-version"});

    private McpCatalogParser() {
    }

    public final McpCatalog parse(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Json.Companion companion = json;
            companion.getSerializersModule();
            McpCatalog mcpCatalog = (McpCatalog) companion.decodeFromString(McpCatalog.INSTANCE.serializer(), text);
            if (mcpCatalog.getFormatVersion() != 1) {
                throw new IllegalArgumentException(("Unsupported MCP catalog format " + mcpCatalog.getFormatVersion()).toString());
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (McpPreset mcpPreset : mcpCatalog.getPresets()) {
                if (!linkedHashSet.add(mcpPreset.getId())) {
                    throw new IllegalArgumentException(("Duplicate MCP preset id " + mcpPreset.getId()).toString());
                }
                INSTANCE.validatePreset(mcpPreset);
            }
            return mcpCatalog;
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid MCP catalog JSON: " + e.getMessage(), e);
        }
    }

    public final McpCatalog parseLenient(String text) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Json.Companion companion = json;
            companion.getSerializersModule();
            McpCatalog mcpCatalog = (McpCatalog) companion.decodeFromString(McpCatalog.INSTANCE.serializer(), text);
            if (mcpCatalog.getFormatVersion() != 1) {
                throw new IllegalArgumentException(("Unsupported MCP catalog format " + mcpCatalog.getFormatVersion()).toString());
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            List<McpPreset> presets = mcpCatalog.getPresets();
            ArrayList arrayList = new ArrayList();
            for (Object obj : presets) {
                McpPreset mcpPreset = (McpPreset) obj;
                if (linkedHashSet.add(mcpPreset.getId())) {
                    McpCatalogParser mcpCatalogParser = INSTANCE;
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        mcpCatalogParser.validatePreset(mcpPreset);
                        objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m9756isSuccessimpl(objM9749constructorimpl)) {
                        arrayList.add(obj);
                    }
                }
            }
            return new McpCatalog(mcpCatalog.getFormatVersion(), arrayList);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid MCP catalog JSON: " + e.getMessage(), e);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void validatePreset(McpPreset preset) {
        if (!idPattern.matches(preset.getId())) {
            throw new IllegalArgumentException("Invalid MCP preset id".toString());
        }
        if (StringsKt.isBlank(preset.getName()) || StringsKt.isBlank(preset.getCategory())) {
            throw new IllegalArgumentException("MCP preset name/category is blank".toString());
        }
        if (!preset.getSummary().getValues().isEmpty()) {
            Collection<String> collectionValues = preset.getSummary().getValues().values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator<T> it = collectionValues.iterator();
                while (it.hasNext()) {
                    if (!StringsKt.isBlank((String) it.next())) {
                    }
                }
            }
            char c = 1;
            char c2 = 2;
            if (!SetsKt.setOf((Object[]) new String[]{"streamable-http", "http-sse", "stdio"}).contains(preset.getTransport())) {
                throw new IllegalArgumentException(("Unsupported MCP transport " + preset.getTransport()).toString());
            }
            if (!SetsKt.setOf((Object[]) new String[]{ProviderStore.USE_NONE, "oauth", "fields"}).contains(preset.getAuth())) {
                throw new IllegalArgumentException(("Unsupported MCP auth " + preset.getAuth()).toString());
            }
            requireOfficialUrl(preset.getOfficialSource(), "official source");
            boolean zAreEqual = Intrinsics.areEqual(preset.getTransport(), "stdio");
            if (zAreEqual) {
                if (preset.getEndpoint().length() != 0 || preset.getCommand().isEmpty()) {
                    throw new IllegalArgumentException("stdio preset needs argv only".toString());
                }
                List<String> command = preset.getCommand();
                if (!(command instanceof Collection) || !command.isEmpty()) {
                    for (String str : command) {
                        if (StringsKt.isBlank(str) || StringsKt.contains$default((CharSequence) str, (char) 0, false, 2, (Object) null)) {
                            throw new IllegalArgumentException("Invalid stdio argv".toString());
                        }
                    }
                }
            } else {
                if (!StringsKt.startsWith$default(preset.getEndpoint(), "https://", false, 2, (Object) null) || !preset.getCommand().isEmpty()) {
                    throw new IllegalArgumentException("Remote preset needs an official HTTPS endpoint".toString());
                }
                if (preset.getPackageSpec() != null) {
                    throw new IllegalArgumentException("Remote preset cannot declare a stdio package".toString());
                }
            }
            McpPackageSpec packageSpec = preset.getPackageSpec();
            if (packageSpec != null) {
                if (!zAreEqual) {
                    throw new IllegalArgumentException("Package declared for non-stdio preset".toString());
                }
                if (!SetsKt.setOf((Object[]) new String[]{"npm", "pypi"}).contains(packageSpec.getEcosystem())) {
                    throw new IllegalArgumentException("Unsupported package ecosystem".toString());
                }
                if (StringsKt.isBlank(packageSpec.getName()) || !pinnedVersion.matches(packageSpec.getVersion())) {
                    throw new IllegalArgumentException("Package version must be exact".toString());
                }
                INSTANCE.requireOfficialUrl(packageSpec.getSource(), "package source");
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (McpPresetField mcpPresetField : preset.getFields()) {
                if (!fieldIdPattern.matches(mcpPresetField.getId()) || !linkedHashSet.add(mcpPresetField.getId())) {
                    throw new IllegalArgumentException("Invalid or duplicate field id".toString());
                }
                if (!mcpPresetField.getLabel().getValues().isEmpty()) {
                    Collection<String> collectionValues2 = mcpPresetField.getLabel().getValues().values();
                    if (!(collectionValues2 instanceof Collection) || !collectionValues2.isEmpty()) {
                        Iterator<T> it2 = collectionValues2.iterator();
                        while (it2.hasNext()) {
                            if (!StringsKt.isBlank((String) it2.next())) {
                            }
                        }
                    }
                    String[] strArr = new String[5];
                    strArr[0] = "bearer";
                    strArr[c] = "header";
                    strArr[c2] = "env";
                    strArr[3] = ImagesContract.URL;
                    strArr[4] = "argv";
                    if (!SetsKt.setOf((Object[]) strArr).contains(mcpPresetField.getTarget())) {
                        throw new IllegalArgumentException(("Unsupported field target " + mcpPresetField.getTarget()).toString());
                    }
                    if (mcpPresetField.getSecret()) {
                        if (!SetsKt.setOf((Object[]) new String[]{"bearer", "header", "env"}).contains(mcpPresetField.getTarget())) {
                            throw new IllegalArgumentException("Secrets cannot enter URL or argv".toString());
                        }
                        if (!Intrinsics.areEqual(preset.getAuth(), "fields")) {
                            throw new IllegalArgumentException("OAuth/no-auth presets cannot require secret fields".toString());
                        }
                    }
                    String target = mcpPresetField.getTarget();
                    switch (target.hashCode()) {
                        case -1393032351:
                            if (target.equals("bearer") && (zAreEqual || !mcpPresetField.getSecret() || mcpPresetField.getName().length() != 0)) {
                                throw new IllegalArgumentException("Bearer target is invalid".toString());
                            }
                            break;
                            break;
                        case -1221270899:
                            if (!target.equals("header")) {
                                continue;
                            } else {
                                if (zAreEqual || !headerPattern.matches(mcpPresetField.getName())) {
                                    throw new IllegalArgumentException("Invalid header target".toString());
                                }
                                if (!mcpPresetField.getSecret()) {
                                    Set<String> set = reservedHeaders;
                                    String lowerCase = mcpPresetField.getName().toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                    if (set.contains(lowerCase)) {
                                        throw new IllegalArgumentException("Reserved header cannot be replaced".toString());
                                    }
                                }
                                if (!mcpPresetField.getSecret()) {
                                    continue;
                                } else {
                                    String lowerCase2 = mcpPresetField.getName().toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                    if (Intrinsics.areEqual(lowerCase2, "authorization")) {
                                        throw new IllegalArgumentException("Use bearer for Authorization".toString());
                                    }
                                }
                            }
                            break;
                        case 100589:
                            if (target.equals("env") && (!zAreEqual || !envPattern.matches(mcpPresetField.getName()))) {
                                throw new IllegalArgumentException("Invalid environment target".toString());
                            }
                            break;
                            break;
                        case 116079:
                            if (target.equals(ImagesContract.URL) && (zAreEqual || mcpPresetField.getSecret() || mcpPresetField.getName().length() != 0)) {
                                throw new IllegalArgumentException("Invalid URL field".toString());
                            }
                            break;
                        case 3002592:
                            if (target.equals("argv") && (!zAreEqual || mcpPresetField.getSecret() || mcpPresetField.getName().length() != 0)) {
                                throw new IllegalArgumentException("Invalid argv field".toString());
                            }
                            break;
                            break;
                    }
                    c2 = 2;
                    c = 1;
                }
                throw new IllegalArgumentException("Field label is missing".toString());
            }
            List<McpPresetField> fields = preset.getFields();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(fields, 10)), 16));
            for (Object obj : fields) {
                linkedHashMap.put(((McpPresetField) obj).getId(), obj);
            }
            validateTemplates(preset.getEndpoint(), linkedHashMap, ImagesContract.URL, ImagesContract.URL);
            Iterator<T> it3 = preset.getCommand().iterator();
            while (it3.hasNext()) {
                INSTANCE.validateTemplates((String) it3.next(), linkedHashMap, "argv", "argv");
            }
            List<McpPresetField> fields2 = preset.getFields();
            ArrayList<McpPresetField> arrayList = new ArrayList();
            for (Object obj2 : fields2) {
                if (Intrinsics.areEqual(((McpPresetField) obj2).getTarget(), ImagesContract.URL)) {
                    arrayList.add(obj2);
                }
            }
            for (McpPresetField mcpPresetField2 : arrayList) {
                Regex regex = template;
                if (regex.containsMatchIn(preset.getEndpoint())) {
                    Iterator it4 = Regex.findAll$default(regex, preset.getEndpoint(), 0, 2, null).iterator();
                    do {
                        if (it4.hasNext()) {
                        }
                    } while (!Intrinsics.areEqual(((MatchResult) it4.next()).getGroupValues().get(1), mcpPresetField2.getId()));
                }
                throw new IllegalArgumentException("URL field is not referenced".toString());
            }
            List<McpPresetField> fields3 = preset.getFields();
            ArrayList<McpPresetField> arrayList2 = new ArrayList();
            for (Object obj3 : fields3) {
                if (Intrinsics.areEqual(((McpPresetField) obj3).getTarget(), "argv")) {
                    arrayList2.add(obj3);
                }
            }
            for (McpPresetField mcpPresetField3 : arrayList2) {
                List<String> command2 = preset.getCommand();
                if (!(command2 instanceof Collection) || !command2.isEmpty()) {
                    Iterator<T> it5 = command2.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            Iterator it6 = Regex.findAll$default(template, (String) it5.next(), 0, 2, null).iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    if (Intrinsics.areEqual(((MatchResult) it6.next()).getGroupValues().get(1), mcpPresetField3.getId())) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                throw new IllegalArgumentException("argv field is not referenced".toString());
            }
            for (Map.Entry<String, String> entry : preset.getHeaders().entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (headerPattern.matches(key)) {
                    Set<String> set2 = reservedHeaders;
                    String lowerCase3 = key.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (!set2.contains(lowerCase3)) {
                        String str2 = value;
                        if (StringsKt.isBlank(str2) || StringsKt.contains$default((CharSequence) str2, (CharSequence) StringUtils.CR, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, (CharSequence) StringUtils.LF, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, (CharSequence) "{{", false, 2, (Object) null)) {
                            throw new IllegalArgumentException("Fixed headers must be non-secret literals".toString());
                        }
                    }
                }
                throw new IllegalArgumentException("Invalid fixed header".toString());
            }
            return;
        }
        throw new IllegalArgumentException("MCP preset summary is missing".toString());
    }

    private final void validateTemplates(String value, Map<String, McpPresetField> fields, String label, String requiredTarget) {
        String str = value;
        Iterator it = SequencesKt.toList(Regex.findAll$default(template, str, 0, 2, null)).iterator();
        while (it.hasNext()) {
            McpPresetField mcpPresetField = fields.get(((MatchResult) it.next()).getGroupValues().get(1));
            if (mcpPresetField == null) {
                throw new IllegalArgumentException("Unknown " + label + " template field");
            }
            if (!Intrinsics.areEqual(mcpPresetField.getTarget(), requiredTarget) || !mcpPresetField.getRequired()) {
                throw new IllegalArgumentException((label + " template uses the wrong field target").toString());
            }
        }
        Regex regex = template;
        if (StringsKt.contains$default((CharSequence) regex.replace(str, ""), (CharSequence) "{{", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) regex.replace(str, ""), (CharSequence) "}}", false, 2, (Object) null)) {
            throw new IllegalArgumentException(("Malformed " + label + " template").toString());
        }
    }

    private final void requireOfficialUrl(String value, String label) {
        Object objM9749constructorimpl;
        String host;
        try {
            Result.Companion companion = Result.INSTANCE;
            McpCatalogParser mcpCatalogParser = this;
            objM9749constructorimpl = Result.m9749constructorimpl(new URI(value));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        URI uri = (URI) objM9749constructorimpl;
        if (!StringsKt.isBlank(value)) {
            if (Intrinsics.areEqual(uri != null ? uri.getScheme() : null, ProxyConfig.MATCH_HTTPS) && (host = uri.getHost()) != null && !StringsKt.isBlank(host)) {
                return;
            }
        }
        throw new IllegalArgumentException(("MCP " + label + " must be an HTTPS URL").toString());
    }
}
