package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: ExportRedactor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportRedactor;", "", "<init>", "()V", "MASK", "", "EMAIL", "Lkotlin/text/Regex;", "PHONE_CN", "PHONE_INTL", "PRIVATE_PATH", "apply", "text", "level", "Lcom/wangzan101/mika/core/export/RedactionLevel;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExportRedactor {
    private static final String MASK = "***";
    public static final ExportRedactor INSTANCE = new ExportRedactor();
    private static final Regex EMAIL = new Regex("\\b[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}\\b");
    private static final Regex PHONE_CN = new Regex("(?<!\\d)1[3-9]\\d{9}(?!\\d)");
    private static final Regex PHONE_INTL = new Regex("\\+\\d[\\d ()-]{7,}\\d");
    private static final Regex PRIVATE_PATH = new Regex("(?<![\\w])(?:/data/user/\\d+/|/storage/emulated/\\d+/|/sdcard/)[^\\s\"'<>]+");

    private ExportRedactor() {
    }

    public final String apply(String text, RedactionLevel level) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(level, "level");
        String strText = Redactor.INSTANCE.text(text);
        if (level != RedactionLevel.SecretsAndPii) {
            return strText;
        }
        return PRIVATE_PATH.replace(PHONE_INTL.replace(PHONE_CN.replace(EMAIL.replace(strText, "***"), "***"), "***"), "***");
    }
}
