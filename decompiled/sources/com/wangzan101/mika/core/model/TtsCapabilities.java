package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TtsModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/model/TtsCapabilities;", "", "voices", "", "", "maxChars", "", "formats", "<init>", "(Ljava/util/Set;ILjava/util/Set;)V", "getVoices", "()Ljava/util/Set;", "getMaxChars", "()I", "getFormats", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TtsCapabilities {
    private final Set<String> formats;
    private final int maxChars;
    private final Set<String> voices;

    public TtsCapabilities() {
        this(null, 0, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TtsCapabilities copy$default(TtsCapabilities ttsCapabilities, Set set, int i, Set set2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = ttsCapabilities.voices;
        }
        if ((i2 & 2) != 0) {
            i = ttsCapabilities.maxChars;
        }
        if ((i2 & 4) != 0) {
            set2 = ttsCapabilities.formats;
        }
        return ttsCapabilities.copy(set, i, set2);
    }

    public final Set<String> component1() {
        return this.voices;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxChars() {
        return this.maxChars;
    }

    public final Set<String> component3() {
        return this.formats;
    }

    public final TtsCapabilities copy(Set<String> voices, int maxChars, Set<String> formats) {
        Intrinsics.checkNotNullParameter(formats, "formats");
        return new TtsCapabilities(voices, maxChars, formats);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TtsCapabilities)) {
            return false;
        }
        TtsCapabilities ttsCapabilities = (TtsCapabilities) other;
        return Intrinsics.areEqual(this.voices, ttsCapabilities.voices) && this.maxChars == ttsCapabilities.maxChars && Intrinsics.areEqual(this.formats, ttsCapabilities.formats);
    }

    public int hashCode() {
        Set<String> set = this.voices;
        return ((((set == null ? 0 : set.hashCode()) * 31) + Integer.hashCode(this.maxChars)) * 31) + this.formats.hashCode();
    }

    public String toString() {
        return "TtsCapabilities(voices=" + this.voices + ", maxChars=" + this.maxChars + ", formats=" + this.formats + ")";
    }

    public TtsCapabilities(Set<String> set, int i, Set<String> formats) {
        Intrinsics.checkNotNullParameter(formats, "formats");
        this.voices = set;
        this.maxChars = i;
        this.formats = formats;
    }

    public final Set<String> getVoices() {
        return this.voices;
    }

    public final int getMaxChars() {
        return this.maxChars;
    }

    public /* synthetic */ TtsCapabilities(Set set, int i, Set set2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : set, (i2 & 2) != 0 ? 4000 : i, (i2 & 4) != 0 ? SetsKt.setOf((Object[]) new String[]{"wav", "mp3"}) : set2);
    }

    public final Set<String> getFormats() {
        return this.formats;
    }
}
