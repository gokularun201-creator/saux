package com.wangzan101.mika.browser;

import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: SearchEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J'\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÂ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0014HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\tR\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/browser/CustomSearchEngine;", "Lcom/wangzan101/mika/browser/SearchEngineSpec;", "id", "", "name", "template", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTemplate", "displayName", "getDisplayName", "prefix", "suffix", "searchUrl", SearchIntents.EXTRA_QUERY, "queryOf", ImagesContract.URL, "suffixStart", "", "rest", "(Ljava/lang/String;)Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CustomSearchEngine implements SearchEngineSpec {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String PLACEHOLDER = "%s";
    private final String id;
    private final String name;
    private final String prefix;
    private final String suffix;
    private final String template;

    public /* synthetic */ CustomSearchEngine(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getName() {
        return this.name;
    }

    private final CustomSearchEngine copy(String id, String name, String template) {
        return new CustomSearchEngine(id, name, template);
    }

    static /* synthetic */ CustomSearchEngine copy$default(CustomSearchEngine customSearchEngine, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customSearchEngine.id;
        }
        if ((i & 2) != 0) {
            str2 = customSearchEngine.name;
        }
        if ((i & 4) != 0) {
            str3 = customSearchEngine.template;
        }
        return customSearchEngine.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTemplate() {
        return this.template;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomSearchEngine)) {
            return false;
        }
        CustomSearchEngine customSearchEngine = (CustomSearchEngine) other;
        return Intrinsics.areEqual(this.id, customSearchEngine.id) && Intrinsics.areEqual(this.name, customSearchEngine.name) && Intrinsics.areEqual(this.template, customSearchEngine.template);
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.template.hashCode();
    }

    public String toString() {
        return "CustomSearchEngine(id=" + this.id + ", name=" + this.name + ", template=" + this.template + ")";
    }

    private CustomSearchEngine(String str, String str2, String str3) {
        this.id = str;
        this.name = str2;
        this.template = str3;
        this.prefix = StringsKt.substringBefore$default(str3, PLACEHOLDER, (String) null, 2, (Object) null);
        this.suffix = StringsKt.substringAfter(str3, PLACEHOLDER, "");
    }

    @Override // com.wangzan101.mika.browser.SearchEngineSpec
    public String getId() {
        return this.id;
    }

    public final String getTemplate() {
        return this.template;
    }

    @Override // com.wangzan101.mika.browser.SearchEngineSpec
    public String getDisplayName() {
        return this.name;
    }

    @Override // com.wangzan101.mika.browser.SearchEngineSpec
    public String searchUrl(String query) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(query, "query");
        String str = this.template;
        String strEncode = URLEncoder.encode(StringsKt.trim((CharSequence) query).toString(), "UTF-8");
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return StringsKt.replace$default(str, PLACEHOLDER, strEncode, false, 4, (Object) null);
    }

    @Override // com.wangzan101.mika.browser.SearchEngineSpec
    public String queryOf(String url) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(url, "url");
        if (!StringsKt.startsWith$default(url, this.prefix, false, 2, (Object) null)) {
            return null;
        }
        String strRemovePrefix = StringsKt.removePrefix(url, (CharSequence) this.prefix);
        if (this.suffix.length() == 0) {
            strSubstring = StringsKt.substringBefore$default(StringsKt.substringBefore$default(strRemovePrefix, Typography.amp, (String) null, 2, (Object) null), '#', (String) null, 2, (Object) null);
        } else {
            Integer numSuffixStart = suffixStart(strRemovePrefix);
            if (numSuffixStart == null) {
                return null;
            }
            strSubstring = strRemovePrefix.substring(0, numSuffixStart.intValue());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        return SearchEngineKt.decode(strSubstring);
    }

    private final Integer suffixStart(String rest) {
        int i = 0;
        while (true) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) rest, this.suffix, i, false, 4, (Object) null);
            if (iIndexOf$default < 0) {
                return null;
            }
            int length = this.suffix.length() + iIndexOf$default;
            if (length == rest.length() || rest.charAt(length) == '&' || rest.charAt(length) == '#') {
                return Integer.valueOf(iIndexOf$default);
            }
            i = iIndexOf$default + 1;
        }
    }

    /* JADX INFO: compiled from: SearchEngine.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J'\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/browser/CustomSearchEngine$Companion;", "", "<init>", "()V", "PLACEHOLDER", "", "create", "Lcom/wangzan101/mika/browser/CustomSearchEngine;", "name", "template", "id", "create$app_release", "valid", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CustomSearchEngine create(String name, String template) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(template, "template");
            return create$app_release("custom:" + UUID.randomUUID(), name, template);
        }

        public final CustomSearchEngine create$app_release(String id, String name, String template) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(template, "template");
            String string = StringsKt.trim((CharSequence) name).toString();
            String string2 = StringsKt.trim((CharSequence) template).toString();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (string.length() == 0 || StringsKt.isBlank(id) || !valid(string2)) {
                return null;
            }
            return new CustomSearchEngine(id, string, string2, defaultConstructorMarker);
        }

        private final boolean valid(String template) {
            int length;
            Object objM9749constructorimpl;
            String str = template;
            boolean z = true;
            if (SequencesKt.count(Regex.findAll$default(new Regex(CustomSearchEngine.PLACEHOLDER), str, 0, 2, null)) != 1) {
                return false;
            }
            if (!StringsKt.startsWith$default(template, "http://", false, 2, (Object) null) && !StringsKt.startsWith$default(template, "https://", false, 2, (Object) null)) {
                return false;
            }
            for (int i = 0; i < str.length(); i++) {
                if (CharsKt.isWhitespace(str.charAt(i))) {
                    return false;
                }
            }
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "://", 0, false, 6, (Object) null) + 3;
            List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(StringsKt.indexOf$default((CharSequence) str, IOUtils.DIR_SEPARATOR_UNIX, iIndexOf$default, false, 4, (Object) null)), Integer.valueOf(StringsKt.indexOf$default((CharSequence) str, '?', iIndexOf$default, false, 4, (Object) null)), Integer.valueOf(StringsKt.indexOf$default((CharSequence) str, '#', iIndexOf$default, false, 4, (Object) null))});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listListOf) {
                if (((Number) obj).intValue() >= 0) {
                    arrayList.add(obj);
                }
            }
            Integer num = (Integer) CollectionsKt.minOrNull((Iterable) arrayList);
            if (num != null) {
                length = num.intValue();
            } else {
                length = template.length();
            }
            if (StringsKt.indexOf$default((CharSequence) str, CustomSearchEngine.PLACEHOLDER, 0, false, 6, (Object) null) < length) {
                return false;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                String rawAuthority = new URI(StringsKt.replace$default(template, CustomSearchEngine.PLACEHOLDER, "mika", false, 4, (Object) null)).getRawAuthority();
                if (rawAuthority == null || !(!StringsKt.isBlank(rawAuthority))) {
                    z = false;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            return ((Boolean) objM9749constructorimpl).booleanValue();
        }
    }
}
