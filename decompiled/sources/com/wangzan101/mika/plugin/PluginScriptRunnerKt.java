package com.wangzan101.mika.plugin;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: PluginScriptRunner.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"MAX_OUTPUT_BYTES", "", "readCapped", "", "input", "Ljava/io/InputStream;", "maxBytes", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PluginScriptRunnerKt {
    private static final int MAX_OUTPUT_BYTES = 1000000;

    public static final String readCapped(InputStream input, int i) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        int i2 = 0;
        while (i2 < i) {
            int i3 = input.read(bArr, 0, Math.min(8192, i - i2));
            if (i3 < 0) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i3);
            i2 += i3;
        }
        while (input.read(bArr) >= 0) {
        }
        String string = byteArrayOutputStream.toString(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
