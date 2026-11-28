package com.google.protobuf;

import com.google.protobuf.FieldSet.FieldDescriptorLite;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class SmallSortedMap<K extends FieldSet.FieldDescriptorLite<K>> extends AbstractMap<K, Object> {
    static final int DEFAULT_FIELD_MAP_ARRAY_SIZE = 16;
    private static final int MAX_ARRAY_SIZE = 2147483639;
    private Object[] entries;
    private boolean isImmutable;
    private volatile boolean isSortedAndDedupped;
    private volatile SmallSortedMap<K>.EntrySet lazyEntrySet;
    private int size;

    SmallSortedMap() {
        this.isImmutable = false;
        this.entries = null;
        this.size = 0;
        this.isSortedAndDedupped = true;
    }

    SmallSortedMap(int initialCapacity) {
        this.isImmutable = false;
        this.entries = new Object[initialCapacity];
        this.size = 0;
        this.isSortedAndDedupped = true;
    }

    public void makeImmutable() {
        if (this.isImmutable) {
            return;
        }
        ensureSortedAndDeduplicated();
        if (this.entries != null) {
            for (int i = 0; i < this.size; i++) {
                Entry entry = (Entry) this.entries[i];
                if (entry.getKey().isRepeated()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        this.isImmutable = true;
    }

    public boolean isImmutable() {
        return this.isImmutable;
    }

    public Map.Entry<K, Object> getArrayEntryAt(int index) {
        ensureSortedAndDeduplicated();
        if (index >= this.size) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        return (Entry) this.entries[index];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        ensureSortedAndDeduplicated();
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object o) {
        ensureSortedAndDeduplicated();
        return binarySearch((FieldSet.FieldDescriptorLite) o) >= 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object o) {
        ensureSortedAndDeduplicated();
        int iBinarySearch = binarySearch((FieldSet.FieldDescriptorLite) o);
        if (iBinarySearch >= 0) {
            return ((Entry) this.entries[iBinarySearch]).getValue();
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ?> map) {
        checkMutable();
        if (map instanceof SmallSortedMap) {
            SmallSortedMap smallSortedMap = (SmallSortedMap) map;
            ensureCapacity(this.size + smallSortedMap.size);
            int i = this.size;
            int i2 = smallSortedMap.size + i;
            for (int i3 = i; i3 < i2; i3++) {
                Entry entry = (Entry) smallSortedMap.entries[i3 - i];
                put(entry.getKey(), entry.getValue());
            }
            return;
        }
        ensureCapacity(this.size + map.size());
        for (Map.Entry<? extends K, ?> entry2 : map.entrySet()) {
            put((FieldSet.FieldDescriptorLite) entry2.getKey(), entry2.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(K key, Object value) {
        checkMutable();
        Objects.requireNonNull(key);
        boolean z = this.isSortedAndDedupped;
        int i = this.size;
        if (i > 0) {
            int iCompareTo = key.compareTo(((Entry) this.entries[i - 1]).getKey());
            if (iCompareTo < 0) {
                z = false;
            } else if (iCompareTo == 0) {
                ((Entry) this.entries[this.size - 1]).setValue(value);
                return null;
            }
        }
        ensureCapacity(this.size + 1);
        Object[] objArr = this.entries;
        int i2 = this.size;
        this.size = i2 + 1;
        objArr[i2] = new Entry(key, value);
        this.isSortedAndDedupped = z;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        checkMutable();
        if (this.size != 0) {
            this.entries = null;
            this.size = 0;
            this.isSortedAndDedupped = true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object o) {
        checkMutable();
        ensureSortedAndDeduplicated();
        int iBinarySearch = binarySearch((FieldSet.FieldDescriptorLite) o);
        if (iBinarySearch < 0) {
            return null;
        }
        Object value = ((Entry) this.entries[iBinarySearch]).getValue();
        Object[] objArr = this.entries;
        System.arraycopy(objArr, iBinarySearch + 1, objArr, iBinarySearch, (this.size - iBinarySearch) - 1);
        Object[] objArr2 = this.entries;
        int i = this.size - 1;
        this.size = i;
        objArr2[i] = null;
        return value;
    }

    private void ensureCapacity(int minCapacity) {
        Object[] objArr = this.entries;
        if (objArr == null || objArr.length == 0) {
            this.entries = new Object[Math.max(16, minCapacity)];
            return;
        }
        if (minCapacity > objArr.length) {
            if (!this.isSortedAndDedupped) {
                ensureSortedAndDeduplicated();
                if (minCapacity <= this.entries.length) {
                    return;
                }
            }
            Object[] objArr2 = this.entries;
            int length = objArr2.length;
            int i = length + (length >> 1);
            if (i - minCapacity >= 0) {
                minCapacity = i;
            }
            if (minCapacity - MAX_ARRAY_SIZE > 0) {
                minCapacity = MAX_ARRAY_SIZE;
            }
            this.entries = Arrays.copyOf(objArr2, minCapacity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0043 A[Catch: all -> 0x005b, TryCatch #0 {, blocks: (B:8:0x000a, B:10:0x000e, B:12:0x0010, B:14:0x0015, B:16:0x0017, B:17:0x001e, B:19:0x0022, B:21:0x002a, B:23:0x003e, B:25:0x0049, B:24:0x0043, B:27:0x004e, B:28:0x0057, B:29:0x0059), top: B:35:0x000a }] */
    public void ensureSortedAndDeduplicated() {
        int i;
        if (this.isImmutable || this.isSortedAndDedupped) {
            return;
        }
        synchronized (this) {
            if (this.isSortedAndDedupped) {
                return;
            }
            int i2 = this.size;
            if (i2 <= 1) {
                return;
            }
            int i3 = 0;
            Arrays.sort(this.entries, 0, i2);
            int i4 = 0;
            while (true) {
                i = this.size;
                if (i3 >= i) {
                    break;
                }
                Object[] objArr = this.entries;
                Entry entry = (Entry) objArr[i3];
                if (i4 > 0) {
                    int i5 = i4 - 1;
                    if (((Entry) objArr[i5]).getKey().equals(entry.getKey())) {
                        this.entries[i5] = entry;
                    } else {
                        this.entries[i4] = entry;
                        i4++;
                    }
                } else {
                    this.entries[i4] = entry;
                    i4++;
                }
                i3++;
            }
            if (i4 < i) {
                this.size = i4;
                Object[] objArr2 = this.entries;
                Arrays.fill(objArr2, i4, objArr2.length, (Object) null);
            }
            this.isSortedAndDedupped = true;
        }
    }

    private int binarySearch(K key) {
        int i = this.size - 1;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            int iCompareTo = ((Entry) this.entries[i3]).getKey().compareTo(key);
            if (iCompareTo < 0) {
                i2 = i3 + 1;
            } else {
                if (iCompareTo <= 0) {
                    return i3;
                }
                i = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, Object>> entrySet() {
        ensureSortedAndDeduplicated();
        if (this.lazyEntrySet == null) {
            this.lazyEntrySet = new EntrySet();
        }
        return this.lazyEntrySet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkMutable() {
        if (this.isImmutable) {
            throw new UnsupportedOperationException();
        }
    }

    private class Entry implements Map.Entry<K, Object>, Comparable<SmallSortedMap<K>.Entry> {
        private final K key;
        private Object value;

        Entry(K key, Object value) {
            this.key = key;
            this.value = value;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.value;
        }

        @Override // java.lang.Comparable
        public int compareTo(SmallSortedMap<K>.Entry other) {
            return getKey().compareTo(other.getKey());
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object newValue) {
            SmallSortedMap.this.checkMutable();
            Object obj = this.value;
            this.value = newValue;
            return obj;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o;
            return equals(this.key, entry.getKey()) && equals(this.value, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.key;
            int iHashCode = k == null ? 0 : k.hashCode();
            Object obj = this.value;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        public String toString() {
            return this.key + "=" + this.value;
        }

        private boolean equals(Object o1, Object o2) {
            if (o1 == null) {
                return o2 == null;
            }
            return o1.equals(o2);
        }
    }

    private class EntrySet extends AbstractSet<Map.Entry<K, Object>> {
        private EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, Object>> iterator() {
            SmallSortedMap.this.ensureSortedAndDeduplicated();
            return new EntryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return SmallSortedMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            Map.Entry entry = (Map.Entry) o;
            Object obj = SmallSortedMap.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj == value || (obj != null && obj.equals(value));
        }
    }

    private class EntryIterator implements Iterator<Map.Entry<K, Object>> {
        private int pos;

        private EntryIterator() {
            this.pos = -1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            SmallSortedMap.this.ensureSortedAndDeduplicated();
            return this.pos + 1 < SmallSortedMap.this.size;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, Object> next() {
            SmallSortedMap.this.ensureSortedAndDeduplicated();
            if (hasNext()) {
                Object[] objArr = SmallSortedMap.this.entries;
                int i = this.pos + 1;
                this.pos = i;
                return (Entry) objArr[i];
            }
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SmallSortedMap)) {
            return super.equals(o);
        }
        SmallSortedMap smallSortedMap = (SmallSortedMap) o;
        int size = size();
        if (size != smallSortedMap.size()) {
            return false;
        }
        Object[] objArr = this.entries;
        Object[] objArr2 = smallSortedMap.entries;
        for (int i = 0; i < size; i++) {
            if (!objArr[i].equals(objArr2[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int size = size();
        int iHashCode = 0;
        for (int i = 0; i < size; i++) {
            iHashCode += this.entries[i].hashCode();
        }
        return iHashCode;
    }
}
