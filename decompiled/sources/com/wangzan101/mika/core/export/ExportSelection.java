package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportContracts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportSelection;", "", TerminalActivity.EXTRA_CONVERSATION, "", "blocks", "", "Lcom/wangzan101/mika/core/export/ExportBlockId;", "allSelected", "", "<init>", "(Ljava/lang/String;Ljava/util/Set;Z)V", "getConversationId", "()Ljava/lang/String;", "getBlocks", "()Ljava/util/Set;", "getAllSelected", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExportSelection {
    private final boolean allSelected;
    private final Set<ExportBlockId> blocks;
    private final String conversationId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExportSelection copy$default(ExportSelection exportSelection, String str, Set set, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = exportSelection.conversationId;
        }
        if ((i & 2) != 0) {
            set = exportSelection.blocks;
        }
        if ((i & 4) != 0) {
            z = exportSelection.allSelected;
        }
        return exportSelection.copy(str, set, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    public final Set<ExportBlockId> component2() {
        return this.blocks;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAllSelected() {
        return this.allSelected;
    }

    public final ExportSelection copy(String conversationId, Set<ExportBlockId> blocks, boolean allSelected) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        return new ExportSelection(conversationId, blocks, allSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportSelection)) {
            return false;
        }
        ExportSelection exportSelection = (ExportSelection) other;
        return Intrinsics.areEqual(this.conversationId, exportSelection.conversationId) && Intrinsics.areEqual(this.blocks, exportSelection.blocks) && this.allSelected == exportSelection.allSelected;
    }

    public int hashCode() {
        return (((this.conversationId.hashCode() * 31) + this.blocks.hashCode()) * 31) + Boolean.hashCode(this.allSelected);
    }

    public String toString() {
        return "ExportSelection(conversationId=" + this.conversationId + ", blocks=" + this.blocks + ", allSelected=" + this.allSelected + ")";
    }

    public ExportSelection(String conversationId, Set<ExportBlockId> blocks, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        this.conversationId = conversationId;
        this.blocks = blocks;
        this.allSelected = z;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public /* synthetic */ ExportSelection(String str, Set set, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? SetsKt.emptySet() : set, (i & 4) != 0 ? true : z);
    }

    public final Set<ExportBlockId> getBlocks() {
        return this.blocks;
    }

    public final boolean getAllSelected() {
        return this.allSelected;
    }
}
