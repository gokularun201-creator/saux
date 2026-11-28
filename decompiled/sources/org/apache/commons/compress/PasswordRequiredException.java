package org.apache.commons.compress;

/* JADX INFO: loaded from: classes5.dex */
public class PasswordRequiredException extends CompressException {
    private static final long serialVersionUID = 1391070005491684483L;

    public PasswordRequiredException(String str) {
        super("Cannot read encrypted content from " + str + " without a password.");
    }
}
