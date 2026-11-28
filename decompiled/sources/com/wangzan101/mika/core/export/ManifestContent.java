package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ExportManifest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003JE\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\rHÖ\u0001J\t\u0010#\u001a\u00020\tHÖ\u0001J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006."}, d2 = {"Lcom/wangzan101/mika/core/export/ManifestContent;", "", "toolSteps", "", "attachments", "screens", "timestamps", ProviderStore.USE_MODEL, "redaction", "", "<init>", "(ZZZZZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZZZZZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getToolSteps", "()Z", "getAttachments", "getScreens", "getTimestamps", "getModel", "getRedaction", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ManifestContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean attachments;
    private final boolean model;
    private final String redaction;
    private final boolean screens;
    private final boolean timestamps;
    private final boolean toolSteps;

    public static /* synthetic */ ManifestContent copy$default(ManifestContent manifestContent, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = manifestContent.toolSteps;
        }
        if ((i & 2) != 0) {
            z2 = manifestContent.attachments;
        }
        boolean z6 = z2;
        if ((i & 4) != 0) {
            z3 = manifestContent.screens;
        }
        boolean z7 = z3;
        if ((i & 8) != 0) {
            z4 = manifestContent.timestamps;
        }
        boolean z8 = z4;
        if ((i & 16) != 0) {
            z5 = manifestContent.model;
        }
        boolean z9 = z5;
        if ((i & 32) != 0) {
            str = manifestContent.redaction;
        }
        return manifestContent.copy(z, z6, z7, z8, z9, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getToolSteps() {
        return this.toolSteps;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAttachments() {
        return this.attachments;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getScreens() {
        return this.screens;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getTimestamps() {
        return this.timestamps;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRedaction() {
        return this.redaction;
    }

    public final ManifestContent copy(boolean toolSteps, boolean attachments, boolean screens, boolean timestamps, boolean model, String redaction) {
        Intrinsics.checkNotNullParameter(redaction, "redaction");
        return new ManifestContent(toolSteps, attachments, screens, timestamps, model, redaction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManifestContent)) {
            return false;
        }
        ManifestContent manifestContent = (ManifestContent) other;
        return this.toolSteps == manifestContent.toolSteps && this.attachments == manifestContent.attachments && this.screens == manifestContent.screens && this.timestamps == manifestContent.timestamps && this.model == manifestContent.model && Intrinsics.areEqual(this.redaction, manifestContent.redaction);
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.toolSteps) * 31) + Boolean.hashCode(this.attachments)) * 31) + Boolean.hashCode(this.screens)) * 31) + Boolean.hashCode(this.timestamps)) * 31) + Boolean.hashCode(this.model)) * 31) + this.redaction.hashCode();
    }

    public String toString() {
        return "ManifestContent(toolSteps=" + this.toolSteps + ", attachments=" + this.attachments + ", screens=" + this.screens + ", timestamps=" + this.timestamps + ", model=" + this.model + ", redaction=" + this.redaction + ")";
    }

    /* JADX INFO: compiled from: ExportManifest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/export/ManifestContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/export/ManifestContent;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ManifestContent> serializer() {
            return ManifestContent$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ManifestContent(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, ManifestContent$$serializer.INSTANCE.getDescriptor());
        }
        this.toolSteps = z;
        this.attachments = z2;
        this.screens = z3;
        this.timestamps = z4;
        this.model = z5;
        this.redaction = str;
    }

    public ManifestContent(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String redaction) {
        Intrinsics.checkNotNullParameter(redaction, "redaction");
        this.toolSteps = z;
        this.attachments = z2;
        this.screens = z3;
        this.timestamps = z4;
        this.model = z5;
        this.redaction = redaction;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(ManifestContent self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeBooleanElement(serialDesc, 0, self.toolSteps);
        output.encodeBooleanElement(serialDesc, 1, self.attachments);
        output.encodeBooleanElement(serialDesc, 2, self.screens);
        output.encodeBooleanElement(serialDesc, 3, self.timestamps);
        output.encodeBooleanElement(serialDesc, 4, self.model);
        output.encodeStringElement(serialDesc, 5, self.redaction);
    }

    public final boolean getToolSteps() {
        return this.toolSteps;
    }

    public final boolean getAttachments() {
        return this.attachments;
    }

    public final boolean getScreens() {
        return this.screens;
    }

    public final boolean getTimestamps() {
        return this.timestamps;
    }

    public final boolean getModel() {
        return this.model;
    }

    public final String getRedaction() {
        return this.redaction;
    }
}
