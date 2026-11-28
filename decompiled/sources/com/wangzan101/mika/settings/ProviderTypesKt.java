package com.wangzan101.mika.settings;

import kotlin.Metadata;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: ProviderTypes.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"MODEL_READ_TIMEOUT_SECONDS", "Lkotlin/ranges/IntRange;", "getMODEL_READ_TIMEOUT_SECONDS", "()Lkotlin/ranges/IntRange;", "MAX_MAIN_FALLBACKS", "", "MAX_FALLBACKS", "TEMP_COMPACTION_EVERY_ROUNDS", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProviderTypesKt {
    public static final int MAX_FALLBACKS = 8;
    public static final int MAX_MAIN_FALLBACKS = 8;
    private static final IntRange MODEL_READ_TIMEOUT_SECONDS = new IntRange(1, 2147483);
    public static final int TEMP_COMPACTION_EVERY_ROUNDS = 16;

    public static final IntRange getMODEL_READ_TIMEOUT_SECONDS() {
        return MODEL_READ_TIMEOUT_SECONDS;
    }
}
