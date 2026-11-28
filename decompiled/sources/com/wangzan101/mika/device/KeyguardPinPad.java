package com.wangzan101.mika.device;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: KeyguardPinPad.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0003\u0015\u0016\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\f\u0010\u000b\u001a\u00020\f*\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\nH\u0002J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001e\u0010\u0011\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/device/KeyguardPinPad;", "", "<init>", "()V", "matches", "", "keys", "", "Lcom/wangzan101/mika/device/KeyguardPinPad$DigitKey;", "window", "Lcom/wangzan101/mika/device/KeyguardPinPad$Bounds;", "normalized", "Lcom/wangzan101/mika/device/KeyguardPinPad$Key;", "valid", "bounds", "inside", "key", "coherent", "gaps", "", "tolerance", "Bounds", "DigitKey", "Key", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KeyguardPinPad {
    public static final int $stable = 0;
    public static final KeyguardPinPad INSTANCE = new KeyguardPinPad();

    /* JADX INFO: compiled from: KeyguardPinPad.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/device/KeyguardPinPad$Bounds;", "", "left", "", "top", "right", "bottom", "<init>", "(IIII)V", "getLeft", "()I", "getTop", "getRight", "getBottom", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Bounds {
        public static final int $stable = 0;
        private final int bottom;
        private final int left;
        private final int right;
        private final int top;

        public static /* synthetic */ Bounds copy$default(Bounds bounds, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = bounds.left;
            }
            if ((i5 & 2) != 0) {
                i2 = bounds.top;
            }
            if ((i5 & 4) != 0) {
                i3 = bounds.right;
            }
            if ((i5 & 8) != 0) {
                i4 = bounds.bottom;
            }
            return bounds.copy(i, i2, i3, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLeft() {
            return this.left;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTop() {
            return this.top;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getRight() {
            return this.right;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getBottom() {
            return this.bottom;
        }

        public final Bounds copy(int left, int top, int right, int bottom) {
            return new Bounds(left, top, right, bottom);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bounds)) {
                return false;
            }
            Bounds bounds = (Bounds) other;
            return this.left == bounds.left && this.top == bounds.top && this.right == bounds.right && this.bottom == bounds.bottom;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.left) * 31) + Integer.hashCode(this.top)) * 31) + Integer.hashCode(this.right)) * 31) + Integer.hashCode(this.bottom);
        }

        public String toString() {
            return "Bounds(left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ")";
        }

        public Bounds(int i, int i2, int i3, int i4) {
            this.left = i;
            this.top = i2;
            this.right = i3;
            this.bottom = i4;
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getRight() {
            return this.right;
        }

        public final int getTop() {
            return this.top;
        }
    }

    private KeyguardPinPad() {
    }

    /* JADX INFO: compiled from: KeyguardPinPad.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/device/KeyguardPinPad$DigitKey;", "", "digit", "", "bounds", "Lcom/wangzan101/mika/device/KeyguardPinPad$Bounds;", "<init>", "(CLcom/wangzan101/mika/device/KeyguardPinPad$Bounds;)V", "getDigit", "()C", "getBounds", "()Lcom/wangzan101/mika/device/KeyguardPinPad$Bounds;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DigitKey {
        public static final int $stable = 0;
        private final Bounds bounds;
        private final char digit;

        public static /* synthetic */ DigitKey copy$default(DigitKey digitKey, char c, Bounds bounds, int i, Object obj) {
            if ((i & 1) != 0) {
                c = digitKey.digit;
            }
            if ((i & 2) != 0) {
                bounds = digitKey.bounds;
            }
            return digitKey.copy(c, bounds);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final char getDigit() {
            return this.digit;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Bounds getBounds() {
            return this.bounds;
        }

        public final DigitKey copy(char digit, Bounds bounds) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            return new DigitKey(digit, bounds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DigitKey)) {
                return false;
            }
            DigitKey digitKey = (DigitKey) other;
            return this.digit == digitKey.digit && Intrinsics.areEqual(this.bounds, digitKey.bounds);
        }

        public int hashCode() {
            return (Character.hashCode(this.digit) * 31) + this.bounds.hashCode();
        }

        public String toString() {
            return "DigitKey(digit=" + this.digit + ", bounds=" + this.bounds + ")";
        }

        public DigitKey(char c, Bounds bounds) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.digit = c;
            this.bounds = bounds;
        }

        public final Bounds getBounds() {
            return this.bounds;
        }

        public final char getDigit() {
            return this.digit;
        }
    }

    /* JADX INFO: compiled from: KeyguardPinPad.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/device/KeyguardPinPad$Key;", "", "x", "", "y", "width", "height", "<init>", "(JJJJ)V", "getX", "()J", "getY", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Key {
        private final long height;
        private final long width;
        private final long x;
        private final long y;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getY() {
            return this.y;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getHeight() {
            return this.height;
        }

        public final Key copy(long x, long y, long width, long height) {
            return new Key(x, y, width, height);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Key)) {
                return false;
            }
            Key key = (Key) other;
            return this.x == key.x && this.y == key.y && this.width == key.width && this.height == key.height;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.x) * 31) + Long.hashCode(this.y)) * 31) + Long.hashCode(this.width)) * 31) + Long.hashCode(this.height);
        }

        public String toString() {
            return "Key(x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + ")";
        }

        public Key(long j, long j2, long j3, long j4) {
            this.x = j;
            this.y = j2;
            this.width = j3;
            this.height = j4;
        }

        public final long getHeight() {
            return this.height;
        }

        public final long getWidth() {
            return this.width;
        }

        public final long getX() {
            return this.x;
        }

        public final long getY() {
            return this.y;
        }
    }

    public final boolean matches(List<DigitKey> keys, Bounds window) {
        List<Long> listEmptyList;
        List<Long> listEmptyList2;
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(window, "window");
        if (!valid(window)) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : keys) {
            Character chValueOf = Character.valueOf(((DigitKey) obj).getDigit());
            Object obj2 = linkedHashMap.get(chValueOf);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(chValueOf, obj2);
            }
            ((List) obj2).add(obj);
        }
        Set setKeySet = linkedHashMap.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                char cCharValue = ((Character) it.next()).charValue();
                if (!('0' <= cCharValue && cCharValue < ':')) {
                    return false;
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (char c = '0'; c < ':'; c = (char) (c + 1)) {
            List listEmptyList3 = (List) linkedHashMap.get(Character.valueOf(c));
            if (listEmptyList3 == null) {
                listEmptyList3 = CollectionsKt.emptyList();
            }
            if (listEmptyList3.isEmpty()) {
                return false;
            }
            List<DigitKey> list = listEmptyList3;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (DigitKey digitKey : list) {
                KeyguardPinPad keyguardPinPad = INSTANCE;
                if (!keyguardPinPad.valid(digitKey.getBounds()) || !keyguardPinPad.inside(digitKey.getBounds(), window)) {
                    return false;
                }
                arrayList.add(keyguardPinPad.normalized(digitKey));
            }
            ArrayList<Key> arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (Key key : arrayList2) {
                arrayList3.add(TuplesKt.to(Long.valueOf(key.getX()), Long.valueOf(key.getY())));
            }
            if (CollectionsKt.distinct(arrayList3).size() != 1) {
                return false;
            }
            Character chValueOf2 = Character.valueOf(c);
            Iterator it2 = arrayList2.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it2.next();
            if (it2.hasNext()) {
                Key key2 = (Key) next;
                long width = key2.getWidth() + key2.getHeight();
                do {
                    Object next2 = it2.next();
                    Key key3 = (Key) next2;
                    long width2 = key3.getWidth() + key3.getHeight();
                    if (width > width2) {
                        next = next2;
                        width = width2;
                    }
                } while (it2.hasNext());
            }
            linkedHashMap2.put(chValueOf2, next);
        }
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"123", "456", "789"});
        IntRange intRange = new IntRange(0, 2);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it3 = intRange.iterator();
        while (it3.hasNext()) {
            int iNextInt = ((IntIterator) it3).nextInt();
            Iterator it4 = listListOf.iterator();
            long x = 0;
            while (it4.hasNext()) {
                x += ((Key) MapsKt.getValue(linkedHashMap2, Character.valueOf(((String) it4.next()).charAt(iNextInt)))).getX();
            }
            arrayList4.add(Long.valueOf(x / ((long) listListOf.size())));
        }
        ArrayList arrayList5 = arrayList4;
        List<String> list2 = listListOf;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (String str : list2) {
            String str2 = str;
            long y = 0;
            for (int i = 0; i < str2.length(); i++) {
                y += ((Key) MapsKt.getValue(linkedHashMap2, Character.valueOf(str2.charAt(i)))).getY();
            }
            arrayList6.add(Long.valueOf(y / ((long) str.length())));
        }
        ArrayList arrayList7 = arrayList6;
        Collection collectionValues = linkedHashMap2.values();
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator it5 = collectionValues.iterator();
        while (it5.hasNext()) {
            arrayList8.add(Long.valueOf(((Key) it5.next()).getWidth()));
        }
        List listSorted = CollectionsKt.sorted(arrayList8);
        Collection collectionValues2 = linkedHashMap2.values();
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues2, 10));
        Iterator it6 = collectionValues2.iterator();
        while (it6.hasNext()) {
            arrayList9.add(Long.valueOf(((Key) it6.next()).getHeight()));
        }
        List listSorted2 = CollectionsKt.sorted(arrayList9);
        long j = 4;
        long jCoerceAtLeast = RangesKt.coerceAtLeast(((Number) listSorted.get(listSorted.size() / 2)).longValue() / j, 1L);
        long jCoerceAtLeast2 = RangesKt.coerceAtLeast(((Number) listSorted2.get(listSorted2.size() / 2)).longValue() / j, 1L);
        int i2 = 0;
        for (String str3 : list2) {
            int i3 = i2 + 1;
            int length = str3.length();
            for (int i4 = 0; i4 < length; i4++) {
                Key key4 = (Key) MapsKt.getValue(linkedHashMap2, Character.valueOf(str3.charAt(i4)));
                if (Math.abs(key4.getX() - ((Number) arrayList5.get(i4)).longValue()) > jCoerceAtLeast || Math.abs(key4.getY() - ((Number) arrayList7.get(i2)).longValue()) > jCoerceAtLeast2) {
                    return false;
                }
            }
            i2 = i3;
        }
        Iterator it7 = arrayList5.iterator();
        if (it7.hasNext()) {
            ArrayList arrayList10 = new ArrayList();
            Object next3 = it7.next();
            while (it7.hasNext()) {
                Object next4 = it7.next();
                arrayList10.add(Long.valueOf(((Number) next4).longValue() - ((Number) next3).longValue()));
                next3 = next4;
            }
            listEmptyList = arrayList10;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        Iterator it8 = arrayList7.iterator();
        if (it8.hasNext()) {
            ArrayList arrayList11 = new ArrayList();
            Object next5 = it8.next();
            while (it8.hasNext()) {
                Object next6 = it8.next();
                arrayList11.add(Long.valueOf(((Number) next6).longValue() - ((Number) next5).longValue()));
                next5 = next6;
            }
            listEmptyList2 = arrayList11;
        } else {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        if (!coherent(listEmptyList, jCoerceAtLeast) || !coherent(listEmptyList2, jCoerceAtLeast2)) {
            return false;
        }
        Key key5 = (Key) MapsKt.getValue(linkedHashMap2, '0');
        if (Math.abs(key5.getX() - ((Number) arrayList5.get(1)).longValue()) > jCoerceAtLeast) {
            return false;
        }
        long y2 = key5.getY() - ((Number) CollectionsKt.last((List) arrayList7)).longValue();
        List<Long> list3 = listEmptyList2;
        long j2 = 2;
        return y2 > jCoerceAtLeast2 * j2 && y2 >= ((Number) CollectionsKt.minOrThrow((Iterable<Double>) list3)).longValue() / j2 && y2 <= ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) list3)).longValue() * j2;
    }

    private final Key normalized(DigitKey digitKey) {
        long j = 2;
        return new Key(((long) digitKey.getBounds().getLeft()) + ((((long) digitKey.getBounds().getRight()) - ((long) digitKey.getBounds().getLeft())) / j), ((long) digitKey.getBounds().getTop()) + ((((long) digitKey.getBounds().getBottom()) - ((long) digitKey.getBounds().getTop())) / j), ((long) digitKey.getBounds().getRight()) - ((long) digitKey.getBounds().getLeft()), ((long) digitKey.getBounds().getBottom()) - ((long) digitKey.getBounds().getTop()));
    }

    private final boolean valid(Bounds bounds) {
        return bounds.getRight() > bounds.getLeft() && bounds.getBottom() > bounds.getTop();
    }

    private final boolean inside(Bounds key, Bounds window) {
        return key.getLeft() >= window.getLeft() && key.getTop() >= window.getTop() && key.getRight() <= window.getRight() && key.getBottom() <= window.getBottom();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0046 A[RETURN, SYNTHETIC] */
    private final boolean coherent(List<Long> gaps, long tolerance) {
        List<Long> list = gaps;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).longValue() > ((long) 2) * tolerance) {
                }
            }
            if (((Number) CollectionsKt.maxOrThrow((Iterable<Double>) list)).longValue() <= ((Number) CollectionsKt.minOrThrow((Iterable<Double>) list)).longValue() * ((long) 2)) {
                return true;
            }
        } else if (((Number) CollectionsKt.maxOrThrow((Iterable<Double>) list)).longValue() <= ((Number) CollectionsKt.minOrThrow((Iterable<Double>) list)).longValue() * ((long) 2)) {
            return true;
        }
        return false;
    }
}
