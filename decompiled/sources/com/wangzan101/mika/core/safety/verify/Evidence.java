package com.wangzan101.mika.core.safety.verify;

import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Verifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B{\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\u0012\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020201\"\u000202¢\u0006\u0002\u00103J\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0011\u0010-\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b.\u0010\u001e¨\u00066"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/Evidence;", "", "fresh", "", "Lcom/wangzan101/mika/core/screen/observation/Observation;", "freshImage", "", "ledger", "Lcom/wangzan101/mika/core/safety/verify/EvidenceLedger;", "actions", "", "protected", "", "appOpened", "takeovers", "userFacts", "nowMs", "", "zone", "Ljava/time/ZoneId;", "<init>", "(Ljava/util/List;[BLcom/wangzan101/mika/core/safety/verify/EvidenceLedger;Ljava/util/List;ZZLjava/util/List;Ljava/util/List;JLjava/time/ZoneId;)V", "getFresh", "()Ljava/util/List;", "getFreshImage", "()[B", "getLedger", "()Lcom/wangzan101/mika/core/safety/verify/EvidenceLedger;", "getActions", "getProtected", "()Z", "getAppOpened", "getTakeovers", "getUserFacts", "getNowMs", "()J", "getZone", "()Ljava/time/ZoneId;", "today", "Ljava/time/LocalDate;", "getToday", "()Ljava/time/LocalDate;", "freshText", "getFreshText", "()Ljava/lang/String;", "nothingRead", "getNothingRead", "read", "kinds", "", "Lcom/wangzan101/mika/core/screen/observation/ObsKind;", "([Lcom/wangzan101/mika/core/screen/observation/ObsKind;)Ljava/util/List;", "sources", "chosen", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Evidence {
    private final List<String> actions;
    private final boolean appOpened;
    private final List<Observation> fresh;
    private final byte[] freshImage;
    private final EvidenceLedger ledger;
    private final long nowMs;
    private final boolean protected;
    private final List<String> takeovers;
    private final List<String> userFacts;
    private final ZoneId zone;

    public Evidence(List<Observation> fresh, byte[] bArr, EvidenceLedger ledger, List<String> actions, boolean z, boolean z2, List<String> takeovers, List<String> userFacts, long j, ZoneId zone) {
        Intrinsics.checkNotNullParameter(fresh, "fresh");
        Intrinsics.checkNotNullParameter(ledger, "ledger");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(takeovers, "takeovers");
        Intrinsics.checkNotNullParameter(userFacts, "userFacts");
        Intrinsics.checkNotNullParameter(zone, "zone");
        this.fresh = fresh;
        this.freshImage = bArr;
        this.ledger = ledger;
        this.actions = actions;
        this.protected = z;
        this.appOpened = z2;
        this.takeovers = takeovers;
        this.userFacts = userFacts;
        this.nowMs = j;
        this.zone = zone;
    }

    public final List<Observation> getFresh() {
        return this.fresh;
    }

    public final byte[] getFreshImage() {
        return this.freshImage;
    }

    public final EvidenceLedger getLedger() {
        return this.ledger;
    }

    public final List<String> getActions() {
        return this.actions;
    }

    public final boolean getProtected() {
        return this.protected;
    }

    public final boolean getAppOpened() {
        return this.appOpened;
    }

    public /* synthetic */ Evidence(List list, byte[] bArr, EvidenceLedger evidenceLedger, List list2, boolean z, boolean z2, List list3, List list4, long j, ZoneId zoneId, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, bArr, evidenceLedger, list2, z, (i & 32) != 0 ? true : z2, (i & 64) != 0 ? CollectionsKt.emptyList() : list3, (i & 128) != 0 ? CollectionsKt.emptyList() : list4, (i & 256) != 0 ? System.currentTimeMillis() : j, (i & 512) != 0 ? ZoneId.systemDefault() : zoneId);
    }

    public final List<String> getTakeovers() {
        return this.takeovers;
    }

    public final List<String> getUserFacts() {
        return this.userFacts;
    }

    public final long getNowMs() {
        return this.nowMs;
    }

    public final ZoneId getZone() {
        return this.zone;
    }

    public final LocalDate getToday() {
        LocalDate localDate = Instant.ofEpochMilli(this.nowMs).atZone(this.zone).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence _get_freshText_$lambda$0(Observation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public final String getFreshText() {
        return CollectionsKt.joinToString$default(this.fresh, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.safety.verify.Evidence$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Evidence._get_freshText_$lambda$0((Observation) obj);
            }
        }, 30, null);
    }

    public final boolean getNothingRead() {
        return !this.appOpened && !this.protected && StringsKt.isBlank(getFreshText()) && this.ledger.isEmpty() && this.userFacts.isEmpty();
    }

    public final List<String> read(ObsKind... kinds) {
        Intrinsics.checkNotNullParameter(kinds, "kinds");
        List<Observation> all = this.ledger.getAll();
        ArrayList arrayList = new ArrayList();
        for (Object obj : all) {
            if (ArraysKt.contains(kinds, ((Observation) obj).getKind())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Observation) it.next()).getText());
        }
        return arrayList3;
    }

    public final List<String> sources(List<Observation> chosen) {
        Intrinsics.checkNotNullParameter(chosen, "chosen");
        List listListOf = CollectionsKt.listOf(getFreshText());
        List<Observation> list = chosen;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Observation) it.next()).getText());
        }
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), (Iterable) this.userFacts);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listPlus) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
