package com.wangzan101.mika.core.learn.knowledge;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ScriptManifest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bBO\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\rHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/ScriptEntry;", "", "file", "", "runnable", "", "needs", "", "network", HelperHandoff.KEY_REASON, "<init>", "(Ljava/lang/String;ZLjava/util/List;ZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ZLjava/util/List;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFile", "()Ljava/lang/String;", "getRunnable", "()Z", "getNeeds", "()Ljava/util/List;", "getNetwork", "getReason", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ScriptEntry {
    private final String file;
    private final List<String> needs;
    private final boolean network;
    private final String reason;
    private final boolean runnable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.learn.knowledge.ScriptEntry$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ScriptEntry._childSerializers$_anonymous_();
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScriptEntry copy$default(ScriptEntry scriptEntry, String str, boolean z, List list, boolean z2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = scriptEntry.file;
        }
        if ((i & 2) != 0) {
            z = scriptEntry.runnable;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            list = scriptEntry.needs;
        }
        List list2 = list;
        if ((i & 8) != 0) {
            z2 = scriptEntry.network;
        }
        boolean z4 = z2;
        if ((i & 16) != 0) {
            str2 = scriptEntry.reason;
        }
        return scriptEntry.copy(str, z3, list2, z4, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFile() {
        return this.file;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getRunnable() {
        return this.runnable;
    }

    public final List<String> component3() {
        return this.needs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getNetwork() {
        return this.network;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final ScriptEntry copy(String file, boolean runnable, List<String> needs, boolean network, String reason) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(needs, "needs");
        return new ScriptEntry(file, runnable, needs, network, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScriptEntry)) {
            return false;
        }
        ScriptEntry scriptEntry = (ScriptEntry) other;
        return Intrinsics.areEqual(this.file, scriptEntry.file) && this.runnable == scriptEntry.runnable && Intrinsics.areEqual(this.needs, scriptEntry.needs) && this.network == scriptEntry.network && Intrinsics.areEqual(this.reason, scriptEntry.reason);
    }

    public int hashCode() {
        int iHashCode = ((((((this.file.hashCode() * 31) + Boolean.hashCode(this.runnable)) * 31) + this.needs.hashCode()) * 31) + Boolean.hashCode(this.network)) * 31;
        String str = this.reason;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ScriptEntry(file=" + this.file + ", runnable=" + this.runnable + ", needs=" + this.needs + ", network=" + this.network + ", reason=" + this.reason + ")";
    }

    /* JADX INFO: compiled from: ScriptManifest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/ScriptEntry$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/learn/knowledge/ScriptEntry;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ScriptEntry> serializer() {
            return ScriptEntry$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ScriptEntry(int i, String str, boolean z, List list, boolean z2, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, ScriptEntry$$serializer.INSTANCE.getDescriptor());
        }
        this.file = str;
        this.runnable = z;
        if ((i & 4) == 0) {
            this.needs = CollectionsKt.emptyList();
        } else {
            this.needs = list;
        }
        if ((i & 8) == 0) {
            this.network = false;
        } else {
            this.network = z2;
        }
        if ((i & 16) == 0) {
            this.reason = null;
        } else {
            this.reason = str2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(ScriptEntry self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.file);
        output.encodeBooleanElement(serialDesc, 1, self.runnable);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.needs, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.needs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.network) {
            output.encodeBooleanElement(serialDesc, 3, self.network);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.reason == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.reason);
    }

    public ScriptEntry(String file, boolean z, List<String> needs, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(needs, "needs");
        this.file = file;
        this.runnable = z;
        this.needs = needs;
        this.network = z2;
        this.reason = str;
    }

    public /* synthetic */ ScriptEntry(String str, boolean z, List list, boolean z2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : str2);
    }

    public final String getFile() {
        return this.file;
    }

    public final List<String> getNeeds() {
        return this.needs;
    }

    public final boolean getNetwork() {
        return this.network;
    }

    public final String getReason() {
        return this.reason;
    }

    public final boolean getRunnable() {
        return this.runnable;
    }
}
