package com.wangzan101.mika.core.learn.knowledge;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuideCatalog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/SkillPlaces;", "", "packages", "", "", "domains", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "getPackages", "()Ljava/util/Set;", "getDomains", "declared", "", "getDeclared", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SkillPlaces {
    private final Set<String> domains;
    private final Set<String> packages;

    /* JADX WARN: Multi-variable type inference failed */
    public SkillPlaces() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SkillPlaces copy$default(SkillPlaces skillPlaces, Set set, Set set2, int i, Object obj) {
        if ((i & 1) != 0) {
            set = skillPlaces.packages;
        }
        if ((i & 2) != 0) {
            set2 = skillPlaces.domains;
        }
        return skillPlaces.copy(set, set2);
    }

    public final Set<String> component1() {
        return this.packages;
    }

    public final Set<String> component2() {
        return this.domains;
    }

    public final SkillPlaces copy(Set<String> packages, Set<String> domains) {
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(domains, "domains");
        return new SkillPlaces(packages, domains);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkillPlaces)) {
            return false;
        }
        SkillPlaces skillPlaces = (SkillPlaces) other;
        return Intrinsics.areEqual(this.packages, skillPlaces.packages) && Intrinsics.areEqual(this.domains, skillPlaces.domains);
    }

    public int hashCode() {
        return (this.packages.hashCode() * 31) + this.domains.hashCode();
    }

    public String toString() {
        return "SkillPlaces(packages=" + this.packages + ", domains=" + this.domains + ")";
    }

    public SkillPlaces(Set<String> packages, Set<String> domains) {
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(domains, "domains");
        this.packages = packages;
        this.domains = domains;
    }

    public /* synthetic */ SkillPlaces(Set set, Set set2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SetsKt.emptySet() : set, (i & 2) != 0 ? SetsKt.emptySet() : set2);
    }

    public final Set<String> getDomains() {
        return this.domains;
    }

    public final Set<String> getPackages() {
        return this.packages;
    }

    public final boolean getDeclared() {
        return (this.packages.isEmpty() && this.domains.isEmpty()) ? false : true;
    }
}
