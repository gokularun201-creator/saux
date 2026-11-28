package com.wangzan101.mika.settings;

import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.compress.java.util.jar.Pack200;

/* JADX INFO: compiled from: ModelOptions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ4\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/settings/ModelVersion;", "", "numbers", "", "", "stage", "date", "", "<init>", "(Ljava/util/List;ILjava/lang/Long;)V", "getNumbers", "()Ljava/util/List;", "getStage", "()I", "getDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "parsed", "", "getParsed", "()Z", "component1", "component2", "component3", "copy", "(Ljava/util/List;ILjava/lang/Long;)Lcom/wangzan101/mika/settings/ModelVersion;", "equals", "other", "hashCode", "toString", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ModelVersion {
    private final Long date;
    private final List<Integer> numbers;
    private final int stage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Comparator<ModelVersion> NEWEST_FIRST = new Comparator() { // from class: com.wangzan101.mika.settings.ModelVersion$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ModelVersion.NEWEST_FIRST$lambda$2((ModelVersion) obj, (ModelVersion) obj2);
        }
    };
    private static final Regex VERSION = new Regex("([a-z]*)((?:0|[1-9]\\d?)(?:\\.\\d{1,3})*)([a-z]?)");
    private static final Regex MINOR = new Regex("[1-9]?\\d");
    private static final Set<String> SIZE_SUFFIXES = SetsKt.setOf((Object[]) new String[]{"b", "k", "m"});
    private static final List<String> PRE_RELEASE = CollectionsKt.listOf((Object[]) new String[]{"preview", "exp", "beta", "alpha", "rc", McpCategory.DEV, "test"});

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModelVersion copy$default(ModelVersion modelVersion, List list, int i, Long l, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = modelVersion.numbers;
        }
        if ((i2 & 2) != 0) {
            i = modelVersion.stage;
        }
        if ((i2 & 4) != 0) {
            l = modelVersion.date;
        }
        return modelVersion.copy(list, i, l);
    }

    public final List<Integer> component1() {
        return this.numbers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStage() {
        return this.stage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getDate() {
        return this.date;
    }

    public final ModelVersion copy(List<Integer> numbers, int stage, Long date) {
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        return new ModelVersion(numbers, stage, date);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelVersion)) {
            return false;
        }
        ModelVersion modelVersion = (ModelVersion) other;
        return Intrinsics.areEqual(this.numbers, modelVersion.numbers) && this.stage == modelVersion.stage && Intrinsics.areEqual(this.date, modelVersion.date);
    }

    public int hashCode() {
        int iHashCode = ((this.numbers.hashCode() * 31) + Integer.hashCode(this.stage)) * 31;
        Long l = this.date;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        return "ModelVersion(numbers=" + this.numbers + ", stage=" + this.stage + ", date=" + this.date + ")";
    }

    public ModelVersion(List<Integer> numbers, int i, Long l) {
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        this.numbers = numbers;
        this.stage = i;
        this.date = l;
    }

    public final Long getDate() {
        return this.date;
    }

    public final List<Integer> getNumbers() {
        return this.numbers;
    }

    public final int getStage() {
        return this.stage;
    }

    public final boolean getParsed() {
        return (this.numbers.isEmpty() && this.date == null) ? false : true;
    }

    /* JADX INFO: compiled from: ModelOptions.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fJ\u001d\u0010\r\u001a\u0004\u0018\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H\u0002¢\u0006\u0002\u0010\u0011J$\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010H\u0002R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/settings/ModelVersion$Companion;", "", "<init>", "()V", "NEWEST_FIRST", "Ljava/util/Comparator;", "Lcom/wangzan101/mika/settings/ModelVersion;", "Lkotlin/Comparator;", "getNEWEST_FIRST", "()Ljava/util/Comparator;", "of", "id", "", "dateOf", "", "digits", "", "(Ljava/util/List;)Ljava/lang/Long;", "compareNumbers", "", "a", "b", "VERSION", "Lkotlin/text/Regex;", "MINOR", "SIZE_SUFFIXES", "", "PRE_RELEASE", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Comparator<ModelVersion> getNEWEST_FIRST() {
            return ModelVersion.NEWEST_FIRST;
        }

        /* JADX WARN: Code duplicated, block: B:66:0x018e  */
        /* JADX WARN: Code duplicated, block: B:67:0x0190  */
        public final ModelVersion of(String id) {
            int i;
            Intrinsics.checkNotNullParameter(id, "id");
            String lowerCase = id.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            List<String> listSplit = new Regex("[^a-z0-9.]+").split(lowerCase, 0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayListEmptyList = CollectionsKt.emptyList();
            ArrayList arrayList3 = arrayList2;
            Iterator it = arrayList3.iterator();
            int i2 = 0;
            while (true) {
                i = 2;
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                int i3 = i2 + 1;
                MatchResult matchResultMatchEntire = ModelVersion.VERSION.matchEntire((String) it.next());
                if (matchResultMatchEntire != null && !ModelVersion.SIZE_SUFFIXES.contains(matchResultMatchEntire.getGroupValues().get(3))) {
                    List listSplit$default = StringsKt.split$default((CharSequence) matchResultMatchEntire.getGroupValues().get(2), new char[]{'.'}, false, 0, 6, (Object) null);
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                    Iterator it2 = listSplit$default.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
                    }
                    arrayListEmptyList = arrayList4;
                    break;
                }
                i2 = i3;
            }
            int i4 = i2 + 1;
            if (i2 >= 0 && arrayListEmptyList.size() == 1) {
                while (i4 < arrayList2.size() && arrayListEmptyList.size() < 3 && ModelVersion.MINOR.matches((CharSequence) arrayList2.get(i4))) {
                    arrayListEmptyList = CollectionsKt.plus((Collection<? extends Integer>) arrayListEmptyList, Integer.valueOf(Integer.parseInt((String) arrayList2.get(i4))));
                    i4++;
                }
            }
            ArrayList arrayList5 = new ArrayList();
            int i5 = 0;
            for (Object obj2 : arrayList3) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i5 < i2 || i5 >= i4) {
                    arrayList5.add(obj2);
                }
                i5 = i6;
            }
            ArrayList arrayList6 = arrayList5;
            ArrayList arrayList7 = arrayList6;
            if ((arrayList7 instanceof Collection) && arrayList7.isEmpty()) {
                if (arrayList6.contains(Pack200.Packer.LATEST)) {
                    i = 1;
                } else {
                    i = 0;
                }
            } else {
                Iterator it3 = arrayList7.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        String str = (String) it3.next();
                        List list = ModelVersion.PRE_RELEASE;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it4 = list.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    continue;
                                } else if (StringsKt.startsWith$default(str, (String) it4.next(), false, 2, (Object) null)) {
                                }
                            }
                        }
                    } else if (arrayList6.contains(Pack200.Packer.LATEST)) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                }
            }
            ArrayList arrayList8 = new ArrayList();
            for (Object obj3 : arrayList7) {
                String str2 = (String) obj3;
                int i7 = 0;
                while (true) {
                    if (i7 < str2.length()) {
                        if (!Character.isDigit(str2.charAt(i7))) {
                            break;
                        }
                        i7++;
                    } else {
                        arrayList8.add(obj3);
                        break;
                    }
                }
            }
            return new ModelVersion(arrayListEmptyList, i, dateOf(arrayList8));
        }

        private final Long dateOf(List<String> digits) {
            int i;
            Object obj = null;
            if (digits.isEmpty()) {
                return null;
            }
            List<String> list = digits;
            for (Object obj2 : list) {
                String str = (String) obj2;
                if (str.length() == 4 && 1990 <= (i = Integer.parseInt(str)) && i < 2100) {
                    obj = obj2;
                    break;
                }
            }
            String str2 = (String) obj;
            if (str2 != null) {
                List listTake = CollectionsKt.take(CollectionsKt.minus(list, str2), 2);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
                Iterator it = listTake.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(Long.parseLong(StringsKt.take((String) it.next(), 2))));
                }
                ArrayList arrayList2 = arrayList;
                long j = Long.parseLong(str2) * ((long) 10000);
                Long l = (Long) CollectionsKt.getOrNull(arrayList2, 0);
                long jLongValue = j + ((l != null ? l.longValue() : 0L) * ((long) 100));
                Long l2 = (Long) CollectionsKt.getOrNull(arrayList2, 1);
                return Long.valueOf(jLongValue + (l2 != null ? l2.longValue() : 0L));
            }
            String strTake = StringsKt.take(CollectionsKt.joinToString$default(list, "", null, null, 0, null, null, 62, null), 14);
            return Long.valueOf((digits.size() == 1 && strTake.length() == 6) ? ((long) 20000000) + Long.parseLong(strTake) : Long.parseLong(strTake));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int compareNumbers(List<Integer> a, List<Integer> b) {
            int iMax = Math.max(a.size(), b.size());
            for (int i = 0; i < iMax; i++) {
                Integer num = (Integer) CollectionsKt.getOrNull(a, i);
                int iIntValue = num != null ? num.intValue() : 0;
                Integer num2 = (Integer) CollectionsKt.getOrNull(b, i);
                int iCompare = Intrinsics.compare(iIntValue, num2 != null ? num2.intValue() : 0);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int NEWEST_FIRST$lambda$2(ModelVersion modelVersion, ModelVersion modelVersion2) {
        if (modelVersion.getParsed() != modelVersion2.getParsed()) {
            return modelVersion.getParsed() ? -1 : 1;
        }
        if (!modelVersion.getParsed()) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(INSTANCE.compareNumbers(modelVersion2.numbers, modelVersion.numbers));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        Integer numValueOf2 = Integer.valueOf(Intrinsics.compare(modelVersion.stage, modelVersion2.stage));
        Integer num = numValueOf2.intValue() != 0 ? numValueOf2 : null;
        if (num != null) {
            return num.intValue();
        }
        Long l = modelVersion2.date;
        Long lValueOf = Long.valueOf(l != null ? l.longValue() : Long.MAX_VALUE);
        Long l2 = modelVersion.date;
        return ComparisonsKt.compareValues(lValueOf, Long.valueOf(l2 != null ? l2.longValue() : Long.MAX_VALUE));
    }
}
