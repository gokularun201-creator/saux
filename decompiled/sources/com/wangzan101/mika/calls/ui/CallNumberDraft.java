package com.wangzan101.mika.calls.ui;

import com.wangzan101.mika.calls.CallPolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: CallNumberDraft.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/calls/ui/CallNumberDraft;", "", "text", "", "<init>", "(Ljava/lang/String;)V", "entries", "", "numbers", "keys", "", "getKeys", "()Ljava/util/Set;", "valid", "", "getValid", "()Z", "selectedNumbers", "getSelectedNumbers", "toggle", "number", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallNumberDraft {
    public static final int $stable = 8;
    private final List<String> entries;
    private final Set<String> keys;
    private final List<String> numbers;
    private final Set<String> selectedNumbers;
    private final String text;
    private final boolean valid;

    /* JADX WARN: Code duplicated, block: B:43:0x0130  */
    public CallNumberDraft(String text) {
        boolean z;
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        List listSplit$default = StringsKt.split$default((CharSequence) text, new char[]{AbstractJsonLexerKt.COMMA, 65292, 1548, ';', 65307, '\n'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        this.entries = arrayList3;
        CallPolicy callPolicy = CallPolicy.INSTANCE;
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            String strIncomingNumber = callPolicy.incomingNumber((String) it2.next());
            if (strIncomingNumber != null) {
                arrayList4.add(strIncomingNumber);
            }
        }
        CallPolicy callPolicy2 = CallPolicy.INSTANCE;
        HashSet hashSet = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList4) {
            if (hashSet.add(callPolicy2.incomingMatchKey((String) obj2))) {
                arrayList5.add(obj2);
            }
        }
        ArrayList arrayList6 = arrayList5;
        this.numbers = arrayList6;
        CallPolicy callPolicy3 = CallPolicy.INSTANCE;
        ArrayList arrayList7 = new ArrayList();
        Iterator it3 = arrayList6.iterator();
        while (it3.hasNext()) {
            String strIncomingMatchKey = callPolicy3.incomingMatchKey((String) it3.next());
            if (strIncomingMatchKey != null) {
                arrayList7.add(strIncomingMatchKey);
            }
        }
        this.keys = CollectionsKt.toSet(arrayList7);
        List<String> list = this.entries;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it4 = list.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    z = this.keys.size() <= 100;
                } else if (CallPolicy.INSTANCE.incomingNumber((String) it4.next()) != null) {
                }
            }
        } else if (this.keys.size() <= 100) {
        }
        this.valid = z;
        this.selectedNumbers = CollectionsKt.toSet(this.numbers);
    }

    public final Set<String> getKeys() {
        return this.keys;
    }

    public final boolean getValid() {
        return this.valid;
    }

    public final Set<String> getSelectedNumbers() {
        return this.selectedNumbers;
    }

    public final String toggle(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        String strIncomingMatchKey = CallPolicy.INSTANCE.incomingMatchKey(number);
        if (strIncomingMatchKey == null) {
            return this.text;
        }
        if (!this.keys.contains(strIncomingMatchKey)) {
            if (this.keys.size() >= 100) {
                return this.text;
            }
            if (StringsKt.isBlank(this.text)) {
                return number;
            }
            return StringsKt.trimEnd((CharSequence) this.text).toString() + StringUtils.LF + number;
        }
        List<String> list = this.entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(CallPolicy.INSTANCE.incomingMatchKey((String) obj), strIncomingMatchKey)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
    }
}
