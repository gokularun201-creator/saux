package com.wangzan101.mika.settings;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.cap.transcribe.TranscribeCapabilityKt;
import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.ListedModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModelOptions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fJ*\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005J&\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0006\u0010\u0013\u001a\u00020\u000eJ\u001e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005H\u0002J\u000e\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0006J\u000e\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u001aJ%\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\"J,\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010!\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00052\b\b\u0002\u0010&\u001a\u00020\fJ,\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010!\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00052\u0006\u0010&\u001a\u00020\fH\u0002R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/wangzan101/mika/settings/ModelOptions;", "", "<init>", "()V", "merge", "", "Lcom/wangzan101/mika/settings/ModelOption;", "listed", "Lcom/wangzan101/mika/core/model/ListedModel;", "base", "Lcom/wangzan101/mika/core/model/Capabilities;", "includeUnsupported", "", "candidates", "", "options", "familyTokens", "defaultMain", "familyOf", "baseUrl", "inFamily", "o", "tokens", "looksNonChat", "NON_CHAT_WORDS", "contextLabel", "", "seesImages", "stored", "userSaid", "usedForVision", "(ZLjava/lang/Boolean;Z)Z", "baseOf", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "ofProvider", "configs", "Lcom/wangzan101/mika/settings/ProviderConfig;", "includeTts", "listedOf", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelOptions {
    public static final ModelOptions INSTANCE = new ModelOptions();
    private static final List<String> NON_CHAT_WORDS = CollectionsKt.listOf((Object[]) new String[]{"embed", "rerank", "tts", "whisper", TranscribeCapabilityKt.TRANSCRIBE, "speech", AudioCapabilityKt.AUDIO, "realtime", "image", "dall", "moderation", OptionalModuleUtils.OCR, "asr"});
    public static final int $stable = 8;

    private ModelOptions() {
    }

    public static /* synthetic */ List merge$default(ModelOptions modelOptions, List list, Capabilities capabilities, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return modelOptions.merge(list, capabilities, z);
    }

    public final List<ModelOption> merge(List<ListedModel> listed, Capabilities base, boolean includeUnsupported) {
        Intrinsics.checkNotNullParameter(listed, "listed");
        Intrinsics.checkNotNullParameter(base, "base");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listed) {
            ListedModel listedModel = (ListedModel) obj;
            if (includeUnsupported || listedModel.getUsable()) {
                arrayList.add(obj);
            }
        }
        ArrayList<ListedModel> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (ListedModel listedModel2 : arrayList2) {
            String id = listedModel2.getId();
            Boolean toolCalls = listedModel2.getToolCalls();
            boolean zBooleanValue = toolCalls != null ? toolCalls.booleanValue() : base.getToolCalls();
            Boolean vision = listedModel2.getVision();
            boolean zBooleanValue2 = vision != null ? vision.booleanValue() : base.getVision();
            Integer contextTokens = listedModel2.getContextTokens();
            int iIntValue = contextTokens != null ? contextTokens.intValue() : base.getContextTokens();
            Boolean reasoning = listedModel2.getReasoning();
            arrayList3.add(new ModelOption(id, base.copy((255 & 1) != 0 ? base.toolCalls : zBooleanValue, (255 & 2) != 0 ? base.vision : zBooleanValue2, (255 & 4) != 0 ? base.contextTokens : iIntValue, (255 & 8) != 0 ? base.reasoning : reasoning != null ? reasoning.booleanValue() : base.getReasoning(), (255 & 16) != 0 ? base.groundingVerified : false, (255 & 32) != 0 ? base.promptCaching : null, (255 & 64) != 0 ? base.maxImages : 0, (255 & 128) != 0 ? base.compactionTriggerTokens : null, (255 & 256) != 0 ? base.compactionEveryRounds : null), listedModel2.getToolCalls() != null, listedModel2.getVision() != null, listedModel2.getContextTokens() != null, listedModel2.getDisplayName(), listedModel2.getChat(), false, null, 384, null));
        }
        return CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.wangzan101.mika.settings.ModelOptions$merge$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(!((ModelOption) t).getCanBeMain() ? 1 : 0), Integer.valueOf(!((ModelOption) t2).getCanBeMain() ? 1 : 0));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List candidates$default(ModelOptions modelOptions, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return modelOptions.candidates(list, list2);
    }

    public final List<String> candidates(List<ModelOption> options, List<String> familyTokens) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(familyTokens, "familyTokens");
        ArrayList arrayList = new ArrayList();
        for (Object obj : options) {
            ModelOption modelOption = (ModelOption) obj;
            if (modelOption.getCanBeMain() && !INSTANCE.looksNonChat(modelOption)) {
                arrayList.add(obj);
            }
        }
        ArrayList<ModelOption> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (ModelOption modelOption2 : arrayList2) {
            arrayList3.add(new Triple(modelOption2, Boolean.valueOf(INSTANCE.inFamily(modelOption2, familyTokens)), ModelVersion.INSTANCE.of(modelOption2.getId())));
        }
        final Comparator comparatorCompareBy = ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.settings.ModelOptions$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ModelOptions.candidates$lambda$5((Triple) obj2);
            }
        }, new Function1() { // from class: com.wangzan101.mika.settings.ModelOptions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ModelOptions.candidates$lambda$6((Triple) obj2);
            }
        });
        List listSortedWith = CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.wangzan101.mika.settings.ModelOptions$candidates$$inlined$thenComparator$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparatorCompareBy.compare(t, t2);
                if (iCompare != 0) {
                    return iCompare;
                }
                Triple triple = (Triple) t2;
                Triple triple2 = (Triple) t;
                if (((Boolean) triple2.getSecond()).booleanValue()) {
                    return ModelVersion.INSTANCE.getNEWEST_FIRST().compare(triple2.getThird(), triple.getThird());
                }
                return 0;
            }
        });
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList4.add(((ModelOption) ((Triple) it.next()).getFirst()).getId());
        }
        return arrayList4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable candidates$lambda$5(Triple it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(((Boolean) it.getSecond()).booleanValue() ? 0 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable candidates$lambda$6(Triple it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(((ModelOption) it.getFirst()).getToolCallsKnown() ? 0 : 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String defaultMain$default(ModelOptions modelOptions, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return modelOptions.defaultMain(list, list2);
    }

    public final String defaultMain(List<ModelOption> options, List<String> familyTokens) {
        Object next;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(familyTokens, "familyTokens");
        String str = (String) CollectionsKt.firstOrNull((List) candidates(options, familyTokens));
        if (str != null) {
            return str;
        }
        Iterator<T> it = options.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ModelOption) next).getCanBeMain());
        ModelOption modelOption = (ModelOption) next;
        if (modelOption != null) {
            return modelOption.getId();
        }
        return null;
    }

    public final List<String> familyOf(String baseUrl) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        ProviderPreset providerPresetForBaseUrl = ProviderPresets.INSTANCE.forBaseUrl(StringsKt.trim((CharSequence) baseUrl).toString());
        List<String> familyTokens = providerPresetForBaseUrl != null ? providerPresetForBaseUrl.getFamilyTokens() : null;
        return familyTokens == null ? CollectionsKt.emptyList() : familyTokens;
    }

    private final boolean inFamily(ModelOption o, List<String> tokens) {
        List<String> list = tokens;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (String str : list) {
            if (StringsKt.contains((CharSequence) o.getId(), (CharSequence) str, true) || StringsKt.contains((CharSequence) o.getDisplayName(), (CharSequence) str, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean looksNonChat(ModelOption o) {
        Intrinsics.checkNotNullParameter(o, "o");
        Boolean chat = o.getChat();
        if (chat == null) {
            String lowerCase = o.getId().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            List<String> listSplit = new Regex("[^a-z0-9]+").split(lowerCase, 0);
            if (!(listSplit instanceof Collection) || !listSplit.isEmpty()) {
                for (String str : listSplit) {
                    List<String> list = NON_CHAT_WORDS;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (StringsKt.startsWith$default(str, (String) it.next(), false, 2, (Object) null)) {
                                return true;
                            }
                        }
                    }
                }
            }
        } else if (!chat.booleanValue()) {
            return true;
        }
        return false;
    }

    public final String contextLabel(int tokens) {
        int i;
        StringBuilder sb;
        if (tokens >= 1000000 && tokens % 1000000 < 50000) {
            return (tokens / 1000000) + "M";
        }
        if (tokens >= 1000000) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.1fM", Arrays.copyOf(new Object[]{Double.valueOf(((double) tokens) / 1000000.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (tokens >= 1000) {
            if (tokens % 1024 == 0) {
                i = tokens / 1024;
                sb = new StringBuilder();
            } else {
                i = (tokens + 500) / 1000;
                sb = new StringBuilder();
            }
            return sb.append(i).append("K").toString();
        }
        return String.valueOf(tokens);
    }

    public final boolean seesImages(boolean stored, Boolean userSaid, boolean usedForVision) {
        if (userSaid != null) {
            return userSaid.booleanValue();
        }
        return usedForVision || stored;
    }

    public final Capabilities baseOf(Provider p) {
        Intrinsics.checkNotNullParameter(p, "p");
        ProviderPreset providerPresetForBaseUrl = ProviderPresets.INSTANCE.forBaseUrl(p.getBaseUrl());
        if (providerPresetForBaseUrl == null) {
            providerPresetForBaseUrl = ProviderPresets.INSTANCE.getCustom();
        }
        return providerPresetForBaseUrl.getCapabilities();
    }

    public static /* synthetic */ List ofProvider$default(ModelOptions modelOptions, Provider provider, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return modelOptions.ofProvider(provider, list, z);
    }

    public final List<ModelOption> ofProvider(Provider p, List<ProviderConfig> configs, boolean includeTts) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(configs, "configs");
        List<ModelOption> listListedOf = listedOf(p, configs, includeTts);
        ArrayList arrayList = new ArrayList();
        for (ModelOption modelOptionCopy : listListedOf) {
            Boolean bool = p.getVisionOverrides().get(modelOptionCopy.getId());
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                Capabilities capabilities = modelOptionCopy.getCapabilities();
                modelOptionCopy = modelOptionCopy.copy((509 & 1) != 0 ? modelOptionCopy.id : null, (509 & 2) != 0 ? modelOptionCopy.capabilities : capabilities.copy((255 & 1) != 0 ? capabilities.toolCalls : false, (255 & 2) != 0 ? capabilities.vision : zBooleanValue, (255 & 4) != 0 ? capabilities.contextTokens : 0, (255 & 8) != 0 ? capabilities.reasoning : false, (255 & 16) != 0 ? capabilities.groundingVerified : false, (255 & 32) != 0 ? capabilities.promptCaching : null, (255 & 64) != 0 ? capabilities.maxImages : 0, (255 & 128) != 0 ? capabilities.compactionTriggerTokens : null, (255 & 256) != 0 ? capabilities.compactionEveryRounds : null), (509 & 4) != 0 ? modelOptionCopy.toolCallsKnown : false, (509 & 8) != 0 ? modelOptionCopy.visionKnown : false, (509 & 16) != 0 ? modelOptionCopy.contextKnown : false, (509 & 32) != 0 ? modelOptionCopy.displayName : null, (509 & 64) != 0 ? modelOptionCopy.chat : null, (509 & 128) != 0 ? modelOptionCopy.typed : false, (509 & 256) != 0 ? modelOptionCopy.visionByUser : Boolean.valueOf(zBooleanValue));
            }
            if (modelOptionCopy != null) {
                arrayList.add(modelOptionCopy);
            }
        }
        return arrayList;
    }

    private final List<ModelOption> listedOf(Provider p, List<ProviderConfig> configs, boolean includeTts) {
        List<ListedModel> models;
        ModelOption modelOptionCopy;
        ArrayList arrayList = new ArrayList();
        for (Object obj : configs) {
            if (Intrinsics.areEqual(((ProviderConfig) obj).getProviderId(), p.getId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
        for (Object obj2 : arrayList2) {
            linkedHashMap.put(((ProviderConfig) obj2).getModel(), obj2);
        }
        Capabilities capabilitiesBaseOf = baseOf(p);
        List<ListedModel> models2 = p.getModels();
        if (models2 == null) {
            models2 = CollectionsKt.emptyList();
        }
        List<ModelOption> listMerge = merge(models2, capabilitiesBaseOf, includeTts);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMerge, 10));
        for (ModelOption modelOption : listMerge) {
            ProviderConfig providerConfig = (ProviderConfig) linkedHashMap.get(modelOption.getId());
            if (providerConfig != null && (modelOptionCopy = modelOption.copy((509 & 1) != 0 ? modelOption.id : null, (509 & 2) != 0 ? modelOption.capabilities : providerConfig.getCapabilities(), (509 & 4) != 0 ? modelOption.toolCallsKnown : false, (509 & 8) != 0 ? modelOption.visionKnown : false, (509 & 16) != 0 ? modelOption.contextKnown : false, (509 & 32) != 0 ? modelOption.displayName : null, (509 & 64) != 0 ? modelOption.chat : null, (509 & 128) != 0 ? modelOption.typed : false, (509 & 256) != 0 ? modelOption.visionByUser : null)) != null) {
                modelOption = modelOptionCopy;
            }
            arrayList3.add(modelOption);
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : arrayList2) {
            ProviderConfig providerConfig2 = (ProviderConfig) obj3;
            ArrayList arrayList6 = arrayList4;
            if (!(arrayList6 instanceof Collection) || !arrayList6.isEmpty()) {
                Iterator it = arrayList6.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!Intrinsics.areEqual(((ModelOption) it.next()).getId(), providerConfig2.getModel()));
            }
            arrayList5.add(obj3);
        }
        ArrayList<ProviderConfig> arrayList7 = arrayList5;
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
        for (ProviderConfig providerConfig3 : arrayList7) {
            boolean z = true;
            if (!p.getTypedModels().contains(providerConfig3.getModel()) && ((models = p.getModels()) == null || !models.isEmpty())) {
                z = false;
            }
            arrayList8.add(new ModelOption(providerConfig3.getModel(), providerConfig3.getCapabilities(), false, false, false, null, null, z, null, 352, null));
        }
        List listPlus = CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList8);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = listPlus.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(((ModelOption) it2.next()).getId());
        }
        LinkedHashSet linkedHashSet2 = linkedHashSet;
        Set<String> typedModels = p.getTypedModels();
        ArrayList arrayList9 = new ArrayList();
        for (Object obj4 : typedModels) {
            if (!linkedHashSet2.contains((String) obj4)) {
                arrayList9.add(obj4);
            }
        }
        List listSorted = CollectionsKt.sorted(arrayList9);
        ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSorted, 10));
        Iterator it3 = listSorted.iterator();
        while (it3.hasNext()) {
            arrayList10.add(new ModelOption((String) it3.next(), capabilitiesBaseOf, false, false, false, null, null, true, null, 352, null));
        }
        return CollectionsKt.plus((Collection) listPlus, (Iterable) arrayList10);
    }
}
