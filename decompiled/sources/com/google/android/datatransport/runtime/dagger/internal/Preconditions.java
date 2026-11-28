package com.google.android.datatransport.runtime.dagger.internal;

import com.wangzan101.mika.browser.CustomSearchEngine;

/* JADX INFO: loaded from: classes2.dex */
public final class Preconditions {
    public static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }

    public static <T> T checkNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public static <T> T checkNotNull(T t, String str, Object obj) {
        String strValueOf;
        if (t != null) {
            return t;
        }
        if (str.contains(CustomSearchEngine.PLACEHOLDER)) {
            if (str.indexOf(CustomSearchEngine.PLACEHOLDER) != str.lastIndexOf(CustomSearchEngine.PLACEHOLDER)) {
                throw new IllegalArgumentException("errorMessageTemplate has more than one format specifier");
            }
            if (obj instanceof Class) {
                strValueOf = ((Class) obj).getCanonicalName();
            } else {
                strValueOf = String.valueOf(obj);
            }
            throw new NullPointerException(str.replace(CustomSearchEngine.PLACEHOLDER, strValueOf));
        }
        throw new IllegalArgumentException("errorMessageTemplate has no format specifiers");
    }

    public static <T> void checkBuilderRequirement(T t, Class<T> cls) {
        if (t == null) {
            throw new IllegalStateException(cls.getCanonicalName() + " must be set");
        }
    }

    private Preconditions() {
    }
}
