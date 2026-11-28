package org.apache.commons.compress;

import java.io.IOException;
import java.util.function.Supplier;
import org.apache.commons.lang3.function.Suppliers;

/* JADX INFO: loaded from: classes5.dex */
public class CompressException extends IOException {
    private static final long serialVersionUID = 1;

    protected static <T, E extends Throwable> T requireNonNull(Class<? super E> cls, T t, Supplier<String> supplier) throws Throwable {
        if (t == null) {
            try {
                cls.getConstructor(String.class).newInstance(Suppliers.get(supplier));
            } catch (ReflectiveOperationException | SecurityException e) {
                new CompressException((String) Suppliers.get(supplier), e);
            }
        }
        return t;
    }

    public CompressException() {
    }

    public CompressException(String str) {
        super(str);
    }

    public CompressException(String str, Throwable th) {
        super(str, th);
    }

    public CompressException(Throwable th) {
        super(th);
    }
}
