package com.wangzan101.mika.browser;

import java.net.URLDecoder;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SearchEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¨\u0006\u0003"}, d2 = {"decode", "", "raw", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SearchEngineKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String decode(String str) {
        Object objM9749constructorimpl;
        String string;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(URLDecoder.decode(str, "UTF-8"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str2 = (String) objM9749constructorimpl;
        if (str2 == null || (string = StringsKt.trim((CharSequence) str2).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }
}
