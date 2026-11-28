package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.core.tool.ToolsKt;
import java.net.URI;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SourceViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004H\u0002¨\u0006\u0005"}, d2 = {"evidencePlace", "", "place", "appLabel", "Lkotlin/Function1;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SourceViewModelKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String evidencePlace(String str, Function1<? super String, String> function1) {
        Object objM9749constructorimpl;
        if (StringsKt.startsWith$default(str, "网站 ", false, 2, (Object) null)) {
            return StringsKt.removePrefix(str, (CharSequence) "网站 ");
        }
        if (!StringsKt.startsWith$default(str, "http://", false, 2, (Object) null) && !StringsKt.startsWith$default(str, "https://", false, 2, (Object) null)) {
            return ToolsKt.getPACKAGE_NAME_RE().matches(str) ? function1.invoke(str) : str;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(new URI(str).getHost());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        String str2 = (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        return str2 == null ? str : str2;
    }
}
