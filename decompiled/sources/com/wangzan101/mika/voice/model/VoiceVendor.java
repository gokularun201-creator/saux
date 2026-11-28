package com.wangzan101.mika.voice.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceVendors.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u001e\u0010\n\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000b\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0006\u0018\u00010\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010!\u001a\u00020\u0003J\u001a\u0010\"\u001a\u00020\r2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fJ\u000e\u0010$\u001a\u00020%2\u0006\u0010!\u001a\u00020\u0003J\u000e\u0010&\u001a\u00020%2\u0006\u0010!\u001a\u00020\u0003J\u0018\u0010'\u001a\u00020%2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003H\u0002J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003J!\u0010-\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f\u0012\u0004\u0012\u00020\r0\u000bHÂ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0015\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u001d\u00101\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0006\u0018\u00010\u000bHÂ\u0003J¯\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062 \b\u0002\u0010\n\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f\u0012\u0004\u0012\u00020\r0\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0006\u0018\u00010\u000bHÆ\u0001J\u0013\u00103\u001a\u00020%2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R&\u0010\n\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\"\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0006\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceVendor;", "", "id", "", "name", "fields", "", "Lcom/wangzan101/mika/voice/model/VendorField;", "preview", "Lcom/wangzan101/mika/voice/model/VoiceModel;", "build", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/voice/model/VoicePresetPlan;", "lister", "Lcom/wangzan101/mika/voice/model/VoiceModelLister;", "retarget", "legacyIds", "builtins", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/voice/model/VoiceModelLister;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getId", "()Ljava/lang/String;", "getName", "getFields", "()Ljava/util/List;", "getPreview", "getLister", "()Lcom/wangzan101/mika/voice/model/VoiceModelLister;", "getRetarget", "()Lkotlin/jvm/functions/Function1;", "getLegacyIds", "models", "serviceId", "plan", "values", "owns", "", "builds", "matches", "prefix", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VoiceVendor {
    public static final int $stable = 8;
    private final Function1<Map<String, String>, VoicePresetPlan> build;
    private final Function1<String, List<VoiceModel>> builtins;
    private final List<VendorField> fields;
    private final String id;
    private final List<String> legacyIds;
    private final VoiceModelLister lister;
    private final String name;
    private final List<VoiceModel> preview;
    private final Function1<VoiceModel, VoiceModel> retarget;

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceModel _init_$lambda$0(VoiceModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    private final Function1<Map<String, String>, VoicePresetPlan> component5() {
        return this.build;
    }

    private final Function1<String, List<VoiceModel>> component9() {
        return this.builtins;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<VendorField> component3() {
        return this.fields;
    }

    public final List<VoiceModel> component4() {
        return this.preview;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final VoiceModelLister getLister() {
        return this.lister;
    }

    public final Function1<VoiceModel, VoiceModel> component7() {
        return this.retarget;
    }

    public final List<String> component8() {
        return this.legacyIds;
    }

    public final VoiceVendor copy(String id, String name, List<VendorField> fields, List<VoiceModel> preview, Function1<? super Map<String, String>, VoicePresetPlan> build, VoiceModelLister lister, Function1<? super VoiceModel, VoiceModel> retarget, List<String> legacyIds, Function1<? super String, ? extends List<VoiceModel>> builtins) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(preview, "preview");
        Intrinsics.checkNotNullParameter(build, "build");
        Intrinsics.checkNotNullParameter(retarget, "retarget");
        Intrinsics.checkNotNullParameter(legacyIds, "legacyIds");
        return new VoiceVendor(id, name, fields, preview, build, lister, retarget, legacyIds, builtins);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceVendor)) {
            return false;
        }
        VoiceVendor voiceVendor = (VoiceVendor) other;
        return Intrinsics.areEqual(this.id, voiceVendor.id) && Intrinsics.areEqual(this.name, voiceVendor.name) && Intrinsics.areEqual(this.fields, voiceVendor.fields) && Intrinsics.areEqual(this.preview, voiceVendor.preview) && Intrinsics.areEqual(this.build, voiceVendor.build) && Intrinsics.areEqual(this.lister, voiceVendor.lister) && Intrinsics.areEqual(this.retarget, voiceVendor.retarget) && Intrinsics.areEqual(this.legacyIds, voiceVendor.legacyIds) && Intrinsics.areEqual(this.builtins, voiceVendor.builtins);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.fields.hashCode()) * 31) + this.preview.hashCode()) * 31) + this.build.hashCode()) * 31;
        VoiceModelLister voiceModelLister = this.lister;
        int iHashCode2 = (((((iHashCode + (voiceModelLister == null ? 0 : voiceModelLister.hashCode())) * 31) + this.retarget.hashCode()) * 31) + this.legacyIds.hashCode()) * 31;
        Function1<String, List<VoiceModel>> function1 = this.builtins;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        return "VoiceVendor(id=" + this.id + ", name=" + this.name + ", fields=" + this.fields + ", preview=" + this.preview + ", build=" + this.build + ", lister=" + this.lister + ", retarget=" + this.retarget + ", legacyIds=" + this.legacyIds + ", builtins=" + this.builtins + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceVendor(String id, String name, List<VendorField> fields, List<VoiceModel> preview, Function1<? super Map<String, String>, VoicePresetPlan> build, VoiceModelLister voiceModelLister, Function1<? super VoiceModel, VoiceModel> retarget, List<String> legacyIds, Function1<? super String, ? extends List<VoiceModel>> function1) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(preview, "preview");
        Intrinsics.checkNotNullParameter(build, "build");
        Intrinsics.checkNotNullParameter(retarget, "retarget");
        Intrinsics.checkNotNullParameter(legacyIds, "legacyIds");
        this.id = id;
        this.name = name;
        this.fields = fields;
        this.preview = preview;
        this.build = build;
        this.lister = voiceModelLister;
        this.retarget = retarget;
        this.legacyIds = legacyIds;
        this.builtins = function1;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<VendorField> getFields() {
        return this.fields;
    }

    public final List<VoiceModel> getPreview() {
        return this.preview;
    }

    public final VoiceModelLister getLister() {
        return this.lister;
    }

    public /* synthetic */ VoiceVendor(String str, String str2, List list, List list2, Function1 function1, VoiceModelLister voiceModelLister, Function1 function2, List list3, Function1 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, list2, function1, (i & 32) != 0 ? null : voiceModelLister, (i & 64) != 0 ? new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceVendor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceVendor._init_$lambda$0((VoiceModel) obj);
            }
        } : function2, (i & 128) != 0 ? CollectionsKt.emptyList() : list3, (i & 256) != 0 ? null : function3);
    }

    public final Function1<VoiceModel, VoiceModel> getRetarget() {
        return this.retarget;
    }

    public final List<String> getLegacyIds() {
        return this.legacyIds;
    }

    public final List<VoiceModel> models(String serviceId) {
        List<VoiceModel> listInvoke;
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Function1<String, List<VoiceModel>> function1 = this.builtins;
        if (function1 != null && (listInvoke = function1.invoke(serviceId)) != null) {
            return listInvoke;
        }
        List<VoiceModel> list = this.preview;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (VoiceModel voiceModel : list) {
            arrayList.add(voiceModel.copy((254 & 1) != 0 ? voiceModel.serviceId : serviceId, (254 & 2) != 0 ? voiceModel.id : null, (254 & 4) != 0 ? voiceModel.displayName : null, (254 & 8) != 0 ? voiceModel.stt : null, (254 & 16) != 0 ? voiceModel.tts : null, (254 & 32) != 0 ? voiceModel.realtime : null, (254 & 64) != 0 ? voiceModel.origin : null, (254 & 128) != 0 ? voiceModel.guessed : false));
        }
        return arrayList;
    }

    public final VoicePresetPlan plan(Map<String, String> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        Function1<Map<String, String>, VoicePresetPlan> function1 = this.build;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(values.size()));
        Iterator<T> it = values.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), StringsKt.trim((CharSequence) entry.getValue()).toString());
        }
        return function1.invoke(linkedHashMap);
    }

    public final boolean owns(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf(this.id), (Iterable) this.legacyIds);
        if ((listPlus instanceof Collection) && listPlus.isEmpty()) {
            return false;
        }
        Iterator it = listPlus.iterator();
        while (it.hasNext()) {
            if (matches(serviceId, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final boolean builds(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        return matches(serviceId, this.id);
    }

    private final boolean matches(String serviceId, String prefix) {
        return Intrinsics.areEqual(serviceId, prefix) || StringsKt.startsWith$default(serviceId, new StringBuilder().append(prefix).append(":").toString(), false, 2, (Object) null);
    }
}
