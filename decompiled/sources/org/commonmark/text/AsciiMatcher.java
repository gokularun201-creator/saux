package org.commonmark.text;

import java.util.BitSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class AsciiMatcher implements CharMatcher {
    private final BitSet set;

    private AsciiMatcher(Builder builder) {
        this.set = builder.set;
    }

    @Override // org.commonmark.text.CharMatcher
    public boolean matches(char c) {
        return this.set.get(c);
    }

    public Builder newBuilder() {
        return new Builder((BitSet) this.set.clone());
    }

    public static Builder builder() {
        return new Builder(new BitSet());
    }

    public static Builder builder(AsciiMatcher asciiMatcher) {
        return new Builder((BitSet) asciiMatcher.set.clone());
    }

    public static class Builder {
        private final BitSet set;

        private Builder(BitSet bitSet) {
            this.set = bitSet;
        }

        public Builder c(char c) {
            if (c > 127) {
                throw new IllegalArgumentException("Can only match ASCII characters");
            }
            this.set.set(c);
            return this;
        }

        public Builder anyOf(String str) {
            for (int i = 0; i < str.length(); i++) {
                c(str.charAt(i));
            }
            return this;
        }

        public Builder anyOf(Set<Character> set) {
            Iterator<Character> it = set.iterator();
            while (it.hasNext()) {
                c(it.next().charValue());
            }
            return this;
        }

        public Builder range(char c, char c2) {
            while (c <= c2) {
                c(c);
                c = (char) (c + 1);
            }
            return this;
        }

        public AsciiMatcher build() {
            return new AsciiMatcher(this);
        }
    }
}
