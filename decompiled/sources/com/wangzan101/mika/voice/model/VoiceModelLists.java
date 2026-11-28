package com.wangzan101.mika.voice.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceModelLists.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007J*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007Jt\u0010\r\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00182\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007J`\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001c2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0018JT\u0010\u001e\u001a\u0004\u0018\u00010\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0018J\u001e\u0010\u001f\u001a\u00020\u0005*\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelLists;", "", "<init>", "()V", "template", "Lcom/wangzan101/mika/voice/model/VoiceModel;", "models", "", "cap", "Lcom/wangzan101/mika/voice/model/VoiceCapability;", "fallback", "templated", "", "derive", "serviceId", "", "id", "name", "caps", "origin", "Lcom/wangzan101/mika/voice/model/VoiceModelOrigin;", "guessed", "", "retarget", "Lkotlin/Function1;", "merge", "current", "listing", "Lcom/wangzan101/mika/voice/model/VoiceListing;", "keep", "manual", "withVoices", "entry", "Lcom/wangzan101/mika/voice/model/ListedModel;", "GUESS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceModelLists {
    public static final VoiceModelLists INSTANCE = new VoiceModelLists();
    private static final Set<VoiceCapability> GUESS = SetsKt.setOf((Object[]) new VoiceCapability[]{VoiceCapability.STT, VoiceCapability.TTS});
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceModel derive$lambda$4(VoiceModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceModel manual$lambda$17(VoiceModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceModel merge$lambda$7(VoiceModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    private VoiceModelLists() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoiceModel template$default(VoiceModelLists voiceModelLists, List list, VoiceCapability voiceCapability, List list2, int i, Object obj) {
        if ((i & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return voiceModelLists.template(list, voiceCapability, list2);
    }

    public final VoiceModel template(List<VoiceModel> models, VoiceCapability cap, List<VoiceModel> fallback) {
        Object next;
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(cap, "cap");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        ArrayList arrayList = new ArrayList();
        for (Object obj : models) {
            if (((VoiceModel) obj).getCapabilities().contains(cap)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        Object obj2 = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iOrdinal = ((VoiceModel) next).getOrigin().ordinal();
                do {
                    Object next2 = it.next();
                    int iOrdinal2 = ((VoiceModel) next2).getOrigin().ordinal();
                    if (iOrdinal > iOrdinal2) {
                        next = next2;
                        iOrdinal = iOrdinal2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        VoiceModel voiceModel = (VoiceModel) next;
        if (voiceModel != null) {
            return voiceModel;
        }
        for (Object obj3 : fallback) {
            if (((VoiceModel) obj3).getCapabilities().contains(cap)) {
                obj2 = obj3;
                break;
            }
        }
        return (VoiceModel) obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Set templated$default(VoiceModelLists voiceModelLists, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return voiceModelLists.templated(list, list2);
    }

    public final Set<VoiceCapability> templated(List<VoiceModel> models, List<VoiceModel> fallback) {
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        EnumEntries<VoiceCapability> entries = VoiceCapability.getEntries();
        ArrayList arrayList = new ArrayList();
        for (VoiceCapability voiceCapability : entries) {
            if (INSTANCE.template(models, voiceCapability, fallback) != null) {
                arrayList.add(voiceCapability);
            }
        }
        return CollectionsKt.toSet(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoiceModel derive$default(VoiceModelLists voiceModelLists, List list, String str, String str2, String str3, Set set, VoiceModelOrigin voiceModelOrigin, boolean z, Function1 function1, List list2, int i, Object obj) {
        return voiceModelLists.derive(list, str, str2, str3, set, voiceModelOrigin, (i & 64) != 0 ? false : z, (i & 128) != 0 ? new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceModelLists$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return VoiceModelLists.derive$lambda$4((VoiceModel) obj2);
            }
        } : function1, (i & 256) != 0 ? CollectionsKt.emptyList() : list2);
    }

    private static final VoiceModel derive$of(Set<? extends VoiceCapability> set, List<VoiceModel> list, List<VoiceModel> list2, VoiceCapability voiceCapability) {
        if (set.contains(voiceCapability)) {
            return INSTANCE.template(list, voiceCapability, list2);
        }
        return null;
    }

    public final VoiceModel derive(List<VoiceModel> models, String serviceId, String id, String name, Set<? extends VoiceCapability> caps, VoiceModelOrigin origin, boolean guessed, Function1<? super VoiceModel, VoiceModel> retarget, List<VoiceModel> fallback) {
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(caps, "caps");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(retarget, "retarget");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        EnumEntries<VoiceCapability> entries = VoiceCapability.getEntries();
        if (!(entries instanceof Collection) || !entries.isEmpty()) {
            Iterator<VoiceCapability> it = entries.iterator();
            while (it.hasNext()) {
                if (derive$of(caps, models, fallback, it.next()) != null) {
                    String str = name;
                    if (StringsKt.isBlank(str)) {
                        str = id;
                    }
                    String str2 = str;
                    VoiceModel voiceModelDerive$of = derive$of(caps, models, fallback, VoiceCapability.STT);
                    SttBinding stt = voiceModelDerive$of != null ? voiceModelDerive$of.getStt() : null;
                    VoiceModel voiceModelDerive$of2 = derive$of(caps, models, fallback, VoiceCapability.TTS);
                    TtsBinding tts = voiceModelDerive$of2 != null ? voiceModelDerive$of2.getTts() : null;
                    VoiceModel voiceModelDerive$of3 = derive$of(caps, models, fallback, VoiceCapability.REALTIME);
                    return retarget.invoke(new VoiceModel(serviceId, id, str2, stt, tts, voiceModelDerive$of3 != null ? voiceModelDerive$of3.getRealtime() : null, origin, guessed));
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List merge$default(VoiceModelLists voiceModelLists, List list, String str, VoiceListing voiceListing, Set set, List list2, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            set = SetsKt.emptySet();
        }
        Set set2 = set;
        if ((i & 16) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        List list3 = list2;
        if ((i & 32) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceModelLists$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VoiceModelLists.merge$lambda$7((VoiceModel) obj2);
                }
            };
        }
        return voiceModelLists.merge(list, str, voiceListing, set2, list3, function1);
    }

    public final List<VoiceModel> merge(List<VoiceModel> current, String serviceId, VoiceListing listing, Set<String> keep, List<VoiceModel> fallback, Function1<? super VoiceModel, VoiceModel> retarget) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(listing, "listing");
        Intrinsics.checkNotNullParameter(keep, "keep");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        Intrinsics.checkNotNullParameter(retarget, "retarget");
        List<VoiceModel> list = current;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((VoiceModel) obj).getOrigin() != VoiceModelOrigin.Listed) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        HashSet hashSet = new HashSet();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            hashSet.add(((VoiceModel) it.next()).getId());
        }
        HashSet hashSet2 = hashSet;
        Set<VoiceCapability> setTemplated = templated(current, fallback);
        List<ListedModel> models = listing.getModels();
        HashSet hashSet3 = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : models) {
            if (hashSet3.add(((ListedModel) obj2).getId())) {
                arrayList3.add(obj2);
            }
        }
        ArrayList<ListedModel> arrayList4 = new ArrayList();
        for (Object obj3 : arrayList3) {
            ListedModel listedModel = (ListedModel) obj3;
            if (!StringsKt.isBlank(listedModel.getId()) && !hashSet2.contains(listedModel.getId())) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (ListedModel listedModel2 : arrayList4) {
            Set<VoiceCapability> set = setTemplated;
            Set<? extends VoiceCapability> setIntersect = CollectionsKt.intersect(listedModel2.getCaps(), set);
            boolean zIsEmpty = setIntersect.isEmpty();
            if (zIsEmpty) {
                setIntersect = CollectionsKt.intersect(set, GUESS);
            }
            ArrayList arrayList6 = arrayList5;
            VoiceModel voiceModelDerive = INSTANCE.derive(current, serviceId, listedModel2.getId(), listedModel2.getName(), setIntersect, VoiceModelOrigin.Listed, zIsEmpty, retarget, fallback);
            if (voiceModelDerive != null) {
                arrayList6.add(voiceModelDerive);
            }
            arrayList5 = arrayList6;
        }
        ArrayList arrayList7 = arrayList5;
        HashSet hashSet4 = new HashSet();
        Iterator it2 = arrayList7.iterator();
        while (it2.hasNext()) {
            hashSet4.add(((VoiceModel) it2.next()).getId());
        }
        HashSet hashSet5 = hashSet4;
        ArrayList arrayList8 = new ArrayList();
        for (Object obj4 : list) {
            VoiceModel voiceModel = (VoiceModel) obj4;
            if (voiceModel.getOrigin() == VoiceModelOrigin.Listed && !hashSet5.contains(voiceModel.getId()) && keep.contains(voiceModel.getId())) {
                arrayList8.add(obj4);
            }
        }
        ArrayList arrayList9 = arrayList8;
        List<ListedModel> models2 = listing.getModels();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(models2, 10)), 16));
        for (Object obj5 : models2) {
            linkedHashMap.put(((ListedModel) obj5).getId(), obj5);
        }
        List<VoiceModel> listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList7), (Iterable) arrayList9);
        ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
        for (VoiceModel voiceModel2 : listPlus) {
            arrayList10.add(INSTANCE.withVoices(voiceModel2, (ListedModel) linkedHashMap.get(voiceModel2.getId()), listing));
        }
        return arrayList10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoiceModel manual$default(VoiceModelLists voiceModelLists, List list, String str, String str2, VoiceCapability voiceCapability, List list2, Function1 function1, int i, Object obj) {
        if ((i & 16) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        List list3 = list2;
        if ((i & 32) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceModelLists$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VoiceModelLists.manual$lambda$17((VoiceModel) obj2);
                }
            };
        }
        return voiceModelLists.manual(list, str, str2, voiceCapability, list3, function1);
    }

    public final VoiceModel manual(List<VoiceModel> current, String serviceId, String id, VoiceCapability cap, List<VoiceModel> fallback, Function1<? super VoiceModel, VoiceModel> retarget) {
        VoiceModel voiceModelDerive$default;
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(cap, "cap");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        Intrinsics.checkNotNullParameter(retarget, "retarget");
        String string = StringsKt.trim((CharSequence) id).toString();
        Object obj = null;
        if (string.length() == 0 || (voiceModelDerive$default = derive$default(this, current, serviceId, string, string, SetsKt.setOf(cap), VoiceModelOrigin.Manual, false, retarget, fallback, 64, null)) == null) {
            return null;
        }
        for (Object obj2 : current) {
            if (Intrinsics.areEqual(((VoiceModel) obj2).getId(), string)) {
                obj = obj2;
                break;
            }
        }
        VoiceModel voiceModel = (VoiceModel) obj;
        if (voiceModel == null) {
            return voiceModelDerive$default;
        }
        if (voiceModel.getCapabilities().contains(cap)) {
            return voiceModel;
        }
        SttBinding stt = voiceModel.getStt();
        if (stt == null) {
            stt = voiceModelDerive$default.getStt();
        }
        SttBinding sttBinding = stt;
        TtsBinding tts = voiceModel.getTts();
        if (tts == null) {
            tts = voiceModelDerive$default.getTts();
        }
        TtsBinding ttsBinding = tts;
        RealtimeBinding realtime = voiceModel.getRealtime();
        return voiceModel.copy((254 & 1) != 0 ? voiceModel.serviceId : null, (254 & 2) != 0 ? voiceModel.id : null, (254 & 4) != 0 ? voiceModel.displayName : null, (254 & 8) != 0 ? voiceModel.stt : sttBinding, (254 & 16) != 0 ? voiceModel.tts : ttsBinding, (254 & 32) != 0 ? voiceModel.realtime : realtime == null ? voiceModelDerive$default.getRealtime() : realtime, (254 & 64) != 0 ? voiceModel.origin : null, (254 & 128) != 0 ? voiceModel.guessed : false);
    }

    private final VoiceModel withVoices(VoiceModel voiceModel, ListedModel listedModel, VoiceListing voiceListing) {
        Pair pair;
        TtsBinding tts = voiceModel.getTts();
        if (tts == null) {
            return voiceModel;
        }
        if (listedModel == null || listedModel.getVoices().isEmpty()) {
            if (voiceListing.getVoices().isEmpty()) {
                return voiceModel;
            }
            pair = TuplesKt.to(voiceListing.getVoices(), voiceListing.getVoiceNames());
        } else {
            pair = TuplesKt.to(listedModel.getVoices(), listedModel.getVoiceNames());
        }
        List list = (List) pair.component1();
        Map map = (Map) pair.component2();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        if (listDistinct.isEmpty()) {
            return voiceModel;
        }
        String voice = tts.getVoice();
        if (!listDistinct.contains(voice)) {
            voice = null;
        }
        if (voice == null) {
            voice = (String) CollectionsKt.first(listDistinct);
        }
        String str = voice;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (listDistinct.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return voiceModel.copy((254 & 1) != 0 ? voiceModel.serviceId : null, (254 & 2) != 0 ? voiceModel.id : null, (254 & 4) != 0 ? voiceModel.displayName : null, (254 & 8) != 0 ? voiceModel.stt : null, (254 & 16) != 0 ? voiceModel.tts : TtsBinding.copy$default(tts, null, null, null, str, listDistinct, linkedHashMap, 7, null), (254 & 32) != 0 ? voiceModel.realtime : null, (254 & 64) != 0 ? voiceModel.origin : null, (254 & 128) != 0 ? voiceModel.guessed : false);
    }
}
