package com.wangzan101.mika.wechat;

import com.wangzan101.mika.pocket.PocketGuardManager;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WechatStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 62\u00020\u0001:\u000256Bw\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\u0004\b\u000f\u0010\u0010B\u0089\u0001\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u000f\u0010\u0015J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u0015\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\u0015\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\nHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003Jy\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0001J\u0013\u0010)\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0012HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001J%\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\b4R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001e¨\u00067"}, d2 = {"Lcom/wangzan101/mika/wechat/WechatState;", "", PocketGuardManager.ENABLED, "", "cursor", "", "threads", "", "contextTokens", "pending", "", "Lcom/wangzan101/mika/wechat/PendingWechatMessage;", "recentSources", "Lcom/wangzan101/mika/wechat/IndexedWechatMessage;", "acknowledgedMessages", "<init>", "(ZLjava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZLjava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEnabled", "()Z", "getCursor", "()Ljava/lang/String;", "getThreads", "()Ljava/util/Map;", "getContextTokens", "getPending", "()Ljava/util/List;", "getRecentSources", "getAcknowledgedMessages", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
final /* data */ class WechatState {
    private final List<String> acknowledgedMessages;
    private final Map<String, String> contextTokens;
    private final String cursor;
    private final boolean enabled;
    private final List<PendingWechatMessage> pending;
    private final List<IndexedWechatMessage> recentSources;
    private final Map<String, String> threads;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.wechat.WechatState$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WechatState._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.wechat.WechatState$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WechatState._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.wechat.WechatState$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WechatState._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.wechat.WechatState$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WechatState._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.wechat.WechatState$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WechatState._childSerializers$_anonymous_$3();
        }
    })};

    public WechatState() {
        this(false, (String) null, (Map) null, (Map) null, (List) null, (List) null, (List) null, 127, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(PendingWechatMessage$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(IndexedWechatMessage$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WechatState copy$default(WechatState wechatState, boolean z, String str, Map map, Map map2, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = wechatState.enabled;
        }
        if ((i & 2) != 0) {
            str = wechatState.cursor;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            map = wechatState.threads;
        }
        Map map3 = map;
        if ((i & 8) != 0) {
            map2 = wechatState.contextTokens;
        }
        Map map4 = map2;
        if ((i & 16) != 0) {
            list = wechatState.pending;
        }
        List list4 = list;
        if ((i & 32) != 0) {
            list2 = wechatState.recentSources;
        }
        List list5 = list2;
        if ((i & 64) != 0) {
            list3 = wechatState.acknowledgedMessages;
        }
        return wechatState.copy(z, str2, map3, map4, list4, list5, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCursor() {
        return this.cursor;
    }

    public final Map<String, String> component3() {
        return this.threads;
    }

    public final Map<String, String> component4() {
        return this.contextTokens;
    }

    public final List<PendingWechatMessage> component5() {
        return this.pending;
    }

    public final List<IndexedWechatMessage> component6() {
        return this.recentSources;
    }

    public final List<String> component7() {
        return this.acknowledgedMessages;
    }

    public final WechatState copy(boolean enabled, String cursor, Map<String, String> threads, Map<String, String> contextTokens, List<PendingWechatMessage> pending, List<IndexedWechatMessage> recentSources, List<String> acknowledgedMessages) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(contextTokens, "contextTokens");
        Intrinsics.checkNotNullParameter(pending, "pending");
        Intrinsics.checkNotNullParameter(recentSources, "recentSources");
        Intrinsics.checkNotNullParameter(acknowledgedMessages, "acknowledgedMessages");
        return new WechatState(enabled, cursor, threads, contextTokens, pending, recentSources, acknowledgedMessages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatState)) {
            return false;
        }
        WechatState wechatState = (WechatState) other;
        return this.enabled == wechatState.enabled && Intrinsics.areEqual(this.cursor, wechatState.cursor) && Intrinsics.areEqual(this.threads, wechatState.threads) && Intrinsics.areEqual(this.contextTokens, wechatState.contextTokens) && Intrinsics.areEqual(this.pending, wechatState.pending) && Intrinsics.areEqual(this.recentSources, wechatState.recentSources) && Intrinsics.areEqual(this.acknowledgedMessages, wechatState.acknowledgedMessages);
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.enabled) * 31) + this.cursor.hashCode()) * 31) + this.threads.hashCode()) * 31) + this.contextTokens.hashCode()) * 31) + this.pending.hashCode()) * 31) + this.recentSources.hashCode()) * 31) + this.acknowledgedMessages.hashCode();
    }

    public String toString() {
        return "WechatState(enabled=" + this.enabled + ", cursor=" + this.cursor + ", threads=" + this.threads + ", contextTokens=" + this.contextTokens + ", pending=" + this.pending + ", recentSources=" + this.recentSources + ", acknowledgedMessages=" + this.acknowledgedMessages + ")";
    }

    /* JADX INFO: compiled from: WechatStore.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/wechat/WechatState$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/wechat/WechatState;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<WechatState> serializer() {
            return WechatState$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WechatState(int i, boolean z, String str, Map map, Map map2, List list, List list2, List list3, SerializationConstructorMarker serializationConstructorMarker) {
        this.enabled = (i & 1) == 0 ? false : z;
        if ((i & 2) == 0) {
            this.cursor = "";
        } else {
            this.cursor = str;
        }
        if ((i & 4) == 0) {
            this.threads = MapsKt.emptyMap();
        } else {
            this.threads = map;
        }
        if ((i & 8) == 0) {
            this.contextTokens = MapsKt.emptyMap();
        } else {
            this.contextTokens = map2;
        }
        if ((i & 16) == 0) {
            this.pending = CollectionsKt.emptyList();
        } else {
            this.pending = list;
        }
        if ((i & 32) == 0) {
            this.recentSources = CollectionsKt.emptyList();
        } else {
            this.recentSources = list2;
        }
        if ((i & 64) == 0) {
            this.acknowledgedMessages = CollectionsKt.emptyList();
        } else {
            this.acknowledgedMessages = list3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(WechatState self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.enabled) {
            output.encodeBooleanElement(serialDesc, 0, self.enabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.cursor, "")) {
            output.encodeStringElement(serialDesc, 1, self.cursor);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.threads, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.threads);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.contextTokens, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.contextTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.pending, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.pending);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.recentSources, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.recentSources);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && Intrinsics.areEqual(self.acknowledgedMessages, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.acknowledgedMessages);
    }

    public WechatState(boolean z, String cursor, Map<String, String> threads, Map<String, String> contextTokens, List<PendingWechatMessage> pending, List<IndexedWechatMessage> recentSources, List<String> acknowledgedMessages) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(contextTokens, "contextTokens");
        Intrinsics.checkNotNullParameter(pending, "pending");
        Intrinsics.checkNotNullParameter(recentSources, "recentSources");
        Intrinsics.checkNotNullParameter(acknowledgedMessages, "acknowledgedMessages");
        this.enabled = z;
        this.cursor = cursor;
        this.threads = threads;
        this.contextTokens = contextTokens;
        this.pending = pending;
        this.recentSources = recentSources;
        this.acknowledgedMessages = acknowledgedMessages;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public /* synthetic */ WechatState(boolean z, String str, Map map, Map map2, List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? MapsKt.emptyMap() : map, (i & 8) != 0 ? MapsKt.emptyMap() : map2, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? CollectionsKt.emptyList() : list2, (i & 64) != 0 ? CollectionsKt.emptyList() : list3);
    }

    public final String getCursor() {
        return this.cursor;
    }

    public final Map<String, String> getThreads() {
        return this.threads;
    }

    public final Map<String, String> getContextTokens() {
        return this.contextTokens;
    }

    public final List<PendingWechatMessage> getPending() {
        return this.pending;
    }

    public final List<IndexedWechatMessage> getRecentSources() {
        return this.recentSources;
    }

    public final List<String> getAcknowledgedMessages() {
        return this.acknowledgedMessages;
    }
}
