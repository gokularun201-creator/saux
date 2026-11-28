package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* JADX INFO: compiled from: AppPacePlan.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0011\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/AppPacePlan;", "", "global", "Lcom/wangzan101/mika/core/cap/phone/OperatingPace;", "overrides", "", "", "<init>", "(Lcom/wangzan101/mika/core/cap/phone/OperatingPace;Ljava/util/Map;)V", "getGlobal", "()Lcom/wangzan101/mika/core/cap/phone/OperatingPace;", "getOverrides", "()Ljava/util/Map;", "of", "pkg", "capped", "", "allFast", "getAllFast", "()Z", "appPacing", "Lcom/wangzan101/mika/core/cap/phone/AppPacing;", "random", "Lkotlin/random/Random;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppPacePlan {
    private final OperatingPace global;
    private final Map<String, OperatingPace> overrides;

    /* JADX WARN: Multi-variable type inference failed */
    public AppPacePlan(OperatingPace global, Map<String, ? extends OperatingPace> overrides) {
        Intrinsics.checkNotNullParameter(global, "global");
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        this.global = global;
        this.overrides = overrides;
    }

    public final OperatingPace getGlobal() {
        return this.global;
    }

    public /* synthetic */ AppPacePlan(OperatingPace operatingPace, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(operatingPace, (i & 2) != 0 ? MapsKt.emptyMap() : map);
    }

    public final Map<String, OperatingPace> getOverrides() {
        return this.overrides;
    }

    public final OperatingPace of(String pkg) {
        OperatingPace operatingPace = this.overrides.get(pkg);
        return operatingPace == null ? this.global : operatingPace;
    }

    public final boolean capped(String pkg) {
        return pkg != null && this.overrides.get(pkg) == OperatingPace.HUMAN;
    }

    public final boolean getAllFast() {
        if (this.global == OperatingPace.FAST) {
            Collection<OperatingPace> collectionValues = this.overrides.values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator<T> it = collectionValues.iterator();
                while (it.hasNext()) {
                    if (((OperatingPace) it.next()) == OperatingPace.FAST) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static /* synthetic */ AppPacing appPacing$default(AppPacePlan appPacePlan, Random random, int i, Object obj) {
        if ((i & 1) != 0) {
            random = Random.INSTANCE;
        }
        return appPacePlan.appPacing(random);
    }

    public final AppPacing appPacing(Random random) {
        Intrinsics.checkNotNullParameter(random, "random");
        return getAllFast() ? AppPacing.INSTANCE.getOff() : AppPacing.Companion.human$default(AppPacing.INSTANCE, random, null, null, 6, null);
    }
}
