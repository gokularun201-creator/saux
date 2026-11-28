package com.wangzan101.mika.i18n;

import com.wangzan101.mika.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UiText.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a-\u0010\u0000\u001a\u00020\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u00032\u0016\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0005\"\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007\u001a5\u0010\b\u001a\u00020\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0016\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0005\"\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\n\u001a\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"tr", "", "id", "", "args", "", "", "(I[Ljava/lang/Object;)Ljava/lang/String;", "trPlural", "count", "(II[Ljava/lang/Object;)Ljava/lang/String;", "uiLocale", "Ljava/util/Locale;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UiTextKt {
    public static final String tr(int i, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return UiText.INSTANCE.require$app_release().string(i, args);
    }

    public static final String trPlural(int i, int i2, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return UiText.INSTANCE.require$app_release().plural(i, i2, args);
    }

    public static final Locale uiLocale() {
        Locale localeForLanguageTag = Locale.forLanguageTag(tr(R.string.ui_locale, new Object[0]));
        Intrinsics.checkNotNullExpressionValue(localeForLanguageTag, "forLanguageTag(...)");
        return localeForLanguageTag;
    }
}
