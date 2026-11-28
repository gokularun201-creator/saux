package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Accuracy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a2\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\n\u001a\u00020\u000b\u001a\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u001a\u0018\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002\u001a,\u0010\u0012\u001a\u00020\u00132\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0014\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u001a\"\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\r\u001ab\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\r2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\u001e\b\u0002\u0010 \u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"\u0012\u0006\u0012\u0004\u0018\u00010$0!2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130&2\b\b\u0002\u0010'\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010(\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006)²\u0006\n\u0010*\u001a\u00020\u0013X\u008a\u0084\u0002"}, d2 = {"RELOCATE_MAX_SHIFT", "", "SAME_SPOT_SHIFT", "relocate", "Lcom/wangzan101/mika/core/screen/uistate/Relocation;", "previous", "Lcom/wangzan101/mika/core/screen/uistate/ElementLocator;", "before", "", "after", "shortSide", "", "stripDigits", "", "s", "shift", "a", "b", "stationary", "", "spot", "normText", "ambiguousFieldReadback", "shown", "placeholder", "typing", "typeAndVerify", "Lcom/wangzan101/mika/core/screen/uistate/Verification;", "field", "Lcom/wangzan101/mika/core/screen/uistate/TextField;", "text", "attempts", "settle", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "reacted", "Lkotlin/Function0;", "secret", "(Lcom/wangzan101/mika/core/screen/uistate/TextField;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE, "still"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AccuracyKt {
    public static final double RELOCATE_MAX_SHIFT = 0.15d;
    public static final double SAME_SPOT_SHIFT = 0.02d;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AccuracyKt$typeAndVerify$1, reason: invalid class name */
    /* JADX INFO: compiled from: Accuracy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AccuracyKt", f = "Accuracy.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {146, 158}, m = "typeAndVerify", n = {"field", "text", "settle", "reacted", "want", "baseline", "attempts", "cleared", "field", "text", "settle", "reacted", "want", "baseline", "stuck", "wrote", "attempts"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AccuracyKt.typeAndVerify(null, null, 0, null, null, false, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean typeAndVerify$lambda$13() {
        return false;
    }

    public static final Relocation relocate(ElementLocator previous, final List<ElementLocator> before, final List<ElementLocator> after, int i) {
        String resourceId;
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(after, "after");
        if (StringsKt.isBlank(previous.getName()) && ((resourceId = previous.getResourceId()) == null || StringsKt.isBlank(resourceId))) {
            return Relocation.Ambiguous.INSTANCE;
        }
        double d = i;
        final double d2 = 0.02d * d;
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.screen.uistate.AccuracyKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AccuracyKt.stationary(before, after, d2));
            }
        });
        List<ElementLocator> list = after;
        Iterable iterableWithIndex = CollectionsKt.withIndex(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterableWithIndex) {
            if (relocate$same(previous, (ElementLocator) ((IndexedValue) obj).getValue())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        int i2 = 0;
        if (arrayList2.isEmpty()) {
            String resourceId2 = previous.getResourceId();
            if (resourceId2 == null || StringsKt.isBlank(resourceId2) || !relocate$lambda$1(lazy)) {
                return Relocation.Gone.INSTANCE;
            }
            Iterable iterableWithIndex2 = CollectionsKt.withIndex(list);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : iterableWithIndex2) {
                ElementLocator elementLocator = (ElementLocator) ((IndexedValue) obj2).component2();
                if (Intrinsics.areEqual(elementLocator.getRole(), previous.getRole()) && Intrinsics.areEqual(elementLocator.getResourceId(), previous.getResourceId()) && shift(elementLocator, previous) <= d2) {
                    arrayList3.add(obj2);
                }
            }
            IndexedValue indexedValue = (IndexedValue) CollectionsKt.singleOrNull((List) arrayList3);
            if (indexedValue == null) {
                return Relocation.Gone.INSTANCE;
            }
            return ((previous.getHint() || Intrinsics.areEqual(stripDigits(((ElementLocator) indexedValue.getValue()).getName()), stripDigits(previous.getName()))) ? 1 : 0) != 0 ? new Relocation.Found(indexedValue.getIndex()) : Relocation.Gone.INSTANCE;
        }
        if (arrayList2.size() <= 1) {
            List<ElementLocator> list2 = before;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (relocate$same(previous, (ElementLocator) it.next()) && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (i2 <= 1) {
                IndexedValue indexedValue2 = (IndexedValue) CollectionsKt.single((List) arrayList2);
                int index = indexedValue2.getIndex();
                ElementLocator elementLocator2 = (ElementLocator) indexedValue2.component2();
                double dShift = shift(elementLocator2, previous);
                if (dShift > d * 0.15d) {
                    return Relocation.Moved.INSTANCE;
                }
                return (Intrinsics.areEqual(elementLocator2.getContext(), previous.getContext()) || (relocate$lambda$1(lazy) && dShift <= d2 && !previous.getInList())) ? new Relocation.Found(index) : Relocation.Moved.INSTANCE;
            }
        }
        return Relocation.Ambiguous.INSTANCE;
    }

    private static final boolean relocate$lambda$1(Lazy<Boolean> lazy) {
        return lazy.getValue().booleanValue();
    }

    private static final boolean relocate$same(ElementLocator elementLocator, ElementLocator elementLocator2) {
        return Intrinsics.areEqual(elementLocator2.getRole(), elementLocator.getRole()) && Intrinsics.areEqual(elementLocator2.getName(), elementLocator.getName()) && Intrinsics.areEqual(elementLocator2.getResourceId(), elementLocator.getResourceId());
    }

    private static final double shift(ElementLocator elementLocator, ElementLocator elementLocator2) {
        return Math.hypot(elementLocator.getCenterX() - elementLocator2.getCenterX(), elementLocator.getCenterY() - elementLocator2.getCenterY());
    }

    private static final Triple<String, String, String> stationary$key(ElementLocator elementLocator) {
        return new Triple<>(elementLocator.getRole(), elementLocator.getName(), elementLocator.getResourceId());
    }

    public static final boolean stationary(List<ElementLocator> before, List<ElementLocator> after, double d) {
        ElementLocator elementLocator;
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(after, "after");
        ArrayList arrayList = new ArrayList();
        for (Object obj : after) {
            if (!StringsKt.isBlank(((ElementLocator) obj).getName())) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            Triple<String, String, String> tripleStationary$key = stationary$key((ElementLocator) obj2);
            Object obj3 = linkedHashMap.get(tripleStationary$key);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap.put(tripleStationary$key, obj3);
            }
            ((List) obj3).add(obj2);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : before) {
            if (!StringsKt.isBlank(((ElementLocator) obj4).getName())) {
                arrayList2.add(obj4);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj5 : arrayList2) {
            Triple<String, String, String> tripleStationary$key2 = stationary$key((ElementLocator) obj5);
            Object obj6 = linkedHashMap2.get(tripleStationary$key2);
            if (obj6 == null) {
                obj6 = (List) new ArrayList();
                linkedHashMap2.put(tripleStationary$key2, obj6);
            }
            ((List) obj6).add(obj5);
        }
        int i = 0;
        int i2 = 0;
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            Triple triple = (Triple) entry.getKey();
            List list = (List) entry.getValue();
            List list2 = (List) linkedHashMap.get(triple);
            if (list2 != null && (elementLocator = (ElementLocator) CollectionsKt.singleOrNull(list2)) != null && list.size() == 1) {
                i++;
                if (shift((ElementLocator) list.get(0), elementLocator) <= d) {
                    i2++;
                }
            }
        }
        return i >= 2 && ((double) i2) >= ((double) i) * 0.8d;
    }

    public static final boolean ambiguousFieldReadback(String shown, String str, String str2) {
        String string;
        String string2;
        int length;
        Intrinsics.checkNotNullParameter(shown, "shown");
        if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
            return false;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null || str2 == null || (string2 = StringsKt.trim((CharSequence) str2).toString()) == null) {
            return false;
        }
        if (string2.length() <= 0) {
            string2 = null;
        }
        if (string2 == null) {
            return false;
        }
        String string3 = StringsKt.trim((CharSequence) shown).toString();
        if (!StringsKt.startsWith$default(string3, string, false, 2, (Object) null) || !StringsKt.endsWith$default(string3, string2, false, 2, (Object) null) || (length = (string3.length() - string.length()) - string2.length()) <= 0) {
            return false;
        }
        String strSubstring = string3.substring(string.length(), string.length() + length);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String str3 = strSubstring;
        for (int i = 0; i < str3.length(); i++) {
            if (!CharsKt.isWhitespace(str3.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x013e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0140  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:58:0x014b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0169 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0170  */
    /* JADX WARN: Code duplicated, block: B:65:0x0173  */
    /* JADX WARN: Code duplicated, block: B:67:0x017d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0180  */
    /* JADX WARN: Code duplicated, block: B:71:0x0188  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0167 -> B:61:0x016a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object typeAndVerify(com.wangzan101.mika.core.screen.uistate.TextField r16, java.lang.String r17, int r18, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r19, kotlin.jvm.functions.Function0<java.lang.Boolean> r20, boolean r21, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.screen.uistate.Verification> r22) {
        /*
            Method dump skipped, instruction units count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.screen.uistate.AccuracyKt.typeAndVerify(com.wangzan101.mika.core.screen.uistate.TextField, java.lang.String, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AccuracyKt$typeAndVerify$2, reason: invalid class name */
    /* JADX INFO: compiled from: Accuracy.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AccuracyKt$typeAndVerify$2", f = "Accuracy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Object typeAndVerify$default(TextField textField, String str, int i, Function1 function1, Function0 function0, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 2;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            function1 = new AnonymousClass2(null);
        }
        Function1 function2 = function1;
        if ((i2 & 16) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.core.screen.uistate.AccuracyKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(AccuracyKt.typeAndVerify$lambda$13());
                }
            };
        }
        Function0 function3 = function0;
        if ((i2 & 32) != 0) {
            z = false;
        }
        return typeAndVerify(textField, str, i3, function2, function3, z, continuation);
    }

    private static final String stripDigits(String str) throws IOException {
        String str2 = str;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            if (!Character.isDigit(cCharAt) && !CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    private static final String normText(String str) throws IOException {
        String str2 = str;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }
}
