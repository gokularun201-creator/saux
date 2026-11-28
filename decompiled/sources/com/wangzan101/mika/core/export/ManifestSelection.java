package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ExportManifest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\fJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/core/export/ManifestSelection;", "", "turns", "", "blocks", "allSelected", "", "<init>", "(IIZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIIZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTurns", "()I", "getBlocks", "getAllSelected", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ManifestSelection {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean allSelected;
    private final int blocks;
    private final int turns;

    public static /* synthetic */ ManifestSelection copy$default(ManifestSelection manifestSelection, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = manifestSelection.turns;
        }
        if ((i3 & 2) != 0) {
            i2 = manifestSelection.blocks;
        }
        if ((i3 & 4) != 0) {
            z = manifestSelection.allSelected;
        }
        return manifestSelection.copy(i, i2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTurns() {
        return this.turns;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBlocks() {
        return this.blocks;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAllSelected() {
        return this.allSelected;
    }

    public final ManifestSelection copy(int turns, int blocks, boolean allSelected) {
        return new ManifestSelection(turns, blocks, allSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManifestSelection)) {
            return false;
        }
        ManifestSelection manifestSelection = (ManifestSelection) other;
        return this.turns == manifestSelection.turns && this.blocks == manifestSelection.blocks && this.allSelected == manifestSelection.allSelected;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.turns) * 31) + Integer.hashCode(this.blocks)) * 31) + Boolean.hashCode(this.allSelected);
    }

    public String toString() {
        return "ManifestSelection(turns=" + this.turns + ", blocks=" + this.blocks + ", allSelected=" + this.allSelected + ")";
    }

    /* JADX INFO: compiled from: ExportManifest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/export/ManifestSelection$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/export/ManifestSelection;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ManifestSelection> serializer() {
            return ManifestSelection$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ManifestSelection(int i, int i2, int i3, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, ManifestSelection$$serializer.INSTANCE.getDescriptor());
        }
        this.turns = i2;
        this.blocks = i3;
        this.allSelected = z;
    }

    public ManifestSelection(int i, int i2, boolean z) {
        this.turns = i;
        this.blocks = i2;
        this.allSelected = z;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(ManifestSelection self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.turns);
        output.encodeIntElement(serialDesc, 1, self.blocks);
        output.encodeBooleanElement(serialDesc, 2, self.allSelected);
    }

    public final boolean getAllSelected() {
        return this.allSelected;
    }

    public final int getBlocks() {
        return this.blocks;
    }

    public final int getTurns() {
        return this.turns;
    }
}
