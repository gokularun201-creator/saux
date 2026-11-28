package org.apache.commons.compress.compressors.gzip;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public final class ExtraField implements Iterable<SubField> {
    private static final int MAX_SIZE = 65535;
    private static final byte[] ZERO_BYTES = new byte[0];
    private final List<SubField> subFields = new ArrayList();
    private int totalSize;

    public static final class SubField {
        private final byte[] payload;
        private final byte si1;
        private final byte si2;

        SubField(byte b, byte b2, byte[] bArr) {
            this.si1 = b;
            this.si2 = b2;
            this.payload = bArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            SubField subField = (SubField) obj;
            return Arrays.equals(this.payload, subField.payload) && this.si1 == subField.si1 && this.si2 == subField.si2;
        }

        public String getId() {
            return String.valueOf(new char[]{(char) (this.si1 & UByte.MAX_VALUE), (char) (this.si2 & UByte.MAX_VALUE)});
        }

        public byte[] getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return ((Arrays.hashCode(this.payload) + 31) * 31) + Objects.hash(Byte.valueOf(this.si1), Byte.valueOf(this.si2));
        }
    }

    static ExtraField fromBytes(byte[] bArr) throws IOException {
        if (bArr == null) {
            return null;
        }
        ExtraField extraField = new ExtraField();
        int i = 0;
        while (i <= bArr.length - 4) {
            byte b = bArr[i];
            byte b2 = bArr[i + 1];
            int i2 = i + 3;
            int i3 = bArr[i + 2] & 255;
            int i4 = i + 4;
            int i5 = i3 | ((bArr[i2] & 255) << 8);
            if (i5 > bArr.length - i4) {
                throw new IOException("Extra subfield lenght exceeds remaining bytes in extra: " + i5 + " > " + (bArr.length - i4));
            }
            byte[] bArr2 = new byte[i5];
            System.arraycopy(bArr, i4, bArr2, 0, i5);
            i = i4 + i5;
            extraField.subFields.add(new SubField(b, b2, bArr2));
            extraField.totalSize = i;
        }
        if (i >= bArr.length) {
            return extraField;
        }
        throw new IOException("" + (bArr.length - i) + " remaining bytes not used to parse an extra subfield.");
    }

    public ExtraField addSubField(String str, byte[] bArr) throws IOException {
        Objects.requireNonNull(str, "payload");
        Objects.requireNonNull(bArr, "payload");
        if (str.length() != 2) {
            throw new IllegalArgumentException("Subfield id must be a 2 character ISO-8859-1 string.");
        }
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        if ((cCharAt & 65280) != 0 || (65280 & cCharAt2) != 0) {
            throw new IllegalArgumentException("Subfield id must be a 2 character ISO-8859-1 string.");
        }
        SubField subField = new SubField((byte) (cCharAt & 255), (byte) (cCharAt2 & 255), bArr);
        int length = bArr.length + 4;
        if (this.totalSize + length > 65535) {
            throw new IOException("Extra subfield '" + subField.getId() + "' too big (extras total size is already at " + this.totalSize + ")");
        }
        this.subFields.add(subField);
        this.totalSize += length;
        return this;
    }

    public void clear() {
        this.subFields.clear();
        this.totalSize = 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ExtraField extraField = (ExtraField) obj;
        return Objects.equals(this.subFields, extraField.subFields) && this.totalSize == extraField.totalSize;
    }

    public SubField findFirstSubField(final String str) {
        return this.subFields.stream().filter(new Predicate() { // from class: org.apache.commons.compress.compressors.gzip.ExtraField$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((ExtraField.SubField) obj).getId().equals(str);
            }
        }).findFirst().orElse(null);
    }

    public int getEncodedSize() {
        return this.totalSize;
    }

    public SubField getSubField(int i) {
        return this.subFields.get(i);
    }

    public int hashCode() {
        return Objects.hash(this.subFields, Integer.valueOf(this.totalSize));
    }

    public boolean isEmpty() {
        return this.subFields.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<SubField> iterator() {
        return Collections.unmodifiableList(this.subFields).iterator();
    }

    public int size() {
        return this.subFields.size();
    }

    byte[] toByteArray() {
        if (this.subFields.isEmpty()) {
            return ZERO_BYTES;
        }
        byte[] bArr = new byte[this.totalSize];
        int length = 0;
        for (SubField subField : this.subFields) {
            bArr[length] = subField.si1;
            bArr[length + 1] = subField.si2;
            int i = length + 3;
            bArr[length + 2] = (byte) (subField.payload.length & 255);
            int i2 = length + 4;
            bArr[i] = (byte) (subField.payload.length >>> 8);
            System.arraycopy(subField.payload, 0, bArr, i2, subField.payload.length);
            length = i2 + subField.payload.length;
        }
        return bArr;
    }
}
